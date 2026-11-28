package com.doomsdayclient.mc.block;

import com.doomsdayclient.gui.component.picker.BlockPickerComponent;
import com.doomsdayclient.gui.component.picker.BlockPickerComponent1_13_1;
import com.doomsdayclient.json.JsonArray;
import com.doomsdayclient.json.JsonObject;
import com.doomsdayclient.text.NumberParser;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;
import java.util.HashMap;
import net.minecraft.obf.MC_CLASSFB;
import net.minecraft.obf.MC_CLASSTB;
import net.minecraft.obf.MC_CLASSUB;
import net.minecraft.obf.MC_CLASSWA;

public class BlockSelection1_13_2 extends BlockSelectionGroup {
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
      Object path;
      if (jsonArray2.getObject(index) instanceof JsonObject
          && (path =
                  (jsonObject = (JsonObject) jsonArray2.getObject(index))
                      .getObject(StringTable.STR_KEY))
              != null
          && path instanceof ProtectedCharSequence) {
        path = ((ProtectedCharSequence) path).readString();
        MC_CLASSWA orDefault;
        if ((orDefault =
                    (MC_CLASSWA) MC_CLASSTB.MC_FIELDTB.MC_METHODjK(new MC_CLASSUB((String) path)))
                == null
            || orDefault == MC_CLASSFB.MC_FIELDUB) {
          try {
            orDefault =
                (MC_CLASSWA) MC_CLASSTB.MC_FIELDTB.MC_METHOD8B(NumberParser.getInt((String) path));
          } catch (Exception exception) {
          }
        }

        if (orDefault != null) {
          path = MC_CLASSTB.MC_FIELDTB.MC_METHOD9B(orDefault).MC_METHOD0B();
          String namespace = MC_CLASSTB.MC_FIELDTB.MC_METHOD9B(orDefault).MC_METHODXE();
          if (!StringTable.STR_MINECRAFT3.checkString(namespace)) {
            path = namespace + ':' + path;
          }

          BlockOreEntry1_13 entry =
              new BlockOreEntry1_13((String) path, orDefault, super.colorPickerSettingVisitor);
          entry.bindActionMapping.setObject(jsonObject.getObject(StringTable.STR_OUTLINE2));
          entry.bindActionMapping2.setObject(jsonObject.getObject(StringTable.STR_FILL2));
          if (jsonObject.getObject(StringTable.STR_SELECTED2) != null) {
            entry.enabled = true;
          }

          this.fastArrayList2.matchesObject(entry);
          if (entry.enabled) {
            this.hashMap.put(entry.mcWA, entry);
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
        BlockOreEntry1_13 blockOreEntry1_13 =
            (BlockOreEntry1_13) this.fastArrayList2.getObject(index);
        this.jsonArray.matchesObject(blockOreEntry1_13.getJsonObject());
      }
    }

    for (int index2 = this.jsonArray.getIndex() - 1; index2 >= 0; index2 += -1) {
      Object jsonObject;
      if (this.jsonArray.getObject(index2) instanceof JsonObject
          && (jsonObject =
                  ((JsonObject) this.jsonArray.getObject(index2)).getObject(StringTable.STR_KEY))
              != null
          && jsonObject instanceof ProtectedCharSequence) {
        jsonObject = ((ProtectedCharSequence) jsonObject).readString();
        MC_CLASSWA orDefault;
        if ((orDefault =
                    (MC_CLASSWA)
                        MC_CLASSTB.MC_FIELDTB.MC_METHODjK(new MC_CLASSUB((String) jsonObject)))
                == null
            || orDefault == MC_CLASSFB.MC_FIELDUB) {
          try {
            orDefault =
                (MC_CLASSWA)
                    MC_CLASSTB.MC_FIELDTB.MC_METHOD8B(NumberParser.getInt((String) jsonObject));
          } catch (Exception exception) {
          }
        }

        if (orDefault != null) {
          BlockOreEntry1_13 blockOreEntry1_132 = null;

          for (int index3 = 0; index3 < this.fastArrayList2.getIndex(); index3++) {
            if (orDefault == ((BlockOreEntry1_13) this.fastArrayList2.getObject(index2)).mcWA) {
              blockOreEntry1_132 = (BlockOreEntry1_13) this.fastArrayList2.getObject(index2);
              break;
            }
          }

          if (blockOreEntry1_132 != null) {
            if ((jsonObject = blockOreEntry1_132.readJsonObject()) == null) {
              this.jsonArray.findObject(index2);
              this.fastArrayList2.containsObject(blockOreEntry1_132);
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
    String path = MC_CLASSTB.MC_FIELDTB.MC_METHOD9B(block).MC_METHOD0B();
    String namespace = MC_CLASSTB.MC_FIELDTB.MC_METHOD9B(block).MC_METHODXE();
    if (!StringTable.STR_MINECRAFT3.checkString(namespace)) {
      path = namespace + ':' + path;
    }

    return new BlockOreEntry1_13(path, block, super.colorPickerSettingVisitor);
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
