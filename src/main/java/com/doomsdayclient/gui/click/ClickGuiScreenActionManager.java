package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.GuiComponent;
import com.doomsdayclient.gui.component.GuiComponentEntry;
import com.doomsdayclient.gui.component.ModuleToggleCard;
import com.doomsdayclient.gui.component.NumberSliderComponent;

public final class ClickGuiScreenActionManager implements GuiComponentEntry {
  private final ClickGuiScreen clickGuiScreen;
  private final NumberSliderComponent numberSliderComponent;

  public ClickGuiScreenActionManager(
      ClickGuiScreen clickGuiScreen2, NumberSliderComponent numberSliderComponent2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
    this.numberSliderComponent = numberSliderComponent2;
  }

  @Override
  public final void setGuiComponent(GuiComponent guiComponent) {
    if (guiComponent.hasActive()) {
      for (int index = 0;
          index < this.numberSliderComponent.getFastArrayList().getIndex();
          index++) {
        GuiComponent moduleToggleCard;
        if ((moduleToggleCard =
                (GuiComponent) this.numberSliderComponent.getFastArrayList().getObject(index))
            instanceof ModuleToggleCard) {
          ModuleToggleCard moduleToggleCard2;
          (moduleToggleCard2 = (ModuleToggleCard) moduleToggleCard)
              .getScrollableListContainer()
              .dispatch(
                  moduleToggleCard2.getScrollableListContainer().getX() + guiComponent.getZ2(),
                  moduleToggleCard2.getScrollableListContainer().getY());
        }
      }
    } else {
      for (int index2 = 0;
          index2 < this.numberSliderComponent.getFastArrayList().getIndex();
          index2++) {
        GuiComponent moduleToggleCard3;
        if ((moduleToggleCard3 =
                (GuiComponent) this.numberSliderComponent.getFastArrayList().getObject(index2))
            instanceof ModuleToggleCard) {
          ModuleToggleCard moduleToggleCard4;
          (moduleToggleCard4 = (ModuleToggleCard) moduleToggleCard3)
              .getScrollableListContainer()
              .dispatch(
                  moduleToggleCard4.getScrollableListContainer().getX() - guiComponent.getZ2(),
                  moduleToggleCard4.getScrollableListContainer().getY());
        }
      }
    }
  }
}
