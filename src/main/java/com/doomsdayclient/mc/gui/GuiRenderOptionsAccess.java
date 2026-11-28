package com.doomsdayclient.mc.gui;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.VersionedAccessor;
import com.doomsdayclient.reflect.Reflector;

public abstract class GuiRenderOptionsAccess extends VersionedAccessor {
  public static GuiRenderOptionsAccess getGuiRenderOptionsAc(MinecraftVersion minecraftVersion) {
    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_12_2)) {
        return (GuiRenderOptionsAccess) Reflector.getObject(GuiRenderOptionsAccess1_8.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, minecraftVersion, MinecraftVersion.V1_13_2)) {
        return (GuiRenderOptionsAccess) Reflector.getObject(GuiRenderOptionsAccess1_13.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, minecraftVersion, MinecraftVersion.V1_14_4)) {
        return (GuiRenderOptionsAccess) Reflector.getObject(GuiButtonWidgetAccess1_14.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_15, minecraftVersion, MinecraftVersion.V1_15_2)) {
        return (GuiRenderOptionsAccess) Reflector.getObject(GuiButtonWidgetAccess1_15.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_16, minecraftVersion, MinecraftVersion.V1_16_5)) {
        return (GuiRenderOptionsAccess) Reflector.getObject(GuiButtonWidgetAccess1_16.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V1_19_2)) {
        return (GuiRenderOptionsAccess) Reflector.getObject(GuiRenderOptionsAccess1_17.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19_3, minecraftVersion, MinecraftVersion.V1_19_3)) {
        return (GuiRenderOptionsAccess) Reflector.getObject(GuiRenderOptionsAccess1_19_3.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19_4, minecraftVersion, MinecraftVersion.V1_19_4)) {
        return (GuiRenderOptionsAccess) Reflector.getObject(GuiRenderOptionsAccess1_19_4.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_20, minecraftVersion, MinecraftVersion.V1_20_1)) {
        return (GuiRenderOptionsAccess) Reflector.getObject(GuiRenderOptionsAccess1_20.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_20_2, minecraftVersion, MinecraftVersion.V1_21_1)) {
        return (GuiRenderOptionsAccess) Reflector.getObject(GuiRenderOptionsAccess1_20_2.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_2, minecraftVersion, MinecraftVersion.V26_3)) {
        return (GuiRenderOptionsAccess) Reflector.getObject(GuiRenderOptionsAccess1_21_2.class);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(GuiRenderOptionsAccess.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  public abstract void update();
}
