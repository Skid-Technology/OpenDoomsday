package com.doomsdayclient.command.impl;

import com.doomsdayclient.command.CommandSender;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.text.NumberParser;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.math.MathHelper;
import net.minecraft.obf.MC_CLASS8E;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSYB;
import net.minecraft.obf.MC_CLASStA;

public class VClipCommand1_12 extends VClipCommand {
  @Override
  public boolean matchesProtectedStringArray(ProtectedString[] texts, CommandSender commandSender) {
    try {
      MC_CLASSAA instance = MC_CLASSAA.MC_METHODAA();
      double doubleValue;
      int intValue =
          (int)
              MathHelper.getDouble5(
                  MathHelper.getDouble2((doubleValue = NumberParser.getDouble(texts[1])) / 10.0));
      if (instance.MC_FIELDFA.MC_METHODtK()) {
        for (int index = 0; index < intValue - 1; index++) {
          instance.MC_FIELDFA.MC_FIELDqA.MC_METHODFB(
              new MC_CLASS8E(instance.MC_FIELDFA.MC_METHODuK()));
        }

        MC_CLASSMA positionVec = instance.MC_FIELDFA.MC_METHODHC();
        instance.MC_FIELDFA.MC_METHODuK()
            .MC_METHODqD(
                positionVec.MC_FIELDSA,
                positionVec.MC_FIELDTA + doubleValue,
                positionVec.MC_FIELDUA);
        instance.MC_FIELDFA.MC_FIELDqA.MC_METHODFB(
            new MC_CLASS8E(instance.MC_FIELDFA.MC_METHODuK()));
      } else {
        for (int index2 = 0; index2 < intValue - 1; index2++) {
          instance.MC_FIELDFA.MC_FIELDqA.MC_METHODFB(new MC_CLASStA(true));
        }

        MC_CLASSMA positionVec2 = instance.MC_FIELDFA.MC_METHODHC();
        instance.MC_FIELDFA.MC_FIELDqA.MC_METHODFB(
            new MC_CLASSYB(
                positionVec2.MC_FIELDSA,
                positionVec2.MC_FIELDTA + doubleValue,
                positionVec2.MC_FIELDUA,
                true));
        instance.MC_FIELDFA.MC_METHODsC(
            positionVec2.MC_FIELDSA,
            positionVec2.MC_FIELDTA + doubleValue,
            positionVec2.MC_FIELDUA);
      }

      return false;
    } catch (NumberFormatException numberFormatException) {
      commandSender.setProtectedCharSeque(StringTable.STR_FORMAT_ERROR_USE_VCLIP_DISTANCE);
      return true;
    } catch (Exception exception) {
      commandSender.setProtectedCharSeque(StringTable.STR_UNKNOWN_VCLIP_ERROR);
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
