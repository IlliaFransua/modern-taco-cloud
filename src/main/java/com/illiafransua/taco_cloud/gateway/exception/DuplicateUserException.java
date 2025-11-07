package com.illiafransua.taco_cloud.gateway.exception;

public class DuplicateUserException extends RuntimeException {

  public DuplicateUserException(String message) {
    super(message);
  }

  public DuplicateUserException(String message, Throwable cause) {
    super(message, cause);
  }

  public DuplicateUserException(String field, String value) {
    super(field + " '" + value + "'" + " is already taken");
  }

  public DuplicateUserException(String field, String value, Throwable cause) {
    super(field + " '" + value + "'" + " is already taken", cause);
  }

}
