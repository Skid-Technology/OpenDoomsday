package com.doomsdayclient.mc.entity;

import com.doomsdayclient.event.listener.ClickMouseListener;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSFA;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSOA;
import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASSSA;
import net.minecraft.obf.MC_CLASSTA;
import net.minecraft.obf.MC_CLASSVA;
import net.minecraft.obf.MC_CLASSWA;
import net.minecraft.obf.MC_CLASSXA;
import net.minecraft.obf.MC_CLASSYA;
import net.minecraft.obf.MC_CLASSZA;

public class PlayerProfileAccess1_11 extends PlayerProfileAccess {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODHA();

  @Override
  public float createFloat(Object iBlockState, Object world, Object blockPos) {
    return ((MC_CLASSHA) iBlockState)
        .MC_METHODFA()
        .MC_METHODGA((MC_CLASSHA) iBlockState, (MC_CLASSJA) world, (MC_CLASSKA) blockPos);
  }

  @Override
  public int getInt4(Object itemStack) {
    return ((MC_CLASSZA) itemStack).MC_METHODbA();
  }

  @Override
  public boolean matchesObject14(Object entity) {
    return ((MC_CLASSFA) entity).MC_METHODfA();
  }

  @Override
  public Object createObject() {
    return this.mcAA.MC_FIELDXA.MC_METHODXA();
  }

  @Override
  public Object computeObject() {
    return this.mcAA.MC_FIELDXA.MC_METHODYA();
  }

  @Override
  public boolean isActive() {
    return this.mcAA.MC_FIELDTA.MC_FIELDUA;
  }

  @Override
  public void applyInt(int intValue, Object entity) {
    this.mcAA.MC_FIELDVA.MC_METHODIA(intValue, (MC_CLASSFA) entity);
  }

  @Override
  public float getFloat(Object entity) {
    return ((MC_CLASSFA) entity).MC_FIELDWA;
  }

  @Override
  public boolean matchesObject8(Object itemStack) {
    return ((MC_CLASSZA) itemStack).MC_METHODcA();
  }

  @Override
  public Object buildObject() {
    return MC_CLASSZA.MC_FIELDpA;
  }

  @Override
  public void setObject3(Object object3) {
    super.active = false;
    MC_CLASSSA objectMouseOver = (MC_CLASSSA) object3;
    if (this.isActive7()) {
      if (this.mcAA.MC_FIELDaA != null && this.mcAA.MC_FIELDaA.MC_FIELDfA != null) {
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

    MC_CLASSSA objectMouseOver2 = this.mcAA.MC_FIELDaA;
    this.mcAA.MC_FIELDaA = objectMouseOver;
    if (this.mcAA.MC_FIELDaA != null && this.mcAA.MC_FIELDaA.MC_FIELDfA != null) {
      this.setMcSA(this.mcAA.MC_FIELDaA);
    }

    ClickMouseListener.enabled = true;
    if (this.mcAA.MC_FIELDaA != null
        && super.moduleManager.combatStateAdapter.methodInvoker3 != null) {
      super.moduleManager.combatStateAdapter.methodInvoker3.setObject(this.mcAA);
    }

    ClickMouseListener.enabled = false;
    this.mcAA.MC_FIELDaA = objectMouseOver2;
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
      MC_CLASSSA rayTraceResult;
      if ((rayTraceResult = (MC_CLASSSA) object9) != null && !this.mcAA.MC_FIELDXA.MC_METHODPA()) {
        if (rayTraceResult.MC_FIELDcA == MC_CLASSTA.MC_FIELDdA) {
          this.mcAA.MC_FIELDeA.MC_METHODQA(this.mcAA.MC_FIELDXA, rayTraceResult.MC_FIELDfA);
        } else if (rayTraceResult.MC_FIELDcA == MC_CLASSTA.MC_FIELDgA) {
          var blockPosition = rayTraceResult.MC_METHODRA();
          if (this.mcAA.MC_FIELDVA.MC_METHODSA(blockPosition).MC_METHODTA()
              != MC_CLASSVA.MC_FIELDhA) {
            this.mcAA.MC_FIELDeA.MC_METHODUA(blockPosition, rayTraceResult.MC_FIELDiA);
          }
        } else {
          this.mcAA.MC_FIELDXA.MC_METHODVA();
        }

        this.execute5();
      }
    }
  }

  private void setMcSA(MC_CLASSSA mcSA) {
    MC_CLASSXA positionEyes = this.mcAA.MC_FIELDXA.MC_METHODdA(1.0F);
    MC_CLASSXA hitVec = mcSA.MC_FIELDjA;
    double doubleValue = positionEyes.MC_METHODeA(hitVec);
    double doubleValue2 = this.getDouble(doubleValue);
    if (doubleValue != doubleValue2) {
      double difference = positionEyes.MC_FIELDmA - hitVec.MC_FIELDmA;
      double difference2 = positionEyes.MC_FIELDnA - hitVec.MC_FIELDnA;
      double difference3 = positionEyes.MC_FIELDoA - hitVec.MC_FIELDoA;
      difference = difference / doubleValue * doubleValue2;
      difference2 = difference2 / doubleValue * doubleValue2;
      difference3 = difference3 / doubleValue * doubleValue2;
      mcSA.MC_FIELDjA =
          new MC_CLASSXA(
              positionEyes.MC_FIELDmA + difference,
              positionEyes.MC_FIELDnA + difference2,
              positionEyes.MC_FIELDoA + difference3);
    }
  }

  @Override
  public boolean matchesObject(Object entity, boolean flag) {
    super.active = false;
    super.visible = false;
    MC_CLASSSA objectMouseOver = this.mcAA.MC_FIELDaA;
    if (flag) {
      if (this.mcAA.MC_FIELDaA == null || this.mcAA.MC_FIELDaA.MC_FIELDfA != entity) {
        this.mcAA.MC_FIELDaA = new MC_CLASSSA((MC_CLASSFA) entity);
      }

      this.setMcSA(this.mcAA.MC_FIELDaA);
    } else {
      MC_CLASSXA vec3d;
      if (this.mcAA.MC_FIELDaA != null) {
        vec3d = this.mcAA.MC_FIELDaA.MC_FIELDjA;
      } else {
        vec3d = new MC_CLASSXA(0.0, 0.0, 0.0);
      }

      this.mcAA.MC_FIELDaA =
          new MC_CLASSSA(
              MC_CLASSTA.MC_FIELDkA,
              vec3d,
              MC_CLASSWA.MC_FIELDlA,
              new MC_CLASSKA(
                  MC_CLASSYA.MC_METHODWA(vec3d.MC_FIELDmA),
                  MC_CLASSYA.MC_METHODWA(vec3d.MC_FIELDnA),
                  MC_CLASSYA.MC_METHODWA(vec3d.MC_FIELDoA)));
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
    this.mcAA.MC_FIELDaA = objectMouseOver;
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
        this.mcAA.MC_FIELDeA.MC_METHODQA(this.mcAA.MC_FIELDXA, (MC_CLASSFA) entity);
      } else {
        this.mcAA.MC_FIELDXA.MC_METHODVA();
      }

      this.mcAA.MC_FIELDXA.MC_METHODJA(MC_CLASSOA.MC_FIELDYA);
    }
  }

