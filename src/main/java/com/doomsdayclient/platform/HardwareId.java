package com.doomsdayclient.platform;

import com.doomsdayclient.bridge.NativeBridge;
import com.doomsdayclient.jvm.ClientDiagnosticsRunner;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.text.BufferedTextReader;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.io.InputStream;

public final class HardwareId {
  private static int index = 1;
  private static int count = 2;
  private static int size = 3;
  private static int length = 4;
  private static volatile ProtectedString protectedString;
  private static volatile ProtectedString protectedString2;
  public static int capacity;
  private static ProtectedString protectedString3;
  private static ProtectedString protectedString4;

  public static synchronized ProtectedString getProtectedString(NativeBridge nativeBridge) {
    if (protectedString2 != null) {
      if (ClientDiagnosticsRunner.clientDiagnosticsRunner != null) {
        ClientDiagnosticsRunner.clientDiagnosticsRunner.reset2();
      }

      return protectedString2;
    } else {
      ProtectedStringBuilder builder;
      (builder = new ProtectedStringBuilder())
          .appendProtectedCharSeque(WindowsEnvironmentKeys.getProtectedString8());
      if (WindowsEnvironmentKeys.isSupported()) {
        builder.appendProtectedCharSeque(WindowsEnvironmentKeys.getProtectedString9());
      } else {
        builder.appendProtectedCharSeque(nativeBridge.getProtectedString());
      }

      if (WindowsEnvironmentKeys.isActive3()) {
        builder.appendProtectedCharSeque(WindowsEnvironmentKeys.getProtectedString());
        builder.appendProtectedCharSeque(WindowsEnvironmentKeys.getProtectedString2());
      }

      builder.appendProtectedCharSeque(WindowsEnvironmentKeys.getProtectedString12());
      builder.appendProtectedCharSeque(WindowsEnvironmentKeys.getProtectedString13());
      builder.appendProtectedCharSeque(WindowsEnvironmentKeys.getProtectedString14());
      builder.appendProtectedCharSeque(WindowsEnvironmentKeys.getProtectedString15());
      builder.appendProtectedCharSeque(WindowsEnvironmentKeys.getProtectedString16());
      if (WindowsEnvironmentKeys.getProtectedString17() != null) {
        builder.appendProtectedCharSeque(WindowsEnvironmentKeys.getProtectedString17());
      } else {
        builder.appendInt(nativeBridge.createInt());
      }

      builder.appendProtectedCharSeque(findProtectedString(nativeBridge));
      ClientDiagnosticsRunner.index = (protectedString2 = builder.getProtectedString()).readInt();
      if (ClientDiagnosticsRunner.clientDiagnosticsRunner != null) {
        ClientDiagnosticsRunner.clientDiagnosticsRunner.reset2();
      }

      return protectedString2;
    }
  }

  public static ProtectedString findProtectedString(NativeBridge nativeBridge) {
    if (protectedString3 != null) {
      return protectedString3;
    } else {
      try {
        if (WindowsEnvironmentKeys.isSupported()) {
          protectedString3 = parseProtectedString(nativeBridge);
        } else if (WindowsEnvironmentKeys.canRun()) {
          ProtectedString text = createProtectedString(nativeBridge, StringTable.protectedString60);
          ProtectedString protectedString32 = null;
          if (text != null) {
            try {
              ProtectedString serialNumber = StringTable.STR_SERIAL_NUMBER;
              int intValue;
              if ((intValue = text.getInt(serialNumber)) > 0) {
                int intValue2;
                if ((intValue2 = text.createInt(34, intValue + serialNumber.getInt())) < 0) {
                  intValue2 = text.getInt();
                }

                protectedString32 = text.append(intValue + serialNumber.getInt(), intValue2);
              }
            } catch (Exception exception) {
              ClientLog.applyThrowable(exception);
            }
          }

          if (protectedString32 == null
              && (text =
                      createProtectedString(
                          nativeBridge, StringTable.STR_IOREG_D2_C_IOPLATFORMEXPERTDEVICE))
                  != null) {
            try {
              ProtectedString ioplatformuuid = StringTable.STR_IOPLATFORMUUID;
              int intValue3;
              if ((intValue3 = text.getInt(ioplatformuuid)) > 0) {
                int intValue4;
                if ((intValue4 = text.createInt(34, intValue3 + ioplatformuuid.getInt())) < 0) {
                  intValue4 = text.getInt();
                }

                protectedString32 = text.append(intValue3 + ioplatformuuid.getInt(), intValue4);
              }
            } catch (Exception exception2) {
              ClientLog.applyThrowable(exception2);
            }
          }

          protectedString3 = protectedString32;
        } else if (WindowsEnvironmentKeys.isActive2()) {
          ProtectedString text2;
          boolean validProtectedString =
              (text2 =
                      createProtectedString(
                          nativeBridge, StringTable.STR_UDEVADM_INFO_QUERY_ALL_NAME_DEV_SD))
                  .isValidProtectedString(StringTable.STR_VBOX_HARD);
          boolean validProtectedString2 = text2.isValidProtectedString(StringTable.STR_VMWARE);
          boolean validProtectedString3 = text2.isValidProtectedString(StringTable.STR_QEMU);
          if (validProtectedString) {
            capacity = index;
          } else if (validProtectedString2) {
            capacity = count;
          } else if (validProtectedString3) {
            capacity = length;
          }

          if (validProtectedString || validProtectedString2 || validProtectedString3) {
            ClientDiagnosticsRunner.active = true;
            ClientDiagnosticsRunner.clientDiagnosticsRunner.reset3();
          }

          int intValue5;
          if (text2 != null && (intValue5 = text2.getInt(StringTable.STR_ID_SERIAL)) > 0) {
            int intValue6;
            if ((intValue6 = text2.createInt(10, intValue5)) < 0) {
              intValue6 = text2.createInt(StringTable.STR_E2, intValue5);
            }

            if (intValue6 < 0) {
              intValue6 = text2.createInt(StringTable.STR_COLON, intValue5);
            }

            if (intValue6 < 0) {
              intValue6 = text2.createInt(StringTable.STR_SPACE, intValue5);
            }

            if (intValue6 < 0) {
              intValue6 = text2.getInt();
            }

            protectedString3 = text2.append(intValue5 + 10, intValue6);
          }

          if (protectedString3 == null) {
            protectedString3 = StringTable.STR_EMPTY4;
          }
        }
      } catch (Throwable exception3) {
        ClientLog.setProtectedCharSeque(StringTable.STR_PLATFORM_ERROR);
        ClientLog.applyThrowable(exception3);
      }

      return protectedString3;
    }
  }

