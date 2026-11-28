package com.doomsdayclient;

import com.doomsdayclient.text.IdentifierParser;
import com.doomsdayclient.text.NumberParser;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.math.MathHelper;

public class MinecraftVersion {
  public static boolean enabled;
  public static MinecraftVersion minecraftVersion;
  private static ProtectedString LABEL_1_15_COMBAT_6 = StringTable.STR_1_15_COMBAT_6;
  private static ProtectedString LABEL_1_16_COMBAT_0 = StringTable.STR_1_16_COMBAT_0;
  private static ProtectedString LABEL_26_3 = StringTable.STR_26_3;
  private static ProtectedString LABEL_26_2 = StringTable.STR_26_2;
  private static ProtectedString LABEL_26_1_2 = StringTable.STR_26_1_2;
  private static ProtectedString LABEL_26_1_1 = StringTable.STR_26_1_1;
  private static ProtectedString LABEL_26_1 = StringTable.STR_26_1;
  private static ProtectedString LABEL_1_21_11 = StringTable.STR_1_21_11;
  private static ProtectedString LABEL_1_21_10 = StringTable.STR_1_21_10;
  private static ProtectedString LABEL_1_21_9 = StringTable.STR_1_21_9;
  private static ProtectedString LABEL_1_21_8 = StringTable.STR_1_21_8;
  private static ProtectedString LABEL_1_21_7 = StringTable.STR_1_21_7;
  private static ProtectedString LABEL_1_21_6 = StringTable.STR_1_21_6;
  private static ProtectedString LABEL_1_21_5 = StringTable.STR_1_21_5;
  private static ProtectedString LABEL_1_21_4 = StringTable.STR_1_21_4;
  private static ProtectedString LABEL_1_21_3 = StringTable.STR_1_21_3;
  private static ProtectedString LABEL_1_21_2 = StringTable.STR_1_21_2;
  private static ProtectedString LABEL_1_21_1 = StringTable.STR_1_21_1;
  private static ProtectedString LABEL_1_21 = StringTable.STR_1_21;
  private static ProtectedString LABEL_1_20_6 = StringTable.STR_1_20_6;
  private static ProtectedString LABEL_1_20_5 = StringTable.STR_1_20_5;
  private static ProtectedString LABEL_1_20_4 = StringTable.STR_1_20_4;
  private static ProtectedString LABEL_1_20_3 = StringTable.STR_1_20_3;
  private static ProtectedString LABEL_1_20_2 = StringTable.STR_1_20_2;
  private static ProtectedString LABEL_1_20_1 = StringTable.STR_1_20_1;
  private static ProtectedString LABEL_1_20 = StringTable.STR_1_20;
  private static ProtectedString LABEL_1_19_4 = StringTable.STR_1_19_4;
  private static ProtectedString LABEL_1_19_3 = StringTable.STR_1_19_3;
  private static ProtectedString LABEL_1_19_2 = StringTable.STR_1_19_2;
  private static ProtectedString LABEL_1_19_1 = StringTable.STR_1_19_1;
  private static ProtectedString LABEL_1_19 = StringTable.STR_1_19;
  private static ProtectedString LABEL_1_18_2 = StringTable.STR_1_18_2;
  private static ProtectedString LABEL_1_18_1 = StringTable.STR_1_18_1;
  private static ProtectedString LABEL_1_18 = StringTable.STR_1_18;
  private static ProtectedString LABEL_1_17_1 = StringTable.STR_1_17_1;
  private static ProtectedString LABEL_1_17 = StringTable.STR_1_17;
  private static ProtectedString LABEL_1_16_5 = StringTable.STR_1_16_5;
  private static ProtectedString LABEL_1_16_4 = StringTable.STR_1_16_4;
  private static ProtectedString LABEL_1_16_3 = StringTable.STR_1_16_3;
  private static ProtectedString LABEL_1_16_2 = StringTable.STR_1_16_2;
  private static ProtectedString LABEL_1_16_1 = StringTable.STR_1_16_1;
  private static ProtectedString LABEL_1_16 = StringTable.STR_1_16;
  private static ProtectedString LABEL_1_15_2 = StringTable.STR_1_15_2;
  private static ProtectedString LABEL_1_15_1 = StringTable.STR_1_15_1;
  private static ProtectedString LABEL_1_15 = StringTable.STR_1_15;
  private static ProtectedString LABEL_1_14_4 = StringTable.STR_1_14_4;
  private static ProtectedString LABEL_1_14_3 = StringTable.STR_1_14_3;
  private static ProtectedString LABEL_1_14_2 = StringTable.STR_1_14_2;
  private static ProtectedString LABEL_1_14_1 = StringTable.STR_1_14_1;
  private static ProtectedString LABEL_1_14 = StringTable.STR_1_14;
  private static ProtectedString LABEL_1_13_2 = StringTable.STR_1_13_2;
  private static ProtectedString LABEL_1_13_1 = StringTable.STR_1_13_1;
  private static ProtectedString LABEL_1_13 = StringTable.STR_1_13;
  private static ProtectedString LABEL_1_12_2 = StringTable.STR_1_12_2;
  private static ProtectedString LABEL_1_12_1 = StringTable.STR_1_12_1;
  private static ProtectedString LABEL_1_12 = StringTable.STR_1_12;
  private static ProtectedString LABEL_1_11_2 = StringTable.STR_1_11_2;
  private static ProtectedString LABEL_1_11_1 = StringTable.STR_1_11_1;
  private static ProtectedString LABEL_1_11 = StringTable.STR_1_11;
  private static ProtectedString LABEL_1_10_2 = StringTable.STR_1_10_2;
  private static ProtectedString LABEL_1_10_1 = StringTable.STR_1_10_1;
  private static ProtectedString LABEL_1_10 = StringTable.STR_1_10;
  private static ProtectedString LABEL_1_9_4 = StringTable.STR_1_9_4;
  private static ProtectedString LABEL_1_9_3 = StringTable.STR_1_9_3;
  private static ProtectedString LABEL_1_9_2 = StringTable.STR_1_9_2;
  private static ProtectedString LABEL_1_9_1 = StringTable.STR_1_9_1;
  private static ProtectedString LABEL_1_9 = StringTable.STR_1_9;
  private static ProtectedString LABEL_1_8_9 = StringTable.STR_1_8_9;
  private static ProtectedString LABEL_1_8_8 = StringTable.STR_1_8_8;
  private static ProtectedString LABEL_1_8_7 = StringTable.STR_1_8_7;
  private static ProtectedString LABEL_1_8_6 = StringTable.STR_1_8_6;
  private static ProtectedString LABEL_1_8_5 = StringTable.STR_1_8_5;
  private static ProtectedString LABEL_1_8_4 = StringTable.STR_1_8_4;
  private static ProtectedString LABEL_1_8_3 = StringTable.STR_1_8_3;
  private static ProtectedString LABEL_1_8_2 = StringTable.STR_1_8_2;
  private static ProtectedString LABEL_1_8_1 = StringTable.STR_1_8_1;
  private static ProtectedString LABEL_1_8 = StringTable.STR_1_8;
  private static ProtectedString LABEL_1_7_4 = StringTable.STR_1_7_4;
  private static ProtectedString LABEL_1_7_2 = StringTable.STR_1_7_2;
  private static ProtectedString LABEL_1_6 = StringTable.STR_1_6;
  private static ProtectedString LABEL_1_5_1 = StringTable.STR_1_5_1;
  private static ProtectedString LABEL_1_5 = StringTable.STR_1_5;
  private static ProtectedString LABEL_1_4_6 = StringTable.STR_1_4_6;
  private static ProtectedString LABEL_1_4_2 = StringTable.STR_1_4_2;
  private static ProtectedString LABEL_1_3_1 = StringTable.STR_1_3_1;
  private static ProtectedString LABEL_1_2_1 = StringTable.STR_1_2_1;
  private static ProtectedString LABEL_1_1 = StringTable.STR_1_1;
  private static ProtectedString LABEL_1_0 = StringTable.STR_1_0;
  private static ProtectedString LABEL_RC = StringTable.STR_RC;
  private static ProtectedString LABEL_RELEASE_CANDIDATE = StringTable.STR_RELEASE_CANDIDATE2;
  private static ProtectedString LABEL_RELEASE_CANDIDATE2 = StringTable.STR_RELEASE_CANDIDATE;
  private static ProtectedString LABEL_PRE = StringTable.STR_PRE;
  private static ProtectedString LABEL_PRE_RELEASE = StringTable.STR_PRE_RELEASE3;
  private static ProtectedString LABEL_PRE_RELEASE2 = StringTable.STR_PRE_RELEASE;
  private static ProtectedString LABEL_PRE_RELEASE3 = StringTable.STR_PRE_RELEASE2;
  private static ProtectedString LABEL_COMBAT = StringTable.STR_COMBAT;
  private static ProtectedString LABEL_COMBAT2 = StringTable.STR_COMBAT3;
  private static ProtectedString LABEL_COMBAT_TEST = StringTable.STR_COMBAT_TEST;
  private static ProtectedString LABEL_EXPERIMENTAL_SNAPSHOT =
      StringTable.STR_EXPERIMENTAL_SNAPSHOT2;
  private static ProtectedString LABEL_EXPERIMENTAL_SNAPSHOT2 =
      StringTable.STR_EXPERIMENTAL_SNAPSHOT;
  private static ProtectedString LABEL_DEEP_DARK_EXPERIMENTAL_SNAPSHOT_1 =
      StringTable.STR_DEEP_DARK_EXPERIMENTAL_SNAPSHOT_1;
  private static ProtectedString LABEL_DEEP_DARK_EXPERIMENTAL_SNAPSHOT =
      StringTable.STR_DEEP_DARK_EXPERIMENTAL_SNAPSHOT;
  private static ProtectedString LABEL_1_18_EXPERIMENTAL_SNAPSHOT =
      StringTable.STR_1_18_EXPERIMENTAL_SNAPSHOT2;
  private static ProtectedString LABEL_1_18_EXPERIMENTAL_SNAPSHOT2 =
      StringTable.STR_1_18_EXPERIMENTAL_SNAPSHOT;
  private static ProtectedString protectedString = StringTable.protectedString5;
  private static ProtectedString LABEL_25W14CRAFTMINE = StringTable.STR_25W14CRAFTMINE;
  private static ProtectedString LABEL_26W14A = StringTable.STR_26W14A;
  private static ProtectedString LABEL_24W14POTATO = StringTable.STR_24W14POTATO;
  private static ProtectedString LABEL_1_RV_PRE1 = StringTable.STR_1_RV_PRE1;
  private static ProtectedString LABEL_16W14A = StringTable.STR_16W14A;
  private static ProtectedString LABEL_20W14INFINITE = StringTable.STR_20W14INFINITE;
  private static ProtectedString LABEL_20W14 = StringTable.STR_20W14;
  private static ProtectedString LABEL_20W142 = StringTable.STR_20W142;
  private static ProtectedString LABEL_3D_SHAREWARE_V1_34 = StringTable.STR_3D_SHAREWARE_V1_34;
  private static ProtectedString LABEL_15W14A = StringTable.STR_15W14A;
  private static ProtectedString protectedString2 = StringTable.protectedString6;
  private static ProtectedString LABEL_23W13A_OR_B = StringTable.STR_23W13A_OR_B;
  private static ProtectedString LABEL_20W14C = StringTable.STR_20W14C;
  private static ProtectedString LABEL_19W13C = StringTable.STR_19W13C;
  private static ProtectedString LABEL_16W14B = StringTable.STR_16W14B;
  private static ProtectedString LABEL_22W13B = StringTable.STR_22W13B;
  private static ProtectedString LABEL_24W14A = StringTable.STR_24W14A;
  private static ProtectedString LABEL_23W13A = StringTable.STR_23W13A;
  public static MinecraftVersion V26_3 = new MinecraftVersion(LABEL_26_3, LABEL_26_3);
  public static MinecraftVersion V26_2 = new MinecraftVersion(LABEL_26_2, LABEL_26_2);
  public static MinecraftVersion V26_1_2 = new MinecraftVersion(LABEL_26_1_2, LABEL_26_1_2);
  public static MinecraftVersion V26_1 = new MinecraftVersion(LABEL_26_1, LABEL_26_1);
  public static MinecraftVersion V1_21_11 = new MinecraftVersion(LABEL_1_21_11, LABEL_1_21_11);
  public static MinecraftVersion V1_21_10 = new MinecraftVersion(LABEL_1_21_10, LABEL_1_21_10);
  public static MinecraftVersion V1_21_9 = new MinecraftVersion(LABEL_1_21_9, LABEL_1_21_9);
  public static MinecraftVersion V1_21_8 = new MinecraftVersion(LABEL_1_21_8, LABEL_1_21_8);
  public static MinecraftVersion V1_21_6 = new MinecraftVersion(LABEL_1_21_6, LABEL_1_21_6);
  public static MinecraftVersion V1_21_5 = new MinecraftVersion(LABEL_1_21_5, LABEL_1_21_5);
  public static MinecraftVersion V1_21_4 = new MinecraftVersion(LABEL_1_21_4, LABEL_1_21_4);
  public static MinecraftVersion V1_21_3 = new MinecraftVersion(LABEL_1_21_3, LABEL_1_21_3);
  public static MinecraftVersion V1_21_2 = new MinecraftVersion(LABEL_1_21_2, LABEL_1_21_2);
  public static MinecraftVersion V1_21_1 = new MinecraftVersion(LABEL_1_21_1, LABEL_1_21_1);
  public static MinecraftVersion V1_21 = new MinecraftVersion(LABEL_1_21, LABEL_1_21);
  public static MinecraftVersion V1_20_6 = new MinecraftVersion(LABEL_1_20_6, LABEL_1_20_6);
  public static MinecraftVersion V1_20_5 = new MinecraftVersion(LABEL_1_20_5, LABEL_1_20_5);
  public static MinecraftVersion V1_20_4 = new MinecraftVersion(LABEL_1_20_4, LABEL_1_20_4);
  public static MinecraftVersion V1_20_3 = new MinecraftVersion(LABEL_1_20_3, LABEL_1_20_3);
  public static MinecraftVersion V1_20_2 = new MinecraftVersion(LABEL_1_20_2, LABEL_1_20_2);
  public static MinecraftVersion V1_20_1 = new MinecraftVersion(LABEL_1_20_1, LABEL_1_20_1);
  public static MinecraftVersion V1_20 = new MinecraftVersion(LABEL_1_20, LABEL_1_20);
  public static MinecraftVersion V1_19_4 = new MinecraftVersion(LABEL_1_19_4, LABEL_1_19_4);
  public static MinecraftVersion V1_19_3 = new MinecraftVersion(LABEL_1_19_3, LABEL_1_19_3);
  public static MinecraftVersion V1_19_2 = new MinecraftVersion(LABEL_1_19_2, LABEL_1_19_2);
  public static MinecraftVersion V1_19_1 = new MinecraftVersion(LABEL_1_19_1, LABEL_1_19_1);
  public static MinecraftVersion V1_19 = new MinecraftVersion(LABEL_1_19, LABEL_1_19);
  public static MinecraftVersion V1_18_2 = new MinecraftVersion(LABEL_1_18_2, LABEL_1_18_2);
  public static MinecraftVersion V1_18_1 = new MinecraftVersion(LABEL_1_18_1, LABEL_1_18_1);
  public static MinecraftVersion V1_18 = new MinecraftVersion(LABEL_1_18, LABEL_1_18);
  public static MinecraftVersion V1_17_1 = new MinecraftVersion(LABEL_1_17_1, LABEL_1_17_1);
  public static MinecraftVersion V1_17 = new MinecraftVersion(LABEL_1_17, LABEL_1_17);
  public static MinecraftVersion V1_16_5 = new MinecraftVersion(LABEL_1_16_5, LABEL_1_16_5);
  public static MinecraftVersion V1_16_2 = new MinecraftVersion(LABEL_1_16_2, LABEL_1_16_2);
  public static MinecraftVersion V1_16_1 = new MinecraftVersion(LABEL_1_16_1, LABEL_1_16_1);
  public static MinecraftVersion V1_16 = new MinecraftVersion(LABEL_1_16, LABEL_1_16);
  public static MinecraftVersion V1_15_2 = new MinecraftVersion(LABEL_1_15_2, LABEL_1_15_2);
  public static MinecraftVersion V1_15_1 = new MinecraftVersion(LABEL_1_15_1, LABEL_1_15_1);
  public static MinecraftVersion V1_15 = new MinecraftVersion(LABEL_1_15, LABEL_1_15);
  public static MinecraftVersion V1_14_4 = new MinecraftVersion(LABEL_1_14_4, LABEL_1_14_4);
  public static MinecraftVersion V1_14_3 = new MinecraftVersion(LABEL_1_14_3, LABEL_1_14_3);
  public static MinecraftVersion V1_14 = new MinecraftVersion(LABEL_1_14, LABEL_1_14);
  public static MinecraftVersion V1_13_2 = new MinecraftVersion(LABEL_1_13_2, LABEL_1_13_2);
  public static MinecraftVersion V1_13_1 = new MinecraftVersion(LABEL_1_13_1, LABEL_1_13_1);
  public static MinecraftVersion V1_13 = new MinecraftVersion(LABEL_1_13, LABEL_1_13);
  public static MinecraftVersion V1_12_2 = new MinecraftVersion(LABEL_1_12_2, LABEL_1_12_2);
  public static MinecraftVersion V1_12_1 = new MinecraftVersion(LABEL_1_12_1, LABEL_1_12_1);
  public static MinecraftVersion V1_12 = new MinecraftVersion(LABEL_1_12, LABEL_1_12);
  public static MinecraftVersion V1_11_2 = new MinecraftVersion(LABEL_1_11_2, LABEL_1_11_2);
  public static MinecraftVersion V1_11 = new MinecraftVersion(LABEL_1_11, LABEL_1_11);
  public static MinecraftVersion V1_10_2 = new MinecraftVersion(LABEL_1_10_2, LABEL_1_10_2);
  public static MinecraftVersion V1_10 = new MinecraftVersion(LABEL_1_10, LABEL_1_10);
  public static MinecraftVersion V1_9_4 = new MinecraftVersion(LABEL_1_9_4, LABEL_1_9_4);
  public static MinecraftVersion V1_9_3 = new MinecraftVersion(LABEL_1_9_3, LABEL_1_9_3);
  public static MinecraftVersion V1_9_2 = new MinecraftVersion(LABEL_1_9_2, LABEL_1_9_2);
  public static MinecraftVersion V1_9_1 = new MinecraftVersion(LABEL_1_9_1, LABEL_1_9_1);
  public static MinecraftVersion V1_9 = new MinecraftVersion(LABEL_1_9, LABEL_1_9);
  public static MinecraftVersion V1_8_9 = new MinecraftVersion(LABEL_1_8_9, LABEL_1_8_9);
  public static MinecraftVersion V1_8_8 = new MinecraftVersion(LABEL_1_8_8, LABEL_1_8_8);
  public static MinecraftVersion V1_8 = new MinecraftVersion(LABEL_1_8, LABEL_1_8);
  public static MinecraftVersion V1_0 = new MinecraftVersion(LABEL_1_0, LABEL_1_0);
  public final int index;
  public final ProtectedString protectedString3;
  public final ProtectedString protectedString4;
  private static ProtectedCharSequence[] protectedCharSequences;
  private static ProtectedCharSequence[] protectedCharSequences2;
  private static ProtectedCharSequence[] protectedCharSequences3;
  private static ProtectedCharSequence[] protectedCharSequences4;

