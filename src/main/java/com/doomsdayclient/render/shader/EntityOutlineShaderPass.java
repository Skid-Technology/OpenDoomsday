package com.doomsdayclient.render.shader;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.reflect.Reflector;

public class EntityOutlineShaderPass {
  public ModuleManager moduleManager;

  public static EntityOutlineShaderPass getEntityOutlineShade(ModuleManager moduleManager2) {
    EntityOutlineShaderPass entityOutlineShade = null;

    try {
      MinecraftVersion minecraftVersion = moduleManager2.doomsDay.clientState.minecraftVersion;
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_12_2)) {
        entityOutlineShade =
            (EntityOutlineShaderPass) Reflector.getObject(EntityOutlineShaderPass1_8.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, minecraftVersion, MinecraftVersion.V1_13_2)) {
        entityOutlineShade =
            (EntityOutlineShaderPass) Reflector.getObject(EntityOutlineShaderPass1_13.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, minecraftVersion, MinecraftVersion.V1_14_4)) {
        entityOutlineShade =
            (EntityOutlineShaderPass) Reflector.getObject(EntityOutlineShaderPass1_14.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_15, minecraftVersion, MinecraftVersion.V1_16_5)) {
        entityOutlineShade =
            (EntityOutlineShaderPass) Reflector.getObject(EntityOutlineShaderPass1_15.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V1_21_1)) {
        entityOutlineShade =
            (EntityOutlineShaderPass) Reflector.getObject(EntityOutlineShaderPass1_17.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_2, minecraftVersion, MinecraftVersion.V1_21_3)) {
        entityOutlineShade =
            (EntityOutlineShaderPass) Reflector.getObject(EntityOutlineShaderPass1_21_2.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_4, minecraftVersion, MinecraftVersion.V1_21_4)) {
        entityOutlineShade =
            (EntityOutlineShaderPass) Reflector.getObject(EntityOutlineShaderPass1_21_4.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_5, minecraftVersion, MinecraftVersion.V26_3)) {
        entityOutlineShade =
            (EntityOutlineShaderPass) Reflector.getObject(EntityOutlineShaderPass1_21_5.class);
      }

      if (entityOutlineShade == null) {
        entityOutlineShade = new EntityOutlineShaderPass();
      }

      entityOutlineShade.moduleManager = moduleManager2;
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(EntityOutlineShaderPass.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    if (entityOutlineShade == null) {
      entityOutlineShade = new EntityOutlineShaderPass();
    }

    return entityOutlineShade;
  }

  public Object getObject() {
    return null;
  }

  public Object readObject() {
    return null;
  }

  public void execute() {}

  public void setObject(Object object) {}

  public void applyFloat(float floatValue, float floatValue2) {}

  public void updateFloat(float floatValue, float floatValue2) {}

  public void setInt(int intValue) {}

  public void tick() {}

  public void update() {}

  public void onUpdate() {}

  public boolean isActive() {
    return false;
  }
}