  public static synchronized ProtectedString fromNativeBridge(NativeBridge nativeBridge) {
    if (protectedString != null) {
      return protectedString;
    } else {
      ProtectedStringBuilder builder;
      (builder = new ProtectedStringBuilder())
          .appendProtectedCharSeque(WindowsEnvironmentKeys.getProtectedString8());
      builder.appendProtectedCharSeque(WindowsEnvironmentKeys.getProtectedString9());
      builder.appendProtectedCharSeque(WindowsEnvironmentKeys.getProtectedString10());
      builder.appendProtectedCharSeque(WindowsEnvironmentKeys.getProtectedString5());
      if (!WindowsEnvironmentKeys.isSupported()) {
        builder.appendProtectedCharSeque(WindowsEnvironmentKeys.getProtectedString11());
      }

      builder.appendProtectedCharSeque(WindowsEnvironmentKeys.getProtectedString12());
      builder.appendProtectedCharSeque(WindowsEnvironmentKeys.getProtectedString13());
      builder.appendProtectedCharSeque(WindowsEnvironmentKeys.getProtectedString14());
      builder.appendProtectedCharSeque(WindowsEnvironmentKeys.getProtectedString15());
      builder.appendProtectedCharSeque(WindowsEnvironmentKeys.getProtectedString16());
      if (WindowsEnvironmentKeys.getProtectedString17() != null) {
        builder.appendProtectedCharSeque(WindowsEnvironmentKeys.getProtectedString17());
      } else {
        builder.appendInt(Runtime.getRuntime().availableProcessors());
      }

      builder.appendProtectedCharSeque(findProtectedString(nativeBridge));
      return protectedString = builder.getProtectedString();
    }
  }

  private static ProtectedString parseProtectedString(NativeBridge nativeBridge) {
    if (protectedString4 == null) {
      try {
        byte[] bytes;
        if ((bytes = nativeBridge.getByteArray()) == null) {
          return null;
        }

        try {
          ProtectedString text;
          boolean validProtectedString =
              (text = new ProtectedString(bytes, UnsafeMemory.charset))
                  .isValidProtectedString(StringTable.STR_VMWARE_INC);
          boolean validProtectedString2 = text.isValidProtectedString(StringTable.STR_VIRTUALBOX);
          boolean validProtectedString3 =
              text.isValidProtectedString(StringTable.STR_VIRTUAL_MACHINE);
          if (validProtectedString) {
            capacity = count;
          } else if (validProtectedString2) {
            capacity = index;
          } else if (validProtectedString3) {
            capacity = size;
          }

          ClientDiagnosticsRunner.active =
              (!(!validProtectedString && !validProtectedString2 && !validProtectedString3));
          if (ClientDiagnosticsRunner.clientDiagnosticsRunner != null) {
            ClientDiagnosticsRunner.clientDiagnosticsRunner.reset3();
          }
        } catch (Throwable exception) {
          ClientLog.applyThrowable(exception);
        }

        ProtectedString protectedString42 = HardwareIdMarker.getProtectedString(bytes);
        long handle = 1L;

        for (int index2 = 0; index2 < protectedString42.getInt(); index2++) {
          char serialCharacter = protectedString42.getChar(index2);
          int intValue = serialCharacter ^ serialCharacter >>> ' ';
          handle = 31L * handle + intValue;
        }

        ClientDiagnosticsRunner.handle = handle;
        if (ClientDiagnosticsRunner.clientDiagnosticsRunner != null) {
          ClientDiagnosticsRunner.clientDiagnosticsRunner.clearState();
        }

        UnsafeMemory.setByteArray(bytes);
        protectedString4 = protectedString42;
      } catch (Throwable exception2) {
        ClientLog.applyThrowable(exception2);
      }
    }

    return protectedString4;
  }

  private static ProtectedString createProtectedString(
      NativeBridge nativeBridge, ProtectedString text) {
    try {
      ProtectedStringBuilder builder = new ProtectedStringBuilder();
      Object[] arguments;
      if ((arguments = (Object[]) nativeBridge.getObject(text.readString())) == null) {
        return null;
      } else {
        BufferedTextReader bufferedTextReader = new BufferedTextReader((InputStream) arguments[1]);

        while ((text = bufferedTextReader.readProtectedString()) != null) {
          builder.appendProtectedCharSeque(text);
        }

        bufferedTextReader.close();
        return !builder.readString().equalsIgnoreCase(" ") && !builder.readString().isEmpty()
            ? builder.getProtectedString()
            : null;
      }
    } catch (Exception exception) {
      return null;
    }
  }
}
