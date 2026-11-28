package com.doomsdayclient.mc.item;

import com.doomsdayclient.MinecraftVersionEntryHandler1_17;
import com.doomsdayclient.gui.component.picker.ItemEntryResolver;
import com.doomsdayclient.gui.component.picker.ItemPickerComponent;
import com.doomsdayclient.gui.component.picker.ItemPickerComponent1_17;
import com.doomsdayclient.json.JsonArray;
import com.doomsdayclient.json.JsonObject;
import com.doomsdayclient.mc.world.WorldChunkBlockAccess;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;
import java.util.HashMap;
import net.minecraft.obf.MC_CLASS6C;
import net.minecraft.obf.MC_CLASS_A;

public class ItemStackMatcher1_17 extends ItemSelectionGroup {
  public FastArrayList fastArrayList2 = new FastArrayList();
  public HashMap hashMap = new HashMap();

  @Override
  public void update() {
    super.jsonArray = null;
    this.fastArrayList2.update();
    this.hashMap.clear();
  }

  @Override
  public AbstractItemEntry getAbstractItemEntry(JsonObject jsonObject) {
    ProtectedString text;
    ProtectedString text2;
    if ((text2 = text = jsonObject.getProtectedString(StringTable.STR_KEY)) == null) {
      return null;
    } else {
      int intValue = jsonObject.getInt(StringTable.STR_META);
      MC_CLASS6C item;
      if ((item =
              (MC_CLASS6C)
                  WorldChunkBlockAccess.getObject4(
                      WorldChunkBlockAccess.findObject(text2.readString())))
          == null) {
        return null;
      } else {
        ItemEntry1_17 abstractItemEntry;
        (abstractItemEntry = new ItemEntry1_17(text, intValue, item)).enabled =
            jsonObject.matchesProtectedString(StringTable.STR_SELECTED2);
        return abstractItemEntry;
      }
    }
  }

  @Override
  public void setJsonArray(JsonArray jsonArray2) {
    super.jsonArray = jsonArray2;
    this.fastArrayList2.update();
    this.hashMap.clear();

    for (int index = 0; index < jsonArray2.getIndex(); index++) {
      if (jsonArray2.getObject(index) instanceof JsonObject) {
        JsonObject jsonObject = (JsonObject) jsonArray2.getObject(index);
        ItemEntry1_17 abstractItemEntry;
        if ((abstractItemEntry = (ItemEntry1_17) this.getAbstractItemEntry(jsonObject)) != null) {
          abstractItemEntry.enabled = jsonObject.matchesProtectedString(StringTable.STR_SELECTED2);
          this.fastArrayList2.matchesObject(abstractItemEntry);
          if (abstractItemEntry.enabled) {
            this.hashMap.put(abstractItemEntry.mc6C, abstractItemEntry);
          }
        }
      }
    }
  }

  @Override
  public JsonArray getJsonArray() {
    if (super.jsonArray == null) {
      super.jsonArray = new JsonArray();
    }

    for (int index = 0; index < this.fastArrayList2.getIndex(); index++) {
      ItemEntry1_17 itemEntry1_17 = (ItemEntry1_17) this.fastArrayList2.getObject(index);
      this.setAbstractItemEntry(itemEntry1_17);
      super.jsonArray.matchesObject(itemEntry1_17.getJsonObject());
    }

    this.tick();
    this.onUpdate();
    return super.jsonArray;
  }

  @Override
  public void setItemPickerComponen(ItemPickerComponent itemPickerComponen) {
    super.fastArrayList.matchesObject(itemPickerComponen);
    if (super.pickerIconDrawer != null) {
      itemPickerComponen.setPickerIconDrawer(super.pickerIconDrawer);
    }
  }

  @Override
  public boolean matchesItemPickerComponen(ItemPickerComponent itemPickerComponent) {
    if (itemPickerComponent.getPickerIconDrawer() == super.pickerIconDrawer) {
      itemPickerComponent.setPickerIconDrawer(null);
    }

    return super.fastArrayList.containsObject(itemPickerComponent);
  }

