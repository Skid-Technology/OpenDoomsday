package com.doomsdayclient.render;

import com.doomsdayclient.util.math.MathHelper;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSBA;
import net.minecraft.obf.MC_CLASSQA;
import net.minecraft.obf.MC_CLASSYA;
import net.minecraft.obf.MC_CLASSfA;
import net.minecraft.obf.MC_CLASSmA;
import net.minecraft.obf.MC_CLASSnA;

public class TesselatorBackend1_17 extends TesselatorHelper {
  public MC_CLASSQA mcQA = MC_CLASSQA.MC_METHODDA();
  public MC_CLASSAA[] mcAAs = new MC_CLASSAA[256];
  public int count;
  public MC_CLASSBA mcBA;
  public MC_CLASSAA mcAA;
  public MC_CLASSAA mcAA2;
  public MC_CLASSBA mcBA2;

  public TesselatorBackend1_17() {
    for (int mcAAIndex = 0; mcAAIndex < this.mcAAs.length; mcAAIndex++) {
      this.mcAAs[mcAAIndex] = new MC_CLASSAA();
    }

    this.mcBA = new MC_CLASSBA();
    this.mcAA = new MC_CLASSAA();
    this.mcAA2 = new MC_CLASSAA();
    this.mcBA2 = new MC_CLASSBA(0.0F, 0.0F, -2000.0F);
  }

  @Override
  public void execute13() {}

  public static void initialize3() {
    MC_CLASSfA.MC_METHOD7A().MC_METHODVA().MC_METHODWA().MC_METHODsE(MC_CLASSfA.MC_METHODnE());
    MC_CLASSfA.MC_METHODlE();
  }

  @Override
  public void refresh() {
    MC_CLASSfA.MC_METHODnE().MC_METHODsE(this.mcAAs[--this.count]);
    initialize3();
  }

  @Override
  public void clearState() {
    this.mcAAs[this.count++].MC_METHODsE(MC_CLASSfA.MC_METHODnE());
  }

  @Override
  public void tick() {
    MC_CLASSfA.MC_METHODFF();
  }

  @Override
  public void update() {
    MC_CLASSfA.MC_METHODGF();
  }

  @Override
  public void onUpdate() {
    MC_CLASSfA.MC_METHODHF();
  }

  @Override
  public void dispatch() {
    MC_CLASSfA.MC_METHODIF();
  }

  @Override
  public void execute10() {}

  @Override
  public void execute11() {}

  @Override
  public void execute8() {
    MC_CLASSfA.MC_METHODDF();
  }

  @Override
  public void execute9() {
    MC_CLASSfA.MC_METHODEF();
  }

  @Override
  public void execute6() {}

  @Override
  public void execute7() {}

  @Override
  public void applyFloat(float floatValue, float floatValue2, float floatValue3) {
    MC_CLASSfA.MC_METHODnE()
        .MC_METHODuE(MC_CLASSAA.MC_METHODtE(floatValue, floatValue2, floatValue3));
    initialize3();
  }

  @Override
  public void updateFloat(float floatValue, float floatValue2, float floatValue3) {
    MC_CLASSfA.MC_METHODnE().MC_METHODwE(floatValue, floatValue2, floatValue3);
    initialize3();
  }

  @Override
  public boolean isActive() {
    return super.dirty;
  }

  @Override
  public void execute2() {
    MC_CLASSnA.MC_METHODjE();
  }

  @Override
  public void execute3() {
    MC_CLASSnA.MC_METHODkE();
  }

  @Override
  public void applyInt(int intValue, int intValue2, int intValue3, int intValue4) {
    if (super.dirty) {
      MC_CLASSnA.MC_METHODCF(intValue, intValue2, intValue3, intValue4);
    } else {
      GlStateGuard.draw(intValue, intValue2, intValue3, intValue4);
    }
  }

  @Override
  public void execute12() {}

  @Override
  public void execute14() {}

