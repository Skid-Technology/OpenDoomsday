package com.doomsdayclient.mc.block;

import com.doomsdayclient.MinecraftVersionEntryAdapter1_17;
import com.doomsdayclient.gui.component.picker.BlockPickerComponent;
import com.doomsdayclient.gui.component.picker.BlockPickerComponent1_17;
import com.doomsdayclient.json.JsonArray;
import com.doomsdayclient.mc.world.WorldChunkBlockAccess;
import com.doomsdayclient.text.NumberParser;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;
import net.minecraft.obf.MC_CLASSWD;
import net.minecraft.obf.MC_CLASSaB;

public class BlockPropertyInfo1_17 extends BlockPropertyInfo {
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
      Object blockStateMatcher1_17;
      if ((blockStateMatcher1_17 = jsonArray2.getObject(index)) != null) {
        if (blockStateMatcher1_17 instanceof JsonArray) {
          MC_CLASSaB block;
          if ((block =
                      (MC_CLASSaB)
                          WorldChunkBlockAccess.getObject2(
                              WorldChunkBlockAccess.findObject(
                                  (String)
                                      (blockStateMatcher1_17 =
                                          ((ProtectedString)
                                                  ((JsonArray) blockStateMatcher1_17).getObject(0))
                                              .readString()))))
                  == null
              || block == MC_CLASSWD.MC_FIELD$C) {
            try {
              block =
                  (MC_CLASSaB)
                      WorldChunkBlockAccess.findObject(
                          NumberParser.getInt((String) blockStateMatcher1_17));
            } catch (Exception exception) {
            }
          }

          blockStateMatcher1_17 = WorldChunkBlockAccess.lookupString(block);
          String text = WorldChunkBlockAccess.getString2(block);
          if (!StringTable.STR_MINECRAFT3.checkString(text)) {
            blockStateMatcher1_17 = text + ':' + blockStateMatcher1_17;
          }

          blockStateMatcher1_17 = new BlockStateMatcher1_17((String) blockStateMatcher1_17, block);
          this.fastArrayList2.matchesObject(blockStateMatcher1_17);
        } else if (blockStateMatcher1_17 instanceof ProtectedString) {
          MC_CLASSaB block2;
          if ((block2 =
                      (MC_CLASSaB)
                          WorldChunkBlockAccess.getObject2(
                              WorldChunkBlockAccess.findObject(
                                  (String)
                                      (blockStateMatcher1_17 =
                                          ((ProtectedString) blockStateMatcher1_17).readString()))))
                  == null
              || block2 == MC_CLASSWD.MC_FIELD$C) {
            try {
              block2 =
                  (MC_CLASSaB)
                      WorldChunkBlockAccess.findObject(
                          NumberParser.getInt((String) blockStateMatcher1_17));
            } catch (Exception exception2) {
            }
          }

          blockStateMatcher1_17 = WorldChunkBlockAccess.lookupString(block2);
          String text2 = WorldChunkBlockAccess.getString2(block2);
          if (!StringTable.STR_MINECRAFT3.checkString(text2)) {
            blockStateMatcher1_17 = text2 + ':' + blockStateMatcher1_17;
          }

          blockStateMatcher1_17 = new BlockStateMatcher1_17((String) blockStateMatcher1_17, block2);
          this.fastArrayList2.matchesObject(blockStateMatcher1_17);
        }
      }
    }
  }

  @Override
  public JsonArray getJsonArray() {
    if (this.jsonArray == null) {
      this.jsonArray = new JsonArray();

      for (int index = 0; index < this.fastArrayList2.getIndex(); index++) {
        BlockStateMatcher1_17 blockStateMatcher1_17 =
            (BlockStateMatcher1_17) this.fastArrayList2.getObject(index);
        this.jsonArray.matchesObject(new ProtectedString(blockStateMatcher1_17.string));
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
  public void applyBlockPickerCompone(BlockPickerComponent blockPickerComponent1_17) {
    FastArrayList fastArrayList3 =
        ((BlockPickerComponent1_17) blockPickerComponent1_17).getFastArrayList();

    for (int index = 0; index < fastArrayList3.getIndex(); index++) {
      ((MinecraftVersionEntryAdapter1_17) fastArrayList3.getObject(index)).setEnabled(false);
    }

    int count = 0;

    for (int index2 = this.fastArrayList2.getIndex(); count < index2; count++) {
      BlockStateMatcher1_17 blockStateMatcher1_17 =
          (BlockStateMatcher1_17) this.fastArrayList2.getObject(count);

      for (int index3 = 0; index3 < fastArrayList3.getIndex(); index3++) {
        MinecraftVersionEntryAdapter1_17 minecraftVersionEntryAdapter1_17 =
            (MinecraftVersionEntryAdapter1_17) fastArrayList3.getObject(index3);
        if (blockStateMatcher1_17.mcaB == minecraftVersionEntryAdapter1_17.getMcaB()) {
          minecraftVersionEntryAdapter1_17.setEnabled(true);
        }
      }
    }
  }

  public boolean matchesBlockStateMatcher1(BlockStateMatcher1_17 blockStateMatcher1_17) {
    return this.fastArrayList2.supportsObject(blockStateMatcher1_17);
  }

  public boolean supportsBlockStateMatcher1(BlockStateMatcher1_17 blockStateMatcher1_17) {
    this.fastArrayList2.matchesObject(blockStateMatcher1_17);
    this.setBlockStateMatcher1(blockStateMatcher1_17);
    return true;
  }

  public int getInt() {
    return this.fastArrayList2.getIndex();
  }

  public BlockStateMatcher1_17 getBlockStateMatcher1(int intValue) {
    return (BlockStateMatcher1_17) this.fastArrayList2.getObject(intValue);
  }

  public boolean matchesObject(Object target) {
    try {
      int entryCount = this.getInt();
      for (int entryIndex = 0; entryIndex < entryCount; entryIndex++) {
        if (target == this.getObject(entryIndex)) {
          return true;
        }
      }
    } catch (Throwable ignored) {
      return false;
    }
    return false;
  }

  public Object getObject(int intValue) {
    BlockStateMatcher1_17 blockStateMatcher1_17;
    return (blockStateMatcher1_17 = (BlockStateMatcher1_17) this.fastArrayList2.getObject(intValue))
            != null
        ? blockStateMatcher1_17.mcaB
        : null;
  }

  public BlockStateMatcher1_17 findBlockStateMatcher1(int intValue) {
    BlockStateMatcher1_17 blockStateMatcher1 =
        (BlockStateMatcher1_17) this.fastArrayList2.findObject(intValue);
    this.applyBlockStateMatcher1(blockStateMatcher1);
    return blockStateMatcher1;
  }

  public boolean containsBlockStateMatcher1(BlockStateMatcher1_17 blockStateMatcher1_17) {
    this.applyBlockStateMatcher1(blockStateMatcher1_17);
    return this.fastArrayList2.containsObject(blockStateMatcher1_17);
  }

  private void setBlockStateMatcher1(BlockStateMatcher1_17 blockStateMatcher1) {
    if (this.jsonArray == null) {
      this.jsonArray = new JsonArray();
    }

    this.jsonArray.matchesObject(new ProtectedString(blockStateMatcher1.string));
  }

  private void applyBlockStateMatcher1(BlockStateMatcher1_17 blockStateMatcher1_17) {
    if (this.jsonArray == null) {
      this.jsonArray = new JsonArray();
    }

    for (int index = this.jsonArray.getIndex() - 1; index >= 0; index += -1) {
      Object text;
      if ((text = this.jsonArray.getObject(index)) instanceof ProtectedString
          && ((ProtectedString) text).checkString(blockStateMatcher1_17.string)) {
        this.jsonArray.findObject(index);
      }
    }
  }

  public BlockStateMatcher1_17 getBlockStateMatcher1(Object block) {
    String text = WorldChunkBlockAccess.lookupString(block);
    String text2 = WorldChunkBlockAccess.getString2(block);
    if (!StringTable.STR_MINECRAFT3.checkString(text2)) {
      text = text2 + ':' + text;
    }

    return new BlockStateMatcher1_17(text, (MC_CLASSaB) block);
  }

  @Override
  public void setObject(Object selection2) {
    MinecraftVersionEntryAdapter1_17 selection = (MinecraftVersionEntryAdapter1_17) selection2;
    if (selection.isEnabled()) {
      BlockStateMatcher1_17 blockStateMatcher1 = this.getBlockStateMatcher1(selection.getMcaB());
      if (!this.matchesBlockStateMatcher1(blockStateMatcher1)) {
        this.supportsBlockStateMatcher1(blockStateMatcher1);
      }
    } else {
      for (int index = this.getInt() - 1; index >= 0; index += -1) {
        if (this.getBlockStateMatcher1(index).mcaB == selection.getMcaB()) {
          this.findBlockStateMatcher1(index);
        }
      }
    }

    this.tick();
  }
}
