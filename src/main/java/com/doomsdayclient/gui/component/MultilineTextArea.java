package com.doomsdayclient.gui.component;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.module.render.terminal.TerminalInputFieldEntry;
import com.doomsdayclient.module.render.terminal.TerminalKeyListenerEntry;
import com.doomsdayclient.render.font.AbstractFontRenderer;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.collections.IntArrayList;
import com.doomsdayclient.util.math.MathHelper;
import java.util.LinkedList;

public final class MultilineTextArea extends GuiComponent
    implements TextInputChangeListener, HoverableComponent {
  private ColorHexInputActionEntryAdapter colorHexInputActionEntryAd;
  private TerminalInputFieldEntry terminalInputFieldEntry;
  private TerminalKeyListenerEntry terminalKeyListenerEntry;
  private boolean initialized;
  private boolean running;
  private int index17;
  private int index18;
  private int index19;
  private LinkedList linkedList = new LinkedList();
  private int index20 = 256;
  private boolean loaded;
  private ProtectedStringBuilder protectedStringBuilder = new ProtectedStringBuilder();
  private FastArrayList fastArrayList = new FastArrayList();
  private IntArrayList intArrayList = new IntArrayList();
  private IntArrayList intArrayList2 = new IntArrayList();
  private long address;
  private boolean ready;
  private int index21 = Integer.MAX_VALUE;
  private AbstractFontRenderer abstractFontRenderer;
  private int index22 = 0;
  private boolean cancelled;

  private static int createInt(ProtectedCharSequence text, int intValue) {
    char character;
    char character2;
    return Character.isHighSurrogate(character = text.getChar(intValue))
            && intValue + 1 < text.getInt()
            && Character.isLowSurrogate(character2 = text.getChar(intValue + 1))
        ? Character.toCodePoint(character, character2)
        : character;
  }

  private int getInt(int intValue) {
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

  private int findInt(int intValue) {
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

  private int fromInt(int intValue) {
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
    this.index17 = this.getInt(this.index17);
    this.index18 = this.getInt(this.index18);
  }

  private boolean supportsInt(int index192) {
    if (index192 >= 0 && index192 < this.linkedList.size()) {
      TextAreaScrollState textAreaScrollState;
      if ((textAreaScrollState = (TextAreaScrollState) this.linkedList.get(index192))
              .protectedStringBuilder.getInt()
          > this.index21) {
        return false;
      } else {
        if (!this.protectedStringBuilder.matchesProtectedCharSeque(
            textAreaScrollState.protectedStringBuilder)) {
          if (this.protectedStringBuilder.getInt() > 0) {
            this.protectedStringBuilder.getInt();
          }

          if (textAreaScrollState.protectedStringBuilder.getInt() > 0) {
            new ProtectedStringBuilder();
          }
        }

        this.index19 = index192;
        this.protectedStringBuilder.append(0, this.protectedStringBuilder.getInt());
        this.protectedStringBuilder.setProtectedStringBui(
            textAreaScrollState.protectedStringBuilder);
        this.loaded = textAreaScrollState.enabled;
        this.index17 = textAreaScrollState.index;
        this.index18 = textAreaScrollState.count;
        return true;
      }
    } else {
      return false;
    }
  }

  public MultilineTextArea() {
    this.linkedList.add(new TextAreaScrollState(0, 0, false, new ProtectedStringBuilder()));
    this.setAccountStatusHeade(new AccountStatusHeader(ClickGuiTheme.CLICK_GUI_THEME9));
  }

  @Override
  public final void setUiRenderHelper(UiRenderHelper uiRenderHelper) {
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
    if (this.abstractFontRenderer != null) {
      int sum = super.color + this.index22;
      int total = super.keyCode - 1;
      int total2 = total;
      int intValue = total;
      int intValue2 =
          this.isActive3()
              ? ClickGuiTheme.CLICK_GUI_THEME.getInt7()
              : ClickGuiTheme.CLICK_GUI_THEME5.getInt7();
      int intValue3 = this.abstractFontRenderer.getInt(' ');
      int intValue4 = this.abstractFontRenderer.getInt();

      for (int index23 = 0; index23 < this.fastArrayList.getIndex(); index23++) {
        ProtectedCharSequence text = (ProtectedCharSequence) this.fastArrayList.getObject(index23);
        uiRenderHelper.applyAbstractFontRender(
            this.abstractFontRenderer, text, sum, total, intValue2);
        total += this.abstractFontRenderer.getInt();
      }

      if (this.cancelled) {
        this.reset5();
        int intValue5 = this.parseInt(this.index17);
        int color2 = this.parseInt(this.index18);
        int sum2 = sum + intValue5;
        int sum3 = sum + color2;
        total2 = (int) (total2 + this.getFloat(this.index17));
        intValue = (int) (intValue + this.getFloat(this.index18));
        if (this.loaded
            && this.protectedStringBuilder.getInt() > 0
            && this.fastArrayList.getIndex() > 0) {
          if (this.fastArrayList.getIndex() == 1) {
            if (sum2 > sum3) {
              sum = sum3;
              total = sum2;
            } else {
              sum = sum2;
              total = sum3;
            }

            uiRenderHelper.applyInt(sum, total2, total, total2 + intValue4, 1727987712);
          } else {
            if (this.index17 < this.index18) {
              sum = sum2;
              intValue2 = total2;
              total = sum3;
              sum2 = intValue;
            } else {
              sum = sum3;
              intValue2 = intValue;
              total = sum2;
              sum2 = total2;
            }

            total2 = intValue2;

            do {
              if ((intValue5 = (total2 + intValue4 / 2 - super.keyCode) / intValue4) < 0) {
                intValue5 = 0;
              } else if (intValue5 >= this.fastArrayList.getIndex()) {
                intValue5 = this.fastArrayList.getIndex() - 1;
              }

              if (MathHelper.getInt(total2 - intValue2) < 0.15F) {
                color2 = sum;
              } else {
                color2 = super.color;
              }

              if (MathHelper.getInt(total2 - sum2) < 0.15F) {
                intValue5 = total;
              } else {
                ProtectedString text2 = (ProtectedString) this.fastArrayList.getObject(intValue5);
                intValue5 =
                    intValue5 < this.intArrayList.getSize()
                        ? this.intArrayList.getInt(intValue5)
                        : 0;
                if (text2.getInt() > 0 && text2.getChar(text2.getInt() - 1) == '\n') {
                  intValue5 = color2 + super.color - color2 + intValue5 + intValue3;
                } else {
                  intValue5 = color2 + super.color - color2 + intValue5;
                }
              }

              uiRenderHelper.applyInt(color2, total2, intValue5, total2 + intValue4, 1727987712);
            } while ((total2 += intValue4) <= sum2);
          }
        }

        if (DoomsDay.getLong() - this.address > 500L) {
          this.ready = !(this.ready);
          this.address = DoomsDay.getLong();
        }

        if (this.ready) {
          sum = intValue4;
          if (intValue4 > this.computeInt()) {
            sum = this.computeInt();
          }

          uiRenderHelper.applyInt(sum3, intValue, sum3 + 1, intValue + sum, -1);
        }
      }
    }

    super.setUiRenderHelper(uiRenderHelper);
  }

  @Override
  public final boolean isActive() {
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

    return false;
  }

  private int parseInt(int intValue) {
    int total = 0;
    int count2 = 0;

    for (int index23 = 0; index23 < this.fastArrayList.getIndex(); index23++) {
      for (int index24 = 0;
          index24 < ((ProtectedString) this.fastArrayList.getObject(index23)).getInt();
          index24++) {
        if (count2 == intValue) {
          return total;
        }

        if (count2 < this.intArrayList2.getSize()) {
          total += this.intArrayList2.getInt(count2);
        }

        count2++;
      }

      if (index23 < this.fastArrayList.getIndex() - 1) {
        total = 0;
      }
    }

    return total;
  }

  private float getFloat(int intValue) {
    float total = 0.0F;
    int count2 = 0;
    if (this.fastArrayList.getIndex() == 1) {
      return 0.0F;
    } else {
      for (int index23 = 0; index23 < this.fastArrayList.getIndex(); index23++) {
        for (int index24 = 0;
            index24 < ((ProtectedString) this.fastArrayList.getObject(index23)).getInt();
            index24++) {
          if (count2 == intValue) {
            return total;
          }

          count2++;
        }

        if (index23 < this.fastArrayList.getIndex() - 1) {
          AbstractFontRenderer abstractFontRenderer2 = this.abstractFontRenderer;
          ProtectedCharSequence text =
              (ProtectedCharSequence) this.fastArrayList.getObject(index23);
          total += abstractFontRenderer2.getInt();
        }
      }

      return total;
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

    if (index172 != index182) {
      this.protectedStringBuilder.append(index172, index182);
      this.loaded = false;
      if (this.index17 > this.index18) {
        this.index17 = this.index18;
        return;
      }

      this.index18 = this.index17;
    }
  }

  private void dispatch() {
    int total = 0;
    this.fastArrayList.update();
    this.intArrayList.update();

    int intValue;
    do {
      if ((intValue = this.protectedStringBuilder.createInt("\n", total)) == -1) {
        this.fastArrayList.matchesObject(
            this.protectedStringBuilder.createProtectedString(
                total, this.protectedStringBuilder.getInt()));
      } else {
        this.fastArrayList.matchesObject(
            this.protectedStringBuilder.createProtectedString(total, intValue + 1));
        total = intValue + 1;
      }
    } while (intValue >= 0);

    for (int index23 = 0; index23 < this.fastArrayList.getIndex(); index23++) {
      total = 0;
      ProtectedString text = (ProtectedString) this.fastArrayList.getObject(index23);
      int total2 = 0;

      while (this.abstractFontRenderer != null && total2 < text.getInt()) {
        int intValue2 = createInt(text, total2);
        total += this.abstractFontRenderer.getInt(intValue2);
        total2 += ProtectedString.findInt(intValue2);
      }

      this.intArrayList.setInt(total);
    }
  }

  @Override
  public final void execute4() {
    this.cancelled = true;
  }

  @Override
  public final void setGuiComponent(GuiComponent guiComponent) {
    this.cancelled = false;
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
          if (!((TextAreaScrollState) this.linkedList.get(linkedListIndex))
                  .protectedStringBuilder.matchesProtectedCharSeque(this.protectedStringBuilder)
              && this.supportsInt(linkedListIndex)) {
            byteValue = 1;
            break;
          }
        }
      }

      if (intValue == KeyCode.keyNameRegistry10.count) {
        for (int index23 = this.index19 - 1; index23 >= 0; index23 += -1) {
          if (!((TextAreaScrollState) this.linkedList.get(index23))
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
          && (text = super.guiActionListener.getString()) != null
          && text.length() != 0) {
        int index182 = MathHelper.createInt(this.index17, this.index18);
        int index183 = MathHelper.computeInt(this.index17, this.index18);
        if (!this.loaded || index182 == index183) {
          index182 = this.index18;
          index183 = this.index18;
        }

        if (index182 != index183) {
          ;
        }

        int difference =
            this.index21 - (this.protectedStringBuilder.getInt() - (index183 - index182));
        String text2 = text;
        MultilineTextArea multilineTextArea = this;
        ProtectedStringBuilder builder = new ProtectedStringBuilder();
        if (difference > 0) {
          int textIndex = 0;

          while (textIndex < text2.length()) {
            int character = text2.codePointAt(textIndex);
            int intValue6 = Character.charCount(character);
            textIndex += intValue6;
            if (character == '\r') {
              if (textIndex < text2.length() && text2.charAt(textIndex) == '\n') {
                continue;
              }
              character = '\n';
            }
            if (character == '\n'
                || character >= 32
                    && character != 127
                    && (multilineTextArea.abstractFontRenderer == null
                        || (character <= 65535
                            ? multilineTextArea.abstractFontRenderer.matchesChar((char) character)
                            : multilineTextArea.abstractFontRenderer.getInt(character) > 0))) {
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
          this.protectedStringBuilder.build().append(index182, index183);
          this.protectedStringBuilder.append(index182, index183);
          this.protectedStringBuilder.append(index182, builder);
          this.index18 = index182 + builder.getInt();
          this.index17 = this.index18;
          this.loaded = false;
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
          this.index18 = this.getInt(this.createInt(this.protectedStringBuilder, this.index18));
        } else {
          this.index18 = this.findInt(this.index18);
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
          this.index18 = this.getInt(this.computeInt(this.protectedStringBuilder, this.index18));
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

    if (intValue == KeyCode.keyNameRegistry15.count && this.protectedStringBuilder.getInt() > 0) {
      if (this.loaded && this.index17 != this.index18) {
        this.reset6();
      } else if (this.index18 > 0) {
        int index184 = this.index18;
        int index185;
        if ((index185 =
                valid
                    ? this.getInt(this.computeInt(this.protectedStringBuilder, this.index18))
                    : this.fromInt(this.index18))
            < index184) {
          if (this.index22 < 0) {
            int intValue7 = index184;
            int count2 = index185;
            MultilineTextArea multilineTextArea2 = this;

            int total;
            for (total = 0;
                count2 < intValue7 && count2 < multilineTextArea2.intArrayList2.getSize();
                count2++) {
              total += multilineTextArea2.intArrayList2.getInt(count2);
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
                ? this.getInt(this.createInt(this.protectedStringBuilder, this.index18))
                : this.findInt(this.index18);
        if (index186 < intValue8) {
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
  public final void applyKeyNameRegistry(
      KeyNameRegistry keyNameRegistry, int intValue, int intValue2) {
    if (this.cancelled) {
      this.reset5();
      if (keyNameRegistry != KeyCode.keyNameRegistry13
          && keyNameRegistry != KeyCode.keyNameRegistry24) {
        if (keyNameRegistry == KeyCode.keyNameRegistry20
            || keyNameRegistry == KeyCode.keyNameRegistry17
            || keyNameRegistry == KeyCode.keyNameRegistry18
            || keyNameRegistry == KeyCode.keyNameRegistry19) {
          ;
        }

        if (keyNameRegistry != null) {
          ProtectedStringBuilder builder = this.protectedStringBuilder.build();
          boolean flag = this.containsInt(keyNameRegistry.count);
          this.execute2();
          this.reset7();
          if (!builder.equals(this.protectedStringBuilder)) {
            this.dispatch();
            if (!flag && !builder.equals(this.protectedStringBuilder)) {
              while (this.index19 + 1 < this.linkedList.size()) {
                this.linkedList.removeLast();
              }

              this.linkedList.add(
                  new TextAreaScrollState(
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
          this.ready = false;
        }
      } else {
        this.updateChar('\n', intValue);
      }
    }
  }

  @Override
  public final void updateKeyNameRegistry(
      KeyNameRegistry keyNameRegistry, int intValue, int intValue2) {
    if (this.cancelled) {
      ;
    }
  }

  @Override
  public final void updateChar(char character, int intValue) {
    this.reset5();
    if (this.cancelled) {
      ProtectedStringBuilder builder = this.protectedStringBuilder.build();
      if (this.abstractFontRenderer != null && this.abstractFontRenderer.matchesChar(character)) {
        if (this.loaded) {
          this.reset6();
        }

        if (this.protectedStringBuilder.getInt() < this.index21) {
          ProtectedString.getProtectedString(character);
          this.protectedStringBuilder.append(this.index18, character);
          this.index18++;
          this.index17 = this.index18;
        }
      }

      this.execute2();
      this.reset7();
      if (!builder.equals(this.protectedStringBuilder)) {
        this.dispatch();
        if (!builder.equals(this.protectedStringBuilder)) {
          while (this.index19 + 1 < this.linkedList.size()) {
            this.linkedList.removeLast();
          }

          this.linkedList.add(
              new TextAreaScrollState(
                  this.index17, this.index18, this.loaded, this.protectedStringBuilder.build()));
          if (this.linkedList.size() > this.index20) {
            this.linkedList.removeFirst();
          }

          this.index19 = this.linkedList.size() - 1;
        }
      }

      this.address = 0L;
      this.ready = false;
    }
  }

  @Override
  public final void applyChar(char character, int intValue) {
    this.reset5();
    if (this.cancelled) {
      if (intValue == KeyCode.keyNameRegistry13.count
          || intValue == KeyCode.keyNameRegistry24.count) {
        character = '\n';
      }

      if (intValue == KeyCode.keyNameRegistry20.count
          || intValue == KeyCode.keyNameRegistry17.count
          || intValue == KeyCode.keyNameRegistry18.count
          || intValue == KeyCode.keyNameRegistry19.count) {
        KeyCode.findKeyNameRegistry(intValue);
      }

      ProtectedStringBuilder builder = this.protectedStringBuilder.build();
      if (this.abstractFontRenderer != null
          && (this.abstractFontRenderer.matchesChar(character)
              || Character.isWhitespace(character))) {
        if (this.loaded) {
          this.reset6();
        }

        if (this.protectedStringBuilder.getInt() < this.index21) {
          ProtectedString.getProtectedString(character);
          this.protectedStringBuilder.append(this.index18, character);
          this.index18++;
          this.index17 = this.index18;
        }
      }

      boolean flag = this.containsInt(intValue);
      this.execute2();
      this.reset7();
      if (!builder.equals(this.protectedStringBuilder)) {
        this.dispatch();
        if (!flag && !builder.equals(this.protectedStringBuilder)) {
          while (this.index19 + 1 < this.linkedList.size()) {
            this.linkedList.removeLast();
          }

          this.linkedList.add(
              new TextAreaScrollState(
                  this.index17, this.index18, this.loaded, this.protectedStringBuilder.build()));
          if (this.linkedList.size() > this.index20) {
            this.linkedList.removeFirst();
          }

          this.index19 = this.linkedList.size() - 1;
        }
      }

      this.address = 0L;
      this.ready = false;
    }
  }

  private void reset7() {
    int index222;
    int intValue;
    if ((intValue = (index222 = this.parseInt(this.index18)) + this.index22) > this.createInt()) {
      this.index22 = this.createInt() - index222;
    } else if (intValue < 0) {
      this.index22 -= intValue;
    }

    if ((index222 = this.createInt() - this.getInt()) > 0) {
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
        total += this.abstractFontRenderer.getInt(intValue);
        total2 += ProtectedString.findInt(intValue);
      }

      return total;
    }
  }

  private void execute2() {
    this.intArrayList2.update();
    if (this.abstractFontRenderer != null) {
      int total = 0;

      while (total < this.protectedStringBuilder.getInt()) {
        int intValue;
        int intValue2 =
            ProtectedString.findInt(
                intValue = createInt((ProtectedCharSequence) this.protectedStringBuilder, total));
        this.intArrayList2.setInt(this.abstractFontRenderer.getInt(intValue));
        if (intValue2 == 2) {
          this.intArrayList2.setInt(0);
        }

        total += intValue2;
      }
    }
  }

  @Override
  public final void applyFloat(float floatValue, float floatValue2) {
    this.initialized = true;
  }

  @Override
  public final void execute() {
    this.initialized = false;
  }

  @Override
  public final ProtectedCharSequence getProtectedCharSequence() {
    return this.protectedStringBuilder;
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
  public final void applyFloat(
      float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {
    this.reset5();
    this.index18 = this.getInt(this.createInt(floatValue, floatValue2));
    if (this.readGuiActionListener().isReady()) {
      this.loaded = true;
    } else {
      this.index17 = this.index18;
      this.loaded = false;
    }

    this.address = 0L;
    this.ready = false;
  }

  @Override
  public final void writeFloat(
      float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {
    this.loaded = true;
  }

  @Override
  public final void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      KeyNameRegistry keyNameRegistry) {
    if (keyNameRegistry == KeyCode.keyNameRegistry33) {
      this.reset5();
      this.index18 = this.getInt(this.createInt(floatValue, floatValue2));
      int intValue;
      int intValue2;
      if ((intValue2 = (intValue = this.parseInt(this.index18)) + this.index22)
          > this.createInt()) {
        this.index22 = this.createInt() - intValue;
        return;
      }

      if (intValue2 < 0) {
        this.index22 -= intValue2;
      }
    }
  }

  private int createInt(float floatValue, float floatValue2) {
    if (this.abstractFontRenderer == null) {
      return this.protectedStringBuilder.getInt();
    } else {
      float floatValue3 = this.abstractFontRenderer.getInt();
      int count2;
      if ((count2 = (int) ((floatValue2 - super.keyCode) / floatValue3)) < 0) {
        return 0;
      } else if (count2 >= this.fastArrayList.getIndex()) {
        return this.protectedStringBuilder.getInt();
      } else {
        floatValue3 = super.color + this.index22;
        int total = 0;

        for (int index23 = 0; index23 < count2; index23++) {
          total += ((ProtectedString) this.fastArrayList.getObject(index23)).getInt();
        }

        ProtectedString text = (ProtectedString) this.fastArrayList.getObject(count2);
        int total2 = 0;

        while (total2 < text.getInt()) {
          int intValue;
          int intValue2 = ProtectedString.findInt(intValue = createInt(text, total2));
          float sum = floatValue3 + this.abstractFontRenderer.getInt(intValue);
          if (floatValue >= floatValue3 && floatValue <= sum) {
            floatValue3 = floatValue - floatValue3;
            floatValue = sum - floatValue;
            if (floatValue3 < floatValue) {
              return total + total2;
            }

            return total + total2 + intValue2;
          }

          floatValue3 = sum;
          total2 += intValue2;
        }

        if (!(floatValue > floatValue3)) {
          return total;
        } else {
          return text.getInt() > 0 && text.getChar(text.getInt() - 1) == 10
              ? total + text.getInt() - 1
              : total + text.getInt();
        }
      }
    }
  }

  @Override
  public final void setGuiActionListener(GuiActionListener guiActionListener2) {
    super.setGuiActionListener(guiActionListener2);
    this.execute2();
    this.reset7();
  }

  @Override
  public final void onUpdate() {
    this.execute2();
    this.reset7();
  }

  @Override
  public final void setAbstractFontRender(AbstractFontRenderer abstractFontRenderer2) {
    this.abstractFontRenderer = abstractFontRenderer2;
    this.execute2();
    this.reset7();
  }

  @Override
  public final AbstractFontRenderer getAbstractFontRenderer() {
    return this.abstractFontRenderer;
  }

  @Override
  public final void refresh() {}
}
