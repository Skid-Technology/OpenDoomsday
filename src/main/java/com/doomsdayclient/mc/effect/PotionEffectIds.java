package com.doomsdayclient.mc.effect;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.collections.IntArrayList;
import com.doomsdayclient.util.io.VarIntCodec;
import com.doomsdayclient.util.math.MathHelper;
import com.doomsdayclient.util.thread.ClientWorkerThread;
import java.util.HashMap;

public class PotionEffectIds extends ClientWorkerThread {
  public static final int[] INTS =
      new int[] {
        1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25,
        26, 27, 28, 29, 30, 31, 32, 33
      };
  private int index;
  private int count;
  private IntArrayList intArrayList = new IntArrayList(8);
  private int[] ints;
  private int[] ints2 = new int[] {1, 2, 5, 8, 10, 11, 12, 14, 18, 19, 22};
  private HashMap hashMap = new HashMap();
  private VarIntCodec varIntCodec = new VarIntCodec(0);
  private static int size;
  private static int length;
  private static int capacity;
  private static int offset;
  private static int delay;
  private static int ticks;
  private static int color;
  private static int width;
  private static int height;
  private static int x;
  private static int y;
  private static int z;
  private static int keyCode;
  private static int button;
  private static int slot;
  private static int mode;
  private static int state;
  private static int flags;
  private static int limit;
  private static int step;
  private static int depth;
  private static int level;
  private static int priority;
  private static int port;
  private static int timeout;
  private static int version;
  private static int index2;
  private static int index3;
  private static int index4;
  private static int index5;
  private static int index6;
  private static int index7;
  private static int index8;
  private static boolean enabled;
  public static int[] ints3 = new int[33];
  private int[] ints4;
  private long address;
  private int index9;
  private float[] floats =
      new float[] {
        1.0F, 0.85F, 0.8F, 0.7F, 1.0F, 0.2F, 0.2F, 0.85F, 0.7F, 1.0F, 1.0F, 1.0F, 0.9F, 1.0F, 0.75F,
        0.75F, 0.8F, 0.9F, 0.95F, 1.0F, 0.25F, 1.0F, 0.5F, 0.75F, 0.85F, 0.5F, 0.25F, 0.75F, 0.6F,
        0.5F, 0.7F, 0.7F, 0.6F
      };
  private int[][] ints5 = new int[33][];
  private int index10 = 7;
  private volatile boolean active;
  private int[][] ints6 = new int[64][];
  private int[][] ints7 = new int[64][];
  private boolean[][] flags2 = new boolean[64][];

  static {
    ProtectedString[] texts =
        new ProtectedString[] {
          StringTable.STR_EFFECT_MOVESPEED,
          StringTable.STR_EFFECT_MOVESLOWDOWN,
          StringTable.STR_EFFECT_DIGSPEED,
          StringTable.STR_EFFECT_DIGSLOWDOWN,
          StringTable.STR_EFFECT_DAMAGEBOOST,
          StringTable.STR_EFFECT_HEAL,
          StringTable.STR_EFFECT_HARM,
          StringTable.STR_EFFECT_JUMP,
          StringTable.STR_EFFECT_CONFUSION,
          StringTable.STR_EFFECT_REGENERATION,
          StringTable.STR_EFFECT_RESISTANCE,
          StringTable.STR_EFFECT_FIRERESISTANCE,
          StringTable.STR_EFFECT_WATERBREATHING,
          StringTable.STR_EFFECT_INVISIBILITY,
          StringTable.STR_EFFECT_BLINDNESS,
          StringTable.STR_EFFECT_NIGHTVISION,
          StringTable.STR_EFFECT_HUNGER,
          StringTable.STR_EFFECT_WEAKNESS,
          StringTable.STR_EFFECT_POISON,
          StringTable.STR_EFFECT_WITHER,
          StringTable.STR_EFFECT_HEALTHBOOST,
          StringTable.STR_EFFECT_ABSORPTION,
          StringTable.STR_EFFECT_SATURATION,
          StringTable.STR_EFFECT_GLOWING,
          StringTable.STR_EFFECT_LEVITATION,
          StringTable.STR_EFFECT_LUCK,
          StringTable.STR_EFFECT_UNLUCK,
          StringTable.STR_EFFECT_SLOWFALLING,
          StringTable.STR_EFFECT_CONDUITPOWER,
          StringTable.STR_EFFECT_DOLPHINSGRACE,
          StringTable.STR_EFFECT_BADOMEN,
          StringTable.STR_EFFECT_HEROOFTHEVILLAGE,
          StringTable.STR_EFFECT_DARKNESS
        };
  }

