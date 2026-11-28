package com.doomsdayclient.render;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.reflect.Reflector;

public abstract class GlScissorManager {
  private static volatile GlScissorManager glScissorManager;

  private static GlScissorManager getGlScissorManager() {
    try {
      return (GlScissorManager) Reflector.getObject(GlScissorImpl.class);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
      return null;
    }
  }

  private static final GlScissorManager readGlScissorManager() {
    GlScissorManager glScissorManager2 = glScissorManager;
    if (glScissorManager == null) {
      synchronized (GlScissorManager.class) {
        glScissorManager2 = glScissorManager;
        if (glScissorManager == null) {
          glScissorManager = glScissorManager2 = getGlScissorManager();
        }
      }
    }

    return glScissorManager2;
  }

  public static int fromInt(int intValue) {
    return readGlScissorManager().getInt(intValue);
  }

  public abstract int getInt(int intValue);

  public static void updateInt(int intValue, int intValue2) {
    readGlScissorManager().applyInt(intValue, intValue2);
  }

  public abstract void applyInt(int intValue, int intValue2);

  public static void updateInt(int intValue, int intValue2, int intValue3) {
    readGlScissorManager().applyInt(intValue, intValue2, intValue3);
  }

  public abstract void applyInt(int intValue, int intValue2, int intValue3);

  public static void updateInt(
      int intValue, int intValue2, int intValue3, int intValue4, int intValue5) {
    readGlScissorManager().applyInt(intValue, intValue2, intValue3, intValue4, intValue5);
  }

  public abstract void applyInt(
      int intValue, int intValue2, int intValue3, int intValue4, int intValue5);

  public static void updateInt(int intValue, int intValue2, long longValue) {
    readGlScissorManager().applyInt(intValue, intValue2, longValue);
  }

  public abstract void applyInt(int intValue, int intValue2, long longValue);

  public static int parseInt(int intValue) {
    return readGlScissorManager().findInt(intValue);
  }

  public abstract int findInt(int intValue);

  public static void initialize() {
    readGlScissorManager().execute();
  }

  public abstract void execute();

  public static void resetState() {
    readGlScissorManager().tick();
  }

  public abstract void tick();

  public static int[] findIntArray(int intValue) {
    return readGlScissorManager().getIntArray(intValue);
  }

  public abstract int[] getIntArray(int intValue);
}
