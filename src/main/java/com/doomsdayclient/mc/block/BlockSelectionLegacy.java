package com.doomsdayclient.mc.block;

import com.doomsdayclient.gui.component.picker.BlockPickerComponent;
import com.doomsdayclient.gui.component.picker.BlockPickerComponent1_8;
import com.doomsdayclient.json.JsonArray;
import com.doomsdayclient.json.JsonObject;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;
import java.util.HashMap;
import net.minecraft.obf.MC_CLASS8A;
import net.minecraft.obf.MC_CLASSDB;

public class BlockSelectionLegacy extends BlockSelectionGroup {
  private FastArrayList fastArrayList2 = new FastArrayList();
  private HashMap hashMap = new HashMap();
  public JsonArray jsonArray;

  @Override
  public void execute() {
    this.jsonArray = null;
    this.fastArrayList2.update();
    this.hashMap.clear();
  }

  public static boolean matchesObject(Object value, Object value2) {
    return (value == value2 || value != null && value.equals(value2));
  }

  private void update() {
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
  }

  @Override
  public void setJsonArray(JsonArray jsonArray2) {
    this.jsonArray = jsonArray2;
    this.fastArrayList2.update();
    this.hashMap.clear();

    for (int index = 0; index < jsonArray2.getIndex(); index++) {
      JsonObject jsonObject;
      ProtectedString text;
      if (jsonArray2.getObject(index) instanceof JsonObject
          && (text =
                  (ProtectedString)
                      (jsonObject = (JsonObject) jsonArray2.getObject(index))
                          .getObject(StringTable.STR_KEY))
              != null
          && text instanceof ProtectedString) {
        ProtectedString text2 = null;
        int intValue;
        if ((intValue = text.fromInt(58)) >= 0) {
          text2 = text.append(0, intValue);
          text = text.withInt(intValue + 1);
        }

        Object number = jsonObject.getObject(StringTable.STR_META);
        int count = 0;
        if (number != null && number instanceof Number) {
          count = ((Number) number).intValue();
        }

        BlockPresetEntry blockPresetEntry;
        if ((blockPresetEntry = BlockPresetRegistry.computeBlockPresetEntry(text, count)) != null) {
          MC_CLASS8A blockFromName;
          if (text2 != null) {
            blockFromName =
                MC_CLASS8A.MC_METHODTB(
                    text2.readString() + ':' + blockPresetEntry.protectedString.readString());
          } else {
            blockFromName = MC_CLASS8A.MC_METHODTB(blockPresetEntry.protectedString.readString());
          }

          if (blockFromName != null) {
            BlockOreEntryLegacy blockOreEntryLegacy;
            (blockOreEntryLegacy =
                        new BlockOreEntryLegacy(
                            blockFromName,
                            blockPresetEntry.index,
                            text.readString(),
                            BlockPropertyInfoLegacy.createString(
                                blockFromName, blockPresetEntry.index),
                            super.minecraftBridge.minecraftGameBridge,
                            super.colorPickerSettingVisitor))
                    .count =
                count;
            text2 = (ProtectedString) jsonObject.getObject(StringTable.STR_OUTLINE2);
            blockOreEntryLegacy.bindActionMapping.setObject(text2);
            text2 = (ProtectedString) jsonObject.getObject(StringTable.STR_FILL2);
            blockOreEntryLegacy.bindActionMapping2.setObject(text2);
            if (jsonObject.getObject(StringTable.STR_SELECTED2) != null) {
              blockOreEntryLegacy.enabled = true;
            }

            this.fastArrayList2.matchesObject(blockOreEntryLegacy);
            BlockOreEntryLegacy[] blockOreEntryLegacys =
                (BlockOreEntryLegacy[]) this.hashMap.get(blockOreEntryLegacy.mc8A);
            if (BlockPropertyInfoLegacy.matchesMc8A(blockOreEntryLegacy.mc8A)) {
              if (blockOreEntryLegacys == null) {
                blockOreEntryLegacys = new BlockOreEntryLegacy[16];
              }

              if (blockOreEntryLegacy.enabled) {
                blockOreEntryLegacys[blockOreEntryLegacy.index] = blockOreEntryLegacy;
              } else {
                blockOreEntryLegacys[blockOreEntryLegacy.index] = null;
              }
            } else {
              if (blockOreEntryLegacys == null) {
                blockOreEntryLegacys = new BlockOreEntryLegacy[1];
              }

              if (blockOreEntryLegacy.enabled) {
                blockOreEntryLegacys[0] = blockOreEntryLegacy;
              } else {
                blockOreEntryLegacys[0] = null;
              }
            }

            if (blockOreEntryLegacy.enabled) {
              this.hashMap.put(blockOreEntryLegacy.mc8A, blockOreEntryLegacys);
            }
          }
        }
      }
    }
  }

