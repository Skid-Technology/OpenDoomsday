package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.PreTickHook;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.window.ScaledResolutionAccess;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.render.pipeline.DrawContextHelper;
import com.doomsdayclient.util.collections.FastArrayList;

public class PreTickListener extends PreTickHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public DoomsDay doomsDay;
  public boolean enabled;
  public boolean active;
  public static DrawContextHelper drawContextHelper;
  public int index;

  public PreTickListener(DoomsDay doomsDay2) {
    this.doomsDay = doomsDay2;
    this.eventDispatchGuard = doomsDay2.eventDispatchGuard;
    ModuleManager moduleManager;
    if ((moduleManager = doomsDay2.moduleManager) != null) {
      this.setClientModule(moduleManager.hitboxes);
      this.setClientModule(moduleManager.antiKB);
      this.setClientModule(moduleManager.triggerBot);
      this.setClientModule(moduleManager.crystalOptimizer);
      this.setClientModule(moduleManager.aimAssist);
      this.setClientModule(moduleManager.aimAssist2);
      this.setClientModule(moduleManager.criticals);
      this.setClientModule(moduleManager.freecam);
      this.setClientModule(moduleManager.nuker);
      this.setClientModule(moduleManager.noJumpDelay);
      this.setClientModule(moduleManager.reach);
      this.setClientModule(moduleManager.fastBreak);
      this.setClientModule(moduleManager.tracers);
      this.setClientModule(moduleManager.storageESP);
      this.setClientModule(moduleManager.itemESP);
      this.setClientModule(moduleManager.eSP);
      this.setClientModule(moduleManager.nameTags);
      this.setClientModule(moduleManager.hud);
      this.setClientModule(moduleManager.clickGui);
      this.setClientModule(moduleManager.terminal);
      this.setClientModule(moduleManager.noHurtCam);
      this.setClientModule(moduleManager.chams);
      this.setClientModule(moduleManager.noHitDelay);
      this.setClientModule(moduleManager.brightness);
      this.setClientModule(moduleManager.antiInvis);
      this.setClientModule(moduleManager.teams);
      this.setClientModule(moduleManager.sprint);
      this.setClientModule(moduleManager.fakeLag);
      this.setClientModule(moduleManager.backtrack);
      this.setClientModule(moduleManager.lagTap);
      this.setClientModule(moduleManager.antiMisclick);
      this.setClientModule(moduleManager.hitSelect);
      this.setClientModule(moduleManager.noBadEffects);
      this.setClientModule(moduleManager.boost);
      this.setClientModule(moduleManager.blinkReach);
      this.setClientModule(moduleManager.blockESP);
      this.setClientModule(moduleManager.logoutSpots);
      this.setClientModule(moduleManager.trajectories);
      this.setClientModule(moduleManager.projectiles);
      this.setClientModule(moduleManager.projectileHelper);
      this.setClientModule(moduleManager.targetPearl);
      this.setClientModule(moduleManager.autoDrain);
      this.setClientModule(moduleManager.maceSwap);
      this.setClientModule(moduleManager.refill);
      this.setClientModule(moduleManager.inventoryMove);
      this.setClientModule(moduleManager.clientModule);
      this.setClientModule(moduleManager.clientModule2);
    }

    this.enabled =
        (!(MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_15)));
    preTickHook = this;
  }

  @Override
  public void execute() {
    HookProfiler.setObject(this);
    PreGetMouseOverListener.enabled = true;
    PostGetMouseOverListener.enabled = true;

    try {
      if (drawContextHelper != null) {
        DrawContextHelper.cleanup();
      }
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    try {
      if (this.doomsDay.moduleManager != null
          && this.doomsDay.moduleManager.blockStateAdapter != null) {
        this.doomsDay.moduleManager.blockStateAdapter.update();
      }
    } catch (Throwable exception2) {
      ClientLog.applyThrowable(exception2);
    }

    try {
      if (!this.active) {
        this.doomsDay.reset5();
        if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_13)) {
          ScaledResolutionAccess.getScaledResolutionAc().readInt();
          ScaledResolutionAccess.getScaledResolutionAc().getInt();
        }

        this.active = true;
      }

      if (this.doomsDay.moduleManager != null
          && this.doomsDay.moduleManager.gameSettingsHelper != null) {
        this.doomsDay.moduleManager.gameSettingsHelper.update();
      }

      if (this.enabled
          && this.doomsDay.moduleManager != null
          && this.doomsDay.moduleManager.entityOutlineShaderPass != null) {
        this.doomsDay.moduleManager.entityOutlineShaderPass.execute();
      }

      try {
        if (this.doomsDay.getObject() != null) {
          this.doomsDay.reset3();
        }
      } catch (Throwable exception3) {
        ClientLog.applyThrowable(exception3);
      }
    } catch (Throwable exception4) {
      ClientLog.applyThrowable(exception4);
    }

    try {
      if (this.doomsDay.moduleManager != null) {
        if (this.doomsDay.moduleManager.glMatrixHelper != null) {
          this.doomsDay.moduleManager.glMatrixHelper.execute2();
        }

        if (this.doomsDay.moduleManager.serverBrandProvider != null) {
          this.doomsDay.moduleManager.serverBrandProvider.update();
        }
      }
    } catch (Throwable exception5) {
      ClientLog.applyThrowable(exception5);
    }

    try {
      if (this.doomsDay.moduleManager != null
          && this.doomsDay.moduleManager.inventoryHelper != null
          && this.doomsDay.moduleManager.minecraftBridge.minecraftClientAccess.readObject()
              != null) {
        this.doomsDay.moduleManager.inventoryHelper.update();
      }
    } catch (Throwable exception6) {
      ClientLog.applyThrowable(exception6);
    }

    int count = 0;

    for (int index2 = this.fastArrayList.getIndex(); count < index2; count++) {
      ClientModule clientModule = (ClientModule) this.fastArrayList.getObject(count);

      try {
        if (clientModule.initialized
            || this.doomsDay.moduleManager != null
                && clientModule == this.doomsDay.moduleManager.clickGui) {
          clientModule.execute();
        }
      } catch (Throwable exception7) {
        this.eventDispatchGuard.applyModuleFactory(clientModule, exception7);
      }
    }
  }

  public void setClientModule(ClientModule clientModule) {
    if (clientModule != null) {
      this.fastArrayList.matchesObject(clientModule);
    }
  }
}