  static {
    new MinecraftVersion(LABEL_26_1_1, LABEL_26_1_1);
    new MinecraftVersion(LABEL_1_21_7, LABEL_1_21_7);
    new MinecraftVersion(LABEL_1_16_4, LABEL_1_16_4);
    new MinecraftVersion(LABEL_1_16_3, LABEL_1_16_3);
    new MinecraftVersion(LABEL_1_14_2, LABEL_1_14_2);
    new MinecraftVersion(LABEL_1_14_1, LABEL_1_14_1);
    new MinecraftVersion(LABEL_1_11_1, LABEL_1_11_1);
    new MinecraftVersion(LABEL_1_10_1, LABEL_1_10_1);
    new MinecraftVersion(LABEL_1_8_7, LABEL_1_8_7);
    new MinecraftVersion(LABEL_1_8_6, LABEL_1_8_6);
    new MinecraftVersion(LABEL_1_8_5, LABEL_1_8_5);
    new MinecraftVersion(LABEL_1_8_4, LABEL_1_8_4);
    new MinecraftVersion(LABEL_1_8_3, LABEL_1_8_3);
    new MinecraftVersion(LABEL_1_8_2, LABEL_1_8_2);
    new MinecraftVersion(LABEL_1_8_1, LABEL_1_8_1);
  }

