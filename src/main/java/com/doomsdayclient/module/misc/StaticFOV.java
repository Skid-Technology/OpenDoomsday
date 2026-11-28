package com.doomsdayclient.module.misc;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.misc.staticfov.StaticFOVMode26_1;
import com.doomsdayclient.module.misc.staticfov.StaticFOVModeAdapter26_1;
import com.doomsdayclient.setting.FloatSetting;
import com.doomsdayclient.text.StringTable;

public class StaticFOV extends ClientModule {
  public final FloatSetting staticFOV;
  public boolean running;
  public float height;

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return true;
  }

  public static StaticFOV getStaticFOV(ModuleManager moduleManager2) {
    return new StaticFOV(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    try {
      if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V26_1)) {
        return (ModuleFactory) createObject(StaticFOVMode26_1.class, this);
      }

      return (ModuleFactory) createObject(StaticFOVModeAdapter26_1.class, this);
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(StaticFOV.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  private StaticFOV(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_STATICFOV, (byte) 5);
    FloatSetting staticFOV2;
    (staticFOV2 = this.getFloatSetting(StringTable.STR_FOV).appendFloat(120.0F)).z = 10.0F;
    staticFOV2.width = 170.0F;
    this.staticFOV = staticFOV2;
  }

  public StaticFOV(StaticFOV staticFOV2) {
    super(staticFOV2);
    FloatSetting staticFOV3;
    (staticFOV3 = this.getFloatSetting(StringTable.STR_FOV).appendFloat(120.0F)).z = 10.0F;
    staticFOV3.width = 170.0F;
    this.staticFOV = staticFOV3;
  }

  @Override
  public void execute7() {
    if (super.moduleManager.minecraftBridge.minecraftGameBridge != null) {
      this.running = true;
      this.height = this.getFloat2();
    }
  }

  public float createFloat(float floatValue, boolean flag, boolean flag2) {
    if (super.moduleManager.minecraftBridge.minecraftGameBridge == null) {
      return floatValue;
    } else if (flag2) {
      return floatValue > 50.0F ? this.staticFOV.getX() : floatValue;
    } else {
      if (this.running) {
        this.running = false;
        if (this.getFloat2() == this.height) {
          if (floatValue > 50.0F && flag) {
            return this.staticFOV.getX();
          }

          return floatValue;
        }
      }

      return floatValue > 50.0F ? this.staticFOV.getX() : floatValue;
    }
  }

  public double createDouble(double doubleValue, boolean flag) {
    if (super.moduleManager.minecraftBridge.minecraftGameBridge == null) {
      return doubleValue;
    } else {
      if (this.running) {
        this.running = false;
        if (this.getFloat2() == this.height) {
          if (doubleValue > 50.0 && flag) {
            return this.staticFOV.getX();
          }

          return doubleValue;
        }
      }

      return doubleValue > 50.0 ? this.staticFOV.getX() : doubleValue;
    }
  }

  public void execute2() {
    StaticFOV staticFOV2;
    if ((staticFOV2 = (StaticFOV) this.append()) != null) {
      staticFOV2.execute2();
    }
  }
}
