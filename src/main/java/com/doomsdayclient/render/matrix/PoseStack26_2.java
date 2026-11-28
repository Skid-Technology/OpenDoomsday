package com.doomsdayclient.render.matrix;

import com.doomsdayclient.mc.physics.Vec3dAccess;
import com.doomsdayclient.render.RenderBackend;
import com.doomsdayclient.render.gl.GlFramebufferPool1_21_5;
import com.doomsdayclient.render.pipeline.DrawContextHelper;
import com.doomsdayclient.render.texture.DynamicTexture;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.obf.MC_CLASS.C;
import net.minecraft.obf.MC_CLASS0C;
import net.minecraft.obf.MC_CLASS2C;
import net.minecraft.obf.MC_CLASS4C;
import net.minecraft.obf.MC_CLASS7C;
import net.minecraft.obf.MC_CLASS8C;
import net.minecraft.obf.MC_CLASS9C;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSIB;
import net.minecraft.obf.MC_CLASSKD;
import net.minecraft.obf.MC_CLASSLD;
import net.minecraft.obf.MC_CLASSNB;
import net.minecraft.obf.MC_CLASSWC;
import net.minecraft.obf.MC_CLASSaD;
import net.minecraft.obf.MC_CLASSfD;
import net.minecraft.obf.MC_CLASSiD;
import net.minecraft.obf.MC_CLASSjD;
import net.minecraft.obf.MC_CLASSlD;
import net.minecraft.obf.MC_CLASSmD;
import net.minecraft.obf.MC_CLASSnD;
import net.minecraft.obf.MC_CLASSoD;
import net.minecraft.obf.MC_CLASSpD;
import net.minecraft.obf.MC_CLASSvB;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

