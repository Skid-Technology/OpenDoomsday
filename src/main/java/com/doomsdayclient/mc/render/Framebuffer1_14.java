package com.doomsdayclient.mc.render;

import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSJB;
import net.minecraft.obf.MC_CLASSKB;
import net.minecraft.obf.MC_CLASSMB;
import net.minecraft.obf.MC_CLASSWB;
import net.minecraft.obf.MC_CLASSXB;
import org.lwjgl.opengl.GL11;

public class Framebuffer1_14 extends FramebufferAdapter {
  public int offset;
  public boolean active;
  public int delay;
  public int ticks;
  public float[] floats;
  public int color;
  public static MC_CLASSCA mcCA = MC_CLASSCA.MC_METHODCA();

  public void applyInt(int intValue, int intValue2, boolean flag) {
    MC_CLASSGA.MC_METHODSC();
    if (this.delay >= 0) {
      this.update();
    }

    this.render(intValue, intValue2, flag);
    MC_CLASSWB.MC_METHODTC(MC_CLASSWB.MC_FIELDHB, 0);
  }

  @Override
  public void update() {
    this.execute5();
    this.dispatch();
    if (this.ticks >= 0) {
      MC_CLASSWB.MC_METHODUC(this.ticks);
      this.ticks = -1;
    }

    if (this.getCapacity() >= 0) {
      MC_CLASSXB.MC_METHODVC(this.getCapacity());
      super.capacity = -1;
    }

    if (this.delay >= 0) {
      MC_CLASSWB.MC_METHODTC(MC_CLASSWB.MC_FIELDHB, 0);
      MC_CLASSWB.MC_METHODWC(this.delay);
      this.delay = -1;
    }
  }

  public void render(int size2, int length2, boolean flag) {
    super.size = size2;
    super.length = length2;
    super.index = size2;
    super.count = length2;
    this.delay = MC_CLASSWB.MC_METHODXC();
    super.capacity = MC_CLASSXB.MC_METHODYC();
    if (this.active) {
      this.ticks = MC_CLASSWB.MC_METHODZC();
    }

    this.applyInt(9728);
    MC_CLASSGA.MC_METHODIA(this.getCapacity());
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

    MC_CLASSWB.MC_METHODTC(MC_CLASSWB.MC_FIELDHB, this.delay);
    MC_CLASSWB.MC_METHODbC(
        MC_CLASSWB.MC_FIELDHB, MC_CLASSWB.MC_FIELDIB, 3553, this.getCapacity(), 0);
    if (this.active) {
      MC_CLASSWB.MC_METHODcC(MC_CLASSWB.MC_FIELDJB, this.ticks);
      if (this.offset != 1 && this.offset != 2) {
        MC_CLASSWB.MC_METHODdC(MC_CLASSWB.MC_FIELDJB, 33190, super.index, super.count);
      } else {
        MC_CLASSWB.MC_METHODdC(MC_CLASSWB.MC_FIELDJB, 33189, super.index, super.count);
      }

      MC_CLASSWB.MC_METHODeC(
          MC_CLASSWB.MC_FIELDHB, MC_CLASSWB.MC_FIELDKB, MC_CLASSWB.MC_FIELDJB, this.ticks);
    }

    this.execute4();
    this.writeBoolean(flag);
    this.execute5();
  }

  @Override
  public void applyInt(int color2) {
    this.color = color2;
    MC_CLASSGA.MC_METHODIA(this.getCapacity());
    MC_CLASSGA.MC_METHODfC(3553, 10241, color2);
    MC_CLASSGA.MC_METHODfC(3553, 10240, color2);
    MC_CLASSGA.MC_METHODfC(3553, 10242, 10496);
    MC_CLASSGA.MC_METHODfC(3553, 10243, 10496);
    MC_CLASSGA.MC_METHODIA(0);
  }

