package com.doomsdayclient.mc.render;

import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASS_B;
import net.minecraft.obf.MC_CLASSrC;
import net.minecraft.obf.MC_CLASStC;
import net.minecraft.obf.MC_CLASSxC;
import net.minecraft.obf.MC_CLASSyC;
import org.lwjgl.opengl.GL11;

public class Framebuffer1_13 extends FramebufferAdapter {
  public int offset;
  public boolean active;
  public int delay;
  public int ticks;
  public float[] floats;
  public int color;
  public static MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  public void applyInt(int size2, int length2) {
    if (!MC_CLASSxC.MC_FIELDnD) {
      super.size = size2;
      super.length = length2;
    } else {
      MC_CLASSPA.MC_METHODTF();
      if (this.delay >= 0) {
        this.update();
      }

      this.render(size2, length2);
      MC_CLASSxC.MC_METHODUF(MC_CLASSxC.MC_FIELDoD, 0);
    }
  }

  @Override
  public void update() {
    if (MC_CLASSxC.MC_FIELDnD) {
      this.execute5();
      this.dispatch();
      if (this.ticks >= 0) {
        MC_CLASSxC.MC_METHODVF(this.ticks);
        this.ticks = -1;
      }

      if (this.getCapacity() >= 0) {
        MC_CLASSyC.MC_METHODWF(this.getCapacity());
        super.capacity = -1;
      }

      if (this.delay >= 0) {
        MC_CLASSxC.MC_METHODUF(MC_CLASSxC.MC_FIELDoD, 0);
        MC_CLASSxC.MC_METHODXF(this.delay);
        this.delay = -1;
      }
    }
  }

  public void render(int size2, int length2) {
    super.size = size2;
    super.length = length2;
    super.index = size2;
    super.count = length2;
    if (!MC_CLASSxC.MC_FIELDnD) {
      this.tick();
    } else {
      this.delay = MC_CLASSxC.MC_METHODYF();
      super.capacity = MC_CLASSyC.MC_METHODZF();
      if (this.active) {
        this.ticks = MC_CLASSxC.MC_METHODaF();
      }

      this.applyInt(9728);
      MC_CLASSPA.MC_METHODVA(this.getCapacity());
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

      MC_CLASSxC.MC_METHODUF(MC_CLASSxC.MC_FIELDoD, this.delay);
      MC_CLASSxC.MC_METHODcF(
          MC_CLASSxC.MC_FIELDoD, MC_CLASSxC.MC_FIELDpD, 3553, this.getCapacity(), 0);
      if (this.active) {
        MC_CLASSxC.MC_METHODdF(MC_CLASSxC.MC_FIELDqD, this.ticks);
        if (this.offset != 1 && this.offset != 2) {
          MC_CLASSxC.MC_METHODeF(MC_CLASSxC.MC_FIELDqD, 33190, super.index, super.count);
        } else {
          MC_CLASSxC.MC_METHODeF(MC_CLASSxC.MC_FIELDqD, 33189, super.index, super.count);
        }

        MC_CLASSxC.MC_METHODfF(
            MC_CLASSxC.MC_FIELDoD, MC_CLASSxC.MC_FIELDrD, MC_CLASSxC.MC_FIELDqD, this.ticks);
      }

      this.execute4();
      this.tick();
      this.execute5();
    }
  }

  @Override
  public void applyInt(int color2) {
    if (MC_CLASSxC.MC_FIELDnD) {
      this.color = color2;
      MC_CLASSPA.MC_METHODVA(this.getCapacity());
      MC_CLASSPA.MC_METHODgF(3553, 10241, color2);
      MC_CLASSPA.MC_METHODgF(3553, 10240, color2);
      MC_CLASSPA.MC_METHODgF(3553, 10242, 10496);
      MC_CLASSPA.MC_METHODgF(3553, 10243, 10496);
      MC_CLASSPA.MC_METHODVA(0);
    }
  }

