package com.doomsdayclient.render.matrix;

import com.doomsdayclient.render.pipeline.DrawContextHelper;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASSQA;
import net.minecraft.obf.MC_CLASSRA;
import net.minecraft.obf.MC_CLASSSA;
import net.minecraft.obf.MC_CLASSTA;
import net.minecraft.obf.MC_CLASSVA;
import net.minecraft.obf.MC_CLASSWA;
import net.minecraft.obf.MC_CLASSXA;
import net.minecraft.obf.MC_CLASSYA;
import net.minecraft.obf.MC_CLASSZA;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSbA;
import net.minecraft.obf.MC_CLASScA;
import net.minecraft.obf.MC_CLASSdA;
import net.minecraft.obf.MC_CLASSeA;
import net.minecraft.obf.MC_CLASSgA;
import net.minecraft.obf.MC_CLASShA;
import net.minecraft.obf.MC_CLASSlA;
import net.minecraft.obf.MC_CLASSmA;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector4f;
import org.joml.Vector4fc;

public class PoseStack1_21_11 extends PoseStackProvider {
  public MC_CLASSPA mcPA = MC_CLASSPA.MC_METHODSA();
  public MC_CLASSQA mcQA;
  private final PoseStackOps1_21_5 poseStackOps1_21_5;
  public static MC_CLASSNA mcNA = MC_CLASSNA.MC_METHODEA();
  private static final MC_CLASSRA MC_RA =
      MC_CLASSSA
          .MC_METHODFA(new MC_CLASSRA[0])
          .MC_METHODGA("DynamicTransforms", MC_CLASSVA.MC_FIELDDA)
          .MC_METHODGA("Projection", MC_CLASSVA.MC_FIELDDA)
          .MC_METHODHA();
  private static final MC_CLASSRA MC_RA2 =
      MC_CLASSSA
          .MC_METHODFA(new MC_CLASSRA[] {MC_RA})
          .MC_METHODIA("core/position_tex_color")
          .MC_METHODJA("core/position_tex_color")
          .MC_METHODKA("Sampler0")
          .MC_METHODLA(MC_CLASSWA.MC_FIELDEA)
          .MC_METHODMA(MC_CLASSYA.MC_FIELDFA, MC_CLASSZA.MC_FIELDGA)
          .MC_METHODNA(false)
          .MC_METHODOA(MC_CLASSaA.MC_FIELDHA)
          .MC_METHODHA();
  private static final MC_CLASSRA MC_RA3 =
      MC_CLASSSA
          .MC_METHODFA(new MC_CLASSRA[] {MC_RA})
          .MC_METHODIA("core/position_color")
          .MC_METHODJA("core/position_color")
          .MC_METHODLA(MC_CLASSWA.MC_FIELDEA)
          .MC_METHODMA(MC_CLASSYA.MC_FIELDIA, MC_CLASSZA.MC_FIELDGA)
          .MC_METHODNA(false)
          .MC_METHODOA(MC_CLASSaA.MC_FIELDHA)
          .MC_METHODHA();
  private static final MC_CLASSRA MC_RA4 =
      MC_CLASSSA
          .MC_METHODFA(new MC_CLASSRA[] {MC_RA})
          .MC_METHODIA("core/position_tex")
          .MC_METHODJA("core/position_tex")
          .MC_METHODKA("Sampler0")
          .MC_METHODLA(MC_CLASSWA.MC_FIELDEA)
          .MC_METHODMA(MC_CLASSYA.MC_FIELDJA, MC_CLASSZA.MC_FIELDGA)
          .MC_METHODNA(false)
          .MC_METHODOA(MC_CLASSaA.MC_FIELDHA)
          .MC_METHODHA();
  private static final MC_CLASSRA MC_RA5 =
      MC_CLASSSA
          .MC_METHODFA(new MC_CLASSRA[] {MC_RA})
          .MC_METHODIA("core/position")
          .MC_METHODJA("core/position")
          .MC_METHODLA(MC_CLASSWA.MC_FIELDEA)
          .MC_METHODMA(MC_CLASSYA.MC_FIELDKA, MC_CLASSZA.MC_FIELDGA)
          .MC_METHODNA(false)
          .MC_METHODOA(MC_CLASSaA.MC_FIELDHA)
          .MC_METHODHA();
  private static final MC_CLASSRA MC_RA6 =
      MC_CLASSSA
          .MC_METHODFA(new MC_CLASSRA[] {MC_RA})
          .MC_METHODIA("core/position_tex_color")
          .MC_METHODJA("core/position_tex_color")
          .MC_METHODKA("Sampler0")
          .MC_METHODLA(MC_CLASSWA.MC_FIELDEA)
          .MC_METHODMA(MC_CLASSYA.MC_FIELDFA, MC_CLASSZA.MC_FIELDLA)
          .MC_METHODOA(MC_CLASSaA.MC_FIELDHA)
          .MC_METHODNA(false)
          .MC_METHODHA();
  private static final MC_CLASSRA MC_RA7 =
      MC_CLASSSA
          .MC_METHODFA(new MC_CLASSRA[] {MC_RA})
          .MC_METHODIA("core/position_color")
          .MC_METHODJA("core/position_color")
          .MC_METHODLA(MC_CLASSWA.MC_FIELDEA)
          .MC_METHODMA(MC_CLASSYA.MC_FIELDIA, MC_CLASSZA.MC_FIELDLA)
          .MC_METHODOA(MC_CLASSaA.MC_FIELDHA)
          .MC_METHODNA(false)
          .MC_METHODHA();
  private static final MC_CLASSRA MC_RA8 =
      MC_CLASSSA
          .MC_METHODFA(new MC_CLASSRA[] {MC_RA})
          .MC_METHODIA("core/position_tex")
          .MC_METHODJA("core/position_tex")
          .MC_METHODKA("Sampler0")
          .MC_METHODLA(MC_CLASSWA.MC_FIELDEA)
          .MC_METHODMA(MC_CLASSYA.MC_FIELDJA, MC_CLASSZA.MC_FIELDLA)
          .MC_METHODOA(MC_CLASSaA.MC_FIELDHA)
          .MC_METHODNA(false)
          .MC_METHODHA();
  private static final MC_CLASSRA MC_RA9 =
      MC_CLASSSA
          .MC_METHODFA(new MC_CLASSRA[] {MC_RA})
          .MC_METHODIA("core/position")
          .MC_METHODJA("core/position")
          .MC_METHODLA(MC_CLASSWA.MC_FIELDEA)
          .MC_METHODMA(MC_CLASSYA.MC_FIELDKA, MC_CLASSZA.MC_FIELDLA)
          .MC_METHODOA(MC_CLASSaA.MC_FIELDHA)
          .MC_METHODNA(false)
          .MC_METHODHA();
  public static final MC_CLASSSA MC_SA;
  public static final Object OBJECT =
      MC_SA = MC_CLASSSA.MC_METHODFA(new MC_CLASSRA[] {MC_RA2}).MC_METHODPA("").MC_METHODQA();
  public static final MC_CLASSSA MC_SA2 =
      MC_CLASSSA.MC_METHODFA(new MC_CLASSRA[] {MC_RA3}).MC_METHODPA("").MC_METHODQA();
  public static final MC_CLASSSA MC_SA3 =
      MC_CLASSSA.MC_METHODFA(new MC_CLASSRA[] {MC_RA4}).MC_METHODPA("").MC_METHODQA();
  public static final MC_CLASSSA MC_SA4 =
      MC_CLASSSA.MC_METHODFA(new MC_CLASSRA[] {MC_RA5}).MC_METHODPA("").MC_METHODQA();
  public static final MC_CLASSSA MC_SA5 =
      MC_CLASSSA.MC_METHODFA(new MC_CLASSRA[] {MC_RA6}).MC_METHODPA("").MC_METHODQA();
  public static final MC_CLASSSA MC_SA6 =
      MC_CLASSSA.MC_METHODFA(new MC_CLASSRA[] {MC_RA7}).MC_METHODPA("").MC_METHODQA();
  public static final MC_CLASSSA MC_SA7 =
      MC_CLASSSA.MC_METHODFA(new MC_CLASSRA[] {MC_RA8}).MC_METHODPA("").MC_METHODQA();
  public static final MC_CLASSSA MC_SA8 =
      MC_CLASSSA.MC_METHODFA(new MC_CLASSRA[] {MC_RA9}).MC_METHODPA("").MC_METHODQA();
  public static final MC_CLASSSA MC_SA9 =
      MC_CLASSSA
          .MC_METHODFA(new MC_CLASSRA[] {MC_RA6})
          .MC_METHODPA("")
          .MC_METHODMA(MC_CLASSYA.MC_FIELDFA, MC_CLASSZA.MC_FIELDMA)
          .MC_METHODQA();
  public static final MC_CLASSSA MC_SA10 =
      MC_CLASSSA
          .MC_METHODFA(new MC_CLASSRA[] {MC_RA7})
          .MC_METHODPA("")
          .MC_METHODMA(MC_CLASSYA.MC_FIELDIA, MC_CLASSZA.MC_FIELDMA)
          .MC_METHODQA();
  public static final MC_CLASSSA MC_SA11 =
      MC_CLASSSA
          .MC_METHODFA(new MC_CLASSRA[] {MC_RA8})
          .MC_METHODPA("")
          .MC_METHODMA(MC_CLASSYA.MC_FIELDJA, MC_CLASSZA.MC_FIELDMA)
          .MC_METHODQA();
  public static final MC_CLASSSA MC_SA12 =
      MC_CLASSSA
          .MC_METHODFA(new MC_CLASSRA[] {MC_RA9})
          .MC_METHODPA("")
          .MC_METHODMA(MC_CLASSYA.MC_FIELDKA, MC_CLASSZA.MC_FIELDMA)
          .MC_METHODQA();
  public static final MC_CLASSSA MC_SA13 =
      MC_CLASSSA
          .MC_METHODFA(new MC_CLASSRA[] {MC_RA})
          .MC_METHODPA("")
          .MC_METHODIA("core/position_color")
          .MC_METHODJA("core/position_color")
          .MC_METHODNA(false)
          .MC_METHODOA(MC_CLASSaA.MC_FIELDHA)
          .MC_METHODMA(MC_CLASSYA.MC_FIELDIA, MC_CLASSZA.MC_FIELDNA)
          .MC_METHODLA(MC_CLASSWA.MC_FIELDEA)
          .MC_METHODQA();
  public static final MC_CLASSSA MC_SA14 =
      MC_CLASSSA
          .MC_METHODFA(new MC_CLASSRA[] {MC_RA})
          .MC_METHODPA("")
          .MC_METHODIA("")
          .MC_METHODJA("core/position")
          .MC_METHODNA(false)
          .MC_METHODOA(MC_CLASSaA.MC_FIELDHA)
          .MC_METHODMA(MC_CLASSYA.MC_FIELDKA, MC_CLASSZA.MC_FIELDNA)
          .MC_METHODQA();
  public MC_CLASSSA mcSA;
  public Vector4f vector4f;

