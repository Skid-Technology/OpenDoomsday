package com.doomsdayclient.gui.dialog;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.gui.click.ClickGuiScreen;
import com.doomsdayclient.gui.component.AccountStatusHeader;
import com.doomsdayclient.gui.component.ActionButtonComponent;
import com.doomsdayclient.gui.component.DialogModalOverlay;
import com.doomsdayclient.gui.component.FlexPanelContainer;
import com.doomsdayclient.gui.component.ListItemComponent;
import com.doomsdayclient.gui.component.TextFieldComponent;
import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public class LoginDialog extends FlexPanelContainer {
  public TextFieldComponent textFieldComponent;
  public TextFieldComponent textFieldComponent2;
  private ListItemComponent listItemComponent;
  private LoginContinueGuestAction loginContinueGuestAction;
  public final ClickGuiScreen clickGuiScreen;

  public LoginDialog(float floatValue, float floatValue2, ModuleManager moduleManager) {
    super(floatValue, floatValue2, 280.0F, 200.0F);
    this.clickGuiScreen = moduleManager.clickGui.clickGuiScreen;
    super.initialized = false;
    this.setDialogModalOverlay(new DialogModalOverlay(3.0F));
    this.setLineWidth(0.75F);
    this.setMaxValue(0.75F);
    this.setFactor(280.0F);
    this.setProgress(200.0F);
    this.setAccountStatusHeade(new AccountStatusHeader(5.0F, this.clickGuiScreen.clickGuiTheme));
    this.setClickGuiTheme(this.clickGuiScreen.clickGuiTheme);
    this.reset5();
    ListItemComponent listItemComponent2;
    (listItemComponent2 = new ListItemComponent(0.0F, 0.0F, this.getPitch(), 16.0F))
        .setAbstractFontRender(this.clickGuiScreen.bitmapFontRenderer2);
    listItemComponent2.applyInt(1);
    listItemComponent2.setProtectedCharSeque(
        new ProtectedStringBuilder(StringTable.STR_DOOMSDAY2)
            .appendProtectedCharSeque(DoomsDay.getProtectedString()));
    listItemComponent2.setInt(7);
    this.matchesGuiComponent(listItemComponent2);
    ListItemComponent listItemComponent3;
    (listItemComponent3 = new ListItemComponent(30.0F, 40.0F, 60.0F, 16.0F))
        .setAbstractFontRender(this.clickGuiScreen.bitmapFontRenderer3);
    listItemComponent3.setProtectedCharSeque(StringTable.STR_EMAIL);
    this.matchesGuiComponent(listItemComponent3);
    ListItemComponent listItemComponent4;
    (listItemComponent4 = new ListItemComponent(30.0F, 60.0F, 60.0F, 16.0F))
        .setAbstractFontRender(this.clickGuiScreen.bitmapFontRenderer3);
    listItemComponent4.setProtectedCharSeque(StringTable.STR_PASSWORD);
    this.matchesGuiComponent(listItemComponent4);
    floatValue =
        (float)
            (this.clickGuiScreen.bitmapFontRenderer3.getInt(
                    listItemComponent4.getProtectedCharSequence())
                / this.clickGuiScreen.bitmapFontRenderer3.getX());
    this.textFieldComponent =
        new TextFieldComponent(
            floatValue + 36.0F, 40.0F, this.getPitch() - 30.0F - (floatValue + 36.0F), 16.0F);
    this.textFieldComponent.setInt(7);
    this.textFieldComponent.setAbstractFontRender(this.clickGuiScreen.bitmapFontRenderer3);
    this.matchesGuiComponent(this.textFieldComponent);
    this.textFieldComponent2 =
        new TextFieldComponent(
            floatValue + 36.0F, 60.0F, this.getPitch() - 30.0F - (floatValue + 36.0F), 16.0F);
    this.textFieldComponent2.setAbstractFontRender(this.clickGuiScreen.bitmapFontRenderer3);
    this.textFieldComponent2.setInt(7);
    this.textFieldComponent2.glyph = '*';
    this.matchesGuiComponent(this.textFieldComponent2);
    this.listItemComponent = new ListItemComponent(0.0F, 80.0F, this.getPitch(), 16.0F);
    this.listItemComponent.setAbstractFontRender(this.clickGuiScreen.bitmapFontRenderer3);
    this.listItemComponent.applyClickGuiTheme(ClickGuiTheme.CLICK_GUI_THEME2);
    this.listItemComponent.applyInt(1);
    this.listItemComponent.buttonClickListener = new DialogFilterChangeAction();
    this.matchesGuiComponent(this.listItemComponent);
    ActionButtonComponent actionButtonComponent;
    (actionButtonComponent =
            new ActionButtonComponent(this.getPitch() / 2.0F - 30.0F, 100.0F, 60.0F, 21.0F))
        .setRunning(true);
    actionButtonComponent.setAbstractFontRender(this.clickGuiScreen.bitmapFontRenderer2);
    actionButtonComponent.applyClickGuiTheme(this.clickGuiScreen.clickGuiTheme7);
    actionButtonComponent.setProtectedCharSeque(StringTable.STR_LOGIN);
    actionButtonComponent.setInt(2);
    actionButtonComponent.setKind((byte) 1);
    actionButtonComponent.setTag((byte) 0);
    actionButtonComponent.setClickGuiTheme(new ClickGuiTheme(0, 100, 255));
    actionButtonComponent.setClickGuiTheme2(new ClickGuiTheme(71, 145, 255));
    this.loginContinueGuestAction = new LoginContinueGuestAction(this);
    actionButtonComponent.buttonClickListener = this.loginContinueGuestAction;
    AccountStatusHeader accountStatusHeader3;
    (accountStatusHeader3 = new AccountStatusHeader(3.0F, actionButtonComponent.getClickGuiTheme()))
            .clickGuiTheme2 =
        actionButtonComponent.getClickGuiTheme2();
    actionButtonComponent.setAccountStatusHeade(accountStatusHeader3);
    this.matchesGuiComponent(actionButtonComponent);
    floatValue =
        (float)
            (this.clickGuiScreen.bitmapFontRenderer3.getInt(StringTable.STR_SIGN_UP)
                / this.clickGuiScreen.bitmapFontRenderer3.getX());
    ListItemComponent listItemComponent5;
    (listItemComponent5 =
            new ListItemComponent(
                actionButtonComponent.getX() + actionButtonComponent.getZ2() + 12.0F,
                103.0F,
                floatValue + 2.0F,
                16.0F))
        .setAbstractFontRender(this.clickGuiScreen.bitmapFontRenderer3);
    listItemComponent5.setProtectedCharSeque(StringTable.STR_SIGN_UP);
    listItemComponent5.loaded = true;
    listItemComponent5.buttonClickListener = new LoginSubmitAction(this);
    this.matchesGuiComponent(listItemComponent5);
    floatValue =
        (float)
            (this.clickGuiScreen.bitmapFontRenderer3.getInt(StringTable.STR_CONTINUE_FOR_FREE)
                / this.clickGuiScreen.bitmapFontRenderer3.getX());
    ListItemComponent listItemComponent6;
    (listItemComponent6 =
            new ListItemComponent(
                this.getPitch() / 2.0F - floatValue / 2.0F, 130.0F, floatValue, 16.0F))
        .setAbstractFontRender(this.clickGuiScreen.bitmapFontRenderer3);
    listItemComponent6.setProtectedCharSeque(StringTable.STR_CONTINUE_FOR_FREE);
    listItemComponent6.setInt(7);
    listItemComponent6.applyClickGuiTheme(ClickGuiTheme.CLICK_GUI_THEME5);
    listItemComponent6.setClickGuiTheme6(ClickGuiTheme.CLICK_GUI_THEME);
    listItemComponent6.buttonClickListener = new LoginAccountAction(this);
    this.matchesGuiComponent(listItemComponent6);
  }

  @Override
  public void applyChar(char character, int intValue) {
    KeyNameRegistry keyNameRegistry;
    if ((keyNameRegistry = KeyCode.findKeyNameRegistry(intValue)) != null
        && (keyNameRegistry == KeyCode.keyNameRegistry13
            || keyNameRegistry == KeyCode.keyNameRegistry24)) {
      this.loginContinueGuestAction.execute();
    }
  }

  @Override
  public void applyKeyNameRegistry(KeyNameRegistry keyNameRegistry, int intValue, int intValue2) {
    if (keyNameRegistry != null
        && (keyNameRegistry == KeyCode.keyNameRegistry13
            || keyNameRegistry == KeyCode.keyNameRegistry24)) {
      this.loginContinueGuestAction.execute();
    }
  }

  public final void setProtectedCharSeque(ProtectedCharSequence protectedCharSeque) {
    if (protectedCharSeque == null) {
      this.listItemComponent.setProtectedCharSeque(StringTable.STR_EMPTY4);
    } else {
      this.listItemComponent.setProtectedCharSeque(protectedCharSeque);
    }
  }
}
