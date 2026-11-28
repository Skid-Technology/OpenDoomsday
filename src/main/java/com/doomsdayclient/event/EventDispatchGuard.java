package com.doomsdayclient.event;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.hook.HookCallEmitter;
import com.doomsdayclient.hook.HookRegistry;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public class EventDispatchGuard {
  private DoomsDay doomsDay;

  public EventDispatchGuard(DoomsDay doomsDay2) {
    this.doomsDay = doomsDay2;
  }

  public final void applyModuleFactory(ModuleFactory moduleFactory, Throwable exception) {
    try {
      if (moduleFactory == null) {
        ProtectedStringBuilder builder;
        (builder = new ProtectedStringBuilder(StringTable.STR_ERROR_N))
            .appendString(exception.getMessage());
        if (this.doomsDay.terminal != null) {
          this.doomsDay.terminal.setProtectedCharSeque(builder);
        }

        return;
      }

      try {
        moduleFactory.applyBoolean(false, true);
      } catch (Throwable exception2) {
        moduleFactory.initialized = false;
      }

      if (this.doomsDay.clientConfig.isSelected()) {
        ClientLog.applyThrowable(exception);
      }

      ProtectedStringBuilder builder2;
      (builder2 = new ProtectedStringBuilder(StringTable.STR_ERROR_IN_MODULE))
          .appendProtectedCharSeque(moduleFactory.protectedString);
      builder2.appendProtectedCharSeque(StringTable.STR_MODULE_DISABLED);
      if (this.doomsDay.clientConfig.isSelected()) {
        try {
          String text = new Throwable().getStackTrace()[1].getClassName().replace('.', '/');
          ProtectedString text2 = null;
          if (this.doomsDay.hookRegistry != null) {
            HookRegistry hookRegistry = this.doomsDay.hookRegistry;
            ProtectedString text3 = new ProtectedString(text);
            HookCallEmitter matchingHook = null;

            for (int index = 0; index < hookRegistry.fastArrayList.getIndex(); index++) {
              Class classRef;
              if ((classRef =
                          ((HookCallEmitter) hookRegistry.fastArrayList.getObject(index)).classRef)
                      != null
                  && Reflector.constructorInvoker
                      .findProtectedString(classRef)
                      .matchesProtectedCharSeque(text3)) {
                matchingHook = (HookCallEmitter) hookRegistry.fastArrayList.getObject(index);
                break;
              }
            }

            text2 = matchingHook != null ? matchingHook.protectedString : null;
          }

          if (text2 != null) {
            builder2.appendProtectedCharSeque(StringTable.STR_SYMBOL_B109);
            builder2.appendProtectedCharSeque(text2);
            builder2.appendProtectedCharSeque(StringTable.STR_SYMBOL_F43);
          } else {
            builder2.appendProtectedCharSeque(StringTable.STR_SYMBOL_5B2);
          }

          builder2.appendClassRef(exception.getClass());
          builder2.appendChar(':');
          builder2.appendString(exception.getMessage());
        } catch (Throwable exception3) {
          ClientLog.applyThrowable(exception3);
        }
      }

      if (this.doomsDay.terminal != null) {
        this.doomsDay.terminal.setProtectedCharSeque(builder2);
      }

      if (this.doomsDay.moduleManager != null && this.doomsDay.moduleManager.hud != null) {
        this.doomsDay.moduleManager.hud.onModuleFactory(moduleFactory);
        return;
      }
    } catch (Throwable exception4) {
      ClientLog.applyThrowable(exception4);
    }
  }
}
