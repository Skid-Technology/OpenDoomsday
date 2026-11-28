package com.doomsdayclient.gui.component;

import com.doomsdayclient.gui.click.RangeIntSettingActionAdapter;
import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.render.UiRenderHelperEntry;
import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.render.GlStateGuard1_15;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.util.math.MathHelper;

public final class SettingSubtitleLabel extends LabeledComponent {
  private ClickGuiTheme clickGuiTheme2 = ClickGuiTheme.CLICK_GUI_THEME2;
  private ClickGuiTheme clickGuiTheme3 = ClickGuiTheme.CLICK_GUI_THEME5;
  private ClickGuiTheme clickGuiTheme4 = ClickGuiTheme.CLICK_GUI_THEME10;
  private ClickGuiTheme clickGuiTheme5;
  private ClickGuiTheme clickGuiTheme6;
  private int index17;
  private int index18;
  private int index19 = 10;
  private int index20;
  private int index21;
  private int index22;
  private int index23;
  private int index24;
  private int index25;
  private int index26;
  private int index27;
  private int index28 = Integer.MAX_VALUE;
  private float speed;
  private float range;
  private boolean initialized;
  private float distance;
  private float factor;
  private RangeIntSettingActionAdapter rangeIntSettingActionAdapt;
  private boolean running;
  private boolean loaded;
  private float progress;
  private float opacity;
  private long address;
  private int index29;

  public SettingSubtitleLabel() {}

