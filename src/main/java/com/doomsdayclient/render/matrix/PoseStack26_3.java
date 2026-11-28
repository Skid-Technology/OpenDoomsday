package com.doomsdayclient.render.matrix;

import com.doomsdayclient.mc.physics.Vec3dAccess;
import com.doomsdayclient.render.RenderBackend;
import com.doomsdayclient.render.gl.GlFramebufferPool26_1;
import com.doomsdayclient.render.pipeline.DrawContextHelper;
import com.doomsdayclient.render.texture.DynamicTexture;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.obf.MC_CLASS3G;
import net.minecraft.obf.MC_CLASS4G;
import net.minecraft.obf.MC_CLASS5G;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSJB;
import net.minecraft.obf.MC_CLASSKF;
import net.minecraft.obf.MC_CLASSMF;
import net.minecraft.obf.MC_CLASSOB;
import net.minecraft.obf.MC_CLASSPF;
import net.minecraft.obf.MC_CLASSQF;
import net.minecraft.obf.MC_CLASSRF;
import net.minecraft.obf.MC_CLASSTF;
import net.minecraft.obf.MC_CLASSUF;
import net.minecraft.obf.MC_CLASSXC;
import net.minecraft.obf.MC_CLASSfG;
import net.minecraft.obf.MC_CLASSgF;
import net.minecraft.obf.MC_CLASShF;
import net.minecraft.obf.MC_CLASSqH;
import net.minecraft.obf.MC_CLASSrH;
import net.minecraft.obf.MC_CLASSsH;
import net.minecraft.obf.MC_CLASStH;
import net.minecraft.obf.MC_CLASSwB;
import net.minecraft.obf.MC_CLASSzG;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

