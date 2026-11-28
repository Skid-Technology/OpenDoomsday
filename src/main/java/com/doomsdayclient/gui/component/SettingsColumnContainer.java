package com.doomsdayclient.gui.component;

import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.render.UiRenderHelperEntry;
import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.render.GlStateGuard1_15;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.util.math.MathHelper;

public class SettingsColumnContainer extends FlexPanelContainer {
  private byte kind = 15;
  public byte tag = 0;
  public byte opcode = 0;
  private float speed;
  private float range;
  private float distance;
  private float factor;
  private boolean ready;
  private boolean cancelled;
  private int index17;

  public SettingsColumnContainer() {}

  public SettingsColumnContainer(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.updateFloat(floatValue, floatValue2, floatValue3, floatValue4);
  }

  @Override
  public void applyFloat(float floatValue) {
    super.applyFloat(floatValue);
  }

  @Override
  public void applyUiRenderHelper(
      UiRenderHelper uiRenderHelper, UiRenderHelperEntry uiRenderHelperEntry) {
    try {
      uiRenderHelperEntry.update();
      this.setUiRenderHelperEntr(uiRenderHelperEntry);
      this.applyUiRenderHelperEntr(uiRenderHelperEntry);
      int index32 = super.guiContainer.index3;
      int index42 = super.guiContainer.index4;
      int index52 = super.guiContainer.index5;
      int index62 = super.guiContainer.index6;
      uiRenderHelper.applyInt(index32, index42, index52, index62);
      if (super.z >= 0.0F && super.width >= 0.0F) {
        if (super.clickGuiTheme != null) {
          this.applyUiRenderHelper(
              uiRenderHelper, uiRenderHelperEntry, super.clickGuiTheme.getInt(uiRenderHelperEntry));
        }

        if (super.accountStatusHeader != null) {
          byte opcode2 = this.tag;
          if (this.tag == 0) {
            opcode2 = this.opcode;
          }

          if (!this.supportsInt(opcode2)) {
            opcode2 = 0;
          }

          if (super.accountStatusHeader.clickGuiTheme2 != null) {
            index42 = super.accountStatusHeader.clickGuiTheme2.getInt7();
          } else {
            index42 = super.accountStatusHeader.clickGuiTheme.fromFloat(0.3F);
          }

          if (opcode2 == 0) {
            uiRenderHelper.panelHeaderBar.appendInt(
                super.accountStatusHeader.clickGuiTheme.getInt7());
          } else {
            uiRenderHelper.panelHeaderBar.capacity =
                super.accountStatusHeader.clickGuiTheme.getInt7();
            uiRenderHelper.panelHeaderBar.applyInt(opcode2, index42);
          }

          super.accountStatusHeader.applyUiRenderHelper(
              uiRenderHelper, this, uiRenderHelper.panelHeaderBar);
        }

        if (super.accountStatusHeader2 != null) {
          super.accountStatusHeader2.applyUiRenderHelper(uiRenderHelper, this);
        }
      }

      this.updateUiRenderHelper(uiRenderHelper, uiRenderHelperEntry);
    } finally {
      uiRenderHelperEntry.refresh();
    }
  }

