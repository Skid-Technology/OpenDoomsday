package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.ColorHexInputActionEntryAdapter;
import com.doomsdayclient.gui.component.ImageButtonComponent;
import com.doomsdayclient.gui.component.TextFieldComponent;
import com.doomsdayclient.text.IdentifierParser;

public final class ClickGuiScreenActionResolver implements ColorHexInputActionEntryAdapter {
  private final ClickGuiScreen clickGuiScreen;
  private final TextFieldComponent textFieldComponent;
  private final ClickGuiScreenActionSupplier clickGuiScreenActionSuppli;
  private final TextFieldComponent textFieldComponent2;
  private final ImageButtonComponent imageButtonComponent;

  public ClickGuiScreenActionResolver(
      ClickGuiScreen clickGuiScreen2,
      TextFieldComponent textFieldComponent3,
      ClickGuiScreenActionSupplier clickGuiScreenActionSuppli2,
      TextFieldComponent textFieldComponent22,
      ImageButtonComponent imageButtonComponent2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
    this.textFieldComponent = textFieldComponent3;
    this.clickGuiScreenActionSuppli = clickGuiScreenActionSuppli2;
    this.textFieldComponent2 = textFieldComponent22;
    this.imageButtonComponent = imageButtonComponent2;
  }

  @Override
  public final boolean matchesTextFieldComponent(
      TextFieldComponent textFieldComponent3, boolean flag) {
    if (flag) {
      if (IdentifierParser.matchesProtectedCharSeque(
              this.textFieldComponent.getProtectedCharSequence(),
              this.clickGuiScreenActionSuppli.protectedString2)
          && IdentifierParser.matchesProtectedCharSeque(
              this.textFieldComponent2.getProtectedCharSequence(),
              this.clickGuiScreenActionSuppli.protectedString)) {
        this.imageButtonComponent.index18 = 1;
      } else {
        this.imageButtonComponent.index18 = 3;
      }
    }

    return false;
  }
}
