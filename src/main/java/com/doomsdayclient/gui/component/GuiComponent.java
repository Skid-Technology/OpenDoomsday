package com.doomsdayclient.gui.component;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.render.UiRenderHelperEntry;
import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.math.MathHelper;

public abstract class GuiComponent {
  public float x;
  public float y;
  public float z;
  public float width;
  public float height;
  public float yaw;
  public float pitch;
  public float scale;
  public int index;
  public int count;
  public int size;
  public int length;
  public int capacity;
  public int offset;
  public int delay;
  public int ticks;
  public int color;
  public int keyCode;
  public int button;
  public int slot;
  public int mode;
  public int state;
  public int flags;
  public int limit;
  public float alpha = Float.POSITIVE_INFINITY;
  public float red = Float.POSITIVE_INFINITY;
  public float green = Float.NEGATIVE_INFINITY;
  public float blue = Float.NEGATIVE_INFINITY;
  public GuiComponentEntry guiComponentEntry;
  public DialogModalOverlay dialogModalOverlay;
  public ProtectedString protectedString;
  public GuiContainer guiContainer;
  public GuiActionListener guiActionListener;
  public boolean enabled;
  public boolean active = true;
  public boolean visible = true;
  private byte kind = 3;
  public static final byte KIND = 1;
  public static final byte TAG = 2;
  public static final byte OPCODE = 4;
  public static final byte FLAGS = 8;
  public static final byte STATE = 15;
  public static final byte MODE = 5;
  public static final byte PRIORITY = 10;
  public Object object;
  public AccountStatusHeader accountStatusHeader;
  public AccountStatusHeader accountStatusHeader2;
  public ClickGuiTheme clickGuiTheme;
  public ExpandableModulePanel expandableModulePanel;
  public int step;
  public int depth;
  public int level;
  public int priority;
  public int port;
  public int timeout;
  public int version;
  public int index2;
  public int index3;
  public int index4;
  public int index5;
  public int index6;
  public int index7;
  public int index8;
  public int index9;
  public int index10;
  public int index11;
  public int index12;
  public int index13;
  public int index14;
  public int index15;
  public int index16;

  public int readInt() {
    return this.guiActionListener.buildInt() - this.level;
  }

  public int buildInt() {
    return this.guiActionListener.buildInt() - this.priority;
  }

  public ComponentStyle getComponentStyle() {
    return null;
  }

  public void tick() {}

  public void setIndex15(int index152) {
    this.index15 = index152;
  }

  public void setIndex16(int index162) {
    this.index16 = index162;
  }

  public void setUiRenderHelperEntr(UiRenderHelperEntry uiRenderHelperEntr) {
    int intValue;
    int difference = (intValue = this.guiActionListener.buildInt()) - this.level;
    intValue -= this.priority;
    if (this.index15 != 0 && this.index16 != 0) {
      int intValue2 = this.guiActionListener.getInt(this.index16);
      int intValue3 = this.guiActionListener.getInt(this.index15);
      if (difference < intValue3 && intValue < intValue2) {
        if (difference < intValue) {
          this.applyInt(this.index15, difference, intValue3, uiRenderHelperEntr, true);
          return;
        }

        if (intValue < difference) {
          this.applyInt(this.index16, intValue, intValue2, uiRenderHelperEntr, false);
          return;
        }
      }
    }

    if (this.index15 != 0) {
      int intValue4 = this.guiActionListener.getInt(this.index15);
      if (difference < intValue4) {
        this.applyInt(this.index15, difference, intValue4, uiRenderHelperEntr, true);
      }
    }

    if (this.index16 != 0) {
      int intValue5 = this.guiActionListener.getInt(this.index16);
      if (intValue < intValue5) {
        this.applyInt(this.index16, intValue, intValue5, uiRenderHelperEntr, false);
      }
    }
  }

  public void execute6() {
    if (this.getComponentStyle() != null) {
      this.guiActionListener.buildInt();
      throw null;
    }
  }

  public static float createFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    float floatValue5;
    if ((floatValue5 = floatValue2 * floatValue - 0.5F * floatValue4 * floatValue * floatValue)
        < 0.0F) {
      floatValue5 = floatValue2 * 2.0F / floatValue4;
      float quotient = (floatValue - floatValue5) / (1.0F - floatValue5);
      if ((floatValue5 =
              -floatValue2 * floatValue3 * quotient - 0.5F * floatValue4 * quotient * quotient)
          < 0.0F) {
        floatValue5 = 0.0F;
      }
    }

    float product =
        MathHelper.createFloat(
                1.0F, MathHelper.computeFloat(0.0F, floatValue5 / floatValue2 * 2.0F))
            * 1.1F;
    if (floatValue < 0.15F) {
      product *= floatValue / 0.15F;
    }