public class PoseStack26_3 extends PoseStackProvider {
  public MC_CLASSwB mcwB;
  private final PoseStackOps1_21_5 poseStackOps1_21_5;
  public static MC_CLASSqH mcqH = new MC_CLASSqH(MC_CLASSrH.MC_FIELDEH, false);
  public static MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();
  private static final MC_CLASSzG MCZ_G =
      MC_CLASSXC
          .MC_METHOD4M(new MC_CLASSzG[0])
          .MC_METHOD$M(
              MC_CLASS3G
                  .MC_METHOD8M()
                  .MC_METHOD9M("DynamicTransforms", MC_CLASS4G.MC_FIELDFH)
                  .MC_METHOD0M())
          .MC_METHOD$M(
              MC_CLASS3G
                  .MC_METHOD8M()
                  .MC_METHOD9M("Projection", MC_CLASS4G.MC_FIELDFH)
                  .MC_METHOD0M())
          .MC_METHODKP();
  private static final MC_CLASSzG MCZ_G2 =
      MC_CLASSXC
          .MC_METHOD4M(new MC_CLASSzG[] {MCZ_G})
          .MC_METHOD6M("core/position_tex_color")
          .MC_METHOD7M("core/position_tex_color")
          .MC_METHOD$M(
              MC_CLASS3G.MC_METHOD8M().MC_METHOD9M("Sampler0", MC_CLASS4G.MC_FIELDIG).MC_METHOD0M())
          .MC_METHOD_M(new MC_CLASS5G(MC_CLASSsH.MC_FIELDGH))
          .MC_METHODLP(0, MC_CLASSgF.MC_FIELDRE)
          .MC_METHODBN(MC_CLASSPF.MC_FIELD_D)
          .MC_METHODAN(false)
          .MC_METHODMP(mcqH)
          .MC_METHODKP();
  private static final MC_CLASSzG MCZ_G3 =
      MC_CLASSXC
          .MC_METHOD4M(new MC_CLASSzG[] {MCZ_G})
          .MC_METHOD6M("core/position_color")
          .MC_METHOD7M("core/position_color")
          .MC_METHOD_M(new MC_CLASS5G(MC_CLASSsH.MC_FIELDGH))
          .MC_METHODLP(0, MC_CLASSgF.MC_FIELDHH)
          .MC_METHODBN(MC_CLASSPF.MC_FIELD_D)
          .MC_METHODAN(false)
          .MC_METHODMP(mcqH)
          .MC_METHODKP();
  private static final MC_CLASSzG MCZ_G4 =
      MC_CLASSXC
          .MC_METHOD4M(new MC_CLASSzG[] {MCZ_G})
          .MC_METHOD6M("core/position_tex")
          .MC_METHOD7M("core/position_tex")
          .MC_METHOD$M(
              MC_CLASS3G.MC_METHOD8M().MC_METHOD9M("Sampler0", MC_CLASS4G.MC_FIELDIG).MC_METHOD0M())
          .MC_METHOD_M(new MC_CLASS5G(MC_CLASSsH.MC_FIELDGH))
          .MC_METHODLP(0, MC_CLASSgF.MC_FIELDIH)
          .MC_METHODBN(MC_CLASSPF.MC_FIELD_D)
          .MC_METHODAN(false)
          .MC_METHODMP(mcqH)
          .MC_METHODKP();
  private static final MC_CLASSzG MCZ_G5 =
      MC_CLASSXC
          .MC_METHOD4M(new MC_CLASSzG[] {MCZ_G})
          .MC_METHOD6M("core/position")
          .MC_METHOD7M("core/position")
          .MC_METHOD_M(new MC_CLASS5G(MC_CLASSsH.MC_FIELDGH))
          .MC_METHODLP(0, MC_CLASSgF.MC_FIELD_E)
          .MC_METHODBN(MC_CLASSPF.MC_FIELD_D)
          .MC_METHODAN(false)
          .MC_METHODMP(mcqH)
          .MC_METHODKP();
  private static final MC_CLASSzG MCZ_G6 =
      MC_CLASSXC
          .MC_METHOD4M(new MC_CLASSzG[] {MCZ_G})
          .MC_METHOD6M("core/position_tex_color")
          .MC_METHOD7M("core/position_tex_color")
          .MC_METHOD$M(
              MC_CLASS3G.MC_METHOD8M().MC_METHOD9M("Sampler0", MC_CLASS4G.MC_FIELDIG).MC_METHOD0M())
          .MC_METHOD_M(new MC_CLASS5G(MC_CLASSsH.MC_FIELDGH))
          .MC_METHODLP(0, MC_CLASSgF.MC_FIELDRE)
          .MC_METHODBN(MC_CLASSPF.MC_FIELDJH)
          .MC_METHODMP(mcqH)
          .MC_METHODAN(false)
          .MC_METHODKP();
  private static final MC_CLASSzG MCZ_G7 =
      MC_CLASSXC
          .MC_METHOD4M(new MC_CLASSzG[] {MCZ_G})
          .MC_METHOD6M("core/position_color")
          .MC_METHOD7M("core/position_color")
          .MC_METHOD_M(new MC_CLASS5G(MC_CLASSsH.MC_FIELDGH))
          .MC_METHODLP(0, MC_CLASSgF.MC_FIELDHH)
          .MC_METHODBN(MC_CLASSPF.MC_FIELDJH)
          .MC_METHODMP(mcqH)
          .MC_METHODAN(false)
          .MC_METHODKP();
  private static final MC_CLASSzG MCZ_G8 =
      MC_CLASSXC
          .MC_METHOD4M(new MC_CLASSzG[] {MCZ_G})
          .MC_METHOD6M("core/position_tex")
          .MC_METHOD7M("core/position_tex")
          .MC_METHOD$M(
              MC_CLASS3G.MC_METHOD8M().MC_METHOD9M("Sampler0", MC_CLASS4G.MC_FIELDIG).MC_METHOD0M())
          .MC_METHOD_M(new MC_CLASS5G(MC_CLASSsH.MC_FIELDGH))
          .MC_METHODLP(0, MC_CLASSgF.MC_FIELDIH)
          .MC_METHODBN(MC_CLASSPF.MC_FIELDJH)
          .MC_METHODMP(mcqH)
          .MC_METHODAN(false)
          .MC_METHODKP();
  private static final MC_CLASSzG MCZ_G9 =
      MC_CLASSXC
          .MC_METHOD4M(new MC_CLASSzG[] {MCZ_G})
          .MC_METHOD6M("core/position")
          .MC_METHOD7M("core/position")
          .MC_METHOD_M(new MC_CLASS5G(MC_CLASSsH.MC_FIELDGH))
          .MC_METHODLP(0, MC_CLASSgF.MC_FIELD_E)
          .MC_METHODBN(MC_CLASSPF.MC_FIELDJH)
          .MC_METHODMP(mcqH)
          .MC_METHODAN(false)
          .MC_METHODKP();
  public static final MC_CLASSXC MC_XC;
  public static final Object OBJECT =
      MC_XC = MC_CLASSXC.MC_METHOD4M(new MC_CLASSzG[] {MCZ_G2}).MC_METHOD5M("").MC_METHODCN();
  public static final MC_CLASSXC MC_XC2 =
      MC_CLASSXC.MC_METHOD4M(new MC_CLASSzG[] {MCZ_G3}).MC_METHOD5M("").MC_METHODCN();
  public static final MC_CLASSXC MC_XC3 =
      MC_CLASSXC.MC_METHOD4M(new MC_CLASSzG[] {MCZ_G4}).MC_METHOD5M("").MC_METHODCN();
  public static final MC_CLASSXC MC_XC4 =
      MC_CLASSXC.MC_METHOD4M(new MC_CLASSzG[] {MCZ_G5}).MC_METHOD5M("").MC_METHODCN();
  public static final MC_CLASSXC MC_XC5 =
      MC_CLASSXC.MC_METHOD4M(new MC_CLASSzG[] {MCZ_G6}).MC_METHOD5M("").MC_METHODCN();
  public static final MC_CLASSXC MC_XC6 =
      MC_CLASSXC.MC_METHOD4M(new MC_CLASSzG[] {MCZ_G7}).MC_METHOD5M("").MC_METHODCN();
  public static final MC_CLASSXC MC_XC7 =
      MC_CLASSXC.MC_METHOD4M(new MC_CLASSzG[] {MCZ_G8}).MC_METHOD5M("").MC_METHODCN();
  public static final MC_CLASSXC MC_XC8 =
      MC_CLASSXC.MC_METHOD4M(new MC_CLASSzG[] {MCZ_G9}).MC_METHOD5M("").MC_METHODCN();
  public static final MC_CLASSXC MC_XC9 =
      MC_CLASSXC
          .MC_METHOD4M(new MC_CLASSzG[] {MCZ_G6})
          .MC_METHOD5M("")
          .MC_METHODLP(0, MC_CLASSgF.MC_FIELDRE)
          .MC_METHODBN(MC_CLASSPF.MC_FIELDJG)
          .MC_METHODCN();
  public static final MC_CLASSXC MC_XC10 =
      MC_CLASSXC
          .MC_METHOD4M(new MC_CLASSzG[] {MCZ_G7})
          .MC_METHOD5M("")
          .MC_METHODLP(0, MC_CLASSgF.MC_FIELDHH)
          .MC_METHODBN(MC_CLASSPF.MC_FIELDJG)
          .MC_METHODCN();
  public static final MC_CLASSXC MC_XC11 =
      MC_CLASSXC
          .MC_METHOD4M(new MC_CLASSzG[] {MCZ_G8})
          .MC_METHOD5M("")
          .MC_METHODLP(0, MC_CLASSgF.MC_FIELDIH)
          .MC_METHODBN(MC_CLASSPF.MC_FIELDJG)
          .MC_METHODCN();
  public static final MC_CLASSXC MC_XC12 =
      MC_CLASSXC
          .MC_METHOD4M(new MC_CLASSzG[] {MCZ_G9})
          .MC_METHOD5M("")
          .MC_METHODLP(0, MC_CLASSgF.MC_FIELD_E)
          .MC_METHODBN(MC_CLASSPF.MC_FIELDJG)
          .MC_METHODCN();
  public static final MC_CLASSXC MC_XC13 =
      MC_CLASSXC
          .MC_METHOD4M(new MC_CLASSzG[] {MCZ_G})
          .MC_METHOD5M("")
          .MC_METHOD6M("core/position_color")
          .MC_METHOD7M("core/position_color")
          .MC_METHODAN(false)
          .MC_METHODMP(mcqH)
          .MC_METHODLP(0, MC_CLASSgF.MC_FIELDHH)
          .MC_METHODBN(MC_CLASSPF.MC_FIELDKH)
          .MC_METHOD_M(new MC_CLASS5G(MC_CLASSsH.MC_FIELDGH))
          .MC_METHODCN();
  public static final MC_CLASSXC MC_XC14 =
      MC_CLASSXC
          .MC_METHOD4M(new MC_CLASSzG[] {MCZ_G})
          .MC_METHOD5M("")
          .MC_METHOD6M("core/position")
          .MC_METHOD7M("core/position")
          .MC_METHODAN(false)
          .MC_METHODMP(mcqH)
          .MC_METHODLP(0, MC_CLASSgF.MC_FIELD_E)
          .MC_METHODBN(MC_CLASSPF.MC_FIELDKH)
          .MC_METHODCN();
  public static final MC_CLASSXC MC_XC15 =
      MC_CLASSXC
          .MC_METHOD4M(new MC_CLASSzG[0])
          .MC_METHOD5M("")
          .MC_METHOD$M(MC_CLASStH.MC_FIELDLH)
          .MC_METHOD$M(MC_CLASStH.MC_FIELDMH)
          .MC_METHOD$M(MC_CLASStH.MC_FIELDNH)
          .MC_METHOD$M(MC_CLASStH.MC_FIELDOH)
          .MC_METHOD6M("core/rendertype_lines")
          .MC_METHOD7M("core/rendertype_lines")
          .MC_METHOD_M(new MC_CLASS5G(MC_CLASSsH.MC_FIELDGH))
          .MC_METHODAN(false)
          .MC_METHODMP(mcqH)
          .MC_METHODLP(0, MC_CLASSgF.MC_FIELDPH)
          .MC_METHODBN(MC_CLASSPF.MC_FIELDQH)
          .MC_METHODCN();
  public MC_CLASSXC mcXC;
  public Vector4f vector4f;

