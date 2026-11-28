package com.doomsdayclient.command.impl;

import com.doomsdayclient.command.CommandSender;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSKA;

public class ChatCommand1_8 extends ChatCommand {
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
      this.mcAA.MC_FIELDRJ.MC_METHODcM().MC_METHODdM(new MC_CLASSKA(text2));
      return false;
    }
  }

  @Override
  public Object findObject(String text) {
    return new MC_CLASSKA(text);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    MC_CLASSAA minecraft;
    return (((minecraft = MC_CLASSAA.MC_METHODAA()).MC_FIELDDA != null
            && minecraft.MC_FIELDlA != null)
        && (super.matchesConstantTimeEquals(constantTimeEquals)));
  }
}
