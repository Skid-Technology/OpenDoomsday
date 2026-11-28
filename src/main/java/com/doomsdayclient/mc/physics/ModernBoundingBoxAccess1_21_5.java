package com.doomsdayclient.mc.physics;

import net.minecraft.obf.MC_CLASSEA;
import org.joml.Quaternionfc;

public class ModernBoundingBoxAccess1_21_5 extends ModernBoundingBoxAccess {
  @Override
  public void applyObject(Object poseStack, Object quaternionfc) {
    ((MC_CLASSEA) poseStack).MC_METHODUD((Quaternionfc) quaternionfc);
  }
}
