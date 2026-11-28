package com.doomsdayclient.command.impl;

import com.doomsdayclient.command.CommandSender;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.mc.physics.Vec3dAccess;
import com.doomsdayclient.text.HexCodec;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSQB;
import net.minecraft.obf.MC_CLASSnC;

public abstract class ChatCommandFormatted extends ChatCommand {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();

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
      ((MC_CLASSnC) Vec3dAccess.getObject14()).MC_METHODPR(this.getMcQB(text2));
      return false;
    }
  }

  public abstract Object getObject(String text);

  public abstract void applyObject(Object value, int intValue, String text);

  @Override
  public Object findObject(String text) {
    return this.getMcQB(text);
  }

  public MC_CLASSQB getMcQB(String text) {
    MC_CLASSQB mcQB = (MC_CLASSQB) this.getObject("");
    int textIndex = 0;
    int textIndex2 = 0;

    int intValue;
    for (intValue = -1;
        textIndex >= 0 && (textIndex = text.indexOf("§#", textIndex)) >= 0;
        textIndex2 = textIndex) {
      if (textIndex2 < textIndex) {
        String text2 = text.substring(textIndex2, textIndex);
        this.applyObject(mcQB, intValue, text2);
      }

      textIndex += 8;
      if (textIndex > text.length()) {
        break;
      }

      textIndex += -6;

      try {
        int intValue2 = HexCodec.createInt(text, textIndex, textIndex + 2);
        textIndex2 = HexCodec.createInt(text, textIndex + 2, textIndex + 4);
        int intValue3 = HexCodec.createInt(text, textIndex + 4, textIndex + 6);
        intValue = -16777216;
        intValue =
            (intValue = (intValue = 0xFF000000 | intValue2 << 16) | textIndex2 << 8) | intValue3;
      } catch (Throwable exception) {
      }

      textIndex += 6;
    }

    if (textIndex2 < text.length()) {
      String text3 = text.substring(textIndex2);
      this.applyObject(mcQB, intValue, text3);
    }

    return mcQB;
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return ((this.mcAA.MC_FIELDWA != null && this.mcAA.MC_FIELDiB != null)
        && (super.matchesConstantTimeEquals(constantTimeEquals)));
  }
}
