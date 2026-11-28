package com.doomsdayclient.module.render.terminal;

import com.doomsdayclient.input.KeyNameRegistry;

public interface TerminalKeyListenerEntry {
  boolean matchesKeyNameRegistry(KeyNameRegistry keyNameRegistry);
}
