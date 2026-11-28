package com.doomsdayclient.render.mesh;

import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.render.TesselatorHelper;
import com.doomsdayclient.setting.ColorSetting;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL14;

public class VertexRenderOverlay extends RenderHelper implements RenderPassOverlay {
  private boolean visible;
  public VertexBufferRenderer vertexBufferRenderer;
  public VertexBufferRenderer vertexBufferRenderer2;
  private VertexAttributeMode[] vertexAttributeModes;

  public VertexRenderOverlay(TesselatorHelper tesselatorHelper2) {
    super(tesselatorHelper2, null);
  }

  @Override
  public void execute() {
    this.vertexBufferRenderer.reset3();
    this.vertexBufferRenderer2.reset3();
  }

  @Override
  public boolean isActive() {
    return !(!this.vertexBufferRenderer.isVisible() && !this.vertexBufferRenderer2.isVisible());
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
  public VertexAttributeMode[] getVertexAttributeModArray() {
    return this.vertexBufferRenderer2.getVertexAttributeModes();
  }

  @Override
  public void setFloat(float floatValue) {}

  @Override
  public float getFloat() {
    return 1.0F;
  }

  @Override
  public final void setVertexAttributeModArray(VertexAttributeMode... vertexAttributeModes2) {
    if (vertexAttributeModes2 == VertexAttributeMode.VALUES2) {
      vertexAttributeModes2 = VertexAttributeMode.VALUES4;
    } else if (vertexAttributeModes2 == VertexAttributeMode.VALUES5) {
      vertexAttributeModes2 = VertexAttributeMode.VALUES6;
    } else if (vertexAttributeModes2 == VertexAttributeMode.VALUES3) {
      vertexAttributeModes2 = VertexAttributeMode.VALUES;
    }

    if (this.vertexAttributeModes != vertexAttributeModes2) {
      if (vertexAttributeModes2 == VertexAttributeMode.VALUES4) {
        this.vertexBufferRenderer2.update();
      } else if (vertexAttributeModes2 == VertexAttributeMode.VALUES6) {
        this.vertexBufferRenderer2.tick();
      } else if (vertexAttributeModes2 == VertexAttributeMode.VALUES) {
        this.vertexBufferRenderer2.execute();
      }

      this.vertexBufferRenderer2.setVertexAttributeModArray(vertexAttributeModes2);
      this.vertexBufferRenderer.setVertexAttributeModArray(vertexAttributeModes2);
      this.vertexAttributeModes = vertexAttributeModes2;
    }
  }

  @Override
  public void render() {
    this.visible = true;
    super.tesselatorHelper.reset6();
    super.tesselatorHelper.execute15();
    this.execute16();
    this.execute10();
    this.execute13();
    this.execute17();
    this.execute11();
    GL11.glEnable(2848);
    GL11.glLineWidth(1.0F);
    GL14.glBlendFuncSeparate(770, 771, 1, 771);
  }

  @Override
  public void draw() {
    this.visible = false;
    super.tesselatorHelper.reset6();
    super.tesselatorHelper.execute15();
    this.execute16();
    this.execute9();
    this.execute13();
    this.execute17();
    super.tesselatorHelper.reset16();
    GL14.glBlendFuncSeparate(770, 771, 1, 771);
  }

  @Override
  public void dispatch() {
    this.vertexBufferRenderer.reset5();
    this.vertexBufferRenderer2.reset5();
  }

  @Override
  public void c_() {
    this.vertexBufferRenderer.refresh();
    this.vertexBufferRenderer2.refresh();
  }

  @Override
  public void setBoolean(boolean booleanValue) {
    this.writeBoolean(booleanValue);
    this.vertexBufferRenderer.onUpdate();
    this.vertexBufferRenderer2.onUpdate();
    this.execute25();
  }

  @Override
  public void applyBoolean(boolean flag) {
    this.writeBoolean(flag);
    this.vertexBufferRenderer.onUpdate();
    this.execute25();
  }

  @Override
  public void onBoolean(boolean flag) {
    this.writeBoolean(flag);
    this.vertexBufferRenderer2.onUpdate();
    this.execute25();
  }

  @Override
  public void execute2() {
    this.vertexBufferRenderer.onUpdate();
    this.vertexBufferRenderer2.onUpdate();
  }

  public final void writeBoolean(boolean flag) {
    if (this.visible) {
      super.tesselatorHelper.applyRenderState();
      if (flag) {
        super.tesselatorHelper.draw((float) (-x), (float) (-y), (float) (-z));
        return;
      }

      super.tesselatorHelper.draw(0.0F, (float) (-y), 0.0F);
    }
  }

  public final void execute25() {
    if (this.visible) {
      super.tesselatorHelper.render2();
    }
  }

  @Override
  public void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      PackedColorUtil packedColorUtil,
      PackedColorUtil packedColorUtil2) {
    this.vertexBufferRenderer.applyInt(
        this.vertexBufferRenderer
            .append(floatValue, floatValue2, floatValue3)
            .appendPackedColorUtil(packedColorUtil)
            .getInt(),
        this.vertexBufferRenderer
            .append(floatValue4, floatValue5, floatValue6)
            .appendPackedColorUtil(packedColorUtil2)
            .getInt());
  }

