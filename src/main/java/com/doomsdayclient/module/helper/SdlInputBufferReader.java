package com.doomsdayclient.module.helper;

import com.doomsdayclient.logging.ClientLog;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSiC;
import org.lwjgl.sdl.SDLKeyboard;

public class SdlInputBufferReader extends InputBufferReader {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();

  private void setInt(int intValue) {
    enabled = true;

    try {
      MC_CLASSiC mouseButtonInfo = new MC_CLASSiC(1, SDLKeyboard.SDL_GetModState());
      this.mcAA.MC_FIELDxD.MC_METHOD5A(
          this.mcAA.MC_METHODhB().MC_METHODiB(), mouseButtonInfo, intValue);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    enabled = false;
  }

  @Override
  public void execute() {
    this.setInt(1);
  }

  @Override
  public void tick() {
    this.setInt(0);
  }
}
