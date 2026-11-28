package com.doomsdayclient.mc.combat;

import java.util.Collections;
import java.util.Iterator;
import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSFA;
import net.minecraft.obf.MC_CLASSIC;
import net.minecraft.obf.MC_CLASSLC;
import net.minecraft.obf.MC_CLASSOA;
import net.minecraft.obf.MC_CLASSbA;
import net.minecraft.obf.MC_CLASSlA;

public class AttackInteraction1_14 extends AttackInteractionHandler {
  public MC_CLASSCA mcCA = MC_CLASSCA.MC_METHODCA();
  public MC_CLASSIC mcIC = new MC_CLASSIC();

  @Override
  public Object createObject(Object entity, Object axisAlignedBB) {
    MC_CLASSOA entity2 = (MC_CLASSOA) entity;
    MC_CLASSbA axisAlignedBB2 = (MC_CLASSbA) axisAlignedBB;
    return this.mcCA.MC_FIELDRA.MC_METHODlA(entity2, axisAlignedBB2, Collections.EMPTY_SET);
  }

  @Override
  public Object computeObject(Object entity, Object axisAlignedBB) {
    MC_CLASSOA entity2 = (MC_CLASSOA) entity;
    MC_CLASSbA axisAlignedBB2 = (MC_CLASSbA) axisAlignedBB;
    return this.mcCA.MC_FIELDRA.MC_METHODlA(entity2, axisAlignedBB2, Collections.EMPTY_SET);
  }

  @Override
  public boolean matchesObject(Object entity, Object axisAlignedBB) {
    MC_CLASSOA entity2 = (MC_CLASSOA) entity;
    return (this.mcCA
            .MC_FIELDRA
            .MC_METHODlA(entity2, (MC_CLASSbA) axisAlignedBB, Collections.EMPTY_SET)
            .count()
        > 0L);
  }

  @Override
  public Object findObject(Object entity, Object axisAlignedBB) {
    MC_CLASSOA entity2 = (MC_CLASSOA) entity;
    Iterator iterator =
        this.mcCA
            .MC_FIELDRA
            .MC_METHODlA(entity2, (MC_CLASSbA) axisAlignedBB, Collections.EMPTY_SET)
            .iterator();
    MC_CLASSbA axisAlignedBB2 = null;
    double positiveInfinity = Double.POSITIVE_INFINITY;

    while (iterator.hasNext()) {
      MC_CLASSFA item;
      if (!(item = (MC_CLASSFA) iterator.next()).MC_METHODTF()) {
        MC_CLASSbA boundingBox;
        if (!((boundingBox = item.MC_METHODUF()).MC_FIELDTB - boundingBox.MC_FIELDQB <= 1.0)
            || !(boundingBox.MC_FIELDUB - boundingBox.MC_FIELDRB <= 1.0)
            || !(boundingBox.MC_FIELDVB - boundingBox.MC_FIELDSB <= 1.0)) {
          for (int index = (int) boundingBox.MC_FIELDQB; index <= boundingBox.MC_FIELDTB; index++) {
            for (int index2 = (int) boundingBox.MC_FIELDSB;
                index2 <= boundingBox.MC_FIELDVB;
                index2++) {
              for (int index3 = (int) boundingBox.MC_FIELDRB;
                  index3 <= boundingBox.MC_FIELDUB;
                  index3++) {
                this.mcIC.MC_METHODWF(index, index3, index2);
                MC_CLASSFA collisionShape;
                if ((collisionShape =
                        this.mcCA
                            .MC_FIELDRA
                            .MC_METHODWD(this.mcIC)
                            .MC_METHODcA(this.mcCA.MC_FIELDRA, this.mcIC))
                    != MC_CLASSLC.MC_METHODXF()) {
                  MC_CLASSbA offset = collisionShape.MC_METHODUF().MC_METHODYF(this.mcIC);
                  double distanceSq;
                  if ((distanceSq =
                          entity2.MC_METHODVF(
                              offset.MC_FIELDQB + 0.5,
                              offset.MC_FIELDRB + 0.5,
                              offset.MC_FIELDSB + 0.5))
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
                  entity2.MC_METHODVF(
                      boundingBox.MC_FIELDQB + 0.5,
                      boundingBox.MC_FIELDRB + 0.5,
                      boundingBox.MC_FIELDSB + 0.5))
              < positiveInfinity) {
            positiveInfinity = distanceSq2;
            axisAlignedBB2 = boundingBox;
          }
        }
      }
    }

    return axisAlignedBB2 != null
        ? new MC_CLASSlA(
            axisAlignedBB2.MC_FIELDQB, axisAlignedBB2.MC_FIELDRB, axisAlignedBB2.MC_FIELDSB)
        : null;
  }
}
