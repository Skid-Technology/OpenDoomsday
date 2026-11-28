package com.doomsdayclient.module.render.terminal;

import com.doomsdayclient.gui.component.TextFieldComponent;

public interface TerminalInputFieldEntry {
  boolean matchesTextFieldComponent(TextFieldComponent textFieldComponent);
}
