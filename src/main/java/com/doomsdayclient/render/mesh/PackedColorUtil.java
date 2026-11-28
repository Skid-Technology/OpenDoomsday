package com.doomsdayclient.render.mesh;

public class PackedColorUtil {
  public final byte kind;
  public final byte tag;
  public final byte opcode;
  public final byte flags;
  public final int index;
  private int count;
  public final int size;
  private Integer integer;
  private final float x;
  private final float y;
  private final float z;
  private final float width;

  static {
    new PackedColorUtil(255, 255, 255, (byte) 0);
    new PackedColorUtil(255, 0, 0, (byte) 0);
    new PackedColorUtil(77, 77, 77, (byte) 0);
  }

  public PackedColorUtil(int intValue, int intValue2, int intValue3) {
    this(intValue, intValue2, intValue3, (byte) 0);
  }

  private PackedColorUtil(int kind2, int tag2, int opcode2, byte byteValue) {
    this.kind = (byte) kind2;
    this.tag = (byte) tag2;
    this.opcode = (byte) opcode2;
    this.flags = -1;
    this.count = (kind2 & 0xFF) << 24 | (tag2 & 0xFF) << 16 | (opcode2 & 0xFF) << 8 | 0xFF;
    this.size = 0xFF000000 | (opcode2 & 0xFF) << 16 | (tag2 & 0xFF) << 8 | kind2 & 0xFF;
    this.index = 0xFF000000 | (kind2 & 0xFF) << 16 | (tag2 & 0xFF) << 8 | opcode2 & 0xFF;
    this.integer = this.index;
    this.width = 255.0F / 255.0F;
    this.x = kind2 / 255.0F;
    this.y = tag2 / 255.0F;
    this.z = opcode2 / 255.0F;
  }
}
