package com.doomsdayclient.command.impl;

import com.doomsdayclient.command.CommandSender;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSbB;

public class ChatCommand1_16 extends ChatCommand {
  public MC_CLASSHA mcHA = MC_CLASSHA.MC_METHODMA();

  @Override
  public boolean matchesProtectedStringArray(ProtectedString[] texts, CommandSender commandSender) {
    return false;
  }

  @Override
  public boolean matchesProtectedCharSeque(
      ProtectedCharSequence text, ProtectedString[] texts, CommandSender commandSender) {
    if (texts.length < 2) {
      commandSender.setProtectedCharSeque(StringTable.STR_FORMAT_ERROR_USE_CHAT_MESSAGE);
      return false;
    } else {
      String text2 = text.getProtectedString().withInt(5).readString().replace('&', '§');
      this.mcHA.MC_FIELDFC.MC_METHODqD(MC_CLASSbB.MC_FIELDGC, new MC_CLASSIA(text2));
      return false;
    }
  }

  @Override
  public Object findObject(String text) {
    return new MC_CLASSIA(text);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return ((this.mcHA.MC_FIELDCA != null && this.mcHA.MC_FIELDEA != null)
        && (super.matchesConstantTimeEquals(constantTimeEquals)));
  }
}
