package com.doomsdayclient.render.pipeline;

import com.doomsdayclient.mc.render.FramebufferTarget;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.render.texture.DynamicTexture;
import com.doomsdayclient.util.collections.FastArrayList;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSBD;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSVA;
import net.minecraft.obf.MC_CLASSmB;
import net.minecraft.obf.MC_CLASSnA;

public final class OutlineEntityMeshPass26_1 {
  private static final double X = 0.5;
  private final MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();
  private final OutlinePassDispatch outlinePassDispatch = new OutlinePassDispatch();
  private final int[] ints = new int[4];
  private boolean enabled;
  private boolean active;

  public final void setModuleManager(ModuleManager moduleManager) {
    this.active = false;
    this.enabled = moduleManager.renderSettings.isActive();
    if (this.enabled) {
      this.outlinePassDispatch.setViewportMatrixCapt(moduleManager.viewportMatrixCapture);
    }
  }

  public final void applyFastArrayList(FastArrayList fastArrayList, float floatValue) {
    this.active = true;
    if (this.enabled && fastArrayList != null) {
      for (int index = 0; index < fastArrayList.getIndex(); index++) {
        MC_CLASSVA entity;
        MC_CLASSmB aabb =
            (entity = (MC_CLASSVA) fastArrayList.getObject(index)).MC_METHODmB().MC_METHODFL(0.5);
        double difference =
            MC_CLASSBD.MC_METHODJE(floatValue, entity.MC_FIELDnB, entity.MC_METHODIE())
                - entity.MC_METHODIE();
        double difference2 =
            MC_CLASSBD.MC_METHODJE(floatValue, entity.MC_FIELDoB, entity.MC_METHODKE())
                - entity.MC_METHODKE();
        double difference3 =
            MC_CLASSBD.MC_METHODJE(floatValue, entity.MC_FIELDpB, entity.MC_METHODLE())
                - entity.MC_METHODLE();
        this.outlinePassDispatch.applyDouble(
            aabb.MC_FIELDhB + difference,
            aabb.MC_FIELDfB + difference2,
            aabb.MC_FIELDrB + difference3,
            aabb.MC_FIELDgB + difference,
            aabb.MC_FIELDeB + difference2,
            aabb.MC_FIELDqB + difference3);
      }
    }
  }

  public final void setFastArrayList(FastArrayList fastArrayList) {
    this.active = true;
    if (this.enabled && fastArrayList != null) {
      for (int index = 0; index < fastArrayList.getIndex(); index++) {
        MC_CLASSMA blockPos = ((MC_CLASSnA) fastArrayList.getObject(index)).MC_METHODID();
        this.outlinePassDispatch.applyDouble(
            blockPos.MC_METHODlC() - 1,
            blockPos.MC_METHODmC(),
            blockPos.MC_METHODnC() - 1,
            blockPos.MC_METHODlC() + 2,
            blockPos.MC_METHODmC() + 1,
            blockPos.MC_METHODnC() + 2);
      }
    }
  }

  public final void update() {
    this.active = true;
    this.outlinePassDispatch.update();
  }

  public final void applyFramebufferTarget(FramebufferTarget framebufferTarget, int intValue) {
    if (this.enabled && this.active && framebufferTarget != null) {
      int capacity;
      if ((capacity = framebufferTarget.getCapacity()) > 0) {
        OutlinePassDispatch outlinePassDispatch2 = this.outlinePassDispatch;
        int width = this.mcAA.MC_METHODhB().MC_METHODqG();
        int height = this.mcAA.MC_METHODhB().MC_METHODrG();
        int size = framebufferTarget.getSize();
        int length = framebufferTarget.getLength();
        int[] ints2 = this.ints;
        if (outlinePassDispatch2.matchesInt(width, height, size, length, intValue, ints2)) {
          DynamicTexture.updateInt(
              capacity, this.ints[0], this.ints[1], this.ints[2], this.ints[3]);
        } else {
          DynamicTexture.writeInt(capacity);
        }
      }
    }
  }
}
