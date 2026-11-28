package com.doomsdayclient.text;

import com.doomsdayclient.exception.ClientNumberFormatException;
import com.doomsdayclient.util.math.MathHelper;

public final class NumberParser {
  public static int getInt(String text) {
    int end = text.length();
    int cursor = 0;
    boolean negative = false;
    if (end == 0) {
      throw new ClientNumberFormatException(text.toString());
    }
    char digit = text.charAt(0);
    if (digit < '0' || digit > '9') {
      negative = digit == '-';
      if (!negative) {
        throw new ClientNumberFormatException(text.toString());
      }
      cursor = 1;
      if (cursor == end || (digit = text.charAt(cursor)) < '0' || digit > '9') {
        throw new ClientNumberFormatException(text.toString());
      }
    }
    int result = 0;
    do {
      result += '0' - digit;
      cursor++;
      if (cursor != end) {
        if ((digit = text.charAt(cursor)) < '0' || digit > '9') {
          throw new ClientNumberFormatException(text.toString());
        }
        if (result < -214748364) {
          throw new ClientNumberFormatException(text.toString());
        }
        result *= 10;
      }
    } while (cursor != end);
    return negative ? result : -result;
  }

  public static int getInt(ProtectedCharSequence text) {
    return computeInt(text, 0, text.getInt());
  }

  public static int createInt(ProtectedCharSequence text, int intValue, int intValue2) {
    if (text == null) {
      throw new ClientNumberFormatException(StringTable.STR_NULL3);
    } else {
      int intValue3 = 0;
      byte byteValue = 0;
      int count = intValue;
      int minValue = -2147483647;
      if (intValue2 <= 0) {
        throw new ClientNumberFormatException(text.readString());
      } else {
        int intValue4;
        if ((intValue4 = text.getChar(intValue)) < 48) {
          if (intValue4 == 45) {
            byteValue = 1;
            minValue = Integer.MIN_VALUE;
          } else if (intValue4 != 43) {
            throw new ClientNumberFormatException(text.readString());
          }

          if (intValue2 == 1) {
            throw new ClientNumberFormatException(text.readString());
          }

          count++;
        }

        intValue4 = minValue / 16;

        while (count < intValue2) {
          int intValue5;
          if ((intValue5 = Character.digit(text.getChar(count++), 16)) < 0) {
            throw new ClientNumberFormatException(text.readString());
          }

          if (intValue3 < intValue4) {
            throw new ClientNumberFormatException(text.readString());
          }

          if ((intValue3 = intValue3 << 4) < minValue + intValue5) {
            throw new ClientNumberFormatException(text.readString());
          }

          intValue3 -= intValue5;
        }

        return byteValue != 0 ? intValue3 : -intValue3;
      }
    }
  }

  public static int computeInt(ProtectedCharSequence text, int cursor, int end) {
    boolean negative = false;
    if (end == 0) {
      throw new ClientNumberFormatException(text.readString());
    }
    char digit = text.getChar(cursor);
    if (digit < '0' || digit > '9') {
      negative = digit == '-';
      if (!negative) {
        throw new ClientNumberFormatException(text.readString());
      }
      cursor++;
      if (cursor == end || (digit = text.getChar(cursor)) < '0' || digit > '9') {
        throw new ClientNumberFormatException(text.readString());
      }
    }
    int result = 0;
    do {
      result += '0' - digit;
      cursor++;
      if (cursor != end) {
        if ((digit = text.getChar(cursor)) < '0' || digit > '9') {
          throw new ClientNumberFormatException(text.readString());
        }
        if (result < -214748364) {
          throw new ClientNumberFormatException(text.readString());
        }
        result *= 10;
      }
    } while (cursor != end);
    return negative ? result : -result;
  }

  public static long getLong(ProtectedCharSequence text) {
    int end = text.getInt();
    int cursor = 0;
    boolean negative = false;
    if (end == 0) {
      throw new ClientNumberFormatException(text.readString());
    }
    char digit = text.getChar(0);
    if (digit < '0' || digit > '9') {
      negative = digit == '-';
      if (!negative) {
        throw new ClientNumberFormatException(text.readString());
      }
      cursor = 1;
      if (cursor == end || (digit = text.getChar(cursor)) < '0' || digit > '9') {
        throw new ClientNumberFormatException(text.readString());
      }
    }
    long result = 0L;
    do {
      result += '0' - digit;
      cursor++;
      if (cursor != end) {
        if ((digit = text.getChar(cursor)) < '0' || digit > '9') {
          throw new ClientNumberFormatException(text.readString());
        }
        if (result < -922337203685477580L) {
          throw new ClientNumberFormatException(text.readString());
        }
        result *= 10L;
      }
    } while (cursor != end);
    return negative ? result : -result;
  }

  public static float getFloat(ProtectedString text) {
    return (float) createDouble(text, text.getInt());
  }

