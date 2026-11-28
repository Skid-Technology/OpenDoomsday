package com.doomsdayclient.gui.dialog;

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
import com.doomsdayclient.text.StringTable;

public final class RegisterDialog extends FlexPanelContainer {
  public TextFieldComponent textFieldComponent;
  public TextFieldComponent textFieldComponent2;
  public TextFieldComponent textFieldComponent3;
  public TextFieldComponent textFieldComponent4;
  private ListItemComponent listItemComponent;
  public final ClickGuiScreen clickGuiScreen;

  public RegisterDialog(float floatValue, float floatValue2, ModuleManager moduleManager) {
    super(floatValue, floatValue2, 280.0F, 200.0F);
    this.clickGuiScreen = moduleManager.clickGui.clickGuiScreen;
    super.initialized = false;
    this.setDialogModalOverlay(new DialogModalOverlay(1.0F));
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
    listItemComponent2.setProtectedCharSeque(StringTable.STR_REGISTER_NEW_ACCOUNT);
    listItemComponent2.setInt(7);
    this.matchesGuiComponent(listItemComponent2);
    ListItemComponent listItemComponent3;
    (listItemComponent3 = new ListItemComponent(30.0F, 20.0F, 60.0F, 16.0F))
        .setAbstractFontRender(this.clickGuiScreen.bitmapFontRenderer3);
    listItemComponent3.setProtectedCharSeque(StringTable.STR_E_MAIL);
    this.matchesGuiComponent(listItemComponent3);
    ListItemComponent listItemComponent4;
    (listItemComponent4 = new ListItemComponent(30.0F, 40.0F, 60.0F, 16.0F))
        .setAbstractFontRender(this.clickGuiScreen.bitmapFontRenderer3);
    listItemComponent4.setProtectedCharSeque(StringTable.STR_USERNAME2);
    this.matchesGuiComponent(listItemComponent4);
    ListItemComponent listItemComponent5;
    (listItemComponent5 = new ListItemComponent(30.0F, 60.0F, 60.0F, 16.0F))
        .setAbstractFontRender(this.clickGuiScreen.bitmapFontRenderer3);
    listItemComponent5.setProtectedCharSeque(StringTable.STR_PASSWORD);
    this.matchesGuiComponent(listItemComponent5);
    ListItemComponent listItemComponent6;
    (listItemComponent6 = new ListItemComponent(30.0F, 80.0F, 80.0F, 16.0F))
        .setAbstractFontRender(this.clickGuiScreen.bitmapFontRenderer3);
    listItemComponent6.setProtectedCharSeque(StringTable.protectedString32);
    this.matchesGuiComponent(listItemComponent6);
    floatValue =
        this.clickGuiScreen.bitmapFontRenderer3.getFloat(
            listItemComponent6.getProtectedCharSequence());
    this.textFieldComponent =
        new TextFieldComponent(
            floatValue + 32.0F, 20.0F, this.getPitch() - 30.0F - (floatValue + 32.0F), 16.0F);
    this.textFieldComponent.setInt(7);
    this.textFieldComponent.setAbstractFontRender(this.clickGuiScreen.bitmapFontRenderer3);
    this.textFieldComponent.setAbstractFontRender(this.clickGuiScreen.bitmapFontRenderer3);
    this.matchesGuiComponent(this.textFieldComponent);
    this.textFieldComponent2 =
        new TextFieldComponent(
            floatValue + 32.0F, 40.0F, this.getPitch() - 30.0F - (floatValue + 32.0F), 16.0F);
    this.textFieldComponent2.setInt(7);
    this.textFieldComponent2.setAbstractFontRender(this.clickGuiScreen.bitmapFontRenderer3);
    this.textFieldComponent2.setAbstractFontRender(this.clickGuiScreen.bitmapFontRenderer3);
    this.matchesGuiComponent(this.textFieldComponent2);
    this.textFieldComponent3 =
        new TextFieldComponent(
            floatValue + 32.0F, 60.0F, this.getPitch() - 30.0F - (floatValue + 32.0F), 16.0F);
    this.textFieldComponent3.setAbstractFontRender(this.clickGuiScreen.bitmapFontRenderer3);
    this.textFieldComponent3.setAbstractFontRender(this.clickGuiScreen.bitmapFontRenderer3);
    this.textFieldComponent3.setInt(7);
    this.textFieldComponent3.glyph = '*';
    this.matchesGuiComponent(this.textFieldComponent3);
    this.textFieldComponent4 =
        new TextFieldComponent(
            floatValue + 32.0F, 80.0F, this.getPitch() - 30.0F - (floatValue + 32.0F), 16.0F);
    this.textFieldComponent4.setAbstractFontRender(this.clickGuiScreen.bitmapFontRenderer3);
    this.textFieldComponent4.setAbstractFontRender(this.clickGuiScreen.bitmapFontRenderer3);
    this.textFieldComponent4.setInt(7);
    this.textFieldComponent4.glyph = '*';
    this.matchesGuiComponent(this.textFieldComponent4);
    this.listItemComponent = new ListItemComponent(0.0F, 100.0F, this.getPitch(), 16.0F);
    this.listItemComponent.setAbstractFontRender(this.clickGuiScreen.bitmapFontRenderer3);
    this.listItemComponent.applyClickGuiTheme(ClickGuiTheme.CLICK_GUI_THEME2);
    this.listItemComponent.applyInt(1);
    this.listItemComponent.buttonClickListener = new DialogFilterChangeAction();
    this.matchesGuiComponent(this.listItemComponent);
    ActionButtonComponent actionButtonComponent;
    (actionButtonComponent =
            new ActionButtonComponent(this.getPitch() / 2.0F - 30.0F, 120.0F, 60.0F, 21.0F))
        .setRunning(true);
    actionButtonComponent.setAbstractFontRender(this.clickGuiScreen.bitmapFontRenderer2);
    actionButtonComponent.setAbstractFontRender(this.clickGuiScreen.bitmapFontRenderer2);
    actionButtonComponent.setProtectedCharSeque(StringTable.STR_REGISTER);
    actionButtonComponent.setInt(2);
    actionButtonComponent.setKind((byte) 1);
    actionButtonComponent.setTag((byte) 0);
    actionButtonComponent.setClickGuiTheme(new ClickGuiTheme(0, 100, 255));
    actionButtonComponent.setClickGuiTheme2(new ClickGuiTheme(71, 145, 255));
    actionButtonComponent.buttonClickListener = new DialogCloseAction(this);
    AccountStatusHeader accountStatusHeader3;
    (accountStatusHeader3 = new AccountStatusHeader(3.0F, actionButtonComponent.getClickGuiTheme()))
            .clickGuiTheme2 =
        actionButtonComponent.getClickGuiTheme2();
    actionButtonComponent.setAccountStatusHeade(accountStatusHeader3);
    this.matchesGuiComponent(actionButtonComponent);
    floatValue = this.clickGuiScreen.bitmapFontRenderer3.getFloat(StringTable.STR_BACK);
    ListItemComponent listItemComponent7;
    (listItemComponent7 =
            new ListItemComponent(
                actionButtonComponent.getX() - floatValue - 2.0F - 12.0F,
                123.0F,
                floatValue + 2.0F,
                16.0F))
        .setAbstractFontRender(this.clickGuiScreen.bitmapFontRenderer3);
    listItemComponent7.setProtectedCharSeque(StringTable.STR_BACK);
    listItemComponent7.loaded = true;
    listItemComponent7.buttonClickListener = new RegisterSubmitAction(this);
    this.matchesGuiComponent(listItemComponent7);
  }

  @Override
  public final void applyChar(char character, int intValue) {
    KeyNameRegistry keyNameRegistry;
    if ((keyNameRegistry = KeyCode.findKeyNameRegistry(intValue)) != null
        && keyNameRegistry != KeyCode.keyNameRegistry13) {
      ;
    }
  }

  @Override
  public final void applyKeyNameRegistry(
      KeyNameRegistry keyNameRegistry, int intValue, int intValue2) {
    if (keyNameRegistry != null && keyNameRegistry != KeyCode.keyNameRegistry13) {
      ;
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
