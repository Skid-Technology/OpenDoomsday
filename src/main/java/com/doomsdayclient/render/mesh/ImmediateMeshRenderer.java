package com.doomsdayclient.render.mesh;

import com.doomsdayclient.render.GlStateGuard;
import com.doomsdayclient.render.GlStateGuard1_15;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.render.TesselatorHelper;
import com.doomsdayclient.setting.ColorSetting;
import org.lwjgl.opengl.GL11;

public class ImmediateMeshRenderer extends RenderHelper implements RenderPassOverlay {
  private MeshBuilder meshBuilder;
  private MeshBuilder meshBuilder2;
  private boolean visible;
  private float yaw = 1.0F;

  public ImmediateMeshRenderer(
      MeshBuilder meshBuilder3,
      MeshBuilder meshBuilder22,
      TesselatorHelper tesselatorHelper2,
      GlStateGuard1_15 glStateGuard1_152) {
    super(tesselatorHelper2, glStateGuard1_152);
    this.meshBuilder = meshBuilder3;
    this.meshBuilder2 = meshBuilder22;
  }

  @Override
  public void execute() {
    this.meshBuilder.clearState();
    this.meshBuilder2.clearState();
  }

  @Override
  public void dispatch() {
    this.meshBuilder.reset2();
    this.meshBuilder2.reset2();
  }

  @Override
  public final void update() {
    this.meshBuilder.update();
    this.meshBuilder2.update();
  }

  @Override
  public VertexAttributeMode[] getVertexAttributeModArray() {
    return this.meshBuilder2.getVertexAttributeModes();
  }

  @Override
  public void setVertexAttributeModArray(VertexAttributeMode... vertexAttributeModArray) {
    this.meshBuilder2.setVertexAttributeModArray(vertexAttributeModArray);
    this.meshBuilder.setVertexAttributeModArray(vertexAttributeModArray);
  }

  @Override
  public final MeshOverlayCallbacks getMeshOverlayCallbac() {
    MeshRenderTarget meshRenderTarget = this.meshBuilder.getMeshRenderTarget();
    MeshRenderTarget meshRenderTarget2 = this.meshBuilder2.getMeshRenderTarget();
    return meshRenderTarget == null && meshRenderTarget2 == null
        ? null
        : new MeshOverlayCallbacks(meshRenderTarget, meshRenderTarget2);
  }

  @Override
  public final ImmediateOverlayDispatcher createImmediateOverlayDi(
      double doubleValue, double doubleValue2) {
    VertexDrawCallback vertexDrawCallback =
        this.meshBuilder.createVertexDrawCallback(doubleValue, doubleValue2);
    VertexDrawCallback vertexDrawCallback2 =
        this.meshBuilder2.createVertexDrawCallback(doubleValue, doubleValue2);
    return vertexDrawCallback == null && vertexDrawCallback2 == null
        ? null
        : new ImmediateOverlayDispatcher(vertexDrawCallback, vertexDrawCallback2);
  }

  public final void render(boolean flag) {
    if (this.visible) {
      GL11.glPushMatrix();
      if (flag) {
        GL11.glTranslatef((float) (-x), (float) (-y), (float) (-z));
        return;
      }

      GL11.glTranslatef(0.0F, (float) (-y), 0.0F);
    }
  }

  public final void bind() {
    if (this.visible) {
      GL11.glPopMatrix();
    }
  }

  @Override
  public void execute2() {
    this.meshBuilder.execute();
    this.meshBuilder2.execute();
  }

  @Override
  public void setBoolean(boolean booleanValue) {
    this.render(booleanValue);
    this.meshBuilder.execute();
    this.meshBuilder2.execute();
    this.bind();
  }

  @Override
  public void applyBoolean(boolean flag) {
    this.render(flag);
    this.meshBuilder.execute();
    this.bind();
  }

  @Override
  public void onBoolean(boolean flag) {
    this.render(flag);
    this.meshBuilder2.execute();
    this.bind();
  }

