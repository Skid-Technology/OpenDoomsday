package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.ModuleToggleCard;
import com.doomsdayclient.gui.component.TextFieldComponent;
import com.doomsdayclient.text.IdentifierParser;
import com.doomsdayclient.util.collections.IndexPredicate;

public final class ClickGuiScreenActionIndexPredicateAction implements IndexPredicate {
  private final ClickGuiScreenActionSupport clickGuiScreenActionSuppor;
  private final TextFieldComponent textFieldComponent;

  public ClickGuiScreenActionIndexPredicateAction(
      ClickGuiScreenActionSupport clickGuiScreenActionSuppor2,
      TextFieldComponent textFieldComponent2) {
    super();
    this.clickGuiScreenActionSuppor = clickGuiScreenActionSuppor2;
    this.textFieldComponent = textFieldComponent2;
  }

  @Override
  public final int createInt(Object first, Object second) {
    if (first instanceof ModuleToggleCard left && second instanceof ModuleToggleCard right) {
      com.doomsdayclient.text.ProtectedCharSequence query =
          this.textFieldComponent.getProtectedCharSequence();
      int leftMatch = IdentifierParser.createInt(left.moduleFactory.protectedString, query);
      int rightMatch = IdentifierParser.createInt(right.moduleFactory.protectedString, query);
      if (leftMatch >= 0 && rightMatch >= 0) {
        return Integer.compare(leftMatch, rightMatch);
      }
      if (leftMatch >= 0) {
        return 1;
      }
      if (rightMatch >= 0) {
        return -1;
      }
    }
    return 0;
  }
}
