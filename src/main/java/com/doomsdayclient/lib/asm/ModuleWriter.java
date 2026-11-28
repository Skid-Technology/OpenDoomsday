package com.doomsdayclient.lib.asm;

public final class ModuleWriter extends ModuleVisitor {
  private final Symbol symbol;
  private final int index;
  private final int count;
  private final int size;
  private int length;
  private final ByteVector byteVector;
  private int capacity;
  private final ByteVector byteVector2;
  private int offset;
  private final ByteVector byteVector3;
  private int delay;
  private final ByteVector byteVector4;
  private int ticks;
  private final ByteVector byteVector5;
  private int color;
  private final ByteVector byteVector6;
  private int width;

  public ModuleWriter(Symbol symbol2, int index2, int count2, int size2) {
    super((byte) 0);
    this.symbol = symbol2;
    this.index = index2;
    this.count = count2;
    this.size = size2;
    this.byteVector = new ByteVector();
    this.byteVector2 = new ByteVector();
    this.byteVector3 = new ByteVector();
    this.byteVector4 = new ByteVector();
    this.byteVector5 = new ByteVector();
    this.byteVector6 = new ByteVector();
  }

  @Override
  public final void setString(String string) {
    this.width = this.symbol.getSymbolTable(string).index;
  }

  @Override
  public final void applyString(String text) {
    this.byteVector6.withInt(this.symbol.fromString(text).index);
    this.color++;
  }

  @Override
  public final void applyString(String text, int intValue, String text2) {
    this.byteVector
        .withInt(this.symbol.findSymbolTable(text).index)
        .withInt(intValue)
        .withInt(text2 == null ? 0 : this.symbol.getInt(text2));
    this.length++;
  }

  @Override
  public final void applyString(String text, int intValue, String... strings) {
    this.byteVector2.withInt(this.symbol.fromString(text).index).withInt(intValue);
    if (strings == null) {
      this.byteVector2.withInt(0);
    } else {
      this.byteVector2.withInt(strings.length);

      for (String text2 : strings) {
        this.byteVector2.withInt(this.symbol.findSymbolTable(text2).index);
      }
    }

    this.capacity++;
  }

  @Override
  public final void updateString(String text, int intValue, String... strings) {
    this.byteVector3.withInt(this.symbol.fromString(text).index).withInt(intValue);
    if (strings == null) {
      this.byteVector3.withInt(0);
    } else {
      this.byteVector3.withInt(strings.length);

      for (String text2 : strings) {
        this.byteVector3.withInt(this.symbol.findSymbolTable(text2).index);
      }
    }

    this.offset++;
  }

  @Override
  public final void onString(String text) {
    this.byteVector4.withInt(this.symbol.getSymbolTable(text).index);
    this.delay++;
  }

  @Override
  public final void applyString(String text, String... strings) {
    this.byteVector5.withInt(this.symbol.getSymbolTable(text).index);
    this.byteVector5.withInt(strings.length);

    for (String text2 : strings) {
      this.byteVector5.withInt(this.symbol.getSymbolTable(text2).index);
    }

    this.ticks++;
  }

  public final int getInt() {
    return 1 + (this.color > 0 ? 1 : 0) + (this.width > 0 ? 1 : 0);
  }

  public final int readInt() {
    this.symbol.getInt(Constants.getString3());
    int total =
        22
            + this.byteVector.index
            + this.byteVector2.index
            + this.byteVector3.index
            + this.byteVector4.index
            + this.byteVector5.index;
    if (this.color > 0) {
      this.symbol.getInt(Constants.getString2());
      total += 8 + this.byteVector6.index;
    }

    if (this.width > 0) {
      this.symbol.getInt(Constants.computeString());
      total += 8;
    }

    return total;
  }

  public final void setByteVector(ByteVector byteVector7) {
    int sum =
        16
            + this.byteVector.index
            + this.byteVector2.index
            + this.byteVector3.index
            + this.byteVector4.index
            + this.byteVector5.index;
    byteVector7
        .withInt(this.symbol.getInt(Constants.getString3()))
        .appendInt2(sum)
        .withInt(this.index)
        .withInt(this.count)
        .withInt(this.size)
        .withInt(this.length)
        .append(this.byteVector.bytes, 0, this.byteVector.index)
        .withInt(this.capacity)
        .append(this.byteVector2.bytes, 0, this.byteVector2.index)
        .withInt(this.offset)
        .append(this.byteVector3.bytes, 0, this.byteVector3.index)
        .withInt(this.delay)
        .append(this.byteVector4.bytes, 0, this.byteVector4.index)
        .withInt(this.ticks)
        .append(this.byteVector5.bytes, 0, this.byteVector5.index);
    if (this.color > 0) {
      byteVector7
          .withInt(this.symbol.getInt(Constants.getString2()))
          .appendInt2(2 + this.byteVector6.index)
          .withInt(this.color)
          .append(this.byteVector6.bytes, 0, this.byteVector6.index);
    }

    if (this.width > 0) {
      byteVector7
          .withInt(this.symbol.getInt(Constants.computeString()))
          .appendInt2(2)
          .withInt(this.width);
    }
  }
}
