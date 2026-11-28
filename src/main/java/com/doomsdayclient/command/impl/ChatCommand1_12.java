package com.doomsdayclient.command.impl;

import com.doomsdayclient.command.CommandSender;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSSA;
import net.minecraft.obf.MC_CLASSZF;

public class ChatCommand1_12 extends ChatCommand {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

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
      this.mcAA.MC_FIELDkJ.MC_METHODiN(MC_CLASSZF.MC_FIELDlJ, new MC_CLASSSA(text2));
      return false;
    }
  }

  @Override
  public Object findObject(String text) {
    return new MC_CLASSSA(text);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return ((this.mcAA.MC_FIELDAA != null && this.mcAA.MC_FIELDjA != null)
        && (super.matchesConstantTimeEquals(constantTimeEquals)));
  }
}
