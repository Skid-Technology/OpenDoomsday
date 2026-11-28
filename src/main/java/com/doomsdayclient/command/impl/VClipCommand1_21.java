package com.doomsdayclient.command.impl;

import com.doomsdayclient.command.CommandSender;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.block.BlockPosAccess;
import com.doomsdayclient.text.NumberParser;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.math.MathHelper;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASShA;
import net.minecraft.obf.MC_CLASSjE;
import net.minecraft.obf.MC_CLASSxA;

public class VClipCommand1_21 extends VClipCommand {
  @Override
  public boolean matchesProtectedStringArray(ProtectedString[] texts, CommandSender commandSender) {
    try {
      if (texts.length < 2) {
        commandSender.setProtectedCharSeque(StringTable.STR_FORMAT_ERROR_USE_VCLIP_DISTANCE);
        return true;
      } else {
        MC_CLASSAA instance = MC_CLASSAA.MC_METHODuA();
        double doubleValue;
        int intValue =
            (int)
                MathHelper.getDouble5(
                    MathHelper.getDouble2((doubleValue = NumberParser.getDouble(texts[1])) / 10.0));
        if (instance.MC_FIELDWA.MC_METHODWA()) {
          for (int index = 0; index < intValue - 1; index++) {
            instance.MC_FIELDWA.MC_FIELD4A.MC_METHOD1B(
                (MC_CLASShA) BlockPosAccess.getObject4(instance.MC_FIELDWA.MC_METHODXU()));
          }

          MC_CLASSDA position = instance.MC_FIELDWA.MC_METHODxB();
          instance
              .MC_FIELDWA
              .MC_METHODXU()
              .MC_METHODDE(
                  position.MC_FIELDlA, position.MC_FIELDmA + doubleValue, position.MC_FIELDnA);
          instance.MC_FIELDWA.MC_FIELD4A.MC_METHOD1B(
              (MC_CLASShA) BlockPosAccess.getObject4(instance.MC_FIELDWA.MC_METHODXU()));
        } else {
          for (int index2 = 0; index2 < intValue - 1; index2++) {
            instance.MC_FIELDWA.MC_FIELD4A.MC_METHOD1B(new MC_CLASSxA(true, false));
          }

          MC_CLASSDA position2 = instance.MC_FIELDWA.MC_METHODxB();
          instance.MC_FIELDWA.MC_FIELD4A.MC_METHOD1B(
              new MC_CLASSjE(
                  position2.MC_FIELDlA,
                  position2.MC_FIELDmA + doubleValue,
                  position2.MC_FIELDnA,
                  true,
                  false));
          instance.MC_FIELDWA.MC_METHOD3G(
              position2.MC_FIELDlA, position2.MC_FIELDmA + doubleValue, position2.MC_FIELDnA);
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
    MC_CLASSAA instance;
    return (((instance = MC_CLASSAA.MC_METHODuA()).MC_FIELDWA != null
            && instance.MC_FIELDiB != null)
        && (super.matchesConstantTimeEquals(constantTimeEquals)));
  }
}