  public PoseStack26_3() {
    this.poseStackOps1_21_5 = new PoseStackOps1_21_5(this.mcwB);
    this.mcXC = MC_XC2;
    this.vector4f = new Vector4f();
  }

  @Override
  public PoseStackOps createPoseStackOps(Object primitiveTopology, Object vertexFormat) {
    this.mcwB =
        GlFramebufferPool26_1.createMcwB((MC_CLASSPF) primitiveTopology, (MC_CLASSOB) vertexFormat);
    if (primitiveTopology == MC_CLASSPF.MC_FIELDJH) {
      if (vertexFormat == MC_CLASSgF.MC_FIELDRE) {
        this.mcXC = MC_XC5;
      } else if (vertexFormat == MC_CLASSgF.MC_FIELDHH) {
        this.mcXC = MC_XC6;
      } else if (vertexFormat == MC_CLASSgF.MC_FIELDIH) {
        this.mcXC = MC_XC7;
      } else if (vertexFormat == MC_CLASSgF.MC_FIELD_E) {
        this.mcXC = MC_XC8;
      } else {
        this.mcXC = MC_XC6;
      }
    } else if (primitiveTopology == MC_CLASSPF.MC_FIELD_D) {
      if (vertexFormat == MC_CLASSgF.MC_FIELD_E) {
        this.mcXC = MC_XC4;
      } else if (vertexFormat == MC_CLASSgF.MC_FIELDHH) {
        this.mcXC = MC_XC2;
      } else if (vertexFormat == MC_CLASSgF.MC_FIELDRE) {
        this.mcXC = MC_XC;
      } else if (vertexFormat == MC_CLASSgF.MC_FIELDIH) {
        this.mcXC = MC_XC3;
      } else {
        this.mcXC = MC_XC2;
      }
    } else if (primitiveTopology == MC_CLASSPF.MC_FIELDKH) {
      if (vertexFormat == MC_CLASSgF.MC_FIELDHH) {
        this.mcXC = MC_XC13;
      } else {
        this.mcXC = MC_XC14;
      }
    } else if (primitiveTopology == MC_CLASSPF.MC_FIELDJG) {
      if (vertexFormat == MC_CLASSgF.MC_FIELDRE) {
        this.mcXC = MC_XC9;
      } else {
        if (vertexFormat != MC_CLASSgF.MC_FIELDHH && vertexFormat == MC_CLASSgF.MC_FIELDIH) {
          this.mcXC = MC_XC11;
        } else if (vertexFormat != MC_CLASSgF.MC_FIELDHH && vertexFormat == MC_CLASSgF.MC_FIELD_E) {
          this.mcXC = MC_XC12;
        } else {
          this.mcXC = MC_XC10;
        }
      }
    }

    this.poseStackOps1_21_5.setObject(this.mcwB);
    return this.poseStackOps1_21_5;
  }