public class PoseStack26_2 extends PoseStackProvider {
  public MC_CLASSvB mcvB;
  private final PoseStackOps1_21_5 poseStackOps1_21_5;
  public static MC_CLASSlD mclD = new MC_CLASSlD(MC_CLASSmD.MC_FIELDGC, false);
  public static MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();
  private static final MC_CLASSfD MCF_D =
      MC_CLASSWC
          .MC_METHODTD(new MC_CLASSfD[0])
          .MC_METHODaD(
              MC_CLASSiD.MC_METHODXD()
                  .MC_METHODrD("DynamicTransforms", MC_CLASSnD.MC_FIELDHC)
                  .MC_METHODZD())
          .MC_METHODaD(
              MC_CLASSiD.MC_METHODXD()
                  .MC_METHODrD("Projection", MC_CLASSnD.MC_FIELDHC)
                  .MC_METHODZD())
          .MC_METHODsD();
  private static final MC_CLASSfD MCF_D2 =
      MC_CLASSWC
          .MC_METHODTD(new MC_CLASSfD[] {MCF_D})
          .MC_METHODVD("core/position_tex_color")
          .MC_METHODWD("core/position_tex_color")
          .MC_METHODaD(MC_CLASSiD.MC_METHODXD().MC_METHODYD("Sampler0").MC_METHODZD())
          .MC_METHODbD(new MC_CLASSjD(MC_CLASSoD.MC_FIELDIC))
          .MC_METHODtD(0, MC_CLASSKD.MC_FIELDwB)
          .MC_METHODdD(MC_CLASS7C.MC_FIELDZB)
          .MC_METHODcD(false)
          .MC_METHODuD(mclD)
          .MC_METHODsD();
  private static final MC_CLASSfD MCF_D3 =
      MC_CLASSWC
          .MC_METHODTD(new MC_CLASSfD[] {MCF_D})
          .MC_METHODVD("core/position_color")
          .MC_METHODWD("core/position_color")
          .MC_METHODbD(new MC_CLASSjD(MC_CLASSoD.MC_FIELDIC))
          .MC_METHODtD(0, MC_CLASSKD.MC_FIELDJC)
          .MC_METHODdD(MC_CLASS7C.MC_FIELDZB)
          .MC_METHODcD(false)
          .MC_METHODuD(mclD)
          .MC_METHODsD();
  private static final MC_CLASSfD MCF_D4 =
      MC_CLASSWC
          .MC_METHODTD(new MC_CLASSfD[] {MCF_D})
          .MC_METHODVD("core/position_tex")
          .MC_METHODWD("core/position_tex")
          .MC_METHODaD(MC_CLASSiD.MC_METHODXD().MC_METHODYD("Sampler0").MC_METHODZD())
          .MC_METHODbD(new MC_CLASSjD(MC_CLASSoD.MC_FIELDIC))
          .MC_METHODtD(0, MC_CLASSKD.MC_FIELDKC)
          .MC_METHODdD(MC_CLASS7C.MC_FIELDZB)
          .MC_METHODcD(false)
          .MC_METHODuD(mclD)
          .MC_METHODsD();
  private static final MC_CLASSfD MCF_D5 =
      MC_CLASSWC
          .MC_METHODTD(new MC_CLASSfD[] {MCF_D})
          .MC_METHODVD("core/position")
          .MC_METHODWD("core/position")
          .MC_METHODbD(new MC_CLASSjD(MC_CLASSoD.MC_FIELDIC))
          .MC_METHODtD(0, MC_CLASSKD.MC_FIELDLC)
          .MC_METHODdD(MC_CLASS7C.MC_FIELDZB)
          .MC_METHODcD(false)
          .MC_METHODuD(mclD)
          .MC_METHODsD();
  private static final MC_CLASSfD MCF_D6 =
      MC_CLASSWC
          .MC_METHODTD(new MC_CLASSfD[] {MCF_D})
          .MC_METHODVD("core/position_tex_color")
          .MC_METHODWD("core/position_tex_color")
          .MC_METHODaD(MC_CLASSiD.MC_METHODXD().MC_METHODYD("Sampler0").MC_METHODZD())
          .MC_METHODbD(new MC_CLASSjD(MC_CLASSoD.MC_FIELDIC))
          .MC_METHODtD(0, MC_CLASSKD.MC_FIELDwB)
          .MC_METHODdD(MC_CLASS7C.MC_FIELDMC)
          .MC_METHODuD(mclD)
          .MC_METHODcD(false)
          .MC_METHODsD();
  private static final MC_CLASSfD MCF_D7 =
      MC_CLASSWC
          .MC_METHODTD(new MC_CLASSfD[] {MCF_D})
          .MC_METHODVD("core/position_color")
          .MC_METHODWD("core/position_color")
          .MC_METHODbD(new MC_CLASSjD(MC_CLASSoD.MC_FIELDIC))
          .MC_METHODtD(0, MC_CLASSKD.MC_FIELDJC)
          .MC_METHODdD(MC_CLASS7C.MC_FIELDMC)
          .MC_METHODuD(mclD)
          .MC_METHODcD(false)
          .MC_METHODsD();
  private static final MC_CLASSfD MCF_D8 =
      MC_CLASSWC
          .MC_METHODTD(new MC_CLASSfD[] {MCF_D})
          .MC_METHODVD("core/position_tex")
          .MC_METHODWD("core/position_tex")
          .MC_METHODaD(MC_CLASSiD.MC_METHODXD().MC_METHODYD("Sampler0").MC_METHODZD())
          .MC_METHODbD(new MC_CLASSjD(MC_CLASSoD.MC_FIELDIC))
          .MC_METHODtD(0, MC_CLASSKD.MC_FIELDKC)
          .MC_METHODdD(MC_CLASS7C.MC_FIELDMC)
          .MC_METHODuD(mclD)
          .MC_METHODcD(false)
          .MC_METHODsD();
  private static final MC_CLASSfD MCF_D9 =
      MC_CLASSWC
          .MC_METHODTD(new MC_CLASSfD[] {MCF_D})
          .MC_METHODVD("core/position")
          .MC_METHODWD("core/position")
          .MC_METHODbD(new MC_CLASSjD(MC_CLASSoD.MC_FIELDIC))
          .MC_METHODtD(0, MC_CLASSKD.MC_FIELDLC)
          .MC_METHODdD(MC_CLASS7C.MC_FIELDMC)
          .MC_METHODuD(mclD)
          .MC_METHODcD(false)
          .MC_METHODsD();
  public static final MC_CLASSWC MC_WC;
  public static final Object OBJECT =
      MC_WC = MC_CLASSWC.MC_METHODTD(new MC_CLASSfD[] {MCF_D2}).MC_METHODUD("").MC_METHODeD();
  public static final MC_CLASSWC MC_WC2 =
      MC_CLASSWC.MC_METHODTD(new MC_CLASSfD[] {MCF_D3}).MC_METHODUD("").MC_METHODeD();
  public static final MC_CLASSWC MC_WC3 =
      MC_CLASSWC.MC_METHODTD(new MC_CLASSfD[] {MCF_D4}).MC_METHODUD("").MC_METHODeD();
  public static final MC_CLASSWC MC_WC4 =
      MC_CLASSWC.MC_METHODTD(new MC_CLASSfD[] {MCF_D5}).MC_METHODUD("").MC_METHODeD();
  public static final MC_CLASSWC MC_WC5 =
      MC_CLASSWC.MC_METHODTD(new MC_CLASSfD[] {MCF_D6}).MC_METHODUD("").MC_METHODeD();
  public static final MC_CLASSWC MC_WC6 =
      MC_CLASSWC.MC_METHODTD(new MC_CLASSfD[] {MCF_D7}).MC_METHODUD("").MC_METHODeD();
  public static final MC_CLASSWC MC_WC7 =
      MC_CLASSWC.MC_METHODTD(new MC_CLASSfD[] {MCF_D8}).MC_METHODUD("").MC_METHODeD();
  public static final MC_CLASSWC MC_WC8 =
      MC_CLASSWC.MC_METHODTD(new MC_CLASSfD[] {MCF_D9}).MC_METHODUD("").MC_METHODeD();
  public static final MC_CLASSWC MC_WC9 =
      MC_CLASSWC
          .MC_METHODTD(new MC_CLASSfD[] {MCF_D6})
          .MC_METHODUD("")
          .MC_METHODtD(0, MC_CLASSKD.MC_FIELDwB)
          .MC_METHODdD(MC_CLASS7C.MC_FIELD8B)
          .MC_METHODeD();
  public static final MC_CLASSWC MC_WC10 =
      MC_CLASSWC
          .MC_METHODTD(new MC_CLASSfD[] {MCF_D7})
          .MC_METHODUD("")
          .MC_METHODtD(0, MC_CLASSKD.MC_FIELDJC)
          .MC_METHODdD(MC_CLASS7C.MC_FIELD8B)
          .MC_METHODeD();
  public static final MC_CLASSWC MC_WC11 =
      MC_CLASSWC
          .MC_METHODTD(new MC_CLASSfD[] {MCF_D8})
          .MC_METHODUD("")
          .MC_METHODtD(0, MC_CLASSKD.MC_FIELDKC)
          .MC_METHODdD(MC_CLASS7C.MC_FIELD8B)
          .MC_METHODeD();
  public static final MC_CLASSWC MC_WC12 =
      MC_CLASSWC
          .MC_METHODTD(new MC_CLASSfD[] {MCF_D9})
          .MC_METHODUD("")
          .MC_METHODtD(0, MC_CLASSKD.MC_FIELDLC)
          .MC_METHODdD(MC_CLASS7C.MC_FIELD8B)
          .MC_METHODeD();
  public static final MC_CLASSWC MC_WC13 =
      MC_CLASSWC
          .MC_METHODTD(new MC_CLASSfD[] {MCF_D})
          .MC_METHODUD("")
          .MC_METHODVD("core/position_color")
          .MC_METHODWD("core/position_color")
          .MC_METHODcD(false)
          .MC_METHODuD(mclD)
          .MC_METHODtD(0, MC_CLASSKD.MC_FIELDJC)
          .MC_METHODdD(MC_CLASS7C.MC_FIELDNC)
          .MC_METHODbD(new MC_CLASSjD(MC_CLASSoD.MC_FIELDIC))
          .MC_METHODeD();
  public static final MC_CLASSWC MC_WC14 =
      MC_CLASSWC
          .MC_METHODTD(new MC_CLASSfD[] {MCF_D})
          .MC_METHODUD("")
          .MC_METHODVD("core/position")
          .MC_METHODWD("core/position")
          .MC_METHODcD(false)
          .MC_METHODuD(mclD)
          .MC_METHODtD(0, MC_CLASSKD.MC_FIELDLC)
          .MC_METHODdD(MC_CLASS7C.MC_FIELDNC)
          .MC_METHODeD();
  public static final MC_CLASSWC MC_WC15 =
      MC_CLASSWC
          .MC_METHODTD(new MC_CLASSfD[0])
          .MC_METHODUD("")
          .MC_METHODaD(MC_CLASSpD.MC_FIELDOC)
          .MC_METHODaD(MC_CLASSpD.MC_FIELDPC)
          .MC_METHODaD(MC_CLASSpD.MC_FIELDQC)
          .MC_METHODVD("core/rendertype_lines")
          .MC_METHODWD("core/rendertype_lines")
          .MC_METHODbD(new MC_CLASSjD(MC_CLASSoD.MC_FIELDIC))
          .MC_METHODcD(false)
          .MC_METHODuD(mclD)
          .MC_METHODtD(0, MC_CLASSKD.MC_FIELDRC)
          .MC_METHODdD(MC_CLASS7C.MC_FIELDSC)
          .MC_METHODeD();
  public MC_CLASSWC mcWC;
  public Vector4f vector4f;

