package com.doomsdayclient.module.player.freecam;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.world.ClientWorldEntitiesAccess;
import com.doomsdayclient.module.player.Freecam;
import com.doomsdayclient.util.math.MathHelper;
import net.minecraft.obf.MC_CLASS3A;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSFA;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSaB;

public class FreecamSupportDelegate extends MC_CLASS3A implements FreecamSupport {
  public MC_CLASSFA mcFA;
  public MC_CLASSJA mcJA = new MC_CLASSNA(MC_CLASSAA.MC_METHODAA().MC_FIELDAA);
  public FreecamMode1_14 freecamMode1_14;

  public FreecamSupportDelegate(
      MC_CLASSKA clientWorld, MC_CLASSFA mcFA2, Freecam freecamMode1_142) {
    super(clientWorld, mcFA2.MC_METHODwC());
    this.MC_METHODxC(mcFA2);
    this.mcFA = mcFA2;
    this.freecamMode1_14 = (FreecamMode1_14) freecamMode1_142;
  }

  public float MC_METHODdQ(float floatValue) {
    return this.MC_FIELDIK;
  }

  @Override
  public float MC_METHODeQ(float floatValue) {
    return this.MC_METHODfQ() ? super.MC_METHODeQ(floatValue) : this.MC_FIELDIC;
  }

  public void MC_METHODyC() {
    try {
      this.MC_FIELDxA.MC_METHODIB(this.mcFA.MC_FIELDkA);
      this.MC_METHODzC();
      float floatValue = 0.3F;
      MC_CLASSJA mcJA2 = this.mcJA;
      ClientWorldEntitiesAccess.updateObject(mcJA2, false, floatValue);
      float moveStrafe = this.mcJA.MC_FIELDHA;
      float moveForward = this.mcJA.MC_FIELDIA;
      boolean jump = this.mcJA.MC_FIELDOA;
      boolean sneaking = this.mcJA.MC_FIELDQA;
      double x2 = this.freecamMode1_14.freecam.getX();
      double doubleValue = 0.0;
      if (jump) {
        doubleValue = 0.0 + this.freecamMode1_14.vSpeed.getX();
      }

      if (sneaking) {
        doubleValue -= this.freecamMode1_14.vSpeed.getX();
      }

      float total = this.MC_FIELDIC;
      if (moveForward < 0.0F) {
        moveForward = -1.0F;
      }

      if (moveForward > 0.0F) {
        moveForward = 1.0F;
      }

      if (moveStrafe < 0.0F) {
        moveStrafe = -1.0F;
      }

      if (moveStrafe > 0.0F) {
        moveStrafe = 1.0F;
      }

      if ((moveForward != 0.0F || moveStrafe != 0.0F) && moveForward != 0.0F) {
        if (moveStrafe >= 1.0F) {
          total += moveForward > 0.0F ? -45 : 45;
          moveStrafe = 0.0F;
        } else if (moveStrafe <= -1.0F) {
          total += moveForward > 0.0F ? 45 : -45;
          moveStrafe = 0.0F;
        }

        if (moveForward > 0.0F) {
          moveForward = 1.0F;
        } else if (moveForward < 0.0F) {
          moveForward = -1.0F;
        }
      }

      double doubleValue2 = MathHelper.getDouble14(MathHelper.createDouble(total + 90.0F));
      double doubleValue3 = MathHelper.getDouble13(MathHelper.createDouble(total + 90.0F));
      double sum = moveForward * x2 * doubleValue2 + moveStrafe * x2 * doubleValue3;
      double difference = moveForward * x2 * doubleValue3 - moveStrafe * x2 * doubleValue2;
      MC_CLASSaB offset = this.MC_METHOD1C().MC_METHODBC(sum, doubleValue, difference);
      this.MC_METHOD2C(offset);
      this.MC_METHOD3C();
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }
}
