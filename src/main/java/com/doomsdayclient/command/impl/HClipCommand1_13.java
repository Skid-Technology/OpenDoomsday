package com.doomsdayclient.command.impl;

import com.doomsdayclient.command.CommandSender;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.text.NumberParser;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import net.minecraft.obf.MC_CLASS4A;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSHA;

public class HClipCommand1_13 extends HClipCommand {
  @Override
  public boolean matchesProtectedStringArray(ProtectedString[] texts, CommandSender commandSender) {
    try {
      MC_CLASSAA instance = MC_CLASSAA.MC_METHODAA();
      double doubleValue = NumberParser.getDouble(texts[1]);
      MC_CLASS4A vec3d = MC_CLASS4A.MC_METHOD1I(0.0F, instance.MC_FIELDAA.MC_FIELDVA).MC_METHOD2I();
      if (instance.MC_FIELDAA.MC_METHODwI()) {
        MC_CLASSHA ridingEntity = instance.MC_FIELDAA.MC_METHODxI();
        ridingEntity.MC_METHODWD(
            ridingEntity.MC_FIELDoC + doubleValue * vec3d.MC_FIELDDC,
            ridingEntity.MC_FIELDpC,
            ridingEntity.MC_FIELDqC + doubleValue * vec3d.MC_FIELDFC);
      }

      instance.MC_FIELDAA.MC_METHODjC(
          instance.MC_FIELDAA.MC_FIELD2A + doubleValue * vec3d.MC_FIELDDC,
          instance.MC_FIELDAA.MC_FIELD3A,
          instance.MC_FIELDAA.MC_FIELD4A + doubleValue * vec3d.MC_FIELDFC);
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
    return (((instance = MC_CLASSAA.MC_METHODAA()).MC_FIELDAA != null
            && instance.MC_FIELDjA != null)
        && (super.matchesConstantTimeEquals(constantTimeEquals)));
  }
}
