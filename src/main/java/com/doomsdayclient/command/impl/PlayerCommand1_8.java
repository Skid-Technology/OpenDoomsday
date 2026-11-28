package com.doomsdayclient.command.impl;

import com.doomsdayclient.command.CommandSender;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSnA;

public class PlayerCommand1_8 extends PlayerCommand {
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
        MC_CLASSnA objectMouseOver = this.mcAA.MC_FIELDzA;
        MC_CLASSNA entityHit = null;
        if (objectMouseOver.MC_FIELD1A instanceof MC_CLASSNA) {
          entityHit = (MC_CLASSNA) objectMouseOver.MC_FIELD1A;
        }

        if (entityHit == null) {
          commandSender.setProtectedCharSeque(StringTable.STR_YOU_HAVE_TO_LOOK_AT_THE_PLAYER_YOU);
          return false;
        } else {
          super.doomsDay.moduleManager.chatScreenAdapter.applyObject(
              entityHit, texts[2].append('&', '§'));
          return false;
        }
      }
    } else if (texts[1].checkProtectedString(StringTable.STR_RESET)) {
      MC_CLASSnA objectMouseOver2 = this.mcAA.MC_FIELDzA;
      MC_CLASSNA entityHit2 = null;
      if (objectMouseOver2.MC_FIELD1A instanceof MC_CLASSNA) {
        entityHit2 = (MC_CLASSNA) objectMouseOver2.MC_FIELD1A;
      }

      if (entityHit2 == null) {
        commandSender.setProtectedCharSeque(StringTable.STR_YOU_HAVE_TO_LOOK_AT_THE_PLAYER_YOU2);
        return false;
      } else {
        super.doomsDay.moduleManager.chatScreenAdapter.applyObject(entityHit2, null);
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
    return ((this.mcAA.MC_FIELDDA != null && this.mcAA.MC_FIELDlA != null)
        && (super.matchesConstantTimeEquals(constantTimeEquals)));
  }
}
