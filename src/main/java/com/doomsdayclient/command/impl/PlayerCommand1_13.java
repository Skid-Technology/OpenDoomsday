package com.doomsdayclient.command.impl;

import com.doomsdayclient.command.CommandSender;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSfA;

public class PlayerCommand1_13 extends PlayerCommand {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  @Override
  public boolean matchesProtectedStringArray(ProtectedString[] texts, CommandSender commandSender) {
    return false;
  }

  @Override
  public boolean matchesProtectedCharSeque(
      ProtectedCharSequence text, ProtectedString[] texts, CommandSender commandSender) {
    if (texts.length < 2) {
      commandSender.setProtectedCharSeque(StringTable.STR_FORMAT_ERROR_USE_PLAYER_SETNAME_RE);
      return false;
    } else if (texts[1].checkProtectedString(StringTable.STR_SETNAME)) {
      if (texts.length < 3) {
        commandSender.setProtectedCharSeque(StringTable.STR_FORMAT_ERROR_USE_PLAYER_SETNAME_NE);
        return false;
      } else {
        MC_CLASSfA objectMouseOver = this.mcAA.MC_FIELDhA;
        MC_CLASSKA entity = null;
        if (objectMouseOver.MC_FIELDiA instanceof MC_CLASSKA) {
          entity = (MC_CLASSKA) objectMouseOver.MC_FIELDiA;
        }

        if (entity == null) {
          commandSender.setProtectedCharSeque(StringTable.STR_YOU_HAVE_TO_LOOK_AT_THE_PLAYER_YOU);
          return false;
        } else {
          super.doomsDay.moduleManager.chatScreenAdapter.applyObject(
              entity, texts[2].append('&', '§'));
          return false;
        }
      }
    } else if (texts[1].checkProtectedString(StringTable.STR_RESET)) {
      MC_CLASSfA objectMouseOver2 = this.mcAA.MC_FIELDhA;
      MC_CLASSKA entity2 = null;
      if (objectMouseOver2.MC_FIELDiA instanceof MC_CLASSKA) {
        entity2 = (MC_CLASSKA) objectMouseOver2.MC_FIELDiA;
      }

      if (entity2 == null) {
        commandSender.setProtectedCharSeque(StringTable.STR_YOU_HAVE_TO_LOOK_AT_THE_PLAYER_YOU2);
        return false;
      } else {
        super.doomsDay.moduleManager.chatScreenAdapter.applyObject(entity2, null);
        return false;
      }
    } else if (texts[1].checkProtectedString(StringTable.STR_RESETALL)) {
      super.doomsDay.moduleManager.chatScreenAdapter.execute();
      return false;
    } else {
      commandSender.setProtectedCharSeque(StringTable.STR_FORMAT_ERROR_USE_PLAYER_SETNAME_RE);
      return false;
    }
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return ((this.mcAA.MC_FIELDAA != null && this.mcAA.MC_FIELDjA != null)
        && (super.matchesConstantTimeEquals(constantTimeEquals)));
  }
}
