package com.doomsdayclient.gui.component;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.render.UiRenderHelperEntry;
import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.module.render.terminal.TerminalInputField;
import com.doomsdayclient.module.render.terminal.TerminalKeyListener;
import com.doomsdayclient.render.font.AbstractFontRenderer;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.util.collections.IntArrayList;
import com.doomsdayclient.util.math.MathHelper;
import java.util.LinkedList;

public class TextFieldComponent extends GuiComponent
    implements TextInputChangeListener, HoverableComponent {
  public ColorHexInputActionEntryAdapter colorHexInputActionEntryAd;
  public TerminalInputField terminalInputField;
  public TerminalKeyListener terminalKeyListener;
  private TextFieldComponentEntry textFieldComponentEntry;
  private byte kind;
  private byte tag = 1;
  private boolean initialized;
  private boolean running;
  private int index17;
  private int index18;
  private ClickGuiTheme clickGuiTheme2;
  private int index19;
  private LinkedList linkedList = new LinkedList();
  private int index20 = 256;
  private boolean loaded;
  private AbstractFontRenderer abstractFontRenderer;
  public final ProtectedStringBuilder protectedStringBuilder = new ProtectedStringBuilder();
  public boolean ready;
  private long address;
  private boolean cancelled;
  public boolean dirty;
  private int index21 = Integer.MAX_VALUE;
  public char glyph;
  private int index22 = 0;
  private ClickGuiTheme clickGuiTheme3 = ClickGuiTheme.CLICK_GUI_THEME;
  private ClickGuiTheme clickGuiTheme4 = ClickGuiTheme.CLICK_GUI_THEME5;
  private ClickGuiTheme clickGuiTheme5 = new ClickGuiTheme(0, 120, 215, 255);
  public boolean focused;
  private boolean pressed;
  private IntArrayList intArrayList = new IntArrayList();
  public boolean hovered;
  private float speed;
  private float range;
  private long handle;
  private ProtectedStringBuilder protectedStringBuilder2;
  private ComponentStyle componentStyle;

  public TextFieldComponent() {
    this.linkedList.add(new TextFieldSelectionState(0, 0, false, new ProtectedStringBuilder()));
    this.setAccountStatusHeade(new AccountStatusHeader(ClickGuiTheme.CLICK_GUI_THEME9));
  }

  public TextFieldComponent(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.updateFloat(floatValue, floatValue2, floatValue3, floatValue4);
    this.setAccountStatusHeade(new AccountStatusHeader(ClickGuiTheme.CLICK_GUI_THEME9));
    this.linkedList.add(new TextFieldSelectionState(0, 0, false, new ProtectedStringBuilder()));
  }

  public final void applyInt(int index212) {
    this.index21 = index212;
    if (index212 >= 0 && this.protectedStringBuilder.getInt() > index212) {
      this.protectedStringBuilder.build();
      if (index212 > 0
          && Character.isHighSurrogate(this.protectedStringBuilder.getChar(index212 - 1))
          && Character.isLowSurrogate(this.protectedStringBuilder.getChar(index212))) {
        index212 += -1;
      }

      this.protectedStringBuilder.append(index212, this.protectedStringBuilder.getInt());
      this.reset5();
      if (this.index17 == this.index18) {
        this.loaded = false;
      }

      this.execute2();
      this.reset7();
      this.setBoolean(false);
    }
  }

  @Override
  public void applyUiRenderHelper(
      UiRenderHelper uiRenderHelper, UiRenderHelperEntry uiRenderHelperEntry) {
    int index82 = super.guiContainer.index3;
    int index92 = super.guiContainer.index4;
    int index72 = super.guiContainer.index5;
    int index62 = super.guiContainer.index6;
    uiRenderHelper.applyInt(index82, index92, index72, index62);
    this.applyUiRenderHelperEntr(uiRenderHelperEntry);
    index82 = super.index8;
    index92 = super.index9;
    index72 = super.index7;
    if (super.accountStatusHeader != null) {
      super.accountStatusHeader.applyUiRenderHelper(uiRenderHelper, this);
    }

    if (super.clickGuiTheme != null) {
      if ((index62 = super.clickGuiTheme.getInt(uiRenderHelperEntry)) != 0) {
        this.applyUiRenderHelper(uiRenderHelper, uiRenderHelperEntry, index62);
      }

      if (super.accountStatusHeader2 != null) {
        if (super.accountStatusHeader2.clickGuiTheme != super.clickGuiTheme
            && super.accountStatusHeader2.clickGuiTheme != null) {
          super.accountStatusHeader2.applyUiRenderHelper(uiRenderHelper, this);
        } else {
          super.accountStatusHeader2.applyUiRenderHelper(
              uiRenderHelper, this, uiRenderHelper.panelHeaderBar.appendInt(index62));
        }
      }
    } else if (this.initialized) {
      ;
    }

    uiRenderHelper.applyInt(super.index3, super.index4, super.index5, super.index6);
    if (this.abstractFontRenderer != null) {
      float floatValue = uiRenderHelperEntry.sliderChangeListenerEntry.getFloat();
      float product = this.getInt() * floatValue;
      float product2 =
          (this.abstractFontRenderer == null ? 0 : this.abstractFontRenderer.getInt()) * floatValue;
      float sum = index72 + this.createFloat(index72, index92, product) + this.index22 * floatValue;
      float sum2 = index82 + this.getFloat13();
      if (floatValue == 1.0F) {
        sum = MathHelper.getInt(sum);
        sum2 = MathHelper.getInt(sum2);
      }

      if (this.hovered) {
        float sum3 = sum + this.getInt(this.index17) * floatValue;
        float sum4 = sum + this.getInt(this.index18) * floatValue;
        if (this.loaded && this.protectedStringBuilder.getInt() > 0) {
          float floatValue2;
          if (sum3 > sum4) {
            floatValue2 = sum4;
          } else {
            floatValue2 = sum3;
            sum3 = sum4;
          }

          float sum5 = sum2 + product2;
          int intValue = this.clickGuiTheme5.getInt(uiRenderHelperEntry);
          uiRenderHelper.updateFloat(floatValue2, sum2, sum3, sum5, intValue);
        }

        int address2;
        if ((address2 = super.guiActionListener.buildInt()) - this.address > 500L) {
          this.cancelled = !(this.cancelled);
          this.address = address2;
        }

        if (this.cancelled) {
          this.abstractFontRenderer.getInt();
          index82 = (int) computeFloat(index82, sum2);
          float floatValue3 = index82;
          float sum6 = sum4 + 1.0F;
          float sum7 = sum2 + product2;
          uiRenderHelper.updateFloat(sum4, floatValue3, sum6, sum7, -1);
        }
      }

      if (this.dirty) {
        AbstractFontRenderer abstractFontRenderer2 = this.abstractFontRenderer;
        ProtectedCharSequence text = this.getProtectedCharSeque();
        float sum8 = sum + 1.0F;
        float sum9 = sum2 + 1.0F;
        int intValue2 = ClickGuiTheme.CLICK_GUI_THEME9.getInt(uiRenderHelperEntry);
        uiRenderHelper.applyAbstractFontRender(
            abstractFontRenderer2, text, sum8, sum9, intValue2, floatValue);
      }

      if (this.isActive3()) {
        AbstractFontRenderer abstractFontRenderer3 = this.abstractFontRenderer;
        int intValue3 = this.clickGuiTheme3.getInt(uiRenderHelperEntry);
        ProtectedCharSequence text2 = this.getProtectedCharSeque();
        uiRenderHelper.applyAbstractFontRender(
            abstractFontRenderer3, text2, sum, sum2, intValue3, floatValue);
      } else {
        AbstractFontRenderer abstractFontRenderer4 = this.abstractFontRenderer;
        int intValue4 = this.clickGuiTheme4.getInt(uiRenderHelperEntry);
        ProtectedCharSequence text3 = this.getProtectedCharSeque();
        uiRenderHelper.applyAbstractFontRender(
            abstractFontRenderer4, text3, sum, sum2, intValue4, floatValue);
      }
    }

    long longValue;
    if (super.protectedString != null
        && this.initialized
        && (longValue = getLong()) - this.handle > 250L
        && longValue - this.handle < 7500L) {
      super.guiActionListener.applyProtectedString(
          super.protectedString, (int) this.speed, (int) this.range);
    }

    super.setUiRenderHelper(uiRenderHelper);
  }

  @Override
  public void setUiRenderHelper(UiRenderHelper uiRenderHelper) {
    uiRenderHelper.applyInt(
        super.guiContainer.capacity,
        super.guiContainer.offset,
        super.guiContainer.delay,
        super.guiContainer.ticks);
    if (super.clickGuiTheme != null) {
      uiRenderHelper.applyInt(
          super.mode, super.state, super.flags, super.limit, super.clickGuiTheme.getInt7());
    }

    if (super.accountStatusHeader != null) {
      super.accountStatusHeader.applyUiRenderHelper(uiRenderHelper, this, false);
    }

    uiRenderHelper.applyInt(super.capacity, super.offset, super.delay, super.ticks);
    int difference = super.slot - super.keyCode;
    if (this.abstractFontRenderer != null) {
      float color2 = super.color;
      int color3 = super.color;
      int button2 = super.button;
      float floatValue = this.getInt();
      int intValue =
          MathHelper.getInt(color2 + this.createFloat(color3, button2, floatValue) + this.index22);
      int intValue2 = MathHelper.getInt(super.keyCode + this.getFloat13());
      if (this.dirty) {
        uiRenderHelper.applyAbstractFontRender(
            this.abstractFontRenderer,
            this.getProtectedCharSeque(),
            intValue + 1,
            intValue2 + 1,
            ClickGuiTheme.CLICK_GUI_THEME9.getInt7());
      }

      if (this.isActive3()) {
        uiRenderHelper.applyAbstractFontRender(
            this.abstractFontRenderer,
            this.getProtectedCharSeque(),
            intValue,
            intValue2,
            this.clickGuiTheme3.getInt7());
      } else {
        uiRenderHelper.applyAbstractFontRender(
            this.abstractFontRenderer,
            this.getProtectedCharSeque(),
            intValue,
            intValue2,
            this.clickGuiTheme4.getInt7());
      }

      if (this.hovered) {
        difference = MathHelper.getInt(difference / 13.0F);
        int sum = intValue + this.getInt(this.index17);
        int sum2 = intValue + this.getInt(this.index18);
        if (this.loaded && this.protectedStringBuilder.getInt() > 0) {
          if (sum > sum2) {
            intValue = sum2;
            intValue2 = sum;
          } else {
            intValue = sum;
            intValue2 = sum2;
          }

          uiRenderHelper.applyInt(
              intValue, super.keyCode + difference, intValue2, super.slot - difference, 1727987712);
        }

        if (DoomsDay.getLong() - this.address > 500L) {
          this.cancelled = !(this.cancelled);
          this.address = DoomsDay.getLong();
        }

        if (this.cancelled) {
          this.abstractFontRenderer.getInt();
          uiRenderHelper.applyInt(
              sum2, super.keyCode + difference, sum2 + 1, super.slot - difference, -1);
        }
      }
    }

    super.setUiRenderHelper(uiRenderHelper);
  }

  @Override
  public boolean isActive() {
    return (super.isActive());
  }

  private int getInt(int intValue) {
    int total = 0;

    for (int index23 = 0; index23 < this.intArrayList.getSize() && index23 != intValue; index23++) {
      total += this.intArrayList.getInt(index23);
    }

    return total;
  }

  private float getFloat13() {
    int difference = super.slot - super.keyCode;
    if (this.tag == 1) {
      if (this.focused) {
        int intValue = this.abstractFontRenderer.getInt();
        int intValue2 = this.abstractFontRenderer.getInt(this.protectedStringBuilder);
        return (difference - intValue2 - (intValue - intValue2)) / 2.0F;
      } else {
        return (float)
            ((difference - this.abstractFontRenderer.getInt()) / 2
                - 1.0 * super.guiActionListener.getGuiActionListenerEntry().getX());
      }
    } else {
      return this.tag == 2
          ? (float)
              (super.slot
                  - this.abstractFontRenderer.getInt()
                  - super.keyCode
                  - 1.0 * super.guiActionListener.getGuiActionListenerEntry().getX())
          : (float) (-1.0 * super.guiActionListener.getGuiActionListenerEntry().getX());
    }
  }

  private float createFloat(int intValue, int intValue2, float floatValue) {
    int difference = intValue2 - intValue;
    if (floatValue > difference) {
      return 0.0F;
    } else if (this.kind == 1) {
      return (difference - floatValue) / 2.0F;
    } else {
      return this.kind == 2 ? intValue2 - floatValue - intValue : 0.0F;
    }
  }

  private boolean isValid() {
    return !(this.ready);
  }

  private boolean matchesProtectedStringBui(
      ProtectedStringBuilder builder, int intValue, char character) {
    return (!(this.ready)
        && (this.matchesProtectedStringBui(
            builder, intValue, ProtectedString.getProtectedString(character))));
  }

  public boolean matchesProtectedStringBui(
      ProtectedStringBuilder builder, int intValue, ProtectedCharSequence text) {
    return !(this.ready);
  }

  private static int createInt(ProtectedCharSequence text, int intValue) {
    char character;
    char character2;
    return Character.isHighSurrogate(character = text.getChar(intValue))
            && intValue + 1 < text.getInt()
            && Character.isLowSurrogate(character2 = text.getChar(intValue + 1))
        ? Character.toCodePoint(character, character2)
        : character;
  }

  private int findInt(int intValue) {
    if (intValue <= 0) {
      return 0;
    } else {
      int intValue2 = this.protectedStringBuilder.getInt();
      if (intValue >= intValue2) {
        return intValue2;
      } else {
        return Character.isLowSurrogate(this.protectedStringBuilder.getChar(intValue))
                && Character.isHighSurrogate(this.protectedStringBuilder.getChar(intValue - 1))
            ? intValue + 1
            : intValue;
      }
    }
  }

  private int fromInt(int intValue) {
    int intValue2 = this.protectedStringBuilder.getInt();
    if (intValue >= intValue2) {
      return intValue2;
    } else {
      return intValue + 1 < intValue2
              && Character.isHighSurrogate(this.protectedStringBuilder.getChar(intValue))
              && Character.isLowSurrogate(this.protectedStringBuilder.getChar(intValue + 1))
          ? intValue + 2
          : intValue + 1;
    }
  }

  private int parseInt(int intValue) {
    if (intValue <= 0) {
      return 0;
    } else {
      return intValue >= 2
              && Character.isLowSurrogate(this.protectedStringBuilder.getChar(intValue - 1))
              && Character.isHighSurrogate(this.protectedStringBuilder.getChar(intValue - 2))
          ? intValue - 2
          : intValue - 1;
    }
  }

  private void reset5() {
    this.index17 = this.findInt(this.index17);
    this.index18 = this.findInt(this.index18);
  }

  private boolean supportsInt(int index192) {
    if (!this.ready && index192 >= 0 && index192 < this.linkedList.size()) {
      TextFieldSelectionState textFieldSelectionState;
      if ((textFieldSelectionState = (TextFieldSelectionState) this.linkedList.get(index192))
              .protectedStringBuilder.getInt()
          > this.index21) {
        return false;
      } else {
        if (!this.protectedStringBuilder.matchesProtectedCharSeque(
            textFieldSelectionState.protectedStringBuilder)) {
          if (this.protectedStringBuilder.getInt() > 0) {
            this.protectedStringBuilder.getInt();
            if (!this.isValid()) {
              return false;
            }
          }

          if (textFieldSelectionState.protectedStringBuilder.getInt() > 0
              && !this.matchesProtectedStringBui(
                  new ProtectedStringBuilder(),
                  0,
                  textFieldSelectionState.protectedStringBuilder)) {
            return false;
          }
        }

        this.index19 = index192;
        this.protectedStringBuilder.append(0, this.protectedStringBuilder.getInt());
        this.protectedStringBuilder.setProtectedStringBui(
            textFieldSelectionState.protectedStringBuilder);
        this.loaded = textFieldSelectionState.enabled;
        this.index17 = textFieldSelectionState.index;
        this.index18 = textFieldSelectionState.count;
        return true;
      }
    } else {
      return false;
    }
  }

  private void reset6() {
    this.reset5();
    int index172;
    int index182;
    if (this.index18 > this.index17) {
      index182 = this.index18;
      index172 = this.index17;
    } else {
      index182 = this.index17;
      index172 = this.index18;
    }

    if (index172 != index182 && this.isValid()) {
      this.protectedStringBuilder.append(index172, index182);
      this.loaded = false;
      if (this.index17 > this.index18) {
        this.index17 = this.index18;
        return;
      }

      this.index18 = this.index17;
    }
  }

  public void setBoolean(boolean booleanValue) {
    if (this.colorHexInputActionEntryAd != null) {
      this.colorHexInputActionEntryAd.matchesTextFieldComponent(this, booleanValue);
    }
  }

  private void dispatch() {
    if (this.terminalInputField != null) {
      this.terminalInputField.matchesTextFieldComponent(this);
    }
  }

  private void setKeyNameRegistry(KeyNameRegistry keyNameRegistry) {
    if (this.terminalKeyListener != null) {
      this.terminalKeyListener.matchesKeyNameRegistry(keyNameRegistry);
    }
  }

  @Override
  public void execute4() {
    this.address = 0L;
    this.cancelled = false;
    this.hovered = true;
    this.reset7();
    this.execute2();
  }

  @Override
  public void setGuiComponent(GuiComponent guiComponent) {
    this.hovered = false;
  }

  private boolean containsInt(int intValue) {
    this.reset5();
    byte byteValue = 0;
    boolean valid = super.guiActionListener.isValid();
    boolean ready2 = super.guiActionListener.isReady();
    if (valid) {
      if (intValue == KeyCode.keyNameRegistry2.count) {
        this.index17 = 0;
        this.index18 = this.protectedStringBuilder.getInt();
        this.loaded = true;
      }

      if (intValue == KeyCode.keyNameRegistry9.count) {
        for (int linkedListIndex = this.index19 + 1;
            linkedListIndex < this.linkedList.size();
            linkedListIndex++) {
          if (!((TextFieldSelectionState) this.linkedList.get(linkedListIndex))
                  .protectedStringBuilder.matchesProtectedCharSeque(this.protectedStringBuilder)
              && this.supportsInt(linkedListIndex)) {
            byteValue = 1;
            break;
          }
        }
      }

      if (intValue == KeyCode.keyNameRegistry10.count) {
        for (int index23 = this.index19 - 1; index23 >= 0; index23 += -1) {
          if (!((TextFieldSelectionState) this.linkedList.get(index23))
                  .protectedStringBuilder.matchesProtectedCharSeque(this.protectedStringBuilder)
              && this.supportsInt(index23)) {
            byteValue = 1;
            break;
          }
        }
      }

      if (intValue == KeyCode.keyNameRegistry3.count
          && this.loaded
          && this.index17 != this.index18) {
        int intValue2 = MathHelper.createInt(this.index17, this.index18);
        int intValue3 = MathHelper.computeInt(this.index17, this.index18);
        super.guiActionListener.setString(
            this.protectedStringBuilder.createProtectedString(intValue2, intValue3).readString());
      }

      if (intValue == KeyCode.keyNameRegistry8.count
          && this.loaded
          && this.index17 != this.index18) {
        int intValue4 = MathHelper.createInt(this.index17, this.index18);
        int intValue5 = MathHelper.computeInt(this.index17, this.index18);
        super.guiActionListener.setString(
            this.protectedStringBuilder.createProtectedString(intValue4, intValue5).readString());
        this.reset6();
      }

      String text;
      if (intValue == KeyCode.keyNameRegistry7.count
          && !this.ready
          && (text = super.guiActionListener.getString()) != null
          && text.length() != 0) {
        int index182 = MathHelper.createInt(this.index17, this.index18);
        int index183 = MathHelper.computeInt(this.index17, this.index18);
        if (!this.loaded || index182 == index183) {
          index182 = this.index18;
          index183 = this.index18;
        }

        if (index182 == index183 || this.isValid()) {
          int difference =
              this.index21 - (this.protectedStringBuilder.getInt() - (index183 - index182));
          String text2 = text;
          TextFieldComponent textFieldComponent = this;
          ProtectedStringBuilder builder = new ProtectedStringBuilder();
          if (difference > 0) {
            int textIndex = 0;

            while (textIndex < text2.length()) {
              int character;
              int intValue6 = Character.charCount(character = text2.codePointAt(textIndex));
              textIndex += intValue6;
              if (character >= 32
                  && character != 127
                  && (textFieldComponent.abstractFontRenderer == null
                      || (character <= 65535
                          ? textFieldComponent.abstractFontRenderer.matchesChar((char) character)
                          : textFieldComponent.abstractFontRenderer.getInt(character) > 0))) {
                if (builder.getInt() + intValue6 > difference) {
                  break;
                }

                char[] chars = Character.toChars(character);

                for (int charIndex = 0; charIndex < chars.length; charIndex++) {
                  builder.appendChar(chars[charIndex]);
                }
              }
            }
          }

          if (builder.getInt() != 0) {
            ProtectedStringBuilder builder2;
            (builder2 = this.protectedStringBuilder.build()).append(index182, index183);
            if ((!this.ready && this.matchesProtectedStringBui(builder2, index182, builder) ? 1 : 0)
                != 0) {
              this.protectedStringBuilder.append(index182, index183);
              this.protectedStringBuilder.append(index182, builder);
              this.index18 = index182 + builder.getInt();
              this.index17 = this.index18;
              this.loaded = false;
            }
          }
        }
      }
    }

    if (intValue == KeyCode.keyNameRegistry21.count) {
      this.index18 = 0;
      if (ready2) {
        this.loaded = true;
      } else {
        this.index17 = this.index18;
        this.loaded = false;
      }
    }

    if (intValue == KeyCode.keyNameRegistry22.count) {
      this.index18 = this.protectedStringBuilder.getInt();
      if (ready2) {
        this.loaded = true;
      } else {
        this.index17 = this.index18;
        this.loaded = false;
      }
    }

    if (intValue == KeyCode.keyNameRegistry20.count
        || intValue == KeyCode.keyNameRegistry19.count) {
      this.index17 = this.index18;
      this.loaded = false;
    }

    if (intValue == KeyCode.keyNameRegistry17.count) {
      if (this.index18 < this.protectedStringBuilder.getInt()) {
        if (valid) {
          this.index18 = this.findInt(this.createInt(this.protectedStringBuilder, this.index18));
        } else {
          this.index18 = this.fromInt(this.index18);
        }
      }

      if (ready2) {
        this.loaded = true;
      } else {
        this.index17 = this.index18;
      }
    }

    if (intValue == KeyCode.keyNameRegistry18.count) {
      if (this.index18 > 0) {
        if (valid) {
          this.index18 = this.findInt(this.computeInt(this.protectedStringBuilder, this.index18));
        } else {
          this.index18 = this.parseInt(this.index18);
        }
      }

      if (ready2) {
        this.loaded = true;
      } else {
        this.index17 = this.index18;
      }
    }

    if (intValue == KeyCode.keyNameRegistry15.count && this.protectedStringBuilder.getInt() > 0) {
      if (this.loaded && this.index17 != this.index18) {
        this.reset6();
      } else if (this.index18 > 0) {
        int index184 = this.index18;
        int index185;
        if ((index185 =
                    valid
                        ? this.findInt(this.computeInt(this.protectedStringBuilder, this.index18))
                        : this.parseInt(this.index18))
                < index184
            && this.isValid()) {
          if (this.index22 < 0) {
            int intValue7 = index184;
            int count2 = index185;
            TextFieldComponent textFieldComponent2 = this;

            int total;
            for (total = 0;
                count2 < intValue7 && count2 < textFieldComponent2.intArrayList.getSize();
                count2++) {
              total += textFieldComponent2.intArrayList.getInt(count2);
            }

            this.index22 += total;
            if (this.index22 > 0) {
              this.index22 = 0;
            }
          }

          this.protectedStringBuilder.append(index185, index184);
          this.index18 = index185;
        }
      }

      this.index17 = this.index18;
      this.loaded = false;
    }

    if (intValue == KeyCode.keyNameRegistry16.count && this.protectedStringBuilder.getInt() > 0) {
      if (this.loaded && this.index17 != this.index18) {
        this.reset6();
      } else if (this.index18 < this.protectedStringBuilder.getInt()) {
        int index186 = this.index18;
        int intValue8 =
            valid
                ? this.findInt(this.createInt(this.protectedStringBuilder, this.index18))
                : this.fromInt(this.index18);
        if (index186 < intValue8 && this.isValid()) {
          this.protectedStringBuilder.append(index186, intValue8);
        }
      }

      this.index17 = this.index18;
      this.loaded = false;
    }

    this.reset5();
    if (this.index17 == this.index18) {
      this.loaded = false;
    }

    return (byteValue != 0);
  }

  @Override
  public void applyKeyNameRegistry(KeyNameRegistry keyNameRegistry, int intValue, int intValue2) {
    if (this.hovered) {
      this.reset5();
      if (keyNameRegistry != KeyCode.keyNameRegistry13
          && keyNameRegistry != KeyCode.keyNameRegistry24) {
        if (keyNameRegistry == KeyCode.keyNameRegistry20
            || keyNameRegistry == KeyCode.keyNameRegistry17
            || keyNameRegistry == KeyCode.keyNameRegistry18
            || keyNameRegistry == KeyCode.keyNameRegistry19) {
          this.setKeyNameRegistry(keyNameRegistry);
        }

        if (keyNameRegistry != null) {
          ProtectedStringBuilder builder = this.protectedStringBuilder.build();
          boolean flag = this.containsInt(keyNameRegistry.count);
          this.execute2();
          this.reset7();
          if (!builder.equals(this.protectedStringBuilder)) {
            this.setBoolean(true);
            if (!flag && !builder.equals(this.protectedStringBuilder)) {
              while (this.index19 + 1 < this.linkedList.size()) {
                this.linkedList.removeLast();
              }

              this.linkedList.add(
                  new TextFieldSelectionState(
                      this.index17,
                      this.index18,
                      this.loaded,
                      this.protectedStringBuilder.build()));
              if (this.linkedList.size() > this.index20) {
                this.linkedList.removeFirst();
              }

              this.index19 = this.linkedList.size() - 1;
            }
          }

          this.address = 0L;
          this.cancelled = false;
        }
      } else {
        this.dispatch();
      }
    }
  }

  @Override
  public void updateKeyNameRegistry(KeyNameRegistry keyNameRegistry, int intValue, int intValue2) {
    if (this.hovered) {
      ;
    }
  }

  @Override
  public void updateChar(char character, int intValue) {
    this.reset5();
    if (this.hovered) {
      if (character != '\t') {
        ProtectedStringBuilder builder = this.protectedStringBuilder.build();
        if (this.abstractFontRenderer != null && this.abstractFontRenderer.matchesChar(character)) {
          if (this.loaded) {
            this.reset6();
          }

          if (this.protectedStringBuilder.getInt() < this.index21
              && this.matchesProtectedStringBui(
                  this.protectedStringBuilder, this.index18, character)) {
            this.protectedStringBuilder.append(this.index18, character);
            this.index18++;
            this.index17 = this.index18;
          }
        }

        this.execute2();
        this.reset7();
        if (!builder.equals(this.protectedStringBuilder)) {
          this.setBoolean(true);
          if (!builder.equals(this.protectedStringBuilder)) {
            while (this.index19 + 1 < this.linkedList.size()) {
              this.linkedList.removeLast();
            }

            this.linkedList.add(
                new TextFieldSelectionState(
                    this.index17, this.index18, this.loaded, this.protectedStringBuilder.build()));
            if (this.linkedList.size() > this.index20) {
              this.linkedList.removeFirst();
            }

            this.index19 = this.linkedList.size() - 1;
          }
        }

        this.address = 0L;
        this.cancelled = false;
      }
    }
  }

  @Override
  public void applyChar(char character, int intValue) {
    this.reset5();
    if (this.hovered) {
      if (character != '\t') {
        if (intValue != KeyCode.keyNameRegistry13.count
            && intValue != KeyCode.keyNameRegistry24.count) {
          if (intValue == KeyCode.keyNameRegistry20.count
              || intValue == KeyCode.keyNameRegistry17.count
              || intValue == KeyCode.keyNameRegistry18.count
              || intValue == KeyCode.keyNameRegistry19.count) {
            this.setKeyNameRegistry(KeyCode.findKeyNameRegistry(intValue));
          }

          ProtectedStringBuilder builder = this.protectedStringBuilder.build();
          if (this.abstractFontRenderer != null
              && this.abstractFontRenderer.matchesChar(character)
              && character != 0) {
            if (this.loaded) {
              this.reset6();
            }

            if (this.protectedStringBuilder.getInt() < this.index21
                && this.matchesProtectedStringBui(
                    this.protectedStringBuilder, this.index18, character)) {
              this.protectedStringBuilder.append(this.index18, character);
              this.index18++;
              this.index17 = this.index18;
            }
          }

          boolean flag = this.containsInt(intValue);
          this.execute2();
          this.reset7();
          if (!builder.equals(this.protectedStringBuilder)) {
            this.setBoolean(true);
            if (!flag && !builder.equals(this.protectedStringBuilder)) {
              while (this.index19 + 1 < this.linkedList.size()) {
                this.linkedList.removeLast();
              }

              this.linkedList.add(
                  new TextFieldSelectionState(
                      this.index17,
                      this.index18,
                      this.loaded,
                      this.protectedStringBuilder.build()));
              if (this.linkedList.size() > this.index20) {
                this.linkedList.removeFirst();
              }

              this.index19 = this.linkedList.size() - 1;
            }
          }

          this.address = 0L;
          this.cancelled = false;
        } else {
          this.dispatch();
        }
      }
    }
  }

  private void reset7() {
    int index222 = super.button - super.color;
    int intValue;
    int intValue2;
    if ((intValue2 = (intValue = this.getInt(this.index18)) + this.index22) > index222) {
      this.index22 = index222 - intValue;
    } else if (intValue2 < 0) {
      this.index22 -= intValue2;
    }

    if ((index222 = index222 - this.getInt()) > 0) {
      index222 = 0;
    }

    if (this.index22 < index222) {
      this.index22 = index222;
    }
  }

  private int getInt() {
    if (this.abstractFontRenderer == null) {
      return 0;
    } else {
      int total = 0;
      int total2 = 0;

      while (total2 < this.protectedStringBuilder.getInt()) {
        int intValue = createInt((ProtectedCharSequence) this.protectedStringBuilder, total2);
        if (this.glyph != 0) {
          total += this.abstractFontRenderer.getInt(this.glyph);
        } else {
          total += this.abstractFontRenderer.getInt(intValue);
        }

        total2 += ProtectedString.findInt(intValue);
      }

      return total;
    }
  }

  private void execute2() {
    this.intArrayList.update();
    if (this.abstractFontRenderer != null) {
      int total = 0;

      while (total < this.protectedStringBuilder.getInt()) {
        int intValue;
        int intValue2 =
            ProtectedString.findInt(
                intValue = createInt((ProtectedCharSequence) this.protectedStringBuilder, total));
        if (this.glyph != 0) {
          this.intArrayList.setInt(this.abstractFontRenderer.getInt(this.glyph));
        } else {
          this.intArrayList.setInt(this.abstractFontRenderer.getInt(intValue));
        }

        if (intValue2 == 2) {
          this.intArrayList.setInt(0);
        }

        total += intValue2;
      }
    }
  }

  @Override
  public void applyFloat(float speed2, float range2, float floatValue, float floatValue2) {
    this.speed = speed2;
    this.range = range2;
  }

  @Override
  public void applyFloat(float speed2, float range2) {
    this.handle = GuiComponent.getLong();
    this.speed = speed2;
    this.range = range2;
    this.initialized = true;
    super.applyFloat(speed2, range2);
  }

  @Override
  public void execute() {
    this.initialized = false;
  }

  public final void setProtectedCharSeque(ProtectedCharSequence protectedCharSeque) {
    this.protectedStringBuilder.append(0, this.protectedStringBuilder.getInt());
    this.protectedStringBuilder.appendProtectedCharSeque(protectedCharSeque);
    this.loaded = false;
    this.index18 = this.protectedStringBuilder.getInt();
    this.index17 = this.index18;
    this.execute2();
    this.reset7();
  }

  public final void applyProtectedCharSeque(ProtectedCharSequence text, boolean flag) {
    if (!this.protectedStringBuilder.matchesProtectedCharSeque(text)) {
      this.protectedStringBuilder.build();
      this.setProtectedCharSeque(text);
      this.setBoolean(flag);
    }
  }

  public final void applyProtectedCharSeque(ProtectedCharSequence text) {
    this.applyProtectedCharSeque(text, false);
  }

  @Override
  public ProtectedCharSequence getProtectedCharSequence() {
    return this.protectedStringBuilder;
  }

  public final ProtectedString getProtectedString() {
    return this.protectedStringBuilder.getProtectedString();
  }

  private int createInt(ProtectedStringBuilder builder, int count2) {
    if (count2 < 0) {
      count2 = 0;
    }

    if (count2 >= builder.getInt()) {
      return builder.getInt();
    } else {
      char character;
      int intValue =
          !Character.isLetter(character = builder.getChar(count2)) && !Character.isDigit(character)
              ? 0
              : 1;
      int intValue2 =
          !Character.isLetter(character)
                  && !Character.isDigit(character)
                  && !Character.isWhitespace(character)
              ? 1
              : 0;
      boolean whitespace = Character.isWhitespace(character);
      count2++;

      while (count2 < builder.getInt()) {
        character = builder.getChar(count2);
        if (intValue != 0) {
          if (Character.isWhitespace(character)) {
            for (int index23 = count2; index23 < builder.getInt(); index23++) {
              if (!Character.isWhitespace(character = builder.getChar(index23))) {
                return index23;
              }
            }
          }

          if (!Character.isLetter(character) && !Character.isDigit(character)) {
            return count2;
          }
        }

        if (whitespace && !Character.isWhitespace(character)) {
          return count2;
        }

        if (intValue2 != 0 && (Character.isLetter(character) || Character.isDigit(character))) {
          return count2;
        }

        count2++;
      }

      return builder.getInt();
    }
  }

  private int computeInt(ProtectedStringBuilder builder, int total) {
    if (total > builder.getInt()) {
      total = builder.getInt();
    }

    if (total <= 0) {
      return 0;
    } else {
      char character;
      int intValue =
          !Character.isLetter(character = builder.getChar(total - 1))
                  && !Character.isDigit(character)
              ? 0
              : 1;
      int intValue2 =
          !Character.isLetter(character)
                  && !Character.isDigit(character)
                  && !Character.isWhitespace(character)
              ? 1
              : 0;
      boolean whitespace = Character.isWhitespace(character);

      do {
        total += -1;
        if (total < 0) {
          return 0;
        }

        character = builder.getChar(total);
        if (intValue != 0) {
          if (Character.isWhitespace(character)) {
            for (int index23 = total; index23 >= 0; index23 += -1) {
              if (!Character.isWhitespace(character = builder.getChar(index23))) {
                return index23 + 1;
              }
            }
          }

          if (!Character.isLetter(character) && !Character.isDigit(character)) {
            return total + 1;
          }
        }

        if (whitespace && !Character.isWhitespace(character)) {
          return total + 1;
        }
      } while (intValue2 == 0 || !Character.isLetter(character) && !Character.isDigit(character));

      return total + 1;
    }
  }

  @Override
  public void applyFloat(float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {
    this.reset5();
    int color2 = super.color;
    int button2 = super.button;
    float floatValue3 = this.getInt();
    this.index18 = this.getInt(floatValue - this.createFloat(color2, button2, floatValue3));
    if (this.readGuiActionListener().isReady()) {
      this.loaded = true;
    } else {
      this.index17 = this.index18;
      this.loaded = false;
    }

    this.address = 0L;
    this.cancelled = false;
  }

  @Override
  public void writeFloat(float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {
    this.loaded = true;
  }

  @Override
  public void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      KeyNameRegistry keyNameRegistry) {
    if (keyNameRegistry == KeyCode.keyNameRegistry33) {
      this.reset5();
      int difference = super.button - super.color;
      int color2 = super.color;
      int button2 = super.button;
      float floatValue5 = this.getInt();
      this.index18 = this.getInt(floatValue - this.createFloat(color2, button2, floatValue5));
      int intValue;
      int intValue2;
      if ((intValue2 = (intValue = this.getInt(this.index18)) + this.index22) > difference) {
        this.index22 = difference - intValue;
        return;
      }

      if (intValue2 < 0) {
        this.index22 -= intValue2;
      }
    }
  }

  private int getInt(float floatValue) {
    float sum = super.color + this.index22;

    for (int index23 = 0; index23 < this.intArrayList.getSize(); index23++) {
      float sum2 = sum + this.intArrayList.getInt(index23);
      if (floatValue >= sum && floatValue <= sum2) {
        sum = floatValue - sum;
        floatValue = sum2 - floatValue;
        if (sum < floatValue) {
          return this.findInt(index23);
        }

        return this.findInt(index23 + 1);
      }

      sum = sum2;
    }

    return floatValue > sum ? this.protectedStringBuilder.getInt() : 0;
  }

  public final void reset8() {
    this.kind = 1;
  }

  @Override
  public void setGuiActionListener(GuiActionListener guiActionListener2) {
    super.setGuiActionListener(guiActionListener2);
    this.execute2();
    this.reset7();
  }

  @Override
  public void onUpdate() {
    this.execute2();
    this.reset7();
  }

  private ProtectedCharSequence getProtectedCharSeque() {
    ProtectedCharSequence protectedCharSequence = this.getProtectedCharSequence();
    if (this.glyph == 0) {
      return protectedCharSequence;
    } else {
      if (this.protectedStringBuilder2 == null) {
        this.protectedStringBuilder2 = new ProtectedStringBuilder();
      }

      int count2 = 0;

      for (int index23 = 0; index23 < protectedCharSequence.getInt(); count2++) {
        index23 += ProtectedString.findInt(createInt(protectedCharSequence, index23));
      }

      if (this.protectedStringBuilder2.getInt() != count2
          || this.protectedStringBuilder2.getInt() > 0
              && this.protectedStringBuilder2.getChar(0) != this.glyph) {
        this.protectedStringBuilder2.append(0, this.protectedStringBuilder2.getInt());

        for (int index24 = 0; index24 < count2; index24++) {
          this.protectedStringBuilder2.appendChar(this.glyph);
        }
      }

      return this.protectedStringBuilder2;
    }
  }

  @Override
  public void setVisible(boolean visible2) {
    this.ready = !(visible2);
    super.setVisible(visible2);
  }

  @Override
  public boolean isSupported() {
    return true;
  }

  public final void applyClickGuiTheme(ClickGuiTheme clickGuiTheme32) {
    this.clickGuiTheme3 = clickGuiTheme32;
    this.clickGuiTheme4 = clickGuiTheme32.append();
  }

  @Override
  public void setAbstractFontRender(AbstractFontRenderer abstractFontRenderer2) {
    this.abstractFontRenderer = abstractFontRenderer2;
    this.execute2();
    this.reset7();
  }

  @Override
  public void execute5() {
    this.execute2();
    this.reset7();
  }

  @Override
  public AbstractFontRenderer getAbstractFontRenderer() {
    return this.abstractFontRenderer;
  }

  @Override
  public void refresh() {}

  @Override
  public ComponentStyle getComponentStyle() {
    return this.componentStyle;
  }

  @Override
  public void tick() {
    this.componentStyle = null;
  }

  @Override
  public float getFloat() {
    return super.getX();
  }

  @Override
  public float readFloat() {
    return super.getY();
  }

  @Override
  public float buildFloat() {
    return super.getZ2();
  }

  @Override
  public void setDialogModalOverlay(DialogModalOverlay dialogModalOverlay2) {
    super.setDialogModalOverlay(dialogModalOverlay2);
  }

  @Override
  public float createFloat() {
    return super.getWidth();
  }
}
