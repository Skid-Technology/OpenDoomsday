package com.doomsdayclient.mc.block;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.helper.ClientSessionStateAdapter;
import com.doomsdayclient.reflect.Reflector;

public abstract class BlockPosAccess {
  private static BlockPosAccess blockPosAccess;

  private static BlockPosAccess getBlockPosAccess() {
    try {
      MinecraftVersion minecraftVersion = MinecraftVersion.minecraftVersion;
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V1_21_1)) {
        return (BlockPosAccess) Reflector.getObject(BlockPosAccessTask1_17.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_2, minecraftVersion, MinecraftVersion.V1_21_3)) {
        return (BlockPosAccess) Reflector.getObject(MutableBlockPosAccess1_21_2.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_4, minecraftVersion, MinecraftVersion.V1_21_4)) {
        return (BlockPosAccess) Reflector.getObject(MutableBlockPosAccess1_21_4.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_5, minecraftVersion, MinecraftVersion.V1_21_5)) {
        return (BlockPosAccess) Reflector.getObject(MutableBlockPosAccess1_21_5.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_6, minecraftVersion, MinecraftVersion.V1_21_8)) {
        return (BlockPosAccess) Reflector.getObject(MutableBlockPosAccess1_21_6.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_9, minecraftVersion, MinecraftVersion.V1_21_10)) {
        return (BlockPosAccess) Reflector.getObject(ModernBlockPosAccess1_21_9.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_11, minecraftVersion, MinecraftVersion.V1_21_11)) {
        return (BlockPosAccess) Reflector.getObject(ModernBlockPosAccess1_21_11.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V26_1, minecraftVersion, MinecraftVersion.V26_1_2)) {
        return (BlockPosAccess) Reflector.getObject(BlockPosAccess26_1.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V26_2, minecraftVersion, MinecraftVersion.V26_2)) {
        return (BlockPosAccess) Reflector.getObject(BlockPosAccess26_2.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V26_3, minecraftVersion, MinecraftVersion.V26_3)) {
        return (BlockPosAccess) Reflector.getObject(ModernBlockPosAccess26_3.class);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(BlockPosAccess.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  private static final BlockPosAccess readBlockPosAccess() {
    if (blockPosAccess == null) {
      blockPosAccess = getBlockPosAccess();
    }

    return blockPosAccess;
  }

  public static void updateInt(int intValue, int intValue2, int intValue3) {
    readBlockPosAccess().applyInt(intValue, intValue2, intValue3);
  }

  public void applyInt(int intValue, int intValue2, int intValue3) {}

  public static Object computeObject(Object value, int intValue, int intValue2) {
    return readBlockPosAccess().createObject(value, intValue, intValue2);
  }

  public Object createObject(Object value, int intValue, int intValue2) {
    return null;
  }

  public static Object computeObject(int intValue, int intValue2) {
    return readBlockPosAccess().createObject(intValue, intValue2);
  }

  public Object createObject(int intValue, int intValue2) {
    return null;
  }

  public static void applyFloat(float floatValue) {
    readBlockPosAccess().setFloat(floatValue);
  }

  public abstract void setFloat(float floatValue);

  public static Object getObject6() {
    return readBlockPosAccess().getObject3();
  }

  public Object getObject3() {
    return null;
  }

  public static void updateLong(long longValue, int intValue, boolean flag) {
    readBlockPosAccess().applyLong(longValue, intValue, flag);
  }

  public abstract void applyLong(long longValue, int intValue, boolean flag);

  public static void updateObject(Object value, boolean flag) {
    readBlockPosAccess().applyObject(value, flag);
  }

  public abstract void applyObject(Object value, boolean flag);

  public static Object getObject7() {
    return readBlockPosAccess().getObject();
  }

  public abstract Object getObject();

  public static Object getObject8() {
    return readBlockPosAccess().readObject();
  }

  public abstract Object readObject();

  public static int parseInt(Object value) {
    return readBlockPosAccess().getInt(value);
  }

  public abstract int getInt(Object value);

  public static int createInt(Object value) {
    return readBlockPosAccess().findInt(value);
  }

  public abstract int findInt(Object value);

  public static Object getObject9() {
    return readBlockPosAccess().getObject4();
  }

  public Object getObject4() {
    return null;
  }

  public static Object getObject10() {
    return readBlockPosAccess().buildObject();
  }

  public abstract Object buildObject();

  public static Object getObject11() {
    return readBlockPosAccess().createObject();
  }

  public abstract Object createObject();

  public static Object getObject12() {
    return readBlockPosAccess().computeObject();
  }

  public abstract Object computeObject();

  public static Object getObject2(Object value) {
    return readBlockPosAccess().getObject(value);
  }

  public abstract Object getObject(Object value);

  public static boolean isReady() {
    return readBlockPosAccess().isActive();
  }

  public static void initialize() {
    readBlockPosAccess().execute();
  }

  public abstract void execute();

  public abstract boolean isActive();

  public static Object getObject13() {
    return readBlockPosAccess().getObject2();
  }

  public abstract Object getObject2();

  public static void writeObject(Object value, float floatValue) {
    readBlockPosAccess().applyObject(value, floatValue);
  }

  public abstract void applyObject(Object value, float floatValue);

  public static void applyBoolean(boolean flag) {
    readBlockPosAccess().setBoolean(flag);
  }

  public abstract void setBoolean(boolean booleanValue);

  public static float findFloat(Object value, float floatValue) {
    return readBlockPosAccess().createFloat(value, floatValue);
  }

  public abstract float createFloat(Object value, float floatValue);

  public static float readFloat(Object value, float floatValue) {
    return readBlockPosAccess().computeFloat(value, floatValue);
  }

  public abstract float computeFloat(Object value, float floatValue);

  public static void updateObject(Object value, Object value2) {
    readBlockPosAccess().applyObject(value, value2);
  }

  public abstract void applyObject(Object value, Object value2);

  public static Object getObject3(Object value) {
    return readBlockPosAccess().fromObject(value);
  }

  public abstract Object fromObject(Object value);

  public static boolean isSupported() {
    return readBlockPosAccess().isValid();
  }

  public abstract boolean isValid();

  public static Object getObject4(Object value) {
    return readBlockPosAccess().parseObject(value);
  }

  public static boolean matchesObject2(Object value) {
    return readBlockPosAccess().matchesObject(value);
  }

  public abstract boolean matchesObject(Object value);

  public static void applyObject(Object value) {
    readBlockPosAccess().setObject(value);
  }

  public abstract void setObject(Object object);

  public abstract Object parseObject(Object value);

  public static float createFloat(Object value) {
    return readBlockPosAccess().getFloat(value);
  }

  public static void processObject(Object value, float floatValue) {
    readBlockPosAccess().updateObject(value, floatValue);
  }

  public abstract void updateObject(Object value, float floatValue);

  public abstract float getFloat(Object value);

  public static Object getObject5(Object value) {
    return readBlockPosAccess().lookupObject(value);
  }

  public static Object getObject6(Object value) {
    return readBlockPosAccess().createObject(value);
  }

  public abstract Object createObject(Object value);

  public abstract Object lookupObject(Object value);

  public static Object computeObject(
      Object value,
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      float floatValue) {
    return readBlockPosAccess()
        .createObject(value, doubleValue, doubleValue2, doubleValue3, floatValue);
  }

  public static int computeInt(ClientSessionStateAdapter clientSessionStateAdapter, Object value) {
    return readBlockPosAccess().createInt(clientSessionStateAdapter, value);
  }

  public static Object computeObject(
      ClientSessionStateAdapter clientSessionStateAdapter, Object value) {
    return readBlockPosAccess().createObject(clientSessionStateAdapter, value);
  }

  public static boolean supportsClientSessionState(
      ClientSessionStateAdapter clientSessionStateAdapter, Object value, Object value2) {
    return readBlockPosAccess().matchesClientSessionState(clientSessionStateAdapter, value, value2);
  }

  public abstract boolean matchesClientSessionState(
      ClientSessionStateAdapter clientSessionStateAdapter, Object value, Object value2);

  public abstract Object createObject(
      ClientSessionStateAdapter clientSessionStateAdapter, Object value);

  public abstract int createInt(ClientSessionStateAdapter clientSessionStateAdapter, Object value);

  public abstract Object createObject(
      Object value, double doubleValue, double doubleValue2, double doubleValue3, float floatValue);

  public static Object computeObject(
      Object value, double doubleValue, double doubleValue2, double doubleValue3) {
    return readBlockPosAccess().createObject(value, doubleValue, doubleValue2, doubleValue3);
  }

  public abstract Object createObject(
      Object value, double doubleValue, double doubleValue2, double doubleValue3);

  public static float lookupFloat(Object value) {
    return readBlockPosAccess().parseFloat(value);
  }

  public static float getFloat2(Object value) {
    return readBlockPosAccess().findFloat(value);
  }

  public abstract float findFloat(Object value);

  public abstract float parseFloat(Object value);

  public static void updateObject(
      Object value,
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      float floatValue,
      float floatValue2,
      Object value2,
      Object value3,
      int intValue) {
    readBlockPosAccess()
        .applyObject(
            value,
            doubleValue,
            doubleValue2,
            doubleValue3,
            floatValue,
            floatValue2,
            value2,
            value3,
            intValue);
  }

  public static void updateObject(Object value, int intValue, int intValue2, int intValue3) {
    readBlockPosAccess().applyObject(value, intValue, intValue2, intValue3);
  }

  public static Object getObject14() {
    return readBlockPosAccess().getObject5();
  }

  public abstract Object getObject5();

  public abstract void applyObject(
      Object value,
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      float floatValue,
      float floatValue2,
      Object value2,
      Object value3,
      int intValue);

  public abstract void applyObject(Object value, int intValue, int intValue2, int intValue3);

  public static double parseDouble(Object value) {
    return readBlockPosAccess().getDouble(value);
  }

  public static double createDouble(Object value) {
    return readBlockPosAccess().findDouble(value);
  }

  public abstract double getDouble(Object value);

  public abstract double findDouble(Object value);

  public static Object computeObject(boolean flag, boolean flag2) {
    return readBlockPosAccess().createObject(flag, flag2);
  }

  public abstract Object createObject(boolean flag, boolean flag2);

  public static Object computeObject(
      float floatValue, float floatValue2, boolean flag, boolean flag2) {
    return readBlockPosAccess().createObject(floatValue, floatValue2, flag, flag2);
  }

  public abstract Object createObject(
      float floatValue, float floatValue2, boolean flag, boolean flag2);

  public static Object computeObject(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      float floatValue,
      float floatValue2,
      boolean flag,
      boolean flag2) {
    return readBlockPosAccess()
        .createObject(
            doubleValue, doubleValue2, doubleValue3, floatValue, floatValue2, flag, flag2);
  }

  public abstract Object createObject(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      float floatValue,
      float floatValue2,
      boolean flag,
      boolean flag2);

  public static Object computeObject(
      double doubleValue, double doubleValue2, double doubleValue3, boolean flag, boolean flag2) {
    return readBlockPosAccess().createObject(doubleValue, doubleValue2, doubleValue3, flag, flag2);
  }

  public abstract Object createObject(
      double doubleValue, double doubleValue2, double doubleValue3, boolean flag, boolean flag2);

  public static void updateObject(
      Object value,
      Object value2,
      Object value3,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    readBlockPosAccess()
        .applyObject(value, value2, value3, floatValue, floatValue2, floatValue3, floatValue4);
  }

  public abstract void applyObject(
      Object value,
      Object value2,
      Object value3,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4);

  public static boolean matchesObject3(Object value) {
    return readBlockPosAccess().isValidObject(value);
  }

  public static boolean matchesObject4(Object value) {
    return readBlockPosAccess().checkObject(value);
  }

  public abstract boolean checkObject(Object value);

  public abstract boolean isValidObject(Object value);

  public static boolean matchesObject5(Object value) {
    return readBlockPosAccess().containsObject(value);
  }

  public static boolean matchesObject6(Object value) {
    return readBlockPosAccess().supportsObject(value);
  }

  public static Object getObject7(Object value) {
    return readBlockPosAccess().findObject(value);
  }

  public abstract Object findObject(Object value);

  public abstract boolean supportsObject(Object value);

  public abstract boolean containsObject(Object value);
}