  public PoseStack26_2() {
    this.poseStackOps1_21_5 = new PoseStackOps1_21_5(this.mcvB);
    this.mcWC = MC_WC2;
    this.vector4f = new Vector4f();
  }

  @Override
  public PoseStackOps createPoseStackOps(Object primitiveTopology, Object vertexFormat) {
    this.mcvB =
        GlFramebufferPool1_21_5.createMcvB(
            (MC_CLASS7C) primitiveTopology, (MC_CLASSNB) vertexFormat);
    if (primitiveTopology == MC_CLASS7C.MC_FIELDMC) {
      if (vertexFormat == MC_CLASSKD.MC_FIELDwB) {
        this.mcWC = MC_WC5;
      } else if (vertexFormat == MC_CLASSKD.MC_FIELDJC) {
        this.mcWC = MC_WC6;
      } else if (vertexFormat == MC_CLASSKD.MC_FIELDKC) {
        this.mcWC = MC_WC7;
      } else if (vertexFormat == MC_CLASSKD.MC_FIELDLC) {
        this.mcWC = MC_WC8;
      } else {
        this.mcWC = MC_WC6;
      }
    } else if (primitiveTopology == MC_CLASS7C.MC_FIELDZB) {
      if (vertexFormat == MC_CLASSKD.MC_FIELDLC) {
        this.mcWC = MC_WC4;
      } else if (vertexFormat == MC_CLASSKD.MC_FIELDJC) {
        this.mcWC = MC_WC2;
      } else if (vertexFormat == MC_CLASSKD.MC_FIELDwB) {
        this.mcWC = MC_WC;
      } else if (vertexFormat == MC_CLASSKD.MC_FIELDKC) {
        this.mcWC = MC_WC3;
      } else {
        this.mcWC = MC_WC2;
      }
    } else if (primitiveTopology == MC_CLASS7C.MC_FIELDNC) {
      if (vertexFormat == MC_CLASSKD.MC_FIELDJC) {
        this.mcWC = MC_WC13;
      } else {
        this.mcWC = MC_WC14;
      }
    } else if (primitiveTopology == MC_CLASS7C.MC_FIELD8B) {
      if (vertexFormat == MC_CLASSKD.MC_FIELDwB) {
        this.mcWC = MC_WC9;
      } else {
        if (vertexFormat != MC_CLASSKD.MC_FIELDJC && vertexFormat == MC_CLASSKD.MC_FIELDKC) {
          this.mcWC = MC_WC11;
        } else if (vertexFormat != MC_CLASSKD.MC_FIELDJC && vertexFormat == MC_CLASSKD.MC_FIELDLC) {
          this.mcWC = MC_WC12;
        } else {
          this.mcWC = MC_WC10;
        }
      }
    }

    this.poseStackOps1_21_5.setObject(this.mcvB);
    return this.poseStackOps1_21_5;
  }