  public SettingSubtitleLabel(float floatValue) {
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
      int doubleValue = computeInt(intValue, intValue2);
      int intValue3 = MathHelper.getInt(this.range * uiRenderHelper.x);
      int intValue4 = MathHelper.getInt(this.speed * uiRenderHelper.x);
      int difference = index142 - index122;
      int intValue5;
      int sum =
          (intValue5 = MathHelper.getInt(index122 + (difference - intValue3) / 2.0F)) + intValue3;
      int intValue6;
      int sum2 =
          (intValue6 = MathHelper.getInt(index122 + (difference - intValue4) / 2.0F)) + intValue4;
      total += doubleValue;
      double doubleValue2;
      if ((doubleValue2 =
              (double) (doubleValue = (index132 = index132 - doubleValue) - total)
                  / (this.index19 - this.index20)
                  * (this.index17 - this.index20))
          < 0.0) {
        doubleValue2 = 0.0;
      } else if (doubleValue2 > doubleValue) {
        doubleValue2 = doubleValue;
      }

      double doubleValue3;
      if ((doubleValue3 =
              (double) doubleValue / (this.index19 - this.index20) * (this.index18 - this.index20))
          < 0.0) {
        doubleValue3 = 0.0;
      } else if (doubleValue2 > doubleValue) {
        doubleValue3 = doubleValue;
      }

      doubleValue = (int) MathHelper.getLong(total + doubleValue2);
      int intValue7 = (int) MathHelper.getLong(total + doubleValue3);
      index122 = MathHelper.getInt(index122 + (index142 - index122) / 2.0F);
      index142 = active ? this.clickGuiTheme4.getInt7() : this.clickGuiTheme4.findInt(0.3F);
      int intValue8 = active ? this.clickGuiTheme3.getInt7() : this.clickGuiTheme3.findInt(0.3F);
      if (this.initialized) {
        uiRenderHelper.applyInt(doubleValue, intValue6, intValue7, sum2, intValue4 / 2, index142);
        uiRenderHelper.applyInt(total, intValue5, doubleValue, sum, intValue3 / 2, intValue8);
        uiRenderHelper.applyInt(intValue7, intValue5, index132, sum, intValue3 / 2, intValue8);
      } else {
        uiRenderHelper.applyInt(doubleValue, intValue6, intValue7, sum2, index142);
        uiRenderHelper.applyInt(total, intValue5, doubleValue, sum, intValue8);
        uiRenderHelper.applyInt(intValue7, intValue5, index132, sum, intValue8);
      }

      if (intValue > 0) {
        uiRenderHelper.updateInt(
            doubleValue - intValue, index122 - intValue, intValue << 1, index142);
        uiRenderHelper.updateInt(
            intValue7 - intValue, index122 - intValue, intValue << 1, index142);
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
          super.protectedString, (int) this.progress, (int) this.opacity);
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
      int index262 = this.index26;
      int index272 = this.index27;
      int index242 = this.index24;
      int index252 = this.index25;
      double index222;
      if ((index222 =
              (double) this.index22 / (this.index19 - this.index20) * (this.index17 - this.index20))
          < 0.0) {
        index222 = 0.0;
      } else if (index222 > this.index22) {
        index222 = this.index22;
      }

      double index223;
      if ((index223 =
              (double) this.index22 / (this.index19 - this.index20) * (this.index18 - this.index20))
          < 0.0) {
        index223 = 0.0;
      } else if (index222 > this.index22) {
        index223 = this.index22;
      }

      int intValue = (int) MathHelper.getLong(index242 + index222);
      int intValue2 = (int) MathHelper.getLong(index242 + index223);
      boolean active3;
      if (active3 = this.isActive3()) {
        uiRenderHelper.applyInt(
            index242, index262, intValue, index272, this.clickGuiTheme3.getInt7());
        uiRenderHelper.applyInt(
            intValue, index262, intValue2, index272, this.clickGuiTheme4.getInt7());
        uiRenderHelper.applyInt(
            intValue2, index262, index252, index272, this.clickGuiTheme3.getInt7());
      } else {
        uiRenderHelper.applyInt(
            index242, index262, intValue, index272, this.clickGuiTheme3.findInt(0.3F));
        uiRenderHelper.applyInt(
            intValue, index262, intValue2, index272, this.clickGuiTheme4.findInt(0.3F));
        uiRenderHelper.applyInt(
            intValue2, index262, index252, index272, this.clickGuiTheme3.findInt(0.3F));
      }

      if (!this.running || !active3) {
        this.clickGuiTheme2.getInt7();
        if (this.running) {
          index262 = this.clickGuiTheme2.fromFloat(0.15F);
        } else {
          index262 = this.clickGuiTheme2.getInt7();
        }

        uiRenderHelper.updateInt(intValue - this.index23, super.state, this.index23 << 1, index262);
        uiRenderHelper.updateInt(
            intValue2 - this.index23, super.state, this.index23 << 1, index262);
      } else if (this.loaded) {
        index262 = this.clickGuiTheme2.getInt7();
        uiRenderHelper.updateInt(
            intValue2 - this.index23, super.state, this.index23 << 1, index262);
        if (this.running) {
          index262 = this.clickGuiTheme2.fromFloat(0.15F);
        }

        uiRenderHelper.updateInt(intValue - this.index23, super.state, this.index23 << 1, index262);
      } else {
        index262 = this.clickGuiTheme2.getInt7();
        uiRenderHelper.updateInt(intValue - this.index23, super.state, this.index23 << 1, index262);
        if (this.running) {
          index262 = this.clickGuiTheme2.fromFloat(0.15F);
        }

        uiRenderHelper.updateInt(
            intValue2 - this.index23, super.state, this.index23 << 1, index262);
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
      float index262 = this.index26;
      float index272 = this.index27;
      float index242 = this.index24;
      float index252 = this.index25;
      double index222;
      if ((index222 =
              (double) this.index22 / (this.index19 - this.index20) * (this.index17 - this.index20))
          < 0.0) {
        index222 = 0.0;
      } else if (index222 > this.index22) {
        index222 = this.index22;
      }

      double index223;
      if ((index223 =
              (double) this.index22 / (this.index19 - this.index20) * (this.index18 - this.index20))
          < 0.0) {
        index223 = 0.0;
      } else if (index222 > this.index22) {
        index223 = this.index22;
      }

      float floatValue2 = (float) (index242 + index222);
      float floatValue3 = (float) (index242 + index223);
      boolean active3;
      if (active3 = this.isActive3()) {
        this.clickGuiTheme3.render();
        glStateGuard1_15.draw(index242, index262, floatValue2, index272);
        this.clickGuiTheme4.render();
        glStateGuard1_15.draw(floatValue2, index262, floatValue3, index272);
        this.clickGuiTheme3.render();
        glStateGuard1_15.draw(floatValue3, index262, index252, index272);
      } else {
        glStateGuard1_15.render(this.clickGuiTheme3);
        glStateGuard1_15.draw(index242, index262, floatValue2, index272);
        glStateGuard1_15.render(this.clickGuiTheme4);
        glStateGuard1_15.draw(floatValue2, index262, floatValue3, index272);
        glStateGuard1_15.render(this.clickGuiTheme3);
        glStateGuard1_15.draw(floatValue3, index262, index252, index272);
        glStateGuard1_15.render(this.clickGuiTheme2);
      }

      if (this.running && active3) {
        if (this.loaded) {
          this.clickGuiTheme2.render();
          glStateGuard1_15.render(
              12, floatValue3, (float) (super.state + this.index23), (float) this.index23);
          if (this.running) {
            glStateGuard1_15.draw(this.clickGuiTheme2);
          }

          glStateGuard1_15.render(
              12, floatValue2, (float) (super.state + this.index23), (float) this.index23);
        } else {
          this.clickGuiTheme2.render();
          glStateGuard1_15.render(
              12, floatValue2, (float) (super.state + this.index23), (float) this.index23);
          if (this.running) {
            glStateGuard1_15.draw(this.clickGuiTheme2);
          }

          glStateGuard1_15.render(
              12, floatValue3, (float) (super.state + this.index23), (float) this.index23);
        }
      } else {
        if (this.running) {
          glStateGuard1_15.draw(this.clickGuiTheme2);
        } else {
          this.clickGuiTheme2.render();
        }

        glStateGuard1_15.render(
            12, floatValue2, (float) (super.state + this.index23), (float) this.index23);
        glStateGuard1_15.render(
            12, floatValue3, (float) (super.state + this.index23), (float) this.index23);
      }

      if (super.accountStatusHeader != null) {
        super.accountStatusHeader.applyGlStateGuard1_15(glStateGuard1_15, this, floatValue);
      }
    }

    super.applyRenderHelper(renderHelper, floatValue);
  }

