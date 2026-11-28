package com.doomsdayclient.gui.component;

import com.doomsdayclient.gui.click.PrecisionFloatSettingActionAdapter;
import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.render.UiRenderHelperEntry;
import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.render.GlStateGuard1_15;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.util.math.MathHelper;

public final class SettingTitleLabel extends LabeledComponent {
  private ClickGuiTheme clickGuiTheme2 = ClickGuiTheme.CLICK_GUI_THEME2;
  private ClickGuiTheme clickGuiTheme3 = ClickGuiTheme.CLICK_GUI_THEME5;
  private ClickGuiTheme clickGuiTheme4 = ClickGuiTheme.CLICK_GUI_THEME10;
  private ClickGuiTheme clickGuiTheme5;
  private ClickGuiTheme clickGuiTheme6;
  private double minX;
  private double minY;
  private double minZ = 10.0;
  private double maxX;
  private double maxY;
  private int index17;
  private int index18;
  private int index19;
  private float speed;
  private float range;
  private boolean initialized;
  private float distance;
  private float factor;
  private int index20;
  private int index21;
  private int index22;
  private int index23;
  public float progress = Float.POSITIVE_INFINITY;
  public float opacity = Float.NEGATIVE_INFINITY;
  private PrecisionFloatSettingActionAdapter precisionFloatSettingActio;
  private int index24;
  private boolean running;
  private boolean loaded;
  private float lineWidth;
  private float minValue;
  private long address;

  public SettingTitleLabel() {}

  public SettingTitleLabel(float floatValue) {
    this.updateFloat(0.0F, 0.0F, floatValue, 8.0F);
    this.speed = 8.0F / 3.0F;
    this.range = this.speed;
    this.distance = 8.0F / 2.0F;
    this.initialized = true;
  }

  @Override
  public final void applyUiRenderHelper(
      UiRenderHelper uiRenderHelper, UiRenderHelperEntry uiRenderHelperEntry) {
    this.applyUiRenderHelperEntr(uiRenderHelperEntry);
    int total = super.guiContainer.index3;
    int index122 = super.guiContainer.index4;
    int index132 = super.guiContainer.index5;
    int index142 = super.guiContainer.index6;
    uiRenderHelper.applyInt(total, index122, index132, index142);
    total = super.index11;
    index122 = super.index12;
    index132 = super.index13;
    index142 = super.index14;
    if (super.z >= 0.0F && super.width >= 0.0F) {
      boolean active = this.isActive3();
      int intValue = MathHelper.getInt(this.distance * uiRenderHelper.x);
      int intValue2 = MathHelper.getInt(this.factor * uiRenderHelper.x);
      int intValue3 = computeInt(intValue, intValue2);
      int intValue4 = MathHelper.getInt(this.range * uiRenderHelper.x);
      int intValue5 = MathHelper.getInt(this.speed * uiRenderHelper.x);
      int difference = index142 - index122;
      int intValue6;
      int sum =
          (intValue6 = MathHelper.getInt(index122 + (difference - intValue4) / 2.0F)) + intValue4;
      int intValue7;
      int sum2 =
          (intValue7 = MathHelper.getInt(index122 + (difference - intValue5) / 2.0F)) + intValue5;
      total += intValue3;
      double doubleValue;
      if ((doubleValue =
              (intValue3 = (index132 = index132 - intValue3) - total)
                  / (this.minZ - this.maxX)
                  * (this.minX - this.maxX))
          < 0.0) {
        doubleValue = 0.0;
      } else if (doubleValue > intValue3) {
        doubleValue = intValue3;
      }

      double doubleValue2;
      if ((doubleValue2 = intValue3 / (this.minZ - this.maxX) * (this.minY - this.maxX)) < 0.0) {
        doubleValue2 = 0.0;
      } else if (doubleValue > intValue3) {
        doubleValue2 = intValue3;
      }

      intValue3 = (int) MathHelper.getLong(total + doubleValue);
      int intValue8 = (int) MathHelper.getLong(total + doubleValue2);
      index122 = MathHelper.getInt(index122 + (index142 - index122) / 2.0F);
      index142 = active ? this.clickGuiTheme4.getInt7() : this.clickGuiTheme4.findInt(0.3F);
      int intValue9 = active ? this.clickGuiTheme3.getInt7() : this.clickGuiTheme3.findInt(0.3F);
      if (this.initialized) {
        uiRenderHelper.applyInt(intValue3, intValue7, intValue8, sum2, intValue5 / 2, index142);
        uiRenderHelper.applyInt(total, intValue6, intValue3, sum, intValue4 / 2, intValue9);
        uiRenderHelper.applyInt(intValue8, intValue6, index132, sum, intValue4 / 2, intValue9);
      } else {
        uiRenderHelper.applyInt(intValue3, intValue7, intValue8, sum2, index142);
        uiRenderHelper.applyInt(total, intValue6, intValue3, sum, intValue9);
        uiRenderHelper.applyInt(intValue8, intValue6, index132, sum, intValue9);
      }

      if (intValue > 0) {
        uiRenderHelper.updateInt(
            intValue3 - intValue, index122 - intValue, intValue << 1, index142);
        uiRenderHelper.updateInt(
            intValue8 - intValue, index122 - intValue, intValue << 1, index142);
      }

      if (intValue2 > 0) {
        ;
      }

      if (super.accountStatusHeader != null) {
        super.accountStatusHeader.applyUiRenderHelper(uiRenderHelper, this, false);
      }
    }

    long longValue;
    if (super.protectedString != null
        && this.running
        && (longValue = getLong()) - this.address > 250L
        && longValue - this.address < 7500L) {
      super.guiActionListener.applyProtectedString(
          super.protectedString, (int) this.lineWidth, (int) this.minValue);
    }

    super.applyUiRenderHelper(uiRenderHelper, uiRenderHelperEntry);
  }

