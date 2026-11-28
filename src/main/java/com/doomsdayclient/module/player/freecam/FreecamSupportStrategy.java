package com.doomsdayclient.module.player.freecam;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.world.ClientWorldEntitiesAccess;
import com.doomsdayclient.module.player.Freecam;
import com.doomsdayclient.util.math.MathHelper;
import com.mojang.authlib.GameProfile;
import java.util.UUID;
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASSQA;

public class FreecamSupportStrategy extends MC_CLASSLA implements FreecamSupport {
  public MC_CLASSEA mcEA;
  public MC_CLASSMA mcMA = new MC_CLASSPA(MC_CLASSQA.MC_METHODDA().MC_FIELDBA);
  public FreecamMode1_21_2 freecamMode1_21_2;

  public FreecamSupportStrategy(
      MC_CLASSNA clientLevel, MC_CLASSEA mcEA2, Freecam freecamMode1_21_22) {
    super(clientLevel, new GameProfile(UUID.randomUUID(), mcEA2.MC_METHODCA().getName()), null);
    this.MC_METHODEA(mcEA2);
    this.MC_METHODGA(mcEA2.MC_METHODFA());
    this.MC_METHODIA(mcEA2.MC_METHODHA());
    this.MC_METHODKA(mcEA2.MC_METHODJA());
    this.mcEA = mcEA2;
    this.freecamMode1_21_2 = (FreecamMode1_21_2) freecamMode1_21_22;
  }

  public float MC_METHODWG(float floatValue) {
    return this.MC_METHODXG();
  }

  @Override
  public float MC_METHODYG(float floatValue) {
    return this.MC_METHODZG() ? super.MC_METHODYG(floatValue) : this.MC_METHODQA();
  }

  public void MC_METHODLA() {
    try {
      this.MC_METHODMA().MC_METHODOA(this.mcEA.MC_METHODNA());
      this.MC_METHODPA();
      float floatValue = 0.3F;
      MC_CLASSMA mcMA2 = this.mcMA;
      ClientWorldEntitiesAccess.updateObject(mcMA2, false, floatValue);
      float leftImpulse = this.mcMA.MC_FIELDCA;
      float forwardImpulse = this.mcMA.MC_FIELDDA;
      boolean jumping = this.mcMA.MC_FIELDEA;
      boolean shiftKeyDown = this.mcMA.MC_FIELDFA;
      double x2 = this.freecamMode1_21_2.freecam.getX();
      double doubleValue = 0.0;
      if (jumping) {
        doubleValue = 0.0 + this.freecamMode1_21_2.vSpeed.getX();
      }

      if (shiftKeyDown) {
        doubleValue -= this.freecamMode1_21_2.vSpeed.getX();
      }

      float total = this.MC_METHODQA();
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
      this.MC_METHODUA(
          this.MC_METHODRA() + sum,
          this.MC_METHODSA() + doubleValue,
          this.MC_METHODTA() + difference);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }
}
