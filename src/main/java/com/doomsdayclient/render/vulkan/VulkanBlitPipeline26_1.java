package com.doomsdayclient.render.vulkan;

import com.doomsdayclient.mc.physics.Vec3dAccess;
import com.doomsdayclient.module.helper.ClientSessionStateAdapter;
import com.doomsdayclient.render.texture.DynamicTexture;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.math.MathHelper;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.util.Optional;
import net.minecraft.obf.MC_CLASS3G;
import net.minecraft.obf.MC_CLASS4G;
import net.minecraft.obf.MC_CLASS5G;
import net.minecraft.obf.MC_CLASSJB;
import net.minecraft.obf.MC_CLASSKF;
import net.minecraft.obf.MC_CLASSLF;
import net.minecraft.obf.MC_CLASSPF;
import net.minecraft.obf.MC_CLASSRF;
import net.minecraft.obf.MC_CLASSWC;
import net.minecraft.obf.MC_CLASSXC;
import net.minecraft.obf.MC_CLASSaC;
import net.minecraft.obf.MC_CLASSaG;
import net.minecraft.obf.MC_CLASSdF;
import net.minecraft.obf.MC_CLASSjF;
import net.minecraft.obf.MC_CLASSsH;
import net.minecraft.obf.MC_CLASSuC;
import net.minecraft.obf.MC_CLASSzG;

public final class VulkanBlitPipeline26_1 {
  private static final int INDEX = 15;
  private static final int COUNT = 11;
  private static VulkanBlitPipeline26_1 vulkanBlitPipeline26_1;
  private static MC_CLASSXC mcXC;
  private MC_CLASSWC mcWC;
  private MC_CLASSaC mcaC;
  private MC_CLASSWC mcWC2;
  private MC_CLASSaC mcaC2;
  private boolean enabled;
  private int index;
  private Object object;
  private Object object2;
  private static String string;

  public static VulkanBlitPipeline26_1 getVulkanBlitPipeline() {
    if (vulkanBlitPipeline26_1 == null) {
      vulkanBlitPipeline26_1 = new VulkanBlitPipeline26_1();
    }

    return vulkanBlitPipeline26_1;
  }

  public static void initialize() {
    if (vulkanBlitPipeline26_1 != null) {
      vulkanBlitPipeline26_1.reset3();
    }
  }

  public static MC_CLASSWC getMcWC() {
    VulkanBlitPipeline26_1 vulkanBlitPipeline26_12 = vulkanBlitPipeline26_1;
    return vulkanBlitPipeline26_1 != null && vulkanBlitPipeline26_12.index > 0
        ? (MC_CLASSWC) vulkanBlitPipeline26_12.object
        : null;
  }

  public static MC_CLASSaC getMcaC() {
    VulkanBlitPipeline26_1 vulkanBlitPipeline26_12 = vulkanBlitPipeline26_1;
    return vulkanBlitPipeline26_1 != null && vulkanBlitPipeline26_12.index > 0
        ? (MC_CLASSaC) vulkanBlitPipeline26_12.object2
        : null;
  }

  private static MC_CLASSXC getMcXC() {
    if (mcXC == null) {
      mcXC =
          MC_CLASSXC
              .MC_METHOD4M(new MC_CLASSzG[0])
              .MC_METHOD5M(StringTable.STR_PIPELINE_OVERLAY_LAYER_BLIT.readString())
              .MC_METHOD6M(StringTable.STR_CORE_SCREENQUAD.readString())
              .MC_METHOD7M(StringTable.STR_CORE_BLIT_SCREEN.readString())
              .MC_METHOD$M(
                  MC_CLASS3G
                      .MC_METHOD8M()
                      .MC_METHOD9M(getString(), MC_CLASS4G.MC_FIELDIG)
                      .MC_METHOD0M())
              .MC_METHOD_M(
                  new MC_CLASS5G(Optional.of(MC_CLASSsH.MC_FIELDOK), MC_CLASSjF.MC_FIELDyF, 7))
              .MC_METHODAN(false)
              .MC_METHODBN(MC_CLASSPF.MC_FIELDJG)
              .MC_METHODCN();
    }

    return mcXC;
  }

  private static String getString() {
    if (string == null) {
      string = StringTable.STR_INSAMPLER.readString();
    }

    return string;
  }

  public final void update() {
    if (this.index++ <= 0) {
      MC_CLASSJB renderTarget;
      if ((renderTarget = (MC_CLASSJB) Vec3dAccess.getObject12()) != null
          && this.matchesInt(renderTarget.MC_FIELD0D, renderTarget.MC_FIELD$D)) {
        if (!this.enabled) {
          MC_CLASSKF.MC_METHODkI().MC_METHODlI().MC_METHODEN(this.mcWC, MC_CLASSaG.MC_METHODDN(0));
          this.enabled = true;
        }

        this.object = ClientSessionStateAdapter.unsafeFieldAccessor.readObject(renderTarget);
        this.object2 = ClientSessionStateAdapter.unsafeFieldAccessor3.readObject(renderTarget);
        ClientSessionStateAdapter.unsafeFieldAccessor.writeObject(renderTarget, this.mcWC);
        ClientSessionStateAdapter.unsafeFieldAccessor3.writeObject(renderTarget, this.mcaC);
      } else {
        this.object = null;
        this.object2 = null;
      }
    }
  }

