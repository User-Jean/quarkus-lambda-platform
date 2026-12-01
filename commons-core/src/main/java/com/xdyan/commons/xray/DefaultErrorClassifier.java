package com.xdyan.commons.xray;

import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Reserve;

@Reserve
@Priority(0)
@ApplicationScoped
public class DefaultErrorClassifier implements ErrorClassifier {

  @Override
  public boolean isClientError(Throwable error) {
    return error instanceof ClientError;
  }
}
