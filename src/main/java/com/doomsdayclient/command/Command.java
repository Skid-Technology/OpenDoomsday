package com.doomsdayclient.command;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedString;

public abstract class Command {
  public DoomsDay doomsDay;
  public ProtectedString[] protectedStrings;
  public ProtectedString protectedString;
  public boolean enabled = true;

  public boolean matchesProtectedCharSeque(
      ProtectedCharSequence text, ProtectedString[] texts, CommandSender commandSender) {
    return this.matchesProtectedStringArray(texts, commandSender);
  }

  public abstract boolean matchesProtectedStringArray(
      ProtectedString[] texts, CommandSender commandSender);

  public abstract ProtectedString getProtectedString();

  public void setEnabled(boolean enabled2) {
    this.enabled = enabled2;
  }

  public ProtectedString readProtectedString() {
    return this.protectedString;
  }

  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return true;
  }
}
