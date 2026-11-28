package com.doomsdayclient.mc.block;

import com.doomsdayclient.MinecraftVersionEntryAdapter1_17;
import com.doomsdayclient.gui.component.picker.BlockPickerComponent;
import com.doomsdayclient.gui.component.picker.BlockPickerComponent1_17;
import com.doomsdayclient.json.JsonArray;
import com.doomsdayclient.json.JsonObject;
import com.doomsdayclient.mc.world.WorldChunkBlockAccess;
import com.doomsdayclient.text.NumberParser;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;
import java.util.HashMap;
import net.minecraft.obf.MC_CLASSWD;
import net.minecraft.obf.MC_CLASSaB;

public class BlockSelection1_17 extends BlockSelectionGroup {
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

    for (int index = 0; index < jsonArray2.getIndex(); index++) {
      JsonObject jsonObject;
      Object text;
      if (jsonArray2.getObject(index) instanceof JsonObject
          && (text =
                  (jsonObject = (JsonObject) jsonArray2.getObject(index))
                      .getObject(StringTable.STR_KEY))
              != null
          && text instanceof ProtectedCharSequence) {
        MC_CLASSaB block;
        if ((block =
                    (MC_CLASSaB)
                        WorldChunkBlockAccess.getObject2(
                            WorldChunkBlockAccess.findObject(
                                (String) (text = ((ProtectedCharSequence) text).readString()))))
                == null
            || block == MC_CLASSWD.MC_FIELD$C) {
          try {
            block =
                (MC_CLASSaB) WorldChunkBlockAccess.findObject(NumberParser.getInt((String) text));
          } catch (Exception exception) {
          }
        }

        if (block != null) {
          text = WorldChunkBlockAccess.lookupString(block);
          String text2 = WorldChunkBlockAccess.getString2(block);
          if (!StringTable.STR_MINECRAFT3.checkString(text2)) {
            text = text2 + ':' + text;
          }

          BlockOreEntry1_17 entry =
              new BlockOreEntry1_17((String) text, block, super.colorPickerSettingVisitor);
          entry.bindActionMapping.setObject(jsonObject.getObject(StringTable.STR_OUTLINE2));
          entry.bindActionMapping2.setObject(jsonObject.getObject(StringTable.STR_FILL2));
          if (jsonObject.getObject(StringTable.STR_SELECTED2) != null) {
            entry.enabled = true;
          }

          this.fastArrayList2.matchesObject(entry);
          if (entry.enabled) {
            this.hashMap.put(entry.mcaB, entry);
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
        BlockOreEntry1_17 blockOreEntry1_17 =
            (BlockOreEntry1_17) this.fastArrayList2.getObject(index);
        this.jsonArray.matchesObject(blockOreEntry1_17.getJsonObject());
      }
    }

    for (int index2 = this.jsonArray.getIndex() - 1; index2 >= 0; index2 += -1) {
      Object jsonObject;
      if (this.jsonArray.getObject(index2) instanceof JsonObject
          && (jsonObject =
                  ((JsonObject) this.jsonArray.getObject(index2)).getObject(StringTable.STR_KEY))
              != null
          && jsonObject instanceof ProtectedCharSequence) {
        MC_CLASSaB block;
        if ((block =
                    (MC_CLASSaB)
                        WorldChunkBlockAccess.getObject2(
                            WorldChunkBlockAccess.findObject(
                                (String)
                                    (jsonObject =
                                        ((ProtectedCharSequence) jsonObject).readString()))))
                == null
            || block == MC_CLASSWD.MC_FIELD$C) {
          try {
            block =
                (MC_CLASSaB)
                    WorldChunkBlockAccess.findObject(NumberParser.getInt((String) jsonObject));
          } catch (Exception exception) {
          }
        }

        if (block != null) {
          BlockOreEntry1_17 blockOreEntry1_172 = null;

          for (int index3 = 0; index3 < this.fastArrayList2.getIndex(); index3++) {
            if (block == ((BlockOreEntry1_17) this.fastArrayList2.getObject(index2)).mcaB) {
              blockOreEntry1_172 = (BlockOreEntry1_17) this.fastArrayList2.getObject(index2);
              break;
            }
          }

          if (blockOreEntry1_172 != null) {
            if ((jsonObject = blockOreEntry1_172.readJsonObject()) == null) {
              this.jsonArray.findObject(index2);
              this.fastArrayList2.containsObject(blockOreEntry1_172);
            } else {
              this.jsonArray.createObject(index2, jsonObject);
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
  public void onBlockPickerCompone(BlockPickerComponent blockPickerComponent1_17) {
    FastArrayList fastArrayList3 =
        ((BlockPickerComponent1_17) blockPickerComponent1_17).getFastArrayList();

    for (int index = 0; index < fastArrayList3.getIndex(); index++) {
      ((MinecraftVersionEntryAdapter1_17) fastArrayList3.getObject(index)).setEnabled(false);
    }

    int count = 0;

    for (int index2 = this.fastArrayList2.getIndex(); count < index2; count++) {
      BlockOreEntry1_17 blockOreEntry1_17;
      if ((blockOreEntry1_17 = (BlockOreEntry1_17) this.fastArrayList2.getObject(count)).enabled) {
        for (int index3 = 0; index3 < fastArrayList3.getIndex(); index3++) {
          MinecraftVersionEntryAdapter1_17 minecraftVersionEntryAdapter1_17 =
              (MinecraftVersionEntryAdapter1_17) fastArrayList3.getObject(index3);
          if (blockOreEntry1_17.mcaB == minecraftVersionEntryAdapter1_17.getMcaB()) {
            minecraftVersionEntryAdapter1_17.setEnabled(true);
          }
        }
      }
    }
  }

  @Override
  public BlockSelectionEntry getBlockSelectionEntr(Object minecraftVersionEntryAdapter1_17) {
    if (this.jsonArray == null) {
      this.jsonArray = new JsonArray();
    }

    MinecraftVersionEntryAdapter1_17 minecraftVersionEntryAdapter1_172 =
        (MinecraftVersionEntryAdapter1_17) minecraftVersionEntryAdapter1_17;

    for (int index = 0; index < this.fastArrayList2.getIndex(); index++) {
      if (((BlockOreEntry1_17) this.fastArrayList2.getObject(index)).mcaB
          == minecraftVersionEntryAdapter1_172.getMcaB()) {
        return (BlockSelectionEntry) this.fastArrayList2.getObject(index);
      }
    }

    BlockOreEntry1_17 blockSelectionEntr =
        this.getBlockOreEntry1_17(minecraftVersionEntryAdapter1_172.getMcaB());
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

  public BlockOreEntry1_17 getBlockOreEntry1_17(MC_CLASSaB block) {
    String text = WorldChunkBlockAccess.lookupString(block);
    String text2 = WorldChunkBlockAccess.getString2(block);
    if (!StringTable.STR_MINECRAFT3.checkString(text2)) {
      text = text2 + ':' + text;
    }

    return new BlockOreEntry1_17(text, block, super.colorPickerSettingVisitor);
  }

  @Override
  public void setObject(Object object) {
    MinecraftVersionEntryAdapter1_17 minecraftVersionEntryAdapter1_17 =
        (MinecraftVersionEntryAdapter1_17) object;
    BlockOreEntry1_17 blockSelectionEntr;
    (blockSelectionEntr = (BlockOreEntry1_17) this.getBlockSelectionEntr(object)).enabled =
        minecraftVersionEntryAdapter1_17.isEnabled();
    if (blockSelectionEntr.enabled) {
      this.hashMap.put(blockSelectionEntr.mcaB, blockSelectionEntr);
    } else {
      this.hashMap.remove(blockSelectionEntr.mcaB);
    }

    this.tick();
  }

  @Override
  public BlockSelectionEntry findBlockSelectionEntr(Object value) {
    return value == MC_CLASSWD.MC_FIELD$C ? null : (BlockSelectionEntry) this.hashMap.get(value);
  }

  @Override
  public boolean matchesObject(Object value) {
    if (value == MC_CLASSWD.MC_FIELD$C) {
      return false;
    } else {
      return (this.hashMap.get(value) != null);
    }
  }
}
