package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.FlexPanelContainer;
import com.doomsdayclient.gui.component.GuiComponent;
import com.doomsdayclient.gui.component.ListItemComponent;
import com.doomsdayclient.gui.dialog.ConfigBrowserDialog;
import com.doomsdayclient.module.ConfigChangeListener;
import com.doomsdayclient.module.ProfileDescriptor;
import com.doomsdayclient.text.IdentifierParser;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.FastArrayList;

public final class ClickGuiConfigChangeAction implements ConfigChangeListener {
  private final ClickGuiScreen clickGuiScreen;

  public ClickGuiConfigChangeAction(ClickGuiScreen clickGuiScreen2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
  }

  @Override
  public final void applyProtectedString(ProtectedString text) {
    FastArrayList fastArrayList = this.clickGuiScreen.sliderTrackComponent.getFastArrayList();

    for (int index = 0; index < fastArrayList.getIndex(); index++) {
      GuiComponent configBrowserDialog;
      if ((configBrowserDialog = (GuiComponent) fastArrayList.getObject(index))
          instanceof ConfigBrowserDialog) {
        ConfigBrowserDialog configBrowserDialog2;
        (configBrowserDialog2 = (ConfigBrowserDialog) configBrowserDialog)
            .setClickGuiTheme(this.clickGuiScreen.clickGuiTheme3);
        configBrowserDialog2.imageButtonComponent.index18 = 6;
        FastArrayList fastArrayList2 = configBrowserDialog2.getFastArrayList();

        for (int index2 = 0; index2 < fastArrayList2.getIndex(); index2++) {
          GuiComponent listItemComponent;
          if ((listItemComponent = (GuiComponent) fastArrayList2.getObject(index2))
                  instanceof ListItemComponent
              && IdentifierParser.matchesProtectedCharSeque(
                  ((ListItemComponent) listItemComponent).getProtectedCharSequence(), text)) {
            configBrowserDialog2.setClickGuiTheme(this.clickGuiScreen.clickGuiTheme4);
            configBrowserDialog2.imageButtonComponent.index18 = 7;
            break;
          }
        }
      }
    }
  }

  @Override
  public final void setProtectedString(ProtectedString protectedString) {
    FastArrayList fastArrayList = this.clickGuiScreen.sliderTrackComponent.getFastArrayList();

    for (int index = 0; index < fastArrayList.getIndex(); index++) {
      GuiComponent flexPanelContainer;
      if ((flexPanelContainer = (GuiComponent) fastArrayList.getObject(index))
          instanceof FlexPanelContainer) {
        FastArrayList fastArrayList2 = ((FlexPanelContainer) flexPanelContainer).getFastArrayList();

        for (int index2 = 0; index2 < fastArrayList2.getIndex(); index2++) {
          GuiComponent listItemComponent;
          if ((listItemComponent = (GuiComponent) fastArrayList2.getObject(index2))
                  instanceof ListItemComponent
              && IdentifierParser.matchesProtectedCharSeque(
                  ((ListItemComponent) listItemComponent).getProtectedCharSequence(),
                  protectedString)) {
            this.clickGuiScreen.sliderTrackComponent.containsGuiComponent(flexPanelContainer);
            break;
          }
        }
      }
    }
  }

  @Override
  public final void setProfileDescriptor(ProfileDescriptor profileDescriptor) {
    ConfigBrowserDialog configBrowserDialo =
        ClickGuiScreen.createConfigBrowserDialo(
            this.clickGuiScreen,
            profileDescriptor.protectedString,
            this.clickGuiScreen.sliderTrackComponent.getZ2());
    this.clickGuiScreen.sliderTrackComponent.matchesGuiComponent(configBrowserDialo);
  }

  @Override
  public final void applyProtectedString(ProtectedString text, ProtectedString text2) {
    FastArrayList fastArrayList = this.clickGuiScreen.sliderTrackComponent.getFastArrayList();

    for (int index = 0; index < fastArrayList.getIndex(); index++) {
      GuiComponent flexPanelContainer;
      if ((flexPanelContainer = (GuiComponent) fastArrayList.getObject(index))
          instanceof FlexPanelContainer) {
        FastArrayList fastArrayList2 = ((FlexPanelContainer) flexPanelContainer).getFastArrayList();

        for (int index2 = 0; index2 < fastArrayList2.getIndex(); index2++) {
          GuiComponent listItemComponent;
          ListItemComponent listItemComponent2;
          if ((listItemComponent = (GuiComponent) fastArrayList2.getObject(index2))
                  instanceof ListItemComponent
              && IdentifierParser.matchesProtectedCharSeque(
                  (listItemComponent2 = (ListItemComponent) listItemComponent)
                      .getProtectedCharSequence(),
                  text)) {
            listItemComponent2.setProtectedCharSeque(text2);
            break;
          }
        }
      }
    }
  }
}
