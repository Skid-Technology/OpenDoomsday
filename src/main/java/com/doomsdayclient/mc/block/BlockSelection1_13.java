package com.doomsdayclient.mc.block;

import com.doomsdayclient.gui.component.picker.BlockPickerComponent;
import com.doomsdayclient.gui.component.picker.BlockPickerComponent1_13_1;
import com.doomsdayclient.json.JsonArray;
import com.doomsdayclient.util.collections.FastArrayList;
import java.util.HashMap;
import net.minecraft.obf.MC_CLASSFB;
import net.minecraft.obf.MC_CLASSWA;

public class BlockSelection1_13 extends BlockSelectionGroup {
  public FastArrayList fastArrayList2 = new FastArrayList();
  public HashMap hashMap = new HashMap();
  public JsonArray jsonArray;

  @Override
  public void execute() {
    this.jsonArray = null;
    this.fastArrayList2.update();
    this.hashMap.clear();
  }

  @Override
  public void setJsonArray(JsonArray jsonArray2) {
    this.jsonArray = jsonArray2;
    this.fastArrayList2.update();
    this.hashMap.clear();
  }

  @Override
  public JsonArray getJsonArray() {
    if (this.jsonArray == null) {
      this.jsonArray = new JsonArray();

      for (int index = 0; index < this.fastArrayList2.getIndex(); index++) {
        BlockOreEntry1_13 blockOreEntry1_13 =
            (BlockOreEntry1_13) this.fastArrayList2.getObject(index);
        this.jsonArray.matchesObject(blockOreEntry1_13.getJsonObject());
      }
    }

    return this.jsonArray;
  }

  @Override
  public void setBlockPickerCompone(BlockPickerComponent blockPickerCompone) {
    super.fastArrayList.matchesObject(blockPickerCompone);
    if (super.blockPickerComponentAdapte != null) {
      blockPickerCompone.setBlockPickerComponentAdapte(super.blockPickerComponentAdapte);
    }
  }

  @Override
  public void applyBlockPickerCompone(BlockPickerComponent blockPickerComponent) {
    super.fastArrayList.containsObject(blockPickerComponent);
    if (blockPickerComponent.getBlockPickerComponentAdapte() == super.blockPickerComponentAdapte) {
      blockPickerComponent.setBlockPickerComponentAdapte(null);
    }
  }

  @Override
  public void onBlockPickerCompone(BlockPickerComponent blockPickerComponent1_13_1) {
    FastArrayList fastArrayList3 =
        ((BlockPickerComponent1_13_1) blockPickerComponent1_13_1).getFastArrayList();

    for (int index = 0; index < fastArrayList3.getIndex(); index++) {
      ((BlockSelectionAdapter1_13_2) fastArrayList3.getObject(index)).setEnabled(false);
    }

    int count = 0;

    for (int index2 = this.fastArrayList2.getIndex(); count < index2; count++) {
      BlockOreEntry1_13 blockOreEntry1_13;
      if ((blockOreEntry1_13 = (BlockOreEntry1_13) this.fastArrayList2.getObject(count)).enabled) {
        for (int index3 = 0; index3 < fastArrayList3.getIndex(); index3++) {
          BlockSelectionAdapter1_13_2 blockSelectionAdapter1_13_2 =
              (BlockSelectionAdapter1_13_2) fastArrayList3.getObject(index3);
          if (blockOreEntry1_13.mcWA == blockSelectionAdapter1_13_2.getMcWA()) {
            blockSelectionAdapter1_13_2.setEnabled(true);
          }
        }
      }
    }
  }

  @Override
  public BlockSelectionEntry getBlockSelectionEntr(Object blockSelectionAdapter1_13_2) {
    if (this.jsonArray == null) {
      this.jsonArray = new JsonArray();
    }

    BlockSelectionAdapter1_13_2 blockSelectionAdapter1_13_22 =
        (BlockSelectionAdapter1_13_2) blockSelectionAdapter1_13_2;

    for (int index = 0; index < this.fastArrayList2.getIndex(); index++) {
      if (((BlockOreEntry1_13) this.fastArrayList2.getObject(index)).mcWA
          == blockSelectionAdapter1_13_22.getMcWA()) {
        return (BlockSelectionEntry) this.fastArrayList2.getObject(index);
      }
    }

    BlockOreEntry1_13 blockSelectionEntr =
        this.getBlockOreEntry1_13(blockSelectionAdapter1_13_22.getMcWA());
    this.fastArrayList2.matchesObject(blockSelectionEntr);
    this.jsonArray.matchesObject(blockSelectionEntr.getJsonObject());
    return blockSelectionEntr;
  }

  @Override
  public int getInt() {
    return this.fastArrayList2.getIndex();
  }

  @Override
  public BlockSelectionEntry getBlockSelectionEntr(int intValue) {
    return (BlockSelectionEntry) this.fastArrayList2.getObject(intValue);
  }

  public BlockOreEntry1_13 getBlockOreEntry1_13(MC_CLASSWA block) {
    return new BlockOreEntry1_13(block.MC_METHODdG(), block, super.colorPickerSettingVisitor);
  }

  @Override
  public BlockSelectionEntry findBlockSelectionEntr(Object value) {
    return (BlockSelectionEntry) this.hashMap.get(value);
  }

  @Override
  public boolean matchesObject(Object value) {
    if (value == MC_CLASSFB.MC_FIELDUB) {
      return false;
    } else {
      return (this.hashMap.get(value) != null);
    }
  }

  @Override
  public void setObject(Object object) {
    BlockSelectionAdapter1_13_2 blockSelectionAdapter1_13_2 = (BlockSelectionAdapter1_13_2) object;
    BlockOreEntry1_13 blockSelectionEntr;
    (blockSelectionEntr = (BlockOreEntry1_13) this.getBlockSelectionEntr(object)).enabled =
        blockSelectionAdapter1_13_2.isEnabled();
    if (blockSelectionEntr.enabled) {
      this.hashMap.put(blockSelectionEntr.mcWA, blockSelectionEntr);
    } else {
      this.hashMap.remove(blockSelectionEntr.mcWA);
    }

    this.tick();
  }
}
