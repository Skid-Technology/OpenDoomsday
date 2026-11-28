package com.doomsdayclient.mc.combat;

import java.util.Iterator;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSOA;
import net.minecraft.obf.MC_CLASSVA;
import net.minecraft.obf.MC_CLASSYD;
import net.minecraft.obf.MC_CLASSZE;
import net.minecraft.obf.MC_CLASSmB;

public class AttackInteraction1_18 extends AttackInteractionHandler {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();
  public MC_CLASSYD mcYD = new MC_CLASSYD();

  @Override
  public Object createObject(Object entity, Object aabb) {
    MC_CLASSVA entity2 = (MC_CLASSVA) entity;
    MC_CLASSmB aabb2 = (MC_CLASSmB) aabb;
    return this.mcAA.MC_FIELDiB.MC_METHODnO(entity2, aabb2);
  }

  @Override
  public Object computeObject(Object entity, Object aabb) {
    MC_CLASSVA entity2 = (MC_CLASSVA) entity;
    MC_CLASSmB aabb2 = (MC_CLASSmB) aabb;
    return this.mcAA.MC_FIELDiB.MC_METHODnO(entity2, aabb2);
  }

  @Override
  public boolean matchesObject(Object entity, Object aabb) {
    MC_CLASSVA entity2 = (MC_CLASSVA) entity;
    MC_CLASSmB aabb2 = (MC_CLASSmB) aabb;
    return this.mcAA.MC_FIELDiB.MC_METHODnO(entity2, aabb2).iterator().hasNext();
  }

  @Override
  public Object findObject(Object entity, Object aabb) {
    MC_CLASSVA entity2 = (MC_CLASSVA) entity;
    Iterator iterator = this.mcAA.MC_FIELDiB.MC_METHODnO(entity2, (MC_CLASSmB) aabb).iterator();
    MC_CLASSmB aabb2 = null;
    double positiveInfinity = Double.POSITIVE_INFINITY;

    while (iterator.hasNext()) {
      MC_CLASSOA item;
      if (!(item = (MC_CLASSOA) iterator.next()).MC_METHOD6G()) {
        MC_CLASSmB aabb3;
        if (!((aabb3 = item.MC_METHOD7G()).MC_FIELDgB - aabb3.MC_FIELDhB <= 1.0)
            || !(aabb3.MC_FIELDeB - aabb3.MC_FIELDfB <= 1.0)
            || !(aabb3.MC_FIELDqB - aabb3.MC_FIELDrB <= 1.0)) {
          for (int index = (int) aabb3.MC_FIELDhB; index <= aabb3.MC_FIELDgB; index++) {
            for (int index2 = (int) aabb3.MC_FIELDrB; index2 <= aabb3.MC_FIELDqB; index2++) {
              for (int index3 = (int) aabb3.MC_FIELDfB; index3 <= aabb3.MC_FIELDeB; index3++) {
                this.mcYD.MC_METHOD6C(index, index3, index2);
                MC_CLASSOA collisionShape;
                if ((collisionShape =
                        this.mcAA
                            .MC_FIELDiB
                            .MC_METHODqC(this.mcYD)
                            .MC_METHODGI(this.mcAA.MC_FIELDiB, this.mcYD))
                    != MC_CLASSZE.MC_METHODHI()) {
                  MC_CLASSmB aabb4 = collisionShape.MC_METHOD7G().MC_METHODcE(this.mcYD);
                  double doubleValue;
                  if ((doubleValue =
                          entity2.MC_METHODrC(
                              aabb4.MC_FIELDhB + 0.5,
                              aabb4.MC_FIELDfB + 0.5,
                              aabb4.MC_FIELDrB + 0.5))
                      < positiveInfinity) {
                    positiveInfinity = doubleValue;
                    aabb2 = aabb4;
                  }
                }
              }
            }
          }
        } else {
          double doubleValue2;
          if ((doubleValue2 =
                  entity2.MC_METHODrC(
                      aabb3.MC_FIELDhB + 0.5, aabb3.MC_FIELDfB + 0.5, aabb3.MC_FIELDrB + 0.5))
              < positiveInfinity) {
            positiveInfinity = doubleValue2;
            aabb2 = aabb3;
          }
        }
      }
    }

    return aabb2 != null
        ? new MC_CLASSMA((int) aabb2.MC_FIELDhB, (int) aabb2.MC_FIELDfB, (int) aabb2.MC_FIELDrB)
        : null;
  }
}
