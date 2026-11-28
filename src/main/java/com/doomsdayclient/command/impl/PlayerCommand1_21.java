package com.doomsdayclient.command.impl;

import com.doomsdayclient.command.CommandSender;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSAD;
import net.minecraft.obf.MC_CLASSCD;
import net.minecraft.obf.MC_CLASSkA;

public class PlayerCommand1_21 extends PlayerCommand {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();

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
        MC_CLASSAD hitResult = this.mcAA.MC_FIELDsB;
        MC_CLASSkA entity = null;
        MC_CLASSCD entityHitResult;
        if (hitResult instanceof MC_CLASSCD
            && (entityHitResult = (MC_CLASSCD) hitResult).MC_METHODyB() instanceof MC_CLASSkA) {
          entity = (MC_CLASSkA) entityHitResult.MC_METHODyB();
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
      MC_CLASSAD hitResult2 = this.mcAA.MC_FIELDsB;
      MC_CLASSkA entity2 = null;
      MC_CLASSCD entityHitResult2;
      if (hitResult2 instanceof MC_CLASSCD
          && (entityHitResult2 = (MC_CLASSCD) hitResult2).MC_METHODyB() instanceof MC_CLASSkA) {
        entity2 = (MC_CLASSkA) entityHitResult2.MC_METHODyB();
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
    return ((this.mcAA.MC_FIELDWA != null && this.mcAA.MC_FIELDiB != null)
        && (super.matchesConstantTimeEquals(constantTimeEquals)));
  }
}
