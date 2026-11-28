package com.doomsdayclient.mc.combat;

import com.doomsdayclient.mc.target.PlayerEntityFilter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSWA;
import net.minecraft.obf.MC_CLASSoA;

public class AttackInteraction1_8 extends AttackInteractionHandler {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public List list = new ArrayList();
  public PlayerEntityFilter playerEntityFilter = new PlayerEntityFilter();

  @Override
  public Object createObject(Object entity, Object axisAlignedBB) {
    MC_CLASSJA entity2 = (MC_CLASSJA) entity;
    MC_CLASSWA axisAlignedBB2 = (MC_CLASSWA) axisAlignedBB;
    return this.mcAA.MC_FIELDlA.MC_METHOD9B(entity2, axisAlignedBB2);
  }

  @Override
  public Object computeObject(Object entity, Object axisAlignedBB) {
    MC_CLASSJA entity2 = (MC_CLASSJA) entity;
    MC_CLASSWA axisAlignedBB2 = (MC_CLASSWA) axisAlignedBB;
    return this.mcAA.MC_FIELDlA.MC_METHOD9B(entity2, axisAlignedBB2);
  }

  @Override
  public boolean matchesObject(Object entity, Object axisAlignedBB) {
    MC_CLASSJA entity2 = (MC_CLASSJA) entity;
    MC_CLASSWA axisAlignedBB2 = (MC_CLASSWA) axisAlignedBB;
    return (this.mcAA.MC_FIELDlA.MC_METHOD9B(entity2, axisAlignedBB2).size() > 0);
  }

  @Override
  public Object findObject(Object entity, Object axisAlignedBB) {
    MC_CLASSJA entity2 = (MC_CLASSJA) entity;
    double positiveInfinity = Double.POSITIVE_INFINITY;
    MC_CLASSWA axisAlignedBB2 = null;
    java.util.List collisions =
        this.mcAA.MC_FIELDlA.MC_METHOD9B(entity2, (MC_CLASSWA) axisAlignedBB);
    this.list.clear();
    Iterator iterator = collisions.iterator();

    while (iterator.hasNext()) {
      MC_CLASSWA item;
      if (!((item = (MC_CLASSWA) iterator.next()).MC_FIELDgB - item.MC_FIELDhB <= 1.0)
          || !(item.MC_FIELDkB - item.MC_FIELDlB <= 1.0)
          || !(item.MC_FIELDiB - item.MC_FIELDjB <= 1.0)) {
        for (int index = (int) item.MC_FIELDhB; index <= item.MC_FIELDgB; index++) {
          for (int index2 = (int) item.MC_FIELDjB; index2 <= item.MC_FIELDiB; index2++) {
            for (int index3 = (int) item.MC_FIELDlB; index3 <= item.MC_FIELDkB; index3++) {
              this.playerEntityFilter.append(index, index3, index2);
              MC_CLASSWA axisAlignedBB3;
              double distanceSq;
              if ((axisAlignedBB3 =
                          (MC_CLASSWA)
                              super.moduleManager.minecraftBridge.hitResultRayTraceAccess
                                  .createObject(
                                      this.mcAA.MC_FIELDlA,
                                      this.playerEntityFilter,
                                      this.mcAA.MC_FIELDlA.MC_METHOD9A(this.playerEntityFilter)))
                      != null
                  && (distanceSq =
                          entity2.MC_METHODoJ(
                              axisAlignedBB3.MC_FIELDhB + 0.5,
                              axisAlignedBB3.MC_FIELDlB + 0.5,
                              axisAlignedBB3.MC_FIELDjB + 0.5))
                      < positiveInfinity) {
                positiveInfinity = distanceSq;
                axisAlignedBB2 = axisAlignedBB3;
              }
            }
          }
        }
      } else {
        double distanceSq2;
        if ((distanceSq2 =
                entity2.MC_METHODoJ(
                    item.MC_FIELDhB + 0.5, item.MC_FIELDlB + 0.5, item.MC_FIELDjB + 0.5))
            < positiveInfinity) {
          positiveInfinity = distanceSq2;
          axisAlignedBB2 = item;
        }
      }
    }

    return axisAlignedBB2 != null
        ? new MC_CLASSoA(
            axisAlignedBB2.MC_FIELDhB, axisAlignedBB2.MC_FIELDlB, axisAlignedBB2.MC_FIELDjB)
        : null;
  }
}
