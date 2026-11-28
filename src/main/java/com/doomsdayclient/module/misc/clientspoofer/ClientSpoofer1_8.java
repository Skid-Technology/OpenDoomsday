package com.doomsdayclient.module.misc.clientspoofer;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.misc.ClientSpoofer;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedTextMatcher;
import com.doomsdayclient.text.StringTable;
import io.netty.buffer.Unpooled;
import net.minecraft.obf.MC_CLASS2A;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSQA;
import net.minecraft.obf.MC_CLASSQE;
import net.minecraft.obf.MC_CLASScA;
import net.minecraft.obf.MC_CLASSjA;

public class ClientSpoofer1_8 extends ClientSpoofer {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public MC_CLASS2A mc2A;

  public ClientSpoofer1_8(ClientSpoofer clientSpoofer2) {
    super(clientSpoofer2);
  }

  @Override
  public Object createObject(Object networkManager, Object cPacketCustomPayload) {
    if (cPacketCustomPayload instanceof MC_CLASScA) {
      return cPacketCustomPayload;
    } else if (cPacketCustomPayload instanceof MC_CLASSjA) {
      return cPacketCustomPayload;
    } else {
      MC_CLASSQE cPacketCustomPayload2;
      if (cPacketCustomPayload instanceof MC_CLASSQE
          && (cPacketCustomPayload2 = (MC_CLASSQE) cPacketCustomPayload).MC_METHODNK()
              != this.mc2A) {
        String text = null;
        ClientLog.setCharSequence(cPacketCustomPayload2.MC_METHODOK());
        if (cPacketCustomPayload2.MC_METHODNK() != null) {
          try {
            int intValue = cPacketCustomPayload2.MC_METHODNK().MC_METHODPK();
            cPacketCustomPayload2.MC_METHODNK().MC_METHODQK();
            byte[] byteValues = new byte[cPacketCustomPayload2.MC_METHODNK().MC_METHODRK()];
            cPacketCustomPayload2.MC_METHODNK().MC_METHODSK(byteValues);
            cPacketCustomPayload2.MC_METHODNK().MC_METHODTK(intValue);
            ClientLog.setCharSequence(text = new String(byteValues));
          } catch (Throwable exception) {
            ClientLog.applyThrowable(exception);
          }
        } else {
          ClientLog.setProtectedCharSeque(ProtectedString.PROTECTED_STRING);
        }

        String channelName = cPacketCustomPayload2.MC_METHODOK();
        if (StringTable.STR_MC_BRAND.checkString(channelName)) {
          if (super.clientSpoofer.getInt() == 1) {
            this.mc2A =
                new MC_CLASS2A(Unpooled.buffer())
                    .MC_METHODUK(StringTable.STR_FML_FORGE.readString());
          } else if (super.clientSpoofer.getInt() == 2) {
            this.mc2A =
                new MC_CLASS2A(Unpooled.buffer()).MC_METHODUK(StringTable.STR_FABRIC2.readString());
          } else if (super.clientSpoofer.getInt() == 3) {
            this.mc2A =
                new MC_CLASS2A(Unpooled.buffer())
                    .MC_METHODUK(StringTable.STR_FEATHER_FORGE.readString());
          } else if (super.clientSpoofer.getInt() == 4) {
            this.mc2A =
                new MC_CLASS2A(Unpooled.buffer())
                    .MC_METHODUK(StringTable.STR_LUNARCLIENT_V2_14_0_2408.readString());
          } else if (super.clientSpoofer.getInt() == 5) {
            this.mc2A =
                new MC_CLASS2A(Unpooled.buffer())
                    .MC_METHODUK(super.customBrand.getProtectedString().readString());
          } else {
            this.mc2A =
                new MC_CLASS2A(Unpooled.buffer())
                    .MC_METHODUK(StringTable.STR_VANILLA2.readString());
          }

          ((MC_CLASSQA) networkManager).MC_METHODcA(new MC_CLASSQE(channelName, this.mc2A));
          return null;
        }

        if (super.antiForge.isActive()) {
          ProtectedTextMatcher protectedTextMatch = StringTable.STR_FORGE3.getProtectedTextMatch();
          ProtectedTextMatcher protectedTextMatch2 = StringTable.STR_FML.getProtectedTextMatch();
          if (channelName.contains(protectedTextMatch)
              || channelName.contains(protectedTextMatch2)) {
            ClientLog.setProtectedCharSeque(StringTable.STR_NCS_CANCEL_1);
            return null;
          }

          if (text != null && text.contains(protectedTextMatch)
              || text.contains(protectedTextMatch2)) {
            ClientLog.setProtectedCharSeque(StringTable.STR_NCS_CANCEL_2);
            return null;
          }
        }
      }

      return cPacketCustomPayload;
    }
  }
}
