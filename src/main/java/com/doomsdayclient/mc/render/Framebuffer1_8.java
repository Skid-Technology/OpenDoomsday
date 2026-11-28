package com.doomsdayclient.mc.render;

import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSfC;
import net.minecraft.obf.MC_CLASSgC;
import org.lwjgl.opengl.GL11;

public class Framebuffer1_8 extends FramebufferAdapter {
  public int offset;
  public boolean active;
  public int delay;
  public int ticks;
  public float[] floats;
  public int color;
  public static MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  public void render(
      int intValue,
      int intValue2,
      boolean flag,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    if (MC_CLASSfC.MC_FIELDlD) {
      MC_CLASSIA.MC_METHODNF(true, true, true, true);
      MC_CLASSIA.MC_METHODOF();
      MC_CLASSIA.MC_METHOD5D(false);
      MC_CLASSIA.MC_METHOD0D(5889);
      MC_CLASSIA.MC_METHODPF();
      MC_CLASSIA.MC_METHODQF(0.0, intValue, intValue2, 0.0, 1000.0, 3000.0);
      MC_CLASSIA.MC_METHOD0D(5888);
      MC_CLASSIA.MC_METHODPF();
      MC_CLASSIA.MC_METHODBE(0.0F, 0.0F, -2000.0F);
      MC_CLASSIA.MC_METHODGF(0, 0, intValue, intValue2);
      GL11.glEnable(3553);
      MC_CLASSIA.MC_METHOD7D();
      MC_CLASSIA.MC_METHODSF();
      if (flag) {
        MC_CLASSIA.MC_METHODdE();
        MC_CLASSIA.MC_METHODTF();
      }

      MC_CLASSIA.MC_METHODUF(floatValue, floatValue2, floatValue3, floatValue4);
      this.execute2();
      float floatValue5 = intValue;
      float floatValue6 = intValue2;
      float quotient = (float) super.size / super.index;
      floatValue = (float) super.length / super.count;
      GL11.glBegin(7);
      GL11.glTexCoord2f(0.0F, 0.0F);
      GL11.glVertex2f(0.0F, floatValue6);
      GL11.glTexCoord2f(quotient, 0.0F);
      GL11.glVertex2f(floatValue5, floatValue6);
      GL11.glTexCoord2f(quotient, floatValue);
      GL11.glVertex2f(floatValue5, 0.0F);
      GL11.glTexCoord2f(0.0F, floatValue);
      GL11.glVertex2f(0.0F, 0.0F);
      GL11.glEnd();
      this.execute5();
      MC_CLASSIA.MC_METHOD5D(true);
      MC_CLASSIA.MC_METHODNF(true, true, true, true);
    }
  }

  public void applyRenderHelper(RenderHelper renderHelper) {
    float size2 = super.size;
    float length2 = super.length;
    float floatValue = 1.0F;
    float floatValue2 = 1.0F;
    float floatValue3 = 0.0F;
    float floatValue4 = 0.0F;
    float floatValue5 = 0.0F;
    float floatValue6 = 0.0F;
    renderHelper.applyFloat(
        floatValue6,
        floatValue5,
        size2,
        length2,
        floatValue4,
        floatValue3,
        floatValue2,
        floatValue,
        -1);
  }

  @Override
  public void applyRenderHelper(RenderHelper renderHelper, int intValue) {
    this.updateRenderHelper(renderHelper, intValue);
  }

  public void updateRenderHelper(RenderHelper renderHelper, int intValue) {
    float size2 = super.size;
    float length2 = super.length;
    float floatValue = 1.0F;
    float floatValue2 = 1.0F;
    float floatValue3 = 0.0F;
    float floatValue4 = 0.0F;
    float floatValue5 = 0.0F;
    float floatValue6 = 0.0F;
    renderHelper.applyFloat(
        floatValue6,
        floatValue5,
        size2,
        length2,
        floatValue4,
        floatValue3,
        floatValue2,
        floatValue,
        intValue);
  }

