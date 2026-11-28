package com.doomsdayclient.module.movement;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.event.listener.IsPushedEntityByWaterListener;
import com.doomsdayclient.event.listener.OnModifyAccelerationLiquidListener;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.movement.nopush.NoPushMode1_13;
import com.doomsdayclient.module.movement.nopush.NoPushMode1_14;
import com.doomsdayclient.module.movement.nopush.NoPushMode1_15;
import com.doomsdayclient.module.movement.nopush.NoPushMode1_16;
import com.doomsdayclient.module.movement.nopush.NoPushMode1_17;
import com.doomsdayclient.module.movement.nopush.NoPushMode1_18;
import com.doomsdayclient.module.movement.nopush.NoPushMode1_18_2;
import com.doomsdayclient.module.movement.nopush.NoPushMode1_8;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.text.StringTable;

public class NoPush extends ClientModule {
  public final BooleanSetting noPush =
      this.getBooleanSetting(StringTable.STR_ENTITY).appendBoolean(true);
  public final BooleanSetting liquid =
      this.getBooleanSetting(StringTable.STR_LIQUID).appendBoolean(true);
  public final BooleanSetting blocks =
      this.getBooleanSetting(StringTable.STR_BLOCKS).appendBoolean(true);

  public static NoPush getNoPush(ModuleManager moduleManager2) {
    return new NoPush(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public NoPush(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_NOPUSH, (byte) 2);
  }

  public NoPush(NoPush noPush2) {
    super(noPush2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    NoPush moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (NoPush) createObject(NoPushMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (NoPush) createObject(NoPushMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_14_4)) {
        moduleFactory3 = (NoPush) createObject(NoPushMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_15, MinecraftVersion.V1_15_2)) {
        moduleFactory3 = (NoPush) createObject(NoPushMode1_15.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_16, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (NoPush) createObject(NoPushMode1_16.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V1_17_1)) {
        moduleFactory3 = (NoPush) createObject(NoPushMode1_17.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_18, MinecraftVersion.V1_18_1)) {
        moduleFactory3 = (NoPush) createObject(NoPushMode1_18.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_18_2, MinecraftVersion.V26_3)) {
        moduleFactory3 = (NoPush) createObject(NoPushMode1_18_2.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(NoPush.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  public boolean isActive() {
    return this.blocks.isActive();
  }

  public Object createObject(
      IsPushedEntityByWaterListener isPushedEntityByWaterListener, Object value) {
    NoPush noPush2;
    return (noPush2 = this.append()) != null
        ? noPush2.createObject(isPushedEntityByWaterListener, value)
        : null;
  }

  public Object createObject(
      OnModifyAccelerationLiquidListener onModifyAccelerationLiquidListener,
      Object value,
      Object value2,
      Object value3,
      Object value4,
      Object value5) {
    NoPush noPush2;
    return (noPush2 = this.append()) != null
        ? noPush2.createObject(
            onModifyAccelerationLiquidListener, value, value2, value3, value4, value5)
        : null;
  }

  public boolean matchesObject5(Object value) {
    NoPush noPush2;
    return (((noPush2 = this.append()) != null) && (noPush2.matchesObject5(value)));
  }

  public NoPush append() {
    return (NoPush) super.append();
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return this.append();
  }
}
