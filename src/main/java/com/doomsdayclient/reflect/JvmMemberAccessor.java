package com.doomsdayclient.reflect;

import com.doomsdayclient.bridge.NativeBridge;
import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.text.ProtectedString;

public final class JvmMemberAccessor extends MemberAccessorBase {
  private NativeBridge nativeBridge;
  private long address;
  private boolean enabled;
  private Class classRef;
  private ProtectedString protectedString;

  public JvmMemberAccessor(
      NativeBridge nativeBridge2,
      Class classRef2,
      ProtectedString protectedString2,
      ProtectedString text,
      boolean enabled2) {
    this.nativeBridge = nativeBridge2;
    this.address = nativeBridge2.createLong(classRef2, protectedString2, text, enabled2);
    this.enabled = enabled2;
    this.classRef = classRef2;
    this.protectedString = protectedString2;
    if (this.address == 0L) {
      throw new ClientRuntimeException();
    }
  }

  @Override
  public final void writeObject(Object value, Object value2) {
    if (this.enabled) {
      boolean enabled2 = this.enabled;
      long address2 = this.address;
      Class classRef2 = this.classRef;
      this.nativeBridge.applyObject(classRef2, address2, value2, enabled2);
    } else {
      boolean enabled3 = this.enabled;
      long address3 = this.address;
      this.nativeBridge.applyObject(value, address3, value2, enabled3);
    }
  }

  @Override
  public final void writeObject(Object value, boolean flag) {
    if (this.enabled) {
      boolean enabled2 = this.enabled;
      long address2 = this.address;
      Class classRef2 = this.classRef;
      this.nativeBridge.applyObject(classRef2, address2, flag, enabled2);
    } else {
      boolean enabled3 = this.enabled;
      long address3 = this.address;
      this.nativeBridge.applyObject(value, address3, flag, enabled3);
    }
  }

  @Override
  public final void writeObject(Object value, int intValue) {
    if (this.enabled) {
      boolean enabled2 = this.enabled;
      long address2 = this.address;
      Class classRef2 = this.classRef;
      this.nativeBridge.applyObject(classRef2, address2, intValue, enabled2);
    } else {
      boolean enabled3 = this.enabled;
      long address3 = this.address;
      this.nativeBridge.applyObject(value, address3, intValue, enabled3);
    }
  }

  @Override
  public final void writeObject(Object value, long longValue) {
    if (this.enabled) {
      boolean enabled2 = this.enabled;
      long address2 = this.address;
      Class classRef2 = this.classRef;
      this.nativeBridge.applyObject(classRef2, address2, longValue, enabled2);
    } else {
      boolean enabled3 = this.enabled;
      long address3 = this.address;
      this.nativeBridge.applyObject(value, address3, longValue, enabled3);
    }
  }

  @Override
  public final void writeObject(Object value, double doubleValue) {
    if (this.enabled) {
      boolean enabled2 = this.enabled;
      long address2 = this.address;
      Class classRef2 = this.classRef;
      this.nativeBridge.applyObject(classRef2, address2, doubleValue, enabled2);
    } else {
      boolean enabled3 = this.enabled;
      long address3 = this.address;
      this.nativeBridge.applyObject(value, address3, doubleValue, enabled3);
    }
  }

  @Override
  public final void writeObject(Object value, float floatValue) {
    if (this.enabled) {
      boolean enabled2 = this.enabled;
      long address2 = this.address;
      Class classRef2 = this.classRef;
      this.nativeBridge.applyObject(classRef2, address2, floatValue, enabled2);
    } else {
      boolean enabled3 = this.enabled;
      long address3 = this.address;
      this.nativeBridge.applyObject(value, address3, floatValue, enabled3);
    }
  }

  @Override
  public final Object readObject(Object value) {
    if (this.enabled) {
      boolean enabled2 = this.enabled;
      long address2 = this.address;
      Class classRef2 = this.classRef;
      return this.nativeBridge.createObject(classRef2, address2, enabled2);
    } else {
      boolean enabled3 = this.enabled;
      long address3 = this.address;
      return this.nativeBridge.createObject(value, address3, enabled3);
    }
  }

  @Override
  public final boolean readBoolean(Object value) {
    if (this.enabled) {
      boolean enabled2 = this.enabled;
      long address2 = this.address;
      Class classRef2 = this.classRef;
      return this.nativeBridge.matchesObject(classRef2, address2, enabled2);
    } else {
      boolean enabled3 = this.enabled;
      long address3 = this.address;
      return this.nativeBridge.matchesObject(value, address3, enabled3);
    }
  }

  @Override
  public final int readInt(Object value) {
    if (this.enabled) {
      boolean enabled2 = this.enabled;
      long address2 = this.address;
      Class classRef2 = this.classRef;
      return this.nativeBridge.createInt(classRef2, address2, enabled2);
    } else {
      boolean enabled3 = this.enabled;
      long address3 = this.address;
      return this.nativeBridge.createInt(value, address3, enabled3);
    }
  }

  @Override
  public final long readLong(Object value) {
    if (this.enabled) {
      boolean enabled2 = this.enabled;
      long address2 = this.address;
      Class classRef2 = this.classRef;
      return this.nativeBridge.createLong(classRef2, address2, enabled2);
    } else {
      boolean enabled3 = this.enabled;
      long address3 = this.address;
      return this.nativeBridge.createLong(value, address3, enabled3);
    }
  }

  @Override
  public final double readDouble(Object value) {
    if (this.enabled) {
      boolean enabled2 = this.enabled;
      long address2 = this.address;
      Class classRef2 = this.classRef;
      return this.nativeBridge.createDouble(classRef2, address2, enabled2);
    } else {
      boolean enabled3 = this.enabled;
      long address3 = this.address;
      return this.nativeBridge.createDouble(value, address3, enabled3);
    }
  }

  @Override
  public final float readFloat(Object value) {
    if (this.enabled) {
      boolean enabled2 = this.enabled;
      long address2 = this.address;
      Class classRef2 = this.classRef;
      return this.nativeBridge.createFloat(classRef2, address2, enabled2);
    } else {
      boolean enabled3 = this.enabled;
      long address3 = this.address;
      return this.nativeBridge.createFloat(value, address3, enabled3);
    }
  }
}
