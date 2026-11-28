package com.doomsdayclient;

import com.doomsdayclient.bridge.NativeBridge;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.render.GlMatrixHelper;
import com.doomsdayclient.text.StringTable;

public class ShutdownHookThread extends Thread {
  private DoomsDay doomsDay;

  public ShutdownHookThread(DoomsDay doomsDay2) {
    this.doomsDay = doomsDay2;
  }

  @Override
  public void run() {
    ClientLog.setProtectedCharSeque(StringTable.STR_CLOSING);
    if (GlMatrixHelper.renderSystemSettings != null) {
      try {
        ;
      } catch (Throwable exception) {
        ClientLog.applyThrowable(exception);
      }
    }

    if (this.doomsDay.moduleManager != null) {
      this.doomsDay.moduleManager.applyBoolean(true, false);
    }

    this.doomsDay.setBoolean(false);
    if (WindowsEnvironmentKeys.isActive2() || WindowsEnvironmentKeys.canRun()) {
      NativeBridge nativeBridge = this.doomsDay.nativeBridge;
      Object[] request = new Object[1];
      long[] longValues = new long[] {219L};
      request[0] = longValues;
      nativeBridge.doomsDay.getObject(request);
    }
  }
}
