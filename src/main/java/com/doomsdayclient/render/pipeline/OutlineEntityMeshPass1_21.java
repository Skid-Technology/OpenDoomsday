package com.doomsdayclient.render.pipeline;

import com.doomsdayclient.mc.render.FramebufferTarget;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.render.texture.DynamicTexture;
import com.doomsdayclient.util.collections.FastArrayList;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSVA;
import net.minecraft.obf.MC_CLASSkD;
import net.minecraft.obf.MC_CLASSlB;
import net.minecraft.obf.MC_CLASSnA;

public final class OutlineEntityMeshPass1_21 {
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
        MC_CLASSlB aabb =
            (entity = (MC_CLASSVA) fastArrayList.getObject(index)).MC_METHODhD().MC_METHODiD(0.5);
        double difference =
            MC_CLASSkD.MC_METHODkD(floatValue, entity.MC_FIELD0B, entity.MC_METHODjD())
                - entity.MC_METHODjD();
        double difference2 =
            MC_CLASSkD.MC_METHODkD(floatValue, entity.MC_FIELD$B, entity.MC_METHODlD())
                - entity.MC_METHODlD();
        double difference3 =
            MC_CLASSkD.MC_METHODkD(floatValue, entity.MC_FIELD_B, entity.MC_METHODmD())
                - entity.MC_METHODmD();
        this.outlinePassDispatch.applyDouble(
            aabb.MC_FIELDAC + difference,
            aabb.MC_FIELDBC + difference2,
            aabb.MC_FIELDCC + difference3,
            aabb.MC_FIELDDC + difference,
            aabb.MC_FIELDEC + difference2,
            aabb.MC_FIELDFC + difference3);
      }
    }
  }

  public final void setFastArrayList(FastArrayList fastArrayList) {
    this.active = true;
    if (this.enabled && fastArrayList != null) {
      for (int index = 0; index < fastArrayList.getIndex(); index++) {
        MC_CLASSMA blockPos = ((MC_CLASSnA) fastArrayList.getObject(index)).MC_METHODnD();
        this.outlinePassDispatch.applyDouble(
            blockPos.MC_METHODoD() - 1,
            blockPos.MC_METHODpD(),
            blockPos.MC_METHODqD() - 1,
            blockPos.MC_METHODoD() + 2,
            blockPos.MC_METHODpD() + 1,
            blockPos.MC_METHODqD() + 2);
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
        int width = this.mcAA.MC_METHODgB().MC_METHODhB();
        int height = this.mcAA.MC_METHODgB().MC_METHODiB();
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
