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
import net.minecraft.obf.MC_CLASSbA;
import net.minecraft.obf.MC_CLASSiA;
import net.minecraft.obf.MC_CLASSjA;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSmA;

public class ClientSpoofer1_19_4 extends ClientSpoofer {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public MC_CLASSiA mciA;
  public MemberAccessorBase memberAccessorBase;

  public ClientSpoofer1_19_4(ClientSpoofer clientSpoofer2) {
    super(clientSpoofer2);
  }

  @Override
  public Object createObject(Object connection, Object serverboundCustomPayloadPacket) {
    if (serverboundCustomPayloadPacket instanceof MC_CLASSjA) {
      MC_CLASSjA serverboundCustomPayloadPacket2;
      MC_CLASSiA data;
      if ((data =
              (serverboundCustomPayloadPacket2 = (MC_CLASSjA) serverboundCustomPayloadPacket)
                  .MC_METHOD9A())
          != this.mciA) {
        String text = null;
        ClientLog.onObject(serverboundCustomPayloadPacket2.MC_METHOD0A());
        if (serverboundCustomPayloadPacket2.MC_METHOD9A() != null) {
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

        MC_CLASSbA identifier = serverboundCustomPayloadPacket2.MC_METHOD0A();
        if (StringTable.STR_BRAND2.checkString(identifier.MC_METHOD$A())
            && StringTable.STR_MINECRAFT3.checkString(identifier.MC_METHOD_A())) {
          MC_CLASSkA connection2 = (MC_CLASSkA) connection;
          if (super.clientSpoofer.getInt() == 1) {
            this.mciA =
                new MC_CLASSiA(Unpooled.buffer()).MC_METHODAB(StringTable.STR_FORGE3.readString());
          } else if (super.clientSpoofer.getInt() == 2) {
            this.mciA =
                new MC_CLASSiA(Unpooled.buffer()).MC_METHODAB(StringTable.STR_FABRIC2.readString());
          } else if (super.clientSpoofer.getInt() == 3) {
            this.mciA =
                new MC_CLASSiA(Unpooled.buffer())
                    .MC_METHODAB(StringTable.STR_FEATHER_FABRIC.readString());
          } else if (super.clientSpoofer.getInt() == 4) {
            this.mciA =
                new MC_CLASSiA(Unpooled.buffer())
                    .MC_METHODAB(StringTable.STR_LUNARCLIENT_V2_14_0_2408.readString());
          } else if (super.clientSpoofer.getInt() == 5) {
            this.mciA =
                new MC_CLASSiA(Unpooled.buffer())
                    .MC_METHODAB(super.customBrand.getProtectedString().readString());
          } else {
            this.mciA =
                new MC_CLASSiA(Unpooled.buffer())
                    .MC_METHODAB(StringTable.STR_VANILLA2.readString());
          }

          connection2.MC_METHODBB(new MC_CLASSjA(MC_CLASSjA.MC_FIELDLA, this.mciA));
          return null;
        }

        if (super.antiForge.isActive()) {
          if (StringTable.STR_FORGE3.containsString(identifier.MC_METHOD_A())) {
            ClientLog.setProtectedCharSeque(StringTable.STR_NCANCEL);
            return null;
          }

          if (text != null && text.contains(StringTable.STR_FORGE3.getProtectedTextMatch())) {
            ClientLog.setProtectedCharSeque(StringTable.STR_NCANCEL);
            return null;
          }
        }
      }
    } else if (super.antiForge.isActive() && serverboundCustomPayloadPacket instanceof MC_CLASSmA) {
      MC_CLASSmA clientIntentionPacket = (MC_CLASSmA) serverboundCustomPayloadPacket;
      ProtectedTextMatcher protectedTextMatch = StringTable.STR_U0000FORGE2.getProtectedTextMatch();
      if (clientIntentionPacket.MC_METHODCB().contains(protectedTextMatch)) {
        String text2 = clientIntentionPacket.MC_METHODCB().replace(protectedTextMatch, "");
        if (this.memberAccessorBase == null) {
          FieldMappingResolver fieldMappingResolver =
              super.moduleManager.doomsDay.bootstrapContext.getFieldMappings_1_8_()
                  .mappedField43
                  .fieldMappingResolver;
          this.memberAccessorBase =
              Reflector.getJvmMemberAccessor(
                  Reflector.createMemberDescriptorPa(
                      MC_CLASSmA.class,
                      new ProtectedString(fieldMappingResolver.string),
                      new ProtectedString(fieldMappingResolver.string2)));
        }

        String hostName = clientIntentionPacket.MC_METHODCB();
        if (this.memberAccessorBase != null) {
          this.memberAccessorBase.writeObject(clientIntentionPacket, text2);
        }

        ClientLog.setProtectedCharSeque(
            new ProtectedStringBuilder(hostName)
                .appendProtectedCharSeque(StringTable.STR_SYMBOL_3C6F)
                .appendString(clientIntentionPacket.MC_METHODCB()));
      }
    }

    return serverboundCustomPayloadPacket;
  }
}
