package com.doomsdayclient.gui.dialog;

import com.doomsdayclient.gui.click.ClickGuiScreen;
import com.doomsdayclient.gui.component.AccountStatusHeader;
import com.doomsdayclient.gui.component.DialogModalOverlay;
import com.doomsdayclient.gui.component.FlexPanelContainer;
import com.doomsdayclient.gui.component.ListItemComponent;
import com.doomsdayclient.gui.component.UserBadgePlaceholder;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.render.ClickGui;

public class AuthDialogContainer extends FlexPanelContainer {
  public ListItemComponent listItemComponent;
  private ClickGui clickGui;

  public AuthDialogContainer(float floatValue, float floatValue2, ModuleManager moduleManager) {
    super(floatValue, floatValue2, 280.0F, 200.0F);
    this.clickGui = moduleManager.clickGui;
    ClickGuiScreen clickGuiScreen = this.clickGui.clickGuiScreen;
    super.initialized = false;
    this.setDialogModalOverlay(new DialogModalOverlay(3.0F));
    this.setLineWidth(0.75F);
    this.setMaxValue(0.75F);
    this.setFactor(280.0F);
    this.setProgress(200.0F);
    this.setAccountStatusHeade(new AccountStatusHeader(5.0F, clickGuiScreen.clickGuiTheme));
    this.setClickGuiTheme(clickGuiScreen.clickGuiTheme);
    this.reset5();
    this.listItemComponent = new ListItemComponent(0.0F, 100.0F, this.getPitch(), 16.0F);
    this.listItemComponent.setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
    this.listItemComponent.applyInt(1);
    this.matchesGuiComponent(this.listItemComponent);
    UserBadgePlaceholder userBadgePlaceholder =
        new UserBadgePlaceholder(this.getPitch() / 2.0F - 60.0F / 2.0F);
    this.matchesGuiComponent(userBadgePlaceholder);
  }
}
