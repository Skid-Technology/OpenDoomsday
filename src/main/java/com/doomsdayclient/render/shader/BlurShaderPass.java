package com.doomsdayclient.render.shader;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.render.FramebufferAdapter;
import com.doomsdayclient.mc.render.FramebufferTarget;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.render.TesselatorHelper;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.math.MathHelper;
import org.lwjgl.opengl.GL11;

public class BlurShaderPass {
  public static final int INDEX = 64;
  public static final int COUNT = 2;
  public static final float X = 2.0F;
  private static final int SIZE = 9729;
  private static final int LENGTH = 33071;
  public static String string;
  public static String string2;
  public static String string3;
  public static String string4;
  public static String string5;
  public static String string6;
  public static String string7;
  public static String string8;
  public static String string9;
  public static String string10;
  public static String string11;
  public static String string12;
  public static String string13;
  public static String string14;
  public static String string15;
  public static String string16;
  private static String string17;
  private static String string18;
  public ModuleManager moduleManager;
  public FramebufferTarget framebufferTarget;
  public FramebufferTarget framebufferTarget2;
  public int index;
  public int count;
  public int size;
  public int length;
  public int capacity;
  public int offset;
  public int delay;
  public int ticks;
  public int color;
  public int width;
  public float x;
  private boolean enabled;
  public boolean active = true;

  public static String getString() {
    if (string == null) {
      string = StringTable.STR_PROJMAT.readString();
    }

    return string;
  }

  public static String readString() {
    if (string2 == null) {
      string2 = StringTable.STR_INSIZE.readString();
    }

    return string2;
  }

  public static String buildString() {
    if (string3 == null) {
      string3 = StringTable.STR_OUTSIZE.readString();
    }

    return string3;
  }

  public static String createString() {
    if (string4 == null) {
      string4 = StringTable.STR_RADIUS.readString();
    }

    return string4;
  }

  public static String computeString() {
    if (string5 == null) {
      string5 = StringTable.STR_BLURDIR.readString();
    }

    return string5;
  }

  public static String getString2() {
    if (string6 == null) {
      string6 = StringTable.STR_RADIUSMULTIPLIER.readString();
    }

    return string6;
  }

  public static String getString3() {
    if (string7 == null) {
      string7 = StringTable.STR_DIFFUSESAMPLER.readString();
    }

    return string7;
  }

  public static String getString4() {
    if (string8 == null) {
      string8 = StringTable.STR_INSAMPLER.readString();
    }

    return string8;
  }

  public static String getString5() {
    if (string9 == null) {
      string9 = StringTable.STR_SAMPLERINFO.readString();
    }

    return string9;
  }

  public static String getString6() {
    if (string10 == null) {
      string10 = StringTable.STR_BLURCONFIG.readString();
    }

    return string10;
  }

  public static String getString7() {
    if (string11 == null) {
      string11 = StringTable.STR_BLUR3.readString();
    }

    return string11;
  }

  public static String getString8() {
    if (string12 == null) {
      string12 = StringTable.STR_ENTITY_OUTLINE.readString();
    }

    return string12;
  }

  public static String getString9() {
    if (string13 == null) {
      string13 = StringTable.STR_POST_BOX_BLUR.readString();
    }

    return string13;
  }

  public static String getString10() {
    if (string14 == null) {
      string14 = StringTable.STR_CORE_SCREENQUAD.readString();
    }

    return string14;
  }

  public static String getString11() {
    if (string15 == null) {
      string15 = StringTable.STR_CORE_BLIT_SCREEN.readString();
    }

    return string15;
  }

  public static String getString12() {
    if (string16 == null) {
      string16 = StringTable.STR_PIPELINE_BLUR_COPY.readString();
    }

    return string16;
  }

  private static String getString13() {
    if (string17 == null) {
      string17 = StringTable.STR_BLUR2.readString();
    }

    return string17;
  }

  private static String getString14() {
    if (string18 == null) {
      string18 = StringTable.STR_BLUR.readString();
    }

    return string18;
  }

