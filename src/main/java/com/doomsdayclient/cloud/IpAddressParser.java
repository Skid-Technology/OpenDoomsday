package com.doomsdayclient.cloud;

import com.doomsdayclient.bridge.CallMarker;
import com.doomsdayclient.exception.ClientIllegalArgumentException;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.platform.probe.ProbeUtil;
import com.doomsdayclient.text.HexCodec;
import com.doomsdayclient.text.NumberParser;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.memory.UnsafeMemory;

public final class IpAddressParser implements CallMarker {
  private static ProbeUtil probeUtil = new ProbeUtil();
  private byte[] bytes;
  private byte[] bytes2;
  private final int index;

  public IpAddressParser(byte[] bytes3) {
    this.bytes = bytes3;
    int index2;
    if (bytes3 == null) {
      index2 = 0;
    } else {
      int intValue = 1;

      for (byte byteValue : bytes3) {
        intValue = intValue * 31 + byteValue;
      }

      index2 = intValue;
    }

    this.index = index2;
    this.bytes2 = new byte[bytes3.length];
    probeUtil.setByteArray(this.bytes2);

    for (int byteIndex = 0; byteIndex < bytes3.length; byteIndex++) {
      bytes3[byteIndex] ^= this.bytes2[byteIndex];
    }
  }

  public final byte[] getByteArray() {
    byte[] byteValues = new byte[this.bytes.length];

    for (int byteIndex = 0; byteIndex < this.bytes.length; byteIndex++) {
      byteValues[byteIndex] = (byte) (this.bytes[byteIndex] ^ this.bytes2[byteIndex]);
    }

    return byteValues;
  }

  public static IpAddressParser getIpAddressParser(ProtectedString text) {
    if (text.getInt('.') <= 2) {
      if (text.getInt(':') > 1) {
        byte[] bytes3 = getByteArray(text);
        return new IpAddressParser(bytes3);
      } else {
        throw new ClientIllegalArgumentException(
            new ProtectedStringBuilder(StringTable.STR_NOT_IPV4_ADDRESS)
                .appendProtectedCharSeque(text));
      }
    } else {
      byte[] byteValues = new byte[4];
      ProtectedString[] protectedStringArray;
      if ((protectedStringArray = text.getProtectedStringArray('.')).length < 3) {
        throw new ClientIllegalArgumentException(
            new ProtectedStringBuilder(StringTable.STR_NOT_IPV4_ADDRESS)
                .appendProtectedCharSeque(text));
      } else {
        for (int protectedStringIndex = 0; protectedStringIndex < 4; protectedStringIndex++) {
          int byteValue;
          if ((byteValue = NumberParser.getInt(protectedStringArray[protectedStringIndex])) < 0
              || byteValue > 255) {
            throw new ClientIllegalArgumentException(
                new ProtectedStringBuilder(StringTable.STR_INVALID_IPV4_OCTET)
                    .appendInt(byteValue));
          }

          byteValues[protectedStringIndex] = (byte) byteValue;
        }

        return new IpAddressParser(byteValues);
      }
    }
  }

  private static byte[] getByteArray(ProtectedString text) {
    if ((text = text.build().append()).matchesChar('.')) {
      return findByteArray(text);
    } else {
      int intValue;
      if ((intValue = text.getInt(StringTable.STR_SYMBOL_740))
          != text.findInt(StringTable.STR_SYMBOL_740)) {
        throw new ClientIllegalArgumentException(StringTable.STR_MULTIPLE_IN_IPV6_ADDRESS);
      } else {
        byte[] byteValues = new byte[16];
        if (intValue >= 0) {
          applyProtectedString(text, byteValues, intValue);
        } else {
          applyProtectedString(text, byteValues);
        }

        return byteValues;
      }
    }
  }

  private static void applyProtectedString(ProtectedString text, byte[] bytes3) {
    ProtectedString[] protectedStringArray;
    if ((protectedStringArray = text.getProtectedStringArray(':')).length != 8) {
      throw new ClientIllegalArgumentException(StringTable.STR_IPV6_ADDRESS_MUST_HAVE_8_PARTS);
    } else {
      for (int protectedStringIndex = 0; protectedStringIndex < 8; protectedStringIndex++) {
        if (protectedStringArray[protectedStringIndex].isValid()) {
          throw new ClientIllegalArgumentException(StringTable.STR_EMPTY_SEGMENT_IN_IPV6_ADDRESS);
        }

        int byteValue;
        if ((byteValue = HexCodec.getInt(protectedStringArray[protectedStringIndex])) < 0
            || byteValue > 65535) {
          throw new ClientIllegalArgumentException(
              new ProtectedStringBuilder(StringTable.STR_INVALID_IPV6_SEGMENT_VALUE)
                  .appendProtectedCharSeque(protectedStringArray[protectedStringIndex]));
        }

        bytes3[protectedStringIndex << 1] = (byte) (byteValue >> 8);
        bytes3[(protectedStringIndex << 1) + 1] = (byte) byteValue;
      }
    }
  }