  public void execute4() {
    int intValue;
    if ((intValue = MC_CLASSxC.MC_METHODhF(MC_CLASSxC.MC_FIELDoD)) != MC_CLASSxC.MC_FIELDsD) {
      if (intValue == MC_CLASSxC.MC_FIELDtD) {
        throw new ClientRuntimeException(StringTable.STR_GL_FRAMEBUFFER_INCOMPLETE_ATTACHME);
      } else if (intValue == MC_CLASSxC.MC_FIELDuD) {
        throw new ClientRuntimeException(StringTable.STR_GL_FRAMEBUFFER_INCOMPLETE_MISSING);
      } else if (intValue == MC_CLASSxC.MC_FIELDvD) {
        throw new ClientRuntimeException(StringTable.STR_GL_FRAMEBUFFER_INCOMPLETE_DRAW_BUF);
      } else if (intValue == MC_CLASSxC.MC_FIELDwD) {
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
    if (MC_CLASSxC.MC_FIELDnD) {
      MC_CLASSPA.MC_METHODVA(this.getCapacity());
    }
  }

  public void execute5() {
    if (MC_CLASSxC.MC_FIELDnD) {
      MC_CLASSPA.MC_METHODVA(0);
    }
  }

  @Override
  public void applyBoolean(boolean flag) {
    if (MC_CLASSxC.MC_FIELDnD) {
      MC_CLASSxC.MC_METHODUF(MC_CLASSxC.MC_FIELDoD, this.delay);
      if (flag) {
        MC_CLASSPA.MC_METHODiF(0, 0, super.size, super.length);
      }
    }
  }

  @Override
  public void dispatch() {
    if (MC_CLASSxC.MC_FIELDnD) {
      MC_CLASSxC.MC_METHODUF(MC_CLASSxC.MC_FIELDoD, 0);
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
      MC_CLASSPA.MC_METHODjF(this.floats[0], this.floats[1], this.floats[2], this.floats[3]);
      short shortValue = 16384;
      if (this.active) {
        MC_CLASSPA.MC_METHODkF(1.0);
        shortValue = 16640;
      }

      MC_CLASSPA.MC_METHODlF(shortValue);
    }
  }

  @Override
  public void tick() {
    this.applyBoolean(true);
    MC_CLASSPA.MC_METHODjF(this.floats[0], this.floats[1], this.floats[2], this.floats[3]);
    short shortValue = 16384;
    if (this.active) {
      MC_CLASSPA.MC_METHODkF(1.0);
      shortValue = 16640;
    }

    MC_CLASSPA.MC_METHODlF(shortValue);
    this.dispatch();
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
  public void applyRenderHelper(RenderHelper renderHelper, int intValue) {
    this.updateRenderHelper(renderHelper, intValue);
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
  }

  public void applyInt(
      int intValue,
      int intValue2,
      boolean flag,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    if (MC_CLASSxC.MC_FIELDnD) {
      MC_CLASSPA.MC_METHODnF(true, true, true, false);
      MC_CLASSPA.MC_METHODoF();
      MC_CLASSPA.MC_METHODIE(false);
      MC_CLASSPA.MC_METHODOE(5889);
      MC_CLASSPA.MC_METHODpF();
      MC_CLASSPA.MC_METHODqF(0.0, intValue, intValue2, 0.0, 1000.0, 3000.0);
      MC_CLASSPA.MC_METHODOE(5888);
      MC_CLASSPA.MC_METHODpF();
      MC_CLASSPA.MC_METHODSE(0.0F, 0.0F, -2000.0F);
      MC_CLASSPA.MC_METHODiF(0, 0, intValue, intValue2);
      MC_CLASSPA.MC_METHODrF();
      MC_CLASSPA.MC_METHODKE();
      MC_CLASSPA.MC_METHODsF();
      if (flag) {
        MC_CLASSPA.MC_METHODsE();
        MC_CLASSPA.MC_METHODtF();
      }

      MC_CLASSPA.MC_METHODuF(floatValue, floatValue2, floatValue3, floatValue4);
      this.execute2();
      float floatValue5 = intValue;
      float floatValue6 = intValue2;
      float quotient = (float) super.size / super.index;
      floatValue = (float) super.length / super.count;
      MC_CLASSrC instance;
      MC_CLASS_B buffer;
      (buffer = (instance = MC_CLASSrC.MC_METHODAF()).MC_METHODBF())
          .MC_METHODCF(7, MC_CLASStC.MC_FIELDgD);
      buffer.MC_METHODDF(0.0, floatValue6, 0.0).MC_METHODEF(0.0, 0.0).MC_METHODFF();
      buffer.MC_METHODDF(floatValue5, floatValue6, 0.0).MC_METHODEF(quotient, 0.0).MC_METHODFF();
      buffer.MC_METHODDF(floatValue5, 0.0, 0.0).MC_METHODEF(quotient, floatValue).MC_METHODFF();
      buffer.MC_METHODDF(0.0, 0.0, 0.0).MC_METHODEF(0.0, floatValue).MC_METHODFF();
      instance.MC_METHODGF();
      this.execute5();
      MC_CLASSPA.MC_METHODIE(true);
      MC_CLASSPA.MC_METHODnF(true, true, true, true);
    }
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
    MC_CLASSAA.MC_METHODAA().MC_METHODGE().MC_METHODEE(flag);
  }

  public static void resetState() {
    if (MC_CLASSxC.MC_METHODmF()) {
      MC_CLASSAA.MC_METHODAA().MC_METHODGE().MC_METHODEE(true);
    } else {
      MC_CLASSxC.MC_METHODUF(MC_CLASSxC.MC_FIELDoD, 0);
      MC_CLASSPA.MC_METHODiF(0, 0, mcAA.MC_FIELDUA.MC_METHODBE(), mcAA.MC_FIELDUA.MC_METHODCE());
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
    return mcAA.MC_METHODGE().MC_FIELDSK;
  }

  @Override
  public void setInt(int framebufferObject) {
    mcAA.MC_METHODGE().MC_FIELDSK = framebufferObject;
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
