package com.doomsdayclient.module.render;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.event.listener.IsAdjacentFluidSameAsListener;
import com.doomsdayclient.event.listener.ShouldSideRenderListener_1_8_8;
import com.doomsdayclient.event.listener.StateImplShouldSideRenderListener;
import com.doomsdayclient.gui.component.picker.BlockEntryResolver;
import com.doomsdayclient.gui.component.picker.BlockPickerComponent;
import com.doomsdayclient.gui.component.picker.BlockPickerComponentAdapter1_8;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.block.BlockPropertyInfo;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.setting.KeybindListSetting;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public class Xray extends ClientModule implements BlockPickerComponentAdapter1_8 {
  public final IntSetting xray;
  public final ModeSetting depthMode;
  public final KeybindListSetting blocks;
  public boolean[] flags;

  public Xray(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_XRAY, (byte) 6);
    IntSetting xray2;
    (xray2 =
                this.getIntSetting(StringTable.STR_EXPOSEDDEPTH)
                    .withProtectedString(StringTable.STR_EXPOSED_DEPTH)
                    .appendInt(0))
            .size =
        0;
    xray2.length = 10;
    this.xray = xray2;
    ModeSetting modeSetting2 = this.getModeSetting(StringTable.STR_DEPTHMODE);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_PATH, StringTable.STR_STRAIGHT};

    modeSetting2.protectedStrings = protectedStrings2;
    modeSetting2.visible = true;
    modeSetting2.initialized = true;

    modeSetting2.protectedString2 = StringTable.STR_DEPTH_MODE;
    this.depthMode = modeSetting2.appendByte((byte) 1);
    this.blocks = this.getKeybindListSetting(StringTable.STR_BLOCKS).appendBlockPickerCompone(this);
    this.flags = new boolean[1];
  }

  public Xray(Xray xray2) {
    super(xray2);
    IntSetting xray3;
    (xray3 =
                this.getIntSetting(StringTable.STR_EXPOSEDDEPTH)
                    .withProtectedString(StringTable.STR_EXPOSED_DEPTH)
                    .appendInt(0))
            .size =
        0;
    xray3.length = 10;
    this.xray = xray3;
    ModeSetting modeSetting2 = this.getModeSetting(StringTable.STR_DEPTHMODE);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_PATH, StringTable.STR_STRAIGHT};

    modeSetting2.protectedStrings = protectedStrings2;
    modeSetting2.visible = true;
    modeSetting2.initialized = true;

    modeSetting2.protectedString2 = StringTable.STR_DEPTH_MODE;
    this.depthMode = modeSetting2.appendByte((byte) 1);
    this.blocks = this.getKeybindListSetting(StringTable.STR_BLOCKS).appendBlockPickerCompone(this);
    this.flags = new boolean[1];
  }

  public static Xray getXray(ModuleManager moduleManager2) {
    return new Xray(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    Xray moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (Xray) createObject(Xray1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13_1, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (Xray) createObject(Xray1_13_1.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (Xray) createObject(Xray1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V1_21_1)) {
        moduleFactory3 = (Xray) createObject(Xray1_17.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_2, MinecraftVersion.V1_21_8)) {
        moduleFactory3 = (Xray) createObject(Xray1_21_2.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_9, MinecraftVersion.V26_3)) {
        moduleFactory3 = (Xray) createObject(Xray1_21_9.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(Xray.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  public Xray append() {
    return (Xray) super.append();
  }

  public void setBlockPropertyInfo(BlockPropertyInfo blockPropertyInfo) {}

  public BlockPropertyInfo getBlockPropertyInfo() {
    Xray xray2;
    return (xray2 = this.append()) != null ? xray2.getBlockPropertyInfo() : null;
  }

  public void execute2() {
    Xray xray2;
    if ((xray2 = this.append()) != null) {
      xray2.execute2();
    }
  }

  public void execute28() {
    Xray xray2;
    if ((xray2 = this.append()) != null) {
      xray2.execute28();
    }
  }

  public boolean matchesObject(
      Object value, Object value2, Object value3, Object value4, Object value5) {
    Xray xray2;
    return (!((xray2 = this.append()) != null)
        || (xray2.matchesObject(value, value2, value3, value4, value5)));
  }

  public Object createObject(
      ShouldSideRenderListener_1_8_8 shouldSideRenderListener_1_8_8,
      Object value,
      Object value2,
      Object value3,
      Object value4) {
    Xray xray2;
    return (xray2 = this.append()) != null
        ? xray2.createObject(shouldSideRenderListener_1_8_8, value, value2, value3, value4)
        : null;
  }

  public Object createObject(
      StateImplShouldSideRenderListener stateImplShouldSideRenderListener,
      Object value,
      Object value2,
      Object value3,
      Object value4) {
    Xray xray2;
    return (xray2 = this.append()) != null
        ? xray2.createObject(stateImplShouldSideRenderListener, value, value2, value3, value4)
        : null;
  }

  public Object createObject(
      Object value,
      Object value2,
      Object value3,
      Object value4,
      Object value5,
      Object value6,
      boolean flag) {
    Xray xray2;
    return (xray2 = this.append()) != null
        ? xray2.createObject(value, value2, value3, value4, value5, value6, flag)
        : flag;
  }

  public Object findObject(Object value, Object value2) {
    Xray xray2;
    return (xray2 = this.append()) != null ? xray2.findObject(value, value2) : null;
  }

  public boolean supportsObject(Object value, Object value2) {
    Xray xray2;
    return (((xray2 = this.append()) != null) && (xray2.supportsObject(value, value2)));
  }

  public boolean containsObject(Object value, Object value2) {
    Xray xray2;
    return (((xray2 = this.append()) != null) && (xray2.containsObject(value, value2)));
  }

  public Object createObject(
      IsAdjacentFluidSameAsListener isAdjacentFluidSameAsListener,
      Object value,
      Object value2,
      Object value3,
      Object value4) {
    Xray xray2;
    return (xray2 = this.append()) != null
        ? xray2.createObject(isAdjacentFluidSameAsListener, value, value2, value3, value4)
        : null;
  }

  public boolean matchesBoolean(
      boolean flag, Object value, Object value2, Object value3, Object value4) {
    Xray xray2;
    return (xray2 = this.append()) != null
        ? xray2.matchesBoolean(flag, value, value2, value3, value4)
        : flag;
  }

  public Object createObject(
      boolean flag, Object value, Object value2, Object value3, Object value4, Object value5) {
    Xray xray2;
    return (xray2 = this.append()) != null
        ? xray2.createObject(flag, value, value2, value3, value4, value5)
        : flag;
  }

  @Override
  public float getFloat() {
    return 150.0F;
  }

  @Override
  public float computeFloat() {
    return 600.0F;
  }

  public final boolean[] getFlags() {
    return this.flags;
  }

  public boolean checkObject(Object value, Object value2) {
    Xray xray2;
    return (((xray2 = this.append()) != null) && (xray2.checkObject(value, value2)));
  }

  @Override
  public void applyBlockPickerCompone(
      BlockPickerComponent blockPickerComponent, BlockEntryResolver blockEntryResolver) {
    if (blockEntryResolver != null) {
      this.blocks.getBlockPropertyInfo().setObject(blockEntryResolver);
    }

    if (super.initialized) {
      Xray xray2;
      if ((xray2 = this.append()) != null) {
        xray2.applyBlockPickerCompone(blockPickerComponent, blockEntryResolver);
      }
    }
  }

  @Override
  public void updateBlockPickerCompone(
      BlockPickerComponent blockPickerComponent, BlockEntryResolver blockEntryResolver) {
    Xray xray2;
    if ((xray2 = this.append()) != null) {
      xray2.updateBlockPickerCompone(blockPickerComponent, blockEntryResolver);
    }
  }

  public Object readObject(Object value, Object value2) {
    Xray xray2;
    return (xray2 = this.append()) != null ? xray2.readObject(value, value2) : null;
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return this.append();
  }
}