  public PoseStack1_21_11() {
    this.poseStackOps1_21_5 = new PoseStackOps1_21_5(this.mcQA);
    this.mcSA = MC_SA2;
    this.vector4f = new Vector4f();
  }

  @Override
  public PoseStackOps createPoseStackOps(Object mode, Object vertexFormat) {
    this.mcQA = this.mcPA.MC_METHODTA((MC_CLASSZA) mode, (MC_CLASSXA) vertexFormat);
    if (mode == MC_CLASSZA.MC_FIELDLA) {
      if (vertexFormat == MC_CLASSYA.MC_FIELDFA) {
        this.mcSA = MC_SA5;
      } else if (vertexFormat == MC_CLASSYA.MC_FIELDIA) {
        this.mcSA = MC_SA6;
      } else if (vertexFormat == MC_CLASSYA.MC_FIELDJA) {
        this.mcSA = MC_SA7;
      } else if (vertexFormat == MC_CLASSYA.MC_FIELDKA) {
        this.mcSA = MC_SA8;
      } else {
        this.mcSA = MC_SA6;
      }
    } else if (mode == MC_CLASSZA.MC_FIELDGA) {
      if (vertexFormat == MC_CLASSYA.MC_FIELDKA) {
        this.mcSA = MC_SA4;
      } else if (vertexFormat == MC_CLASSYA.MC_FIELDIA) {
        this.mcSA = MC_SA2;
      } else if (vertexFormat == MC_CLASSYA.MC_FIELDFA) {
        this.mcSA = MC_SA;
      } else if (vertexFormat == MC_CLASSYA.MC_FIELDJA) {
        this.mcSA = MC_SA3;
      } else {
        this.mcSA = MC_SA2;
      }
    } else if (mode == MC_CLASSZA.MC_FIELDNA) {
      if (vertexFormat == MC_CLASSYA.MC_FIELDIA) {
        this.mcSA = MC_SA13;
      } else {
        this.mcSA = MC_SA14;
      }
    } else if (mode == MC_CLASSZA.MC_FIELDMA) {
      if (vertexFormat == MC_CLASSYA.MC_FIELDFA) {
        this.mcSA = MC_SA9;
      } else {
        if (vertexFormat != MC_CLASSYA.MC_FIELDIA && vertexFormat == MC_CLASSYA.MC_FIELDJA) {
          this.mcSA = MC_SA11;
        } else if (vertexFormat != MC_CLASSYA.MC_FIELDIA && vertexFormat == MC_CLASSYA.MC_FIELDKA) {
          this.mcSA = MC_SA12;
        } else {
          this.mcSA = MC_SA10;
        }
      }
    }

    this.poseStackOps1_21_5.setObject(this.mcQA);
    return this.poseStackOps1_21_5;
  }