  @Override
  public final void setUiRenderHelper(UiRenderHelper uiRenderHelper) {
    uiRenderHelper.applyInt(
        super.guiContainer.capacity,
        super.guiContainer.offset,
        super.guiContainer.delay,
        super.guiContainer.ticks);
    if (super.z >= 0.0F && super.width >= 0.0F) {
      int index222 = this.index22;
      int index232 = this.index23;
      int index202 = this.index20;
      int index212 = this.index21;
      double index182;
      if ((index182 = this.index18 / (this.minZ - this.maxX) * (this.minX - this.maxX)) < 0.0) {
        index182 = 0.0;
      } else if (index182 > this.index18) {
        index182 = this.index18;
      }

      double index183;
      if ((index183 = this.index18 / (this.minZ - this.maxX) * (this.minY - this.maxX)) < 0.0) {
        index183 = 0.0;
      } else if (index182 > this.index18) {
        index183 = this.index18;
      }

      int intValue = (int) MathHelper.getLong(index202 + index182);
      int intValue2 = (int) MathHelper.getLong(index202 + index183);
      boolean active3;
      if (active3 = this.isActive3()) {
        uiRenderHelper.applyInt(
            index202, index222, intValue, index232, this.clickGuiTheme3.getInt7());
        uiRenderHelper.applyInt(
            intValue, index222, intValue2, index232, this.clickGuiTheme4.getInt7());
        uiRenderHelper.applyInt(
            intValue2, index222, index212, index232, this.clickGuiTheme3.getInt7());
      } else {
        uiRenderHelper.applyInt(
            index202, index222, intValue, index232, this.clickGuiTheme3.findInt(0.3F));
        uiRenderHelper.applyInt(
            intValue, index222, intValue2, index232, this.clickGuiTheme4.findInt(0.3F));
        uiRenderHelper.applyInt(
            intValue2, index222, index212, index232, this.clickGuiTheme3.findInt(0.3F));
      }

      if (!this.running || !active3) {
        this.clickGuiTheme2.getInt7();
        if (this.running) {
          index222 = this.clickGuiTheme2.fromFloat(0.15F);
        } else {
          index222 = this.clickGuiTheme2.getInt7();
        }

        uiRenderHelper.updateInt(intValue - this.index19, super.state, this.index19 << 1, index222);
        uiRenderHelper.updateInt(
            intValue2 - this.index19, super.state, this.index19 << 1, index222);
      } else if (this.loaded) {
        index222 = this.clickGuiTheme2.getInt7();
        uiRenderHelper.updateInt(
            intValue2 - this.index19, super.state, this.index19 << 1, index222);
        if (this.running) {
          index222 = this.clickGuiTheme2.fromFloat(0.15F);
        }

        uiRenderHelper.updateInt(intValue - this.index19, super.state, this.index19 << 1, index222);
      } else {
        index222 = this.clickGuiTheme2.getInt7();
        uiRenderHelper.updateInt(intValue - this.index19, super.state, this.index19 << 1, index222);
        if (this.running) {
          index222 = this.clickGuiTheme2.fromFloat(0.15F);
        }

        uiRenderHelper.updateInt(
            intValue2 - this.index19, super.state, this.index19 << 1, index222);
      }

      if (super.accountStatusHeader != null) {
        super.accountStatusHeader.applyUiRenderHelper(uiRenderHelper, this, false);
      }
    }

    super.setUiRenderHelper(uiRenderHelper);
  }

