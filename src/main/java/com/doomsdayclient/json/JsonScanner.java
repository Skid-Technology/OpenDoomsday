package com.doomsdayclient.json;

import com.doomsdayclient.exception.ClientError;
import com.doomsdayclient.text.NumberParser;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.ProtectedStringWriter;
import com.doomsdayclient.text.StringTable;
import java.util.Arrays;

public final class JsonScanner {
  private static final int[] INTS = new int[] {0, 0, 1, 1};
  private static final char[] CHARS;
  private static final char[] CHARS2;
  private static final int[] INTS2;
  private static final char[] CHARS3;
  private static final int[] INTS3;
  private static final int[] INTS4;
  private static final ProtectedString[] PROTECTED_STRINGS;
  private static final char[] CHARS4;
  private static final int[] INTS5;
  private ProtectedStringWriter protectedStringWriter;
  private int index;
  private int count = 0;
  private char[] chars = new char[16384];
  private int size;
  private int length;
  private int capacity;
  private int offset;
  private int delay;
  private int ticks;
  private int color;
  private boolean enabled = true;
  private boolean active;
  private ProtectedStringBuilder protectedStringBuilder = new ProtectedStringBuilder();

  static {
    char[] characters =
        new char[] {
          '\t', '\u0000', '\u0001', '\u0007', '\u0001', '\u0007', '\u0002', '\u0000', '\u0001',
          '\u0007', '\u0012', '\u0000', '\u0001', '\u0007', '\u0001', '\u0000', '\u0001', '\t',
          '\b', '\u0000', '\u0001', '\u0006', '\u0001', '\u0019', '\u0001', '\u0002', '\u0001',
          '\u0004', '\u0001', '\n', '\n', '\u0003', '\u0001', '\u001a', '\u0006', '\u0000',
          '\u0004', '\u0001', '\u0001', '\u0005', '\u0001', '\u0001', '\u0014', '\u0000', '\u0001',
          '\u0017', '\u0001', '\b', '\u0001', '\u0018', '\u0003', '\u0000', '\u0001', '\u0012',
          '\u0001', '\u000b', '\u0002', '\u0001', '\u0001', '\u0011', '\u0001', '\f', '\u0005',
          '\u0000', '\u0001', '\u0013', '\u0001', '\u0000', '\u0001', '\r', '\u0003', '\u0000',
          '\u0001', '\u000e', '\u0001', '\u0014', '\u0001', '\u000f', '\u0001', '\u0010', '\u0005',
          '\u0000', '\u0001', '\u0015', '\u0001', '\u0000', '\u0001', '\u0016', 'ﾂ', '\u0000'
        };
    char[] chars2 = new char[65536];
    int count2 = 0;
    int count3 = 0;

    while (count2 < 90) {
      int count4 = characters[count2++];
      char character = characters[count2++];

      while (count4-- > 0) {
        chars2[count3++] = character;
      }
    }

    CHARS = chars2;
    CHARS2 =
        new char[] {
          '\u0002', '\u0000', '\u0002', '\u0001', '\u0001', '\u0002', '\u0001', '\u0003', '\u0001',
          '\u0004', '\u0003', '\u0001', '\u0001', '\u0005', '\u0001', '\u0006', '\u0001', '\u0007',
          '\u0001', '\b', '\u0001', '\t', '\u0001', '\n', '\u0001', '\u000b', '\u0001', '\f',
          '\u0001', '\r', '\u0005', '\u0000', '\u0001', '\f', '\u0001', '\u000e', '\u0001',
          '\u000f', '\u0001', '\u0010', '\u0001', '\u0011', '\u0001', '\u0012', '\u0001', '\u0013',
          '\u0001', '\u0014', '\u0001', '\u0000', '\u0001', '\u0015', '\u0001', '\u0000', '\u0001',
          '\u0015', '\u0004', '\u0000', '\u0001', '\u0016', '\u0001', '\u0017', '\u0002', '\u0000',
          '\u0001', '\u0018'
        };
    int[] ints2 = new int[45];
    int[] integers = ints2;
    chars2 = CHARS2;
    int count5 = 0;
    int count6 = 0;
    count2 = chars2.length;

    while (count5 < count2) {
      int count7 = chars2[count5++];
      char character2 = chars2[count5++];

      while (count7-- > 0) {
        integers[count6++] = character2;
      }
    }

    INTS2 = ints2;
    CHARS3 =
        new char[] {
          '\u0000', '\u0000', '\u0000', '\u001b', '\u0000', '6', '\u0000', 'Q', '\u0000', 'l',
          '\u0000', '\u0087', '\u0000', '6', '\u0000', '¢', '\u0000', '½', '\u0000', 'Ø', '\u0000',
          '6', '\u0000', '6', '\u0000', '6', '\u0000', '6', '\u0000', '6', '\u0000', '6', '\u0000',
          'ó', '\u0000', 'Ď', '\u0000', '6', '\u0000', 'ĩ', '\u0000', 'ń', '\u0000', 'ş', '\u0000',
          'ź', '\u0000', 'ƕ', '\u0000', '6', '\u0000', '6', '\u0000', '6', '\u0000', '6', '\u0000',
          '6', '\u0000', '6', '\u0000', '6', '\u0000', '6', '\u0000', 'ư', '\u0000', 'ǋ', '\u0000',
          'Ǧ', '\u0000', 'Ǧ', '\u0000', 'ȁ', '\u0000', 'Ȝ', '\u0000', 'ȷ', '\u0000', 'ɒ', '\u0000',
          '6', '\u0000', '6', '\u0000', 'ɭ', '\u0000', 'ʈ', '\u0000', '6'
        };
    int[] ints3 = new int[45];
    int[] integers2 = ints3;
    chars2 = CHARS3;
    count5 = 0;
    count6 = 0;
    count2 = chars2.length;

    while (count5 < count2) {
      int intValue = chars2[count5++] << 16;
      integers2[count6++] = intValue | chars2[count5++];
    }

    INTS3 = ints3;
    INTS4 =
        new int[] {
          2, 2, 3, 4, 2, 2, 2, 5, 2, 6, 2, 2, 7, 8, 2, 9, 2, 2, 2, 2, 2, 10, 11, 12, 13, 14, 15, 16,
          16, 16, 16, 16, 16, 16, 16, 17, 18, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16,
          16, 16, 16, 16, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
          -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 4, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
          -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 4, 19, 20, -1, -1, -1, -1,
          -1, -1, -1, -1, -1, -1, -1, 20, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
          -1, -1, 5, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
          -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 21, -1, -1, -1, -1,
          -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 22, -1,
          -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
          -1, 23, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 16, 16, 16, 16, 16, 16, 16, 16,
          -1, -1, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, -1, -1, -1,
          -1, -1, -1, -1, -1, 24, 25, 26, 27, 28, 29, 30, 31, 32, -1, -1, -1, -1, -1, -1, -1, -1,
          -1, -1, -1, -1, -1, 33, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
          -1, -1, -1, -1, -1, -1, -1, -1, -1, 34, 35, -1, -1, 34, -1, -1, -1, -1, -1, -1, -1, -1,
          -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
          -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
          -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 37, -1, -1, -1, -1, -1, -1, -1,
          -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 38, -1, -1, -1, -1, -1,
          -1, -1, -1, -1, -1, -1, 39, -1, 39, -1, 39, -1, -1, -1, -1, -1, 39, 39, -1, -1, -1, -1,
          39, 39, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 33, -1, 20, -1, -1, -1, -1, -1, -1,
          -1, -1, -1, -1, -1, 20, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 35, -1, -1, -1,
          -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
          -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 38, -1, -1, -1,
          -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
          40, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
          -1, -1, -1, 41, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 42, -1, 42, -1, 42, -1, -1, -1,
          -1, -1, 42, 42, -1, -1, -1, -1, 42, 42, -1, -1, -1, -1, -1, -1, -1, -1, -1, 43, -1, 43,
          -1, 43, -1, -1, -1, -1, -1, 43, 43, -1, -1, -1, -1, 43, 43, -1, -1, -1, -1, -1, -1, -1,
          -1, -1, 44, -1, 44, -1, 44, -1, -1, -1, -1, -1, 44, 44, -1, -1, -1, -1, 44, 44, -1, -1,
          -1, -1, -1, -1, -1, -1
        };
    PROTECTED_STRINGS =
        new ProtectedString[] {
          StringTable.STR_UNKOWN_INTERNAL_SCANNER_ERROR,
          StringTable.STR_ERROR_COULD_NOT_MATCH_INPUT,
          StringTable.STR_ERROR_PUSHBACK_VALUE_WAS_TOO_LARGE
        };
    CHARS4 =
        new char[] {
          '\u0002', '\u0000', '\u0001', '\t', '\u0003', '\u0001', '\u0001', '\t', '\u0003',
          '\u0001', '\u0006', '\t', '\u0002', '\u0001', '\u0001', '\t', '\u0005', '\u0000', '\b',
          '\t', '\u0001', '\u0000', '\u0001', '\u0001', '\u0001', '\u0000', '\u0001', '\u0001',
          '\u0004', '\u0000', '\u0002', '\t', '\u0002', '\u0000', '\u0001', '\t'
        };
    int[] ints5 = new int[45];
    int[] integers3 = ints5;
    chars2 = CHARS4;
    count5 = 0;
    count6 = 0;
    count2 = chars2.length;

    while (count5 < count2) {
      int count8 = chars2[count5++];
      char character3 = chars2[count5++];

      while (count8-- > 0) {
        integers3[count6++] = character3;
      }
    }

    INTS5 = ints5;
  }