  public static BlurShaderPass getBlurShaderPass(ModuleManager moduleManager2) {
    BlurShaderPass blurShaderPass = null;

    try {
      MinecraftVersion minecraftVersion = moduleManager2.doomsDay.clientState.minecraftVersion;
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_12_2)) {
        blurShaderPass = (BlurShaderPass) Reflector.getObject(BlurShaderPass1_8.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, minecraftVersion, MinecraftVersion.V1_13_2)) {
        blurShaderPass = (BlurShaderPass) Reflector.getObject(BlurShaderPass1_13.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, minecraftVersion, MinecraftVersion.V1_14_4)) {
        blurShaderPass = (BlurShaderPass) Reflector.getObject(BlurShaderPass1_14.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_15, minecraftVersion, MinecraftVersion.V1_16_5)) {
        blurShaderPass = (BlurShaderPass) Reflector.getObject(BlurShaderPass1_15.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V1_19_4)) {
        blurShaderPass = (BlurShaderPass) Reflector.getObject(BlurShaderPass1_17.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_20, minecraftVersion, MinecraftVersion.V1_21_1)) {
        blurShaderPass = (BlurShaderPass) Reflector.getObject(BlurShaderPass1_20.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_2, minecraftVersion, MinecraftVersion.V1_21_3)) {
        blurShaderPass = (BlurShaderPass) Reflector.getObject(BlurShaderPass1_21_2.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_4, minecraftVersion, MinecraftVersion.V1_21_4)) {
        blurShaderPass = (BlurShaderPass) Reflector.getObject(BlurShaderPass1_21_4.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_5, minecraftVersion, MinecraftVersion.V1_21_5)) {
        blurShaderPass = (BlurShaderPass) Reflector.getObject(BlurShaderPass1_21_5.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_6, minecraftVersion, MinecraftVersion.V1_21_8)) {
        blurShaderPass = (BlurShaderPass) Reflector.getObject(BlurShaderPass1_21_6.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_9, minecraftVersion, MinecraftVersion.V1_21_10)) {
        blurShaderPass = (BlurShaderPass) Reflector.getObject(BlurShaderPass1_21_9.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_11, minecraftVersion, MinecraftVersion.V1_21_11)) {
        blurShaderPass = (BlurShaderPass) Reflector.getObject(BlurShaderPass1_21_11.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V26_1, minecraftVersion, MinecraftVersion.V26_1_2)) {
        blurShaderPass = (BlurShaderPass) Reflector.getObject(BlurShaderPass26_1.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V26_2, minecraftVersion, MinecraftVersion.V26_2)) {
        blurShaderPass = (BlurShaderPass) Reflector.getObject(BlurShaderPass26_2.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V26_3, minecraftVersion, MinecraftVersion.V26_3)) {
        blurShaderPass = (BlurShaderPass) Reflector.getObject(BlurShaderPass26_3.class);
      }

      if (blurShaderPass == null) {
        blurShaderPass = new BlurShaderPass();
      }

      blurShaderPass.moduleManager = moduleManager2;
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(BlurShaderPass.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    if (blurShaderPass == null) {
      (blurShaderPass = new BlurShaderPass()).moduleManager = moduleManager2;
    }

    return blurShaderPass;
  }

