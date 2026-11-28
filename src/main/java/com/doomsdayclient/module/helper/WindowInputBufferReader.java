package com.doomsdayclient.module.helper;

import com.doomsdayclient.logging.ClientLog;
import net.minecraft.obf.MC_CLASSAA;

public class WindowInputBufferReader extends InputBufferReader {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();

  @Override
  public void execute() {
    enabled = true;

    try {
      super.moduleManager.doomsDay.inputHookManager.applyLong(
          this.mcAA.MC_METHODhB().MC_METHODiB(), 0, 1);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    enabled = false;
  }

  @Override
  public void tick() {
    enabled = true;

    try {
      super.moduleManager.doomsDay.inputHookManager.applyLong(
          this.mcAA.MC_METHODhB().MC_METHODiB(), 0, 0);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    enabled = false;
  }
}
