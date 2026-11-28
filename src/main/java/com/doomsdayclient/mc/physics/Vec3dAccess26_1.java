package com.doomsdayclient.mc.physics;

import net.minecraft.obf.MC_CLASS1A;
import net.minecraft.obf.MC_CLASS2A;
import net.minecraft.obf.MC_CLASS3A;
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSgB;
import net.minecraft.obf.MC_CLASShB;
import net.minecraft.obf.MC_CLASSiB;

public class Vec3dAccess26_1 extends Vec3dAccess1_21_9 {
  @Override
  public Object getObject8() {
    return super.mcMA.MC_FIELDaA.MC_METHODWC();
  }

  @Override
  public void updateObject(Object guiRenderer, Object fogRenderer) {
    ((MC_CLASSgB) guiRenderer)
        .MC_METHODYC(((MC_CLASShB) fogRenderer).MC_METHODXC(MC_CLASSiB.MC_FIELD4A));
  }

  @Override
  public void applyObject(Object poseStack, float floatValue) {
    MC_CLASS1A entity = super.mcMA.MC_METHODsA().MC_METHODtA(super.mcMA.MC_FIELDCA, floatValue);
    MC_CLASS2A levelRenderState;
    MC_CLASS3A pos;
    double x =
        (pos =
                (levelRenderState = super.mcMA.MC_FIELDaA.MC_METHODWC().MC_FIELD5A)
                    .MC_FIELDPA
                    .MC_FIELDQA)
            .MC_METHODuA();
    double y = pos.MC_METHODvA();
    double z = pos.MC_METHODwA();
    super.mcMA
        .MC_METHODsA()
        .MC_METHODzA(
            entity,
            levelRenderState.MC_FIELDPA,
            entity.MC_FIELDXA - x,
            entity.MC_FIELDYA - y,
            entity.MC_FIELDZA - z,
            (MC_CLASSEA) poseStack,
            super.mcMA.MC_FIELDaA.MC_METHODxA().MC_METHODyA());
    super.mcMA.MC_FIELDaA.MC_METHODxA().MC_METHOD1A();
    super.mcMA.MC_METHODPA().MC_METHODQA().MC_METHODUA();
  }
}
