package com.doomsdayclient.text;

public final class StringIndexOutOfBoundsClientException extends RuntimeException {
  public StringIndexOutOfBoundsClientException() {}

  public StringIndexOutOfBoundsClientException(int intValue) {
    super(Integer.toString(intValue));
  }
}
