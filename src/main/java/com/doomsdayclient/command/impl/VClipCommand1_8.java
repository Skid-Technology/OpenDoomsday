package com.doomsdayclient.command.impl;

import com.doomsdayclient.command.CommandSender;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.text.NumberParser;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.math.MathHelper;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSUB;
import net.minecraft.obf.MC_CLASScA;
import net.minecraft.obf.MC_CLASSrD;

public class VClipCommand1_8 extends VClipCommand {
  @Override
  public boolean matchesProtectedStringArray(ProtectedString[] texts, CommandSender commandSender) {
    try {
      MC_CLASSAA minecraft = MC_CLASSAA.MC_METHODAA();
      double doubleValue;
      int intValue =
          (int)
              MathHelper.getDouble5(
                  MathHelper.getDouble2((doubleValue = NumberParser.getDouble(texts[1])) / 10.0));
      if (minecraft.MC_FIELDDA.MC_METHODQI()) {
        for (int index = 0; index < intValue - 1; index++) {
          minecraft.MC_FIELDDA.MC_FIELDjA.MC_METHODwA(
              new MC_CLASSrD(minecraft.MC_FIELDDA.MC_METHODRI()));
        }

        minecraft
            .MC_FIELDDA
            .MC_METHODRI()
            .MC_METHODID(
                minecraft.MC_FIELDDA.MC_METHODRI().MC_FIELDnC,
                minecraft.MC_FIELDDA.MC_METHODRI().MC_FIELDoC + doubleValue,
                minecraft.MC_FIELDDA.MC_METHODRI().MC_FIELDpC);
        minecraft.MC_FIELDDA.MC_FIELDjA.MC_METHODwA(
            new MC_CLASSrD(minecraft.MC_FIELDDA.MC_METHODRI()));
      } else {
        for (int index2 = 0; index2 < intValue - 1; index2++) {
          minecraft.MC_FIELDDA.MC_FIELDjA.MC_METHODwA(new MC_CLASScA(true));
        }

        minecraft.MC_FIELDDA.MC_FIELDjA.MC_METHODwA(
            new MC_CLASSUB(
                minecraft.MC_FIELDDA.MC_FIELDoA,
                minecraft.MC_FIELDDA.MC_FIELDpA + doubleValue,
                minecraft.MC_FIELDDA.MC_FIELDqA,
                true));
        minecraft.MC_FIELDDA.MC_METHODLC(
            minecraft.MC_FIELDDA.MC_FIELDoA,
            minecraft.MC_FIELDDA.MC_FIELDpA + doubleValue,
            minecraft.MC_FIELDDA.MC_FIELDqA);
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
    MC_CLASSAA minecraft;
    return (((minecraft = MC_CLASSAA.MC_METHODAA()).MC_FIELDDA != null
            && minecraft.MC_FIELDlA != null)
        && (super.matchesConstantTimeEquals(constantTimeEquals)));
  }
}
