package com.doomsdayclient.command.impl;

import com.doomsdayclient.command.CommandSender;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.text.HexCodec;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSSA;
import net.minecraft.obf.MC_CLASSrC;
import net.minecraft.obf.MC_CLASSsC;

public class ChatCommand1_19 extends ChatCommand {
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
      this.mcAA.MC_FIELDsI.MC_METHODEM().MC_METHODHM(getMcSA(text2));
      return false;
    }
  }

  @Override
  public Object findObject(String text) {
    return getMcSA(text);
  }

  public static MC_CLASSSA getMcSA(String text) {
    MC_CLASSSA mcSA = new MC_CLASSSA("");
    int textIndex = 0;
    int textIndex2 = 0;

    int intValue;
    for (intValue = -1;
        textIndex >= 0 && (textIndex = text.indexOf("§#", textIndex)) >= 0;
        textIndex2 = textIndex) {
      if (textIndex2 < textIndex) {
        String text2 = text.substring(textIndex2, textIndex);
        MC_CLASSSA stringTextComponent;
        (stringTextComponent = new MC_CLASSSA(text2))
            .MC_METHODyQ(MC_CLASSrC.MC_FIELDYK.MC_METHODxQ(MC_CLASSsC.MC_METHODwQ(intValue)));
        mcSA.MC_METHODzQ().add(stringTextComponent);
      }

      textIndex += 8;
      if (textIndex > text.length()) {
        break;
      }

      textIndex += -6;

      try {
        int intValue2 = HexCodec.createInt(text, textIndex, textIndex + 2);
        int intValue3 = HexCodec.createInt(text, textIndex + 2, textIndex + 4);
        textIndex2 = HexCodec.createInt(text, textIndex + 4, textIndex + 6);
        intValue = -16777216;
        intValue =
            (intValue = (intValue = 0xFF000000 | intValue2 << 16) | intValue3 << 8) | textIndex2;
      } catch (Throwable exception) {
      }

      textIndex += 6;
    }

    if (textIndex2 < text.length()) {
      String text3 = text.substring(textIndex2);
      MC_CLASSSA stringTextComponent2;
      (stringTextComponent2 = new MC_CLASSSA(text3))
          .MC_METHODyQ(MC_CLASSrC.MC_FIELDYK.MC_METHODxQ(MC_CLASSsC.MC_METHODwQ(intValue)));
      mcSA.MC_METHODzQ().add(stringTextComponent2);
    }

    return mcSA;
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return ((this.mcAA.MC_FIELDFA != null && this.mcAA.MC_FIELDjA != null)
        && (super.matchesConstantTimeEquals(constantTimeEquals)));
  }
}
