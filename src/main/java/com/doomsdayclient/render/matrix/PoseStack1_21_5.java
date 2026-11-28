package com.doomsdayclient.render.matrix;

import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.obf.MC_CLASSBA;
import net.minecraft.obf.MC_CLASSBB;
import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSDB;
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSEB;
import net.minecraft.obf.MC_CLASSFA;
import net.minecraft.obf.MC_CLASSFB;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSQA;
import net.minecraft.obf.MC_CLASSRA;
import net.minecraft.obf.MC_CLASSnA;

public class PoseStack1_21_5 extends PoseStackProvider {
  public MC_CLASSnA mcnA = MC_CLASSnA.MC_METHODrB();
  public MC_CLASSBA mcBA;
  private final PoseStackOps1_21_5 poseStackOps1_21_5;
  public static MC_CLASSMA mcMA = MC_CLASSMA.MC_METHODPA();
  private static final MC_CLASSBB MC_BB =
      MC_CLASSDA
          .MC_METHODOD(new MC_CLASSBB[0])
          .MC_METHODPD("ModelViewMat", MC_CLASSDB.MC_FIELDDB)
          .MC_METHODPD("ProjMat", MC_CLASSDB.MC_FIELDDB)
          .MC_METHODQD();
  private static final MC_CLASSBB MC_BB2 =
      MC_CLASSDA
          .MC_METHODOD(new MC_CLASSBB[] {MC_BB})
          .MC_METHODPD("ColorModulator", MC_CLASSDB.MC_FIELDEB)
          .MC_METHODQD();
  private static final MC_CLASSBB MC_BB3 =
      MC_CLASSDA
          .MC_METHODOD(new MC_CLASSBB[] {MC_BB2})
          .MC_METHODRD("core/position_tex_color")
          .MC_METHODSD("core/position_tex_color")
          .MC_METHODTD("Sampler0")
          .MC_METHODUD(MC_CLASSEB.MC_FIELDFB)
          .MC_METHODVD(MC_CLASSGA.MC_FIELDDA, MC_CLASSEA.MC_FIELDCA)
          .MC_METHODWD(false)
          .MC_METHODXD(MC_CLASSFB.MC_FIELDGB)
          .MC_METHODQD();
  private static final MC_CLASSBB MC_BB4 =
      MC_CLASSDA
          .MC_METHODOD(new MC_CLASSBB[] {MC_BB2})
          .MC_METHODRD("core/position_color")
          .MC_METHODSD("core/position_color")
          .MC_METHODUD(MC_CLASSEB.MC_FIELDFB)
          .MC_METHODVD(MC_CLASSGA.MC_FIELDFA, MC_CLASSEA.MC_FIELDCA)
          .MC_METHODWD(false)
          .MC_METHODXD(MC_CLASSFB.MC_FIELDGB)
          .MC_METHODQD();
  private static final MC_CLASSBB MC_BB5 =
      MC_CLASSDA
          .MC_METHODOD(new MC_CLASSBB[] {MC_BB2})
          .MC_METHODRD("core/position_tex")
          .MC_METHODSD("core/position_tex")
          .MC_METHODTD("Sampler0")
          .MC_METHODUD(MC_CLASSEB.MC_FIELDFB)
          .MC_METHODVD(MC_CLASSGA.MC_FIELDBA, MC_CLASSEA.MC_FIELDCA)
          .MC_METHODWD(false)
          .MC_METHODXD(MC_CLASSFB.MC_FIELDGB)
          .MC_METHODQD();
  private static final MC_CLASSBB MC_BB6 =
      MC_CLASSDA
          .MC_METHODOD(new MC_CLASSBB[] {MC_BB2})
          .MC_METHODRD("core/position")
          .MC_METHODSD("core/position")
          .MC_METHODUD(MC_CLASSEB.MC_FIELDFB)
          .MC_METHODVD(MC_CLASSGA.MC_FIELDHB, MC_CLASSEA.MC_FIELDCA)
          .MC_METHODWD(false)
          .MC_METHODXD(MC_CLASSFB.MC_FIELDGB)
          .MC_METHODQD();
  private static final MC_CLASSBB MC_BB7 =
      MC_CLASSDA
          .MC_METHODOD(new MC_CLASSBB[] {MC_BB2})
          .MC_METHODRD("core/position_tex_color")
          .MC_METHODSD("core/position_tex_color")
          .MC_METHODTD("Sampler0")
          .MC_METHODUD(MC_CLASSEB.MC_FIELDFB)
          .MC_METHODVD(MC_CLASSGA.MC_FIELDDA, MC_CLASSEA.MC_FIELDIB)
          .MC_METHODXD(MC_CLASSFB.MC_FIELDGB)
          .MC_METHODWD(false)
          .MC_METHODQD();
  private static final MC_CLASSBB MC_BB8 =
      MC_CLASSDA
          .MC_METHODOD(new MC_CLASSBB[] {MC_BB2})
          .MC_METHODRD("core/position_color")
          .MC_METHODSD("core/position_color")
          .MC_METHODUD(MC_CLASSEB.MC_FIELDFB)
          .MC_METHODVD(MC_CLASSGA.MC_FIELDFA, MC_CLASSEA.MC_FIELDIB)
          .MC_METHODXD(MC_CLASSFB.MC_FIELDGB)
          .MC_METHODWD(false)
          .MC_METHODQD();
  private static final MC_CLASSBB MC_BB9 =
      MC_CLASSDA
          .MC_METHODOD(new MC_CLASSBB[] {MC_BB2})
          .MC_METHODRD("core/position_tex")
          .MC_METHODSD("core/position_tex")
          .MC_METHODTD("Sampler0")
          .MC_METHODUD(MC_CLASSEB.MC_FIELDFB)
          .MC_METHODVD(MC_CLASSGA.MC_FIELDBA, MC_CLASSEA.MC_FIELDIB)
          .MC_METHODXD(MC_CLASSFB.MC_FIELDGB)
          .MC_METHODWD(false)
          .MC_METHODQD();
  private static final MC_CLASSBB MC_BB10 =
      MC_CLASSDA
          .MC_METHODOD(new MC_CLASSBB[] {MC_BB2})
          .MC_METHODRD("core/position")
          .MC_METHODSD("core/position")
          .MC_METHODUD(MC_CLASSEB.MC_FIELDFB)
          .MC_METHODVD(MC_CLASSGA.MC_FIELDHB, MC_CLASSEA.MC_FIELDIB)
          .MC_METHODXD(MC_CLASSFB.MC_FIELDGB)
          .MC_METHODWD(false)
          .MC_METHODQD();
  public static final MC_CLASSDA MC_DA =
      MC_CLASSDA.MC_METHODOD(new MC_CLASSBB[] {MC_BB3}).MC_METHODYD("").MC_METHODZD();
  public static final MC_CLASSDA MC_DA2 =
      MC_CLASSDA.MC_METHODOD(new MC_CLASSBB[] {MC_BB4}).MC_METHODYD("").MC_METHODZD();
  public static final MC_CLASSDA MC_DA3 =
      MC_CLASSDA.MC_METHODOD(new MC_CLASSBB[] {MC_BB5}).MC_METHODYD("").MC_METHODZD();
  public static final MC_CLASSDA MC_DA4 =
      MC_CLASSDA.MC_METHODOD(new MC_CLASSBB[] {MC_BB6}).MC_METHODYD("").MC_METHODZD();
  public static final MC_CLASSDA MC_DA5 =
      MC_CLASSDA.MC_METHODOD(new MC_CLASSBB[] {MC_BB7}).MC_METHODYD("").MC_METHODZD();
  public static final MC_CLASSDA MC_DA6 =
      MC_CLASSDA.MC_METHODOD(new MC_CLASSBB[] {MC_BB8}).MC_METHODYD("").MC_METHODZD();
  public static final MC_CLASSDA MC_DA7 =
      MC_CLASSDA.MC_METHODOD(new MC_CLASSBB[] {MC_BB9}).MC_METHODYD("").MC_METHODZD();
  public static final MC_CLASSDA MC_DA8 =
      MC_CLASSDA.MC_METHODOD(new MC_CLASSBB[] {MC_BB10}).MC_METHODYD("").MC_METHODZD();
  public static final MC_CLASSDA MC_DA9 =
      MC_CLASSDA
          .MC_METHODOD(new MC_CLASSBB[] {MC_BB7})
          .MC_METHODYD("")
          .MC_METHODVD(MC_CLASSGA.MC_FIELDDA, MC_CLASSEA.MC_FIELDJB)
          .MC_METHODZD();
  public static final MC_CLASSDA MC_DA10 =
      MC_CLASSDA
          .MC_METHODOD(new MC_CLASSBB[] {MC_BB8})
          .MC_METHODYD("")
          .MC_METHODVD(MC_CLASSGA.MC_FIELDFA, MC_CLASSEA.MC_FIELDJB)
          .MC_METHODZD();
  public static final MC_CLASSDA MC_DA11 =
      MC_CLASSDA
          .MC_METHODOD(new MC_CLASSBB[] {MC_BB9})
          .MC_METHODYD("")
          .MC_METHODVD(MC_CLASSGA.MC_FIELDBA, MC_CLASSEA.MC_FIELDJB)
          .MC_METHODZD();
  public static final MC_CLASSDA MC_DA12 =
      MC_CLASSDA
          .MC_METHODOD(new MC_CLASSBB[] {MC_BB10})
          .MC_METHODYD("")
          .MC_METHODVD(MC_CLASSGA.MC_FIELDHB, MC_CLASSEA.MC_FIELDJB)
          .MC_METHODZD();
  public static final MC_CLASSDA MC_DA13 =
      MC_CLASSDA
          .MC_METHODOD(new MC_CLASSBB[] {MC_BB2})
          .MC_METHODYD("")
          .MC_METHODRD("core/position_color")
          .MC_METHODSD("core/position_color")
          .MC_METHODWD(false)
          .MC_METHODXD(MC_CLASSFB.MC_FIELDGB)
          .MC_METHODVD(MC_CLASSGA.MC_FIELDFA, MC_CLASSEA.MC_FIELDEA)
          .MC_METHODUD(MC_CLASSEB.MC_FIELDFB)
          .MC_METHODZD();
  public static final MC_CLASSDA MC_DA14 =
      MC_CLASSDA
          .MC_METHODOD(new MC_CLASSBB[] {MC_BB2})
          .MC_METHODYD("")
          .MC_METHODRD("")
          .MC_METHODSD("core/position")
          .MC_METHODWD(false)
          .MC_METHODXD(MC_CLASSFB.MC_FIELDGB)
          .MC_METHODVD(MC_CLASSGA.MC_FIELDHB, MC_CLASSEA.MC_FIELDEA)
          .MC_METHODZD();
  public MC_CLASSDA mcDA;