  @Override
  public void applyInt(int intValue, int intValue2, int intValue3, int intValue4) {
    GL11.glColor4f(intValue / 255.0F, intValue2 / 255.0F, intValue3 / 255.0F, intValue4 / 255.0F);
    float size2 = super.size;
    float length2 = super.length;
    this.execute2();
    GL11.glBegin(7);
    GL11.glTexCoord2f(0.0F, 0.0F);
    GL11.glVertex2f(0.0F, length2);
    GL11.glTexCoord2f(1.0F, 0.0F);
    GL11.glVertex2f(size2, length2);
    GL11.glTexCoord2f(1.0F, 1.0F);
    GL11.glVertex2f(size2, 0.0F);
    GL11.glTexCoord2f(0.0F, 1.0F);
    GL11.glVertex2f(0.0F, 0.0F);
    GL11.glEnd();
  }

  @Override
  public void updateInt(int intValue, int intValue2, int intValue3, int intValue4) {
    GL11.glColor4f(intValue / 255.0F, intValue2 / 255.0F, intValue3 / 255.0F, intValue4 / 255.0F);
    float size2 = super.size;
    float length2 = super.length;
    this.execute2();
    GL11.glBegin(7);
    GL11.glTexCoord2f(0.0F, 0.0F);
    GL11.glVertex2f(0.0F, 0.0F);
    GL11.glTexCoord2f(0.0F, 1.0F);
    GL11.glVertex2f(0.0F, length2);
    GL11.glTexCoord2f(1.0F, 1.0F);
    GL11.glVertex2f(size2, length2);
    GL11.glTexCoord2f(1.0F, 0.0F);
    GL11.glVertex2f(size2, 0.0F);
    GL11.glEnd();
  }

  @Override
  public void execute3() {
    GL11.glClear(256);
    GL11.glEnable(3008);
    GL11.glEnable(3553);
    boolean flag;
    if (!(flag = GL11.glIsEnabled(3042))) {
      GL11.glEnable(3042);
    }

    float size2 = super.size;
    float length2 = super.length;
    this.execute2();
    GL11.glBegin(7);
    GL11.glTexCoord2f(0.0F, 0.0F);
    GL11.glVertex2f(0.0F, length2);
    GL11.glTexCoord2f(1.0F, 0.0F);
    GL11.glVertex2f(size2, length2);
    GL11.glTexCoord2f(1.0F, 1.0F);
    GL11.glVertex2f(size2, 0.0F);
    GL11.glTexCoord2f(0.0F, 1.0F);
    GL11.glVertex2f(0.0F, 0.0F);
    GL11.glEnd();
    if (!flag) {
      GL11.glDisable(3042);
    }

    this.execute5();
  }

  public void applyInt(int size2, int length2) {
    if (!MC_CLASSfC.MC_FIELDlD) {
      super.size = size2;
      super.length = length2;
    } else {
      MC_CLASSIA.MC_METHOD6E();
      if (this.delay >= 0) {
        this.update();
      }

      this.render(size2, length2);
      this.execute4();
      MC_CLASSfC.MC_METHOD7E(MC_CLASSfC.MC_FIELDmD, 0);
    }
  }

  @Override
  public void update() {
    if (MC_CLASSfC.MC_FIELDlD) {
      this.execute5();
      this.dispatch();
      if (this.ticks >= 0) {
        MC_CLASSfC.MC_METHOD8E(this.ticks);
        this.ticks = -1;
      }

      if (this.getCapacity() >= 0) {
        MC_CLASSgC.MC_METHOD9E(this.getCapacity());
        super.capacity = -1;
      }

      if (this.delay >= 0) {
        MC_CLASSfC.MC_METHOD7E(MC_CLASSfC.MC_FIELDmD, 0);
        MC_CLASSfC.MC_METHOD0E(this.delay);
        this.delay = -1;
      }
    }
  }