  private static void initialize() {
    ints3[0] = size;
    ints3[1] = length;
    ints3[2] = capacity;
    ints3[3] = offset;
    ints3[4] = delay;
    ints3[5] = ticks;
    ints3[6] = color;
    ints3[7] = width;
    ints3[8] = height;
    ints3[9] = x;
    ints3[10] = y;
    ints3[11] = z;
    ints3[12] = keyCode;
    ints3[13] = button;
    ints3[14] = slot;
    ints3[15] = mode;
    ints3[16] = state;
    ints3[17] = flags;
    ints3[18] = limit;
    ints3[19] = step;
    ints3[20] = depth;
    ints3[21] = level;
    ints3[22] = priority;
    ints3[23] = port;
    ints3[24] = timeout;
    ints3[25] = version;
    ints3[26] = index2;
    ints3[27] = index3;
    ints3[28] = index4;
    ints3[29] = index5;
    ints3[30] = index6;
    ints3[31] = index7;
    ints3[32] = index8;
    enabled = true;
  }

  public final float getFloat(short[] shortValues) {
    float total = 0.0F;

    for (int shortValueIndex = 0; shortValueIndex < shortValues.length; shortValueIndex++) {
      byte byteValue = (byte) (shortValues[shortValueIndex] >> 8);
      float floatValue = this.floats[byteValue - 1];
      total += floatValue;
    }

    return total / shortValues.length;
  }

  public PotionEffectIds(boolean flag) {
    if (flag) {
      size = 8171462;
      length = 5926017;
      capacity = 14270531;
      offset = 4866583;
      delay = 9643043;
      ticks = 16262179;
      color = 4393481;
      width = 2293580;
      height = 5578058;
      x = 13458603;
      y = 10044730;
      z = 14981690;
      keyCode = 3035801;
      button = 8356754;
      slot = 2039587;
      mode = 2039713;
      state = 5797459;
      flags = 4738376;
      limit = 5149489;
      step = 3484199;
      depth = 16284963;
      level = 2445989;
      priority = 16262179;
      port = 9740385;
      timeout = 13565951;
      version = 3381504;
      index2 = 12624973;
      index3 = 16773073;
      index4 = 1950417;
      index5 = 8954814;
      index6 = 745784;
      index7 = 4521796;
      index8 = 2696993;
      initialize();
    } else {
      size = 3402751;
      length = 9154528;
      capacity = 14270531;
      offset = 4866583;
      delay = 16762624;
      ticks = 16262179;
      color = 11101546;
      width = 16646020;
      height = 5578058;
      x = 13458603;
      y = 9520880;
      z = 16750848;
      keyCode = 10017472;
      button = 16185078;
      slot = 2039587;
      mode = 12779366;
      state = 5797459;
      flags = 4738376;
      limit = 8889187;
      step = 7561558;
      depth = 16284963;
      level = 2445989;
      priority = 16262179;
      port = 9740385;
      timeout = 13565951;
      version = 5882118;
      index2 = 12624973;
      index3 = 15978425;
      index4 = 1950417;
      index5 = 8954814;
      index6 = 745784;
      index7 = 4521796;
      index8 = 2696993;
      initialize();
    }

    if (!enabled) {
      MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_19_3);
    }

    this.ints5[0] = new int[] {0, 1};
    this.ints5[1] = new int[] {0, 3, 5};
    this.ints5[2] = new int[] {0, 1};
    this.ints5[3] = new int[] {2};
    this.ints5[4] = new int[] {0, 1};
    this.ints5[5] = new int[0];
    this.ints5[6] = new int[0];
    this.ints5[7] = new int[] {0, 1};
    this.ints5[8] = new int[1];
    this.ints5[9] = new int[] {0, 1, 2, 3, 4};
    this.ints5[10] = new int[] {0, 1, 2, 3};
    this.ints5[11] = new int[1];
    this.ints5[12] = new int[1];
    this.ints5[13] = new int[1];
    this.ints5[14] = new int[1];
    this.ints5[15] = new int[1];
    this.ints5[16] = new int[] {0, 2};
    this.ints5[17] = new int[1];
    this.ints5[18] = new int[] {0, 1};
    this.ints5[19] = new int[] {0, 1};
    this.ints5[20] = new int[0];
    this.ints5[21] = new int[] {0, 1, 3};
    this.ints5[22] = new int[1];
    this.ints5[23] = new int[1];
    this.ints5[24] = new int[] {0, 1};
    this.ints5[25] = new int[1];
    this.ints5[26] = new int[1];
    this.ints5[27] = new int[1];
    this.ints5[28] = new int[1];
    this.ints5[29] = new int[1];
    this.ints5[30] = new int[1];
    this.ints5[31] = new int[1];
    this.ints5[32] = new int[1];

