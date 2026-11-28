package com.doomsdayclient.module.misc;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.misc.pingspoof.PingSpoofMode1_13;
import com.doomsdayclient.module.misc.pingspoof.PingSpoofMode1_14;
import com.doomsdayclient.module.misc.pingspoof.PingSpoofMode1_17;
import com.doomsdayclient.module.misc.pingspoof.PingSpoofMode1_8;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.RangeIntSetting;
import com.doomsdayclient.text.StringTable;

public class PingSpoof extends ClientModule {
  public final RangeIntSetting pingSpoof;
  public final BooleanSetting booleanSetting2;

  private BooleanSetting readBooleanSetting() {
    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_17)) {
      return null;
    } else {
      BooleanSetting booleanSetting4 =
          this.getBooleanSetting(StringTable.STR_DELAYTRANSACTION)
              .appendBoolean(false)
              .appendByte((byte) 1);

      booleanSetting4.protectedString2 = StringTable.STR_DELAY_TRANSACTION_PACKETS;
      return booleanSetting4;
    }
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  private PingSpoof(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_PINGSPOOF, (byte) 5);
    RangeIntSetting rangeIntSetting;
    (rangeIntSetting = this.getRangeIntSetting(StringTable.STR_DELAY)).capacity = 10;
    rangeIntSetting.offset = 500;
    this.pingSpoof = rangeIntSetting.append(100, 110);
    this.booleanSetting2 = this.readBooleanSetting();
  }

  public PingSpoof(PingSpoof pingSpoof2) {
    super(pingSpoof2);
    RangeIntSetting rangeIntSetting;
    (rangeIntSetting = this.getRangeIntSetting(StringTable.STR_DELAY)).capacity = 10;
    rangeIntSetting.offset = 500;
    this.pingSpoof = rangeIntSetting.append(100, 110);
    this.booleanSetting2 = this.readBooleanSetting();
  }

  public static PingSpoof getPingSpoof(ModuleManager moduleManager2) {
    return new PingSpoof(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    PingSpoof moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (PingSpoof) createObject(PingSpoofMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (PingSpoof) createObject(PingSpoofMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (PingSpoof) createObject(PingSpoofMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (PingSpoof) createObject(PingSpoofMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(PingSpoof.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  public void setObject7(Object object7) {
    if (this.append() != null) {
      this.append().setObject7(object7);
    }
  }

  public PingSpoof append() {
    return (PingSpoof) super.append();
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return this.append();
  }
}
