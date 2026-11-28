package com.doomsdayclient.command.impl;

import com.doomsdayclient.command.CommandSender;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.text.NumberParser;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSRA;
import net.minecraft.obf.MC_CLASSyA;

public class HClipCommand1_8 extends HClipCommand {
  public static MC_CLASSyA createMcyA(float floatValue, float floatValue2) {
    float floatValue3 =
        MC_CLASSRA.MC_METHODFC(-floatValue2 * (float) (Math.PI / 180.0) - (float) Math.PI);
    floatValue2 =
        MC_CLASSRA.MC_METHODEC(-floatValue2 * (float) (Math.PI / 180.0) - (float) Math.PI);
    float floatValue4 = -MC_CLASSRA.MC_METHODFC(-floatValue * (float) (Math.PI / 180.0));
    floatValue = MC_CLASSRA.MC_METHODEC(-floatValue * (float) (Math.PI / 180.0));
    return new MC_CLASSyA(floatValue2 * floatValue4, floatValue, floatValue3 * floatValue4);
  }

  @Override
  public boolean matchesProtectedStringArray(ProtectedString[] texts, CommandSender commandSender) {
    try {
      MC_CLASSAA minecraft = MC_CLASSAA.MC_METHODAA();
      double doubleValue = NumberParser.getDouble(texts[1]);
      MC_CLASSyA vec3d = createMcyA(0.0F, minecraft.MC_FIELDDA.MC_FIELDHA).MC_METHODUI();
      if (minecraft.MC_FIELDDA.MC_METHODQI()) {
        MC_CLASSJA ridingEntity = minecraft.MC_FIELDDA.MC_METHODRI();
        ridingEntity.MC_METHODID(
            ridingEntity.MC_FIELDnC + doubleValue * vec3d.MC_FIELDGC,
            ridingEntity.MC_FIELDoC,
            ridingEntity.MC_FIELDpC + doubleValue * vec3d.MC_FIELDIC);
      }

      minecraft.MC_FIELDDA.MC_METHODLC(
          minecraft.MC_FIELDDA.MC_FIELDoA + doubleValue * vec3d.MC_FIELDGC,
          minecraft.MC_FIELDDA.MC_FIELDpA,
          minecraft.MC_FIELDDA.MC_FIELDqA + doubleValue * vec3d.MC_FIELDIC);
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
    MC_CLASSAA minecraft;
    return (((minecraft = MC_CLASSAA.MC_METHODAA()).MC_FIELDDA != null
            && minecraft.MC_FIELDlA != null)
        && (super.matchesConstantTimeEquals(constantTimeEquals)));
  }
}
