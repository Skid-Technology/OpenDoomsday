package com.doomsdayclient.gui.dialog;

import com.doomsdayclient.gui.click.ClickGuiScreen;
import com.doomsdayclient.gui.component.AccountStatusHeader;
import com.doomsdayclient.gui.component.ActionButtonComponent;
import com.doomsdayclient.gui.component.ButtonClickListener;
import com.doomsdayclient.gui.component.ClickGuiRootPanel;
import com.doomsdayclient.gui.component.FlexPanelContainer;
import com.doomsdayclient.gui.component.GuiComponent;
import com.doomsdayclient.gui.component.ListItemComponent;
import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.math.MathHelper;

public final class DeleteConfigDialog implements ButtonClickListener {
  private final ConfigBrowserDialog configBrowserDialog;
  private final ConfigListItem configListItem;
  private final ClickGuiScreen clickGuiScreen;
  private final ClickGuiRootPanel clickGuiRootPanel;
  private final ModuleManager moduleManager;

  public DeleteConfigDialog(
      ConfigBrowserDialog configBrowserDialog2,
      ConfigListItem configListItem2,
      ClickGuiScreen clickGuiScreen2,
      ClickGuiRootPanel clickGuiRootPanel2,
      ModuleManager moduleManager2) {
    super();
    this.configBrowserDialog = configBrowserDialog2;
    this.configListItem = configListItem2;
    this.clickGuiScreen = clickGuiScreen2;
    this.clickGuiRootPanel = clickGuiRootPanel2;
    this.moduleManager = moduleManager2;
  }

  @Override
  public final void applyGuiComponent(
      GuiComponent guiComponent,
      float floatValue,
      float floatValue2,
      KeyNameRegistry keyNameRegistry) {
    ProtectedStringBuilder builder;
    (builder = new ProtectedStringBuilder())
        .appendProtectedCharSeque(StringTable.STR_DELETE_CONFIG);
    builder.appendProtectedCharSeque(this.configListItem.getProtectedCharSequence());
    builder.appendChar('?');
    floatValue = this.clickGuiScreen.bitmapFontRenderer3.getFloat(builder) + 4.0F;
    floatValue = MathHelper.computeFloat(120.0F, floatValue);
    FlexPanelContainer flexPanelContainer;
    (flexPanelContainer = new FlexPanelContainer(0.0F, 0.0F, floatValue, 80.0F))
        .setClickGuiTheme(new ClickGuiTheme(0.0F, 0.0F, 0.0F, 0.75F));
    flexPanelContainer.setProgress(80.0F);
    flexPanelContainer.setFactor(floatValue);
    flexPanelContainer.setMaxValue(0.5F);
    flexPanelContainer.setLineWidth(0.5F);
    flexPanelContainer.reset5();
    flexPanelContainer.dispatch(
        this.clickGuiRootPanel.readFloat() / 2.0F - floatValue / 2.0F,
        this.clickGuiRootPanel.buildFloat() / 2.0F - 80.0F / 2.0F);
    ListItemComponent listItemComponent;
    (listItemComponent = new ListItemComponent(0.0F, 2.0F, floatValue, 16.0F))
        .setAbstractFontRender(this.clickGuiScreen.bitmapFontRenderer3);
    listItemComponent.applyClickGuiTheme(this.clickGuiScreen.clickGuiTheme7);
    listItemComponent.setProtectedCharSeque(StringTable.STR_DO_YOU_REALLY_WANT_TO);
    listItemComponent.applyInt(1);
    flexPanelContainer.matchesGuiComponent(listItemComponent);
    ListItemComponent listItemComponent2;
    (listItemComponent2 = new ListItemComponent(0.0F, 18.0F, floatValue, 16.0F))
        .setAbstractFontRender(this.clickGuiScreen.bitmapFontRenderer3);
    listItemComponent2.applyClickGuiTheme(this.clickGuiScreen.clickGuiTheme7);
    listItemComponent2.setProtectedCharSeque(builder);
    listItemComponent2.applyInt(1);
    flexPanelContainer.matchesGuiComponent(listItemComponent2);
    AccountStatusHeader accountStatusHeader;
    (accountStatusHeader = new AccountStatusHeader((byte) 0)).enabled = true;
    flexPanelContainer.setAccountStatusHeade(accountStatusHeader);
    ActionButtonComponent actionButtonComponent;
    (actionButtonComponent =
            new ActionButtonComponent(floatValue / 2.0F - 32.0F - 1.0F, 60.0F, 32.0F, 16.0F))
        .setInt(13);
    actionButtonComponent.setAbstractFontRender(this.clickGuiScreen.bitmapFontRenderer3);
    actionButtonComponent.applyClickGuiTheme(this.clickGuiScreen.clickGuiTheme7);
    actionButtonComponent.setProtectedCharSeque(StringTable.STR_YES);
    actionButtonComponent.setKind((byte) 1);
    actionButtonComponent.setClickGuiTheme(ClickGuiTheme.CLICK_GUI_THEME4);
    actionButtonComponent.setRunning(true);
    actionButtonComponent.setAccountStatusHeade(accountStatusHeader);
    actionButtonComponent.buttonClickListener =
        new DeleteConfigConfirmAction(
            this, this.moduleManager, this.configListItem, this.clickGuiRootPanel);
    flexPanelContainer.matchesGuiComponent(actionButtonComponent);
    ActionButtonComponent actionButtonComponent2;
    (actionButtonComponent2 =
            new ActionButtonComponent(floatValue / 2.0F + 1.0F, 60.0F, 32.0F, 16.0F))
        .setInt(13);
    actionButtonComponent2.setAbstractFontRender(this.clickGuiScreen.bitmapFontRenderer3);
    actionButtonComponent2.applyClickGuiTheme(this.clickGuiScreen.clickGuiTheme7);
    actionButtonComponent2.setProtectedCharSeque(StringTable.STR_NO);
    actionButtonComponent2.setKind((byte) 1);
    actionButtonComponent2.setClickGuiTheme(ClickGuiTheme.CLICK_GUI_THEME4);
    actionButtonComponent2.setRunning(true);
    actionButtonComponent2.setAccountStatusHeade(accountStatusHeader);
    actionButtonComponent2.buttonClickListener =
        new DeleteConfigCancelAction(this, this.clickGuiRootPanel);
    flexPanelContainer.matchesGuiComponent(actionButtonComponent2);
    this.clickGuiRootPanel.applyFlexPanelContainer(flexPanelContainer);
  }
}
