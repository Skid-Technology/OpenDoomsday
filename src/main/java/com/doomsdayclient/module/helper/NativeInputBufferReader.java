package com.doomsdayclient.module.helper;

import com.doomsdayclient.logging.ClientLog;
import net.minecraft.obf.MC_CLASSAA;

public class NativeInputBufferReader extends InputBufferReader {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  @Override
  public void execute() {
    enabled = true;

    try {
      super.moduleManager.worldStateAdapter.methodInvoker7.createObject(
          this.mcAA.MC_FIELDqH,
          super.moduleManager.minecraftBridge.gameWindowTimer.getLong(),
          0,
          1,
          0);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    enabled = false;
  }

  @Override
  public void tick() {
    enabled = true;

    try {
      super.moduleManager.worldStateAdapter.methodInvoker7.createObject(
          this.mcAA.MC_FIELDqH,
          super.moduleManager.minecraftBridge.gameWindowTimer.getLong(),
          0,
          0,
          0);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    enabled = false;
  }
}
