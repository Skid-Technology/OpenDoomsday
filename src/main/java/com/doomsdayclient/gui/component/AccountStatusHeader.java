package com.doomsdayclient.gui.component;

import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.gui.theme.OverlayRenderMetrics;
import com.doomsdayclient.render.GlStateGuard1_15;
import com.doomsdayclient.util.math.MathHelper;

public class AccountStatusHeader {
  public byte kind;
  public final float x;
  public final float y;
  public final float z;
  public final float width;
  public ClickGuiTheme clickGuiTheme;
  public boolean enabled;
  public ClickGuiTheme clickGuiTheme2;

  public AccountStatusHeader(byte ignored) {
    this(1.0F, 1.0F, 1.0F, 1.0F, ClickGuiTheme.CLICK_GUI_THEME, 0);
  }

  public AccountStatusHeader(ClickGuiTheme theme) {
    this(1.0F, 1.0F, 1.0F, 1.0F, theme, 0);
  }

  public AccountStatusHeader(float borderWidth, ClickGuiTheme theme) {
    this(borderWidth, borderWidth, borderWidth, borderWidth, theme, 15);
  }

  public AccountStatusHeader() {
    this(0.0F, 0.0F, 0.0F, 1.0F, ClickGuiTheme.CLICK_GUI_THEME, 0);
  }

  public AccountStatusHeader(float top, float right, float bottom, ClickGuiTheme theme) {
    this(0.0F, top, right, bottom, theme, 0);
  }

  private AccountStatusHeader(
      float left, float top, float right, float bottom, ClickGuiTheme theme, int roundedCorners) {
    this.x = left;
    this.y = top;
    this.z = right;
    this.width = bottom;
    this.clickGuiTheme = theme;
    this.kind = (byte) roundedCorners;
  }

