package com.doomsdayclient.gui.component;

import com.doomsdayclient.util.collections.IndexPredicate;

public final class SliderMaxValuePredicate implements IndexPredicate {
  private final NumberSliderComponent numberSliderComponent;

  public SliderMaxValuePredicate(NumberSliderComponent numberSliderComponent2) {
    super();
    this.numberSliderComponent = numberSliderComponent2;
  }

  @Override
  public final int createInt(Object first, Object second) {
    if (first instanceof ModuleToggleCard left
        && second instanceof ModuleToggleCard right
        && left.getAbstractFontRenderer() != null
        && right.getAbstractFontRenderer() != null) {
      return left.moduleFactory.protectedString.fromProtectedString(
          right.moduleFactory.protectedString);
    }
    return 0;
  }
}
