package com.doomsdayclient.command.impl;

import com.doomsdayclient.command.CommandSender;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.text.NumberParser;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.math.MathHelper;
import net.minecraft.obf.MC_CLASS3A;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSeB;
import net.minecraft.obf.MC_CLASSfB;
import net.minecraft.obf.MC_CLASSgB;

public class VClipCommand1_17 extends VClipCommand {
  @Override
  public boolean matchesProtectedStringArray(ProtectedString[] texts, CommandSender commandSender) {
    try {
      MC_CLASSAA minecraft = MC_CLASSAA.MC_METHODAA();
      double doubleValue;
      int intValue =
          (int)
              MathHelper.getDouble5(
                  MathHelper.getDouble2((doubleValue = NumberParser.getDouble(texts[1])) / 10.0));
      if (minecraft.MC_FIELDFA.MC_METHODyC()) {
        for (int index = 0; index < intValue - 1; index++) {
          minecraft.MC_FIELDFA.MC_FIELDYA.MC_METHODTA(
              new MC_CLASSeB(
                  minecraft.MC_FIELDFA.MC_FIELDMA,
                  minecraft.MC_FIELDFA.MC_FIELDWC,
                  minecraft.MC_FIELDFA.MC_FIELDLA));
          minecraft.MC_FIELDFA.MC_FIELDYA.MC_METHODTA(
              new MC_CLASSfB(
                  minecraft.MC_FIELDFA.MC_FIELDXC,
                  minecraft.MC_FIELDFA.MC_FIELDYC,
                  minecraft.MC_FIELDFA.MC_FIELDNA.MC_FIELDZC,
                  minecraft.MC_FIELDFA.MC_FIELDNA.MC_FIELDaC));
        }

        minecraft.MC_FIELDFA.MC_FIELDbC.MC_METHODzC(
            minecraft.MC_FIELDFA.MC_FIELDbC.MC_FIELDFB,
            minecraft.MC_FIELDFA.MC_FIELDbC.MC_FIELDGB + doubleValue,
            minecraft.MC_FIELDFA.MC_FIELDbC.MC_FIELDHB);
        minecraft.MC_FIELDFA.MC_FIELDYA.MC_METHODTA(
            new MC_CLASSeB(
                minecraft.MC_FIELDFA.MC_FIELDMA,
                minecraft.MC_FIELDFA.MC_FIELDWC,
                minecraft.MC_FIELDFA.MC_FIELDLA));
        minecraft.MC_FIELDFA.MC_FIELDYA.MC_METHODTA(
            new MC_CLASSfB(
                minecraft.MC_FIELDFA.MC_FIELDXC,
                minecraft.MC_FIELDFA.MC_FIELDYC,
                minecraft.MC_FIELDFA.MC_FIELDNA.MC_FIELDZC,
                minecraft.MC_FIELDFA.MC_FIELDNA.MC_FIELDaC));
      } else {
        for (int index2 = 0; index2 < intValue - 1; index2++) {
          minecraft.MC_FIELDFA.MC_FIELDYA.MC_METHODTA(new MC_CLASS3A(true));
        }

        minecraft.MC_FIELDFA.MC_FIELDYA.MC_METHODTA(
            new MC_CLASSgB(
                minecraft.MC_FIELDFA.MC_FIELDcC,
                minecraft.MC_FIELDFA.MC_FIELDdC + doubleValue,
                minecraft.MC_FIELDFA.MC_FIELDeC,
                true));
        minecraft.MC_FIELDFA.MC_METHOD1C(
            minecraft.MC_FIELDFA.MC_FIELDcC,
            minecraft.MC_FIELDFA.MC_FIELDdC + doubleValue,
            minecraft.MC_FIELDFA.MC_FIELDeC);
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
    return (((minecraft = MC_CLASSAA.MC_METHODAA()).MC_FIELDFA != null
            && minecraft.MC_FIELDEA != null)
        && (super.matchesConstantTimeEquals(constantTimeEquals)));
  }
}
