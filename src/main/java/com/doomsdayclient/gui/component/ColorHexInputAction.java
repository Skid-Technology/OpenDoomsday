package com.doomsdayclient.gui.component;

import com.doomsdayclient.text.NumberParser;

public final class ColorHexInputAction implements ColorHexInputActionEntryAdapter {
  private final ColorPickerDialogComponent colorPickerDialogComponent;

  public ColorHexInputAction(ColorPickerDialogComponent colorPickerDialogComponent2) {
    super();
    this.colorPickerDialogComponent = colorPickerDialogComponent2;
  }

  @Override
  public final boolean matchesTextFieldComponent(
      TextFieldComponent textFieldComponent, boolean flag) {
    if (flag) {
      try {
        this.colorPickerDialogComponent.index19 =
            NumberParser.getInt(
                this.colorPickerDialogComponent.hexColorFormatter.getProtectedCharSequence());
      } catch (Exception exception) {
      }

      try {
        this.colorPickerDialogComponent.index20 =
            NumberParser.getInt(
                this.colorPickerDialogComponent.hexColorFormatter2.getProtectedCharSequence());
      } catch (Exception exception2) {
      }

      try {
        this.colorPickerDialogComponent.index21 =
            NumberParser.getInt(
                this.colorPickerDialogComponent.hexColorFormatter3.getProtectedCharSequence());
      } catch (Exception exception3) {
      }

      try {
        this.colorPickerDialogComponent.index22 =
            NumberParser.getInt(
                this.colorPickerDialogComponent.hexColorFormatter4.getProtectedCharSequence());
      } catch (Exception exception4) {
      }

      float[] floatValues = new float[3];
      int index21 = this.colorPickerDialogComponent.index21;
      int index20 = this.colorPickerDialogComponent.index20;
      int index19 = this.colorPickerDialogComponent.index19;
      ColorPickerDialogComponent.createFloatArray(index19, index20, index21, floatValues);
      this.colorPickerDialogComponent.speed = floatValues[0];
      this.colorPickerDialogComponent.range = floatValues[1];
      this.colorPickerDialogComponent.distance = floatValues[2];
      if (this.colorPickerDialogComponent.colorSwatchButton != null) {
        this.colorPickerDialogComponent.colorSwatchButton.applyInt(
            this.colorPickerDialogComponent.index19,
            this.colorPickerDialogComponent.index20,
            this.colorPickerDialogComponent.index21,
            this.colorPickerDialogComponent.index22);
      }

      if (this.colorPickerDialogComponent.colorHexInputActionEntry != null) {
        this.colorPickerDialogComponent.colorHexInputActionEntry.applyColorPickerDialogC(
            this.colorPickerDialogComponent, true);
      }
    }

    return false;
  }
}
