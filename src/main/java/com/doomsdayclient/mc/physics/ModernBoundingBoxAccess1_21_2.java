package com.doomsdayclient.mc.physics;

import net.minecraft.obf.MC_CLASSmA;
import org.joml.Quaternionf;

public class ModernBoundingBoxAccess1_21_2 extends ModernBoundingBoxAccess {
  @Override
  public void applyObject(Object poseStack, Object quaternionf) {
    ((MC_CLASSmA) poseStack).MC_METHOD9D((Quaternionf) quaternionf);
  }
}