  @Override
  public void updateFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    MC_CLASSfA.MC_METHODsA(floatValue, floatValue2, floatValue3, floatValue4);
  }

  @Override
  public void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    float floatValue5;
    float floatValue6 =
        (float)
            MathHelper.getDouble13((floatValue5 = floatValue * (float) (Math.PI / 180.0)) / 2.0F);
    floatValue2 *= floatValue6;
    floatValue3 *= floatValue6;
    floatValue4 *= floatValue6;
    this.mcBA.MC_METHODxE(floatValue2, floatValue3, floatValue4);
    MC_CLASSfA.MC_METHODnE().MC_METHODpE(new MC_CLASSmA(this.mcBA, floatValue5, true));
    initialize3();
  }

  @Override
  public void execute5() {
    MC_CLASSYA mainCamera = this.mcQA.MC_FIELDOC.MC_METHODmE();
    MC_CLASSAA modelViewMatrix;
    (modelViewMatrix = MC_CLASSfA.MC_METHODnE()).MC_METHODrE();
    modelViewMatrix.MC_METHODpE(MC_CLASSBA.MC_FIELD6A.MC_METHODmB(mainCamera.MC_METHODoE()));
    modelViewMatrix.MC_METHODpE(
        MC_CLASSBA.MC_FIELD4A.MC_METHODmB(mainCamera.MC_METHODqE() + 180.0F));
    initialize3();
  }

  @Override
  public void execute4() {
    MC_CLASSfA.MC_METHODnE().MC_METHODrE();
    initialize3();
  }

  @Override
  public void execute() {}

  @Override
  public void setFloat(float floatValue) {
    MC_CLASSfA.MC_METHODnE().MC_METHODpE(MC_CLASSBA.MC_FIELD6A.MC_METHODmB(floatValue));
    initialize3();
  }

  @Override
  public void applyFloat(float floatValue) {
    MC_CLASSfA.MC_METHODnE().MC_METHODpE(MC_CLASSBA.MC_FIELDQC.MC_METHODmB(floatValue));
    initialize3();
  }

  @Override
  public void onFloat(float floatValue) {
    MC_CLASSfA.MC_METHODnE().MC_METHODpE(MC_CLASSBA.MC_FIELD4A.MC_METHODmB(floatValue));
    initialize3();
  }

  @Override
  public void writeFloat(float floatValue) {
    MC_CLASSfA.MC_METHODnE().MC_METHODpE(MC_CLASSBA.MC_FIELDRC.MC_METHODmB(floatValue));
    initialize3();
  }

  @Override
  public void updateFloat(float floatValue) {
    MC_CLASSfA.MC_METHODnE().MC_METHODpE(MC_CLASSBA.MC_FIELDSC.MC_METHODmB(floatValue));
    initialize3();
  }

  @Override
  public void setFloat2(float float2) {
    MC_CLASSfA.MC_METHODnE().MC_METHODpE(MC_CLASSBA.MC_FIELDTC.MC_METHODmB(float2));
    initialize3();
  }

  @Override
  public void render() {
    if (!super.dirty) {
      super.render();
    } else {
      MC_CLASSfA.MC_METHODnE().MC_METHODrE();
      MC_CLASSfA.MC_METHODnE().MC_METHODvE(this.mcBA2);
      initialize3();
    }
  }

  @Override
  public void render(int intValue, int intValue2) {
    if (!super.dirty) {
      super.render(intValue, intValue2);
    } else {
      this.mcAA.MC_METHODsE(MC_CLASSfA.MC_METHODnE());
      this.mcAA2.MC_METHODsE(MC_CLASSfA.MC_METHOD6A());
      MC_CLASSfA.MC_METHOD6A()
          .MC_METHODsE(MC_CLASSAA.MC_METHOD4E(intValue, -intValue2, 1000.0F, 3000.0F));
      MC_CLASSfA.MC_METHODnE().MC_METHODrE();
      MC_CLASSfA.MC_METHODnE().MC_METHODvE(this.mcBA2);
      MC_CLASSfA.MC_METHOD5E(0, 0, intValue, intValue2);
      initialize3();
    }
  }

  @Override
  public void draw() {
    if (!super.dirty) {
      super.draw();
    } else {
      MC_CLASSfA.MC_METHOD6A().MC_METHODsE(this.mcAA2);
      MC_CLASSfA.MC_METHODnE().MC_METHODsE(this.mcAA);
      initialize3();
    }
  }
}
