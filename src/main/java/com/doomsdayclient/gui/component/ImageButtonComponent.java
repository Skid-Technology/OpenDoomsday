package com.doomsdayclient.gui.component;

import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.render.UiRenderHelperEntry;
import com.doomsdayclient.render.GlStateGuard1_15;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.render.font.FontAsciiTable;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.math.MathHelper;
import org.lwjgl.opengl.GL11;

public class ImageButtonComponent extends ActionButtonComponent {
  private int index17 = 1;
  public int index18 = -1;
  public ProtectedString protectedString2;
  private float speed;
  private float range;
  private int index19;

  public ImageButtonComponent() {}

  public ImageButtonComponent(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.updateFloat(floatValue, floatValue2, floatValue3, floatValue4);
  }

  @Override
  public void applyUiRenderHelper(
      UiRenderHelper uiRenderHelper, UiRenderHelperEntry uiRenderHelperEntry) {
    super.applyUiRenderHelper(uiRenderHelper, uiRenderHelperEntry);
    int index102 = super.index10;
    int index82 = super.index8;
    int index92 = super.index9;
    int index72 = super.index7;
    index92 -= index72;
    index102 -= index82;
    if (this.index18 == FontAsciiTable.keyCode) {
      uiRenderHelper.updateInt(
          index72, index82, index92, 1, super.clickGuiTheme3.getInt(uiRenderHelperEntry));
    } else if (this.index18 != -1) {
      if (index92 != index102 && this.getScale() == this.getPitch()) {
        index102 = index92 = findInt(index92, index102);
      }

      uiRenderHelper.processInt(
          this.index18,
          index72,
          index82,
          index92,
          index102,
          super.clickGuiTheme3.getInt(uiRenderHelperEntry));
    }

    long intValue;
    if (this.protectedString2 != null
        && super.initialized
        && (intValue = super.guiActionListener.buildInt()) - this.index19 > 250L
        && intValue - this.index19 < 7500L) {
      super.guiActionListener.applyProtectedString(
          this.protectedString2, (int) this.speed, (int) this.range);
    }
  }

  @Override
  public void applyFloat(float speed2, float range2) {
    this.speed = speed2;
    this.range = range2;
    this.index19 = super.guiActionListener.buildInt();
    super.initialized = true;
  }

  @Override
  public void applyFloat(float speed2, float range2, float floatValue, float floatValue2) {
    this.speed = speed2;
    this.range = range2;
  }

  @Override
  public void execute() {
    super.initialized = false;
  }

  @Override
  public void setUiRenderHelper(UiRenderHelper uiRenderHelper) {
    uiRenderHelper.applyInt(
        super.guiContainer.capacity,
        super.guiContainer.offset,
        super.guiContainer.delay,
        super.guiContainer.ticks);
    this.applyUiRenderHelper(uiRenderHelper);
    if (super.initialized && super.clickGuiTheme2 != null) {
      if (this.index18 != 6 && this.index18 != 7) {
        uiRenderHelper.applyInt(
            super.mode, super.state, super.flags, super.limit, super.clickGuiTheme2.getInt7());
      } else {
        uiRenderHelper.updateInt(
            super.color, super.keyCode, this.createInt(), super.clickGuiTheme2.getInt7());
      }
    }

    int difference = super.button - super.color;
    int difference2 = super.slot - super.keyCode;
    if (this.index18 == 0) {
      difference2 = MathHelper.getInt((float) (difference2 / 2 - this.index17 / 2));
      uiRenderHelper.applyInt(
          super.color + 2,
          super.keyCode + difference2,
          super.button - 2,
          super.keyCode + difference2 + this.index17,
          super.clickGuiTheme3.getInt7());
      difference = difference / 2 - this.index17 / 2;
      uiRenderHelper.applyInt(
          super.color + difference,
          super.keyCode + 2,
          super.color + difference + this.index17,
          super.slot - 2,
          super.clickGuiTheme3.getInt7());
    } else if (this.index18 == 1) {
      difference2 = difference2 / 2 - this.index17 / 2;
      uiRenderHelper.applyInt(
          super.color + 2,
          super.keyCode + difference2,
          super.button - 2,
          super.keyCode + difference2 + this.index17,
          super.clickGuiTheme3.getInt7());
    } else if (this.index18 == 2) {
      uiRenderHelper.processInt(
          FontAsciiTable.size, super.color, super.keyCode, difference, difference2, -1);
    } else if (this.index18 == 3) {
      uiRenderHelper.processInt(
          FontAsciiTable.color, super.color, super.keyCode, difference, difference2, -1);
    } else if (this.index18 == 4) {
      uiRenderHelper.processInt(
          FontAsciiTable.index, super.color, super.keyCode, difference, difference2, -1);
    } else if (this.index18 == 5) {
      uiRenderHelper.processInt(
          FontAsciiTable.count, super.color, super.keyCode, difference, difference2, -1);
    } else if (this.index18 == 6) {
      uiRenderHelper.updateInt(super.color, super.keyCode, difference, 1, -1);
    } else if (this.index18 == 7) {
      uiRenderHelper.updateInt(super.color, super.keyCode, difference, 1, -1);
      difference2 = difference / 4;
      difference = super.button - difference2 - (super.color + difference2);
      uiRenderHelper.updateInt(
          super.color + difference2, super.keyCode + difference2, difference, -1);
    } else if (this.index18 == 8) {
      uiRenderHelper.processInt(
          FontAsciiTable.length, super.color, super.keyCode, difference, difference2, -1);
    } else if (this.index18 == 10) {
      uiRenderHelper.processInt(
          FontAsciiTable.capacity, super.color, super.keyCode, difference, difference2, -1);
    } else if (this.index18 == 11) {
      uiRenderHelper.processInt(
          FontAsciiTable.offset, super.color, super.keyCode, difference, difference2, -1);
    }

    if (this.protectedString2 != null && super.initialized) {
      this.readGuiActionListener()
          .applyProtectedString(this.protectedString2, (int) this.speed, (int) this.range);
    }

    if (super.accountStatusHeader != null) {
      super.accountStatusHeader.applyUiRenderHelper(uiRenderHelper, this, false);
    }

    uiRenderHelper.applyInt(super.capacity, super.offset, super.delay, super.ticks);
  }

