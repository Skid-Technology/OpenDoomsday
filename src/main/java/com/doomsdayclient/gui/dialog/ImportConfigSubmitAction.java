package com.doomsdayclient.gui.dialog;

import com.doomsdayclient.gui.click.ClickGuiScreen;
import com.doomsdayclient.gui.component.ButtonClickListener;
import com.doomsdayclient.gui.component.ClickGuiRootPanel;
import com.doomsdayclient.gui.component.GuiComponent;
import com.doomsdayclient.gui.component.ListItemComponent;
import com.doomsdayclient.gui.component.TextFieldComponent;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.module.ModuleManager;

public final class ImportConfigSubmitAction implements ButtonClickListener {
  private final ImportConfigDialog importConfigDialog;
  private final ListItemComponent listItemComponent;
  private final TextFieldComponent textFieldComponent;
  private final ClickGuiRootPanel clickGuiRootPanel;
  private final ModuleManager moduleManager;
  private final ClickGuiScreen clickGuiScreen;

  public ImportConfigSubmitAction(
      ImportConfigDialog importConfigDialog2,
      ListItemComponent listItemComponent2,
      TextFieldComponent textFieldComponent2,
      ClickGuiRootPanel clickGuiRootPanel2,
      ModuleManager moduleManager2,
      ClickGuiScreen clickGuiScreen2) {
    super();
    this.importConfigDialog = importConfigDialog2;
    this.listItemComponent = listItemComponent2;
    this.textFieldComponent = textFieldComponent2;
    this.clickGuiRootPanel = clickGuiRootPanel2;
    this.moduleManager = moduleManager2;
    this.clickGuiScreen = clickGuiScreen2;
  }

  @Override
  public final void applyGuiComponent(
      GuiComponent guiComponent,
      float floatValue,
      float floatValue2,
      KeyNameRegistry keyNameRegistry) {
    new ImportConfigTask(
            this,
            this.listItemComponent,
            this.textFieldComponent,
            this.clickGuiRootPanel,
            this.moduleManager,
            this.clickGuiScreen)
        .tick();
  }

  public static ImportConfigDialog getImportConfigDialog(
      ImportConfigSubmitAction importConfigSubmitAction) {
    return importConfigSubmitAction.importConfigDialog;
  }
}
