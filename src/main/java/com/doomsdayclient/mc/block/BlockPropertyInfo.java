package com.doomsdayclient.mc.block;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.gui.component.picker.BlockPickerComponent;
import com.doomsdayclient.gui.component.picker.BlockPickerComponentAdapter1_8;
import com.doomsdayclient.json.JsonArray;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.util.collections.FastArrayList;

public class BlockPropertyInfo {
  public FastArrayList fastArrayList = new FastArrayList(2);
  public BlockPickerComponentAdapter1_8 blockPickerComponentAdapte;

  public static BlockPropertyInfo getBlockPropertyInfo(ModuleManager moduleManager) {
    BlockPropertyInfo blockPropertyInfo = null;

    try {
      MinecraftVersion minecraftVersion;
      if ((minecraftVersion = moduleManager.doomsDay.clientState.minecraftVersion)
          .matchesMinecraftVersion(MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        blockPropertyInfo = (BlockPropertyInfo) Reflector.getObject(BlockPropertyInfoLegacy.class);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13)) {
        blockPropertyInfo = (BlockPropertyInfo) Reflector.getObject(BlockPropertyInfo1_13.class);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13_1, MinecraftVersion.V1_13_2)) {
        blockPropertyInfo = (BlockPropertyInfo) Reflector.getObject(BlockPropertyInfo1_13_2.class);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        blockPropertyInfo = (BlockPropertyInfo) Reflector.getObject(BlockPropertyInfo1_14.class);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        blockPropertyInfo = (BlockPropertyInfo) Reflector.getObject(BlockPropertyInfo1_17.class);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(BlockPropertyInfo.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return blockPropertyInfo;
  }

  public void setBlockPickerComponentAdapte(
      BlockPickerComponentAdapter1_8 blockPickerComponentAdapte2) {
    this.blockPickerComponentAdapte = blockPickerComponentAdapte2;
  }

  public void setBlockPickerCompone(BlockPickerComponent blockPickerCompone) {}

  public boolean matchesBlockPickerCompone(BlockPickerComponent blockPickerComponent) {
    return false;
  }

  public void applyBlockPickerCompone(BlockPickerComponent blockPickerComponent) {}

  public final void tick() {
    for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
      this.applyBlockPickerCompone((BlockPickerComponent) this.fastArrayList.getObject(index));
    }
  }

  public final FastArrayList getFastArrayList() {
    return this.fastArrayList;
  }

  public void setJsonArray(JsonArray jsonArray) {}

  public void execute() {}

  public JsonArray getJsonArray() {
    return null;
  }

  public void setObject(Object object) {}
}