  public PoseStack1_21_5() {
    this.poseStackOps1_21_5 = new PoseStackOps1_21_5(this.mcBA);
    this.mcDA = MC_DA2;
  }

  @Override
  public PoseStackOps createPoseStackOps(Object mode, Object vertexFormat) {
    this.mcBA = this.mcnA.MC_METHODsB((MC_CLASSEA) mode, (MC_CLASSFA) vertexFormat);
    if (mode == MC_CLASSEA.MC_FIELDIB) {
      if (vertexFormat == MC_CLASSGA.MC_FIELDDA) {
        this.mcDA = MC_DA5;
      } else if (vertexFormat == MC_CLASSGA.MC_FIELDFA) {
        this.mcDA = MC_DA6;
      } else if (vertexFormat == MC_CLASSGA.MC_FIELDBA) {
        this.mcDA = MC_DA7;
      } else if (vertexFormat == MC_CLASSGA.MC_FIELDHB) {
        this.mcDA = MC_DA8;
      } else {
        this.mcDA = MC_DA6;
      }
    } else if (mode == MC_CLASSEA.MC_FIELDCA) {
      if (vertexFormat == MC_CLASSGA.MC_FIELDHB) {
        this.mcDA = MC_DA4;
      } else if (vertexFormat == MC_CLASSGA.MC_FIELDFA) {
        this.mcDA = MC_DA2;
      } else if (vertexFormat == MC_CLASSGA.MC_FIELDDA) {
        this.mcDA = MC_DA;
      } else if (vertexFormat == MC_CLASSGA.MC_FIELDBA) {
        this.mcDA = MC_DA3;
      } else {
        this.mcDA = MC_DA2;
      }
    } else if (mode == MC_CLASSEA.MC_FIELDEA) {
      if (vertexFormat == MC_CLASSGA.MC_FIELDFA) {
        this.mcDA = MC_DA13;
      } else {
        this.mcDA = MC_DA14;
      }
    } else if (mode == MC_CLASSEA.MC_FIELDJB) {
      if (vertexFormat == MC_CLASSGA.MC_FIELDDA) {
        this.mcDA = MC_DA9;
      } else {
        if (vertexFormat != MC_CLASSGA.MC_FIELDFA && vertexFormat == MC_CLASSGA.MC_FIELDBA) {
          this.mcDA = MC_DA11;
        } else if (vertexFormat != MC_CLASSGA.MC_FIELDFA && vertexFormat == MC_CLASSGA.MC_FIELDHB) {
          this.mcDA = MC_DA12;
        } else {
          this.mcDA = MC_DA10;
        }
      }
    }

    this.poseStackOps1_21_5.setObject(this.mcBA);
    return this.poseStackOps1_21_5;
  }

