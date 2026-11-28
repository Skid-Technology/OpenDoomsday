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
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public final class ConfirmRegistrationDialog extends FlexPanelContainer {
  public TextFieldComponent textFieldComponent;
  private ProtectedString protectedString2;
  private ListItemComponent listItemComponent;
  public final ClickGuiScreen clickGuiScreen;
  private ConfirmAccountAction confirmAccountAction;

  public ConfirmRegistrationDialog(
      float floatValue,
      float floatValue2,
      ModuleManager moduleManager,
      ProtectedString protectedString22,
      RegisterDialog registerDialog) {
    super(floatValue, floatValue2, 280.0F, 200.0F);
    this.clickGuiScreen = moduleManager.clickGui.clickGuiScreen;
    this.protectedString2 = protectedString22;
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
        .setAbstractFontRender(this.clickGuiScreen.bitmapFontRenderer3);
    listItemComponent2.applyInt(1);
    listItemComponent2.setProtectedCharSeque(
        new ProtectedStringBuilder(StringTable.STR_CHECK_YOUR_E_MAIL)
            .appendProtectedCharSeque(protectedString22)
            .appendChar('\''));
    listItemComponent2.setInt(7);
    this.matchesGuiComponent(listItemComponent2);
    ListItemComponent listItemComponent3;
    (listItemComponent3 = new ListItemComponent(0.0F, 16.0F, this.getPitch(), 16.0F))
        .setAbstractFontRender(this.clickGuiScreen.bitmapFontRenderer3);
    listItemComponent3.applyInt(1);
    listItemComponent3.setProtectedCharSeque(
        new ProtectedStringBuilder(StringTable.STR_FOR_VERIFICATION_CODE));
    listItemComponent3.setInt(7);
    this.matchesGuiComponent(listItemComponent3);
    this.textFieldComponent =
        new TextFieldComponent(this.getPitch() / 2.0F - 30.0F, 60.0F, 60.0F, 16.0F);
    this.textFieldComponent.setInt(7);
    this.textFieldComponent.setAbstractFontRender(this.clickGuiScreen.bitmapFontRenderer3);
    this.matchesGuiComponent(this.textFieldComponent);
    floatValue = this.clickGuiScreen.bitmapFontRenderer3.getFloat(StringTable.STR_CODE2);
    ListItemComponent listItemComponent4;
    (listItemComponent4 =
            new ListItemComponent(
                this.textFieldComponent.getX() - floatValue - 2.0F, 60.0F, floatValue, 16.0F))
        .setAbstractFontRender(this.clickGuiScreen.bitmapFontRenderer3);
    listItemComponent4.setProtectedCharSeque(StringTable.STR_CODE2);
    this.matchesGuiComponent(listItemComponent4);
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
    actionButtonComponent.applyClickGuiTheme(this.clickGuiScreen.clickGuiTheme7);
    actionButtonComponent.setProtectedCharSeque(StringTable.STR_CONFIRM);
    actionButtonComponent.setInt(2);
    actionButtonComponent.setKind((byte) 1);
    actionButtonComponent.setTag((byte) 0);
    actionButtonComponent.setClickGuiTheme(new ClickGuiTheme(0, 100, 255));
    actionButtonComponent.setClickGuiTheme2(new ClickGuiTheme(71, 145, 255));
    this.confirmAccountAction = new ConfirmAccountAction(registerDialog, this);
    actionButtonComponent.buttonClickListener = this.confirmAccountAction;
    AccountStatusHeader accountStatusHeader3;
    (accountStatusHeader3 = new AccountStatusHeader(3.0F, actionButtonComponent.getClickGuiTheme()))
            .clickGuiTheme2 =
        actionButtonComponent.getClickGuiTheme2();
    actionButtonComponent.setAccountStatusHeade(accountStatusHeader3);
    this.matchesGuiComponent(actionButtonComponent);
    floatValue = this.clickGuiScreen.bitmapFontRenderer3.getFloat(StringTable.STR_BACK);
    ListItemComponent listItemComponent5;
    (listItemComponent5 =
            new ListItemComponent(
                actionButtonComponent.getX() - floatValue - 2.0F - 12.0F,
                123.0F,
                floatValue + 2.0F,
                16.0F))
        .setAbstractFontRender(this.clickGuiScreen.bitmapFontRenderer3);
    listItemComponent5.setProtectedCharSeque(StringTable.STR_BACK);
    listItemComponent5.loaded = true;
    listItemComponent5.buttonClickListener = new ConfirmRegSubmitAction(this, registerDialog);
    this.matchesGuiComponent(listItemComponent5);
  }

  @Override
  public final void applyChar(char character, int intValue) {
    KeyNameRegistry keyNameRegistry;
    if ((keyNameRegistry = KeyCode.findKeyNameRegistry(intValue)) != null
        && (keyNameRegistry == KeyCode.keyNameRegistry13
            || keyNameRegistry == KeyCode.keyNameRegistry24)) {
      this.confirmAccountAction.execute();
    }
  }

  @Override
  public final void applyKeyNameRegistry(
      KeyNameRegistry keyNameRegistry, int intValue, int intValue2) {
    if (keyNameRegistry != null
        && (keyNameRegistry == KeyCode.keyNameRegistry13
            || keyNameRegistry == KeyCode.keyNameRegistry24)) {
      this.confirmAccountAction.execute();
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
