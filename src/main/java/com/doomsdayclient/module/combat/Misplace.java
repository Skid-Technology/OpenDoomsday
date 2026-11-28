package com.doomsdayclient.module.combat;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.combat.misplace.MisplaceMode1_13;
import com.doomsdayclient.module.combat.misplace.MisplaceMode1_14;
import com.doomsdayclient.module.combat.misplace.MisplaceMode1_15;
import com.doomsdayclient.module.combat.misplace.MisplaceMode1_16_2;
import com.doomsdayclient.module.combat.misplace.MisplaceMode1_17;
import com.doomsdayclient.module.combat.misplace.MisplaceMode1_18;
import com.doomsdayclient.module.combat.misplace.MisplaceMode1_19;
import com.doomsdayclient.module.combat.misplace.MisplaceMode1_21_2;
import com.doomsdayclient.module.combat.misplace.MisplaceMode1_21_4;
import com.doomsdayclient.module.combat.misplace.MisplaceMode1_21_5;
import com.doomsdayclient.module.combat.misplace.MisplaceMode1_8_9;
import com.doomsdayclient.module.combat.misplace.MisplaceMode1_9;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.setting.DoubleSetting;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public class Misplace extends ClientModule {
  public final DoubleSetting misplace;
  public final DoubleSetting maxDistance;

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return (super.moduleManager.matchesConstantTimeEquals(constantTimeEquals)
        && !super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
            MinecraftVersion.V1_16, MinecraftVersion.V1_16_1));
  }

  public static Misplace getMisplace(ModuleManager moduleManager2) {
    return new Misplace(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    Misplace moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_8_9)) {
        moduleFactory3 = (Misplace) createObject(MisplaceMode1_8_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (Misplace) createObject(MisplaceMode1_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (Misplace) createObject(MisplaceMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_14_4)) {
        moduleFactory3 = (Misplace) createObject(MisplaceMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_15, MinecraftVersion.V1_15_2)) {
        moduleFactory3 = (Misplace) createObject(MisplaceMode1_15.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_16_2, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (Misplace) createObject(MisplaceMode1_16_2.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V1_17_1)) {
        moduleFactory3 = (Misplace) createObject(MisplaceMode1_17.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_18, MinecraftVersion.V1_18_2)) {
        moduleFactory3 = (Misplace) createObject(MisplaceMode1_18.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19, MinecraftVersion.V1_21_1)) {
        moduleFactory3 = (Misplace) createObject(MisplaceMode1_19.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_2, MinecraftVersion.V1_21_3)) {
        moduleFactory3 = (Misplace) createObject(MisplaceMode1_21_2.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_4, MinecraftVersion.V1_21_4)) {
        moduleFactory3 = (Misplace) createObject(MisplaceMode1_21_4.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_5, MinecraftVersion.V26_3)) {
        moduleFactory3 = (Misplace) createObject(MisplaceMode1_21_5.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(Misplace.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  private Misplace(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_MISPLACE, (byte) 3);
    DoubleSetting misplace2;
    (misplace2 = this.getDoubleSetting(StringTable.STR_APPROACHDISTANCE)).minX = 0.1;
    misplace2.z = 2.0;
    DoubleSetting doubleSetting = misplace2.appendDouble(1.0);
    ProtectedString protectedString22 = StringTable.STR_APPROACH_DISTANCE;
    misplace2 = doubleSetting;
    doubleSetting.protectedString2 = protectedString22;
    this.misplace = misplace2;
    (misplace2 = this.getDoubleSetting(StringTable.STR_MAXDISTANCE)).minX = 4.0;
    misplace2.z = 16.0;
    doubleSetting = misplace2.appendDouble(6.0);
    protectedString22 = StringTable.STR_MAX_RANGE;
    misplace2 = doubleSetting;
    doubleSetting.protectedString2 = protectedString22;
    this.maxDistance = misplace2;
    if (WindowsEnvironmentKeys.getProtectedString5().matchesProtectedString(StringTable.STR_RU)) {
      super.protectedString3 = StringTable.STR_SYMBOL_D130;
    } else {
      super.protectedString3 = StringTable.STR_VISUALLY_BRINGS_OTHER_PLAYERS_CLOS;
    }
  }

  public Misplace(Misplace misplace2) {
    super(misplace2);
    DoubleSetting doubleSetting;
    (doubleSetting = this.getDoubleSetting(StringTable.STR_APPROACHDISTANCE)).minX = 0.1;
    doubleSetting.z = 2.0;
    DoubleSetting misplace3 = doubleSetting.appendDouble(1.0);

    misplace3.protectedString2 = StringTable.STR_APPROACH_DISTANCE;
    this.misplace = misplace3;
    DoubleSetting doubleSetting3;
    (doubleSetting3 = this.getDoubleSetting(StringTable.STR_MAXDISTANCE)).minX = 4.0;
    doubleSetting3.z = 16.0;
    DoubleSetting maxDistance2 = doubleSetting3.appendDouble(6.0);

    maxDistance2.protectedString2 = StringTable.STR_MAX_RANGE;
    this.maxDistance = maxDistance2;
  }

  @Override
  public float createFloat() {
    return 120.0F;
  }

  @Override
  public float getFloat() {
    return 120.0F;
  }
}
