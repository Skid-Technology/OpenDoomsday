package com.doomsdayclient.gui.dialog;

import com.doomsdayclient.gui.component.ButtonClickListener;
import com.doomsdayclient.gui.component.GuiActionListener;
import com.doomsdayclient.gui.component.GuiComponent;
import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.util.memory.UnsafeMemory;

public final class DialogFilterChangeAction implements ButtonClickListener {
  @Override
  public final void applyGuiComponent(
      GuiComponent guiComponent,
      float floatValue,
      float floatValue2,
      KeyNameRegistry keyNameRegistry) {
    GuiActionListener guiActionListener;
    if ((guiActionListener = guiComponent.readGuiActionListener()).isValid()
        && keyNameRegistry == KeyCode.keyNameRegistry33) {
      byte[] bytes = ClientLog.getProtectedStringBuilder2().getByteArray();
      byte[] byteValues = new byte[] {56, 98, 13, 73, 121, 67, 23, 92, 19};

      for (int byteIndex = 0; byteIndex < bytes.length; byteIndex++) {
        bytes[byteIndex] ^= byteValues[byteIndex % byteValues.length];
        bytes[byteIndex] =
            (byte) (bytes[byteIndex] + byteValues[byteIndex % byteValues.length] % 8);
      }

      byte[] encoded = java.util.Base64.getEncoder().encode(bytes);
      try {
        guiActionListener.setString(
            new String(encoded, java.nio.charset.StandardCharsets.US_ASCII));
      } finally {
        UnsafeMemory.setByteArray(bytes);
        UnsafeMemory.setByteArray(encoded);
      }
    }
  }
}
