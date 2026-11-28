package com.doomsdayclient.mc.combat;

import java.util.Iterator;
import net.minecraft.obf.MC_CLASS5A;
import net.minecraft.obf.MC_CLASS6A;
import net.minecraft.obf.MC_CLASSBA;
import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSNA;

public class AttackInteraction1_17 extends AttackInteractionHandler {
  public MC_CLASSBA mcBA = MC_CLASSBA.MC_METHODAA();
  public MC_CLASS6A mc6A = new MC_CLASS6A();

  @Override
  public Object createObject(Object entity, Object aabb) {
    MC_CLASSCA entity2 = (MC_CLASSCA) entity;
    MC_CLASSDA aabb2 = (MC_CLASSDA) aabb;
    return new AttackTargetIterable(this.mcBA.MC_FIELDAA.MC_METHODBA(entity2, aabb2).iterator());
  }

  @Override
  public Object computeObject(Object entity, Object aabb) {
    MC_CLASSCA entity2 = (MC_CLASSCA) entity;
    MC_CLASSDA aabb2 = (MC_CLASSDA) aabb;
    return this.mcBA.MC_FIELDAA.MC_METHODBA(entity2, aabb2);
  }

  @Override
  public boolean matchesObject(Object entity, Object aabb) {
    MC_CLASSCA entity2 = (MC_CLASSCA) entity;
    MC_CLASSDA aabb2 = (MC_CLASSDA) aabb;
    return (this.mcBA.MC_FIELDAA.MC_METHODBA(entity2, aabb2).count() > 0L);
  }

  @Override
  public Object findObject(Object entity, Object aabb) {
    MC_CLASSCA entity2 = (MC_CLASSCA) entity;
    Iterator iterator = this.mcBA.MC_FIELDAA.MC_METHODBA(entity2, (MC_CLASSDA) aabb).iterator();
    MC_CLASSDA aabb2 = null;
    double positiveInfinity = Double.POSITIVE_INFINITY;

    while (iterator.hasNext()) {
      MC_CLASS5A item;
      if (!(item = (MC_CLASS5A) iterator.next()).MC_METHODhB()) {
        MC_CLASSDA aabb3;
        if (!((aabb3 = item.MC_METHODiB()).MC_FIELDhA - aabb3.MC_FIELDfA <= 1.0)
            || !(aabb3.MC_FIELDbA - aabb3.MC_FIELDaA <= 1.0)
            || !(aabb3.MC_FIELDiA - aabb3.MC_FIELDgA <= 1.0)) {
          for (int index = (int) aabb3.MC_FIELDfA; index <= aabb3.MC_FIELDhA; index++) {
            for (int index2 = (int) aabb3.MC_FIELDgA; index2 <= aabb3.MC_FIELDiA; index2++) {
              for (int index3 = (int) aabb3.MC_FIELDaA; index3 <= aabb3.MC_FIELDbA; index3++) {
                this.mc6A.MC_METHODkB(index, index3, index2);
                MC_CLASS5A collisionShape;
                if ((collisionShape =
                        this.mcBA
                            .MC_FIELDAA
                            .MC_METHODlB(this.mc6A)
                            .MC_METHODmB(this.mcBA.MC_FIELDAA, this.mc6A))
                    != MC_CLASSGA.MC_METHODnB()) {
                  MC_CLASSDA aabb4 = collisionShape.MC_METHODiB().MC_METHODoB(this.mc6A);
                  double doubleValue;
                  if ((doubleValue =
                          entity2.MC_METHODjB(
                              aabb4.MC_FIELDfA + 0.5,
                              aabb4.MC_FIELDaA + 0.5,
                              aabb4.MC_FIELDgA + 0.5))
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
                  entity2.MC_METHODjB(
                      aabb3.MC_FIELDfA + 0.5, aabb3.MC_FIELDaA + 0.5, aabb3.MC_FIELDgA + 0.5))
              < positiveInfinity) {
            positiveInfinity = doubleValue2;
            aabb2 = aabb3;
          }
        }
      }
    }

    return aabb2 != null
        ? new MC_CLASSNA(aabb2.MC_FIELDfA, aabb2.MC_FIELDaA, aabb2.MC_FIELDgA)
        : null;
  }
}