    return MathHelper.createFloat(1.05F, MathHelper.computeFloat(0.0F, product));
  }

  public static float createFloat(float floatValue, float floatValue2, float floatValue3) {
    floatValue2 = (float) MathHelper.getDouble11(-floatValue / floatValue2);
    floatValue = floatValue3 * floatValue * (float) MathHelper.getDouble11(-floatValue * 3.0F);
    floatValue = 1.0F - floatValue2 + floatValue;
    return MathHelper.createFloat(1.0F, MathHelper.computeFloat(0.0F, floatValue));
  }

  public static float createFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5) {
    float floatValue6 = floatValue;

    for (int index17 = 0; index17 < 10; index17++) {
      float sum =
          3.0F * (1.0F - floatValue6) * (1.0F - floatValue6) * floatValue6 * floatValue2
              + 3.0F * (1.0F - floatValue6) * floatValue6 * floatValue6 * floatValue4
              + floatValue6 * floatValue6 * floatValue6;
      float sum2 =
          3.0F * (1.0F - floatValue6) * (1.0F - floatValue6) * floatValue2
              + 6.0F * (1.0F - floatValue6) * floatValue6 * (floatValue4 - floatValue2)
              + 3.0F * floatValue6 * floatValue6 * (1.0F - floatValue4);
      if (MathHelper.parseFloat(sum - floatValue) < 0.001) {
        break;
      }

      floatValue6 -= (sum - floatValue) / sum2;
      floatValue6 = MathHelper.createFloat(1.0F, MathHelper.computeFloat(0.0F, floatValue6));
    }

    float sum3 =
        3.0F * (1.0F - floatValue6) * (1.0F - floatValue6) * floatValue6 * floatValue3
            + 3.0F * (1.0F - floatValue6) * floatValue6 * floatValue6 * floatValue5
            + floatValue6 * floatValue6 * floatValue6;
    return MathHelper.computeFloat(0.0F, sum3);
  }

  public void applyInt(
      int index17,
      int floatValue,
      int intValue,
      UiRenderHelperEntry uiRenderHelperEntry,
      boolean flag) {
    SliderChangeListenerEntry sliderChangeListenerEntry;
    (sliderChangeListenerEntry = uiRenderHelperEntry.sliderChangeListenerEntry).guiComponent = this;
    sliderChangeListenerEntry.index = index17;
    int intValue2 =
        (int)
            MathHelper.getLong(
                this.width * this.guiActionListener.getGuiActionListenerEntry().getX());
    int intValue3 =
        (int)
            MathHelper.getLong(this.z * this.guiActionListener.getGuiActionListenerEntry().getX());
    float quotient = (float) floatValue / intValue;
    sliderChangeListenerEntry.x = MathHelper.createFloat(quotient, 1.0F);
    if (floatValue < intValue) {
      float y2 = this.guiActionListener.getPopupMenuOverlay(index17).getFloat(quotient);
      switch (index17) {
        case 2:
          sliderChangeListenerEntry.y = y2;
          if (flag) {
            sliderChangeListenerEntry.count = -((int) (intValue2 * (1.0F - y2)));
            return;
          }

          sliderChangeListenerEntry.count = -((int) (intValue2 * y2));
          return;
        case 3:
          if (this.guiActionListener != null) {
            sliderChangeListenerEntry.y = y2;
            this.guiActionListener.readInt();
            if (flag) {
              sliderChangeListenerEntry.count = (int) (intValue2 * (1.0F - y2));
              return;
            }

            sliderChangeListenerEntry.count = (int) (intValue2 * y2);
            return;
          }
          break;
        case 4:
          sliderChangeListenerEntry.y = y2;
          if (flag) {
            sliderChangeListenerEntry.size = -((int) (intValue3 * (1.0F - y2)));
            return;
          }

          sliderChangeListenerEntry.size = -((int) (intValue3 * y2));
          return;
        case 5:
          sliderChangeListenerEntry.y = y2;
          if (flag) {
            sliderChangeListenerEntry.size = (int) (intValue3 * (1.0F - y2));
            return;
          }

          sliderChangeListenerEntry.size = (int) (intValue3 * y2);
          return;
        case 6:
        case 7:
          float floatValue2 = intValue;
          float floatValue3 = 1.0F;
          float floatValue4 = 20.0F;
          float floatValue5 = 300.0F;
          sliderChangeListenerEntry.y =
              computeFloat(quotient, floatValue5, floatValue4, floatValue3, floatValue2);
          if (sliderChangeListenerEntry.y >= 1.0F) {
            sliderChangeListenerEntry.enabled = true;
          }

          index17 = this.length - this.count;
          floatValue = this.size - this.index;
          sliderChangeListenerEntry.z = this.index + floatValue / 2.0F;
          sliderChangeListenerEntry.width = this.count + index17 / 2.0F;
          return;
        case 8:
        case 12:
        default:
          return;
        case 9:
          if (flag) {
            sliderChangeListenerEntry.y = y2;
            return;
          }

          sliderChangeListenerEntry.y = 1.0F - y2;
          return;
        case 10:
          sliderChangeListenerEntry.y = y2;
          return;
        case 11:
          sliderChangeListenerEntry.y = y2;
          return;
        case 13:
          sliderChangeListenerEntry.y = y2;
          if (flag) {
            sliderChangeListenerEntry.count = -((int) (this.count * (1.0F - y2)));
            return;
          }

          sliderChangeListenerEntry.count = -((int) (this.count * y2));
          return;
        case 14:
          if (this.guiActionListener != null) {
            sliderChangeListenerEntry.y = y2;
            index17 = this.guiActionListener.readInt();
            if (flag) {
              sliderChangeListenerEntry.count = (int) ((index17 - this.count) * (1.0F - y2));
              return;
            }

            sliderChangeListenerEntry.count = (int) ((index17 - this.count) * y2);
            return;
          }
          break;
        case 15:
          sliderChangeListenerEntry.y = y2;
          if (flag) {
            sliderChangeListenerEntry.size = -((int) (this.size * (1.0F - y2)));
            return;
          }

          sliderChangeListenerEntry.size = -((int) (this.size * y2));
          return;
        case 16:
          if (this.guiActionListener != null) {
            sliderChangeListenerEntry.y = y2;
            index17 = this.guiActionListener.getInt();
            if (flag) {
              sliderChangeListenerEntry.size = (int) ((index17 - this.index) * (1.0F - y2));
              return;
            }

            sliderChangeListenerEntry.size = (int) ((index17 - this.index) * y2);
            return;
          }
      }
    } else {
      sliderChangeListenerEntry.y = 1.0F;
    }
  }

  public static float computeFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5) {
    floatValue *= floatValue5 / 1000.0F;
    floatValue5 = (float) MathHelper.getDouble7(floatValue2 / floatValue4);
    if ((floatValue2 =
            floatValue3 / (2.0F * (float) MathHelper.getDouble7(floatValue2 * floatValue4)))
        < 1.0F) {
      floatValue4 =
          (float)
              MathHelper.findDouble(
                  floatValue3 =
                      floatValue5 * (float) MathHelper.getDouble7(1.0F - floatValue2 * floatValue2),
                  floatValue2 * floatValue5);
      return 1.0F
          - (float)
              (MathHelper.getDouble11(-floatValue2 * floatValue5 * floatValue)
                  * MathHelper.getDouble13(floatValue3 * floatValue + floatValue4)
                  / MathHelper.getDouble13(floatValue4));
    } else if (floatValue2 > 1.0F) {
      floatValue3 =
          -floatValue5
              * (floatValue2 - (float) MathHelper.getDouble7(floatValue2 * floatValue2 - 1.0F));
      floatValue4 =
          -floatValue5
              * (floatValue2 + (float) MathHelper.getDouble7(floatValue2 * floatValue2 - 1.0F));
      return 1.0F
          - (float)
              ((floatValue3 * MathHelper.getDouble11(floatValue4 * floatValue)
                      - floatValue4 * MathHelper.getDouble11(floatValue3 * floatValue))
                  / (floatValue3 - floatValue4));
    } else {
      return 1.0F
          - (float)
              ((1.0F + floatValue5 * floatValue)
                  * MathHelper.getDouble11(-floatValue5 * floatValue));
    }
  }

  public float createFloat(float floatValue, float count2) {
    if (floatValue >= 1.0F) {
      return 1.0F;
    } else {
      float sum = ++count2 + 1.0F;
      return (float)
          (1.0
              + sum * MathHelper.createDouble((double) (floatValue - 1.0F), 3.0)
              + count2 * MathHelper.createDouble((double) (floatValue - 1.0F), 2.0));
    }
  }

  public void applyUiRenderHelperEntr(UiRenderHelperEntry uiRenderHelperEntry) {
    this.port = this.index;
    this.timeout = this.count;
    this.version = this.size;
    this.index2 = this.length;
    this.index3 = this.capacity;
    this.index4 = this.offset;
    this.index5 = this.delay;
    this.index6 = this.ticks;
    this.index7 = this.color;
    this.index8 = this.keyCode;
    this.index9 = this.button;
    this.index10 = this.slot;
    this.index11 = this.mode;
    this.index12 = this.state;
    this.index13 = this.flags;
    this.index14 = this.limit;
    SliderChangeListenerEntry sliderChangeListenerEntry;
    if ((sliderChangeListenerEntry = uiRenderHelperEntry.sliderChangeListenerEntry).y != 1.0F) {
      if (sliderChangeListenerEntry.index == 6 || sliderChangeListenerEntry.index == 7) {
        float y2 = sliderChangeListenerEntry.y;
        float y3 = 1.0F - sliderChangeListenerEntry.y;
        if (sliderChangeListenerEntry.index == 7) {
          y2 = 1.0F - sliderChangeListenerEntry.y;
          y3 = sliderChangeListenerEntry.y;
        }

        if (sliderChangeListenerEntry.index == 7 && sliderChangeListenerEntry.x >= 0.5) {
          y2 = 0.0F;
          y3 = 1.0F;
        }

        int difference = this.length - this.count;
        int difference2 = this.size - this.index;
        float total = this.index + difference2 / 2.0F;
        float total2 = this.count + difference / 2.0F;
        float product = (sliderChangeListenerEntry.z - total) * y3;
        float product2 = (sliderChangeListenerEntry.width - total2) * y3;
        total += product;
        total2 += product2;
        float quotient = difference * y2 / 2.0F;
        float quotient2 = difference2 * y2 / 2.0F;
        this.port = MathHelper.getInt(total - quotient2);
        this.version = MathHelper.getInt(total + quotient2);
        this.timeout = MathHelper.getInt(total2 - quotient);
        this.index2 = MathHelper.getInt(total2 + quotient);
        difference = this.ticks - this.offset;
        difference2 = this.delay - this.capacity;
        total = this.capacity + difference2 / 2.0F;
        total2 = this.offset + difference / 2.0F;
        product = (sliderChangeListenerEntry.z - total) * y3;
        product2 = (sliderChangeListenerEntry.width - total2) * y3;
        total += product;
        total2 += product2;
        float quotient3 = difference * y2 / 2.0F;
        float quotient4 = difference2 * y2 / 2.0F;
        this.index3 = MathHelper.getInt(total - quotient4);
        this.index5 = MathHelper.getInt(total + quotient4);
        this.index4 = MathHelper.getInt(total2 - quotient3);
        this.index6 = MathHelper.getInt(total2 + quotient3);
        difference = this.slot - this.keyCode;
        difference2 = this.button - this.color;
        total = this.color + difference2 / 2.0F;
        total2 = this.keyCode + difference / 2.0F;
        product = (sliderChangeListenerEntry.z - total) * y3;
        product2 = (sliderChangeListenerEntry.width - total2) * y3;
        total += product;
        total2 += product2;
        float quotient5 = difference * y2 / 2.0F;
        float quotient6 = difference2 * y2 / 2.0F;
        this.index7 = MathHelper.getInt(total - quotient6);
        this.index9 = MathHelper.getInt(total + quotient6);
        this.index8 = MathHelper.getInt(total2 - quotient5);
        this.index10 = MathHelper.getInt(total2 + quotient5);
        difference = this.limit - this.state;
        difference2 = this.flags - this.mode;
        total = this.mode + difference2 / 2.0F;
        total2 = this.state + difference / 2.0F;
        product = (sliderChangeListenerEntry.z - total) * y3;
        product2 = (sliderChangeListenerEntry.width - total2) * y3;
        total += product;
        total2 += product2;
        float quotient7 = difference * y2 / 2.0F;
        float quotient8 = difference2 * y2 / 2.0F;
        this.index11 = MathHelper.getInt(total - quotient8);
        this.index13 = MathHelper.getInt(total + quotient8);
        this.index12 = MathHelper.getInt(total2 - quotient7);
        this.index14 = MathHelper.getInt(total2 + quotient7);
      } else if (sliderChangeListenerEntry.index == 10) {
        if (this == sliderChangeListenerEntry.guiComponent) {
          this.index6 =
              (int) (this.index4 + (this.ticks - this.offset) * sliderChangeListenerEntry.y);
        } else {
          this.index6 = MathHelper.createInt(this.guiContainer.index6, this.index6);
        }
      } else if (sliderChangeListenerEntry.index == 11) {
        if (this == sliderChangeListenerEntry.guiComponent) {
          this.index6 =
              (int)
                  (this.index4 + (this.ticks - this.offset) * (1.0F - sliderChangeListenerEntry.y));
        } else {
          this.index6 = MathHelper.createInt(this.guiContainer.index6, this.index6);
        }
      }
    }

    int total3 = sliderChangeListenerEntry.count;
    int total4 = sliderChangeListenerEntry.size;
    if (sliderChangeListenerEntry.sliderChangeListener != null) {
      total3 += sliderChangeListenerEntry.sliderChangeListener.getInt(this);
      total4 += sliderChangeListenerEntry.sliderChangeListener.getInt();
    }

    this.timeout += total3;
    this.index2 += total3;
    if (!ComponentBounds.matchesInt(sliderChangeListenerEntry.index)) {
      this.index4 += total3;
      this.index6 += total3;
    }

    this.index8 += total3;
    this.index10 += total3;
    this.index12 += total3;
    this.index14 += total3;
    this.port += total4;
    this.version += total4;
    if (!ComponentBounds.matchesInt(sliderChangeListenerEntry.index)) {
      this.index3 += total4;
      this.index5 += total4;
    }

    this.index7 += total4;
    this.index9 += total4;
    this.index11 += total4;
    this.index13 += total4;
  }

  public void applyRenderHelper(RenderHelper renderHelper, float floatValue) {}

  public void setUiRenderHelper(UiRenderHelper uiRenderHelper) {}

  public void applyUiRenderHelper(
      UiRenderHelper uiRenderHelper, UiRenderHelperEntry uiRenderHelperEntry) {}

  public float createFloat(float floatValue, int intValue) {
    int depth2 = this.depth;
    int step2 = this.step;
    return this.createFloat(floatValue, intValue, step2, depth2);
  }

  public int createInt(int intValue, int intValue2) {
    return this.createInt(intValue, intValue2, this.readInt(), this.buildInt());
  }

  public int createInt(int intValue, int intValue2, int intValue3, int intValue4) {
    float floatValue = intValue2;
    if (intValue3 < floatValue) {
      intValue2 = (int) ((intValue >>> 24) * (intValue3 / floatValue));
      return intValue & 16777215 | intValue2 << 24;
    } else if (intValue4 < floatValue) {
      intValue2 = (int) ((intValue >>> 24) * ((floatValue - intValue4) / floatValue));
      return intValue & 16777215 | intValue2 << 24;
    } else {
      return intValue;
    }
  }

  public float createFloat(float floatValue, int intValue, int intValue2, int intValue3) {
    int intValue4;
    intValue2 = (intValue4 = this.guiActionListener.buildInt()) - intValue2;
    intValue3 = intValue4 - intValue3;
    float floatValue2 = intValue;
    if (intValue2 < floatValue2) {
      floatValue = (int) (floatValue * (intValue2 / floatValue2));
    }

    if (intValue3 < floatValue2) {
      floatValue = (int) (floatValue * ((floatValue2 - intValue3) / floatValue2));
    }

    return floatValue;
  }

  public float computeFloat(float floatValue, int intValue) {
    int difference = this.guiActionListener.buildInt() - this.level;
    float floatValue2 = intValue;
    if (difference < floatValue2) {
      floatValue = (int) (floatValue * (difference / floatValue2));
    }

    return floatValue;
  }

  public int createInt(int intValue, int intValue2, int intValue3) {
    if (intValue3 >= intValue2) {
      return intValue;
    } else {
      intValue2 = (intValue >>> 24) * intValue3 / intValue2;
      return intValue & 16777215 | intValue2 << 24;
    }
  }

  public static int createInt(
      ClickGuiTheme clickGuiTheme2, ClickGuiTheme clickGuiTheme3, float floatValue) {
    floatValue = MathHelper.computeFloat(0.0F, MathHelper.createFloat(1.0F, floatValue));
    int intValue = clickGuiTheme2.getInt();
    int intValue2 = clickGuiTheme2.readInt();
    int intValue3 = clickGuiTheme2.buildInt();
    int intValue4 = clickGuiTheme2.createInt();
    int intValue5 = clickGuiTheme3.getInt();
    int intValue6 = clickGuiTheme3.readInt();
    int intValue7 = clickGuiTheme3.buildInt();
    int intValue8 = clickGuiTheme3.createInt();
    intValue = (int) (intValue + (intValue5 - intValue) * floatValue);
    intValue2 = (int) (intValue2 + (intValue6 - intValue2) * floatValue);
    intValue3 = (int) (intValue3 + (intValue7 - intValue3) * floatValue);
    return (int) (intValue4 + (intValue8 - intValue4) * floatValue) << 24
        | intValue3 << 16
        | intValue2 << 8
        | intValue;
  }

  public static int createInt(int intValue, int intValue2, float floatValue) {
    floatValue = MathHelper.computeFloat(0.0F, MathHelper.createFloat(1.0F, floatValue));
    int intValue3 = intValue & 0xFF;
    int intValue4 = intValue >> 8 & 0xFF;
    int intValue5 = intValue >> 16 & 0xFF;
    intValue >>= 24;
    int intValue6 = intValue2 & 0xFF;
    int intValue7 = intValue2 >> 8 & 0xFF;
    int intValue8 = intValue2 >> 16 & 0xFF;
    intValue2 >>= 24;
    intValue3 = (int) (intValue3 + (intValue6 - intValue3) * floatValue);
    intValue4 = (int) (intValue4 + (intValue7 - intValue4) * floatValue);
    intValue5 = (int) (intValue5 + (intValue8 - intValue5) * floatValue);
    return (int) (intValue + (intValue2 - intValue) * floatValue) << 24
        | intValue5 << 16
        | intValue4 << 8
        | intValue3;
  }

  public void execute4() {}

  public void execute8() {}

  public void setGuiComponent(GuiComponent guiComponent) {}

  public void updateChar(char character, int intValue) {}

  public void applyChar(char character, int intValue) {}

  public void applyKeyNameRegistry(KeyNameRegistry keyNameRegistry, int intValue, int intValue2) {}

  public void updateKeyNameRegistry(KeyNameRegistry keyNameRegistry, int intValue, int intValue2) {}

  public void applyFloat4(float floatValue, float floatValue2) {}

  public void applyFloat5(float floatValue, float floatValue2) {}

  public void applyFloat(float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {}

  public void dispatch(float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {}

  public void updateFloat(float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {}

  public void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {}

  public void applyFloat(float floatValue, float floatValue2, int intValue) {}

  public void writeFloat(float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {}

  public void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      KeyNameRegistry keyNameRegistry) {}

  public void processFloat(float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {}

  public void applyFloat(float floatValue, float floatValue2) {}

  public void execute() {}

  public void processFloat(float floatValue, float floatValue2) {}

  public void onFloat(float floatValue) {}

  public void writeFloat(float floatValue) {}

  public void execute9() {}

  public void execute3() {}

  public void execute5() {}

  public void a_() {}

  public void clearState() {
    if (this.guiActionListener != null) {
      this.level = this.guiActionListener.buildInt();
    }

    this.execute5();
  }

  public StyleChangeAction getStyleChangeAction() {
    return new StyleChangeAction(this.getX(), this.getY(), this.getZ2(), this.getWidth());
  }

  public void reset2() {
    if (this.guiActionListener != null) {
      this.priority = this.guiActionListener.buildInt();
    }

    this.a_();
  }

  public void setRenderHelper(RenderHelper renderHelper) {
    renderHelper.writeFloat(
        this.guiContainer.capacity,
        this.guiContainer.offset,
        this.guiContainer.delay,
        this.guiContainer.ticks);
  }

  public static boolean matchesFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8) {
    floatValue = MathHelper.computeFloat(floatValue, floatValue5);
    floatValue3 = MathHelper.createFloat(floatValue3, floatValue7);
    floatValue2 = MathHelper.computeFloat(floatValue2, floatValue6);
    floatValue4 = MathHelper.createFloat(floatValue4, floatValue8);
    return (floatValue3 > floatValue && floatValue4 > floatValue2);
  }

  public boolean isActive() {
    return this.active;
  }

  public boolean matchesFloat(float floatValue, float index17) {
    if (!this.active) {
      return false;
    } else if (this.guiContainer != null) {
      return (floatValue >= computeInt(this.guiContainer.capacity, this.index)
          && floatValue <= findInt(this.guiContainer.delay, this.size)
          && index17 >= computeInt(this.guiContainer.offset, this.count)
          && index17 <= findInt(this.guiContainer.ticks, this.length));
    } else {
      return (floatValue >= this.index
          && floatValue <= this.size
          && index17 >= this.count
          && index17 <= this.length);
    }
  }

  private float getFloat(float floatValue) {
    return floatValue;
  }

  public void setStyleChangeAction(StyleChangeAction styleChangeAction) {
    this.updateFloat(
        styleChangeAction.x, styleChangeAction.y, styleChangeAction.z, styleChangeAction.width);
  }

  public void updateFloat(float x2, float y2, float z2, float width2) {
    if (x2 != x2) {
      x2 = this.x;
    }

    if (y2 != y2) {
      y2 = this.y;
    }

    if (z2 != z2) {
      z2 = this.z;
    }

    if (width2 != width2) {
      width2 = this.width;
    }

    x2 = this.getFloat(x2);
    y2 = this.getFloat(y2);
    z2 = this.getFloat(z2);
    width2 = this.getFloat(width2);
    float x3 = this.x;
    float y3 = this.y;
    float z3 = this.z;
    float width3 = this.width;
    this.x = x2;
    this.y = y2;
    if (z2 < this.green) {
      this.z = this.green;
    } else if (z2 > this.alpha) {
      this.z = this.alpha;
    } else {
      this.z = z2;
    }

    if (width2 < this.blue) {
      this.width = this.blue;
    } else if (width2 > this.red) {
      this.width = this.red;
    } else {
      this.width = width2;
    }

    this.d_();
    x2 = this.x - x3;
    y2 = this.y - y3;
    z2 = this.z - z3;
    width2 = this.width - width3;
    if (this.expandableModulePanel != null) {
      this.expandableModulePanel.processFloat(x2, y2, z2, width2);
    }

    if (this.guiContainer != null) {
      this.guiContainer.applyGuiComponent(this, x2, y2, z2, width2);
    }

    this.writeFloat(z2);
    this.onFloat(width2);
    this.execute11();
  }

  public void dispatch(float x2, float y2) {
    x2 = this.getFloat(x2);
    y2 = this.getFloat(y2);
    if (this.x != x2 || this.y != y2) {
      float x3 = this.x;
      float y3 = this.y;
      this.x = x2;
      this.y = y2;
      this.d_();
      x2 = this.x - x3;
      y2 = this.y - y3;
      if (this.expandableModulePanel != null) {
        this.expandableModulePanel.dispatch(
            this.expandableModulePanel.x + x2, this.expandableModulePanel.y + y2);
      }

      if (this.guiContainer != null) {
        this.guiContainer.updateGuiComponent(this, this.x, this.y);
      }

      this.update();
    }
  }

  public void onUpdate() {}

  public void applyFloat2(float z2, float width2) {
    z2 = this.getFloat(z2);
    width2 = this.getFloat(width2);
    float z3 = this.z;
    float width3 = this.width;
    if (z2 < this.green) {
      this.z = this.green;
    } else if (z2 > this.alpha) {
      this.z = this.alpha;
    } else {
      this.z = z2;
    }

    if (width2 < this.blue) {
      this.width = this.blue;
    } else if (width2 > this.red) {
      this.width = this.red;
    } else {
      this.width = width2;
    }

    this.d_();
    z2 = this.z - z3;
    width2 = this.width - width3;
    if (this.expandableModulePanel != null) {
      this.expandableModulePanel.updateFloat(z2, width2);
    }

    if (this.guiContainer != null) {
      this.guiContainer.applyGuiComponent(this, z2, width2);
    }

    this.writeFloat(z2);
    this.onFloat(width2);
    this.execute11();
  }

  public void setFloat4(float float4) {
    this.updateFloat(float4, false);
  }

  public void updateFloat(float z2, boolean flag) {
    if ((z2 = this.getFloat(z2)) != this.z) {
      float z3 = this.z;
      if (z2 < this.green) {
        this.z = this.green;
      } else if (z2 > this.alpha) {
        this.z = this.alpha;
      } else {
        this.z = z2;
      }

      this.d_();
      z2 = this.z - z3;
      if (this.expandableModulePanel != null) {
        this.expandableModulePanel.applyFloat(z2, flag);
      }

      if (this.guiContainer != null) {
        this.guiContainer.writeGuiComponent(this, z2);
      }

      this.writeFloat(z2);
      this.onBoolean(flag);
    }
  }

  public void processFloat(float z2, boolean flag) {
    if ((z2 = this.getFloat(z2)) != this.z) {
      float z3 = this.z;
      if (z2 < this.green) {
        this.z = this.green;
      } else if (z2 > this.alpha) {
        this.z = this.alpha;
      } else {
        this.z = z2;
      }

      this.x = this.x + (z3 - this.z);
      this.d_();
      z2 = this.z - z3;
      if (this.expandableModulePanel != null) {
        this.expandableModulePanel.setFloat9(z2);
      }

      if (this.guiContainer != null) {
        this.guiContainer.processGuiComponent(this, z2);
      }

      this.writeFloat(this.z - z3);
      this.onBoolean(flag);
    }
  }

  public void updateFloat(float floatValue) {
    this.processFloat(floatValue, false);
  }

  public void setFloat2(float width2) {
    if ((width2 = this.getFloat(width2)) != this.width) {
      float width3 = this.width;
      if (width2 < this.blue) {
        this.width = this.blue;
      } else if (width2 > this.red) {
        this.width = this.red;
      } else {
        this.width = width2;
      }

      this.d_();
      width2 = this.width - width3;
      if (this.expandableModulePanel != null) {
        this.expandableModulePanel.setFloat(width2);
      }

      if (this.guiContainer != null) {
        this.guiContainer.applyGuiComponent(this, width2);
      }

      this.onFloat(width2);
      this.execute12();
    }
  }

  public void applyFloat(float width2) {
    if ((width2 = this.getFloat(width2)) != this.width) {
      float width3 = this.width;
      if (width2 < this.blue) {
        this.width = this.blue;
      } else if (width2 > this.red) {
        this.width = this.red;
      } else {
        this.width = width2;
      }

      this.y = this.y + (width3 - this.width);
      this.d_();
      width2 = this.width - width3;
      if (this.expandableModulePanel != null) {
        this.expandableModulePanel.setFloat10(width2);
      }

      if (this.guiContainer != null) {
        this.guiContainer.updateGuiComponent(this, width2);
      }

      this.onFloat(this.width - width3);
      this.execute12();
    }
  }

  public void updateFloat(float floatValue, float floatValue2) {
    float total = this.x;
    float total2 = this.y;
    float total3 = this.z;
    float total4 = this.width;
    if (this.matchesInt(10)) {
      total4 += floatValue2;
    } else if (this.matchesInt(8)) {
      total2 += floatValue2;
    } else if (!this.matchesInt(2)) {
      total2 += floatValue2 / 2.0F;
    }

    if (this.matchesInt(5)) {
      total3 += floatValue;
    } else if (this.matchesInt(4)) {
      total += floatValue;
    } else if (!this.matchesInt(1)) {
      total += floatValue / 2.0F;
    }

    if (total != this.x || total2 != this.y) {
      this.dispatch(total, total2);
    }

    if (total3 != this.z && total4 != this.width) {
      this.applyFloat2(total3, total4);
    } else if (total3 != this.z) {
      this.setFloat4(total3);
    } else {
      if (total4 != this.width) {
        this.setFloat2(total4);
      }
    }
  }

  public void applyFloat(float floatValue, boolean flag) {
    if (this.matchesInt(5)) {
      this.updateFloat(this.z + floatValue, flag);
    } else if (this.matchesInt(4)) {
      this.dispatch(this.x + floatValue, this.y);
    } else {
      if (!this.matchesInt(1)) {
        this.dispatch(this.x + floatValue / 2.0F, this.y);
      }
    }
  }

  public void setFloat(float floatValue) {
    if (this.matchesInt(10)) {
      this.setFloat2(this.getWidth() + floatValue);
    } else if (this.matchesInt(8)) {
      this.dispatch(this.x, this.y + floatValue);
    } else {
      if (!this.matchesInt(2)) {
        this.dispatch(this.x, this.y + floatValue / 2.0F);
      }
    }
  }

  public float getX() {
    return this.x;
  }

  public float getZ() {
    return this.z;
  }

  public float getY() {
    return this.y;
  }

  public float getFloat3() {
    return this.y + this.width;
  }

  public float getFloat4() {
    return this.x + this.z;
  }

  public float getZ2() {
    return this.z;
  }

  public float getWidth() {
    return this.width;
  }

  public int createInt() {
    return this.button - this.color;
  }

  public int computeInt() {
    return this.slot - this.keyCode;
  }

  public int getInt2() {
    return this.length - this.count;
  }

  public int getInt3() {
    return this.size - this.index;
  }

  public void writeFloat(float height2, float yaw2, float floatValue, float floatValue2) {
    this.height = height2;
    this.yaw = yaw2;
    this.applyFloat3(floatValue, floatValue2);
  }

  public void applyFloat6(float height2, float yaw2) {
    this.height = height2;
    this.yaw = yaw2;
    this.update();
  }

  public void applyFloat3(float pitch2, float scale2) {
    if (pitch2 < 0.0F) {
      pitch2 = 0.0F;
    }

    if (scale2 < 0.0F) {
      scale2 = 0.0F;
    }

    byte byteValue = 0;
    float pitch3 = this.pitch;
    float scale3 = this.scale;
    if (this.pitch != pitch2) {
      this.pitch = pitch2;
      byteValue = 1;
    }

    if (this.scale != scale2) {
      this.scale = scale2;
      byteValue = 1;
    }

    if (byteValue != 0) {
      this.update();
      this.writeFloat(pitch3, scale3);
    }
  }

  public void writeFloat(float floatValue, float floatValue2) {}

  public void writeFloat(float pitch2, boolean flag) {
    if (pitch2 < 0.0F) {
      pitch2 = 0.0F;
    }

    if (this.pitch != pitch2) {
      float pitch3 = this.pitch;
      this.pitch = pitch2;
      this.update();
      this.writeFloat(pitch3, this.scale);
    }
  }

  public void setFloat3(float scale2) {
    if (scale2 < 0.0F) {
      scale2 = 0.0F;
    }

    if (this.scale != scale2) {
      float scale3 = this.scale;
      this.scale = scale2;
      this.update();
      this.writeFloat(this.pitch, scale3);
    }
  }

  public float getAlpha() {
    return this.alpha;
  }

  public void setFloat5(float alpha2) {
    this.alpha = alpha2;
    if (this.z > this.alpha) {
      this.setFloat4(this.alpha);
    }
  }

  public float getRed() {
    return this.red;
  }

  public void setFloat6(float red2) {
    this.red = red2;
    if (this.width > this.red) {
      this.setFloat2(this.red);
    }
  }

  public void applyFloat7(float blue2, float red2) {
    this.red = red2;
    this.blue = blue2;
    if ((blue2 = this.getWidth()) > this.red) {
      blue2 = this.red;
    }

    if (blue2 < this.blue) {
      blue2 = this.blue;
    }

    if (this.width != blue2) {
      this.setFloat2(blue2);
    }
  }

  public void applyFloat8(float green2, float alpha2) {
    this.alpha = alpha2;
    this.green = green2;
    if ((green2 = this.getZ2()) > this.alpha) {
      green2 = this.alpha;
    }

    if (green2 < this.green) {
      green2 = this.green;
    }

    if (this.z != green2) {
      this.setFloat4(green2);
    }
  }

  public float getFloat5() {
    return this.dialogModalOverlay != null
        ? this.dialogModalOverlay.getY() + this.dialogModalOverlay.getWidth()
        : 0.0F;
  }

  public float getFloat6() {
    return this.dialogModalOverlay != null
        ? this.dialogModalOverlay.getX() + this.dialogModalOverlay.getZ()
        : 0.0F;
  }

  public float getFloat7() {
    return this.accountStatusHeader != null
        ? this.accountStatusHeader.x + this.accountStatusHeader.z
        : 0.0F;
  }

  public float getFloat8() {
    return this.getFloat9() + this.getFloat5();
  }

  public float getFloat9() {
    return this.accountStatusHeader != null
        ? this.accountStatusHeader.y + this.accountStatusHeader.width
        : 0.0F;
  }

  public float getGreen() {
    return this.green;
  }

  public void setFloat7(float green2) {
    this.green = green2;
    if (this.z < this.green) {
      this.setFloat4(this.green);
    }
  }

  public float getBlue() {
    return this.blue;
  }

  public void setFloat8(float blue2) {
    this.blue = blue2;
    if (this.width < this.blue) {
      this.setFloat2(this.blue);
    }
  }

  public GuiContainer getGuiContainer() {
    return this.guiContainer;
  }

  public void onGuiContainer(GuiContainer guiContainer2) {
    if (guiContainer2 != this.guiContainer) {
      this.guiContainer = guiContainer2;
      this.setGuiActionListener(guiContainer2 != null ? guiContainer2.guiActionListener : null);
      if (this.expandableModulePanel != null) {
        this.expandableModulePanel.onGuiContainer(guiContainer2);
      }

      this.d_();
      this.update();
      this.execute7();
    }
  }

  public void execute7() {
    this.execute3();
  }

  public void setGuiActionListener(GuiActionListener guiActionListener2) {
    this.guiActionListener = guiActionListener2;
  }

  public GuiActionListener getGuiActionListener() {
    return this.guiActionListener;
  }

  public ExpandableModulePanel getExpandableModulePanel() {
    return this.expandableModulePanel;
  }

  public void setExpandableModulePa(ExpandableModulePanel expandableModulePanel2) {
    if (expandableModulePanel2 != null && expandableModulePanel2.getGuiComponent() != null) {
      expandableModulePanel2.getGuiComponent().setExpandableModulePa(null);
    }

    if (this.expandableModulePanel != null) {
      this.expandableModulePanel.applyGuiComponent(null);
    }

    this.expandableModulePanel = expandableModulePanel2;
    if (this.expandableModulePanel != null) {
      this.expandableModulePanel.applyGuiComponent(this);
    }
  }

  public boolean matchesInt(int intValue) {
    return ((this.kind & intValue) == intValue);
  }

  public byte getKind() {
    return this.kind;
  }

  public void setInt(int kind2) {
    this.kind = (byte) kind2;
  }

  public AccountStatusHeader getAccountStatusHeader() {
    return this.accountStatusHeader;
  }

  public void setAccountStatusHeade(AccountStatusHeader accountStatusHeader3) {
    this.accountStatusHeader = accountStatusHeader3;
    this.execute10();
  }

  public void setAccountStatusHeader2(AccountStatusHeader accountStatusHeader22) {
    this.accountStatusHeader2 = accountStatusHeader22;
  }

  public AccountStatusHeader getAccountStatusHeader2() {
    return this.accountStatusHeader2;
  }

  public DialogModalOverlay getDialogModalOverlay() {
    return this.dialogModalOverlay;
  }

  public void setDialogModalOverlay(DialogModalOverlay dialogModalOverlay2) {
    this.dialogModalOverlay = dialogModalOverlay2;
    this.execute10();
  }

  public ClickGuiTheme getClickGuiTheme() {
    return this.clickGuiTheme;
  }

  public void setClickGuiTheme(ClickGuiTheme clickGuiTheme2) {
    this.clickGuiTheme = clickGuiTheme2;
  }

  public boolean canRun() {
    if (this.guiContainer != null) {
      return (this.active && this.guiContainer.canRun());
    } else {
      return (this.active && this instanceof GuiContainer1_20);
    }
  }

  public boolean hasActive() {
    return this.active;
  }

  public boolean isActive2() {
    if (this.active) {
      return true;
    } else {
      return ((this.expandableModulePanel != null) && (this.expandableModulePanel.hasActive()));
    }
  }

  public final void reset3() {
    this.level = 0;
    this.priority = 0;
  }

  public final void applyBoolean(boolean active2) {
    boolean active3 = this.active;
    this.active = active2;
    if (active3 != active2) {
      if (this.guiComponentEntry != null) {
        this.guiComponentEntry.setGuiComponent(this);
      }

      if (this.guiContainer != null) {
        this.guiContainer.applyGuiComponent(this, active2);
      }

      this.d_();
      this.update();
      this.e_();
      if (active2) {
        this.clearState();
        return;
      }

      this.reset2();
    }
  }

  public void e_() {}

  public boolean isVisible() {
    return this.visible;
  }

  public void setVisible(boolean visible2) {
    this.visible = visible2;
  }

  public boolean isActive3() {
    if (this.guiContainer != null) {
      return (this.visible && this.guiContainer.isActive3());
    } else {
      return this.visible;
    }
  }

  public GuiActionListener readGuiActionListener() {
    return this.guiActionListener;
  }

  public void execute10() {
    float total = 0.0F;
    float total2 = 0.0F;
    float z2 = this.z;
    float width2 = this.width;
    if (this.accountStatusHeader != null) {
      total = 0.0F + this.accountStatusHeader.x;
      total2 = 0.0F + this.accountStatusHeader.y;
      z2 -= this.accountStatusHeader.z + this.accountStatusHeader.x;
      width2 -= this.accountStatusHeader.width + this.accountStatusHeader.y;
    }

    if (this.dialogModalOverlay != null) {
      total += this.dialogModalOverlay.x;
      total2 += this.dialogModalOverlay.y;
      z2 -= this.dialogModalOverlay.z + this.dialogModalOverlay.x;
      width2 -= this.dialogModalOverlay.width + this.dialogModalOverlay.y;
    }

    this.writeFloat(total, total2, z2, width2);
  }

  public float getPitch() {
    return this.pitch;
  }

  public float getScale() {
    return this.scale;
  }

  public float getHeight() {
    return this.height;
  }

  public float getYaw() {
    return this.yaw;
  }

  public void execute11() {
    float z2 = this.z;
    float width2 = this.width;
    if (this.accountStatusHeader != null) {
      z2 -= this.accountStatusHeader.z + this.accountStatusHeader.x;
      width2 -= this.accountStatusHeader.width + this.accountStatusHeader.y;
    }

    if (this.dialogModalOverlay != null) {
      z2 -= this.dialogModalOverlay.z + this.dialogModalOverlay.x;
      width2 -= this.dialogModalOverlay.width + this.dialogModalOverlay.y;
    }

    this.applyFloat3(z2, width2);
  }

  public void onBoolean(boolean flag) {
    float z2 = this.z;
    if (this.accountStatusHeader != null) {
      z2 -= this.accountStatusHeader.z + this.accountStatusHeader.x;
    }

    if (this.dialogModalOverlay != null) {
      z2 -= this.dialogModalOverlay.z + this.dialogModalOverlay.x;
    }

    this.writeFloat(z2, flag);
  }

  public void execute12() {
    float width2 = this.width;
    if (this.accountStatusHeader != null) {
      width2 -= this.accountStatusHeader.width + this.accountStatusHeader.y;
    }

    if (this.dialogModalOverlay != null) {
      width2 -= this.dialogModalOverlay.getWidth() + this.dialogModalOverlay.getY();
    }

    this.setFloat3(width2);
  }

  public final float findFloat(float floatValue) {
    return this.guiActionListener == null
        ? floatValue
        : this.guiActionListener.getFloat() * floatValue;
  }

  public void d_() {
    float floatValue;
    float floatValue2;
    float floatValue3;
    float floatValue4;
    if (this.guiContainer != null) {
      floatValue = this.findFloat(this.guiContainer.getFloat11() + this.x);
      floatValue2 = this.findFloat(this.guiContainer.getFloat10() + this.y);
      floatValue3 = this.findFloat(this.guiContainer.getFloat11() + this.x + this.z);
      floatValue4 = this.findFloat(this.guiContainer.getFloat10() + this.y + this.width);
    } else {
      floatValue = this.findFloat(this.x);
      floatValue2 = this.findFloat(this.y);
      floatValue3 = this.findFloat(this.x + this.z);
      floatValue4 = this.findFloat(this.y + this.width);
    }

    int mode2 = MathHelper.getInt(floatValue);
    int state2 = MathHelper.getInt(floatValue2);
    int flags2 = MathHelper.getInt(floatValue3);
    int limit2 = MathHelper.getInt(floatValue4);
    if (this.accountStatusHeader != null) {
      mode2 += MathHelper.getInt(this.findFloat(this.accountStatusHeader.x));
      state2 += MathHelper.getInt(this.findFloat(this.accountStatusHeader.y));
      flags2 -= MathHelper.getInt(this.findFloat(this.accountStatusHeader.z));
      limit2 -= MathHelper.getInt(this.findFloat(this.accountStatusHeader.width));
    }

    if (this.accountStatusHeader2 != null) {
      mode2 += MathHelper.getInt(this.findFloat(this.accountStatusHeader2.x));
      state2 += MathHelper.getInt(this.findFloat(this.accountStatusHeader2.y));
      flags2 -= MathHelper.getInt(this.findFloat(this.accountStatusHeader2.z));
      limit2 -= MathHelper.getInt(this.findFloat(this.accountStatusHeader2.width));
    }

    this.index = MathHelper.getInt(floatValue);
    this.count = MathHelper.getInt(floatValue2);
    this.size = MathHelper.getInt(floatValue3);
    this.length = MathHelper.getInt(floatValue4);
    this.mode = mode2;
    this.state = state2;
    this.flags = flags2;
    this.limit = limit2;
  }

  public float getFloat10() {
    return this.guiContainer != null
        ? this.guiContainer.getFloat10() + this.y + this.yaw
        : this.y + this.yaw;
  }

  public float getFloat11() {
    return this.guiContainer != null
        ? this.guiContainer.getFloat11() + this.x + this.height
        : this.x + this.height;
  }

  public float getFloat12() {
    return this.getFloat11() + this.pitch;
  }

  public void update() {
    if (this.guiContainer != null) {
      this.color =
          MathHelper.getInt(this.findFloat(this.guiContainer.getFloat11() + this.x + this.height));
      this.keyCode =
          MathHelper.getInt(this.findFloat(this.guiContainer.getFloat10() + this.y + this.yaw));
      this.button =
          MathHelper.getInt(
              this.findFloat(this.guiContainer.getFloat11() + this.x + this.height + this.pitch));
      this.slot =
          MathHelper.getInt(
              this.findFloat(this.guiContainer.getFloat10() + this.y + this.yaw + this.scale));
      this.capacity = computeInt(this.color, this.guiContainer.capacity);
      this.offset = computeInt(this.keyCode, this.guiContainer.offset);
      this.delay = findInt(this.button, this.guiContainer.delay);
      this.ticks = findInt(this.slot, this.guiContainer.ticks);
    } else {
      this.color = MathHelper.getInt(this.findFloat(this.height) + this.index);
      this.keyCode = MathHelper.getInt(this.findFloat(this.yaw) + this.count);
      this.button = MathHelper.getInt(this.findFloat(this.height + this.pitch) + this.index);
      this.slot = MathHelper.getInt(this.findFloat(this.yaw + this.scale) + this.count);
      this.capacity = this.color;
      this.offset = this.keyCode;
      this.delay = this.button;
      this.ticks = this.slot;
    }

    this.reset4();
  }

  public void reset4() {
    if (this.accountStatusHeader != null && this.guiActionListener != null) {
      float floatValue = this.guiActionListener.getFloat();
      int intValue = MathHelper.getInt(this.accountStatusHeader.x * floatValue);
      int intValue2 = MathHelper.getInt(this.accountStatusHeader.y * floatValue);
      int intValue3 = MathHelper.getInt(this.accountStatusHeader.z * floatValue);
      int intValue4 = MathHelper.getInt(this.accountStatusHeader.width * floatValue);
      if (this.length - intValue4 < this.ticks) {
        this.ticks = this.length - intValue4;
      }

      if (this.size - intValue3 < this.delay) {
        this.delay = this.size - intValue3;
      }

      if (this.index + intValue > this.capacity) {
        this.capacity = this.index + intValue;
      }

      if (this.count + intValue2 > this.offset) {
        this.offset = this.count + intValue2;
      }
    }
  }

  public static float computeFloat(float floatValue, float floatValue2) {
    return floatValue >= floatValue2 ? floatValue : floatValue2;
  }

  public static int computeInt(int intValue, int intValue2) {
    return intValue >= intValue2 ? intValue : intValue2;
  }

  public static float findFloat(float floatValue, float floatValue2) {
    return floatValue <= floatValue2 ? floatValue : floatValue2;
  }

  public static int findInt(int intValue, int intValue2) {
    return intValue <= intValue2 ? intValue : intValue2;
  }

  public boolean checkGuiComponent(GuiComponent guiComponent) {
    for (GuiContainer index17 = this.guiContainer;
        index17 != null;
        index17 = index17.guiContainer) {
      if (index17 == guiComponent) {
        return true;
      }
    }

    return false;
  }

  public boolean isActive4() {
    for (GuiComponent index17 = this; index17 != null; index17 = index17.getGuiContainer()) {
      if (index17 instanceof HueSaturationPanel panel) {
        return panel.getHueSpectrumBar().hasActive()
            || panel.getSaturationValueGradient().hasActive();
      }
    }

    return false;
  }

  public boolean isReady() {
    return (this == this.guiActionListener.getGuiComponent4());
  }

  public boolean isSupported() {
    return false;
  }

  public static long getLong() {
    return DoomsDay.getLong();
  }

  public float getFloat() {
    return this.getX();
  }

  public float readFloat() {
    return this.getY();
  }

  public float buildFloat() {
    return this.getZ2();
  }

  public float createFloat() {
    return this.getWidth();
  }

  public float computeFloat() {
    return this.getFloat3();
  }

  public float getFloat2() {
    return this.getFloat4();
  }

  public void applyUiRenderHelper(UiRenderHelper uiRenderHelper, int intValue) {
    AccountStatusHeader accountStatusHeader3;
    if ((accountStatusHeader3 =
            this.accountStatusHeader2 != null
                ? this.accountStatusHeader2
                : this.accountStatusHeader)
        == null) {
      float index112 = this.index11;
      float index122 = this.index12;
      float index132 = this.index13;
      float index142 = this.index14;
      uiRenderHelper.applyFloat(index112, index122, index132, index142, intValue);
    } else {
      float port2 = this.port;
      float timeout2 = this.timeout;
      float version2 = this.version;
      float index22 = this.index2;
      int intValue2 = accountStatusHeader3.createInt(uiRenderHelper, this);
      uiRenderHelper.applyFloat(port2, timeout2, version2, index22, intValue, intValue2);
    }
  }

  public final void applyUiRenderHelper(
      UiRenderHelper uiRenderHelper, UiRenderHelperEntry uiRenderHelperEntry, int intValue) {
    if (this.accountStatusHeader2 != null) {
      this.accountStatusHeader2.updateUiRenderHelper(uiRenderHelper, this, intValue);
    } else {
      int index112 = this.index11;
      int index122 = this.index12;
      int index132 = this.index13;
      int index142 = this.index14;
      uiRenderHelper.applyInt(index112, index122, index132, index142, intValue);
    }
  }

  public boolean isActive5() {
    return true;
  }

  public static float computeFloat(float floatValue, float floatValue2, float floatValue3) {
    if (floatValue < floatValue2) {
      return floatValue2;
    } else {
      return floatValue > floatValue3 ? floatValue3 : floatValue;
    }
  }
}
