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
import net.minecraft.obf.MC_CLASSIB;
import net.minecraft.obf.MC_CLASSQA;
import net.minecraft.obf.MC_CLASSvB;
import net.minecraft.obf.MC_CLASSwB;
import net.minecraft.obf.MC_CLASSxB;
import net.minecraft.obf.MC_CLASSzB;

public class ClientSpoofer1_17 extends ClientSpoofer {
  public MC_CLASSQA mcQA = MC_CLASSQA.MC_METHODDA();
  public MC_CLASSvB mcvB;
  public MemberAccessorBase memberAccessorBase;

  public ClientSpoofer1_17(ClientSpoofer clientSpoofer2) {
    super(clientSpoofer2);
  }

  @Override
  public Object createObject(Object connection, Object serverboundCustomPayloadPacket) {
    if (serverboundCustomPayloadPacket instanceof MC_CLASSwB) {
      MC_CLASSwB serverboundCustomPayloadPacket2;
      MC_CLASSvB data;
      if ((data =
              (serverboundCustomPayloadPacket2 = (MC_CLASSwB) serverboundCustomPayloadPacket)
                  .MC_METHODcE())
          != this.mcvB) {
        String text = null;
        ClientLog.onObject(serverboundCustomPayloadPacket2.MC_METHODdE());
        if (serverboundCustomPayloadPacket2.MC_METHODcE() != null) {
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

        MC_CLASSIB identifier = serverboundCustomPayloadPacket2.MC_METHODdE();
        if (StringTable.STR_BRAND2.checkString(identifier.MC_METHODGC())
            && StringTable.STR_MINECRAFT3.checkString(identifier.MC_METHODeE())) {
          MC_CLASSxB connection2 = (MC_CLASSxB) connection;
          if (super.clientSpoofer.getInt() == 1) {
            this.mcvB =
                new MC_CLASSvB(Unpooled.buffer()).MC_METHODfE(StringTable.STR_FORGE3.readString());
          } else if (super.clientSpoofer.getInt() == 2) {
            this.mcvB =
                new MC_CLASSvB(Unpooled.buffer()).MC_METHODfE(StringTable.STR_FABRIC2.readString());
          } else if (super.clientSpoofer.getInt() == 3) {
            this.mcvB =
                new MC_CLASSvB(Unpooled.buffer())
                    .MC_METHODfE(StringTable.STR_FEATHER_FABRIC.readString());
          } else if (super.clientSpoofer.getInt() == 4) {
            this.mcvB =
                new MC_CLASSvB(Unpooled.buffer())
                    .MC_METHODfE(StringTable.STR_LUNARCLIENT_V2_14_0_2408.readString());
          } else if (super.clientSpoofer.getInt() == 5) {
            this.mcvB =
                new MC_CLASSvB(Unpooled.buffer())
                    .MC_METHODfE(super.customBrand.getProtectedString().readString());
          } else {
            this.mcvB =
                new MC_CLASSvB(Unpooled.buffer())
                    .MC_METHODfE(StringTable.STR_VANILLA2.readString());
          }

          connection2.MC_METHODgE(new MC_CLASSwB(MC_CLASSwB.MC_FIELDNC, this.mcvB));
          return null;
        }

        if (super.antiForge.isActive()) {
          if (StringTable.STR_FORGE3.containsString(identifier.MC_METHODeE())) {
            ClientLog.setProtectedCharSeque(StringTable.STR_NCANCEL);
            return null;
          }

          if (text != null && text.contains(StringTable.STR_FORGE3.getProtectedTextMatch())) {
            ClientLog.setProtectedCharSeque(StringTable.STR_NCANCEL);
            return null;
          }
        }
      }
    } else if (super.antiForge.isActive() && serverboundCustomPayloadPacket instanceof MC_CLASSzB) {
      MC_CLASSzB clientIntentionPacket = (MC_CLASSzB) serverboundCustomPayloadPacket;
      ProtectedTextMatcher protectedTextMatch = StringTable.STR_U0000FORGE2.getProtectedTextMatch();
      if (clientIntentionPacket.MC_METHODhE().contains(protectedTextMatch)) {
        String text2 = clientIntentionPacket.MC_METHODhE().replace(protectedTextMatch, "");
        if (this.memberAccessorBase == null) {
          FieldMappingResolver fieldMappingResolver =
              super.moduleManager.doomsDay.bootstrapContext.getFieldMappings_1_8_()
                  .mappedField43
                  .fieldMappingResolver;
          this.memberAccessorBase =
              Reflector.getJvmMemberAccessor(
                  Reflector.createMemberDescriptorPa(
                      MC_CLASSzB.class,
                      new ProtectedString(fieldMappingResolver.string),
                      new ProtectedString(fieldMappingResolver.string2)));
        }

        String hostName = clientIntentionPacket.MC_METHODhE();
        if (this.memberAccessorBase != null) {
          this.memberAccessorBase.writeObject(clientIntentionPacket, text2);
        }

        ClientLog.setProtectedCharSeque(
            new ProtectedStringBuilder(hostName)
                .appendProtectedCharSeque(StringTable.STR_SYMBOL_3C6F)
                .appendString(clientIntentionPacket.MC_METHODhE()));
      }
    }

    return serverboundCustomPayloadPacket;
  }
}
