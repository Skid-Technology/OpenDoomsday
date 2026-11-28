package com.doomsdayclient.gui.component;

import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.util.collections.CaseInsensitiveMap;
import com.doomsdayclient.util.collections.CollectionPredicate;
import java.util.Iterator;

public final class ConfigTagContainer extends FlexPanelContainer {
  private CaseInsensitiveMap caseInsensitiveMap = new CaseInsensitiveMap();
  private ClickGuiTheme clickGuiTheme2;
  private int index17;
  private boolean ready;
  private int index18;

  public ConfigTagContainer() {}

  public ConfigTagContainer(float floatValue, float floatValue2) {
    this.updateFloat(floatValue, 0.0F, floatValue2, 16.0F);
  }

  public final void applyTooltipComponent(
      TooltipComponent tooltipComponent, FlexPanelContainer flexPanelContainer) {
    if (this.caseInsensitiveMap.getObject(tooltipComponent) == null) {
      this.caseInsensitiveMap.createObject(tooltipComponent, flexPanelContainer);
      tooltipComponent.dispatch(this.index18, 0.0F);
      this.matchesGuiComponent(tooltipComponent);
      this.index18 = (int) (this.index18 + (tooltipComponent.getZ2() + 0.0F));
      if (this.caseInsensitiveMap.getInt() == 1) {
        tooltipComponent.loaded = true;
        flexPanelContainer.applyBoolean(true);
      } else {
        tooltipComponent.loaded = false;
        flexPanelContainer.applyBoolean(false);
      }
    }
  }

  @Override
  public final void writeFloat(float floatValue, float floatValue2) {
    super.writeFloat(floatValue, floatValue2);
  }

  public final void setTooltipComponent(TooltipComponent tooltipComponent) {
    int intValue = 0;
    int intValue2 = 0;
    int count2 = 0;
    GuiContainer object2 = null;
    GuiContainer object22 = null;

    for (Iterator index19 = this.caseInsensitiveMap.iterator(); index19.hasNext(); count2++) {
      CollectionPredicate item;
      if (((TooltipComponent) (item = (CollectionPredicate) index19.next()).object).loaded) {
        intValue = count2;
        object2 = (GuiContainer) item.object2;
      } else if (item.object == tooltipComponent) {
        intValue2 = count2;
        object22 = (GuiContainer) item.object2;
      }
    }

    if (object22 != null && object2 != null) {
      if (intValue2 > intValue) {
        if (object22 instanceof OptionItemRenderer
            && ((OptionItemRenderer) object22).getInt() == 12) {
          object22.index15 = 16;
          object22.index16 = 0;
        }

        if (object2 instanceof OptionItemRenderer
            && ((OptionItemRenderer) object2).getInt() == 12) {
          object2.index16 = 15;
          object2.index15 = 0;
        }
      } else if (intValue2 < intValue) {
        if (object22 instanceof OptionItemRenderer
            && ((OptionItemRenderer) object22).getInt() == 12) {
          object22.index15 = 15;
          object22.index16 = 0;
        }

        if (object2 instanceof OptionItemRenderer
            && ((OptionItemRenderer) object2).getInt() == 12) {
          object2.index16 = 16;
          object2.index15 = 0;
        }
      }
    }

    Iterator iterator = this.caseInsensitiveMap.iterator();

    while (iterator.hasNext()) {
      CollectionPredicate item2;
      if ((item2 = (CollectionPredicate) iterator.next()).object == tooltipComponent) {
        GuiContainer object23 = (GuiContainer) item2.object2;
        ((TooltipComponent) item2.object).clickGuiTheme4 = this.clickGuiTheme2;
        ((TooltipComponent) item2.object).loaded = true;
        object23.applyBoolean(true);
        if (object23.isCancelled()) {
          object23.dispatch(
              (object23.getGuiContainer().getZ2() - object23.getZ2()) / 2.0F,
              (object23.getGuiContainer().getWidth() - object23.getWidth()) / 2.0F);
        }
      } else {
        ((TooltipComponent) item2.object).loaded = false;
        ((TooltipComponent) item2.object).clickGuiTheme4 = null;
        ((GuiContainer) item2.object2).applyBoolean(false);
      }
    }
  }

  public final void setClickGuiTheme2(ClickGuiTheme clickGuiTheme22) {
    this.clickGuiTheme2 = clickGuiTheme22;
  }
}