  @Override
  public void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      PackedColorUtil packedColorUtil) {
    this.vertexBufferRenderer.applyInt(
        this.vertexBufferRenderer
            .append(floatValue, floatValue2, floatValue3)
            .appendPackedColorUtil(packedColorUtil)
            .getInt(),
        this.vertexBufferRenderer
            .append(floatValue4, floatValue5, floatValue6)
            .appendPackedColorUtil(packedColorUtil)
            .getInt());
  }

  @Override
  public void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      ColorSetting colorSetting,
      ColorSetting colorSetting2) {
    this.vertexBufferRenderer.applyInt(
        this.vertexBufferRenderer
            .append(floatValue, floatValue2, floatValue3)
            .getVertexBufferRender(colorSetting)
            .getInt(),
        this.vertexBufferRenderer
            .append(floatValue4, floatValue5, floatValue6)
            .getVertexBufferRender(colorSetting2)
            .getInt());
  }

  @Override
  public void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      ColorSetting colorSetting) {
    this.vertexBufferRenderer.applyInt(
        this.vertexBufferRenderer
            .append(floatValue, floatValue2, floatValue3)
            .getVertexBufferRender(colorSetting)
            .getInt(),
        this.vertexBufferRenderer
            .append(floatValue4, floatValue5, floatValue6)
            .getVertexBufferRender(colorSetting)
            .getInt());
  }

  @Override
  public void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      int intValue) {
    this.vertexBufferRenderer.applyInt(
        this.vertexBufferRenderer
            .append(floatValue, floatValue2, floatValue3)
            .getVertexBufferRender(intValue)
            .getInt(),
        this.vertexBufferRenderer
            .append(floatValue4, floatValue5, floatValue6)
            .getVertexBufferRender(intValue)
            .getInt());
  }

  @Override
  public void writeFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      int intValue) {
    this.vertexBufferRenderer2.applyInt(
        this.vertexBufferRenderer2
            .append(floatValue, floatValue2, floatValue3)
            .getVertexBufferRender(intValue)
            .getInt(),
        this.vertexBufferRenderer2
            .append(floatValue, floatValue5, floatValue3)
            .getVertexBufferRender(intValue)
            .getInt(),
        this.vertexBufferRenderer2
            .append(floatValue4, floatValue5, floatValue6)
            .getVertexBufferRender(intValue)
            .getInt(),
        this.vertexBufferRenderer2
            .append(floatValue4, floatValue2, floatValue6)
            .getVertexBufferRender(intValue)
            .getInt());
  }

  @Override
  public void processFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      int intValue) {
    this.vertexBufferRenderer2.applyInt(
        this.vertexBufferRenderer2
            .append(floatValue, floatValue5, floatValue3)
            .getVertexBufferRender(intValue)
            .getInt(),
        this.vertexBufferRenderer2
            .append(floatValue, floatValue2, floatValue3)
            .getVertexBufferRender(intValue)
            .getInt(),
        this.vertexBufferRenderer2
            .append(floatValue4, floatValue2, floatValue6)
            .getVertexBufferRender(intValue)
            .getInt(),
        this.vertexBufferRenderer2
            .append(floatValue4, floatValue5, floatValue6)
            .getVertexBufferRender(intValue)
            .getInt());
  }

  @Override
  public void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      int intValue) {
    this.vertexBufferRenderer2.applyInt(
        this.vertexBufferRenderer2
            .append(floatValue, floatValue2, floatValue3)
            .getVertexBufferRender(intValue)
            .getInt(),
        this.vertexBufferRenderer2
            .append(floatValue, floatValue2, floatValue5)
            .getVertexBufferRender(intValue)
            .getInt(),
        this.vertexBufferRenderer2
            .append(floatValue4, floatValue2, floatValue5)
            .getVertexBufferRender(intValue)
            .getInt(),
        this.vertexBufferRenderer2
            .append(floatValue4, floatValue2, floatValue3)
            .getVertexBufferRender(intValue)
            .getInt());
  }

  @Override
  public void updateFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      int intValue) {
    this.vertexBufferRenderer2.applyInt(
        this.vertexBufferRenderer2
            .append(floatValue, floatValue2, floatValue5)
            .getVertexBufferRender(intValue)
            .getInt(),
        this.vertexBufferRenderer2
            .append(floatValue, floatValue2, floatValue3)
            .getVertexBufferRender(intValue)
            .getInt(),
        this.vertexBufferRenderer2
            .append(floatValue4, floatValue2, floatValue3)
            .getVertexBufferRender(intValue)
            .getInt(),
        this.vertexBufferRenderer2
            .append(floatValue4, floatValue2, floatValue5)
            .getVertexBufferRender(intValue)
            .getInt());
  }

  @Override
  public void writeFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      ColorSetting colorSetting) {
    int intValue =
        this.vertexBufferRenderer2
            .append(floatValue, floatValue2, floatValue3)
            .getVertexBufferRender(colorSetting)
            .getInt();
    int intValue2 =
        this.vertexBufferRenderer2
            .append(floatValue, floatValue2, floatValue6)
            .getVertexBufferRender(colorSetting)
            .getInt();
    int intValue3 =
        this.vertexBufferRenderer2
            .append(floatValue4, floatValue2, floatValue3)
            .getVertexBufferRender(colorSetting)
            .getInt();
    int intValue4 =
        this.vertexBufferRenderer2
            .append(floatValue4, floatValue2, floatValue6)
            .getVertexBufferRender(colorSetting)
            .getInt();
    int intValue5 =
        this.vertexBufferRenderer2
            .append(floatValue, floatValue5, floatValue3)
            .getVertexBufferRender(colorSetting)
            .getInt();
    int intValue6 =
        this.vertexBufferRenderer2
            .append(floatValue, floatValue5, floatValue6)
            .getVertexBufferRender(colorSetting)
            .getInt();
    int intValue7 =
        this.vertexBufferRenderer2
            .append(floatValue4, floatValue5, floatValue3)
            .getVertexBufferRender(colorSetting)
            .getInt();
    int intValue8 =
        this.vertexBufferRenderer2
            .append(floatValue4, floatValue5, floatValue6)
            .getVertexBufferRender(colorSetting)
            .getInt();
    this.vertexBufferRenderer2.applyInt(intValue, intValue2, intValue6, intValue5);
    this.vertexBufferRenderer2.applyInt(intValue3, intValue7, intValue8, intValue4);
    this.vertexBufferRenderer2.applyInt(intValue, intValue5, intValue7, intValue3);
    this.vertexBufferRenderer2.applyInt(intValue2, intValue4, intValue8, intValue6);
    this.vertexBufferRenderer2.applyInt(intValue, intValue3, intValue4, intValue2);
    this.vertexBufferRenderer2.applyInt(intValue5, intValue6, intValue8, intValue7);
    this.vertexBufferRenderer2.reset4();
  }

  @Override
  public void updateFloat(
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
      int intValue) {
    int intValue2 =
        this.vertexBufferRenderer2
            .append(floatValue, floatValue2, floatValue3)
            .append(floatValue7, floatValue8)
            .getVertexBufferRender(intValue)
            .getInt();
    int intValue3 =
        this.vertexBufferRenderer2
            .append(floatValue, floatValue2, floatValue6)
            .append(floatValue7, floatValue10)
            .getVertexBufferRender(intValue)
            .getInt();
    int intValue4 =
        this.vertexBufferRenderer2
            .append(floatValue4, floatValue2, floatValue3)
            .append(floatValue7, floatValue8)
            .getVertexBufferRender(intValue)
            .getInt();
    int intValue5 =
        this.vertexBufferRenderer2
            .append(floatValue4, floatValue2, floatValue6)
            .append(floatValue7, floatValue10)
            .getVertexBufferRender(intValue)
            .getInt();
    int intValue6 =
        this.vertexBufferRenderer2
            .append(floatValue, floatValue5, floatValue3)
            .append(floatValue9, floatValue8)
            .getVertexBufferRender(intValue)
            .getInt();
    int intValue7 =
        this.vertexBufferRenderer2
            .append(floatValue, floatValue5, floatValue6)
            .append(floatValue9, floatValue10)
            .getVertexBufferRender(intValue)
            .getInt();
    int intValue8 =
        this.vertexBufferRenderer2
            .append(floatValue4, floatValue5, floatValue3)
            .append(floatValue9, floatValue8)
            .getVertexBufferRender(intValue)
            .getInt();
    int intValue9 =
        this.vertexBufferRenderer2
            .append(floatValue4, floatValue5, floatValue6)
            .append(floatValue9, floatValue10)
            .getVertexBufferRender(intValue)
            .getInt();
    this.vertexBufferRenderer2.applyInt(intValue2, intValue3, intValue7, intValue6);
    this.vertexBufferRenderer2.applyInt(intValue4, intValue8, intValue9, intValue5);
    this.vertexBufferRenderer2.applyInt(intValue2, intValue6, intValue8, intValue4);
    this.vertexBufferRenderer2.applyInt(intValue3, intValue5, intValue9, intValue7);
    this.vertexBufferRenderer2.applyInt(intValue2, intValue4, intValue5, intValue3);
    this.vertexBufferRenderer2.applyInt(intValue6, intValue7, intValue9, intValue8);
    this.vertexBufferRenderer2.reset4();
  }

  @Override
  public void dispatch(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      int intValue) {
    int intValue2 =
        this.vertexBufferRenderer2
            .append(floatValue, floatValue2, floatValue3)
            .getVertexBufferRender(intValue)
            .getInt();
    int intValue3 =
        this.vertexBufferRenderer2
            .append(floatValue, floatValue2, floatValue6)
            .getVertexBufferRender(intValue)
            .getInt();
    int intValue4 =
        this.vertexBufferRenderer2
            .append(floatValue4, floatValue2, floatValue3)
            .getVertexBufferRender(intValue)
            .getInt();
    int intValue5 =
        this.vertexBufferRenderer2
            .append(floatValue4, floatValue2, floatValue6)
            .getVertexBufferRender(intValue)
            .getInt();
    int intValue6 =
        this.vertexBufferRenderer2
            .append(floatValue, floatValue5, floatValue3)
            .getVertexBufferRender(intValue)
            .getInt();
    int intValue7 =
        this.vertexBufferRenderer2
            .append(floatValue, floatValue5, floatValue6)
            .getVertexBufferRender(intValue)
            .getInt();
    int intValue8 =
        this.vertexBufferRenderer2
            .append(floatValue4, floatValue5, floatValue3)
            .getVertexBufferRender(intValue)
            .getInt();
    int intValue9 =
        this.vertexBufferRenderer2
            .append(floatValue4, floatValue5, floatValue6)
            .getVertexBufferRender(intValue)
            .getInt();
    this.vertexBufferRenderer2.applyInt(intValue2, intValue3, intValue7, intValue6);
    this.vertexBufferRenderer2.applyInt(intValue4, intValue8, intValue9, intValue5);
    this.vertexBufferRenderer2.applyInt(intValue2, intValue6, intValue8, intValue4);
    this.vertexBufferRenderer2.applyInt(intValue3, intValue5, intValue9, intValue7);
    this.vertexBufferRenderer2.applyInt(intValue2, intValue4, intValue5, intValue3);
    this.vertexBufferRenderer2.applyInt(intValue6, intValue7, intValue9, intValue8);
    this.vertexBufferRenderer2.reset4();
  }

  @Override
  public void writeFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      PackedColorUtil packedColorUtil) {
    int intValue =
        this.vertexBufferRenderer2
            .append(floatValue, floatValue2, floatValue3)
            .appendPackedColorUtil(packedColorUtil)
            .getInt();
    int intValue2 =
        this.vertexBufferRenderer2
            .append(floatValue, floatValue2, floatValue6)
            .appendPackedColorUtil(packedColorUtil)
            .getInt();
    int intValue3 =
        this.vertexBufferRenderer2
            .append(floatValue4, floatValue2, floatValue3)
            .appendPackedColorUtil(packedColorUtil)
            .getInt();
    int intValue4 =
        this.vertexBufferRenderer2
            .append(floatValue4, floatValue2, floatValue6)
            .appendPackedColorUtil(packedColorUtil)
            .getInt();
    int intValue5 =
        this.vertexBufferRenderer2
            .append(floatValue, floatValue5, floatValue3)
            .appendPackedColorUtil(packedColorUtil)
            .getInt();
    int intValue6 =
        this.vertexBufferRenderer2
            .append(floatValue, floatValue5, floatValue6)
            .appendPackedColorUtil(packedColorUtil)
            .getInt();
    int intValue7 =
        this.vertexBufferRenderer2
            .append(floatValue4, floatValue5, floatValue3)
            .appendPackedColorUtil(packedColorUtil)
            .getInt();
    int intValue8 =
        this.vertexBufferRenderer2
            .append(floatValue4, floatValue5, floatValue6)
            .appendPackedColorUtil(packedColorUtil)
            .getInt();
    this.vertexBufferRenderer2.applyInt(intValue, intValue2, intValue6, intValue5);
    this.vertexBufferRenderer2.applyInt(intValue3, intValue7, intValue8, intValue4);
    this.vertexBufferRenderer2.applyInt(intValue, intValue5, intValue7, intValue3);
    this.vertexBufferRenderer2.applyInt(intValue2, intValue4, intValue8, intValue6);
    this.vertexBufferRenderer2.applyInt(intValue, intValue3, intValue4, intValue2);
    this.vertexBufferRenderer2.applyInt(intValue5, intValue6, intValue8, intValue7);
    this.vertexBufferRenderer2.reset4();
  }

  @Override
  public void setInt(int intValue) {
    super.setInt(intValue);
    this.vertexBufferRenderer2.setInt(intValue);
  }

  @Override
  public final void update() {
    this.vertexBufferRenderer.clearState();
    this.vertexBufferRenderer2.clearState();
  }

  @Override
  public final MeshOverlayCallbacks getMeshOverlayCallbac() {
    MeshRenderTarget meshRenderTarget = this.vertexBufferRenderer.getMeshRenderTarget();
    MeshRenderTarget meshRenderTarget2 = this.vertexBufferRenderer2.getMeshRenderTarget();
    return meshRenderTarget == null && meshRenderTarget2 == null
        ? null
        : new MeshOverlayCallbacks(meshRenderTarget, meshRenderTarget2);
  }

  @Override
  public final ImmediateOverlayDispatcher createImmediateOverlayDi(
      double doubleValue, double doubleValue2) {
    VertexDrawCallback vertexDrawCallback =
        this.vertexBufferRenderer.createVertexDrawCallback(doubleValue, doubleValue2);
    VertexDrawCallback vertexDrawCallback2 =
        this.vertexBufferRenderer2.createVertexDrawCallback(doubleValue, doubleValue2);
    return vertexDrawCallback == null && vertexDrawCallback2 == null
        ? null
        : new ImmediateOverlayDispatcher(vertexDrawCallback, vertexDrawCallback2);
  }

  @Override
  public void tick() {
    this.vertexBufferRenderer.reset2();
    this.vertexBufferRenderer2.reset2();
  }

  @Override
  public void updateFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      int intValue) {
    int intValue2 =
        this.vertexBufferRenderer
            .append(floatValue, floatValue2, floatValue3)
            .getVertexBufferRender(intValue)
            .getInt();
    int intValue3 =
        this.vertexBufferRenderer
            .append(floatValue, floatValue2, floatValue6)
            .getVertexBufferRender(intValue)
            .getInt();
    int intValue4 =
        this.vertexBufferRenderer
            .append(floatValue4, floatValue2, floatValue3)
            .getVertexBufferRender(intValue)
            .getInt();
    int intValue5 =
        this.vertexBufferRenderer
            .append(floatValue4, floatValue2, floatValue6)
            .getVertexBufferRender(intValue)
            .getInt();
    int intValue6 =
        this.vertexBufferRenderer
            .append(floatValue, floatValue5, floatValue3)
            .getVertexBufferRender(intValue)
            .getInt();
    int intValue7 =
        this.vertexBufferRenderer
            .append(floatValue, floatValue5, floatValue6)
            .getVertexBufferRender(intValue)
            .getInt();
    int intValue8 =
        this.vertexBufferRenderer
            .append(floatValue4, floatValue5, floatValue3)
            .getVertexBufferRender(intValue)
            .getInt();
    int intValue9 =
        this.vertexBufferRenderer
            .append(floatValue4, floatValue5, floatValue6)
            .getVertexBufferRender(intValue)
            .getInt();
    this.vertexBufferRenderer.applyInt(intValue2, intValue6);
    this.vertexBufferRenderer.applyInt(intValue3, intValue7);
    this.vertexBufferRenderer.applyInt(intValue4, intValue8);
    this.vertexBufferRenderer.applyInt(intValue5, intValue9);
    this.vertexBufferRenderer.applyInt(intValue2, intValue3);
    this.vertexBufferRenderer.applyInt(intValue4, intValue5);
    this.vertexBufferRenderer.applyInt(intValue2, intValue4);
    this.vertexBufferRenderer.applyInt(intValue3, intValue5);
    this.vertexBufferRenderer.applyInt(intValue6, intValue7);
    this.vertexBufferRenderer.applyInt(intValue8, intValue9);
    this.vertexBufferRenderer.applyInt(intValue6, intValue8);
    this.vertexBufferRenderer.applyInt(intValue7, intValue9);
  }

  @Override
  public void updateFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      ColorSetting colorSetting) {
    int intValue =
        this.vertexBufferRenderer
            .append(floatValue, floatValue2, floatValue3)
            .getVertexBufferRender(colorSetting)
            .getInt();
    int intValue2 =
        this.vertexBufferRenderer
            .append(floatValue, floatValue2, floatValue6)
            .getVertexBufferRender(colorSetting)
            .getInt();
    int intValue3 =
        this.vertexBufferRenderer
            .append(floatValue4, floatValue2, floatValue3)
            .getVertexBufferRender(colorSetting)
            .getInt();
    int intValue4 =
        this.vertexBufferRenderer
            .append(floatValue4, floatValue2, floatValue6)
            .getVertexBufferRender(colorSetting)
            .getInt();
    int intValue5 =
        this.vertexBufferRenderer
            .append(floatValue, floatValue5, floatValue3)
            .getVertexBufferRender(colorSetting)
            .getInt();
    int intValue6 =
        this.vertexBufferRenderer
            .append(floatValue, floatValue5, floatValue6)
            .getVertexBufferRender(colorSetting)
            .getInt();
    int intValue7 =
        this.vertexBufferRenderer
            .append(floatValue4, floatValue5, floatValue3)
            .getVertexBufferRender(colorSetting)
            .getInt();
    int intValue8 =
        this.vertexBufferRenderer
            .append(floatValue4, floatValue5, floatValue6)
            .getVertexBufferRender(colorSetting)
            .getInt();
    this.vertexBufferRenderer.applyInt(intValue, intValue5);
    this.vertexBufferRenderer.applyInt(intValue2, intValue6);
    this.vertexBufferRenderer.applyInt(intValue3, intValue7);
    this.vertexBufferRenderer.applyInt(intValue4, intValue8);
    this.vertexBufferRenderer.applyInt(intValue, intValue2);
    this.vertexBufferRenderer.applyInt(intValue3, intValue4);
    this.vertexBufferRenderer.applyInt(intValue, intValue3);
    this.vertexBufferRenderer.applyInt(intValue2, intValue4);
    this.vertexBufferRenderer.applyInt(intValue5, intValue6);
    this.vertexBufferRenderer.applyInt(intValue7, intValue8);
    this.vertexBufferRenderer.applyInt(intValue5, intValue7);
    this.vertexBufferRenderer.applyInt(intValue6, intValue8);
  }

  @Override
  public void updateFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      PackedColorUtil packedColorUtil) {
    int intValue =
        this.vertexBufferRenderer
            .append(floatValue, floatValue2, floatValue3)
            .appendPackedColorUtil(packedColorUtil)
            .getInt();
    int intValue2 =
        this.vertexBufferRenderer
            .append(floatValue, floatValue2, floatValue6)
            .appendPackedColorUtil(packedColorUtil)
            .getInt();
    int intValue3 =
        this.vertexBufferRenderer
            .append(floatValue4, floatValue2, floatValue3)
            .appendPackedColorUtil(packedColorUtil)
            .getInt();
    int intValue4 =
        this.vertexBufferRenderer
            .append(floatValue4, floatValue2, floatValue6)
            .appendPackedColorUtil(packedColorUtil)
            .getInt();
    int intValue5 =
        this.vertexBufferRenderer
            .append(floatValue, floatValue5, floatValue3)
            .appendPackedColorUtil(packedColorUtil)
            .getInt();
    int intValue6 =
        this.vertexBufferRenderer
            .append(floatValue, floatValue5, floatValue6)
            .appendPackedColorUtil(packedColorUtil)
            .getInt();
    int intValue7 =
        this.vertexBufferRenderer
            .append(floatValue4, floatValue5, floatValue3)
            .appendPackedColorUtil(packedColorUtil)
            .getInt();
    int intValue8 =
        this.vertexBufferRenderer
            .append(floatValue4, floatValue5, floatValue6)
            .appendPackedColorUtil(packedColorUtil)
            .getInt();
    this.vertexBufferRenderer.applyInt(intValue, intValue5);
    this.vertexBufferRenderer.applyInt(intValue2, intValue6);
    this.vertexBufferRenderer.applyInt(intValue3, intValue7);
    this.vertexBufferRenderer.applyInt(intValue4, intValue8);
    this.vertexBufferRenderer.applyInt(intValue, intValue2);
    this.vertexBufferRenderer.applyInt(intValue3, intValue4);
    this.vertexBufferRenderer.applyInt(intValue, intValue3);
    this.vertexBufferRenderer.applyInt(intValue2, intValue4);
    this.vertexBufferRenderer.applyInt(intValue5, intValue6);
    this.vertexBufferRenderer.applyInt(intValue7, intValue8);
    this.vertexBufferRenderer.applyInt(intValue5, intValue7);
    this.vertexBufferRenderer.applyInt(intValue6, intValue8);
  }

  @Override
  public void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      PackedColorUtil packedColorUtil) {
    this.vertexBufferRenderer2
        .createVertexBufferRender(floatValue, floatValue2, floatValue3, floatValue4)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
  }

  @Override
  public void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.vertexBufferRenderer2
        .createVertexBufferRender(floatValue, floatValue2, floatValue3, floatValue4)
        .getInt();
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
      float floatValue8) {
    int intValue =
        this.vertexBufferRenderer2
            .append(floatValue, floatValue2, 0.0F)
            .append(floatValue5, floatValue6)
            .getInt();
    int intValue2 =
        this.vertexBufferRenderer2
            .append(floatValue, floatValue4, 0.0F)
            .append(floatValue5, floatValue8)
            .getInt();
    int intValue3 =
        this.vertexBufferRenderer2
            .append(floatValue3, floatValue4, 0.0F)
            .append(floatValue7, floatValue8)
            .getInt();
    int intValue4 =
        this.vertexBufferRenderer2
            .append(floatValue3, floatValue2, 0.0F)
            .append(floatValue7, floatValue6)
            .getInt();
    this.vertexBufferRenderer2.applyInt(intValue, intValue2, intValue3, intValue4);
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
      int intValue) {
    int intValue2 =
        this.vertexBufferRenderer2
            .append(floatValue, floatValue4, 0.0F)
            .append(floatValue5, floatValue6)
            .getVertexBufferRender(intValue)
            .getInt();
    int intValue3 =
        this.vertexBufferRenderer2
            .append(floatValue3, floatValue4, 0.0F)
            .append(floatValue7, floatValue6)
            .getVertexBufferRender(intValue)
            .getInt();
    int intValue4 =
        this.vertexBufferRenderer2
            .append(floatValue3, floatValue2, 0.0F)
            .append(floatValue7, floatValue8)
            .getVertexBufferRender(intValue)
            .getInt();
    int intValue5 =
        this.vertexBufferRenderer2
            .append(floatValue, floatValue2, 0.0F)
            .append(floatValue5, floatValue8)
            .getVertexBufferRender(intValue)
            .getInt();
    this.vertexBufferRenderer2.applyInt(intValue2, intValue3, intValue4, intValue5);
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
      PackedColorUtil packedColorUtil) {
    int intValue =
        this.vertexBufferRenderer2
            .append(floatValue, floatValue2, 0.0F)
            .append(floatValue5, floatValue6)
            .appendPackedColorUtil(packedColorUtil)
            .getInt();
    int intValue2 =
        this.vertexBufferRenderer2
            .append(floatValue, floatValue4, 0.0F)
            .append(floatValue5, floatValue8)
            .appendPackedColorUtil(packedColorUtil)
            .getInt();
    int intValue3 =
        this.vertexBufferRenderer2
            .append(floatValue3, floatValue4, 0.0F)
            .append(floatValue7, floatValue8)
            .appendPackedColorUtil(packedColorUtil)
            .getInt();
    int intValue4 =
        this.vertexBufferRenderer2
            .append(floatValue3, floatValue2, 0.0F)
            .append(floatValue7, floatValue6)
            .appendPackedColorUtil(packedColorUtil)
            .getInt();
    this.vertexBufferRenderer2.applyInt(intValue, intValue2, intValue3, intValue4);
  }

  @Override
  public void updateFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      int intValue,
      int intValue2) {
    int intValue3 =
        this.vertexBufferRenderer2
            .append(floatValue, floatValue2, 0.0F)
            .append(floatValue5, floatValue6)
            .getVertexBufferRender(intValue)
            .getInt();
    int intValue4 =
        this.vertexBufferRenderer2
            .append(floatValue, floatValue4, 0.0F)
            .append(floatValue5, floatValue8)
            .getVertexBufferRender(intValue)
            .getInt();
    int intValue5 =
        this.vertexBufferRenderer2
            .append(floatValue3, floatValue4, 0.0F)
            .append(floatValue7, floatValue8)
            .getVertexBufferRender(intValue2)
            .getInt();
    int intValue6 =
        this.vertexBufferRenderer2
            .append(floatValue3, floatValue2, 0.0F)
            .append(floatValue7, floatValue6)
            .getVertexBufferRender(intValue2)
            .getInt();
    this.vertexBufferRenderer2.applyInt(intValue3, intValue4, intValue5, intValue6);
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
      int intValue,
      int intValue2) {
    int intValue3 =
        this.vertexBufferRenderer2
            .append(floatValue, floatValue2, 0.0F)
            .append(floatValue5, floatValue6)
            .getVertexBufferRender(intValue)
            .getInt();
    int intValue4 =
        this.vertexBufferRenderer2
            .append(floatValue, floatValue4, 0.0F)
            .append(floatValue5, floatValue8)
            .getVertexBufferRender(intValue2)
            .getInt();
    int intValue5 =
        this.vertexBufferRenderer2
            .append(floatValue3, floatValue4, 0.0F)
            .append(floatValue7, floatValue8)
            .getVertexBufferRender(intValue2)
            .getInt();
    int intValue6 =
        this.vertexBufferRenderer2
            .append(floatValue3, floatValue2, 0.0F)
            .append(floatValue7, floatValue6)
            .getVertexBufferRender(intValue)
            .getInt();
    this.vertexBufferRenderer2.applyInt(intValue3, intValue4, intValue5, intValue6);
  }

  @Override
  public void updateFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      int intValue) {
    int intValue2 =
        this.vertexBufferRenderer2
            .append(floatValue, floatValue2, 0.0F)
            .append(floatValue5, floatValue6)
            .getVertexBufferRender(intValue)
            .getInt();
    int intValue3 =
        this.vertexBufferRenderer2
            .append(floatValue, floatValue4, 0.0F)
            .append(floatValue5, floatValue8)
            .getVertexBufferRender(intValue)
            .getInt();
    int intValue4 =
        this.vertexBufferRenderer2
            .append(floatValue3, floatValue4, 0.0F)
            .append(floatValue7, floatValue8)
            .getVertexBufferRender(intValue)
            .getInt();
    int intValue5 =
        this.vertexBufferRenderer2
            .append(floatValue3, floatValue2, 0.0F)
            .append(floatValue7, floatValue6)
            .getVertexBufferRender(intValue)
            .getInt();
    this.vertexBufferRenderer2.applyInt(intValue2, intValue3, intValue4, intValue5);
  }

  @Override
  public void updateFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    int intValue = this.vertexBufferRenderer2.append(floatValue, floatValue2, 0.0F).getInt();
    int intValue2 = this.vertexBufferRenderer2.append(floatValue, floatValue4, 0.0F).getInt();
    int intValue3 = this.vertexBufferRenderer2.append(floatValue3, floatValue4, 0.0F).getInt();
    int intValue4 = this.vertexBufferRenderer2.append(floatValue3, floatValue2, 0.0F).getInt();
    this.vertexBufferRenderer2.applyInt(intValue, intValue2, intValue3, intValue4);
  }

  @Override
  public void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4, int intValue) {
    int intValue2 =
        this.vertexBufferRenderer2
            .append(floatValue, floatValue2, 0.0F)
            .getVertexBufferRender(intValue)
            .getInt();
    int intValue3 =
        this.vertexBufferRenderer2
            .append(floatValue, floatValue4, 0.0F)
            .getVertexBufferRender(intValue)
            .getInt();
    int intValue4 =
        this.vertexBufferRenderer2
            .append(floatValue3, floatValue4, 0.0F)
            .getVertexBufferRender(intValue)
            .getInt();
    int intValue5 =
        this.vertexBufferRenderer2
            .append(floatValue3, floatValue2, 0.0F)
            .getVertexBufferRender(intValue)
            .getInt();
    this.vertexBufferRenderer2.applyInt(intValue2, intValue3, intValue4, intValue5);
  }

  @Override
  public void updateFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4, int intValue) {
    int intValue2 =
        this.vertexBufferRenderer
            .append(floatValue, floatValue2, 0.0F)
            .getVertexBufferRender(intValue)
            .getInt();
    int intValue3 =
        this.vertexBufferRenderer
            .append(floatValue3, floatValue4, 0.0F)
            .getVertexBufferRender(intValue)
            .getInt();
    this.vertexBufferRenderer.applyInt(intValue2, intValue3);
  }

  @Override
  public void applyFloat(float floatValue, float floatValue2, int intValue) {
    this.vertexBufferRenderer2
        .append(floatValue, floatValue2, 0.0F)
        .getVertexBufferRender(intValue)
        .getInt();
  }

  @Override
  public void applyInt(int intValue, int intValue2) {
    super.tesselatorHelper.render(intValue, intValue2);
  }

  @Override
  public void onUpdate() {
    super.tesselatorHelper.draw();
  }
}
