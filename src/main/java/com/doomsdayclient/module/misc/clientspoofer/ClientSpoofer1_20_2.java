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
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASSQA;
import net.minecraft.obf.MC_CLASSRA;

public class ClientSpoofer1_20_2 extends ClientSpoofer {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public MC_CLASSKA mcKA;
  public MemberAccessorBase memberAccessorBase;

  public ClientSpoofer1_20_2(ClientSpoofer clientSpoofer2) {
    super(clientSpoofer2);
  }

  @Override
  public Object createObject(Object connection, Object serverboundCustomPayloadPacket) {
    if (serverboundCustomPayloadPacket instanceof MC_CLASSMA) {
      MC_CLASSMA serverboundCustomPayloadPacket2;
      if ((serverboundCustomPayloadPacket2 = (MC_CLASSMA) serverboundCustomPayloadPacket)
              .MC_METHODNA()
          != this.mcKA) {
        ClientLog.setCharSequence(serverboundCustomPayloadPacket2.MC_METHODNA().toString());
        String text = null;

        try {
          MC_CLASSQA friendlyByteBuf = new MC_CLASSQA(Unpooled.buffer());
          serverboundCustomPayloadPacket2.MC_METHODNA().MC_METHODSA(friendlyByteBuf);
          byte[] byteValues = new byte[friendlyByteBuf.MC_METHODTA()];
          friendlyByteBuf.MC_METHODYA(byteValues);
          text = new String(byteValues);
          ClientLog.onObject(byteValues.length);
          ClientLog.setCharSequence(text);
        } catch (Throwable exception) {
          ClientLog.applyThrowable(exception);
        }

        MC_CLASSPA resourceLocation = serverboundCustomPayloadPacket2.MC_METHODNA().MC_METHODPA();
        if (StringTable.STR_BRAND2.checkString(resourceLocation.MC_METHODQA())
            && StringTable.STR_MINECRAFT3.checkString(resourceLocation.MC_METHODRA())) {
          if (super.clientSpoofer.getInt() == 1) {
            this.mcKA = new MC_CLASSLA(StringTable.STR_FORGE3.readString());
          } else if (super.clientSpoofer.getInt() == 2) {
            this.mcKA = new MC_CLASSLA(StringTable.STR_FABRIC2.readString());
          } else if (super.clientSpoofer.getInt() == 3) {
            this.mcKA = new MC_CLASSLA(StringTable.STR_FEATHER_FABRIC.readString());
          } else if (super.clientSpoofer.getInt() == 4) {
            this.mcKA = new MC_CLASSLA(StringTable.STR_LUNARCLIENT_V2_14_0_2408.readString());
          } else if (super.clientSpoofer.getInt() == 5) {
            this.mcKA = new MC_CLASSLA(super.customBrand.getProtectedString().readString());
          } else {
            this.mcKA = new MC_CLASSLA(StringTable.STR_VANILLA2.readString());
          }

          ((MC_CLASSNA) connection).MC_METHODOA(new MC_CLASSMA(this.mcKA));
          ClientLog.setProtectedCharSeque(StringTable.STR_NCS_REPLACED);
          return null;
        }

        if (super.antiForge.isActive()) {
          if (StringTable.STR_FORGE3.containsString(resourceLocation.MC_METHODRA())) {
            ClientLog.setProtectedCharSeque(StringTable.STR_NCS_CANCEL);
            return null;
          }

          if (text != null && text.contains(StringTable.STR_FORGE3.getProtectedTextMatch())) {
            ClientLog.setProtectedCharSeque(StringTable.STR_NCS_CANCEL);
            return null;
          }
        }
      }
    } else if (super.antiForge.isActive() && serverboundCustomPayloadPacket instanceof MC_CLASSRA) {
      MC_CLASSRA clientIntentionPacket = (MC_CLASSRA) serverboundCustomPayloadPacket;
      ProtectedTextMatcher protectedTextMatch = StringTable.STR_U0000FORGE2.getProtectedTextMatch();
      if (clientIntentionPacket.MC_METHODUA().contains(protectedTextMatch)) {
        String text2 = clientIntentionPacket.MC_METHODUA().replace(protectedTextMatch, "");
        if (this.memberAccessorBase == null) {
          FieldMappingResolver mapping =
              super.moduleManager.doomsDay.bootstrapContext.getFieldMappings_1_8_()
                  .mappedField43
                  .fieldMappingResolver;
          this.memberAccessorBase =
              Reflector.getJvmMemberAccessor(
                  Reflector.createMemberDescriptorPa(
                      MC_CLASSRA.class,
                      new ProtectedString(mapping.string),
                      new ProtectedString(mapping.string2)));
        }

        String text3 = clientIntentionPacket.MC_METHODUA();
        if (this.memberAccessorBase != null) {
          this.memberAccessorBase.writeObject(clientIntentionPacket, text2);
        }

        ClientLog.setProtectedCharSeque(
            new ProtectedStringBuilder(text3)
                .appendProtectedCharSeque(StringTable.STR_SYMBOL_3C6F)
                .appendString(clientIntentionPacket.MC_METHODUA()));
      }
    }

    return serverboundCustomPayloadPacket;
  }
}
