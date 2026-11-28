package com.doomsdayclient.render.shader;

import com.doomsdayclient.mc.render.FramebufferAdapter;
import com.doomsdayclient.render.TesselatorHelper;
import java.util.List;
import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSJB;
import net.minecraft.obf.MC_CLASSKB;
import net.minecraft.obf.MC_CLASSMB;
import net.minecraft.obf.MC_CLASSTC;
import net.minecraft.obf.MC_CLASSUC;
import net.minecraft.obf.MC_CLASSVC;
import net.minecraft.obf.MC_CLASSXC;
import org.lwjgl.opengl.GL11;

public class BlurShaderPass1_14 extends BlurShaderPass {
  public MC_CLASSCA mcCA = MC_CLASSCA.MC_METHODCA();
  public final MC_CLASSTC[] mcTCs = new MC_CLASSTC[2];
  public Object object;
  public MC_CLASSVC mcVC;
  public int height;
  public int y;

  @Override
  public void execute() {
    Object object2;
    if ((object2 =
            super.moduleManager.worldStateAdapter.memberAccessorBase69.readObject(
                this.mcCA.MC_FIELDHD))
        != this.object) {
      this.object = object2;
      this.mcTCs[0] = null;
      this.mcTCs[1] = null;
      if (object2 != null) {
        List<?> shaderPasses =
            (List<?>)
                super.moduleManager.worldStateAdapter.memberAccessorBase70.readObject(object2);
        if (shaderPasses != null) {
          int count2 = 0;

          for (int shaderPassIndex = 0;
              shaderPassIndex < shaderPasses.size() && count2 < 2;
              shaderPassIndex++) {
            MC_CLASSTC shaderManager =
                ((MC_CLASSXC) shaderPasses.get(shaderPassIndex)).MC_METHODqF();
            if (matchesObject(
                super.moduleManager.worldStateAdapter.memberAccessorBase71.readObject(
                    shaderManager))) {
              this.mcTCs[count2++] = shaderManager;
            }
          }

          if (count2 < 2) {
            this.mcTCs[0] = null;
            this.mcTCs[1] = null;
          }
        }
      }
    }
  }

  @Override
  public boolean isActive() {
    return (this.mcTCs[0] != null && this.mcTCs[1] != null);
  }

  @Override
  public int getInt() {
    return this.mcCA.MC_FIELDAA.MC_METHOD9A();
  }

  @Override
  public int readInt() {
    return this.mcCA.MC_FIELDAA.MC_METHOD0A();
  }

  @Override
  public Object getObject() {
    return this.mcCA.MC_METHOD3C();
  }

