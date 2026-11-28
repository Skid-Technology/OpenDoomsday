package com.doomsdayclient.module.render;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.render.antiinvis.AntiInvisAdapter1_13;
import com.doomsdayclient.module.render.antiinvis.AntiInvisAdapter1_14;
import com.doomsdayclient.module.render.antiinvis.AntiInvisAdapter1_17;
import com.doomsdayclient.module.render.antiinvis.AntiInvisAdapter1_8;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.text.StringTable;

public class AntiInvis extends ClientModule {
  public BooleanSetting antiInvis =
      this.getBooleanSetting(StringTable.STR_PLAYERS).appendBoolean(true);
  public BooleanSetting monsters =
      this.getBooleanSetting(StringTable.STR_MONSTERS).appendBoolean(true);
  public BooleanSetting animals =
      this.getBooleanSetting(StringTable.STR_ANIMALS).appendBoolean(false);
  public BooleanSetting other = this.getBooleanSetting(StringTable.STR_OTHER).appendBoolean(false);

  public AntiInvis(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_ANTIINVIS, (byte) 6);
  }

  public AntiInvis(AntiInvis antiInvis2) {
    super(antiInvis2);
  }

  public static AntiInvis getAntiInvis(ModuleManager moduleManager2) {
    return new AntiInvis(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    AntiInvis moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (AntiInvis) createObject(AntiInvisAdapter1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (AntiInvis) createObject(AntiInvisAdapter1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (AntiInvis) createObject(AntiInvisAdapter1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (AntiInvis) createObject(AntiInvisAdapter1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(AntiInvis.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  @Override
  public void execute3() {
    AntiInvis antiInvis2;
    if ((antiInvis2 = this.append()) != null) {
      antiInvis2.execute3();
    }
  }

  @Override
  public void onObject(Object value) {
    AntiInvis antiInvis2;
    if ((antiInvis2 = this.append()) != null) {
      antiInvis2.onObject(value);
    }
  }

  public double getDouble(Object value) {
    AntiInvis antiInvis2;
    return (antiInvis2 = this.append()) != null ? antiInvis2.getDouble(value) : 0.0;
  }

  public boolean matchesObject5(Object value) {
    AntiInvis antiInvis2;
    return (((antiInvis2 = this.append()) != null) && (antiInvis2.matchesObject5(value)));
  }

  public boolean matchesObject6(Object value) {
    AntiInvis antiInvis2;
    return (((antiInvis2 = this.append()) != null) && (antiInvis2.matchesObject6(value)));
  }

  public boolean matchesObject7(Object value) {
    AntiInvis antiInvis2;
    return (((antiInvis2 = this.append()) != null) && (antiInvis2.matchesObject7(value)));
  }

  public boolean matchesObject8(Object value) {
    AntiInvis antiInvis2;
    return (((antiInvis2 = this.append()) != null) && (antiInvis2.matchesObject8(value)));
  }

  public final boolean matchesObject9(Object value) {
    if (this.matchesObject5(value)) {
      return false;
    } else if (this.matchesObject6(value)) {
      return false;
    } else {
      return (!(this.matchesObject7(value)));
    }
  }

  public AntiInvis append() {
    return (AntiInvis) super.append();
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return this.append();
  }
}