  public final boolean matchesFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4, int intValue) {
    if (this.enabled) {
      return false;
    } else if (intValue <= 0) {
      return false;
    } else {
      try {
        this.execute();
        if (!this.isActive()) {
          return false;
        } else {
          int index2 = this.getInt();
          int count2 = this.readInt();
          if (index2 > 0 && count2 > 0) {
            int delay2 = createInt((int) MathHelper.getDouble4(floatValue), 0, index2);
            int intValue2 = createInt((int) MathHelper.getDouble4(floatValue2), 0, count2);
            int intValue3 = createInt((int) MathHelper.getDouble5(floatValue3), 0, index2);
            int intValue4 = createInt((int) MathHelper.getDouble5(floatValue4), 0, count2);
            if (intValue3 > delay2 && intValue4 > intValue2) {
              intValue = MathHelper.createInt(intValue, 64);
              int x2;
              int intValue5 = (x2 = MathHelper.computeInt(1, (intValue + 2 - 1) / 2)) + 1 << 1;
              this.index = index2;
              this.count = count2;
              this.x = x2;
              this.delay = delay2;
              this.ticks = count2 - intValue4;
              this.color = intValue3 - delay2;
              this.width = intValue4 - intValue2;
              this.size = MathHelper.computeInt(0, this.delay - intValue5);
              this.length = MathHelper.computeInt(0, this.ticks - intValue5);
              this.capacity =
                  MathHelper.createInt(index2, this.delay + this.color + intValue5) - this.size;
              this.offset =
                  MathHelper.createInt(count2, this.ticks + this.width + intValue5) - this.length;
              return (!(!this.matchesInt(index2, count2)) && (this.isValid()));
            } else {
              return false;
            }
          } else {
            return false;
          }
        }
      } catch (Throwable exception) {
        this.enabled = true;
        ClientLog.applyThrowable(exception);
        return false;
      }
    }
  }

  public final int createInt(
      float floatValue, float floatValue2, float floatValue3, float floatValue4, int intValue) {
    this.active = false;

    try {
      if (this.matchesFloat(floatValue, floatValue2, floatValue3, floatValue4, intValue)) {
        return this.buildInt();
      }
    } finally {
      this.active = true;
    }

    return -1;
  }

  public int buildInt() {
    return this.framebufferTarget != null ? this.framebufferTarget.getCapacity() : -1;
  }

  public boolean isReady() {
    return false;
  }

  public int getIndex() {
    return this.index;
  }

  public int getCount() {
    return this.count;
  }

  public void execute() {}

  public boolean isActive() {
    return false;
  }

  public int getInt() {
    return 0;
  }

  public int readInt() {
    return 0;
  }

  public Object getObject() {
    return null;
  }

  public int createInt() {
    try {
      Object value;
      if ((value = this.getObject()) != null
          && this.moduleManager != null
          && this.moduleManager.minecraftBridge.framebufferIdAccess != null) {
        int intValue;
        return (intValue = this.moduleManager.minecraftBridge.framebufferIdAccess.getInt(value)) > 0
            ? intValue
            : -1;
      } else {
        return -1;
      }
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
      return -1;
    }
  }

  public boolean isValid() {
    return false;
  }

  public void update() {
    if (this.framebufferTarget != null) {
      this.framebufferTarget.update();
      this.framebufferTarget = null;
    }

    if (this.framebufferTarget2 != null) {
      this.framebufferTarget2.update();
      this.framebufferTarget2 = null;
    }
  }

  public boolean matchesInt(int intValue, int intValue2) {
    this.framebufferTarget =
        this.createFramebufferTarget(this.framebufferTarget, intValue, intValue2);
    this.framebufferTarget2 =
        this.createFramebufferTarget(this.framebufferTarget2, intValue, intValue2);
    return (matchesFramebufferTarget(this.framebufferTarget)
        && matchesFramebufferTarget(this.framebufferTarget2));
  }

  private static boolean matchesFramebufferTarget(FramebufferTarget framebufferTarget3) {
    return (framebufferTarget3 != null
        && !framebufferTarget3.isActive()
        && framebufferTarget3.getCapacity() >= 0);
  }

  public FramebufferTarget createFramebufferTarget(
      FramebufferTarget framebufferTarget3, int intValue, int intValue2) {
    if (framebufferTarget3 == null) {
      if ((framebufferTarget3 = FramebufferAdapter.getFramebufferTarget(false)) == null
          || framebufferTarget3.isActive()) {
        return framebufferTarget3;
      }

      framebufferTarget3.applyInt(intValue, intValue2, false, false, 0);
      this.render(framebufferTarget3);
    } else if (!framebufferTarget3.isActive()
        && (framebufferTarget3.getSize() != intValue
            || framebufferTarget3.getLength() != intValue2
            || framebufferTarget3.getCapacity() <= 0)) {
      framebufferTarget3.update();
      framebufferTarget3.applyInt(intValue, intValue2, false, false, 0);
      this.render(framebufferTarget3);
    }

    return framebufferTarget3;
  }

  public void render(FramebufferTarget framebufferAdapter) {
    if (framebufferAdapter instanceof FramebufferAdapter) {
      ((FramebufferAdapter) framebufferAdapter).applyInt(9729);
      int capacity2;
      if ((capacity2 = framebufferAdapter.getCapacity()) > 0) {
        TesselatorHelper.setInt(capacity2);
        GL11.glTexParameteri(3553, 10242, 33071);
        GL11.glTexParameteri(3553, 10243, 33071);
        TesselatorHelper.setInt(0);
      }
    }
  }

  public static boolean matchesObject(Object value) {
    if (value == null) {
      return false;
    } else {
      String text;
      return !(!(text = value.toString()).equals(getString7())
          && !text.endsWith(getString13())
          && !text.endsWith(getString14()));
    }
  }

  private static int createInt(int intValue, int intValue2, int intValue3) {
    if (intValue < intValue2) {
      return intValue2;
    } else {
      return intValue > intValue3 ? intValue3 : intValue;
    }
  }
}
