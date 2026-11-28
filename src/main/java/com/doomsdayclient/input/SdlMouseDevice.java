package com.doomsdayclient.input;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;

public class SdlMouseDevice extends MouseDevice {
  private int[] ints = new int[32];

  public SdlMouseDevice() {
    WindowsEnvironmentKeys.setIntArray(this.ints);
  }

  @Override
  public void applyLong(long longValue, int intIndex, boolean flag) {
    if (intIndex >= 0 && intIndex < this.ints.length) {
      this.ints[intIndex] = flag ? 1 : 0;
    }
  }

  @Override
  public void applyLong(long longValue, int intIndex) {
    if (intIndex >= 0 && intIndex < this.ints.length) {
      this.ints[intIndex] = -1;
    }
  }

  @Override
  public boolean matchesLong(long longValue, int intIndex) {
    if (intIndex >= 0 && intIndex < this.ints.length) {
      return (this.ints[intIndex] != -1);
    } else {
      return false;
    }
  }

  @Override
  public boolean supportsLong(long longValue, int intValue) {
    return SdlInputPoller.supportsInt(intValue);
  }

  @Override
  public boolean containsLong(long longValue, int intIndex) {
    if (intIndex < 0 || intIndex >= this.ints.length || this.ints[intIndex] == -1) {
      return SdlInputPoller.supportsInt(intIndex);
    } else {
      return (this.ints[intIndex] == 1);
    }
  }

  @Override
  public int getInt(KeyNameRegistry keyNameRegistry) {
    return -100 - keyNameRegistry.size;
  }

  @Override
  public void updateLong(long longValue, int intValue) {
    SdlInputPoller.applyLong(longValue, intValue);
  }

  @Override
  public void applyLong(long longValue, double[] doubles, double[] doubles2) {
    SdlInputPoller.applyDoubleArray(doubles, doubles2);
  }

  @Override
  public void applyLong(long longValue, double floatValue, double floatValue2) {
    float floatValue3 = (float) floatValue;
    float floatValue4 = (float) floatValue2;
    SdlInputPoller.applyLong(longValue, floatValue3, floatValue4);
  }

  @Override
  public boolean matchesLong(long longValue) {
    return SdlMouseJniBridge.matchesLong(longValue);
  }

  @Override
  public Object getObject(int intIndex) {
    int intValue;
    return intIndex >= 0 && intIndex < this.ints.length && (intValue = this.ints[intIndex]) != -1
        ? intValue
        : null;
  }

  @Override
  public void applyDoomsDay(DoomsDay doomsDay) {}

  @Override
  public void setDoomsDay(DoomsDay doomsDay) {
    SdlInputPoller.initialize();
  }
}
