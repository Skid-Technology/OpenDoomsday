package com.doomsdayclient.gui.render;

import com.doomsdayclient.render.pipeline.DrawContextHelper;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSBA;
import net.minecraft.obf.MC_CLASSQA;
import net.minecraft.obf.MC_CLASSfA;
import net.minecraft.obf.MC_CLASSyA;

public class UiItemRenderer1_17 extends UiItemRendererAdapter1_19_4 {
  public MC_CLASSQA mcQA = MC_CLASSQA.MC_METHODDA();
  public MC_CLASSAA[] mcAAs = new MC_CLASSAA[8];
  public int color;
  public MC_CLASSBA mcBA;
  public MC_CLASSBA mcBA2;

  public UiItemRenderer1_17(Object value) {
    super(value);

    for (int mcAAIndex = 0; mcAAIndex < this.mcAAs.length; mcAAIndex++) {
      this.mcAAs[mcAAIndex] = new MC_CLASSAA();
    }

    this.mcBA = new MC_CLASSBA(0.0F, 0.0F, -2000.0F);
    this.mcBA2 = new MC_CLASSBA();
  }

  @Override
  public void update() {
    MC_CLASSfA.MC_METHOD7A().MC_METHODxA();
  }

  @Override
  public void onUpdate() {
    MC_CLASSfA.MC_METHOD7A().MC_METHODwA();
  }

  @Override
  public void applyFloat(float floatValue, float floatValue2, float floatValue3) {
    MC_CLASSfA.MC_METHOD7A().MC_METHODtA(floatValue, floatValue2, floatValue3);
  }

  @Override
  public void applyDouble(double x, double y2, double z) {
    MC_CLASSfA.MC_METHOD7A().MC_METHODuA(x, y2, z);
  }

  @Override
  public void setObject(Object object) {
    this.mcQA.MC_METHODMC().MC_METHODNC((MC_CLASSyA) object, 0, 0);
  }

  @Override
  public void clearState() {
    MC_CLASSfA.MC_METHODnE().MC_METHODsE(this.mcAAs[--this.color]);
    MC_CLASSfA.MC_METHOD7A().MC_METHODwA();
  }

  @Override
  public void refresh() {
    this.mcAAs[this.color++].MC_METHODsE(MC_CLASSfA.MC_METHODnE());
    MC_CLASSfA.MC_METHOD7A().MC_METHODxA();
  }

  @Override
  public void execute2() {
    MC_CLASSfA.MC_METHODnE().MC_METHODrE();
    MC_CLASSfA.MC_METHODnE().MC_METHODvE(this.mcBA);
    MC_CLASSfA.MC_METHOD7A().MC_METHODVA().MC_METHODWA().MC_METHODsE(MC_CLASSfA.MC_METHODnE());
    float width = this.mcQA.MC_METHODeA().MC_METHODfA();
    float floatValue = -this.mcQA.MC_METHODeA().MC_METHODgA();
    float floatValue2 = 3000.0F;
    float floatValue3 = 1000.0F;
    float floatValue4 = 0.0F;
    float floatValue5 = 0.0F;
    DrawContextHelper.writeFloat(
        floatValue5, width, floatValue, floatValue4, floatValue3, floatValue2);
  }

  @Override
  public void applyFloat(float floatValue, float floatValue2) {
    MC_CLASSfA.MC_METHODnE().MC_METHODwE(floatValue, floatValue2, 0.0F);
    MC_CLASSfA.MC_METHOD7A().MC_METHODVA().MC_METHODWA().MC_METHODwE(floatValue, floatValue2, 0.0F);
  }

  @Override
  public void updateFloat(float floatValue, float floatValue2, float floatValue3) {
    MC_CLASSAA scaleMatrix = MC_CLASSAA.MC_METHODtE(floatValue, floatValue2, floatValue3);
    MC_CLASSfA.MC_METHODnE().MC_METHODuE(scaleMatrix);
    MC_CLASSfA.MC_METHOD7A().MC_METHODVA().MC_METHODWA().MC_METHODuE(scaleMatrix);
  }
}
