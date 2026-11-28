package com.doomsdayclient.gui.dialog;

import com.doomsdayclient.gui.click.ClickGuiScreen;
import com.doomsdayclient.gui.component.ClickGuiRootPanel;
import com.doomsdayclient.gui.component.DialogModalOverlay;
import com.doomsdayclient.gui.component.FlexPanelContainer;
import com.doomsdayclient.gui.component.ListItemComponent;
import com.doomsdayclient.gui.component.TextFieldComponent;
import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.text.StringTable;

public final class ImportConfigDialog extends FlexPanelContainer {
  public ImportConfigDialog(ClickGuiRootPanel clickGuiRootPanel, ModuleManager moduleManager) {
    ClickGuiScreen clickGuiScreen = moduleManager.clickGui.clickGuiScreen;
    this.setProgress(180.0F);
    this.setFactor(230.0F);
    this.setMaxValue(0.75F);
    this.setLineWidth(0.75F);
    this.reset5();
    this.setDialogModalOverlay(new DialogModalOverlay(2.0F));
    this.applyFloat2(230.0F, 180.0F);
    this.setClickGuiTheme(clickGuiScreen.clickGuiTheme3);
    ListItemComponent listItemComponent;
    (listItemComponent = new ListItemComponent()).setFloat4(226.0F);
    listItemComponent.setFloat2(16.0F);
    listItemComponent.dispatch(0.0F, 160.0F);
    listItemComponent.setProtectedCharSeque(StringTable.STR_IMPORT);
    listItemComponent.reset5();
    listItemComponent.applyInt(1);
    listItemComponent.setInt(13);
    listItemComponent.setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
    listItemComponent.setClickGuiTheme(ClickGuiTheme.CLICK_GUI_THEME9);
    listItemComponent.setClickGuiTheme2(ClickGuiTheme.CLICK_GUI_THEME5);
    ListItemComponent listItemComponent2;
    (listItemComponent2 = new ListItemComponent()).setFloat4(226.0F);
    listItemComponent2.setFloat2(16.0F);
    listItemComponent2.dispatch(0.0F, 144.0F);
    listItemComponent2.setProtectedCharSeque(StringTable.STR_EMPTY4);
    listItemComponent2.applyInt(1);
    listItemComponent2.setInt(13);
    listItemComponent2.setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
    listItemComponent2.applyClickGuiTheme(ClickGuiTheme.CLICK_GUI_THEME2);
    this.matchesGuiComponent(listItemComponent2);
    this.matchesGuiComponent(listItemComponent);
    float sum =
        clickGuiScreen.bitmapFontRenderer3.getFloat(StringTable.STR_INCLUDE_MODULES_COLORS) + 6.0F;
    float quotient = 176.0F / 2.0F;
    ListItemComponent listItemComponent3;
    (listItemComponent3 = new ListItemComponent()).setFloat4(sum);
    listItemComponent3.setFloat2(16.0F);
    listItemComponent3.dispatch(0.0F, 72.0F);
    listItemComponent3.setProtectedCharSeque(StringTable.STR_CONFIG_ID);
    listItemComponent3.setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
    this.matchesGuiComponent(listItemComponent3);
    TextFieldComponent textFieldComponent;
    (textFieldComponent = new TextFieldComponent(sum, 72.0F, 226.0F - sum, 16.0F))
        .setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
    textFieldComponent.setInt(7);
    textFieldComponent.applyInt(13);
    this.matchesGuiComponent(textFieldComponent);
    listItemComponent.buttonClickListener =
        new ImportConfigSubmitAction(
            this,
            listItemComponent2,
            textFieldComponent,
            clickGuiRootPanel,
            moduleManager,
            clickGuiScreen);
  }
}
