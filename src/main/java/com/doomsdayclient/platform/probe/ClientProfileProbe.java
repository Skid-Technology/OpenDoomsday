package com.doomsdayclient.platform.probe;

public class ClientProfileProbe {
  private final Object object;

  public ClientProfileProbe(Object object2) {
    this.object = object2;
  }

  public final boolean matchesObject(Object value) {
    if (this.object == null) {
      return (value == null);
    } else {
      return this.object.equals(value);
    }
  }

  public final Object getObject() {
    return this.object;
  }

  public final boolean isActive() {
    return (this.object == null);
  }

  @Override
  public int hashCode() {
    return this.object.hashCode();
  }

  @Override
  public boolean equals(Object other) {
    return this.matchesObject(other);
  }
}