  @Override
  public final void applyRenderHelper(RenderHelper renderHelper, float floatValue) {
    GlStateGuard1_15 glStateGuard1_15 = renderHelper.glStateGuard1_15;
    this.setRenderHelper(renderHelper);
    if (super.clickGuiTheme != null) {
      super.clickGuiTheme.render();
    }

    if (super.z >= 0.0F && super.width >= 0.0F) {
      float index222 = this.index22;
      float index232 = this.index23;
      float index202 = this.index20;
      float index212 = this.index21;
      double index182;
      if ((index182 = this.index18 / (this.minZ - this.maxX) * (this.minX - this.maxX)) < 0.0) {
        index182 = 0.0;
      } else if (index182 > this.index18) {
        index182 = this.index18;
      }

      double index183;
      if ((index183 = this.index18 / (this.minZ - this.maxX) * (this.minY - this.maxX)) < 0.0) {
        index183 = 0.0;
      } else if (index182 > this.index18) {
        index183 = this.index18;
      }

      float floatValue2 = (float) (index202 + index182);
      float floatValue3 = (float) (index202 + index183);
      boolean active3;
      if (active3 = this.isActive3()) {
        this.clickGuiTheme3.render();
        glStateGuard1_15.draw(index202, index222, floatValue2, index232);
        this.clickGuiTheme4.render();
        glStateGuard1_15.draw(floatValue2, index222, floatValue3, index232);
        this.clickGuiTheme3.render();
        glStateGuard1_15.draw(floatValue3, index222, index212, index232);
      } else {
        glStateGuard1_15.render(this.clickGuiTheme3);
        glStateGuard1_15.draw(index202, index222, floatValue2, index232);
        glStateGuard1_15.render(this.clickGuiTheme4);
        glStateGuard1_15.draw(floatValue2, index222, floatValue3, index232);
        glStateGuard1_15.render(this.clickGuiTheme3);
        glStateGuard1_15.draw(floatValue3, index222, index212, index232);
        glStateGuard1_15.render(this.clickGuiTheme2);
      }

      if (this.running && active3) {
        if (this.loaded) {
          this.clickGuiTheme2.render();
          glStateGuard1_15.render(
              12, floatValue3, (float) (super.state + this.index19), (float) this.index19);
          if (this.running) {
            glStateGuard1_15.draw(this.clickGuiTheme2);
          }

          glStateGuard1_15.render(
              12, floatValue2, (float) (super.state + this.index19), (float) this.index19);
        } else {
          this.clickGuiTheme2.render();
          glStateGuard1_15.render(
              12, floatValue2, (float) (super.state + this.index19), (float) this.index19);
          if (this.running) {
            glStateGuard1_15.draw(this.clickGuiTheme2);
          }

          glStateGuard1_15.render(
              12, floatValue3, (float) (super.state + this.index19), (float) this.index19);
        }
      } else {
        if (this.running) {
          glStateGuard1_15.draw(this.clickGuiTheme2);
        } else {
          this.clickGuiTheme2.render();
        }

        glStateGuard1_15.render(
            12, floatValue2, (float) (super.state + this.index19), (float) this.index19);
        glStateGuard1_15.render(
            12, floatValue3, (float) (super.state + this.index19), (float) this.index19);
      }

      if (super.accountStatusHeader != null) {
        super.accountStatusHeader.applyGlStateGuard1_15(glStateGuard1_15, this, floatValue);
      }
    }

    super.applyRenderHelper(renderHelper, floatValue);
  }