  @Override
  public void execute() {
    MC_CLASSLD meshData;
    if ((meshData = this.mcvB.MC_METHOD1C()) != null) {
      this.setMcLD(meshData);
    }
  }

  @Override
  public void update() {
    MC_CLASSLD meshData;
    if ((meshData = this.mcvB.MC_METHOD1C()) != null) {
      this.setMcLD(meshData);
    }
  }

  public void setMcLD(MC_CLASSLD mcLD) {
    float[] floatArray = DrawContextHelper.getFloatArray();
    this.vector4f.x = floatArray[0];
    this.vector4f.y = floatArray[1];
    this.vector4f.z = floatArray[2];
    this.vector4f.w = floatArray[3];
    MC_CLASSWC mcWC2 = this.mcWC;

    try {
      Vector3f vector3f = new Vector3f();
      Matrix4f matrix4f = new Matrix4f();
      MC_CLASS0C gpuBufferSlice =
          (MC_CLASS0C)
              this.createObject(Vec3dAccess.getObject18(), this.vector4f, vector3f, matrix4f);
      MC_CLASS4C mc4C =
          GlFramebufferPool1_21_5.createMc4C(mcWC2.MC_METHODRC(0), mcLD.MC_METHODSC());
      MC_CLASS4C buffer;
      C c;
      if (mcLD.MC_METHOD2C() == null) {
        MC_CLASS8C sequentialBuffer;
        buffer =
            (sequentialBuffer = MC_CLASS2C.MC_METHODqB(mcLD.MC_METHODTC().MC_METHOD3C()))
                .MC_METHODrB(mcLD.MC_METHODTC().MC_METHODUC());
        c = sequentialBuffer.MC_METHOD1B();
      } else {
        buffer = GlFramebufferPool1_21_5.computeMc4C(mcWC2.MC_METHODRC(0), mcLD.MC_METHOD2C());
        c = mcLD.MC_METHODTC().MC_METHOD4C();
      }

      MC_CLASSIB renderTarget = (MC_CLASSIB) Vec3dAccess.getObject12();
      if (RenderBackend.isActive()) {
        DynamicTexture.getDynamicTexture().execute();
      }

      MC_CLASS9C renderPass;
      (renderPass =
              MC_CLASS2C.MC_METHODjB()
                  .MC_METHODkB()
                  .MC_METHODuB(
                      UnsafeMemory.directBufferUtil,
                      renderTarget.MC_METHODsB(),
                      Optional.empty(),
                      renderTarget.MC_FIELDaB ? renderTarget.MC_METHODtB() : null,
                      OptionalDouble.empty()))
          .MC_METHODvB(mcWC2);
      MC_CLASSaD scissorStateForRenderTypeDraws;
      if ((scissorStateForRenderTypeDraws = MC_CLASS2C.MC_METHOD5C()).MC_METHOD6C()) {
        renderPass.MC_METHODZC(
            scissorStateForRenderTypeDraws.MC_METHOD7C(),
            scissorStateForRenderTypeDraws.MC_METHOD8C(),
            scissorStateForRenderTypeDraws.MC_METHOD9C(),
            scissorStateForRenderTypeDraws.MC_METHOD0C());
      }

      MC_CLASS2C.MC_METHODwB(renderPass);
      renderPass.MC_METHODYC("DynamicTransforms", gpuBufferSlice);
      renderPass.MC_METHODzB(0, mc4C.MC_METHODyB());
      MC_CLASSNB vertexFormatBinding;
      if ((vertexFormatBinding = mcWC2.MC_METHODRC(0)) == MC_CLASSKD.MC_FIELDKC
          || vertexFormatBinding == MC_CLASSKD.MC_FIELDwB) {
        DrawContextHelper.updateObject(renderPass);
      }

      renderPass.MC_METHOD2B(buffer, c);
      renderPass.MC_METHOD3B(mcLD.MC_METHODTC().MC_METHODUC(), 1, 0, 0, 0);
      renderPass.MC_METHOD4B();
    } catch (Throwable exception) {
      if (mcLD != null) {
        try {
          mcLD.MC_METHODbC();
        } catch (Throwable exception2) {
          exception.addSuppressed(exception2);
        }
      }

      throw exception;
    }

    if (mcLD != null) {
      mcLD.MC_METHODbC();
    }
  }

  @Override
  public void tick() {}

  public Object createObject(Object matrix4f, Object vector4f2, Object vector3f, Object matrix4f2) {
    return MC_CLASS2C
        .MC_METHODVC()
        .MC_METHODWC(
            new Matrix4f((Matrix4f) matrix4f),
            new Vector4f((Vector4f) vector4f2),
            new Vector3f((Vector3f) vector3f),
            new Matrix4f((Matrix4f) matrix4f2));
  }

  @Override
  public Object createObject() {
    return MC_WC13;
  }

  @Override
  public Object getObject() {
    return MC_WC2;
  }

  @Override
  public Object computeObject() {
    return MC_WC14;
  }

  @Override
  public Object buildObject() {
    return MC_WC;
  }

  @Override
  public Object readObject() {
    return MC_WC3;
  }

  @Override
  public Object getObject2() {
    return MC_WC10;
  }

  @Override
  public Object getObject3() {
    return MC_WC11;
  }

  @Override
  public Object getObject4() {
    return MC_WC9;
  }
}
