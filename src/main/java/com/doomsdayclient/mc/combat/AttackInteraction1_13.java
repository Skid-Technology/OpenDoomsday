package com.doomsdayclient.mc.combat;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.obf.MC_CLASS2B;
import net.minecraft.obf.MC_CLASS3B;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSEB;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSWA;
import net.minecraft.obf.MC_CLASSXB;
import net.minecraft.obf.MC_CLASSYA;
import net.minecraft.obf.MC_CLASSgA;
import net.minecraft.obf.MC_CLASSgB;
import net.minecraft.obf.MC_CLASShB;

public class AttackInteraction1_13 extends AttackInteractionHandler {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public List<MC_CLASSXB> list = new ArrayList<>();

  @Override
  public Object createObject(Object entity, Object axisAlignedBB) {
    MC_CLASSHA entity2 = (MC_CLASSHA) entity;
    MC_CLASSXB axisAlignedBB2 = (MC_CLASSXB) axisAlignedBB;
    return this.mcAA.MC_FIELDjA.MC_METHODDC(entity2, axisAlignedBB2);
  }

  @Override
  public Object computeObject(Object entity, Object axisAlignedBB) {
    MC_CLASSHA entity2 = (MC_CLASSHA) entity;
    MC_CLASSXB axisAlignedBB2 = (MC_CLASSXB) axisAlignedBB;
    return this.mcAA.MC_FIELDjA.MC_METHODDC(entity2, axisAlignedBB2);
  }

  @Override
  public boolean matchesObject(Object entity, Object axisAlignedBB) {
    MC_CLASSHA entity2 = (MC_CLASSHA) entity;
    MC_CLASSXB axisAlignedBB2 = (MC_CLASSXB) axisAlignedBB;
    return (this.mcAA.MC_FIELDjA.MC_METHODDC(entity2, axisAlignedBB2).count() > 0L);
  }

  @Override
  public Object findObject(Object entity, Object axisAlignedBB) {
    Object[] shapes =
        this.mcAA.MC_FIELDjA.MC_METHODDC((MC_CLASSHA) entity, (MC_CLASSXB) axisAlignedBB).toArray();
    this.list.clear();
    int count = shapes.length;

    MC_CLASSXB boundingBox;
    for (int shapeIndex = 0; shapeIndex < count; shapeIndex++) {
      for (int index =
              (int) (boundingBox = ((MC_CLASSYA) shapes[shapeIndex]).MC_METHODIC()).MC_FIELDhB;
          index <= boundingBox.MC_FIELDgB;
          index++) {
        for (int index2 = (int) boundingBox.MC_FIELDjB;
            index2 <= boundingBox.MC_FIELDiB;
            index2++) {
          for (int index3 = (int) boundingBox.MC_FIELDlB;
              index3 <= boundingBox.MC_FIELDkB;
              index3++) {
            MC_CLASSgA blockPos = new MC_CLASSgA(index, index3, index2);
            MC_CLASSYA collisionShape;
            if ((collisionShape =
                    this.mcAA
                        .MC_FIELDjA
                        .MC_METHOD4A(blockPos)
                        .MC_METHODNC(this.mcAA.MC_FIELDjA, blockPos))
                != MC_CLASSEB.MC_METHODMD()) {
              this.list.add(collisionShape.MC_METHODIC().MC_METHODND(blockPos));
            }
          }
        }
      }
    }

    MC_CLASSgA blockPos2 = null;
    double doubleValue = 100.0;
    MC_CLASShB mutableBlockPos = new MC_CLASShB();

    for (MC_CLASSXB axisAlignedBB2 : this.list) {
      mutableBlockPos.MC_METHODVK(
          axisAlignedBB2.MC_FIELDhB, axisAlignedBB2.MC_FIELDlB, axisAlignedBB2.MC_FIELDjB);
      double doubleValue2;
      MC_CLASSWA block;
      double doubleValue3;
      double doubleValue4;
      if ((block = this.mcAA.MC_FIELDjA.MC_METHOD4A(mutableBlockPos).MC_METHODuB()) == null
          || !(block instanceof MC_CLASS2B) && !(block instanceof MC_CLASS3B)) {
        double difference = axisAlignedBB2.MC_FIELDgB - axisAlignedBB2.MC_FIELDhB;
        double difference2 = axisAlignedBB2.MC_FIELDkB - axisAlignedBB2.MC_FIELDlB;
        double difference3 = axisAlignedBB2.MC_FIELDiB - axisAlignedBB2.MC_FIELDjB;
        doubleValue3 = axisAlignedBB2.MC_FIELDhB + difference / 2.0;
        doubleValue4 = axisAlignedBB2.MC_FIELDlB + difference2 / 2.0;
        doubleValue2 = axisAlignedBB2.MC_FIELDjB + difference3 / 2.0;
      } else {
        doubleValue3 = MC_CLASSgB.MC_METHODMC(axisAlignedBB2.MC_FIELDhB) + 0.5;
        doubleValue4 = MC_CLASSgB.MC_METHODMC(axisAlignedBB2.MC_FIELDlB) + 0.5;
        doubleValue2 = MC_CLASSgB.MC_METHODMC(axisAlignedBB2.MC_FIELDjB) + 0.5;
      }

      double distance;
      if ((distance = this.mcAA.MC_FIELDAA.MC_METHODHD(doubleValue3, doubleValue4, doubleValue2))
          < doubleValue) {
        doubleValue = distance;
        blockPos2 =
            new MC_CLASSgA(
                axisAlignedBB2.MC_FIELDhB, axisAlignedBB2.MC_FIELDlB, axisAlignedBB2.MC_FIELDjB);
      }
    }

    return blockPos2;
  }
}
