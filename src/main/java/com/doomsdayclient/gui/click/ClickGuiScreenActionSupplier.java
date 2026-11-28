package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.FlexPanelContainer;
import com.doomsdayclient.gui.component.ImageButtonComponent;
import com.doomsdayclient.gui.component.TextFieldComponent;
import com.doomsdayclient.text.ProtectedString;

public final class ClickGuiScreenActionSupplier {
  public ProtectedString protectedString;
  public ProtectedString protectedString2;
  public final FlexPanelContainer flexPanelContainer;
  private TextFieldComponent textFieldComponent;
  private TextFieldComponent textFieldComponent2;
  public final ImageButtonComponent imageButtonComponent;

  public ClickGuiScreenActionSupplier(
      FlexPanelContainer flexPanelContainer2,
      TextFieldComponent textFieldComponent3,
      TextFieldComponent textFieldComponent22,
      ImageButtonComponent imageButtonComponent2,
      ProtectedString protectedString3,
      ProtectedString protectedString22) {
    this.flexPanelContainer = flexPanelContainer2;
    this.textFieldComponent = textFieldComponent3;
    this.textFieldComponent2 = textFieldComponent22;
    this.imageButtonComponent = imageButtonComponent2;
    this.protectedString = protectedString3;
    this.protectedString2 = protectedString22;
  }
}
