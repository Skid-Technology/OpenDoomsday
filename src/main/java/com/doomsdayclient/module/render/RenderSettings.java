package com.doomsdayclient.module.render;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.render.RenderBackend;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.ColorSetting;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.setting.KeybindSetting;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.setting.Setting;
import com.doomsdayclient.setting.visitor.FrameLimitSettingListener;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;

public final class RenderSettings extends ClientModule implements FrameLimitSettingListener {
  private final ModeSetting mode;
  private BooleanSetting booleanSetting2;
  private BooleanSetting cursor;
  private ModeSetting fPS;
  private IntSetting cusomFPS;
  private ModeSetting overlayQuality;
  private boolean running;

  static {
    MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_13);
    MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V26_1);
    MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V26_3);
  }

  private RenderSettings(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_RENDERMODE, (byte) 6);
    ModeSetting modeSetting = this.getModeSetting(StringTable.STR_MODE2);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {
          StringTable.STR_NORMAL,
          StringTable.STR_SWAP,
          StringTable.STR_OVERLAY,
          StringTable.STR_OVERLAY_2,
          StringTable.STR_OVERLAY_3
        };
    ModeSetting overlayQuality2 = modeSetting;
    modeSetting.protectedStrings = protectedStrings2;
    overlayQuality2.visible = true;
    overlayQuality2.initialized = true;
    this.mode =
        overlayQuality2
            .appendBooleanArray(
                matchesInt(0), matchesInt(1), matchesInt(2), matchesInt(3), matchesInt(4))
            .appendRenderSettings(this);
    BooleanSetting booleanSetting22;
    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_21_6)) {
      booleanSetting22 = null;
    } else {
      BooleanSetting booleanSetting4 = this.getBooleanSetting(StringTable.STR_INVENTORYFIX);

      booleanSetting4.protectedString2 = StringTable.STR_INVENTORY_FIX;
      booleanSetting22 = booleanSetting4.appendBoolean(true).append2(this.mode, 1, 2, 3);
    }

    this.booleanSetting2 = booleanSetting22;
    this.cursor =
        this.getBooleanSetting(StringTable.STR_CURSOR)
            .appendBoolean(false)
            .build(this.mode, 1, 2, 3, 4);
    modeSetting = this.getModeSetting(StringTable.STR_FPS);
    protectedStrings2 =
        new ProtectedString[] {
          StringTable.STR_AUTO,
          StringTable.STR_VSYNC,
          StringTable.STR_MCSYNC,
          StringTable.STR_CUSTOM
        };
    overlayQuality2 = modeSetting;
    modeSetting.protectedStrings = protectedStrings2;
    overlayQuality2.visible = true;
    overlayQuality2.initialized = true;
    this.fPS = overlayQuality2.build(this.mode, 2).appendByte((byte) 1);
    IntSetting intSetting;
    (intSetting = this.getIntSetting(StringTable.STR_CUSOMFPS)).size = 20;
    intSetting.length = 200;
    this.cusomFPS =
        intSetting.appendInt(120).build(this.mode, 2).build(this.fPS, 3).appendByte((byte) 1);
    modeSetting = this.getModeSetting(StringTable.STR_OVERLAYQUALITY);
    ProtectedString protectedString23 = StringTable.STR_OVERLAY_QUALITY;
    overlayQuality2 = modeSetting;
    modeSetting.protectedString2 = protectedString23;
    protectedStrings2 = new ProtectedString[] {StringTable.STR_FULL, StringTable.STR_HALF};
    overlayQuality2.protectedStrings = protectedStrings2;
    ModeSetting modeSetting2;
    (modeSetting2 = overlayQuality2.appendInt(0)).visible = true;
    (overlayQuality2 = modeSetting2.build(this.mode, 2, 3).appendByte((byte) 1)).initialized = true;
    this.overlayQuality = overlayQuality2;
    this.running =
        MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_21_6);
    super.initialized = false;
  }

  public final boolean supportsSetting(Setting setting) {
    return (this.mode == setting);
  }

  @Override
  public final int getInt() {
    return ClientState.cancelled ? 0 : 0;
  }

  @Override
  public final BooleanSetting getBooleanSetting() {
    return null;
  }

  @Override
  public final ColorSetting getColorSetting() {
    return null;
  }

  @Override
  public final KeybindSetting getKeybindSetting() {
    return null;
  }

  public final boolean isActive() {
    return ((!RenderBackend.isActive() ? false : false));
  }

  public final boolean isActive3() {
    if (RenderBackend.isValid()) {
      ;
    }

    return false;
  }

  public final boolean isActive4() {
    return ((!this.running && this.booleanSetting2 != null) && (this.booleanSetting2.isActive()));
  }

  @Override
  public final boolean isActive5() {
    return false;
  }

  @Override
  public final boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    if (constantTimeEquals != null && constantTimeEquals.isActive()) {
      FastArrayList fastArrayList2 = new FastArrayList();
      if (matchesInt(0)) {
        fastArrayList2.matchesObject(getProtectedString(0));
      }

      if (matchesInt(1)) {
        fastArrayList2.matchesObject(getProtectedString(1));
      }

      if (matchesInt(2)) {
        fastArrayList2.matchesObject(getProtectedString(2));
      }

      if (matchesInt(3)) {
        fastArrayList2.matchesObject(getProtectedString(3));
      }

      if (matchesInt(4)) {
        fastArrayList2.matchesObject(getProtectedString(4));
      }

      return (fastArrayList2.getIndex() > 1);
    } else {
      return false;
    }
  }

  @Override
  public final boolean canRun() {
    return true;
  }

  public static RenderSettings getRenderSettings(ModuleManager moduleManager2) {
    return new RenderSettings(moduleManager2);
  }

  @Override
  public final ModuleFactory getModuleFactory() {
    return this;
  }

  private static boolean matchesInt(int intValue) {
    if (intValue == 0) {
      return true;
    } else {
      if (!ClientState.cancelled) {
        ;
      }

      return false;
    }
  }

  private static ProtectedString getProtectedString(int intValue) {
    if (intValue == 0) {
      return StringTable.STR_NORMAL;
    } else if (intValue == 1) {
      return StringTable.STR_SWAP;
    } else if (intValue == 2) {
      return StringTable.STR_OVERLAY;
    } else if (intValue == 3) {
      return StringTable.STR_OVERLAY_2;
    } else {
      return intValue == 4 ? StringTable.STR_OVERLAY_3 : StringTable.STR_SYMBOL_3F;
    }
  }
}
