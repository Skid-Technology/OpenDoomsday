package com.doomsdayclient.module.player.freecam;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.world.ClientWorldEntitiesAccess;
import com.doomsdayclient.module.player.Freecam;
import com.doomsdayclient.util.math.MathHelper;
import com.mojang.authlib.GameProfile;
import java.util.UUID;
import net.minecraft.obf.MC_CLASSBA;
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSSA;
import net.minecraft.obf.MC_CLASSTA;
import net.minecraft.obf.MC_CLASSUA;
import net.minecraft.obf.MC_CLASSVA;

public class FreecamSupportProvider extends MC_CLASSSA implements FreecamSupport {
  public MC_CLASSTA mcTA;
  public MC_CLASSUA mcUA = new MC_CLASSVA(MC_CLASSBA.MC_METHODAA().MC_FIELDBA);
  public FreecamMode1_21_2 freecamMode1_21_2;

  public FreecamSupportProvider(
      MC_CLASSEA clientLevel, MC_CLASSTA mcTA2, Freecam freecamMode1_21_22) {
    super(clientLevel, new GameProfile(UUID.randomUUID(), mcTA2.MC_METHODHA().getName()));
    this.MC_METHODIA(mcTA2);
    this.MC_METHODKA(mcTA2.MC_METHODJA());
    this.MC_METHODMA(mcTA2.MC_METHODLA());
    this.MC_METHODOA(mcTA2.MC_METHODNA());
    this.mcTA = mcTA2;
    this.freecamMode1_21_2 = (FreecamMode1_21_2) freecamMode1_21_22;
  }

  public float MC_METHODuD(float floatValue) {
    return this.MC_METHODeD();
  }

  @Override
  public float MC_METHODvD(float floatValue) {
    return this.MC_METHODwD() ? super.MC_METHODvD(floatValue) : this.MC_METHODUA();
  }

  public void MC_METHODPA() {
    try {
      this.MC_METHODQA().MC_METHODSA(this.mcTA.MC_METHODRA());
      this.MC_METHODTA();
      float floatValue = 0.3F;
      MC_CLASSUA mcUA2 = this.mcUA;
      ClientWorldEntitiesAccess.updateObject(mcUA2, false, floatValue);
      float leftImpulse = this.mcUA.MC_FIELDCA;
      float forwardImpulse = this.mcUA.MC_FIELDDA;
      boolean jumping = this.mcUA.MC_FIELDEA;
      boolean shiftKeyDown = this.mcUA.MC_FIELDFA;
      double x2 = this.freecamMode1_21_2.freecam.getX();
      double doubleValue = 0.0;
      if (jumping) {
        doubleValue = 0.0 + this.freecamMode1_21_2.vSpeed.getX();
      }

      if (shiftKeyDown) {
        doubleValue -= this.freecamMode1_21_2.vSpeed.getX();
      }

      float total = this.MC_METHODUA();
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
      this.MC_METHODYA(
          this.MC_METHODVA() + sum,
          this.MC_METHODWA() + doubleValue,
          this.MC_METHODXA() + difference);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }
}
