package com.doomsdayclient.lib.asm;

import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public final class Constants {
  private static final ProtectedString PROTECTED_STRING = StringTable.STR_ENCLOSINGMETHOD;
  private static final ProtectedString PROTECTED_STRING2 = StringTable.STR_SOURCEDEBUGEXTENSION;
  private static final ProtectedString PROTECTED_STRING3 = StringTable.STR_ANNOTATIONDEFAULT;
  private static final ProtectedString PROTECTED_STRING4 = StringTable.STR_BOOTSTRAPMETHODS;
  private static final ProtectedString PROTECTED_STRING5 = StringTable.STR_METHODPARAMETERS;
  private static final ProtectedString PROTECTED_STRING6 = StringTable.STR_MODULE;
  private static final ProtectedString PROTECTED_STRING7 = StringTable.STR_MODULEPACKAGES;
  private static final ProtectedString PROTECTED_STRING8 = StringTable.STR_MODULEMAINCLASS;
  private static final ProtectedString PROTECTED_STRING9 = StringTable.STR_NESTHOST;
  private static final ProtectedString PROTECTED_STRING10 = StringTable.STR_NESTMEMBERS;
  private static final ProtectedString PROTECTED_STRING11 = StringTable.STR_PERMITTEDSUBCLASSES;
  private static final ProtectedString PROTECTED_STRING12 = StringTable.STR_RECORD;
  private static String string;
  private static String string2;
  private static String string3;
  private static String string4;
  private static String string5;
  private static String string6;
  private static String string7;
  private static String string8;
  private static String string9;
  private static String string10;
  private static String string11;
  private static String string12;

  public static String getString() {
    if (string == null) {
      string = PROTECTED_STRING12.readString();
    }

    return string;
  }

  public static String readString() {
    if (string2 == null) {
      string2 = PROTECTED_STRING11.readString();
    }

    return string2;
  }

  public static String buildString() {
    if (string3 == null) {
      string3 = PROTECTED_STRING10.readString();
    }

    return string3;
  }

  public static String createString() {
    if (string4 == null) {
      string4 = PROTECTED_STRING9.readString();
    }

    return string4;
  }

  public static String computeString() {
    if (string5 == null) {
      string5 = PROTECTED_STRING8.readString();
    }

    return string5;
  }

  public static String getString2() {
    if (string6 == null) {
      string6 = PROTECTED_STRING7.readString();
    }

    return string6;
  }

  public static String getString3() {
    if (string7 == null) {
      string7 = PROTECTED_STRING6.readString();
    }

    return string7;
  }

  public static String getString4() {
    if (string8 == null) {
      string8 = PROTECTED_STRING5.readString();
    }

    return string8;
  }

  public static String getString5() {
    if (string9 == null) {
      string9 = PROTECTED_STRING4.readString();
    }

    return string9;
  }

  public static String getString6() {
    if (string10 == null) {
      string10 = PROTECTED_STRING3.readString();
    }

    return string10;
  }

  public static String getString7() {
    if (string11 == null) {
      string11 = PROTECTED_STRING.readString();
    }

    return string11;
  }

  public static String getString8() {
    if (string12 == null) {
      string12 = PROTECTED_STRING2.readString();
    }

    return string12;
  }
}
