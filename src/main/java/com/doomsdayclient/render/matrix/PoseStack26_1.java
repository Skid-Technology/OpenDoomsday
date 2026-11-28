package com.doomsdayclient.render.matrix;

import com.doomsdayclient.render.pipeline.DrawContextHelper;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.obf.MC_CLASSBB;
import net.minecraft.obf.MC_CLASSCB;
import net.minecraft.obf.MC_CLASSDB;
import net.minecraft.obf.MC_CLASSEB;
import net.minecraft.obf.MC_CLASSGB;
import net.minecraft.obf.MC_CLASSJB;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSRA;
import net.minecraft.obf.MC_CLASSTB;
import net.minecraft.obf.MC_CLASSYB;
import net.minecraft.obf.MC_CLASSaB;
import net.minecraft.obf.MC_CLASSbB;
import net.minecraft.obf.MC_CLASScB;
import net.minecraft.obf.MC_CLASSdB;
import net.minecraft.obf.MC_CLASSeB;
import net.minecraft.obf.MC_CLASSoA;
import net.minecraft.obf.MC_CLASSqA;
import net.minecraft.obf.MC_CLASStA;
import net.minecraft.obf.MC_CLASSuA;
import net.minecraft.obf.MC_CLASSvA;
import net.minecraft.obf.MC_CLASSwA;
import net.minecraft.obf.MC_CLASSxA;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector4f;
import org.joml.Vector4fc;

