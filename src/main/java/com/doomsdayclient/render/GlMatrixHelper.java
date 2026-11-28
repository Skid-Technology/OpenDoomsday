package com.doomsdayclient.render;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.render.mesh.WorldRenderSubscriber;
import com.doomsdayclient.util.collections.FastArrayList;

public abstract class GlMatrixHelper {
  public FastArrayList fastArrayList = new FastArrayList();
  public FastArrayList fastArrayList2 = new FastArrayList();
  public FastArrayList fastArrayList3 = new FastArrayList();
  public ModuleManager moduleManager;
  public EventDispatchGuard eventDispatchGuard;
  public static RenderSystemSettings renderSystemSettings;

  public static GlMatrixHelper getGlMatrixHelper(ModuleManager moduleManager2) {
    GlMatrixHelper glMatrixHelper = null;

    try {
      MinecraftVersion minecraftVersion = moduleManager2.doomsDay.clientState.minecraftVersion;
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_12_2)) {
        glMatrixHelper = (GlMatrixHelper) Reflector.getObject(GlMatrixHelper1_8.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, minecraftVersion, MinecraftVersion.V1_13_2)) {
        glMatrixHelper = (GlMatrixHelper) Reflector.getObject(GlMatrixHelper1_13.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, minecraftVersion, MinecraftVersion.V1_16_5)) {
        glMatrixHelper = (GlMatrixHelper) Reflector.getObject(GlMatrixHelper1_14.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V1_19_2)) {
        glMatrixHelper = (GlMatrixHelper) Reflector.getObject(TesselatorBackendAdapter1_17.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19_3, minecraftVersion, MinecraftVersion.V26_3)) {
        glMatrixHelper = (GlMatrixHelper) Reflector.getObject(GlMatrixHelper1_19_3.class);
      }

      glMatrixHelper.moduleManager = moduleManager2;
      glMatrixHelper.eventDispatchGuard = moduleManager2.doomsDay.eventDispatchGuard;
      glMatrixHelper.execute3();
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(GlMatrixHelper.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return glMatrixHelper;
  }

  public abstract void refresh();

  public final void execute3() {
    this.setWorldRenderSubscri(this.moduleManager.blockESP);
    this.setWorldRenderSubscri(this.moduleManager.tracers);
    this.setWorldRenderSubscri(this.moduleManager.chams);
    this.setWorldRenderSubscri(this.moduleManager.storageESP);
    this.setWorldRenderSubscri(this.moduleManager.itemESP);
    this.setWorldRenderSubscri(this.moduleManager.eSP);
    this.setWorldRenderSubscri(this.moduleManager.nameTags);
    this.setWorldRenderSubscri(this.moduleManager.freeLook);
    this.setWorldRenderSubscri(this.moduleManager.backtrack);
    this.setWorldRenderSubscri(this.moduleManager.hitboxes);
    this.setWorldRenderSubscri(this.moduleManager.silentAim);
    this.setWorldRenderSubscri(this.moduleManager.logoutSpots);
    this.setWorldRenderSubscri(this.moduleManager.projectileHelper);
    this.setWorldRenderSubscri(this.moduleManager.trajectories);
    this.setWorldRenderSubscri(this.moduleManager.projectiles);
    this.setWorldRenderSubscri(this.moduleManager.targetPearl);
    this.setWorldRenderSubscri(this.moduleManager.nuker);
    this.setWorldRenderSubscri(this.moduleManager.doomsDay.commandManager.gpsCommand);
    this.setWorldRenderSubscri(this.moduleManager.hud);
    this.setWorldRenderSubscri(this.moduleManager.aimHelper);
    this.applyWorldRenderSubscri(this.moduleManager.storageESP);
    this.applyWorldRenderSubscri(this.moduleManager.chams);
    this.applyWorldRenderSubscri(this.moduleManager.itemESP);
    this.applyWorldRenderSubscri(this.moduleManager.eSP);
    this.applyWorldRenderSubscri(this.moduleManager.nameTags);
    this.applyWorldRenderSubscri(this.moduleManager.projectileHelper);
    this.onWorldRenderSubscri(this.moduleManager.nameTags);
    this.onWorldRenderSubscri(this.moduleManager.logoutSpots);
    this.onWorldRenderSubscri(this.moduleManager.hud);
    this.onWorldRenderSubscri(this.moduleManager.projectileHelper);
    this.onWorldRenderSubscri(this.moduleManager.clickGui);
    this.onWorldRenderSubscri(this.moduleManager.terminal);
    this.onWorldRenderSubscri(this.moduleManager.clientModule);
    this.onWorldRenderSubscri(this.moduleManager.clientModule2);
  }

  private final void setWorldRenderSubscri(WorldRenderSubscriber worldRenderSubscri) {
    if (worldRenderSubscri != null) {
      this.fastArrayList2.matchesObject(worldRenderSubscri);
    }
  }

  private final void applyWorldRenderSubscri(WorldRenderSubscriber worldRenderSubscriber) {
    if (worldRenderSubscriber != null) {
      this.fastArrayList.matchesObject(worldRenderSubscriber);
    }
  }

  private final void onWorldRenderSubscri(WorldRenderSubscriber worldRenderSubscriber) {
    if (worldRenderSubscriber != null) {
      this.fastArrayList3.matchesObject(worldRenderSubscriber);
    }
  }

  public final void execute4() {}

  public final void execute5() {}

  public void execute2() {}

  public abstract void clearState();

  public abstract void setBoolean(boolean booleanValue);

  public abstract void update();

  public abstract void execute();

  public abstract void reset2();

  public abstract void tick();
}
