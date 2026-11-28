package com.doomsdayclient.jvm;

import com.doomsdayclient.jvm.classfile.ConstantPoolReconstructor;
import com.doomsdayclient.jvm.classfile.ConstantPoolWriter;

public final class VmStringTable {
  private ConstantPoolReconstructor constantPoolReconstructor;
  private ConstantPoolWriter constantPoolWriter;
  private byte[] bytes;

  public VmStringTable(ConstantPoolReconstructor constantPoolReconstructor2, byte[] bytes2) {
    this.constantPoolReconstructor = constantPoolReconstructor2;
    this.constantPoolWriter = constantPoolReconstructor2.readConstantPoolWriter();
    this.bytes = bytes2;
  }

  private static void applyByteArray(byte[] bytes2, int byteIndex, short byteValue) {
    bytes2[byteIndex] = (byte) (byteValue >> 8);
    bytes2[byteIndex + 1] = (byte) byteValue;
  }

  public final void execute() {
    int byteIndex = 0;

    while (byteIndex < this.bytes.length) {
      int intValue;
      int selector = BytecodeDisassembler.findInt(intValue = this.bytes[byteIndex] & 255);
      this.bytes[byteIndex] = (byte) (0xFF & selector);
      switch (selector) {
        case 18:
          if (intValue != selector) {
            short byteValue = (short) (this.bytes[byteIndex + 1] & 255);
            byteValue =
                (short) this.constantPoolReconstructor.getFieldAttributeWrit().readInt(byteValue);
            this.bytes[byteIndex + 1] = (byte) byteValue;
          }
          break;
        case 19:
          if (intValue != selector) {
            short shortValue = (short) computeInt(this.bytes, byteIndex + 1);
            shortValue =
                (short) this.constantPoolReconstructor.getFieldAttributeWrit().readInt(shortValue);
            applyByteArray(this.bytes, byteIndex + 1, shortValue);
          }
          break;
        case 178:
        case 179:
        case 180:
        case 181:
        case 182:
        case 183:
        case 184:
        case 185:
          short shortValue2;
          if (this.constantPoolWriter == null) {
            shortValue2 = (short) createInt(this.bytes, byteIndex + 1);
          } else {
            shortValue2 = (short) computeInt(this.bytes, byteIndex + 1);
            shortValue2 =
                (short) this.constantPoolWriter.getMethodBytecodeRewr(shortValue2).getInt();
          }

          applyByteArray(this.bytes, byteIndex + 1, shortValue2);
          break;
        case 186:
          int shortValue3;
          if (this.constantPoolWriter == null) {
            shortValue3 = (short) createInt(this.bytes, byteIndex + 1);
          } else if (this.constantPoolReconstructor.isActive()) {
            shortValue3 = findInt(this.bytes, byteIndex + 1);
            shortValue3 =
                (short) this.constantPoolWriter.readConstantPoolPatche(~shortValue3).getInt();
          } else {
            short shortValue4 = (short) findInt(this.bytes, byteIndex + 1);
            shortValue3 =
                (short) this.constantPoolWriter.getMethodBytecodeRewr(~shortValue4).getInt();
          }

          applyByteArray(this.bytes, byteIndex + 1, (short) shortValue3);
          applyByteArray(this.bytes, byteIndex + 3, (short) 0);
      }

      if ((selector = BytecodeDisassembler.getInt(selector)) <= 0) {
        selector = BytecodeDisassembler.computeInt(this.bytes, byteIndex);
      }

      byteIndex += selector;
    }
  }

  private static int createInt(byte[] bytes2, int byteIndex) {
    return 0 + ((bytes2[byteIndex] & 0xFF) << 8) + (bytes2[byteIndex + 1] & 0xFF);
  }

  private static int computeInt(byte[] bytes2, int byteIndex) {
    return 0 + ((bytes2[byteIndex + 1] & 0xFF) << 8) + (bytes2[byteIndex] & 0xFF);
  }

  private static int findInt(byte[] bytes2, int byteIndex) {
    return 0
        + ((bytes2[byteIndex + 3] & 0xFF) << 24)
        + ((bytes2[byteIndex + 2] & 0xFF) << 16)
        + ((bytes2[byteIndex + 1] & 0xFF) << 8)
        + (bytes2[byteIndex] & 0xFF);
  }
}