  private void dispatch(float floatValue, boolean flag) {
    float sum = super.index + this.index19;
    double minX2;
    double doubleValue =
        MathHelper.getDouble2(
            (minX2 = this.maxX + (floatValue - sum) / this.index18 * (this.minZ - this.maxX))
                - this.minX);
    double doubleValue2 = MathHelper.getDouble2(minX2 - this.minY);
    int intValue = 0;
    boolean ready = super.guiActionListener.isReady();
    if (doubleValue == doubleValue2) {
      if (minX2 < this.minX) {
        intValue = 1;
      }
    } else if (doubleValue < doubleValue2) {
      intValue = 1;
    }

    if (flag) {
      if (this.index24 == 0) {
        if (intValue != 0) {
          this.index24 = 1;
        } else {
          this.index24 = 2;
        }
      } else {
        intValue = this.index24 == 1 ? 1 : 0;
      }
    }

    if (ready) {
      this.minX = minX2;
      this.minY = minX2;
      if (this.index17 > 0) {
        int intValue2 = this.getInt(this.index17 - 1);
        this.minX = (double) MathHelper.getLong(this.minX * intValue2) / intValue2;
        this.minY = this.minX;
      }
    } else if (intValue != 0) {
      this.minX = minX2;
      if (this.index17 > 0) {
        int intValue3 = this.getInt(this.index17 - 1);
        this.minX = (double) MathHelper.getLong(this.minX * intValue3) / intValue3;
      }

      if (this.minY - this.minX > this.progress) {
        this.minY = this.minX + this.progress;
      }

      if (this.minY - this.minX < this.opacity) {
        this.minY = this.minX + this.opacity;
      }
    } else {
      this.minY = minX2;
      if (this.index17 > 0) {
        int intValue4 = this.getInt(this.index17 - 1);
        this.minY = (double) MathHelper.getLong(this.minY * intValue4) / intValue4;
      }

      if (this.minY - this.minX > this.progress) {
        this.minX = this.minY - this.progress;
      }

      if (this.minY - this.minX < this.opacity) {
        this.minX = this.minY - this.opacity;
      }
    }

    if (this.minX < this.maxX) {
      this.minX = this.maxX;
    } else if (this.minX > this.minZ) {
      this.minX = this.minZ;
    }

    if (this.minY < this.maxX) {
      this.minY = this.maxX;
    } else if (this.minY > this.minZ) {
      this.minY = this.minZ;
    }

    if (flag) {
      if (this.index24 == 1) {
        if (this.minX > this.minY) {
          this.minX = this.minY;
        }
      } else if (this.index24 == 2 && this.minY < this.minX) {
        this.minY = this.minX;
      }
    }

    this.setBoolean(true);
  }

  @Override
  public final void applyFloat(
      float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {
    if (keyNameRegistry == KeyCode.keyNameRegistry33) {
      this.dispatch(floatValue, false);
    }
  }

  private int getInt(int count2) {
    byte byteValue = 10;

    for (int index25 = 0; index25 < count2; index25++) {
      byteValue *= 10;
    }

    return byteValue;
  }

  @Override
  public final void processFloat(
      float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {
    this.index24 = 0;
  }

  @Override
  public final void applyFloat(float lineWidth2, float minValue2) {
    this.address = GuiComponent.getLong();
    this.lineWidth = lineWidth2;
    this.minValue = minValue2;
    minValue2 = super.index + this.index19;
    double doubleValue;
    double doubleValue2 =
        MathHelper.getDouble2(
            (doubleValue =
                    this.maxX + (lineWidth2 - minValue2) / this.index18 * (this.minZ - this.maxX))
                - this.minX);
    double doubleValue3 = MathHelper.getDouble2(doubleValue - this.minY);
    byte byteValue = 0;
    if (doubleValue2 == doubleValue3) {
      if (doubleValue < this.minX) {
        byteValue = 1;
      }
    } else if (doubleValue2 < doubleValue3) {
      byteValue = 1;
    }

    this.loaded = (byteValue != 0);
    this.running = true;
  }

  @Override
  public final void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    floatValue2 = super.index + this.index19;
    double doubleValue;
    double doubleValue2 =
        MathHelper.getDouble2(
            (doubleValue =
                    this.maxX + (floatValue - floatValue2) / this.index18 * (this.minZ - this.maxX))
                - this.minX);
    double doubleValue3 = MathHelper.getDouble2(doubleValue - this.minY);
    byte byteValue = 0;
    if (doubleValue2 == doubleValue3) {
      if (doubleValue < this.minX) {
        byteValue = 1;
      }
    } else if (doubleValue2 < doubleValue3) {
      byteValue = 1;
    }

    this.loaded = (byteValue != 0);
  }

  @Override
  public final void execute() {
    this.running = false;
  }

  @Override
  public final void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      KeyNameRegistry keyNameRegistry) {
    if (keyNameRegistry == KeyCode.keyNameRegistry33) {
      this.dispatch(floatValue, true);
    }
  }

