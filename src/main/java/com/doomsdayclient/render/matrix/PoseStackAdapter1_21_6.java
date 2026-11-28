package com.doomsdayclient.render.matrix;

import com.doomsdayclient.render.pipeline.DrawContextHelper;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.obf.MC_CLASS1B;
import net.minecraft.obf.MC_CLASS3B;
import net.minecraft.obf.MC_CLASS4B;
import net.minecraft.obf.MC_CLASS5B;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSIB;
import net.minecraft.obf.MC_CLASSNB;
import net.minecraft.obf.MC_CLASSSB;
import net.minecraft.obf.MC_CLASSTB;
import net.minecraft.obf.MC_CLASSkB;
import net.minecraft.obf.MC_CLASSlB;
import net.minecraft.obf.MC_CLASSmB;
import net.minecraft.obf.MC_CLASSnB;
import net.minecraft.obf.MC_CLASSoB;
import net.minecraft.obf.MC_CLASSpB;
import net.minecraft.obf.MC_CLASSqB;
import net.minecraft.obf.MC_CLASSsB;
import net.minecraft.obf.MC_CLASStB;
import net.minecraft.obf.MC_CLASSuB;
import net.minecraft.obf.MC_CLASSvB;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector4f;
import org.joml.Vector4fc;

public class PoseStackAdapter1_21_6 extends PoseStackProvider {
  public MC_CLASSkB mckB = MC_CLASSkB.MC_METHODQC();
  public MC_CLASSoB mcoB;
  private final PoseStackOps1_21_5 poseStackOps1_21_5;
  public static MC_CLASSHA mcHA = MC_CLASSHA.MC_METHODBA();
  private static final MC_CLASS1B MC1B =
      MC_CLASSqB.MC_METHODED(new MC_CLASS1B[0])
          .MC_METHODFD("DynamicTransforms", MC_CLASS3B.MC_FIELD0B)
          .MC_METHODFD("Projection", MC_CLASS3B.MC_FIELD0B)
          .MC_METHODGD();
  private static final MC_CLASS1B MC1B2 =
      MC_CLASSqB.MC_METHODED(new MC_CLASS1B[] {MC1B})
          .MC_METHODHD("core/position_tex_color")
          .MC_METHODID("core/position_tex_color")
          .MC_METHODJD("Sampler0")
          .MC_METHODKD(MC_CLASS4B.MC_FIELD$B)
          .MC_METHODLD(MC_CLASSnB.MC_FIELD5B, MC_CLASSlB.MC_FIELD4B)
          .MC_METHODMD(false)
          .MC_METHODND(MC_CLASS5B.MC_FIELD_B)
          .MC_METHODGD();
  private static final MC_CLASS1B MC1B3 =
      MC_CLASSqB.MC_METHODED(new MC_CLASS1B[] {MC1B})
          .MC_METHODHD("core/position_color")
          .MC_METHODID("core/position_color")
          .MC_METHODKD(MC_CLASS4B.MC_FIELD$B)
          .MC_METHODLD(MC_CLASSnB.MC_FIELDAC, MC_CLASSlB.MC_FIELD4B)
          .MC_METHODMD(false)
          .MC_METHODND(MC_CLASS5B.MC_FIELD_B)
          .MC_METHODGD();
  private static final MC_CLASS1B MC1B4 =
      MC_CLASSqB.MC_METHODED(new MC_CLASS1B[] {MC1B})
          .MC_METHODHD("core/position_tex")
          .MC_METHODID("core/position_tex")
          .MC_METHODJD("Sampler0")
          .MC_METHODKD(MC_CLASS4B.MC_FIELD$B)
          .MC_METHODLD(MC_CLASSnB.MC_FIELDBC, MC_CLASSlB.MC_FIELD4B)
          .MC_METHODMD(false)
          .MC_METHODND(MC_CLASS5B.MC_FIELD_B)
          .MC_METHODGD();
  private static final MC_CLASS1B MC1B5 =
      MC_CLASSqB.MC_METHODED(new MC_CLASS1B[] {MC1B})
          .MC_METHODHD("core/position")
          .MC_METHODID("core/position")
          .MC_METHODKD(MC_CLASS4B.MC_FIELD$B)
          .MC_METHODLD(MC_CLASSnB.MC_FIELDCC, MC_CLASSlB.MC_FIELD4B)
          .MC_METHODMD(false)
          .MC_METHODND(MC_CLASS5B.MC_FIELD_B)
          .MC_METHODGD();
  private static final MC_CLASS1B MC1B6 =
      MC_CLASSqB.MC_METHODED(new MC_CLASS1B[] {MC1B})
          .MC_METHODHD("core/position_tex_color")
          .MC_METHODID("core/position_tex_color")
          .MC_METHODJD("Sampler0")
          .MC_METHODKD(MC_CLASS4B.MC_FIELD$B)
          .MC_METHODLD(MC_CLASSnB.MC_FIELD5B, MC_CLASSlB.MC_FIELDDC)
          .MC_METHODND(MC_CLASS5B.MC_FIELD_B)
          .MC_METHODMD(false)
          .MC_METHODGD();
  private static final MC_CLASS1B MC1B7 =
      MC_CLASSqB.MC_METHODED(new MC_CLASS1B[] {MC1B})
          .MC_METHODHD("core/position_color")
          .MC_METHODID("core/position_color")
          .MC_METHODKD(MC_CLASS4B.MC_FIELD$B)
          .MC_METHODLD(MC_CLASSnB.MC_FIELDAC, MC_CLASSlB.MC_FIELDDC)
          .MC_METHODND(MC_CLASS5B.MC_FIELD_B)
          .MC_METHODMD(false)
          .MC_METHODGD();
  private static final MC_CLASS1B MC1B8 =
      MC_CLASSqB.MC_METHODED(new MC_CLASS1B[] {MC1B})
          .MC_METHODHD("core/position_tex")
          .MC_METHODID("core/position_tex")
          .MC_METHODJD("Sampler0")
          .MC_METHODKD(MC_CLASS4B.MC_FIELD$B)
          .MC_METHODLD(MC_CLASSnB.MC_FIELDBC, MC_CLASSlB.MC_FIELDDC)
          .MC_METHODND(MC_CLASS5B.MC_FIELD_B)
          .MC_METHODMD(false)
          .MC_METHODGD();
  private static final MC_CLASS1B MC1B9 =
      MC_CLASSqB.MC_METHODED(new MC_CLASS1B[] {MC1B})
          .MC_METHODHD("core/position")
          .MC_METHODID("core/position")
          .MC_METHODKD(MC_CLASS4B.MC_FIELD$B)
          .MC_METHODLD(MC_CLASSnB.MC_FIELDCC, MC_CLASSlB.MC_FIELDDC)
          .MC_METHODND(MC_CLASS5B.MC_FIELD_B)
          .MC_METHODMD(false)
          .MC_METHODGD();
  public static final MC_CLASSqB MCQ_B;
  public static final Object OBJECT =
      MCQ_B = MC_CLASSqB.MC_METHODED(new MC_CLASS1B[] {MC1B2}).MC_METHODOD("").MC_METHODPD();
  public static final MC_CLASSqB MCQ_B2 =
      MC_CLASSqB.MC_METHODED(new MC_CLASS1B[] {MC1B3}).MC_METHODOD("").MC_METHODPD();
  public static final MC_CLASSqB MCQ_B3 =
      MC_CLASSqB.MC_METHODED(new MC_CLASS1B[] {MC1B4}).MC_METHODOD("").MC_METHODPD();
  public static final MC_CLASSqB MCQ_B4 =
      MC_CLASSqB.MC_METHODED(new MC_CLASS1B[] {MC1B5}).MC_METHODOD("").MC_METHODPD();
  public static final MC_CLASSqB MCQ_B5 =
      MC_CLASSqB.MC_METHODED(new MC_CLASS1B[] {MC1B6}).MC_METHODOD("").MC_METHODPD();
  public static final MC_CLASSqB MCQ_B6 =
      MC_CLASSqB.MC_METHODED(new MC_CLASS1B[] {MC1B7}).MC_METHODOD("").MC_METHODPD();
  public static final MC_CLASSqB MCQ_B7 =
      MC_CLASSqB.MC_METHODED(new MC_CLASS1B[] {MC1B8}).MC_METHODOD("").MC_METHODPD();
  public static final MC_CLASSqB MCQ_B8 =
      MC_CLASSqB.MC_METHODED(new MC_CLASS1B[] {MC1B9}).MC_METHODOD("").MC_METHODPD();
  public static final MC_CLASSqB MCQ_B9 =
      MC_CLASSqB.MC_METHODED(new MC_CLASS1B[] {MC1B6})
          .MC_METHODOD("")
          .MC_METHODLD(MC_CLASSnB.MC_FIELD5B, MC_CLASSlB.MC_FIELDEC)
          .MC_METHODPD();
  public static final MC_CLASSqB MCQ_B10 =
      MC_CLASSqB.MC_METHODED(new MC_CLASS1B[] {MC1B7})
          .MC_METHODOD("")
          .MC_METHODLD(MC_CLASSnB.MC_FIELDAC, MC_CLASSlB.MC_FIELDEC)
          .MC_METHODPD();
  public static final MC_CLASSqB MCQ_B11 =
      MC_CLASSqB.MC_METHODED(new MC_CLASS1B[] {MC1B8})
          .MC_METHODOD("")
          .MC_METHODLD(MC_CLASSnB.MC_FIELDBC, MC_CLASSlB.MC_FIELDEC)
          .MC_METHODPD();
  public static final MC_CLASSqB MCQ_B12 =
      MC_CLASSqB.MC_METHODED(new MC_CLASS1B[] {MC1B9})
          .MC_METHODOD("")
          .MC_METHODLD(MC_CLASSnB.MC_FIELDCC, MC_CLASSlB.MC_FIELDEC)
          .MC_METHODPD();
  public static final MC_CLASSqB MCQ_B13 =
      MC_CLASSqB.MC_METHODED(new MC_CLASS1B[] {MC1B})
          .MC_METHODOD("")
          .MC_METHODHD("core/position_color")
          .MC_METHODID("core/position_color")
          .MC_METHODMD(false)
          .MC_METHODND(MC_CLASS5B.MC_FIELD_B)
          .MC_METHODLD(MC_CLASSnB.MC_FIELDAC, MC_CLASSlB.MC_FIELDFC)
          .MC_METHODKD(MC_CLASS4B.MC_FIELD$B)
          .MC_METHODPD();
  public static final MC_CLASSqB MCQ_B14 =
      MC_CLASSqB.MC_METHODED(new MC_CLASS1B[] {MC1B})
          .MC_METHODOD("")
          .MC_METHODHD("")
          .MC_METHODID("core/position")
          .MC_METHODMD(false)
          .MC_METHODND(MC_CLASS5B.MC_FIELD_B)
          .MC_METHODLD(MC_CLASSnB.MC_FIELDCC, MC_CLASSlB.MC_FIELDFC)
          .MC_METHODPD();
  public MC_CLASSqB mcqB;
  public Vector4f vector4f;

