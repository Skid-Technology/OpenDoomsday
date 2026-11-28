package com.doomsdayclient.gui.theme;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.gui.component.TextFieldComponent;
import com.doomsdayclient.text.ProtectedString;

public final class DialogStylePalette {
  public final TextFieldComponent textFieldComponent;
  public final ProtectedString protectedString;
  public final float x;
  public final float y;
  private int index;
  public long address;
  private ClickGuiTheme clickGuiTheme;
  private ClickGuiTheme clickGuiTheme2;

  public DialogStylePalette(
      TextFieldComponent textFieldComponent2,
      ProtectedString protectedString2,
      int index2,
      ClickGuiTheme clickGuiTheme3,
      ClickGuiTheme clickGuiTheme22) {
    this.textFieldComponent = textFieldComponent2;
    this.protectedString = protectedString2;
    this.x = 2.0F;
    this.y = 2.0F;
    this.index = index2;
    this.address = DoomsDay.getLong() + index2;
    this.clickGuiTheme = clickGuiTheme3;
    this.clickGuiTheme2 = clickGuiTheme22;
  }
}
