package com.doomsdayclient.net;

public abstract class AbstractByteChannel {
  public abstract void setByteArray(byte[] byteArray);

  public abstract int createInt(byte[] bytes, int intValue);

  public abstract int getInt(byte[] bytes);

  public abstract void update();
}
