package com.doomsdayclient.render.pipeline;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.render.FramebufferAdapter;
import com.doomsdayclient.reflect.MemberAccessorBase;
import com.doomsdayclient.render.matrix.PoseStackOps;
import com.doomsdayclient.render.matrix.PoseStackProvider;
import com.doomsdayclient.render.shader.EntityOutlineShaderPass;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import net.minecraft.obf.MC_CLASS1A;
import net.minecraft.obf.MC_CLASS3A;
import net.minecraft.obf.MC_CLASS4A;
import net.minecraft.obf.MC_CLASSCB;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSdA;
import net.minecraft.obf.MC_CLASSlC;
import org.joml.Matrix4f;

public class EntityOutlinePipeline1_21_4 {
  private static final int INDEX = 519;
  private static final int COUNT = 515;
  private final MC_CLASSIA mcIA = MC_CLASSIA.MC_METHODDA();
  private boolean enabled;
  private MemberAccessorBase memberAccessorBase;
  private MC_CLASSdA mcdA;

  public boolean matchesMemberAccessorBase(
      MemberAccessorBase memberAccessorBase2,
      EntityOutlineShaderPass entityOutlineShaderPass,
      Object value,
      FramebufferAdapter framebufferAdapter,
      FramebufferAdapter framebufferAdapter2,
      FramebufferAdapter framebufferAdapter3) {
    ProtectedString minecraftMainrendertargetAccesso = null;
    if (memberAccessorBase2 == null) {
      minecraftMainrendertargetAccesso = StringTable.STR_MINECRAFT_MAINRENDERTARGET_ACCESSO;
    } else if (!entityOutlineShaderPass.isActive() || entityOutlineShaderPass.getObject() == null) {
      minecraftMainrendertargetAccesso = StringTable.STR_ENTITY_SOBEL_SHADER_IS_NOT_LOADED;
    } else if (!(value instanceof Matrix4f)) {
      minecraftMainrendertargetAccesso = StringTable.STR_PROJECTION_MATRIX_IS_NOT_READY;
    } else if (framebufferAdapter.getObject() == null
        || framebufferAdapter2.getObject() == null
        || framebufferAdapter3.getObject() == null) {
      minecraftMainrendertargetAccesso = StringTable.STR_FRAMEBUFFERS_ARE_NOT_MCFRAMEBUFFER2;
    }

    return this.matchesProtectedString(minecraftMainrendertargetAccesso);
  }

  public boolean matchesMemberAccessorBase(
      MemberAccessorBase memberAccessorBase2, FramebufferAdapter framebufferAdapter) {
    ProtectedString minecraftMainrendertargetAccesso = null;
    if (memberAccessorBase2 == null) {
      minecraftMainrendertargetAccesso = StringTable.STR_MINECRAFT_MAINRENDERTARGET_ACCESSO;
    } else if (framebufferAdapter.getObject() == null) {
      minecraftMainrendertargetAccesso = StringTable.STR_FRAMEBUFFER_IS_NOT_MCFRAMEBUFFER_12;
    }

    return this.matchesProtectedString(minecraftMainrendertargetAccesso);
  }

  private boolean matchesProtectedString(ProtectedString text) {
    if (text == null) {
      return true;
    } else {
      if (!this.enabled) {
        this.enabled = true;
        ClientLog.setProtectedCharSeque(
            new ProtectedStringBuilder(StringTable.STR_ESP_VULKAN).appendProtectedCharSeque(text));
      }

      return false;
    }
  }

  public void applyFramebufferAdapter(
      FramebufferAdapter framebufferAdapter, MemberAccessorBase memberAccessorBase2) {
    this.mcdA = this.mcIA.MC_METHOD$A();
    this.memberAccessorBase = memberAccessorBase2;
    memberAccessorBase2.writeObject(this.mcIA, (MC_CLASSdA) framebufferAdapter.getObject());
  }

  public void update() {
    if (this.memberAccessorBase != null) {
      this.memberAccessorBase.writeObject(this.mcIA, this.mcdA);
    }

    this.memberAccessorBase = null;
    this.mcdA = null;
  }

  public void applyEntityOutlineShade(
      EntityOutlineShaderPass entityOutlineShaderPass,
      FramebufferAdapter framebufferAdapter,
      int doubleValue,
      int doubleValue2,
      Object matrix4f) {
    MC_CLASSCB compiledShaderProgram = (MC_CLASSCB) entityOutlineShaderPass.getObject();
    entityOutlineShaderPass.setInt(framebufferAdapter.getCapacity());
    MC_CLASS4A.MC_METHODkG(519);
    MC_CLASS4A.MC_METHOD1D(compiledShaderProgram);
    MC_CLASS4A.MC_METHODlG();
    MC_CLASS4A.MC_METHODmG((Matrix4f) matrix4f, MC_CLASSlC.MC_FIELDpC);

    try {
      PoseStackOps poseStackOps;
      (poseStackOps =
              PoseStackProvider.computePoseStackOps(MC_CLASS1A.MC_FIELDZA, MC_CLASS3A.MC_FIELDaA))
          .createPoseStackOps(0.0, 0.0, 500.0)
          .execute();
      poseStackOps.createPoseStackOps((double) doubleValue, 0.0, 500.0).execute();
      poseStackOps.createPoseStackOps((double) doubleValue, (double) doubleValue2, 500.0).execute();
      poseStackOps.createPoseStackOps(0.0, (double) doubleValue2, 500.0).execute();
      PoseStackProvider.resetState();
    } finally {
      MC_CLASS4A.MC_METHODnG();
      MC_CLASS4A.MC_METHODkG(515);
    }
  }

  public void execute() {
    try {
      this.mcIA.MC_METHOD$A().MC_METHOD9B(false);
      MC_CLASS4A.MC_METHODDE();
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }
}
