package com.doomsdayclient.module.render;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ConfigSectionSerializable;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.render.storageesp.StorageESPMode1_13;
import com.doomsdayclient.module.render.storageesp.StorageESPMode1_14;
import com.doomsdayclient.module.render.storageesp.StorageESPMode1_15;
import com.doomsdayclient.module.render.storageesp.StorageESPMode1_21;
import com.doomsdayclient.module.render.storageesp.StorageESPMode1_21_11;
import com.doomsdayclient.module.render.storageesp.StorageESPMode1_21_4;
import com.doomsdayclient.module.render.storageesp.StorageESPMode1_21_5;
import com.doomsdayclient.module.render.storageesp.StorageESPMode1_21_6;
import com.doomsdayclient.module.render.storageesp.StorageESPMode1_21_9;
import com.doomsdayclient.module.render.storageesp.StorageESPMode1_8;
import com.doomsdayclient.module.render.storageesp.StorageESPMode26_1;
import com.doomsdayclient.module.render.storageesp.StorageESPMode26_2;
import com.doomsdayclient.module.render.storageesp.StorageESPMode26_3;
import com.doomsdayclient.module.render.storageesp.StorageESPModeAdapter1_21_11;
import com.doomsdayclient.module.render.storageesp.StorageESPModeAdapter1_21_4;
import com.doomsdayclient.module.render.storageesp.StorageESPModeAdapter26_1;
import com.doomsdayclient.module.render.storageesp.StorageESPModeAdapter26_2;
import com.doomsdayclient.module.render.storageesp.StorageESPModeAdapter26_3;
import com.doomsdayclient.render.RenderBackend;
import com.doomsdayclient.setting.ArgbColorSetting;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.DoubleSetting;
import com.doomsdayclient.setting.FloatSetting;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.setting.MultiSelectSetting;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.math.MathHelper;

public class StorageESP extends ClientModule implements ConfigSectionSerializable {
  public ModeSetting storageESP;
  public final IntSetting fpsLimit;
  public BooleanSetting chest;
  public BooleanSetting enderChest;
  public BooleanSetting shulker;
  public BooleanSetting hopper;
  public BooleanSetting other;
  public MultiSelectSetting colors;
  public ArgbColorSetting chestColor;
  public ArgbColorSetting trapChestColor;
  public ArgbColorSetting enderChestColor;
  public ArgbColorSetting shulkerColor;
  public ArgbColorSetting hopperColor;
  public ArgbColorSetting otherColor;
  public FloatSetting maxDistance;
  public BooleanSetting tracers;
  public IntSetting lineWidth;
  public DoubleSetting fadeDistance;
  public final boolean[] flags;
  public final boolean[] flags2;

