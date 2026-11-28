package com.doomsdayclient.command.impl;

import com.doomsdayclient.command.CommandSender;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.text.NumberParser;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.math.MathHelper;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSIE;
import net.minecraft.obf.MC_CLASSVB;
import net.minecraft.obf.MC_CLASSrA;

public class VClipCommand1_9 extends VClipCommand {
  @Override
  public boolean matchesProtectedStringArray(ProtectedString[] texts, CommandSender commandSender) {
    try {
      MC_CLASSAA instance = MC_CLASSAA.MC_METHODAA();
      double doubleValue;
      int intValue =
          (int)
              MathHelper.getDouble5(
                  MathHelper.getDouble2((doubleValue = NumberParser.getDouble(texts[1])) / 10.0));
      if (instance.MC_FIELDAA.MC_METHODwI()) {
        for (int index = 0; index < intValue - 1; index++) {
          instance.MC_FIELDAA.MC_FIELDqA.MC_METHODEB(
              new MC_CLASSIE(instance.MC_FIELDAA.MC_METHODxI()));
        }

        instance.MC_FIELDAA.MC_METHODxI()
            .MC_METHODWD(
                instance.MC_FIELDAA.MC_METHODxI().MC_FIELDoC,
                instance.MC_FIELDAA.MC_METHODxI().MC_FIELDpC + doubleValue,
                instance.MC_FIELDAA.MC_METHODxI().MC_FIELDqC);
        instance.MC_FIELDAA.MC_FIELDqA.MC_METHODEB(
            new MC_CLASSIE(instance.MC_FIELDAA.MC_METHODxI()));
      } else {
        for (int index2 = 0; index2 < intValue - 1; index2++) {
          instance.MC_FIELDAA.MC_FIELDqA.MC_METHODEB(new MC_CLASSrA(true));
        }

        instance.MC_FIELDAA.MC_FIELDqA.MC_METHODEB(
            new MC_CLASSVB(
                instance.MC_FIELDAA.MC_FIELD2A,
                instance.MC_FIELDAA.MC_FIELD3A + doubleValue,
                instance.MC_FIELDAA.MC_FIELD4A,
                true));
        instance.MC_FIELDAA.MC_METHODjC(
            instance.MC_FIELDAA.MC_FIELD2A,
            instance.MC_FIELDAA.MC_FIELD3A + doubleValue,
            instance.MC_FIELDAA.MC_FIELD4A);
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
    return (((instance = MC_CLASSAA.MC_METHODAA()).MC_FIELDAA != null
            && instance.MC_FIELDjA != null)
        && (super.matchesConstantTimeEquals(constantTimeEquals)));
  }
}