    for (int ints6Index = 0; ints6Index < this.ints6.length; ints6Index++) {
      this.ints6[ints6Index] = new int[ints6Index];
      this.ints7[ints6Index] = new int[ints6Index];
      this.flags2[ints6Index] = new boolean[ints6Index];
    }
  }

  @Override
  public void execute() {
    this.active = false;
    PotionEffectIds potionEffectIds = this;

    for (int count2 = 1; count2 < potionEffectIds.index10 + 1; count2++) {
      potionEffectIds.index = potionEffectIds.ints2.length;
      potionEffectIds.count = count2;
      potionEffectIds.ints = new int[potionEffectIds.count];
      potionEffectIds.ints4 = new int[potionEffectIds.count];
      potionEffectIds.applyInt(0, 0);
    }

    potionEffectIds.active = true;
  }

  public final synchronized void refresh() {
    this.active = false;
    this.tick();
  }

  public final FastArrayList getFastArrayList(int index11) {
    HashMap hashMap2 = this.hashMap;
    VarIntCodec varIntCodec2 = this.varIntCodec;
    this.varIntCodec.index = index11;
    return (FastArrayList) hashMap2.get(varIntCodec2);
  }

  private void setIntArray(int[] intArray) {
    short[] shortValues = new short[this.ints.length];

    for (int intIndex = 0; intIndex < this.ints.length; intIndex++) {
      int intValue = this.ints[intIndex];
      int byteValue;
      if ((byteValue = this.ints2[intValue - 1]) == 0) {
        return;
      }

      int[] integers = this.ints5[byteValue - 1];
      int intValue2 = intArray[intIndex];

      boolean matches = false;
      for (int candidate : integers) {
        if (candidate == intValue2) {
          matches = true;
          break;
        }
      }
      if (!matches) {
        return;
      }

      this.ints4[intIndex] = byteValue;
      short shortValue = (short) ((short) (0 | (byte) byteValue << 8) | (byte) intArray[intIndex]);
      shortValues[intIndex] = shortValue;
    }

    IntArrayList intArrayList2 = this.intArrayList;
    int[] integers2 = intArray;
    int[] ints42 = this.ints4;
    intArrayList2.update();
    float total = 0.0F;
    float total2 = 0.0F;
    float total3 = 0.0F;
    int total4 = 0;
    int count2 = 0;

    for (int ints4Index = 0; ints4Index < ints42.length; ints4Index++) {
      int intValue3 = ints3[ints42[ints4Index] - 1];
      int sum = integers2[count2++] + 1;
      total += sum * (intValue3 >> 16 & 0xFF) / 255.0F;
      total2 += sum * (intValue3 >> 8 & 0xFF) / 255.0F;
      total3 += sum * (intValue3 & 0xFF) / 255.0F;
      total4 += sum;
    }

    if (total4 != 0) {
      total = total / total4 * 255.0F;
      total2 = total2 / total4 * 255.0F;
      total3 = total3 / total4 * 255.0F;
      int intValue4 = (int) total << 16 | (int) total2 << 8 | (int) total3;
      intArrayList2.setInt(intValue4);
      if (matchesFloat(total) || matchesFloat(total2) || matchesFloat(total3)) {
        int index92 = this.index9;
        int[] integers3 = this.ints6[ints42.length];
        int[] integers4 = this.ints7[integers2.length];
        boolean[] flags3;
        WindowsEnvironmentKeys.setBooleanArray(flags3 = this.flags2[ints42.length]);
        int length2 = ints42.length;
        this.applyIntArray(
            ints42, integers2, integers3, integers4, flags3, 0, length2, intValue4, intArrayList2);
        this.index9 = index92 + intArrayList2.getSize();
      }
    }

    for (int index11 = 0; index11 < this.intArrayList.getSize(); index11++) {
      int index12 = this.intArrayList.getInt(index11);
      HashMap hashMap2 = this.hashMap;
      VarIntCodec varIntCodec2 = this.varIntCodec;
      this.varIntCodec.index = index12;
      FastArrayList fastArrayList;
      if ((fastArrayList = (FastArrayList) hashMap2.get(varIntCodec2)) == null) {
        fastArrayList = new FastArrayList(1);
        this.hashMap.put(new VarIntCodec(index12), fastArrayList);
      }

      fastArrayList.matchesObject(shortValues);
      this.address++;
    }
  }

  private void applyInt(int intIndex, int count2) {
    if (intIndex == this.count) {
      int[] intValues = new int[] {0, 1, 2, 3, 4, 5};
      this.applyIntArray(intValues, this.ints.length);
    } else {
      count2++;

      while (count2 <= this.index) {
        this.ints[intIndex] = count2;
        this.applyInt(intIndex + 1, count2);
        count2++;
      }
    }
  }

  private static boolean matchesFloat(float intValue) {
    return (!(!(intValue - (int) intValue < 5.0E-5) && !(intValue - (int) intValue > 0.99995)));
  }

  private void applyIntArray(int[] integers, int length2) {
    int length3 = integers.length;
    int[] intValues = new int[length2];
    int count2 = (int) MathHelper.createDouble(6.0, (double) length2);
    int[] intValues2 = new int[length2];

    while (count2-- > 0) {

      for (int index11 = 0; index11 < length2; index11++) {
        intValues2[index11] = integers[intValues[index11]];
      }

      this.setIntArray(intValues2);

      for (int index12 = 0; index12 < length2; index12++) {
        if (intValues[index12] < 5) {
          intValues[index12]++;
          break;
        }

        intValues[index12] = 0;
      }
    }
    return;
  }

  private int createInt(int[] integers, int[] integers2) {
    float total = 0.0F;
    float total2 = 0.0F;
    float total3 = 0.0F;
    int total4 = 0;
    int count2 = 0;

    for (int integerIndex = 0; integerIndex < integers.length; integerIndex++) {
      int intValue = ints3[integers[integerIndex] - 1];
      int sum = integers2[count2++] + 1;
      total += sum * (intValue >> 16 & 0xFF) / 255.0F;
      total2 += sum * (intValue >> 8 & 0xFF) / 255.0F;
      total3 += sum * (intValue & 0xFF) / 255.0F;
      total4 += sum;
    }

    if (total4 == 0) {
      return 0;
    } else {
      total = total / total4 * 255.0F;
      total2 = total2 / total4 * 255.0F;
      total3 = total3 / total4 * 255.0F;
      return (int) total << 16 | (int) total2 << 8 | (int) total3;
    }
  }

  private void applyIntArray(
      int[] integers,
      int[] integers2,
      int[] integers3,
      int[] integers4,
      boolean[] flags3,
      int integerIndex,
      int count2,
      int intValue,
      IntArrayList intArrayList2) {
    if (integerIndex == count2) {
      int intValue2;
      if ((intValue2 = this.createInt(integers3, integers4)) != intValue
          && !intArrayList2.matchesInt(intValue2)) {
        intArrayList2.setInt(intValue2);
      }
    } else {
      for (int flagIndex = 0; flagIndex < count2; flagIndex++) {
        if (!flags3[flagIndex]
            && (flagIndex <= 0
                || integers[flagIndex] != integers[flagIndex - 1]
                || flags3[flagIndex - 1])) {
          flags3[flagIndex] = true;
          integers3[integerIndex] = integers[flagIndex];
          integers4[integerIndex] = integers2[flagIndex];
          int sum = integerIndex + 1;
          this.applyIntArray(
              integers,
              integers2,
              integers3,
              integers4,
              flags3,
              sum,
              count2,
              intValue,
              intArrayList2);
          flags3[flagIndex] = false;
        }
      }
    }
  }

  public final void setInts2(int... ints22) {
    this.ints2 = ints22;
  }

  public final void clearState() {
    this.index10 = 3;
  }
}
