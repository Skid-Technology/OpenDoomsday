package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.ClickGuiRootPanel;
import com.doomsdayclient.gui.component.ModuleToggleCard;
import com.doomsdayclient.gui.component.NumberSliderComponent;
import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;

public final class ClickGuiScreenActionTracker extends ModuleToggleCard {
  private final ClickGuiScreen clickGuiScreen;
  private final NumberSliderComponent numberSliderComponent;
  private final ClickGuiRootPanel clickGuiRootPanel;

  private long address;

  public ClickGuiScreenActionTracker(
      ClickGuiScreen clickGuiScreen2,
      ModuleFactory moduleFactory2,
      float floatValue,
      float floatValue2,
      NumberSliderComponent numberSliderComponent2,
      ClickGuiRootPanel clickGuiRootPanel2) {
    super(moduleFactory2, 0.0F, floatValue, floatValue2);
    this.clickGuiScreen = clickGuiScreen2;
    this.numberSliderComponent = numberSliderComponent2;
    this.clickGuiRootPanel = clickGuiRootPanel2;
  }

  @Override
  public final void updateFloat(
      float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {
    super.updateFloat(floatValue, floatValue2, keyNameRegistry);
    byte byteValue = 0;
    if (keyNameRegistry == KeyCode.keyNameRegistry34) {
      FastArrayList fastArrayList2 = this.numberSliderComponent.getFastArrayList();

      for (int index17 = 0; index17 < fastArrayList2.getIndex(); index17++) {
        ModuleToggleCard moduleToggleCard;
        if (fastArrayList2.getObject(index17) instanceof ModuleToggleCard
            && (moduleToggleCard = (ModuleToggleCard) fastArrayList2.getObject(index17)) != this
            && moduleToggleCard.getScrollableListContainer() != null) {
          moduleToggleCard.getScrollableListContainer().applyBoolean(false);
        }
      }

      long address2;
      if ((address2 = this.clickGuiScreen.moduleManager.doomsDay.readLong()) - this.address
          < 300L) {
        byteValue = 1;
      }

      this.address = address2;
    }

    if (this.getIndex17() > 0 && this.hasReady()) {
      if (super.scrollableListContainer != null) {
        if (super.scrollableListContainer.hasActive()) {
          this.reset7();
          return;
        }

        this.reset6();
      }
    } else {
      if (keyNameRegistry == KeyCode.keyNameRegistry33) {
        if (super.moduleFactory.isActive5()) {
          try {
            super.moduleFactory.refresh();
          } catch (Throwable exception) {
            ClientLog.applyThrowable(exception);
            this.clickGuiScreen.moduleManager.doomsDay.terminal.setProtectedCharSeque(
                new ProtectedStringBuilder(StringTable.STR_ERROR_TOGGLE)
                    .appendProtectedCharSeque(super.moduleFactory.protectedString));
          }
        }
      } else if (keyNameRegistry == KeyCode.keyNameRegistry34
          && super.scrollableListContainer != null) {
        if (super.scrollableListContainer.hasActive()) {
          this.reset7();
        } else {
          this.reset6();
        }
      }

      if (keyNameRegistry == KeyCode.keyNameRegistry35 || byteValue != 0) {
        if (super.scrollableListContainer2 == null) {
          super.scrollableListContainer2 =
              this.clickGuiScreen.createScrollableListCont(super.moduleFactory, this, 1);
          super.scrollableListContainer2.applyBoolean(false);
        }

        super.scrollableListContainer2.applyBoolean(true);
        floatValue2 = this.clickGuiRootPanel.readFloat() / 2.0F;
        super.scrollableListContainer2.setFloat4(floatValue2);
        float red2;
        if ((red2 = this.clickGuiRootPanel.buildFloat() / 1.25F)
            > super.scrollableListContainer2.getRed()) {
          red2 = super.scrollableListContainer2.getRed();
        }

        super.scrollableListContainer2.setFloat8(red2);
        super.scrollableListContainer2.setFloat2(red2);
        super.scrollableListContainer2.dispatch(
            (this.clickGuiRootPanel.readFloat() - super.scrollableListContainer2.getZ2()) / 2.0F,
            (this.clickGuiRootPanel.buildFloat() - red2) / 2.0F);
        this.clickGuiScreen.scrollableListContainer = super.scrollableListContainer2;
        this.clickGuiScreen.flexPanelContainer3.applyBoolean(false);
        this.clickGuiScreen.configTagContainer.applyBoolean(false);
        this.clickGuiRootPanel.setGuiComponent(super.scrollableListContainer2);
      }
    }
  }
}