  @Override
  public void execute() {
    MC_CLASSbA meshData;
    if ((meshData = this.mcQA.MC_METHODUA()) != null) {
      this.setMcbA(meshData);
    }
  }

  @Override
  public void update() {
    MC_CLASSbA meshData;
    if ((meshData = this.mcQA.MC_METHODUA()) != null) {
      this.setMcbA(meshData);
    }
  }

  public Object createObject(
      Object matrix4fc, Object vector4fc, Object vector3fc, Object matrix4fc2) {
    return MC_CLASScA.MC_METHODdB()
        .MC_METHODeB(
            (Matrix4fc) matrix4fc,
            (Vector4fc) vector4fc,
            (Vector3fc) vector3fc,
            (Matrix4fc) matrix4fc2);
  }

  public void setMcbA(MC_CLASSbA mcbA) {
    float[] floatArray = DrawContextHelper.getFloatArray();
    this.vector4f.x = floatArray[0];
    this.vector4f.y = floatArray[1];
    this.vector4f.z = floatArray[2];
    this.vector4f.w = floatArray[3];
    MC_CLASSSA mcSA2 = this.mcSA;

    try {
      Vector3f vector3f = new Vector3f();
      Matrix4f matrix4f = new Matrix4f();
      MC_CLASSdA gpuBufferSlice =
          (MC_CLASSdA)
              this.createObject(MC_CLASScA.MC_METHODVA(), this.vector4f, vector3f, matrix4f);
      MC_CLASSeA gpuBuffer = mcSA2.MC_METHODWA().MC_METHODYA(mcbA.MC_METHODXA());
      MC_CLASSeA buffer;
      MC_CLASShA indexType;
      if (mcbA.MC_METHODZA() == null) {
        MC_CLASSgA sequentialBuffer;
        buffer =
            (sequentialBuffer = MC_CLASScA.MC_METHODcA(mcbA.MC_METHODaA().MC_METHODbA()))
                .MC_METHODeA(mcbA.MC_METHODaA().MC_METHODdA());
        indexType = sequentialBuffer.MC_METHODfA();
      } else {
        buffer = mcSA2.MC_METHODWA().MC_METHODgA(mcbA.MC_METHODZA());
        indexType = mcbA.MC_METHODaA().MC_METHODhA();
      }

      MC_CLASSTA mainRenderTarget = mcNA.MC_METHODRA();
      MC_CLASSlA renderPass;
      (renderPass =
              MC_CLASScA.MC_METHODiA()
                  .MC_METHODjA()
                  .MC_METHODmA(
                      UnsafeMemory.directBufferUtil,
                      mainRenderTarget.MC_METHODkA(),
                      OptionalInt.empty(),
                      mainRenderTarget.MC_FIELDOA ? mainRenderTarget.MC_METHODlA() : null,
                      OptionalDouble.empty()))
          .MC_METHODnA(mcSA2);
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
      MC_CLASSXA vertexFormat;
      if ((vertexFormat = mcSA2.MC_METHODWA()) == MC_CLASSYA.MC_FIELDJA
          || vertexFormat == MC_CLASSYA.MC_FIELDFA) {
        DrawContextHelper.updateObject(renderPass);
      }

      renderPass.MC_METHODyA(buffer, indexType);
      renderPass.MC_METHODzA(0, 0, mcbA.MC_METHODaA().MC_METHODdA(), 1);
      renderPass.MC_METHOD1A();
    } catch (Throwable exception) {
      if (mcbA != null) {
        try {
          mcbA.MC_METHOD2A();
        } catch (Throwable exception2) {
          exception.addSuppressed(exception2);
        }
      }

      throw exception;
    }

    if (mcbA != null) {
      mcbA.MC_METHOD2A();
    }
  }

  @Override
  public Object createObject() {
    return MC_SA13;
  }

  @Override
  public Object getObject() {
    return MC_SA2;
  }

  @Override
  public Object computeObject() {
    return MC_SA14;
  }

  @Override
  public Object buildObject() {
    return MC_SA;
  }

  @Override
  public Object readObject() {
    return MC_SA3;
  }

  @Override
  public Object getObject2() {
    return MC_SA10;
  }

  @Override
  public Object getObject3() {
    return MC_SA11;
  }

  @Override
  public Object getObject4() {
    return MC_SA9;
  }

  @Override
  public void tick() {}
}
