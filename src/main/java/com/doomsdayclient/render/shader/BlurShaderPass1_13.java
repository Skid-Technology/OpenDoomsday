package com.doomsdayclient.render.shader;

import com.doomsdayclient.mc.render.FramebufferAdapter;
import com.doomsdayclient.render.TesselatorHelper;
import java.util.List;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASS_B;
import net.minecraft.obf.MC_CLASSrC;
import net.minecraft.obf.MC_CLASStC;
import net.minecraft.obf.MC_CLASSwE;
import net.minecraft.obf.MC_CLASSxE;
import net.minecraft.obf.MC_CLASSyE;
import net.minecraft.obf.MC_CLASSzE;
import org.lwjgl.opengl.GL11;

public class BlurShaderPass1_13 extends BlurShaderPass {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public final MC_CLASSwE[] mcwEs = new MC_CLASSwE[2];
  public Object object;
  public MC_CLASSyE mcyE;
  public int height;
  public int y;

  @Override
  public void execute() {
    Object object2;
    if ((object2 =
            super.moduleManager.movementStateAdapter.memberAccessorBase28.readObject(
                this.mcAA.MC_FIELDPB))
        != this.object) {
      this.object = object2;
      this.mcwEs[0] = null;
      this.mcwEs[1] = null;
      if (object2 != null) {
        List<?> shaderPasses =
            (List<?>)
                super.moduleManager.movementStateAdapter.memberAccessorBase29.readObject(object2);
        if (shaderPasses != null) {
          int count2 = 0;

          for (int shaderPassIndex = 0;
              shaderPassIndex < shaderPasses.size() && count2 < 2;
              shaderPassIndex++) {
            MC_CLASSwE shaderManager =
                ((MC_CLASSzE) shaderPasses.get(shaderPassIndex)).MC_METHODWL();
            if (matchesObject(
                super.moduleManager.movementStateAdapter.memberAccessorBase30.readObject(
                    shaderManager))) {
              this.mcwEs[count2++] = shaderManager;
            }
          }

          if (count2 < 2) {
            this.mcwEs[0] = null;
            this.mcwEs[1] = null;
          }
        }
      }
    }
  }

  @Override
  public boolean isActive() {
    return (this.mcwEs[0] != null && this.mcwEs[1] != null);
  }

  @Override
  public int getInt() {
    return this.mcAA.MC_FIELDUA.MC_METHODBE();
  }

  @Override
  public int readInt() {
    return this.mcAA.MC_FIELDUA.MC_METHODCE();
  }

  @Override
  public Object getObject() {
    return this.mcAA.MC_METHODGE();
  }

  @Override
  public boolean isValid() {
    FramebufferAdapter framebufferTarget3 = (FramebufferAdapter) super.framebufferTarget;
    FramebufferAdapter framebufferTarget22 = (FramebufferAdapter) super.framebufferTarget2;
    int height2 = super.index;
    int y2 = super.count;
    if (this.mcyE == null || height2 != this.height || y2 != this.y) {
      this.mcyE = MC_CLASSyE.MC_METHODZL(height2, y2, 0.1F, 1000.0F);
      this.height = height2;
      this.y = y2;
    }

    FramebufferAdapter.onBoolean(false);
    TesselatorHelper.setInt(framebufferTarget3.getCapacity());
    GL11.glCopyTexSubImage2D(
        3553, 0, super.size, super.length, super.size, super.length, super.capacity, super.offset);
    GL11.glMatrixMode(5889);
    GL11.glPushMatrix();
    GL11.glLoadIdentity();
    GL11.glOrtho(0.0, height2, y2, 0.0, 1000.0, 3000.0);
    GL11.glMatrixMode(5888);
    GL11.glPushMatrix();
    GL11.glLoadIdentity();
    GL11.glTranslatef(0.0F, 0.0F, -2000.0F);
    GL11.glTexEnvi(8960, 8704, 8448);
    MC_CLASSPA.MC_METHODsE();
    MC_CLASSPA.MC_METHODsF();
    MC_CLASSPA.MC_METHODKE();
    MC_CLASSPA.MC_METHODrF();
    MC_CLASSPA.MC_METHODuF(1.0F, 1.0F, 1.0F, 1.0F);
    GL11.glEnable(3089);

    try {
      GL11.glScissor(super.size, super.length, super.capacity, super.offset);

      for (int index2 = 0; index2 < 2; index2++) {
        this.applyMcwE(this.mcwEs[0], framebufferTarget3, framebufferTarget22, height2, y2);
        this.applyMcwE(this.mcwEs[1], framebufferTarget22, framebufferTarget3, height2, y2);
      }

      if (super.active) {
        FramebufferAdapter.onBoolean(true);
        GL11.glScissor(super.delay, super.ticks, super.color, super.width);
        MC_CLASSPA.MC_METHODrF();
        framebufferTarget3.applyInt(255, 255, 255, 255);
      } else {
        this.render(framebufferTarget3, height2, y2);
      }
    } finally {
      GL11.glDisable(3089);
      setMcwE(this.mcwEs[0]);
      setMcwE(this.mcwEs[1]);
      GL11.glMatrixMode(5889);
      GL11.glPopMatrix();
      GL11.glMatrixMode(5888);
      GL11.glPopMatrix();
      MC_CLASSPA.MC_METHOD1F();
      MC_CLASSPA.MC_METHODuF(1.0F, 1.0F, 1.0F, 1.0F);
      FramebufferAdapter.onBoolean(true);
    }

    return true;
  }

