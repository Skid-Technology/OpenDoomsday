package com.doomsdayclient.command.impl;

import com.doomsdayclient.command.CommandSender;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.text.NumberParser;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSPA;

public class HClipCommand1_16 extends HClipCommand {
  @Override
  public boolean matchesProtectedStringArray(ProtectedString[] texts, CommandSender commandSender) {
    try {
      MC_CLASSAA instance = MC_CLASSAA.MC_METHODAA();
      double doubleValue = NumberParser.getDouble(texts[1]);
      MC_CLASSMA vector3d =
          MC_CLASSMA.MC_METHODyK(0.0F, instance.MC_FIELDFA.MC_FIELDXA).MC_METHODzK();
      if (instance.MC_FIELDFA.MC_METHODtK()) {
        MC_CLASSPA ridingEntity;
        MC_CLASSMA positionVec = (ridingEntity = instance.MC_FIELDFA.MC_METHODuK()).MC_METHODmD();
        ridingEntity.MC_METHODqD(
            positionVec.MC_FIELDSA + doubleValue * vector3d.MC_FIELDSA,
            positionVec.MC_FIELDTA,
            positionVec.MC_FIELDUA + doubleValue * vector3d.MC_FIELDUA);
      }

      MC_CLASSMA positionVec2 = instance.MC_FIELDFA.MC_METHODHC();
      instance.MC_FIELDFA.MC_METHODsC(
          positionVec2.MC_FIELDSA + doubleValue * vector3d.MC_FIELDSA,
          positionVec2.MC_FIELDTA,
          positionVec2.MC_FIELDUA + doubleValue * vector3d.MC_FIELDUA);
      return false;
    } catch (NumberFormatException numberFormatException) {
      commandSender.setProtectedCharSeque(StringTable.STR_FORMAT_ERROR_USE_HCLIP_DISTANCE2);
      return true;
    } catch (Exception exception) {
      commandSender.setProtectedCharSeque(StringTable.STR_UNKNOWN_HCLIP_ERROR);
      ClientLog.applyThrowable(exception);
      return true;
    }
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    MC_CLASSAA instance;
    return (((instance = MC_CLASSAA.MC_METHODAA()).MC_FIELDFA != null
            && instance.MC_FIELDjA != null)
        && (super.matchesConstantTimeEquals(constantTimeEquals)));
  }
}
