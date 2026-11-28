package com.doomsdayclient.mc.item;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.gui.component.picker.ItemEntryResolver;
import com.doomsdayclient.gui.component.picker.ItemPickerComponent;
import com.doomsdayclient.gui.component.picker.PickerIconDrawer;
import com.doomsdayclient.json.JsonArray;
import com.doomsdayclient.json.JsonObject;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;

public abstract class ItemSelectionGroup implements ItemMatchDescriptor {
  public FastArrayList fastArrayList = new FastArrayList(2);
  public PickerIconDrawer pickerIconDrawer;
  public JsonArray jsonArray;

  public static ItemSelectionGroup getItemSelectionGroup(ModuleManager moduleManager) {
    ItemSelectionGroup itemSelectionGroup = null;

    try {
      MinecraftVersion minecraftVersion;
      if ((minecraftVersion = moduleManager.doomsDay.clientState.minecraftVersion)
          .matchesMinecraftVersion(MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        itemSelectionGroup = (ItemSelectionGroup) Reflector.getObject(ItemStackMatcher1_8.class);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13)) {
        itemSelectionGroup = (ItemSelectionGroup) Reflector.getObject(ItemStackMatcher1_13.class);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13_1, MinecraftVersion.V1_13_2)) {
        itemSelectionGroup = (ItemSelectionGroup) Reflector.getObject(ItemStackMatcher1_13_2.class);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        itemSelectionGroup = (ItemSelectionGroup) Reflector.getObject(ItemStackMatcher1_14.class);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        itemSelectionGroup = (ItemSelectionGroup) Reflector.getObject(ItemStackMatcher1_17.class);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(ItemSelectionGroup.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return itemSelectionGroup;
  }

  public static ItemSelectionFilter getItemSelectionFilte(ModuleManager moduleManager) {
    ItemSelectionFilter itemSelectionFilte = null;

    try {
      MinecraftVersion minecraftVersion;
      if ((minecraftVersion = moduleManager.doomsDay.clientState.minecraftVersion)
          .matchesMinecraftVersion(MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        itemSelectionFilte = (ItemSelectionFilter) Reflector.getObject(ItemSelection1_8.class);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13)) {
        itemSelectionFilte = (ItemSelectionFilter) Reflector.getObject(ItemSelection1_13.class);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13_1, MinecraftVersion.V1_13_2)) {
        itemSelectionFilte = (ItemSelectionFilter) Reflector.getObject(ItemSelection1_13_2.class);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        itemSelectionFilte = (ItemSelectionFilter) Reflector.getObject(ItemSelection1_14.class);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        itemSelectionFilte = (ItemSelectionFilter) Reflector.getObject(ItemSelection1_17.class);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(ItemSelectionGroup.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return itemSelectionFilte;
  }

  public static boolean matchesObject(Object value, Object value2) {
    return (value == value2 || value != null && value.equals(value2));
  }

  public void tick() {
    try {
      for (int index = 0; index < this.jsonArray.getIndex(); index++) {
        if (this.jsonArray.getObject(index) instanceof JsonObject) {
          JsonObject jsonObject;
          Object value =
              (jsonObject = (JsonObject) this.jsonArray.getObject(index))
                  .getObject(StringTable.STR_KEY);
          Object value2 = jsonObject.getObject(StringTable.STR_META);

          for (int index2 = this.jsonArray.getIndex() - 1; index2 >= index + 1; index2 += -1) {
            JsonObject jsonObject2;
            Object value3 =
                (jsonObject2 = (JsonObject) this.jsonArray.getObject(index2))
                    .getObject(StringTable.STR_KEY);
            Object value4 = jsonObject2.getObject(StringTable.STR_META);
            if (matchesObject(value, value3) && matchesObject(value2, value4)) {
              this.jsonArray.findObject(index2);
            }
          }
        }
      }
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }

  public void onUpdate() {
    for (int index = this.jsonArray.getIndex() - 1; index >= 0; index += -1) {
      if (this.jsonArray.getObject(index) instanceof JsonObject) {
        JsonObject jsonObject = (JsonObject) this.jsonArray.getObject(index);
        AbstractItemEntry abstractItemEntry;
        if ((abstractItemEntry = this.getAbstractItemEntry(jsonObject)) != null
            && abstractItemEntry.readJsonObject() == null) {
          this.jsonArray.findObject(index);
        }
      }
    }
  }

  public void setAbstractItemEntry(AbstractItemEntry abstractItemEntry) {
    for (int index = this.jsonArray.getIndex() - 1; index >= 0; index += -1) {
      JsonObject jsonObject;
      ProtectedString text;
      if (this.jsonArray.getObject(index) instanceof JsonObject
          && (text =
                  (jsonObject = (JsonObject) this.jsonArray.getObject(index))
                      .getProtectedString(StringTable.STR_KEY))
              != null) {
        int intValue = jsonObject.getInt(StringTable.STR_META);
        if (abstractItemEntry.protectedString.matchesProtectedCharSeque(text)
            && intValue == abstractItemEntry.index) {
          this.jsonArray.findObject(index);
          return;
        }
      }
    }
  }

  public abstract AbstractItemEntry getAbstractItemEntry(JsonObject jsonObject);

  @Override
  public void setPickerIconDrawer(PickerIconDrawer pickerIconDrawer2) {
    this.pickerIconDrawer = pickerIconDrawer2;
  }

  @Override
  public abstract void setItemPickerComponen(ItemPickerComponent itemPickerComponen);

  public abstract boolean matchesItemPickerComponen(ItemPickerComponent itemPickerComponent);

  public abstract void applyItemPickerComponen(ItemPickerComponent itemPickerComponent);

  public abstract AbstractItemEntry getAbstractItemEntry(ItemEntryResolver itemEntryResolver);

  @Override
  public abstract void setJsonArray(JsonArray jsonArray2);

  @Override
  public abstract void update();

  public abstract AbstractItemEntry findAbstractItemEntry(ItemEntryResolver itemEntryResolver);

  @Override
  public abstract JsonArray getJsonArray();

  public abstract void setItemEntryResolver(ItemEntryResolver itemEntryResolver);

  public abstract AbstractItemEntry getAbstractItemEntry(Object value);

  @Override
  public final void execute() {
    for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
      this.applyItemPickerComponen((ItemPickerComponent) this.fastArrayList.getObject(index));
    }
  }

  public int getInt() {
    return 0;
  }

  public AbstractItemEntry getAbstractItemEntry(int intValue) {
    return null;
  }
}
