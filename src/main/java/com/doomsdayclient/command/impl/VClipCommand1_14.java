package com.doomsdayclient.command.impl;

import com.doomsdayclient.command.CommandSender;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.text.NumberParser;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.math.MathHelper;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSuA;
import net.minecraft.obf.MC_CLASSwA;
import net.minecraft.obf.MC_CLASSxA;
import net.minecraft.obf.MC_CLASSyA;

public class VClipCommand1_14 extends VClipCommand {
  @Override
  public boolean matchesProtectedStringArray(ProtectedString[] texts, CommandSender commandSender) {
    try {
      if (texts.length < 2) {
        commandSender.setProtectedCharSeque(StringTable.STR_FORMAT_ERROR_USE_VCLIP_DISTANCE);
        return true;
      } else {
        MC_CLASSLA instance = MC_CLASSLA.MC_METHODBA();
        double doubleValue;
        int intValue =
            (int)
                MathHelper.getDouble5(
                    MathHelper.getDouble2((doubleValue = NumberParser.getDouble(texts[1])) / 10.0));
        if (instance.MC_FIELDLA.MC_METHODaA()) {
          for (int index = 0; index < intValue - 1; index++) {
            instance.MC_FIELDLA.MC_FIELDfA.MC_METHODcA(
                new MC_CLASSuA(instance.MC_FIELDLA.MC_METHODbA()));
          }

          MC_CLASSwA position = instance.MC_FIELDLA.MC_METHODdA();
          instance.MC_FIELDLA.MC_METHODbA()
              .MC_METHODeA(
                  position.MC_FIELDgA, position.MC_FIELDhA + doubleValue, position.MC_FIELDiA);
          instance.MC_FIELDLA.MC_FIELDfA.MC_METHODcA(
              new MC_CLASSuA(instance.MC_FIELDLA.MC_METHODbA()));
        } else {
          for (int index2 = 0; index2 < intValue - 1; index2++) {
            instance.MC_FIELDLA.MC_FIELDfA.MC_METHODcA(new MC_CLASSxA(true));
          }

          MC_CLASSwA position2 = instance.MC_FIELDLA.MC_METHODdA();
          instance.MC_FIELDLA.MC_FIELDfA.MC_METHODcA(
              new MC_CLASSyA(
                  position2.MC_FIELDgA,
                  position2.MC_FIELDhA + doubleValue,
                  position2.MC_FIELDiA,
                  true));
          instance.MC_FIELDLA.MC_METHODfA(
              position2.MC_FIELDgA, position2.MC_FIELDhA + doubleValue, position2.MC_FIELDiA);
        }

        return false;
      }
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
    MC_CLASSLA instance;
    return (((instance = MC_CLASSLA.MC_METHODBA()).MC_FIELDLA != null
            && instance.MC_FIELDIA != null)
        && (super.matchesConstantTimeEquals(constantTimeEquals)));
  }
}
