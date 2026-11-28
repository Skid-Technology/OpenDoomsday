package com.doomsdayclient.jvm;

public final class CompressedOopDecoder {
  private int index;

  static {
    new CompressedOopDecoder(4);
    new CompressedOopDecoder(5);
    new CompressedOopDecoder(6);
    new CompressedOopDecoder(7);
    new CompressedOopDecoder(8);
    new CompressedOopDecoder(9);
    new CompressedOopDecoder(10);
    new CompressedOopDecoder(11);
    new CompressedOopDecoder(12);
    new CompressedOopDecoder(13);
    new CompressedOopDecoder(14);
    new CompressedOopDecoder(15);
    new CompressedOopDecoder(16);
    new CompressedOopDecoder(99);
  }

  public static int getInt() {
    return 5;
  }

  public static int readInt() {
    return 6;
  }

  public static int buildInt() {
    return 7;
  }

  public static int createInt() {
    return 8;
  }

  public static int computeInt() {
    return 9;
  }

  public static int getInt2() {
    return 10;
  }

  public static int getInt3() {
    return 11;
  }

  public static int getInt4() {
    return 12;
  }

  public static int getInt5() {
    return 14;
  }

  public static int getInt6() {
    return 99;
  }

  private CompressedOopDecoder(int index2) {
    this.index = index2;
  }
}
