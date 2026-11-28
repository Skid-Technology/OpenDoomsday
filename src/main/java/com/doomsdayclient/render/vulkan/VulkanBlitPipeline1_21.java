package com.doomsdayclient.render.vulkan;

import com.doomsdayclient.mc.physics.Vec3dAccess;
import com.doomsdayclient.module.helper.ClientSessionStateAdapter;
import com.doomsdayclient.render.texture.DynamicTexture;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.math.MathHelper;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.util.Optional;
import net.minecraft.obf.MC_CLASS2C;
import net.minecraft.obf.MC_CLASS3C;
import net.minecraft.obf.MC_CLASS7C;
import net.minecraft.obf.MC_CLASS9C;
import net.minecraft.obf.MC_CLASSHD;
import net.minecraft.obf.MC_CLASSIB;
import net.minecraft.obf.MC_CLASSOD;
import net.minecraft.obf.MC_CLASSVC;
import net.minecraft.obf.MC_CLASSVD;
import net.minecraft.obf.MC_CLASSWC;
import net.minecraft.obf.MC_CLASSZC;
import net.minecraft.obf.MC_CLASSfD;
import net.minecraft.obf.MC_CLASSiD;
import net.minecraft.obf.MC_CLASSjD;
import net.minecraft.obf.MC_CLASSoD;
import net.minecraft.obf.MC_CLASStC;

public final class VulkanBlitPipeline1_21 {
  private static final int INDEX = 15;
  private static final int COUNT = 11;
  private static VulkanBlitPipeline1_21 vulkanBlitPipeline1_21;
  private static MC_CLASSWC mcWC;
  private MC_CLASSVC mcVC;
  private MC_CLASSZC mcZC;
  private MC_CLASSVC mcVC2;
  private MC_CLASSZC mcZC2;
  private boolean enabled;
  private int index;
  private Object object;
  private Object object2;
  private static String string;

  public static VulkanBlitPipeline1_21 getVulkanBlitPipeline() {
    if (vulkanBlitPipeline1_21 == null) {
      vulkanBlitPipeline1_21 = new VulkanBlitPipeline1_21();
    }

    return vulkanBlitPipeline1_21;
  }

  public static void initialize() {
    if (vulkanBlitPipeline1_21 != null) {
      vulkanBlitPipeline1_21.reset3();
    }
  }

  public static MC_CLASSVC getMcVC() {
    VulkanBlitPipeline1_21 vulkanBlitPipeline1_212 = vulkanBlitPipeline1_21;
    return vulkanBlitPipeline1_21 != null && vulkanBlitPipeline1_212.index > 0
        ? (MC_CLASSVC) vulkanBlitPipeline1_212.object
        : null;
  }

  public static MC_CLASSZC getMcZC() {
    VulkanBlitPipeline1_21 vulkanBlitPipeline1_212 = vulkanBlitPipeline1_21;
    return vulkanBlitPipeline1_21 != null && vulkanBlitPipeline1_212.index > 0
        ? (MC_CLASSZC) vulkanBlitPipeline1_212.object2
        : null;
  }

  private static MC_CLASSWC getMcWC() {
    if (mcWC == null) {
      mcWC =
          MC_CLASSWC
              .MC_METHODTD(new MC_CLASSfD[0])
              .MC_METHODUD(StringTable.STR_PIPELINE_OVERLAY_LAYER_BLIT.readString())
              .MC_METHODVD(StringTable.STR_CORE_SCREENQUAD.readString())
              .MC_METHODWD(StringTable.STR_CORE_BLIT_SCREEN.readString())
              .MC_METHODaD(MC_CLASSiD.MC_METHODXD().MC_METHODYD(getString()).MC_METHODZD())
              .MC_METHODbD(
                  new MC_CLASSjD(Optional.of(MC_CLASSoD.MC_FIELDlC), MC_CLASSOD.MC_FIELD5B, 7))
              .MC_METHODcD(false)
              .MC_METHODdD(MC_CLASS7C.MC_FIELD8B)
              .MC_METHODeD();
    }

    return mcWC;
  }

  private static String getString() {
    if (string == null) {
      string = StringTable.STR_INSAMPLER.readString();
    }

    return string;
  }