public class PoseStack26_1 extends PoseStackProvider {
  public MC_CLASSBB mcBB = MC_CLASSBB.MC_METHODAB();
  public MC_CLASSEB mcEB;
  private final PoseStackOps1_21_5 poseStackOps1_21_5;
  public static MC_CLASSbB mcbB = new MC_CLASSbB(MC_CLASScB.MC_FIELDvA, false);
  public static MC_CLASSMA mcMA = MC_CLASSMA.MC_METHODHA();
  private static final MC_CLASSYB MC_YB =
      MC_CLASSwA.MC_METHODJC(new MC_CLASSYB[0])
          .MC_METHODTC("DynamicTransforms", MC_CLASSdB.MC_FIELDwA)
          .MC_METHODTC("Projection", MC_CLASSdB.MC_FIELDwA)
          .MC_METHODUC();
  private static final MC_CLASSYB MC_YB2 =
      MC_CLASSwA.MC_METHODJC(new MC_CLASSYB[] {MC_YB})
          .MC_METHODLC("core/position_tex_color")
          .MC_METHODMC("core/position_tex_color")
          .MC_METHODNC("Sampler0")
          .MC_METHODOC(new MC_CLASSaB(MC_CLASSeB.MC_FIELDxA))
          .MC_METHODQC(MC_CLASSDB.MC_FIELDgA, MC_CLASStA.MC_FIELDKA)
          .MC_METHODPC(false)
          .MC_METHODVC(mcbB)
          .MC_METHODUC();
  private static final MC_CLASSYB MC_YB3 =
      MC_CLASSwA.MC_METHODJC(new MC_CLASSYB[] {MC_YB})
          .MC_METHODLC("core/position_color")
          .MC_METHODMC("core/position_color")
          .MC_METHODOC(new MC_CLASSaB(MC_CLASSeB.MC_FIELDxA))
          .MC_METHODQC(MC_CLASSDB.MC_FIELDyA, MC_CLASStA.MC_FIELDKA)
          .MC_METHODPC(false)
          .MC_METHODVC(mcbB)
          .MC_METHODUC();
  private static final MC_CLASSYB MC_YB4 =
      MC_CLASSwA.MC_METHODJC(new MC_CLASSYB[] {MC_YB})
          .MC_METHODLC("core/position_tex")
          .MC_METHODMC("core/position_tex")
          .MC_METHODNC("Sampler0")
          .MC_METHODOC(new MC_CLASSaB(MC_CLASSeB.MC_FIELDxA))
          .MC_METHODQC(MC_CLASSDB.MC_FIELDzA, MC_CLASStA.MC_FIELDKA)
          .MC_METHODPC(false)
          .MC_METHODVC(mcbB)
          .MC_METHODUC();
  private static final MC_CLASSYB MC_YB5 =
      MC_CLASSwA.MC_METHODJC(new MC_CLASSYB[] {MC_YB})
          .MC_METHODLC("core/position")
          .MC_METHODMC("core/position")
          .MC_METHODOC(new MC_CLASSaB(MC_CLASSeB.MC_FIELDxA))
          .MC_METHODQC(MC_CLASSDB.MC_FIELD1A, MC_CLASStA.MC_FIELDKA)
          .MC_METHODPC(false)
          .MC_METHODVC(mcbB)
          .MC_METHODUC();
  private static final MC_CLASSYB MC_YB6 =
      MC_CLASSwA.MC_METHODJC(new MC_CLASSYB[] {MC_YB})
          .MC_METHODLC("core/position_tex_color")
          .MC_METHODMC("core/position_tex_color")
          .MC_METHODNC("Sampler0")
          .MC_METHODOC(new MC_CLASSaB(MC_CLASSeB.MC_FIELDxA))
          .MC_METHODQC(MC_CLASSDB.MC_FIELDgA, MC_CLASStA.MC_FIELD2A)
          .MC_METHODVC(mcbB)
          .MC_METHODPC(false)
          .MC_METHODUC();
  private static final MC_CLASSYB MC_YB7 =
      MC_CLASSwA.MC_METHODJC(new MC_CLASSYB[] {MC_YB})
          .MC_METHODLC("core/position_color")
          .MC_METHODMC("core/position_color")
          .MC_METHODOC(new MC_CLASSaB(MC_CLASSeB.MC_FIELDxA))
          .MC_METHODQC(MC_CLASSDB.MC_FIELDyA, MC_CLASStA.MC_FIELD2A)
          .MC_METHODVC(mcbB)
          .MC_METHODPC(false)
          .MC_METHODUC();
  private static final MC_CLASSYB MC_YB8 =
      MC_CLASSwA.MC_METHODJC(new MC_CLASSYB[] {MC_YB})
          .MC_METHODLC("core/position_tex")
          .MC_METHODMC("core/position_tex")
          .MC_METHODNC("Sampler0")
          .MC_METHODOC(new MC_CLASSaB(MC_CLASSeB.MC_FIELDxA))
          .MC_METHODQC(MC_CLASSDB.MC_FIELDzA, MC_CLASStA.MC_FIELD2A)
          .MC_METHODVC(mcbB)
          .MC_METHODPC(false)
          .MC_METHODUC();
  private static final MC_CLASSYB MC_YB9 =
      MC_CLASSwA.MC_METHODJC(new MC_CLASSYB[] {MC_YB})
          .MC_METHODLC("core/position")
          .MC_METHODMC("core/position")
          .MC_METHODOC(new MC_CLASSaB(MC_CLASSeB.MC_FIELDxA))
          .MC_METHODQC(MC_CLASSDB.MC_FIELD1A, MC_CLASStA.MC_FIELD2A)
          .MC_METHODVC(mcbB)
          .MC_METHODPC(false)
          .MC_METHODUC();
  public static final MC_CLASSwA MCW_A;
  public static final Object OBJECT =
      MCW_A = MC_CLASSwA.MC_METHODJC(new MC_CLASSYB[] {MC_YB2}).MC_METHODKC("").MC_METHODRC();
  public static final MC_CLASSwA MCW_A2 =
      MC_CLASSwA.MC_METHODJC(new MC_CLASSYB[] {MC_YB3}).MC_METHODKC("").MC_METHODRC();
  public static final MC_CLASSwA MCW_A3 =
      MC_CLASSwA.MC_METHODJC(new MC_CLASSYB[] {MC_YB4}).MC_METHODKC("").MC_METHODRC();
  public static final MC_CLASSwA MCW_A4 =
      MC_CLASSwA.MC_METHODJC(new MC_CLASSYB[] {MC_YB5}).MC_METHODKC("").MC_METHODRC();
  public static final MC_CLASSwA MCW_A5 =
      MC_CLASSwA.MC_METHODJC(new MC_CLASSYB[] {MC_YB6}).MC_METHODKC("").MC_METHODRC();
  public static final MC_CLASSwA MCW_A6 =
      MC_CLASSwA.MC_METHODJC(new MC_CLASSYB[] {MC_YB7}).MC_METHODKC("").MC_METHODRC();
  public static final MC_CLASSwA MCW_A7 =
      MC_CLASSwA.MC_METHODJC(new MC_CLASSYB[] {MC_YB8}).MC_METHODKC("").MC_METHODRC();
  public static final MC_CLASSwA MCW_A8 =
      MC_CLASSwA.MC_METHODJC(new MC_CLASSYB[] {MC_YB9}).MC_METHODKC("").MC_METHODRC();
  public static final MC_CLASSwA MCW_A9 =
      MC_CLASSwA.MC_METHODJC(new MC_CLASSYB[] {MC_YB6})
          .MC_METHODKC("")
          .MC_METHODQC(MC_CLASSDB.MC_FIELDgA, MC_CLASStA.MC_FIELDtA)
          .MC_METHODRC();
  public static final MC_CLASSwA MCW_A10 =
      MC_CLASSwA.MC_METHODJC(new MC_CLASSYB[] {MC_YB7})
          .MC_METHODKC("")
          .MC_METHODQC(MC_CLASSDB.MC_FIELDyA, MC_CLASStA.MC_FIELDtA)
          .MC_METHODRC();
  public static final MC_CLASSwA MCW_A11 =
      MC_CLASSwA.MC_METHODJC(new MC_CLASSYB[] {MC_YB8})
          .MC_METHODKC("")
          .MC_METHODQC(MC_CLASSDB.MC_FIELDzA, MC_CLASStA.MC_FIELDtA)
          .MC_METHODRC();
  public static final MC_CLASSwA MCW_A12 =
      MC_CLASSwA.MC_METHODJC(new MC_CLASSYB[] {MC_YB9})
          .MC_METHODKC("")
          .MC_METHODQC(MC_CLASSDB.MC_FIELD1A, MC_CLASStA.MC_FIELDtA)
          .MC_METHODRC();
  public static final MC_CLASSwA MCW_A13 =
      MC_CLASSwA.MC_METHODJC(new MC_CLASSYB[] {MC_YB})
          .MC_METHODKC("")
          .MC_METHODLC("core/position_color")
          .MC_METHODMC("core/position_color")
          .MC_METHODPC(false)
          .MC_METHODVC(mcbB)
          .MC_METHODQC(MC_CLASSDB.MC_FIELDyA, MC_CLASStA.MC_FIELD3A)
          .MC_METHODOC(new MC_CLASSaB(MC_CLASSeB.MC_FIELDxA))
          .MC_METHODRC();
  public static final MC_CLASSwA MCW_A14 =
      MC_CLASSwA.MC_METHODJC(new MC_CLASSYB[] {MC_YB})
          .MC_METHODKC("")
          .MC_METHODLC("")
          .MC_METHODMC("core/position")
          .MC_METHODPC(false)
          .MC_METHODVC(mcbB)
          .MC_METHODQC(MC_CLASSDB.MC_FIELD1A, MC_CLASStA.MC_FIELD3A)
          .MC_METHODRC();
  public MC_CLASSwA mcwA;
  public Vector4f vector4f;