  @Override
  public void updateFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4, int intValue) {
    this.meshBuilder.createMeshBuilder(floatValue, floatValue2).getMeshBuilder(intValue).getInt();
    this.meshBuilder.createMeshBuilder(floatValue3, floatValue4).getMeshBuilder(intValue).getInt();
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
    this.meshBuilder
        .createMeshBuilder(floatValue, floatValue2, floatValue3)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue4, floatValue5, floatValue6)
        .appendPackedColorUtil(packedColorUtil2)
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
      PackedColorUtil packedColorUtil) {
    this.meshBuilder
        .createMeshBuilder(floatValue, floatValue2, floatValue3)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue4, floatValue5, floatValue6)
        .appendPackedColorUtil(packedColorUtil)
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
      ColorSetting colorSetting,
      ColorSetting colorSetting2) {
    this.meshBuilder
        .createMeshBuilder(floatValue, floatValue2, floatValue3)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue4, floatValue5, floatValue6)
        .appendColorSetting(colorSetting2)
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
      ColorSetting colorSetting) {
    this.meshBuilder
        .createMeshBuilder(floatValue, floatValue2, floatValue3)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue4, floatValue5, floatValue6)
        .appendColorSetting(colorSetting)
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
      int intValue) {
    this.meshBuilder
        .createMeshBuilder(floatValue, floatValue2, floatValue3)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue4, floatValue5, floatValue6)
        .getMeshBuilder(intValue)
        .getInt();
  }

  @Override
  public void updateFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.meshBuilder2.createMeshBuilder(floatValue, floatValue4).getInt();
    this.meshBuilder2.createMeshBuilder(floatValue3, floatValue4).getInt();
    this.meshBuilder2.createMeshBuilder(floatValue3, floatValue2).getInt();
    this.meshBuilder2.createMeshBuilder(floatValue3, floatValue2).getInt();
    this.meshBuilder2.createMeshBuilder(floatValue, floatValue2).getInt();
    this.meshBuilder2.createMeshBuilder(floatValue, floatValue4).getInt();
  }

  @Override
  public void applyFloat(float floatValue, float floatValue2, int intValue) {
    this.meshBuilder2.createMeshBuilder(floatValue, floatValue2).getMeshBuilder(intValue).getInt();
  }

  @Override
  public void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4, int intValue) {
    this.meshBuilder2.createMeshBuilder(floatValue, floatValue4).getMeshBuilder(intValue).getInt();
    this.meshBuilder2.createMeshBuilder(floatValue3, floatValue4).getMeshBuilder(intValue).getInt();
    this.meshBuilder2.createMeshBuilder(floatValue, floatValue2).getMeshBuilder(intValue).getInt();
    this.meshBuilder2.createMeshBuilder(floatValue, floatValue2).getMeshBuilder(intValue).getInt();
    this.meshBuilder2.createMeshBuilder(floatValue3, floatValue4).getMeshBuilder(intValue).getInt();
    this.meshBuilder2.createMeshBuilder(floatValue3, floatValue2).getMeshBuilder(intValue).getInt();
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
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue2, floatValue3)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue5, floatValue3)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue5, floatValue6)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue5, floatValue6)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue2, floatValue6)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue2, floatValue3)
        .getMeshBuilder(intValue)
        .getInt();
  }

  @Override
  public void applyDouble(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5,
      double doubleValue6,
      ColorSetting colorSetting) {
    this.meshBuilder2
        .append(doubleValue, doubleValue2, doubleValue3)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .append(doubleValue, doubleValue5, doubleValue3)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .append(doubleValue4, doubleValue5, doubleValue6)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .append(doubleValue4, doubleValue5, doubleValue6)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .append(doubleValue4, doubleValue2, doubleValue6)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .append(doubleValue, doubleValue2, doubleValue3)
        .appendColorSetting(colorSetting)
        .getInt();
  }

  @Override
  public void applyDouble(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5,
      ColorSetting colorSetting) {
    this.meshBuilder2
        .append(doubleValue, doubleValue2, doubleValue5)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .append(doubleValue4, doubleValue2, doubleValue5)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .append(doubleValue4, doubleValue2, doubleValue3)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .append(doubleValue4, doubleValue2, doubleValue3)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .append(doubleValue, doubleValue2, doubleValue3)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .append(doubleValue, doubleValue2, doubleValue5)
        .appendColorSetting(colorSetting)
        .getInt();
  }

  @Override
  public void updateDouble(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5,
      ColorSetting colorSetting) {
    this.meshBuilder2
        .append(doubleValue4, doubleValue2, doubleValue3)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .append(doubleValue4, doubleValue2, doubleValue5)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .append(doubleValue, doubleValue2, doubleValue5)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .append(doubleValue, doubleValue2, doubleValue5)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .append(doubleValue, doubleValue2, doubleValue3)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .append(doubleValue4, doubleValue2, doubleValue3)
        .appendColorSetting(colorSetting)
        .getInt();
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
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue5, floatValue3)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue2, floatValue3)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue2, floatValue6)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue2, floatValue6)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue5, floatValue6)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue5, floatValue3)
        .getMeshBuilder(intValue)
        .getInt();
  }

  @Override
  public void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      int intValue) {
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue2, floatValue5)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue2, floatValue5)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue2, floatValue3)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue2, floatValue3)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue2, floatValue3)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue2, floatValue5)
        .getMeshBuilder(intValue)
        .getInt();
  }

  @Override
  public void updateFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      int intValue) {
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue2, floatValue3)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue2, floatValue5)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue2, floatValue5)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue2, floatValue5)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue2, floatValue3)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue2, floatValue3)
        .getMeshBuilder(intValue)
        .getInt();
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
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue2, floatValue3)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue2, floatValue6)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue2, floatValue6)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue2, floatValue6)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue2, floatValue3)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue2, floatValue3)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue5, floatValue6)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue5, floatValue6)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue5, floatValue3)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue5, floatValue3)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue5, floatValue3)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue5, floatValue6)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue2, floatValue6)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue5, floatValue6)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue5, floatValue3)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue5, floatValue3)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue2, floatValue3)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue2, floatValue6)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue5, floatValue3)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue5, floatValue6)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue2, floatValue6)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue2, floatValue6)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue2, floatValue3)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue5, floatValue3)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue5, floatValue3)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue5, floatValue3)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue2, floatValue3)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue2, floatValue3)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue2, floatValue3)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue5, floatValue3)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue2, floatValue6)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue5, floatValue6)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue5, floatValue6)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue5, floatValue6)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue2, floatValue6)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue2, floatValue6)
        .getMeshBuilder(intValue)
        .getInt();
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
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue2, floatValue3)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue2, floatValue6)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue2, floatValue6)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue2, floatValue6)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue2, floatValue3)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue2, floatValue3)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue5, floatValue6)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue5, floatValue6)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue5, floatValue3)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue5, floatValue3)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue5, floatValue3)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue5, floatValue6)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue2, floatValue6)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue5, floatValue6)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue5, floatValue3)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue5, floatValue3)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue2, floatValue3)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue2, floatValue6)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue5, floatValue3)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue5, floatValue6)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue2, floatValue6)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue2, floatValue6)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue2, floatValue3)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue5, floatValue3)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue5, floatValue3)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue5, floatValue3)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue2, floatValue3)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue2, floatValue3)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue2, floatValue3)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue5, floatValue3)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue2, floatValue6)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue5, floatValue6)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue5, floatValue6)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue5, floatValue6)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue2, floatValue6)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue2, floatValue6)
        .appendColorSetting(colorSetting)
        .getInt();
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
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue2, floatValue3)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue2, floatValue6)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue2, floatValue6)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue2, floatValue6)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue2, floatValue3)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue2, floatValue3)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue5, floatValue6)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue5, floatValue6)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue5, floatValue3)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue5, floatValue3)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue5, floatValue3)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue5, floatValue6)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue2, floatValue6)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue5, floatValue6)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue5, floatValue3)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue5, floatValue3)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue2, floatValue3)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue2, floatValue6)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue5, floatValue3)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue5, floatValue6)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue2, floatValue6)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue2, floatValue6)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue2, floatValue3)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue5, floatValue3)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue5, floatValue3)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue5, floatValue3)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue2, floatValue3)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue2, floatValue3)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue2, floatValue3)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue5, floatValue3)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue2, floatValue6)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue5, floatValue6)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue5, floatValue6)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue5, floatValue6)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue2, floatValue6)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue2, floatValue6)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
  }

  @Override
  public boolean isActive() {
    return !(!this.meshBuilder.isActive() && !this.meshBuilder2.isActive());
  }

  @Override
  public void tick() {
    this.meshBuilder.tick();
    this.meshBuilder2.tick();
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
    this.meshBuilder
        .createMeshBuilder(floatValue, floatValue2, floatValue3)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue, floatValue2, floatValue6)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue, floatValue2, floatValue3)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue4, floatValue2, floatValue3)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue4, floatValue2, floatValue6)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue, floatValue2, floatValue6)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue4, floatValue2, floatValue3)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue4, floatValue2, floatValue6)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue, floatValue5, floatValue3)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue, floatValue5, floatValue6)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue4, floatValue5, floatValue3)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue4, floatValue5, floatValue6)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue, floatValue5, floatValue3)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue4, floatValue5, floatValue3)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue4, floatValue5, floatValue6)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue, floatValue5, floatValue6)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue, floatValue2, floatValue6)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue, floatValue5, floatValue6)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue, floatValue2, floatValue3)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue, floatValue5, floatValue3)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue4, floatValue2, floatValue3)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue4, floatValue5, floatValue3)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue4, floatValue2, floatValue6)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue4, floatValue5, floatValue6)
        .getMeshBuilder(intValue)
        .getInt();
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
    this.meshBuilder
        .createMeshBuilder(floatValue, floatValue2, floatValue3)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue, floatValue2, floatValue6)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue, floatValue2, floatValue3)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue4, floatValue2, floatValue3)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue4, floatValue2, floatValue6)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue, floatValue2, floatValue6)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue4, floatValue2, floatValue3)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue4, floatValue2, floatValue6)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue, floatValue5, floatValue3)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue, floatValue5, floatValue6)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue4, floatValue5, floatValue3)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue4, floatValue5, floatValue6)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue, floatValue5, floatValue3)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue4, floatValue5, floatValue3)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue4, floatValue5, floatValue6)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue, floatValue5, floatValue6)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue, floatValue2, floatValue6)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue, floatValue5, floatValue6)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue, floatValue2, floatValue3)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue, floatValue5, floatValue3)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue4, floatValue2, floatValue3)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue4, floatValue5, floatValue3)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue4, floatValue2, floatValue6)
        .appendColorSetting(colorSetting)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue4, floatValue5, floatValue6)
        .appendColorSetting(colorSetting)
        .getInt();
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
    this.meshBuilder
        .createMeshBuilder(floatValue, floatValue2, floatValue3)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue, floatValue2, floatValue6)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue, floatValue2, floatValue3)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue4, floatValue2, floatValue3)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue4, floatValue2, floatValue6)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue, floatValue2, floatValue6)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue4, floatValue2, floatValue3)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue4, floatValue2, floatValue6)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue, floatValue5, floatValue3)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue, floatValue5, floatValue6)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue4, floatValue5, floatValue3)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue4, floatValue5, floatValue6)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue, floatValue5, floatValue3)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue4, floatValue5, floatValue3)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue4, floatValue5, floatValue6)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue, floatValue5, floatValue6)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue, floatValue2, floatValue6)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue, floatValue5, floatValue6)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue, floatValue2, floatValue3)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue, floatValue5, floatValue3)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue4, floatValue2, floatValue3)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue4, floatValue5, floatValue3)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue4, floatValue2, floatValue6)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder
        .createMeshBuilder(floatValue4, floatValue5, floatValue6)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
  }

  @Override
  public void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      PackedColorUtil packedColorUtil) {
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue2, floatValue3, floatValue4)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
  }

  @Override
  public void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.meshBuilder2.createMeshBuilder(floatValue, floatValue2, floatValue3, floatValue4).getInt();
  }

  @Override
  public void setFloat(float yaw2) {
    GlStateGuard.render(yaw2);
    this.yaw = yaw2;
  }

  @Override
  public float getFloat() {
    return this.yaw;
  }

  @Override
  public void render() {
    this.visible = true;
    super.tesselatorHelper.reset6();
    super.tesselatorHelper.execute15();
    GL11.glTexEnvi(8960, 8704, 8448);
    this.execute16();
    this.execute10();
    this.execute13();
    this.execute17();
    this.execute11();
    super.tesselatorHelper.bind();
    GlStateGuard.render(1.0F);
    this.yaw = 1.0F;
    GlStateGuard.render();
  }

  @Override
  public void execute3() {
    super.tesselatorHelper.execute15();
  }

  @Override
  public void draw() {
    GL11.glTexEnvi(8960, 8704, 8448);
    this.visible = false;
    super.tesselatorHelper.reset6();
    super.tesselatorHelper.execute15();
    this.execute16();
    this.execute9();
    this.execute13();
    this.execute17();
    super.tesselatorHelper.reset16();
    super.tesselatorHelper.bind();
    GlStateGuard.render();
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
    this.meshBuilder2.createMeshBuilder(floatValue, floatValue2, floatValue5, floatValue6).getInt();
    this.meshBuilder2.createMeshBuilder(floatValue, floatValue4, floatValue5, floatValue8).getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue3, floatValue4, floatValue7, floatValue8)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue3, floatValue2, floatValue7, floatValue6)
        .getInt();
    this.meshBuilder2.createMeshBuilder(floatValue, floatValue2, floatValue5, floatValue6).getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue3, floatValue4, floatValue7, floatValue8)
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
      float floatValue8,
      int intValue) {
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue4, floatValue5, floatValue6)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue3, floatValue4, floatValue7, floatValue6)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue3, floatValue2, floatValue7, floatValue8)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue3, floatValue2, floatValue7, floatValue8)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue2, floatValue5, floatValue8)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue4, floatValue5, floatValue6)
        .getMeshBuilder(intValue)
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
      float floatValue8,
      PackedColorUtil packedColorUtil) {
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue2, floatValue5, floatValue6)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue4, floatValue5, floatValue8)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue3, floatValue4, floatValue7, floatValue8)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue3, floatValue2, floatValue7, floatValue6)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue2, floatValue5, floatValue6)
        .appendPackedColorUtil(packedColorUtil)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue3, floatValue4, floatValue7, floatValue8)
        .appendPackedColorUtil(packedColorUtil)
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
      float floatValue8,
      float floatValue9,
      float floatValue10,
      int intValue) {
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue2, floatValue3, floatValue7, floatValue8)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue5, floatValue3, floatValue7, floatValue10)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue5, floatValue3, floatValue9, floatValue10)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue2, floatValue3, floatValue9, floatValue8)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue2, floatValue3, floatValue7, floatValue8)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue4, floatValue5, floatValue3, floatValue9, floatValue10)
        .getMeshBuilder(intValue)
        .getInt();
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
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue2, floatValue5, floatValue6)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue4, floatValue5, floatValue8)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue3, floatValue4, floatValue7, floatValue8)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue3, floatValue2, floatValue7, floatValue6)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue2, floatValue5, floatValue6)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue3, floatValue4, floatValue7, floatValue8)
        .getMeshBuilder(intValue)
        .getInt();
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
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue2, floatValue5, floatValue6)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue4, floatValue5, floatValue8)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue3, floatValue4, floatValue7, floatValue8)
        .getMeshBuilder(intValue2)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue3, floatValue2, floatValue7, floatValue6)
        .getMeshBuilder(intValue2)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue2, floatValue5, floatValue6)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue3, floatValue4, floatValue7, floatValue8)
        .getMeshBuilder(intValue2)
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
      float floatValue8,
      int intValue,
      int intValue2) {
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue2, floatValue5, floatValue6)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue4, floatValue5, floatValue8)
        .getMeshBuilder(intValue2)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue3, floatValue4, floatValue7, floatValue8)
        .getMeshBuilder(intValue2)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue3, floatValue2, floatValue7, floatValue6)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue, floatValue2, floatValue5, floatValue6)
        .getMeshBuilder(intValue)
        .getInt();
    this.meshBuilder2
        .createMeshBuilder(floatValue3, floatValue4, floatValue7, floatValue8)
        .getMeshBuilder(intValue2)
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
