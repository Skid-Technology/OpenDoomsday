package com.doomsdayclient.gui.dialog;

import com.doomsdayclient.gui.click.ClickGuiScreen;
import com.doomsdayclient.gui.component.ButtonClickListener;
import com.doomsdayclient.gui.component.CheckboxComponent;
import com.doomsdayclient.gui.component.ClickGuiRootPanel;
import com.doomsdayclient.gui.component.GuiComponent;
import com.doomsdayclient.gui.component.ListItemComponent;
import com.doomsdayclient.gui.component.TextFieldComponent;
import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.gui.theme.DialogStylePalette;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public final class ExportConfigSubmitAction implements ButtonClickListener {
  private final ExportConfigDialog exportConfigDialog;
  private final TextFieldComponent textFieldComponent;
  private final ClickGuiRootPanel clickGuiRootPanel;
  private final ListItemComponent listItemComponent;
  private final ClickGuiScreen clickGuiScreen;
  private final CheckboxComponent checkboxComponent;
  private final CheckboxComponent checkboxComponent2;
  private final CheckboxComponent checkboxComponent3;
  private final ProtectedString protectedString;

  public ExportConfigSubmitAction(
      ExportConfigDialog exportConfigDialog2,
      TextFieldComponent textFieldComponent2,
      ClickGuiRootPanel clickGuiRootPanel2,
      ListItemComponent listItemComponent2,
      ClickGuiScreen clickGuiScreen2,
      CheckboxComponent checkboxComponent4,
      CheckboxComponent checkboxComponent22,
      CheckboxComponent checkboxComponent32,
      ProtectedString protectedString2) {
    super();
    this.exportConfigDialog = exportConfigDialog2;
    this.textFieldComponent = textFieldComponent2;
    this.clickGuiRootPanel = clickGuiRootPanel2;
    this.listItemComponent = listItemComponent2;
    this.clickGuiScreen = clickGuiScreen2;
    this.checkboxComponent = checkboxComponent4;
    this.checkboxComponent2 = checkboxComponent22;
    this.checkboxComponent3 = checkboxComponent32;
    this.protectedString = protectedString2;
  }

  @Override
  public final void applyGuiComponent(
      GuiComponent guiComponent,
      float floatValue,
      float floatValue2,
      KeyNameRegistry keyNameRegistry) {
    if (this.textFieldComponent.getProtectedString().getInt() == 0) {
      this.clickGuiRootPanel.setDialogStylePalette(
          new DialogStylePalette(
              this.textFieldComponent,
              StringTable.STR_CONFIG_NAME_IS_EMPTY,
              3200,
              ClickGuiTheme.CLICK_GUI_THEME2,
              new ClickGuiTheme(0.0F, 0.0F, 0.0F, 0.85F)));
    } else {
      this.listItemComponent.setProtectedCharSeque(ProtectedString.PROTECTED_STRING2);
      this.exportConfigDialog.applyBoolean(false);
      this.clickGuiScreen.flexPanelContainer = null;
      AuthDialogContainer authDialogContaine = this.clickGuiScreen.getAuthDialogContaine();
      ProtectedString exporting = StringTable.STR_EXPORTING;
      if (exporting == null) {
        authDialogContaine.listItemComponent.setProtectedCharSeque(StringTable.STR_EMPTY4);
      } else {
        authDialogContaine.listItemComponent.setProtectedCharSeque(exporting);
      }

      boolean flag = this.checkboxComponent != null && this.checkboxComponent.isInitialized();
      boolean flag2 = this.checkboxComponent2 != null && this.checkboxComponent2.isInitialized();
      boolean flag3 = this.checkboxComponent3 != null && this.checkboxComponent3.isInitialized();
      new ExportConfigTask(
              this,
              this.clickGuiScreen,
              this.protectedString,
              this.textFieldComponent,
              flag,
              flag2,
              flag3,
              this.listItemComponent,
              this.clickGuiRootPanel)
          .tick();
    }
  }

  public static ExportConfigDialog getExportConfigDialog(
      ExportConfigSubmitAction exportConfigSubmitAction) {
    return exportConfigSubmitAction.exportConfigDialog;
  }
}
