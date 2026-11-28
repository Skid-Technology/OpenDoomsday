package com.doomsdayclient.hook.processor;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mapping.MappedClass;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.thread.BridgeWorkerTask;

public final class MinecraftPollTask extends BridgeWorkerTask {
  private DoomsDay doomsDay;

  public MinecraftPollTask(DoomsDay doomsDay2) {
    super(524288);
    this.doomsDay = doomsDay2;
  }

  @Override
  public final void execute() {
    this.doomsDay.nativeBridge.sleep(16000L);
    MappedClass mappedClass = null;
    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
      mappedClass = this.doomsDay.bootstrapContext.getClassMappings_1_12().mappedClass;
    } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
      mappedClass = this.doomsDay.bootstrapContext.getClassMappings_1_13().mappedClass;
    } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
      mappedClass = this.doomsDay.bootstrapContext.getClassMappings_1_16().mappedClass;
    } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
      mappedClass = this.doomsDay.bootstrapContext.getClassMappings_1_8_().mappedClass;
    }

    for (int index = 0; index < 30; index++) {
      if (this.doomsDay.transformerRegistry == null) {
        this.doomsDay.nativeBridge.sleep(1000L);
      }
    }

    if (this.doomsDay.transformerRegistry != null
        && !this.doomsDay.transformerRegistry.vulkanModSwapChainTransfor.enabled) {
      if (this.doomsDay.bootstrapContext.hashMap2.size() < 16
          && !this.doomsDay.transformerRegistry.vulkanModSwapChainTransfor.enabled) {
        ClientLog.setProtectedCharSeque(StringTable.STR_TRY_PROCESS_MINECRAFT_WAIT_8000);
        this.doomsDay.nativeBridge.sleep(8000L);
      }

      if (this.doomsDay.bootstrapContext.hashMap2.size() < 16
          && !this.doomsDay.transformerRegistry.vulkanModSwapChainTransfor.enabled) {
        ClientLog.setProtectedCharSeque(StringTable.STR_TRY_PROCESS_MINECRAFT_WAIT_30000);
        this.doomsDay.nativeBridge.sleep(30000L);
      }

      if (!this.doomsDay.transformerRegistry.vulkanModSwapChainTransfor.enabled) {
        ClientLog.setProtectedCharSeque(StringTable.STR_TRY_PROCESS_MINECRAFT_AFTER_TIME);
        ((AllLoadedClassesProcessor) this.doomsDay.classProcessor).applyMappedClass(mappedClass);
      }
    }
  }
}
