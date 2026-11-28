package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.FlexPanelContainer;
import com.doomsdayclient.gui.component.GuiComponent;
import com.doomsdayclient.gui.component.ListItemComponent;
import com.doomsdayclient.gui.component.RangeSliderListener;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.FastArrayList;

public final class ClickGuiRangeSliderAction implements RangeSliderListener {
  private final ClickGuiScreen clickGuiScreen;

  public ClickGuiRangeSliderAction(ClickGuiScreen clickGuiScreen2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
  }

  @Override
  public final void execute() {
    FastArrayList fastArrayList = new FastArrayList();
    FastArrayList fastArrayList2 = this.clickGuiScreen.sliderTrackComponent.getFastArrayList2();

    for (int index = 0; index < fastArrayList2.getIndex(); index++) {
      GuiComponent flexPanelContainer;
      if ((flexPanelContainer = (GuiComponent) fastArrayList2.getObject(index))
          instanceof FlexPanelContainer) {
        FastArrayList fastArrayList3 = ((FlexPanelContainer) flexPanelContainer).getFastArrayList();

        for (int index2 = 0; index2 < fastArrayList3.getIndex(); index2++) {
          GuiComponent listItemComponent;
          if ((listItemComponent = (GuiComponent) fastArrayList3.getObject(index2))
              instanceof ListItemComponent) {
            ListItemComponent listItemComponent2 = (ListItemComponent) listItemComponent;
            fastArrayList.matchesObject(
                new ProtectedString(listItemComponent2.getProtectedCharSequence()));
          }
        }
      }
    }

    this.clickGuiScreen.moduleManager.profileManager.matchesFastArrayList(fastArrayList);
  }
}
