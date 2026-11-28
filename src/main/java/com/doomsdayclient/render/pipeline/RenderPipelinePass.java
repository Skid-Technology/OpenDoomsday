package com.doomsdayclient.render.pipeline;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.module.helper.ClientSessionStateAdapter;
import com.doomsdayclient.module.helper.ModuleSessionAdapter;
import com.doomsdayclient.render.GlStateGuard1_15;
import com.doomsdayclient.render.TesselatorHelper;
import com.doomsdayclient.render.mesh.VertexAttributeMode;
import com.doomsdayclient.render.shader.PositionColorPipeline;
import com.doomsdayclient.render.shader.PositionColorQuadFormat;
import com.doomsdayclient.render.shader.PositionTexColorVertexFormat;
import com.doomsdayclient.util.io.PacketReadBuffer;
import net.minecraft.obf.MC_CLASSAA;

public abstract class RenderPipelinePass extends PipelineStageBase {
  public PacketReadBuffer packetReadBuffer;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();
  public ClientSessionStateAdapter clientSessionStateAdapter;
  public VertexAttributeMode[] vertexAttributeModes;

  public RenderPipelinePass(
      TesselatorHelper tesselatorHelper2, GlStateGuard1_15 glStateGuard1_152) {
    super(tesselatorHelper2, glStateGuard1_152);
  }

  @Override
  public void setModuleSessionAdapt(ModuleSessionAdapter clientSessionStateAdapter2) {
    this.clientSessionStateAdapter = (ClientSessionStateAdapter) clientSessionStateAdapter2;
  }

  @Override
  public void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      float floatValue9,
      float floatValue10,
      int intValue) {}

  @Override
  public final void setVertexAttributeModArray(VertexAttributeMode... vertexAttributeModes2) {
    if (vertexAttributeModes2 == VertexAttributeMode.VALUES2) {
      vertexAttributeModes2 = VertexAttributeMode.VALUES4;
    } else if (vertexAttributeModes2 == VertexAttributeMode.VALUES5) {
      vertexAttributeModes2 = VertexAttributeMode.VALUES6;
    } else if (vertexAttributeModes2 == VertexAttributeMode.VALUES3) {
      vertexAttributeModes2 = VertexAttributeMode.VALUES;
    }

    if (vertexAttributeModes2 == VertexAttributeMode.VALUES4) {
      DrawContextHelper.setObject4(PositionColorQuadFormat.buildObject());
    } else if (vertexAttributeModes2 == VertexAttributeMode.VALUES6) {
      DrawContextHelper.setObject4(PositionTexColorVertexFormat.buildObject());
    } else if (vertexAttributeModes2 == VertexAttributeMode.VALUES) {
      DrawContextHelper.setObject4(PositionColorPipeline.buildObject());
    }

    this.vertexAttributeModes = vertexAttributeModes2;
  }

  @Override
  public void setInt(int intValue) {
    super.setInt(intValue);
    DrawContextHelper.updateInt(0, intValue);
    if (!ClientState.dirty) {
      DrawContextHelper.updateString("Sampler0", intValue);
    }
  }

  @Override
  public final VertexAttributeMode[] getVertexAttributeModArray() {
    return this.vertexAttributeModes;
  }

  @Override
  public void setFloat(float floatValue) {}

  @Override
  public float getFloat() {
    return 1.0F;
  }

  @Override
  public final void draw() {
    super.visible = false;
    super.tesselatorHelper.reset6();
    super.tesselatorHelper.execute15();
    this.execute16();
    this.execute9();
    this.execute13();
    this.execute17();
    super.tesselatorHelper.reset16();
    DrawContextHelper.initialize9();
  }

  @Override
  public final void render() {
    super.visible = true;
    super.tesselatorHelper.reset6();
    super.tesselatorHelper.execute15();
    this.execute16();
    this.execute10();
    this.execute13();
    this.execute17();
    this.execute11();
    DrawContextHelper.initialize9();
  }

  @Override
  public final void applyInt(int intValue, int intValue2) {
    super.tesselatorHelper.render(intValue, intValue2);
  }

  @Override
  public final void onUpdate() {
    super.tesselatorHelper.draw();
  }

  @Override
  public final void dispatch() {
    this.update();
  }

  public abstract Object getObject();

  public abstract Object readObject();

  public abstract void update();

  public abstract void refresh();

  public final void writeBoolean(boolean flag) {
    if (super.visible) {
      super.tesselatorHelper.applyRenderState();
      if (flag) {
        super.tesselatorHelper.draw((float) (-x), (float) (-y), (float) (-z));
        return;
      }

      super.tesselatorHelper.draw(0.0F, (float) (-y), 0.0F);
    }
  }

  public final void execute25() {
    if (super.visible) {
      super.tesselatorHelper.render2();
    }
  }

  @Override
  public final void setBoolean(boolean booleanValue) {
    this.writeBoolean(booleanValue);
    this.refresh();
    this.execute25();
  }

  @Override
  public void applyBoolean(boolean flag) {}

  @Override
  public void onBoolean(boolean flag) {
    this.setBoolean(flag);
  }

  @Override
  public final void execute2() {
    this.refresh();
  }
}
