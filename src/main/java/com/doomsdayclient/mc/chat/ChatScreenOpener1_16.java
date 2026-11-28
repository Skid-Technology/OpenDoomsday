package com.doomsdayclient.mc.chat;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mapping.versions.FieldMappings_1_16_5;
import com.doomsdayclient.reflect.MemberAccessorBase;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import net.minecraft.obf.MC_CLASSAA;

public class ChatScreenOpener1_16 extends ChatScreenOpener {
  public MemberAccessorBase memberAccessorBase;
  public MemberAccessorBase memberAccessorBase2;
  public MemberAccessorBase memberAccessorBase3;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public boolean enabled;

  @Override
  public void update() {
    if (!this.enabled) {
      try {
        if (!this.mcAA.MC_METHODWK() || !this.mcAA.MC_METHODRK()) {
          FieldMappings_1_16_5 fieldMappings_1_16 =
              super.doomsDay.bootstrapContext.getFieldMappings_1_16();
          if (!this.mcAA.MC_METHODWK()) {
            try {
              ClientLog.setProtectedCharSeque(StringTable.STR_TRY_ENABLECHAT);
              if (fieldMappings_1_16 != null
                  && fieldMappings_1_16.mappedField73 != null
                  && fieldMappings_1_16.mappedField73.fieldMappingResolver != null) {
                this.memberAccessorBase =
                    Reflector.getJvmMemberAccessor(
                        Reflector.createMemberDescriptorPa(
                            MC_CLASSAA.class,
                            fieldMappings_1_16.mappedField73.fieldMappingResolver.string));
              }
            } catch (Throwable exception) {
              ClientLog.applyThrowable(exception);
            }

            if (this.memberAccessorBase != null) {
              this.memberAccessorBase.writeObject(this.mcAA, true);
              ClientLog.setProtectedCharSeque(StringTable.STR_SUCCESS_ENABLECHAT);
            }
          }

          if (!this.mcAA.MC_METHODRK()) {
            try {
              ClientLog.setProtectedCharSeque(StringTable.STR_TRY_ENABLEMULTIPLAYER);
              if (fieldMappings_1_16 != null
                  && fieldMappings_1_16.mappedField102 != null
                  && fieldMappings_1_16.mappedField102.fieldMappingResolver != null) {
                this.memberAccessorBase2 =
                    Reflector.getJvmMemberAccessor(
                        Reflector.createMemberDescriptorPa(
                            MC_CLASSAA.class,
                            fieldMappings_1_16.mappedField102.fieldMappingResolver.string));
              }
            } catch (Throwable exception2) {
              ClientLog.applyThrowable(exception2);
            }

            if (this.memberAccessorBase2 != null) {
              this.memberAccessorBase2.writeObject(this.mcAA, true);
              ClientLog.setProtectedCharSeque(StringTable.STR_SUCCESS_ENABLEMULTIPLAYER);
            }
          }

          if (!this.mcAA.MC_METHODWK() || !this.mcAA.MC_METHODRK()) {
            try {
              ClientLog.setProtectedCharSeque(StringTable.STR_TRY_BY_YGG);
              if (fieldMappings_1_16 != null
                  && fieldMappings_1_16.mappedField74 != null
                  && fieldMappings_1_16.mappedField74.fieldMappingResolver != null) {
                this.memberAccessorBase3 =
                    Reflector.getJvmMemberAccessor(
                        Reflector.createMemberDescriptorPa(
                            MC_CLASSAA.class,
                            fieldMappings_1_16.mappedField74.fieldMappingResolver.string));
              }
            } catch (Throwable exception3) {
              ClientLog.applyThrowable(exception3);
            }

            if (this.memberAccessorBase3 != null) {
              Object value;
              if ((value = this.memberAccessorBase3.readObject(this.mcAA)) != null) {
                Class classValue;
                Class type = classValue = value.getClass();
                ProtectedString text;
                if ((text = Reflector.constructorInvoker.findProtectedString(type))
                    .containsProtectedString(StringTable.STR_YGGDRASILSOCIALINTERACTIONSSERVICE)) {
                  try {
                    Reflector.createJvmMemberAccessor(
                            classValue, StringTable.STR_CHATALLOWED.readString())
                        .writeObject(value, true);
                    ClientLog.setProtectedCharSeque(StringTable.STR_YGG_CHATALLOWED);
                  } catch (Throwable exception4) {
                    ClientLog.applyThrowable(exception4);
                  }

                  try {
                    Reflector.createJvmMemberAccessor(
                            classValue, StringTable.STR_SERVERSALLOWED.readString())
                        .writeObject(value, true);
                    ClientLog.setProtectedCharSeque(StringTable.STR_YGG_SERVERSALLOWED);
                  } catch (Throwable exception5) {
                    ClientLog.applyThrowable(exception5);
                  }
                } else {
                  ClientLog.setProtectedCharSeque(
                      new ProtectedStringBuilder(StringTable.STR_NOT_YGG)
                          .appendProtectedCharSeque(text));
                }
              }

              if (!this.mcAA.MC_METHODWK() || !this.mcAA.MC_METHODRK()) {
                try {
                  ClientLog.setProtectedCharSeque(StringTable.STR_TRY_BY_OFFLINE);
                  Object value2 =
                      Reflector.getObject(
                          this.mcAA
                              .getClass()
                              .getClassLoader()
                              .loadClass(
                                  StringTable.STR_COM_MOJANG_AUTHLIB_MINECRAFT_OFFLI.readString()));
                  this.memberAccessorBase3.writeObject(this.mcAA, value2);
                  ClientLog.setProtectedCharSeque(StringTable.STR_SET_BY_OFFLINE);
                } catch (Throwable exception6) {
                  ClientLog.applyThrowable(exception6);
                }
              }
            }
          }

          if (!this.mcAA.MC_METHODWK()) {
            ClientLog.setProtectedCharSeque(StringTable.STR_NOT_SUCCESS_ISCHATENABLED);
          }

          if (!this.mcAA.MC_METHODRK()) {
            ClientLog.setProtectedCharSeque(StringTable.STR_NOT_SUCCESS_ISMULTIPLAYERENABLED);
          }

          this.enabled = true;
          return;
        }
      } catch (Throwable exception7) {
        ClientLog.applyThrowable(exception7);
      }
    }
  }
}
