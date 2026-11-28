package com.doomsdayclient.gui.dialog;

import com.doomsdayclient.gui.click.ClickGuiScreen;
import com.doomsdayclient.gui.component.ClickGuiRootPanel;
import com.doomsdayclient.gui.component.DialogModalOverlay;
import com.doomsdayclient.gui.component.FlexPanelContainer;
import com.doomsdayclient.gui.component.ImageButtonComponent;
import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public final class ConfigBrowserDialog extends FlexPanelContainer {
  public ImageButtonComponent imageButtonComponent;

  public ConfigBrowserDialog(
      ProtectedString text,
      ClickGuiRootPanel clickGuiRootPanel,
      ModuleManager moduleManager,
      float floatValue) {
    ClickGuiScreen clickGuiScreen = moduleManager.clickGui.clickGuiScreen;
    this.updateFloat(0.0F, 0.0F, floatValue, 15.0F);
    this.setClickGuiTheme(clickGuiScreen.clickGuiTheme3);
    if (text.matchesProtectedCharSeque(moduleManager.profileManager.getProtectedString())) {
      this.setClickGuiTheme(clickGuiScreen.clickGuiTheme4);
    }

    ConfigListItem configListItem;
    (configListItem = new ConfigListItem(this)).buttonClickListener =
        new ConfigBrowserListAction(this);
    configListItem.setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
    configListItem.applyClickGuiTheme(clickGuiScreen.clickGuiTheme7);
    configListItem.setProtectedCharSeque(text);
    configListItem.setDialogModalOverlay(new DialogModalOverlay(2.0F, 0.0F, 0.0F, 0.0F));
    configListItem.setInt(7);
    this.matchesGuiComponent(configListItem);
    ImageButtonComponent imageButtonComponent2;
    (imageButtonComponent2 = new ImageButtonComponent(floatValue - 16.0F, 0.0F, 16.0F, 15.0F))
            .index18 =
        5;
    imageButtonComponent2.applyClickGuiTheme(clickGuiScreen.clickGuiTheme7);
    imageButtonComponent2.buttonClickListener =
        new DeleteConfigDialog(
            this, configListItem, clickGuiScreen, clickGuiRootPanel, moduleManager);
    imageButtonComponent2.setInt(4);
    imageButtonComponent2.setDialogModalOverlay(new DialogModalOverlay(1.0F));
    imageButtonComponent2.setRunning(true);
    imageButtonComponent2.setClickGuiTheme2(new ClickGuiTheme(1.0F, 1.0F, 1.0F, 0.2F));
    this.matchesGuiComponent(imageButtonComponent2);
    (imageButtonComponent2 =
            new ImageButtonComponent(floatValue - 16.0F - 16.0F - 1.0F, 0.0F, 16.0F, 15.0F))
        .setInt(4);
    imageButtonComponent2.setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
    imageButtonComponent2.applyClickGuiTheme(clickGuiScreen.clickGuiTheme7);
    imageButtonComponent2.setClickGuiTheme2(new ClickGuiTheme(1.0F, 1.0F, 1.0F, 0.2F));
    imageButtonComponent2.setRunning(true);
    imageButtonComponent2.setDialogModalOverlay(new DialogModalOverlay(1.0F));
    imageButtonComponent2.index18 = 2;
    imageButtonComponent2.buttonClickListener =
        new ConfigBrowserDeleteAction(this, clickGuiScreen, configListItem, clickGuiRootPanel);
    this.matchesGuiComponent(imageButtonComponent2);
    (imageButtonComponent2 =
            new ImageButtonComponent(floatValue - 16.0F - 16.0F - 16.0F - 1.0F, 0.0F, 16.0F, 15.0F))
        .setInt(4);
    imageButtonComponent2.setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
    imageButtonComponent2.applyClickGuiTheme(clickGuiScreen.clickGuiTheme7);
    imageButtonComponent2.setClickGuiTheme2(new ClickGuiTheme(1.0F, 1.0F, 1.0F, 0.2F));
    imageButtonComponent2.setRunning(true);
    imageButtonComponent2.index18 = 4;
    imageButtonComponent2.setDialogModalOverlay(new DialogModalOverlay(1.0F));
    imageButtonComponent2.buttonClickListener =
        new ConfigBrowserShareAction(
            this, clickGuiScreen, configListItem, moduleManager, clickGuiRootPanel);
    this.matchesGuiComponent(imageButtonComponent2);
    this.imageButtonComponent = new ImageButtonComponent(0.0F, 0.0F, 15.0F, 15.0F);
    this.imageButtonComponent.setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
    this.imageButtonComponent.applyClickGuiTheme(clickGuiScreen.clickGuiTheme7);
    this.imageButtonComponent.setClickGuiTheme2(new ClickGuiTheme(1.0F, 1.0F, 1.0F, 0.2F));
    this.imageButtonComponent.setRunning(true);
    this.imageButtonComponent.setDialogModalOverlay(new DialogModalOverlay(2.0F, 2.0F, 2.0F, 2.0F));
    if (text.matchesProtectedCharSeque(moduleManager.profileManager.getProtectedString())) {
      this.imageButtonComponent.index18 = 7;
    } else {
      this.imageButtonComponent.index18 = 6;
    }

    this.imageButtonComponent.buttonClickListener =
        new ConfigBrowserLoadAction(this, moduleManager, configListItem);
    this.matchesGuiComponent(this.imageButtonComponent);
    float sum = clickGuiScreen.bitmapFontRenderer3.getFloat(StringTable.STR_LOAD) + 2.0F;
    configListItem.setFloat4(floatValue - 16.0F - 16.0F - sum - 2.0F);
  }
}
