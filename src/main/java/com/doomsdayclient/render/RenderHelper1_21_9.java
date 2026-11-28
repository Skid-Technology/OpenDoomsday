package com.doomsdayclient.render;

import com.doomsdayclient.render.pipeline.DrawContextHelper;
import com.doomsdayclient.render.pipeline.RenderPipelinePass26_1;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.obf.MC_CLASS2A;
import net.minecraft.obf.MC_CLASS3A;
import net.minecraft.obf.MC_CLASS4A;
import net.minecraft.obf.MC_CLASS6A;
import net.minecraft.obf.MC_CLASS7A;
import net.minecraft.obf.MC_CLASS8A;
import net.minecraft.obf.MC_CLASS9A;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSgA;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

public class RenderHelper1_21_9 extends RenderPipelinePass26_1 {
  public RenderHelper1_21_9(
      TesselatorHelper tesselatorHelper2, GlStateGuard1_15 glStateGuard1_152) {
    super(tesselatorHelper2, glStateGuard1_152);
  }

  public void applyMc2A(MC_CLASS2A meshData, MC_CLASS3A renderPipeline) {
    MC_CLASSMA instance = MC_CLASSMA.MC_METHODCA();

    try {
      Vector3f vector3f = new Vector3f();
      Matrix4f matrix4f = new Matrix4f();
      MC_CLASSKA gpuBufferSlice =
          (MC_CLASSKA)
              DrawContextHelper.computeObject(
                  MC_CLASSJA.MC_METHOD2A(),
                  new Vector4f(1.0F, 1.0F, 1.0F, 1.0F),
                  vector3f,
                  matrix4f);
      MC_CLASS4A gpuBuffer = renderPipeline.MC_METHOD5A().MC_METHOD7A(meshData.MC_METHOD6A());
      MC_CLASS4A buffer;
      MC_CLASS7A indexType;
      if (meshData.MC_METHOD8A() == null) {
        MC_CLASS6A sequentialBuffer;
        buffer =
            (sequentialBuffer = MC_CLASSJA.MC_METHOD$A(meshData.MC_METHOD9A().MC_METHOD0A()))
                .MC_METHODAB(meshData.MC_METHOD9A().MC_METHOD_A());
        indexType = sequentialBuffer.MC_METHODBB();
      } else {
        buffer = renderPipeline.MC_METHOD5A().MC_METHODCB(meshData.MC_METHOD8A());
        indexType = meshData.MC_METHOD9A().MC_METHODDB();
      }

      MC_CLASSgA mainRenderTarget = instance.MC_METHODyB();
      {
        MC_CLASS8A renderPass =
            MC_CLASSJA.MC_METHODeA()
                .MC_METHODqA()
                .MC_METHODEB(
                    UnsafeMemory.directBufferUtil,
                    mainRenderTarget.MC_METHODXB(),
                    OptionalInt.empty(),
                    mainRenderTarget.MC_FIELDUA ? mainRenderTarget.MC_METHODYB() : null,
                    OptionalDouble.empty());

        try {
          renderPass.MC_METHODFB(renderPipeline);
          MC_CLASS9A scissorStateForRenderTypeDraws;
          if ((scissorStateForRenderTypeDraws = MC_CLASSJA.MC_METHODJB()).MC_METHODKB()) {
            renderPass.MC_METHODPB(
                scissorStateForRenderTypeDraws.MC_METHODLB(),
                scissorStateForRenderTypeDraws.MC_METHODMB(),
                scissorStateForRenderTypeDraws.MC_METHODNB(),
                scissorStateForRenderTypeDraws.MC_METHODOB());
          }

          MC_CLASSJA.MC_METHODGB(renderPass);
          renderPass.MC_METHODHB("DynamicTransforms", gpuBufferSlice);
          renderPass.MC_METHODIB(0, gpuBuffer);
          renderPass.MC_METHODQB(buffer, indexType);
          renderPass.MC_METHODRB(0, 0, meshData.MC_METHOD9A().MC_METHOD_A(), 1);
        } finally {
          if (renderPass != null) {
            renderPass.MC_METHODSB();
          }
        }
      }
    } catch (Throwable exception) {
      if (meshData != null) {
        try {
          meshData.MC_METHODTB();
        } catch (Throwable exception2) {
          exception.addSuppressed(exception2);
        }
      }

      throw exception;
    }

    if (meshData != null) {
      meshData.MC_METHODTB();
    }
  }
}
