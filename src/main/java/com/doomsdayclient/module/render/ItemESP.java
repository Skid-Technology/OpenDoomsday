package com.doomsdayclient.module.render;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ConfigSectionSerializable;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.render.RenderBackend;
import com.doomsdayclient.setting.ArgbColorSetting;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.DoubleSetting;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.setting.MultiSelectSetting;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.math.MathHelper;

public class ItemESP extends ClientModule implements ConfigSectionSerializable {
  public ModeSetting itemESP;
  public BooleanSetting booleanSetting2;
  public final IntSetting fpsLimit;
  public MultiSelectSetting colors;
  public ArgbColorSetting color;
  public DoubleSetting fadeDistance;
  public BooleanSetting tracers;
  public IntSetting lineWidth;
  public final boolean[] flags;
  public final boolean[] flags2;

  public ItemESP(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_ITEMESP, (byte) 6);
    ModeSetting itemESP2 = this.getModeSetting(StringTable.STR_MODE2);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_BOX, StringTable.STR_SHADER};

    itemESP2.protectedStrings = protectedStrings2;
    itemESP2.initialized = true;
    itemESP2.visible = true;
    this.itemESP = itemESP2;
    this.booleanSetting2 = this.readBooleanSetting();
    IntSetting intSetting;
    (intSetting =
                this.getIntSetting(StringTable.STR_FPSLIMIT)
                    .withProtectedString(StringTable.STR_FPS_LIMIT))
            .size =
        50;
    IntSetting intSetting2;
    (intSetting2 = intSetting.appendInt(100)).length = 144;
    this.fpsLimit = intSetting2.withInt(144).appendByte((byte) 1).build(this.itemESP, 1);
    this.colors = this.getMultiSelectSetting(StringTable.STR_COLORS);
    ArgbColorSetting color2 =
        this.createArgbColorSetting(
                StringTable.STR_COLOR, StringTable.STR_FILL, StringTable.STR_OUTLINE)
            .append(255, 25, 255, 127)
            .configure(255, 25, 255, 255);

    color2.protectedString2 = StringTable.STR_COLOR;
    color2.index = 1;
    this.color = color2;
    DoubleSetting doubleSetting;
    (doubleSetting = this.getDoubleSetting(StringTable.STR_FADEDISTANCE).appendDouble(0.0)).minX =
        0.0;
    doubleSetting.z = 15.0;
    this.fadeDistance = doubleSetting.build(this.itemESP, 0, 1);
    this.tracers = this.getBooleanSetting(StringTable.STR_TRACERS).appendBoolean(false);
    IntSetting intSetting3;
    (intSetting3 = this.getIntSetting(StringTable.STR_LINEWIDTH).appendInt(1)).size = 1;
    intSetting3.length = 4;
    this.lineWidth =
        intSetting3.withProtectedString(StringTable.STR_LINE_WIDTH).build(this.tracers, true);
    this.flags = new boolean[1];
    this.flags2 = new boolean[] {true};
  }

  public ItemESP(ItemESP itemESP2) {
    super(itemESP2);
    ModeSetting itemESP3 = this.getModeSetting(StringTable.STR_MODE2);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_BOX, StringTable.STR_SHADER};

    itemESP3.protectedStrings = protectedStrings2;
    itemESP3.initialized = true;
    itemESP3.visible = true;
    this.itemESP = itemESP3;
    this.booleanSetting2 = this.readBooleanSetting();
    IntSetting intSetting;
    (intSetting =
                this.getIntSetting(StringTable.STR_FPSLIMIT)
                    .withProtectedString(StringTable.STR_FPS_LIMIT))
            .size =
        50;
    IntSetting intSetting2;
    (intSetting2 = intSetting.appendInt(100)).length = 144;
    this.fpsLimit = intSetting2.withInt(144).appendByte((byte) 1).build(this.itemESP, 1);
    this.colors = this.getMultiSelectSetting(StringTable.STR_COLORS);
    ArgbColorSetting color2 =
        this.createArgbColorSetting(
                StringTable.STR_COLOR, StringTable.STR_FILL, StringTable.STR_OUTLINE)
            .append(255, 25, 255, 127)
            .configure(255, 25, 255, 255);

    color2.protectedString2 = StringTable.STR_COLOR;
    color2.index = 1;
    this.color = color2;
    DoubleSetting doubleSetting;
    (doubleSetting = this.getDoubleSetting(StringTable.STR_FADEDISTANCE).appendDouble(0.0)).minX =
        0.0;
    doubleSetting.z = 15.0;
    this.fadeDistance = doubleSetting.build(this.itemESP, 0, 1);
    this.tracers = this.getBooleanSetting(StringTable.STR_TRACERS).appendBoolean(false);
    IntSetting intSetting3;
    (intSetting3 = this.getIntSetting(StringTable.STR_LINEWIDTH).appendInt(1)).size = 1;
    intSetting3.length = 4;
    this.lineWidth =
        intSetting3.withProtectedString(StringTable.STR_LINE_WIDTH).build(this.tracers, true);
    this.flags = new boolean[1];
    this.flags2 = new boolean[] {true};
  }

  private BooleanSetting readBooleanSetting() {
    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_15)) {
      if (super.moduleManager.doomsDay.clientState.ready) {
        BooleanSetting booleanSetting4 = this.getBooleanSetting(StringTable.STR_FASTSHADERIRIS);

        booleanSetting4.protectedString2 = StringTable.STR_FAST_SHADER;
        return booleanSetting4.appendBoolean(false).build(this.itemESP, 1, 2).appendByte((byte) 1);
      } else {
        BooleanSetting booleanSetting6 = this.getBooleanSetting(StringTable.STR_FASTSHADER);

        booleanSetting6.protectedString2 = StringTable.STR_FAST_SHADER;
        return booleanSetting6.appendBoolean(true).build(this.itemESP, 1, 2).appendByte((byte) 1);
      }
    } else {
      return null;
    }
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public static ItemESP getItemESP(ModuleManager moduleManager2) {
    return new ItemESP(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    ItemESP moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (ItemESP) createObject(ItemESP1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (ItemESP) createObject(ItemESP1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_14_4)) {
        moduleFactory3 = (ItemESP) createObject(ItemESP1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_15, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (ItemESP) createObject(ItemESP1_15.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V1_21_1)) {
        if (ClientState.dirty
            && minecraftVersion.matchesMinecraftVersion(
                MinecraftVersion.V1_21, MinecraftVersion.V1_21_1)) {
          moduleFactory3 = (ItemESP) createObject(ItemESPAdapter1_21.class, this);
        } else {
          moduleFactory3 = (ItemESP) createObject(ItemESP1_21.class, this);
        }
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_2, MinecraftVersion.V1_21_3)) {
        moduleFactory3 = (ItemESP) createObject(ItemESP1_21_2.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_4, MinecraftVersion.V1_21_4)) {
        if (ClientState.dirty) {
          moduleFactory3 = (ItemESP) createObject(ItemESPAdapter1_21_4.class, this);
        } else {
          moduleFactory3 = (ItemESP) createObject(ItemESP1_21_4.class, this);
        }
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_5, MinecraftVersion.V1_21_5)) {
        moduleFactory3 = (ItemESP) createObject(ItemESP1_21_5.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_6, MinecraftVersion.V1_21_8)) {
        moduleFactory3 = (ItemESP) createObject(ItemESP1_21_6.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_9, MinecraftVersion.V1_21_10)) {
        moduleFactory3 = (ItemESP) createObject(ItemESP1_21_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_11, MinecraftVersion.V1_21_11)) {
        if (ClientState.dirty) {
          moduleFactory3 = (ItemESP) createObject(ItemESPAdapter1_21_11.class, this);
        } else {
          moduleFactory3 = (ItemESP) createObject(ItemESP1_21_11.class, this);
        }
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_9, MinecraftVersion.V26_1_2)) {
        if (ClientState.dirty
            && minecraftVersion.matchesMinecraftVersion(
                MinecraftVersion.V26_1, MinecraftVersion.V26_1_2)) {
          moduleFactory3 = (ItemESP) createObject(ItemESPAdapter26_1.class, this);
        } else {
          moduleFactory3 = (ItemESP) createObject(ItemESP26_1.class, this);
        }
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V26_2, MinecraftVersion.V26_2)) {
        if (RenderBackend.isValid()) {
          moduleFactory3 = (ItemESP) createObject(ItemESPAdapter26_2.class, this);
        } else {
          moduleFactory3 = (ItemESP) createObject(ItemESP26_2.class, this);
        }
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V26_3, MinecraftVersion.V26_3)) {
        moduleFactory3 = (ItemESP) createObject(ItemESP26_3.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(ItemESP.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  public boolean matchesObject(
      Object value,
      Object value2,
      Object value3,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6) {
    ItemESP itemESP2;
    return (((itemESP2 = this.append()) != null)
        && (itemESP2.matchesObject(
            value,
            value2,
            value3,
            floatValue,
            floatValue2,
            floatValue3,
            floatValue4,
            floatValue5,
            floatValue6)));
  }

  @Override
  public void execute3() {
    ItemESP itemESP2;
    if ((itemESP2 = this.append()) != null) {
      itemESP2.execute3();
    }
  }

  @Override
  public boolean isValid() {
    ItemESP itemESP2;
    return (((itemESP2 = this.append()) != null) && (itemESP2.isValid()));
  }

  public boolean[] createBooleanArray(
      Object value, Object value2, double doubleValue, double doubleValue2, double doubleValue3) {
    ItemESP itemESP2;
    return (itemESP2 = this.append()) != null
        ? itemESP2.createBooleanArray(value, value2, doubleValue, doubleValue2, doubleValue3)
        : null;
  }

  public final int createInt(Object value, int intValue) {
    int height = this.color.colorSetting2.height;
    if (intValue != 0) {
      height = height & 16777215 | intValue << 24;
    }

    double doubleValue;
    if (this.fadeDistance.getX() != 0.0
        && (doubleValue = MathHelper.getDouble7(this.getDouble(value)))
            < this.fadeDistance.getX()) {
      int intValue2 = height >>> 24;
      height &= 16777215;
      intValue = (int) (doubleValue / this.fadeDistance.getX() * intValue2);
      height |= intValue << 24;
    }

    return height;
  }

  public final int computeInt(Object value, int intValue) {
    int height = this.color.colorSetting.height;
    if (intValue != 0) {
      height = height & 16777215 | intValue << 24;
    }

    double doubleValue;
    if (this.fadeDistance.getX() != 0.0
        && (doubleValue = MathHelper.getDouble7(this.getDouble(value)))
            < this.fadeDistance.getX()) {
      int intValue2 = height >>> 24;
      height &= 16777215;
      intValue = (int) (doubleValue / this.fadeDistance.getX() * intValue2);
      height |= intValue << 24;
    }

    return height;
  }

  @Override
  public boolean isReady() {
    ItemESP itemESP2;
    return (!((itemESP2 = this.append()) != null) || (itemESP2.isReady()));
  }

  public double getDouble(Object value) {
    ItemESP itemESP2;
    return (itemESP2 = this.append()) != null ? itemESP2.getDouble(value) : 0.0;
  }

  public ItemESP append() {
    return (ItemESP) super.append();
  }

  @Override
  public void execute2() {
    ItemESP itemESP2;
    if ((itemESP2 = this.append()) != null) {
      itemESP2.execute2();
    }
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return this.append();
  }
}