  public StorageESP(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_STORAGEESP, (byte) 6);
    ModeSetting storageESP2 = this.getModeSetting(StringTable.STR_MODE2);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_BOX, StringTable.STR_SHADER};

    storageESP2.protectedStrings = protectedStrings2;
    storageESP2.initialized = true;
    storageESP2.visible = true;
    this.storageESP = storageESP2;
    IntSetting intSetting;
    (intSetting =
                this.getIntSetting(StringTable.STR_FPSLIMIT)
                    .withProtectedString(StringTable.STR_FPS_LIMIT))
            .size =
        50;
    IntSetting intSetting2;
    (intSetting2 = intSetting.appendInt(100)).length = 144;
    this.fpsLimit = intSetting2.withInt(144).appendByte((byte) 1).build(this.storageESP, 1);
    this.chest = this.getBooleanSetting(StringTable.STR_CHEST).appendBoolean(true);
    BooleanSetting enderChest2 =
        this.getBooleanSetting(StringTable.STR_ENDERCHEST).appendBoolean(true);

    enderChest2.protectedString2 = StringTable.STR_ENDER_CHEST;
    this.enderChest = enderChest2;
    this.shulker = this.getBooleanSetting(StringTable.STR_SHULKER).appendBoolean(false);
    this.hopper = this.getBooleanSetting(StringTable.STR_HOPPER).appendBoolean(false);
    this.other =
        this.getBooleanSetting(StringTable.STR_OTHER).appendBoolean(false).appendByte((byte) 1);
    this.colors = this.getMultiSelectSetting(StringTable.STR_COLORS);
    ArgbColorSetting chestColor2 =
        this.createArgbColorSetting(
                StringTable.STR_CHESTCOLOR, StringTable.STR_FILL, StringTable.STR_OUTLINE)
            .append(255, 160, 0, 127)
            .configure(255, 160, 0, 255);

    chestColor2.protectedString2 = StringTable.STR_CHEST;
    chestColor2.index = 1;
    this.chestColor = chestColor2;
    ArgbColorSetting trapChestColor2 =
        this.createArgbColorSetting(
                StringTable.STR_TRAPCHESTCOLOR, StringTable.STR_FILL, StringTable.STR_OUTLINE)
            .append(255, 25, 25, 80)
            .configure(255, 25, 25, 255);

    trapChestColor2.protectedString2 = StringTable.STR_TRAPCHEST;
    trapChestColor2.index = 1;
    this.trapChestColor = trapChestColor2;
    ArgbColorSetting enderChestColor2 =
        this.createArgbColorSetting(
                StringTable.STR_ENDERCHESTCOLOR, StringTable.STR_FILL, StringTable.STR_OUTLINE)
            .append(120, 0, 255, 80)
            .configure(120, 0, 255, 255);

    enderChestColor2.protectedString2 = StringTable.STR_ENDCHEST;
    enderChestColor2.index = 1;
    this.enderChestColor = enderChestColor2;
    ArgbColorSetting shulkerColor2 =
        this.createArgbColorSetting(
                StringTable.STR_SHULKERCOLOR, StringTable.STR_FILL, StringTable.STR_OUTLINE)
            .append(25, 185, 255, 80)
            .configure(25, 185, 255, 255);

    shulkerColor2.protectedString2 = StringTable.STR_SHULKER;
    shulkerColor2.index = 1;
    this.shulkerColor = shulkerColor2;
    ArgbColorSetting hopperColor2 =
        this.createArgbColorSetting(
                StringTable.STR_HOPPERCOLOR, StringTable.STR_FILL, StringTable.STR_OUTLINE)
            .append(25, 255, 25, 80)
            .configure(25, 255, 25, 255);

    hopperColor2.protectedString2 = StringTable.STR_HOPPER;
    hopperColor2.index = 1;
    this.hopperColor = hopperColor2;
    ArgbColorSetting argbColorSetting7 =
        this.createArgbColorSetting(
                StringTable.STR_OTHERCOLOR, StringTable.STR_FILL, StringTable.STR_OUTLINE)
            .append(140, 140, 140, 80)
            .configure(140, 140, 140, 255);

    argbColorSetting7.protectedString2 = StringTable.STR_OTHER;
    argbColorSetting7.index = 1;
    this.otherColor = argbColorSetting7.appendByte((byte) 1);
    FloatSetting floatSetting2 = this.getFloatSetting(StringTable.STR_MAXDISTANCE);

    floatSetting2.protectedString2 = StringTable.STR_MAX_DISTANCE;
    floatSetting2.z = 10.0F;
    floatSetting2.width = 256.0F;
    FloatSetting floatSetting4 = floatSetting2.withFloat(256.0F);

    floatSetting4.protectedString4 = StringTable.STR_INFINITY;
    this.maxDistance = floatSetting4.appendFloat(256.0F);
    this.tracers = this.getBooleanSetting(StringTable.STR_TRACERS).appendBoolean(false);
    IntSetting intSetting3;
    (intSetting3 = this.getIntSetting(StringTable.STR_LINEWIDTH).appendInt(1)).size = 1;
    intSetting3.length = 4;
    this.lineWidth =
        intSetting3.build(this.tracers, true).withProtectedString(StringTable.STR_LINE_WIDTH);
    DoubleSetting doubleSetting;
    (doubleSetting = this.getDoubleSetting(StringTable.STR_FADEDISTANCE).appendDouble(0.0)).minX =
        0.0;
    doubleSetting.z = 15.0;
    this.fadeDistance = doubleSetting.build(this.storageESP, 0);
    this.flags = new boolean[1];
    this.flags2 = new boolean[] {true};
  }

  public StorageESP(StorageESP storageESP2) {
    super(storageESP2);
    ModeSetting storageESP3 = this.getModeSetting(StringTable.STR_MODE2);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_BOX, StringTable.STR_SHADER};

    storageESP3.protectedStrings = protectedStrings2;
    storageESP3.initialized = true;
    storageESP3.visible = true;
    this.storageESP = storageESP3;
    IntSetting intSetting;
    (intSetting =
                this.getIntSetting(StringTable.STR_FPSLIMIT)
                    .withProtectedString(StringTable.STR_FPS_LIMIT))
            .size =
        50;
    IntSetting intSetting2;
    (intSetting2 = intSetting.appendInt(100)).length = 144;
    this.fpsLimit = intSetting2.withInt(144).appendByte((byte) 1).build(this.storageESP, 1);
    this.chest = this.getBooleanSetting(StringTable.STR_CHEST).appendBoolean(true);
    BooleanSetting enderChest2 =
        this.getBooleanSetting(StringTable.STR_ENDERCHEST).appendBoolean(true);

    enderChest2.protectedString2 = StringTable.STR_ENDER_CHEST;
    this.enderChest = enderChest2;
    this.shulker = this.getBooleanSetting(StringTable.STR_SHULKER).appendBoolean(false);
    this.hopper = this.getBooleanSetting(StringTable.STR_HOPPER).appendBoolean(false);
    this.other =
        this.getBooleanSetting(StringTable.STR_OTHER).appendBoolean(false).appendByte((byte) 1);
    this.colors = this.getMultiSelectSetting(StringTable.STR_COLORS);
    ArgbColorSetting chestColor2 =
        this.createArgbColorSetting(
                StringTable.STR_CHESTCOLOR, StringTable.STR_FILL, StringTable.STR_OUTLINE)
            .append(255, 160, 0, 127)
            .configure(255, 160, 0, 255);

    chestColor2.protectedString2 = StringTable.STR_CHEST;
    chestColor2.index = 1;
    this.chestColor = chestColor2;
    ArgbColorSetting trapChestColor2 =
        this.createArgbColorSetting(
                StringTable.STR_TRAPCHESTCOLOR, StringTable.STR_FILL, StringTable.STR_OUTLINE)
            .append(255, 25, 25, 80)
            .configure(255, 25, 25, 255);

    trapChestColor2.protectedString2 = StringTable.STR_TRAPCHEST;
    trapChestColor2.index = 1;
    this.trapChestColor = trapChestColor2;
    ArgbColorSetting enderChestColor2 =
        this.createArgbColorSetting(
                StringTable.STR_ENDERCHESTCOLOR, StringTable.STR_FILL, StringTable.STR_OUTLINE)
            .append(120, 0, 255, 80)
            .configure(120, 0, 255, 255);

    enderChestColor2.protectedString2 = StringTable.STR_ENDCHEST;
    enderChestColor2.index = 1;
    this.enderChestColor = enderChestColor2;
    ArgbColorSetting shulkerColor2 =
        this.createArgbColorSetting(
                StringTable.STR_SHULKERCOLOR, StringTable.STR_FILL, StringTable.STR_OUTLINE)
            .append(25, 185, 255, 80)
            .configure(25, 185, 255, 255);

    shulkerColor2.protectedString2 = StringTable.STR_SHULKER;
    shulkerColor2.index = 1;
    this.shulkerColor = shulkerColor2;
    ArgbColorSetting hopperColor2 =
        this.createArgbColorSetting(
                StringTable.STR_HOPPERCOLOR, StringTable.STR_FILL, StringTable.STR_OUTLINE)
            .append(25, 255, 25, 80)
            .configure(25, 255, 25, 255);

    hopperColor2.protectedString2 = StringTable.STR_HOPPER;
    hopperColor2.index = 1;
    this.hopperColor = hopperColor2;
    ArgbColorSetting argbColorSetting7 =
        this.createArgbColorSetting(
                StringTable.STR_OTHERCOLOR, StringTable.STR_FILL, StringTable.STR_OUTLINE)
            .append(140, 140, 140, 80)
            .configure(140, 140, 140, 255);

    argbColorSetting7.protectedString2 = StringTable.STR_OTHER;
    argbColorSetting7.index = 1;
    this.otherColor = argbColorSetting7.appendByte((byte) 1);
    FloatSetting floatSetting2 = this.getFloatSetting(StringTable.STR_MAXDISTANCE);

    floatSetting2.protectedString2 = StringTable.STR_MAX_DISTANCE;
    floatSetting2.z = 10.0F;
    floatSetting2.width = 256.0F;
    FloatSetting floatSetting4 = floatSetting2.withFloat(256.0F);

    floatSetting4.protectedString4 = StringTable.STR_INFINITY;
    this.maxDistance = floatSetting4.appendFloat(256.0F);
    this.tracers = this.getBooleanSetting(StringTable.STR_TRACERS).appendBoolean(false);
    IntSetting intSetting3;
    (intSetting3 = this.getIntSetting(StringTable.STR_LINEWIDTH).appendInt(1)).size = 1;
    intSetting3.length = 4;
    this.lineWidth =
        intSetting3.build(this.tracers, true).withProtectedString(StringTable.STR_LINE_WIDTH);
    DoubleSetting doubleSetting;
    (doubleSetting = this.getDoubleSetting(StringTable.STR_FADEDISTANCE).appendDouble(0.0)).minX =
        0.0;
    doubleSetting.z = 15.0;
    this.fadeDistance = doubleSetting.build(this.storageESP, 0);
    this.flags = new boolean[1];
    this.flags2 = new boolean[] {true};
  }

  public static StorageESP getStorageESP(ModuleManager moduleManager2) {
    return new StorageESP(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    StorageESP moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (StorageESP) createObject(StorageESPMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (StorageESP) createObject(StorageESPMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_14_4)) {
        moduleFactory3 = (StorageESP) createObject(StorageESPMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_15, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (StorageESP) createObject(StorageESPMode1_15.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V1_21_4)) {
        if (ClientState.dirty
            && minecraftVersion.matchesMinecraftVersion(
                MinecraftVersion.V1_21, MinecraftVersion.V1_21_1)) {
          moduleFactory3 = (StorageESP) createObject(StorageESPMode1_21.class, this);
        } else if (ClientState.dirty
            && minecraftVersion.matchesMinecraftVersion(
                MinecraftVersion.V1_21_4, MinecraftVersion.V1_21_4)) {
          moduleFactory3 = (StorageESP) createObject(StorageESPModeAdapter1_21_4.class, this);
        } else {
          moduleFactory3 = (StorageESP) createObject(StorageESPMode1_21_4.class, this);
        }
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_5, MinecraftVersion.V1_21_5)) {
        moduleFactory3 = (StorageESP) createObject(StorageESPMode1_21_5.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_6, MinecraftVersion.V1_21_8)) {
        moduleFactory3 = (StorageESP) createObject(StorageESPMode1_21_6.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_9, MinecraftVersion.V1_21_10)) {
        moduleFactory3 = (StorageESP) createObject(StorageESPMode1_21_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_11, MinecraftVersion.V1_21_11)) {
        if (ClientState.dirty) {
          moduleFactory3 = (StorageESP) createObject(StorageESPModeAdapter1_21_11.class, this);
        } else {
          moduleFactory3 = (StorageESP) createObject(StorageESPMode1_21_11.class, this);
        }
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V26_1, MinecraftVersion.V26_1_2)) {
        if (ClientState.dirty) {
          moduleFactory3 = (StorageESP) createObject(StorageESPModeAdapter26_1.class, this);
        } else {
          moduleFactory3 = (StorageESP) createObject(StorageESPMode26_1.class, this);
        }
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V26_2, MinecraftVersion.V26_2)) {
        if (RenderBackend.isValid()) {
          moduleFactory3 = (StorageESP) createObject(StorageESPModeAdapter26_2.class, this);
        } else {
          moduleFactory3 = (StorageESP) createObject(StorageESPMode26_2.class, this);
        }
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V26_3, MinecraftVersion.V26_3)) {
        if (RenderBackend.isValid()) {
          moduleFactory3 = (StorageESP) createObject(StorageESPModeAdapter26_3.class, this);
        } else {
          moduleFactory3 = (StorageESP) createObject(StorageESPMode26_3.class, this);
        }
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(StorageESP.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  public StorageESP append() {
    return (StorageESP) super.append();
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
    StorageESP storageESP2;
    return (((storageESP2 = this.append()) != null)
        && (storageESP2.matchesObject(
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
    StorageESP storageESP2;
    if ((storageESP2 = this.append()) != null) {
      storageESP2.execute3();
    }
  }

  @Override
  public boolean isValid() {
    StorageESP storageESP2;
    return (((storageESP2 = this.append()) != null) && (storageESP2.isValid()));
  }

  public boolean[] createBooleanArray(
      Object value, Object value2, double doubleValue, double doubleValue2, double doubleValue3) {
    StorageESP storageESP2;
    return (storageESP2 = this.append()) != null
        ? storageESP2.createBooleanArray(value, value2, doubleValue, doubleValue2, doubleValue3)
        : null;
  }

  @Override
  public boolean isReady() {
    StorageESP storageESP2;
    return (!((storageESP2 = this.append()) != null) || (storageESP2.isReady()));
  }

  public final int createInt(Object value, int intValue) {
    int height = -1;
    if (this.matchesObject11(value)
        || this.matchesObject13(value)
        || this.matchesObject10(value) | this.matchesObject14(value)) {
      height = this.chestColor.colorSetting2.height;
      if (intValue != 0) {
        height = height & 16777215 | intValue << 24;
      }
    } else if (this.matchesObject12(value)) {
      height = this.trapChestColor.colorSetting2.height;
      if (intValue != 0) {
        height = height & 16777215 | intValue << 24;
      }
    } else if (this.matchesObject5(value)) {
      height = this.enderChestColor.colorSetting2.height;
      if (intValue != 0) {
        height = height & 16777215 | intValue << 24;
      }
    } else if (this.matchesObject6(value)) {
      height = this.shulkerColor.colorSetting2.height;
      if (intValue != 0) {
        height = height & 16777215 | intValue << 24;
      }
    } else if (this.matchesObject7(value) || this.matchesObject15(value)) {
      height = this.hopperColor.colorSetting2.height;
      if (intValue != 0) {
        height = height & 16777215 | intValue << 24;
      }
    } else if (this.matchesObject8(value)) {
      height = this.otherColor.colorSetting2.height;
      if (intValue != 0) {
        height = height & 16777215 | intValue << 24;
      }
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
    int height = 2013265919;
    if (this.matchesObject11(value)
        || this.matchesObject13(value)
        || this.matchesObject10(value) | this.matchesObject14(value)) {
      height = this.chestColor.colorSetting.height;
      if (intValue != 0) {
        height = height & 16777215 | intValue << 24;
      }
    } else if (this.matchesObject12(value)) {
      height = this.trapChestColor.colorSetting.height;
      if (intValue != 0) {
        height = height & 16777215 | intValue << 24;
      }
    } else if (this.matchesObject5(value)) {
      height = this.enderChestColor.colorSetting.height;
      if (intValue != 0) {
        height = height & 16777215 | intValue << 24;
      }
    } else if (this.matchesObject6(value)) {
      height = this.shulkerColor.colorSetting.height;
      if (intValue != 0) {
        height = height & 16777215 | intValue << 24;
      }
    } else if (this.matchesObject7(value) || this.matchesObject15(value)) {
      height = this.hopperColor.colorSetting.height;
      if (intValue != 0) {
        height = height & 16777215 | intValue << 24;
      }
    } else if (this.matchesObject8(value)) {
      height = this.otherColor.colorSetting.height;
      if (intValue != 0) {
        height = height & 16777215 | intValue << 24;
      }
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

  public boolean matchesObject5(Object value) {
    StorageESP storageESP2;
    return (((storageESP2 = this.append()) != null) && (storageESP2.matchesObject5(value)));
  }

  public boolean matchesObject6(Object value) {
    StorageESP storageESP2;
    return (((storageESP2 = this.append()) != null) && (storageESP2.matchesObject6(value)));
  }

  public boolean matchesObject7(Object value) {
    StorageESP storageESP2;
    return (((storageESP2 = this.append()) != null) && (storageESP2.matchesObject7(value)));
  }

  public boolean matchesObject8(Object value) {
    StorageESP storageESP2;
    return (((storageESP2 = this.append()) != null) && (storageESP2.matchesObject8(value)));
  }

  public boolean matchesObject9(Object value) {
    StorageESP storageESP2;
    return (((storageESP2 = this.append()) != null) && (storageESP2.matchesObject9(value)));
  }

  public boolean matchesObject10(Object value) {
    StorageESP storageESP2;
    return (((storageESP2 = this.append()) != null) && (storageESP2.matchesObject10(value)));
  }

  public boolean matchesObject11(Object value) {
    StorageESP storageESP2;
    return (((storageESP2 = this.append()) != null) && (storageESP2.matchesObject11(value)));
  }

  public boolean matchesObject12(Object value) {
    StorageESP storageESP2;
    return (((storageESP2 = this.append()) != null) && (storageESP2.matchesObject12(value)));
  }

  public boolean matchesObject13(Object value) {
    StorageESP storageESP2;
    return (((storageESP2 = this.append()) != null) && (storageESP2.matchesObject13(value)));
  }

  public boolean matchesObject14(Object value) {
    StorageESP storageESP2;
    return (((storageESP2 = this.append()) != null) && (storageESP2.matchesObject14(value)));
  }

  public boolean matchesObject15(Object value) {
    StorageESP storageESP2;
    return (((storageESP2 = this.append()) != null) && (storageESP2.matchesObject15(value)));
  }

  public double getDouble(Object value) {
    StorageESP storageESP2;
    return (storageESP2 = this.append()) != null ? storageESP2.getDouble(value) : 0.0;
  }

  @Override
  public void execute2() {
    StorageESP storageESP2;
    if ((storageESP2 = this.append()) != null) {
      storageESP2.execute2();
    }
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return this.append();
  }
}