  @Override
  public void setUiRenderHelper(UiRenderHelper uiRenderHelper) {
    super.guiActionListener.setUiRenderHelper(uiRenderHelper);
    if (super.clickGuiTheme != null && super.z >= 0.0F && super.width >= 0.0F) {
      if (super.clickGuiTheme != null) {
        uiRenderHelper.applyInt(
            super.mode, super.state, super.flags, super.limit, super.clickGuiTheme.getInt7());
      }

      if (super.accountStatusHeader != null) {
        byte opcode2 = this.tag;
        if (this.tag == 0) {
          opcode2 = this.opcode;
        }

        if (!this.supportsInt(opcode2)) {
          opcode2 = 0;
        }

        AccountStatusHeader accountStatusHeader3 = super.accountStatusHeader;
        int intValue = MathHelper.getInt(super.accountStatusHeader.x * uiRenderHelper.x);
        int intValue2 = MathHelper.getInt(accountStatusHeader3.y * uiRenderHelper.x);
        int intValue3 = MathHelper.getInt(accountStatusHeader3.z * uiRenderHelper.x);
        int intValue4 = MathHelper.getInt(accountStatusHeader3.width * uiRenderHelper.x);
        ClickGuiTheme clickGuiTheme2 = ClickGuiTheme.CLICK_GUI_THEME;
        if (accountStatusHeader3.clickGuiTheme != null) {
          clickGuiTheme2 = accountStatusHeader3.clickGuiTheme;
        }

        int intValue5 = (opcode2 & 4) == 4 ? 1 : 0;
        int intValue6 = (opcode2 & 1) == 1 ? 1 : 0;
        int intValue7 = (opcode2 & 8) == 8 ? 1 : 0;
        int intValue8 = (opcode2 & 2) == 2 ? 1 : 0;
        if (intValue > 0) {
          int intValue9 = clickGuiTheme2.getInt7();
          if (intValue7 != 0) {
            intValue9 = clickGuiTheme2.fromFloat(0.3F);
          }

          uiRenderHelper.applyInt(
              super.index,
              super.count + intValue2,
              super.index + intValue,
              super.length - intValue4,
              intValue9);
        }

        if (intValue2 > 0) {
          int intValue10 = clickGuiTheme2.getInt7();
          if (intValue6 != 0) {
            intValue10 = clickGuiTheme2.fromFloat(0.3F);
          }

          uiRenderHelper.applyInt(
              super.index + intValue,
              super.count,
              super.size - intValue3,
              super.count + intValue2,
              intValue10);
        }

        if (intValue3 > 0) {
          int intValue11 = clickGuiTheme2.getInt7();
          if (intValue8 != 0) {
            intValue11 = clickGuiTheme2.fromFloat(0.3F);
          }

          uiRenderHelper.applyInt(
              super.size - intValue3,
              super.count + intValue2,
              super.size,
              super.length - intValue4,
              intValue11);
        }

        if (intValue4 > 0) {
          int intValue12 = clickGuiTheme2.getInt7();
          if (intValue5 != 0) {
            intValue12 = clickGuiTheme2.fromFloat(0.3F);
          }

          uiRenderHelper.applyInt(
              super.index + intValue,
              super.length - intValue4,
              super.size - intValue3,
              super.length,
              intValue12);
        }

        if (intValue > 0) {
          if (intValue2 > 0) {
            int intValue13 = clickGuiTheme2.getInt7();
            if (intValue7 != 0 && intValue6 != 0) {
              intValue13 = clickGuiTheme2.fromFloat(0.3F);
            }

            if (accountStatusHeader3.matchesInt(1)) {
              uiRenderHelper.writeInt(
                  super.index, super.count, intValue << 1, intValue2 << 1, 270, 360, -1);
            } else {
              uiRenderHelper.applyInt(
                  super.index,
                  super.count,
                  super.index + intValue,
                  super.count + intValue2,
                  intValue13);
            }
          }

          if (intValue4 > 0) {
            int intValue14 = clickGuiTheme2.getInt7();
            if (intValue7 != 0 && intValue5 != 0) {
              intValue14 = clickGuiTheme2.fromFloat(0.3F);
            }

            if (accountStatusHeader3.matchesInt(4)) {
              uiRenderHelper.writeInt(
                  super.index,
                  super.length - intValue4,
                  intValue << 1,
                  intValue4 << 1,
                  180,
                  270,
                  intValue14);
            } else {
              uiRenderHelper.applyInt(
                  super.index,
                  super.length - intValue4,
                  super.index + intValue,
                  super.length,
                  intValue14);
            }
          }
        }

        if (intValue3 > 0) {
          if (intValue2 > 0) {
            int intValue15 = clickGuiTheme2.getInt7();
            if (intValue8 != 0 && intValue6 != 0) {
              intValue15 = clickGuiTheme2.fromFloat(0.3F);
            }

            if (accountStatusHeader3.matchesInt(2)) {
              uiRenderHelper.writeInt(
                  super.size - intValue3,
                  super.count,
                  intValue3 << 1,
                  intValue2 << 1,
                  0,
                  90,
                  intValue15);
            } else {
              uiRenderHelper.applyInt(
                  super.size - intValue3, super.count, intValue3, intValue2, intValue15);
            }
          }

          if (intValue4 > 0) {
            int intValue16 = clickGuiTheme2.getInt7();
            if (intValue8 != 0 && intValue5 != 0) {
              intValue16 = clickGuiTheme2.fromFloat(0.3F);
            }

            if (accountStatusHeader3.matchesInt(8)) {
              uiRenderHelper.writeInt(
                  super.size - intValue3,
                  super.length - intValue4,
                  intValue3 << 1,
                  intValue4 << 1,
                  90,
                  180,
                  intValue16);
            } else {
              uiRenderHelper.applyInt(
                  super.size - intValue3,
                  super.length - intValue4,
                  super.size,
                  super.length,
                  intValue16);
            }
          }
        }
      }
    }

    this.applyUiRenderHelper(uiRenderHelper);
  }

