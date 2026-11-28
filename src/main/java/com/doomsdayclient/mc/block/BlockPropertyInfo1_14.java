package com.doomsdayclient.mc.block;

import com.doomsdayclient.gui.component.picker.BlockPickerComponent;
import com.doomsdayclient.gui.component.picker.BlockPickerComponent1_14;
import com.doomsdayclient.json.JsonArray;
import com.doomsdayclient.text.NumberParser;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;
import net.minecraft.obf.MC_CLASS.A;
import net.minecraft.obf.MC_CLASS0A;
import net.minecraft.obf.MC_CLASSVB;
import net.minecraft.obf.MC_CLASSXB;

public class BlockPropertyInfo1_14 extends BlockPropertyInfo {
  public FastArrayList fastArrayList2 = new FastArrayList();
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
          A orDefault;
          if ((orDefault = (A) MC_CLASSVB.MC_FIELDOB.MC_METHOD6B(new MC_CLASSXB((String) path)))
                  == null
              || orDefault == MC_CLASS0A.MC_FIELDPB) {
            try {
              orDefault = (A) MC_CLASSVB.MC_FIELDOB.MC_METHOD7B(NumberParser.getInt((String) path));
            } catch (Exception exception) {
            }
          }

          path = MC_CLASSVB.MC_FIELDOB.MC_METHOD8B(orDefault).MC_METHOD9B();
          String namespace = MC_CLASSVB.MC_FIELDOB.MC_METHOD8B(orDefault).MC_METHODqN();
          if (!StringTable.STR_MINECRAFT3.checkString(namespace)) {
            path = namespace + ':' + path;
          }

          path = new BlockStateMatcher1_14((String) path, orDefault);
          this.fastArrayList2.matchesObject(path);
        } else if (path instanceof ProtectedString) {
          path = ((ProtectedString) path).readString();
          A orDefault2;
          if ((orDefault2 = (A) MC_CLASSVB.MC_FIELDOB.MC_METHOD6B(new MC_CLASSXB((String) path)))
                  == null
              || orDefault2 == MC_CLASS0A.MC_FIELDPB) {
            try {
              orDefault2 =
                  (A) MC_CLASSVB.MC_FIELDOB.MC_METHOD7B(NumberParser.getInt((String) path));
            } catch (Exception exception2) {
            }
          }

          path = MC_CLASSVB.MC_FIELDOB.MC_METHOD8B(orDefault2).MC_METHOD9B();
          String namespace2 = MC_CLASSVB.MC_FIELDOB.MC_METHOD8B(orDefault2).MC_METHODqN();
          if (!StringTable.STR_MINECRAFT3.checkString(namespace2)) {
            path = namespace2 + ':' + path;
          }

          path = new BlockStateMatcher1_14((String) path, orDefault2);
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
        BlockStateMatcher1_14 blockStateMatcher1_14 =
            (BlockStateMatcher1_14) this.fastArrayList2.getObject(index);
        this.jsonArray.matchesObject(new ProtectedString(blockStateMatcher1_14.string));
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
  public void applyBlockPickerCompone(BlockPickerComponent blockPickerComponent1_14) {
    FastArrayList fastArrayList3 =
        ((BlockPickerComponent1_14) blockPickerComponent1_14).getFastArrayList();

    for (int index = 0; index < fastArrayList3.getIndex(); index++) {
      ((BlockSelectionAdapter1_14) fastArrayList3.getObject(index)).setEnabled(false);
    }

    int count = 0;

    for (int index2 = this.fastArrayList2.getIndex(); count < index2; count++) {
      BlockStateMatcher1_14 blockStateMatcher1_14 =
          (BlockStateMatcher1_14) this.fastArrayList2.getObject(count);

      for (int index3 = 0; index3 < fastArrayList3.getIndex(); index3++) {
        BlockSelectionAdapter1_14 blockSelectionAdapter1_14 =
            (BlockSelectionAdapter1_14) fastArrayList3.getObject(index3);
        if (blockStateMatcher1_14.a == blockSelectionAdapter1_14.getA()) {
          blockSelectionAdapter1_14.setEnabled(true);
        }
      }
    }
  }

  public boolean matchesBlockStateMatcher1(BlockStateMatcher1_14 blockStateMatcher1_14) {
    return this.fastArrayList2.supportsObject(blockStateMatcher1_14);
  }

  public boolean supportsBlockStateMatcher1(BlockStateMatcher1_14 blockStateMatcher1_14) {
    this.fastArrayList2.matchesObject(blockStateMatcher1_14);
    this.setBlockStateMatcher1(blockStateMatcher1_14);
    return true;
  }

  public int getInt() {
    return this.fastArrayList2.getIndex();
  }

  public BlockStateMatcher1_14 getBlockStateMatcher1(int intValue) {
    return (BlockStateMatcher1_14) this.fastArrayList2.getObject(intValue);
  }

  public BlockStateMatcher1_14 findBlockStateMatcher1(int intValue) {
    BlockStateMatcher1_14 blockStateMatcher1 =
        (BlockStateMatcher1_14) this.fastArrayList2.findObject(intValue);
    this.applyBlockStateMatcher1(blockStateMatcher1);
    return blockStateMatcher1;
  }

  public boolean containsBlockStateMatcher1(BlockStateMatcher1_14 blockStateMatcher1_14) {
    this.applyBlockStateMatcher1(blockStateMatcher1_14);
    return this.fastArrayList2.containsObject(blockStateMatcher1_14);
  }

  private void setBlockStateMatcher1(BlockStateMatcher1_14 blockStateMatcher1) {
    if (this.jsonArray == null) {
      this.jsonArray = new JsonArray();
    }

    this.jsonArray.matchesObject(new ProtectedString(blockStateMatcher1.string));
  }

  private void applyBlockStateMatcher1(BlockStateMatcher1_14 blockStateMatcher1_14) {
    if (this.jsonArray == null) {
      this.jsonArray = new JsonArray();
    }

    for (int index = this.jsonArray.getIndex() - 1; index >= 0; index += -1) {
      Object text;
      if ((text = this.jsonArray.getObject(index)) instanceof ProtectedString
          && ((ProtectedString) text).checkString(blockStateMatcher1_14.string)) {
        this.jsonArray.findObject(index);
      }
    }
  }

  public BlockStateMatcher1_14 getBlockStateMatcher1(A a) {
    String path = MC_CLASSVB.MC_FIELDOB.MC_METHOD8B(a).MC_METHOD9B();
    String namespace = MC_CLASSVB.MC_FIELDOB.MC_METHOD8B(a).MC_METHODqN();
    if (!StringTable.STR_MINECRAFT3.checkString(namespace)) {
      path = namespace + ':' + path;
    }

    return new BlockStateMatcher1_14(path, a);
  }

  @Override
  public void setObject(Object selection2) {
    BlockSelectionAdapter1_14 selection = (BlockSelectionAdapter1_14) selection2;
    if (selection.isEnabled()) {
      BlockStateMatcher1_14 blockStateMatcher1 = this.getBlockStateMatcher1(selection.getA());
      if (!this.matchesBlockStateMatcher1(blockStateMatcher1)) {
        this.supportsBlockStateMatcher1(blockStateMatcher1);
      }
    } else {
      for (int index = this.getInt() - 1; index >= 0; index += -1) {
        if (this.getBlockStateMatcher1(index).a == selection.getA()) {
          this.findBlockStateMatcher1(index);
        }
      }
    }

    this.tick();
  }
}
