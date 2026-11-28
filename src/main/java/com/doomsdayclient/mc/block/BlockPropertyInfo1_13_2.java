package com.doomsdayclient.mc.block;

import com.doomsdayclient.gui.component.picker.BlockPickerComponent;
import com.doomsdayclient.gui.component.picker.BlockPickerComponent1_13_1;
import com.doomsdayclient.json.JsonArray;
import com.doomsdayclient.text.NumberParser;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;
import net.minecraft.obf.MC_CLASSFB;
import net.minecraft.obf.MC_CLASSTB;
import net.minecraft.obf.MC_CLASSUB;
import net.minecraft.obf.MC_CLASSWA;

public class BlockPropertyInfo1_13_2 extends BlockPropertyInfo {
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

    for (int index = 0; index < jsonArray2.getIndex(); index++) {
      Object path;
      if ((path = jsonArray2.getObject(index)) != null) {
        if (path instanceof JsonArray) {
          path = ((ProtectedString) ((JsonArray) path).getObject(0)).readString();
          MC_CLASSWA block;
          if ((block =
                      (MC_CLASSWA) MC_CLASSTB.MC_FIELDTB.MC_METHOD7B(new MC_CLASSUB((String) path)))
                  == null
              || block == MC_CLASSFB.MC_FIELDUB) {
            try {
              block =
                  (MC_CLASSWA)
                      MC_CLASSTB.MC_FIELDTB.MC_METHOD8B(NumberParser.getInt((String) path));
            } catch (Exception exception) {
            }
          }

          path = MC_CLASSTB.MC_FIELDTB.MC_METHOD9B(block).MC_METHOD0B();
          String namespace = MC_CLASSTB.MC_FIELDTB.MC_METHOD9B(block).MC_METHODXE();
          if (!StringTable.STR_MINECRAFT3.checkString(namespace)) {
            path = namespace + ':' + path;
          }

          path = new BlockStateMatcher1_13((String) path, block);
          this.fastArrayList2.matchesObject(path);
        } else if (path instanceof ProtectedString) {
          path = ((ProtectedString) path).readString();
          MC_CLASSWA block2;
          if ((block2 =
                      (MC_CLASSWA) MC_CLASSTB.MC_FIELDTB.MC_METHOD7B(new MC_CLASSUB((String) path)))
                  == null
              || block2 == MC_CLASSFB.MC_FIELDUB) {
            try {
              block2 =
                  (MC_CLASSWA)
                      MC_CLASSTB.MC_FIELDTB.MC_METHOD8B(NumberParser.getInt((String) path));
            } catch (Exception exception2) {
            }
          }

          path = MC_CLASSTB.MC_FIELDTB.MC_METHOD9B(block2).MC_METHOD0B();
          String namespace2 = MC_CLASSTB.MC_FIELDTB.MC_METHOD9B(block2).MC_METHODXE();
          if (!StringTable.STR_MINECRAFT3.checkString(namespace2)) {
            path = namespace2 + ':' + path;
          }

          path = new BlockStateMatcher1_13((String) path, block2);
          this.fastArrayList2.matchesObject(path);
        }
      }
    }
  }

  @Override
  public JsonArray getJsonArray() {
    if (this.jsonArray == null) {
      this.jsonArray = new JsonArray();

      for (int index = 0; index < this.fastArrayList2.getIndex(); index++) {
        BlockStateMatcher1_13 blockStateMatcher1_13 =
            (BlockStateMatcher1_13) this.fastArrayList2.getObject(index);
        this.jsonArray.matchesObject(new ProtectedString(blockStateMatcher1_13.string));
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
  public void applyBlockPickerCompone(BlockPickerComponent blockPickerComponent1_13_1) {
    FastArrayList fastArrayList3 =
        ((BlockPickerComponent1_13_1) blockPickerComponent1_13_1).getFastArrayList();

    for (int index = 0; index < fastArrayList3.getIndex(); index++) {
      ((BlockSelectionAdapter1_13_2) fastArrayList3.getObject(index)).setEnabled(false);
    }

    int count = 0;

    for (int index2 = this.fastArrayList2.getIndex(); count < index2; count++) {
      BlockStateMatcher1_13 blockStateMatcher1_13 =
          (BlockStateMatcher1_13) this.fastArrayList2.getObject(count);

      for (int index3 = 0; index3 < fastArrayList3.getIndex(); index3++) {
        BlockSelectionAdapter1_13_2 blockSelectionAdapter1_13_2 =
            (BlockSelectionAdapter1_13_2) fastArrayList3.getObject(index3);
        if (blockStateMatcher1_13.mcWA == blockSelectionAdapter1_13_2.getMcWA()) {
          blockSelectionAdapter1_13_2.setEnabled(true);
        }
      }
    }
  }

  public boolean matchesBlockStateMatcher1(BlockStateMatcher1_13 blockStateMatcher1_13) {
    return this.fastArrayList2.supportsObject(blockStateMatcher1_13);
  }

  public boolean supportsBlockStateMatcher1(BlockStateMatcher1_13 blockStateMatcher1_13) {
    this.fastArrayList2.matchesObject(blockStateMatcher1_13);
    this.setBlockStateMatcher1(blockStateMatcher1_13);
    return true;
  }

  public int getInt() {
    return this.fastArrayList2.getIndex();
  }

  public BlockStateMatcher1_13 getBlockStateMatcher1(int intValue) {
    return (BlockStateMatcher1_13) this.fastArrayList2.getObject(intValue);
  }

  public BlockStateMatcher1_13 findBlockStateMatcher1(int intValue) {
    BlockStateMatcher1_13 blockStateMatcher1 =
        (BlockStateMatcher1_13) this.fastArrayList2.findObject(intValue);
    this.applyBlockStateMatcher1(blockStateMatcher1);
    return blockStateMatcher1;
  }

  public boolean containsBlockStateMatcher1(BlockStateMatcher1_13 blockStateMatcher1_13) {
    this.applyBlockStateMatcher1(blockStateMatcher1_13);
    return this.fastArrayList2.containsObject(blockStateMatcher1_13);
  }

  private void setBlockStateMatcher1(BlockStateMatcher1_13 blockStateMatcher1) {
    if (this.jsonArray == null) {
      this.jsonArray = new JsonArray();
    }

    this.jsonArray.matchesObject(new ProtectedString(blockStateMatcher1.string));
  }

  private void applyBlockStateMatcher1(BlockStateMatcher1_13 blockStateMatcher1_13) {
    if (this.jsonArray == null) {
      this.jsonArray = new JsonArray();
    }

    for (int index = this.jsonArray.getIndex() - 1; index >= 0; index += -1) {
      Object text;
      if ((text = this.jsonArray.getObject(index)) instanceof ProtectedString
          && ((ProtectedString) text).checkString(blockStateMatcher1_13.string)) {
        this.jsonArray.findObject(index);
      }
    }
  }

  public BlockStateMatcher1_13 getBlockStateMatcher1(MC_CLASSWA block) {
    String path = MC_CLASSTB.MC_FIELDTB.MC_METHOD9B(block).MC_METHOD0B();
    String namespace = MC_CLASSTB.MC_FIELDTB.MC_METHOD9B(block).MC_METHODXE();
    if (!StringTable.STR_MINECRAFT3.checkString(namespace)) {
      path = namespace + ':' + path;
    }

    return new BlockStateMatcher1_13(path, block);
  }

  @Override
  public void setObject(Object selection2) {
    BlockSelectionAdapter1_13_2 selection = (BlockSelectionAdapter1_13_2) selection2;
    if (selection.isEnabled()) {
      BlockStateMatcher1_13 blockStateMatcher1 = this.getBlockStateMatcher1(selection.getMcWA());
      if (!this.matchesBlockStateMatcher1(blockStateMatcher1)) {
        this.supportsBlockStateMatcher1(blockStateMatcher1);
      }
    } else {
      for (int index = this.getInt() - 1; index >= 0; index += -1) {
        if (this.getBlockStateMatcher1(index).mcWA == selection.getMcWA()) {
          this.findBlockStateMatcher1(index);
        }
      }
    }

    this.tick();
  }
}
