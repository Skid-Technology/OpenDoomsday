package com.doomsdayclient.lib.asm;

public final class ExceptionHandler {
  public final Label label;
  public final Label label2;
  public final Label label3;
  public final int index;
  public final String string;
  public ExceptionHandler exceptionHandler;

  public ExceptionHandler(Label label4, Label label22, Label label32, int index2, String string2) {
    this.label = label4;
    this.label2 = label22;
    this.label3 = label32;
    this.index = index2;
    this.string = string2;
  }

  private ExceptionHandler(ExceptionHandler exceptionHandler2, Label label4, Label label5) {
    this(
        label4,
        label5,
        exceptionHandler2.label3,
        exceptionHandler2.index,
        exceptionHandler2.string);
    this.exceptionHandler = exceptionHandler2.exceptionHandler;
  }

  public static ExceptionHandler createExceptionHandler(
      ExceptionHandler exceptionHandler2, Label label4, Label label5) {
    if (exceptionHandler2 == null) {
      return null;
    } else {
      exceptionHandler2.exceptionHandler =
          createExceptionHandler(exceptionHandler2.exceptionHandler, label4, label5);
      int index2 = exceptionHandler2.label.index;
      int index3 = exceptionHandler2.label2.index;
      int index4 = label4.index;
      int intValue = label5 == null ? Integer.MAX_VALUE : label5.index;
      if (index4 >= index3 || intValue <= index2) {
        return exceptionHandler2;
      } else if (index4 <= index2) {
        return intValue >= index3
            ? exceptionHandler2.exceptionHandler
            : new ExceptionHandler(exceptionHandler2, label5, exceptionHandler2.label2);
      } else if (intValue >= index3) {
        return new ExceptionHandler(exceptionHandler2, exceptionHandler2.label, label4);
      } else {
        exceptionHandler2.exceptionHandler =
            new ExceptionHandler(exceptionHandler2, label5, exceptionHandler2.label2);
        return new ExceptionHandler(exceptionHandler2, exceptionHandler2.label, label4);
      }
    }
  }

  public static int getInt(ExceptionHandler exceptionHandler2) {
    int count = 0;

    while (exceptionHandler2 != null) {
      count++;
      exceptionHandler2 = exceptionHandler2.exceptionHandler;
    }

    return count;
  }

  public static int findInt(ExceptionHandler exceptionHandler2) {
    return 2 + 8 * getInt(exceptionHandler2);
  }
}