  public MinecraftVersion(
      ProtectedString protectedString32, ProtectedString protectedString42, int index2) {
    this.protectedString3 = protectedString32;
    this.protectedString4 = protectedString42;
    this.index = index2;
  }

  private MinecraftVersion(ProtectedString protectedString32, ProtectedString protectedString42) {
    this.protectedString3 = protectedString32;
    this.protectedString4 = protectedString42;
    this.index = -1;
  }

  public final boolean matchesProtectedString(ProtectedString text, ProtectedString text2) {
    return (createInt(this, text) >= 0 && createInt(this, text2) <= 0);
  }

  public final boolean matchesMinecraftVersion(MinecraftVersion minecraftVersion2) {
    return (createInt(this, minecraftVersion2) >= 0);
  }

  @Override
  public boolean equals(Object other) {
    return (createInt(this, (MinecraftVersion) other) == 0);
  }

  public final boolean supportsMinecraftVersion(MinecraftVersion minecraftVersion2) {
    return (createInt(this, minecraftVersion2) == 0);
  }

  public final boolean matchesMinecraftVersion(
      MinecraftVersion minecraftVersion2, MinecraftVersion minecraftVersion3) {
    return matchesMinecraftVersion(minecraftVersion2, this, minecraftVersion3);
  }

  private static boolean matchesProtectedCharSeque(ProtectedCharSequence text, int count) {
    int count2 = 0;
    int count3 = 0;

    for (int index2 = 0; index2 < count; index2++) {
      if (text.getChar(index2) == '.') {
        if (++count2 > 2) {
          return false;
        }

        if (count3 == index2) {
          return false;
        }

        while (count3 < index2) {
          if (!Character.isDigit(text.getChar(count3))) {
            return false;
          }

          count3++;
        }

        count3 = index2 + 1;
      }
    }

    if (text.getChar(count - 1) == '.') {
      return false;
    } else {
      for (int index3 = count3; index3 < count; index3++) {
        if (!Character.isDigit(text.getChar(index3))) {
          return false;
        }
      }

      return (!(count2 <= 0));
    }
  }

