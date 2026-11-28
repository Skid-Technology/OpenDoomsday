package com.doomsdayclient.mc.physics;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.reflect.Reflector;

public abstract class Vec3dAccess {
  private static Vec3dAccess vec3dAccess;

  private static Vec3dAccess getVec3dAccess() {
    try {
      MinecraftVersion minecraftVersion = MinecraftVersion.minecraftVersion;
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V1_19_2)) {
        return (Vec3dAccess) Reflector.getObject(Vec3dAccess1_17.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19_3, minecraftVersion, MinecraftVersion.V1_20_6)) {
        return (Vec3dAccess) Reflector.getObject(Vec3dAccess1_19_3.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21, minecraftVersion, MinecraftVersion.V1_21_1)) {
        return (Vec3dAccess) Reflector.getObject(Vec3dAccess1_21.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_2, minecraftVersion, MinecraftVersion.V1_21_5)) {
        return (Vec3dAccess) Reflector.getObject(Vec3dAccess1_21_2.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_6, minecraftVersion, MinecraftVersion.V1_21_8)) {
        return (Vec3dAccess) Reflector.getObject(Vec3dAccess1_21_6.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_9, minecraftVersion, MinecraftVersion.V1_21_11)) {
        return (Vec3dAccess) Reflector.getObject(Vec3dAccess1_21_9.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V26_1, minecraftVersion, MinecraftVersion.V26_1_2)) {
        return (Vec3dAccess) Reflector.getObject(Vec3dAccess26_1.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V26_2, minecraftVersion, MinecraftVersion.V26_2)) {
        return (Vec3dAccess) Reflector.getObject(Vec3dAccess26_2.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V26_3, minecraftVersion, MinecraftVersion.V26_3)) {
        return (Vec3dAccess) Reflector.getObject(Vec3dAccess26_3.class);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(Vec3dAccess.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  private static final Vec3dAccess readVec3dAccess() {
    if (vec3dAccess == null) {
      vec3dAccess = getVec3dAccess();
    }

    return vec3dAccess;
  }

  public static Object getObject9() {
    return readVec3dAccess().getObject();
  }

  public abstract Object getObject();

  public static void writeObject(Object value) {
    readVec3dAccess().setObject(value);
  }

  public abstract void setObject(Object object);

  public static void updateObject(Object value) {
    readVec3dAccess().applyObject(value);
  }

  public abstract void applyObject(Object value);

  public static Object getObject10() {
    return readVec3dAccess().readObject();
  }

  public abstract Object readObject();

  public static Object getObject11() {
    return readVec3dAccess().buildObject();
  }

  public abstract Object buildObject();

  public static Object getObject12() {
    return readVec3dAccess().createObject();
  }

  public abstract Object createObject();

  public static Object getObject13() {
    return readVec3dAccess().computeObject();
  }

  public abstract Object computeObject();

  public static Object getObject14() {
    return readVec3dAccess().getObject2();
  }

  public abstract Object getObject2();

  public static Object getObject15() {
    return readVec3dAccess().getObject3();
  }

  public abstract Object getObject3();

  public static Object getObject16() {
    return readVec3dAccess().getObject4();
  }

  public abstract Object getObject4();

  public static boolean isValid() {
    return readVec3dAccess().isActive();
  }

  public abstract boolean isActive();

  public static void onBoolean(boolean flag) {
    readVec3dAccess().setBoolean(flag);
  }

  public abstract void setBoolean(boolean booleanValue);

  public static boolean supportsObject(Object value) {
    return readVec3dAccess().matchesObject(value);
  }

  public abstract boolean matchesObject(Object value);

  public static Object getObject17() {
    return readVec3dAccess().getObject5();
  }

  public abstract Object getObject5();

  public static Object createObject(Object value) {
    return readVec3dAccess().getObject(value);
  }

  public abstract Object getObject(Object value);

  public static void initialize() {
    readVec3dAccess().execute();
  }

  public abstract void execute();

  public static void setObject2(Object object2) {
    readVec3dAccess().onObject(object2);
  }

  public abstract void onObject(Object value);

  public static void resetState() {
    readVec3dAccess().tick();
  }

  public abstract void tick();

  public static void writeObject(Object value, Object value2) {
    readVec3dAccess().applyObject(value, value2);
  }

  public abstract void applyObject(Object value, Object value2);

  public static void cleanup() {
    readVec3dAccess().update();
  }

  public abstract void update();

  public static void initialize2() {
    readVec3dAccess().onUpdate();
  }

  public abstract void onUpdate();

  public static int parseInt(Object value) {
    return readVec3dAccess().getInt(value);
  }

  public abstract int getInt(Object value);

  public static int createInt(Object value) {
    return readVec3dAccess().findInt(value);
  }

  public abstract int findInt(Object value);

  public static Object lookupObject(Object value) {
    return readVec3dAccess().findObject(value);
  }

  public abstract Object findObject(Object value);

  public static void writeBoolean(boolean flag) {
    readVec3dAccess().applyBoolean(flag);
  }

  public abstract void applyBoolean(boolean flag);

  public static Object getObject18() {
    return readVec3dAccess().getObject6();
  }

  public Object getObject6() {
    throw new UnsupportedOperationException();
  }

  public static Object getObject2(Object value) {
    return readVec3dAccess().fromObject(value);
  }

  public Object fromObject(Object value) {
    throw new UnsupportedOperationException();
  }

  public static void initialize3() {
    readVec3dAccess().dispatch();
  }

  public void dispatch() {
    throw new UnsupportedOperationException();
  }

  public static void initialize4() {
    readVec3dAccess().execute2();
  }

  public void execute2() {
    throw new UnsupportedOperationException();
  }

  public static void initialize5() {
    readVec3dAccess().execute3();
  }

  public void execute3() {
    throw new UnsupportedOperationException();
  }

  public static void initialize6() {
    readVec3dAccess().execute4();
  }

  public void execute4() {
    throw new UnsupportedOperationException();
  }

  public static Object getObject19() {
    return readVec3dAccess().getObject7();
  }

  public Object getObject7() {
    throw new UnsupportedOperationException();
  }

  public static void initialize7() {
    readVec3dAccess().execute5();
  }

  public void execute5() {
    throw new UnsupportedOperationException();
  }

  public static Object getObject3(Object value) {
    return readVec3dAccess().parseObject(value);
  }

  public Object parseObject(Object value) {
    throw new UnsupportedOperationException();
  }

  public static Object getObject20() {
    return readVec3dAccess().getObject8();
  }

  public Object getObject8() {
    throw new UnsupportedOperationException();
  }

  public static void processObject(Object value, Object value2) {
    readVec3dAccess().updateObject(value, value2);
  }

  public void updateObject(Object value, Object value2) {
    throw new UnsupportedOperationException();
  }

  public static void updateObject(Object value, float floatValue) {
    readVec3dAccess().applyObject(value, floatValue);
  }

  public void applyObject(Object value, float floatValue) {
    throw new UnsupportedOperationException();
  }
}
