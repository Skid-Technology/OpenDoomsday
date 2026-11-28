package com.doomsdayclient.render;

import com.doomsdayclient.render.pipeline.DrawContextHelper;
import com.doomsdayclient.render.pipeline.RenderPipelinePass26_1;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSSA;
import net.minecraft.obf.MC_CLASSTA;
import net.minecraft.obf.MC_CLASSbA;
import net.minecraft.obf.MC_CLASScA;
import net.minecraft.obf.MC_CLASSdA;
import net.minecraft.obf.MC_CLASSeA;
import net.minecraft.obf.MC_CLASSgA;
import net.minecraft.obf.MC_CLASShA;
import net.minecraft.obf.MC_CLASSlA;
import net.minecraft.obf.MC_CLASSmA;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

public class RenderHelper1_21_11 extends RenderPipelinePass26_1 {
  public RenderHelper1_21_11(
      TesselatorHelper tesselatorHelper2, GlStateGuard1_15 glStateGuard1_152) {
    super(tesselatorHelper2, glStateGuard1_152);
  }

  public void applyMcbA(MC_CLASSbA meshData, MC_CLASSSA renderPipeline) {
    MC_CLASSNA instance = MC_CLASSNA.MC_METHODEA();

    try {
      Vector3f vector3f = new Vector3f();
      Matrix4f matrix4f = new Matrix4f();
      MC_CLASSdA gpuBufferSlice =
          (MC_CLASSdA)
              DrawContextHelper.computeObject(
                  MC_CLASScA.MC_METHODVA(),
                  new Vector4f(1.0F, 1.0F, 1.0F, 1.0F),
                  vector3f,
                  matrix4f);
      MC_CLASSeA gpuBuffer = renderPipeline.MC_METHODWA().MC_METHODYA(meshData.MC_METHODXA());
      MC_CLASSeA buffer;
      MC_CLASShA indexType;
      if (meshData.MC_METHODZA() == null) {
        MC_CLASSgA sequentialBuffer;
        buffer =
            (sequentialBuffer = MC_CLASScA.MC_METHODcA(meshData.MC_METHODaA().MC_METHODbA()))
                .MC_METHODeA(meshData.MC_METHODaA().MC_METHODdA());
        indexType = sequentialBuffer.MC_METHODfA();
      } else {
        buffer = renderPipeline.MC_METHODWA().MC_METHODgA(meshData.MC_METHODZA());
        indexType = meshData.MC_METHODaA().MC_METHODhA();
      }

      MC_CLASSTA mainRenderTarget = instance.MC_METHODRA();
      {
        MC_CLASSlA renderPass =
            MC_CLASScA.MC_METHODiA()
                .MC_METHODjA()
                .MC_METHODmA(
                    UnsafeMemory.directBufferUtil,
                    mainRenderTarget.MC_METHODkA(),
                    OptionalInt.empty(),
                    mainRenderTarget.MC_FIELDOA ? mainRenderTarget.MC_METHODlA() : null,
                    OptionalDouble.empty());

        try {
          renderPass.MC_METHODnA(renderPipeline);
          MC_CLASSmA scissorStateForRenderTypeDraws;
          if ((scissorStateForRenderTypeDraws = MC_CLASScA.MC_METHODoA()).MC_METHODpA()) {
            renderPass.MC_METHODuA(
                scissorStateForRenderTypeDraws.MC_METHODqA(),
                scissorStateForRenderTypeDraws.MC_METHODrA(),
                scissorStateForRenderTypeDraws.MC_METHODsA(),
                scissorStateForRenderTypeDraws.MC_METHODtA());
          }

          MC_CLASScA.MC_METHODvA(renderPass);
          renderPass.MC_METHODwA("DynamicTransforms", gpuBufferSlice);
          renderPass.MC_METHODxA(0, gpuBuffer);
          renderPass.MC_METHODyA(buffer, indexType);
          renderPass.MC_METHODzA(0, 0, meshData.MC_METHODaA().MC_METHODdA(), 1);
        } finally {
          if (renderPass != null) {
            renderPass.MC_METHOD1A();
          }
        }
      }
    } catch (Throwable exception) {
      if (meshData != null) {
        try {
          meshData.MC_METHOD2A();
        } catch (Throwable exception2) {
          exception.addSuppressed(exception2);
        }
      }

      throw exception;
    }

    if (meshData != null) {
      meshData.MC_METHOD2A();
    }
  }
}