  public static boolean matchesProtectedCharSeque(ProtectedCharSequence text) {
    return (!(text.getInt() == 0) && (matchesProtectedCharSeque(text, text.getInt())));
  }

  public static boolean supportsProtectedCharSeque(ProtectedCharSequence text) {
    if (text.getInt() == 6) {
      if (!Character.isDigit(text.getChar(0))) {
        return false;
      } else if (!Character.isDigit(text.getChar(1))) {
        return false;
      } else if (text.getChar(2) != 'w') {
        return false;
      } else if (!Character.isDigit(text.getChar(3))) {
        return false;
      } else if (!Character.isDigit(text.getChar(4))) {
        return false;
      } else {
        return (!(!Character.isAlphabetic(text.getChar(5))
            && text.getChar(5) != '~'
            && text.getChar(5) != 8734));
      }
    } else {
      ProtectedString snapshot = StringTable.STR_SNAPSHOT;
      if ((IdentifierParser.createInt(text, text.getInt(), snapshot, snapshot.getInt()) >= 0
              ? 1
              : 0)
          != 0) {
        IdentifierParser.createInt(text, 45);
      }

      return false;
    }
  }

  public static boolean containsProtectedCharSeque(ProtectedCharSequence text) {
    if (text.getInt() == 0) {
      return false;
    } else {
      if (protectedCharSequences == null) {
        protectedCharSequences =
            new ProtectedCharSequence[] {
              LABEL_RC, LABEL_RELEASE_CANDIDATE, LABEL_RELEASE_CANDIDATE2
            };
      }

      ProtectedCharSequence[] protectedCharSequences5 = protectedCharSequences;

      for (int protectedCharSequenceIndex = 0;
          protectedCharSequenceIndex < protectedCharSequences5.length;
          protectedCharSequenceIndex++) {
        int intValue;
        if ((intValue =
                    IdentifierParser.createInt(
                        text, protectedCharSequences5[protectedCharSequenceIndex]))
                > 0
            && matchesProtectedCharSeque(text, intValue)) {
          int count;
          if ((count = intValue + protectedCharSequences5[protectedCharSequenceIndex].getInt())
              == text.getInt()) {
            return false;
          }

          while (count < text.getInt()) {
            if (!Character.isDigit(text.getChar(count))) {
              return false;
            }

            count++;
          }

          return true;
        }
      }

      return false;
    }
  }

  public static boolean checkProtectedCharSeque(ProtectedCharSequence text) {
    if (text.getInt() == 0) {
      return false;
    } else {
      if (protectedCharSequences2 == null) {
        protectedCharSequences2 =
            new ProtectedCharSequence[] {
              LABEL_PRE, LABEL_PRE_RELEASE, LABEL_PRE_RELEASE3, LABEL_PRE_RELEASE2
            };
      }

      ProtectedCharSequence[] protectedCharSequences22 = protectedCharSequences2;

      for (int protectedCharSequences2Index = 0;
          protectedCharSequences2Index < protectedCharSequences22.length;
          protectedCharSequences2Index++) {
        int intValue;
        if ((intValue =
                    IdentifierParser.createInt(
                        text, protectedCharSequences22[protectedCharSequences2Index]))
                > 0
            && matchesProtectedCharSeque(text, intValue)) {
          int count;
          if ((count = intValue + protectedCharSequences22[protectedCharSequences2Index].getInt())
              == text.getInt()) {
            return false;
          }

          while (count < text.getInt()) {
            if (!Character.isDigit(text.getChar(count))) {
              return false;
            }

            count++;
          }

          return true;
        }
      }

      return false;
    }
  }