  @Override
  public JsonArray getJsonArray() {
    if (this.jsonArray == null) {
      this.jsonArray = new JsonArray();

      for (int index = 0; index < this.fastArrayList2.getIndex(); index++) {
        BlockOreEntryLegacy blockOreEntryLegacy =
            (BlockOreEntryLegacy) this.fastArrayList2.getObject(index);
        this.jsonArray.matchesObject(blockOreEntryLegacy.getJsonObject());
      }
    }

    this.update();

    for (int index2 = this.jsonArray.getIndex() - 1; index2 >= 0; index2 += -1) {
      Object blockFromName;
      JsonObject jsonObject;
      if (this.jsonArray.getObject(index2) instanceof JsonObject
          && (blockFromName =
                  (jsonObject = (JsonObject) this.jsonArray.getObject(index2))
                      .getObject(StringTable.STR_KEY))
              != null
          && blockFromName instanceof ProtectedString) {
        blockFromName = (ProtectedString) blockFromName;
        Object blockPresetEntry = jsonObject.getObject(StringTable.STR_META);
        int intValue = 0;
        if (blockPresetEntry != null && blockPresetEntry instanceof Number) {
          intValue = ((Number) blockPresetEntry).intValue();
        }

        if ((blockPresetEntry =
                BlockPresetRegistry.computeBlockPresetEntry(
                    (ProtectedString) blockFromName, intValue))
            != null) {
          blockFromName =
              MC_CLASS8A.MC_METHODTB(
                  ((BlockPresetEntry) blockPresetEntry).protectedString.readString());
          BlockOreEntryLegacy blockOreEntryLegacy2 = null;

          for (int index3 = 0; index3 < this.fastArrayList2.getIndex(); index3++) {
            if (blockFromName == ((BlockOreEntryLegacy) this.fastArrayList2.getObject(index3)).mc8A
                && ((BlockPresetEntry) blockPresetEntry).index
                    == ((BlockOreEntryLegacy) this.fastArrayList2.getObject(index3)).index) {
              blockOreEntryLegacy2 = (BlockOreEntryLegacy) this.fastArrayList2.getObject(index3);
              break;
            }
          }

          if (blockOreEntryLegacy2 != null) {
            if ((blockPresetEntry = blockOreEntryLegacy2.readJsonObject()) == null) {
              this.jsonArray.findObject(index2);
              this.fastArrayList2.containsObject(blockOreEntryLegacy2);
            } else {
              this.jsonArray.createObject(index2, blockPresetEntry);
            }
          }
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
  public void applyBlockPickerCompone(BlockPickerComponent blockPickerComponent) {
    super.fastArrayList.containsObject(blockPickerComponent);
    if (blockPickerComponent.getBlockPickerComponentAdapte() == super.blockPickerComponentAdapte) {
      blockPickerComponent.setBlockPickerComponentAdapte(null);
    }
  }

  @Override
  public void onBlockPickerCompone(BlockPickerComponent blockPickerComponent1_8) {
    FastArrayList fastArrayList3 =
        ((BlockPickerComponent1_8) blockPickerComponent1_8).getFastArrayList();

    for (int index = 0; index < fastArrayList3.getIndex(); index++) {
      ((BlockSelectionLegacyEntry) fastArrayList3.getObject(index)).setEnabled(false);
    }

    int count = 0;

    for (int index2 = this.fastArrayList2.getIndex(); count < index2; count++) {
      BlockOreEntryLegacy blockOreEntryLegacy;
      if ((blockOreEntryLegacy = (BlockOreEntryLegacy) this.fastArrayList2.getObject(count))
          .enabled) {
        for (int index3 = 0; index3 < fastArrayList3.getIndex(); index3++) {
          BlockSelectionLegacyEntry blockSelectionLegacyEntry =
              (BlockSelectionLegacyEntry) fastArrayList3.getObject(index3);
          if (blockOreEntryLegacy.mc8A == blockSelectionLegacyEntry.getMc8A()
              && blockSelectionLegacyEntry.getInt() == blockOreEntryLegacy.index) {
            blockSelectionLegacyEntry.setEnabled(true);
          }
        }
      }
    }
  }

  @Override
  public BlockSelectionEntry getBlockSelectionEntr(Object selection2) {
    if (this.jsonArray == null) {
      this.jsonArray = new JsonArray();
    }

    BlockSelectionLegacyEntry selection = (BlockSelectionLegacyEntry) selection2;

    for (int index = 0; index < this.fastArrayList2.getIndex(); index++) {
      if (((BlockOreEntryLegacy) this.fastArrayList2.getObject(index)).mc8A == selection.getMc8A()
          && selection.getInt()
              == ((BlockOreEntryLegacy) this.fastArrayList2.getObject(index)).index) {
        return (BlockSelectionEntry) this.fastArrayList2.getObject(index);
      }
    }

    String text = BlockPropertyInfoLegacy.findString(selection.getMc8A());
    BlockPresetEntry blockPresetEntry;
    String text2 =
        (blockPresetEntry =
                BlockPresetRegistry.createBlockPresetEntry(
                    new ProtectedString(BlockPropertyInfoLegacy.getString(selection.getMc8A())),
                    selection.getInt()))
            .protectedString.readString();
    if (!StringTable.STR_MINECRAFT3.checkString(text)) {
      text2 = text + ':' + text2;
    }

    BlockOreEntryLegacy blockSelectionEntr;
    (blockSelectionEntr =
                new BlockOreEntryLegacy(
                    selection.getMc8A(),
                    selection.getInt(),
                    text2,
                    BlockPropertyInfoLegacy.createString(selection.getMc8A(), selection.getInt()),
                    super.minecraftBridge.minecraftGameBridge,
                    super.colorPickerSettingVisitor))
            .count =
        blockPresetEntry.index;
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

  @Override
  public BlockSelectionEntry createBlockSelectionEntr(Object value, int index) {
    BlockOreEntryLegacy[] entries = (BlockOreEntryLegacy[]) this.hashMap.get(value);
    return entries == null ? null : entries.length == 1 ? entries[0] : entries[index];
  }

  @Override
  public boolean matchesObject(Object value, int intValue) {
    if (value == MC_CLASSDB.MC_FIELD2B) {
      return false;
    } else {
      return (this.createBlockSelectionEntr(value, intValue) != null);
    }
  }

  @Override
  public void setObject(Object object) {
    BlockSelectionLegacyEntry blockSelectionLegacyEntry = (BlockSelectionLegacyEntry) object;
    BlockOreEntryLegacy blockSelectionEntr;
    (blockSelectionEntr = (BlockOreEntryLegacy) this.getBlockSelectionEntr(object)).enabled =
        blockSelectionLegacyEntry.hasEnabled();
    BlockOreEntryLegacy[] blockOreEntryLegacys =
        (BlockOreEntryLegacy[]) this.hashMap.get(blockSelectionEntr.mc8A);
    if (BlockPropertyInfoLegacy.matchesMc8A(blockSelectionEntr.mc8A)) {
      if (blockOreEntryLegacys == null) {
        blockOreEntryLegacys = new BlockOreEntryLegacy[16];
      }

      if (blockSelectionEntr.enabled) {
        blockOreEntryLegacys[blockSelectionEntr.index] = blockSelectionEntr;
      } else {
        blockOreEntryLegacys[blockSelectionEntr.index] = null;
      }
    } else {
      if (blockOreEntryLegacys == null) {
        blockOreEntryLegacys = new BlockOreEntryLegacy[1];
      }

      if (blockSelectionEntr.enabled) {
        blockOreEntryLegacys[0] = blockSelectionEntr;
      } else {
        blockOreEntryLegacys[0] = null;
      }
    }

    byte byteValue = 1;

    for (int blockOreEntryLegacyIndex = 0;
        blockOreEntryLegacyIndex < blockOreEntryLegacys.length;
        blockOreEntryLegacyIndex++) {
      if (blockOreEntryLegacys[blockOreEntryLegacyIndex] != null) {
        byteValue = 0;
        break;
      }
    }

    if (byteValue != 0) {
      this.hashMap.remove(blockSelectionEntr.mc8A);
    } else {
      this.hashMap.put(blockSelectionEntr.mc8A, blockOreEntryLegacys);
    }

    this.tick();
  }
}
