package com.doomsdayclient.render.matrix;

import com.doomsdayclient.render.pipeline.DrawContextHelper;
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
import net.minecraft.obf.MC_CLASSBB;
import net.minecraft.obf.MC_CLASSDB;
import net.minecraft.obf.MC_CLASSEB;
import net.minecraft.obf.MC_CLASSFB;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSgA;
import net.minecraft.obf.MC_CLASSvA;
import net.minecraft.obf.MC_CLASSwA;
import net.minecraft.obf.MC_CLASSxA;
import net.minecraft.obf.MC_CLASSyA;
import net.minecraft.obf.MC_CLASSzA;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector4f;
import org.joml.Vector4fc;

public class PoseStack1_21_6 extends PoseStackProvider {
  public MC_CLASSvA mcvA = MC_CLASSvA.MC_METHODvA();
  public MC_CLASSzA mczA;
  private final PoseStackOps1_21_5 poseStackOps1_21_5;
  public static MC_CLASSMA mcMA = MC_CLASSMA.MC_METHODCA();
  private static final MC_CLASSBB MC_BB =
      MC_CLASS3A.MC_METHODmB(new MC_CLASSBB[0])
          .MC_METHODnB("DynamicTransforms", MC_CLASSDB.MC_FIELDdA)
          .MC_METHODnB("Projection", MC_CLASSDB.MC_FIELDdA)
          .MC_METHODoB();
  private static final MC_CLASSBB MC_BB2 =
      MC_CLASS3A.MC_METHODmB(new MC_CLASSBB[] {MC_BB})
          .MC_METHODpB("core/position_tex_color")
          .MC_METHODqB("core/position_tex_color")
          .MC_METHODrB("Sampler0")
          .MC_METHODsB(MC_CLASSEB.MC_FIELDeA)
          .MC_METHODtB(MC_CLASSyA.MC_FIELDXA, MC_CLASSwA.MC_FIELDWA)
          .MC_METHODuB(false)
          .MC_METHODvB(MC_CLASSFB.MC_FIELDfA)
          .MC_METHODoB();
  private static final MC_CLASSBB MC_BB3 =
      MC_CLASS3A.MC_METHODmB(new MC_CLASSBB[] {MC_BB})
          .MC_METHODpB("core/position_color")
          .MC_METHODqB("core/position_color")
          .MC_METHODsB(MC_CLASSEB.MC_FIELDeA)
          .MC_METHODtB(MC_CLASSyA.MC_FIELDgA, MC_CLASSwA.MC_FIELDWA)
          .MC_METHODuB(false)
          .MC_METHODvB(MC_CLASSFB.MC_FIELDfA)
          .MC_METHODoB();
  private static final MC_CLASSBB MC_BB4 =
      MC_CLASS3A.MC_METHODmB(new MC_CLASSBB[] {MC_BB})
          .MC_METHODpB("core/position_tex")
          .MC_METHODqB("core/position_tex")
          .MC_METHODrB("Sampler0")
          .MC_METHODsB(MC_CLASSEB.MC_FIELDeA)
          .MC_METHODtB(MC_CLASSyA.MC_FIELDhA, MC_CLASSwA.MC_FIELDWA)
          .MC_METHODuB(false)
          .MC_METHODvB(MC_CLASSFB.MC_FIELDfA)
          .MC_METHODoB();
  private static final MC_CLASSBB MC_BB5 =
      MC_CLASS3A.MC_METHODmB(new MC_CLASSBB[] {MC_BB})
          .MC_METHODpB("core/position")
          .MC_METHODqB("core/position")
          .MC_METHODsB(MC_CLASSEB.MC_FIELDeA)
          .MC_METHODtB(MC_CLASSyA.MC_FIELDiA, MC_CLASSwA.MC_FIELDWA)
          .MC_METHODuB(false)
          .MC_METHODvB(MC_CLASSFB.MC_FIELDfA)
          .MC_METHODoB();
  private static final MC_CLASSBB MC_BB6 =
      MC_CLASS3A.MC_METHODmB(new MC_CLASSBB[] {MC_BB})
          .MC_METHODpB("core/position_tex_color")
          .MC_METHODqB("core/position_tex_color")
          .MC_METHODrB("Sampler0")
          .MC_METHODsB(MC_CLASSEB.MC_FIELDeA)
          .MC_METHODtB(MC_CLASSyA.MC_FIELDXA, MC_CLASSwA.MC_FIELDjA)
          .MC_METHODvB(MC_CLASSFB.MC_FIELDfA)
          .MC_METHODuB(false)
          .MC_METHODoB();
  private static final MC_CLASSBB MC_BB7 =
      MC_CLASS3A.MC_METHODmB(new MC_CLASSBB[] {MC_BB})
          .MC_METHODpB("core/position_color")
          .MC_METHODqB("core/position_color")
          .MC_METHODsB(MC_CLASSEB.MC_FIELDeA)
          .MC_METHODtB(MC_CLASSyA.MC_FIELDgA, MC_CLASSwA.MC_FIELDjA)
          .MC_METHODvB(MC_CLASSFB.MC_FIELDfA)
          .MC_METHODuB(false)
          .MC_METHODoB();
  private static final MC_CLASSBB MC_BB8 =
      MC_CLASS3A.MC_METHODmB(new MC_CLASSBB[] {MC_BB})
          .MC_METHODpB("core/position_tex")
          .MC_METHODqB("core/position_tex")
          .MC_METHODrB("Sampler0")
          .MC_METHODsB(MC_CLASSEB.MC_FIELDeA)
          .MC_METHODtB(MC_CLASSyA.MC_FIELDhA, MC_CLASSwA.MC_FIELDjA)
          .MC_METHODvB(MC_CLASSFB.MC_FIELDfA)
          .MC_METHODuB(false)
          .MC_METHODoB();
  private static final MC_CLASSBB MC_BB9 =
      MC_CLASS3A.MC_METHODmB(new MC_CLASSBB[] {MC_BB})
          .MC_METHODpB("core/position")
          .MC_METHODqB("core/position")
          .MC_METHODsB(MC_CLASSEB.MC_FIELDeA)
          .MC_METHODtB(MC_CLASSyA.MC_FIELDiA, MC_CLASSwA.MC_FIELDjA)
          .MC_METHODvB(MC_CLASSFB.MC_FIELDfA)
          .MC_METHODuB(false)
          .MC_METHODoB();
  public static final MC_CLASS3A MC3A;
  public static final Object OBJECT =
      MC3A = MC_CLASS3A.MC_METHODmB(new MC_CLASSBB[] {MC_BB2}).MC_METHODwB("").MC_METHODxB();
  public static final MC_CLASS3A MC3A2 =
      MC_CLASS3A.MC_METHODmB(new MC_CLASSBB[] {MC_BB3}).MC_METHODwB("").MC_METHODxB();
  public static final MC_CLASS3A MC3A3 =
      MC_CLASS3A.MC_METHODmB(new MC_CLASSBB[] {MC_BB4}).MC_METHODwB("").MC_METHODxB();
  public static final MC_CLASS3A MC3A4 =
      MC_CLASS3A.MC_METHODmB(new MC_CLASSBB[] {MC_BB5}).MC_METHODwB("").MC_METHODxB();
  public static final MC_CLASS3A MC3A5 =
      MC_CLASS3A.MC_METHODmB(new MC_CLASSBB[] {MC_BB6}).MC_METHODwB("").MC_METHODxB();
  public static final MC_CLASS3A MC3A6 =
      MC_CLASS3A.MC_METHODmB(new MC_CLASSBB[] {MC_BB7}).MC_METHODwB("").MC_METHODxB();
  public static final MC_CLASS3A MC3A7 =
      MC_CLASS3A.MC_METHODmB(new MC_CLASSBB[] {MC_BB8}).MC_METHODwB("").MC_METHODxB();
  public static final MC_CLASS3A MC3A8 =
      MC_CLASS3A.MC_METHODmB(new MC_CLASSBB[] {MC_BB9}).MC_METHODwB("").MC_METHODxB();
  public static final MC_CLASS3A MC3A9 =
      MC_CLASS3A.MC_METHODmB(new MC_CLASSBB[] {MC_BB6})
          .MC_METHODwB("")
          .MC_METHODtB(MC_CLASSyA.MC_FIELDXA, MC_CLASSwA.MC_FIELDkA)
          .MC_METHODxB();
  public static final MC_CLASS3A MC3A10 =
      MC_CLASS3A.MC_METHODmB(new MC_CLASSBB[] {MC_BB7})
          .MC_METHODwB("")
          .MC_METHODtB(MC_CLASSyA.MC_FIELDgA, MC_CLASSwA.MC_FIELDkA)
          .MC_METHODxB();
  public static final MC_CLASS3A MC3A11 =
      MC_CLASS3A.MC_METHODmB(new MC_CLASSBB[] {MC_BB8})
          .MC_METHODwB("")
          .MC_METHODtB(MC_CLASSyA.MC_FIELDhA, MC_CLASSwA.MC_FIELDkA)
          .MC_METHODxB();
  public static final MC_CLASS3A MC3A12 =
      MC_CLASS3A.MC_METHODmB(new MC_CLASSBB[] {MC_BB9})
          .MC_METHODwB("")
          .MC_METHODtB(MC_CLASSyA.MC_FIELDiA, MC_CLASSwA.MC_FIELDkA)
          .MC_METHODxB();
  public static final MC_CLASS3A MC3A13 =
      MC_CLASS3A.MC_METHODmB(new MC_CLASSBB[] {MC_BB})
          .MC_METHODwB("")
          .MC_METHODpB("core/position_color")
          .MC_METHODqB("core/position_color")
          .MC_METHODuB(false)
          .MC_METHODvB(MC_CLASSFB.MC_FIELDfA)
          .MC_METHODtB(MC_CLASSyA.MC_FIELDgA, MC_CLASSwA.MC_FIELDlA)
          .MC_METHODsB(MC_CLASSEB.MC_FIELDeA)
          .MC_METHODxB();
  public static final MC_CLASS3A MC3A14 =
      MC_CLASS3A.MC_METHODmB(new MC_CLASSBB[] {MC_BB})
          .MC_METHODwB("")
          .MC_METHODpB("")
          .MC_METHODqB("core/position")
          .MC_METHODuB(false)
          .MC_METHODvB(MC_CLASSFB.MC_FIELDfA)
          .MC_METHODtB(MC_CLASSyA.MC_FIELDiA, MC_CLASSwA.MC_FIELDlA)
          .MC_METHODxB();
  public MC_CLASS3A mc3A;
  public Vector4f vector4f;