  public static boolean isValidProtectedCharSeque(ProtectedCharSequence text) {
    if (text.getInt() == 0) {
      return false;
    } else {
      if (protectedCharSequences3 == null) {
        protectedCharSequences3 = new ProtectedCharSequence[] {LABEL_COMBAT, LABEL_COMBAT_TEST};
      }

      ProtectedCharSequence[] protectedCharSequences32 = protectedCharSequences3;

      for (int protectedCharSequences3Index = 0;
          protectedCharSequences3Index < protectedCharSequences32.length;
          protectedCharSequences3Index++) {
        int intValue;
        if ((intValue =
                    IdentifierParser.createInt(
                        text, protectedCharSequences32[protectedCharSequences3Index]))
                > 0
            && matchesProtectedCharSeque(text, intValue)) {
          return true;
        }
      }

      return false;
    }
  }

  private static int createInt(ProtectedCharSequence text, ProtectedCharSequence... texts) {
    for (int textIndex = 0; textIndex < texts.length; textIndex++) {
      ProtectedCharSequence text2 = texts[textIndex];
      int intValue;
      if ((intValue = IdentifierParser.createInt(text, text.getInt(), text2, text2.getInt()))
          >= 0) {
        return intValue;
      }
    }

    return -1;
  }

  public static boolean matchesProtectedString(ProtectedString text) {
    if (text.getInt() == 0) {
      return false;
    } else if (IdentifierParser.matchesProtectedCharSeque(LABEL_20W14INFINITE, text)
        || IdentifierParser.matchesProtectedCharSeque(LABEL_20W14, text)
        || IdentifierParser.matchesProtectedCharSeque(LABEL_20W142, text)) {
      return true;
    } else if (IdentifierParser.matchesProtectedCharSeque(LABEL_3D_SHAREWARE_V1_34, text)) {
      return true;
    } else if (IdentifierParser.matchesProtectedCharSeque(LABEL_1_RV_PRE1, text)) {
      return true;
    } else if (IdentifierParser.matchesProtectedCharSeque(LABEL_15W14A, text)) {
      return true;
    } else if (IdentifierParser.matchesProtectedCharSeque(protectedString2, text)) {
      return true;
    } else if (IdentifierParser.matchesProtectedCharSeque(LABEL_23W13A_OR_B, text)) {
      return true;
    } else if (IdentifierParser.matchesProtectedCharSeque(LABEL_24W14POTATO, text)) {
      return true;
    } else if (IdentifierParser.matchesProtectedCharSeque(LABEL_26W14A, text)) {
      return true;
    } else {
      return (IdentifierParser.matchesProtectedCharSeque(LABEL_25W14CRAFTMINE, text));
    }
  }

  public static boolean supportsProtectedString(ProtectedString text) {
    if (text.getInt() == 0) {
      return false;
    } else {
      if (protectedCharSequences4 == null) {
        protectedCharSequences4 =
            new ProtectedCharSequence[] {
              LABEL_EXPERIMENTAL_SNAPSHOT,
              LABEL_EXPERIMENTAL_SNAPSHOT2,
              LABEL_DEEP_DARK_EXPERIMENTAL_SNAPSHOT_1
            };
      }

      ProtectedCharSequence[] protectedCharSequences42 = protectedCharSequences4;

      for (int protectedCharSequences4Index = 0;
          protectedCharSequences4Index < protectedCharSequences42.length;
          protectedCharSequences4Index++) {
        int intValue;
        if ((intValue =
                    IdentifierParser.createInt(
                        text, protectedCharSequences42[protectedCharSequences4Index]))
                > 0
            && matchesProtectedCharSeque(text, intValue)) {
          return true;
        }
      }

      return false;
    }
  }

  private static ProtectedString getProtectedString(ProtectedString text) {
    if (IdentifierParser.matchesProtectedCharSeque(LABEL_20W14INFINITE, text)
        || IdentifierParser.matchesProtectedCharSeque(LABEL_20W14, text)
        || IdentifierParser.matchesProtectedCharSeque(LABEL_20W142, text)) {
      return LABEL_20W14C;
    } else if (IdentifierParser.matchesProtectedCharSeque(LABEL_3D_SHAREWARE_V1_34, text)) {
      return LABEL_19W13C;
    } else if (IdentifierParser.matchesProtectedCharSeque(LABEL_1_RV_PRE1, text)) {
      return LABEL_16W14B;
    } else if (IdentifierParser.matchesProtectedCharSeque(LABEL_15W14A, text)) {
      return text;
    } else if (IdentifierParser.matchesProtectedCharSeque(protectedString2, text)) {
      return LABEL_22W13B;
    } else if (IdentifierParser.matchesProtectedCharSeque(LABEL_23W13A_OR_B, text)) {
      return LABEL_23W13A;
    } else {
      return IdentifierParser.matchesProtectedCharSeque(LABEL_24W14POTATO, text)
          ? LABEL_24W14A
          : null;
    }
  }

  private static ProtectedStringBuilder getProtectedStringBui(ProtectedString text) {
    char character;
    if ((IdentifierParser.matchesProtectedString(text, LABEL_1_18_EXPERIMENTAL_SNAPSHOT)
            || IdentifierParser.matchesProtectedString(text, LABEL_1_18_EXPERIMENTAL_SNAPSHOT2))
        && Character.isDigit(character = text.getChar(text.getInt() - 1))) {
      int sum = Integer.parseInt(Character.toString(character)) + 27;
      ProtectedStringBuilder protectedStringBui;
      (protectedStringBui = new ProtectedStringBuilder(StringTable.STR_21W)).appendInt(sum);
      protectedStringBui.appendProtectedCharSeque(StringTable.STR_A4);
      return protectedStringBui;
    } else if (IdentifierParser.matchesProtectedString(text, protectedString)
        && Character.isDigit(character = text.getChar(text.getInt() - 1))) {
      int intValue = Integer.parseInt(Character.toString(character));
      ProtectedStringBuilder protectedStringBui2;
      (protectedStringBui2 = new ProtectedStringBuilder(StringTable.STR_22W)).appendInt(intValue);
      protectedStringBui2.appendProtectedCharSeque(StringTable.STR_A4);
      return protectedStringBui2;
    } else {
      return null;
    }
  }

  public static int createInt(ProtectedString text, MinecraftVersion minecraftVersion2) {
    ProtectedString protectedString42 = minecraftVersion2.protectedString4;
    if (minecraftVersion2.protectedString4 == null) {
      protectedString42 = findProtectedString(minecraftVersion2.protectedString3);
    }

    ProtectedString text2 = findProtectedString(text);
    return -createInt(minecraftVersion2.protectedString3, protectedString42, text, text2);
  }

  public static int createInt(MinecraftVersion minecraftVersion2, ProtectedString text) {
    ProtectedString protectedString42 = minecraftVersion2.protectedString4;
    if (minecraftVersion2.protectedString4 == null) {
      protectedString42 = findProtectedString(minecraftVersion2.protectedString3);
    }

    ProtectedString text2 = findProtectedString(text);
    return createInt(minecraftVersion2.protectedString3, protectedString42, text, text2);
  }

