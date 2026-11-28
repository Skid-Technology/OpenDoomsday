package com.doomsdayclient.text;

public final class IdentifierParser {
  public static boolean matchesProtectedCharSeque(
      ProtectedCharSequence text, ProtectedCharSequence text2) {
    int count;
    if ((count = text.getInt()) != text2.getInt()) {
      return false;
    } else {
      for (int index = 0; index < count; index++) {
        if (text.getChar(index) != text2.getChar(index)) {
          return false;
        }
      }

      return true;
    }
  }

  public static int createInt(
      ProtectedCharSequence text, int count, ProtectedCharSequence text2, int intValue) {
    if (count <= 0) {
      return intValue == 0 ? count : -1;
    } else if (intValue == 0) {
      return 0;
    } else {
      char character = text2.getChar(0);
      count = 0 + (count - intValue);

      for (int index = 0; index <= count; index++) {
        if (text.getChar(index) != character) {
          do {
            index++;
          } while (index <= count && text.getChar(index) != character);
        }

        if (index <= count) {
          int count2;
          int difference = (count2 = index + 1) + intValue - 1;

          for (int index2 = 1;
              count2 < difference && text.getChar(count2) == text2.getChar(index2);
              index2++) {
            count2++;
          }

          if (count2 == difference) {
            return index;
          }
        }
      }

      return -1;
    }
  }

  public static boolean matchesProtectedString(ProtectedString text, ProtectedString text2) {
    int count = 0;
    int count2 = 0;
    int total = text2.getInt();
    if (0 > text.getInt() - total) {
      return false;
    } else {
      do {
        total += -1;
        if (total < 0) {
          return true;
        }
      } while (text.getChar(count++) == text2.getChar(count2++));

      return false;
    }
  }

  public static int createInt(ProtectedCharSequence text, int intValue) {
    int count;
    if ((count = text.getInt()) > 0) {
      if (intValue < 65536) {
        for (int index = 0; index < count; index++) {
          if (text.getChar(index) == intValue) {
            return index;
          }
        }
      } else if (Character.isValidCodePoint(intValue)) {
        char character = Character.highSurrogate(intValue);
        char character2 = Character.lowSurrogate(intValue);
        int count2 = text.getInt() - 1;

        for (int index2 = 0; index2 < count2; index2++) {
          if (text.getChar(index2) == character && text.getChar(index2 + 1) == character2) {
            return index2;
          }
        }
      }
    }

    return -1;
  }

  public static boolean matchesString(String text, ProtectedCharSequence text2) {
    int count = 0;
    int count2 = 0;
    int total = text2.getInt();
    if (0 > text.length() - total) {
      return false;
    } else {
      do {
        total += -1;
        if (total < 0) {
          return true;
        }
      } while (text.charAt(count++) == text2.getChar(count2++));

      return false;
    }
  }

  public static boolean matchesProtectedString(ProtectedString text, ProtectedCharSequence text2) {
    return (computeInt(text, text.getInt(), text2, text2.getInt()) >= 0);
  }

  public static boolean supportsString(String text, ProtectedCharSequence target) {
    int targetLength = target.getInt();
    if (targetLength == 0) {
      return true;
    }
    for (int start = 0; start <= text.length() - targetLength; start++) {
      int index = 0;
      while (index < targetLength
          && Character.toLowerCase(text.charAt(start + index))
              == Character.toLowerCase(target.getChar(index))) {
        index++;
      }
      if (index == targetLength) {
        return true;
      }
    }
    return false;
  }

  public static int createInt(ProtectedCharSequence text, ProtectedCharSequence text2) {
    return computeInt(text, text.getInt(), text2, text2.getInt());
  }

  private static int computeInt(
      ProtectedCharSequence text, int count, ProtectedCharSequence text2, int intValue) {
    if (count <= 0) {
      return intValue == 0 ? count : -1;
    } else if (intValue == 0) {
      return 0;
    } else {
      char lowerCase = Character.toLowerCase(text2.getChar(0));
      count = 0 + (count - intValue);

      for (int index = 0; index <= count; index++) {
        if (Character.toLowerCase(text.getChar(index)) != lowerCase) {
          do {
            index++;
          } while (index <= count && Character.toLowerCase(text.getChar(index)) != lowerCase);
        }

        if (index <= count) {
          int count2;
          int difference = (count2 = index + 1) + intValue - 1;

          for (int index2 = 1;
              count2 < difference
                  && Character.toLowerCase(text.getChar(count2))
                      == Character.toLowerCase(text2.getChar(index2));
              index2++) {
            count2++;
          }

          if (count2 == difference) {
            return index;
          }
        }
      }

      return -1;
    }
  }
}
