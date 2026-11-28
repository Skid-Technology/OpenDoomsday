package com.doomsdayclient.mc.block;

import com.doomsdayclient.gui.component.picker.BlockPickerComponent;
import com.doomsdayclient.gui.component.picker.BlockPickerComponent1_8;
import com.doomsdayclient.json.JsonArray;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;
import java.util.Iterator;
import net.minecraft.obf.MC_CLASS8A;
import net.minecraft.obf.MC_CLASSQB;
import net.minecraft.obf.MC_CLASSRB;
import net.minecraft.obf.MC_CLASSTB;

public class BlockPropertyInfoLegacy extends BlockPropertyInfo {
  private FastArrayList fastArrayList2 = new FastArrayList();
  public JsonArray jsonArray;

  @Override
  public void execute() {
    this.jsonArray = null;
    this.fastArrayList2.update();
  }

  @Override
  public void setJsonArray(JsonArray jsonArray2) {
    this.jsonArray = jsonArray2;
    this.fastArrayList2.update();
    for (int entryIndex = 0; entryIndex < jsonArray2.getIndex(); entryIndex++) {
      Object entry = jsonArray2.getObject(entryIndex);
      ProtectedString key = null;
      int metadata = 0;
      if (entry instanceof JsonArray values) {
        if (values.getObject(0) instanceof ProtectedString text) {
          key = text;
        }
        if (values.getObject(1) instanceof Number number) {
          metadata = number.intValue();
        }
      } else if (entry instanceof ProtectedString text) {
        key = text;
      }
      if (key == null) {
        continue;
      }
      ProtectedString namespace = null;
      int separator = key.fromInt(':');
      if (separator >= 0) {
        namespace = key.append(0, separator);
        key = key.withInt(separator + 1);
      }
      BlockPresetEntry preset = BlockPresetRegistry.computeBlockPresetEntry(key, metadata);
      if (preset != null) {
        String blockName = preset.protectedString.readString();
        if (namespace != null) {
          blockName = namespace.readString() + ':' + blockName;
        }
        MC_CLASS8A block = MC_CLASS8A.MC_METHODTB(blockName);
        if (block != null) {
          this.fastArrayList2.matchesObject(
              new BlockStateMatcherLegacy(
                  block, preset.index, blockName, createString(block, preset.index)));
        }
      }
    }
  }

  public static boolean matchesMc8A(MC_CLASS8A block) {
    return (createString(block, 0) != null);
  }

  public static String createString(MC_CLASS8A block, int intValue) {
    if (intValue < 0) {
      return null;
    } else {
      MC_CLASSRB mcRB;
      if ((mcRB = getMcRB(block)) != null) {
        int count = 0;

        for (Object elem : mcRB.MC_METHODxB()) {
          if (intValue == count) {
            if (elem instanceof MC_CLASSTB) {
              return ((MC_CLASSTB) elem).MC_METHODyB();
            }

            return elem.toString();
          }

          count++;
        }
      }

      MC_CLASSRB iProperty;
      if ((iProperty = fromMc8A(block)) != null) {
        int count2 = 0;

        for (Object value : iProperty.MC_METHODxB()) {
          if (intValue == count2) {
            if (value instanceof MC_CLASSTB) {
              return ((MC_CLASSTB) value).MC_METHODyB();
            }

            return value.toString();
          }

          count2++;
        }
      }

      if ((mcRB = findMcRB(block)) != null) {
        int count3 = 0;

        for (Object value2 : mcRB.MC_METHODxB()) {
          if (intValue == count3) {
            if (value2 instanceof MC_CLASSTB) {
              return ((MC_CLASSTB) value2).MC_METHODyB();
            }

            return value2.toString();
          }

          count3++;
        }
      }

      MC_CLASSRB mcRB2;
      if ((mcRB2 = createMcRB(block)) != null) {
        int count4 = 0;

        for (Object value3 : mcRB2.MC_METHODxB()) {
          if (intValue == count4) {
            if (value3 instanceof MC_CLASSTB) {
              return ((MC_CLASSTB) value3).MC_METHODyB();
            }

            return value3.toString();
          }

          count4++;
        }
      }

      if ((iProperty = parseMcRB(block)) != null) {
        int count5 = 0;

        for (Object value4 : iProperty.MC_METHODxB()) {
          if (intValue == count5) {
            if (value4 instanceof MC_CLASSTB) {
              return ((MC_CLASSTB) value4).MC_METHODyB();
            }

            return value4.toString();
          }

          count5++;
        }
      }

      return null;
    }
  }

