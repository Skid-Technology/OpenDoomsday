package com.doomsdayclient.gui.component;

import com.doomsdayclient.jvm.GuiFontResourceCoordinator;
import com.doomsdayclient.text.ProtectedCharSequence;

public interface FontSizeObserver {
  float getFloat(ProtectedCharSequence text);

  float getFloat();

  int getInt(ProtectedCharSequence text);

  int getInt();

  int findInt(ProtectedCharSequence text);

  int getInt(char character);

  int getInt(int intValue);

  void setDouble(double doubleValue);

  double getX();

  boolean matchesChar(char character);

  void execute();

  void setGuiFontResourceCoo(GuiFontResourceCoordinator guiFontResourceCoo);
}