  @Override
  public final void applyFloat(
      float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {
    if (keyNameRegistry == KeyCode.keyNameRegistry33) {
      this.dispatch(floatValue, false);
    }
  }

  @Override
  public final void applyFloat(float progress2, float opacity2) {
    this.address = GuiComponent.getLong();
    this.progress = progress2;
    this.opacity = opacity2;
    opacity2 = super.index + this.index23;
    int intValue;
    int intValue2 =
        MathHelper.getInt(
            (intValue =
                    this.index20
                        + MathHelper.getInt(
                            (progress2 - opacity2) / this.index22 * (this.index19 - this.index20)))
                - this.index17);
    int intValue3 = MathHelper.getInt(intValue - this.index18);
    byte byteValue = 0;
    if (intValue2 == intValue3) {
      if (intValue < this.index17) {
        byteValue = 1;
      }
    } else if (intValue2 < intValue3) {
      byteValue = 1;
    }

    this.loaded = (byteValue != 0);
    this.running = true;
  }

  @Override
  public final void applyFloat(
      float progress2, float opacity2, float floatValue, float floatValue2) {
    this.progress = progress2;
    this.opacity = opacity2;
    opacity2 = super.index + this.index23;
    int intValue;
    int intValue2 =
        MathHelper.getInt(
            (intValue =
                    this.index20
                        + MathHelper.getInt(
                            (progress2 - opacity2) / this.index22 * (this.index19 - this.index20)))
                - this.index17);
    int intValue3 = MathHelper.getInt(intValue - this.index18);
    byte byteValue = 0;
    if (intValue2 == intValue3) {
      if (intValue < this.index17) {
        byteValue = 1;
      }
    } else if (intValue2 < intValue3) {
      byteValue = 1;
    }

    this.loaded = (byteValue != 0);
  }

  @Override
  public final void execute() {
    this.running = false;
  }

  @Override
  public final void processFloat(
      float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {
    this.index29 = 0;
  }

  private void dispatch(float floatValue, boolean flag) {
    float index242 = this.index24;
    int index172;
    int intValue =
        MathHelper.getInt(
            (index172 =
                    this.index20
                        + MathHelper.getInt(
                            (floatValue - index242) / this.index22 * (this.index19 - this.index20)))
                - this.index17);
    int intValue2 = MathHelper.getInt(index172 - this.index18);
    int intValue3 = 0;
    boolean ready = super.guiActionListener.isReady();
    if (intValue == intValue2) {
      if (index172 < this.index17) {
        intValue3 = 1;
      }
    } else if (intValue < intValue2) {
      intValue3 = 1;
    }

    if (flag) {
      if (this.index29 == 0) {
        if (intValue3 != 0) {
          this.index29 = 1;
        } else {
          this.index29 = 2;
        }
      } else {
        intValue3 = this.index29 == 1 ? 1 : 0;
      }
    }

    if (ready) {
      this.index17 = index172;
      this.index18 = index172;
    } else if (intValue3 != 0) {
      this.index17 = index172;
      if (this.index18 - this.index17 > this.index28) {
        this.index18 = this.index17 + this.index28;
      }
    } else {
      this.index18 = index172;
      if (this.index18 - this.index17 > this.index28) {
        this.index17 = this.index18 - this.index28;
      }
    }

    if (this.index17 < this.index20) {
      this.index17 = this.index20;
    } else if (this.index17 > this.index19) {
      this.index17 = this.index19;
    }

    if (this.index18 < this.index20) {
      this.index18 = this.index20;
    } else if (this.index18 > this.index19) {
      this.index18 = this.index19;
    }

    if (flag) {
      if (this.index29 == 1) {
        if (this.index17 > this.index18) {
          this.index17 = this.index18;
        }
      } else if (this.index29 == 2 && this.index18 < this.index17) {
        this.index18 = this.index17;
      }
    }

    this.setBoolean(true);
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
    this.index22 = (int) (difference - sum);
    int intValue2 = (int) (intValue / 3.0F);
    this.index23 = intValue / 2;
    this.index24 = super.mode + quotient;
    this.index25 = super.flags - quotient;
    this.index26 = super.state + (intValue - intValue2) / 2;
    this.index27 = this.index26 + intValue2;
  }

  public final void setIndex19(int index192) {
    this.index19 = index192;
  }

  public final void setIndex20(int index202) {
    this.index20 = index202;
  }

  public final int getIndex17() {
    return this.index17;
  }

  public final void applyInt(int index172) {
    if (this.index17 != index172) {
      this.index17 = index172;
      if (this.index17 > this.index18) {
        this.index18 = this.index17;
      }

      this.setBoolean(false);
    }
  }

  public final int getIndex18() {
    return this.index18;
  }

  public final void onInt(int index182) {
    if (this.index18 != index182) {
      this.index18 = index182;
      if (this.index18 < this.index17) {
        this.index17 = this.index18;
      }

      this.setBoolean(false);
    }
  }

  public final void setClickGuiTheme2(ClickGuiTheme clickGuiTheme22) {
    this.clickGuiTheme2 = clickGuiTheme22;
  }

  public final void setClickGuiTheme4(ClickGuiTheme clickGuiTheme42) {
    this.clickGuiTheme4 = clickGuiTheme42;
  }

  public final void setRangeIntSettingActionAdapt(
      RangeIntSettingActionAdapter rangeIntSettingActionAdapt2) {
    this.rangeIntSettingActionAdapt = rangeIntSettingActionAdapt2;
  }

  private void setBoolean(boolean booleanValue) {
    if (this.rangeIntSettingActionAdapt != null) {
      this.rangeIntSettingActionAdapt.applySettingSubtitleLab(this, booleanValue);
    }
  }
}