  public void applyUiRenderHelper(UiRenderHelper uiRenderHelper) {
    int limit2 = super.limit;
    if (super.clickGuiTheme != null) {
      int intValue;
      if (!super.running || !super.initialized) {
        intValue = super.clickGuiTheme.getInt7();
      } else if (super.clickGuiTheme2 != null) {
        intValue = super.clickGuiTheme2.getInt7();
      } else {
        intValue = super.clickGuiTheme.fromFloat(0.4F);
      }

      uiRenderHelper.applyInt(super.mode, super.state, super.flags, limit2, intValue);
    }
  }

  public void applyRenderHelper(RenderHelper renderHelper) {
    GlStateGuard1_15 glStateGuard1_15 = renderHelper.glStateGuard1_15;
    float limit2 = super.limit;
    if (super.clickGuiTheme != null) {
      if (!super.running || !super.initialized) {
        super.clickGuiTheme.render();
      } else if (super.clickGuiTheme2 != null) {
        super.clickGuiTheme2.render();
      } else {
        super.clickGuiTheme.applyFloat(0.4F);
      }

      glStateGuard1_15.draw(super.mode, super.state, super.flags, limit2);
    }
  }

  @Override
  public void applyRenderHelper(RenderHelper renderHelper, float floatValue) {
    GlStateGuard1_15 glStateGuard1_15 = renderHelper.glStateGuard1_15;
    this.setRenderHelper(renderHelper);
    this.applyRenderHelper(renderHelper);
    if (super.initialized && super.clickGuiTheme2 != null) {
      if (this.index18 != 6 && this.index18 != 7) {
        super.clickGuiTheme2.render();
        glStateGuard1_15.draw(super.mode, super.state, super.flags, super.limit);
      } else {
        super.clickGuiTheme2.render();
        glStateGuard1_15.render(
            16,
            (float) (super.mode + this.getInt3() / 2),
            (float) (super.state + this.getInt2() / 2),
            5.0F * super.guiActionListener.getFloat());
      }
    }

    int difference = super.button - super.color;
    int difference2 = super.slot - super.keyCode;
    super.clickGuiTheme3.render();
    if (this.index18 == 0) {
      float difference3 = difference2 / 2 - this.index17 / 2;
      glStateGuard1_15.draw(
          super.color + 2,
          super.keyCode + difference3,
          super.button - 2,
          super.keyCode + difference3 + this.index17);
      float difference4 = difference / 2 - this.index17 / 2;
      glStateGuard1_15.draw(
          super.color + difference4,
          super.keyCode + 2,
          super.color + difference4 + this.index17,
          super.slot - 2);
    } else if (this.index18 == 1) {
      float difference5 = difference2 / 2 - this.index17 / 2;
      glStateGuard1_15.draw(
          super.color + 2,
          super.keyCode + difference5,
          super.button - 2,
          super.keyCode + difference5 + this.index17);
    } else {
      if (this.index18 == 2) {
        throw new NullPointerException();
      }

      if (this.index18 == 3) {
        float quotient = difference2 / 2.8F;
        GL11.glTranslatef(super.color + difference / 2, super.keyCode + difference2 / 2, 0.0F);
        glStateGuard1_15.render(45.0F);
        GL11.glTranslatef(-difference / 2, -difference2 / 2, 0.0F);
        glStateGuard1_15.draw(quotient - 2.0F, quotient + 3.0F, difference - 1, quotient + 4.0F);
        glStateGuard1_15.draw(quotient - 2.0F, quotient - 2.0F, quotient - 1.0F, quotient + 4.0F);
        GL11.glTranslatef(difference / 2, difference2 / 2, 0.0F);
        glStateGuard1_15.render(-45.0F);
        GL11.glTranslatef(
            -(super.color + difference / 2), -(super.keyCode + difference2 / 2), 0.0F);
      } else {
        if (this.index18 == 4) {
          throw new NullPointerException();
        }

        if (this.index18 == 5) {
          throw new NullPointerException();
        }

        if (this.index18 != 6 && this.index18 != 7) {
          if (this.index18 == 8) {
            throw new NullPointerException();
          }

          if (this.index18 == 10) {
            throw new NullPointerException();
          }

          if (this.index18 == 11) {
            throw new NullPointerException();
          }
        }
      }
    }

    if (this.protectedString2 != null && super.initialized) {
      this.readGuiActionListener()
          .applyProtectedString(this.protectedString2, this.speed, this.range);
    }

    if (super.accountStatusHeader != null) {
      super.accountStatusHeader.applyGlStateGuard1_15(glStateGuard1_15, this, floatValue);
    }

    renderHelper.writeFloat(super.capacity, super.offset, super.delay, super.ticks);
  }
}
