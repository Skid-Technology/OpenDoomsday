package com.doomsdayclient.bridge;

import com.doomsdayclient.ClientConfig;
import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.cloud.CloudClient;
import com.doomsdayclient.cloud.packet.MemorySyncDataPacket;
import com.doomsdayclient.cloud.packet.MemorySyncEndPacket;
import com.doomsdayclient.cloud.packet.MemorySyncStartPacket;
import com.doomsdayclient.jvm.ClientDiagnosticsRunner;
import com.doomsdayclient.jvm.HotSpotVmStructs;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.text.HexCodec;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.memory.UnsafeMemory;
import com.doomsdayclient.util.thread.BridgeWorkerTask;

public final class BridgeMemorySyncTask extends BridgeWorkerTask {
  private DoomsDay doomsDay;

  public BridgeMemorySyncTask(DoomsDay doomsDay2) {
    this.doomsDay = doomsDay2;
    this.execute2();
  }

  @Override
  public final void execute() {
    ClientDiagnosticsRunner.clientDiagnosticsRunner.reset4();
    NativeBridge nativeBridge = this.doomsDay.nativeBridge;
    this.doomsDay.nativeBridge.sleep(100L);
    if (this.doomsDay.isValid()) {
      ClientDiagnosticsRunner.clientDiagnosticsRunner.applyInt(
          this.doomsDay.color, this.doomsDay.width);
      CloudClient cloudClient = this.doomsDay.cloudClient;
      ClientConfig clientConfig = this.doomsDay.clientConfig;
      long address = this.doomsDay.address;
      FastArrayList fastArrayList = new FastArrayList();
      if (WindowsEnvironmentKeys.isSupported()) {
        cloudClient.applyCloudPacketEncoder(
            new MemorySyncStartPacket(cloudClient),
            new RenderFlagSpec(this, clientConfig, address, nativeBridge));
        nativeBridge.sleep(2000L);
        cloudClient.applyCloudPacketEncoder(
            new MemorySyncDataPacket(cloudClient), new KeyboardFlagSpec(this));
      }

      cloudClient.updateCloudPacketEncoder(
          new MemorySyncEndPacket(cloudClient), new AsyncFlagSpec(this));
      nativeBridge.sleep(1000L);
      int intValue = 0;

      try {
        if (WindowsEnvironmentKeys.isSupported() && this.doomsDay.protectedStrings != null) {
          for (int protectedStringIndex = 0;
              protectedStringIndex < this.doomsDay.protectedStrings.length;
              protectedStringIndex++) {
            ProtectedString text;
            if ((text = this.doomsDay.protectedStrings[protectedStringIndex])
                .supportsProtectedString(StringTable.STR_SYMBOL_468)) {
              intValue = HexCodec.getInt(text.withInt(2));
            }

            if (text.getInt() <= 0 || text.getChar(0) != '#' && text.getChar(0) != '/') {
              try {
                int count = 0;
                byte[] byteValues = new byte[text.getInt() / 2];

                for (int index = 0; index < text.getInt(); index += 2) {
                  byteValues[count++] = HexCodec.createByte(text, index, index + 2);
                }

                fastArrayList.matchesObject(byteValues);
              } catch (Throwable exception) {
                ClientLog.applyThrowable(exception);
              }
            }
          }
        }
      } catch (Throwable exception2) {
        ClientLog.applyThrowable(exception2);
      }

      nativeBridge.sleep(13000L);
      int[] ints2 = this.doomsDay.ints2;
      if (this.doomsDay.ints2 != null) {
        ClientLog.setProtectedCharSeque(
            new ProtectedStringBuilder(StringTable.STR_CCC).appendInt(ints2.length));
        ClientDiagnosticsRunner.clientDiagnosticsRunner.setIntArray(ints2);
        ClientLog.setProtectedCharSeque(StringTable.STR_CCC_DONE);
        UnsafeMemory.setIntArray(ints2);
      }

      if (WindowsEnvironmentKeys.isSupported()) {
        nativeBridge.sleep(5000L);
        if (fastArrayList.getIndex() > 0 && this.doomsDay.getHotSpotVmStructs() != null) {
          ClientLog.setProtectedCharSeque(
              new ProtectedStringBuilder(StringTable.STR_JJJ).appendInt(fastArrayList.getIndex()));
          HotSpotVmStructs hotSpotVmStructs;
          HotSpotVmStructs hotSpotVmStructs3 =
              hotSpotVmStructs = this.doomsDay.getHotSpotVmStructs();
          FastArrayList fastArrayList2 = fastArrayList;

          byte[] bytes = hotSpotVmStructs3.readByteArray();
          long id = hotSpotVmStructs3.getId();
          int count2 = 0;

          for (int index2 = 0; index2 < fastArrayList2.getIndex(); index2++) {
            byte[] target = (byte[]) fastArrayList2.getObject(index2);
            int intValue2;
            if ((intValue2 = UnsafeMemory.createInt(bytes, target)) >= 0) {
              for (int targetIndex = 0; targetIndex < target.length; targetIndex++) {
                bytes[intValue2 + targetIndex] = 0;
                hotSpotVmStructs3.writeLong(id + intValue2 + targetIndex, (byte) 0);
              }

              count2++;
            }
          }

          if (intValue != 0
              && WindowsEnvironmentKeys.isSupported()
              && WindowsEnvironmentKeys.isReady()) {
            if ((count2 = hotSpotVmStructs.findInt(this.doomsDay.nativeBridge.readLong())) == 0) {
              nativeBridge.sleep(3000L);
              count2 = hotSpotVmStructs.findInt(this.doomsDay.nativeBridge.readLong());
            }

            if (count2 > 0) {
              long id2 = hotSpotVmStructs.getId();
              ClientLog.setProtectedCharSeque(
                  new ProtectedStringBuilder(StringTable.STR_IG)
                      .withLong(id2)
                      .appendProtectedCharSeque(StringTable.STR_SYMBOL_7F46)
                      .appendInt(count2));
              if (id2 != 0L) {
                long sum = id2 + count2 + intValue;
                byte byteValue = HotSpotVmStructs.UNSAFE.getByte(sum);
                hotSpotVmStructs.writeLong(id2 + count2 + intValue, (byte) 0);
                ClientLog.setProtectedCharSeque(
                    new ProtectedStringBuilder(StringTable.STR_GI)
                        .appendInt(byteValue)
                        .appendProtectedCharSeque(StringTable.STR_0));
              }
            }
          }

          ClientLog.setProtectedCharSeque(
              new ProtectedStringBuilder(StringTable.STR_JJJ_DONE).appendInt(count2));
        }
      }
    }
  }

  public static DoomsDay getDoomsDay(BridgeMemorySyncTask bridgeMemorySyncTask) {
    return bridgeMemorySyncTask.doomsDay;
  }
}