  public final void applyGlStateGuard1_15(
      GlStateGuard1_15 glStateGuard1_15, GuiComponent guiComponent, float length) {
    int intValue = MathHelper.getInt(this.x * length);
    int intValue2 = MathHelper.getInt(this.y * length);
    int intValue3 = MathHelper.getInt(this.z * length);
    int intValue4 = MathHelper.getInt(this.width * length);
    if (this.clickGuiTheme != null) {
      this.clickGuiTheme.render();
    }

    if (this.enabled) {
      float index = guiComponent.index;
      float size = guiComponent.size;
      float count = guiComponent.count;
      length = guiComponent.length;
      if (intValue > 0) {
        glStateGuard1_15.render(index, count, index, length, intValue);
      }

      if (intValue2 > 0) {
        glStateGuard1_15.render(index, count, size, count, intValue2);
      }

      if (intValue3 > 0) {
        glStateGuard1_15.render(size, count, size, length, intValue3);
      }

      if (intValue4 > 0) {
        glStateGuard1_15.render(index, length, size, length, intValue4);
      }
    } else {
      if (intValue > 0) {
        glStateGuard1_15.draw(
            guiComponent.index,
            guiComponent.count + intValue2,
            guiComponent.index + intValue,
            guiComponent.length - intValue4);
      }

      if (intValue2 > 0) {
        glStateGuard1_15.draw(
            guiComponent.index + intValue,
            guiComponent.count,
            guiComponent.size - intValue3,
            guiComponent.count + intValue2);
      }

      if (intValue3 > 0) {
        glStateGuard1_15.draw(
            guiComponent.size - intValue3,
            guiComponent.count + intValue2,
            guiComponent.size,
            guiComponent.length - intValue4);
      }

      if (intValue4 > 0) {
        glStateGuard1_15.draw(
            guiComponent.index + intValue,
            guiComponent.length - intValue4,
            guiComponent.size - intValue3,
            guiComponent.length);
      }

      if (intValue > 0) {
        if (intValue2 > 0) {
          if (this.matchesInt(1)) {
            float sum = guiComponent.index + intValue;
            float sum2 = guiComponent.count + intValue2;
            float floatValue = intValue;
            float floatValue2 = intValue2;
            float floatValue3 = 360.0F;
            float floatValue4 = 270.0F;
            glStateGuard1_15.render(sum, sum2, floatValue, floatValue2, floatValue4, floatValue3);
          } else {
            glStateGuard1_15.draw(
                guiComponent.index,
                guiComponent.count,
                guiComponent.index + intValue,
                guiComponent.count + intValue2);
          }
        }

        if (intValue4 > 0) {
          if (this.matchesInt(4)) {
            float sum3 = guiComponent.index + intValue;
            float difference = guiComponent.length - intValue4;
            float floatValue5 = intValue;
            float floatValue6 = intValue4;
            float floatValue7 = 270.0F;
            float floatValue8 = 180.0F;
            glStateGuard1_15.render(
                sum3, difference, floatValue5, floatValue6, floatValue8, floatValue7);
          } else {
            glStateGuard1_15.draw(
                guiComponent.index,
                guiComponent.length - intValue4,
                guiComponent.index + intValue,
                guiComponent.length);
          }
        }
      }

      if (intValue3 > 0) {
        if (intValue2 > 0) {
          if (this.matchesInt(2)) {
            float difference2 = guiComponent.size - intValue3;
            float sum4 = guiComponent.count + intValue2;
            float floatValue9 = intValue3;
            float floatValue10 = intValue2;
            float floatValue11 = 90.0F;
            float floatValue12 = 0.0F;
            glStateGuard1_15.render(
                difference2, sum4, floatValue9, floatValue10, floatValue12, floatValue11);
          } else {
            glStateGuard1_15.draw(
                guiComponent.size - intValue3,
                guiComponent.count,
                guiComponent.size,
                guiComponent.count + intValue2);
          }
        }

        if (intValue4 > 0) {
          if (this.matchesInt(8)) {
            float difference3 = guiComponent.size - intValue3;
            float difference4 = guiComponent.length - intValue4;
            float floatValue13 = intValue3;
            float floatValue14 = intValue4;
            float floatValue15 = 180.0F;
            float floatValue16 = 90.0F;
            glStateGuard1_15.render(
                difference3, difference4, floatValue13, floatValue14, floatValue16, floatValue15);
            return;
          }

          glStateGuard1_15.draw(
              guiComponent.size - intValue3,
              guiComponent.length - intValue4,
              guiComponent.size,
              guiComponent.length);
        }
      }
    }
  }

  public final void applyUiRenderHelper(
      UiRenderHelper uiRenderHelper, GuiComponent guiComponent, int intValue) {
    int intValue2 = MathHelper.getInt(this.x * uiRenderHelper.x);
    int intValue3 = MathHelper.getInt(this.y * uiRenderHelper.x);
    int intValue4 = MathHelper.getInt(this.z * uiRenderHelper.x);
    int intValue5 = MathHelper.getInt(this.width * uiRenderHelper.x);
    int index = guiComponent.index;
    int count = guiComponent.count;
    int size = guiComponent.size;
    int length = guiComponent.length;
    int intValue6 = intValue2 << 1;
    int intValue7 = intValue3 << 1;
    int intValue8 = intValue4 << 1;
    int intValue9 = intValue5 << 1;
    if (!this.enabled) {
      if (intValue2 > 0) {
        uiRenderHelper.applyInt(
            index, count + intValue3, index + intValue2, length - intValue5, intValue);
      }

      if (intValue3 > 0) {
        uiRenderHelper.applyInt(
            index + intValue2, count, size - intValue4, count + intValue3, intValue);
      }

      if (intValue4 > 0) {
        uiRenderHelper.applyInt(
            size - intValue4, count + intValue3, size, length - intValue5, intValue);
      }

      if (intValue5 > 0) {
        uiRenderHelper.applyInt(
            index + intValue2, length - intValue5, size - intValue4, length, intValue);
      }

      if (intValue2 > 0) {
        if (intValue3 > 0) {
          if (this.matchesInt(1)) {
            uiRenderHelper.writeInt(index, count, intValue6, intValue7, 270, 360, intValue);
          } else {
            uiRenderHelper.applyInt(index, count, index + intValue2, count + intValue3, intValue);
          }
        }

        if (intValue5 > 0) {
          if (this.matchesInt(4)) {
            uiRenderHelper.writeInt(
                index, length - intValue5, intValue6, intValue9, 180, 270, intValue);
          } else {
            uiRenderHelper.applyInt(index, length - intValue5, index + intValue2, length, intValue);
          }
        }
      }

      if (intValue4 > 0) {
        if (intValue3 > 0) {
          if (this.matchesInt(2)) {
            uiRenderHelper.writeInt(size - intValue4, count, intValue8, intValue7, 0, 90, intValue);
          } else {
            uiRenderHelper.applyInt(size - intValue4, count, size, count + intValue3, intValue);
          }
        }

        if (intValue5 > 0) {
          if (this.matchesInt(8)) {
            uiRenderHelper.writeInt(
                size - intValue4, length - intValue5, intValue8, intValue9, 90, 180, intValue);
            return;
          }

          uiRenderHelper.applyInt(size - intValue4, length - intValue5, size, length, intValue);
        }
      }
    }
  }