  public static int createInt(MC_CLASS8A block, String text) {
    MC_CLASSRB mcRB;
    if ((mcRB = getMcRB(block)) != null) {
      int count = 0;

      for (Iterator index = mcRB.MC_METHODxB().iterator(); index.hasNext(); count++) {
        if ((mcRB = (MC_CLASSRB) index.next()) instanceof MC_CLASSTB
            && ((MC_CLASSTB) mcRB).MC_METHODyB().equalsIgnoreCase(text)) {
          return count;
        }
      }
    }

    MC_CLASSRB item;
    if ((item = fromMc8A(block)) != null) {
      int count2 = 0;

      for (Iterator index2 = item.MC_METHODxB().iterator(); index2.hasNext(); count2++) {
        Object item2;
        if ((item2 = index2.next()) instanceof MC_CLASSTB
            && ((MC_CLASSTB) item2).MC_METHODyB().equalsIgnoreCase(text)) {
          return count2;
        }
      }
    }

    if ((mcRB = findMcRB(block)) != null) {
      int count3 = 0;

      for (Iterator index3 = mcRB.MC_METHODxB().iterator(); index3.hasNext(); count3++) {
        Object item3;
        if ((item3 = index3.next()) instanceof MC_CLASSTB
            && ((MC_CLASSTB) item3).MC_METHODyB().equalsIgnoreCase(text)) {
          return count3;
        }
      }
    }

    MC_CLASSRB mcRB2;
    if ((mcRB2 = createMcRB(block)) != null) {
      int count4 = 0;

      for (Iterator index4 = mcRB2.MC_METHODxB().iterator(); index4.hasNext(); count4++) {
        if ((item = (MC_CLASSRB) index4.next()) instanceof MC_CLASSTB
            && ((MC_CLASSTB) item).MC_METHODyB().equalsIgnoreCase(text)) {
          return count4;
        }
      }
    }

    MC_CLASSRB iProperty;
    if ((iProperty = parseMcRB(block)) != null) {
      int count5 = 0;

      for (Iterator index5 = iProperty.MC_METHODxB().iterator(); index5.hasNext(); count5++) {
        if ((mcRB = (MC_CLASSRB) index5.next()) instanceof MC_CLASSTB
            && ((MC_CLASSTB) mcRB).MC_METHODyB().equalsIgnoreCase(text)) {
          return count5;
        }
      }
    }

    return -1;
  }

  public static MC_CLASSRB getMcRB(MC_CLASS8A block) {
    Iterator iterator = block.MC_METHODuB().MC_METHODvB().iterator();

    while (iterator.hasNext()) {
      MC_CLASSRB mcRB;
      if ((mcRB = (MC_CLASSRB) iterator.next()).MC_METHODwB().equals("variant")) {
        return mcRB;
      }
    }

    return null;
  }

  public static MC_CLASSRB findMcRB(MC_CLASS8A block) {
    Iterator iterator = block.MC_METHODuB().MC_METHODvB().iterator();

    while (iterator.hasNext()) {
      MC_CLASSRB mcRB;
      if ((mcRB = (MC_CLASSRB) iterator.next()).MC_METHODwB().equals("type")) {
        return mcRB;
      }
    }

    return null;
  }

  public static MC_CLASSRB fromMc8A(MC_CLASS8A block) {
    Iterator iterator = block.MC_METHODuB().MC_METHODvB().iterator();

    while (iterator.hasNext()) {
      MC_CLASSRB item;
      if ((item = (MC_CLASSRB) iterator.next()).MC_METHODwB().equals("color")) {
        return item;
      }
    }

    return null;
  }