  public static int createInt(
      MinecraftVersion minecraftVersion2, MinecraftVersion minecraftVersion3) {
    ProtectedString protectedString42 = minecraftVersion2.protectedString4;
    if (minecraftVersion2.protectedString4 == null) {
      protectedString42 = findProtectedString(minecraftVersion2.protectedString3);
    }

    ProtectedString protectedString43 = minecraftVersion2.protectedString4;
    if (minecraftVersion2.protectedString4 == null) {
      protectedString43 = findProtectedString(minecraftVersion3.protectedString3);
    }

    return createInt(
        minecraftVersion2.protectedString3,
        protectedString42,
        minecraftVersion3.protectedString3,
        protectedString43);
  }

  private static int createInt(
      ProtectedString text, ProtectedString text2, ProtectedString object, ProtectedString text3) {
    if (text.equals(object)) {
      return 0;
    } else if (((ProtectedCharSequence) text).getInt() == 1
        && ((ProtectedCharSequence) text).getChar(0) == '+') {
      return 1;
    } else if (((ProtectedCharSequence) object).getInt() == 1
        && ((ProtectedCharSequence) object).getChar(0) == '+') {
      return -1;
    } else if (((ProtectedCharSequence) text).getInt() == 1
        && ((ProtectedCharSequence) text).getChar(0) == '-') {
      return -1;
    } else if (((ProtectedCharSequence) object).getInt() == 1
        && ((ProtectedCharSequence) object).getChar(0) == '-') {
      return 1;
    } else if (IdentifierParser.matchesProtectedCharSeque(
            LABEL_1_RV_PRE1, (ProtectedCharSequence) text)
        && IdentifierParser.matchesProtectedCharSeque(
            LABEL_16W14A, (ProtectedCharSequence) object)) {
      return -1;
    } else if (IdentifierParser.matchesProtectedCharSeque(
            LABEL_1_RV_PRE1, (ProtectedCharSequence) object)
        && IdentifierParser.matchesProtectedCharSeque(LABEL_16W14A, (ProtectedCharSequence) text)) {
      return 1;
    } else {
      if (matchesProtectedString((ProtectedString) text)) {
        text = getProtectedString((ProtectedString) text);
      }

      if (matchesProtectedString((ProtectedString) object)) {
        object = getProtectedString((ProtectedString) object);
      }

      if (supportsProtectedString((ProtectedString) text)) {
        text = getProtectedStringBui(text).getProtectedString();
      }

      if (supportsProtectedString((ProtectedString) object)) {
        object = getProtectedStringBui(object).getProtectedString();
      }

      if (matchesProtectedCharSeque((ProtectedCharSequence) text)
          && matchesProtectedCharSeque((ProtectedCharSequence) object)) {
        return getInt((ProtectedCharSequence) text, (ProtectedCharSequence) object);
      } else if (supportsProtectedCharSeque((ProtectedCharSequence) text)
          && supportsProtectedCharSeque((ProtectedCharSequence) object)) {
        return createInt((ProtectedCharSequence) text, (ProtectedCharSequence) object);
      } else if (containsProtectedCharSeque((ProtectedCharSequence) text)
          && containsProtectedCharSeque((ProtectedCharSequence) object)) {
        return readInt((ProtectedCharSequence) text, (ProtectedCharSequence) object);
      } else if (checkProtectedCharSeque((ProtectedCharSequence) text)
          && checkProtectedCharSeque((ProtectedCharSequence) object)) {
        return findInt((ProtectedCharSequence) text, (ProtectedCharSequence) object);
      } else if (isValidProtectedCharSeque((ProtectedCharSequence) text)
          && isValidProtectedCharSeque((ProtectedCharSequence) object)) {
        return computeInt((ProtectedCharSequence) text, (ProtectedCharSequence) object);
      } else {
        int intValue;
        if ((intValue = getInt(text2, text3)) != 0) {
          return intValue;
        } else if (!matchesProtectedCharSeque((ProtectedCharSequence) text)
            || !supportsProtectedCharSeque((ProtectedCharSequence) object)
                && !checkProtectedCharSeque((ProtectedCharSequence) object)
                && !containsProtectedCharSeque((ProtectedCharSequence) object)
                && !isValidProtectedCharSeque((ProtectedCharSequence) object)) {
          if (!supportsProtectedCharSeque((ProtectedCharSequence) text)
              || !matchesProtectedCharSeque((ProtectedCharSequence) object)
                  && !checkProtectedCharSeque((ProtectedCharSequence) object)
                  && !containsProtectedCharSeque((ProtectedCharSequence) object)
                  && !isValidProtectedCharSeque((ProtectedCharSequence) object)) {
            if (checkProtectedCharSeque((ProtectedCharSequence) text)) {
              if (supportsProtectedCharSeque((ProtectedCharSequence) object)) {
                return 1;
              }

              if (matchesProtectedCharSeque((ProtectedCharSequence) object)
                  || containsProtectedCharSeque((ProtectedCharSequence) object)
                  || isValidProtectedCharSeque((ProtectedCharSequence) object)) {
                return -1;
              }
            }

            if (containsProtectedCharSeque((ProtectedCharSequence) text)) {
              if (supportsProtectedCharSeque((ProtectedCharSequence) object)
                  || checkProtectedCharSeque((ProtectedCharSequence) object)) {
                return 1;
              }

              if (matchesProtectedCharSeque((ProtectedCharSequence) object)
                  || isValidProtectedCharSeque((ProtectedCharSequence) object)) {
                return -1;
              }
            }

            if (isValidProtectedCharSeque((ProtectedCharSequence) text)) {
              if (supportsProtectedCharSeque((ProtectedCharSequence) object)
                  || checkProtectedCharSeque((ProtectedCharSequence) object)
                  || containsProtectedCharSeque((ProtectedCharSequence) object)) {
                return 1;
              }

              if (matchesProtectedCharSeque((ProtectedCharSequence) object)) {
                return -1;
              }
            }

            return 0;
          } else {
            return -1;
          }
        } else {
          return 1;
        }
      }
    }
  }

  private static int createInt(ProtectedCharSequence text, ProtectedCharSequence text2) {
    int intValue = NumberParser.computeInt(text, 0, 2);
    int intValue2 = NumberParser.computeInt(text, 3, 5);
    int intValue3 = NumberParser.computeInt(text2, 0, 2);
    int intValue4 = NumberParser.computeInt(text2, 3, 5);
    if (intValue > intValue3) {
      return 1;
    } else if (intValue < intValue3) {
      return -1;
    } else if (intValue2 > intValue4) {
      return 1;
    } else if (intValue2 < intValue4) {
      return -1;
    } else {
      char character = text.getChar(5);
      char character2 = text2.getChar(5);
      if (character > character2) {
        return 1;
      } else {
        return character < character2 ? -1 : 0;
      }
    }
  }

