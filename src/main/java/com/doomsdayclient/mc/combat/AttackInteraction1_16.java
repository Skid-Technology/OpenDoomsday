package com.doomsdayclient.mc.combat;

import java.util.Iterator;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSGB;
import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASSYA;
import net.minecraft.obf.MC_CLASSaB;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSlB;

public class AttackInteraction1_16 extends AttackInteractionHandler {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public MC_CLASSlB mclB = new MC_CLASSlB();

  @Override
  public Object createObject(Object entity, Object axisAlignedBB) {
    MC_CLASSPA entity2 = (MC_CLASSPA) entity;
    MC_CLASSaB axisAlignedBB2 = (MC_CLASSaB) axisAlignedBB;
    return this.mcAA.MC_FIELDjA.MC_METHODCC(entity2, axisAlignedBB2);
  }

  @Override
  public Object computeObject(Object entity, Object axisAlignedBB) {
    MC_CLASSPA entity2 = (MC_CLASSPA) entity;
    MC_CLASSaB axisAlignedBB2 = (MC_CLASSaB) axisAlignedBB;
    return this.mcAA.MC_FIELDjA.MC_METHODCC(entity2, axisAlignedBB2);
  }

  @Override
  public boolean matchesObject(Object entity, Object axisAlignedBB) {
    MC_CLASSPA entity2 = (MC_CLASSPA) entity;
    MC_CLASSaB axisAlignedBB2 = (MC_CLASSaB) axisAlignedBB;
    return (this.mcAA.MC_FIELDjA.MC_METHODCC(entity2, axisAlignedBB2).count() > 0L);
  }

  @Override
  public Object findObject(Object entity, Object axisAlignedBB) {
    MC_CLASSPA entity2 = (MC_CLASSPA) entity;
    Iterator iterator =
        this.mcAA.MC_FIELDjA.MC_METHODCC(entity2, (MC_CLASSaB) axisAlignedBB).iterator();
    MC_CLASSaB axisAlignedBB2 = null;
    double positiveInfinity = Double.POSITIVE_INFINITY;

    while (iterator.hasNext()) {
      MC_CLASSYA item;
      if (!(item = (MC_CLASSYA) iterator.next()).MC_METHODoC()) {
        MC_CLASSaB boundingBox;
        if (!((boundingBox = item.MC_METHODGC()).MC_FIELDbB - boundingBox.MC_FIELDcB <= 1.0)
            || !(boundingBox.MC_FIELDfB - boundingBox.MC_FIELDgB <= 1.0)
            || !(boundingBox.MC_FIELDdB - boundingBox.MC_FIELDeB <= 1.0)) {
          for (int index = (int) boundingBox.MC_FIELDcB; index <= boundingBox.MC_FIELDbB; index++) {
            for (int index2 = (int) boundingBox.MC_FIELDeB;
                index2 <= boundingBox.MC_FIELDdB;
                index2++) {
              for (int index3 = (int) boundingBox.MC_FIELDgB;
                  index3 <= boundingBox.MC_FIELDfB;
                  index3++) {
                this.mclB.MC_METHODaC(index, index3, index2);
                MC_CLASSYA collisionShape;
                if ((collisionShape =
                        this.mcAA
                            .MC_FIELDjA
                            .MC_METHOD4A(this.mclB)
                            .MC_METHODPD(this.mcAA.MC_FIELDjA, this.mclB))
                    != MC_CLASSGB.MC_METHODQD()) {
                  MC_CLASSaB offset = collisionShape.MC_METHODGC().MC_METHODRD(this.mclB);
                  double distanceSq;
                  if ((distanceSq =
                          entity2.MC_METHODlI(
                              offset.MC_FIELDcB + 0.5,
                              offset.MC_FIELDgB + 0.5,
                              offset.MC_FIELDeB + 0.5))
                      < positiveInfinity) {
                    positiveInfinity = distanceSq;
                    axisAlignedBB2 = offset;
                  }
                }
              }
            }
          }
        } else {
          double distanceSq2;
          if ((distanceSq2 =
                  entity2.MC_METHODlI(
                      boundingBox.MC_FIELDcB + 0.5,
                      boundingBox.MC_FIELDgB + 0.5,
                      boundingBox.MC_FIELDeB + 0.5))
              < positiveInfinity) {
            positiveInfinity = distanceSq2;
            axisAlignedBB2 = boundingBox;
          }
        }
      }
    }

    return axisAlignedBB2 != null
        ? new MC_CLASSkA(
            axisAlignedBB2.MC_FIELDcB, axisAlignedBB2.MC_FIELDgB, axisAlignedBB2.MC_FIELDeB)
        : null;
  }
}
