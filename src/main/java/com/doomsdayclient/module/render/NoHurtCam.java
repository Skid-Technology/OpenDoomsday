package com.doomsdayclient.module.render;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.render.nohurtcam.NoHurtCamMode1_13;
import com.doomsdayclient.module.render.nohurtcam.NoHurtCamMode1_14;
import com.doomsdayclient.module.render.nohurtcam.NoHurtCamMode1_17;
import com.doomsdayclient.module.render.nohurtcam.NoHurtCamMode1_8;
import com.doomsdayclient.text.StringTable;

public class NoHurtCam extends ClientModule {
  public NoHurtCam(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_NOHURTCAM, (byte) 6);
  }

  public NoHurtCam(NoHurtCam noHurtCam) {
    super(noHurtCam);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public static NoHurtCam getNoHurtCam(ModuleManager moduleManager2) {
    return new NoHurtCam(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    try {
      MinecraftVersion minecraftVersion = MinecraftVersion.minecraftVersion;
      if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        return (ModuleFactory) createObject(NoHurtCamMode1_8.class, this);
      }

      if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        return (ModuleFactory) createObject(NoHurtCamMode1_13.class, this);
      }

      if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        return (ModuleFactory) createObject(NoHurtCamMode1_14.class, this);
      }

      if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        return (ModuleFactory) createObject(NoHurtCamMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(NoHurtCam.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  @Override
  public boolean isActive6() {
    NoHurtCam noHurtCam;
    return (((noHurtCam = this.append()) != null) && (noHurtCam.isActive6()));
  }

  public NoHurtCam append() {
    return (NoHurtCam) super.append();
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return this.append();
  }
}
