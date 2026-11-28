package com.doomsdayclient.mc.entity;

import com.doomsdayclient.event.listener.ClickMouseListener;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSFA;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSQA;
import net.minecraft.obf.MC_CLASSUA;
import net.minecraft.obf.MC_CLASSXA;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSbA;
import net.minecraft.obf.MC_CLASScA;
import net.minecraft.obf.MC_CLASSdA;

public class PlayerProfileAccess1_10 extends PlayerProfileAccess {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  @Override
  public float createFloat(Object iBlockState, Object world, Object blockPos) {
    return ((MC_CLASSQA) iBlockState)
        .MC_METHODQA()
        .MC_METHODRA((MC_CLASSQA) iBlockState, (MC_CLASSNA) world, (MC_CLASSEA) blockPos);
  }

  @Override
  public Object createObject() {
    return this.mcAA.MC_FIELDbA.MC_METHODhA();
  }

  @Override
  public Object computeObject() {
    return this.mcAA.MC_FIELDbA.MC_METHODiA();
  }

  @Override
  public boolean matchesObject14(Object entity) {
    return ((MC_CLASSUA) entity).MC_METHODnA();
  }

  @Override
  public boolean isActive() {
    return this.mcAA.MC_FIELDXA.MC_FIELDYA;
  }

  @Override
  public void applyInt(int intValue, Object entity) {
    this.mcAA.MC_FIELDZA.MC_METHODSA(intValue, (MC_CLASSUA) entity);
  }

  @Override
  public float getFloat(Object entity) {
    return ((MC_CLASSUA) entity).MC_FIELDaA;
  }

  @Override
  public void setObject3(Object object3) {
    MC_CLASSaA objectMouseOver = (MC_CLASSaA) object3;
    super.active = false;
    if (this.isActive7()) {
      if (this.mcAA.MC_FIELDeA != null && this.mcAA.MC_FIELDeA.MC_FIELDiA != null) {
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

    MC_CLASSaA objectMouseOver2 = this.mcAA.MC_FIELDeA;
    this.mcAA.MC_FIELDeA = objectMouseOver;
    if (this.mcAA.MC_FIELDeA != null && this.mcAA.MC_FIELDeA.MC_FIELDiA != null) {
      this.setMcaA(this.mcAA.MC_FIELDeA);
    }

    ClickMouseListener.enabled = true;
    if (this.mcAA.MC_FIELDeA != null
        && super.moduleManager.combatStateAdapter.methodInvoker3 != null) {
      super.moduleManager.combatStateAdapter.methodInvoker3.setObject(this.mcAA);
    }

    ClickMouseListener.enabled = false;
    this.mcAA.MC_FIELDeA = objectMouseOver2;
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
      MC_CLASSaA rayTraceResult;
      if ((rayTraceResult = (MC_CLASSaA) object9) != null && !this.mcAA.MC_FIELDbA.MC_METHODZA()) {
        if (rayTraceResult.MC_FIELDgA == MC_CLASSbA.MC_FIELDhA) {
          this.mcAA.MC_FIELDAA.MC_METHODaA(this.mcAA.MC_FIELDbA, rayTraceResult.MC_FIELDiA);
        } else if (rayTraceResult.MC_FIELDgA == MC_CLASSbA.MC_FIELDjA) {
          var blockPosition = rayTraceResult.MC_METHODbA();
          if (this.mcAA.MC_FIELDZA.MC_METHODcA(blockPosition).MC_METHODdA()
              != MC_CLASScA.MC_FIELDkA) {
            this.mcAA.MC_FIELDAA.MC_METHODeA(blockPosition, rayTraceResult.MC_FIELDlA);
          }
        } else {
          this.mcAA.MC_FIELDbA.MC_METHODfA();
        }

        this.execute5();
      }
    }
  }

  private void setMcaA(MC_CLASSaA mcaA5) {
    MC_CLASSGA positionEyes = this.mcAA.MC_FIELDbA.MC_METHODlA(1.0F);
    MC_CLASSGA hitVec = mcaA5.MC_FIELDmA;
    double doubleValue = positionEyes.MC_METHODmA(hitVec);
    double doubleValue2 = this.getDouble(doubleValue);
    if (doubleValue != doubleValue2) {
      double difference = positionEyes.MC_FIELDpA - hitVec.MC_FIELDpA;
      double difference2 = positionEyes.MC_FIELDqA - hitVec.MC_FIELDqA;
      double difference3 = positionEyes.MC_FIELDrA - hitVec.MC_FIELDrA;
      difference = difference / doubleValue * doubleValue2;
      difference2 = difference2 / doubleValue * doubleValue2;
      difference3 = difference3 / doubleValue * doubleValue2;
      mcaA5.MC_FIELDmA =
          new MC_CLASSGA(
              positionEyes.MC_FIELDpA + difference,
              positionEyes.MC_FIELDqA + difference2,
              positionEyes.MC_FIELDrA + difference3);
    }
  }

  @Override
  public boolean matchesObject(Object entity, boolean flag) {
    super.active = false;
    super.visible = false;
    MC_CLASSaA objectMouseOver = this.mcAA.MC_FIELDeA;
    if (flag) {
      if (this.mcAA.MC_FIELDeA == null || this.mcAA.MC_FIELDeA.MC_FIELDiA != entity) {
        this.mcAA.MC_FIELDeA = new MC_CLASSaA((MC_CLASSUA) entity);
      }

      this.setMcaA(this.mcAA.MC_FIELDeA);
    } else {
      MC_CLASSGA vec3d;
      if (this.mcAA.MC_FIELDeA != null) {
        vec3d = this.mcAA.MC_FIELDeA.MC_FIELDmA;
      } else {
        vec3d = new MC_CLASSGA(0.0, 0.0, 0.0);
      }

      this.mcAA.MC_FIELDeA =
          new MC_CLASSaA(
              MC_CLASSbA.MC_FIELDnA,
              vec3d,
              MC_CLASSFA.MC_FIELDoA,
              new MC_CLASSEA(
                  MC_CLASSdA.MC_METHODgA(vec3d.MC_FIELDpA),
                  MC_CLASSdA.MC_METHODgA(vec3d.MC_FIELDqA),
                  MC_CLASSdA.MC_METHODgA(vec3d.MC_FIELDrA)));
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
    this.mcAA.MC_FIELDeA = objectMouseOver;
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
        this.mcAA.MC_FIELDAA.MC_METHODaA(this.mcAA.MC_FIELDbA, (MC_CLASSUA) entity);
      } else {
        this.mcAA.MC_FIELDbA.MC_METHODfA();
      }

      this.mcAA.MC_FIELDbA.MC_METHODTA(MC_CLASSHA.MC_FIELDcA);
    }
  }