  public PoseStackAdapter1_21_6() {
    this.poseStackOps1_21_5 = new PoseStackOps1_21_5(this.mcoB);
    this.mcqB = MCQ_B2;
    this.vector4f = new Vector4f();
  }

  @Override
  public PoseStackOps createPoseStackOps(Object mode, Object vertexFormat) {
    this.mcoB = this.mckB.MC_METHODRC((MC_CLASSlB) mode, (MC_CLASSmB) vertexFormat);
    if (mode == MC_CLASSlB.MC_FIELDDC) {
      if (vertexFormat == MC_CLASSnB.MC_FIELD5B) {
        this.mcqB = MCQ_B5;
      } else if (vertexFormat == MC_CLASSnB.MC_FIELDAC) {
        this.mcqB = MCQ_B6;
      } else if (vertexFormat == MC_CLASSnB.MC_FIELDBC) {
        this.mcqB = MCQ_B7;
      } else if (vertexFormat == MC_CLASSnB.MC_FIELDCC) {
        this.mcqB = MCQ_B8;
      } else {
        this.mcqB = MCQ_B6;
      }
    } else if (mode == MC_CLASSlB.MC_FIELD4B) {
      if (vertexFormat == MC_CLASSnB.MC_FIELDCC) {
        this.mcqB = MCQ_B4;
      } else if (vertexFormat == MC_CLASSnB.MC_FIELDAC) {
        this.mcqB = MCQ_B2;
      } else if (vertexFormat == MC_CLASSnB.MC_FIELD5B) {
        this.mcqB = MCQ_B;
      } else if (vertexFormat == MC_CLASSnB.MC_FIELDBC) {
        this.mcqB = MCQ_B3;
      } else {
        this.mcqB = MCQ_B2;
      }
    } else if (mode == MC_CLASSlB.MC_FIELDFC) {
      if (vertexFormat == MC_CLASSnB.MC_FIELDAC) {
        this.mcqB = MCQ_B13;
      } else {
        this.mcqB = MCQ_B14;
      }
    } else if (mode == MC_CLASSlB.MC_FIELDEC) {
      if (vertexFormat == MC_CLASSnB.MC_FIELD5B) {
        this.mcqB = MCQ_B9;
      } else {
        if (vertexFormat != MC_CLASSnB.MC_FIELDAC && vertexFormat == MC_CLASSnB.MC_FIELDBC) {
          this.mcqB = MCQ_B11;
        } else if (vertexFormat != MC_CLASSnB.MC_FIELDAC && vertexFormat == MC_CLASSnB.MC_FIELDCC) {
          this.mcqB = MCQ_B12;
        } else {
          this.mcqB = MCQ_B10;
        }
      }
    }

    this.poseStackOps1_21_5.setObject(this.mcoB);
    return this.poseStackOps1_21_5;
  }