  @Override
  public void applyObject(Object entity, float stepHeight) {
    ((MC_CLASSFA) entity).MC_FIELDWA = stepHeight;
  }

  @Override
  public void execute5() {
    this.mcAA.MC_FIELDXA.MC_METHODJA(MC_CLASSOA.MC_FIELDYA);
  }

  @Override
  public float computeFloat() {
    return (super.moduleManager.combatStateAdapter.memberAccessorBase29.readInt(
                this.mcAA.MC_FIELDXA)
            + 0.5F)
        / this.mcAA.MC_FIELDXA.MC_METHODKA();
  }

  @Override
  public int computeInt(Object block, int intValue) {
    MC_CLASSIA block2 = (MC_CLASSIA) block;
    return intValue > 0
        ? block2.MC_METHODNA(intValue).MC_METHODMA().MC_FIELDZA | 0xFF000000
        : block2.MC_METHODLA().MC_METHODMA().MC_FIELDZA | 0xFF000000;
  }

  @Override
  public String getString(Object entity) {
    return ((MC_CLASSFA) entity).MC_METHODOA();
  }

  @Override
  public float getFloat() {
    return this.mcAA.MC_METHODZA();
  }

  @Override
  public Object getObject5(Object blockPos) {
    MC_CLASSKA blockPos2 = (MC_CLASSKA) blockPos;
    return this.mcAA.MC_FIELDVA.MC_METHODSA(blockPos2).MC_METHODaA(this.mcAA.MC_FIELDVA, blockPos2);
  }

  @Override
  public void applyFloat(float floatValue, float floatValue2) {}

  @Override
  public Object getObject(Object entityPlayer) {
    return ((MC_CLASSPA) entityPlayer).MC_FIELDqA.MC_FIELDrA.MC_METHODlA(3);
  }

  @Override
  public Object findObject(Object entityPlayer) {
    return ((MC_CLASSPA) entityPlayer).MC_FIELDqA.MC_FIELDrA.MC_METHODlA(2);
  }

  @Override
  public Object fromObject(Object entityPlayer) {
    return ((MC_CLASSPA) entityPlayer).MC_FIELDqA.MC_FIELDrA.MC_METHODlA(1);
  }

  @Override
  public Object parseObject(Object entityPlayer) {
    return ((MC_CLASSPA) entityPlayer).MC_FIELDqA.MC_FIELDrA.MC_METHODlA(0);
  }
}
