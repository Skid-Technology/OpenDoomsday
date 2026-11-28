package com.doomsdayclient.mc.combat;

import java.util.Collections;
import java.util.Iterator;
import net.minecraft.obf.MC_CLASS.A;
import net.minecraft.obf.MC_CLASSBA;
import net.minecraft.obf.MC_CLASSBB;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSSA;
import net.minecraft.obf.MC_CLASSaA;

public class AttackInteraction1_15 extends AttackInteractionHandler {
  public MC_CLASSHA mcHA = MC_CLASSHA.MC_METHODMA();
  public A a = new A();

  @Override
  public Object createObject(Object entity, Object axisAlignedBB) {
    MC_CLASSLA entity2 = (MC_CLASSLA) entity;
    MC_CLASSSA axisAlignedBB2 = (MC_CLASSSA) axisAlignedBB;
    return this.mcHA.MC_FIELDEA.MC_METHODZA(entity2, axisAlignedBB2);
  }

  @Override
  public Object computeObject(Object entity, Object axisAlignedBB) {
    MC_CLASSLA entity2 = (MC_CLASSLA) entity;
    MC_CLASSSA axisAlignedBB2 = (MC_CLASSSA) axisAlignedBB;
    return this.mcHA.MC_FIELDEA.MC_METHODZA(entity2, axisAlignedBB2);
  }

  @Override
  public boolean matchesObject(Object entity, Object axisAlignedBB) {
    MC_CLASSLA entity2 = (MC_CLASSLA) entity;
    MC_CLASSSA axisAlignedBB2 = (MC_CLASSSA) axisAlignedBB;
    return (this.mcHA.MC_FIELDEA.MC_METHODZA(entity2, axisAlignedBB2).count() > 0L);
  }

  @Override
  public Object findObject(Object entity, Object axisAlignedBB) {
    MC_CLASSLA entity2 = (MC_CLASSLA) entity;
    Iterator iterator =
        this.mcHA
            .MC_FIELDEA
            .MC_METHODuC(entity2, (MC_CLASSSA) axisAlignedBB, Collections.EMPTY_SET)
            .iterator();
    MC_CLASSSA axisAlignedBB2 = null;
    double positiveInfinity = Double.POSITIVE_INFINITY;

    while (iterator.hasNext()) {
      MC_CLASSBA item;
      if (!(item = (MC_CLASSBA) iterator.next()).MC_METHODrC()) {
        MC_CLASSSA boundingBox;
        if (!((boundingBox = item.MC_METHODsC()).MC_FIELDkB - boundingBox.MC_FIELDhB <= 1.0)
            || !(boundingBox.MC_FIELDaB - boundingBox.MC_FIELDZB <= 1.0)
            || !(boundingBox.MC_FIELDjB - boundingBox.MC_FIELDiB <= 1.0)) {
          for (int index = (int) boundingBox.MC_FIELDhB; index <= boundingBox.MC_FIELDkB; index++) {
            for (int index2 = (int) boundingBox.MC_FIELDiB;
                index2 <= boundingBox.MC_FIELDjB;
                index2++) {
              for (int index3 = (int) boundingBox.MC_FIELDZB;
                  index3 <= boundingBox.MC_FIELDaB;
                  index3++) {
                this.a.MC_METHODvC(index, index3, index2);
                MC_CLASSBA collisionShape;
                if ((collisionShape =
                        this.mcHA
                            .MC_FIELDEA
                            .MC_METHODwC(this.a)
                            .MC_METHODQA(this.mcHA.MC_FIELDEA, this.a))
                    != MC_CLASSBB.MC_METHODxC()) {
                  MC_CLASSSA offset = collisionShape.MC_METHODsC().MC_METHODyC(this.a);
                  double distanceSq;
                  if ((distanceSq =
                          entity2.MC_METHODtC(
                              offset.MC_FIELDhB + 0.5,
                              offset.MC_FIELDZB + 0.5,
                              offset.MC_FIELDiB + 0.5))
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
                  entity2.MC_METHODtC(
                      boundingBox.MC_FIELDhB + 0.5,
                      boundingBox.MC_FIELDZB + 0.5,
                      boundingBox.MC_FIELDiB + 0.5))
              < positiveInfinity) {
            positiveInfinity = distanceSq2;
            axisAlignedBB2 = boundingBox;
          }
        }
      }
    }

    return axisAlignedBB2 != null
        ? new MC_CLASSaA(
            axisAlignedBB2.MC_FIELDhB, axisAlignedBB2.MC_FIELDZB, axisAlignedBB2.MC_FIELDiB)
        : null;
  }
}
