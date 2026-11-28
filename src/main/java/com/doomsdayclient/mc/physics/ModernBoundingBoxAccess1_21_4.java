package com.doomsdayclient.mc.physics;

import net.minecraft.obf.MC_CLASScA;
import org.joml.Quaternionf;

public class ModernBoundingBoxAccess1_21_4 extends ModernBoundingBoxAccess {
  @Override
  public void applyObject(Object poseStack, Object quaternionf) {
    ((MC_CLASScA) poseStack).MC_METHODaC((Quaternionf) quaternionf);
  }
}
