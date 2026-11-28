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
import net.minecraft.obf.MC_CLASSOA;
import net.minecraft.obf.MC_CLASSPA;

public class ClientSpoofer1_20 extends ClientSpoofer {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public MC_CLASSKA mcKA;
  public MemberAccessorBase memberAccessorBase;

  public ClientSpoofer1_20(ClientSpoofer clientSpoofer2) {
    super(clientSpoofer2);
  }

  @Override
  public Object createObject(Object connection, Object serverboundCustomPayloadPacket) {
    if (serverboundCustomPayloadPacket instanceof MC_CLASSLA) {
      MC_CLASSLA serverboundCustomPayloadPacket2;
      MC_CLASSKA data;
      if ((data =
              (serverboundCustomPayloadPacket2 = (MC_CLASSLA) serverboundCustomPayloadPacket)
                  .MC_METHODMA())
          != this.mcKA) {
        String text = null;
        ClientLog.onObject(serverboundCustomPayloadPacket2.MC_METHODPA());
        if (serverboundCustomPayloadPacket2.MC_METHODMA() != null) {
          try {
            int intValue = data.readerIndex();
            byte[] byteValues = new byte[data.readableBytes()];
            data.readBytes(byteValues);
            data.readerIndex(intValue);
            text = new String(byteValues);
            ClientLog.onObject(byteValues.length);
            ClientLog.setCharSequence(text);
          } catch (Throwable exception) {
            ClientLog.applyThrowable(exception);
          }
        } else {
          ClientLog.setProtectedCharSeque(ProtectedString.PROTECTED_STRING);
        }

        MC_CLASSOA identifier = serverboundCustomPayloadPacket2.MC_METHODPA();
        if (StringTable.STR_BRAND2.checkString(identifier.MC_METHODQA())
            && StringTable.STR_MINECRAFT3.checkString(identifier.MC_METHODRA())) {
          MC_CLASSMA connection2 = (MC_CLASSMA) connection;
          if (super.clientSpoofer.getInt() == 1) {
            this.mcKA =
                new MC_CLASSKA(Unpooled.buffer()).MC_METHODLA(StringTable.STR_FORGE3.readString());
          } else if (super.clientSpoofer.getInt() == 2) {
            this.mcKA =
                new MC_CLASSKA(Unpooled.buffer()).MC_METHODLA(StringTable.STR_FABRIC2.readString());
          } else if (super.clientSpoofer.getInt() == 3) {
            this.mcKA =
                new MC_CLASSKA(Unpooled.buffer())
                    .MC_METHODLA(StringTable.STR_FEATHER_FABRIC.readString());
          } else if (super.clientSpoofer.getInt() == 4) {
            this.mcKA =
                new MC_CLASSKA(Unpooled.buffer())
                    .MC_METHODLA(StringTable.STR_LUNARCLIENT_V2_14_0_2408.readString());
          } else if (super.clientSpoofer.getInt() == 5) {
            this.mcKA =
                new MC_CLASSKA(Unpooled.buffer())
                    .MC_METHODLA(super.customBrand.getProtectedString().readString());
          } else {
            this.mcKA =
                new MC_CLASSKA(Unpooled.buffer())
                    .MC_METHODLA(StringTable.STR_VANILLA2.readString());
          }

          connection2.MC_METHODOA(new MC_CLASSLA(MC_CLASSLA.MC_FIELDDA, this.mcKA));
          ClientLog.setProtectedCharSeque(StringTable.STR_NCS_REPLACED);
          return null;
        }

        if (super.antiForge.isActive()) {
          if (StringTable.STR_FORGE3.containsString(identifier.MC_METHODRA())) {
            ClientLog.setProtectedCharSeque(StringTable.STR_NCS_CANCEL);
            return null;
          }

          if (text != null && text.contains(StringTable.STR_FORGE3.getProtectedTextMatch())) {
            ClientLog.setProtectedCharSeque(StringTable.STR_NCS_CANCEL);
            return null;
          }
        }
      }
    } else if (super.antiForge.isActive() && serverboundCustomPayloadPacket instanceof MC_CLASSPA) {
      MC_CLASSPA clientIntentionPacket = (MC_CLASSPA) serverboundCustomPayloadPacket;
      ProtectedTextMatcher protectedTextMatch = StringTable.STR_U0000FORGE2.getProtectedTextMatch();
      if (clientIntentionPacket.MC_METHODYA().contains(protectedTextMatch)) {
        String text2 = clientIntentionPacket.MC_METHODYA().replace(protectedTextMatch, "");
        if (this.memberAccessorBase == null) {
          FieldMappingResolver fieldMappingResolver =
              super.moduleManager.doomsDay.bootstrapContext.getFieldMappings_1_8_()
                  .mappedField43
                  .fieldMappingResolver;
          this.memberAccessorBase =
              Reflector.getJvmMemberAccessor(
                  Reflector.createMemberDescriptorPa(
                      MC_CLASSPA.class,
                      new ProtectedString(fieldMappingResolver.string),
                      new ProtectedString(fieldMappingResolver.string2)));
        }

        String hostName = clientIntentionPacket.MC_METHODYA();
        if (this.memberAccessorBase != null) {
          this.memberAccessorBase.writeObject(clientIntentionPacket, text2);
        }

        ClientLog.setProtectedCharSeque(
            new ProtectedStringBuilder(hostName)
                .appendProtectedCharSeque(StringTable.STR_SYMBOL_3C6F)
                .appendString(clientIntentionPacket.MC_METHODYA()));
      }
    }

    return serverboundCustomPayloadPacket;
  }
}
