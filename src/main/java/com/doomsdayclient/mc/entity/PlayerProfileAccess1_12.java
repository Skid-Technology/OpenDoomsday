package com.doomsdayclient.mc.entity;

import com.doomsdayclient.event.listener.ClickMouseListener;
import net.minecraft.obf.MC_CLASS5B;
import net.minecraft.obf.MC_CLASS8A;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASSRA;
import net.minecraft.obf.MC_CLASSUD;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSiB;
import net.minecraft.obf.MC_CLASSnA;
import net.minecraft.obf.MC_CLASSoA;
import net.minecraft.obf.MC_CLASSqA;
import net.minecraft.obf.MC_CLASSrB;
import net.minecraft.obf.MC_CLASSrF;
import net.minecraft.obf.MC_CLASSyA;

public class PlayerProfileAccess1_12 extends PlayerProfileAccess {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public MC_CLASSoA mcoA = new MC_CLASSoA(0, 0, 0);

  @Override
  public boolean matchesObject19(Object value) {
    return value instanceof MC_CLASSUD;
  }

  @Override
  public float createFloat(Object iBlockState, Object world, Object blockPos) {
    return ((MC_CLASSqA) iBlockState)
        .MC_METHODkB()
            .MC_METHODVI((MC_CLASSqA) iBlockState, (MC_CLASSPA) world, (MC_CLASSoA) blockPos);
  }

  @Override
  public Object createObject() {
    return this.mcAA.MC_FIELDDA.MC_METHODuA();
  }

  @Override
  public boolean matchesObject14(Object entity) {
    return ((MC_CLASSJA) entity).MC_METHODzM();
  }

  @Override
  public Object computeObject() {
    return this.mcAA.MC_FIELDDA.MC_METHODYB();
  }

  @Override
  public boolean isActive() {
    return this.mcAA.MC_FIELDAA.MC_FIELDNC;
  }

  @Override
  public void applyInt(int intValue, Object entity) {
    this.mcAA.MC_FIELDlA.MC_METHOD2A(intValue, (MC_CLASSJA) entity);
  }

  @Override
  public boolean matchesObject8(Object itemStack) {
    return ((MC_CLASSaA) itemStack).MC_METHODFE();
  }

  @Override
  public Object buildObject() {
    return MC_CLASSaA.MC_FIELDKD;
  }

  @Override
  public int getInt4(Object itemStack) {
    return ((MC_CLASSaA) itemStack).MC_METHODGE();
  }

  @Override
  public void setObject3(Object object3) {
    MC_CLASSnA objectMouseOver = (MC_CLASSnA) object3;
    super.active = false;
    if (this.isActive7()) {
      if (this.mcAA.MC_FIELDzA != null && this.mcAA.MC_FIELDzA.MC_FIELD1A != null) {
        if (!super.enabled) {
          this.execute7();
        }

        super.enabled = true;
      } else {
        super.enabled = false;
      }

      this.execute6();
    } else {
      this.execute7();
    }

    MC_CLASSnA objectMouseOver2 = this.mcAA.MC_FIELDzA;
    this.mcAA.MC_FIELDzA = objectMouseOver;
    if (this.mcAA.MC_FIELDzA != null && this.mcAA.MC_FIELDzA.MC_FIELD1A != null) {
      this.setMcnA(this.mcAA.MC_FIELDzA);
    }

    ClickMouseListener.enabled = true;
    if (this.mcAA.MC_FIELDzA != null
        && super.moduleManager.combatStateAdapter.methodInvoker3 != null) {
      super.moduleManager.combatStateAdapter.methodInvoker3.setObject(this.mcAA);
    }

    ClickMouseListener.enabled = false;
    this.mcAA.MC_FIELDzA = objectMouseOver2;
    if (!super.active) {
      this.setObject9(object3);
    }
  }

  public void setObject9(Object object9) {
    int intValue;
    if (!this.isActive7()
        || !this.isActive9()
        || (intValue = this.getInt2()) <= 0
        || intValue > 10) {
      MC_CLASSnA rayTraceResult;
      if ((rayTraceResult = (MC_CLASSnA) object9) != null && !this.mcAA.MC_FIELDDA.MC_METHODcK()) {
        if (rayTraceResult.MC_FIELD_B == MC_CLASSiB.MC_FIELDvC) {
          this.mcAA.MC_FIELDkA.MC_METHODMD(this.mcAA.MC_FIELDDA, rayTraceResult.MC_FIELD1A);
        } else if (rayTraceResult.MC_FIELD_B == MC_CLASSiB.MC_FIELDjC) {
          var blockPosition = rayTraceResult.MC_METHOD5A();
          if (this.mcAA.MC_FIELDlA.MC_METHOD9A(blockPosition).MC_METHODhH()
              != MC_CLASS5B.MC_FIELD3H) {
            this.mcAA.MC_FIELDkA.MC_METHODlJ(blockPosition, rayTraceResult.MC_FIELDKB);
          }
        } else {
          this.mcAA.MC_FIELDDA.MC_METHODnF();
        }

        this.execute5();
      }
    }
  }

  private void setMcnA(MC_CLASSnA mcnA) {
    MC_CLASSyA positionEyes = this.mcAA.MC_FIELDDA.MC_METHODsH(1.0F);
    MC_CLASSyA hitVec = mcnA.MC_FIELDBC;
    double doubleValue = positionEyes.MC_METHODkD(hitVec);
    double doubleValue2 = this.getDouble(doubleValue);
    if (doubleValue != doubleValue2) {
      double difference = positionEyes.MC_FIELDGC - hitVec.MC_FIELDGC;
      double difference2 = positionEyes.MC_FIELDHC - hitVec.MC_FIELDHC;
      double difference3 = positionEyes.MC_FIELDIC - hitVec.MC_FIELDIC;
      difference = difference / doubleValue * doubleValue2;
      difference2 = difference2 / doubleValue * doubleValue2;
      difference3 = difference3 / doubleValue * doubleValue2;
      mcnA.MC_FIELDBC =
          new MC_CLASSyA(
              positionEyes.MC_FIELDGC + difference,
              positionEyes.MC_FIELDHC + difference2,
              positionEyes.MC_FIELDIC + difference3);
    }
  }