  @Override
  public void applyRenderHelper(RenderHelper renderHelper, float floatValue) {
    GlStateGuard1_15 glStateGuard1_15 = renderHelper.glStateGuard1_15;
    this.setRenderHelper(renderHelper);
    if (super.clickGuiTheme != null) {
      super.clickGuiTheme.render();
    }

    if (super.z >= 0.0F && super.width >= 0.0F) {
      if (super.clickGuiTheme != null) {
        glStateGuard1_15.draw(super.mode, super.state, super.flags, super.limit);
      }

      if (super.accountStatusHeader != null) {
        byte opcode2 = this.tag;
        if (this.tag == 0) {
          opcode2 = this.opcode;
        }

        this.supportsInt(opcode2);
      }
    }

    this.updateRenderHelper(renderHelper, floatValue);
  }

  @Override
  public void applyFloat(float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {
    if (!this.cancelled) {
      this.applyFloat9(floatValue, floatValue2);
    }

    if (super.guiActionListener != null) {
      floatValue /= super.guiActionListener.getFloat();
      floatValue2 /= super.guiActionListener.getFloat();
    }

    this.cancelled = true;
    this.opcode = this.tag;
    this.speed = super.z - floatValue;
    this.range = super.width - floatValue2;
    this.distance = floatValue + super.z;
    this.factor = floatValue2 + super.width;
    this.cancelled = true;
  }

  @Override
  public void dispatch(float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {
    this.cancelled = false;
  }

  @Override
  public void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    if (!this.cancelled) {
      this.applyFloat9(floatValue, floatValue2);
    }
  }

  private void applyFloat9(float floatValue, float floatValue2) {
    byte tag2 = this.createByte(floatValue, floatValue2);
    this.tag = tag2;
  }

  @Override
  public void writeFloat(float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {}

  @Override
  public void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      KeyNameRegistry keyNameRegistry) {
    if (keyNameRegistry == KeyCode.keyNameRegistry33) {
      if (super.guiActionListener != null) {
        floatValue /= super.guiActionListener.getFloat();
        floatValue2 /= super.guiActionListener.getFloat();
      }

      if (this.containsInt(2)) {
        this.setFloat4(this.speed + floatValue);
      }

      if (this.containsInt(4)) {
        this.setFloat2(this.range + floatValue2);
      }

      if (this.containsInt(8)) {
        if (this.ready) {
          this.setFloat4(this.distance - floatValue);
        } else {
          this.updateFloat(this.distance - floatValue);
        }
      }

      if (this.containsInt(1)) {
        if (this.ready) {
          this.setFloat2(this.factor - floatValue2);
          return;
        }

        this.applyFloat(this.factor - floatValue2);
      }
    }
  }

  @Override
  public void processFloat(float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {
    this.applyFloat9(floatValue, floatValue2);
    this.opcode = 0;
    this.cancelled = false;
  }

  @Override
  public void execute() {
    if (!this.cancelled) {
      this.tag = 0;
      this.opcode = 0;
    }
  }

  @Override
  public void applyFloat(float floatValue, float floatValue2) {}

  private byte createByte(float floatValue, float floatValue2) {
    if (super.accountStatusHeader == null) {
      return 0;
    } else {
      byte byteValue = 0;
      if (super.accountStatusHeader.matchesFloat(floatValue, floatValue2, this)) {
        byteValue = 1;
      }

      if (super.accountStatusHeader.supportsFloat(floatValue, floatValue2, this)) {
        byteValue = (byte) (byteValue | 2);
      }

      if ((byteValue & 1) != 1
          && super.accountStatusHeader.containsFloat(floatValue, floatValue2, this)) {
        byteValue = (byte) (byteValue | 4);
      }

      if ((byteValue & 2) != 2
          && super.accountStatusHeader.checkFloat(floatValue, floatValue2, this)) {
        byteValue = (byte) (byteValue | 8);
      }

      return byteValue;
    }
  }

  public final boolean supportsInt(int intValue) {
    return ((this.kind & intValue) == intValue);
  }

  private boolean containsInt(int intValue) {
    return (this.supportsInt(intValue) && (this.opcode & intValue) == intValue);
  }

  public final void refresh() {
    this.ready = true;
  }

  @Override
  public boolean isActive() {
    if (super.isActive() && super.guiContainer != null) {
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

    if (super.index16 != 0 && super.guiActionListener != null) {
      int intValue = super.guiActionListener.buildInt();
      int intValue2 = super.guiActionListener.getInt(super.index16);
      if (intValue - super.priority < intValue2) {
        return true;
      }
    }

    return false;
  }
}
