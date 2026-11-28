package com.doomsdayclient.render.shader;

import com.doomsdayclient.logging.ClientLog;
import net.minecraft.obf.MC_CLASSFB;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASS_B;

public class PositionColorPipelineFormat1_21_4 extends PositionColorPipeline {
  private static final MC_CLASSFB MC_FB = MC_CLASSIA.MC_METHODDA().MC_METHODJC();

  @Override
  public Object getObject() {
    return MC_CLASS_B.MC_FIELDnB;
  }

  @Override
  public Object readObject() {
    try {
      return MC_CLASSIA.MC_METHODDA().MC_METHODJC().MC_METHODIE(MC_CLASS_B.MC_FIELDnB);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
      return null;
    }
  }
}
