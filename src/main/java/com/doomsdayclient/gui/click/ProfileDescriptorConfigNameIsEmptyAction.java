package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.ButtonClickListener;
import com.doomsdayclient.gui.component.FlexPanelContainer;
import com.doomsdayclient.gui.component.GuiComponent;
import com.doomsdayclient.gui.component.SettingRowPanel;
import com.doomsdayclient.gui.component.TextFieldComponent;
import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.gui.theme.DialogStylePalette;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.module.ProfileDescriptor;
import com.doomsdayclient.text.IdentifierParser;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;

public final class ProfileDescriptorConfigNameIsEmptyAction implements ButtonClickListener {
  private final ClickGuiScreen clickGuiScreen;
  private final TextFieldComponent textFieldComponent;
  private final ProfileDescriptor profileDescriptor;
  private final SettingRowPanel settingRowPanel;

  public ProfileDescriptorConfigNameIsEmptyAction(
      ClickGuiScreen clickGuiScreen2,
      TextFieldComponent textFieldComponent2,
      ProfileDescriptor profileDescriptor2,
      SettingRowPanel settingRowPanel2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
    this.textFieldComponent = textFieldComponent2;
    this.profileDescriptor = profileDescriptor2;
    this.settingRowPanel = settingRowPanel2;
  }

  @Override
  public final void applyGuiComponent(
      GuiComponent guiComponent,
      float floatValue,
      float floatValue2,
      KeyNameRegistry keyNameRegistry) {
    ProtectedCharSequence protectedCharSequence;
    if ((protectedCharSequence = this.textFieldComponent.getProtectedCharSequence()) != null
        && protectedCharSequence.getInt() != 0) {
      ProtectedString protectedString = new ProtectedString(protectedCharSequence);
      if ((this.profileDescriptor != null
                  && !this.profileDescriptor.protectedString.matchesProtectedCharSeque(
                      protectedString)
              || this.profileDescriptor == null)
          && this.clickGuiScreen.moduleManager.profileManager.supportsProtectedString(
              protectedString)) {
        this.clickGuiScreen.clickGuiRootPanel.setDialogStylePalette(
            new DialogStylePalette(
                this.textFieldComponent,
                StringTable.STR_CONFIG_WITH_THIS_NAME_ALREADY_EXIS,
                4500,
                ClickGuiTheme.CLICK_GUI_THEME2,
                new ClickGuiTheme(0.0F, 0.0F, 0.0F, 0.85F)));
      } else if (this.profileDescriptor != null
          && !this.profileDescriptor.protectedString.matchesProtectedCharSeque(protectedString)
          && !this.clickGuiScreen.moduleManager.profileManager.matchesProtectedString(
              this.profileDescriptor.protectedString, protectedString)) {
        this.clickGuiScreen.clickGuiRootPanel.setDialogStylePalette(
            new DialogStylePalette(
                this.textFieldComponent,
                StringTable.STR_UNKNOWN_ERROR,
                4000,
                ClickGuiTheme.CLICK_GUI_THEME2,
                new ClickGuiTheme(0.0F, 0.0F, 0.0F, 0.85F)));
      } else {
        ProfileDescriptor profileDescriptor2;
        (profileDescriptor2 = new ProfileDescriptor()).protectedString = protectedString;
        FastArrayList fastArrayList = this.settingRowPanel.getFastArrayList();
        FastArrayList fastArrayList2 = new FastArrayList();

        for (int index = 0; index < fastArrayList.getIndex(); index++) {
          GuiComponent flexPanelContainer;
          if ((flexPanelContainer = (GuiComponent) fastArrayList.getObject(index))
              instanceof FlexPanelContainer) {
            FastArrayList fastArrayList3 =
                ((FlexPanelContainer) flexPanelContainer).getFastArrayList();

            for (int index2 = 0; index2 < fastArrayList3.getIndex(); index2++) {
              GuiComponent textFieldComponent2;
              ProtectedCharSequence protectedCharSequence2;
              if ((textFieldComponent2 = (GuiComponent) fastArrayList3.getObject(index2))
                      instanceof TextFieldComponent
                  && (protectedCharSequence2 =
                          ((TextFieldComponent) textFieldComponent2).getProtectedCharSequence())
                      != null
                  && protectedCharSequence2.getInt() > 0) {
                boolean duplicate = false;
                for (int nameIndex = 0; nameIndex < fastArrayList2.getIndex(); nameIndex++) {
                  if (IdentifierParser.matchesProtectedCharSeque(
                      (ProtectedCharSequence) fastArrayList2.getObject(nameIndex),
                      protectedCharSequence2)) {
                    duplicate = true;
                    break;
                  }
                }

                if (!duplicate) {
                  fastArrayList2.matchesObject(protectedCharSequence2);
                }
              }
            }
          }
        }

        if (fastArrayList2.getIndex() > 0) {
          profileDescriptor2.protectedStrings = new ProtectedString[fastArrayList2.getIndex()];

          for (int protectedStringIndex = 0;
              protectedStringIndex < profileDescriptor2.protectedStrings.length;
              protectedStringIndex++) {
            profileDescriptor2.protectedStrings[protectedStringIndex] =
                new ProtectedString(
                    (ProtectedCharSequence) fastArrayList2.getObject(protectedStringIndex));
          }
        }

        if (this.profileDescriptor == null) {
          this.clickGuiScreen.moduleManager.profileManager.supportsProfileDescriptor(
              profileDescriptor2);
        } else {
          this.clickGuiScreen.moduleManager.profileManager.matchesProfileDescriptor(
              profileDescriptor2);
        }

        ClickGuiScreen.applyClickGuiScreen(
            this.clickGuiScreen, this.clickGuiScreen.clickGuiRootPanel);
      }
    } else {
      this.clickGuiScreen.clickGuiRootPanel.setDialogStylePalette(
          new DialogStylePalette(
              this.textFieldComponent,
              StringTable.STR_CONFIG_NAME_IS_EMPTY,
              4000,
              ClickGuiTheme.CLICK_GUI_THEME2,
              new ClickGuiTheme(0.0F, 0.0F, 0.0F, 0.85F)));
    }
  }
}
