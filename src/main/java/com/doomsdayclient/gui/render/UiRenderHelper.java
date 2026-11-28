package com.doomsdayclient.gui.render;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.gui.atlas.GlyphAtlas;
import com.doomsdayclient.gui.component.PanelHeaderBar;
import com.doomsdayclient.gui.theme.ComponentStyleFactory;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.render.font.AbstractFontRenderer;
import com.doomsdayclient.render.font.DynamicFontRenderer;
import com.doomsdayclient.render.font.ScaledFontRenderer;
import com.doomsdayclient.render.mesh.VertexAttributeMode;
import com.doomsdayclient.render.pipeline.DrawContextHelper;
import com.doomsdayclient.render.shader.BlurShaderPass;
import com.doomsdayclient.render.shader.GlShaderProgramHelper;
import com.doomsdayclient.render.shader.ShaderUniformBridge;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.math.MathHelper;

public class UiRenderHelper {
  public float x;
  private RenderHelper renderHelper;
  private DynamicFontRenderer dynamicFontRenderer;
  private ScaledFontRenderer scaledFontRenderer;
  public UiRenderHelperEntry uiRenderHelperEntry;
  public final PanelHeaderBar panelHeaderBar = new PanelHeaderBar();
  public boolean enabled;
  private final GlyphAtlas glyphAtlas;
  private final ModuleManager moduleManager;
  private static BlurShaderPass blurShaderPass;
  private static GlShaderProgramHelper glShaderProgramHelper;
  private boolean active;
  private int index;
  private int count;
  private int size;
  private int length;
  private float y;
  private float z;
  private float width;
  private float height;
  private float yaw;
  private float pitch;
  private float scale;
  private float alpha;
  private float red;
  private float green;
  private float blue;
  private float speed;
  private float range;

  public UiRenderHelper(RenderHelper renderHelper2, ModuleManager moduleManager2) {
    this.renderHelper = renderHelper2;
    this.moduleManager = moduleManager2;
    this.dynamicFontRenderer = moduleManager2.bitmapFontInstance.getDynamicFontRenderer();
    this.scaledFontRenderer = moduleManager2.bitmapFontInstance.getScaledFontRenderer();
    this.glyphAtlas = moduleManager2.bitmapFontInstance.glyphAtlas;
  }

  public UiRenderHelper() {
    this.glyphAtlas = null;
    this.moduleManager = null;
  }

  public final GlyphAtlas getGlyphAtlas() {
    return this.glyphAtlas;
  }

  public final void setRenderHelper(RenderHelper renderHelper2) {
    this.renderHelper = renderHelper2;
  }

  public final RenderHelper getRenderHelper() {
    return this.renderHelper;
  }

  public final void applyInt(int index2, int count2, int size2, int length2) {
    this.renderHelper.applyInt(index2, count2, size2, length2);
    this.active = true;
    this.index = index2;
    this.count = count2;
    this.size = size2;
    this.length = length2;
  }

  public final void applyFloat(float left, float top, float right, float bottom, int blurRadius) {
    if (!(left >= right) && !(top >= bottom)) {
      if (this.active) {
        left = MathHelper.computeFloat(left, this.index);
        top = MathHelper.computeFloat(top, this.count);
        right = MathHelper.createFloat(right, (float) this.size);
        bottom = MathHelper.createFloat(bottom, (float) this.length);
      }

      int intValue;
      if (blurRadius > 0 && left < right && top < bottom && (intValue = this.getInt()) != 3) {
        RenderHelper renderHelper2 = this.renderHelper;
        boolean active2 = this.renderHelper.isActive();
        VertexAttributeMode[] vertexAttributeModArray = renderHelper2.getVertexAttributeModArray();
        if (active2) {
          renderHelper2.dispatch();
          renderHelper2.setBoolean(false);
        }

        renderHelper2.execute19();

        try {
          if (intValue == 0) {
            BlurShaderPass blurShaderPass2;
            if ((blurShaderPass2 = this.getBlurShaderPass()) != null) {
              blurShaderPass2.matchesFloat(left, top, right, bottom, blurRadius);
            }
          } else {
            byte sourceMode = 0;
            int sourceTexture = 0;
            if (intValue == 2) {
              sourceMode = 1;
              sourceTexture = this.readInt();
            }

            this.getGlShaderProgramHel()
                .createBoolean(
                    left, top, right, bottom, blurRadius, sourceMode, sourceTexture, false);
          }
        } catch (Throwable exception) {
          ClientLog.applyThrowable(exception);
        } finally {
          renderHelper2.tesselatorHelper.reset6();
          renderHelper2.execute20();
          renderHelper2.execute5();
          if (vertexAttributeModArray != null) {
            renderHelper2.setVertexAttributeModArray(vertexAttributeModArray);
          }

          if (this.glyphAtlas.isReady()) {
            renderHelper2.setInt(this.glyphAtlas.getLength());
          }

          if (active2) {
            renderHelper2.execute();
          }
        }
      }
    }
  }