  public final void refresh() {
    if (this.index > 0 && --this.index <= 0) {
      if (this.object != null) {
        MC_CLASSJB renderTarget = (MC_CLASSJB) Vec3dAccess.getObject12();
        ClientSessionStateAdapter.unsafeFieldAccessor.writeObject(renderTarget, this.object);
        ClientSessionStateAdapter.unsafeFieldAccessor3.writeObject(renderTarget, this.object2);
      }

      this.object = null;
      this.object2 = null;
    }
  }

  public final MC_CLASSaC readMcaC() {
    if (this.index > 0) {
      this.index = 1;
      this.refresh();
    }

    MC_CLASSJB renderTarget;
    if ((renderTarget = (MC_CLASSJB) Vec3dAccess.getObject12()) == null) {
      return null;
    } else {
      MC_CLASSWC colorTexture;
      if ((colorTexture = renderTarget.MC_METHODuL()) != null
          && this.matchesInt(renderTarget.MC_FIELD0D, renderTarget.MC_FIELD$D)) {
        int width = this.mcWC2.MC_METHODnJ(0);
        int height = this.mcWC2.MC_METHODoJ(0);
        DynamicTexture dynamicTexture;
        if ((dynamicTexture = DynamicTexture.getDynamicTexture()) != null) {
          dynamicTexture.execute();
        }

        MC_CLASSLF commandEncoder;
        (commandEncoder = MC_CLASSKF.MC_METHODkI().MC_METHODlI())
            .MC_METHODhT(
                colorTexture,
                this.mcWC2,
                0,
                0,
                0,
                0,
                0,
                MathHelper.createInt(width, colorTexture.MC_METHODnJ(0)),
                MathHelper.createInt(height, colorTexture.MC_METHODoJ(0)));
        if (this.enabled) {
          {
            MC_CLASSRF renderPass =
                commandEncoder.MC_METHODSJ(
                    UnsafeMemory.directBufferUtil, this.mcaC2, Optional.empty());

            try {
              renderPass.MC_METHODyI(MC_CLASSKF.MC_METHODxI(getMcXC()));
              MC_CLASSKF.MC_METHODzI(renderPass);
              renderPass.MC_METHODVJ(
                  getString(),
                  this.mcaC,
                  MC_CLASSKF.MC_METHODTJ().MC_METHODUJ(MC_CLASSdF.MC_FIELDOE));
              renderPass.MC_METHODWJ(3, 1, 0, 0);
            } finally {
              if (renderPass != null) {
                renderPass.MC_METHOD7I();
              }
            }
          }
        }

        return this.mcaC2;
      } else {
        return null;
      }
    }
  }

  public final void clearState() {
    this.enabled = false;
  }

  private boolean matchesInt(int intValue, int intValue2) {
    if (intValue > 0 && intValue2 > 0) {
      if (this.mcWC != null
          && !this.mcWC.MC_METHODmJ()
          && this.mcWC.MC_METHODnJ(0) == intValue
          && this.mcWC.MC_METHODoJ(0) == intValue2) {
        return true;
      } else {
        this.reset2();
        MC_CLASSuC device = MC_CLASSKF.MC_METHODkI();
        this.mcWC =
            device.MC_METHODpJ(
                UnsafeMemory.directBufferUtil,
                15,
                MC_CLASSjF.MC_FIELDyF,
                intValue,
                intValue2,
                1,
                1);
        this.mcaC = device.MC_METHODqJ(this.mcWC);
        this.mcWC2 =
            device.MC_METHODpJ(
                UnsafeMemory.directBufferUtil,
                11,
                MC_CLASSjF.MC_FIELDyF,
                intValue,
                intValue2,
                1,
                1);
        this.mcaC2 = device.MC_METHODqJ(this.mcWC2);
        this.enabled = false;
        return true;
      }
    } else {
      return false;
    }
  }

  private void reset2() {
    if (this.mcaC != null) {
      this.mcaC.MC_METHODrJ();
      this.mcaC = null;
    }

    if (this.mcWC != null) {
      this.mcWC.MC_METHODsJ();
      this.mcWC = null;
    }

    if (this.mcaC2 != null) {
      this.mcaC2.MC_METHODrJ();
      this.mcaC2 = null;
    }

    if (this.mcWC2 != null) {
      this.mcWC2.MC_METHODsJ();
      this.mcWC2 = null;
    }
  }

  public final void reset3() {
    if (this.index > 0) {
      this.index = 1;
      this.refresh();
    }

    this.reset2();
    this.enabled = false;
  }
}
