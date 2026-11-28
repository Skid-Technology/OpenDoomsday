package com.doomsdayclient.mc.physics;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.reflect.Reflector;

public abstract class BoundingBoxAccess {
  public static final int INDEX = 0;
  public static final int COUNT = 1;
  public static final int SIZE = 2;
  private static BoundingBoxAccess boundingBoxAccess;

  private static BoundingBoxAccess getBoundingBoxAccess() {
    try {
      MinecraftVersion minecraftVersion = MinecraftVersion.minecraftVersion;
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V1_17)) {
        return (BoundingBoxAccess) Reflector.getObject(LegacyBoundingBoxAccess1_17.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17_1, minecraftVersion, MinecraftVersion.V1_17_1)) {
        return (BoundingBoxAccess) Reflector.getObject(BoundingBoxAccess1_17_1.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_18, minecraftVersion, MinecraftVersion.V1_18_2)) {
        return (BoundingBoxAccess) Reflector.getObject(MutableBoundingBoxAccess1_18.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19, minecraftVersion, MinecraftVersion.V1_19_2)) {
        return (BoundingBoxAccess) Reflector.getObject(MutableBoundingBoxAccess1_19.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19_3, minecraftVersion, MinecraftVersion.V1_20_6)) {
        return (BoundingBoxAccess) Reflector.getObject(EntityBoundsHelper1_19_3.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21, minecraftVersion, MinecraftVersion.V1_21_1)) {
        return (BoundingBoxAccess) Reflector.getObject(EntityBoundsHelper1_21.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_2, minecraftVersion, MinecraftVersion.V1_21_3)) {
        return (BoundingBoxAccess) Reflector.getObject(ModernBoundingBoxAccess1_21_2.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_4, minecraftVersion, MinecraftVersion.V1_21_4)) {
        return (BoundingBoxAccess) Reflector.getObject(ModernBoundingBoxAccess1_21_4.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_5, minecraftVersion, MinecraftVersion.V1_21_8)) {
        return (BoundingBoxAccess) Reflector.getObject(ModernBoundingBoxAccess1_21_5.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_9, minecraftVersion, MinecraftVersion.V1_21_10)) {
        return (BoundingBoxAccess) Reflector.getObject(BoundingBoxAccess1_21_9.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_11, minecraftVersion, MinecraftVersion.V26_1_2)) {
        return (BoundingBoxAccess) Reflector.getObject(BoundingBoxAccess1_21_11.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V26_2, minecraftVersion, MinecraftVersion.V26_2)) {
        return (BoundingBoxAccess) Reflector.getObject(BoundingBoxAccess26_2.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V26_3, minecraftVersion, MinecraftVersion.V26_3)) {
        return (BoundingBoxAccess) Reflector.getObject(BoundingBoxAccess26_3.class);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(BoundingBoxAccess.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  private static final BoundingBoxAccess readBoundingBoxAccess() {
    if (boundingBoxAccess == null) {
      boundingBoxAccess = getBoundingBoxAccess();
    }

    return boundingBoxAccess;
  }

  public static boolean matchesObject6(Object value) {
    return readBoundingBoxAccess().supportsObject(value);
  }

  public abstract boolean supportsObject(Object value);

  public static boolean matchesObject7(Object value) {
    return readBoundingBoxAccess().containsObject(value);
  }

  public abstract boolean containsObject(Object value);

  public static boolean matchesObject8(Object value) {
    return readBoundingBoxAccess().checkObject(value);
  }

  public abstract boolean checkObject(Object value);

  public static boolean matchesObject9(Object value) {
    return readBoundingBoxAccess().isValidObject(value);
  }

  public abstract boolean isValidObject(Object value);

  public static void setObject3(Object object3) {
    readBoundingBoxAccess().setObject(object3);
  }

  public abstract void setObject(Object object);

  public static void setObject4(Object object4) {
    readBoundingBoxAccess().applyObject(object4);
  }

  public abstract void applyObject(Object value);

  public static boolean matchesObject10(Object value) {
    return readBoundingBoxAccess().matchesObject2(value);
  }

  public abstract boolean matchesObject2(Object value);

  public static int getInt2(Object value) {
    return readBoundingBoxAccess().createInt(value);
  }

  public abstract int createInt(Object value);

  public static int getInt3(Object value) {
    return readBoundingBoxAccess().lookupInt(value);
  }

  public abstract int lookupInt(Object value);

  public static boolean matchesObject11(Object value) {
    return readBoundingBoxAccess().matchesObject5(value);
  }

  public boolean matchesObject5(Object value) {
    return false;
  }

  public static void setObject5(Object object5) {
    readBoundingBoxAccess().onObject(object5);
  }

  public abstract void onObject(Object value);

  public static void setObject6(Object object6) {
    readBoundingBoxAccess().writeObject(object6);
  }

  public abstract void writeObject(Object value);

  public static boolean matchesObject12(Object value) {
    return readBoundingBoxAccess().matchesObject(value);
  }

  public abstract boolean matchesObject(Object value);

  public static boolean matchesObject13(Object value) {
    return readBoundingBoxAccess().matchesObject4(value);
  }

  public boolean matchesObject4(Object value) {
    return false;
  }

  public static Object getObject2(Object value) {
    return readBoundingBoxAccess().findObject(value);
  }

  public abstract Object findObject(Object value);

  public static int getInt4(Object value) {
    return readBoundingBoxAccess().getInt(value);
  }

  public abstract int getInt(Object value);

  public static float lookupFloat(Object value) {
    return readBoundingBoxAccess().getFloat(value);
  }

  public abstract float getFloat(Object value);

  public static float getFloat2(Object value) {
    return readBoundingBoxAccess().findFloat(value);
  }

  public abstract float findFloat(Object value);

  public static Object getObject3(Object value) {
    return readBoundingBoxAccess().parseObject(value);
  }

  public abstract Object parseObject(Object value);

  public static Object getObject4(Object value) {
    return readBoundingBoxAccess().createObject(value);
  }

  public abstract Object createObject(Object value);

  public static int getInt5(Object value) {
    return readBoundingBoxAccess().findInt(value);
  }

  public abstract int findInt(Object value);

  public static Object computeObject(Object value, Object value2) {
    return readBoundingBoxAccess().createObject(value, value2);
  }

  public abstract Object createObject(Object value, Object value2);

  public static Object getObject5(Object value) {
    return readBoundingBoxAccess().lookupObject(value);
  }

  public Object lookupObject(Object value) {
    return null;
  }

  public static float getFloat3(Object value) {
    return readBoundingBoxAccess().parseFloat(value);
  }

  public float parseFloat(Object value) {
    return 0.0F;
  }

  public static float getFloat4(Object value) {
    return readBoundingBoxAccess().createFloat(value);
  }

  public float createFloat(Object value) {
    return 0.0F;
  }

  public static Object getObject6(Object value) {
    return readBoundingBoxAccess().getObject(value);
  }

  public abstract Object getObject(Object value);

  public static int getInt6(Object value) {
    return readBoundingBoxAccess().fromObject(value);
  }

  public abstract int fromObject(Object value);

  public static int getInt7(Object value) {
    return readBoundingBoxAccess().parseInt(value);
  }

  public abstract int parseInt(Object value);

  public static void writeObject(Object value, Object value2) {
    readBoundingBoxAccess().applyObject(value, value2);
  }

  public abstract void applyObject(Object value, Object value2);

  public static void applyBoolean(boolean flag) {
    readBoundingBoxAccess().setBoolean(flag);
  }

  public abstract void setBoolean(boolean booleanValue);

  public static void setObject7(Object object7) {
    readBoundingBoxAccess().updateObject(object7);
  }

  public abstract void updateObject(Object value);

  public static void setObject8(Object object8) {
    readBoundingBoxAccess().setObject2(object8);
  }

  public abstract void setObject2(Object object2);

  public static boolean matchesObject14(Object value) {
    return readBoundingBoxAccess().matchesObject3(value);
  }

  public abstract boolean matchesObject3(Object value);

  public static void processObject(Object value, Object value2) {
    readBoundingBoxAccess().updateObject(value, value2);
  }

  public void updateObject(Object value, Object value2) {}

  public static Object createObject() {
    return readBoundingBoxAccess().getObject();
  }

  public Object getObject() {
    return null;
  }

  public static Object computeObject() {
    return readBoundingBoxAccess().readObject();
  }

  public Object readObject() {
    return null;
  }

  public static Object getObject2() {
    return readBoundingBoxAccess().buildObject();
  }

  public Object buildObject() {
    return null;
  }
}
