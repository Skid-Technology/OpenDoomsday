package com.doomsdayclient.module.misc.clientspoofer;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mapping.FieldMappingResolver;
import com.doomsdayclient.mapping.versions.FieldMappings_1_16_5;
import com.doomsdayclient.module.misc.ClientSpoofer;
import com.doomsdayclient.reflect.MemberAccessorBase;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import io.netty.buffer.Unpooled;
import net.minecraft.obf.MC_CLASS8A;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSXB;
import net.minecraft.obf.MC_CLASSsF;

public class ClientSpoofer1_14 extends ClientSpoofer {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public MC_CLASS8A mc8A;
  public MemberAccessorBase memberAccessorBase;
  public MemberAccessorBase memberAccessorBase2;

  public ClientSpoofer1_14(ClientSpoofer clientSpoofer2) {
    super(clientSpoofer2);
  }

  @Override
  public Object createObject(Object value, Object cCustomPayloadPacket) {
    try {
      if (cCustomPayloadPacket instanceof MC_CLASSsF) {
        value = (MC_CLASSsF) cCustomPayloadPacket;
        if (this.memberAccessorBase == null) {
          FieldMappings_1_16_5 fieldMappings_1_16;
          FieldMappingResolver fieldMappingResolver =
              (fieldMappings_1_16 =
                      super.moduleManager.doomsDay.bootstrapContext.getFieldMappings_1_16())
                  .mappedField84
                  .fieldMappingResolver;
          FieldMappingResolver fieldMappingResolver2 =
              fieldMappings_1_16.mappedField85.fieldMappingResolver;
          this.memberAccessorBase =
              Reflector.getJvmMemberAccessor(
                  Reflector.createMemberDescriptorPa(
                      MC_CLASSsF.class,
                      new ProtectedString(fieldMappingResolver.string),
                      new ProtectedString(fieldMappingResolver.string2)));
          this.memberAccessorBase2 =
              Reflector.getJvmMemberAccessor(
                  Reflector.createMemberDescriptorPa(
                      MC_CLASSsF.class,
                      new ProtectedString(fieldMappingResolver2.string),
                      new ProtectedString(fieldMappingResolver2.string2)));
        }

        MC_CLASSXB resourceLocation = (MC_CLASSXB) this.memberAccessorBase.readObject(value);
        MC_CLASS8A packetBuffer;
        if ((packetBuffer = (MC_CLASS8A) this.memberAccessorBase2.readObject(value)) != this.mc8A) {
          String text = null;
          ClientLog.onObject(resourceLocation);
          if (packetBuffer != null) {
            try {
              int intValue = packetBuffer.MC_METHODmN();
              byte[] byteValues = new byte[packetBuffer.MC_METHODnN()];
              packetBuffer.MC_METHODoN(byteValues);
              packetBuffer.MC_METHODpN(intValue);
              text = new String(byteValues);
              ClientLog.onObject(byteValues.length);
              ClientLog.setCharSequence(text);
            } catch (Throwable exception) {
              ClientLog.applyThrowable(exception);
            }
          } else {
            ClientLog.setProtectedCharSeque(ProtectedString.PROTECTED_STRING);
          }

          if (StringTable.STR_BRAND2.checkString(resourceLocation.MC_METHOD9B())
              && StringTable.STR_MINECRAFT3.checkString(resourceLocation.MC_METHODqN())) {
            if (super.clientSpoofer.getInt() == 1) {
              this.mc8A =
                  new MC_CLASS8A(Unpooled.buffer())
                      .MC_METHODrN(StringTable.STR_FORGE3.readString());
            } else if (super.clientSpoofer.getInt() == 2) {
              this.mc8A =
                  new MC_CLASS8A(Unpooled.buffer())
                      .MC_METHODrN(StringTable.STR_FABRIC2.readString());
            } else if (super.clientSpoofer.getInt() == 3) {
              this.mc8A =
                  new MC_CLASS8A(Unpooled.buffer())
                      .MC_METHODrN(StringTable.STR_FEATHER_FORGE.readString());
            } else if (super.clientSpoofer.getInt() == 4) {
              this.mc8A =
                  new MC_CLASS8A(Unpooled.buffer())
                      .MC_METHODrN(StringTable.STR_LUNARCLIENT_V2_14_0_2408.readString());
            } else if (super.clientSpoofer.getInt() == 5) {
              this.mc8A =
                  new MC_CLASS8A(Unpooled.buffer())
                      .MC_METHODrN(super.customBrand.getProtectedString().readString());
            } else {
              this.mc8A =
                  new MC_CLASS8A(Unpooled.buffer())
                      .MC_METHODrN(StringTable.STR_VANILLA2.readString());
            }

            this.memberAccessorBase2.writeObject(value, this.mc8A);
            ClientLog.setProtectedCharSeque(StringTable.STR_NCS_REPLACED);
          } else if (super.antiForge.isActive()) {
            if (StringTable.STR_FORGE3.containsString(resourceLocation.MC_METHODqN())) {
              ClientLog.setProtectedCharSeque(StringTable.STR_NCS_CANCEL_1);
              return null;
            }

            if (text != null && text.contains(StringTable.STR_FORGE3.getProtectedTextMatch())) {
              ClientLog.setProtectedCharSeque(StringTable.STR_NCS_CANCEL_2);
              return null;
            }
          }
        }
      }
    } catch (Throwable exception2) {
      ClientLog.applyThrowable(exception2);
    }

    return cCustomPayloadPacket;
  }
}
