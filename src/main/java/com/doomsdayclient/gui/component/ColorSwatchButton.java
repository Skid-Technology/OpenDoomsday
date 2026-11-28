package com.doomsdayclient.gui.component;

import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.render.UiRenderHelperEntry;
import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.render.GlStateGuard1_15;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.util.math.MathHelper;

public final class ColorSwatchButton extends GuiContainer {
  private FlowContainerComponent flowContainerComponent;
  private float speed;
  private float range;
  private float distance;
  private float factor;
  private int index17;
  private final SliderValueFormatter sliderValueFormatter;
  private boolean ready;
  private NumericTextField numericTextField;
  public boolean cancelled;
  private float progress;
  private float opacity;
  private boolean dirty;
  private float lineWidth;
  private float minValue;
  private long address;
  private ComponentStyle componentStyle;

  public ColorSwatchButton(float floatValue, float floatValue2) {
    this.updateFloat(floatValue, floatValue2, 16.0F, 16.0F);
    this.setAccountStatusHeade(new AccountStatusHeader((byte) 0));
    this.sliderValueFormatter = null;
  }

  @Override
  public final void applyUiRenderHelper(
      UiRenderHelper uiRenderHelper, UiRenderHelperEntry uiRenderHelperEntry) {
    this.applyUiRenderHelperEntr(uiRenderHelperEntry);
    int index32 = super.guiContainer.index3;
    int index42 = super.guiContainer.index4;
    int index52 = super.guiContainer.index5;
    int index62 = super.guiContainer.index6;
    int index112 = super.index11;
    int index122 = super.index12;
    int index132 = super.index13;
    int index142 = super.index14;
    uiRenderHelper.applyInt(index32, index42, index52, index62);
    if (super.z >= 0.0F && super.width >= 0.0F) {
      if (this.cancelled) {
        throw null;
      }

      if (this.ready) {
        uiRenderHelper.applyInt(index112, index122, index132, index142, -12566464);
      }

      if (super.accountStatusHeader != null) {
        throw null;
      }
    }

    long longValue;
    if (super.protectedString != null
        && this.ready
        && (longValue = getLong()) - this.address > 250L
        && longValue - this.address < 7500L) {
      super.guiActionListener.applyProtectedString(
          super.protectedString, (int) this.lineWidth, (int) this.minValue);
    }

    super.guiActionListener.setUiRenderHelper(uiRenderHelper);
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
      if (this.cancelled) {
        uiRenderHelper.applyInt(super.mode, super.state, super.flags, super.limit, this.index17);
        if (super.accountStatusHeader != null && this.ready) {
          super.accountStatusHeader.applyUiRenderHelper(uiRenderHelper, this, false);
        }
      } else {
        if (this.ready) {
          uiRenderHelper.applyInt(super.mode, super.state, super.flags, super.limit, -12566464);
        }

        if (super.accountStatusHeader != null) {
          uiRenderHelper.applyInt(
              super.mode, super.state, super.flags, super.limit, 1, 0, this.index17);
          super.accountStatusHeader.applyUiRenderHelper(uiRenderHelper, this, this.index17);
        }
      }
    }

