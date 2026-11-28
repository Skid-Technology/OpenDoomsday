package com.doomsdayclient.mc.block;

import com.doomsdayclient.gui.component.picker.BlockPickerComponent;
import com.doomsdayclient.gui.component.picker.BlockPickerComponent1_14;
import com.doomsdayclient.json.JsonArray;
import com.doomsdayclient.json.JsonObject;
import com.doomsdayclient.text.NumberParser;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;
import java.util.HashMap;
import net.minecraft.obf.MC_CLASS.A;
import net.minecraft.obf.MC_CLASS0A;
import net.minecraft.obf.MC_CLASSVB;
import net.minecraft.obf.MC_CLASSXB;

public class BlockSelection1_14 extends BlockSelectionGroup {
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
        A orDefault;
        if ((orDefault = (A) MC_CLASSVB.MC_FIELDOB.MC_METHOD6B(new MC_CLASSXB((String) path)))
                == null
            || orDefault == MC_CLASS0A.MC_FIELDPB) {
          try {
            orDefault = (A) MC_CLASSVB.MC_FIELDOB.MC_METHOD7B(NumberParser.getInt((String) path));
          } catch (Exception exception) {
          }
        }

        if (orDefault != null) {
          path = MC_CLASSVB.MC_FIELDOB.MC_METHOD8B(orDefault).MC_METHOD9B();
          String namespace = MC_CLASSVB.MC_FIELDOB.MC_METHOD8B(orDefault).MC_METHODqN();
          if (!StringTable.STR_MINECRAFT3.checkString(namespace)) {
            path = namespace + ':' + path;
          }

          BlockOreEntry1_14 entry =
              new BlockOreEntry1_14((String) path, orDefault, super.colorPickerSettingVisitor);
          entry.bindActionMapping.setObject(jsonObject.getObject(StringTable.STR_OUTLINE2));
          entry.bindActionMapping2.setObject(jsonObject.getObject(StringTable.STR_FILL2));
          if (jsonObject.getObject(StringTable.STR_SELECTED2) != null) {
            entry.enabled = true;
          }

          this.fastArrayList2.matchesObject(entry);
          if (entry.enabled) {
            this.hashMap.put(entry.a, entry);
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
        BlockOreEntry1_14 blockOreEntry1_14 =
            (BlockOreEntry1_14) this.fastArrayList2.getObject(index);
        this.jsonArray.matchesObject(blockOreEntry1_14.getJsonObject());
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
        A orDefault;
        if ((orDefault = (A) MC_CLASSVB.MC_FIELDOB.MC_METHOD6B(new MC_CLASSXB((String) jsonObject)))
                == null
            || orDefault == MC_CLASS0A.MC_FIELDPB) {
          try {
            orDefault =
                (A) MC_CLASSVB.MC_FIELDOB.MC_METHOD7B(NumberParser.getInt((String) jsonObject));
          } catch (Exception exception) {
          }
        }

        if (orDefault != null) {
          BlockOreEntry1_14 blockOreEntry1_142 = null;

          for (int index3 = 0; index3 < this.fastArrayList2.getIndex(); index3++) {
            if (orDefault == ((BlockOreEntry1_14) this.fastArrayList2.getObject(index2)).a) {
              blockOreEntry1_142 = (BlockOreEntry1_14) this.fastArrayList2.getObject(index2);
              break;
            }
          }

          if (blockOreEntry1_142 != null) {
            if ((jsonObject = blockOreEntry1_142.readJsonObject()) == null) {
              this.jsonArray.findObject(index2);
              this.fastArrayList2.containsObject(blockOreEntry1_142);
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
  public void onBlockPickerCompone(BlockPickerComponent blockPickerComponent1_14) {
    FastArrayList fastArrayList3 =
        ((BlockPickerComponent1_14) blockPickerComponent1_14).getFastArrayList();

    for (int index = 0; index < fastArrayList3.getIndex(); index++) {
      ((BlockSelectionAdapter1_14) fastArrayList3.getObject(index)).setEnabled(false);
    }

    int count = 0;

    for (int index2 = this.fastArrayList2.getIndex(); count < index2; count++) {
      BlockOreEntry1_14 blockOreEntry1_14;
      if ((blockOreEntry1_14 = (BlockOreEntry1_14) this.fastArrayList2.getObject(count)).enabled) {
        for (int index3 = 0; index3 < fastArrayList3.getIndex(); index3++) {
          BlockSelectionAdapter1_14 blockSelectionAdapter1_14 =
              (BlockSelectionAdapter1_14) fastArrayList3.getObject(index3);
          if (blockOreEntry1_14.a == blockSelectionAdapter1_14.getA()) {
            blockSelectionAdapter1_14.setEnabled(true);
          }
        }
      }
    }
  }

  @Override
  public BlockSelectionEntry getBlockSelectionEntr(Object blockSelectionAdapter1_14) {
    if (this.jsonArray == null) {
      this.jsonArray = new JsonArray();
    }

    BlockSelectionAdapter1_14 blockSelectionAdapter1_142 =
        (BlockSelectionAdapter1_14) blockSelectionAdapter1_14;

    for (int index = 0; index < this.fastArrayList2.getIndex(); index++) {
      if (((BlockOreEntry1_14) this.fastArrayList2.getObject(index)).a
          == blockSelectionAdapter1_142.getA()) {
        return (BlockSelectionEntry) this.fastArrayList2.getObject(index);
      }
    }

    BlockOreEntry1_14 blockSelectionEntr =
        this.getBlockOreEntry1_14(blockSelectionAdapter1_142.getA());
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

  public BlockOreEntry1_14 getBlockOreEntry1_14(A a) {
    String path = MC_CLASSVB.MC_FIELDOB.MC_METHOD8B(a).MC_METHOD9B();
    String namespace = MC_CLASSVB.MC_FIELDOB.MC_METHOD8B(a).MC_METHODqN();
    if (!StringTable.STR_MINECRAFT3.checkString(namespace)) {
      path = namespace + ':' + path;
    }

    return new BlockOreEntry1_14(path, a, super.colorPickerSettingVisitor);
  }

  @Override
  public void setObject(Object object) {
    BlockSelectionAdapter1_14 blockSelectionAdapter1_14 = (BlockSelectionAdapter1_14) object;
    BlockOreEntry1_14 blockSelectionEntr;
    (blockSelectionEntr = (BlockOreEntry1_14) this.getBlockSelectionEntr(object)).enabled =
        blockSelectionAdapter1_14.isEnabled();
    if (blockSelectionEntr.enabled) {
      this.hashMap.put(blockSelectionEntr.a, blockSelectionEntr);
    } else {
      this.hashMap.remove(blockSelectionEntr.a);
    }

    this.tick();
  }

  @Override
  public BlockSelectionEntry findBlockSelectionEntr(Object value) {
    return (BlockSelectionEntry) this.hashMap.get(value);
  }

  @Override
  public boolean matchesObject(Object value) {
    if (value == MC_CLASS0A.MC_FIELDPB) {
      return false;
    } else {
      return (this.hashMap.get(value) != null);
    }
  }
}
