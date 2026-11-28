package com.doomsdayclient.module.misc.clientspoofer;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mapping.FieldMappingResolver;
import com.doomsdayclient.module.misc.ClientSpoofer;
import com.doomsdayclient.reflect.MemberAccessorBase;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.ProtectedTextMatcher;
import com.doomsdayclient.text.StringTable;
import io.netty.buffer.Unpooled;
import net.minecraft.obf.MC_CLASS9D;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSSE;
import net.minecraft.obf.MC_CLASSTE;
import net.minecraft.obf.MC_CLASSUE;
import net.minecraft.obf.MC_CLASSVE;
import net.minecraft.obf.MC_CLASS_B;
import net.minecraft.obf.MC_CLASSgA;
import net.minecraft.obf.MC_CLASSxB;

public class ClientSpoofer1_20_5 extends ClientSpoofer {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();
  public MC_CLASSSE mcSE;
  public MemberAccessorBase memberAccessorBase;

  public ClientSpoofer1_20_5(ClientSpoofer clientSpoofer2) {
    super(clientSpoofer2);
  }

  @Override
  public Object createObject(Object connection, Object serverboundCustomPayloadPacket) {
    if (serverboundCustomPayloadPacket instanceof MC_CLASS_B) {
      MC_CLASS_B serverboundCustomPayloadPacket2;
      if ((serverboundCustomPayloadPacket2 = (MC_CLASS_B) serverboundCustomPayloadPacket)
              .MC_METHODbG()
          != this.mcSE) {
        ClientLog.setCharSequence(serverboundCustomPayloadPacket2.MC_METHODbG().toString());

        try {
          MC_CLASS9D friendlyByteBuf;
          byte[] byteValues =
              new byte[(friendlyByteBuf = new MC_CLASS9D(Unpooled.buffer())).MC_METHODcG()];
          friendlyByteBuf.MC_METHODdG(byteValues);
          String text = new String(byteValues);
          ClientLog.onObject(byteValues.length);
          ClientLog.setCharSequence(text);
        } catch (Throwable exception) {
          ClientLog.applyThrowable(exception);
        }

        if (serverboundCustomPayloadPacket2.MC_METHODbG() instanceof MC_CLASSTE) {
          if (super.clientSpoofer.getInt() == 1) {
            this.mcSE = new MC_CLASSTE(StringTable.STR_FORGE3.readString());
          } else if (super.clientSpoofer.getInt() == 2) {
            this.mcSE = new MC_CLASSTE(StringTable.STR_FABRIC2.readString());
          } else if (super.clientSpoofer.getInt() == 3) {
            this.mcSE = new MC_CLASSTE(StringTable.STR_FEATHER_FABRIC.readString());
          } else if (super.clientSpoofer.getInt() == 4) {
            this.mcSE = new MC_CLASSTE(StringTable.STR_LUNARCLIENT_V2_14_0_2408.readString());
          } else if (super.clientSpoofer.getInt() == 5) {
            this.mcSE = new MC_CLASSTE(super.customBrand.getProtectedString().readString());
          } else {
            this.mcSE = new MC_CLASSTE(StringTable.STR_VANILLA2.readString());
          }

          ((MC_CLASSgA) connection).MC_METHODeG(new MC_CLASS_B(this.mcSE));
          ClientLog.setProtectedCharSeque(StringTable.STR_NCANCEL);
          return null;
        }
      }
    } else if (super.antiForge.isActive() && serverboundCustomPayloadPacket instanceof MC_CLASSxB) {
      MC_CLASSxB clientIntentionPacket = (MC_CLASSxB) serverboundCustomPayloadPacket;
      ProtectedTextMatcher protectedTextMatch = StringTable.STR_U0000FORGE2.getProtectedTextMatch();
      if (clientIntentionPacket.MC_METHODfG().contains(protectedTextMatch)) {
        String text2 = clientIntentionPacket.MC_METHODfG().replace(protectedTextMatch, "");
        if (this.memberAccessorBase == null) {
          FieldMappingResolver fieldMappingResolver =
              super.moduleManager.doomsDay.bootstrapContext.getFieldMappings_1_8_()
                  .mappedField43
                  .fieldMappingResolver;
          this.memberAccessorBase =
              Reflector.getJvmMemberAccessor(
                  Reflector.createMemberDescriptorPa(
                      MC_CLASSxB.class,
                      new ProtectedString(fieldMappingResolver.string),
                      new ProtectedString(fieldMappingResolver.string2)));
        }

        String text3 = clientIntentionPacket.MC_METHODfG();
        if (this.memberAccessorBase != null) {
          this.memberAccessorBase.writeObject(clientIntentionPacket, text2);
        }

        ClientLog.setProtectedCharSeque(
            new ProtectedStringBuilder(text3)
                .appendProtectedCharSeque(StringTable.STR_SYMBOL_3C6F)
                .appendString(clientIntentionPacket.MC_METHODfG()));
      }
    }

    MC_CLASSUE serverboundResourcePackPacket;
    if (serverboundCustomPayloadPacket instanceof MC_CLASSUE
        && (serverboundResourcePackPacket = (MC_CLASSUE) serverboundCustomPayloadPacket)
                .MC_METHODgG().ordinal()
            == 5) {
      MC_CLASSgA connection2;
      (connection2 = (MC_CLASSgA) connection)
          .MC_METHODeG(
              new MC_CLASSUE(serverboundResourcePackPacket.MC_METHODhG(), MC_CLASSVE.MC_FIELDAD));
      connection2.MC_METHODeG(
          new MC_CLASSUE(serverboundResourcePackPacket.MC_METHODhG(), MC_CLASSVE.MC_FIELDBD));
      return null;
    } else {
      return serverboundCustomPayloadPacket;
    }
  }
}