  @Override
  public void execute() {
    MC_CLASSpB meshData;
    if ((meshData = this.mcoB.MC_METHODVC()) != null) {
      this.setMcpB(meshData);
    }
  }

  @Override
  public void update() {
    MC_CLASSpB meshData;
    if ((meshData = this.mcoB.MC_METHODVC()) != null) {
      this.setMcpB(meshData);
    }
  }

  public Object createObject(
      Object matrix4fc, Object vector4fc, Object vector3fc, Object matrix4fc2) {
    return MC_CLASSSB.MC_METHODsB()
        .MC_METHODtB(
            (Matrix4fc) matrix4fc,
            (Vector4fc) vector4fc,
            (Vector3fc) vector3fc,
            (Matrix4fc) matrix4fc2,
            1.0F);
  }

  public void setMcpB(MC_CLASSpB mcpB) {
    float[] floatArray = DrawContextHelper.getFloatArray();
    this.vector4f.x = floatArray[0];
    this.vector4f.y = floatArray[1];
    this.vector4f.z = floatArray[2];
    this.vector4f.w = floatArray[3];
    MC_CLASSqB mcqB2 = this.mcqB;

    try {
      Vector3f vector3f = new Vector3f();
      Matrix4f matrix4f = new Matrix4f();
      MC_CLASSIB gpuBufferSlice =
          (MC_CLASSIB)
              this.createObject(MC_CLASSSB.MC_METHODWC(), this.vector4f, vector3f, matrix4f);
      MC_CLASSTB gpuBuffer = mcqB2.MC_METHODZC().MC_METHODbC(mcpB.MC_METHODaC());
      MC_CLASSTB buffer;
      MC_CLASStB indexType;
      if (mcpB.MC_METHODcC() == null) {
        MC_CLASSsB sequentialBuffer;
        buffer =
            (sequentialBuffer = MC_CLASSSB.MC_METHODfC(mcpB.MC_METHODdC().MC_METHODeC()))
                .MC_METHODhC(mcpB.MC_METHODdC().MC_METHODgC());
        indexType = sequentialBuffer.MC_METHODiC();
      } else {
        buffer = mcqB2.MC_METHODZC().MC_METHODjC(mcpB.MC_METHODcC());
        indexType = mcpB.MC_METHODdC().MC_METHODkC();
      }

      MC_CLASSNB mainRenderTarget = mcHA.MC_METHODNB();
      MC_CLASSuB renderPass;
      (renderPass =
              MC_CLASSSB
                  .MC_METHOD_B()
                  .MC_METHODLC()
                  .MC_METHODlC(
                      UnsafeMemory.directBufferUtil,
                      mainRenderTarget.MC_METHODPB(),
                      OptionalInt.empty(),
                      mainRenderTarget.MC_FIELD2B ? mainRenderTarget.MC_METHODQB() : null,
                      OptionalDouble.empty()))
          .MC_METHODmC(mcqB2);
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
      renderPass.MC_METHODyC(0, 0, mcpB.MC_METHODdC().MC_METHODgC(), 1);
      renderPass.MC_METHODzC();
    } catch (Throwable exception) {
      if (mcpB != null) {
        try {
          mcpB.MC_METHOD1C();
        } catch (Throwable exception2) {
          exception.addSuppressed(exception2);
        }
      }

      throw exception;
    }

    if (mcpB != null) {
      mcpB.MC_METHOD1C();
    }
  }

  @Override
  public Object createObject() {
    return MCQ_B13;
  }

  @Override
  public Object getObject() {
    return MCQ_B2;
  }

  @Override
  public Object computeObject() {
    return MCQ_B14;
  }

  @Override
  public Object buildObject() {
    return MCQ_B;
  }

  @Override
  public Object readObject() {
    return MCQ_B3;
  }

  @Override
  public Object getObject2() {
    return MCQ_B10;
  }

  @Override
  public Object getObject3() {
    return MCQ_B11;
  }

  @Override
  public Object getObject4() {
    return MCQ_B9;
  }

  @Override
  public void tick() {}
}
