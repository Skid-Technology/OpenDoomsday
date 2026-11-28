package com.doomsdayclient.mc.target;

public interface EntityTargetMatcher {
  void applyInt(int intValue, int intValue2, int intValue3);

  void applyDouble(double doubleValue, double doubleValue2, double doubleValue3);

  int getIndex();

  int getCount();

  int getSize();
}
