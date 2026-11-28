package com.doomsdayclient.render.shader;

import com.doomsdayclient.logging.ClientLog;
import net.minecraft.obf.MC_CLASSDC;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSZB;

public class PositionColorPipelineFormat1_21_2 extends PositionColorPipeline {
  private static final MC_CLASSZB MC_ZB = MC_CLASSIA.MC_METHODMA().MC_METHODzD();

  @Override
  public Object getObject() {
    return MC_CLASSDC.MC_FIELDJC;
  }

  @Override
  public Object readObject() {
    try {
      return MC_CLASSIA.MC_METHODMA().MC_METHODzD().MC_METHODQF(MC_CLASSDC.MC_FIELDJC);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
      return null;
    }
  }
}