  private static void applyProtectedString(ProtectedString text, byte[] bytes3, int intValue) {
    ProtectedString text2 = text.append(0, intValue);
    text = text.withInt(intValue + 2);
    ProtectedString[] texts =
        text2.isValid() ? new ProtectedString[0] : text2.getProtectedStringArray(':');
    ProtectedString[] texts2 =
        text.isValid() ? new ProtectedString[0] : text.getProtectedStringArray(':');
    int intValue2;
    if ((intValue2 = texts.length + texts2.length) > 7) {
      throw new ClientIllegalArgumentException(StringTable.STR_TOO_MANY_SEGMENTS_IN_COMPRESSED_IP);
    } else {
      for (int textIndex = 0; textIndex < texts.length; textIndex++) {
        if (!texts[textIndex].isValid()) {
          int byteValue = HexCodec.getInt(texts[textIndex]);
          bytes3[textIndex << 1] = (byte) (byteValue >> 8);
          bytes3[(textIndex << 1) + 1] = (byte) byteValue;
        }
      }

      int difference = 8 - intValue2;

      for (int textIndex2 = 0; textIndex2 < texts2.length; textIndex2++) {
        if (!texts2[textIndex2].isValid()) {
          int byteValue2 = HexCodec.getInt(texts2[textIndex2]);
          int sum = texts.length + difference + textIndex2;
          bytes3[sum << 1] = (byte) (byteValue2 >> 8);
          bytes3[(sum << 1) + 1] = (byte) byteValue2;
        }
      }
    }
  }

  private static byte[] findByteArray(ProtectedString text) {
    ProtectedString text2;
    if (text.supportsProtectedString(StringTable.STR_FFFF)) {
      text2 = text.append(0, 7);
      text = text.withInt(7);
    } else {
      int intValue = text.parseInt(58);
      text2 = text.append(0, intValue + 1);
      text = text.withInt(intValue + 1);
    }

    ProtectedString[] protectedStringArray;
    if ((protectedStringArray = text.getProtectedStringArray('.')).length != 4) {
      throw new ClientIllegalArgumentException(StringTable.STR_INVALID_IPV4_PART_IN_IPV6_ADDRESS);
    } else {
      byte[] byteValues = new byte[16];
      WindowsEnvironmentKeys.applyByteArray(
          getByteArray(text2.isValid() ? StringTable.STR_SYMBOL_740 : text2), 0, byteValues, 0, 12);

      for (int protectedStringIndex = 0; protectedStringIndex < 4; protectedStringIndex++) {
        int byteValue;
        if ((byteValue = NumberParser.getInt(protectedStringArray[protectedStringIndex])) < 0
            || byteValue > 255) {
          throw new ClientIllegalArgumentException(
              new ProtectedStringBuilder(StringTable.STR_INVALID_IPV4_OCTET).appendInt(byteValue));
        }

        byteValues[protectedStringIndex + 12] = (byte) byteValue;
      }

      return byteValues;
    }
  }

  @Override
  public final ProtectedString getProtectedString() {
    byte[] bytes3;
    ProtectedString text;
    if ((bytes3 = this.getByteArray()).length == 4) {
      ProtectedStringBuilder builder;
      (builder = new ProtectedStringBuilder()).appendInt(bytes3[0] & 255);
      builder.appendChar('.');
      builder.appendInt(bytes3[1] & 255);
      builder.appendChar('.');
      builder.appendInt(bytes3[2] & 255);
      builder.appendChar('.');
      builder.appendInt(bytes3[3] & 255);
      text = builder.getProtectedString();
    } else {
      byte[] bytes4 = bytes3;
      int[] intValues = new int[8];

      for (int index2 = 0; index2 < 8; index2++) {
        intValues[index2] = (bytes4[index2 << 1] & 255) << 8 | bytes4[(index2 << 1) + 1] & 255;
      }

      int intValue = -1;
      int intValue2 = 0;
      int intValue3 = -1;
      int count = 0;

      for (int index3 = 0; index3 < 8; index3++) {
        if (intValues[index3] == 0) {
          if (intValue3 == -1) {
            intValue3 = index3;
            count = 1;
          } else {
            count++;
          }
        } else {
          if (count > intValue2) {
            intValue2 = count;
            intValue = intValue3;
          }

          intValue3 = -1;
          count = 0;
        }
      }

      if (count > intValue2) {
        intValue2 = count;
        intValue = intValue3;
      }

      if (intValue2 < 2) {
        intValue = -1;
        intValue2 = 0;
      }

      ProtectedStringBuilder builder2 = new ProtectedStringBuilder();

      for (int index4 = 0; index4 < 8; index4++) {
        if (index4 == intValue) {
          if (index4 == 0) {
            builder2.appendChar(':');
            builder2.appendChar(':');
          } else {
            builder2.appendChar(':');
          }

          index4 += intValue2 - 1;
        } else {
          if (index4 > 0 && index4 != intValue + intValue2) {
            builder2.appendChar(':');
          }

          if (index4 != intValue) {
            builder2.appendProtectedCharSeque(HexCodec.findProtectedString(intValues[index4]));
          }
        }
      }

      text =
          intValue == 0 && intValue2 == 8
              ? StringTable.STR_SYMBOL_740
              : builder2.getProtectedString();
    }

    UnsafeMemory.setByteArray(bytes3);
    return text;
  }

  @Override
  public final void setProtectedStringBui(ProtectedStringBuilder protectedStringBui) {
    protectedStringBui.appendProtectedCharSeque(this.getProtectedString());
  }

  @Override
  public final int hashCode() {
    return this.index;
  }

  @Override
  public final boolean equals(Object other2) {
    if (this == other2) {
      return true;
    } else if (other2 == null) {
      return false;
    } else if (this.getClass() != other2.getClass()) {
      return false;
    } else {
      IpAddressParser other = (IpAddressParser) other2;
      if (this.index != other.index) {
        return false;
      } else if (this.bytes.length != other.bytes.length) {
        return false;
      } else {
        for (int byteIndex = 0; byteIndex < this.bytes.length; byteIndex++) {
          int intValue = this.bytes[byteIndex] ^ this.bytes2[byteIndex];
          int intValue2 = other.bytes[byteIndex] ^ other.bytes2[byteIndex];
          if (intValue != intValue2) {
            return false;
          }
        }

        return true;
      }
    }
  }
}
