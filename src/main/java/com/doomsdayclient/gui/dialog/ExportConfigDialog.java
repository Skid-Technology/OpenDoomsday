package com.doomsdayclient.gui.dialog;

import com.doomsdayclient.gui.click.ClickGuiScreen;
import com.doomsdayclient.gui.component.CheckboxComponent;
import com.doomsdayclient.gui.component.ClickGuiRootPanel;
import com.doomsdayclient.gui.component.DialogModalOverlay;
import com.doomsdayclient.gui.component.FlexPanelContainer;
import com.doomsdayclient.gui.component.ListItemComponent;
import com.doomsdayclient.gui.component.TextFieldComponent;
import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.module.ProfileDescriptor;
import com.doomsdayclient.module.render.ClickGui;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public final class ExportConfigDialog extends FlexPanelContainer {
  public ExportConfigDialog(ProtectedString text, ClickGui clickGui) {
    ProfileDescriptor profileDescriptor =
        clickGui.moduleManager.profileManager.getProfileDescriptor(text);
    ClickGuiScreen clickGuiScreen = clickGui.clickGuiScreen;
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
    listItemComponent.setProtectedCharSeque(StringTable.STR_EXPORT);
    listItemComponent.reset5();
    listItemComponent.applyInt(1);
    listItemComponent.setInt(13);
    listItemComponent.setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
    listItemComponent.applyClickGuiTheme(clickGuiScreen.clickGuiTheme7);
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
    listItemComponent2.applyClickGuiTheme(clickGuiScreen.clickGuiTheme7);
    listItemComponent2.applyClickGuiTheme(ClickGuiTheme.CLICK_GUI_THEME2);
    ListItemComponent listItemComponent3;
    (listItemComponent3 = new ListItemComponent(0.0F, 0.0F, 226.0F, 16.0F))
        .setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
    listItemComponent3.applyClickGuiTheme(clickGuiScreen.clickGuiTheme7);
    listItemComponent3.setProtectedCharSeque(
        new ProtectedStringBuilder(StringTable.STR_EXPORT_CONFIG).appendProtectedCharSeque(text));
    listItemComponent3.applyInt(1);
    listItemComponent3.setInt(7);
    this.matchesGuiComponent(listItemComponent3);
    this.matchesGuiComponent(listItemComponent2);
    this.matchesGuiComponent(listItemComponent);
    float sum =
        clickGuiScreen.bitmapFontRenderer3.getFloat(StringTable.STR_INCLUDE_MODULES_COLORS) + 6.0F;
    ListItemComponent listItemComponent4;
    (listItemComponent4 = new ListItemComponent()).setFloat4(sum);
    listItemComponent4.setFloat2(16.0F);
    listItemComponent4.dispatch(0.0F, 16.0F);
    listItemComponent4.setProtectedCharSeque(StringTable.STR_CONFIG_NAME);
    listItemComponent4.setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
    listItemComponent4.applyClickGuiTheme(clickGuiScreen.clickGuiTheme7);
    this.matchesGuiComponent(listItemComponent4);
    TextFieldComponent textFieldComponent;
    (textFieldComponent = new TextFieldComponent(sum, 16.0F, 226.0F - sum, 16.0F))
        .setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
    textFieldComponent.applyClickGuiTheme(clickGuiScreen.clickGuiTheme7);
    textFieldComponent.setInt(7);
    textFieldComponent.applyInt(64);
    if (profileDescriptor != null) {
      textFieldComponent.applyProtectedCharSeque(text);
    }

    this.matchesGuiComponent(textFieldComponent);
    ListItemComponent listItemComponent5;
    (listItemComponent5 = new ListItemComponent()).setFloat4(sum);
    listItemComponent5.setFloat2(16.0F);
    listItemComponent5.dispatch(0.0F, 34.0F);
    listItemComponent5.setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
    listItemComponent5.applyClickGuiTheme(clickGuiScreen.clickGuiTheme7);
    listItemComponent5.setProtectedCharSeque(StringTable.STR_INCLUDE_KEYBINDS);
    this.matchesGuiComponent(listItemComponent5);
    CheckboxComponent checkboxComponent;
    (checkboxComponent = new CheckboxComponent(sum, 34.0F, 226.0F - sum, 16.0F))
        .setClickGuiTheme3(clickGuiScreen.clickGuiTheme4);
    checkboxComponent.setInt(7);
    checkboxComponent.setBoolean(true);
    this.matchesGuiComponent(checkboxComponent);
    float floatValue = 52.0F;
    CheckboxComponent checkboxComponent2;
    if (clickGuiScreen.moduleManager.profileManager.checkProtectedString(text)) {
      (listItemComponent4 = new ListItemComponent()).setFloat4(sum);
      listItemComponent4.setFloat2(16.0F);
      listItemComponent4.dispatch(0.0F, 52.0F);
      listItemComponent4.setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
      listItemComponent4.applyClickGuiTheme(clickGuiScreen.clickGuiTheme7);
      listItemComponent4.setProtectedCharSeque(StringTable.STR_INCLUDE_MODULES_COLORS);
      this.matchesGuiComponent(listItemComponent4);
      (checkboxComponent2 = new CheckboxComponent(sum, 52.0F, 226.0F - sum, 16.0F))
          .setClickGuiTheme3(clickGuiScreen.clickGuiTheme4);
      checkboxComponent2.setInt(7);
      checkboxComponent2.setBoolean(true);
      this.matchesGuiComponent(checkboxComponent2);
      floatValue = 70.0F;
    } else {
      checkboxComponent2 = null;
    }

    CheckboxComponent checkboxComponent3;
    if (profileDescriptor.protectedStrings != null
        && profileDescriptor.protectedStrings.length > 0) {
      ListItemComponent listItemComponent6;
      (listItemComponent6 = new ListItemComponent()).setFloat4(sum);
      listItemComponent6.setFloat2(16.0F);
      listItemComponent6.dispatch(0.0F, floatValue);
      listItemComponent6.setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
      listItemComponent6.applyClickGuiTheme(clickGuiScreen.clickGuiTheme7);
      listItemComponent6.setProtectedCharSeque(StringTable.STR_INCLUDE_SERVERS);
      this.matchesGuiComponent(listItemComponent6);
      (checkboxComponent3 = new CheckboxComponent(sum, floatValue, 226.0F - sum, 16.0F))
          .setClickGuiTheme3(clickGuiScreen.clickGuiTheme4);
      checkboxComponent3.setInt(7);
      checkboxComponent3.setBoolean(true);
      this.matchesGuiComponent(checkboxComponent3);
    } else {
      checkboxComponent3 = null;
    }

    ClickGuiRootPanel clickGuiRootPanel = clickGuiScreen.clickGuiRootPanel;
    listItemComponent.buttonClickListener =
        new ExportConfigSubmitAction(
            this,
            textFieldComponent,
            clickGuiRootPanel,
            listItemComponent2,
            clickGuiScreen,
            checkboxComponent,
            checkboxComponent2,
            checkboxComponent3,
            text);
  }
}
