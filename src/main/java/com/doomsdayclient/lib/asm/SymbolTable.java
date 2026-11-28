package com.doomsdayclient.lib.asm;

public final class SymbolTable extends SignatureVisitor {
  public final int length;
  public SymbolTable symbolTable;

  public SymbolTable(
      int intValue,
      int intValue2,
      String text,
      String text2,
      String text3,
      long longValue,
      int length2) {
    super(intValue, intValue2, text, text2, text3, longValue);
    this.length = length2;
  }

  public SymbolTable(int intValue, int intValue2, String text, int length2) {
    super(intValue, intValue2, null, null, text, 0L);
    this.length = length2;
  }

  public SymbolTable(int intValue, String text, long longValue, int length2) {
    super(intValue, 129, null, null, text, longValue);
    this.length = length2;
  }

  public SymbolTable(int intValue, String text, String text2, int length2) {
    super(intValue, 12, null, text, text2, 0L);
    this.length = length2;
  }

  public SymbolTable(int intValue, int intValue2, long longValue, int length2) {
    super(intValue, intValue2, null, null, null, longValue);
    this.length = length2;
  }
}