  public PoseStack1_21_6() {
    this.poseStackOps1_21_5 = new PoseStackOps1_21_5(this.mczA);
    this.mc3A = MC3A2;
    this.vector4f = new Vector4f();
  }

  @Override
  public PoseStackOps createPoseStackOps(Object mode, Object vertexFormat) {
    this.mczA = this.mcvA.MC_METHODwA((MC_CLASSwA) mode, (MC_CLASSxA) vertexFormat);
    if (mode == MC_CLASSwA.MC_FIELDjA) {
      if (vertexFormat == MC_CLASSyA.MC_FIELDXA) {
        this.mc3A = MC3A5;
      } else if (vertexFormat == MC_CLASSyA.MC_FIELDgA) {
        this.mc3A = MC3A6;
      } else if (vertexFormat == MC_CLASSyA.MC_FIELDhA) {
        this.mc3A = MC3A7;
      } else if (vertexFormat == MC_CLASSyA.MC_FIELDiA) {
        this.mc3A = MC3A8;
      } else {
        this.mc3A = MC3A6;
      }
    } else if (mode == MC_CLASSwA.MC_FIELDWA) {
      if (vertexFormat == MC_CLASSyA.MC_FIELDiA) {
        this.mc3A = MC3A4;
      } else if (vertexFormat == MC_CLASSyA.MC_FIELDgA) {
        this.mc3A = MC3A2;
      } else if (vertexFormat == MC_CLASSyA.MC_FIELDXA) {
        this.mc3A = MC3A;
      } else if (vertexFormat == MC_CLASSyA.MC_FIELDhA) {
        this.mc3A = MC3A3;
      } else {
        this.mc3A = MC3A2;
      }
    } else if (mode == MC_CLASSwA.MC_FIELDlA) {
      if (vertexFormat == MC_CLASSyA.MC_FIELDgA) {
        this.mc3A = MC3A13;
      } else {
        this.mc3A = MC3A14;
      }
    } else if (mode == MC_CLASSwA.MC_FIELDkA) {
      if (vertexFormat == MC_CLASSyA.MC_FIELDXA) {
        this.mc3A = MC3A9;
      } else {
        if (vertexFormat != MC_CLASSyA.MC_FIELDgA && vertexFormat == MC_CLASSyA.MC_FIELDhA) {
          this.mc3A = MC3A11;
        } else if (vertexFormat != MC_CLASSyA.MC_FIELDgA && vertexFormat == MC_CLASSyA.MC_FIELDiA) {
          this.mc3A = MC3A12;
        } else {
          this.mc3A = MC3A10;
        }
      }
    }

    this.poseStackOps1_21_5.setObject(this.mczA);
    return this.poseStackOps1_21_5;
  }

