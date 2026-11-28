package com.doomsdayclient.gui.dialog;

import com.doomsdayclient.gui.click.ClickGuiScreen;
import com.doomsdayclient.gui.component.ButtonClickListener;
import com.doomsdayclient.gui.component.GuiComponent;
import com.doomsdayclient.gui.component.ListItemComponent;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public final class ExportCopyAction implements ButtonClickListener {
  private final ExportSuccessDialog exportSuccessDialog;
  private final ClickGuiScreen clickGuiScreen;
  private final ProtectedString protectedString;
  private final ListItemComponent listItemComponent;

  public ExportCopyAction(
      ExportSuccessDialog exportSuccessDialog2,
      ClickGuiScreen clickGuiScreen2,
      ProtectedString protectedString2,
      ListItemComponent listItemComponent2) {
    super();
    this.exportSuccessDialog = exportSuccessDialog2;
    this.clickGuiScreen = clickGuiScreen2;
    this.protectedString = protectedString2;
    this.listItemComponent = listItemComponent2;
  }

  @Override
  public final void applyGuiComponent(
      GuiComponent guiComponent,
      float floatValue,
      float floatValue2,
      KeyNameRegistry keyNameRegistry) {
    this.clickGuiScreen.moduleManager.clickGui.setString(this.protectedString.readString());
    this.listItemComponent.setProtectedCharSeque(StringTable.STR_COPIED);
  }
}
