package com.doomsdayclient.mc.item;

import com.doomsdayclient.gui.component.picker.ItemEntryResolver;
import com.doomsdayclient.gui.component.picker.ItemPickerComponent;
import com.doomsdayclient.gui.component.picker.ItemPickerComponent1_8;
import com.doomsdayclient.json.JsonArray;
import com.doomsdayclient.json.JsonObject;
import com.doomsdayclient.mc.block.BlockPresetEntry;
import com.doomsdayclient.mc.block.BlockPresetRegistry;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;
import java.util.HashMap;
import net.minecraft.obf.MC_CLASSQB;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSbA;

public class ItemStackMatcher1_8 extends ItemSelectionGroup {
  private FastArrayList fastArrayList2 = new FastArrayList();
  private HashMap hashMap = new HashMap();
  private final ItemEntryKey1_8 itemEntryKey1_8 = new ItemEntryKey1_8();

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
      ProtectedString text3 = null;
      int intValue;
      if ((intValue = text2.fromInt(58)) >= 0) {
        text3 = text2.append(0, intValue);
        text2 = text2.withInt(intValue + 1);
      }

      int index = intValue = jsonObject.getInt(StringTable.STR_META);
      BlockPresetEntry blockPresetEntry;
      MC_CLASSbA byNameOrId;
      if ((blockPresetEntry = BlockPresetRegistry.computeBlockPresetEntry(text2, index)) != null) {
        if (text3 != null) {
          byNameOrId =
              MC_CLASSbA.MC_METHODyM(
                  text3.readString() + ':' + blockPresetEntry.protectedString.readString());
        } else {
          byNameOrId = MC_CLASSbA.MC_METHODyM(blockPresetEntry.protectedString.readString());
        }

        index = blockPresetEntry.index;
      } else if (text3 != null) {
        byNameOrId = MC_CLASSbA.MC_METHODyM(text3.readString() + ':' + text2.readString());
      } else {
        byNameOrId = MC_CLASSbA.MC_METHODyM(text2.readString());
      }

