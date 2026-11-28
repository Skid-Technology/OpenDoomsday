package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.PostRenderGuiHook;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.render.NoBadEffects;
import com.doomsdayclient.util.collections.FastArrayList;

public class PostRenderGuiListener extends PostRenderGuiHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public DoomsDay doomsDay;
  public ModuleManager moduleManager;
  public NoBadEffects noBadEffects;

  public PostRenderGuiListener(DoomsDay doomsDay2) {
    this.eventDispatchGuard = doomsDay2.eventDispatchGuard;
    ModuleManager moduleManager2 = doomsDay2.moduleManager;
    this.moduleManager = moduleManager2;
    this.doomsDay = doomsDay2;
    postRenderGuiHook = this;
  }

  @Override
  public void setObject(Object object) {
    HookProfiler.setObject(this);

    try {
      if (this.doomsDay.moduleManager != null
          && this.doomsDay.moduleManager.glMatrixHelper != null) {
        this.doomsDay.moduleManager.glMatrixHelper.reset2();
      }
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    if (this.doomsDay.moduleManager != null) {
      try {
        if (this.doomsDay.moduleManager.noBadEffects != null
            && this.doomsDay.moduleManager.noBadEffects.initialized) {
          this.doomsDay.moduleManager.noBadEffects.execute2();
        }
      } catch (Throwable exception2) {
        this.eventDispatchGuard.applyModuleFactory(
            this.doomsDay.moduleManager.noBadEffects, exception2);
        ClientLog.applyThrowable(exception2);
      }

      try {
        if (this.doomsDay.moduleManager.itemScroller != null
            && this.doomsDay.moduleManager.itemScroller.initialized) {
          this.doomsDay.moduleManager.itemScroller.execute2();
        }

        if (this.doomsDay.moduleManager.hud != null
            && this.doomsDay.moduleManager.hud.initialized) {
          this.doomsDay.moduleManager.hud.execute2();
          return;
        }
      } catch (Throwable exception3) {
        this.eventDispatchGuard.applyModuleFactory(
            this.doomsDay.moduleManager.itemScroller, exception3);
        ClientLog.applyThrowable(exception3);
      }
    }
  }

  public void setClientModule(ClientModule clientModule) {
    if (clientModule != null) {
      this.fastArrayList.matchesObject(clientModule);
    }
  }
}