  public static MC_CLASSRB parseMcRB(MC_CLASS8A block) {
    Iterator iterator = block.MC_METHODuB().MC_METHODvB().iterator();

    while (iterator.hasNext()) {
      MC_CLASSRB item;
      if ((item = (MC_CLASSRB) iterator.next()).MC_METHODwB().equals("legacy_data")) {
        return item;
      }
    }

    return null;
  }

  public static MC_CLASSRB createMcRB(MC_CLASS8A block) {
    Iterator iterator = block.MC_METHODuB().MC_METHODvB().iterator();

    while (iterator.hasNext()) {
      MC_CLASSRB mcRB;
      if ((mcRB = (MC_CLASSRB) iterator.next()).MC_METHODwB().equals("damage")) {
        return mcRB;
      }
    }

    return null;
  }

  @Override
  public JsonArray getJsonArray() {
    if (this.jsonArray == null) {
      this.jsonArray = new JsonArray();

      for (int index = 0; index < this.fastArrayList2.getIndex(); index++) {
        BlockStateMatcherLegacy blockStateMatcherLegacy;
        int index2;
        if ((index2 =
                (blockStateMatcherLegacy =
                        (BlockStateMatcherLegacy) this.fastArrayList2.getObject(index))
                    .index)
            == -1) {
          index2 = 0;
        }

        BlockPresetEntry blockPresetEntry;
        if ((blockPresetEntry =
                    BlockPresetRegistry.createBlockPresetEntry(
                        new ProtectedString(blockStateMatcherLegacy.string), index2))
                .index
            == 0) {
          this.jsonArray.matchesObject(blockPresetEntry.protectedString);
        } else {
          JsonArray jsonArray2;
          (jsonArray2 = new JsonArray()).matchesObject(blockPresetEntry.protectedString);
          jsonArray2.matchesObject(blockPresetEntry.index);
          this.jsonArray.matchesObject(jsonArray2);
        }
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
  public boolean matchesBlockPickerCompone(BlockPickerComponent blockPickerComponent) {
    if (blockPickerComponent.getBlockPickerComponentAdapte() == super.blockPickerComponentAdapte) {
      blockPickerComponent.setBlockPickerComponentAdapte(null);
    }

    return super.fastArrayList.containsObject(blockPickerComponent);
  }

  @Override
  public void applyBlockPickerCompone(BlockPickerComponent blockPickerComponent1_8) {
    FastArrayList fastArrayList3 =
        ((BlockPickerComponent1_8) blockPickerComponent1_8).getFastArrayList();

    for (int index = 0; index < fastArrayList3.getIndex(); index++) {
      ((BlockSelectionLegacyEntry) fastArrayList3.getObject(index)).setEnabled(false);
    }

    int count = 0;

    for (int index2 = this.fastArrayList2.getIndex(); count < index2; count++) {
      BlockStateMatcherLegacy blockStateMatcherLegacy =
          (BlockStateMatcherLegacy) this.fastArrayList2.getObject(count);

      for (int index3 = 0; index3 < fastArrayList3.getIndex(); index3++) {
        BlockSelectionLegacyEntry blockSelectionLegacyEntry =
            (BlockSelectionLegacyEntry) fastArrayList3.getObject(index3);
        if (blockStateMatcherLegacy.mc8A == blockSelectionLegacyEntry.getMc8A()
            && blockSelectionLegacyEntry.getInt() == blockStateMatcherLegacy.index) {
          blockSelectionLegacyEntry.setEnabled(true);
        }
      }
    }
  }

  public boolean matchesBlockStateMatcherL(BlockStateMatcherLegacy blockStateMatcherLegacy) {
    return this.fastArrayList2.supportsObject(blockStateMatcherLegacy);
  }

  public boolean supportsBlockStateMatcherL(BlockStateMatcherLegacy blockStateMatcherLegacy) {
    this.fastArrayList2.matchesObject(blockStateMatcherLegacy);
    this.setBlockStateMatcherL(blockStateMatcherLegacy);
    return true;
  }

  public int getInt() {
    return this.fastArrayList2.getIndex();
  }

  public BlockStateMatcherLegacy getBlockStateMatcherL(int intValue) {
    return (BlockStateMatcherLegacy) this.fastArrayList2.getObject(intValue);
  }

  public BlockStateMatcherLegacy findBlockStateMatcherL(int intValue) {
    BlockStateMatcherLegacy blockStateMatcherL =
        (BlockStateMatcherLegacy) this.fastArrayList2.findObject(intValue);
    this.applyBlockStateMatcherL(blockStateMatcherL);
    return blockStateMatcherL;
  }

  public boolean containsBlockStateMatcherL(BlockStateMatcherLegacy blockStateMatcherLegacy) {
    this.applyBlockStateMatcherL(blockStateMatcherLegacy);
    return this.fastArrayList2.containsObject(blockStateMatcherLegacy);
  }

  private void setBlockStateMatcherL(BlockStateMatcherLegacy blockStateMatcherL) {
    if (this.jsonArray == null) {
      this.jsonArray = new JsonArray();
    }

    int index = blockStateMatcherL.index;
    if (blockStateMatcherL.index == -1) {
      index = 0;
    }

    BlockPresetEntry blockPresetEntry;
    if ((blockPresetEntry =
                BlockPresetRegistry.createBlockPresetEntry(
                    new ProtectedString(blockStateMatcherL.string), index))
            .index
        == 0) {
      this.jsonArray.matchesObject(blockPresetEntry.protectedString);
    } else {
      JsonArray jsonArray2;
      (jsonArray2 = new JsonArray()).matchesObject(blockPresetEntry.protectedString);
      jsonArray2.matchesObject(blockPresetEntry.index);
      this.jsonArray.matchesObject(jsonArray2);
    }
  }

  private void applyBlockStateMatcherL(BlockStateMatcherLegacy blockStateMatcherLegacy) {
    if (this.jsonArray == null) {
      this.jsonArray = new JsonArray();
    }

    int index = blockStateMatcherLegacy.index;
    if (blockStateMatcherLegacy.index == -1) {
      index = 0;
    }

    BlockPresetEntry blockPresetEntry =
        BlockPresetRegistry.createBlockPresetEntry(
            new ProtectedString(blockStateMatcherLegacy.string), index);

    for (int index2 = this.jsonArray.getIndex() - 1; index2 >= 0; index2 += -1) {
      Object text = this.jsonArray.getObject(index2);
      if (text instanceof JsonArray arr) {
        if (arr.getObject(0).equals(blockPresetEntry.protectedString)
            && arr.getObject(1).equals(blockPresetEntry.index)) {
          this.jsonArray.findObject(index2);
        }
      } else if (text instanceof ProtectedString
          && ((ProtectedString) text).matchesProtectedCharSeque(blockPresetEntry.protectedString)) {
        this.jsonArray.findObject(index2);
      }
    }
  }

  public static String getString(MC_CLASS8A block) {
    return ((MC_CLASSQB) MC_CLASS8A.MC_FIELDUB.MC_METHODCD(block)).MC_METHOD1B();
  }

  public static String findString(MC_CLASS8A block) {
    return ((MC_CLASSQB) MC_CLASS8A.MC_FIELDUB.MC_METHODCD(block)).MC_METHODsL();
  }

  @Override
  public void setObject(Object selection2) {
    BlockSelectionLegacyEntry selection = (BlockSelectionLegacyEntry) selection2;
    if (selection.hasEnabled()) {
      String text = findString(selection.getMc8A());
      String text2 = getString(selection.getMc8A());
      if (!StringTable.STR_MINECRAFT3.checkString(text)) {
        text2 = text + ':' + text2;
      }

      BlockStateMatcherLegacy blockStateMatcherLegacy =
          new BlockStateMatcherLegacy(selection.getMc8A(), selection.getInt(), text2, null);
      if (!this.matchesBlockStateMatcherL(blockStateMatcherLegacy)) {
        this.supportsBlockStateMatcherL(blockStateMatcherLegacy);
      }
    } else {
      for (int index = this.getInt() - 1; index >= 0; index += -1) {
        BlockStateMatcherLegacy blockStateMatcherL;
        if ((blockStateMatcherL = this.getBlockStateMatcherL(index)).mc8A == selection.getMc8A()
            && blockStateMatcherL.index == selection.getInt()) {
          this.findBlockStateMatcherL(index);
        }
      }
    }

    this.tick();
  }
}