      if (byNameOrId == null) {
        return null;
      } else {
        MC_CLASSaA itemStack = new MC_CLASSaA(byNameOrId, 1, index);
        ItemEntry1_8 abstractItemEntry;
        (abstractItemEntry = new ItemEntry1_8(text, intValue, itemStack)).enabled =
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
        ItemEntry1_8 abstractItemEntry;
        if ((abstractItemEntry = (ItemEntry1_8) this.getAbstractItemEntry(jsonObject)) != null) {
          abstractItemEntry.enabled = jsonObject.matchesProtectedString(StringTable.STR_SELECTED2);
          this.fastArrayList2.matchesObject(abstractItemEntry);
          if (abstractItemEntry.enabled) {
            this.hashMap.put(new ItemEntryKey1_8(abstractItemEntry.mcaA), abstractItemEntry);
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
      ItemEntry1_8 itemEntry1_8 = (ItemEntry1_8) this.fastArrayList2.getObject(index);
      this.setAbstractItemEntry(itemEntry1_8);
      super.jsonArray.matchesObject(itemEntry1_8.getJsonObject());
    }

    this.tick();
    this.onUpdate();
    return super.jsonArray;
  }

  @Override
  public boolean matchesItemPickerComponen(ItemPickerComponent itemPickerComponent) {
    if (itemPickerComponent.getPickerIconDrawer() == super.pickerIconDrawer) {
      itemPickerComponent.setPickerIconDrawer(null);
    }

    return super.fastArrayList.containsObject(itemPickerComponent);
  }

  @Override
  public void setItemPickerComponen(ItemPickerComponent itemPickerComponen) {
    super.fastArrayList.matchesObject(itemPickerComponen);
    if (super.pickerIconDrawer != null) {
      itemPickerComponen.setPickerIconDrawer(super.pickerIconDrawer);
    }
  }

  @Override
  public void applyItemPickerComponen(ItemPickerComponent itemPickerComponent1_8) {
    FastArrayList fastArrayList3 =
        ((ItemPickerComponent1_8) itemPickerComponent1_8).getFastArrayList();

    for (int index = 0; index < fastArrayList3.getIndex(); index++) {
      ((ItemEntryAdapter1_8) fastArrayList3.getObject(index)).setEnabled(false);
    }

    int count = 0;

    for (int index2 = this.fastArrayList2.getIndex(); count < index2; count++) {
      ItemEntry1_8 itemEntry1_8;
      if ((itemEntry1_8 = (ItemEntry1_8) this.fastArrayList2.getObject(count)).enabled) {
        for (int index3 = 0; index3 < fastArrayList3.getIndex(); index3++) {
          ItemEntryAdapter1_8 itemEntryAdapter1_8 =
              (ItemEntryAdapter1_8) fastArrayList3.getObject(index3);
          if (itemEntry1_8.matchesItemEntryAdapter1_(itemEntryAdapter1_8)) {
            itemEntryAdapter1_8.setEnabled(true);
          }
        }
      }
    }
  }

  public static String getString(MC_CLASSbA item) {
    return ((MC_CLASSQB) MC_CLASSbA.MC_FIELDZJ.MC_METHODCD(item)).MC_METHOD1B();
  }

  public static String findString(MC_CLASSbA item) {
    return ((MC_CLASSQB) MC_CLASSbA.MC_FIELDZJ.MC_METHODCD(item)).MC_METHODsL();
  }

  @Override
  public AbstractItemEntry findAbstractItemEntry(ItemEntryResolver itemEntryAdapter1_8) {
    ItemEntryAdapter1_8 itemEntryAdapter1_82 = (ItemEntryAdapter1_8) itemEntryAdapter1_8;

    for (int index = 0; index < this.fastArrayList2.getIndex(); index++) {
      if (((ItemEntry1_8) this.fastArrayList2.getObject(index))
          .matchesItemEntryAdapter1_(itemEntryAdapter1_82)) {
        return (AbstractItemEntry) this.fastArrayList2.getObject(index);
      }
    }

    return null;
  }

  @Override
  public AbstractItemEntry getAbstractItemEntry(ItemEntryResolver itemEntryAdapter1_8) {
    ItemEntryAdapter1_8 itemEntryAdapter1_82 = (ItemEntryAdapter1_8) itemEntryAdapter1_8;

    for (int index = 0; index < this.fastArrayList2.getIndex(); index++) {
      if (((ItemEntry1_8) this.fastArrayList2.getObject(index))
          .matchesItemEntryAdapter1_(itemEntryAdapter1_82)) {
        return (AbstractItemEntry) this.fastArrayList2.getObject(index);
      }
    }

    ItemEntry1_8 abstractItemEntry = this.getItemEntry1_8(itemEntryAdapter1_82.getMc_A());
    this.fastArrayList2.matchesObject(abstractItemEntry);
    return abstractItemEntry;
  }

  public ItemEntry1_8 getItemEntry1_8(MC_CLASSaA itemStack) {
    String text = findString(itemStack.MC_METHODvA());
    BlockPresetEntry blockPresetEntry;
    String text2 =
        (blockPresetEntry =
                BlockPresetRegistry.createBlockPresetEntry(
                    new ProtectedString(getString(itemStack.MC_METHODvA())),
                    itemStack.MC_METHODXD()))
            .protectedString.readString();
    int index = blockPresetEntry.index;
    if (!StringTable.STR_MINECRAFT3.checkString(text)) {
      text2 = text + ':' + text2;
    }

    return new ItemEntry1_8(new ProtectedString(text2), index, itemStack);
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
    return (AbstractItemEntry)
        this.hashMap.get(this.itemEntryKey1_8.appendMcaA((MC_CLASSaA) itemStack));
  }

  @Override
  public void setItemEntryResolver(ItemEntryResolver itemEntryResolver) {
    if (itemEntryResolver.isEnabled()) {
      ItemEntry1_8 abstractItemEntry;
      (abstractItemEntry = (ItemEntry1_8) this.getAbstractItemEntry(itemEntryResolver)).enabled =
          true;
      this.hashMap.put(new ItemEntryKey1_8(abstractItemEntry.mcaA), abstractItemEntry);
    } else {
      ItemEntry1_8 abstractItemEntry2;
      if ((abstractItemEntry2 = (ItemEntry1_8) this.findAbstractItemEntry(itemEntryResolver))
          != null) {
        abstractItemEntry2.enabled = false;
      }

      this.hashMap.remove(
          this.itemEntryKey1_8.appendMcaA((MC_CLASSaA) itemEntryResolver.getMc_A()));
    }

    this.execute();
  }
}