  @Override
  public final void d_() {
    super.d_();
    int intValue;
    int quotient = (intValue = super.limit - super.state) / 2;
    float sum = super.mode + quotient;
    float difference = super.flags - quotient;
    this.index18 = (int) (difference - sum);
    int intValue2 = (int) (intValue / 3.0F);
    this.index19 = intValue / 2;
    this.index20 = super.mode + quotient;
    this.index21 = super.flags - quotient;
    this.index22 = super.state + (intValue - intValue2) / 2;
    this.index23 = this.index22 + intValue2;
  }

  public final void setMinZ(double minZ2) {
    this.minZ = minZ2;
  }

  public final void setMaxX(double maxX2) {
    this.maxX = maxX2;
  }

  public final double getMinX() {
    return this.minX;
  }

  public final void setFloat9(float minX2) {
    if (MathHelper.getDouble2(this.minX - minX2) > 1.0E-5) {
      this.minX = minX2;
      if (this.minX > this.minY) {
        this.minY = this.minX;
      }

      if (this.index17 > 0) {
        int intValue = this.getInt(this.index17 - 1);
        this.minY = (double) MathHelper.getLong(this.minY * intValue) / intValue;
        this.minX = (double) MathHelper.getLong(this.minX * intValue) / intValue;
      }

      this.setBoolean(false);
    }
  }

  public final double getMinY() {
    return this.minY;
  }

  public final void setFloat10(float minY2) {
    if (MathHelper.getDouble2(this.minY - minY2) > 1.0E-5) {
      this.minY = minY2;
      if (this.minY < this.minX) {
        this.minX = this.minY;
      }

      if (this.index17 > 0) {
        int intValue = this.getInt(this.index17 - 1);
        this.minY = (double) MathHelper.getLong(this.minY * intValue) / intValue;
        this.minX = (double) MathHelper.getLong(this.minX * intValue) / intValue;
      }

      this.setBoolean(false);
    }
  }

  public final void applyInt(int index172) {
    this.index17 = index172;
    if (index172 > 0) {
      int intValue = this.getInt(index172 - 1);
      this.minY = (double) MathHelper.getLong(this.minY * intValue) / intValue;
    }

    if (index172 > 0) {
      int intValue2 = this.getInt(index172 - 1);
      this.minX = (double) MathHelper.getLong(this.minX * intValue2) / intValue2;
    }
  }

  public final void setClickGuiTheme2(ClickGuiTheme clickGuiTheme22) {
    this.clickGuiTheme2 = clickGuiTheme22;
  }

  public final void setClickGuiTheme4(ClickGuiTheme clickGuiTheme42) {
    this.clickGuiTheme4 = clickGuiTheme42;
  }

  public final void setPrecisionFloatSettingActio(
      PrecisionFloatSettingActionAdapter precisionFloatSettingActio2) {
    this.precisionFloatSettingActio = precisionFloatSettingActio2;
  }

  private void setBoolean(boolean booleanValue) {
    if (this.precisionFloatSettingActio != null) {
      this.precisionFloatSettingActio.applySettingTitleLabel(this, booleanValue);
    }
  }
}
