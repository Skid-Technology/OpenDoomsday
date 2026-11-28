package com.doomsdayclient.command.impl;

import com.doomsdayclient.command.CommandSender;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import net.minecraft.obf.MC_CLASS.C;
import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSIA;

public class ChatCommand1_9 extends ChatCommand {
  public MC_CLASSCA mcCA = MC_CLASSCA.MC_METHODCA();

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
      this.mcCA.MC_FIELDCE.MC_METHODUH(C.MC_FIELDDE, new MC_CLASSIA(text2));
      return false;
    }
  }

  @Override
  public Object findObject(String text) {
    return new MC_CLASSIA(text);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return ((this.mcCA.MC_FIELDDA != null && this.mcCA.MC_FIELDRA != null)
        && (super.matchesConstantTimeEquals(constantTimeEquals)));
  }
}
