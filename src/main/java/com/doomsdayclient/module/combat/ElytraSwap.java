package com.doomsdayclient.module.combat;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.combat.elytraswap.ElytraSwapMode1_13;
import com.doomsdayclient.module.combat.elytraswap.ElytraSwapMode1_14;
import com.doomsdayclient.module.combat.elytraswap.ElytraSwapMode1_17;
import com.doomsdayclient.module.combat.elytraswap.ElytraSwapMode1_9;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.setting.KeybindSetting;
import com.doomsdayclient.text.StringTable;

public class ElytraSwap extends ClientModule {
  public final KeybindSetting elytraSwap =
      this.findKeybindSetting(StringTable.protectedString22).configure();
  public final BooleanSetting instantClick =
      this.getBooleanSetting(StringTable.STR_INSTANTCLICK)
          .appendBoolean(false)
          .appendByte((byte) 1);
  public final BooleanSetting useTempHotbarSlot =
      this.getBooleanSetting(StringTable.STR_USETEMPHOTBARSLOT)
          .appendBoolean(true)
          .appendByte((byte) 1);
  public final IntSetting tempHotbarSlot;
  public final IntSetting delay;

  public static ElytraSwap getElytraSwap(ModuleManager moduleManager2) {
    return new ElytraSwap(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return (super.moduleManager.matchesConstantTimeEquals(constantTimeEquals)
        && super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
            MinecraftVersion.V1_9));
  }

  @Override
  public ModuleFactory getModuleFactory() {
    ElytraSwap moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (ElytraSwap) createObject(ElytraSwapMode1_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (ElytraSwap) createObject(ElytraSwapMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (ElytraSwap) createObject(ElytraSwapMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (ElytraSwap) createObject(ElytraSwapMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(ElytraSwap.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  private ElytraSwap(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_ELYTRASWAP, (byte) 3);
    IntSetting intSetting;
    (intSetting = this.getIntSetting(StringTable.STR_TEMPHOTBARSLOT)).size = 1;
    intSetting.length = 9;
    this.tempHotbarSlot =
        intSetting.appendInt(9).appendByte((byte) 1).append2(this.useTempHotbarSlot, true);
    IntSetting intSetting2;
    (intSetting2 = this.getIntSetting(StringTable.STR_DELAY)).size = 50;
    intSetting2.length = 180;
    this.delay = intSetting2.appendInt(75).append2(this.instantClick, false).appendByte((byte) 1);
  }

  public ElytraSwap(ElytraSwap elytraSwap2) {
    super(elytraSwap2);
    IntSetting intSetting;
    (intSetting = this.getIntSetting(StringTable.STR_TEMPHOTBARSLOT)).size = 1;
    intSetting.length = 9;
    this.tempHotbarSlot =
        intSetting.appendInt(9).appendByte((byte) 1).append2(this.useTempHotbarSlot, true);
    IntSetting intSetting2;
    (intSetting2 = this.getIntSetting(StringTable.STR_DELAY)).size = 50;
    intSetting2.length = 180;
    this.delay = intSetting2.appendInt(75).append2(this.instantClick, false).appendByte((byte) 1);
  }

  @Override
  public void setKeyNameRegistry(KeyNameRegistry keyNameRegistry) {
    ElytraSwap elytraSwap2;
    if ((elytraSwap2 = this.append()) != null) {
      elytraSwap2.setKeyNameRegistry(keyNameRegistry);
    }
  }

  public ElytraSwap append() {
    return (ElytraSwap) super.append();
  }

  public boolean isActive() {
    if (super.moduleManager.autoArmor != null
        && super.moduleManager.autoArmor.initialized
        && super.moduleManager.autoArmor.isActive3()) {
      return false;
    } else {
      return (!(super.moduleManager.autoTotem != null
          && super.moduleManager.autoTotem.initialized
          && super.moduleManager.autoTotem.isActive3()));
    }
  }

  public boolean isActive3() {
    ElytraSwap elytraSwap2;
    return (((elytraSwap2 = this.append()) != null) && (elytraSwap2.isActive3()));
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return this.append();
  }
}
