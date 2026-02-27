package io.scalecube.services.transport.aeron;

import io.aeron.Publication;
import io.aeron.Subscription;
import io.scalecube.services.api.ServiceMessage;
import io.scalecube.services.transport.api.ClientChannel;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.agrona.DirectBuffer;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class AeronClientChannel implements ClientChannel {

  private Publication publication;
  private Subscription subscription;
  private final Map<UUID, Subscriber> subscribers = new ConcurrentHashMap<>();

  public AeronClientChannel() {
    // TODO: use composite agent
    new Thread(
            () -> {
              while (true) {
                subscription.poll(
                    (buffer, offset, length, header) -> {
                      final var message = toMessage(buffer, offset, length);
                      final var cid = getCid(message);
                      final var subscriber = subscribers.get(cid);
                      if (subscriber != null) {
                        subscriber.onNext(message);
                        subscriber.onComplete();
                        subscribers.remove(cid);
                      }
                    },
                    100);
              }
            })
        .start();
  }

  @Override
  public Mono<ServiceMessage> requestResponse(ServiceMessage message, Type responseType) {
    return Mono.from(
        new Publisher<ServiceMessage>() {
          @Override
          public void subscribe(Subscriber<? super ServiceMessage> subscriber) {
            final var cid = UUID.randomUUID();
            subscriber.onSubscribe(
                new org.reactivestreams.Subscription() {
                  @Override
                  public void request(long n) {
                    // TODO: make sure request is called strictly 1 time for Mono
                    // TODO: add CID to message
                    subscribers.put(cid, subscriber);
                    // TODO: handle offer properly
                    publication.offer(toBuffer(message));
                  }

                  @Override
                  public void cancel() {
                    subscribers.remove(cid);
                    // TODO: implement
                  }
                });
          }
        });
  }

  @Override
  public Flux<ServiceMessage> requestStream(ServiceMessage message, Type responseType) {
    return Flux.from(
        new Publisher<ServiceMessage>() {
          @Override
          public void subscribe(Subscriber<? super ServiceMessage> subscriber) {
            subscriber.onSubscribe(
                new org.reactivestreams.Subscription() {

                  private final AtomicLong requestCount = new AtomicLong();

                  @Override
                  public void request(long n) {
                    requestCount.addAndGet(n);
                  }

                  @Override
                  public void cancel() {
                    // TODO: implement
                  }
                });
          }
        });
  }

  @Override
  public Flux<ServiceMessage> requestChannel(
      Publisher<ServiceMessage> publisher, Type responseType) {
    return null;
  }

  private DirectBuffer toBuffer(ServiceMessage message) {
    // TODO: message to buffer
    return null;
  }

  private ServiceMessage toMessage(DirectBuffer buffer, int offset, int length) {
    // TODO: buffer to message
    return null;
  }

  private UUID getCid(ServiceMessage message) {
    // TODO: implement
    return null;
  }
}
