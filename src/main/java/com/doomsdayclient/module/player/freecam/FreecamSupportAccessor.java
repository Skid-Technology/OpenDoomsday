package com.doomsdayclient.module.player.freecam;

import com.doomsdayclient.mc.world.ClientWorldEntitiesAccess;
import com.doomsdayclient.module.player.Freecam;
import com.doomsdayclient.util.math.MathHelper;
import com.mojang.authlib.GameProfile;
import java.util.UUID;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSBA;
import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSoB;
import net.minecraft.obf.MC_CLASSqD;

public class FreecamSupportAccessor extends MC_CLASSqD implements FreecamSupport {
  public MC_CLASSBA mcBA;
  public MC_CLASSoB mcoB = new MC_CLASSEA(MC_CLASSAA.MC_METHODuA().MC_FIELDxB);
  public FreecamMode1_21_2 freecamMode1_21_2;

  public FreecamSupportAccessor(
      MC_CLASSCA clientLevel, MC_CLASSBA mcBA2, Freecam freecamMode1_21_22) {
    super(clientLevel, new GameProfile(UUID.randomUUID(), mcBA2.MC_METHODQH()));
    this.MC_METHODoH(mcBA2);
    this.MC_METHODhD(mcBA2.MC_METHODgB());
    this.MC_METHODiD(mcBA2.MC_METHODfB());
    this.MC_METHODkD(mcBA2.MC_METHOD4C());
    this.mcBA = mcBA2;
    this.freecamMode1_21_2 = (FreecamMode1_21_2) freecamMode1_21_22;
  }

  public float MC_METHODpH(float floatValue) {
    return this.MC_METHODbH();
  }

  @Override
  public float MC_METHODqH(float floatValue) {
    return this.MC_METHODrH() ? super.MC_METHODqH(floatValue) : this.MC_METHODcH();
  }

  public void MC_METHODsH() {
    this.MC_METHODaD().MC_METHODcD(this.mcBA.MC_METHOD8D());
    this.MC_METHODtH();
    float floatValue = 0.3F;
    MC_CLASSoB mcoB2 = this.mcoB;
    ClientWorldEntitiesAccess.updateObject(mcoB2, false, floatValue);
    float floatValue2 = ClientWorldEntitiesAccess.parseFloat(this.mcoB);
    float floatValue3 = ClientWorldEntitiesAccess.fromObject(this.mcoB);
    boolean flag = ClientWorldEntitiesAccess.matchesObject9(this.mcoB);
    boolean flag2 = ClientWorldEntitiesAccess.matchesObject4(this.mcoB);
    double x = this.freecamMode1_21_2.freecam.getX();
    double doubleValue = 0.0;
    if (flag) {
      doubleValue = 0.0 + this.freecamMode1_21_2.vSpeed.getX();
    }

    if (flag2) {
      doubleValue -= this.freecamMode1_21_2.vSpeed.getX();
    }

    float total = this.MC_METHODcH();
    if (floatValue3 < 0.0F) {
      floatValue3 = -1.0F;
    }

    if (floatValue3 > 0.0F) {
      floatValue3 = 1.0F;
    }

    if (floatValue2 < 0.0F) {
      floatValue2 = -1.0F;
    }

    if (floatValue2 > 0.0F) {
      floatValue2 = 1.0F;
    }

    if ((floatValue3 != 0.0F || floatValue2 != 0.0F) && floatValue3 != 0.0F) {
      if (floatValue2 >= 1.0F) {
        total += floatValue3 > 0.0F ? -45 : 45;
        floatValue2 = 0.0F;
      } else if (floatValue2 <= -1.0F) {
        total += floatValue3 > 0.0F ? 45 : -45;
        floatValue2 = 0.0F;
      }

      if (floatValue3 > 0.0F) {
        floatValue3 = 1.0F;
      } else if (floatValue3 < 0.0F) {
        floatValue3 = -1.0F;
      }
    }

    double doubleValue2 = MathHelper.getDouble14(MathHelper.createDouble(total + 90.0F));
    double doubleValue3 = MathHelper.getDouble13(MathHelper.createDouble(total + 90.0F));
    double sum = floatValue3 * x * doubleValue2 + floatValue2 * x * doubleValue3;
    double difference = floatValue3 * x * doubleValue3 - floatValue2 * x * doubleValue2;
    this.MC_METHODZH(
        this.MC_METHODuH() + sum,
        this.MC_METHODvH() + doubleValue,
        this.MC_METHODwH() + difference);
  }
}
