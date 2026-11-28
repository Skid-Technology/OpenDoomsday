package com.doomsdayclient.module.misc.clientspoofer;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mapping.FieldMappingResolver;
import com.doomsdayclient.mapping.versions.FieldMappings_1_13_2;
import com.doomsdayclient.module.misc.ClientSpoofer;
import com.doomsdayclient.reflect.MemberAccessorBase;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import io.netty.buffer.Unpooled;
import net.minecraft.obf.MC_CLASS7A;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSUB;
import net.minecraft.obf.MC_CLASSqE;

public class ClientSpoofer1_13 extends ClientSpoofer {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public MC_CLASS7A mc7A;
  public MemberAccessorBase memberAccessorBase;
  public MemberAccessorBase memberAccessorBase2;

  public ClientSpoofer1_13(ClientSpoofer clientSpoofer2) {
    super(clientSpoofer2);
  }

  @Override
  public Object createObject(Object value, Object cPacketCustomPayload) {
    try {
      if (cPacketCustomPayload instanceof MC_CLASSqE) {
        value = (MC_CLASSqE) cPacketCustomPayload;
        if (this.memberAccessorBase == null) {
          FieldMappings_1_13_2 fieldMappings_1_13;
          FieldMappingResolver fieldMappingResolver =
              (fieldMappings_1_13 =
                      super.moduleManager.doomsDay.bootstrapContext.getFieldMappings_1_13())
                  .mappedField38
                  .fieldMappingResolver;
          FieldMappingResolver fieldMappingResolver2 =
              fieldMappings_1_13.mappedField39.fieldMappingResolver;
          this.memberAccessorBase =
              Reflector.getJvmMemberAccessor(
                  Reflector.createMemberDescriptorPa(
                      MC_CLASSqE.class,
                      new ProtectedString(fieldMappingResolver.string),
                      new ProtectedString(fieldMappingResolver.string2)));
          this.memberAccessorBase2 =
              Reflector.getJvmMemberAccessor(
                  Reflector.createMemberDescriptorPa(
                      MC_CLASSqE.class,
                      new ProtectedString(fieldMappingResolver2.string),
                      new ProtectedString(fieldMappingResolver2.string2)));
        }

        MC_CLASSUB resourceLocation = (MC_CLASSUB) this.memberAccessorBase.readObject(value);
        MC_CLASS7A packetBuffer;
        if ((packetBuffer = (MC_CLASS7A) this.memberAccessorBase2.readObject(value)) != this.mc7A) {
          String text = null;
          ClientLog.onObject(resourceLocation);
          if (packetBuffer != null) {
            try {
              int intValue = packetBuffer.MC_METHODDL();
              byte[] byteValues = new byte[packetBuffer.MC_METHODEL()];
              packetBuffer.MC_METHODFL(byteValues);
              packetBuffer.MC_METHODGL(intValue);
              text = new String(byteValues);
              ClientLog.onObject(byteValues.length);
              ClientLog.setCharSequence(text);
            } catch (Throwable exception) {
              ClientLog.applyThrowable(exception);
            }
          } else {
            ClientLog.setProtectedCharSeque(ProtectedString.PROTECTED_STRING);
          }

          if (StringTable.STR_BRAND2.checkString(resourceLocation.MC_METHOD0B())
              && StringTable.STR_MINECRAFT3.checkString(resourceLocation.MC_METHODXE())) {
            if (super.clientSpoofer.getInt() == 1) {
              this.mc7A =
                  new MC_CLASS7A(Unpooled.buffer())
                      .MC_METHODHL(StringTable.STR_FORGE3.readString());
            } else if (super.clientSpoofer.getInt() == 2) {
              this.mc7A =
                  new MC_CLASS7A(Unpooled.buffer())
                      .MC_METHODHL(StringTable.STR_FABRIC2.readString());
            } else if (super.clientSpoofer.getInt() == 3) {
              this.mc7A =
                  new MC_CLASS7A(Unpooled.buffer())
                      .MC_METHODHL(StringTable.STR_FEATHER_FORGE.readString());
            } else if (super.clientSpoofer.getInt() == 4) {
              this.mc7A =
                  new MC_CLASS7A(Unpooled.buffer())
                      .MC_METHODHL(StringTable.STR_LUNARCLIENT_V2_14_0_2408.readString());
            } else if (super.clientSpoofer.getInt() == 5) {
              this.mc7A =
                  new MC_CLASS7A(Unpooled.buffer())
                      .MC_METHODHL(super.customBrand.getProtectedString().readString());
            } else {
              this.mc7A =
                  new MC_CLASS7A(Unpooled.buffer())
                      .MC_METHODHL(StringTable.STR_VANILLA2.readString());
            }

            this.memberAccessorBase2.writeObject(value, this.mc7A);
            ClientLog.setProtectedCharSeque(StringTable.STR_NCS_REPLACED);
          } else if (super.antiForge.isActive()) {
            if (StringTable.STR_FORGE3.containsString(resourceLocation.MC_METHODXE())) {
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

    return cPacketCustomPayload;
  }
}
