package com.doomsdayclient.lib.asm;

import com.doomsdayclient.exception.ClientAssertionError;
import com.doomsdayclient.exception.ClientIllegalArgumentException;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public class Frame {
  public Label label;
  private int[] ints;
  private int[] ints2;
  private int[] ints3;
  private int[] ints4;
  private short port;
  private short code;
  private int index;
  private int[] ints5;

  public Frame(Label label2) {
    this.label = label2;
  }

  public final void setFrame(Frame frame) {
    this.ints = frame.ints;
    this.ints2 = frame.ints2;
    this.port = 0;
    this.ints3 = frame.ints3;
    this.ints4 = frame.ints4;
    this.code = frame.code;
    this.index = frame.index;
    this.ints5 = frame.ints5;
  }

  public static int createInt(Symbol symbol, Object intValue) {
    if (intValue instanceof Integer) {
      return 4194304 | (Integer) intValue;
    } else if (intValue instanceof String) {
      String descriptor = Type.findType((String) intValue).readString();
      return createInt(symbol, descriptor, 0);
    } else {
      return 12582912 | symbol.createInt("", ((Label) intValue).index);
    }
  }

  public static int createInt(Symbol symbol, String text) {
    return 8388608 | symbol.findInt(text);
  }

  private static int createInt(Symbol symbol, String text, int intValue) {
    int count;
    if ((count = text.charAt(intValue)) == 86) {
      return 0;
    } else if (count == 90 || count == 67 || count == 66 || count == 83 || count == 73) {
      return 4194305;
    } else if (count == 70) {
      return 4194306;
    } else if (count == 74) {
      return 4194308;
    } else if (count == 68) {
      return 4194307;
    } else if (count == 76) {
      text = text.substring(intValue + 1, text.length() - 1);
      return 8388608 | symbol.findInt(text);
    } else if (count != 91) {
      throw new ClientIllegalArgumentException(
          new ProtectedStringBuilder(StringTable.STR_INVALID_DESCRIPTOR)
              .appendString(text.substring(intValue)));
    } else {
      count = intValue + 1;

      while (text.charAt(count) == '[') {
        count++;
      }

      char character;
      int intValue2;
      if ((character = text.charAt(count)) == 'Z') {
        intValue2 = 4194313;
      } else if (character == 'C') {
        intValue2 = 4194315;
      } else if (character == 'B') {
        intValue2 = 4194314;
      } else if (character == 'S') {
        intValue2 = 4194316;
      } else if (character == 'I') {
        intValue2 = 4194305;
      } else if (character == 'F') {
        intValue2 = 4194306;
      } else if (character == 'J') {
        intValue2 = 4194308;
      } else if (character == 'D') {
        intValue2 = 4194307;
      } else {
        if (character != 'L') {
          throw new ClientIllegalArgumentException(
              new ProtectedStringBuilder(StringTable.STR_INVALID_DESCRIPTOR_FRAGMENT)
                  .appendString(text.substring(count)));
        }

        text = text.substring(count + 1, text.length() - 1);
        intValue2 = 8388608 | symbol.findInt(text);
      }

      return count - intValue << 26 | intValue2;
    }
  }

  public final void applySymbol(Symbol symbol, int intValue, String text, int length) {
    this.ints = new int[length];
    this.ints2 = new int[0];
    int count = 0;
    if ((intValue & 8) == 0) {
      if ((intValue & 262144) == 0) {
        count = 1;
        this.ints[0] = 8388608 | symbol.findInt(symbol.getString());
      } else {
        count = 1;
        this.ints[0] = 4194310;
      }
    }

    Type[] typeArray;
    for (Type type : typeArray = Type.getTypeArray(text)) {
      intValue = createInt(symbol, type.readString(), 0);
      this.ints[count++] = intValue;
      if (intValue == 4194308 || intValue == 4194307) {
        this.ints[count++] = 4194304;
      }
    }

    while (count < length) {
      this.ints[count++] = 4194304;
    }
  }

  public final void applySymbol(
      Symbol symbol, int count, Object[] arguments, int count2, Object[] arguments2) {
    int intIndex = 0;

    for (int argumentIndex = 0; argumentIndex < count; argumentIndex++) {
      this.ints[intIndex++] = createInt(symbol, arguments[argumentIndex]);
      if (arguments[argumentIndex] == Opcodes.INTEGER5
          || arguments[argumentIndex] == Opcodes.INTEGER4) {
        this.ints[intIndex++] = 4194304;
      }
    }

    while (intIndex < this.ints.length) {
      this.ints[intIndex++] = 4194304;
    }

    int count3 = 0;

    for (int argumentIndex2 = 0; argumentIndex2 < count2; argumentIndex2++) {
      if (arguments2[argumentIndex2] == Opcodes.INTEGER5
          || arguments2[argumentIndex2] == Opcodes.INTEGER4) {
        count3++;
      }
    }

    this.ints2 = new int[count2 + count3];
    count = 0;

    for (int argumentIndex3 = 0; argumentIndex3 < count2; argumentIndex3++) {
      this.ints2[count++] = createInt(symbol, arguments2[argumentIndex3]);
      if (arguments2[argumentIndex3] == Opcodes.INTEGER5
          || arguments2[argumentIndex3] == Opcodes.INTEGER4) {
        this.ints2[count++] = 4194304;
      }
    }

    this.code = 0;
    this.index = 0;
  }

  public final int getInt() {
    return this.ints2.length;
  }

  private int getInt(int ints3Index) {
    if (this.ints3 != null && ints3Index < this.ints3.length) {
      int intValue;
      if ((intValue = this.ints3[ints3Index]) == 0) {
        intValue = this.ints3[ints3Index] = 16777216 | ints3Index;
      }

      return intValue;
    } else {
      return 16777216 | ints3Index;
    }
  }

  private static int createInt(int intValue, int intValue2) {
    return intValue >= intValue2 ? intValue : intValue2;
  }

  private void applyInt(int ints3Index, int intValue) {
    if (this.ints3 == null) {
      this.ints3 = new int[10];
    }

    int ints3Length = this.ints3.length;
    if (ints3Index >= ints3Length) {
      int[] ints32 = new int[createInt(ints3Index + 1, 2 * ints3Length)];
      System.arraycopy(this.ints3, 0, ints32, 0, ints3Length);
      this.ints3 = ints32;
    }

    this.ints3[ints3Index] = intValue;
  }

  private void setInt(int intValue) {
    if (this.ints4 == null) {
      this.ints4 = new int[10];
    }

    int ints4Length = this.ints4.length;
    if (this.code >= ints4Length) {
      int[] ints42 = new int[createInt(this.code + 1, 2 * ints4Length)];
      System.arraycopy(this.ints4, 0, ints42, 0, ints4Length);
      this.ints4 = ints42;
    }

    this.ints4[this.code++] = intValue;
    short labelLength;
    if ((labelLength = (short) (this.port + this.code)) > this.label.length) {
      this.label.length = labelLength;
    }
  }

  private void applySymbol(Symbol symbol, String text) {
    int intValue = text.charAt(0) == '(' ? Type.getInt(text) : 0;
    int intValue2;
    if ((intValue2 = createInt(symbol, text, intValue)) != 0) {
      this.setInt(intValue2);
      if (intValue2 == 4194308 || intValue2 == 4194307) {
        this.setInt(4194304);
      }
    }
  }

  private int readInt() {
    return this.code > 0 ? this.ints4[--this.code] : 20971520 | -(--this.port);
  }

  private void applyInt(int intValue) {
    if (this.code >= intValue) {
      this.code = (short) (this.code - intValue);
    } else {
      this.port = (short) (this.port - (intValue - this.code));
      this.code = 0;
    }
  }

  private void setString(String string) {
    char character;
    if ((character = string.charAt(0)) == '(') {
      this.applyInt((Type.findInt(string) >> 2) - 1);
    } else if (character != 'J' && character != 'D') {
      this.applyInt(1);
    } else {
      this.applyInt(2);
    }
  }

  private int createInt(Symbol symbol, int intValue) {
    if (intValue == 4194310 || (intValue & -4194304) == 12582912) {
      for (int ints5Index = 0; ints5Index < this.index; ints5Index++) {
        int intValue2;
        int intValue3 = (intValue2 = this.ints5[ints5Index]) & -67108864;
        int intValue4 = intValue2 & 62914560;
        int intIndex = intValue2 & 1048575;
        if (intValue4 == 16777216) {
          intValue2 = intValue3 + this.ints[intIndex];
        } else if (intValue4 == 20971520) {
          intValue2 = intValue3 + this.ints2[this.ints2.length - intIndex];
        }

        if (intValue == intValue2) {
          if (intValue == 4194310) {
            return 8388608 | symbol.findInt(symbol.getString());
          }

          return 8388608 | symbol.findInt(symbol.fromInt(intValue & 1048575).string3);
        }
      }
    }

    return intValue;
  }

  public void applyInt(
      int selector, int intValue, SignatureVisitor signatureVisitor, Symbol symbol) {
    switch (selector) {
      case 0:
      case 116:
      case 117:
      case 118:
      case 119:
      case 145:
      case 146:
      case 147:
      case 167:
      case 177:
        return;
      case 1:
        this.setInt(4194309);
        return;
      case 2:
      case 3:
      case 4:
      case 5:
      case 6:
      case 7:
      case 8:
      case 16:
      case 17:
      case 21:
        this.setInt(4194305);
        return;
      case 9:
      case 10:
      case 22:
        this.setInt(4194308);
        this.setInt(4194304);
        return;
      case 11:
      case 12:
      case 13:
      case 23:
        this.setInt(4194306);
        return;
      case 14:
      case 15:
      case 24:
        this.setInt(4194307);
        this.setInt(4194304);
        return;
      case 18:
        if (signatureVisitor.count == 3) {
          this.setInt(4194305);
          return;
        }

        if (signatureVisitor.count == 5) {
          this.setInt(4194308);
          this.setInt(4194304);
          return;
        }

        if (signatureVisitor.count == 4) {
          this.setInt(4194306);
          return;
        }

        if (signatureVisitor.count == 6) {
          this.setInt(4194307);
          this.setInt(4194304);
          return;
        }

        if (signatureVisitor.count == 7) {
          this.setInt(8388608 | symbol.findInt("java/lang/Class"));
          return;
        }

        if (signatureVisitor.count == 8) {
          this.setInt(8388608 | symbol.findInt("java/lang/String"));
          return;
        }

        if (signatureVisitor.count == 16) {
          this.setInt(8388608 | symbol.findInt("java/lang/invoke/MethodType"));
          return;
        }

        if (signatureVisitor.count == 15) {
          this.setInt(8388608 | symbol.findInt("java/lang/invoke/MethodHandle"));
          return;
        }

        if (signatureVisitor.count == 17) {
          this.applySymbol(symbol, signatureVisitor.string3);
          return;
        }

        throw new ClientAssertionError();
      case 19:
      case 20:
      case 26:
      case 27:
      case 28:
      case 29:
      case 30:
      case 31:
      case 32:
      case 33:
      case 34:
      case 35:
      case 36:
      case 37:
      case 38:
      case 39:
      case 40:
      case 41:
      case 42:
      case 43:
      case 44:
      case 45:
      case 59:
      case 60:
      case 61:
      case 62:
      case 63:
      case 64:
      case 65:
      case 66:
      case 67:
      case 68:
      case 69:
      case 70:
      case 71:
      case 72:
      case 73:
      case 74:
      case 75:
      case 76:
      case 77:
      case 78:
      case 196:
      default:
        throw new ClientIllegalArgumentException();
      case 25:
        this.setInt(this.getInt(intValue));
        return;
      case 46:
      case 51:
      case 52:
      case 53:
      case 96:
      case 100:
      case 104:
      case 108:
      case 112:
      case 120:
      case 122:
      case 124:
      case 126:
      case 128:
      case 130:
      case 136:
      case 142:
      case 149:
      case 150:
        this.applyInt(2);
        this.setInt(4194305);
        return;
      case 47:
      case 143:
        this.applyInt(2);
        this.setInt(4194308);
        this.setInt(4194304);
        return;
      case 48:
      case 98:
      case 102:
      case 106:
      case 110:
      case 114:
      case 137:
      case 144:
        this.applyInt(2);
        this.setInt(4194306);
        return;
      case 49:
      case 138:
        this.applyInt(2);
        this.setInt(4194307);
        this.setInt(4194304);
        return;
      case 50:
        this.applyInt(1);
        int intValue2 = this.readInt();
        this.setInt(intValue2 == 4194309 ? intValue2 : intValue2 + -67108864);
        return;
      case 54:
      case 56:
      case 58:
        int intValue3 = this.readInt();
        this.applyInt(intValue, intValue3);
        if (intValue <= 0) {
          break;
        }

        if ((selector = this.getInt(intValue - 1)) != 4194308 && selector != 4194307) {
          if ((selector & 62914560) != 16777216 && (selector & 62914560) != 20971520) {
            break;
          }

          this.applyInt(intValue - 1, selector | 1048576);
          return;
        }

        this.applyInt(intValue - 1, 4194304);
        return;
      case 55:
      case 57:
        this.applyInt(1);
        int intValue4 = this.readInt();
        this.applyInt(intValue, intValue4);
        this.applyInt(intValue + 1, 4194304);
        if (intValue <= 0) {
          break;
        }

        if ((selector = this.getInt(intValue - 1)) != 4194308 && selector != 4194307) {
          if ((selector & 62914560) != 16777216 && (selector & 62914560) != 20971520) {
            break;
          }

          this.applyInt(intValue - 1, selector | 1048576);
          return;
        }

        this.applyInt(intValue - 1, 4194304);
        return;
      case 79:
      case 81:
      case 83:
      case 84:
      case 85:
      case 86:
        this.applyInt(3);
        return;
      case 80:
      case 82:
        this.applyInt(4);
        return;
      case 87:
      case 153:
      case 154:
      case 155:
      case 156:
      case 157:
      case 158:
      case 170:
      case 171:
      case 172:
      case 174:
      case 176:
      case 191:
      case 194:
      case 195:
      case 198:
      case 199:
        this.applyInt(1);
        return;
      case 88:
      case 159:
      case 160:
      case 161:
      case 162:
      case 163:
      case 164:
      case 165:
      case 166:
      case 173:
      case 175:
        this.applyInt(2);
        return;
      case 89:
        int intValue5 = this.readInt();
        this.setInt(intValue5);
        this.setInt(intValue5);
        return;
      case 90:
        int intValue6 = this.readInt();
        selector = this.readInt();
        this.setInt(intValue6);
        this.setInt(selector);
        this.setInt(intValue6);
        return;
      case 91:
        int intValue7 = this.readInt();
        selector = this.readInt();
        intValue = this.readInt();
        this.setInt(intValue7);
        this.setInt(intValue);
        this.setInt(selector);
        this.setInt(intValue7);
        return;
      case 92:
        int intValue8 = this.readInt();
        selector = this.readInt();
        this.setInt(selector);
        this.setInt(intValue8);
        this.setInt(selector);
        this.setInt(intValue8);
        return;
      case 93:
        int intValue9 = this.readInt();
        selector = this.readInt();
        intValue = this.readInt();
        this.setInt(selector);
        this.setInt(intValue9);
        this.setInt(intValue);
        this.setInt(selector);
        this.setInt(intValue9);
        return;
      case 94:
        int intValue10 = this.readInt();
        selector = this.readInt();
        intValue = this.readInt();
        int intValue11 = this.readInt();
        this.setInt(selector);
        this.setInt(intValue10);
        this.setInt(intValue11);
        this.setInt(intValue);
        this.setInt(selector);
        this.setInt(intValue10);
        return;
      case 95:
        int intValue12 = this.readInt();
        selector = this.readInt();
        this.setInt(intValue12);
        this.setInt(selector);
        return;
      case 97:
      case 101:
      case 105:
      case 109:
      case 113:
      case 127:
      case 129:
      case 131:
        this.applyInt(4);
        this.setInt(4194308);
        this.setInt(4194304);
        return;
      case 99:
      case 103:
      case 107:
      case 111:
      case 115:
        this.applyInt(4);
        this.setInt(4194307);
        this.setInt(4194304);
        return;
      case 121:
      case 123:
      case 125:
        this.applyInt(3);
        this.setInt(4194308);
        this.setInt(4194304);
        return;
      case 132:
        this.applyInt(intValue, 4194305);
        return;
      case 133:
      case 140:
        this.applyInt(1);
        this.setInt(4194308);
        this.setInt(4194304);
        return;
      case 134:
        this.applyInt(1);
        this.setInt(4194306);
        return;
      case 135:
      case 141:
        this.applyInt(1);
        this.setInt(4194307);
        this.setInt(4194304);
        return;
      case 139:
      case 190:
      case 193:
        this.applyInt(1);
        this.setInt(4194305);
        return;
      case 148:
      case 151:
      case 152:
        this.applyInt(4);
        this.setInt(4194305);
        return;
      case 168:
      case 169:
        throw new ClientIllegalArgumentException(
            StringTable.STR_JSR_RET_ARE_NOT_SUPPORTED_WITH_COM);
      case 178:
        this.applySymbol(symbol, signatureVisitor.string3);
        return;
      case 179:
        this.setString(signatureVisitor.string3);
        return;
      case 180:
        this.applyInt(1);
        this.applySymbol(symbol, signatureVisitor.string3);
        return;
      case 181:
        this.setString(signatureVisitor.string3);
        this.readInt();
        return;
      case 182:
      case 183:
      case 184:
      case 185:
        this.setString(signatureVisitor.string3);
        if (selector != 184) {
          int ints5Length = this.readInt();
          if (selector == 183 && signatureVisitor.string2.charAt(0) == '<') {
            if (this.ints5 == null) {
              this.ints5 = new int[2];
            }

            ints5Length = this.ints5.length;
            if (this.index >= ints5Length) {
              int[] ints52 = new int[createInt(this.index + 1, 2 * ints5Length)];
              System.arraycopy(this.ints5, 0, ints52, 0, ints5Length);
              this.ints5 = ints52;
            }

            this.ints5[this.index++] = ints5Length;
          }
        }

        this.applySymbol(symbol, signatureVisitor.string3);
        return;
      case 186:
        this.setString(signatureVisitor.string3);
        this.applySymbol(symbol, signatureVisitor.string3);
        return;
      case 187:
        this.setInt(12582912 | symbol.createInt(signatureVisitor.string3, intValue));
        return;
      case 188:
        this.readInt();
        if (intValue == 4) {
          this.setInt(71303177);
          return;
        }

        if (intValue == 5) {
          this.setInt(71303179);
          return;
        }

        if (intValue == 8) {
          this.setInt(71303178);
          return;
        }

        if (intValue == 9) {
          this.setInt(71303180);
          return;
        }

        if (intValue == 10) {
          this.setInt(71303169);
          return;
        }

        if (intValue == 6) {
          this.setInt(71303170);
          return;
        }

        if (intValue == 7) {
          this.setInt(71303171);
          return;
        }

        if (intValue == 11) {
          this.setInt(71303172);
          return;
        }

        throw new ClientIllegalArgumentException();
      case 189:
        String string3 = signatureVisitor.string3;
        this.readInt();
        if (string3.charAt(0) == '[') {
          this.applySymbol(symbol, "[".concat(String.valueOf(string3)));
          return;
        }

        this.setInt(75497472 | symbol.findInt(string3));
        return;
      case 192:
        String string32 = signatureVisitor.string3;
        this.readInt();
        if (string32.charAt(0) == '[') {
          this.applySymbol(symbol, string32);
          return;
        }

        this.setInt(8388608 | symbol.findInt(string32));
        return;
      case 197:
        this.applyInt(intValue);
        this.applySymbol(symbol, signatureVisitor.string3);
        return;
    }
  }

  private int computeInt(int intValue, int intValue2) {
    int intValue3 = intValue & -67108864;
    int intValue4;
    if ((intValue4 = intValue & 62914560) == 16777216) {
      intValue2 = intValue3 + this.ints[intValue & 1048575];
      if ((intValue & 1048576) != 0 && (intValue2 == 4194308 || intValue2 == 4194307)) {
        intValue2 = 4194304;
      }

      return intValue2;
    } else if (intValue4 != 20971520) {
      return intValue;
    } else {
      intValue2 = intValue3 + this.ints2[intValue2 - (intValue & 1048575)];
      if ((intValue & 1048576) != 0 && (intValue2 == 4194308 || intValue2 == 4194307)) {
        intValue2 = 4194304;
      }

      return intValue2;
    }
  }

  public final boolean matchesSymbol(Symbol symbol, Frame frame, int intValue) {
    boolean flag = false;
    int length = this.ints.length;
    int ints2Length = this.ints2.length;
    if (frame.ints == null) {
      frame.ints = new int[length];
      flag = true;
    }

    for (int ints3Index = 0; ints3Index < length; ints3Index++) {
      int intValue2;
      int intValue3;
      if (this.ints3 != null
          && ints3Index < this.ints3.length
          && (intValue3 = this.ints3[ints3Index]) != 0) {
        intValue2 = this.computeInt(intValue3, ints2Length);
      } else {
        intValue2 = this.ints[ints3Index];
      }

      if (this.ints5 != null) {
        intValue2 = this.createInt(symbol, intValue2);
      }

      flag |= matchesSymbol(symbol, intValue2, frame.ints, ints3Index);
    }

    if (intValue <= 0) {
      int count = this.ints2.length + this.port;
      if (frame.ints2 == null) {
        frame.ints2 = new int[count + this.code];
        flag = true;
      }

      for (int ints2Index = 0; ints2Index < count; ints2Index++) {
        int intValue4 = this.ints2[ints2Index];
        if (this.ints5 != null) {
          intValue4 = this.createInt(symbol, intValue4);
        }

        flag |= matchesSymbol(symbol, intValue4, frame.ints2, ints2Index);
      }

      for (int ints4Index = 0; ints4Index < this.code; ints4Index++) {
        int intValue5 = this.ints4[ints4Index];
        intValue = this.computeInt(intValue5, ints2Length);
        if (this.ints5 != null) {
          intValue = this.createInt(symbol, intValue);
        }

        flag |= matchesSymbol(symbol, intValue, frame.ints2, count + ints4Index);
      }

      return flag;
    } else {
      for (int intIndex = 0; intIndex < length; intIndex++) {
        flag |= matchesSymbol(symbol, this.ints[intIndex], frame.ints, intIndex);
      }

      if (frame.ints2 == null) {
        frame.ints2 = new int[1];
        flag = true;
      }

      return (flag | matchesSymbol(symbol, intValue, frame.ints2, 0));
    }
  }

  private static boolean matchesSymbol(Symbol symbol, int total, int[] integers, int integerIndex) {
    int intValue;
    if ((intValue = integers[integerIndex]) == total) {
      return false;
    } else {
      int total2 = total;
      if ((total & 67108863) == 4194309) {
        if (intValue == 4194309) {
          return false;
        }

        total2 = 4194309;
      }

      if (intValue == 0) {
        integers[integerIndex] = total2;
        return true;
      } else {
        int intValue2;
        if ((intValue & -67108864) == 0 && (intValue & 62914560) != 8388608) {
          if (intValue == 4194309) {
            intValue2 =
                (total2 & -67108864) == 0 && (total2 & 62914560) != 8388608 ? 4194304 : total2;
          } else {
            intValue2 = 4194304;
          }
        } else {
          if (total2 == 4194309) {
            return false;
          }

          if ((total2 & -4194304) == (intValue & -4194304)) {
            if ((intValue & 62914560) == 8388608) {
              intValue2 =
                  total2 & -67108864
                      | 8388608
                      | symbol.createInt(total2 & 1048575, intValue & 1048575);
            } else {
              intValue2 =
                  -67108864 + (total2 & -67108864) | 8388608 | symbol.findInt("java/lang/Object");
            }
          } else if ((total2 & -67108864) == 0 && (total2 & 62914560) != 8388608) {
            intValue2 = 4194304;
          } else {
            if ((total = total2 & -67108864) != 0 && (total2 & 62914560) != 8388608) {
              total += -67108864;
            }

            if ((total2 = intValue & -67108864) != 0 && (intValue & 62914560) != 8388608) {
              total2 += -67108864;
            }

            intValue2 = findInt(total, total2) | 8388608 | symbol.findInt("java/lang/Object");
          }
        }

        if (intValue2 != intValue) {
          integers[integerIndex] = intValue2;
          return true;
        } else {
          return false;
        }
      }
    }
  }

  private static int findInt(int intValue, int intValue2) {
    return intValue <= intValue2 ? intValue : intValue2;
  }

  public final void setMethodWriter(MethodWriter methodWriter) {
    int[] ints6 = this.ints;
    int total = 0;
    int count = 0;
    int intIndex = 0;

    while (intIndex < ints6.length) {
      int intValue = ints6[intIndex];
      intIndex += intValue != 4194308 && intValue != 4194307 ? 1 : 2;
      if (intValue == 4194304) {
        count++;
      } else {
        total += count + 1;
        count = 0;
      }
    }

    int[] ints22 = this.ints2;
    count = 0;

    for (int ints2Index = 0; ints2Index < ints22.length; count++) {
      int intValue2 = ints22[ints2Index];
      ints2Index += intValue2 != 4194308 && intValue2 != 4194307 ? 1 : 2;
    }

    int count2 = methodWriter.createInt(this.label.index, total, count);
    intIndex = 0;

    while (total-- > 0) {

      int intValue3 = ints6[intIndex];
      intIndex += intValue3 != 4194308 && intValue3 != 4194307 ? 1 : 2;
      methodWriter.dispatch(count2++, intValue3);
    }
    intIndex = 0;

    while (count-- > 0) {

      int intValue4 = ints22[intIndex];
      intIndex += intValue4 != 4194308 && intValue4 != 4194307 ? 1 : 2;
      methodWriter.dispatch(count2++, intValue4);
    }
    methodWriter.refresh();
    return;
  }

  public static void applySymbol(Symbol symbol, int intValue, ByteVector byteVector) {
    int count;
    if ((count = (intValue & -67108864) >> 26) == 0) {
      int intValue2 = intValue & 1048575;
      if ((intValue = intValue & 62914560) == 4194304) {
        byteVector.appendInt(intValue2);
      } else if (intValue == 8388608) {
        byteVector
            .appendInt(7)
            .withInt(symbol.getSymbolTable(symbol.fromInt(intValue2).string3).index);
      } else if (intValue == 12582912) {
        byteVector.appendInt(8).withInt((int) symbol.fromInt(intValue2).address);
      } else {
        throw new ClientAssertionError();
      }
    } else {
      StringBuilder builder = new StringBuilder();

      while (count-- > 0) {

        builder.append('[');
      }
      if ((intValue & 62914560) == 8388608) {
        builder.append('L').append(symbol.fromInt(intValue & 1048575).string3).append(';');
      } else if ((intValue = intValue & 1048575) == 9) {
        builder.append('Z');
      } else if (intValue == 10) {
        builder.append('B');
      } else if (intValue == 11) {
        builder.append('C');
      } else if (intValue == 12) {
        builder.append('S');
      } else if (intValue == 1) {
        builder.append('I');
      } else if (intValue == 2) {
        builder.append('F');
      } else if (intValue == 4) {
        builder.append('J');
      } else {
        if (intValue != 3) {
          throw new ClientAssertionError();
        }

        builder.append('D');
      }

      byteVector.appendInt(7).withInt(symbol.getSymbolTable(builder.toString()).index);
      return;
    }
  }
}