  public void render(int size2, int length2) {
    super.size = size2;
    super.length = length2;
    super.index = size2;
    super.count = length2;
    if (!MC_CLASSfC.MC_FIELDlD) {
      this.tick();
    } else {
      this.delay = MC_CLASSfC.MC_METHOD$E();
      super.capacity = MC_CLASSgC.MC_METHOD_E();
      if (this.active) {
        this.ticks = MC_CLASSfC.MC_METHODAF();
      }

      this.applyInt(9728);
      MC_CLASSIA.MC_METHODaA(this.getCapacity());
      if (this.offset == 1) {
        GL11.glTexImage2D(
            3553, 0, 32855, super.index, super.count, 0, 6408, 5121, (java.nio.ByteBuffer) null);
      } else if (this.offset == 2) {
        GL11.glTexImage2D(
            3553, 0, 6406, super.index, super.count, 0, 6406, 5121, (java.nio.ByteBuffer) null);
      } else {
        GL11.glTexImage2D(
            3553, 0, 32856, super.index, super.count, 0, 6408, 5121, (java.nio.ByteBuffer) null);
      }

      MC_CLASSfC.MC_METHOD7E(MC_CLASSfC.MC_FIELDmD, this.delay);
      MC_CLASSfC.MC_METHODBF(
          MC_CLASSfC.MC_FIELDmD, MC_CLASSfC.MC_FIELDnD, 3553, this.getCapacity(), 0);
      if (this.active) {
        MC_CLASSfC.MC_METHODCF(MC_CLASSfC.MC_FIELDoD, this.ticks);
        if (this.offset != 1 && this.offset != 2) {
          MC_CLASSfC.MC_METHODDF(MC_CLASSfC.MC_FIELDoD, 33190, super.index, super.count);
        } else {
          MC_CLASSfC.MC_METHODDF(MC_CLASSfC.MC_FIELDoD, 33189, super.index, super.count);
        }

        MC_CLASSfC.MC_METHODEF(
            MC_CLASSfC.MC_FIELDmD, MC_CLASSfC.MC_FIELDpD, MC_CLASSfC.MC_FIELDoD, this.ticks);
      }

      this.tick();
      this.execute5();
    }
  }

  @Override
  public void applyInt(int color2) {
    if (MC_CLASSfC.MC_FIELDlD) {
      this.color = color2;
      MC_CLASSIA.MC_METHODaA(this.getCapacity());
      GL11.glTexParameteri(3553, 10241, color2);
      GL11.glTexParameteri(3553, 10240, color2);
      GL11.glTexParameteri(3553, 10242, 10496);
      GL11.glTexParameteri(3553, 10243, 10496);
      MC_CLASSIA.MC_METHODaA(0);
    }
  }

  public void execute4() {
    int intValue;
    if ((intValue = MC_CLASSfC.MC_METHODFF(MC_CLASSfC.MC_FIELDmD)) != MC_CLASSfC.MC_FIELDqD) {
      if (intValue == MC_CLASSfC.MC_FIELDrD) {
        throw new ClientRuntimeException(StringTable.STR_GL_FRAMEBUFFER_INCOMPLETE_ATTACHME);
      } else if (intValue == MC_CLASSfC.MC_FIELDsD) {
        throw new ClientRuntimeException(StringTable.STR_GL_FRAMEBUFFER_INCOMPLETE_MISSING);
      } else if (intValue == MC_CLASSfC.MC_FIELDtD) {
        throw new ClientRuntimeException(StringTable.STR_GL_FRAMEBUFFER_INCOMPLETE_DRAW_BUF);
      } else if (intValue == MC_CLASSfC.MC_FIELDuD) {
        throw new ClientRuntimeException(StringTable.STR_GL_FRAMEBUFFER_INCOMPLETE_READ_BUF);
      } else {
        throw new ClientRuntimeException(
            new ProtectedStringBuilder(StringTable.STR_GLCHECKFRAMEBUFFERSTATUS_RETURNED)
                .appendInt(intValue));
      }
    }
  }

  @Override
  public void execute2() {
    if (MC_CLASSfC.MC_FIELDlD) {
      MC_CLASSIA.MC_METHODaA(this.getCapacity());
    }
  }

  public void execute5() {
    if (MC_CLASSfC.MC_FIELDlD) {
      MC_CLASSIA.MC_METHODaA(0);
    }
  }

