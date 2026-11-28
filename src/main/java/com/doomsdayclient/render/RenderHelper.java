package com.doomsdayclient.render;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.render.Vec2f;
import com.doomsdayclient.mc.render.Vec3d;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.helper.ModuleSessionAdapter;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.render.mesh.GlMeshBuilder;
import com.doomsdayclient.render.mesh.GlVertexBufferRenderer1_21_2;
import com.doomsdayclient.render.mesh.GlVertexBufferRenderer1_21_4;
import com.doomsdayclient.render.mesh.ImmediateMeshRenderer;
import com.doomsdayclient.render.mesh.LegacyUnsafeMeshBuilder;
import com.doomsdayclient.render.mesh.MeshBuilder;
import com.doomsdayclient.render.mesh.MeshVertexFormats;
import com.doomsdayclient.render.mesh.ModernMeshBuilder;
import com.doomsdayclient.render.mesh.MojangMeshBuilder;
import com.doomsdayclient.render.mesh.PackedColorUtil;
import com.doomsdayclient.render.mesh.VertexAttributeMode;
import com.doomsdayclient.render.mesh.VertexBufferRenderer;
import com.doomsdayclient.render.mesh.VertexBufferRenderer1_21_5;
import com.doomsdayclient.render.mesh.VertexBufferRenderer1_21_6;
import com.doomsdayclient.render.mesh.VertexBufferRenderer26_2;
import com.doomsdayclient.render.mesh.VertexBufferRenderer26_3;
import com.doomsdayclient.render.mesh.VertexRenderOverlay;
import com.doomsdayclient.render.pipeline.PipelineStageBase;
import com.doomsdayclient.render.pipeline.RenderPipelinePass1_17;
import com.doomsdayclient.render.pipeline.RenderPipelinePass1_18;
import com.doomsdayclient.render.pipeline.RenderPipelinePass1_19;
import com.doomsdayclient.render.pipeline.RenderPipelinePass1_19_3;
import com.doomsdayclient.render.pipeline.RenderPipelinePass1_19_4;
import com.doomsdayclient.render.pipeline.RenderPipelinePass1_20;
import com.doomsdayclient.render.pipeline.RenderPipelinePass1_20_2;
import com.doomsdayclient.render.pipeline.RenderPipelinePass1_20_3;
import com.doomsdayclient.render.pipeline.RenderPipelinePass1_20_5;
import com.doomsdayclient.render.pipeline.RenderPipelinePass1_21;
import com.doomsdayclient.render.pipeline.RenderPipelinePass1_21_2;
import com.doomsdayclient.render.pipeline.RenderPipelinePass1_21_4;
import com.doomsdayclient.render.pipeline.RenderPipelinePass1_21_5;
import com.doomsdayclient.render.pipeline.RenderPipelinePass26_1;
import com.doomsdayclient.render.pipeline.RenderPipelinePass26_2;
import com.doomsdayclient.render.pipeline.RenderPipelinePass26_3;
import com.doomsdayclient.setting.ColorSetting;
import com.doomsdayclient.util.math.MathHelper;

public abstract class RenderHelper {
  public Object object;
  public static double x;
  public static double y;
  public static double z;
  public static double minX;
  public static double minY;
  public static double minZ;
  public static Vec3d vec3d = new Vec3d();
  public final TesselatorHelper tesselatorHelper;
  public boolean enabled;
  public int index;
  public int count;
  public float width;
  public final GlStateGuard1_15 glStateGuard1_15;
  @Deprecated public float height;
  public boolean active;
  public int size;
  public int length;
  public int capacity;
  public int offset;
  public static final int INDEX = 0;
  public static final int COUNT = 1;
  public static final int SIZE = 2;
  public static final int LENGTH = 3;
  private final Vec2f vec2f = new Vec2f();
  private final Vec2f vec2f2 = new Vec2f();
  private final Vec2f vec2f3 = new Vec2f();
  private final Vec2f vec2f4 = new Vec2f();

  public RenderHelper(TesselatorHelper tesselatorHelper2, GlStateGuard1_15 glStateGuard1_152) {
    this.tesselatorHelper = tesselatorHelper2;
    this.glStateGuard1_15 = glStateGuard1_152;
  }

