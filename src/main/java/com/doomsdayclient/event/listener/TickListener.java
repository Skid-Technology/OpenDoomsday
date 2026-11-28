package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.TickHook;
import com.doomsdayclient.input.InputHookManager;
import com.doomsdayclient.input.KeyboardDevice;
import com.doomsdayclient.input.MouseDevice;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;

public class TickListener extends TickHook {
  private final EventDispatchGuard eventDispatchGuard;
  public FastArrayList fastArrayList = new FastArrayList();
  public DoomsDay doomsDay;
  public static FastArrayList fastArrayList2 = new FastArrayList();

  public TickListener(DoomsDay doomsDay2) {
    this.doomsDay = doomsDay2;
    this.eventDispatchGuard = doomsDay2.eventDispatchGuard;
    tickHook = this;
  }

  @Override
  public void execute() {
    try {
      if (this.doomsDay.inputHookManager == null) {
        this.doomsDay.inputHookManager = InputHookManager.getInputHookManager(this.doomsDay);
      }

      this.doomsDay.inputHookManager.execute();
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    try {
      synchronized (fastArrayList2) {
        for (int index = 0; index < fastArrayList2.getIndex(); index++) {
          ((Runnable) fastArrayList2.getObject(index)).run();
        }

        fastArrayList2.update();
      }
    } catch (Throwable exception2) {
      ClientLog.applyThrowable(exception2);
    }

    try {
      MouseDevice.writeDoomsDay(this.doomsDay);
    } catch (Throwable exception3) {
      ClientLog.applyThrowable(exception3);
    }

    try {
      KeyboardDevice.onDoomsDay(this.doomsDay);
    } catch (Throwable exception4) {
      ClientLog.applyThrowable(exception4);
    }

    try {
      if (this.doomsDay.moduleManager != null
          && this.doomsDay.moduleManager.chatScreenAdapter != null) {
        ;
      }
    } catch (Throwable exception5) {
      ClientLog.applyThrowable(exception5);
    }

    try {
      if (this.doomsDay.moduleManager != null
          && this.doomsDay.moduleManager.freecam != null
          && this.doomsDay.moduleManager.freecam.initialized) {
        this.doomsDay.moduleManager.freecam.execute25();
      }
    } catch (Throwable exception6) {
      ClientLog.applyThrowable(exception6);
    }

    try {
      if (this.doomsDay.moduleManager != null) {
        ;
      }
    } catch (Throwable exception7) {
      ClientLog.applyThrowable(exception7);
    }

    try {
      if (this.doomsDay.moduleManager != null) {
        ;
      }
    } catch (Throwable exception8) {
      ClientLog.applyThrowable(exception8);
    }

    try {
      if (this.doomsDay.moduleManager != null
          && this.doomsDay.moduleManager.nameTags != null
          && this.doomsDay.moduleManager.nameTags.initialized) {
        this.doomsDay.moduleManager.nameTags.execute25();
      }
    } catch (Throwable exception9) {
      ClientLog.applyThrowable(exception9);
    }

    try {
      if (this.doomsDay.moduleManager != null
          && this.doomsDay.moduleManager.nameProtect != null
          && this.doomsDay.moduleManager.nameProtect.initialized) {
        this.doomsDay.moduleManager.nameProtect.execute25();
        return;
      }
    } catch (Throwable exception10) {
      ClientLog.applyThrowable(exception10);
    }
  }

  public static void setRunnable(Runnable runnable) {
    synchronized (fastArrayList2) {
      if (fastArrayList2.getIndex() > 1000) {
        ClientLog.setProtectedCharSeque(StringTable.STR_TOO_MANY_TICK_TASKS);
      } else {
        fastArrayList2.matchesObject(runnable);
      }
    }
  }

  public void setClientModule(ClientModule clientModule) {
    if (clientModule != null) {
      this.fastArrayList.matchesObject(clientModule);
    }
  }
}
