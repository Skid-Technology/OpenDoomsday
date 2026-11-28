package com.doomsdayclient.gui.component;

import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.render.UiRenderHelperEntry;
import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.render.GlStateGuard1_15;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.render.font.AbstractFontRenderer;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.math.MathHelper;
import org.lwjgl.opengl.GL11;

public final class ColorPickerDialogComponent extends FlexPanelContainer
    implements HoverableComponent {
  private static int index17 = 1;
  private int index18;
  public int index19;
  public int index20;
  public int index21;
  public int index22 = 255;
  public float speed;
  public float range;
  public float distance;
  private int index23;
  private int index24;
  private int index25;
  private int index26;
  private int index27;
  private int index28;
  private int index29;
  private int index30;
  private int index31;
  private int index32;
  private int index33;
  private int index34;
  private float factor = 6.0F;
  private int index35;
  private int index36 = 4;
  private float progress = 6.0F;
  private int index37;
  private float opacity = 65.0F;
  private int index38;
  private AbstractFontRenderer abstractFontRenderer;
  private ClickGuiTheme clickGuiTheme2 = ClickGuiTheme.CLICK_GUI_THEME;
  private ListItemComponent listItemComponent;
  private ListItemComponent listItemComponent2;
  private ListItemComponent listItemComponent3;
  private ListItemComponent listItemComponent4;
  public HexColorFormatter hexColorFormatter;
  public HexColorFormatter hexColorFormatter2;
  public HexColorFormatter hexColorFormatter3;
  public HexColorFormatter hexColorFormatter4;
  private boolean ready;
  public ColorHexInputActionEntry colorHexInputActionEntry;
  public ColorSwatchButton colorSwatchButton;
  private ColorHexInputAction colorHexInputAction = new ColorHexInputAction(this);
  private boolean cancelled;
  private boolean dirty;
  private boolean focused;

  public ColorPickerDialogComponent() {}

  @Override
  public final void setGuiComponent(GuiComponent guiComponent) {}

  public ColorPickerDialogComponent(float floatValue, float floatValue2) {
    this.updateFloat(0.0F, 0.0F, floatValue, floatValue2);
    this.listItemComponent = new ListItemComponent();
    this.listItemComponent.setProtectedCharSeque(StringTable.STR_R4);
    this.listItemComponent.setInt(8);
    this.matchesGuiComponent(this.listItemComponent);
    this.hexColorFormatter = new HexColorFormatter();
    this.hexColorFormatter.reset9();
    this.hexColorFormatter.reset10();
    this.hexColorFormatter.applyProtectedCharSeque(StringTable.STR_02);
    this.hexColorFormatter.setInt(8);
    this.hexColorFormatter.colorHexInputActionEntryAd = this.colorHexInputAction;
    this.matchesGuiComponent(this.hexColorFormatter);
    this.listItemComponent2 = new ListItemComponent();
    this.listItemComponent2.setProtectedCharSeque(StringTable.STR_G2);
    this.listItemComponent2.setInt(8);
    this.matchesGuiComponent(this.listItemComponent2);
    this.hexColorFormatter2 = new HexColorFormatter();
    this.hexColorFormatter2.reset9();
    this.hexColorFormatter2.reset10();
    this.hexColorFormatter2.applyProtectedCharSeque(StringTable.STR_02);
    this.hexColorFormatter2.setInt(8);
    this.hexColorFormatter2.colorHexInputActionEntryAd = this.colorHexInputAction;
    this.matchesGuiComponent(this.hexColorFormatter2);
    this.listItemComponent3 = new ListItemComponent();
    this.listItemComponent3.setProtectedCharSeque(StringTable.STR_B3);
    this.listItemComponent3.setInt(8);
    this.matchesGuiComponent(this.listItemComponent3);
    this.hexColorFormatter3 = new HexColorFormatter();
    this.hexColorFormatter3.reset9();
    this.hexColorFormatter3.reset10();
    this.hexColorFormatter3.applyProtectedCharSeque(StringTable.STR_02);
    this.hexColorFormatter3.setInt(8);
    this.hexColorFormatter3.colorHexInputActionEntryAd = this.colorHexInputAction;
    this.matchesGuiComponent(this.hexColorFormatter3);
    this.listItemComponent4 = new ListItemComponent();
    this.listItemComponent4.setProtectedCharSeque(StringTable.STR_A2);
    this.listItemComponent4.setInt(8);
    this.matchesGuiComponent(this.listItemComponent4);
    this.hexColorFormatter4 = new HexColorFormatter();
    this.hexColorFormatter4.reset9();
    this.hexColorFormatter4.reset10();
    this.hexColorFormatter4.applyProtectedCharSeque(StringTable.STR_255);
    this.hexColorFormatter4.setInt(8);
    this.hexColorFormatter4.colorHexInputActionEntryAd = this.colorHexInputAction;
    this.matchesGuiComponent(this.hexColorFormatter4);
  }

  @Override
  public final void d_() {
    super.d_();
    this.reset7();
  }

  private void reset6() {
    this.index35 = (int) this.factor;
    this.index37 = (int) this.progress;
    this.index38 = (int) this.opacity;
    if (super.guiActionListener != null) {
      this.index35 = MathHelper.getInt(this.factor * super.guiActionListener.getFloat());
      this.index37 = MathHelper.getInt(this.progress * super.guiActionListener.getFloat());
      this.index38 = MathHelper.getInt(this.opacity * super.guiActionListener.getFloat());
    }

    this.index23 = super.mode + 2;
    this.index24 = super.state + 2;
    this.index25 = super.flags - this.index35 - 2 - this.index36;
    this.index26 = super.limit - this.index38 - this.index37 - 2 - this.index36;
    this.index27 = super.flags - this.index35 - 2;
    this.index28 = this.index24;
    this.index29 = super.flags - 2;
    this.index30 = this.index26;
    this.index31 = this.index23;
    this.index33 = this.index25;
    this.index32 = super.limit - this.index38 - this.index37 - 2;
    this.index34 = super.limit - this.index38 - 2;
  }

  @Override
  public final void applyUiRenderHelper(
      UiRenderHelper uiRenderHelper, UiRenderHelperEntry uiRenderHelperEntry) {
    uiRenderHelper.applyInt(super.capacity, super.offset, super.delay, super.ticks);
    int count2 = this.index25 - this.index23;
    int count3 = this.index26 - this.index24;
    int count4 = this.index30 - this.index28;
    if (this.index18 == 0) {
      for (int index39 = 0; index39 < count3; index39++) {
        float quotient = (float) index39 / count3;
        int intValue = computeInt(this.speed, 1.0F, 1.0F - quotient);
        float difference = 1.0F - quotient;
        int intValue2 =
            0xFF000000
                | (int) (difference * 255.0F) << 16
                | (int) (difference * 255.0F) << 8
                | (int) (difference * 255.0F);
        uiRenderHelper.writeInt(
            this.index23,
            this.index24 + index39,
            this.index25,
            this.index24 + index39 + 1,
            intValue2,
            intValue);
      }

      for (int index40 = 0; index40 < count4; index40++) {
        int intValue3 = computeInt(1.0F - (float) index40 / count4, 1.0F, 1.0F);
        uiRenderHelper.applyInt(
            this.index27,
            this.index28 + index40,
            this.index29,
            this.index28 + index40 + 1,
            intValue3);
      }
    } else {
      for (int index41 = 0; index41 < count2; index41++) {
        int intValue4 = computeInt(1.0F - (float) index41 / count2, 1.0F, 1.0F);
        uiRenderHelper.updateInt(
            this.index23 + index41,
            this.index24,
            this.index23 + index41 + 1,
            this.index26,
            -1,
            intValue4);
      }

      int intValue5 = computeInt(this.speed, this.range, 1.0F);
      uiRenderHelper.updateInt(
          this.index27, this.index28, this.index29, this.index30, -16777216, intValue5);
    }

    float floatValue;
    if (this.index18 == 0) {
      floatValue = count4 * (1.0F - this.speed);
    } else {
      floatValue = count4 * (1.0F - this.distance);
    }

    int intValue6 = MathHelper.getInt(this.index28 + floatValue);
    MathHelper.getInt(1.0F * uiRenderHelper.x);
    uiRenderHelper.applyInt(
        this.index27 - 2, intValue6 - 3, this.index29 + 2, intValue6 + 3, 2, 3, -1);
    int intValue7 = MathHelper.getInt(2.0F * uiRenderHelper.x);
    uiRenderHelper.applyInt(
        super.capacity - intValue7,
        super.offset - intValue7,
        super.delay + intValue7,
        super.ticks + intValue7);
    if (this.index18 == 0) {
      intValue6 = MathHelper.getInt(count2 * this.range);
      int intValue8 = MathHelper.getInt(count3 * (1.0F - this.distance));
      uiRenderHelper.updateInt(
          this.index23 + intValue6 - intValue7,
          this.index24 + intValue8 - intValue7,
          intValue7 << 1,
          1,
          -1);
    } else {
      intValue6 = MathHelper.getInt(count2 * (1.0F - this.speed));
      int intValue9 = MathHelper.getInt(count3 * (1.0F - this.range));
      uiRenderHelper.updateInt(
          this.index23 + intValue6 - intValue7,
          this.index24 + intValue9 - intValue7,
          intValue7 << 1,
          0,
          -1);
    }

    uiRenderHelper.applyInt(super.capacity, super.offset, super.delay, super.ticks);
    int intValue10;
    intValue6 = (intValue10 = this.index34 - this.index32) / 3;
    int intValue11 = 0;
    int intValue12 = 0;
    int intValue13 = 0;
    if (intValue10 % 3 == 0) {
      intValue13 = (intValue12 = (intValue11 = this.index32 + intValue6) + intValue6) + intValue6;
    } else if (intValue10 % 3 == 1) {
      intValue13 =
          (intValue12 = (intValue11 = this.index32 + intValue6) + intValue6 + 1) + intValue6;
    } else if (intValue10 % 3 == 2) {
      intValue13 =
          (intValue12 = (intValue11 = this.index32 + intValue6 + 1) + intValue6) + intValue6 + 1;
    }

    count4 = count3 = ClickGuiTheme.CLICK_GUI_THEME9.getInt7();
    int intValue14 = 0;

    for (int index42 = this.index31; index42 < this.index33; index42 += intValue6) {
      int intValue15 = MathHelper.createInt(index42 + intValue6, this.index33);
      uiRenderHelper.applyInt(index42, this.index32, intValue15, intValue11, count4);
      uiRenderHelper.applyInt(index42, intValue11, intValue15, intValue12, intValue14);
      uiRenderHelper.applyInt(index42, intValue12, intValue15, intValue13, count4);
      if (count4 == count3) {
        count4 = 0;
        intValue14 = count3;
      } else {
        count4 = count3;
        intValue14 = 0;
      }
    }

    int intValue16;
    int intValue17 = (intValue16 = computeInt(this.speed, this.range, this.distance)) & 436207615;
    uiRenderHelper.writeInt(
        this.index31, this.index32, this.index33, this.index34, intValue17, intValue16);
    int intValue18 = MathHelper.getInt(count2 * (this.index22 / 255.0F));
    intValue6 = this.index31 + intValue18;
    uiRenderHelper.applyInt(
        intValue6 - 3, this.index32 - 2, intValue6 + 3, this.index34 + 2, 2, 3, -1);
    int intValue19 = this.index22 << 24 | this.index21 << 16 | this.index20 << 8 | this.index19;
    uiRenderHelper.applyInt(
        this.index27,
        this.index32,
        this.index27 + this.index35,
        this.index32 + this.index37,
        intValue19);
    this.updateUiRenderHelper(uiRenderHelper, uiRenderHelperEntry);
  }

  @Override
  public final void setUiRenderHelper(UiRenderHelper uiRenderHelper) {
    uiRenderHelper.applyInt(super.capacity, super.offset, super.delay, super.ticks);
    int count2 = this.index25 - this.index23;
    int count3 = this.index26 - this.index24;
    int count4 = this.index30 - this.index28;
    if (this.index18 == 0) {
      for (int index39 = 0; index39 < count3; index39++) {
        float quotient = (float) index39 / count3;
        int intValue = computeInt(this.speed, 1.0F, 1.0F - quotient);
        float difference = 1.0F - quotient;
        int intValue2 =
            0xFF000000
                | (int) (difference * 255.0F) << 16
                | (int) (difference * 255.0F) << 8
                | (int) (difference * 255.0F);
        uiRenderHelper.writeInt(
            this.index23,
            this.index24 + index39,
            this.index25,
            this.index24 + index39 + 1,
            intValue2,
            intValue);
      }

      for (int index40 = 0; index40 < count4; index40++) {
        int intValue3 = computeInt(1.0F - (float) index40 / count4, 1.0F, 1.0F);
        uiRenderHelper.applyInt(
            this.index27,
            this.index28 + index40,
            this.index29,
            this.index28 + index40 + 1,
            intValue3);
      }
    } else {
      for (int index41 = 0; index41 < count2; index41++) {
        int intValue4 = computeInt(1.0F - (float) index41 / count2, 1.0F, 1.0F);
        uiRenderHelper.updateInt(
            this.index23 + index41,
            this.index24,
            this.index23 + index41 + 1,
            this.index26,
            -1,
            intValue4);
      }

      int intValue5 = computeInt(this.speed, this.range, 1.0F);
      uiRenderHelper.updateInt(
          this.index27, this.index28, this.index29, this.index30, -16777216, intValue5);
    }

    float floatValue;
    if (this.index18 == 0) {
      floatValue = count4 * (1.0F - this.speed);
    } else {
      floatValue = count4 * (1.0F - this.distance);
    }

    int intValue6 = MathHelper.getInt(this.index28 + floatValue);
    MathHelper.getInt(1.0F * uiRenderHelper.x);
    uiRenderHelper.applyInt(
        this.index27 - 2, intValue6 - 3, this.index29 + 2, intValue6 + 3, 2, 3, -1);
    int intValue7 = MathHelper.getInt(2.0F * uiRenderHelper.x);
    uiRenderHelper.applyInt(
        super.capacity - intValue7,
        super.offset - intValue7,
        super.delay + intValue7,
        super.ticks + intValue7);
    if (this.index18 == 0) {
      intValue6 = MathHelper.getInt(count2 * this.range);
      int intValue8 = MathHelper.getInt(count3 * (1.0F - this.distance));
      uiRenderHelper.updateInt(
          this.index23 + intValue6 - intValue7,
          this.index24 + intValue8 - intValue7,
          intValue7 << 1,
          1,
          -1);
    } else {
      intValue6 = MathHelper.getInt(count2 * (1.0F - this.speed));
      int intValue9 = MathHelper.getInt(count3 * (1.0F - this.range));
      uiRenderHelper.updateInt(
          this.index23 + intValue6 - intValue7,
          this.index24 + intValue9 - intValue7,
          intValue7 << 1,
          0,
          -1);
    }

    uiRenderHelper.applyInt(super.capacity, super.offset, super.delay, super.ticks);
    int intValue10;
    intValue6 = (intValue10 = this.index34 - this.index32) / 3;
    int intValue11 = 0;
    int intValue12 = 0;
    int intValue13 = 0;
    if (intValue10 % 3 == 0) {
      intValue13 = (intValue12 = (intValue11 = this.index32 + intValue6) + intValue6) + intValue6;
    } else if (intValue10 % 3 == 1) {
      intValue13 =
          (intValue12 = (intValue11 = this.index32 + intValue6) + intValue6 + 1) + intValue6;
    } else if (intValue10 % 3 == 2) {
      intValue13 =
          (intValue12 = (intValue11 = this.index32 + intValue6 + 1) + intValue6) + intValue6 + 1;
    }

    count4 = count3 = ClickGuiTheme.CLICK_GUI_THEME9.getInt7();
    int intValue14 = 0;

    for (int index42 = this.index31; index42 < this.index33; index42 += intValue6) {
      int intValue15 = MathHelper.createInt(index42 + intValue6, this.index33);
      uiRenderHelper.applyInt(index42, this.index32, intValue15, intValue11, count4);
      uiRenderHelper.applyInt(index42, intValue11, intValue15, intValue12, intValue14);
      uiRenderHelper.applyInt(index42, intValue12, intValue15, intValue13, count4);
      if (count4 == count3) {
        count4 = 0;
        intValue14 = count3;
      } else {
        count4 = count3;
        intValue14 = 0;
      }
    }

    int intValue16;
    int intValue17 = (intValue16 = computeInt(this.speed, this.range, this.distance)) & 436207615;
    uiRenderHelper.writeInt(
        this.index31, this.index32, this.index33, this.index34, intValue17, intValue16);
    int intValue18 = MathHelper.getInt(count2 * (this.index22 / 255.0F));
    intValue6 = this.index31 + intValue18;
    uiRenderHelper.applyInt(
        intValue6 - 3, this.index32 - 2, intValue6 + 3, this.index34 + 2, 2, 3, -1);
    int intValue19 = this.index22 << 24 | this.index21 << 16 | this.index20 << 8 | this.index19;
    uiRenderHelper.applyInt(
        this.index27,
        this.index32,
        this.index27 + this.index35,
        this.index32 + this.index37,
        intValue19);
    this.applyUiRenderHelper(uiRenderHelper);
  }

  @Override
  public final void applyRenderHelper(RenderHelper renderHelper, float floatValue) {
    GlStateGuard1_15 glStateGuard1_15 = renderHelper.glStateGuard1_15;
    this.setRenderHelper(renderHelper);
    renderHelper.writeFloat(super.capacity, super.offset, super.delay, super.ticks);
    float count2 = this.index25 - this.index23;
    float count3 = this.index26 - this.index24;
    float count4 = this.index30 - this.index28;
    GL11.glShadeModel(7425);
    glStateGuard1_15.render(1.0F, 1.0F, 1.0F, 1.0F);
    if (this.index18 == 0) {
      for (int index39 = 0; index39 < count3; index39++) {
        float quotient = index39 / count3;
        int intValue;
        int intValue2 = (intValue = createInt(this.speed, 1.0F, 1.0F - quotient)) >> 16 & 0xFF;
        int intValue3 = intValue >> 8 & 0xFF;
        intValue &= 255;
        float quotient2 = intValue2 / 255.0F;
        float quotient3 = intValue3 / 255.0F;
        float quotient4 = intValue / 255.0F;
        quotient = 1.0F - quotient;
        float index232 = this.index23;
        float sum = this.index24 + index39;
        float index252 = this.index25;
        float sum2 = this.index24 + index39 + 1;
        float floatValue2 = 1.0F;
        glStateGuard1_15.render(
            index232,
            sum,
            index252,
            sum2,
            quotient,
            quotient,
            quotient,
            floatValue2,
            quotient2,
            quotient3,
            quotient4);
      }

      glStateGuard1_15.setInt(GlStateGuard1_15.index);

      for (int index40 = 0; index40 < count4; index40++) {
        int intValue4;
        int intValue5 = (intValue4 = createInt(1.0F - index40 / count4, 1.0F, 1.0F)) >> 16 & 0xFF;
        int intValue6 = intValue4 >> 8 & 0xFF;
        int intValue7 = intValue4 & 0xFF;
        float quotient5 = intValue5 / 255.0F;
        float quotient6 = intValue6 / 255.0F;
        float quotient7 = intValue7 / 255.0F;
        glStateGuard1_15.render(quotient5, quotient6, quotient7, 1.0F);
        glStateGuard1_15.draw(
            this.index27, this.index28 + index40, this.index29, this.index28 + index40 + 1);
      }
    } else {
      for (int index41 = 0; index41 < count2; index41++) {
        int intValue8;
        int intValue9 = (intValue8 = createInt(1.0F - index41 / count2, 1.0F, 1.0F)) >> 16 & 0xFF;
        int intValue10 = intValue8 >> 8 & 0xFF;
        int intValue11 = intValue8 & 0xFF;
        float quotient8 = intValue9 / 255.0F;
        float quotient9 = intValue10 / 255.0F;
        float quotient10 = intValue11 / 255.0F;
        float sum3 = this.index23 + index41;
        float index242 = this.index24;
        float sum4 = this.index23 + index41 + 1;
        float index262 = this.index26;
        float floatValue3 = 1.0F;
        float floatValue4 = 1.0F;
        float floatValue5 = 1.0F;
        glStateGuard1_15.render(
            sum3,
            index242,
            sum4,
            index262,
            floatValue5,
            floatValue4,
            floatValue3,
            quotient8,
            quotient9,
            quotient10);
      }

      int intValue12;
      int intValue13 = (intValue12 = createInt(this.speed, this.range, 1.0F)) >> 16 & 0xFF;
      int intValue14 = intValue12 >> 8 & 0xFF;
      int intValue15 = intValue12 & 0xFF;
      float quotient11 = intValue13 / 255.0F;
      float quotient12 = intValue14 / 255.0F;
      float quotient13 = intValue15 / 255.0F;
      glStateGuard1_15.render(quotient11, quotient12, quotient13, 1.0F);
      float index272 = this.index27;
      float index282 = this.index28;
      float index292 = this.index29;
      float index302 = this.index30;
      float floatValue6 = 0.0F;
      float floatValue7 = 0.0F;
      float floatValue8 = 0.0F;
      glStateGuard1_15.render(
          index272,
          index282,
          index292,
          index302,
          floatValue8,
          floatValue7,
          floatValue6,
          quotient11,
          quotient12,
          quotient13);
    }

    glStateGuard1_15.setInt(GlStateGuard1_15.index);
    float floatValue9;
    if (this.index18 == 0) {
      floatValue9 = count4 * (1.0F - this.speed);
    } else {
      floatValue9 = count4 * (1.0F - this.distance);
    }

    float quotient14 = MathHelper.getInt((this.index28 + floatValue9) * floatValue) / floatValue;
    glStateGuard1_15.render(1.0F, 1.0F, 1.0F, 1.0F);
    glStateGuard1_15.render(
        this.index27 - 2.0F, quotient14 - 2.0F, this.index29 + 2.0F, quotient14 - 2.0F, 2.0F);
    glStateGuard1_15.render(
        this.index27 - 2.0F, quotient14 - 2.0F, this.index27 - 2.0F, quotient14 + 2.0F, 2.0F);
    glStateGuard1_15.render(
        this.index27 - 2.0F, quotient14 + 2.0F, this.index29 + 2.0F, quotient14 + 2.0F, 2.0F);
    glStateGuard1_15.render(
        this.index29 + 2.0F, quotient14 - 2.0F, this.index29 + 2.0F, quotient14 + 2.0F, 2.0F);
    if (this.index18 == 0) {
      floatValue9 = count2 * this.range;
      quotient14 = count3 * (1.0F - this.distance);
      glStateGuard1_15.render(this.index23 + floatValue9, this.index24 + quotient14);
    } else {
      floatValue9 = count2 * (1.0F - this.speed);
      quotient14 = count3 * (1.0F - this.range);
      glStateGuard1_15.render(this.index23 + floatValue9, this.index24 + quotient14);
    }

    glStateGuard1_15.render(1.0F, 1.0F, 1.0F, 1.0F);
    glStateGuard1_15.setInt(GlStateGuard1_15.count);
    glStateGuard1_15.setInt(GlStateGuard1_15.index);
    GL11.glShadeModel(7425);
    int intValue16;
    int intValue17 = (intValue16 = createInt(this.speed, this.range, this.distance)) >> 16 & 0xFF;
    int intValue18 = intValue16 >> 8 & 0xFF;
    int intValue19 = intValue16 & 0xFF;
    float quotient15 = intValue17 / 255.0F;
    float quotient16 = intValue18 / 255.0F;
    float quotient17 = intValue19 / 255.0F;
    float index312 = this.index31;
    float index322 = this.index32;
    float index332 = this.index33;
    float index342 = this.index34;
    float floatValue10 = 0.099F;
    glStateGuard1_15.render(
        index312,
        index322,
        index332,
        index342,
        quotient15,
        quotient16,
        quotient17,
        floatValue10,
        quotient15,
        quotient16,
        quotient17);
    glStateGuard1_15.setInt(GlStateGuard1_15.index);
    float product = count2 * (this.index22 / 255.0F);
    glStateGuard1_15.render(1.0F, 1.0F, 1.0F, 1.0F);
    quotient14 = this.index31 + product;
    glStateGuard1_15.render(
        quotient14 - 2.0F, this.index32 - 2.0F, quotient14 - 2.0F, this.index34 + 2.0F, 2.0F);
    glStateGuard1_15.render(
        quotient14 - 2.0F, this.index32 - 2.0F, quotient14 + 2.0F, this.index32 - 2.0F, 2.0F);
    glStateGuard1_15.render(
        quotient14 + 2.0F, this.index32 - 2.0F, quotient14 + 2.0F, this.index34 + 2.0F, 2.0F);
    glStateGuard1_15.render(
        quotient14 - 2.0F, this.index34 + 2.0F, quotient14 + 2.0F, this.index34 + 2.0F, 2.0F);
    glStateGuard1_15.render(
        this.index19 / 255.0F, this.index20 / 255.0F, this.index21 / 255.0F, this.index22 / 255.0F);
    glStateGuard1_15.draw(
        this.index27, this.index32, this.index27 + this.index35, this.index32 + this.index37);
    this.updateRenderHelper(renderHelper, floatValue);
  }

  @Override
  public final void applyFloat(float floatValue, boolean flag) {
    super.applyFloat(floatValue, flag);
    this.reset7();
  }

  @Override
  public final void applyFloat(
      float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {
    if (keyNameRegistry == KeyCode.keyNameRegistry33) {
      if (floatValue > this.index27
          && floatValue <= this.index29
          && floatValue2 > this.index28
          && floatValue2 <= this.index30) {
        this.setFloat9(floatValue2);
      }

      if (floatValue > this.index31
          && floatValue <= this.index33
          && floatValue2 > this.index32
          && floatValue2 <= this.index34) {
        this.setFloat10(floatValue);
      }

      if (floatValue > this.index23
          && floatValue <= this.index25
          && floatValue2 > this.index24
          && floatValue2 <= this.index26) {
        this.applyFloat9(floatValue, floatValue2);
        return;
      }
    } else if (keyNameRegistry == KeyCode.keyNameRegistry35) {
      if (this.index18 == 0) {
        this.index18 = index17;
        return;
      }

      this.index18 = 0;
    }
  }

  private void execute2() {
    this.hexColorFormatter.applyProtectedCharSeque(
        ProtectedString.getProtectedString(this.index19));
    this.hexColorFormatter2.applyProtectedCharSeque(
        ProtectedString.getProtectedString(this.index20));
    this.hexColorFormatter3.applyProtectedCharSeque(
        ProtectedString.getProtectedString(this.index21));
    if (this.colorSwatchButton != null) {
      this.colorSwatchButton.applyInt(this.index19, this.index20, this.index21, this.index22);
    }

    if (this.colorHexInputActionEntry != null) {
      this.colorHexInputActionEntry.applyColorPickerDialogC(this, true);
    }
  }

  private void execute14() {
    this.hexColorFormatter4.applyProtectedCharSeque(
        ProtectedString.getProtectedString(this.index22));
    if (this.colorSwatchButton != null) {
      this.colorSwatchButton.applyInt(this.index19, this.index20, this.index21, this.index22);
    }

    if (this.colorHexInputActionEntry != null) {
      this.colorHexInputActionEntry.applyColorPickerDialogC(this, true);
    }
  }

  public final void setColorHexInputActionEntry(
      ColorHexInputActionEntry colorHexInputActionEntry2) {
    this.colorHexInputActionEntry = colorHexInputActionEntry2;
  }

  public final void setColorSwatchButton(ColorSwatchButton colorSwatchButton2) {
    this.colorSwatchButton = colorSwatchButton2;
  }

  @Override
  public final void dispatch(
      float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {}

  @Override
  public final void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {}

  @Override
  public final void writeFloat(
      float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {
    if (floatValue > this.index27
        && floatValue <= this.index29
        && floatValue2 > this.index28
        && floatValue2 <= this.index30) {
      this.dirty = true;
    }

    if (floatValue > this.index31
        && floatValue <= this.index33
        && floatValue2 > this.index32
        && floatValue2 <= this.index34) {
      this.focused = true;
    }

    if (floatValue > this.index23
        && floatValue <= this.index25
        && floatValue2 > this.index24
        && floatValue2 <= this.index26) {
      this.cancelled = true;
    }
  }

  private void setFloat9(float speed2) {
    int index192 = this.index30 - this.index28;
    if ((speed2 = speed2 - this.index28) < 0.0F) {
      speed2 = 0.0F;
    }

    if (speed2 >= index192) {
      speed2 = index192;
    }

    if (this.index18 == 0) {
      speed2 = 1.0F - speed2 / index192;
      this.speed = speed2;
      int intValue;
      index192 = (intValue = createInt(this.speed, this.range, this.distance)) >> 16 & 0xFF;
      int index202 = intValue >> 8 & 0xFF;
      int index212 = intValue & 0xFF;
      this.index19 = index192;
      this.index20 = index202;
      this.index21 = index212;
    } else {
      speed2 = 1.0F - speed2 / index192;
      this.distance = speed2;
      int intValue2;
      index192 = (intValue2 = createInt(this.speed, this.range, this.distance)) >> 16 & 0xFF;
      int index203 = intValue2 >> 8 & 0xFF;
      int index213 = intValue2 & 0xFF;
      this.index19 = index192;
      this.index20 = index203;
      this.index21 = index213;
    }

    this.execute2();
  }

  private void setFloat10(float float10) {
    int difference = this.index33 - this.index31;
    if ((float10 = float10 - this.index31) < 0.0F) {
      float10 = 0.0F;
    }

    if (float10 >= difference) {
      float10 = difference;
    }

    this.index22 = (int) (255.0F * (float10 / difference));
    this.execute14();
  }

  private void applyFloat9(float distance2, float range2) {
    double difference = this.index26 - this.index24;
    double difference2 = this.index25 - this.index23;
    double difference3 = range2 - this.index24;
    double difference4 = distance2 - this.index23;
    if (difference3 < 0.0) {
      difference3 = 0.0;
    }

    if (difference3 > difference) {
      difference3 = difference;
    }

    if (difference4 < 0.0) {
      difference4 = 0.0;
    }

    if (difference4 > difference2) {
      difference4 = difference2;
    }

    if (this.index18 == 0) {
      distance2 = (float) (1.0 - difference3 / difference);
      range2 = (float) (difference4 / difference2);
      this.range = range2;
      this.distance = distance2;
    } else {
      distance2 = (float) (1.0 - difference3 / difference);
      range2 = (float) (1.0 - difference4 / difference2);
      this.range = distance2;
      this.speed = range2;
    }

    int intValue;
    int index192 = (intValue = createInt(this.speed, this.range, this.distance)) >> 16 & 0xFF;
    int index202 = intValue >> 8 & 0xFF;
    int index212 = intValue & 0xFF;
    this.index19 = index192;
    this.index20 = index202;
    this.index21 = index212;
    this.execute2();
  }

  @Override
  public final void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      KeyNameRegistry keyNameRegistry) {
    if (keyNameRegistry == KeyCode.keyNameRegistry33) {
      if (this.cancelled) {
        this.applyFloat9(floatValue, floatValue2);
      }

      if (this.dirty) {
        this.setFloat9(floatValue2);
      }

      if (this.focused) {
        this.setFloat10(floatValue);
      }
    }
  }

  @Override
  public final void processFloat(
      float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {
    this.dirty = false;
    this.focused = false;
    this.cancelled = false;
  }

  @Override
  public final void execute() {}

  @Override
  public final void applyFloat(float floatValue, float floatValue2) {}

  private static int createInt(float floatValue, float floatValue2, float floatValue3) {
    int intValue = 0;
    int intValue2 = 0;
    int intValue3 = 0;
    if (floatValue2 == 0.0F) {
      intValue = intValue2 = intValue3 = (int) (floatValue3 * 255.0F + 0.5F);
    } else {
      float selector;
      float floatValue4 =
          selector = (floatValue - (float) MathHelper.getDouble4(floatValue)) * 6.0F;
      float difference = floatValue4 - (float) MathHelper.getDouble4(floatValue4);
      float product = floatValue3 * (1.0F - floatValue2);
      float product2 = floatValue3 * (1.0F - floatValue2 * difference);
      floatValue2 = floatValue3 * (1.0F - floatValue2 * (1.0F - difference));
      switch ((int) selector) {
        case 0:
          intValue = (int) (floatValue3 * 255.0F + 0.5F);
          intValue2 = (int) (floatValue2 * 255.0F + 0.5F);
          intValue3 = (int) (product * 255.0F + 0.5F);
          break;
        case 1:
          intValue = (int) (product2 * 255.0F + 0.5F);
          intValue2 = (int) (floatValue3 * 255.0F + 0.5F);
          intValue3 = (int) (product * 255.0F + 0.5F);
          break;
        case 2:
          intValue = (int) (product * 255.0F + 0.5F);
          intValue2 = (int) (floatValue3 * 255.0F + 0.5F);
          intValue3 = (int) (floatValue2 * 255.0F + 0.5F);
          break;
        case 3:
          intValue = (int) (product * 255.0F + 0.5F);
          intValue2 = (int) (product2 * 255.0F + 0.5F);
          intValue3 = (int) (floatValue3 * 255.0F + 0.5F);
          break;
        case 4:
          intValue = (int) (floatValue2 * 255.0F + 0.5F);
          intValue2 = (int) (product * 255.0F + 0.5F);
          intValue3 = (int) (floatValue3 * 255.0F + 0.5F);
          break;
        case 5:
          intValue = (int) (floatValue3 * 255.0F + 0.5F);
          intValue2 = (int) (product * 255.0F + 0.5F);
          intValue3 = (int) (product2 * 255.0F + 0.5F);
      }
    }

    return 0xFF000000 | intValue << 16 | intValue2 << 8 | intValue3;
  }

  private static int computeInt(float floatValue, float floatValue2, float floatValue3) {
    int intValue = 0;
    int intValue2 = 0;
    int intValue3 = 0;
    if (floatValue2 == 0.0F) {
      intValue = intValue2 = intValue3 = (int) (floatValue3 * 255.0F + 0.5F);
    } else {
      float selector;
      float floatValue4 =
          selector = (floatValue - (float) MathHelper.getDouble4(floatValue)) * 6.0F;
      float difference = floatValue4 - (float) MathHelper.getDouble4(floatValue4);
      float product = floatValue3 * (1.0F - floatValue2);
      float product2 = floatValue3 * (1.0F - floatValue2 * difference);
      floatValue2 = floatValue3 * (1.0F - floatValue2 * (1.0F - difference));
      switch ((int) selector) {
        case 0:
          intValue = (int) (floatValue3 * 255.0F + 0.5F);
          intValue2 = (int) (floatValue2 * 255.0F + 0.5F);
          intValue3 = (int) (product * 255.0F + 0.5F);
          break;
        case 1:
          intValue = (int) (product2 * 255.0F + 0.5F);
          intValue2 = (int) (floatValue3 * 255.0F + 0.5F);
          intValue3 = (int) (product * 255.0F + 0.5F);
          break;
        case 2:
          intValue = (int) (product * 255.0F + 0.5F);
          intValue2 = (int) (floatValue3 * 255.0F + 0.5F);
          intValue3 = (int) (floatValue2 * 255.0F + 0.5F);
          break;
        case 3:
          intValue = (int) (product * 255.0F + 0.5F);
          intValue2 = (int) (product2 * 255.0F + 0.5F);
          intValue3 = (int) (floatValue3 * 255.0F + 0.5F);
          break;
        case 4:
          intValue = (int) (floatValue2 * 255.0F + 0.5F);
          intValue2 = (int) (product * 255.0F + 0.5F);
          intValue3 = (int) (floatValue3 * 255.0F + 0.5F);
          break;
        case 5:
          intValue = (int) (floatValue3 * 255.0F + 0.5F);
          intValue2 = (int) (product * 255.0F + 0.5F);
          intValue3 = (int) (product2 * 255.0F + 0.5F);
      }
    }

    return 0xFF000000 | intValue3 << 16 | intValue2 << 8 | intValue;
  }

  public static float[] createFloatArray(
      int intValue, int intValue2, int intValue3, float[] floatArray) {
    int intValue4 = intValue > intValue2 ? intValue : intValue2;
    if (intValue3 > intValue4) {
      intValue4 = intValue3;
    }

    int intValue5 = intValue < intValue2 ? intValue : intValue2;
    if (intValue3 < intValue5) {
      intValue5 = intValue3;
    }

    float quotient = intValue4 / 255.0F;
    float floatValue;
    if (intValue4 != 0) {
      floatValue = (float) (intValue4 - intValue5) / intValue4;
    } else {
      floatValue = 0.0F;
    }

    float count2;
    if (floatValue == 0.0F) {
      count2 = 0.0F;
    } else {
      float quotient2 = (float) (intValue4 - intValue) / (intValue4 - intValue5);
      float quotient3 = (float) (intValue4 - intValue2) / (intValue4 - intValue5);
      float quotient4 = (float) (intValue4 - intValue3) / (intValue4 - intValue5);
      float floatValue2;
      if (intValue == intValue4) {
        floatValue2 = quotient4 - quotient3;
      } else if (intValue2 == intValue4) {
        floatValue2 = quotient2 + 2.0F - quotient4;
      } else {
        floatValue2 = quotient3 + 4.0F - quotient2;
      }

      if ((count2 = floatValue2 / 6.0F) < 0.0F) {
        count2++;
      }
    }

    floatArray[0] = count2;
    floatArray[1] = floatValue;
    floatArray[2] = quotient;
    return floatArray;
  }

  @Override
  public final ProtectedCharSequence getProtectedCharSequence() {
    return null;
  }

  private void reset7() {
    if (this.abstractFontRenderer != null) {
      float floatValue =
          (float)
              (this.abstractFontRenderer.getInt(StringTable.STR_111)
                      / this.abstractFontRenderer.getX()
                  + 2.0 * this.abstractFontRenderer.getX());
      float total;
      float opacity2 =
          (float)
              ((total =
                      (float)
                          (this.abstractFontRenderer.getInt() / this.abstractFontRenderer.getX()))
                  + 1.0 / this.abstractFontRenderer.getX());
      float floatValue2 =
          (float)
              (this.abstractFontRenderer.getInt(StringTable.STR_R3)
                  / this.abstractFontRenderer.getX());
      float total2 = floatValue * 4.0F + floatValue2 * 4.0F + 6.0F;
      this.hexColorFormatter.applyClickGuiTheme(this.clickGuiTheme2);
      this.hexColorFormatter2.applyClickGuiTheme(this.clickGuiTheme2);
      this.hexColorFormatter3.applyClickGuiTheme(this.clickGuiTheme2);
      this.hexColorFormatter4.applyClickGuiTheme(this.clickGuiTheme2);
      this.listItemComponent.applyClickGuiTheme(this.clickGuiTheme2);
      this.listItemComponent2.applyClickGuiTheme(this.clickGuiTheme2);
      this.listItemComponent3.applyClickGuiTheme(this.clickGuiTheme2);
      this.listItemComponent4.applyClickGuiTheme(this.clickGuiTheme2);
      this.hexColorFormatter.setAbstractFontRender(this.abstractFontRenderer);
      this.hexColorFormatter2.setAbstractFontRender(this.abstractFontRenderer);
      this.hexColorFormatter3.setAbstractFontRender(this.abstractFontRenderer);
      this.hexColorFormatter4.setAbstractFontRender(this.abstractFontRenderer);
      this.listItemComponent.setAbstractFontRender(this.abstractFontRenderer);
      this.listItemComponent2.setAbstractFontRender(this.abstractFontRenderer);
      this.listItemComponent3.setAbstractFontRender(this.abstractFontRenderer);
      this.listItemComponent4.setAbstractFontRender(this.abstractFontRenderer);
      this.listItemComponent.applyFloat2(floatValue2, total);
      this.hexColorFormatter.setFloat2(total);
      this.hexColorFormatter.setFloat4(floatValue);
      this.listItemComponent2.applyFloat2(floatValue2, total);
      this.hexColorFormatter2.setFloat2(total);
      this.hexColorFormatter2.setFloat4(floatValue);
      this.listItemComponent3.applyFloat2(floatValue2, total);
      this.hexColorFormatter3.setFloat2(total);
      this.hexColorFormatter3.setFloat4(floatValue);
      this.listItemComponent4.applyFloat2(floatValue2, total);
      this.hexColorFormatter4.setFloat2(total);
      this.hexColorFormatter4.setFloat4(floatValue);
      if (total2 / 2.0F > super.pitch) {
        this.opacity = opacity2 * 4.0F;
        total2 = super.scale - this.opacity;
        this.listItemComponent.dispatch(2.0F, total2);
        this.hexColorFormatter.dispatch(floatValue2, total2);
        total2 += opacity2;
        this.listItemComponent2.dispatch(2.0F, total2);
        this.hexColorFormatter2.dispatch(floatValue2 + 2.0F - 2.0F, total2);
        total2 += opacity2;
        this.listItemComponent3.dispatch(2.0F, total2);
        this.hexColorFormatter3.dispatch(floatValue2 + 2.0F - 2.0F, total2);
        total2 += opacity2;
        this.listItemComponent4.dispatch(2.0F, total2);
        this.hexColorFormatter4.dispatch(floatValue2 + 2.0F - 2.0F, total2);
      } else if (total2 < super.pitch) {
        this.opacity = opacity2;
        total2 = super.scale - this.opacity;
        this.listItemComponent.dispatch(2.0F, total2);
        this.hexColorFormatter.dispatch(floatValue2, total2);
        total = 2.0F + (floatValue + floatValue2);
        this.listItemComponent2.dispatch(total, total2);
        this.hexColorFormatter2.dispatch(total + floatValue2 - 2.0F, total2);
        total += floatValue + floatValue2;
        this.listItemComponent3.dispatch(total, total2);
        this.hexColorFormatter3.dispatch(total + floatValue2 - 2.0F, total2);
        total += floatValue + floatValue2;
        this.listItemComponent4.dispatch(total, total2);
        this.hexColorFormatter4.dispatch(total + floatValue2 - 2.0F, total2);
      } else {
        this.opacity = opacity2 * 2.0F;
        this.listItemComponent.dispatch(2.0F, super.scale - this.opacity);
        this.hexColorFormatter.dispatch(floatValue2, super.scale - this.opacity);
        this.listItemComponent3.dispatch(2.0F, super.scale - this.opacity + opacity2);
        this.hexColorFormatter3.dispatch(floatValue2, super.scale - this.opacity + opacity2);
        total = 2.0F + (floatValue + floatValue2);
        this.listItemComponent2.dispatch(total, super.scale - this.opacity);
        this.hexColorFormatter2.dispatch(total + floatValue2 - 2.0F, super.scale - this.opacity);
        this.listItemComponent4.dispatch(total, super.scale - this.opacity + opacity2);
        this.hexColorFormatter4.dispatch(
            total + floatValue2 - 2.0F, super.scale - this.opacity + opacity2);
      }
    }

    this.reset6();
  }

  public final void applyClickGuiTheme(ClickGuiTheme clickGuiTheme22) {
    this.clickGuiTheme2 = clickGuiTheme22;
    if (this.hexColorFormatter != null) {
      this.hexColorFormatter.applyClickGuiTheme(clickGuiTheme22);
      this.hexColorFormatter2.applyClickGuiTheme(clickGuiTheme22);
      this.hexColorFormatter3.applyClickGuiTheme(clickGuiTheme22);
      this.hexColorFormatter4.applyClickGuiTheme(clickGuiTheme22);
      this.listItemComponent.applyClickGuiTheme(clickGuiTheme22);
      this.listItemComponent2.applyClickGuiTheme(clickGuiTheme22);
      this.listItemComponent3.applyClickGuiTheme(clickGuiTheme22);
      this.listItemComponent4.applyClickGuiTheme(clickGuiTheme22);
    }
  }

  @Override
  public final void onUpdate() {
    this.reset7();
  }

  public final int getIndex22() {
    return this.index22;
  }

  public final int getIndex19() {
    return this.index19;
  }

  public final int getIndex20() {
    return this.index20;
  }

  public final int getIndex21() {
    return this.index21;
  }

  public final void applyInt(int index192, int index202, int index212, int index222) {
    this.index22 = index222;
    this.index19 = index192;
    this.index21 = index212;
    this.index20 = index202;
    float[] floatValues = new float[3];
    int index213 = this.index21;
    int index203 = this.index20;
    int index193 = this.index19;
    createFloatArray(index193, index203, index213, floatValues);
    this.speed = floatValues[0];
    this.range = floatValues[1];
    this.distance = floatValues[2];
    this.hexColorFormatter.applyProtectedCharSeque(
        ProtectedString.getProtectedString(this.index19));
    this.hexColorFormatter2.applyProtectedCharSeque(
        ProtectedString.getProtectedString(this.index20));
    this.hexColorFormatter3.applyProtectedCharSeque(
        ProtectedString.getProtectedString(this.index21));
    this.hexColorFormatter4.applyProtectedCharSeque(
        ProtectedString.getProtectedString(this.index22));
    if (this.colorSwatchButton != null) {
      this.colorSwatchButton.applyInt(this.index19, this.index20, this.index21, this.index22);
    }

    if (this.colorHexInputActionEntry != null) {
      this.colorHexInputActionEntry.applyColorPickerDialogC(this, false);
    }
  }

  @Override
  public final void setAbstractFontRender(AbstractFontRenderer abstractFontRenderer2) {
    this.abstractFontRenderer = abstractFontRenderer2;
    this.reset7();
  }

  @Override
  public final AbstractFontRenderer getAbstractFontRenderer() {
    return this.abstractFontRenderer;
  }

  @Override
  public final void refresh() {
    this.reset7();
  }
}
