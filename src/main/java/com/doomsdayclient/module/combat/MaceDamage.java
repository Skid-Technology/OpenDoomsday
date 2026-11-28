package com.doomsdayclient.module.combat;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.combat.macedamage.MaceDamageMode1_20_5;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.text.StringTable;

public class MaceDamage extends ClientModule {
  public final IntSetting maceDamage;
  public final BooleanSetting maxPower;
  public final BooleanSetting packetDisable;

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return (super.moduleManager.matchesConstantTimeEquals(constantTimeEquals)
        && MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_20_5));
  }

  public static MaceDamage getMaceDamage(ModuleManager moduleManager2) {
    return new MaceDamage(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    MaceDamage moduleFactory3 = null;

    try {
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_20_5, MinecraftVersion.V26_3)) {
        moduleFactory3 = (MaceDamage) createObject(MaceDamageMode1_20_5.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(MaceDamage.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  private MaceDamage(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_MACEDAMAGE, (byte) 3);
    IntSetting maceDamage2;
    (maceDamage2 =
                this.getIntSetting(StringTable.STR_POWER)
                    .withProtectedString(StringTable.STR_MACE_POWER)
                    .appendProtectedString(StringTable.STR_SIMULATES_A_FALL_FROM_THIS_DISTANC)
                    .appendInt(22))
            .size =
        1;
    maceDamage2.length = 170;
    this.maceDamage = maceDamage2;
    BooleanSetting maxPower2 = this.getBooleanSetting(StringTable.STR_MAXPOWER);

    maxPower2.protectedString2 = StringTable.STR_MAXIMUM_MACE_POWER;
    this.maxPower = maxPower2;
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.protectedString29);

    booleanSetting3.protectedString2 = StringTable.STR_PACKET_DISABLE;
    this.packetDisable =
        booleanSetting3.appendProtectedString(StringTable.STR_DOES_NOT_SEND_MOVEMENT_PACKETS_IF);
  }

  public MaceDamage(MaceDamage maceDamage2) {
    super(maceDamage2);
    IntSetting maceDamage3;
    (maceDamage3 =
                this.getIntSetting(StringTable.STR_POWER)
                    .withProtectedString(StringTable.STR_MACE_POWER)
                    .appendProtectedString(StringTable.STR_SIMULATES_A_FALL_FROM_THIS_DISTANC)
                    .appendInt(22))
            .size =
        1;
    maceDamage3.length = 170;
    this.maceDamage = maceDamage3;
    BooleanSetting maxPower2 = this.getBooleanSetting(StringTable.STR_MAXPOWER);

    maxPower2.protectedString2 = StringTable.STR_MAXIMUM_MACE_POWER;
    this.maxPower = maxPower2;
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.protectedString29);

    booleanSetting3.protectedString2 = StringTable.STR_PACKET_DISABLE;
    this.packetDisable =
        booleanSetting3.appendProtectedString(StringTable.STR_DOES_NOT_SEND_MOVEMENT_PACKETS_IF);
  }
}
