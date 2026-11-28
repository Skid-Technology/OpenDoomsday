package com.doomsdayclient.cloud;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.platform.HardwareId;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.CollectionPredicate;
import com.doomsdayclient.util.collections.FastHashMap;
import com.doomsdayclient.util.io.ByteBufferWriter;
import java.util.Iterator;

public final class HardwareEnvironmentCollector extends CloudPacketEncoder {
  private DoomsDay doomsDay;

  public HardwareEnvironmentCollector(CloudClient cloudClient2) {
    super(cloudClient2);
    this.doomsDay = cloudClient2.doomsDay;
  }

  @Override
  public final void setCloudClient(CloudClient cloudClient2) {}

  private void applyByteBufferWriter(ByteBufferWriter byteBufferWriter, ProtectedString text) {
    if (text != null) {
      int intValue = text.getInt();
      byteBufferWriter.setProtectedString(text.append(0, 32 <= intValue ? 32 : intValue));
    } else {
      byteBufferWriter.writeInt(0);
    }
  }

  @Override
  public final void setByteBufferWriter(ByteBufferWriter byteBufferWriter) {
    byteBufferWriter.updateInt(super.index);
    byteBufferWriter.setLong(this.doomsDay.duration);
    this.applyByteBufferWriter(byteBufferWriter, WindowsEnvironmentKeys.getProtectedString());
    this.applyByteBufferWriter(byteBufferWriter, WindowsEnvironmentKeys.getProtectedString2());
    this.applyByteBufferWriter(byteBufferWriter, WindowsEnvironmentKeys.getProtectedString3());
    this.applyByteBufferWriter(byteBufferWriter, WindowsEnvironmentKeys.getProtectedString5());
    this.applyByteBufferWriter(byteBufferWriter, WindowsEnvironmentKeys.getProtectedString4());
    this.applyByteBufferWriter(byteBufferWriter, WindowsEnvironmentKeys.getProtectedString7());
    if (MinecraftVersion.enabled) {
      this.applyByteBufferWriter(byteBufferWriter, StringTable.STR_26_3_SNAPSHOT_1);
    } else {
      this.applyByteBufferWriter(
          byteBufferWriter, this.doomsDay.clientState.minecraftVersion.protectedString3);
    }

    int ticks = this.doomsDay.ticks;
    this.applyByteBufferWriter(
        byteBufferWriter,
        (this.doomsDay.ticks == 0)
            ? StringTable.STR_JAVA_ATTACH
            : switch (ticks) {
              case 1 -> StringTable.STR_JAVA_AGENT;
              case 2 -> StringTable.STR_JVMTI_ATTACH;
              case 3 -> StringTable.STR_JVMTI_AGENT;
              case 4 -> StringTable.STR_TWEAKER;
              case 5 -> StringTable.STR_FORGE_MOD;
              case 6 -> StringTable.STR_FABRIC_MOD;
              case 7 -> StringTable.STR_JAVA_INJECTOR;
              case 8 -> StringTable.STR_DLL_INJECT;
              case 9 -> StringTable.STR_SHELLCODE;
              case 10 -> StringTable.STR_JVM_HIJACK;
              case 11 -> StringTable.STR_KERNEL;
              case 12 -> StringTable.STR_MCMAIN;
              default -> {
                ProtectedStringBuilder builder =
                    new ProtectedStringBuilder(StringTable.STR_UNKNOWN);
                builder.appendChar(' ');
                builder.appendInt(ticks);
                yield builder.getProtectedString();
              }
            });
    this.applyByteBufferWriter(
        byteBufferWriter, HardwareId.findProtectedString(this.doomsDay.nativeBridge));
    this.applyByteBufferWriter(
        byteBufferWriter,
        new ProtectedStringBuilder().appendInt(HardwareId.capacity).getProtectedString());
    this.applyByteBufferWriter(byteBufferWriter, this.doomsDay.nativeBridge.getProtectedString());
    this.applyByteBufferWriter(byteBufferWriter, DoomsDay.getProtectedString());
    this.applyByteBufferWriter(
        byteBufferWriter,
        (ProtectedString)
            WindowsEnvironmentKeys.getFastHashMap2().getObject(StringTable.STR_USER_HOME));
    byteBufferWriter.setLong(this.doomsDay.longs[0]);
    byteBufferWriter.setLong(this.doomsDay.longs[1]);
    byteBufferWriter.setLong(this.doomsDay.getHandle());
    byteBufferWriter.setLong(this.doomsDay.nativeBridge.buildLong());
    byteBufferWriter.updateInt(this.doomsDay.nativeBridge.computeInt());
    byte[] bytes = super.cloudClient.doomsDay.getByteArray();
    byteBufferWriter.writeInt(bytes.length);
    byteBufferWriter.setByteArray(bytes);
    FastHashMap fastHashMap2 = WindowsEnvironmentKeys.getFastHashMap2();
    byteBufferWriter.updateInt(fastHashMap2.getInt());

    for (CollectionPredicate collectionPredicate : fastHashMap2) {
      byteBufferWriter.setLong(((ProtectedString) collectionPredicate.object).getLong());
      byteBufferWriter.setLong(((ProtectedString) collectionPredicate.object2).getLong());
    }

    FastHashMap fastHashMap;
    ticks =
        (fastHashMap = WindowsEnvironmentKeys.getFastHashMap())
                    .getObject(StringTable.STR_VBOX_MSI_INSTALL_PATH)
                != null
            ? 1
            : 0;
    int intValue = 0;
    int intValue2 = 0;
    int intValue3 = 0;
    int intValue4 = 0;
    byte byteValue = 0;
    ProtectedString text;
    if ((text = (ProtectedString) fastHashMap.getObject(StringTable.STR_PATH)) != null) {
      byteBufferWriter.updateInt(fastHashMap.getInt() - 1);
      intValue = text.getInt(StringTable.STR_VMWARE) >= 0 ? 1 : 0;
      intValue2 = text.getInt(StringTable.STR_GIT) >= 0 ? 1 : 0;
      intValue3 = text.getInt(StringTable.STR_PUTTY) >= 0 ? 1 : 0;
      intValue4 = text.getInt(StringTable.STR_PYTHON) >= 0 ? 1 : 0;
    } else {
      byteBufferWriter.updateInt(fastHashMap.getInt());
    }

    Iterator iterator = fastHashMap.iterator();

    while (iterator.hasNext()) {
      CollectionPredicate item;
      if ((item = (CollectionPredicate) iterator.next()).object2 != text) {
        if (((ProtectedString) item.object2)
            .isValidProtectedString(StringTable.STR_VISUAL_STUDIO)) {
          byteValue = 1;
        }

        byteBufferWriter.setLong(((ProtectedString) item.object).getLong());
        byteBufferWriter.setLong(((ProtectedString) item.object2).getLong());
      }
    }

    if (text != null) {
      ProtectedString[] protectedStringArray = text.getProtectedStringArray(';');
      byteBufferWriter.updateInt(protectedStringArray.length);

      for (int protectedStringIndex = 0;
          protectedStringIndex < protectedStringArray.length;
          protectedStringIndex++) {
        byteBufferWriter.setLong(protectedStringArray[protectedStringIndex].getLong());
      }
    } else {
      byteBufferWriter.updateInt(0);
    }

    byteBufferWriter.setBoolean(((ticks != 0)));
    byteBufferWriter.setBoolean(((intValue != 0)));
    byteBufferWriter.setBoolean(((intValue2 != 0)));
    byteBufferWriter.setBoolean(((intValue3 != 0)));
    byteBufferWriter.setBoolean(((intValue4 != 0)));
    byteBufferWriter.setBoolean(((byteValue != 0)));
    if (this.doomsDay.hotSpotVmStructs != null) {
      byteBufferWriter.setLong(this.doomsDay.hotSpotVmStructs.buildLong());
      ProtectedStringBuilder builder2;
      (builder2 = new ProtectedStringBuilder())
          .appendProtectedCharSeque(
              WindowsEnvironmentKeys.getProtectedString(StringTable.STR_JAVA_VERSION));
      builder2.appendProtectedCharSeque(
          WindowsEnvironmentKeys.getProtectedString(StringTable.STR_JAVA_VENDOR));
      builder2.appendProtectedCharSeque(
          WindowsEnvironmentKeys.getProtectedString(StringTable.STR_JAVA_VENDOR_VERSION));
      builder2.appendProtectedCharSeque(
          WindowsEnvironmentKeys.getProtectedString(StringTable.STR_JAVA_VERSION_DATE));
      builder2.appendProtectedCharSeque(
          WindowsEnvironmentKeys.getProtectedString(StringTable.protectedString63));
      builder2.appendProtectedCharSeque(
          WindowsEnvironmentKeys.getProtectedString(StringTable.STR_JAVA_RUNTIME_NAME));
      builder2.appendProtectedCharSeque(
          WindowsEnvironmentKeys.getProtectedString(StringTable.STR_JAVA_VM_VERSION));
      builder2.appendProtectedCharSeque(
          WindowsEnvironmentKeys.getProtectedString(StringTable.STR_JAVA_VM_NAME));
      builder2.appendProtectedCharSeque(
          WindowsEnvironmentKeys.getProtectedString(StringTable.STR_JAVA_CLASS_VERSION));
      byteBufferWriter.setLong(builder2.getProtectedString().getLong());
    } else {
      byteBufferWriter.setLong(0L);
      byteBufferWriter.setLong(0L);
    }
  }

  @Override
  public final void applyByteBufferWriter(ByteBufferWriter byteBufferWriter) {}

  @Override
  public final int getInt() {
    return 12;
  }
}
