package com.doomsdayclient.mc.item;

import com.doomsdayclient.gui.component.picker.ItemEntryResolver;
import com.doomsdayclient.gui.component.picker.ItemPickerComponent;
import com.doomsdayclient.gui.component.picker.ItemPickerComponent1_13_1;
import com.doomsdayclient.json.JsonArray;
import com.doomsdayclient.json.JsonObject;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.FastArrayList;
import java.util.HashMap;
import net.minecraft.obf.MC_CLASSmA;

public class ItemStackMatcher1_13 extends ItemSelectionGroup {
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
    return null;
  }

  @Override
  public void setJsonArray(JsonArray jsonArray2) {
    super.jsonArray = jsonArray2;
    this.fastArrayList2.update();
    this.hashMap.clear();
  }

  @Override
  public JsonArray getJsonArray() {
    if (super.jsonArray == null) {
      super.jsonArray = new JsonArray();
    }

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
    return new ItemEntry1_13(new ProtectedString(itemStack.MC_METHOD4N()), 0, itemStack);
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