  @Override
  public boolean isValid() {
    FramebufferAdapter framebufferTarget3 = (FramebufferAdapter) super.framebufferTarget;
    FramebufferAdapter framebufferTarget22 = (FramebufferAdapter) super.framebufferTarget2;
    int height2 = super.index;
    int y2 = super.count;
    if (this.mcVC == null || height2 != this.height || y2 != this.y) {
      this.mcVC = MC_CLASSVC.MC_METHODuF(height2, y2, 0.1F, 1000.0F);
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
    MC_CLASSGA.MC_METHODhB();
    MC_CLASSGA.MC_METHODwC();
    MC_CLASSGA.MC_METHODoB();
    MC_CLASSGA.MC_METHODvC();
    MC_CLASSGA.MC_METHODyC(1.0F, 1.0F, 1.0F, 1.0F);
    GL11.glEnable(3089);

    try {
      GL11.glScissor(super.size, super.length, super.capacity, super.offset);

      for (int index2 = 0; index2 < 2; index2++) {
        this.applyMcTC(this.mcTCs[0], framebufferTarget3, framebufferTarget22, height2, y2);
        this.applyMcTC(this.mcTCs[1], framebufferTarget22, framebufferTarget3, height2, y2);
      }

      if (super.active) {
        FramebufferAdapter.onBoolean(true);
        GL11.glScissor(super.delay, super.ticks, super.color, super.width);
        MC_CLASSGA.MC_METHODvC();
        framebufferTarget3.applyInt(255, 255, 255, 255);
      } else {
        this.render(framebufferTarget3, height2, y2);
      }
    } finally {
      GL11.glDisable(3089);
      setMcTC(this.mcTCs[0]);
      setMcTC(this.mcTCs[1]);
      GL11.glMatrixMode(5889);
      GL11.glPopMatrix();
      GL11.glMatrixMode(5888);
      GL11.glPopMatrix();
      MC_CLASSGA.MC_METHOD7C();
      MC_CLASSGA.MC_METHODyC(1.0F, 1.0F, 1.0F, 1.0F);
      FramebufferAdapter.onBoolean(true);
    }

    return true;
  }

  private void applyMcTC(
      MC_CLASSTC shaderInstance,
      FramebufferAdapter framebufferAdapter,
      FramebufferAdapter framebufferAdapter2,
      int intValue,
      int intValue2) {
    framebufferAdapter2.applyBoolean(true);
    MC_CLASSUC shaderUniform;
    if ((shaderUniform = (MC_CLASSUC) shaderInstance.MC_METHODrF(getString())) != null) {
      shaderUniform.MC_METHODvF(this.mcVC);
    }

    MC_CLASSUC shaderUniform2;
    if ((shaderUniform2 = (MC_CLASSUC) shaderInstance.MC_METHODrF(readString())) != null) {
      shaderUniform2.MC_METHODwF(intValue, intValue2);
    }

    MC_CLASSUC shaderUniform3;
    if ((shaderUniform3 = (MC_CLASSUC) shaderInstance.MC_METHODrF(buildString())) != null) {
      shaderUniform3.MC_METHODwF(intValue, intValue2);
    }

    MC_CLASSUC shaderUniform4;
    if ((shaderUniform4 = (MC_CLASSUC) shaderInstance.MC_METHODrF(createString())) != null) {
      shaderUniform4.MC_METHODYI(super.x);
    }

    super.moduleManager.minecraftBridge.postChainEffectAccess.applyObject(
        shaderInstance, framebufferAdapter.getCapacity());
    shaderInstance.MC_METHODzF();
    MC_CLASSJB instance;
    MC_CLASSKB buffer;
    (buffer = (instance = MC_CLASSJB.MC_METHOD2B()).MC_METHOD3B())
        .MC_METHOD4B(7, MC_CLASSMB.MC_FIELDJD);
    buffer.MC_METHOD5B(0.0, 0.0, 0.0).MC_METHOD1F(255, 255, 255, 255).MC_METHOD7B();
    buffer.MC_METHOD5B(intValue, 0.0, 0.0).MC_METHOD1F(255, 255, 255, 255).MC_METHOD7B();
    buffer.MC_METHOD5B(intValue, intValue2, 0.0).MC_METHOD1F(255, 255, 255, 255).MC_METHOD7B();
    buffer.MC_METHOD5B(0.0, intValue2, 0.0).MC_METHOD1F(255, 255, 255, 255).MC_METHOD7B();
    instance.MC_METHOD8B();
    shaderInstance.MC_METHOD2F();
    super.moduleManager.minecraftBridge.postChainEffectAccess.setObject(shaderInstance);
  }

  private static void setMcTC(MC_CLASSTC mcTC) {
    MC_CLASSUC shaderUniform;
    if (mcTC != null && (shaderUniform = (MC_CLASSUC) mcTC.MC_METHODrF(createString())) != null) {
      shaderUniform.MC_METHODYI(2.0F);
    }
  }

  private void render(FramebufferAdapter framebufferAdapter, int intValue, int intValue2) {
    framebufferAdapter.applyBoolean(true);
    GL11.glScissor(super.delay, super.ticks, super.color, super.width);
    MC_CLASSGA.MC_METHODoC(false, false, false, true);
    MC_CLASSGA.MC_METHODxF();
    MC_CLASSGA.MC_METHODyC(1.0F, 1.0F, 1.0F, 1.0F);
    GL11.glBegin(7);
    GL11.glVertex2f(0.0F, 0.0F);
    GL11.glVertex2f(0.0F, intValue2);
    GL11.glVertex2f(intValue, intValue2);
    GL11.glVertex2f(intValue, 0.0F);
    GL11.glEnd();
    MC_CLASSGA.MC_METHODvC();
    MC_CLASSGA.MC_METHODoC(true, true, true, true);
  }
}