  public final void applyUiRenderHelper(
      UiRenderHelper uiRenderHelper, GuiComponent guiComponent, PanelHeaderBar panelHeaderBar) {
    if (!panelHeaderBar.enabled) {
      if (this.clickGuiTheme != null) {
        panelHeaderBar.appendInt(this.clickGuiTheme.getInt(uiRenderHelper.uiRenderHelperEntry));
      } else {
        panelHeaderBar.appendInt(0);
      }
    }

    int difference = guiComponent.version - guiComponent.port;
    int difference2 = guiComponent.size - guiComponent.index;
    int intValue;
    int intValue2;
    if ((float) difference / difference2 != 1.0F) {
      difference = guiComponent.index11 - guiComponent.port;
      difference2 = guiComponent.index12 - guiComponent.timeout;
      intValue = guiComponent.version - guiComponent.index13;
      intValue2 = guiComponent.index2 - guiComponent.index14;
    } else {
      difference = MathHelper.getInt(this.x * uiRenderHelper.x);
      difference2 = MathHelper.getInt(this.y * uiRenderHelper.x);
      intValue = MathHelper.getInt(this.z * uiRenderHelper.x);
      intValue2 = MathHelper.getInt(this.width * uiRenderHelper.x);
    }

    int port = guiComponent.port;
    int timeout = guiComponent.timeout;
    int version = guiComponent.version;
    int index2 = guiComponent.index2;
    int intValue3 = difference << 1;
    int intValue4 = difference2 << 1;
    int intValue5 = intValue << 1;
    int intValue6 = intValue2 << 1;
    if (this.enabled) {
      if (difference > 0) {
        ;
      }

      if (difference2 > 0) {
        ;
      }

      if (intValue > 0) {
        ;
      }

      if (intValue2 > 0) {
        ;
      }
    } else {
      int intValue7 = 0;
      int intValue8 = 0;
      int intValue9 = 0;
      int intValue10 = 0;
      if (panelHeaderBar.button >= 0) {
        intValue7 = difference2 - panelHeaderBar.button;
      }

      if (panelHeaderBar.mode >= 0) {
        intValue8 = intValue2 - panelHeaderBar.mode;
      }

      if (panelHeaderBar.slot >= 0) {
        intValue9 = difference2 - panelHeaderBar.slot;
      }

      if (panelHeaderBar.state >= 0) {
        intValue10 = intValue2 - panelHeaderBar.state;
      }

      if (difference > 0) {
        uiRenderHelper.applyInt(
            port,
            timeout + difference2 - intValue7,
            port + difference,
            index2 - intValue2 + intValue8,
            panelHeaderBar.ticks);
      }

      if (difference2 > 0) {
        uiRenderHelper.applyInt(
            port + difference,
            timeout,
            version - intValue,
            timeout + difference2,
            panelHeaderBar.color);
      }

      if (intValue > 0) {
        uiRenderHelper.applyInt(
            version - intValue,
            timeout + difference2 - intValue9,
            version,
            index2 - intValue2 + intValue10,
            panelHeaderBar.width);
      }

      if (intValue2 > 0) {
        if (difference == 0 && intValue == 0) {
          uiRenderHelper.writeInt(
              port, index2 - intValue2, intValue6, intValue6, 180, 270, panelHeaderBar.height);
          uiRenderHelper.writeInt(
              version - intValue2,
              index2 - intValue2,
              intValue6,
              intValue6,
              90,
              180,
              panelHeaderBar.height);
          uiRenderHelper.applyInt(
              port + intValue2,
              index2 - intValue2,
              version - intValue2,
              index2,
              panelHeaderBar.height);
        } else {
          uiRenderHelper.applyInt(
              port + difference,
              index2 - intValue2,
              version - intValue,
              index2,
              panelHeaderBar.height);
        }
      }

      if (difference > 0) {
        if (difference2 > 0) {
          if (this.matchesInt(1)) {
            if (panelHeaderBar.button >= 0) {
              intValue7 = panelHeaderBar.button << 1;
              uiRenderHelper.writeInt(
                  port, timeout, intValue7, intValue7, 270, 360, panelHeaderBar.x);
              uiRenderHelper.applyInt(
                  port + panelHeaderBar.button,
                  timeout,
                  port + difference,
                  timeout + panelHeaderBar.button,
                  panelHeaderBar.x);
            } else {
              uiRenderHelper.writeInt(
                  port, timeout, intValue3, intValue4, 270, 360, panelHeaderBar.x);
            }
          } else {
            uiRenderHelper.applyInt(
                port, timeout, port + difference, timeout + difference2, panelHeaderBar.x);
          }
        }

        if (intValue2 > 0) {
          if (this.matchesInt(4)) {
            if (panelHeaderBar.mode >= 0) {
              intValue7 = panelHeaderBar.mode << 1;
              uiRenderHelper.writeInt(
                  port,
                  index2 - panelHeaderBar.mode,
                  intValue7,
                  intValue7,
                  180,
                  270,
                  panelHeaderBar.z);
              uiRenderHelper.applyInt(
                  port + panelHeaderBar.mode,
                  index2 - panelHeaderBar.mode,
                  port + difference,
                  index2,
                  panelHeaderBar.z);
            } else {
              uiRenderHelper.writeInt(
                  port, index2 - intValue2, intValue3, intValue6, 180, 270, panelHeaderBar.z);
            }
          } else {
            uiRenderHelper.applyInt(
                port, index2 - intValue2, port + difference, index2, panelHeaderBar.z);
          }
        }
      }

      if (intValue > 0) {
        if (difference2 > 0) {
          if (this.matchesInt(2)) {
            if (panelHeaderBar.slot >= 0) {
              intValue7 = panelHeaderBar.slot << 1;
              uiRenderHelper.writeInt(
                  version - panelHeaderBar.slot,
                  timeout,
                  intValue7,
                  intValue7,
                  0,
                  90,
                  panelHeaderBar.y);
              uiRenderHelper.applyInt(
                  version - intValue,
                  timeout,
                  version - panelHeaderBar.slot,
                  timeout + panelHeaderBar.slot,
                  panelHeaderBar.y);
            } else {
              uiRenderHelper.writeInt(
                  version - intValue, timeout, intValue5, intValue4, 0, 90, panelHeaderBar.y);
            }
          } else {
            uiRenderHelper.applyInt(
                version - intValue, timeout, version, timeout + difference2, panelHeaderBar.y);
          }
        }

        if (intValue2 > 0) {
          if (this.matchesInt(8)) {
            if (panelHeaderBar.state >= 0) {
              intValue7 = panelHeaderBar.state << 1;
              uiRenderHelper.writeInt(
                  version - panelHeaderBar.state,
                  index2 - panelHeaderBar.state,
                  intValue7,
                  intValue7,
                  90,
                  180,
                  panelHeaderBar.y);
              uiRenderHelper.applyInt(
                  version - intValue,
                  index2 - panelHeaderBar.state,
                  version - panelHeaderBar.state,
                  index2,
                  panelHeaderBar.y);
            } else {
              uiRenderHelper.writeInt(
                  version - intValue,
                  index2 - intValue2,
                  intValue5,
                  intValue6,
                  90,
                  180,
                  panelHeaderBar.keyCode);
            }
          } else {
            uiRenderHelper.applyInt(
                version - intValue, index2 - intValue2, version, index2, panelHeaderBar.keyCode);
          }
        }
      }

      panelHeaderBar.index = -1;
      panelHeaderBar.count = -1;
      panelHeaderBar.size = -1;
      panelHeaderBar.length = -1;
      panelHeaderBar.capacity = 0;
      panelHeaderBar.offset = 0;
      panelHeaderBar.ticks = 0;
      panelHeaderBar.color = 0;
      panelHeaderBar.width = 0;
      panelHeaderBar.height = 0;
      panelHeaderBar.x = 0;
      panelHeaderBar.y = 0;
      panelHeaderBar.z = 0;
      panelHeaderBar.keyCode = 0;
      panelHeaderBar.delay = 0;
      panelHeaderBar.button = -1;
      panelHeaderBar.slot = -1;
      panelHeaderBar.mode = -1;
      panelHeaderBar.state = -1;
      panelHeaderBar.enabled = false;
    }
  }

