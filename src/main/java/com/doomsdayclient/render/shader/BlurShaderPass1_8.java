package com.doomsdayclient.render.shader;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.render.FramebufferAdapter;
import com.doomsdayclient.render.TesselatorHelper;
import java.util.List;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSUE;
import net.minecraft.obf.MC_CLASSVE;
import net.minecraft.obf.MC_CLASSWE;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.vector.Matrix4f;

public class BlurShaderPass1_8 extends BlurShaderPass {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public final MC_CLASSUE[] mcUEs = new MC_CLASSUE[2];
  public Object object;
  public MC_CLASSUE mcUE;
  public boolean enabled;
  public final Matrix4f matrix4f = new Matrix4f();
  public int height;
  public int y;

  @Override
  public void execute() {
    if (this.mcUE == null && !this.enabled) {
      this.enabled = true;

      try {
        this.mcUE = new MC_CLASSUE(this.mcAA.MC_METHODWF(), getString7());
        this.enabled = false;
      } catch (Throwable exception) {
        ClientLog.applyThrowable(exception);
      }
    }

    if (this.mcUE != null) {
      this.mcUEs[0] = this.mcUE;
      this.mcUEs[1] = this.mcUE;
    } else {
      Object object2;
      if ((object2 =
              super.moduleManager.combatStateAdapter.memberAccessorBase33.readObject(
                  this.mcAA.MC_FIELDSB))
          != this.object) {
        this.object = object2;
        this.mcUEs[0] = null;
        this.mcUEs[1] = null;
        if (object2 != null) {
          List<?> shaderPasses =
              (List<?>)
                  super.moduleManager.combatStateAdapter.memberAccessorBase34.readObject(object2);
          if (shaderPasses != null) {
            int count2 = 0;

            for (int shaderPassIndex = 0;
                shaderPassIndex < shaderPasses.size() && count2 < 2;
                shaderPassIndex++) {
              MC_CLASSUE shaderManager =
                  ((MC_CLASSWE) shaderPasses.get(shaderPassIndex)).MC_METHODlK();
              if (matchesObject(
                  super.moduleManager.combatStateAdapter.memberAccessorBase35.readObject(
                      shaderManager))) {
                this.mcUEs[count2++] = shaderManager;
              }
            }

            if (count2 < 2) {
              this.mcUEs[0] = null;
              this.mcUEs[1] = null;
            }
          }
        }
      }
    }
  }

  @Override
  public void update() {
    super.update();
    if (this.mcUE != null) {
      this.mcUE.MC_METHODbO();
      this.mcUE = null;
      this.enabled = false;
    }
  }

  @Override
  public boolean isActive() {
    return (this.mcUEs[0] != null && this.mcUEs[1] != null);
  }

  @Override
  public int getInt() {
    return this.mcAA.MC_FIELDVA;
  }

  @Override
  public int readInt() {
    return this.mcAA.MC_FIELDWA;
  }

  private void applyInt(int height2, int y2) {
    if (height2 != this.height || y2 != this.y) {
      this.matrix4f.setIdentity();
      this.matrix4f.m00 = 2.0F / height2;
      this.matrix4f.m11 = 2.0F / -y2;
      this.matrix4f.m22 = -0.0020001999F;
      this.matrix4f.m33 = 1.0F;
      this.matrix4f.m03 = -1.0F;
      this.matrix4f.m13 = 1.0F;
      this.matrix4f.m23 = -1.0001999F;
      this.height = height2;
      this.y = y2;
    }
  }