  public PoseStack26_1() {
    this.poseStackOps1_21_5 = new PoseStackOps1_21_5(this.mcEB);
    this.mcwA = MCW_A2;
    this.vector4f = new Vector4f();
  }

  @Override
  public PoseStackOps createPoseStackOps(Object mode, Object vertexFormat) {
    this.mcEB = this.mcBB.MC_METHODBB((MC_CLASStA) mode, (MC_CLASSCB) vertexFormat);
    if (mode == MC_CLASStA.MC_FIELD2A) {
      if (vertexFormat == MC_CLASSDB.MC_FIELDgA) {
        this.mcwA = MCW_A5;
      } else if (vertexFormat == MC_CLASSDB.MC_FIELDyA) {
        this.mcwA = MCW_A6;
      } else if (vertexFormat == MC_CLASSDB.MC_FIELDzA) {
        this.mcwA = MCW_A7;
      } else if (vertexFormat == MC_CLASSDB.MC_FIELD1A) {
        this.mcwA = MCW_A8;
      } else {
        this.mcwA = MCW_A6;
      }
    } else if (mode == MC_CLASStA.MC_FIELDKA) {
      if (vertexFormat == MC_CLASSDB.MC_FIELD1A) {
        this.mcwA = MCW_A4;
      } else if (vertexFormat == MC_CLASSDB.MC_FIELDyA) {
        this.mcwA = MCW_A2;
      } else if (vertexFormat == MC_CLASSDB.MC_FIELDgA) {
        this.mcwA = MCW_A;
      } else if (vertexFormat == MC_CLASSDB.MC_FIELDzA) {
        this.mcwA = MCW_A3;
      } else {
        this.mcwA = MCW_A2;
      }
    } else if (mode == MC_CLASStA.MC_FIELD3A) {
      if (vertexFormat == MC_CLASSDB.MC_FIELDyA) {
        this.mcwA = MCW_A13;
      } else {
        this.mcwA = MCW_A14;
      }
    } else if (mode == MC_CLASStA.MC_FIELDtA) {
      if (vertexFormat == MC_CLASSDB.MC_FIELDgA) {
        this.mcwA = MCW_A9;
      } else {
        if (vertexFormat != MC_CLASSDB.MC_FIELDyA && vertexFormat == MC_CLASSDB.MC_FIELDzA) {
          this.mcwA = MCW_A11;
        } else if (vertexFormat != MC_CLASSDB.MC_FIELDyA && vertexFormat == MC_CLASSDB.MC_FIELD1A) {
          this.mcwA = MCW_A12;
        } else {
          this.mcwA = MCW_A10;
        }
      }
    }

    this.poseStackOps1_21_5.setObject(this.mcEB);
    return this.poseStackOps1_21_5;
  }

