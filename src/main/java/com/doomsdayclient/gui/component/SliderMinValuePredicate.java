package com.doomsdayclient.gui.component;

import com.doomsdayclient.util.collections.IndexPredicate;

public final class SliderMinValuePredicate implements IndexPredicate {
  private final NumberSliderComponent numberSliderComponent;

  public SliderMinValuePredicate(NumberSliderComponent numberSliderComponent2) {
    super();
    this.numberSliderComponent = numberSliderComponent2;
  }

  @Override
  public final int createInt(Object first, Object second) {
    if (first instanceof ModuleToggleCard left
        && second instanceof ModuleToggleCard right
        && left.getAbstractFontRenderer() != null
        && right.getAbstractFontRenderer() != null) {
      int leftWidth = left.getAbstractFontRenderer().getInt(left.moduleFactory.protectedString);
      int rightWidth = right.getAbstractFontRenderer().getInt(right.moduleFactory.protectedString);
      return Integer.compare(rightWidth, leftWidth);
    }
    return 0;
  }
}