  @Override
  public boolean isValid() {
    FramebufferAdapter framebufferTarget3 = (FramebufferAdapter) super.framebufferTarget;
    FramebufferAdapter framebufferTarget22 = (FramebufferAdapter) super.framebufferTarget2;
    int index2 = super.index;
    int count2 = super.count;
    this.applyInt(index2, count2);
    FramebufferAdapter.onBoolean(false);
    TesselatorHelper.setInt(framebufferTarget3.getCapacity());
    GL11.glCopyTexSubImage2D(
        3553, 0, super.size, super.length, super.size, super.length, super.capacity, super.offset);
    GL11.glMatrixMode(5889);
    GL11.glPushMatrix();
    GL11.glLoadIdentity();
    GL11.glOrtho(0.0, index2, count2, 0.0, 1000.0, 3000.0);
    GL11.glMatrixMode(5888);
    GL11.glPushMatrix();
    GL11.glLoadIdentity();
    GL11.glTranslatef(0.0F, 0.0F, -2000.0F);
    GL11.glTexEnvi(8960, 8704, 8448);
    MC_CLASSIA.MC_METHODdE();
    MC_CLASSIA.MC_METHODSF();
    MC_CLASSIA.MC_METHOD7D();
    MC_CLASSIA.MC_METHODRF();
    MC_CLASSIA.MC_METHODUF(1.0F, 1.0F, 1.0F, 1.0F);
    GL11.glEnable(3089);

    try {
      GL11.glScissor(super.size, super.length, super.capacity, super.offset);

      for (int index3 = 0; index3 < 2; index3++) {
        MC_CLASSUE shaderManager = this.mcUEs[0];
        float floatValue = 0.0F;
        float floatValue2 = 1.0F;
        MC_CLASSUE shaderManager2 = shaderManager;
        this.applyMcUE(
            shaderManager2,
            framebufferTarget3,
            framebufferTarget22,
            index2,
            count2,
            floatValue2,
            floatValue);
        shaderManager = this.mcUEs[1];
        float floatValue3 = 1.0F;
        float floatValue4 = 0.0F;
        this.applyMcUE(
            shaderManager,
            framebufferTarget22,
            framebufferTarget3,
            index2,
            count2,
            floatValue4,
            floatValue3);
      }

      if (super.active) {
        FramebufferAdapter.onBoolean(true);
        GL11.glScissor(super.delay, super.ticks, super.color, super.width);
        framebufferTarget3.applyInt(255, 255, 255, 255);
      } else {
        this.render(framebufferTarget3, index2, count2);
      }
    } finally {
      GL11.glDisable(3089);
      this.setMcUE(this.mcUEs[0]);
      this.setMcUE(this.mcUEs[1]);
      GL11.glMatrixMode(5889);
      GL11.glPopMatrix();
      GL11.glMatrixMode(5888);
      GL11.glPopMatrix();
      MC_CLASSIA.MC_METHODZF();
      MC_CLASSIA.MC_METHODUF(1.0F, 1.0F, 1.0F, 1.0F);
      FramebufferAdapter.onBoolean(true);
    }

    return true;
  }

  private void applyMcUE(
      MC_CLASSUE shaderManager,
      FramebufferAdapter framebufferAdapter,
      FramebufferAdapter framebufferAdapter2,
      int intValue,
      int intValue2,
      float floatValue,
      float floatValue2) {
    framebufferAdapter2.applyBoolean(true);
    Matrix4f matrix4f2 = this.matrix4f;
    MC_CLASSVE shaderUniform;
    if ((shaderUniform = shaderManager.MC_METHODmK(getString())) != null) {
      shaderUniform.MC_METHODnK(
          matrix4f2.m00,
          matrix4f2.m01,
          matrix4f2.m02,
          matrix4f2.m03,
          matrix4f2.m10,
          matrix4f2.m11,
          matrix4f2.m12,
          matrix4f2.m13,
          matrix4f2.m20,
          matrix4f2.m21,
          matrix4f2.m22,
          matrix4f2.m23,
          matrix4f2.m30,
          matrix4f2.m31,
          matrix4f2.m32,
          matrix4f2.m33);
    }

    MC_CLASSVE shaderUniform2;
    if ((shaderUniform2 = shaderManager.MC_METHODmK(readString())) != null) {
      shaderUniform2.MC_METHODoK(intValue, intValue2);
    }

    MC_CLASSVE shaderUniform3;
    if ((shaderUniform3 = shaderManager.MC_METHODmK(buildString())) != null) {
      shaderUniform3.MC_METHODoK(intValue, intValue2);
    }

    MC_CLASSVE shaderUniform4;
    if ((shaderUniform4 = shaderManager.MC_METHODmK(createString())) != null) {
      shaderUniform4.MC_METHODaO(super.x);
    }

    MC_CLASSVE shaderUniform5;
    if (shaderManager == this.mcUE
        && (shaderUniform5 = shaderManager.MC_METHODmK(computeString())) != null) {
      shaderUniform5.MC_METHODoK(floatValue, floatValue2);
    }

    shaderManager.MC_METHODrK(getString3(), framebufferAdapter.getCapacity());
    shaderManager.MC_METHODpK();
    framebufferAdapter.applyInt(255, 255, 255, 255);
    shaderManager.MC_METHODqK();
  }

  private void setMcUE(MC_CLASSUE mcUE2) {
    MC_CLASSVE shaderUniform;
    if (mcUE2 != null
        && mcUE2 != this.mcUE
        && (shaderUniform = mcUE2.MC_METHODmK(createString())) != null) {
      shaderUniform.MC_METHODaO(2.0F);
    }
  }

  private void render(FramebufferAdapter framebufferAdapter, int intValue, int intValue2) {
    framebufferAdapter.applyBoolean(true);
    GL11.glScissor(super.delay, super.ticks, super.color, super.width);
    MC_CLASSIA.MC_METHODNF(false, false, false, true);
    MC_CLASSIA.MC_METHODDI();
    MC_CLASSIA.MC_METHODUF(1.0F, 1.0F, 1.0F, 1.0F);
    GL11.glBegin(7);
    GL11.glVertex2f(0.0F, 0.0F);
    GL11.glVertex2f(0.0F, intValue2);
    GL11.glVertex2f(intValue, intValue2);
    GL11.glVertex2f(intValue, 0.0F);
    GL11.glEnd();
    MC_CLASSIA.MC_METHODRF();
    MC_CLASSIA.MC_METHODNF(true, true, true, true);
  }
}
