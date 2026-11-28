package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.PostTickHook;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.render.RenderSystemSettings;
import com.doomsdayclient.util.collections.FastArrayList;

public class PostTickListener extends PostTickHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public DoomsDay doomsDay;
  public FastArrayList fastArrayList2 = new FastArrayList();
  public Thread thread;

  public PostTickListener(DoomsDay doomsDay2) {
    this.eventDispatchGuard = doomsDay2.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay2.moduleManager;
    this.doomsDay = doomsDay2;
    this.setClientModule(moduleManager.hitboxes);
    this.setClientModule(moduleManager.tracers);
    this.setClientModule(moduleManager.aimAssist);
    this.setClientModule(moduleManager.aimAssist2);
    this.setClientModule(moduleManager.misplace);
    this.setClientModule(moduleManager.triggerBot);
    this.setClientModule(moduleManager.fakeLag);
    this.setClientModule(moduleManager.backtrack);
    this.setClientModule(moduleManager.pingSpoof);
    this.setClientModule(moduleManager.boost);
    this.setClientModule(moduleManager.silentAim);
    this.setClientModule(moduleManager.autoLeave);
    this.setClientModule(moduleManager.chams);
    this.setClientModule(moduleManager.eSP);
    this.setClientModule(moduleManager.cobweb);
    postTickHook = this;
  }

  @Override
  public void execute() {
    HookProfiler.setObject(this);

    try {
      for (int index = RenderSystemSettings.compactArrayList.getIndex() - 1;
          index >= 0;
          index += -1) {
        RenderSystemSettings renderSystemSettings =
            (RenderSystemSettings) RenderSystemSettings.compactArrayList.getObject(index);
      }
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    try {
      if (this.thread == null) {
        this.thread = Thread.currentThread();
      }

      if (this.fastArrayList2 != null) {
        synchronized (this.fastArrayList2) {
          for (int index2 = 0; index2 < this.fastArrayList2.getIndex(); index2++) {
            try {
              Runnable runnable;
              (runnable = (Runnable) this.fastArrayList2.getObject(index2)).run();
              synchronized (runnable) {
                runnable.notifyAll();
              }
            } catch (Exception exception2) {
            }
          }

          this.fastArrayList2.update();
          FastArrayList fastArrayList22 = this.fastArrayList2;

          try {
            fastArrayList22.notifyAll();
          } catch (Throwable exception3) {
          }
        }
      }
    } catch (Throwable exception4) {
    }

    int count = 0;

    for (int index3 = this.fastArrayList.getIndex(); count < index3; count++) {
      ClientModule clientModule;
      if ((clientModule = (ClientModule) this.fastArrayList.getObject(count)).initialized) {
        try {
          clientModule.execute19();
        } catch (Throwable exception5) {
          this.eventDispatchGuard.applyModuleFactory(clientModule, exception5);
        }
      }
    }

    try {
      if (this.doomsDay.moduleManager != null
          && this.doomsDay.moduleManager.chatScreenAdapter != null) {
        this.doomsDay.moduleManager.chatScreenAdapter.update();
        return;
      }
    } catch (Throwable exception6) {
      ClientLog.applyThrowable(exception6);
    }
  }

  public void setClientModule(ClientModule clientModule) {
    if (clientModule != null) {
      this.fastArrayList.matchesObject(clientModule);
    }
  }

  public void setRunnable(Runnable runnable) {
    if (this.thread == Thread.currentThread()) {
      runnable.run();
    } else {
      synchronized (this.fastArrayList2) {
        this.fastArrayList2.matchesObject(runnable);
      }
    }
  }

  public void applyRunnable(Runnable runnable) {
    if (this.thread == Thread.currentThread()) {
      runnable.run();
    } else {
      synchronized (this.fastArrayList2) {
        this.fastArrayList2.matchesObject(runnable);

        try {
          this.fastArrayList2.wait();
        } catch (InterruptedException interruptedException) {
        }
      }
    }
  }

  public void onRunnable(Runnable runnable) {
    if (this.thread == Thread.currentThread()) {
      runnable.run();
    } else {
      synchronized (this.fastArrayList2) {
        this.fastArrayList2.matchesObject(runnable);
      }

      synchronized (runnable) {
        try {
          runnable.wait();
        } catch (InterruptedException interruptedException) {
          interruptedException.printStackTrace();
        }
      }
    }
  }
}