  public void execute4() {
    int intValue;
    if ((intValue = MC_CLASSWB.MC_METHODgC(MC_CLASSWB.MC_FIELDHB)) != MC_CLASSWB.MC_FIELDLB) {
      if (intValue == MC_CLASSWB.MC_FIELDMB) {
        throw new ClientRuntimeException(StringTable.STR_GL_FRAMEBUFFER_INCOMPLETE_ATTACHME);
      } else if (intValue == MC_CLASSWB.MC_FIELDNB) {
        throw new ClientRuntimeException(StringTable.STR_GL_FRAMEBUFFER_INCOMPLETE_MISSING);
      } else if (intValue == MC_CLASSWB.MC_FIELDOB) {
        throw new ClientRuntimeException(StringTable.STR_GL_FRAMEBUFFER_INCOMPLETE_DRAW_BUF);
      } else if (intValue == MC_CLASSWB.MC_FIELDPB) {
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
    MC_CLASSGA.MC_METHODIA(this.getCapacity());
  }

  public void execute5() {
    MC_CLASSGA.MC_METHODIA(0);
  }

  @Override
  public void applyBoolean(boolean flag) {
    MC_CLASSWB.MC_METHODTC(MC_CLASSWB.MC_FIELDHB, this.delay);
    if (flag) {
      MC_CLASSGA.MC_METHODhC(0, 0, super.size, super.length);
    }
  }

  @Override
  public void dispatch() {
    MC_CLASSWB.MC_METHODTC(MC_CLASSWB.MC_FIELDHB, 0);
  }

  @Override
  public void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.floats[0] = floatValue;
    this.floats[1] = floatValue2;
    this.floats[2] = floatValue3;
    this.floats[3] = floatValue4;
  }

  public void writeBoolean(boolean flag) {
    this.applyBoolean(true);
    MC_CLASSGA.MC_METHODiC(this.floats[0], this.floats[1], this.floats[2], this.floats[3]);
    short shortValue = 16384;
    if (this.active) {
      MC_CLASSGA.MC_METHODjC(1.0);
      shortValue = 16640;
    }

    MC_CLASSGA.MC_METHODkC(shortValue, flag);
    this.dispatch();
  }

  @Override
  public void applyInt(int intValue, int intValue2, boolean active2, boolean flag, int offset2) {
    this.active = active2;
    this.offset = offset2;
    this.delay = -1;
    super.capacity = -1;
    this.ticks = -1;
    this.floats = new float[4];
    this.floats[0] = 1.0F;
    this.floats[1] = 1.0F;
    this.floats[2] = 1.0F;
    this.floats[3] = 0.0F;
    this.applyInt(intValue, intValue2, flag);
  }

  @Override
  public void applyInt(int intValue, int intValue2, boolean flag, boolean flag2, boolean flag3) {
    int intValue3 = flag3 ? 1 : 0;
    this.applyInt(intValue, intValue2, flag, flag2, intValue3);
  }

  public void applyInt(int intValue, int intValue2, boolean flag, boolean flag2) {
    this.applyInt(intValue, intValue2, flag, flag2, false);
  }

  public void applyInt(
      int intValue,
      int intValue2,
      boolean flag,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    MC_CLASSGA.MC_METHODoC(true, true, true, false);
    MC_CLASSGA.MC_METHODpC();
    MC_CLASSGA.MC_METHODqC(false);
    MC_CLASSGA.MC_METHODrC(5889);
    MC_CLASSGA.MC_METHODsC();
    MC_CLASSGA.MC_METHODtC(0.0, intValue, intValue2, 0.0, 1000.0, 3000.0);
    MC_CLASSGA.MC_METHODrC(5888);
    MC_CLASSGA.MC_METHODsC();
    MC_CLASSGA.MC_METHODuC(0.0F, 0.0F, -2000.0F);
    MC_CLASSGA.MC_METHODhC(0, 0, intValue, intValue2);
    MC_CLASSGA.MC_METHODvC();
    MC_CLASSGA.MC_METHODoB();
    MC_CLASSGA.MC_METHODwC();
    if (flag) {
      MC_CLASSGA.MC_METHODhB();
      MC_CLASSGA.MC_METHODxC();
    }

    MC_CLASSGA.MC_METHODyC(floatValue, floatValue2, floatValue3, floatValue4);
    this.execute2();
    float floatValue5 = intValue;
    float floatValue6 = intValue2;
    float quotient = (float) super.size / super.index;
    floatValue = (float) super.length / super.count;
    MC_CLASSJB instance;
    MC_CLASSKB buffer;
    (buffer = (instance = MC_CLASSJB.MC_METHOD2B()).MC_METHOD3B())
        .MC_METHOD4B(7, MC_CLASSMB.MC_FIELD9A);
    buffer.MC_METHOD5B(0.0, floatValue6, 0.0).MC_METHOD6B(0.0, 0.0).MC_METHOD7B();
    buffer.MC_METHOD5B(floatValue5, floatValue6, 0.0).MC_METHOD6B(quotient, 0.0).MC_METHOD7B();
    buffer.MC_METHOD5B(floatValue5, 0.0, 0.0).MC_METHOD6B(quotient, floatValue).MC_METHOD7B();
    buffer.MC_METHOD5B(0.0, 0.0, 0.0).MC_METHOD6B(0.0, floatValue).MC_METHOD7B();
    instance.MC_METHOD8B();
    this.execute5();
    MC_CLASSGA.MC_METHODqC(true);
    MC_CLASSGA.MC_METHODoC(true, true, true, true);
  }

  @Override
  public void tick() {
    this.writeBoolean(MC_CLASSCA.MC_FIELDXB);
  }

  @Override
  public void execute() {
    if (this.getCapacity() != -1) {
      this.applyBoolean(true);
      MC_CLASSGA.MC_METHODiC(this.floats[0], this.floats[1], this.floats[2], this.floats[3]);
      short shortValue = 16384;
      if (this.active) {
        MC_CLASSGA.MC_METHODjC(1.0);
        shortValue = 16640;
      }

      MC_CLASSGA.MC_METHODkC(shortValue, MC_CLASSCA.MC_FIELDXB);
    }
  }

  @Override
  public void setRenderHelper(RenderHelper renderHelper) {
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
  public void onUpdate() {
    resetState();
  }

  public static void resetState() {
    if (MC_CLASSWB.MC_METHODeG()) {
      MC_CLASSCA.MC_METHODCA().MC_METHOD3C().MC_METHOD4C(true);
    } else {
      MC_CLASSWB.MC_METHODTC(MC_CLASSWB.MC_FIELDHB, 0);
      MC_CLASSGA.MC_METHODhC(0, 0, mcCA.MC_FIELDAA.MC_METHOD9A(), mcCA.MC_FIELDAA.MC_METHOD0A());
    }
  }

  @Override
  public void setBoolean(boolean booleanValue) {
    updateBoolean(booleanValue);
  }

  public static void updateBoolean(boolean flag) {
    MC_CLASSCA.MC_METHODCA().MC_METHOD3C().MC_METHOD4C(flag);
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
    return mcCA.MC_METHOD3C().MC_FIELDIE;
  }

  @Override
  public void setInt(int framebufferObject) {
    mcCA.MC_METHOD3C().MC_FIELDIE = framebufferObject;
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
