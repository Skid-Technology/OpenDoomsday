package com.doomsdayclient.hook.processor;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.thread.ClientWorkerThread;

public final class AgentAttachDelayThread extends ClientWorkerThread {
  private MinecraftHookInstallerTask minecraftHookInstallerTask;

  public AgentAttachDelayThread(MinecraftHookInstallerTask minecraftHookInstallerTask2) {
    this.minecraftHookInstallerTask = minecraftHookInstallerTask2;
  }

  @Override
  public final void execute() {
    while (!this.isValid()) {
      try {
        Thread.sleep(50L);
        this.minecraftHookInstallerTask.clearState();
      } catch (InterruptedException interruptedException) {
        break;
      }
    }

    ClientLog.setProtectedCharSeque(StringTable.STR_DELAY_THREAD_ENDED);
  }
}
