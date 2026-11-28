package com.doomsdayclient.command.impl;

import com.doomsdayclient.command.CommandSender;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.text.NumberParser;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSVA;

public class HClipCommand1_21 extends HClipCommand {
  @Override
  public boolean matchesProtectedStringArray(ProtectedString[] texts, CommandSender commandSender) {
    try {
      MC_CLASSAA instance = MC_CLASSAA.MC_METHODuA();
      double doubleValue = NumberParser.getDouble(texts[1]);
      MC_CLASSDA vec3 =
          MC_CLASSDA.MC_METHODWU(0.0F, instance.MC_FIELDWA.MC_METHODfB()).MC_METHODRG();
      if (instance.MC_FIELDWA.MC_METHODWA()) {
        MC_CLASSVA rootVehicle;
        MC_CLASSDA position = (rootVehicle = instance.MC_FIELDWA.MC_METHODXU()).MC_METHODjB();
        rootVehicle.MC_METHODDE(
            position.MC_FIELDlA + doubleValue * vec3.MC_FIELDlA,
            position.MC_FIELDmA,
            position.MC_FIELDnA + doubleValue * vec3.MC_FIELDnA);
      }

      MC_CLASSDA position2 = instance.MC_FIELDWA.MC_METHODxB();
      instance.MC_FIELDWA.MC_METHOD3G(
          position2.MC_FIELDlA + doubleValue * vec3.MC_FIELDlA,
          position2.MC_FIELDmA,
          position2.MC_FIELDnA + doubleValue * vec3.MC_FIELDnA);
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
    return (((instance = MC_CLASSAA.MC_METHODuA()).MC_FIELDWA != null
            && instance.MC_FIELDiB != null)
        && (super.matchesConstantTimeEquals(constantTimeEquals)));
  }
}
