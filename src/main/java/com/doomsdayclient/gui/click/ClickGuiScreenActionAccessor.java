package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.ColorHexInputActionEntryAdapter;
import com.doomsdayclient.gui.component.TextFieldComponent;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.util.Base64;

public final class ClickGuiScreenActionAccessor implements ColorHexInputActionEntryAdapter {
  private final ClickGuiScreen clickGuiScreen;

  public ClickGuiScreenActionAccessor(ClickGuiScreen clickGuiScreen) {
    this.clickGuiScreen = clickGuiScreen;
  }

  @Override
  public boolean matchesTextFieldComponent(TextFieldComponent textField, boolean submitted) {
    if (this.clickGuiScreen.moduleManager.doomsDay.constantTimeEquals != null
        && this.clickGuiScreen.moduleManager.doomsDay.constantTimeEquals.isActive()) {
      this.clickGuiScreen.moduleManager.minecraftBridge.minecraftClientAccess.setProtectedCharSeque(
          textField.getProtectedCharSequence());
      ClientLog.setProtectedCharSeque(StringTable.STR_SET_USERNAME);
    }

    if (StringTable.STR_DEV_TEST.matchesProtectedCharSeque(textField.getProtectedCharSequence())) {
      byte[] encoded =
          Base64.getUrlEncoder().encode(this.clickGuiScreen.moduleManager.doomsDay.getByteArray());
      try {
        ProtectedString encodedText = new ProtectedString(encoded);
        this.clickGuiScreen.clickGuiRootPanel.setString(encodedText.readString());
      } finally {
        UnsafeMemory.setByteArray(encoded);
      }
    }
    return false;
  }
}
