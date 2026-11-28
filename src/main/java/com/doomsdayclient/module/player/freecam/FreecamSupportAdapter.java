package com.doomsdayclient.module.player.freecam;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.player.Freecam;
import com.doomsdayclient.util.math.MathHelper;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASSWA;
import net.minecraft.obf.MC_CLASSfA;

public class FreecamSupportAdapter extends MC_CLASSfA implements FreecamSupport {
  public MC_CLASSDA mcDA;
  public MC_CLASSHA mcHA = new MC_CLASSMA(MC_CLASSAA.MC_METHODAA().MC_FIELDAA);
  public FreecamMode1_8 freecamMode1_8;

  public FreecamSupportAdapter(MC_CLASSPA world, MC_CLASSDA mcDA2, Freecam freecamMode1_82) {
    super(world, mcDA2.MC_METHODeC());
    this.MC_METHODfC(mcDA2);
    this.mcDA = mcDA2;
    this.freecamMode1_8 = (FreecamMode1_8) freecamMode1_82;
  }

  public void MC_METHODgC() {
    try {
      this.MC_FIELDmA.MC_METHODzA(this.mcDA.MC_FIELDnA);
      this.MC_METHODhC();
      this.mcHA.MC_METHODiC();
      float moveStrafe = this.mcHA.MC_FIELDGA;
      float moveForward = this.mcHA.MC_FIELDFA;
      boolean jump = this.mcHA.MC_FIELDRA;
      boolean sneak = this.mcHA.MC_FIELDSA;
      double x2 = this.freecamMode1_8.freecam.getX();
      double doubleValue = 0.0;
      if (jump) {
        doubleValue = 0.0 + this.freecamMode1_8.vSpeed.getX();
      }

      if (sneak) {
        doubleValue -= this.freecamMode1_8.vSpeed.getX();
      }

      float total = this.MC_FIELD9B;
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
      MC_CLASSWA offset = this.MC_METHODjC().MC_METHOD8B(sum, doubleValue, difference);
      this.MC_METHODkC(offset);
      this.MC_FIELDJC = (offset.MC_FIELDhB + offset.MC_FIELDgB) / 2.0;
      this.MC_FIELDKC = offset.MC_FIELDlB;
      this.MC_FIELDLC = (offset.MC_FIELDjB + offset.MC_FIELDiB) / 2.0;
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }
}
