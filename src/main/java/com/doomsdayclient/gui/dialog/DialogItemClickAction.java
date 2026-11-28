package com.doomsdayclient.gui.dialog;

import com.doomsdayclient.bridge.NativeBridge;
import com.doomsdayclient.gui.component.ButtonClickListener;
import com.doomsdayclient.gui.component.GuiComponent;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import java.awt.Desktop;
import java.net.URI;

public final class DialogItemClickAction implements ButtonClickListener {
  private ProtectedString protectedString;
  private NativeBridge nativeBridge;

  public DialogItemClickAction(NativeBridge nativeBridge2, ProtectedString protectedString2) {
    this.protectedString = protectedString2;
    this.nativeBridge = nativeBridge2;
  }

  @Override
  public final void applyGuiComponent(
      GuiComponent guiComponent,
      float floatValue,
      float floatValue2,
      KeyNameRegistry keyNameRegistry) {
    try {
      Desktop.getDesktop().browse(new URI(this.protectedString.readString()));
    } catch (Throwable exception) {
      try {
        if (WindowsEnvironmentKeys.isSupported()) {
          this.nativeBridge.getObject(
              new ProtectedStringBuilder(StringTable.STR_CMD_C_START)
                  .appendProtectedCharSeque(this.protectedString)
                  .readString());
          return;
        }

        if (WindowsEnvironmentKeys.isActive2()) {
          this.nativeBridge.getObject(
              new ProtectedStringBuilder(StringTable.STR_FIREFOX)
                  .appendProtectedCharSeque(this.protectedString)
                  .readString());
          return;
        }

        if (WindowsEnvironmentKeys.canRun()) {
          this.nativeBridge.getObject(
              new ProtectedStringBuilder(StringTable.STR_OPEN2)
                  .appendProtectedCharSeque(this.protectedString)
                  .readString());
          return;
        }
      } catch (Throwable exception2) {
        ClientLog.applyThrowable(exception2);
      }
    }
  }
}
