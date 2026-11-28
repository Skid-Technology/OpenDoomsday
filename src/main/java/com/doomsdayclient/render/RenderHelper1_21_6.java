package com.doomsdayclient.render;

import com.doomsdayclient.render.pipeline.DrawContextHelper;
import com.doomsdayclient.render.pipeline.RenderPipelinePass26_1;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSIB;
import net.minecraft.obf.MC_CLASSNB;
import net.minecraft.obf.MC_CLASSSB;
import net.minecraft.obf.MC_CLASSTB;
import net.minecraft.obf.MC_CLASSpB;
import net.minecraft.obf.MC_CLASSqB;
import net.minecraft.obf.MC_CLASSsB;
import net.minecraft.obf.MC_CLASStB;
import net.minecraft.obf.MC_CLASSuB;
import net.minecraft.obf.MC_CLASSvB;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

public class RenderHelper1_21_6 extends RenderPipelinePass26_1 {
  public RenderHelper1_21_6(
      TesselatorHelper tesselatorHelper2, GlStateGuard1_15 glStateGuard1_152) {
    super(tesselatorHelper2, glStateGuard1_152);
  }

  public void applyMcpB(MC_CLASSpB meshData, MC_CLASSqB renderPipeline) {
    MC_CLASSHA instance = MC_CLASSHA.MC_METHODBA();

    try {
      Vector3f vector3f = new Vector3f();
      Matrix4f matrix4f = new Matrix4f();
      MC_CLASSIB gpuBufferSlice =
          (MC_CLASSIB)
              DrawContextHelper.computeObject(
                  MC_CLASSSB.MC_METHODWC(),
                  new Vector4f(1.0F, 1.0F, 1.0F, 1.0F),
                  vector3f,
                  matrix4f);
      MC_CLASSTB gpuBuffer = renderPipeline.MC_METHODZC().MC_METHODbC(meshData.MC_METHODaC());
      MC_CLASSTB buffer;
      MC_CLASStB indexType;
      if (meshData.MC_METHODcC() == null) {
        MC_CLASSsB sequentialBuffer;
        buffer =
            (sequentialBuffer = MC_CLASSSB.MC_METHODfC(meshData.MC_METHODdC().MC_METHODeC()))
                .MC_METHODhC(meshData.MC_METHODdC().MC_METHODgC());
        indexType = sequentialBuffer.MC_METHODiC();
      } else {
        buffer = renderPipeline.MC_METHODZC().MC_METHODjC(meshData.MC_METHODcC());
        indexType = meshData.MC_METHODdC().MC_METHODkC();
      }

      MC_CLASSNB mainRenderTarget = instance.MC_METHODNB();
      {
        MC_CLASSuB renderPass =
            MC_CLASSSB
                .MC_METHOD_B()
                .MC_METHODLC()
                .MC_METHODlC(
                    UnsafeMemory.directBufferUtil,
                    mainRenderTarget.MC_METHODPB(),
                    OptionalInt.empty(),
                    mainRenderTarget.MC_FIELD2B ? mainRenderTarget.MC_METHODQB() : null,
                    OptionalDouble.empty());

        try {
          renderPass.MC_METHODmC(renderPipeline);
          MC_CLASSvB scissorStateForRenderTypeDraws;
          if ((scissorStateForRenderTypeDraws = MC_CLASSSB.MC_METHODqC()).MC_METHODrC()) {
            renderPass.MC_METHODwC(
                scissorStateForRenderTypeDraws.MC_METHODsC(),
                scissorStateForRenderTypeDraws.MC_METHODtC(),
                scissorStateForRenderTypeDraws.MC_METHODuC(),
                scissorStateForRenderTypeDraws.MC_METHODvC());
          }

          MC_CLASSSB.MC_METHODnC(renderPass);
          renderPass.MC_METHODoC("DynamicTransforms", gpuBufferSlice);
          renderPass.MC_METHODpC(0, gpuBuffer);
          renderPass.MC_METHODxC(buffer, indexType);
          renderPass.MC_METHODyC(0, 0, meshData.MC_METHODdC().MC_METHODgC(), 1);
        } finally {
          if (renderPass != null) {
            renderPass.MC_METHODzC();
          }
        }
      }
    } catch (Throwable exception) {
      if (meshData != null) {
        try {
          meshData.MC_METHOD1C();
        } catch (Throwable exception2) {
          exception.addSuppressed(exception2);
        }
      }

      throw exception;
    }

    if (meshData != null) {
      meshData.MC_METHOD1C();
    }
  }
}