  @Override
  public void execute() {
    MC_CLASSCA meshData;
    if ((meshData = this.mcBA.MC_METHODCA()) != null) {
      this.setMcCA(meshData);
    }
  }

  @Override
  public void update() {
    MC_CLASSCA meshData;
    if ((meshData = this.mcBA.MC_METHODCA()) != null) {
      this.setMcCA(meshData);
    }
  }

  public void setMcCA(MC_CLASSCA mcCA) {
    MC_CLASSDA mcDA2 = this.mcDA;

    try {
      MC_CLASSHA gpuBuffer = mcDA2.MC_METHODDA().MC_METHODFA(mcCA.MC_METHODEA());
      MC_CLASSHA buffer;
      MC_CLASSLA indexType;
      if (mcCA.MC_METHODGA() == null) {
        MC_CLASSJA sequentialBuffer;
        buffer =
            (sequentialBuffer = MC_CLASSKA.MC_METHODJA(mcCA.MC_METHODHA().MC_METHODIA()))
                .MC_METHODLA(mcCA.MC_METHODHA().MC_METHODKA());
        indexType = sequentialBuffer.MC_METHODMA();
      } else {
        buffer = mcDA2.MC_METHODDA().MC_METHODNA(mcCA.MC_METHODGA());
        indexType = mcCA.MC_METHODHA().MC_METHODOA();
      }

      MC_CLASSNA mainRenderTarget = mcMA.MC_METHODQA();
      {
        MC_CLASSRA renderPass =
            MC_CLASSKA
                .MC_METHODRA()
                .MC_METHODSA()
                .MC_METHODVA(
                    mainRenderTarget.MC_METHODTA(),
                    OptionalInt.empty(),
                    mainRenderTarget.MC_FIELDHA ? mainRenderTarget.MC_METHODUA() : null,
                    OptionalDouble.empty());

        try {
          renderPass.MC_METHODWA(mcDA2);
          renderPass.MC_METHODXA(0, gpuBuffer);
          if (MC_CLASSKA.MC_FIELDIA.MC_METHODYA()) {
            renderPass.MC_METHODZA(MC_CLASSKA.MC_FIELDIA);
          }

          MC_CLASSQA shaderTexture;
          if ((shaderTexture = MC_CLASSKA.MC_METHODaA(0)) != null) {
            renderPass.MC_METHODbA("Sampler0", shaderTexture);
          }

          renderPass.MC_METHODcA(buffer, indexType);
          renderPass.MC_METHODdA(0, mcCA.MC_METHODHA().MC_METHODKA());
        } finally {
          if (renderPass != null) {
            renderPass.MC_METHODeA();
          }
        }
      }
    } catch (Throwable exception) {
      if (mcCA != null) {
        try {
          mcCA.MC_METHODfA();
        } catch (Throwable exception2) {
          exception.addSuppressed(exception2);
        }
      }

      throw exception;
    }

    if (mcCA != null) {
      mcCA.MC_METHODfA();
    }
  }

  @Override
  public Object createObject() {
    return MC_DA13;
  }

  @Override
  public Object getObject() {
    return MC_DA2;
  }

  @Override
  public Object computeObject() {
    return MC_DA14;
  }

  @Override
  public Object buildObject() {
    return MC_DA;
  }

  @Override
  public Object readObject() {
    return MC_DA3;
  }

  @Override
  public Object getObject2() {
    return MC_DA3;
  }

  @Override
  public Object getObject3() {
    return MC_DA11;
  }

  @Override
  public Object getObject4() {
    return MC_DA9;
  }

  @Override
  public void tick() {}
}