  @Override
  public void applyItemPickerComponen(ItemPickerComponent itemPickerComponent1_17) {
    FastArrayList fastArrayList3 =
        ((ItemPickerComponent1_17) itemPickerComponent1_17).getFastArrayList();

    for (int index = 0; index < fastArrayList3.getIndex(); index++) {
      ((MinecraftVersionEntryHandler1_17) fastArrayList3.getObject(index)).setEnabled(false);
    }

    int count = 0;

    for (int index2 = this.fastArrayList2.getIndex(); count < index2; count++) {
      ItemEntry1_17 itemEntry1_17;
      if ((itemEntry1_17 = (ItemEntry1_17) this.fastArrayList2.getObject(count)).enabled) {
        for (int index3 = 0; index3 < fastArrayList3.getIndex(); index3++) {
          MinecraftVersionEntryHandler1_17 minecraftVersionEntryHandler1_17 =
              (MinecraftVersionEntryHandler1_17) fastArrayList3.getObject(index3);
          if (itemEntry1_17.matchesMinecraftVersionEn(minecraftVersionEntryHandler1_17)) {
            minecraftVersionEntryHandler1_17.setEnabled(true);
          }
        }
      }
    }
  }

  @Override
  public AbstractItemEntry getAbstractItemEntry(
      ItemEntryResolver minecraftVersionEntryHandler1_17) {
    MinecraftVersionEntryHandler1_17 minecraftVersionEntryHandler1_172 =
        (MinecraftVersionEntryHandler1_17) minecraftVersionEntryHandler1_17;

    for (int index = 0; index < this.fastArrayList2.getIndex(); index++) {
      if (((ItemEntry1_17) this.fastArrayList2.getObject(index))
          .matchesMinecraftVersionEn(minecraftVersionEntryHandler1_172)) {
        return (AbstractItemEntry) this.fastArrayList2.getObject(index);
      }
    }

    ItemEntry1_17 abstractItemEntry =
        this.getItemEntry1_17(minecraftVersionEntryHandler1_172.getMc_A());
    this.fastArrayList2.matchesObject(abstractItemEntry);
    return abstractItemEntry;
  }

  @Override
  public int getInt() {
    return this.fastArrayList2.getIndex();
  }

  @Override
  public AbstractItemEntry getAbstractItemEntry(int intValue) {
    return (AbstractItemEntry) this.fastArrayList2.getObject(intValue);
  }

  public ItemEntry1_17 getItemEntry1_17(MC_CLASS_A itemStack) {
    String text = WorldChunkBlockAccess.getString3(itemStack.MC_METHODlB());
    String text2 = WorldChunkBlockAccess.getString4(itemStack.MC_METHODlB());
    if (!StringTable.STR_MINECRAFT3.checkString(text2)) {
      text = text2 + ':' + text;
    }

    return new ItemEntry1_17(new ProtectedString(text), 0, itemStack.MC_METHODlB());
  }

  @Override
  public void setItemEntryResolver(ItemEntryResolver itemEntryResolver) {
    if (itemEntryResolver.isEnabled()) {
      ItemEntry1_17 abstractItemEntry;
      (abstractItemEntry = (ItemEntry1_17) this.getAbstractItemEntry(itemEntryResolver)).enabled =
          true;
      this.hashMap.put(abstractItemEntry.mc6C, abstractItemEntry);
    } else {
      ItemEntry1_17 abstractItemEntry2;
      if ((abstractItemEntry2 = (ItemEntry1_17) this.findAbstractItemEntry(itemEntryResolver))
          != null) {
        abstractItemEntry2.enabled = false;
      }

      this.hashMap.remove(((MC_CLASS_A) itemEntryResolver.getMc_A()).MC_METHODlB());
    }

    this.execute();
  }

  @Override
  public AbstractItemEntry findAbstractItemEntry(
      ItemEntryResolver minecraftVersionEntryHandler1_17) {
    MinecraftVersionEntryHandler1_17 minecraftVersionEntryHandler1_172 =
        (MinecraftVersionEntryHandler1_17) minecraftVersionEntryHandler1_17;

    for (int index = 0; index < this.fastArrayList2.getIndex(); index++) {
      if (((ItemEntry1_17) this.fastArrayList2.getObject(index))
          .matchesMinecraftVersionEn(minecraftVersionEntryHandler1_172)) {
        return (AbstractItemEntry) this.fastArrayList2.getObject(index);
      }
    }

    return null;
  }

  @Override
  public AbstractItemEntry getAbstractItemEntry(Object itemStack) {
    return (AbstractItemEntry) this.hashMap.get(((MC_CLASS_A) itemStack).MC_METHODlB());
  }
}
