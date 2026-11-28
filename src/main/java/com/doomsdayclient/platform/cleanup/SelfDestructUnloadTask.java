package com.doomsdayclient.platform.cleanup;

import com.doomsdayclient.ClientConfig;
import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.bridge.NativeBridge;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.memory.UnsafeMemory;
import com.doomsdayclient.util.thread.ClientWorkerThread;

public final class SelfDestructUnloadTask extends ClientWorkerThread {
  private DoomsDay doomsDay;
  private NativeBridge nativeBridge;
  private ProtectedString protectedString;
  private ProtectedString protectedString2;
  private boolean enabled;

  public SelfDestructUnloadTask(DoomsDay doomsDay2, ClientConfig clientConfig, boolean enabled2) {
    this.doomsDay = doomsDay2;
    this.nativeBridge = doomsDay2.nativeBridge;
    this.protectedString = clientConfig.getProtectedString6();
    this.protectedString2 = clientConfig.getProtectedString5();
    this.enabled = enabled2;
  }

  @Override
  public final void execute() {
    try {
      ProtectedString text =
          this.protectedString != null ? this.protectedString : this.protectedString2;
      ClientLog.setProtectedCharSeque(
          new ProtectedStringBuilder(StringTable.STR_TRY_TO_UNLOAD).appendProtectedCharSeque(text));
      if (text != null && !this.enabled) {
        if (!WindowsEnvironmentKeys.isSupported()) {
          byte[] bytes = text.computeByteArray();
          NativeBridge nativeBridge2 = this.nativeBridge;
          Object[] request = new Object[2];
          long[] longValues = new long[] {18L};
          request[0] = longValues;
          request[1] = bytes;
          nativeBridge2.doomsDay.getObject(request);
          long longValue;
          if ((longValue = longValues[0]) != 0L) {
            this.nativeBridge.setLong(longValue);
            this.nativeBridge.setLong(longValue);
          }

          UnsafeMemory.setByteArray(bytes);
        } else {
          char[] characters = new char[text.getInt() + 1];

          for (int characterIndex = 0; characterIndex < text.getInt(); characterIndex++) {
            characters[characterIndex] = text.getChar(characterIndex);
          }

          long longValue2 = this.nativeBridge.getLong(characters);
          NativeBridge nativeBridge3 = this.nativeBridge;
          Object[] request2 = new Object[2];
          long[] longValues2 = new long[] {71L};
          request2[0] = longValues2;
          request2[1] = new long[] {longValue2};
          nativeBridge3.doomsDay.getObject(request2);
          UnsafeMemory.setCharArray(characters);
        }
      }

      if (this.protectedString != null) {
        boolean flag = this.doomsDay.matchesProtectedString(this.protectedString);
        ClientLog.setProtectedCharSeque(
            new ProtectedStringBuilder(StringTable.STR_UNLOADED_AND_DELETED_2).appendBoolean(flag));
      }

      if (this.protectedString2 != null) {
        boolean flag2 = this.doomsDay.matchesProtectedString(this.protectedString2);
        ClientLog.setProtectedCharSeque(
            new ProtectedStringBuilder(StringTable.STR_UNLOADED_AND_DELETED_1)
                .appendBoolean(flag2));
      }

      if (WindowsEnvironmentKeys.isActive4() && !this.enabled) {
        try {
          long[] longs = (long[]) this.nativeBridge.computeObject();
          new ProcMapsShutdownPatcher(longs[10]).execute();
          ClientLog.setProtectedCharSeque(new ProtectedStringBuilder(StringTable.STR_HALT0_SETUP));
          return;
        } catch (Exception exception) {
          ClientLog.applyThrowable(exception);
          return;
        }
      }
    } catch (Exception exception2) {
      exception2.printStackTrace();
    }
  }
}
