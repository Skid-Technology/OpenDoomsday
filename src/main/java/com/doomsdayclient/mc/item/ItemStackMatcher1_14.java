package com.doomsdayclient.mc.item;

import com.doomsdayclient.gui.component.picker.ItemEntryResolver;
import com.doomsdayclient.gui.component.picker.ItemPickerComponent;
import com.doomsdayclient.gui.component.picker.ItemPickerComponent1_14;
import com.doomsdayclient.json.JsonArray;
import com.doomsdayclient.json.JsonObject;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;
import java.util.HashMap;
import net.minecraft.obf.MC_CLASSVB;
import net.minecraft.obf.MC_CLASSXB;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASSpA;

public class ItemStackMatcher1_14 extends ItemSelectionGroup {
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
      MC_CLASS_A orDefault;
      if ((orDefault =
              (MC_CLASS_A) MC_CLASSVB.MC_FIELDrI.MC_METHOD6B(new MC_CLASSXB(text2.readString())))
          == null) {
        return null;
      } else {
        MC_CLASSpA itemStack = new MC_CLASSpA(orDefault);
        ItemEntry1_14 abstractItemEntry;
        (abstractItemEntry = new ItemEntry1_14(text, intValue, itemStack)).enabled =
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
        ItemEntry1_14 abstractItemEntry;
        if ((abstractItemEntry = (ItemEntry1_14) this.getAbstractItemEntry(jsonObject)) != null) {
          abstractItemEntry.enabled = jsonObject.matchesProtectedString(StringTable.STR_SELECTED2);
          this.fastArrayList2.matchesObject(abstractItemEntry);
          if (abstractItemEntry.enabled) {
            this.hashMap.put(abstractItemEntry.mcpA.MC_METHODVB(), abstractItemEntry);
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
      ItemEntry1_14 itemEntry1_14 = (ItemEntry1_14) this.fastArrayList2.getObject(index);
      this.setAbstractItemEntry(itemEntry1_14);
      super.jsonArray.matchesObject(itemEntry1_14.getJsonObject());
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
  public void applyItemPickerComponen(ItemPickerComponent itemPickerComponent1_14) {
    FastArrayList fastArrayList3 =
        ((ItemPickerComponent1_14) itemPickerComponent1_14).getFastArrayList();

    for (int index = 0; index < fastArrayList3.getIndex(); index++) {
      ((ItemEntryAdapter1_14) fastArrayList3.getObject(index)).setEnabled(false);
    }

    int count = 0;

    for (int index2 = this.fastArrayList2.getIndex(); count < index2; count++) {
      ItemEntry1_14 itemEntry1_14;
      if ((itemEntry1_14 = (ItemEntry1_14) this.fastArrayList2.getObject(count)).enabled) {
        for (int index3 = 0; index3 < fastArrayList3.getIndex(); index3++) {
          ItemEntryAdapter1_14 itemEntryAdapter1_14 =
              (ItemEntryAdapter1_14) fastArrayList3.getObject(index3);
          if (itemEntry1_14.matchesItemEntryAdapter1_(itemEntryAdapter1_14)) {
            itemEntryAdapter1_14.setEnabled(true);
          }
        }
      }
    }
  }

  @Override
  public AbstractItemEntry getAbstractItemEntry(ItemEntryResolver itemEntryAdapter1_14) {
    ItemEntryAdapter1_14 itemEntryAdapter1_142 = (ItemEntryAdapter1_14) itemEntryAdapter1_14;

    for (int index = 0; index < this.fastArrayList2.getIndex(); index++) {
      if (((ItemEntry1_14) this.fastArrayList2.getObject(index))
          .matchesItemEntryAdapter1_(itemEntryAdapter1_142)) {
        return (AbstractItemEntry) this.fastArrayList2.getObject(index);
      }
    }

    ItemEntry1_14 abstractItemEntry = this.getItemEntry1_14(itemEntryAdapter1_142.getMc_A());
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

  @Override
  public AbstractItemEntry getAbstractItemEntry(Object itemStack) {
    return (AbstractItemEntry) this.hashMap.get(((MC_CLASSpA) itemStack).MC_METHODVB());
  }

  public ItemEntry1_14 getItemEntry1_14(MC_CLASSpA itemStack) {
    String path = MC_CLASSVB.MC_FIELDrI.MC_METHOD8B(itemStack.MC_METHODVB()).MC_METHOD9B();
    String namespace = MC_CLASSVB.MC_FIELDrI.MC_METHOD8B(itemStack.MC_METHODVB()).MC_METHODqN();
    if (!StringTable.STR_MINECRAFT3.checkString(namespace)) {
      path = namespace + ':' + path;
    }

    return new ItemEntry1_14(new ProtectedString(path), 0, itemStack);
  }

  @Override
  public AbstractItemEntry findAbstractItemEntry(ItemEntryResolver itemEntryAdapter1_14) {
    ItemEntryAdapter1_14 itemEntryAdapter1_142 = (ItemEntryAdapter1_14) itemEntryAdapter1_14;

    for (int index = 0; index < this.fastArrayList2.getIndex(); index++) {
      if (((ItemEntry1_14) this.fastArrayList2.getObject(index))
          .matchesItemEntryAdapter1_(itemEntryAdapter1_142)) {
        return (AbstractItemEntry) this.fastArrayList2.getObject(index);
      }
    }

    return null;
  }

  @Override
  public void setItemEntryResolver(ItemEntryResolver itemEntryResolver) {
    if (itemEntryResolver.isEnabled()) {
      ItemEntry1_14 abstractItemEntry;
      (abstractItemEntry = (ItemEntry1_14) this.getAbstractItemEntry(itemEntryResolver)).enabled =
          true;
      this.hashMap.put(abstractItemEntry.mcpA.MC_METHODVB(), abstractItemEntry);
    } else {
      ItemEntry1_14 abstractItemEntry2;
      if ((abstractItemEntry2 = (ItemEntry1_14) this.findAbstractItemEntry(itemEntryResolver))
          != null) {
        abstractItemEntry2.enabled = false;
      }

      this.hashMap.remove(((MC_CLASSpA) itemEntryResolver.getMc_A()).MC_METHODVB());
    }

    this.execute();
  }
}