  public final void applyUiRenderHelper(
      UiRenderHelper uiRenderHelper, GuiComponent guiComponent, boolean flag) {
    int intValue = -1;
    if (this.clickGuiTheme != null) {
      if (flag && this.clickGuiTheme2 != null) {
        intValue = this.clickGuiTheme2.getInt(uiRenderHelper.uiRenderHelperEntry);
      } else {
        intValue = this.clickGuiTheme.getInt(uiRenderHelper.uiRenderHelperEntry);
      }
    }

    this.applyUiRenderHelper(uiRenderHelper, guiComponent, intValue);
  }

  public final void applyUiRenderHelper(UiRenderHelper uiRenderHelper, GuiComponent guiComponent) {
    this.applyUiRenderHelper(uiRenderHelper, guiComponent, uiRenderHelper.panelHeaderBar);
  }

  public final boolean matchesFloat(
      float floatValue, float floatValue2, SettingsColumnContainer settingsColumnContainer) {
    return (MathHelper.getInt(this.y * settingsColumnContainer.guiActionListener.getFloat()) > 0
        && floatValue >= settingsColumnContainer.index
        && floatValue <= settingsColumnContainer.size
        && floatValue2 >= settingsColumnContainer.count
        && floatValue2
            <= settingsColumnContainer.count + settingsColumnContainer.accountStatusHeader.y);
  }

