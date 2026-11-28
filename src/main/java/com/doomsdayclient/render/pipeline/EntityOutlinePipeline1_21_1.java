package com.doomsdayclient.render.pipeline;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.render.FramebufferAdapter;
import com.doomsdayclient.reflect.MemberAccessorBase;
import com.doomsdayclient.reflect.MethodInvoker;
import com.doomsdayclient.reflect.ReflectionBinding;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.render.matrix.PoseStackOps;
import com.doomsdayclient.render.matrix.PoseStackProvider;
import com.doomsdayclient.render.shader.EntityOutlineShaderPass;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import net.minecraft.obf.MC_CLASS2A;
import net.minecraft.obf.MC_CLASS4A;
import net.minecraft.obf.MC_CLASS5A;
import net.minecraft.obf.MC_CLASS7A;
import net.minecraft.obf.MC_CLASSLA;

public class EntityOutlinePipeline1_21_1 {
  private static final int INDEX = 4;
  private static final int COUNT = 519;
  private static final int SIZE = 515;
  private final MC_CLASSLA mcLA = MC_CLASSLA.MC_METHODBA();
  private MethodInvoker methodInvoker;
  private boolean enabled;
  private boolean active;
  private MemberAccessorBase memberAccessorBase;
  private MC_CLASS4A mc4A;

  public boolean matchesMemberAccessorBase(
      MemberAccessorBase memberAccessorBase2,
      EntityOutlineShaderPass entityOutlineShaderPass,
      FramebufferAdapter framebufferAdapter,
      FramebufferAdapter framebufferAdapter2,
      FramebufferAdapter framebufferAdapter3) {
    ProtectedString minecraftMainrendertargetAccesso = null;
    if (memberAccessorBase2 == null) {
      minecraftMainrendertargetAccesso = StringTable.STR_MINECRAFT_MAINRENDERTARGET_ACCESSO;
    } else if (!entityOutlineShaderPass.isActive()) {
      minecraftMainrendertargetAccesso = StringTable.STR_ENTITY_OUTLINE_SHADER_IS_NOT_LOADE;
    } else if (framebufferAdapter.getObject() == null
        || framebufferAdapter2.getObject() == null
        || framebufferAdapter3.getObject() == null) {
      minecraftMainrendertargetAccesso = StringTable.STR_FRAMEBUFFERS_ARE_NOT_MCFRAMEBUFFER;
    }

    return this.matchesProtectedString(minecraftMainrendertargetAccesso);
  }

  public boolean matchesMemberAccessorBase(
      MemberAccessorBase memberAccessorBase2, FramebufferAdapter framebufferAdapter) {
    ProtectedString minecraftMainrendertargetAccesso = null;
    if (memberAccessorBase2 == null) {
      minecraftMainrendertargetAccesso = StringTable.STR_MINECRAFT_MAINRENDERTARGET_ACCESSO;
    } else if (framebufferAdapter.getObject() == null) {
      minecraftMainrendertargetAccesso = StringTable.STR_FRAMEBUFFER_IS_NOT_MCFRAMEBUFFER_1;
    }

    return this.matchesProtectedString(minecraftMainrendertargetAccesso);
  }

  private boolean matchesProtectedString(ProtectedString text) {
    if (text == null) {
      return true;
    } else {
      if (!this.active) {
        this.active = true;
        ClientLog.setProtectedCharSeque(
            new ProtectedStringBuilder(StringTable.STR_ESP_VULKAN).appendProtectedCharSeque(text));
      }

      return false;
    }
  }

  public void applyFramebufferAdapter(
      FramebufferAdapter framebufferAdapter, MemberAccessorBase memberAccessorBase2) {
    this.mc4A = this.mcLA.MC_METHOD2A();
    this.memberAccessorBase = memberAccessorBase2;
    memberAccessorBase2.writeObject(this.mcLA, (MC_CLASS4A) framebufferAdapter.getObject());
  }

  public void update() {
    if (this.memberAccessorBase != null) {
      this.memberAccessorBase.writeObject(this.mcLA, this.mc4A);
    }

    this.memberAccessorBase = null;
    this.mc4A = null;
  }

  public void applyEntityOutlineShade(
      EntityOutlineShaderPass entityOutlineShaderPass,
      FramebufferAdapter framebufferAdapter,
      int doubleValue,
      int doubleValue2) {
    entityOutlineShaderPass.setInt(framebufferAdapter.getCapacity());
    entityOutlineShaderPass.update();
    this.refresh();
    MC_CLASS2A.MC_METHODwG(519);

    try {
      entityOutlineShaderPass.tick();
      PoseStackOps poseStackOps;
      (poseStackOps =
              PoseStackProvider.computePoseStackOps(MC_CLASS5A.MC_FIELDjA, MC_CLASS7A.MC_FIELDMB))
          .createPoseStackOps(0.0, 0.0, 500.0)
          .execute();
      poseStackOps.createPoseStackOps((double) doubleValue, 0.0, 500.0).execute();
      poseStackOps.createPoseStackOps((double) doubleValue, (double) doubleValue2, 500.0).execute();
      poseStackOps.createPoseStackOps(0.0, (double) doubleValue2, 500.0).execute();
      PoseStackProvider.cleanup();
    } finally {
      entityOutlineShaderPass.update();
      MC_CLASS2A.MC_METHODwG(515);
    }
  }

  public void execute() {
    try {
      FramebufferAdapter.onBoolean(false);
      MC_CLASS2A.MC_METHODnF();
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }

  private void refresh() {
    if (!this.enabled) {
      this.enabled = true;

      try {
        Object reflectionBinding;
        if ((reflectionBinding =
                    Reflector.getObject(StringTable.STR_NET_VULKANMOD_VULKAN_VRENDERSYSTEM))
                != null
            && (reflectionBinding =
                    Reflector.createReflectionBinding(
                        reflectionBinding,
                        StringTable.STR_SETPRIMITIVETOPOLOGYGL,
                        StringTable.STR_I_V,
                        true))
                != null) {
          this.methodInvoker = Reflector.getJvmMethodInvoker((ReflectionBinding) reflectionBinding);
        }
      } catch (Throwable exception) {
        ClientLog.applyThrowable(exception);
      }
    }

    if (this.methodInvoker != null) {
      try {
        this.methodInvoker.createObject(null, 4);
        return;
      } catch (Throwable exception2) {
        ClientLog.applyThrowable(exception2);
        this.methodInvoker = null;
      }
    }
  }
}