  @Override
  public void execute() {
    MC_CLASShF meshData;
    if ((meshData = this.mcwB.MC_METHODkL()) != null) {
      this.setMchF(meshData);
    }
  }

  @Override
  public void update() {
    MC_CLASShF meshData;
    if ((meshData = this.mcwB.MC_METHODkL()) != null) {
      this.setMchF(meshData);
    }
  }

  public void setMchF(MC_CLASShF mchF) {
    float[] floatArray = DrawContextHelper.getFloatArray();
    this.vector4f.x = floatArray[0];
    this.vector4f.y = floatArray[1];
    this.vector4f.z = floatArray[2];
    this.vector4f.w = floatArray[3];
    MC_CLASSXC mcXC2 = this.mcXC;

    try {
      Vector3f vector3f = new Vector3f();
      Matrix4f matrix4f = new Matrix4f();
      MC_CLASSTF gpuBufferSlice =
          (MC_CLASSTF)
              this.createObject(Vec3dAccess.getObject18(), this.vector4f, vector3f, matrix4f);
      MC_CLASSMF mcMF = GlFramebufferPool26_1.createMcMF(mcXC2.MC_METHODbJ(0), mchF.MC_METHODcJ());
      MC_CLASSMF buffer;
      MC_CLASSUF indexType;
      if (mchF.MC_METHODlL() == null) {
        MC_CLASSQF sequentialBuffer;
        buffer =
            (sequentialBuffer = MC_CLASSKF.MC_METHODrI(mchF.MC_METHODdJ().MC_METHODmL()))
                .MC_METHODsI(mchF.MC_METHODdJ().MC_METHODeJ());
        indexType = sequentialBuffer.MC_METHOD4I();
      } else {
        buffer = GlFramebufferPool26_1.computeMcMF(mcXC2.MC_METHODbJ(0), mchF.MC_METHODlL());
        indexType = mchF.MC_METHODdJ().MC_METHODnL();
      }

      MC_CLASSJB renderTarget = (MC_CLASSJB) Vec3dAccess.getObject12();
      if (RenderBackend.isActive()) {
        DynamicTexture.getDynamicTexture().execute();
      }

      MC_CLASSRF renderPass;
      (renderPass =
              MC_CLASSKF.MC_METHODkI()
                  .MC_METHODlI()
                  .MC_METHODwI(
                      UnsafeMemory.directBufferUtil,
                      renderTarget.MC_METHODtI(),
                      Optional.empty(),
                      renderTarget.MC_METHODuI() ? renderTarget.MC_METHODvI() : null,
                      OptionalDouble.empty()))
          .MC_METHODyI(MC_CLASSKF.MC_METHODxI(mcXC2));
      MC_CLASSfG scissorStateForRenderTypeDraws;
      if ((scissorStateForRenderTypeDraws = MC_CLASSKF.MC_METHODoL()).MC_METHODpL()) {
        renderPass.MC_METHODjJ(
            scissorStateForRenderTypeDraws.MC_METHODqL(),
            scissorStateForRenderTypeDraws.MC_METHODrL(),
            scissorStateForRenderTypeDraws.MC_METHODsL(),
            scissorStateForRenderTypeDraws.MC_METHODtL());
      }

      MC_CLASSKF.MC_METHODzI(renderPass);
      renderPass.MC_METHODiJ("DynamicTransforms", gpuBufferSlice);
      renderPass.MC_METHOD3I(0, mcMF.MC_METHOD2I());
      MC_CLASSOB vertexFormatBinding;
      if ((vertexFormatBinding = mcXC2.MC_METHODbJ(0)) == MC_CLASSgF.MC_FIELDIH
          || vertexFormatBinding == MC_CLASSgF.MC_FIELDRE) {
        DrawContextHelper.updateObject(renderPass);
      }

      renderPass.MC_METHOD5I(buffer, indexType);
      renderPass.MC_METHOD6I(mchF.MC_METHODdJ().MC_METHODeJ(), 1, 0, 0, 0);
      renderPass.MC_METHOD7I();
    } catch (Throwable exception) {
      if (mchF != null) {
        try {
          mchF.MC_METHODlJ();
        } catch (Throwable exception2) {
          exception.addSuppressed(exception2);
        }
      }

      throw exception;
    }

    if (mchF != null) {
      mchF.MC_METHODlJ();
    }
  }

  @Override
  public void tick() {}

  public Object createObject(Object matrix4f, Object vector4f2, Object vector3f, Object matrix4f2) {
    return MC_CLASSKF.MC_METHODfJ()
        .MC_METHODgJ(
            new Matrix4f((Matrix4f) matrix4f),
            new Vector4f((Vector4f) vector4f2),
            new Vector3f((Vector3f) vector3f),
            new Matrix4f((Matrix4f) matrix4f2));
  }

  @Override
  public Object createObject() {
    return MC_XC13;
  }

  @Override
  public Object getObject() {
    return MC_XC2;
  }

  @Override
  public Object computeObject() {
    return MC_XC14;
  }

  @Override
  public Object buildObject() {
    return MC_XC;
  }

  @Override
  public Object readObject() {
    return MC_XC3;
  }

  @Override
  public Object getObject2() {
    return MC_XC10;
  }

  @Override
  public Object getObject3() {
    return MC_XC11;
  }

  @Override
  public Object getObject4() {
    return MC_XC9;
  }
}