  public final void update() {
    if (this.index++ <= 0) {
      MC_CLASSIB renderTarget;
      if ((renderTarget = (MC_CLASSIB) Vec3dAccess.getObject12()) != null
          && this.matchesInt(renderTarget.MC_FIELDXB, renderTarget.MC_FIELDYB)) {
        if (!this.enabled) {
          MC_CLASS2C.MC_METHODjB().MC_METHODkB().MC_METHODgD(this.mcVC, MC_CLASSVD.MC_METHODfD(0));
          this.enabled = true;
        }

        this.object = ClientSessionStateAdapter.unsafeFieldAccessor.readObject(renderTarget);
        this.object2 = ClientSessionStateAdapter.unsafeFieldAccessor3.readObject(renderTarget);
        ClientSessionStateAdapter.unsafeFieldAccessor.writeObject(renderTarget, this.mcVC);
        ClientSessionStateAdapter.unsafeFieldAccessor3.writeObject(renderTarget, this.mcZC);
      } else {
        this.object = null;
        this.object2 = null;
      }
    }
  }

  public final void refresh() {
    if (this.index > 0 && --this.index <= 0) {
      if (this.object != null) {
        MC_CLASSIB renderTarget = (MC_CLASSIB) Vec3dAccess.getObject12();
        ClientSessionStateAdapter.unsafeFieldAccessor.writeObject(renderTarget, this.object);
        ClientSessionStateAdapter.unsafeFieldAccessor3.writeObject(renderTarget, this.object2);
      }

      this.object = null;
      this.object2 = null;
    }
  }

  public final MC_CLASSZC readMcZC() {
    if (this.index > 0) {
      this.index = 1;
      this.refresh();
    }

    MC_CLASSIB renderTarget;
    if ((renderTarget = (MC_CLASSIB) Vec3dAccess.getObject12()) == null) {
      return null;
    } else {
      MC_CLASSVC colorTexture;
      if ((colorTexture = renderTarget.MC_METHOD$C()) != null
          && this.matchesInt(renderTarget.MC_FIELDXB, renderTarget.MC_FIELDYB)) {
        int width = this.mcVC2.MC_METHODdC(0);
        int height = this.mcVC2.MC_METHODeC(0);
        DynamicTexture dynamicTexture;
        if ((dynamicTexture = DynamicTexture.getDynamicTexture()) != null) {
          dynamicTexture.execute();
        }

        MC_CLASS3C commandEncoder;
        (commandEncoder = MC_CLASS2C.MC_METHODjB().MC_METHODkB())
            .MC_METHODUF(
                colorTexture,
                this.mcVC2,
                0,
                0,
                0,
                0,
                0,
                MathHelper.createInt(width, colorTexture.MC_METHODdC(0)),
                MathHelper.createInt(height, colorTexture.MC_METHODeC(0)));
        if (this.enabled) {
          {
            MC_CLASS9C renderPass =
                commandEncoder.MC_METHODIC(
                    UnsafeMemory.directBufferUtil, this.mcZC2, Optional.empty());

            try {
              renderPass.MC_METHODvB(getMcWC());
              MC_CLASS2C.MC_METHODwB(renderPass);
              renderPass.MC_METHODLC(
                  getString(),
                  this.mcZC,
                  MC_CLASS2C.MC_METHODJC().MC_METHODKC(MC_CLASSHD.MC_FIELDtB));
              renderPass.MC_METHODMC(3, 1, 0, 0);
            } finally {
              if (renderPass != null) {
                renderPass.MC_METHOD4B();
              }
            }
          }
        }

        return this.mcZC2;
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
      if (this.mcVC != null
          && !this.mcVC.MC_METHODcC()
          && this.mcVC.MC_METHODdC(0) == intValue
          && this.mcVC.MC_METHODeC(0) == intValue2) {
        return true;
      } else {
        this.reset2();
        MC_CLASStC device = MC_CLASS2C.MC_METHODjB();
        this.mcVC =
            device.MC_METHODfC(
                UnsafeMemory.directBufferUtil,
                15,
                MC_CLASSOD.MC_FIELD5B,
                intValue,
                intValue2,
                1,
                1);
        this.mcZC = device.MC_METHODgC(this.mcVC);
        this.mcVC2 =
            device.MC_METHODfC(
                UnsafeMemory.directBufferUtil,
                11,
                MC_CLASSOD.MC_FIELD5B,
                intValue,
                intValue2,
                1,
                1);
        this.mcZC2 = device.MC_METHODgC(this.mcVC2);
        this.enabled = false;
        return true;
      }
    } else {
      return false;
    }
  }

  private void reset2() {
    if (this.mcZC != null) {
      this.mcZC.MC_METHODhC();
      this.mcZC = null;
    }

    if (this.mcVC != null) {
      this.mcVC.MC_METHODiC();
      this.mcVC = null;
    }

    if (this.mcZC2 != null) {
      this.mcZC2.MC_METHODhC();
      this.mcZC2 = null;
    }

    if (this.mcVC2 != null) {
      this.mcVC2.MC_METHODiC();
      this.mcVC2 = null;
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