  public final int getTicks() {
    return this.ticks;
  }

  public JsonScanner() {
    this.protectedStringWriter = null;
  }

  public final void setProtectedStringWri(ProtectedStringWriter protectedStringWriter2) {
    this.protectedStringWriter = protectedStringWriter2;
    this.enabled = true;
    this.active = false;
    this.offset = this.capacity = 0;
    this.length = this.size = 0;
    this.delay = this.ticks = this.color = 0;
    this.count = 0;
    Arrays.fill(this.chars, '\u0000');
  }

  private ProtectedString getProtectedString() {
    return new ProtectedString(this.chars, this.capacity, this.size - this.capacity);
  }

  public final JsonToken getJsonToken() {
    int offset2 = this.offset;
    char[] chars2 = this.chars;
    char[] chars4 = CHARS;
    int[] ints4 = INTS4;
    int[] ints3 = INTS3;
    int[] ints5 = INTS5;

    while (true) {
      int size2 = this.size;
      this.ticks = this.ticks + (size2 - this.capacity);
      int iNTS2Index = -1;
      int length2 = this.length = this.capacity = size2;
      this.index = INTS[this.count];

      int cHARSIndex;
      while (true) {
        if (length2 >= offset2) {
          if (this.active) {
            cHARSIndex = -1;
            break;
          }

          this.length = length2;
          this.size = size2;
          if (this.capacity > 0) {
            System.arraycopy(this.chars, this.capacity, this.chars, 0, this.offset - this.capacity);
            this.offset = this.offset - this.capacity;
            this.length = this.length - this.capacity;
            this.size = this.size - this.capacity;
            this.capacity = 0;
          }

          if (this.length >= this.chars.length) {
            char[] chars3 = new char[this.length << 1];
            System.arraycopy(this.chars, 0, chars3, 0, this.chars.length);
            Arrays.fill(this.chars, '\u0000');
            this.chars = chars3;
          }

          byte tokenFlag;
          if ((length2 =
                  this.protectedStringWriter.createInt(
                      this.chars, this.offset, this.chars.length - this.offset))
              > 0) {
            this.offset += length2;
            tokenFlag = 0;
          } else if (length2 == 0 && (length2 = this.protectedStringWriter.getInt()) != -1) {
            this.chars[this.offset++] = (char) length2;
            tokenFlag = 0;
          } else {
            tokenFlag = 1;
          }

          byte tokenFlag2 = tokenFlag;
          length2 = this.length;
          size2 = this.size;
          chars2 = this.chars;
          offset2 = this.offset;
          if (tokenFlag2 != 0) {
            cHARSIndex = -1;
            break;
          }
        }

        cHARSIndex = chars2[length2++];
        int index2;
        if ((index2 = ints4[ints3[this.index] + chars4[cHARSIndex]]) == -1) {
          break;
        }

        this.index = index2;
        if (((index2 = ints5[this.index]) & 1) == 1) {
          iNTS2Index = this.index;
          size2 = length2;
          if ((index2 & 8) == 8) {
            break;
          }
        }
      }

      this.size = size2;
      switch (iNTS2Index < 0 ? iNTS2Index : INTS2[iNTS2Index]) {
        case 1:
          throw new JsonParseException(this.ticks, 0, new Character(this.chars[this.capacity]));
        case 2:
          Long longValue = NumberParser.getLong(this.getProtectedString());
          return new JsonToken(0, longValue);
        case 3:
        case 25:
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
        case 46:
        case 47:
        case 48:
          break;
        case 4:
          this.protectedStringBuilder = null;
          this.protectedStringBuilder = new ProtectedStringBuilder();
          this.count = 2;
          break;
        case 5:
          return new JsonToken(1, null);
        case 6:
          return new JsonToken(2, null);
        case 7:
          return new JsonToken(3, null);
        case 8:
          return new JsonToken(4, null);
        case 9:
          return new JsonToken(5, null);
        case 10:
          return new JsonToken(6, null);
        case 11:
          this.protectedStringBuilder.appendProtectedCharSeque(this.getProtectedString());
          break;
        case 12:
          this.protectedStringBuilder.appendChar('\\');
          break;
        case 13:
          this.count = 0;
          return new JsonToken(0, this.protectedStringBuilder.getProtectedString());
        case 14:
          this.protectedStringBuilder.appendChar('"');
          break;
        case 15:
          this.protectedStringBuilder.appendChar('/');
          break;
        case 16:
          this.protectedStringBuilder.appendChar('\b');
          break;
        case 17:
          this.protectedStringBuilder.appendChar('\f');
          break;
        case 18:
          this.protectedStringBuilder.appendChar('\n');
          break;
        case 19:
          this.protectedStringBuilder.appendChar('\r');
          break;
        case 20:
          this.protectedStringBuilder.appendChar('\t');
          break;
        case 21:
          Double doubleValue = NumberParser.getDouble(this.getProtectedString());
          return new JsonToken(0, doubleValue);
        case 22:
          return new JsonToken(0, null);
        case 23:
          Boolean flag = Boolean.valueOf(this.getProtectedString().readString());
          return new JsonToken(0, flag);
        case 24:
          try {
            ProtectedString text;
            int character =
                NumberParser.createInt(text = this.getProtectedString(), 2, text.getInt());
            this.protectedStringBuilder.appendChar((char) character);
            break;
          } catch (Exception exception) {
            throw new JsonParseException(this.ticks, 2, exception);
          }
        default:
          if (cHARSIndex == -1 && this.capacity == this.length) {
            this.active = true;
            return null;
          }

          ProtectedString text2;
          try {
            text2 = PROTECTED_STRINGS[1];
          } catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
            text2 = PROTECTED_STRINGS[0];
          }

          throw new ClientError(text2);
      }
    }
  }
}