  public final boolean supportsFloat(
      float floatValue,
      float settingsColumnContainerIndex,
      SettingsColumnContainer settingsColumnContainer) {
    int intValue;
    return ((intValue =
                MathHelper.getInt(this.z * settingsColumnContainer.guiActionListener.getFloat()))
            > 0
        && floatValue >= settingsColumnContainer.size - intValue
        && floatValue <= settingsColumnContainer.size
        && settingsColumnContainerIndex >= settingsColumnContainer.count
        && settingsColumnContainerIndex <= settingsColumnContainer.length);
  }

  public final boolean containsFloat(
      float floatValue,
      float settingsColumnContainerIndex,
      SettingsColumnContainer settingsColumnContainer) {
    int intValue;
    return ((intValue =
                MathHelper.getInt(
                    this.width * settingsColumnContainer.guiActionListener.getFloat()))
            > 0
        && floatValue >= settingsColumnContainer.index
        && floatValue <= settingsColumnContainer.size
        && settingsColumnContainerIndex >= settingsColumnContainer.length - intValue
        && settingsColumnContainerIndex <= settingsColumnContainer.length);
  }

  public final boolean checkFloat(
      float floatValue,
      float settingsColumnContainerIndex,
      SettingsColumnContainer settingsColumnContainer) {
    int intValue;
    return ((intValue =
                MathHelper.getInt(this.x * settingsColumnContainer.guiActionListener.getFloat()))
            > 0
        && floatValue >= settingsColumnContainer.index
        && floatValue <= settingsColumnContainer.index + intValue
        && settingsColumnContainerIndex >= settingsColumnContainer.count
        && settingsColumnContainerIndex <= settingsColumnContainer.length);
  }

