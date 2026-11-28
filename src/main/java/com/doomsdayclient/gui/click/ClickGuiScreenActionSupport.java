package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.ColorHexInputActionEntryAdapter;
import com.doomsdayclient.gui.component.ModuleToggleCard;
import com.doomsdayclient.gui.component.NumberSliderComponent;
import com.doomsdayclient.gui.component.TextFieldComponent;
import com.doomsdayclient.text.IdentifierParser;

public final class ClickGuiScreenActionSupport implements ColorHexInputActionEntryAdapter {
  private final ClickGuiScreen clickGuiScreen;
  private final NumberSliderComponent numberSliderComponent;

  public ClickGuiScreenActionSupport(
      ClickGuiScreen clickGuiScreen2, NumberSliderComponent numberSliderComponent2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
    this.numberSliderComponent = numberSliderComponent2;
  }

  @Override
  public final boolean matchesTextFieldComponent(
      TextFieldComponent textFieldComponent, boolean flag) {
    if (flag) {
      for (int index = 0; index < this.clickGuiScreen.fastArrayList.getIndex(); index++) {
        ((ModuleToggleCard) this.clickGuiScreen.fastArrayList.getObject(index)).applyBoolean(false);
      }

      if (textFieldComponent.getProtectedCharSequence().getInt() > 0) {
        for (int index2 = 0; index2 < this.clickGuiScreen.fastArrayList.getIndex(); index2++) {
          ModuleToggleCard moduleToggleCard;
          if (IdentifierParser.matchesProtectedString(
              (moduleToggleCard =
                      (ModuleToggleCard) this.clickGuiScreen.fastArrayList.getObject(index2))
                  .moduleFactory
                  .protectedString,
              textFieldComponent.getProtectedCharSequence())) {
            moduleToggleCard.applyBoolean(true);
          }
        }
      }

      this.numberSliderComponent.setClickGuiScreenActi(
          new ClickGuiScreenActionIndexPredicateAction(this, textFieldComponent));
    }

    return false;
  }
}