  @Override
  public boolean matchesObject8(Object value) {
    return (value == null);
  }

  @Override
  public Object buildObject() {
    return null;
  }

  @Override
  public int getInt4(Object itemStack) {
    return ((MC_CLASSDA) itemStack).MC_FIELDCA;
  }

  @Override
  public void applyObject(Object entity, float stepHeight) {
    ((MC_CLASSUA) entity).MC_FIELDaA = stepHeight;
  }

  @Override
  public void execute5() {
    this.mcAA.MC_FIELDbA.MC_METHODTA(MC_CLASSHA.MC_FIELDcA);
  }

  @Override
  public float computeFloat() {
    return (super.moduleManager.combatStateAdapter.memberAccessorBase29.readInt(
                this.mcAA.MC_FIELDbA)
            + 0.5F)
        / this.mcAA.MC_FIELDbA.MC_METHODUA();
  }

  @Override
  public int computeInt(Object block, int intValue) {
    MC_CLASSXA block2 = (MC_CLASSXA) block;
    return intValue > 0
        ? block2.MC_METHODXA(intValue).MC_METHODWA().MC_FIELDdA | 0xFF000000
        : block2.MC_METHODVA().MC_METHODWA().MC_FIELDdA | 0xFF000000;
  }

  @Override
  public String getString(Object entity) {
    return ((MC_CLASSUA) entity).MC_METHODYA();
  }

  @Override
  public float getFloat() {
    return this.mcAA.MC_METHODjA();
  }

  @Override
  public Object getObject5(Object blockPos) {
    MC_CLASSEA blockPos2 = (MC_CLASSEA) blockPos;
    return this.mcAA.MC_FIELDZA.MC_METHODcA(blockPos2).MC_METHODkA(this.mcAA.MC_FIELDZA, blockPos2);
  }

  @Override
  public void applyFloat(float floatValue, float floatValue2) {}

  @Override
  public Object getObject(Object entityPlayer) {
    return ((MC_CLASSLA) entityPlayer).MC_FIELDDA.MC_FIELDEA[3];
  }

  @Override
  public Object findObject(Object entityPlayer) {
    return ((MC_CLASSLA) entityPlayer).MC_FIELDDA.MC_FIELDEA[2];
  }

  @Override
  public Object fromObject(Object entityPlayer) {
    return ((MC_CLASSLA) entityPlayer).MC_FIELDDA.MC_FIELDEA[1];
  }

  @Override
  public Object parseObject(Object entityPlayer) {
    return ((MC_CLASSLA) entityPlayer).MC_FIELDDA.MC_FIELDEA[0];
  }
}
