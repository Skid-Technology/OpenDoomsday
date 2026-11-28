package com.doomsdayclient.module.movement;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.movement.spider.SpiderMode1_13;
import com.doomsdayclient.module.movement.spider.SpiderMode1_14;
import com.doomsdayclient.module.movement.spider.SpiderMode1_17;
import com.doomsdayclient.module.movement.spider.SpiderMode1_8;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public class Spider extends ClientModule {
  public final ModeSetting spider;

  public static Spider getSpider(ModuleManager moduleManager2) {
    return new Spider(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public Spider(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_SPIDER, (byte) 2);
    ModeSetting modeSetting2 = this.getModeSetting(StringTable.STR_MODE2);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {
          StringTable.STR_CLIMB,
          StringTable.STR_JUMP,
          StringTable.STR_STEP,
          StringTable.STR_SPARTANSTEP,
          StringTable.STR_MATRIX
        };

    modeSetting2.protectedStrings = protectedStrings2;
    this.spider = modeSetting2.appendInt(1);
  }

  public Spider(Spider spider2) {
    super(spider2);
    ModeSetting modeSetting2 = this.getModeSetting(StringTable.STR_MODE2);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {
          StringTable.STR_CLIMB,
          StringTable.STR_JUMP,
          StringTable.STR_STEP,
          StringTable.STR_SPARTANSTEP,
          StringTable.STR_MATRIX
        };

    modeSetting2.protectedStrings = protectedStrings2;
    this.spider = modeSetting2.appendInt(1);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    Spider moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (Spider) createObject(SpiderMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (Spider) createObject(SpiderMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (Spider) createObject(SpiderMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (Spider) createObject(SpiderMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(Spider.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  public void applyObject(
      Object value, Object value2, Object value3, Object value4, Object value5, Object value6) {
    Spider spider2;
    if ((spider2 = this.append()) != null) {
      spider2.applyObject(value, value2, value3, value4, value5, value6);
    }
  }

  public void updateObject(
      Object value, Object value2, Object value3, Object value4, Object value5, Object value6) {
    Spider spider2;
    if ((spider2 = this.append()) != null) {
      spider2.updateObject(value, value2, value3, value4, value5, value6);
    }
  }

  public Object[] createObjectArray(
      Object value, Object value2, Object value3, Object value4, Object value5) {
    Spider spider2;
    return (spider2 = this.append()) != null
        ? spider2.createObjectArray(value, value2, value3, value4, value5)
        : null;
  }

  public Spider append() {
    return (Spider) super.append();
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return this.append();
  }
}