  private static int computeInt(ProtectedCharSequence text, ProtectedCharSequence text2) {
    if (text.equals(text2)) {
      return 0;
    } else {
      if (protectedCharSequences3 == null) {
        protectedCharSequences3 = new ProtectedCharSequence[] {LABEL_COMBAT, LABEL_COMBAT_TEST};
      }

      ProtectedCharSequence[] protectedCharSequences32 = protectedCharSequences3;
      int intValue = createInt(text, protectedCharSequences32);
      int intValue2 = createInt(text2, protectedCharSequences32);
      int intValue3;
      if ((intValue3 = createInt(text, intValue, text2, intValue2)) != 0) {
        return intValue3;
      } else if (IdentifierParser.createInt(text, 47) >= 0) {
        return -1;
      } else if (IdentifierParser.createInt(text2, 47) >= 0) {
        return 1;
      } else {
        int intValue4 = getInt(text);
        int intValue5 = getInt(text2);
        if (intValue4 > intValue5) {
          return 1;
        } else {
          return intValue4 < intValue5 ? -1 : 0;
        }
      }
    }
  }

  private static int findInt(ProtectedCharSequence text, ProtectedCharSequence text2) {
    if (protectedCharSequences2 == null) {
      protectedCharSequences2 = new ProtectedCharSequence[] {LABEL_PRE, LABEL_PRE_RELEASE};
    }

    ProtectedCharSequence[] protectedCharSequences22 = protectedCharSequences2;
    int intValue = createInt(text, protectedCharSequences22);
    int intValue2 = createInt(text2, protectedCharSequences22);
    int intValue3;
    if ((intValue3 = createInt(text, intValue, text2, intValue2)) != 0) {
      return intValue3;
    } else {
      int intValue4 = getInt(text);
      int intValue5 = getInt(text2);
      if (intValue4 > intValue5) {
        return 1;
      } else {
        return intValue4 < intValue5 ? -1 : 0;
      }
    }
  }

  private static int readInt(ProtectedCharSequence text, ProtectedCharSequence text2) {
    if (protectedCharSequences == null) {
      protectedCharSequences = new ProtectedCharSequence[] {LABEL_RC, LABEL_RELEASE_CANDIDATE};
    }

    int intValue = createInt(text, protectedCharSequences);
    int intValue2 = createInt(text2, protectedCharSequences);
    if ((intValue = createInt(text, intValue, text2, intValue2)) != 0) {
      return intValue;
    } else {
      int intValue3 = getInt(text);
      int intValue4 = getInt(text2);
      if (intValue3 > intValue4) {
        return 1;
      } else {
        return intValue3 < intValue4 ? -1 : 0;
      }
    }
  }

  private static int getInt(ProtectedCharSequence text) {
    if (!Character.isDigit(text.getChar(text.getInt() - 1))) {
      return -1;
    } else {
      for (int index2 = text.getInt() - 2; index2 >= 0; index2--) {
        if (!Character.isDigit(text.getChar(index2))) {
          if (index2 + 1 < text.getInt()) {
            return NumberParser.computeInt(text, index2 + 1, text.getInt());
          }

          return -1;
        }
      }

      return NumberParser.getInt(text);
    }
  }

  public static boolean containsProtectedString(ProtectedString text) {
    int[] intArray;
    if ((intArray = createIntArray(text, text.getInt())) == null || intArray.length == 1) {
      return false;
    } else if (intArray[0] != 1) {
      return false;
    } else if (intArray[1] == 8) {
      return (!(intArray.length != 2 && (intArray[2] <= 0 || intArray[2] > 9)));
    } else {
      return (!(intArray[1] >= 23 || intArray.length != 2 && intArray[2] > 6));
    }
  }

  private static int createInt(
      ProtectedCharSequence text, int count, ProtectedCharSequence text2, int intValue) {
    int[] intArray = createIntArray(text, count);
    int[] intArray2 = createIntArray(text2, intValue);
    count = MathHelper.createInt(intArray.length, intArray2.length);

    for (int intIndex = 0; intIndex < count; intIndex++) {
      int intValue2 = intArray[intIndex];
      intValue = intArray2[intIndex];
      if (intValue2 != intValue) {
        if (intValue2 > intValue) {
          return 1;
        }

        return -1;
      }
    }

    if (intArray.length == intArray2.length) {
      return 0;
    } else if (intArray.length > intArray2.length) {
      return intArray[intArray.length - 1] == 0 ? 0 : 1;
    } else {
      return intArray2[intArray2.length - 1] == 0 ? 0 : -1;
    }
  }

  public static MinecraftVersion getMinecraftVersion(int selector) {
    switch (selector) {
      case 775:
        return V26_1_2;
      default:
        return null;
    }
  }

  public static int getInt(ProtectedCharSequence text, ProtectedCharSequence text2) {
    return createInt(text, text.getInt(), text2, text2.getInt());
  }

  private static int[] createIntArray(ProtectedCharSequence text, int count) {
    int count2 = 0;

    for (int index2 = 0; index2 < count; index2++) {
      if (text.getChar(index2) == '.') {
        count2++;
      }
    }

    int[] intArray = new int[count2 + 1];
    count2 = 0;
    int index3 = 0;

    for (int index4 = 0; index4 < count; index4++) {
      if (text.getChar(index4) == '.') {
        intArray[index3] = NumberParser.computeInt(text, count2, index4);
        count2 = index4 + 1;
        index3++;
      }
    }

    if (count2 == count) {
      return null;
    } else {
      intArray[index3] = NumberParser.computeInt(text, count2, count);
      return intArray;
    }
  }

  public static ProtectedString getProtectedString(String text) {
    return findProtectedString(new ProtectedString(text));
  }

  public static ProtectedString findProtectedString(ProtectedString text) {
    return getProtectedCharSeque(text).getProtectedString();
  }

