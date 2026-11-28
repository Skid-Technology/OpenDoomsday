package com.doomsdayclient.text;

public interface ProtectedCharSequence {
  int getInt();

  char getChar(int index);

  int getInt(int intValue);

  @Override
  String toString();

  String getString();

  ProtectedCharSequence getProtectedCharSeque(int index);

  ProtectedCharSequence createProtectedCharSeque(int intValue, int intValue2);

  byte[] getByteArray();

  ProtectedString getProtectedString3();

  ProtectedString readProtectedString();

  ProtectedString buildProtectedString();

  ProtectedString createProtectedString();

  ProtectedString computeProtectedString();

  ProtectedString getProtectedString2();

  ProtectedString getProtectedString();

  boolean matchesProtectedCharSeque(ProtectedCharSequence text);

  String readString();
}