  public static double getDouble(ProtectedString text) {
    return createDouble(text, text.getInt());
  }

  private static double createDouble(ProtectedString text, int total) {
    int count = 0;
    if (total == 0) {
      ProtectedStringBuilder builder;
      (builder = new ProtectedStringBuilder(StringTable.STR_INVALID_DOUBLE))
          .appendProtectedCharSeque(text);
      throw new ClientNumberFormatException(builder);
    } else {
      byte byteValue = 1;
      int intValue;
      if ((intValue = text.getChar(0)) == 43) {
        count = 1;
        total += -1;
      } else if (intValue == 45) {
        byteValue = 0;
        count = 1;
        total += -1;
      }

      double total2;
      if (total < 3
          || (intValue = text.getChar(count)) != 'n' && intValue != 'N'
          || (intValue = text.getChar(count + 1)) != 'a' && intValue != 'A'
          || (intValue = text.getChar(count + 2)) != 'n' && intValue != 'N') {
        if (total < 8
            || (intValue = text.getChar(count)) != 'i' && intValue != 'I'
            || (intValue = text.getChar(count + 1)) != 'n' && intValue != 'N'
            || (intValue = text.getChar(count + 2)) != 'f' && intValue != 'F'
            || (intValue = text.getChar(count + 3)) != 'i' && intValue != 'I'
            || (intValue = text.getChar(count + 4)) != 'n' && intValue != 'N'
            || (intValue = text.getChar(count + 5)) != 'i' && intValue != 'I'
            || (intValue = text.getChar(count + 6)) != 't' && intValue != 'T'
            || (intValue = text.getChar(count + 7)) != 'y' && intValue != 'Y') {
          if (total < 3
              || (intValue = text.getChar(count)) != 'i' && intValue != 'I'
              || (intValue = text.getChar(count + 1)) != 'n' && intValue != 'N'
              || (intValue = text.getChar(count + 2)) != 'f' && intValue != 'F') {
            byte byteValue2 = 1;
            int intValue2 = count;

            double doubleValue;
            for (doubleValue = 0.0;
                total > 0 && (intValue = text.getChar(count)) >= '0' && intValue <= '9';
                total += -1) {
              doubleValue = doubleValue * 10.0 + (intValue - '0');
              count++;
            }

            intValue = count - intValue2;
            total2 = doubleValue;
            if (intValue > 0) {
              byteValue2 = 0;
            }

            if (total > 0 && text.getChar(count) == '.') {
              count++;
              total += -1;
              intValue2 = count;

              char character;
              for (doubleValue = 0.0;
                  total > 0 && (character = text.getChar(count)) >= '0' && character <= '9';
                  total += -1) {
                doubleValue = doubleValue * 10.0 + (character - '0');
                count++;
              }

              if ((intValue = count - intValue2) > 0) {
                intValue = -intValue;
                total2 += MathHelper.createDouble(10.0, intValue) * doubleValue;
                byteValue2 = 0;
              }
            }

            if (byteValue2 != 0) {
              ProtectedStringBuilder builder2;
              (builder2 = new ProtectedStringBuilder(StringTable.STR_INVALID_DOUBLE))
                  .appendProtectedCharSeque(text);
              throw new ClientNumberFormatException(builder2);
            }

            int intValue3;
            if (total > 0 && ((intValue3 = text.getChar(count)) == 101 || intValue3 == 69)) {
              count++;
              total += -1;
              if (total > 0) {
                byteValue2 = 1;
                if ((intValue3 = text.getChar(count)) == '+') {
                  count++;
                  total += -1;
                } else if (intValue3 == '-') {
                  byteValue2 = 0;
                  count++;
                  total += -1;
                }

                for (intValue2 = 0;
                    total > 0 && (intValue3 = text.getChar(count)) >= '0' && intValue3 <= '9';
                    total += -1) {
                  intValue2 = intValue2 * 10 + (intValue3 - '0');
                  count++;
                }

                if (byteValue2 == 0) {
                  intValue2 = -intValue2;
                }

                if (intValue2 > -300) {
                  total2 *= MathHelper.createDouble(10.0, intValue2);
                } else {
                  intValue3 = intValue2 + 300;
                  total2 = 1.0E-300 * (total2 * MathHelper.createDouble(10.0, intValue3));
                }
              }
            }

            if (total > 0) {
              ProtectedStringBuilder builder3;
              (builder3 = new ProtectedStringBuilder(StringTable.STR_INVALID_DOUBLE))
                  .appendProtectedCharSeque(text);
              throw new ClientNumberFormatException(builder3);
            }
          } else {
            total2 = Double.POSITIVE_INFINITY;
          }
        } else {
          total2 = Double.POSITIVE_INFINITY;
        }
      } else {
        total2 = Double.NaN;
      }

      return byteValue != 0 ? total2 : -total2;
    }
  }
}