  public final void update() {
    this.kind = 8;
  }

  public final boolean matchesInt(int intValue) {
    return ((this.kind & intValue) == intValue);
  }

  public final int createInt(UiRenderHelper uiRenderHelper, GuiComponent guiComponent) {
    if (this.enabled) {
      return 0;
    } else {
      int difference = guiComponent.version - guiComponent.port;
      int intValue;
      int intValue2;
      int intValue3;
      if (((intValue = guiComponent.size - guiComponent.index) == 0
              ? 1.0F
              : (float) difference / intValue)
          != 1.0F) {
        difference = guiComponent.index11 - guiComponent.port;
        intValue = guiComponent.index12 - guiComponent.timeout;
        intValue2 = guiComponent.version - guiComponent.index13;
        intValue3 = guiComponent.index2 - guiComponent.index14;
      } else {
        difference = MathHelper.getInt(this.x * uiRenderHelper.x);
        intValue = MathHelper.getInt(this.y * uiRenderHelper.x);
        intValue2 = MathHelper.getInt(this.z * uiRenderHelper.x);
        intValue3 = MathHelper.getInt(this.width * uiRenderHelper.x);
      }

      int intValue4 = this.createInt(difference, intValue, 1);
      intValue = this.createInt(intValue2, intValue, 2);
      int intValue5 = this.createInt(intValue2, intValue3, 8);
      int intValue6 = this.createInt(difference, intValue3, 4);
      if (intValue3 > 0 && difference == 0 && intValue2 == 0) {
        intValue6 = intValue3;
        intValue5 = intValue3;
      }

      int intValue7;
      if ((intValue7 =
              MathHelper.createInt(
                  255,
                  MathHelper.createInt(
                          guiComponent.version - guiComponent.port,
                          guiComponent.index2 - guiComponent.timeout)
                      / 2))
          < 0) {
        intValue7 = 0;
      }

      return OverlayRenderMetrics.createInt(
          MathHelper.createInt(MathHelper.computeInt(intValue4, 0), intValue7),
          MathHelper.createInt(MathHelper.computeInt(intValue, 0), intValue7),
          MathHelper.createInt(MathHelper.computeInt(intValue5, 0), intValue7),
          MathHelper.createInt(MathHelper.computeInt(intValue6, 0), intValue7));
    }
  }

  private int createInt(int intValue, int intValue2, int intValue3) {
    return intValue > 0 && intValue2 > 0 && this.matchesInt(intValue3)
        ? MathHelper.createInt(intValue, intValue2)
        : 0;
  }

  public final void updateUiRenderHelper(
      UiRenderHelper uiRenderHelper, GuiComponent guiComponent, int intValue) {
    int index11 = guiComponent.index11;
    int index12 = guiComponent.index12;
    int index13 = guiComponent.index13;
    int index14 = guiComponent.index14;
    uiRenderHelper.applyInt(index11, index12, index13, index14, intValue);
  }
}