  public static RenderHelper getRenderHelper(ModuleManager moduleManager) {
    MeshBuilder meshBuilder = null;
    MeshBuilder meshBuilder2 = null;
    TesselatorHelper tesselatorHelper2 = TesselatorHelper.getTesselatorHelper();
    ImmediateMeshRenderer immediateMeshRenderer = null;

    try {
      MinecraftVersion minecraftVersion = moduleManager.doomsDay.clientState.minecraftVersion;
      if (moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        meshBuilder = (MeshBuilder) Reflector.getObject(GlMeshBuilder.class);
        meshBuilder2 = (MeshBuilder) Reflector.getObject(GlMeshBuilder.class);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        meshBuilder = (MeshBuilder) Reflector.getObject(ModernMeshBuilder.class);
        meshBuilder2 = (MeshBuilder) Reflector.getObject(ModernMeshBuilder.class);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        meshBuilder = (MeshBuilder) Reflector.getObject(MojangMeshBuilder.class);
        meshBuilder2 = (MeshBuilder) Reflector.getObject(MojangMeshBuilder.class);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        meshBuilder = (MeshBuilder) Reflector.getObject(LegacyUnsafeMeshBuilder.class);
        meshBuilder2 = (MeshBuilder) Reflector.getObject(LegacyUnsafeMeshBuilder.class);
      }

      boolean enabled2 =
          minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_15, MinecraftVersion.V1_16_5);
      meshBuilder.enabled = enabled2;
      meshBuilder2.enabled = enabled2;
      meshBuilder.applyInt(1, VertexAttributeMode.VALUES);
      meshBuilder2.applyInt(4, VertexAttributeMode.VALUES);
      immediateMeshRenderer =
          new ImmediateMeshRenderer(
              meshBuilder, meshBuilder2, tesselatorHelper2, new GlStateGuard1_15());
      meshBuilder.immediateMeshRenderer = immediateMeshRenderer;
      meshBuilder2.immediateMeshRenderer = immediateMeshRenderer;
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(ImmediateMeshRenderer.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return immediateMeshRenderer;
  }

  public void updateInt(int index2, int count2) {
    this.index = index2;
    this.count = count2;
  }

  public abstract VertexAttributeMode[] getVertexAttributeModArray();

  public abstract void setVertexAttributeModArray(VertexAttributeMode... vertexAttributeModArray);

  public final void clearState() {
    this.tesselatorHelper.dirty = true;
    this.enabled = true;
  }

  public final void reset2() {
    this.tesselatorHelper.dirty = false;
    this.enabled = false;
  }

  public final boolean isEnabled() {
    return this.enabled;
  }

  public static VertexRenderOverlay getVertexRenderOverla(ModuleManager moduleManager) {
    VertexBufferRenderer vertexBufferRenderer = null;
    VertexBufferRenderer vertexBufferRenderer2 = null;

    try {
      TesselatorHelper tesselatorHelper2 = TesselatorHelper.getTesselatorHelper();
      MinecraftVersion minecraftVersion = moduleManager.doomsDay.clientState.minecraftVersion;
      if (moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V1_19_2)) {
        vertexBufferRenderer = (VertexBufferRenderer) Reflector.getObject(RenderHelper1_17.class);
        vertexBufferRenderer2 = (VertexBufferRenderer) Reflector.getObject(RenderHelper1_17.class);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19_3, MinecraftVersion.V1_21_1)) {
        vertexBufferRenderer = (VertexBufferRenderer) Reflector.getObject(RenderHelper1_19_3.class);
        vertexBufferRenderer2 =
            (VertexBufferRenderer) Reflector.getObject(RenderHelper1_19_3.class);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_2, MinecraftVersion.V1_21_3)) {
        vertexBufferRenderer =
            (VertexBufferRenderer) Reflector.getObject(GlVertexBufferRenderer1_21_2.class);
        vertexBufferRenderer2 =
            (VertexBufferRenderer) Reflector.getObject(GlVertexBufferRenderer1_21_2.class);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_4, MinecraftVersion.V1_21_4)) {
        vertexBufferRenderer =
            (VertexBufferRenderer) Reflector.getObject(GlVertexBufferRenderer1_21_4.class);
        vertexBufferRenderer2 =
            (VertexBufferRenderer) Reflector.getObject(GlVertexBufferRenderer1_21_4.class);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_5, MinecraftVersion.V1_21_5)) {
        vertexBufferRenderer =
            (VertexBufferRenderer) Reflector.getObject(VertexBufferRenderer1_21_5.class);
        vertexBufferRenderer2 =
            (VertexBufferRenderer) Reflector.getObject(VertexBufferRenderer1_21_5.class);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_6, MinecraftVersion.V26_1_2)) {
        vertexBufferRenderer =
            (VertexBufferRenderer) Reflector.getObject(VertexBufferRenderer1_21_6.class);
        vertexBufferRenderer2 =
            (VertexBufferRenderer) Reflector.getObject(VertexBufferRenderer1_21_6.class);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V26_2, MinecraftVersion.V26_2)) {
        vertexBufferRenderer =
            (VertexBufferRenderer) Reflector.getObject(VertexBufferRenderer26_2.class);
        vertexBufferRenderer2 =
            (VertexBufferRenderer) Reflector.getObject(VertexBufferRenderer26_2.class);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V26_3, MinecraftVersion.V26_3)) {
        vertexBufferRenderer =
            (VertexBufferRenderer) Reflector.getObject(VertexBufferRenderer26_3.class);
        vertexBufferRenderer2 =
            (VertexBufferRenderer) Reflector.getObject(VertexBufferRenderer26_3.class);
      }

      if (vertexBufferRenderer == null) {
        return null;
      }

      vertexBufferRenderer.applyModuleSessionAdapt(
          moduleManager.clientSessionStateAdapter,
          MeshVertexFormats.MESH_VERTEX_FORMATS,
          VertexAttributeMode.VEC3,
          VertexAttributeMode.COLOR);
      vertexBufferRenderer2.applyModuleSessionAdapt(
          moduleManager.clientSessionStateAdapter,
          MeshVertexFormats.MESH_VERTEX_FORMATS2,
          VertexAttributeMode.VEC3,
          VertexAttributeMode.COLOR);
      VertexRenderOverlay vertexRenderOverlay = new VertexRenderOverlay(tesselatorHelper2);
      vertexBufferRenderer.vertexRenderOverlay = vertexRenderOverlay;
      vertexBufferRenderer2.vertexRenderOverlay = vertexRenderOverlay;
      vertexRenderOverlay.vertexBufferRenderer = vertexBufferRenderer;
      vertexRenderOverlay.vertexBufferRenderer2 = vertexBufferRenderer2;
      return vertexRenderOverlay;
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(VertexBufferRenderer.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  public static RenderHelper findRenderHelper(ModuleManager moduleManager) {
    return (RenderHelper)
        (!RenderBackend.isValid() && !ClientState.pressed && !ClientState.cancelled
            ? getVertexRenderOverla(moduleManager)
            : getPipelineStageBase(moduleManager));
  }

  public static PipelineStageBase getPipelineStageBase(ModuleManager moduleManager) {
    PipelineStageBase pipelineStageBase = null;

    try {
      Class<? extends RenderHelper> classValue = null;
      TesselatorHelper tesselatorHelper2 = TesselatorHelper.getTesselatorHelper();
      MinecraftVersion minecraftVersion = moduleManager.doomsDay.clientState.minecraftVersion;
      if (moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V1_17_1)) {
        classValue = RenderPipelinePass1_17.class;
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_18, MinecraftVersion.V1_18_2)) {
        classValue = RenderPipelinePass1_18.class;
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19, MinecraftVersion.V1_19_2)) {
        classValue = RenderPipelinePass1_19.class;
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19_3, MinecraftVersion.V1_19_3)) {
        classValue = RenderPipelinePass1_19_3.class;
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19_4, MinecraftVersion.V1_19_4)) {
        classValue = RenderPipelinePass1_19_4.class;
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_20, MinecraftVersion.V1_20_1)) {
        classValue = RenderPipelinePass1_20.class;
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_20_2, MinecraftVersion.V1_20_2)) {
        classValue = RenderPipelinePass1_20_2.class;
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_20_3, MinecraftVersion.V1_20_4)) {
        classValue = RenderPipelinePass1_20_3.class;
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_20_5, MinecraftVersion.V1_20_6)) {
        classValue = RenderPipelinePass1_20_5.class;
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21, MinecraftVersion.V1_21_1)) {
        classValue = RenderPipelinePass1_21.class;
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_2, MinecraftVersion.V1_21_3)) {
        classValue = RenderPipelinePass1_21_2.class;
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_4, MinecraftVersion.V1_21_4)) {
        classValue = RenderPipelinePass1_21_4.class;
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_5, MinecraftVersion.V1_21_5)) {
        classValue = RenderPipelinePass1_21_5.class;
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_6, MinecraftVersion.V1_21_8)) {
        classValue = RenderHelper1_21_6.class;
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_9, MinecraftVersion.V1_21_10)) {
        classValue = RenderHelper1_21_9.class;
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_11, MinecraftVersion.V1_21_11)) {
        classValue = RenderHelper1_21_11.class;
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V26_1, MinecraftVersion.V26_1_2)) {
        classValue = RenderPipelinePass26_1.class;
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V26_2, MinecraftVersion.V26_2)) {
        classValue = RenderPipelinePass26_2.class;
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V26_3, MinecraftVersion.V26_3)) {
        classValue = RenderPipelinePass26_3.class;
      }

      pipelineStageBase =
          (PipelineStageBase)
              Reflector.createJvmFieldAccessor(
                      classValue, TesselatorHelper.class, GlStateGuard1_15.class)
                  .getObject(tesselatorHelper2, null);
      if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        pipelineStageBase.setModuleSessionAdapt(moduleManager.clientSessionStateAdapter);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        pipelineStageBase.setModuleSessionAdapt(moduleManager.worldStateAdapter);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(RenderHelper.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return pipelineStageBase;
  }

  public void setModuleSessionAdapt(ModuleSessionAdapter moduleSessionAdapt) {}

  public abstract void applyInt(int intValue, int intValue2);

  public abstract void onUpdate();

  public abstract void render();

  public abstract void draw();

  public abstract boolean isActive();

  public abstract void execute();

  public abstract void dispatch();

  public abstract void execute2();

  public abstract void setFloat(float floatValue);

  public abstract float getFloat();

  public final void setUiRenderHelper(UiRenderHelper uiRenderHelper) {
    if (uiRenderHelper.getGlyphAtlas().isReady()) {
      this.setInt(uiRenderHelper.getGlyphAtlas().getLength());
      this.setBoolean(false);
    }
  }

  public abstract void setBoolean(boolean booleanValue);

  public abstract void applyBoolean(boolean flag);

  public abstract void onBoolean(boolean flag);

  public abstract void tick();

  public void c_() {}

  public void execute4() {}

  public abstract void applyFloat(float floatValue, float floatValue2, int intValue);

  public abstract void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      PackedColorUtil packedColorUtil);

  public abstract void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4);

  public abstract void updateFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4);

  public final void applyFloatArray(float[] floats, int intValue) {
    float floatValue = floats[0];
    float floatValue2 = floats[1];
    float floatValue3 = floats[2];
    float floatValue4 = floats[3];
    this.applyFloat(floatValue, floatValue2, floatValue3, floatValue4, intValue);
  }

  public final void writeFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4, int intValue) {
    if (this.active) {
      floatValue = MathHelper.computeFloat(this.size, floatValue);
      floatValue2 = MathHelper.computeFloat(this.length, floatValue2);
      floatValue3 = MathHelper.createFloat((float) this.capacity, floatValue3);
      floatValue4 = MathHelper.createFloat((float) this.offset, floatValue4);
      if (floatValue >= floatValue3 || floatValue2 >= floatValue4) {
        return;
      }
    }

    this.applyFloat(floatValue, floatValue2, floatValue3, floatValue4, intValue);
  }

  public abstract void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4, int intValue);

  public abstract void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      int intValue);

  public final void updateFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float total,
      float total2,
      float floatValue5,
      float floatValue6) {
    if (!(floatValue >= floatValue3) && !(floatValue2 >= floatValue4)) {
      if (this.active) {
        float quotient = (floatValue5 - total) / (floatValue3 - floatValue);
        float quotient2 = (floatValue6 - total2) / (floatValue4 - floatValue2);
        float floatValue7 = MathHelper.computeFloat(this.size, floatValue);
        float floatValue8 = MathHelper.computeFloat(this.length, floatValue2);
        float floatValue9 = MathHelper.createFloat((float) this.capacity, floatValue3);
        float floatValue10 = MathHelper.createFloat((float) this.offset, floatValue4);
        if (floatValue7 >= floatValue9 || floatValue8 >= floatValue10) {
          return;
        }

        total += (floatValue7 - floatValue) * quotient;
        floatValue5 -= (floatValue3 - floatValue9) * quotient;
        total2 += (floatValue8 - floatValue2) * quotient2;
        floatValue6 -= (floatValue4 - floatValue10) * quotient2;
        floatValue = floatValue7;
        floatValue3 = floatValue9;
        floatValue2 = floatValue8;
        floatValue4 = floatValue10;
      }

      this.applyFloat(
          floatValue,
          floatValue2,
          floatValue3,
          floatValue4,
          total,
          total2,
          floatValue5,
          floatValue6);
    }
  }

  public abstract void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8);

  public final void updateFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float total,
      float total2,
      float floatValue5,
      float floatValue6,
      PackedColorUtil packedColorUtil) {
    if (!(floatValue >= floatValue3) && !(floatValue2 >= floatValue4)) {
      if (this.active) {
        float quotient = (floatValue5 - total) / (floatValue3 - floatValue);
        float quotient2 = (floatValue6 - total2) / (floatValue4 - floatValue2);
        float floatValue7 = MathHelper.computeFloat(this.size, floatValue);
        float floatValue8 = MathHelper.computeFloat(this.length, floatValue2);
        float floatValue9 = MathHelper.createFloat((float) this.capacity, floatValue3);
        float floatValue10 = MathHelper.createFloat((float) this.offset, floatValue4);
        if (floatValue7 >= floatValue9 || floatValue8 >= floatValue10) {
          return;
        }

        total += (floatValue7 - floatValue) * quotient;
        floatValue5 -= (floatValue3 - floatValue9) * quotient;
        total2 += (floatValue8 - floatValue2) * quotient2;
        floatValue6 -= (floatValue4 - floatValue10) * quotient2;
        floatValue = floatValue7;
        floatValue3 = floatValue9;
        floatValue2 = floatValue8;
        floatValue4 = floatValue10;
      }

      this.applyFloat(
          floatValue,
          floatValue2,
          floatValue3,
          floatValue4,
          total,
          total2,
          floatValue5,
          floatValue6,
          packedColorUtil);
    }
  }

  public abstract void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      PackedColorUtil packedColorUtil);

  public final void writeFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float total,
      float total2,
      float floatValue5,
      float floatValue6,
      int intValue) {
    if (!(floatValue >= floatValue3) && !(floatValue2 >= floatValue4)) {
      if (this.active) {
        float quotient = (floatValue5 - total) / (floatValue3 - floatValue);
        float quotient2 = (floatValue6 - total2) / (floatValue4 - floatValue2);
        float floatValue7 = MathHelper.computeFloat(this.size, floatValue);
        float floatValue8 = MathHelper.computeFloat(this.length, floatValue2);
        float floatValue9 = MathHelper.createFloat((float) this.capacity, floatValue3);
        float floatValue10 = MathHelper.createFloat((float) this.offset, floatValue4);
        if (floatValue7 >= floatValue9 || floatValue8 >= floatValue10) {
          return;
        }

        total += (floatValue7 - floatValue) * quotient;
        floatValue5 -= (floatValue3 - floatValue9) * quotient;
        total2 += (floatValue8 - floatValue2) * quotient2;
        floatValue6 -= (floatValue4 - floatValue10) * quotient2;
        floatValue = floatValue7;
        floatValue3 = floatValue9;
        floatValue2 = floatValue8;
        floatValue4 = floatValue10;
      }

      this.updateFloat(
          floatValue,
          floatValue2,
          floatValue3,
          floatValue4,
          total,
          total2,
          floatValue5,
          floatValue6,
          intValue);
    }
  }

  public abstract void updateFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      int intValue);

  public final void writeFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      int intValue,
      int selector) {
    if (!(floatValue >= floatValue3) && !(floatValue2 >= floatValue4)) {
      float total = floatValue5;
      float total2 = floatValue7;
      float total3 = floatValue6;
      float total4 = floatValue8;
      switch (selector) {
        case 1:
          total = floatValue7;
          total2 = floatValue5;
          break;
        case 2:
          total3 = floatValue8;
          total4 = floatValue6;
          break;
        case 3:
          total = floatValue7;
          total2 = floatValue5;
          total3 = floatValue8;
          total4 = floatValue6;
      }

      if (this.active) {
        floatValue5 = (total2 - total) / (floatValue3 - floatValue);
        floatValue6 = (total4 - total3) / (floatValue4 - floatValue2);
        floatValue7 = MathHelper.computeFloat(this.size, floatValue);
        floatValue8 = MathHelper.computeFloat(this.length, floatValue2);
        float floatValue9 = MathHelper.createFloat((float) this.capacity, floatValue3);
        float floatValue10 = MathHelper.createFloat((float) this.offset, floatValue4);
        if (floatValue7 >= floatValue9 || floatValue8 >= floatValue10) {
          return;
        }

        total += (floatValue7 - floatValue) * floatValue5;
        total2 += (floatValue9 - floatValue3) * floatValue5;
        total3 += (floatValue8 - floatValue2) * floatValue6;
        total4 += (floatValue10 - floatValue4) * floatValue6;
        floatValue = floatValue7;
        floatValue3 = floatValue9;
        floatValue2 = floatValue8;
        floatValue4 = floatValue10;
      }

      this.updateFloat(
          floatValue,
          floatValue2,
          floatValue3,
          floatValue4,
          total,
          total3,
          total2,
          total4,
          intValue);
    }
  }

  public final void processFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float total,
      float total2,
      float floatValue5,
      float floatValue6,
      int intValue,
      int intValue2) {
    if (!(floatValue >= floatValue3) && !(floatValue2 >= floatValue4)) {
      if (this.active) {
        float quotient = (floatValue5 - total) / (floatValue3 - floatValue);
        float quotient2 = (floatValue6 - total2) / (floatValue4 - floatValue2);
        float floatValue7 = MathHelper.computeFloat(this.size, floatValue);
        float floatValue8 = MathHelper.computeFloat(this.length, floatValue2);
        float floatValue9 = MathHelper.createFloat((float) this.capacity, floatValue3);
        float floatValue10 = MathHelper.createFloat((float) this.offset, floatValue4);
        if (floatValue7 >= floatValue9 || floatValue8 >= floatValue10) {
          return;
        }

        total += (floatValue7 - floatValue) * quotient;
        floatValue5 -= (floatValue3 - floatValue9) * quotient;
        total2 += (floatValue8 - floatValue2) * quotient2;
        floatValue6 -= (floatValue4 - floatValue10) * quotient2;
        floatValue = floatValue7;
        floatValue3 = floatValue9;
        floatValue2 = floatValue8;
        floatValue4 = floatValue10;
      }

      this.applyFloat(
          floatValue,
          floatValue2,
          floatValue3,
          floatValue4,
          total,
          total2,
          floatValue5,
          floatValue6,
          intValue,
          intValue2);
    }
  }

  public final void dispatch(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float total,
      float total2,
      float floatValue5,
      float floatValue6,
      int intValue,
      int intValue2) {
    if (!(floatValue >= floatValue3) && !(floatValue2 >= floatValue4)) {
      if (this.active) {
        float quotient = (floatValue5 - total) / (floatValue3 - floatValue);
        float quotient2 = (floatValue6 - total2) / (floatValue4 - floatValue2);
        float floatValue7 = MathHelper.computeFloat(this.size, floatValue);
        float floatValue8 = MathHelper.computeFloat(this.length, floatValue2);
        float floatValue9 = MathHelper.createFloat((float) this.capacity, floatValue3);
        float floatValue10 = MathHelper.createFloat((float) this.offset, floatValue4);
        if (floatValue7 >= floatValue9 || floatValue8 >= floatValue10) {
          return;
        }

        total += (floatValue7 - floatValue) * quotient;
        floatValue5 -= (floatValue3 - floatValue9) * quotient;
        total2 += (floatValue8 - floatValue2) * quotient2;
        floatValue6 -= (floatValue4 - floatValue10) * quotient2;
        floatValue = floatValue7;
        floatValue3 = floatValue9;
        floatValue2 = floatValue8;
        floatValue4 = floatValue10;
      }

      this.updateFloat(
          floatValue,
          floatValue2,
          floatValue3,
          floatValue4,
          total,
          total2,
          floatValue5,
          floatValue6,
          intValue,
          intValue2);
    }
  }

  public abstract void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      int intValue,
      int intValue2);

  public abstract void updateFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      int intValue,
      int intValue2);

  public abstract void applyFloat(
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
      int intValue);

  public final void applyDouble(
      double floatValue,
      double floatValue2,
      double floatValue3,
      double floatValue4,
      double floatValue5,
      double floatValue6,
      PackedColorUtil packedColorUtil) {
    float floatValue7 = (float) floatValue;
    float floatValue8 = (float) floatValue2;
    float floatValue9 = (float) floatValue3;
    float floatValue10 = (float) floatValue4;
    float floatValue11 = (float) floatValue5;
    float floatValue12 = (float) floatValue6;
    this.applyFloat(
        floatValue7,
        floatValue8,
        floatValue9,
        floatValue10,
        floatValue11,
        floatValue12,
        packedColorUtil);
  }

  public final void writeDouble(
      double floatValue,
      double floatValue2,
      double floatValue3,
      double floatValue4,
      double floatValue5,
      double floatValue6,
      ColorSetting colorSetting) {
    float floatValue7 = (float) floatValue;
    float floatValue8 = (float) floatValue2;
    float floatValue9 = (float) floatValue3;
    float floatValue10 = (float) floatValue4;
    float floatValue11 = (float) floatValue5;
    float floatValue12 = (float) floatValue6;
    this.applyFloat(
        floatValue7,
        floatValue8,
        floatValue9,
        floatValue10,
        floatValue11,
        floatValue12,
        colorSetting);
  }

  public final void processDouble(
      double floatValue,
      double floatValue2,
      double floatValue3,
      double floatValue4,
      double floatValue5,
      double floatValue6,
      ColorSetting colorSetting) {
    float floatValue7 = (float) floatValue;
    float floatValue8 = (float) floatValue2;
    float floatValue9 = (float) floatValue3;
    float floatValue10 = (float) floatValue4;
    float floatValue11 = (float) floatValue5;
    float floatValue12 = (float) floatValue6;
    this.updateFloat(
        floatValue7,
        floatValue8,
        floatValue9,
        floatValue10,
        floatValue11,
        floatValue12,
        colorSetting);
  }

  public final void updateDouble(
      double floatValue,
      double floatValue2,
      double floatValue3,
      double floatValue4,
      double floatValue5,
      double floatValue6,
      PackedColorUtil packedColorUtil) {
    float floatValue7 = (float) floatValue;
    float floatValue8 = (float) floatValue2;
    float floatValue9 = (float) floatValue3;
    float floatValue10 = (float) floatValue4;
    float floatValue11 = (float) floatValue5;
    float floatValue12 = (float) floatValue6;
    this.updateFloat(
        floatValue7,
        floatValue8,
        floatValue9,
        floatValue10,
        floatValue11,
        floatValue12,
        packedColorUtil);
  }

  public final void applyDouble(
      double floatValue,
      double floatValue2,
      double floatValue3,
      double floatValue4,
      double floatValue5,
      double floatValue6,
      PackedColorUtil packedColorUtil,
      PackedColorUtil packedColorUtil2) {
    float floatValue7 = (float) floatValue;
    float floatValue8 = (float) floatValue2;
    float floatValue9 = (float) floatValue3;
    float floatValue10 = (float) floatValue4;
    float floatValue11 = (float) floatValue5;
    float floatValue12 = (float) floatValue6;
    this.applyFloat(
        floatValue7,
        floatValue8,
        floatValue9,
        floatValue10,
        floatValue11,
        floatValue12,
        packedColorUtil,
        packedColorUtil2);
  }

  public final void applyDouble(
      double floatValue,
      double floatValue2,
      double floatValue3,
      double floatValue4,
      double floatValue5,
      double floatValue6,
      ColorSetting colorSetting,
      ColorSetting colorSetting2) {
    float floatValue7 = (float) floatValue;
    float floatValue8 = (float) floatValue2;
    float floatValue9 = (float) floatValue3;
    float floatValue10 = (float) floatValue4;
    float floatValue11 = (float) floatValue5;
    float floatValue12 = (float) floatValue6;
    this.applyFloat(
        floatValue7,
        floatValue8,
        floatValue9,
        floatValue10,
        floatValue11,
        floatValue12,
        colorSetting,
        colorSetting2);
  }

  public abstract void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      PackedColorUtil packedColorUtil,
      PackedColorUtil packedColorUtil2);

  public abstract void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      ColorSetting colorSetting,
      ColorSetting colorSetting2);

  public abstract void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      PackedColorUtil packedColorUtil);

  public abstract void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      int intValue);

  public abstract void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      ColorSetting colorSetting);

  public abstract void updateFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      ColorSetting colorSetting);

  public abstract void updateFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      PackedColorUtil packedColorUtil);

  public abstract void updateFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      int intValue);

  public final void processFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4, int intValue) {
    if (this.active) {
      this.vec2f.append(floatValue, floatValue2);
      this.vec2f2.append(floatValue3, floatValue4);
      int size2 = this.size;
      int capacity2 = this.capacity;
      int length2 = this.length;
      int offset2 = this.offset;
      boolean flag = matchesInt(size2 + 1, length2 + 1, capacity2 - 1, offset2 - 1, this.vec2f);
      boolean flag2 = matchesInt(size2 + 1, length2 + 1, capacity2 - 1, offset2 - 1, this.vec2f2);
      if (flag && flag2) {
        this.updateFloat(floatValue, floatValue2, floatValue3, floatValue4, intValue);
        return;
      }

      Vec2f vec2f42 = this.vec2f3;
      Vec2f vec2f5 = null;
      Vec2f vec2f6 = null;
      if (flag) {
        vec2f5 = this.vec2f3.append(floatValue, floatValue2);
        vec2f42 = this.vec2f4;
      }

      if (flag2) {
        vec2f6 = this.vec2f3.append(floatValue3, floatValue4);
        vec2f42 = this.vec2f4;
      }

      Vec2f vec2f7;
      if ((vec2f5 == null || vec2f6 == null)
          && (vec2f7 =
                  createVec2f(this.vec2f, this.vec2f2, vec2f42, size2, length2, size2, offset2))
              != null) {
        if (vec2f5 == null) {
          vec2f5 = vec2f7;
        } else {
          vec2f6 = vec2f7;
        }

        vec2f42 = this.vec2f4;
      }

      Vec2f vec2f8;
      if ((vec2f5 == null || vec2f6 == null)
          && (vec2f8 =
                  createVec2f(
                      this.vec2f, this.vec2f2, vec2f42, capacity2, length2, capacity2, offset2))
              != null) {
        if (vec2f5 == null) {
          vec2f5 = vec2f8;
        } else if (vec2f6 == null) {
          vec2f6 = vec2f8;
        }

        vec2f42 = this.vec2f4;
      }

      Vec2f vec2f9;
      if ((vec2f5 == null || vec2f6 == null)
          && (vec2f9 =
                  createVec2f(this.vec2f, this.vec2f2, vec2f42, size2, offset2, capacity2, offset2))
              != null) {
        if (vec2f5 == null) {
          vec2f5 = vec2f9;
        } else if (vec2f6 == null) {
          vec2f6 = vec2f9;
        }

        vec2f42 = this.vec2f4;
      }

      Vec2f vec2f10;
      if ((vec2f5 == null || vec2f6 == null)
          && (vec2f10 =
                  createVec2f(this.vec2f, this.vec2f2, vec2f42, size2, length2, capacity2, length2))
              != null) {
        if (vec2f5 == null) {
          vec2f5 = vec2f10;
        } else if (vec2f6 == null) {
          vec2f6 = vec2f10;
        }
      }

      if (vec2f5 != null && vec2f6 != null) {
        float y2 = vec2f6.y;
        float x2 = vec2f6.x;
        float y3 = vec2f5.y;
        float x3 = vec2f5.x;
        this.updateFloat(x3, y3, x2, y2, intValue);
        return;
      }
    } else {
      this.updateFloat(floatValue, floatValue2, floatValue3, floatValue4, intValue);
    }
  }

  private static boolean matchesInt(
      int intValue, int intValue2, int intValue3, int intValue4, Vec2f vec2f5) {
    return (vec2f5.x >= intValue
        && vec2f5.x <= intValue3
        && vec2f5.y >= intValue2
        && vec2f5.y <= intValue4);
  }

  private static Vec2f createVec2f(
      Vec2f vec2f5,
      Vec2f vec2f6,
      Vec2f vec2f7,
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4) {
    float x2 = vec2f5.x;
    float y2 = vec2f5.y;
    float x3 = vec2f6.x;
    float y3 = vec2f6.y;
    double doubleValue;
    if ((doubleValue = (x2 - x3) * (intValue2 - intValue4) - (y2 - y3) * (intValue - intValue3))
        == 0.0) {
      return null;
    } else {
      double quotient =
          ((x2 - intValue) * (intValue2 - intValue4) - (y2 - intValue2) * (intValue - intValue3))
              / doubleValue;
      double quotient2 =
          -((x2 - x3) * (y2 - intValue2) - (y2 - y3) * (x2 - intValue)) / doubleValue;
      if (quotient >= 0.0 && quotient <= 1.0 && quotient2 >= 0.0 && quotient2 <= 1.0) {
        float x4 = (float) (x2 + quotient * (x3 - x2));
        float y4 = (float) (y2 + quotient * (y3 - y2));
        vec2f7.x = x4;
        vec2f7.y = y4;
        return vec2f7;
      } else {
        return null;
      }
    }
  }

  public abstract void updateFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4, int intValue);

  public void updateDouble(
      double floatValue,
      double floatValue2,
      double floatValue3,
      double floatValue4,
      double floatValue5,
      double floatValue6,
      ColorSetting colorSetting) {
    float floatValue7 = (float) floatValue;
    float floatValue8 = (float) floatValue2;
    float floatValue9 = (float) floatValue3;
    float floatValue10 = (float) floatValue4;
    float floatValue11 = (float) floatValue5;
    float floatValue12 = (float) floatValue6;
    this.processFloat(
        floatValue7,
        floatValue8,
        floatValue9,
        floatValue10,
        floatValue11,
        floatValue12,
        colorSetting);
  }

  public void applyDouble(
      double floatValue,
      double floatValue2,
      double floatValue3,
      double floatValue4,
      double floatValue5,
      double floatValue6,
      ColorSetting colorSetting) {
    float floatValue7 = (float) floatValue;
    float floatValue8 = (float) floatValue2;
    float floatValue9 = (float) floatValue3;
    float floatValue10 = (float) floatValue4;
    float floatValue11 = (float) floatValue5;
    float floatValue12 = (float) floatValue6;
    this.dispatch(
        floatValue7,
        floatValue8,
        floatValue9,
        floatValue10,
        floatValue11,
        floatValue12,
        colorSetting);
  }

  public void applyDouble(
      double floatValue,
      double floatValue2,
      double floatValue3,
      double floatValue4,
      double floatValue5,
      ColorSetting colorSetting) {
    this.applyFloat(
        (float) floatValue,
        (float) floatValue2,
        (float) floatValue3,
        (float) floatValue4,
        (float) floatValue5,
        colorSetting);
  }

  public void updateDouble(
      double floatValue,
      double floatValue2,
      double floatValue3,
      double floatValue4,
      double floatValue5,
      ColorSetting colorSetting) {
    this.updateFloat(
        (float) floatValue,
        (float) floatValue2,
        (float) floatValue3,
        (float) floatValue4,
        (float) floatValue5,
        colorSetting);
  }

  public final void processFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      ColorSetting colorSetting) {
    int height2 = colorSetting.height;
    this.writeFloat(
        floatValue, floatValue2, floatValue3, floatValue4, floatValue5, floatValue6, height2);
  }

  public abstract void writeFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      int intValue);

  public final void dispatch(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      ColorSetting colorSetting) {
    int height2 = colorSetting.height;
    this.processFloat(
        floatValue, floatValue2, floatValue3, floatValue4, floatValue5, floatValue6, height2);
  }

  public abstract void processFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      int intValue);

  public final void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      ColorSetting colorSetting) {
    int height2 = colorSetting.height;
    this.applyFloat(floatValue, floatValue2, floatValue3, floatValue4, floatValue5, height2);
  }

  public final void updateFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      ColorSetting colorSetting) {
    int height2 = colorSetting.height;
    this.updateFloat(floatValue, floatValue2, floatValue3, floatValue4, floatValue5, height2);
  }

  public abstract void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      int intValue);

  public abstract void updateFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      int intValue);

  public final void dispatch(
      double floatValue,
      double floatValue2,
      double floatValue3,
      double floatValue4,
      double floatValue5,
      double floatValue6,
      ColorSetting colorSetting) {
    float floatValue7 = (float) floatValue;
    float floatValue8 = (float) floatValue2;
    float floatValue9 = (float) floatValue3;
    float floatValue10 = (float) floatValue4;
    float floatValue11 = (float) floatValue5;
    float floatValue12 = (float) floatValue6;
    this.writeFloat(
        floatValue7,
        floatValue8,
        floatValue9,
        floatValue10,
        floatValue11,
        floatValue12,
        colorSetting);
  }

  public final void writeDouble(
      double floatValue,
      double floatValue2,
      double floatValue3,
      double floatValue4,
      double floatValue5,
      double floatValue6,
      PackedColorUtil packedColorUtil) {
    float floatValue7 = (float) floatValue;
    float floatValue8 = (float) floatValue2;
    float floatValue9 = (float) floatValue3;
    float floatValue10 = (float) floatValue4;
    float floatValue11 = (float) floatValue5;
    float floatValue12 = (float) floatValue6;
    this.writeFloat(
        floatValue7,
        floatValue8,
        floatValue9,
        floatValue10,
        floatValue11,
        floatValue12,
        packedColorUtil);
  }

  public abstract void dispatch(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      int intValue);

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
      int intValue) {}

  public abstract void writeFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      ColorSetting colorSetting);

  public abstract void writeFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      PackedColorUtil packedColorUtil);

  public void setInt(int intValue) {
    TesselatorHelper.setInt(intValue);
  }

  public void execute5() {
    this.tesselatorHelper.execute();
  }

  public void applyInt(int size2, int length2, int capacity2, int offset2) {
    this.active = true;
    this.size = size2;
    this.length = length2;
    this.capacity = capacity2;
    this.offset = offset2;
  }

  public void reset3() {
    this.active = false;
  }

  public void writeFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    if (floatValue > floatValue3) {
      floatValue3 = floatValue;
    }

    if (floatValue2 > floatValue4) {
      floatValue4 = floatValue2;
    }

    int intValue = MathHelper.getInt(floatValue);
    int intValue2 = MathHelper.getInt(this.count - floatValue4);
    int intValue3 = MathHelper.getInt(floatValue3 - floatValue);
    int intValue4 = MathHelper.getInt(floatValue4 - floatValue2);
    this.tesselatorHelper.applyInt(intValue, intValue2, intValue3, intValue4);
  }

  private static final int getInt(float floatValue) {
    return MathHelper.getInt(MathHelper.getInt(floatValue * 100.0F) / 100.0F);
  }

  public void processFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    if (floatValue > floatValue3) {
      floatValue3 = floatValue;
    }

    if (floatValue2 > floatValue4) {
      floatValue4 = floatValue2;
    }

    float width2 = this.width;
    if (this.width == 0.0F) {
      width2 = 1.0F;
    }

    int intValue = getInt(floatValue * width2);
    int intValue2 = getInt(floatValue4 * width2);
    int intValue3 = getInt(floatValue3 * width2 - intValue);
    int intValue4 = getInt(intValue2 - floatValue2 * width2);
    int difference = this.count - intValue2;
    this.tesselatorHelper.applyInt(intValue, difference, intValue3, intValue4);
  }

  public void execute3() {
    this.tesselatorHelper.execute15();
  }

  public final void applyFloat(float floatValue, float floatValue2, float floatValue3) {
    this.tesselatorHelper.render(floatValue, floatValue2, floatValue3);
  }

  public final void updateFloat(float floatValue, float floatValue2, float floatValue3) {
    this.tesselatorHelper.draw(floatValue, floatValue2, floatValue3);
  }

  public final void dispatch(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.tesselatorHelper.draw(floatValue, floatValue2, floatValue3, floatValue4);
  }

  public final void applyFloat(float floatValue) {
    this.tesselatorHelper.draw(floatValue);
  }

  public final void onFloat(float floatValue) {
    this.tesselatorHelper.render(floatValue);
  }

  public final void writeFloat(float floatValue) {
    this.tesselatorHelper.applyRenderState(floatValue);
  }

  public final void updateFloat(float floatValue) {
    this.tesselatorHelper.bind(floatValue);
  }

  public final void setFloat2(float float2) {
    this.tesselatorHelper.render3(float2);
  }

  public final void setFloat3(float float3) {
    this.tesselatorHelper.render2(float3);
  }

  public final void execute6() {
    this.tesselatorHelper.applyRenderState();
  }

  public void execute7() {
    this.tesselatorHelper.render3();
  }

  public final void execute8() {
    this.tesselatorHelper.render2();
  }

  public final void execute9() {
    this.tesselatorHelper.reset2();
  }

  public final void execute10() {
    this.tesselatorHelper.reset3();
  }

  public final void execute11() {
    this.tesselatorHelper.reset7();
  }

  public final void execute12() {
    this.tesselatorHelper.reset8();
  }

  public final void execute13() {
    this.tesselatorHelper.reset4();
  }

  public final void execute14() {
    this.tesselatorHelper.reset5();
  }

  public final void execute15() {
    this.tesselatorHelper.reset9();
  }

  public final void execute16() {
    this.tesselatorHelper.reset10();
  }

  public final void execute17() {
    this.tesselatorHelper.reset11();
  }

  public final void execute18() {
    this.tesselatorHelper.reset12();
  }

  public final void execute19() {
    this.tesselatorHelper.execute16();
  }

  public final void execute20() {
    this.tesselatorHelper.execute17();
  }

  public final void execute21() {
    this.tesselatorHelper.reset13();
  }

  public final void execute22() {
    this.tesselatorHelper.reset14();
  }

  public final void execute23() {
    this.tesselatorHelper.reset15();
  }

  public final void execute24() {
    this.tesselatorHelper.reset16();
  }
}
