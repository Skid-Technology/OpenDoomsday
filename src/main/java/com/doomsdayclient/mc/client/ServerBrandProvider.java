package com.doomsdayclient.mc.client;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.platform.probe.ClientProfileProbe;
import com.doomsdayclient.reflect.Reflector;

public abstract class ServerBrandProvider {
  public static ClientProfileProbe clientProfileProbe = new ClientProfileProbe(null);
  public static ClientProfileProbe clientProfileProbe2 = new ClientProfileProbe(null);
  public static ClientProfileProbe clientProfileProbe3 = new ClientProfileProbe(null);
  public static ClientProfileProbe clientProfileProbe4 = new ClientProfileProbe(null);
  public static int index;
  public static int count;
  public static int size;
  public static double x;
  public static int length;
  public double y;
  public double z;
  public double minX;
  public ModuleManager moduleManager;

  public abstract void update();

  public abstract void applyObject(Object value, Object value2);

  public static ServerBrandProvider getServerBrandProvide(ModuleManager moduleManager2) {
    ServerBrandProvider serverBrandProvide = null;

    try {
      MinecraftVersion minecraftVersion = moduleManager2.doomsDay.clientState.minecraftVersion;
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_8_9)) {
        serverBrandProvide = (ServerBrandProvider) Reflector.getObject(ServerBrand1_8_9.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, minecraftVersion, MinecraftVersion.V1_12_2)) {
        serverBrandProvide = (ServerBrandProvider) Reflector.getObject(ServerBrand1_9.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, minecraftVersion, MinecraftVersion.V1_13_2)) {
        serverBrandProvide = (ServerBrandProvider) Reflector.getObject(ServerBrand1_13.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, minecraftVersion, MinecraftVersion.V1_16_5)) {
        serverBrandProvide = (ServerBrandProvider) Reflector.getObject(ServerBrand1_14.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V26_3)) {
        serverBrandProvide = (ServerBrandProvider) Reflector.getObject(ServerBrand1_17.class);
      }

      serverBrandProvide.moduleManager = moduleManager2;
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(ServerBrandProvider.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return serverBrandProvide;
  }

  public double getDouble() {
    return x;
  }

  public int getInt() {
    return count;
  }
}
