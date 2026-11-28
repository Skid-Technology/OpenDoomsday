package com.doomsdayclient.render.pipeline;

import com.doomsdayclient.render.texture.DynamicTexture;
import com.doomsdayclient.text.StringTable;
import net.minecraft.obf.MC_CLASS2C;
import net.minecraft.obf.MC_CLASS9C;
import net.minecraft.obf.MC_CLASSID;
import net.minecraft.obf.MC_CLASSZC;
import org.joml.Matrix4f;

public class DrawContextSampler26_2 extends DrawContext26_2 {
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
    boolean zZeroToOne = MC_CLASS2C.MC_METHODjB().MC_METHODeF().MC_METHODxF();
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
    MC_CLASSZC gpuTextureView;
    if ((gpuTextureView = (MC_CLASSZC) this.dynamicTexture.getObject(length)) == null) {
      gpuTextureView = (MC_CLASSZC) this.dynamicTexture.getObject();
    }

    MC_CLASSID gpuSampler = (MC_CLASSID) this.dynamicTexture.findObject(length);
    ((MC_CLASS9C) renderPass)
        .MC_METHODLC(StringTable.STR_SAMPLER0.readString(), gpuTextureView, gpuSampler);
  }
}
