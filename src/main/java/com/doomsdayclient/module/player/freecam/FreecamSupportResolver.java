package com.doomsdayclient.module.player.freecam;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.world.ClientWorldEntitiesAccess;
import com.doomsdayclient.module.player.Freecam;
import com.doomsdayclient.util.math.MathHelper;
import com.mojang.authlib.GameProfile;
import java.util.UUID;
import net.minecraft.obf.MC_CLASSOA;
import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASSQA;
import net.minecraft.obf.MC_CLASSRA;
import net.minecraft.obf.MC_CLASSSA;
import net.minecraft.obf.MC_CLASSTA;

public class FreecamSupportResolver extends MC_CLASSOA implements FreecamSupport {
  public MC_CLASSPA mcPA;
  public MC_CLASSQA mcQA = new MC_CLASSSA(MC_CLASSTA.MC_METHODGA().MC_FIELDAA);
  public FreecamMode1_21_2 freecamMode1_21_2;

  public FreecamSupportResolver(
      MC_CLASSRA clientLevel, MC_CLASSPA mcPA2, Freecam freecamMode1_21_22) {
    super(clientLevel, new GameProfile(UUID.randomUUID(), mcPA2.MC_METHODFA().getName()));
    this.MC_METHODHA(mcPA2);
    this.MC_METHODJA(mcPA2.MC_METHODIA());
    this.MC_METHODLA(mcPA2.MC_METHODKA());
    this.MC_METHODNA(mcPA2.MC_METHODMA());
    this.mcPA = mcPA2;
    this.freecamMode1_21_2 = (FreecamMode1_21_2) freecamMode1_21_22;
  }

  public float MC_METHODZD(float floatValue) {
    return this.MC_METHODJD();
  }

  @Override
  public float MC_METHODaD(float floatValue) {
    return this.MC_METHODbD() ? super.MC_METHODaD(floatValue) : this.MC_METHODTA();
  }

  public void MC_METHODOA() {
    try {
      this.MC_METHODPA().MC_METHODRA(this.mcPA.MC_METHODQA());
      this.MC_METHODSA();
      float floatValue = 0.3F;
      MC_CLASSQA mcQA2 = this.mcQA;
      ClientWorldEntitiesAccess.updateObject(mcQA2, false, floatValue);
      float leftImpulse = this.mcQA.MC_FIELDBA;
      float forwardImpulse = this.mcQA.MC_FIELDCA;
      boolean jumping = this.mcQA.MC_FIELDDA;
      boolean shiftKeyDown = this.mcQA.MC_FIELDEA;
      double x2 = this.freecamMode1_21_2.freecam.getX();
      double doubleValue = 0.0;
      if (jumping) {
        doubleValue = 0.0 + this.freecamMode1_21_2.vSpeed.getX();
      }

      if (shiftKeyDown) {
        doubleValue -= this.freecamMode1_21_2.vSpeed.getX();
      }

      float total = this.MC_METHODTA();
      if (forwardImpulse < 0.0F) {
        forwardImpulse = -1.0F;
      }

      if (forwardImpulse > 0.0F) {
        forwardImpulse = 1.0F;
      }

      if (leftImpulse < 0.0F) {
        leftImpulse = -1.0F;
      }

      if (leftImpulse > 0.0F) {
        leftImpulse = 1.0F;
      }

      if ((forwardImpulse != 0.0F || leftImpulse != 0.0F) && forwardImpulse != 0.0F) {
        if (leftImpulse >= 1.0F) {
          total += forwardImpulse > 0.0F ? -45 : 45;
          leftImpulse = 0.0F;
        } else if (leftImpulse <= -1.0F) {
          total += forwardImpulse > 0.0F ? 45 : -45;
          leftImpulse = 0.0F;
        }

        if (forwardImpulse > 0.0F) {
          forwardImpulse = 1.0F;
        } else if (forwardImpulse < 0.0F) {
          forwardImpulse = -1.0F;
        }
      }

      double doubleValue2 = MathHelper.getDouble14(MathHelper.createDouble(total + 90.0F));
      double doubleValue3 = MathHelper.getDouble13(MathHelper.createDouble(total + 90.0F));
      double sum = forwardImpulse * x2 * doubleValue2 + leftImpulse * x2 * doubleValue3;
      double difference = forwardImpulse * x2 * doubleValue3 - leftImpulse * x2 * doubleValue2;
      this.MC_METHODXA(
          this.MC_METHODUA() + sum,
          this.MC_METHODVA() + doubleValue,
          this.MC_METHODWA() + difference);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }
}
