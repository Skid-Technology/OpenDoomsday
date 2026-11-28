package com.doomsdayclient.module.player.freecam;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.player.Freecam;
import com.doomsdayclient.util.math.MathHelper;
import net.minecraft.obf.MC_CLASS1A;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSBA;
import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSXB;
import net.minecraft.obf.MC_CLASSjA;

public class FreecamSupportHandler extends MC_CLASS1A implements FreecamSupport {
  public MC_CLASSBA mcBA;
  public MC_CLASSCA mcCA = new MC_CLASSIA(MC_CLASSAA.MC_METHODAA().MC_FIELDEA);
  public FreecamMode1_13 freecamMode1_13;

  public FreecamSupportHandler(MC_CLASSjA world, MC_CLASSBA mcBA2, Freecam freecamMode1_132) {
    super(world, mcBA2.MC_METHODmC());
    this.MC_METHODnC(mcBA2);
    this.mcBA = mcBA2;
    this.freecamMode1_13 = (FreecamMode1_13) freecamMode1_132;
  }

  public float MC_METHODWN(float floatValue) {
    return this.MC_FIELDKC;
  }

  @Override
  public float MC_METHODXN(float floatValue) {
    return this.MC_METHODYN() ? super.MC_METHODXN(floatValue) : this.MC_FIELDGC;
  }

  public void MC_METHODoC() {
    try {
      this.MC_FIELD1A.MC_METHODHB(this.mcBA.MC_FIELDkA);
      this.MC_METHODpC();
      this.mcCA.MC_METHODqC();
      float moveStrafe = this.mcCA.MC_FIELDCA;
      float moveForward = this.mcCA.MC_FIELDDA;
      boolean jump = this.mcCA.MC_FIELDOA;
      boolean sneak = this.mcCA.MC_FIELDQA;
      double x2 = this.freecamMode1_13.freecam.getX();
      double doubleValue = 0.0;
      if (jump) {
        doubleValue = 0.0 + this.freecamMode1_13.vSpeed.getX();
      }

      if (sneak) {
        doubleValue -= this.freecamMode1_13.vSpeed.getX();
      }

      float total = this.MC_FIELDGC;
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
      MC_CLASSXB offset = this.MC_METHODrC().MC_METHODCC(sum, doubleValue, difference);
      this.MC_METHODsC(offset);
      this.MC_FIELDHC = (offset.MC_FIELDhB + offset.MC_FIELDgB) / 2.0;
      this.MC_FIELDIC = offset.MC_FIELDlB;
      this.MC_FIELDJC = (offset.MC_FIELDjB + offset.MC_FIELDiB) / 2.0;
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }
}
