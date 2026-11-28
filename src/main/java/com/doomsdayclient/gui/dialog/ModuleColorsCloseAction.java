package com.doomsdayclient.gui.dialog;

import com.doomsdayclient.gui.click.ClickGuiScreen;
import com.doomsdayclient.gui.component.ButtonClickListener;
import com.doomsdayclient.gui.component.CheckboxComponent;
import com.doomsdayclient.gui.component.ClickGuiRootPanel;
import com.doomsdayclient.gui.component.ComboBoxComponent;
import com.doomsdayclient.gui.component.GuiComponent;
import com.doomsdayclient.gui.component.ListItemComponent;
import com.doomsdayclient.gui.component.TextFieldComponent;
import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.gui.theme.DialogStylePalette;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ProfileManager;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public final class ModuleColorsCloseAction implements ButtonClickListener {
  private final ModuleColorsDialog moduleColorsDialog;
  private final TextFieldComponent textFieldComponent;
  private final ClickGuiRootPanel clickGuiRootPanel;
  private final ProfileManager profileManager;
  private final ComboBoxComponent comboBoxComponent;
  private final ComboBoxComponent comboBoxComponent2;
  private final CheckboxComponent checkboxComponent;
  private final ClickGuiScreen clickGuiScreen;
  private final ListItemComponent listItemComponent;

  public ModuleColorsCloseAction(
      ModuleColorsDialog moduleColorsDialog2,
      TextFieldComponent textFieldComponent2,
      ClickGuiRootPanel clickGuiRootPanel2,
      ProfileManager profileManager2,
      ComboBoxComponent comboBoxComponent3,
      ComboBoxComponent comboBoxComponent22,
      CheckboxComponent checkboxComponent2,
      ClickGuiScreen clickGuiScreen2,
      ListItemComponent listItemComponent2) {
    super();
    this.moduleColorsDialog = moduleColorsDialog2;
    this.textFieldComponent = textFieldComponent2;
    this.clickGuiRootPanel = clickGuiRootPanel2;
    this.profileManager = profileManager2;
    this.comboBoxComponent = comboBoxComponent3;
    this.comboBoxComponent2 = comboBoxComponent22;
    this.checkboxComponent = checkboxComponent2;
    this.clickGuiScreen = clickGuiScreen2;
    this.listItemComponent = listItemComponent2;
  }

  @Override
  public final void applyGuiComponent(
      GuiComponent guiComponent,
      float floatValue,
      float floatValue2,
      KeyNameRegistry keyNameRegistry) {
    ProtectedString text;
    if ((text = this.textFieldComponent.getProtectedString()).getInt() == 0) {
      this.clickGuiRootPanel.setDialogStylePalette(
          new DialogStylePalette(
              this.textFieldComponent,
              StringTable.STR_CONFIG_NAME_IS_EMPTY,
              3200,
              ClickGuiTheme.CLICK_GUI_THEME2,
              new ClickGuiTheme(0.0F, 0.0F, 0.0F, 0.85F)));
    } else if (this.profileManager.supportsProtectedString(text)) {
      this.clickGuiRootPanel.setDialogStylePalette(
          new DialogStylePalette(
              this.textFieldComponent,
              StringTable.STR_CONFIG_WITH_THIS_NAME_ALREADY_EXIS,
              3200,
              ClickGuiTheme.CLICK_GUI_THEME2,
              new ClickGuiTheme(0.0F, 0.0F, 0.0F, 0.85F)));
    } else {
      try {
        if (this.profileManager.matchesJsonObject(
            this.moduleColorsDialog.jsonObject2,
            text,
            this.comboBoxComponent.getIndex17(),
            this.comboBoxComponent2.getIndex17(),
            this.checkboxComponent == null ? false : this.checkboxComponent.isInitialized())) {
          this.clickGuiScreen.clickGuiRootPanel.applyGuiComponent(this.moduleColorsDialog);
          this.clickGuiScreen.flexPanelContainer = null;
          this.clickGuiScreen.flexPanelContainer4.applyBoolean(true);
          this.clickGuiScreen.configTagContainer.applyBoolean(true);
        } else {
          this.listItemComponent.setProtectedCharSeque(StringTable.STR_UNKNOWN_IMPORT_ERROR);
        }
      } catch (Throwable exception) {
        ClientLog.applyThrowable(exception);
        this.listItemComponent.setProtectedCharSeque(new ProtectedString(exception.getMessage()));
      }
    }
  }
}
