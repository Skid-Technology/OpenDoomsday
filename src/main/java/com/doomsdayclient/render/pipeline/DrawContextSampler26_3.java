package com.doomsdayclient.render.pipeline;

import com.doomsdayclient.render.texture.DynamicTexture;
import com.doomsdayclient.text.StringTable;
import net.minecraft.obf.MC_CLASSKF;
import net.minecraft.obf.MC_CLASSRF;
import net.minecraft.obf.MC_CLASSaC;
import net.minecraft.obf.MC_CLASSeF;
import org.joml.Matrix4f;

public class DrawContextSampler26_3 extends DrawContext26_3 {
  private static final int INDEX = 33984;
  private final DynamicTexture dynamicTexture = DynamicTexture.getDynamicTexture();

  @Override
  public void dispatch() {}

  @Override
  public void execute2() {}

  @Override
  public void execute() {}

  @Override
  public void execute4() {}

  @Override
  public void execute3() {}

  @Override
  public void tick() {}

  @Override
  public void onUpdate() {}

  @Override
  public void applyInt(int intValue, int intValue2, int intValue3, int intValue4) {}

  @Override
  public void setInt(int intValue) {}

  @Override
  public void applyInt(int intValue, boolean flag) {}

  @Override
  public void applyBoolean(boolean flag, boolean flag2, boolean flag3, boolean flag4) {}

  @Override
  public int createInt() {
    return 33984;
  }

  @Override
  public void onInt(int intValue) {}

  @Override
  public void applyInt(int intValue) {
    this.dynamicTexture.setLength(intValue);
  }

  @Override
  public Matrix4f createMatrix4f(
      float floatValue, float floatValue2, float floatValue3, float floatValue4, boolean flag) {
    boolean zZeroToOne = MC_CLASSKF.MC_METHODkI().MC_METHODxT().MC_METHODEU();
    return new Matrix4f()
        .setOrtho(
            0.0F,
            floatValue,
            flag ? floatValue2 : 0.0F,
            flag ? 0.0F : floatValue2,
            floatValue4,
            floatValue3,
            zZeroToOne);
  }

  @Override
  public void onObject(Object renderPass) {
    int length = this.dynamicTexture.getLength();
    MC_CLASSaC gpuTextureView;
    if ((gpuTextureView = (MC_CLASSaC) this.dynamicTexture.getObject(length)) == null) {
      gpuTextureView = (MC_CLASSaC) this.dynamicTexture.getObject();
    }

    MC_CLASSeF gpuSampler = (MC_CLASSeF) this.dynamicTexture.findObject(length);
    ((MC_CLASSRF) renderPass)
        .MC_METHODVJ(StringTable.STR_SAMPLER0.readString(), gpuTextureView, gpuSampler);
  }
}