    super.guiActionListener.setUiRenderHelper(uiRenderHelper);
    super.setUiRenderHelper(uiRenderHelper);
  }

  @Override
  public final void applyRenderHelper(RenderHelper renderHelper, float floatValue) {
    GlStateGuard1_15 glStateGuard1_15 = renderHelper.glStateGuard1_15;
    renderHelper.writeFloat(
        super.guiContainer.capacity,
        super.guiContainer.offset,
        super.guiContainer.delay,
        super.guiContainer.ticks);
    if (super.z >= 0.0F && super.width >= 0.0F) {
      if (this.cancelled) {
        glStateGuard1_15.render(this.speed, this.range, this.distance, this.factor);
        glStateGuard1_15.draw(super.mode, super.state, super.flags, super.limit);
        if (super.accountStatusHeader != null && this.ready) {
          super.accountStatusHeader.applyGlStateGuard1_15(glStateGuard1_15, this, floatValue);
        }
      } else {
        if (this.ready) {
          glStateGuard1_15.render(0.25F, 0.25F, 0.25F, 1.0F);
          glStateGuard1_15.draw(super.mode, super.state, super.flags, super.limit);
        }

        if (super.accountStatusHeader != null) {
          glStateGuard1_15.render(this.speed, this.range, this.distance, this.factor);
          AccountStatusHeader accountStatusHeader3 = super.accountStatusHeader;
          int intValue = MathHelper.getInt(super.accountStatusHeader.x * floatValue);
          int intValue2 = MathHelper.getInt(accountStatusHeader3.y * floatValue);
          int intValue3 = MathHelper.getInt(accountStatusHeader3.z * floatValue);
          int intValue4 = MathHelper.getInt(accountStatusHeader3.width * floatValue);
          if (intValue > 0) {
            glStateGuard1_15.draw(
                super.index,
                super.count + intValue2,
                super.index + intValue,
                super.length - intValue4);
          }

          if (intValue2 > 0) {
            glStateGuard1_15.draw(
                super.index + intValue,
                super.count,
                super.size - intValue3,
                super.count + intValue2);
          }

          if (intValue3 > 0) {
            glStateGuard1_15.draw(
                super.size - intValue3,
                super.count + intValue2,
                super.size,
                super.length - intValue4);
          }

          if (intValue4 > 0) {
            glStateGuard1_15.draw(
                super.index + intValue,
                super.length - intValue4,
                super.size - intValue3,
                super.length);
          }

          if (intValue > 0) {
            if (intValue2 > 0) {
              if (accountStatusHeader3.matchesInt(1)) {
                float sum = super.index + intValue;
                float sum2 = super.count + intValue2;
                float floatValue2 = intValue;
                float floatValue3 = intValue2;
                float floatValue4 = 360.0F;
                float floatValue5 = 270.0F;
                glStateGuard1_15.render(
                    sum, sum2, floatValue2, floatValue3, floatValue5, floatValue4);
              } else {
                glStateGuard1_15.draw(
                    super.index, super.count, super.index + intValue, super.count + intValue2);
              }
            }

            if (intValue4 > 0) {
              if (accountStatusHeader3.matchesInt(4)) {
                float sum3 = super.index + intValue;
                float difference = super.length - intValue4;
                float floatValue6 = intValue;
                float floatValue7 = intValue4;
                float floatValue8 = 270.0F;
                float floatValue9 = 180.0F;
                glStateGuard1_15.render(
                    sum3, difference, floatValue6, floatValue7, floatValue9, floatValue8);
              } else {
                glStateGuard1_15.draw(
                    super.index, super.length - intValue4, super.index + intValue, super.length);
              }
            }
          }

          if (intValue3 > 0) {
            if (intValue2 > 0) {
              if (accountStatusHeader3.matchesInt(2)) {
                float difference2 = super.size - intValue3;
                float sum4 = super.count + intValue2;
                float floatValue10 = intValue3;
                float floatValue11 = intValue2;
                float floatValue12 = 90.0F;
                float floatValue13 = 0.0F;
                glStateGuard1_15.render(
                    difference2, sum4, floatValue10, floatValue11, floatValue13, floatValue12);
              } else {
                glStateGuard1_15.draw(
                    super.size - intValue3, super.count, super.size, super.count + intValue2);
              }
            }

            if (intValue4 > 0) {
              if (accountStatusHeader3.matchesInt(8)) {
                float difference3 = super.size - intValue3;
                float difference4 = super.length - intValue4;
                float floatValue14 = intValue3;
                float floatValue15 = intValue4;
                float floatValue16 = 180.0F;
                float floatValue17 = 90.0F;
                glStateGuard1_15.render(
                    difference3,
                    difference4,
                    floatValue14,
                    floatValue15,
                    floatValue17,
                    floatValue16);
              } else {
                glStateGuard1_15.draw(
                    super.size - intValue3, super.length - intValue4, super.size, super.length);
              }
            }
          }
        }
      }
    }

    super.guiActionListener.setRenderHelper(renderHelper);
    super.applyRenderHelper(renderHelper, floatValue);
  }

  @Override
  public final void writeFloat(
      float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {
    if (this.isValid()) {
      this.progress = super.y;
      if (super.guiContainer instanceof NumberSliderComponent) {
        ((NumberSliderComponent) super.guiContainer).writeGuiContainer(this);
      }
    }
  }

  @Override
  public final void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      KeyNameRegistry keyNameRegistry) {}

  @Override
  public final void processFloat(
      float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {
    if (this.isValid()) {
      this.dirty = (this.opacity > super.width / 4.0F);
      this.opacity = 0.0F;
      super.processFloat(floatValue, floatValue2, keyNameRegistry);
      if (super.guiContainer instanceof NumberSliderComponent) {
        ((NumberSliderComponent) super.guiContainer).setGuiContainer(this);
      }
    }
  }

  @Override
  public final void applyFloat(
      float lineWidth2, float minValue2, float floatValue, float floatValue2) {
    this.lineWidth = lineWidth2;
    this.minValue = minValue2;
  }

  @Override
  public final void applyFloat(float lineWidth2, float minValue2) {
    this.address = super.guiActionListener.buildInt();
    this.lineWidth = lineWidth2;
    this.minValue = minValue2;
    this.ready = true;
    super.applyFloat(lineWidth2, minValue2);
  }

  @Override
  public final void execute() {
    this.ready = false;
    super.execute();
  }

  @Override
  public final void setGuiComponent(GuiComponent guiComponent) {}

  @Override
  public final void updateFloat(
      float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {
    int intValue = this.flowContainerComponent != null ? 1 : 0;
    if (this.flowContainerComponent != null && intValue != 0) {
      GuiActionListener guiActionListener2;
      if ((guiActionListener2 = this.readGuiActionListener()).getGuiComponent5() == this
          && guiActionListener2.getFlowContainerComponent2() == this.flowContainerComponent) {
        guiActionListener2.reset3();
      } else {
        guiActionListener2.setFlowContainerCompo(this.flowContainerComponent);
        AccountStatusHeader accountStatusHeader3;
        float floatValue3 =
            computeFloat(
                (accountStatusHeader3 = this.flowContainerComponent.getAccountStatusHeader()).y,
                accountStatusHeader3.width);
        float floatValue4 = computeFloat(accountStatusHeader3.x, accountStatusHeader3.z);
        if (super.keyCode + this.flowContainerComponent.getInt2()
            > super.guiActionListener.readInt()) {
          AccountStatusHeader accountStatusHeader4;
          (accountStatusHeader4 =
                      new AccountStatusHeader(
                          floatValue3, floatValue4, 0.0F, accountStatusHeader3.clickGuiTheme))
                  .kind =
              2;
          this.flowContainerComponent.setAccountStatusHeade(accountStatusHeader4);
          floatValue2 = super.index + this.getInt3();
          float sum = super.count - this.flowContainerComponent.getInt2() + this.getInt2();
          floatValue2 /= guiActionListener2.getFloat();
          float quotient = sum / guiActionListener2.getFloat();
          this.flowContainerComponent.dispatch(floatValue2, quotient);
        } else {
          AccountStatusHeader accountStatusHeader5;
          (accountStatusHeader5 =
                      new AccountStatusHeader(
                          0.0F, floatValue4, floatValue3, accountStatusHeader3.clickGuiTheme))
                  .kind =
              8;
          this.flowContainerComponent.setAccountStatusHeade(accountStatusHeader5);
          floatValue2 = super.index + this.getInt3();
          float count2 = super.count;
          floatValue2 /= guiActionListener2.getFloat();
          float quotient2 = count2 / guiActionListener2.getFloat();
          this.flowContainerComponent.dispatch(floatValue2, quotient2);
        }

        this.flowContainerComponent.applyBoolean(true);
      }
    }
  }

  @Override
  public final void a_() {}

  @Override
  public final boolean matchesFloat(float floatValue, float floatValue2) {
    return super.matchesFloat(floatValue, floatValue2);
  }

  @Override
  public final void setClickGuiTheme(ClickGuiTheme clickGuiTheme2) {
    super.setClickGuiTheme(clickGuiTheme2);
  }

  public final void setFlowContainerCompo(FlowContainerComponent flowContainerComponent2) {
    if (this.flowContainerComponent != null) {
      this.flowContainerComponent.setGuiContainer2(null);
    }

    this.flowContainerComponent = flowContainerComponent2;
    if (this.flowContainerComponent != null) {
      this.flowContainerComponent.setGuiContainer2(this);
    }
  }

  @Override
  public final boolean isActive() {
    if (super.isActive()) {
      float mode2 = super.mode;
      float state2 = super.state;
      float flags2 = super.flags;
      float limit2 = super.limit;
      float capacity2 = super.guiContainer.capacity;
      float offset2 = super.guiContainer.offset;
      float delay2 = super.guiContainer.delay;
      float ticks2 = super.guiContainer.ticks;
      if (matchesFloat(mode2, state2, flags2, limit2, capacity2, offset2, delay2, ticks2)) {
        return true;
      }
    }

    return false;
  }

  @Override
  public final boolean isValid() {
    if (super.guiContainer == null) {
      return false;
    } else {
      return ((super.guiContainer instanceof NumberSliderComponent)
          && (((NumberSliderComponent) super.guiContainer).isValid()));
    }
  }

  public final void applyInt(int intValue, int intValue2, int intValue3, int intValue4) {
    this.speed = intValue / 255.0F;
    this.range = intValue2 / 255.0F;
    this.distance = intValue3 / 255.0F;
    this.factor = intValue4 / 255.0F;
    this.index17 = intValue4 << 24 | intValue3 << 16 | intValue2 << 8 | intValue;
  }

  @Override
  public final ComponentStyle getComponentStyle() {
    return this.componentStyle;
  }

  @Override
  public final void tick() {
    this.componentStyle = null;
  }

  @Override
  public final float getFloat() {
    return super.getX();
  }

  @Override
  public final float readFloat() {
    return super.getY();
  }

  @Override
  public final float buildFloat() {
    return super.getZ2();
  }

  @Override
  public final float createFloat() {
    return super.getWidth();
  }
}
