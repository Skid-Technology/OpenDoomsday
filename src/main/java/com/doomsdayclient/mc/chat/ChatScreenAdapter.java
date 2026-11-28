package com.doomsdayclient.mc.chat;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.math.MathHelper;

public abstract class ChatScreenAdapter {
  public static int index;
  public static int count;
  public static double x;
  public static int size;
  public double y;
  public double z;
  public double minX;
  public ModuleManager moduleManager;
  public long address = -1L;
  public long handle = 0L;
  public double[] doubles = new double[6];
  public int[] ints = new int[64];
  public int[] ints2 = new int[64];
  public int[] ints3 = new int[64];
  public int length;
  public int capacity;
  public int offset;
  public int delay;
  public double minY;

  public ChatScreenAdapter() {
    this.clearState();
    this.minY = 20.0;
  }

  public abstract void setFastArrayList(FastArrayList fastArrayList);

  public abstract boolean matchesObject(Object value);

  public abstract boolean supportsObject(Object value);

  public abstract boolean containsObject(Object value);

  public abstract boolean checkObject(Object value);

  public abstract int findInt(Object value);

  public abstract int getInt(Object value);

  public abstract void applyObject(Object value, Object value2);

  public abstract void setObject(Object object);

  public abstract void update();

  public abstract void refresh();

  public abstract void execute();

  public abstract void applyObject(Object value, ProtectedString text);

  public final Object createObject(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      float floatValue,
      float floatValue2,
      double doubleValue4) {
    return this.createObject(
        doubleValue, doubleValue2, doubleValue3, floatValue, floatValue2, doubleValue4, true);
  }

  public static final boolean matchesFloat(float floatValue) {
    return (floatValue != floatValue);
  }

  public static final boolean matchesDouble(double doubleValue) {
    return (doubleValue != doubleValue);
  }

  public abstract Object createObject(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      float floatValue,
      float floatValue2,
      double doubleValue4,
      boolean flag);

  public static ChatScreenAdapter getChatScreenAdapter(ModuleManager moduleManager2) {
    ChatScreenAdapter chatScreenAdapter = null;

    try {
      MinecraftVersion minecraftVersion = moduleManager2.doomsDay.clientState.minecraftVersion;
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_8_9)) {
        chatScreenAdapter = (ChatScreenAdapter) Reflector.getObject(LegacyChatScreen1_8_9.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, minecraftVersion, MinecraftVersion.V1_12_2)) {
        chatScreenAdapter = (ChatScreenAdapter) Reflector.getObject(LegacyChatScreen1_9.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, minecraftVersion, MinecraftVersion.V1_13_2)) {
        chatScreenAdapter = (ChatScreenAdapter) Reflector.getObject(ChatScreen1_13.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, minecraftVersion, MinecraftVersion.V1_14_4)) {
        chatScreenAdapter = (ChatScreenAdapter) Reflector.getObject(ModernChatScreen1_14.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_15, minecraftVersion, MinecraftVersion.V1_15_2)) {
        chatScreenAdapter = (ChatScreenAdapter) Reflector.getObject(ModernChatScreen1_15.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_16, minecraftVersion, MinecraftVersion.V1_16_5)) {
        chatScreenAdapter = (ChatScreenAdapter) Reflector.getObject(ModernChatScreen1_16.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V26_3)) {
        chatScreenAdapter = (ChatScreenAdapter) Reflector.getObject(ChatScreen1_17.class);
      }

      chatScreenAdapter.moduleManager = moduleManager2;
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(ChatScreenAdapter.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return chatScreenAdapter;
  }

  public void clearState() {
    WindowsEnvironmentKeys.setIntArray(this.ints);
    WindowsEnvironmentKeys.setIntArray(this.ints2);
    WindowsEnvironmentKeys.setIntArray(this.ints3);
    WindowsEnvironmentKeys.setDoubleArray(this.doubles);
    this.length = 0;
    this.capacity = 0;
    this.offset = 0;
    this.delay = 0;
  }

  public abstract int getInt();

  public int readInt() {
    double total = 0.0;
    int count2 = 0;

    for (int intIndex = 0; intIndex < this.ints.length; intIndex++) {
      if (this.ints[intIndex] >= 0) {
        total += this.ints[intIndex];
        count2++;
      }
    }

    return (int) (MathHelper.getLong(total / count2 * 100.0) / 100.0);
  }

  public int buildInt() {
    double total = 0.0;
    int count2 = 0;

    for (int ints2Index = 0; ints2Index < this.ints2.length; ints2Index++) {
      if (this.ints2[ints2Index] >= 0) {
        total += this.ints2[ints2Index];
        count2++;
      }
    }

    return (int) (MathHelper.getLong(total / count2 * 100.0) / 100.0);
  }

  public int createInt() {
    double total = 0.0;
    int count2 = 0;

    for (int ints3Index = 0; ints3Index < this.ints3.length; ints3Index++) {
      if (this.ints3[ints3Index] >= 0) {
        total += this.ints3[ints3Index];
        count2++;
      }
    }

    return (int) (MathHelper.getLong(total / count2 * 100.0) / 100.0);
  }

  public double getDouble() {
    double total = 0.0;
    int count2 = 0;

    for (int doubleIndex = 0; doubleIndex < 3; doubleIndex++) {
      if (this.doubles[doubleIndex] >= 0.0) {
        total += this.doubles[doubleIndex];
        count2++;
      }
    }

    return MathHelper.getLong(total / count2 * 100.0) / 100.0;
  }

  public double getMinY() {
    return this.minY;
  }

  public void tick() {}
}
