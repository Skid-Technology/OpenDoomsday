package com.doomsdayclient.mc.world;

import com.doomsdayclient.mc.physics.CustomBoundingBox1_14;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.util.collections.FastArrayList;
import net.minecraft.obf.MC_CLASS1B;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSCG;
import net.minecraft.obf.MC_CLASSDD;
import net.minecraft.obf.MC_CLASSFC;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSNB;
import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASSaB;
import net.minecraft.obf.MC_CLASSbA;
import net.minecraft.obf.MC_CLASSkB;

public class WorldParticleEmitter1_15 extends WorldParticleEmitter {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  @Override
  public void execute() {
    if (this.mcAA.MC_METHODxE().MC_METHODlK()) {
      this.mcAA.MC_METHODhE().MC_METHODcE(false);
      MC_CLASSbA matrixStack = new MC_CLASSbA();
      MC_CLASS1B activeRenderInfo = this.mcAA.MC_FIELDgE.MC_METHODDH();
      matrixStack.MC_METHODfF(MC_CLASSDD.MC_FIELDyF.MC_METHODoH(activeRenderInfo.MC_METHODaD()));
      matrixStack.MC_METHODfF(
          MC_CLASSDD.MC_FIELDxF.MC_METHODoH(activeRenderInfo.MC_METHODcD() + 180.0F));
      float floatValue = super.moduleManager.minecraftBridge.minecraftGameBridge.getFloat();

      for (MC_CLASSPA entity : this.mcAA.MC_FIELDjA.MC_METHODlD()) {
        matrixStack.MC_METHODcF();
        MC_CLASSMA positionVec = entity.MC_METHODmD();
        double doubleValue =
            MC_CLASSkB.MC_METHOD5G(floatValue, entity.MC_FIELDvC, positionVec.MC_FIELDSA);
        double doubleValue2 =
            MC_CLASSkB.MC_METHOD5G(floatValue, entity.MC_FIELDwC, positionVec.MC_FIELDTA);
        double doubleValue3 =
            MC_CLASSkB.MC_METHOD5G(floatValue, entity.MC_FIELDxC, positionVec.MC_FIELDUA);
        matrixStack.MC_METHODdF(
            doubleValue - RenderHelper.x,
            doubleValue2 - RenderHelper.y,
            doubleValue3 - RenderHelper.z);
        MC_CLASSFC buffer =
            this.mcAA.MC_METHODiG().MC_METHODtG().MC_METHOD$Q(MC_CLASSCG.MC_FIELDbK);
        float floatValue2 = 1.0F;
        float floatValue3 = 1.0F;
        float floatValue4 = 1.0F;
        this.applyObject(matrixStack, buffer, entity, floatValue4, floatValue3, floatValue2);
        matrixStack.MC_METHODhF();
      }

      this.mcAA.MC_METHODiG().MC_METHODtG().MC_METHODAP(MC_CLASSCG.MC_FIELDbK);
    }
  }

  @Override
  public void applyObject(
      Object matrixStack,
      Object iVertexBuilder,
      Object minecraftValue2,
      float floatValue,
      float floatValue2,
      float floatValue3) {
    MC_CLASSPA minecraftValue;
    MC_CLASSbA matrixStack2 = (MC_CLASSbA) matrixStack;
    MC_CLASSFC iVertexBuilder2 = (MC_CLASSFC) iVertexBuilder;
    MC_CLASSaB boundingBox;
    FastArrayList fastArrayList;
    if ((boundingBox = (minecraftValue = (MC_CLASSPA) minecraftValue2).MC_METHODQE())
            instanceof CustomBoundingBox1_14
        && (fastArrayList = ((CustomBoundingBox1_14) boundingBox).getFastArrayList()) != null) {
      float renderPartialTicks = this.mcAA.MC_METHODKF();

      for (int index = 0; index < fastArrayList.getIndex(); index++) {
        double doubleValue =
            -MC_CLASSkB.MC_METHOD5G(
                renderPartialTicks, minecraftValue.MC_FIELDcD, minecraftValue.MC_METHOD3D());
        double doubleValue2 =
            -MC_CLASSkB.MC_METHOD5G(
                renderPartialTicks, minecraftValue.MC_FIELDdD, minecraftValue.MC_METHOD4D());
        double doubleValue3 =
            -MC_CLASSkB.MC_METHOD5G(
                renderPartialTicks, minecraftValue.MC_FIELDeD, minecraftValue.MC_METHOD5D());
        MC_CLASSaB offset =
            ((MC_CLASSaB) fastArrayList.getObject(index))
                .MC_METHODBC(doubleValue, doubleValue2, doubleValue3);
        MC_CLASSNB.MC_METHODmK(
            matrixStack2, iVertexBuilder2, offset, floatValue, floatValue2, floatValue3, 1.0F);
      }
    }
  }
}
