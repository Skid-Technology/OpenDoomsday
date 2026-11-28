package com.doomsdayclient.command.impl;

import com.doomsdayclient.command.CommandSender;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASShA;
import net.minecraft.obf.MC_CLASSiA;

public class PlayerCommand1_16 extends PlayerCommand {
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
        MC_CLASShA objectMouseOver = this.mcAA.MC_FIELDiA;
        MC_CLASSGA entity = null;
        MC_CLASSiA entityRayTraceResult;
        if (objectMouseOver instanceof MC_CLASSiA
            && (entityRayTraceResult = (MC_CLASSiA) objectMouseOver).MC_METHODuD()
                instanceof MC_CLASSGA) {
          entity = (MC_CLASSGA) entityRayTraceResult.MC_METHODuD();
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
      MC_CLASShA objectMouseOver2 = this.mcAA.MC_FIELDiA;
      MC_CLASSGA entity2 = null;
      MC_CLASSiA entityRayTraceResult2;
      if (objectMouseOver2 instanceof MC_CLASSiA
          && (entityRayTraceResult2 = (MC_CLASSiA) objectMouseOver2).MC_METHODuD()
              instanceof MC_CLASSGA) {
        entity2 = (MC_CLASSGA) entityRayTraceResult2.MC_METHODuD();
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
    return ((this.mcAA.MC_FIELDFA != null && this.mcAA.MC_FIELDjA != null)
        && (super.matchesConstantTimeEquals(constantTimeEquals)));
  }
}
