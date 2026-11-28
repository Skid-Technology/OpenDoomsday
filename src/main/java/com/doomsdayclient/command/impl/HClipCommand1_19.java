package com.doomsdayclient.command.impl;

import com.doomsdayclient.command.CommandSender;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.text.NumberParser;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSUB;
import net.minecraft.obf.MC_CLASSkA;

public class HClipCommand1_19 extends HClipCommand {
  public static MC_CLASSkA createMckA(float doubleValue, float floatValue) {
    float floatValue2 =
        MC_CLASSUB.MC_METHOD2C(-floatValue * (float) (Math.PI / 180.0) - (float) Math.PI);
    floatValue = MC_CLASSUB.MC_METHOD3C(-floatValue * (float) (Math.PI / 180.0) - (float) Math.PI);
    float floatValue3 = -MC_CLASSUB.MC_METHOD2C(-doubleValue * (float) (Math.PI / 180.0));
    doubleValue = MC_CLASSUB.MC_METHOD3C(-doubleValue * (float) (Math.PI / 180.0));
    return new MC_CLASSkA(
        (double) (floatValue * floatValue3),
        (double) doubleValue,
        (double) (floatValue2 * floatValue3));
  }

  @Override
  public boolean matchesProtectedStringArray(ProtectedString[] texts, CommandSender commandSender) {
    try {
      MC_CLASSAA minecraft = MC_CLASSAA.MC_METHODAA();
      double doubleValue = NumberParser.getDouble(texts[1]);
      MC_CLASSkA vec3 = createMckA(0.0F, minecraft.MC_FIELDFA.MC_FIELDMA).MC_METHOD4C();
      if (minecraft.MC_FIELDFA.MC_METHODyC()) {
        MC_CLASSEA ridingEntity = minecraft.MC_FIELDFA.MC_FIELDbC;
        minecraft.MC_FIELDFA.MC_FIELDbC.MC_METHODzC(
            minecraft.MC_FIELDFA.MC_FIELDbC.MC_FIELDFB + doubleValue * vec3.MC_FIELDuA,
            ridingEntity.MC_FIELDGB,
            ridingEntity.MC_FIELDHB + doubleValue * vec3.MC_FIELDwA);
      }

      minecraft.MC_FIELDFA.MC_METHOD1C(
          minecraft.MC_FIELDFA.MC_FIELDcC + doubleValue * vec3.MC_FIELDuA,
          minecraft.MC_FIELDFA.MC_FIELDdC,
          minecraft.MC_FIELDFA.MC_FIELDeC + doubleValue * vec3.MC_FIELDwA);
      return false;
    } catch (NumberFormatException numberFormatException) {
      commandSender.setProtectedCharSeque(StringTable.STR_FORMAT_ERROR_USE_HCLIP_DISTANCE);
      return true;
    } catch (Exception exception) {
      commandSender.setProtectedCharSeque(StringTable.STR_UNKNOWN_HCLIP_ERROR);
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