  private void applyMcwE(
      MC_CLASSwE shaderManager,
      FramebufferAdapter framebufferAdapter,
      FramebufferAdapter framebufferAdapter2,
      int intValue,
      int intValue2) {
    framebufferAdapter2.applyBoolean(true);
    MC_CLASSxE shaderUniform;
    if ((shaderUniform = shaderManager.MC_METHODXL(getString())) != null) {
      shaderUniform.MC_METHODaL(this.mcyE);
    }

    MC_CLASSxE shaderUniform2;
    if ((shaderUniform2 = shaderManager.MC_METHODXL(readString())) != null) {
      shaderUniform2.MC_METHODbL(intValue, intValue2);
    }

    MC_CLASSxE shaderUniform3;
    if ((shaderUniform3 = shaderManager.MC_METHODXL(buildString())) != null) {
      shaderUniform3.MC_METHODbL(intValue, intValue2);
    }

    MC_CLASSxE shaderUniform4;
    if ((shaderUniform4 = shaderManager.MC_METHODXL(createString())) != null) {
      shaderUniform4.MC_METHODpP(super.x);
    }

    shaderManager.MC_METHODcL(getString3(), framebufferAdapter.getCapacity());
    shaderManager.MC_METHODdL();
    MC_CLASSrC instance;
    MC_CLASS_B buffer;
    (buffer = (instance = MC_CLASSrC.MC_METHODAF()).MC_METHODBF())
        .MC_METHODCF(7, MC_CLASStC.MC_FIELDbI);
    buffer.MC_METHODDF(0.0, 0.0, 0.0).MC_METHODeL(255, 255, 255, 255).MC_METHODFF();
    buffer.MC_METHODDF(intValue, 0.0, 0.0).MC_METHODeL(255, 255, 255, 255).MC_METHODFF();
    buffer.MC_METHODDF(intValue, intValue2, 0.0).MC_METHODeL(255, 255, 255, 255).MC_METHODFF();
    buffer.MC_METHODDF(0.0, intValue2, 0.0).MC_METHODeL(255, 255, 255, 255).MC_METHODFF();
    instance.MC_METHODGF();
    shaderManager.MC_METHODfL();
  }

  private static void setMcwE(MC_CLASSwE mcwE) {
    MC_CLASSxE shaderUniform;
    if (mcwE != null && (shaderUniform = mcwE.MC_METHODXL(createString())) != null) {
      shaderUniform.MC_METHODpP(2.0F);
    }
  }

  private void render(FramebufferAdapter framebufferAdapter, int intValue, int intValue2) {
    framebufferAdapter.applyBoolean(true);
    GL11.glScissor(super.delay, super.ticks, super.color, super.width);
    MC_CLASSPA.MC_METHODnF(false, false, false, true);
    MC_CLASSPA.MC_METHODkI();
    MC_CLASSPA.MC_METHODuF(1.0F, 1.0F, 1.0F, 1.0F);
    GL11.glBegin(7);
    GL11.glVertex2f(0.0F, 0.0F);
    GL11.glVertex2f(0.0F, intValue2);
    GL11.glVertex2f(intValue, intValue2);
    GL11.glVertex2f(intValue, 0.0F);
    GL11.glEnd();
    MC_CLASSPA.MC_METHODrF();
    MC_CLASSPA.MC_METHODnF(true, true, true, true);
  }
}