  @Override
  public void execute() {
    MC_CLASSGB meshData;
    if ((meshData = this.mcEB.MC_METHODpB()) != null) {
      this.setMcGB(meshData);
    }
  }

  @Override
  public void update() {
    MC_CLASSGB meshData;
    if ((meshData = this.mcEB.MC_METHODpB()) != null) {
      this.setMcGB(meshData);
    }
  }

  public void setMcGB(MC_CLASSGB mcGB) {
    float[] floatArray = DrawContextHelper.getFloatArray();
    this.vector4f.x = floatArray[0];
    this.vector4f.y = floatArray[1];
    this.vector4f.z = floatArray[2];
    this.vector4f.w = floatArray[3];
    MC_CLASSwA mcwA2 = this.mcwA;

    try {
      Vector3f vector3f = new Vector3f();
      Matrix4f matrix4f = new Matrix4f();
      MC_CLASSJB gpuBufferSlice =
          (MC_CLASSJB)
              this.createObject(MC_CLASSoA.MC_METHODdA(), this.vector4f, vector3f, matrix4f);
      MC_CLASSqA gpuBuffer = mcwA2.MC_METHODGB().MC_METHODIB(mcGB.MC_METHODHB());
      MC_CLASSqA buffer;
      MC_CLASSxA indexType;
      if (mcGB.MC_METHODqB() == null) {
        MC_CLASSuA sequentialBuffer;
        buffer =
            (sequentialBuffer = MC_CLASSoA.MC_METHODeA(mcGB.MC_METHODJB().MC_METHODrB()))
                .MC_METHODfA(mcGB.MC_METHODJB().MC_METHODKB());
        indexType = sequentialBuffer.MC_METHODmA();
      } else {
        buffer = mcwA2.MC_METHODGB().MC_METHODsB(mcGB.MC_METHODqB());
        indexType = mcGB.MC_METHODJB().MC_METHODtB();
      }

      MC_CLASSRA mainRenderTarget = mcMA.MC_METHODJA();
      MC_CLASSvA renderPass;
      (renderPass =
              MC_CLASSoA.MC_METHODWA()
                  .MC_METHODXA()
                  .MC_METHODhA(
                      UnsafeMemory.directBufferUtil,
                      mainRenderTarget.MC_METHODIA(),
                      OptionalInt.empty(),
                      mainRenderTarget.MC_FIELDLA ? mainRenderTarget.MC_METHODgA() : null,
                      OptionalDouble.empty()))
          .MC_METHODiA(mcwA2);
      MC_CLASSTB scissorStateForRenderTypeDraws;
      if ((scissorStateForRenderTypeDraws = MC_CLASSoA.MC_METHODuB()).MC_METHODvB()) {
        renderPass.MC_METHODPB(
            scissorStateForRenderTypeDraws.MC_METHODwB(),
            scissorStateForRenderTypeDraws.MC_METHODxB(),
            scissorStateForRenderTypeDraws.MC_METHODyB(),
            scissorStateForRenderTypeDraws.MC_METHODzB());
      }

      MC_CLASSoA.MC_METHODjA(renderPass);
      renderPass.MC_METHODOB("DynamicTransforms", gpuBufferSlice);
      renderPass.MC_METHODlA(0, gpuBuffer);
      MC_CLASSCB vertexFormat;
      if ((vertexFormat = mcwA2.MC_METHODGB()) == MC_CLASSDB.MC_FIELDzA
          || vertexFormat == MC_CLASSDB.MC_FIELDgA) {
        DrawContextHelper.updateObject(renderPass);
      }

      renderPass.MC_METHODnA(buffer, indexType);
      renderPass.MC_METHODoA(0, 0, mcGB.MC_METHODJB().MC_METHODKB(), 1);
      renderPass.MC_METHODpA();
    } catch (Throwable exception) {
      if (mcGB != null) {
        try {
          mcGB.MC_METHODRB();
        } catch (Throwable exception2) {
          exception.addSuppressed(exception2);
        }
      }

      throw exception;
    }

    if (mcGB != null) {
      mcGB.MC_METHODRB();
    }
  }

  @Override
  public void tick() {}

  public Object createObject(
      Object matrix4fc, Object vector4fc, Object vector3fc, Object matrix4fc2) {
    return MC_CLASSoA.MC_METHODLB()
        .MC_METHODMB(
            (Matrix4fc) matrix4fc,
            (Vector4fc) vector4fc,
            (Vector3fc) vector3fc,
            (Matrix4fc) matrix4fc2);
  }

  @Override
  public Object createObject() {
    return MCW_A13;
  }

  @Override
  public Object getObject() {
    return MCW_A2;
  }

  @Override
  public Object computeObject() {
    return MCW_A14;
  }

  @Override
  public Object buildObject() {
    return MCW_A;
  }

  @Override
  public Object readObject() {
    return MCW_A3;
  }

  @Override
  public Object getObject2() {
    return MCW_A10;
  }

  @Override
  public Object getObject3() {
    return MCW_A11;
  }

  @Override
  public Object getObject4() {
    return MCW_A9;
  }
}
