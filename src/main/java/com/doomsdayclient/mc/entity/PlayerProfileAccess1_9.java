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

public class PlayerProfileAccess1_9 extends PlayerProfileAccess {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  @Override
  public float createFloat(Object iBlockState, Object world, Object blockPos) {
    return ((MC_CLASSQA) iBlockState)
        .MC_METHODRA()
        .MC_METHODSA((MC_CLASSQA) iBlockState, (MC_CLASSNA) world, (MC_CLASSEA) blockPos);
  }

  @Override
  public boolean matchesObject8(Object value) {
    return (value == null);
  }

  @Override
  public boolean matchesObject14(Object value) {
    return false;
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
  public Object createObject() {
    return this.mcAA.MC_FIELDaA.MC_METHODiA();
  }

  @Override
  public Object computeObject() {
    return this.mcAA.MC_FIELDaA.MC_METHODjA();
  }

  @Override
  public boolean isActive() {
    return this.mcAA.MC_FIELDWA.MC_FIELDXA;
  }

  @Override
  public void applyInt(int intValue, Object entity) {
    this.mcAA.MC_FIELDYA.MC_METHODTA(intValue, (MC_CLASSUA) entity);
  }

  @Override
  public float getFloat(Object entity) {
    return ((MC_CLASSUA) entity).MC_FIELDZA;
  }

  @Override
  public void setObject3(Object object3) {
    MC_CLASSaA objectMouseOver = (MC_CLASSaA) object3;
    super.active = false;
    if (this.isActive7()) {
      if (this.mcAA.MC_FIELDdA != null && this.mcAA.MC_FIELDdA.MC_FIELDhA != null) {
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

    MC_CLASSaA objectMouseOver2 = this.mcAA.MC_FIELDdA;
    this.mcAA.MC_FIELDdA = objectMouseOver;
    if (this.mcAA.MC_FIELDdA != null && this.mcAA.MC_FIELDdA.MC_FIELDhA != null) {
      this.setMcaA(this.mcAA.MC_FIELDdA);
    }

    ClickMouseListener.enabled = true;
    if (this.mcAA.MC_FIELDdA != null
        && super.moduleManager.combatStateAdapter.methodInvoker3 != null) {
      super.moduleManager.combatStateAdapter.methodInvoker3.setObject(this.mcAA);
    }

    ClickMouseListener.enabled = false;
    this.mcAA.MC_FIELDdA = objectMouseOver2;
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
      if ((rayTraceResult = (MC_CLASSaA) object9) != null && !this.mcAA.MC_FIELDaA.MC_METHODaA()) {
        if (rayTraceResult.MC_FIELDfA == MC_CLASSbA.MC_FIELDgA) {
          this.mcAA.MC_FIELDAA.MC_METHODbA(this.mcAA.MC_FIELDaA, rayTraceResult.MC_FIELDhA);
        } else if (rayTraceResult.MC_FIELDfA == MC_CLASSbA.MC_FIELDiA) {
          var blockPosition = rayTraceResult.MC_METHODcA();
          if (this.mcAA.MC_FIELDYA.MC_METHODdA(blockPosition).MC_METHODeA()
              != MC_CLASScA.MC_FIELDjA) {
            this.mcAA.MC_FIELDAA.MC_METHODfA(blockPosition, rayTraceResult.MC_FIELDkA);
          }
        } else {
          this.mcAA.MC_FIELDaA.MC_METHODgA();
        }

        this.execute5();
      }
    }
  }

  private void setMcaA(MC_CLASSaA mcaA5) {
    MC_CLASSGA positionEyes = this.mcAA.MC_FIELDaA.MC_METHODmA(1.0F);
    MC_CLASSGA hitVec = mcaA5.MC_FIELDlA;
    double doubleValue = positionEyes.MC_METHODnA(hitVec);
    double doubleValue2 = this.getDouble(doubleValue);
    if (doubleValue != doubleValue2) {
      double difference = positionEyes.MC_FIELDoA - hitVec.MC_FIELDoA;
      double difference2 = positionEyes.MC_FIELDpA - hitVec.MC_FIELDpA;
      double difference3 = positionEyes.MC_FIELDqA - hitVec.MC_FIELDqA;
      difference = difference / doubleValue * doubleValue2;
      difference2 = difference2 / doubleValue * doubleValue2;
      difference3 = difference3 / doubleValue * doubleValue2;
      mcaA5.MC_FIELDlA =
          new MC_CLASSGA(
              positionEyes.MC_FIELDoA + difference,
              positionEyes.MC_FIELDpA + difference2,
              positionEyes.MC_FIELDqA + difference3);
    }
  }

  @Override
  public boolean matchesObject(Object entity, boolean flag) {
    super.active = false;
    super.visible = false;
    MC_CLASSaA objectMouseOver = this.mcAA.MC_FIELDdA;
    if (flag) {
      if (this.mcAA.MC_FIELDdA == null || this.mcAA.MC_FIELDdA.MC_FIELDhA != entity) {
        this.mcAA.MC_FIELDdA = new MC_CLASSaA((MC_CLASSUA) entity);
      }

      this.setMcaA(this.mcAA.MC_FIELDdA);
    } else {
      MC_CLASSGA vec3d;
      if (this.mcAA.MC_FIELDdA != null) {
        vec3d = this.mcAA.MC_FIELDdA.MC_FIELDlA;
      } else {
        vec3d = new MC_CLASSGA(0.0, 0.0, 0.0);
      }

      this.mcAA.MC_FIELDdA =
          new MC_CLASSaA(
              MC_CLASSbA.MC_FIELDmA,
              vec3d,
              MC_CLASSFA.MC_FIELDnA,
              new MC_CLASSEA(
                  MC_CLASSdA.MC_METHODhA(vec3d.MC_FIELDoA),
                  MC_CLASSdA.MC_METHODhA(vec3d.MC_FIELDpA),
                  MC_CLASSdA.MC_METHODhA(vec3d.MC_FIELDqA)));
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
    this.mcAA.MC_FIELDdA = objectMouseOver;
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
        this.mcAA.MC_FIELDAA.MC_METHODbA(this.mcAA.MC_FIELDaA, (MC_CLASSUA) entity);
      } else {
        this.mcAA.MC_FIELDaA.MC_METHODgA();
      }

      this.mcAA.MC_FIELDaA.MC_METHODUA(MC_CLASSHA.MC_FIELDbA);
    }
  }

  @Override
  public void applyObject(Object entity, float stepHeight) {
    ((MC_CLASSUA) entity).MC_FIELDZA = stepHeight;
  }

  @Override
  public void execute5() {
    this.mcAA.MC_FIELDaA.MC_METHODUA(MC_CLASSHA.MC_FIELDbA);
  }

  @Override
  public float computeFloat() {
    return (super.moduleManager.combatStateAdapter.memberAccessorBase29.readInt(
                this.mcAA.MC_FIELDaA)
            + 0.5F)
        / this.mcAA.MC_FIELDaA.MC_METHODVA();
  }

  @Override
  public int computeInt(Object block, int intValue) {
    MC_CLASSXA block2 = (MC_CLASSXA) block;
    return intValue > 0
        ? block2.MC_METHODYA(intValue).MC_METHODXA().MC_FIELDcA | 0xFF000000
        : block2.MC_METHODWA().MC_METHODXA().MC_FIELDcA | 0xFF000000;
  }

  @Override
  public String getString(Object entity) {
    return ((MC_CLASSUA) entity).MC_METHODZA().toString();
  }

  @Override
  public float getFloat() {
    return this.mcAA.MC_METHODkA();
  }

  @Override
  public Object getObject5(Object blockPos) {
    MC_CLASSEA blockPos2 = (MC_CLASSEA) blockPos;
    return this.mcAA.MC_FIELDYA.MC_METHODdA(blockPos2).MC_METHODlA(this.mcAA.MC_FIELDYA, blockPos2);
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
