package io.scalecube.services.transport.aeron;

import io.scalecube.services.Address;
import io.scalecube.services.transport.api.ServerTransport;

public class AeronServerTransport implements ServerTransport {

  @Override
  public Address address() {
    return null;
  }

  @Override
  public ServerTransport bind() {
    return null;
  }

  @Override
  public void stop() {}
}
