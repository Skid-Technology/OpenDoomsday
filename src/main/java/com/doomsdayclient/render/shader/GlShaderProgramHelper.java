package com.doomsdayclient.render.shader;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.util.io.NativeByteBufferHelper;
import com.doomsdayclient.util.math.MathHelper;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL20;

public final class GlShaderProgramHelper {
  private final boolean enabled =
      !(MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_13));
  private final int[] ints = new int[9];
  private final int[] ints2 = new int[9];
  private final int[] ints3 = new int[9];
  private final int[] ints4 = new int[7];
  private final int[] ints5 = new int[7];
  private final FloatBuffer floatBuffer = NativeByteBufferHelper.getFloatBuffer();
  private final IntBuffer intBuffer = NativeByteBufferHelper.getIntBuffer(16);
  private final float[] floats = new float[16];
  private final float[] floats2 = new float[16];
  private final float[] floats3 = new float[2];
  private int index;
  private int count;
  private int size;
  private int length;
  private float x;
  private float y;
  private float z;
  private float width;
  private int capacity;
  private int offset;
  private int delay;
  private int ticks;
  private boolean active;
  private int color;
  private int height;

  public final boolean createBoolean(
      float left,
      float top,
      float right,
      float bottom,
      int blurRadius,
      int sourceMode,
      int sourceTexture,
      boolean textureOnly) {
    if (this.active || blurRadius <= 0 || sourceMode == 1 && sourceTexture <= 0) {
      return false;
    }
    try {
      this.render(2978);
      this.index = this.intBuffer.get(0);
      this.count = this.intBuffer.get(1);
      this.size = this.intBuffer.get(2);
      this.length = this.intBuffer.get(3);
      if (!this.updateScreenTransform()) {
        return false;
      }

      left = this.x * left + this.y;
      right = this.x * right + this.y;
      top = this.z * top + this.width;
      bottom = this.z * bottom + this.width;
      int viewportRight = this.index + this.size;
      int viewportBottom = this.count + this.length;
      int regionLeft =
          createInt(
              (int) MathHelper.getDouble4(MathHelper.createFloat(left, right)),
              this.index,
              viewportRight);
      int regionRight =
          createInt(
              (int) MathHelper.getDouble5(MathHelper.computeFloat(left, right)),
              this.index,
              viewportRight);
      int regionTop =
          createInt(
              (int) MathHelper.getDouble4(MathHelper.createFloat(top, bottom)),
              this.count,
              viewportBottom);
      int regionBottom =
          createInt(
              (int) MathHelper.getDouble5(MathHelper.computeFloat(top, bottom)),
              this.count,
              viewportBottom);
      if (regionRight <= regionLeft || regionBottom <= regionTop) {
        return false;
      }
      int regionWidth = regionRight - regionLeft;
      int regionHeight = regionBottom - regionTop;
      int levels =
          createInt(
              (int)
                  MathHelper.getLong(
                      MathHelper.getDouble9(MathHelper.createInt(blurRadius, 64))
                          / MathHelper.getDouble9(2.0)),
              1,
              6);
      int padding = 2 << levels;
      int captureLeft = MathHelper.computeInt(this.index, regionLeft - padding);
      int captureTop = MathHelper.computeInt(this.count, regionTop - padding);
      int captureWidth = MathHelper.createInt(viewportRight, regionRight + padding) - captureLeft;
      int captureHeight = MathHelper.createInt(viewportBottom, regionBottom + padding) - captureTop;
      this.color = this.getInt(35725);
      this.height = this.getInt(34016);
      GL11.glPushAttrib(1048575);
      if (this.color != 0) {
        GL20.glUseProgram(0);
      }
      if (this.height != 33984) {
        GL13.glActiveTexture(33984);
      }
      GL11.glMatrixMode(5889);
      GL11.glPushMatrix();
      GL11.glLoadIdentity();
      GL11.glOrtho(this.index, viewportRight, this.count, viewportBottom, -1.0, 1.0);
      GL11.glMatrixMode(5888);
      GL11.glPushMatrix();
      GL11.glLoadIdentity();
      GL11.glMatrixMode(5890);
      GL11.glPushMatrix();
      GL11.glLoadIdentity();
      GL11.glDisable(2929);
      GL11.glDisable(3008);
      GL11.glDisable(2884);
      GL11.glDisable(3089);
      GL11.glDisable(2960);
      GL11.glDisable(2896);
      GL11.glDisable(2912);
      GL11.glDisable(3058);
      GL11.glDisable(3042);
      GL11.glEnable(3553);
      GL11.glColorMask(true, true, true, true);
      GL11.glDepthMask(false);
      try {
        this.render(0, captureLeft, captureTop, captureWidth, captureHeight);
        int sourceIndex = 0;
        if (sourceMode == 1) {
          render(true);
          GL11.glDisable(3042);
          GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
          GL11.glBindTexture(3553, sourceTexture);
          render(
              (float) captureLeft,
              (float) captureTop,
              (float) (captureLeft + captureWidth),
              (float) (captureTop + captureHeight),
              (float) (captureLeft - this.index) / this.size,
              (float) (captureTop - this.count) / this.length,
              (float) (captureLeft + captureWidth - this.index) / this.size,
              (float) (captureTop + captureHeight - this.count) / this.length);
          this.render(1, captureLeft, captureTop, captureWidth, captureHeight);
          sourceIndex = 1;
        }

        render(false);
        this.ints4[0] = captureWidth;
        this.ints5[0] = captureHeight;
        int previousTexture = sourceIndex;
        int completedLevels = 0;
        for (int level = 1; level <= levels; level++) {
          int previousWidth = this.ints4[level - 1];
          int previousHeight = this.ints5[level - 1];
          int nextWidth = MathHelper.computeInt(1, (previousWidth + 1) / 2);
          int nextHeight = MathHelper.computeInt(1, (previousHeight + 1) / 2);
          if (nextWidth == previousWidth && nextHeight == previousHeight) {
            break;
          }
          this.render(
              this.ints[previousTexture],
              previousWidth,
              previousHeight,
              captureLeft,
              captureTop,
              nextWidth,
              nextHeight,
              1.0F);
          this.render(level + 1, captureLeft, captureTop, nextWidth, nextHeight);
          this.ints4[level] = nextWidth;
          this.ints5[level] = nextHeight;
          previousTexture = level + 1;
          completedLevels = level;
        }
        if (completedLevels == 0) {
          render(true);
          GL11.glDisable(3042);
          GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
          GL11.glBindTexture(3553, this.ints[sourceIndex]);
          render(
              (float) captureLeft,
              (float) captureTop,
              (float) (captureLeft + captureWidth),
              (float) (captureTop + captureHeight),
              0.0F,
              0.0F,
              1.0F,
              1.0F);
        }
        for (int level = completedLevels; level > 0; level--) {
          this.render(
              this.ints[level + 1],
              this.ints4[level],
              this.ints5[level],
              captureLeft,
              captureTop,
              this.ints4[level - 1],
              this.ints5[level - 1],
              0.5F);
          if (level > 1) {
            this.render(
                level, captureLeft, captureTop, this.ints4[level - 1], this.ints5[level - 1]);
          }
        }

        GL11.glDisable(3042);
        GL11.glDisable(3553);
        GL11.glColorMask(false, false, false, true);
        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
        render(
            (float) captureLeft,
            (float) captureTop,
            (float) (captureLeft + captureWidth),
            (float) (captureTop + captureHeight),
            0.0F,
            0.0F,
            1.0F,
            1.0F);
        GL11.glColorMask(true, true, true, true);
        GL11.glEnable(3553);
        this.render(8, captureLeft, captureTop, captureWidth, captureHeight);
        render(true);
        GL11.glBindTexture(3553, this.ints[0]);
        render(
            (float) captureLeft,
            (float) captureTop,
            (float) (captureLeft + captureWidth),
            (float) (captureTop + captureHeight),
            0.0F,
            0.0F,
            1.0F,
            1.0F);
        if (!textureOnly) {
          GL11.glBindTexture(3553, this.ints[8]);
          render(
              (float) regionLeft,
              (float) regionTop,
              (float) (regionLeft + regionWidth),
              (float) (regionTop + regionHeight),
              (float) (regionLeft - captureLeft) / captureWidth,
              (float) (regionTop - captureTop) / captureHeight,
              (float) (regionLeft + regionWidth - captureLeft) / captureWidth,
              (float) (regionTop + regionHeight - captureTop) / captureHeight);
        }
      } finally {
        this.draw();
      }
      this.capacity = captureLeft;
      this.offset = captureTop;
      this.delay = captureWidth;
      this.ticks = captureHeight;
      return true;
    } catch (Throwable failure) {
      this.active = true;
      ClientLog.applyThrowable(failure);
      return false;
    }
  }

  private boolean updateScreenTransform() {
    if (this.size <= 0 || this.length <= 0) {
      return false;
    }
    this.render(2983, this.floats);
    this.render(2982, this.floats2);
    if (!this.matchesFloat(0.0F, 0.0F)) {
      return false;
    }
    float originX = this.floats3[0];
    float originY = this.floats3[1];
    if (!this.matchesFloat(1.0F, 0.0F)) {
      return false;
    }
    float horizontalX = this.floats3[0];
    float horizontalY = this.floats3[1];
    if (!this.matchesFloat(0.0F, 1.0F)) {
      return false;
    }
    float verticalX = this.floats3[0];
    float verticalY = this.floats3[1];
    if (MathHelper.parseFloat(horizontalY - originY) > 0.001F
        || MathHelper.parseFloat(verticalX - originX) > 0.001F) {
      return false;
    }
    this.x = horizontalX - originX;
    this.y = originX;
    this.z = verticalY - originY;
    this.width = originY;
    return this.x != 0.0F && this.z != 0.0F;
  }

  public final int getInt() {
    return this.ints[8];
  }

  public final float getFloat() {
    return this.x / this.delay;
  }

  public final float readFloat() {
    return (this.y - this.capacity) / this.delay;
  }

  public final float buildFloat() {
    return this.z / this.ticks;
  }

  public final float createFloat() {
    return (this.width - this.offset) / this.ticks;
  }

  public final void render() {
    for (int intIndex = 0; intIndex < 9; intIndex++) {
      if (this.ints[intIndex] > 0) {
        GL11.glDeleteTextures(this.ints[intIndex]);
        this.ints[intIndex] = 0;
      }

      this.ints2[intIndex] = 0;
      this.ints3[intIndex] = 0;
    }

    this.active = false;
  }

  private void render(
      int intValue,
      int intValue2,
      int intValue3,
      int floatValue,
      int floatValue2,
      int intValue4,
      int intValue5,
      float floatValue3) {
    GL11.glBindTexture(3553, intValue);
    float quotient = floatValue3 / intValue2;
    float quotient2 = floatValue3 / intValue3;

    for (int index2 = 0; index2 < 4; index2++) {
      floatValue3 = (index2 & 1) == 0 ? -quotient : quotient;
      float floatValue4 = (index2 & 2) == 0 ? -quotient2 : quotient2;
      if (index2 == 0) {
        GL11.glDisable(3042);
      } else {
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
      }

      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F / (index2 + 1));
      render(
          (float) floatValue,
          (float) floatValue2,
          (float) (floatValue + intValue4),
          (float) (floatValue2 + intValue5),
          floatValue3,
          floatValue4,
          floatValue3 + 1.0F,
          floatValue4 + 1.0F);
    }

    GL11.glDisable(3042);
  }

  private static void render(boolean flag) {
    GL11.glTexEnvi(8960, 8704, 34160);
    GL11.glTexEnvi(8960, 34161, 7681);
    GL11.glTexEnvi(8960, 34176, 5890);
    GL11.glTexEnvi(8960, 34192, 768);
    GL11.glTexEnvi(8960, 34162, 7681);
    GL11.glTexEnvi(8960, 34184, flag ? 5890 : '蕷');
    GL11.glTexEnvi(8960, 34200, 770);
  }

  private void render(int intIndex, int intValue, int intValue2, int intValue3, int intValue4) {
    int intValue5;
    if ((intValue5 = this.ints[intIndex]) <= 0) {
      intValue5 = GL11.glGenTextures();
      this.ints[intIndex] = intValue5;
      this.ints2[intIndex] = 0;
      this.ints3[intIndex] = 0;
      GL11.glBindTexture(3553, intValue5);
      GL11.glTexParameteri(3553, 10241, 9729);
      GL11.glTexParameteri(3553, 10240, 9729);
      GL11.glTexParameteri(3553, 10242, 33071);
      GL11.glTexParameteri(3553, 10243, 33071);
    } else {
      GL11.glBindTexture(3553, intValue5);
    }

    if (this.ints2[intIndex] == intValue3 && this.ints3[intIndex] == intValue4) {
      GL11.glCopyTexSubImage2D(3553, 0, 0, 0, intValue, intValue2, intValue3, intValue4);
    } else {
      GL11.glCopyTexImage2D(3553, 0, 32856, intValue, intValue2, intValue3, intValue4, 0);
      this.ints2[intIndex] = intValue3;
      this.ints3[intIndex] = intValue4;
    }
  }

  private static void render(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8) {
    GL11.glBegin(7);
    GL11.glTexCoord2f(floatValue5, floatValue6);
    GL11.glVertex2f(floatValue, floatValue2);
    GL11.glTexCoord2f(floatValue7, floatValue6);
    GL11.glVertex2f(floatValue3, floatValue2);
    GL11.glTexCoord2f(floatValue7, floatValue8);
    GL11.glVertex2f(floatValue3, floatValue4);
    GL11.glTexCoord2f(floatValue5, floatValue8);
    GL11.glVertex2f(floatValue, floatValue4);
    GL11.glEnd();
  }

  private void draw() {
    GL11.glMatrixMode(5890);
    GL11.glPopMatrix();
    GL11.glMatrixMode(5888);
    GL11.glPopMatrix();
    GL11.glMatrixMode(5889);
    GL11.glPopMatrix();
    GL11.glPopAttrib();
    if (this.height != 33984) {
      GL13.glActiveTexture(this.height);
    }

    if (this.color != 0) {
      GL20.glUseProgram(this.color);
    }
  }

  private boolean matchesFloat(float floatValue, float floatValue2) {
    float[] floats22 = this.floats2;
    float sum = this.floats2[0] * floatValue + floats22[4] * floatValue2 + floats22[12];
    float sum2 = floats22[1] * floatValue + floats22[5] * floatValue2 + floats22[13];
    float sum3 = floats22[2] * floatValue + floats22[6] * floatValue2 + floats22[14];
    floatValue = floats22[3] * floatValue + floats22[7] * floatValue2 + floats22[15];
    float[] floats4 = this.floats;
    float sum4 =
        this.floats[0] * sum + floats4[4] * sum2 + floats4[8] * sum3 + floats4[12] * floatValue;
    float sum5 =
        floats4[1] * sum + floats4[5] * sum2 + floats4[9] * sum3 + floats4[13] * floatValue;
    if ((floatValue =
            floats4[3] * sum + floats4[7] * sum2 + floats4[11] * sum3 + floats4[15] * floatValue)
        == 0.0F) {
      return false;
    } else {
      this.floats3[0] = this.index + (sum4 / floatValue + 1.0F) * 0.5F * this.size;
      this.floats3[1] = this.count + (sum5 / floatValue + 1.0F) * 0.5F * this.length;
      return true;
    }
  }

  private void render(int intValue, float[] floats4) {
    ((Buffer) this.floatBuffer).clear();
    com.doomsdayclient.render.gl.GlApiCompatibility.getFloat(intValue, this.floatBuffer);

    for (int floatIndex = 0; floatIndex < 16; floatIndex++) {
      floats4[floatIndex] = this.floatBuffer.get(floatIndex);
    }
  }

  private void render(int intValue) {
    ((Buffer) this.intBuffer).clear();
    com.doomsdayclient.render.gl.GlApiCompatibility.getInteger(intValue, this.intBuffer);
  }

  private int getInt(int intValue) {
    this.render(intValue);
    return this.intBuffer.get(0);
  }

  private static int createInt(int intValue, int intValue2, int intValue3) {
    if (intValue < intValue2) {
      return intValue2;
    } else {
      return intValue > intValue3 ? intValue3 : intValue;
    }
  }
}
