package com.doomsdayclient.mc.world;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.VersionedAccessor;
import com.doomsdayclient.reflect.Reflector;

public abstract class ClientWorldEntitiesAccess extends VersionedAccessor {
  private static ClientWorldEntitiesAccess clientWorldEntitiesAccess;

  private static ClientWorldEntitiesAccess getClientWorldEntitie() {
    try {
      MinecraftVersion minecraftVersion = MinecraftVersion.minecraftVersion;
      ClientWorldEntitiesAccess clientWorldEntitie = null;
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_8_9)) {
        clientWorldEntitie =
            (ClientWorldEntitiesAccess) Reflector.getObject(ClientWorldEntitiesAccess1_8_9.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, minecraftVersion, MinecraftVersion.V1_12_2)) {
        clientWorldEntitie =
            (ClientWorldEntitiesAccess) Reflector.getObject(ClientWorldEntitiesAccess1_9.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, minecraftVersion, MinecraftVersion.V1_13_2)) {
        clientWorldEntitie =
            (ClientWorldEntitiesAccess) Reflector.getObject(ClientWorldEntitiesAccess1_13.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, minecraftVersion, MinecraftVersion.V1_14_4)) {
        clientWorldEntitie =
            (ClientWorldEntitiesAccess) Reflector.getObject(ClientWorldEntitiesAccess1_14.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_15, minecraftVersion, MinecraftVersion.V1_16_5)) {
        clientWorldEntitie =
            (ClientWorldEntitiesAccess) Reflector.getObject(ClientWorldEntitiesAccess1_15.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V1_17_1)) {
        clientWorldEntitie =
            (ClientWorldEntitiesAccess) Reflector.getObject(ClientWorldEntitiesAccess1_17.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_18, minecraftVersion, MinecraftVersion.V1_18_2)) {
        clientWorldEntitie =
            (ClientWorldEntitiesAccess) Reflector.getObject(ClientWorldEntitiesAccess1_18.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19, minecraftVersion, MinecraftVersion.V1_21_1)) {
        clientWorldEntitie =
            (ClientWorldEntitiesAccess) Reflector.getObject(ClientWorldEntitiesAccess1_19.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_2, minecraftVersion, MinecraftVersion.V1_21_3)) {
        clientWorldEntitie =
            (ClientWorldEntitiesAccess) Reflector.getObject(ClientWorldEntitiesAccess1_21_2.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_4, minecraftVersion, MinecraftVersion.V1_21_4)) {
        clientWorldEntitie =
            (ClientWorldEntitiesAccess) Reflector.getObject(ClientWorldEntitiesAccess1_21_4.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_5, minecraftVersion, MinecraftVersion.V26_3)) {
        clientWorldEntitie =
            (ClientWorldEntitiesAccess) Reflector.getObject(ClientWorldEntitiesAccess1_21_5.class);
      }

      return clientWorldEntitie;
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(ClientWorldEntitiesAccess.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  public static final ClientWorldEntitiesAccess readClientWorldEntitie() {
    if (clientWorldEntitiesAccess == null) {
      clientWorldEntitiesAccess = getClientWorldEntitie();
    }

    return clientWorldEntitiesAccess;
  }

  public static final void updateObject(Object value, Object value2) {
    readClientWorldEntitie().applyObject(value, value2);
    readClientWorldEntitie();
    float floatValue = parseFloat(value);
    float floatValue2 = fromObject(value);
    updateObject(value2, floatValue2, floatValue);
  }

  public static final void writeObject(Object value, Object value2) {
    readClientWorldEntitie().applyObject(value, value2);
  }

  public abstract void applyObject(Object value, Object value2);

  public static final boolean matchesObject4(Object value) {
    return readClientWorldEntitie().matchesObject(value);
  }

  public static final void applyObject4(Object value, boolean flag) {
    readClientWorldEntitie().applyObject(value, flag);
  }

  public static final void applyObject(Object value) {
    readClientWorldEntitie().setObject(value);
  }

  public abstract void setObject(Object object);

  public static final boolean matchesObject5(Object value) {
    return readClientWorldEntitie().supportsObject(value);
  }

  public static final void applyObject5(Object value, boolean flag) {
    readClientWorldEntitie().updateObject(value, flag);
  }

  public static final boolean matchesObject6(Object value) {
    return readClientWorldEntitie().containsObject(value);
  }

  public static final void applyObject6(Object value, boolean flag) {
    readClientWorldEntitie().writeObject(value, flag);
  }

  public static final boolean matchesObject7(Object value) {
    return readClientWorldEntitie().checkObject(value);
  }

  public static final void applyObject7(Object value, boolean flag) {
    readClientWorldEntitie().processObject(value, flag);
  }

  public static final boolean matchesObject8(Object value) {
    return readClientWorldEntitie().isValidObject(value);
  }

  public static final void applyObject8(Object value, boolean flag) {
    readClientWorldEntitie().dispatch(value, flag);
  }

  public static final boolean matchesObject9(Object value) {
    return readClientWorldEntitie().matchesObject2(value);
  }

  public static final void applyObject9(Object value, boolean flag) {
    readClientWorldEntitie().applyObject2(value, flag);
  }

  public static final boolean matchesObject10(Object value) {
    return readClientWorldEntitie().matchesObject3(value);
  }

  public static final void applyObject10(Object value, boolean flag) {
    readClientWorldEntitie().applyObject3(value, flag);
  }

  public static final void updateObject(Object value, boolean flag, float floatValue) {
    readClientWorldEntitie().applyObject(value, flag, floatValue);
  }

  public static final float fromObject(Object value) {
    return readClientWorldEntitie().getFloat(value);
  }

  public static final float parseFloat(Object value) {
    return readClientWorldEntitie().findFloat(value);
  }

  public static final void updateObject(Object value, float floatValue, float floatValue2) {
    readClientWorldEntitie().applyObject(value, floatValue, floatValue2);
  }

  public abstract float getFloat(Object value);

  public abstract float findFloat(Object value);

  public abstract void applyObject(Object value, float floatValue, float floatValue2);

  public abstract boolean matchesObject(Object value);

  public abstract void applyObject(Object value, boolean flag);

  public abstract boolean supportsObject(Object value);

  public abstract void updateObject(Object value, boolean flag);

  public abstract boolean containsObject(Object value);

  public abstract void writeObject(Object value, boolean flag);

  public abstract boolean checkObject(Object value);

  public abstract void processObject(Object value, boolean flag);

  public abstract boolean isValidObject(Object value);

  public abstract void dispatch(Object value, boolean flag);

  public abstract boolean matchesObject2(Object value);

  public abstract void applyObject2(Object value, boolean flag);

  public abstract boolean matchesObject3(Object value);

  public abstract void applyObject3(Object value, boolean flag);

  public abstract void applyObject(Object value, boolean flag, float floatValue);
}
