package com.doomsdayclient.module.render.terminal;

import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.module.render.Terminal;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedString;

public final class TerminalKeyListener implements TerminalKeyListenerEntry {
  private final Terminal terminal;

  public TerminalKeyListener(Terminal terminal2) {
    super();
    this.terminal = terminal2;
  }

  @Override
  public final boolean matchesKeyNameRegistry(KeyNameRegistry keyNameRegistry) {
    if (keyNameRegistry == KeyCode.keyNameRegistry20) {
      if (this.terminal.index > 0) {
        this.terminal.index--;
      }
    } else {
      if (keyNameRegistry != KeyCode.keyNameRegistry19) {
        return false;
      }

      if (this.terminal.index < this.terminal.fastArrayList2.getIndex()) {
        this.terminal.index++;
      }
    }

    if (this.terminal.index == this.terminal.fastArrayList2.getIndex()) {
      this.terminal.terminal.applyProtectedCharSeque(ProtectedString.PROTECTED_STRING2);
    } else {
      this.terminal.terminal.applyProtectedCharSeque(
          (ProtectedCharSequence) this.terminal.fastArrayList2.getObject(this.terminal.index));
    }

    return false;
  }
}
