package com.doomsdayclient.mc.item;

import com.doomsdayclient.gui.component.picker.ItemEntryResolver;
import com.doomsdayclient.gui.component.picker.ItemPickerComponent;
import com.doomsdayclient.gui.component.picker.ItemPickerComponent1_13_1;
import com.doomsdayclient.json.JsonArray;
import com.doomsdayclient.json.JsonObject;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;
import java.util.HashMap;
import net.minecraft.obf.MC_CLASS0A;
import net.minecraft.obf.MC_CLASSTB;
import net.minecraft.obf.MC_CLASSUB;
import net.minecraft.obf.MC_CLASSmA;

public class ItemStackMatcher1_13_2 extends ItemSelectionGroup {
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
      MC_CLASS0A item;
      if ((item =
              (MC_CLASS0A) MC_CLASSTB.MC_FIELDvJ.MC_METHOD7B(new MC_CLASSUB(text2.readString())))
          == null) {
        return null;
      } else {
        MC_CLASSmA itemStack = new MC_CLASSmA(item);
        ItemEntry1_13 abstractItemEntry;
        (abstractItemEntry = new ItemEntry1_13(text, intValue, itemStack)).enabled =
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
        ItemEntry1_13 abstractItemEntry;
        if ((abstractItemEntry = (ItemEntry1_13) this.getAbstractItemEntry(jsonObject)) != null) {
          abstractItemEntry.enabled = jsonObject.matchesProtectedString(StringTable.STR_SELECTED2);
          this.fastArrayList2.matchesObject(abstractItemEntry);
          if (abstractItemEntry.enabled) {
            this.hashMap.put(abstractItemEntry.mcmA.MC_METHODXB(), abstractItemEntry);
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
      ItemEntry1_13 itemEntry1_13 = (ItemEntry1_13) this.fastArrayList2.getObject(index);
      this.setAbstractItemEntry(itemEntry1_13);
      super.jsonArray.matchesObject(itemEntry1_13.getJsonObject());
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
  public void applyItemPickerComponen(ItemPickerComponent itemPickerComponent1_13_1) {
    FastArrayList fastArrayList3 =
        ((ItemPickerComponent1_13_1) itemPickerComponent1_13_1).getFastArrayList();

    for (int index = 0; index < fastArrayList3.getIndex(); index++) {
      ((ItemEntryAdapter1_13) fastArrayList3.getObject(index)).setEnabled(false);
    }

    int count = 0;

    for (int index2 = this.fastArrayList2.getIndex(); count < index2; count++) {
      ItemEntry1_13 itemEntry1_13;
      if ((itemEntry1_13 = (ItemEntry1_13) this.fastArrayList2.getObject(count)).enabled) {
        for (int index3 = 0; index3 < fastArrayList3.getIndex(); index3++) {
          ItemEntryAdapter1_13 itemEntryAdapter1_13 =
              (ItemEntryAdapter1_13) fastArrayList3.getObject(index3);
          if (itemEntry1_13.matchesItemEntryAdapter1_(itemEntryAdapter1_13)) {
            itemEntryAdapter1_13.setEnabled(true);
          }
        }
      }
    }
  }

  @Override
  public AbstractItemEntry getAbstractItemEntry(ItemEntryResolver itemEntryAdapter1_13) {
    ItemEntryAdapter1_13 itemEntryAdapter1_132 = (ItemEntryAdapter1_13) itemEntryAdapter1_13;

    for (int index = 0; index < this.fastArrayList2.getIndex(); index++) {
      if (((ItemEntry1_13) this.fastArrayList2.getObject(index))
          .matchesItemEntryAdapter1_(itemEntryAdapter1_132)) {
        return (AbstractItemEntry) this.fastArrayList2.getObject(index);
      }
    }

    ItemEntry1_13 abstractItemEntry = this.getItemEntry1_13(itemEntryAdapter1_132.getMc_A());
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
    return (AbstractItemEntry) this.hashMap.get(((MC_CLASSmA) itemStack).MC_METHODXB());
  }

  public ItemEntry1_13 getItemEntry1_13(MC_CLASSmA itemStack) {
    String path = MC_CLASSTB.MC_FIELDvJ.MC_METHOD9B(itemStack.MC_METHODXB()).MC_METHOD0B();
    String namespace = MC_CLASSTB.MC_FIELDvJ.MC_METHOD9B(itemStack.MC_METHODXB()).MC_METHODXE();
    if (!StringTable.STR_MINECRAFT3.checkString(namespace)) {
      path = namespace + ':' + path;
    }

    return new ItemEntry1_13(new ProtectedString(path), 0, itemStack);
  }

  @Override
  public AbstractItemEntry findAbstractItemEntry(ItemEntryResolver itemEntryAdapter1_13) {
    ItemEntryAdapter1_13 itemEntryAdapter1_132 = (ItemEntryAdapter1_13) itemEntryAdapter1_13;

    for (int index = 0; index < this.fastArrayList2.getIndex(); index++) {
      if (((ItemEntry1_13) this.fastArrayList2.getObject(index))
          .matchesItemEntryAdapter1_(itemEntryAdapter1_132)) {
        return (AbstractItemEntry) this.fastArrayList2.getObject(index);
      }
    }

    return null;
  }

  @Override
  public void setItemEntryResolver(ItemEntryResolver itemEntryResolver) {
    if (itemEntryResolver.isEnabled()) {
      ItemEntry1_13 abstractItemEntry;
      (abstractItemEntry = (ItemEntry1_13) this.getAbstractItemEntry(itemEntryResolver)).enabled =
          true;
      this.hashMap.put(abstractItemEntry.mcmA.MC_METHODXB(), abstractItemEntry);
    } else {
      ItemEntry1_13 abstractItemEntry2;
      if ((abstractItemEntry2 = (ItemEntry1_13) this.findAbstractItemEntry(itemEntryResolver))
          != null) {
        abstractItemEntry2.enabled = false;
      }

      this.hashMap.remove(((MC_CLASSmA) itemEntryResolver.getMc_A()).MC_METHODXB());
    }

    this.execute();
  }
}