  @Override
  public boolean matchesObject(Object entity, boolean flag) {
    super.active = false;
    super.visible = false;
    MC_CLASSnA objectMouseOver = this.mcAA.MC_FIELDzA;
    if (flag) {
      if (this.mcAA.MC_FIELDzA == null || this.mcAA.MC_FIELDzA.MC_FIELD1A != entity) {
        this.mcAA.MC_FIELDzA = new MC_CLASSnA((MC_CLASSJA) entity);
      }

      this.setMcnA(this.mcAA.MC_FIELDzA);
    } else {
      MC_CLASSyA vec3d;
      if (this.mcAA.MC_FIELDzA != null) {
        vec3d = this.mcAA.MC_FIELDzA.MC_FIELDBC;
      } else {
        vec3d = new MC_CLASSyA(0.0, 0.0, 0.0);
      }

      this.mcAA.MC_FIELDzA =
          new MC_CLASSnA(
              MC_CLASSiB.MC_FIELDAC,
              vec3d,
              MC_CLASS_A.MC_FIELDYC,
              new MC_CLASSoA(
                  MC_CLASSRA.MC_METHODGC(vec3d.MC_FIELDGC),
                  MC_CLASSRA.MC_METHODGC(vec3d.MC_FIELDHC),
                  MC_CLASSRA.MC_METHODGC(vec3d.MC_FIELDIC)));
    }

    if (this.isActive7()) {
      this.execute6();
    } else {
      this.execute7();
    }

    ClickMouseListener.enabled = true;
    if (super.moduleManager.combatStateAdapter.methodInvoker3 != null) {
      super.moduleManager.combatStateAdapter.methodInvoker3.setObject(this.mcAA);
    }

    ClickMouseListener.enabled = false;
    this.mcAA.MC_FIELDzA = objectMouseOver;
    if (!super.active) {
      this.writeObject(entity, true);
    }

    return super.visible;
  }

  private void writeObject(Object entity, boolean flag) {
    int intValue;
    if (!this.isActive7()
        || !this.isActive9()
        || (intValue = this.getInt2()) <= 0
        || intValue > 10) {
      if (flag) {
        this.mcAA.MC_FIELDkA.MC_METHODMD(this.mcAA.MC_FIELDDA, (MC_CLASSJA) entity);
      } else {
        this.mcAA.MC_FIELDDA.MC_METHODnF();
      }

      this.mcAA.MC_FIELDDA.MC_METHOD6C(MC_CLASSrB.MC_FIELDUC);
    }
  }

  @Override
  public float getFloat(Object entity) {
    return ((MC_CLASSJA) entity).MC_FIELDxE;
  }

  @Override
  public void applyObject(Object entity, float stepHeight) {
    ((MC_CLASSJA) entity).MC_FIELDxE = stepHeight;
  }

  @Override
  public void execute5() {
    this.mcAA.MC_FIELDDA.MC_METHOD6C(MC_CLASSrB.MC_FIELDUC);
  }

  @Override
  public float computeFloat() {
    return (super.moduleManager.combatStateAdapter.memberAccessorBase29.readInt(
                this.mcAA.MC_FIELDDA)
            + 0.5F)
        / this.mcAA.MC_FIELDDA.MC_METHODWI();
  }

  @Override
  public int computeInt(Object block, int intValue) {
    MC_CLASS8A block2 = (MC_CLASS8A) block;
    return intValue > 0
        ? block2.MC_METHOD4J(intValue).MC_METHOD3J(null, this.mcoA).MC_FIELDyH | 0xFF000000
        : block2.MC_METHOD1C().MC_METHOD3J(null, this.mcoA).MC_FIELDyH | 0xFF000000;
  }

  @Override
  public String getString(Object entity) {
    return ((MC_CLASSJA) entity).MC_METHOD6K();
  }

  @Override
  public float getFloat() {
    return this.mcAA.MC_METHODQE();
  }

  @Override
  public Object getObject5(Object blockPos) {
    MC_CLASSoA blockPos2 = (MC_CLASSoA) blockPos;
    return this.mcAA.MC_FIELDlA.MC_METHOD9A(blockPos2).MC_METHOD9C(this.mcAA.MC_FIELDlA, blockPos2);
  }

  @Override
  public void applyFloat(float floatValue, float floatValue2) {
    this.mcAA.MC_FIELDDA.MC_METHODVO(MC_CLASSrF.MC_FIELD_J, floatValue, floatValue2);
  }

  @Override
  public Object getObject(Object entityPlayer) {
    return ((MC_CLASSNA) entityPlayer).MC_FIELDID.MC_FIELDJD.MC_METHODHE(3);
  }

  @Override
  public Object findObject(Object entityPlayer) {
    return ((MC_CLASSNA) entityPlayer).MC_FIELDID.MC_FIELDJD.MC_METHODHE(2);
  }

  @Override
  public Object fromObject(Object entityPlayer) {
    return ((MC_CLASSNA) entityPlayer).MC_FIELDID.MC_FIELDJD.MC_METHODHE(1);
  }

  @Override
  public Object parseObject(Object entityPlayer) {
    return ((MC_CLASSNA) entityPlayer).MC_FIELDID.MC_FIELDJD.MC_METHODHE(0);
  }
}