  private static ProtectedCharSequence getProtectedCharSeque(ProtectedString index2) {
    if (matchesProtectedCharSeque(index2)) {
      return index2;
    } else if (IdentifierParser.matchesProtectedString(index2, LABEL_1_15_COMBAT_6)) {
      return LABEL_1_15;
    } else if (IdentifierParser.matchesProtectedString(index2, LABEL_1_16_COMBAT_0)) {
      return LABEL_1_16;
    } else {
      int intValue;
      if ((intValue = createInt(index2, LABEL_PRE)) >= 0) {
        return index2.createProtectedCharSeque(0, intValue);
      } else if ((intValue = createInt(index2, LABEL_RC)) >= 0) {
        return index2.createProtectedCharSeque(0, intValue);
      } else if ((intValue = createInt(index2, LABEL_PRE_RELEASE)) >= 0) {
        return index2.createProtectedCharSeque(0, intValue);
      } else if ((intValue = createInt(index2, LABEL_PRE_RELEASE3)) >= 0) {
        return index2.createProtectedCharSeque(0, intValue);
      } else if ((intValue = createInt(index2, LABEL_PRE_RELEASE2)) >= 0) {
        return index2.createProtectedCharSeque(0, intValue);
      } else if ((intValue = createInt(index2, LABEL_RELEASE_CANDIDATE2)) >= 0) {
        return index2.createProtectedCharSeque(0, intValue);
      } else if ((intValue = createInt(index2, LABEL_RELEASE_CANDIDATE)) >= 0) {
        return index2.createProtectedCharSeque(0, intValue);
      } else if ((intValue = createInt(index2, LABEL_COMBAT2)) >= 0) {
        return index2.createProtectedCharSeque(0, intValue);
      } else if ((intValue = createInt(index2, LABEL_COMBAT_TEST)) >= 0) {
        return index2.createProtectedCharSeque(0, intValue);
      } else if ((intValue = createInt(index2, LABEL_EXPERIMENTAL_SNAPSHOT)) >= 0) {
        return index2.createProtectedCharSeque(0, intValue);
      } else if ((intValue = createInt(index2, LABEL_DEEP_DARK_EXPERIMENTAL_SNAPSHOT)) >= 0) {
        return index2.createProtectedCharSeque(0, intValue);
      } else {
        if (supportsProtectedCharSeque(index2)) {
          intValue = NumberParser.computeInt(index2, 0, 2);
          int intValue2 = NumberParser.computeInt(index2, 3, 5);
          if (intValue == 24 && intValue2 >= 0 && intValue2 <= 14) {
            return LABEL_1_20_5;
          }

          if (intValue == 23 && intValue2 >= 51) {
            return LABEL_1_20_5;
          }

          if (intValue == 23 && intValue2 >= 40 && intValue2 <= 46) {
            return LABEL_1_20_3;
          }

          if (intValue == 23 && intValue2 >= 31 && intValue2 <= 35) {
            return LABEL_1_20_2;
          }

          if (intValue == 23 && intValue2 >= 12 && intValue2 <= 18) {
            return LABEL_1_20;
          }

          if (intValue == 23 && intValue2 >= 3 && intValue2 <= 7) {
            return LABEL_1_19_4;
          }

          if (intValue == 22 && intValue2 >= 42 && intValue2 <= 46) {
            return LABEL_1_19_3;
          }

          if (intValue == 22 && intValue2 == 24) {
            return LABEL_1_19_1;
          }

          if (intValue == 22 && intValue2 >= 11 && intValue2 <= 19) {
            return LABEL_1_19;
          }

          if (intValue == 22 && intValue2 >= 3 && intValue2 <= 7) {
            return LABEL_1_18_2;
          }

          if (intValue == 21 && intValue2 >= 37 && intValue2 <= 44) {
            return LABEL_1_18;
          }

          if (intValue == 21 && intValue2 <= 20) {
            return LABEL_1_17;
          }

          if (intValue == 20 && intValue2 >= 6) {
            return LABEL_1_16;
          }

          if (intValue == 19 && intValue2 >= 34) {
            return LABEL_1_15;
          }

          if (intValue == 18 && intValue2 >= 43 || intValue == 19 && intValue2 <= 14) {
            return LABEL_1_14;
          }

          if (intValue == 18 && intValue2 >= 30 && intValue2 <= 33) {
            return LABEL_1_13_1;
          }

          if (intValue == 17 && intValue2 >= 43 || intValue == 18 && intValue2 <= 22) {
            return LABEL_1_13;
          }

          if (intValue == 17 && intValue2 == 31) {
            return LABEL_1_12_1;
          }

          if (intValue == 17 && intValue2 >= 6 && intValue2 <= 18) {
            return LABEL_1_12;
          }

          if (intValue == 16 && intValue2 == 50) {
            return LABEL_1_11_1;
          }

          if (intValue == 16 && intValue2 >= 32 && intValue2 <= 44) {
            return LABEL_1_11;
          }

          if (intValue == 16 && intValue2 >= 20 && intValue2 <= 21) {
            return LABEL_1_10;
          }

          if (intValue == 16 && intValue2 >= 14 && intValue2 <= 15) {
            return LABEL_1_9_3;
          }

          if (intValue == 15 && intValue2 >= 31 || intValue == 16 && intValue2 <= 7) {
            return LABEL_1_9;
          }

          if (intValue == 14 && intValue2 >= 2 && intValue2 <= 34) {
            return LABEL_1_8;
          }

          if (intValue == 13 && intValue2 >= 47 && intValue2 <= 49) {
            return LABEL_1_7_4;
          }

          if (intValue == 13 && intValue2 >= 36 && intValue2 <= 43) {
            return LABEL_1_7_2;
          }

          if (intValue == 13 && intValue2 >= 16 && intValue2 <= 26) {
            return LABEL_1_6;
          }

          if (intValue == 13 && intValue2 >= 11 && intValue2 <= 12) {
            return LABEL_1_5_1;
          }

          if (intValue == 13 && intValue2 > 0 && intValue2 <= 10) {
            return LABEL_1_5;
          }

          if (intValue == 12 && intValue2 >= 49 && intValue2 <= 50) {
            return LABEL_1_4_6;
          }

          if (intValue == 12 && intValue2 >= 32 && intValue2 <= 42) {
            return LABEL_1_4_2;
          }

          if (intValue == 12 && intValue2 >= 15 && intValue2 <= 30) {
            return LABEL_1_3_1;
          }

          if (intValue == 12 && intValue2 >= 3 && intValue2 <= 8) {
            return LABEL_1_2_1;
          }

          if (intValue == 11 && intValue2 >= 47 || intValue == 12 && intValue2 <= 1) {
            return LABEL_1_1;
          }
        }

        if (IdentifierParser.matchesProtectedCharSeque(index2, LABEL_15W14A)) {
          return LABEL_1_8_4;
        } else if (IdentifierParser.matchesProtectedCharSeque(index2, LABEL_20W14INFINITE)) {
          return LABEL_1_16;
        } else if (IdentifierParser.matchesProtectedCharSeque(index2, LABEL_3D_SHAREWARE_V1_34)) {
          return LABEL_1_14;
        } else {
          return IdentifierParser.matchesProtectedCharSeque(index2, LABEL_1_RV_PRE1)
              ? LABEL_1_9_2
              : LABEL_1_0;
        }
      }
    }
  }

  public static boolean matchesMinecraftVersion(
      MinecraftVersion minecraftVersion2,
      MinecraftVersion minecraftVersion3,
      MinecraftVersion minecraftVersion4) {
    return (createInt(minecraftVersion3, minecraftVersion2) >= 0
        && createInt(minecraftVersion3, minecraftVersion4) <= 0);
  }
}
