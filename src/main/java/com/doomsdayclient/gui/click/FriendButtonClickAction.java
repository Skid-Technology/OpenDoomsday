package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.ButtonClickListener;
import com.doomsdayclient.gui.component.GuiComponent;
import com.doomsdayclient.gui.component.ImageButtonComponent;
import com.doomsdayclient.gui.component.TextFieldComponent;
import com.doomsdayclient.input.KeyNameRegistry;

public final class FriendButtonClickAction implements ButtonClickListener {
  private final ClickGuiScreen clickGuiScreen;
  private final ImageButtonComponent imageButtonComponent;
  private final ClickGuiScreenActionSupplier clickGuiScreenActionSuppli;
  private final TextFieldComponent textFieldComponent;
  private final TextFieldComponent textFieldComponent2;

  public FriendButtonClickAction(
      ClickGuiScreen clickGuiScreen2,
      ImageButtonComponent imageButtonComponent2,
      ClickGuiScreenActionSupplier clickGuiScreenActionSuppli2,
      TextFieldComponent textFieldComponent3,
      TextFieldComponent textFieldComponent22) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
    this.imageButtonComponent = imageButtonComponent2;
    this.clickGuiScreenActionSuppli = clickGuiScreenActionSuppli2;
    this.textFieldComponent = textFieldComponent3;
    this.textFieldComponent2 = textFieldComponent22;
  }

  @Override
  public final void applyGuiComponent(
      GuiComponent guiComponent,
      float floatValue,
      float floatValue2,
      KeyNameRegistry keyNameRegistry) {
    if (this.imageButtonComponent.index18 == 1) {
      this.clickGuiScreen.moduleManager.friendManager.checkProtectedString(
          this.clickGuiScreenActionSuppli.protectedString);
    } else {
      if (this.imageButtonComponent.index18 == 3) {
        this.clickGuiScreen.moduleManager.friendManager.applyProtectedString(
            this.clickGuiScreenActionSuppli.protectedString,
            this.textFieldComponent.getProtectedString(),
            this.textFieldComponent2.getProtectedString());
      }
    }
  }
}
