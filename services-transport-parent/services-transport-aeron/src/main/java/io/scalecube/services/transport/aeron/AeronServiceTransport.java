package io.scalecube.services.transport.aeron;

import io.scalecube.services.registry.api.ServiceRegistry;
import io.scalecube.services.transport.api.ClientTransport;
import io.scalecube.services.transport.api.ServerTransport;
import io.scalecube.services.transport.api.ServiceTransport;

public class AeronServiceTransport implements ServiceTransport {

  @Override
  public ClientTransport clientTransport() {
    return null;
  }

  @Override
  public ServerTransport serverTransport(ServiceRegistry serviceRegistry) {
    return null;
  }

  @Override
  public ServiceTransport start() {
    return null;
  }

  @Override
  public void stop() {}
}
