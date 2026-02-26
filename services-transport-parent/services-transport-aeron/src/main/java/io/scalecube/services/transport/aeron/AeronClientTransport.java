package io.scalecube.services.transport.aeron;

import io.scalecube.services.ServiceReference;
import io.scalecube.services.transport.api.ClientChannel;
import io.scalecube.services.transport.api.ClientTransport;

public class AeronClientTransport implements ClientTransport {

  @Override
  public ClientChannel create(ServiceReference serviceReference) {
    return null;
  }

  @Override
  public void close() throws Exception {}
}
