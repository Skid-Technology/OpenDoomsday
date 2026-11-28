package com.doomsdayclient.gui.dialog;

import com.doomsdayclient.gui.click.ClickGuiScreen;
import com.doomsdayclient.gui.component.DialogModalOverlay;
import com.doomsdayclient.gui.component.FlexPanelContainer;
import com.doomsdayclient.gui.component.ListItemComponent;
import com.doomsdayclient.gui.component.TextFieldComponent;
import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public final class ExportSuccessDialog extends FlexPanelContainer {
  public ExportSuccessDialog(ProtectedString text, ClickGuiScreen clickGuiScreen) {
    this.setProgress(180.0F);
    this.setFactor(230.0F);
    this.setMaxValue(0.75F);
    this.setLineWidth(0.75F);
    this.reset5();
    super.initialized = false;
    this.setDialogModalOverlay(new DialogModalOverlay(2.0F));
    this.applyFloat2(230.0F, 180.0F);
    this.setClickGuiTheme(clickGuiScreen.clickGuiTheme3);
    ListItemComponent listItemComponent;
    (listItemComponent = new ListItemComponent()).setFloat4(226.0F);
    listItemComponent.setFloat2(16.0F);
    listItemComponent.dispatch(0.0F, 160.0F);
    listItemComponent.setProtectedCharSeque(StringTable.STR_OK);
    listItemComponent.reset5();
    listItemComponent.applyInt(1);
    listItemComponent.setInt(13);
    listItemComponent.setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
    listItemComponent.setClickGuiTheme(ClickGuiTheme.CLICK_GUI_THEME9);
    listItemComponent.setClickGuiTheme2(ClickGuiTheme.CLICK_GUI_THEME5);
    listItemComponent.buttonClickListener = new ExportCopyIdAction(this, clickGuiScreen);
    this.matchesGuiComponent(listItemComponent);
    (listItemComponent = new ListItemComponent()).setFloat2(16.0F);
    float quotient = 176.0F / 2.0F;
    listItemComponent.dispatch(4.0F, 72.0F);
    listItemComponent.setProtectedCharSeque(StringTable.STR_CONFIG_IDENTIFIER);
    listItemComponent.setFloat4(
        clickGuiScreen.bitmapFontRenderer3.getFloat(listItemComponent.getProtectedCharSequence()));
    listItemComponent.applyInt(0);
    listItemComponent.setInt(13);
    listItemComponent.setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
    this.matchesGuiComponent(listItemComponent);
    ListItemComponent listItemComponent2;
    (listItemComponent2 = new ListItemComponent()).setProtectedCharSeque(StringTable.STR_COPY);
    listItemComponent2.setFloat4(
        clickGuiScreen.bitmapFontRenderer3.getFloat(listItemComponent2.getProtectedCharSequence())
            + 8.0F);
    listItemComponent2.setFloat2(16.0F);
    float difference = 226.0F - listItemComponent2.getZ2() - 4.0F;
    quotient = 176.0F / 2.0F;
    listItemComponent2.dispatch(difference, 72.0F);
    listItemComponent2.reset5();
    listItemComponent2.applyInt(1);
    listItemComponent2.setInt(13);
    listItemComponent2.setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
    listItemComponent2.setClickGuiTheme(ClickGuiTheme.CLICK_GUI_THEME9);
    listItemComponent2.setClickGuiTheme2(ClickGuiTheme.CLICK_GUI_THEME5);
    ListItemComponent listItemComponent3;
    (listItemComponent3 = new ListItemComponent()).setFloat2(16.0F);
    listItemComponent3.dispatch(4.0F, 176.0F / 2.0F);
    listItemComponent3.setFloat4(226.0F);
    listItemComponent3.applyInt(1);
    listItemComponent3.setInt(13);
    listItemComponent3.setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
    listItemComponent3.applyClickGuiTheme(ClickGuiTheme.CLICK_GUI_THEME3);
    this.matchesGuiComponent(listItemComponent3);
    listItemComponent2.buttonClickListener =
        new ExportCopyAction(this, clickGuiScreen, text, listItemComponent3);
    this.matchesGuiComponent(listItemComponent2);
    float difference2 =
        listItemComponent2.getX() - listItemComponent.getX() - listItemComponent.getZ2();
    TextFieldComponent textFieldComponent;
    (textFieldComponent = new TextFieldComponent()).setFloat4(difference2);
    textFieldComponent.setFloat2(18.0F);
    difference = listItemComponent.getX() + listItemComponent.getZ2();
    quotient = 176.0F / 2.0F;
    textFieldComponent.dispatch(difference, 72.0F);
    textFieldComponent.setAccountStatusHeade(null);
    textFieldComponent.reset8();
    textFieldComponent.setInt(13);
    textFieldComponent.setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
    textFieldComponent.applyProtectedCharSeque(text);
    textFieldComponent.ready = true;
    this.matchesGuiComponent(textFieldComponent);
  }
}