  @Override
  public void applyBoolean(boolean flag) {
    if (MC_CLASSfC.MC_FIELDlD) {
      MC_CLASSfC.MC_METHOD7E(MC_CLASSfC.MC_FIELDmD, this.delay);
      if (flag) {
        MC_CLASSIA.MC_METHODGF(0, 0, super.size, super.length);
      }
    }
  }

  @Override
  public void dispatch() {
    if (MC_CLASSfC.MC_FIELDlD) {
      MC_CLASSfC.MC_METHOD7E(MC_CLASSfC.MC_FIELDmD, 0);
    }
  }

  @Override
  public void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.floats[0] = floatValue;
    this.floats[1] = floatValue2;
    this.floats[2] = floatValue3;
    this.floats[3] = floatValue4;
  }

  @Override
  public void execute() {
    if (this.getCapacity() != -1) {
      this.applyBoolean(true);
      MC_CLASSIA.MC_METHODHF(this.floats[0], this.floats[1], this.floats[2], this.floats[3]);
      short shortValue = 16384;
      if (this.active) {
        MC_CLASSIA.MC_METHODIF(1.0);
        shortValue = 16640;
      }

      GL11.glClear(shortValue);
    }
  }

  @Override
  public void tick() {
    if (this.getCapacity() != -1) {
      this.applyBoolean(true);
      MC_CLASSIA.MC_METHODHF(this.floats[0], this.floats[1], this.floats[2], this.floats[3]);
      short shortValue = 16384;
      if (this.active) {
        MC_CLASSIA.MC_METHODIF(1.0);
        shortValue = 16640;
      }

      MC_CLASSIA.MC_METHODJF(shortValue);
      this.dispatch();
    }
  }

  @Override
  public void applyInt(int intValue, int intValue2, boolean active2, boolean flag, int offset2) {
    this.offset = offset2;
    this.active = active2;
    this.delay = -1;
    super.capacity = -1;
    this.ticks = -1;
    this.floats = new float[4];
    this.floats[0] = 1.0F;
    this.floats[1] = 1.0F;
    this.floats[2] = 1.0F;
    this.floats[3] = 0.0F;
    this.applyInt(intValue, intValue2);
  }

  @Override
  public void applyInt(int intValue, int intValue2, boolean flag, boolean flag2, boolean flag3) {
    int intValue3 = flag3 ? 1 : 0;
    this.applyInt(intValue, intValue2, flag, flag2, intValue3);
  }

  public void applyInt(int intValue, int intValue2, boolean flag, boolean flag2) {
    this.applyInt(intValue, intValue2, flag, flag2, false);
  }

  @Override
  public void setRenderHelper(RenderHelper renderHelper) {}

  @Override
  public void onUpdate() {
    resetState();
  }

  @Override
  public void setBoolean(boolean booleanValue) {
    writeBoolean(booleanValue);
  }

  public static void writeBoolean(boolean flag) {
    MC_CLASSAA.MC_METHODAA().MC_METHOD3D().MC_METHOD1D(flag);
  }

  public static void resetState() {
    if (MC_CLASSfC.MC_METHODMF()) {
      MC_CLASSAA.MC_METHODAA().MC_METHOD3D().MC_METHOD1D(true);
    } else {
      MC_CLASSfC.MC_METHOD7E(MC_CLASSfC.MC_FIELDmD, 0);
      MC_CLASSIA.MC_METHODGF(0, 0, mcAA.MC_FIELDVA, mcAA.MC_FIELDWA);
    }
  }

  @Override
  public int readInt() {
    return this.offset;
  }

  @Override
  public int getInt() {
    return this.delay;
  }

  @Override
  public int buildInt() {
    return mcAA.MC_METHOD3D().MC_FIELDuJ;
  }

  @Override
  public void setInt(int framebufferObject) {
    mcAA.MC_METHOD3D().MC_FIELDuJ = framebufferObject;
  }

  @Override
  public boolean isActive() {
    return false;
  }

  @Override
  public boolean isValid() {
    return this.active;
  }
}
