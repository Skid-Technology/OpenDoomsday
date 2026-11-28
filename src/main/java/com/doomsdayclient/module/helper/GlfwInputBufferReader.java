package com.doomsdayclient.module.helper;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.reflect.MemberAccessorBase;
import java.nio.ByteBuffer;
import net.minecraft.obf.MC_CLASSAA;

public class GlfwInputBufferReader extends InputBufferReader {
  public ByteBuffer byteBuffer;
  public MemberAccessorBase memberAccessorBase;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  @Override
  public void execute() {
    enabled = true;

    try {
      super.moduleManager.movementStateAdapter.methodInvoker2.createObject(
          this.mcAA.MC_FIELDoG, this.mcAA.MC_FIELDUA.MC_METHODSA(), 0, 1, 0);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    enabled = false;
  }

  @Override
  public void tick() {
    enabled = true;

    try {
      super.moduleManager.movementStateAdapter.methodInvoker2.createObject(
          this.mcAA.MC_FIELDoG, this.mcAA.MC_FIELDUA.MC_METHODSA(), 0, 0, 0);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    enabled = false;
  }
}