  @Override
  public void execute() {
    MC_CLASS2A meshData;
    if ((meshData = this.mczA.MC_METHOD1A()) != null) {
      this.setMc2A(meshData);
    }
  }

  @Override
  public void update() {
    MC_CLASS2A meshData;
    if ((meshData = this.mczA.MC_METHOD1A()) != null) {
      this.setMc2A(meshData);
    }
  }

  public Object createObject(
      Object matrix4fc, Object vector4fc, Object vector3fc, Object matrix4fc2) {
    return MC_CLASSJA
        .MC_METHODAA()
        .MC_METHODBA(
            (Matrix4fc) matrix4fc,
            (Vector4fc) vector4fc,
            (Vector3fc) vector3fc,
            (Matrix4fc) matrix4fc2,
            1.0F);
  }

  public void setMc2A(MC_CLASS2A mc2A) {
    float[] floatArray = DrawContextHelper.getFloatArray();
    this.vector4f.x = floatArray[0];
    this.vector4f.y = floatArray[1];
    this.vector4f.z = floatArray[2];
    this.vector4f.w = floatArray[3];
    MC_CLASS3A mc3A2 = this.mc3A;

    try {
      Vector3f vector3f = new Vector3f();
      Matrix4f matrix4f = new Matrix4f();
      MC_CLASSKA gpuBufferSlice =
          (MC_CLASSKA)
              this.createObject(MC_CLASSJA.MC_METHOD2A(), this.vector4f, vector3f, matrix4f);
      MC_CLASS4A gpuBuffer = mc3A2.MC_METHOD5A().MC_METHOD7A(mc2A.MC_METHOD6A());
      MC_CLASS4A buffer;
      MC_CLASS7A indexType;
      if (mc2A.MC_METHOD8A() == null) {
        MC_CLASS6A sequentialBuffer;
        buffer =
            (sequentialBuffer = MC_CLASSJA.MC_METHOD$A(mc2A.MC_METHOD9A().MC_METHOD0A()))
                .MC_METHODAB(mc2A.MC_METHOD9A().MC_METHOD_A());
        indexType = sequentialBuffer.MC_METHODBB();
      } else {
        buffer = mc3A2.MC_METHOD5A().MC_METHODCB(mc2A.MC_METHOD8A());
        indexType = mc2A.MC_METHOD9A().MC_METHODDB();
      }

      MC_CLASSgA mainRenderTarget = mcMA.MC_METHODyB();
      MC_CLASS8A renderPass;
      (renderPass =
              MC_CLASSJA.MC_METHODeA()
                  .MC_METHODqA()
                  .MC_METHODEB(
                      UnsafeMemory.directBufferUtil,
                      mainRenderTarget.MC_METHODXB(),
                      OptionalInt.empty(),
                      mainRenderTarget.MC_FIELDUA ? mainRenderTarget.MC_METHODYB() : null,
                      OptionalDouble.empty()))
          .MC_METHODFB(mc3A2);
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
      renderPass.MC_METHODRB(0, 0, mc2A.MC_METHOD9A().MC_METHOD_A(), 1);
      renderPass.MC_METHODSB();
    } catch (Throwable exception) {
      if (mc2A != null) {
        try {
          mc2A.MC_METHODTB();
        } catch (Throwable exception2) {
          exception.addSuppressed(exception2);
        }
      }

      throw exception;
    }

    if (mc2A != null) {
      mc2A.MC_METHODTB();
    }
  }

  @Override
  public Object createObject() {
    return MC3A13;
  }

  @Override
  public Object getObject() {
    return MC3A2;
  }

  @Override
  public Object computeObject() {
    return MC3A14;
  }

  @Override
  public Object buildObject() {
    return MC3A;
  }

  @Override
  public Object readObject() {
    return MC3A3;
  }

  @Override
  public Object getObject2() {
    return MC3A10;
  }

  @Override
  public Object getObject3() {
    return MC3A11;
  }

  @Override
  public Object getObject4() {
    return MC3A9;
  }

  @Override
  public void tick() {}
}
