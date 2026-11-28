package com.doomsdayclient.mc.render;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.render.RenderHelper;

public abstract class FramebufferAdapter implements FramebufferTarget {
  public static boolean enabled;
  public int index;
  public int count;
  public int size;
  public int length;
  public int capacity = -1;
  public static FramebufferAdapter framebufferAdapter;

  static {
    if (WindowsEnvironmentKeys.isActive3()
        && MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
            MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
      enabled = false;
    } else {
      enabled = true;
    }
  }

  public static FramebufferTarget getFramebufferTarget(boolean flag) {
    Object framebufferTarget = null;

    try {
      MinecraftVersion minecraftVersion = MinecraftVersion.minecraftVersion;
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_12_2)) {
        framebufferTarget = (FramebufferTarget) Reflector.getObject(Framebuffer1_8.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, minecraftVersion, MinecraftVersion.V1_13_2)) {
        framebufferTarget = (FramebufferTarget) Reflector.getObject(Framebuffer1_13.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, minecraftVersion, MinecraftVersion.V1_14_4)) {
        framebufferTarget = (FramebufferTarget) Reflector.getObject(Framebuffer1_14.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_15, minecraftVersion, MinecraftVersion.V1_16_5)) {
        framebufferTarget = (FramebufferTarget) Reflector.getObject(Framebuffer1_15.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V1_19_2)) {
        if (ClientState.pressed || ClientState.cancelled) {
          framebufferTarget =
              (FramebufferTarget) Reflector.getObject(AbstractGlRenderTarget1_17.class);
        } else if (ClientState.dirty) {
          framebufferTarget = new Framebuffer1_17();
        } else {
          framebufferTarget = (FramebufferTarget) Reflector.getObject(GlFramebuffer1_17.class);
        }
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19_3, minecraftVersion, MinecraftVersion.V1_21_1)) {
        if (ClientState.pressed || ClientState.cancelled || ClientState.dirty) {
          framebufferTarget =
              (FramebufferTarget) Reflector.getObject(AbstractGlRenderTarget1_19_3.class);
        } else if (ClientState.dirty) {
          framebufferTarget = new Framebuffer1_17();
        } else {
          framebufferTarget = (FramebufferTarget) Reflector.getObject(GlFramebuffer1_19_3.class);
        }
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_2, minecraftVersion, MinecraftVersion.V1_21_3)) {
        if (ClientState.pressed || ClientState.cancelled || ClientState.dirty) {
          framebufferTarget =
              (FramebufferTarget) Reflector.getObject(FramebufferAdapter1_21_2.class);
        } else if (ClientState.dirty) {
          framebufferTarget = new Framebuffer1_17();
        } else {
          framebufferTarget = (FramebufferTarget) Reflector.getObject(Framebuffer1_21_2.class);
        }
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_4, minecraftVersion, MinecraftVersion.V1_21_4)) {
        if (ClientState.pressed || ClientState.cancelled || ClientState.dirty) {
          framebufferTarget =
              (FramebufferTarget) Reflector.getObject(FramebufferAdapter1_21_4.class);
        } else if (ClientState.dirty) {
          framebufferTarget = new Framebuffer1_17();
        } else {
          framebufferTarget = (FramebufferTarget) Reflector.getObject(Framebuffer1_21_4.class);
        }
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_5, minecraftVersion, MinecraftVersion.V1_21_5)) {
        if (ClientState.dirty) {
          framebufferTarget = new Framebuffer1_17();
        } else {
          framebufferTarget =
              (FramebufferTarget)
                  Reflector.createJvmFieldAccessor(Framebuffer1_21_5.class, boolean.class)
                      .getObject(flag);
        }
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_6, minecraftVersion, MinecraftVersion.V1_21_8)) {
        if (ClientState.dirty) {
          framebufferTarget = new Framebuffer1_17();
        } else {
          framebufferTarget =
              (FramebufferTarget)
                  Reflector.createJvmFieldAccessor(Framebuffer1_21_6.class, boolean.class)
                      .getObject(flag);
        }
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_9, minecraftVersion, MinecraftVersion.V1_21_10)) {
        if (ClientState.dirty) {
          framebufferTarget = new Framebuffer1_17();
        } else {
          framebufferTarget =
              (FramebufferTarget)
                  Reflector.createJvmFieldAccessor(Framebuffer1_21_9.class, boolean.class)
                      .getObject(flag);
        }
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_9, minecraftVersion, MinecraftVersion.V1_21_10)) {
        if (ClientState.dirty) {
          framebufferTarget = new Framebuffer1_17();
        } else {
          framebufferTarget =
              (FramebufferTarget)
                  Reflector.createJvmFieldAccessor(Framebuffer1_21_9.class, boolean.class)
                      .getObject(flag);
        }
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_11, minecraftVersion, MinecraftVersion.V1_21_11)) {
        framebufferTarget =
            (FramebufferTarget)
                Reflector.createJvmFieldAccessor(Framebuffer1_21_11.class, boolean.class)
                    .getObject(flag);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V26_1, minecraftVersion, MinecraftVersion.V26_1_2)) {
        framebufferTarget =
            (FramebufferTarget)
                Reflector.createJvmFieldAccessor(Framebuffer26_1.class, boolean.class)
                    .getObject(flag);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V26_2, minecraftVersion, MinecraftVersion.V26_2)) {
        framebufferTarget =
            (FramebufferTarget)
                Reflector.createJvmFieldAccessor(Framebuffer26_2.class, boolean.class)
                    .getObject(flag);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V26_3, minecraftVersion, MinecraftVersion.V26_3)) {
        framebufferTarget =
            (FramebufferTarget)
                Reflector.createJvmFieldAccessor(Framebuffer26_3.class, boolean.class)
                    .getObject(flag);
      }

      if (framebufferTarget == null) {
        framebufferTarget = new Framebuffer1_17();
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(FramebufferAdapter.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return (FramebufferTarget) framebufferTarget;
  }

  public static FramebufferAdapter getFramebufferAdapter() {
    return (FramebufferAdapter) getFramebufferTarget(false);
  }

  public static void initialize() {
    if (!MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_21_5)) {
      if (framebufferAdapter == null) {
        framebufferAdapter = getFramebufferAdapter();
      }

      framebufferAdapter.onUpdate();
    }
  }

  public static void onBoolean(boolean flag) {
    if (!MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_21_5)) {
      if (framebufferAdapter == null) {
        framebufferAdapter = getFramebufferAdapter();
      }

      framebufferAdapter.setBoolean(flag);
    }
  }

  public static int createInt() {
    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_21_5)) {
      return -1;
    } else {
      if (framebufferAdapter == null) {
        framebufferAdapter = getFramebufferAdapter();
      }

      return framebufferAdapter.buildInt();
    }
  }

  public static void onInt(int intValue) {
    if (!MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_21_5)) {
      if (framebufferAdapter == null) {
        framebufferAdapter = getFramebufferAdapter();
      }

      framebufferAdapter.setInt(intValue);
    }
  }

  public abstract int buildInt();

  public abstract void setInt(int intValue);

  public abstract void onUpdate();

  public abstract void setBoolean(boolean booleanValue);

  @Override
  public boolean isReady() {
    return true;
  }

  @Override
  public abstract int readInt();

  @Override
  public abstract void applyInt(
      int intValue, int intValue2, boolean flag, boolean flag2, boolean flag3);

  @Override
  public abstract void applyInt(
      int intValue, int intValue2, boolean flag, boolean flag2, int intValue3);

  public abstract void applyInt(int intValue);

  public abstract void applyBoolean(boolean flag);

  public abstract void dispatch();

  public abstract void execute2();

  @Override
  public abstract void update();

  @Override
  public abstract void tick();

  @Override
  public abstract void execute();

  @Override
  public abstract void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4);

  @Override
  public void setRenderHelper(RenderHelper renderHelper) {
    if (this.getCapacity() >= 0) {
      renderHelper.setInt(this.getCapacity());
      float size2 = this.size;
      float length2 = this.length;
      float floatValue = 1.0F;
      float floatValue2 = 1.0F;
      float floatValue3 = 0.0F;
      float floatValue4 = 0.0F;
      float floatValue5 = 0.0F;
      float floatValue6 = 0.0F;
      renderHelper.applyFloat(
          floatValue6,
          floatValue5,
          size2,
          length2,
          floatValue4,
          floatValue3,
          floatValue2,
          floatValue,
          -1);
    }
  }

  public abstract void execute3();

  public abstract void applyInt(int intValue, int intValue2, int intValue3, int intValue4);

  public abstract void updateInt(int intValue, int intValue2, int intValue3, int intValue4);

  @Override
  public int getCapacity() {
    return this.capacity;
  }

  @Override
  public abstract int getInt();

  public abstract void applyRenderHelper(RenderHelper renderHelper, int intValue);

  @Override
  public int getSize() {
    return this.size;
  }

  @Override
  public int getLength() {
    return this.length;
  }

  @Override
  public Object getObject() {
    return null;
  }
}
