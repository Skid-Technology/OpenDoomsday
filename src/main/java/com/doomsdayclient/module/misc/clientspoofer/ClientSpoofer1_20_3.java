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
import net.minecraft.obf.MC_CLASSBA;
import net.minecraft.obf.MC_CLASSdA;
import net.minecraft.obf.MC_CLASSeA;
import net.minecraft.obf.MC_CLASSfA;
import net.minecraft.obf.MC_CLASSgA;
import net.minecraft.obf.MC_CLASShA;
import net.minecraft.obf.MC_CLASSiA;
import net.minecraft.obf.MC_CLASSjA;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSlA;

public class ClientSpoofer1_20_3 extends ClientSpoofer {
  public MC_CLASSBA mcBA = MC_CLASSBA.MC_METHODAA();
  public MC_CLASSfA mcfA;
  public MemberAccessorBase memberAccessorBase;

  public ClientSpoofer1_20_3(ClientSpoofer clientSpoofer2) {
    super(clientSpoofer2);
  }

  @Override
  public Object createObject(Object connection, Object serverboundCustomPayloadPacket) {
    if (serverboundCustomPayloadPacket instanceof MC_CLASSgA) {
      MC_CLASSgA serverboundCustomPayloadPacket2;
      if ((serverboundCustomPayloadPacket2 = (MC_CLASSgA) serverboundCustomPayloadPacket)
              .MC_METHODeA()
          != this.mcfA) {
        ClientLog.setCharSequence(serverboundCustomPayloadPacket2.MC_METHODeA().toString());
        String text = null;

        try {
          MC_CLASSdA friendlyByteBuf = new MC_CLASSdA(Unpooled.buffer());
          serverboundCustomPayloadPacket2.MC_METHODeA().MC_METHODfA(friendlyByteBuf);
          byte[] byteValues = new byte[friendlyByteBuf.MC_METHODgA()];
          friendlyByteBuf.MC_METHODhA(byteValues);
          text = new String(byteValues);
          ClientLog.onObject(byteValues.length);
          ClientLog.setCharSequence(text);
        } catch (Throwable exception) {
          ClientLog.applyThrowable(exception);
        }

        MC_CLASShA resourceLocation = serverboundCustomPayloadPacket2.MC_METHODeA().MC_METHODiA();
        if (StringTable.STR_BRAND2.checkString(resourceLocation.MC_METHODjA())
            && StringTable.STR_MINECRAFT3.checkString(resourceLocation.MC_METHODkA())) {
          if (super.clientSpoofer.getInt() == 1) {
            this.mcfA = new MC_CLASSiA(StringTable.STR_FORGE3.readString());
          } else if (super.clientSpoofer.getInt() == 2) {
            this.mcfA = new MC_CLASSiA(StringTable.STR_FABRIC2.readString());
          } else if (super.clientSpoofer.getInt() == 3) {
            this.mcfA = new MC_CLASSiA(StringTable.STR_FEATHER_FABRIC.readString());
          } else if (super.clientSpoofer.getInt() == 4) {
            this.mcfA = new MC_CLASSiA(StringTable.STR_LUNARCLIENT_V2_14_0_2408.readString());
          } else if (super.clientSpoofer.getInt() == 5) {
            this.mcfA = new MC_CLASSiA(super.customBrand.getProtectedString().readString());
          } else {
            this.mcfA = new MC_CLASSiA(StringTable.STR_VANILLA2.readString());
          }

          ((MC_CLASSjA) connection).MC_METHODlA(new MC_CLASSgA(this.mcfA));
          ClientLog.setProtectedCharSeque(StringTable.STR_NCANCEL);
          return null;
        }

        if (super.antiForge.isActive()) {
          if (StringTable.STR_FORGE3.containsString(resourceLocation.MC_METHODkA())) {
            ClientLog.setProtectedCharSeque(StringTable.STR_NCANCEL);
            return null;
          }

          if (text != null && text.contains(StringTable.STR_FORGE3.getProtectedTextMatch())) {
            ClientLog.setProtectedCharSeque(StringTable.STR_NCANCEL);
            return null;
          }
        }
      }
    } else if (super.antiForge.isActive() && serverboundCustomPayloadPacket instanceof MC_CLASSeA) {
      MC_CLASSeA clientIntentionPacket = (MC_CLASSeA) serverboundCustomPayloadPacket;
      ProtectedTextMatcher protectedTextMatch = StringTable.STR_U0000FORGE2.getProtectedTextMatch();
      if (clientIntentionPacket.MC_METHODmA().contains(protectedTextMatch)) {
        String text2 = clientIntentionPacket.MC_METHODmA().replace(protectedTextMatch, "");
        if (this.memberAccessorBase == null) {
          FieldMappingResolver fieldMappingResolver =
              super.moduleManager.doomsDay.bootstrapContext.getFieldMappings_1_20()
                  .mappedField
                  .fieldMappingResolver;
          this.memberAccessorBase =
              Reflector.getJvmMemberAccessor(
                  Reflector.createMemberDescriptorPa(
                      MC_CLASSeA.class,
                      new ProtectedString(fieldMappingResolver.string),
                      new ProtectedString(fieldMappingResolver.string2)));
        }

        String text3 = clientIntentionPacket.MC_METHODmA();
        if (this.memberAccessorBase != null) {
          this.memberAccessorBase.writeObject(clientIntentionPacket, text2);
        }

        ClientLog.setProtectedCharSeque(
            new ProtectedStringBuilder(text3)
                .appendProtectedCharSeque(StringTable.STR_SYMBOL_3C6F)
                .appendString(clientIntentionPacket.MC_METHODmA()));
      }
    }

    MC_CLASSkA serverboundResourcePackPacket;
    if (serverboundCustomPayloadPacket instanceof MC_CLASSkA
        && (serverboundResourcePackPacket = (MC_CLASSkA) serverboundCustomPayloadPacket)
                .MC_METHODnA().ordinal()
            == 5) {
      MC_CLASSjA connection2;
      (connection2 = (MC_CLASSjA) connection)
          .MC_METHODlA(
              new MC_CLASSkA(serverboundResourcePackPacket.MC_METHODoA(), MC_CLASSlA.MC_FIELDlA));
      connection2.MC_METHODlA(
          new MC_CLASSkA(serverboundResourcePackPacket.MC_METHODoA(), MC_CLASSlA.MC_FIELDmA));
      return null;
    } else {
      return serverboundCustomPayloadPacket;
    }
  }
}
