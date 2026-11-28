package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.ButtonClickListener;
import com.doomsdayclient.gui.component.GuiComponent;
import com.doomsdayclient.gui.component.TextFieldComponent;
import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.gui.theme.DialogStylePalette;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public final class FriendAlreadyExistsAction implements ButtonClickListener {
  private final ClickGuiScreen clickGuiScreen;
  private final TextFieldComponent textFieldComponent;
  private final TextFieldComponent textFieldComponent2;

  public FriendAlreadyExistsAction(
      ClickGuiScreen clickGuiScreen2,
      TextFieldComponent textFieldComponent3,
      TextFieldComponent textFieldComponent22) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
    this.textFieldComponent = textFieldComponent3;
    this.textFieldComponent2 = textFieldComponent22;
  }

  @Override
  public final void applyGuiComponent(
      GuiComponent guiComponent,
      float floatValue,
      float floatValue2,
      KeyNameRegistry keyNameRegistry) {
    if (this.textFieldComponent.getProtectedCharSequence().getInt() == 0) {
      this.clickGuiScreen.clickGuiRootPanel.setDialogStylePalette(
          new DialogStylePalette(
              this.textFieldComponent,
              StringTable.STR_NAME_IS_EMPTY,
              3000,
              ClickGuiTheme.CLICK_GUI_THEME2,
              new ClickGuiTheme(0.0F, 0.0F, 0.0F, 0.85F)));
    } else if (this.clickGuiScreen.moduleManager.friendManager.matchesProtectedString(
        this.textFieldComponent.getProtectedString())) {
      this.clickGuiScreen.clickGuiRootPanel.setDialogStylePalette(
          new DialogStylePalette(
              this.textFieldComponent,
              StringTable.STR_ALREADY_EXISTS2,
              3000,
              ClickGuiTheme.CLICK_GUI_THEME2,
              new ClickGuiTheme(0.0F, 0.0F, 0.0F, 0.85F)));
    } else {
      this.clickGuiScreen.moduleManager.friendManager.matchesProtectedString(
          this.textFieldComponent.getProtectedString(),
          this.textFieldComponent2.getProtectedString());
      this.textFieldComponent2.applyProtectedCharSeque(ProtectedString.PROTECTED_STRING2);
      this.textFieldComponent.applyProtectedCharSeque(ProtectedString.PROTECTED_STRING2);
    }
  }
}
