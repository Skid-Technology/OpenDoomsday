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
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSiA;
import net.minecraft.obf.MC_CLASSoA;
import net.minecraft.obf.MC_CLASSpA;
import net.minecraft.obf.MC_CLASSqA;
import net.minecraft.obf.MC_CLASSsA;

public class ClientSpoofer1_19_3 extends ClientSpoofer {
  public MC_CLASSHA mcHA = MC_CLASSHA.MC_METHODEA();
  public MC_CLASSoA mcoA;
  public MemberAccessorBase memberAccessorBase;

  public ClientSpoofer1_19_3(ClientSpoofer clientSpoofer2) {
    super(clientSpoofer2);
  }

  @Override
  public Object createObject(Object connection, Object serverboundCustomPayloadPacket) {
    if (serverboundCustomPayloadPacket instanceof MC_CLASSpA) {
      MC_CLASSpA serverboundCustomPayloadPacket2;
      MC_CLASSoA data;
      if ((data =
              (serverboundCustomPayloadPacket2 = (MC_CLASSpA) serverboundCustomPayloadPacket)
                  .MC_METHOD0A())
          != this.mcoA) {
        String text = null;
        ClientLog.onObject(serverboundCustomPayloadPacket2.MC_METHOD$A());
        if (serverboundCustomPayloadPacket2.MC_METHOD0A() != null) {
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

        MC_CLASSiA identifier = serverboundCustomPayloadPacket2.MC_METHOD$A();
        if (StringTable.STR_BRAND2.checkString(identifier.MC_METHOD_A())
            && StringTable.STR_MINECRAFT3.checkString(identifier.MC_METHODAB())) {
          MC_CLASSqA connection2 = (MC_CLASSqA) connection;
          if (super.clientSpoofer.getInt() == 1) {
            this.mcoA =
                new MC_CLASSoA(Unpooled.buffer()).MC_METHODBB(StringTable.STR_FORGE3.readString());
          } else if (super.clientSpoofer.getInt() == 2) {
            this.mcoA =
                new MC_CLASSoA(Unpooled.buffer()).MC_METHODBB(StringTable.STR_FABRIC2.readString());
          } else if (super.clientSpoofer.getInt() == 3) {
            this.mcoA =
                new MC_CLASSoA(Unpooled.buffer())
                    .MC_METHODBB(StringTable.STR_FEATHER_FABRIC.readString());
          } else if (super.clientSpoofer.getInt() == 4) {
            this.mcoA =
                new MC_CLASSoA(Unpooled.buffer())
                    .MC_METHODBB(StringTable.STR_LUNARCLIENT_V2_14_0_2408.readString());
          } else if (super.clientSpoofer.getInt() == 5) {
            this.mcoA =
                new MC_CLASSoA(Unpooled.buffer())
                    .MC_METHODBB(super.customBrand.getProtectedString().readString());
          } else {
            this.mcoA =
                new MC_CLASSoA(Unpooled.buffer())
                    .MC_METHODBB(StringTable.STR_VANILLA2.readString());
          }

          connection2.MC_METHODCB(new MC_CLASSpA(MC_CLASSpA.MC_FIELDRA, this.mcoA));
          return null;
        }

        if (super.antiForge.isActive()) {
          if (StringTable.STR_FORGE3.containsString(identifier.MC_METHODAB())) {
            ClientLog.setProtectedCharSeque(StringTable.STR_NCANCEL);
            return null;
          }

          if (text != null && text.contains(StringTable.STR_FORGE3.getProtectedTextMatch())) {
            ClientLog.setProtectedCharSeque(StringTable.STR_NCANCEL);
            return null;
          }
        }
      }
    } else if (super.antiForge.isActive() && serverboundCustomPayloadPacket instanceof MC_CLASSsA) {
      MC_CLASSsA clientIntentionPacket = (MC_CLASSsA) serverboundCustomPayloadPacket;
      ProtectedTextMatcher protectedTextMatch = StringTable.STR_U0000FORGE2.getProtectedTextMatch();
      if (clientIntentionPacket.MC_METHODDB().contains(protectedTextMatch)) {
        String text2 = clientIntentionPacket.MC_METHODDB().replace(protectedTextMatch, "");
        if (this.memberAccessorBase == null) {
          FieldMappingResolver fieldMappingResolver =
              super.moduleManager.doomsDay.bootstrapContext.getFieldMappings_1_8_()
                  .mappedField43
                  .fieldMappingResolver;
          this.memberAccessorBase =
              Reflector.getJvmMemberAccessor(
                  Reflector.createMemberDescriptorPa(
                      MC_CLASSsA.class,
                      new ProtectedString(fieldMappingResolver.string),
                      new ProtectedString(fieldMappingResolver.string2)));
        }

        String hostName = clientIntentionPacket.MC_METHODDB();
        if (this.memberAccessorBase != null) {
          this.memberAccessorBase.writeObject(clientIntentionPacket, text2);
        }

        ClientLog.setProtectedCharSeque(
            new ProtectedStringBuilder(hostName)
                .appendProtectedCharSeque(StringTable.STR_SYMBOL_3C6F)
                .appendString(clientIntentionPacket.MC_METHODDB()));
      }
    }

    return serverboundCustomPayloadPacket;
  }
}