  public final void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      int intValue,
      int blurRadius) {
    int intValue2 = blurRadius;
    blurRadius = intValue;
    float floatValue5 = floatValue4;
    floatValue4 = floatValue3;
    floatValue3 = floatValue2;
    floatValue2 = floatValue;
    UiRenderHelper uiRenderHelper = this;
    if (blurRadius == 0) {
      this.applyFloat(floatValue, floatValue2, floatValue3, floatValue4, intValue);
    } else if (!(floatValue >= floatValue3) && !(floatValue2 >= floatValue4)) {
      float left = floatValue;
      float top = floatValue2;
      float right = floatValue3;
      float bottom = floatValue4;
      if (this.active) {
        left = MathHelper.computeFloat(floatValue, this.index);
        top = MathHelper.computeFloat(floatValue2, this.count);
        right = MathHelper.createFloat(floatValue3, (float) this.size);
        bottom = MathHelper.createFloat(floatValue4, (float) this.length);
      }

      int intValue3;
      if (intValue > 0 && left < right && top < bottom && (intValue3 = this.getInt()) != 3) {
        RenderHelper renderHelper2 = this.renderHelper;
        boolean active2 = this.renderHelper.isActive();
        VertexAttributeMode[] vertexAttributeModArray = renderHelper2.getVertexAttributeModArray();
        if (active2) {
          renderHelper2.dispatch();
          renderHelper2.setBoolean(false);
        }

        int intValue4 = -1;
        renderHelper2.execute19();

        try {
          int intValue5;
          if (intValue3 == 0) {
            BlurShaderPass blurShaderPass2;
            if ((blurShaderPass2 = uiRenderHelper.getBlurShaderPass()) == null) {
              intValue5 = -1;
            } else {
              int intValue6 = blurShaderPass2.createInt(left, top, right, bottom, blurRadius);
              int index2 = blurShaderPass2.getIndex();
              int count2 = blurShaderPass2.getCount();
              if (intValue6 >= 0 && index2 > 0 && count2 > 0) {
                uiRenderHelper.green = 0.0F;
                uiRenderHelper.blue = 1.0F / index2;
                if (blurShaderPass2.isReady()) {
                  uiRenderHelper.speed = 0.0F;
                  uiRenderHelper.range = 1.0F / count2;
                } else {
                  uiRenderHelper.speed = 1.0F;
                  uiRenderHelper.range = -1.0F / count2;
                }

                intValue5 = intValue6;
              } else {
                intValue5 = -1;
              }
            }
          } else {
            byte sourceMode = 0;
            int sourceTexture = 0;
            if (intValue3 == 2) {
              sourceMode = 1;
              sourceTexture = uiRenderHelper.readInt();
            }

            GlShaderProgramHelper glShaderProgramHel;
            if (!(glShaderProgramHel = uiRenderHelper.getGlShaderProgramHel())
                .createBoolean(
                    left, top, right, bottom, blurRadius, sourceMode, sourceTexture, true)) {
              intValue5 = -1;
            } else {
              uiRenderHelper.green = glShaderProgramHel.readFloat();
              uiRenderHelper.blue = glShaderProgramHel.getFloat();
              uiRenderHelper.speed = glShaderProgramHel.createFloat();
              uiRenderHelper.range = glShaderProgramHel.buildFloat();
              intValue5 = glShaderProgramHel.getInt();
            }
          }

          intValue4 = intValue5;
        } catch (Throwable exception) {
          ClientLog.applyThrowable(exception);
        } finally {
          renderHelper2.tesselatorHelper.reset6();
          renderHelper2.execute20();
          renderHelper2.execute5();
        }

        try {
          if (intValue4 >= 0) {
            renderHelper2.setVertexAttributeModArray(VertexAttributeMode.VALUES5);
            renderHelper2.setInt(intValue4);
            renderHelper2.execute();
            int intValue7 = intValue2 >>> 24;
            int intValue8 = intValue2 >>> 16 & 0xFF;
            int intValue9 = intValue2 >>> 8 & 0xFF;
            int intValue10 = intValue2 & 0xFF;
            uiRenderHelper.width = (floatValue4 - floatValue2) / 2.0F;
            uiRenderHelper.height = (floatValue5 - floatValue3) / 2.0F;
            uiRenderHelper.y = floatValue2 + uiRenderHelper.width;
            uiRenderHelper.z = floatValue3 + uiRenderHelper.height;
            float floatValue6 = MathHelper.createFloat(uiRenderHelper.width, uiRenderHelper.height);
            uiRenderHelper.yaw =
                MathHelper.createFloat((float) MathHelper.computeInt(intValue7, 0), floatValue6);
            uiRenderHelper.pitch =
                MathHelper.createFloat((float) MathHelper.computeInt(intValue8, 0), floatValue6);
            uiRenderHelper.scale =
                MathHelper.createFloat((float) MathHelper.computeInt(intValue9, 0), floatValue6);
            uiRenderHelper.alpha =
                MathHelper.createFloat((float) MathHelper.computeInt(intValue10, 0), floatValue6);
            float floatValue7 =
                MathHelper.computeFloat(
                    MathHelper.computeFloat(uiRenderHelper.yaw, uiRenderHelper.pitch),
                    MathHelper.computeFloat(uiRenderHelper.scale, uiRenderHelper.alpha));
            uiRenderHelper.red = MathHelper.computeFloat(0.0F, 1.0F);
            float floatValue8 =
                MathHelper.createFloat(
                    MathHelper.computeFloat(floatValue7, uiRenderHelper.red), floatValue6);
            float floatValue9;
            float floatValue10 =
                MathHelper.createFloat(
                    (floatValue9 = MathHelper.createFloat(uiRenderHelper.red, floatValue8))
                        / uiRenderHelper.red,
                    1.0F);
            float sum = floatValue2 + floatValue8;
            float sum2 = floatValue3 + floatValue8;
            float difference = floatValue4 - floatValue8;
            float difference2 = floatValue5 - floatValue8;
            float floatValue11 = 1.0F;
            float floatValue12 = 1.0F;
            float floatValue13 = difference2;
            float floatValue14 = difference;
            float floatValue15 = sum2;
            float floatValue16 = sum;
            uiRenderHelper.applyFloat(
                floatValue16, floatValue15, floatValue14, floatValue13, floatValue12, floatValue11);
            sum = floatValue2 + floatValue8;
            difference = floatValue4 - floatValue8;
            difference2 = floatValue3 + floatValue9;
            float floatValue17 = 0.0F;
            float floatValue18 = difference2;
            float floatValue19 = difference;
            float floatValue20 = sum;
            uiRenderHelper.applyFloat(
                floatValue20, floatValue3, floatValue19, floatValue18, floatValue17, floatValue10);
            sum = floatValue2 + floatValue8;
            sum2 = floatValue3 + floatValue9;
            difference = floatValue4 - floatValue8;
            difference2 = floatValue3 + floatValue8;
            float floatValue21 = 1.0F;
            float floatValue22 = 1.0F;
            float floatValue23 = difference2;
            float floatValue24 = difference;
            float floatValue25 = sum2;
            float floatValue26 = sum;
            uiRenderHelper.applyFloat(
                floatValue26, floatValue25, floatValue24, floatValue23, floatValue22, floatValue21);
            sum = floatValue2 + floatValue8;
            sum2 = floatValue5 - floatValue8;
            difference = floatValue4 - floatValue8;
            difference2 = floatValue5 - floatValue9;
            float floatValue27 = 1.0F;
            float floatValue28 = 1.0F;
            float floatValue29 = difference2;
            float floatValue30 = difference;
            float floatValue31 = sum2;
            float floatValue32 = sum;
            uiRenderHelper.applyFloat(
                floatValue32, floatValue31, floatValue30, floatValue29, floatValue28, floatValue27);
            sum = floatValue2 + floatValue8;
            sum2 = floatValue5 - floatValue9;
            difference = floatValue4 - floatValue8;
            float floatValue33 = 0.0F;
            float floatValue34 = difference;
            float floatValue35 = sum2;
            float floatValue36 = sum;
            uiRenderHelper.applyFloat(
                floatValue36, floatValue35, floatValue34, floatValue5, floatValue10, floatValue33);
            sum2 = floatValue3 + floatValue8;
            difference = floatValue2 + floatValue9;
            difference2 = floatValue5 - floatValue8;
            float floatValue37 = 0.0F;
            float floatValue38 = difference2;
            float floatValue39 = difference;
            float floatValue40 = sum2;
            uiRenderHelper.updateFloat(
                floatValue2, floatValue40, floatValue39, floatValue38, floatValue37, floatValue10);
            sum = floatValue2 + floatValue9;
            sum2 = floatValue3 + floatValue8;
            difference = floatValue2 + floatValue8;
            difference2 = floatValue5 - floatValue8;
            float floatValue41 = 1.0F;
            float floatValue42 = 1.0F;
            float floatValue43 = difference2;
            float floatValue44 = difference;
            float floatValue45 = sum2;
            float floatValue46 = sum;
            uiRenderHelper.updateFloat(
                floatValue46, floatValue45, floatValue44, floatValue43, floatValue42, floatValue41);
            sum = floatValue4 - floatValue8;
            sum2 = floatValue3 + floatValue8;
            difference = floatValue4 - floatValue9;
            difference2 = floatValue5 - floatValue8;
            float floatValue47 = 1.0F;
            float floatValue48 = 1.0F;
            float floatValue49 = difference2;
            float floatValue50 = sum2;
            float floatValue51 = sum;
            uiRenderHelper.updateFloat(
                floatValue51, floatValue50, difference, floatValue49, floatValue48, floatValue47);
            sum = floatValue4 - floatValue9;
            sum2 = floatValue3 + floatValue8;
            difference2 = floatValue5 - floatValue8;
            float floatValue52 = 0.0F;
            uiRenderHelper.updateFloat(
                sum, sum2, floatValue4, difference2, floatValue10, floatValue52);
            uiRenderHelper.applyFloat(
                floatValue2, floatValue3, floatValue2 + floatValue8, floatValue3 + floatValue8);
            uiRenderHelper.applyFloat(
                floatValue4 - floatValue8, floatValue3, floatValue4, floatValue3 + floatValue8);
            uiRenderHelper.applyFloat(
                floatValue2, floatValue5 - floatValue8, floatValue2 + floatValue8, floatValue5);
            uiRenderHelper.applyFloat(
                floatValue4 - floatValue8, floatValue5 - floatValue8, floatValue4, floatValue5);
            renderHelper2.dispatch();
            renderHelper2.setBoolean(false);
            renderHelper2.execute5();
          }

          return;
        } catch (Throwable exception2) {
          ClientLog.applyThrowable(exception2);
        } finally {
          if (vertexAttributeModArray != null) {
            renderHelper2.setVertexAttributeModArray(vertexAttributeModArray);
          }

          if (this.glyphAtlas.isReady()) {
            renderHelper2.setInt(this.glyphAtlas.getLength());
          }

          if (active2) {
            renderHelper2.execute();
          }
        }
      }
    }
  }

  private void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    float floatValue5;
    if (!((floatValue5 = floatValue3 - floatValue) <= 0.0F) && !(floatValue4 <= floatValue2)) {
      float floatValue6 =
          MathHelper.createFloat(MathHelper.computeFloat(this.red / 4.0F, 1.0F), 4.0F);
      int count2 =
          MathHelper.computeInt(
              1, MathHelper.createInt(32, (int) MathHelper.getDouble5(floatValue5 / floatValue6)));
      floatValue5 /= count2;

      for (int index2 = 0; index2 < count2; index2++) {
        float sum = floatValue + index2 * floatValue5;
        float floatValue7 = index2 == count2 - 1 ? floatValue3 : sum + floatValue5;
        float quotient = (sum + floatValue7) / 2.0F;

        for (int index3 = 0; index3 < count2; index3++) {
          float sum2 = floatValue2 + index3 * floatValue5;
          float floatValue8 = index3 == count2 - 1 ? floatValue4 : sum2 + floatValue5;
          float floatValue9 = this.createFloat(quotient, sum2);
          float floatValue10 = this.createFloat(quotient, floatValue8);
          if (!(floatValue9 <= 0.0F) || !(floatValue10 <= 0.0F)) {
            this.applyFloat(sum, sum2, floatValue7, floatValue8, floatValue9, floatValue10);
          }
        }
      }
    }
  }

  private float createFloat(float floatValue, float floatValue2) {
    float floatValue3;
    if (floatValue < this.y) {
      floatValue3 = floatValue2 < this.z ? this.yaw : this.alpha;
    } else {
      floatValue3 = floatValue2 < this.z ? this.pitch : this.scale;
    }

    floatValue = MathHelper.parseFloat(floatValue - this.y) - (this.width - floatValue3);
    floatValue2 = MathHelper.parseFloat(floatValue2 - this.z) - (this.height - floatValue3);
    float floatValue4 = MathHelper.computeFloat(floatValue, 0.0F);
    float floatValue5 = MathHelper.computeFloat(floatValue2, 0.0F);
    if ((floatValue =
            -((float) MathHelper.getDouble7(floatValue4 * floatValue4 + floatValue5 * floatValue5)
                    + MathHelper.createFloat(MathHelper.computeFloat(floatValue, floatValue2), 0.0F)
                    - floatValue3)
                / this.red)
        <= 0.0F) {
      return 0.0F;
    } else {
      return floatValue >= 1.0F ? 1.0F : floatValue;
    }
  }

  private void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6) {
    if (!(floatValue >= floatValue3) && !(floatValue2 >= floatValue4)) {
      RenderHelper renderHelper2 = this.renderHelper;
      float floatValue7 = this.getFloat(floatValue);
      float floatValue8 = this.findFloat(floatValue2);
      float floatValue9 = this.getFloat(floatValue3);
      float floatValue10 = this.findFloat(floatValue4);
      int intValue = getInt(floatValue5);
      int intValue2 = getInt(floatValue6);
      renderHelper2.processFloat(
          floatValue,
          floatValue2,
          floatValue3,
          floatValue4,
          floatValue7,
          floatValue8,
          floatValue9,
          floatValue10,
          intValue,
          intValue2);
    }
  }

  private void updateFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6) {
    if (!(floatValue >= floatValue3) && !(floatValue2 >= floatValue4)) {
      RenderHelper renderHelper2 = this.renderHelper;
      float floatValue7 = this.getFloat(floatValue);
      float floatValue8 = this.findFloat(floatValue2);
      float floatValue9 = this.getFloat(floatValue3);
      float floatValue10 = this.findFloat(floatValue4);
      int intValue = getInt(floatValue5);
      int intValue2 = getInt(floatValue6);
      renderHelper2.dispatch(
          floatValue,
          floatValue2,
          floatValue3,
          floatValue4,
          floatValue7,
          floatValue8,
          floatValue9,
          floatValue10,
          intValue,
          intValue2);
    }
  }

  private float getFloat(float floatValue) {
    return this.green + floatValue * this.blue;
  }

  private float findFloat(float floatValue) {
    return this.speed + floatValue * this.range;
  }

  private static int getInt(float floatValue) {
    int intValue;
    return ((intValue = MathHelper.getInt(floatValue * 255.0F)) < 0
                ? 0
                : (intValue > 255 ? 255 : intValue))
            << 24
        | 16777215;
  }

  private int getInt() {
    if (this.moduleManager.renderSettings != null) {
      ;
    }

    if (!DrawContextHelper.isReady()) {
      return 3;
    } else {
      return ClientState.dirty && !ShaderUniformBridge.getShaderUniformBridg().isValid() ? 3 : 0;
    }
  }

  private int readInt() {
    BlurShaderPass blurShaderPass2;
    return (blurShaderPass2 = this.getBlurShaderPass()) != null ? blurShaderPass2.createInt() : -1;
  }

  private GlShaderProgramHelper getGlShaderProgramHel() {
    if (glShaderProgramHelper == null) {
      glShaderProgramHelper = new GlShaderProgramHelper();
    }

    return glShaderProgramHelper;
  }

  private BlurShaderPass getBlurShaderPass() {
    if (blurShaderPass == null) {
      blurShaderPass = BlurShaderPass.getBlurShaderPass(this.moduleManager);
    }

    return blurShaderPass;
  }

  public static void initialize() {
    if (blurShaderPass != null) {
      blurShaderPass.update();
      blurShaderPass = null;
    }

    if (glShaderProgramHelper != null) {
      glShaderProgramHelper.render();
      glShaderProgramHelper = null;
    }
  }

  public final void applyInt(
      int intValue, int intValue2, int intValue3, int intValue4, int intValue5) {
    float floatValue = intValue;
    float floatValue2 = intValue2;
    float floatValue3 = intValue3;
    float floatValue4 = intValue4;
    RenderHelper renderHelper2 = this.renderHelper;
    this.dynamicFontRenderer.createFloat(
        renderHelper2, floatValue, floatValue2, floatValue3, floatValue4, intValue5);
  }

  public final void updateFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      int intValue,
      int intValue2) {
    RenderHelper renderHelper2 = this.renderHelper;
    this.dynamicFontRenderer.createFloat(
        renderHelper2, floatValue, floatValue2, floatValue3, floatValue4, intValue, intValue2);
  }

  public final void applyFloat(
      float floatValue, float floatValue2, int intValue, int intValue2, int intValue3) {
    RenderHelper renderHelper2 = this.renderHelper;
    this.dynamicFontRenderer.findFloat(
        renderHelper2, floatValue, floatValue2, intValue, intValue2, intValue3);
  }

  public final void updateFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4, int intValue) {
    RenderHelper renderHelper2 = this.renderHelper;
    this.dynamicFontRenderer.createFloat(
        renderHelper2, floatValue, floatValue2, floatValue3, floatValue4, intValue);
  }

  public final void applyInt(
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4,
      int intValue5,
      int intValue6,
      int intValue7) {
    float floatValue = intValue;
    float floatValue2 = intValue2;
    float floatValue3 = intValue3;
    float floatValue4 = intValue4;
    RenderHelper renderHelper2 = this.renderHelper;
    this.dynamicFontRenderer.createFloat(
        renderHelper2,
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        intValue5,
        intValue6,
        intValue7);
  }

  public final void applyFloat(float floatValue, float floatValue2, int intValue, int intValue2) {
    RenderHelper renderHelper2 = this.renderHelper;
    this.dynamicFontRenderer.computeFloat(
        renderHelper2, floatValue, floatValue2, intValue, intValue2);
  }

  public final void writeFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      int intValue,
      int intValue2) {
    RenderHelper renderHelper2 = this.renderHelper;
    this.dynamicFontRenderer.readFloat(
        renderHelper2, floatValue, floatValue2, floatValue3, floatValue4, intValue, intValue2);
  }

  public final float createFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      int intValue,
      int intValue2,
      int intValue3) {
    RenderHelper renderHelper2 = this.renderHelper;
    return this.dynamicFontRenderer.computeFloat(
        renderHelper2,
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        intValue,
        intValue2,
        intValue3);
  }

  public final void writeFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4, int intValue) {
    RenderHelper renderHelper2 = this.renderHelper;
    this.dynamicFontRenderer.createFloat(
        renderHelper2, floatValue, floatValue2, floatValue3, floatValue4, 1, 5, intValue);
  }

  public final void applyInt(
      int intValue, int intValue2, int intValue3, int intValue4, int intValue5, int intValue6) {
    float floatValue = intValue;
    float floatValue2 = intValue2;
    float floatValue3 = intValue3;
    float floatValue4 = intValue4;
    RenderHelper renderHelper2 = this.renderHelper;
    this.dynamicFontRenderer.getFloat(
        renderHelper2, floatValue, floatValue2, floatValue3, floatValue4, intValue5, intValue6);
  }

  public final void processFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4, int intValue) {
    RenderHelper renderHelper2 = this.renderHelper;
    this.dynamicFontRenderer.getFloat(
        renderHelper2, floatValue, floatValue2, floatValue3, floatValue4, 5, intValue);
  }

  public final void updateInt(
      int intValue, int intValue2, int intValue3, int intValue4, int intValue5, int intValue6) {
    float floatValue = intValue;
    float floatValue2 = intValue2;
    float floatValue3 = intValue3;
    float floatValue4 = intValue4;
    RenderHelper renderHelper2 = this.renderHelper;
    this.dynamicFontRenderer.computeFloat(
        renderHelper2, floatValue, floatValue2, floatValue3, floatValue4, intValue5, intValue6);
  }

  public final void writeInt(
      int intValue, int intValue2, int intValue3, int intValue4, int intValue5, int intValue6) {
    float floatValue = intValue;
    float floatValue2 = intValue2;
    float floatValue3 = intValue3;
    float floatValue4 = intValue4;
    RenderHelper renderHelper2 = this.renderHelper;
    this.dynamicFontRenderer.findFloat(
        renderHelper2, floatValue, floatValue2, floatValue3, floatValue4, intValue5, intValue6);
  }

  public final void processInt(
      int intValue, int intValue2, int intValue3, int intValue4, int intValue5, int intValue6) {
    RenderHelper renderHelper2 = this.renderHelper;
    this.scaledFontRenderer.createInt(
        renderHelper2, intValue, intValue2, intValue3, intValue4, intValue5, intValue6);
  }

  public final void updateInt(
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4,
      int intValue5,
      int intValue6,
      int intValue7) {
    RenderHelper renderHelper2 = this.renderHelper;
    this.scaledFontRenderer.createInt(
        renderHelper2, intValue, intValue2, intValue3, intValue4, intValue5, intValue6, intValue7);
  }

  public final void applyUiItemRenderer(
      UiItemRenderer uiItemRenderer, Object value, int intValue, int intValue2) {
    float floatValue = intValue;
    float floatValue2 = intValue2;
    RenderHelper renderHelper2 = this.renderHelper;
    uiItemRenderer.applyRenderHelper(renderHelper2, value, floatValue, floatValue2);
  }

  public final void applyUiItemRenderer(
      UiItemRenderer uiItemRenderer,
      Object value,
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4) {
    float floatValue = intValue;
    float floatValue2 = intValue2;
    float floatValue3 = intValue3;
    float floatValue4 = intValue4;
    RenderHelper renderHelper2 = this.renderHelper;
    uiItemRenderer.applyRenderHelper(
        renderHelper2, value, floatValue, floatValue2, floatValue3, floatValue4);
  }

  public final void applyUiItemRenderer(
      UiItemRenderer uiItemRenderer,
      Object value,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    RenderHelper renderHelper2 = this.renderHelper;
    uiItemRenderer.applyRenderHelper(
        renderHelper2, value, floatValue, floatValue2, floatValue3, floatValue4);
  }

  public final void updateUiItemRenderer(
      UiItemRenderer uiItemRenderer,
      Object value,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    RenderHelper renderHelper2 = this.renderHelper;
    uiItemRenderer.updateRenderHelper(
        renderHelper2, value, floatValue, floatValue2, floatValue3, floatValue4);
  }

  public final void updateInt(
      int intValue, int intValue2, int intValue3, int intValue4, int intValue5) {
    float floatValue = intValue;
    float floatValue2 = intValue2;
    RenderHelper renderHelper2 = this.renderHelper;
    this.dynamicFontRenderer.computeFloat(
        renderHelper2, floatValue, floatValue2, intValue3, intValue4, intValue5);
  }

  public final void updateInt(int intValue, int intValue2, int intValue3, int intValue4) {
    float floatValue = intValue;
    float floatValue2 = intValue2;
    RenderHelper renderHelper2 = this.renderHelper;
    this.dynamicFontRenderer.createFloat(
        renderHelper2, floatValue, floatValue2, intValue3, intValue4);
  }

  public final void writeInt(
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4,
      int intValue5,
      int intValue6,
      int intValue7) {
    float floatValue = intValue;
    float floatValue2 = intValue2;
    RenderHelper renderHelper2 = this.renderHelper;
    this.dynamicFontRenderer.createFloat(
        renderHelper2,
        floatValue,
        floatValue2,
        intValue3,
        intValue4,
        intValue5,
        intValue6,
        intValue7);
  }

  public final void applyAbstractFontRender(
      AbstractFontRenderer abstractFontRenderer,
      ProtectedCharSequence text,
      int intValue,
      int intValue2,
      int intValue3) {
    try {
      float floatValue = intValue;
      float floatValue2 = intValue2;
      RenderHelper renderHelper2 = this.renderHelper;
      abstractFontRenderer.createFloat(renderHelper2, text, floatValue, floatValue2, intValue3);
    } catch (Throwable exception) {
    }
  }

  public final void applyAbstractFontRender(
      AbstractFontRenderer abstractFontRenderer,
      ComponentStyleFactory componentStyleFactory,
      int intValue,
      int intValue2,
      int intValue3) {
    try {
      RenderHelper renderHelper2 = this.renderHelper;
      float floatValue = intValue;
      float floatValue2 = intValue2;
      ProtectedCharSequence protectedCharSequence = componentStyleFactory.protectedCharSequence;
      int intValue4 = componentStyleFactory.protectedCharSequence.getInt();
      abstractFontRenderer.createFloat(
          renderHelper2, protectedCharSequence, intValue4, floatValue, floatValue2, intValue3);
    } catch (Throwable exception) {
    }
  }

  public final void applyAbstractFontRender(
      AbstractFontRenderer abstractFontRenderer,
      ProtectedCharSequence text,
      int intValue,
      int intValue2,
      int intValue3,
      float floatValue) {
    try {
      float floatValue2 = intValue;
      float floatValue3 = intValue2;
      RenderHelper renderHelper2 = this.renderHelper;
      abstractFontRenderer.createFloat(
          renderHelper2, text, floatValue2, floatValue3, intValue3, floatValue);
    } catch (Throwable exception) {
    }
  }

  public final void applyAbstractFontRender(
      AbstractFontRenderer abstractFontRenderer,
      ProtectedCharSequence text,
      float floatValue,
      float floatValue2,
      int intValue,
      float floatValue3) {
    try {
      RenderHelper renderHelper2 = this.renderHelper;
      abstractFontRenderer.createFloat(
          renderHelper2, text, floatValue, floatValue2, intValue, floatValue3);
    } catch (Throwable exception) {
    }
  }

  public final void applyAbstractFontRender(
      AbstractFontRenderer abstractFontRenderer,
      ComponentStyleFactory componentStyleFactory,
      float floatValue,
      float floatValue2,
      int intValue,
      float floatValue3) {
    try {
      RenderHelper renderHelper2 = this.renderHelper;
      ProtectedCharSequence protectedCharSequence = componentStyleFactory.protectedCharSequence;
      int intValue2 = componentStyleFactory.protectedCharSequence.getInt();
      abstractFontRenderer.createFloat(
          renderHelper2,
          protectedCharSequence,
          intValue2,
          floatValue,
          floatValue2,
          intValue,
          floatValue3);
    } catch (Throwable exception) {
    }
  }

  public final void applyAbstractFontRender(
      AbstractFontRenderer abstractFontRenderer,
      ProtectedString text,
      int intValue,
      int intValue2,
      int intValue3,
      float floatValue,
      float floatValue2) {
    RenderHelper renderHelper2 = this.renderHelper;
    float floatValue3 = intValue;
    float floatValue4 = intValue2;
    int intValue4 = text.getInt();
    abstractFontRenderer.createFloat(
        renderHelper2,
        text,
        intValue4,
        floatValue3,
        floatValue4,
        intValue3,
        floatValue,
        floatValue2);
  }

  public final void updateAbstractFontRender(
      AbstractFontRenderer abstractFontRenderer,
      ProtectedCharSequence text,
      float floatValue,
      float floatValue2,
      int intValue,
      float floatValue3) {
    RenderHelper renderHelper2 = this.renderHelper;
    int intValue2 = text.getInt();
    abstractFontRenderer.computeFloat(
        renderHelper2, text, intValue2, floatValue, floatValue2, intValue, floatValue3);
  }
}
