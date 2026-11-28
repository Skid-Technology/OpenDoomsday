package com.doomsdayclient.mc.block;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.gui.component.picker.BlockPickerComponent;
import com.doomsdayclient.gui.component.picker.BlockPickerComponentAdapter1_8;
import com.doomsdayclient.json.JsonArray;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.MinecraftBridge;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.setting.visitor.ColorPickerSettingVisitor;
import com.doomsdayclient.util.collections.FastArrayList;

public class BlockSelectionGroup {
  public FastArrayList fastArrayList = new FastArrayList(2);
  public BlockPickerComponentAdapter1_8 blockPickerComponentAdapte;
  public ColorPickerSettingVisitor colorPickerSettingVisitor;
  public MinecraftBridge minecraftBridge;

  public static BlockSelectionGroup getBlockSelectionGrou(ModuleManager moduleManager) {
    BlockSelectionGroup blockSelectionGrou = null;

    try {
      MinecraftVersion minecraftVersion = moduleManager.doomsDay.clientState.minecraftVersion;
      if (moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        blockSelectionGrou = (BlockSelectionGroup) Reflector.getObject(BlockSelectionLegacy.class);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13)) {
        blockSelectionGrou = (BlockSelectionGroup) Reflector.getObject(BlockSelection1_13.class);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13_1, MinecraftVersion.V1_13_2)) {
        blockSelectionGrou = (BlockSelectionGroup) Reflector.getObject(BlockSelection1_13_2.class);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        blockSelectionGrou = (BlockSelectionGroup) Reflector.getObject(BlockSelection1_14.class);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        blockSelectionGrou = (BlockSelectionGroup) Reflector.getObject(BlockSelection1_17.class);
      }

      blockSelectionGrou.minecraftBridge = moduleManager.minecraftBridge;
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(BlockSelectionGroup.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return blockSelectionGrou;
  }

  public int getInt() {
    return 0;
  }

  public BlockSelectionEntry getBlockSelectionEntr(int intValue) {
    return null;
  }

  public void setBlockPickerComponentAdapte(
      BlockPickerComponentAdapter1_8 blockPickerComponentAdapte2) {
    this.blockPickerComponentAdapte = blockPickerComponentAdapte2;
  }

  public void setColorPickerSettingVisitor(ColorPickerSettingVisitor colorPickerSettingVisitor2) {
    this.colorPickerSettingVisitor = colorPickerSettingVisitor2;
  }

  public void setBlockPickerCompone(BlockPickerComponent blockPickerCompone) {}

  public void applyBlockPickerCompone(BlockPickerComponent blockPickerComponent) {}

  public void onBlockPickerCompone(BlockPickerComponent blockPickerComponent) {}

  public final void tick() {
    for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
      this.onBlockPickerCompone((BlockPickerComponent) this.fastArrayList.getObject(index));
    }
  }

  public BlockSelectionEntry getBlockSelectionEntr(Object value) {
    return null;
  }

  public void setJsonArray(JsonArray jsonArray) {}

  public void execute() {}

  public JsonArray getJsonArray() {
    return null;
  }

  public void setObject(Object object) {}

  public boolean matchesObject(Object value) {
    return false;
  }

  public boolean matchesObject(Object value, int intValue) {
    return this.matchesObject(value);
  }

  public BlockSelectionEntry findBlockSelectionEntr(Object value) {
    return null;
  }

  public BlockSelectionEntry createBlockSelectionEntr(Object value, int intValue) {
    return this.findBlockSelectionEntr(value);
  }
}
