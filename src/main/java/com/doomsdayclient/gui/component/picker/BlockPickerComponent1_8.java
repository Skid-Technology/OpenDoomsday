package com.doomsdayclient.gui.component.picker;

import com.doomsdayclient.gui.render.UiItemRenderer;
import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.render.UiRenderHelperEntry;
import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.mc.block.BlockSelectionLegacyEntry;
import com.doomsdayclient.text.IdentifierParser;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.math.MathHelper;
import java.util.Collection;
import java.util.Iterator;
import net.minecraft.obf.MC_CLASS8A;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSDB;
import net.minecraft.obf.MC_CLASSRB;
import net.minecraft.obf.MC_CLASSaA;

public class BlockPickerComponent1_8 extends BlockPickerComponent {
  public boolean loaded;
  public FastArrayList fastArrayList = new FastArrayList();
  public float progress;
  public float opacity;
  public float lineWidth = 1.25F;
  public final float minValue = 16.0F;
  public float maxValue = 1.0F;
  public int index18 = -1;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public ProtectedCharSequence protectedCharSequence2;
  public String string;
  private int index19;
  private int index20;
  public boolean ready;

  public BlockPickerComponent1_8() {}

  public BlockPickerComponent1_8(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.applyProtectedCharSeque(null);
    this.updateFloat(floatValue, floatValue2, floatValue3, floatValue4);
    this.refresh();
  }

  public void setFloat9(float maxValue2) {
    this.maxValue = maxValue2;
    this.refresh();
  }

  public float getMaxValue() {
    return this.maxValue;
  }

  public void setFloat10(float lineWidth2) {
    this.lineWidth = lineWidth2;
    this.refresh();
  }

  public float getLineWidth() {
    return this.lineWidth;
  }

  @Override
  public FastArrayList getFastArrayList() {
    return this.fastArrayList;
  }

  @Override
  public void applyUiRenderHelper(
      UiRenderHelper uiRenderHelper, UiRenderHelperEntry uiRenderHelperEntry) {
    this.applyUiRenderHelperEntr(uiRenderHelperEntry);
    int index32 = super.guiContainer.index3;
    int index42 = super.guiContainer.index4;
    int index122 = super.guiContainer.index5;
    int index62 = super.guiContainer.index6;
    uiRenderHelper.applyInt(index32, index42, index122, index62);
    int index112 = super.index11;
    index122 = super.index12;
    int index92 = super.index9;
    int index72 = super.index7;
    int intValue = MathHelper.getInt(super.factor * uiRenderHelper.x);
    float quotient = (float) (index92 - index72) / (super.button - super.color);

    for (int index21 = 0; index21 < this.fastArrayList.getIndex(); index21++) {
      BlockSelectionLegacyEntry blockSelectionLegacyEntry;
      if ((blockSelectionLegacyEntry =
              (BlockSelectionLegacyEntry) this.fastArrayList.getObject(index21))
          .enabled) {
        int intValue2;
        int intValue3;
        int intValue4;
        int intValue5;
        if (quotient != 1.0F) {
          intValue2 = MathHelper.getInt(index112 + blockSelectionLegacyEntry.index * quotient);
          intValue3 = MathHelper.getInt(index122 + blockSelectionLegacyEntry.count * quotient);
          intValue4 = MathHelper.getInt(index112 + blockSelectionLegacyEntry.size * quotient);
          intValue5 = MathHelper.getInt(index122 + blockSelectionLegacyEntry.length * quotient);
        } else {
          intValue2 = index112 + blockSelectionLegacyEntry.index;
          intValue3 = index122 + blockSelectionLegacyEntry.count;
          intValue4 = index112 + blockSelectionLegacyEntry.size;
          intValue5 = index122 + blockSelectionLegacyEntry.length;
        }

        if (intValue == 0) {
          uiRenderHelper.applyInt(
              intValue2, intValue3, intValue4, intValue5, super.clickGuiTheme2.getInt7());
        } else {
          uiRenderHelper.applyInt(
              intValue2, intValue3, intValue4, intValue5, intValue, super.clickGuiTheme2.getInt7());
        }
      }

      if (index21 == this.index18) {
        int intValue6;
        int intValue7;
        int intValue8;
        int intValue9;
        if (quotient != 1.0F) {
          intValue6 = MathHelper.getInt(index112 + blockSelectionLegacyEntry.index * quotient);
          intValue7 = MathHelper.getInt(index122 + blockSelectionLegacyEntry.count * quotient);
          intValue8 = MathHelper.getInt(index112 + blockSelectionLegacyEntry.size * quotient);
          intValue9 = MathHelper.getInt(index122 + blockSelectionLegacyEntry.length * quotient);
        } else {
          intValue6 = index112 + blockSelectionLegacyEntry.index;
          intValue7 = index122 + blockSelectionLegacyEntry.count;
          intValue8 = index112 + blockSelectionLegacyEntry.size;
          intValue9 = index122 + blockSelectionLegacyEntry.length;
        }

        if (intValue == 0) {
          uiRenderHelper.applyInt(
              intValue6, intValue7, intValue8, intValue9, super.clickGuiTheme3.getInt7());
        } else {
          uiRenderHelper.applyInt(
              intValue6, intValue7, intValue8, intValue9, intValue, super.clickGuiTheme3.getInt7());
        }
      }
    }

    if (this.index18 != -1) {
      int progress2 = (int) this.progress;
      super.guiActionListener.applyProtectedString(
          ((BlockSelectionLegacyEntry) this.fastArrayList.getObject(this.index18)).protectedString,
          progress2,
          (int) this.opacity);
    }

    UiItemRenderer uiItemRenderer =
        this.readGuiActionListener().getUiItemRenderer(uiRenderHelper.x * this.lineWidth);

    for (int index22 = 0; index22 < this.fastArrayList.getIndex(); index22++) {
      BlockSelectionLegacyEntry blockSelectionLegacyEntry2 =
          (BlockSelectionLegacyEntry) this.fastArrayList.getObject(index22);
      if (quotient != 1.0F) {
        int intValue10 = MathHelper.getInt(index112 + blockSelectionLegacyEntry2.index * quotient);
        int intValue11 = MathHelper.getInt(index122 + blockSelectionLegacyEntry2.count * quotient);
        int intValue12 =
            MathHelper.getInt(
                (blockSelectionLegacyEntry2.size - blockSelectionLegacyEntry2.index) * quotient);
        intValue =
            MathHelper.getInt(
                (blockSelectionLegacyEntry2.length - blockSelectionLegacyEntry2.count) * quotient);
        if (intValue11 <= index62 && intValue11 + intValue >= index42) {
          uiRenderHelper.applyUiItemRenderer(
              uiItemRenderer,
              blockSelectionLegacyEntry2.mcaA,
              intValue10,
              intValue11,
              intValue12,
              intValue);
        }
      } else if (index122 + blockSelectionLegacyEntry2.count <= index62
          && index122 + blockSelectionLegacyEntry2.length >= index42) {
        uiRenderHelper.applyUiItemRenderer(
            uiItemRenderer,
            blockSelectionLegacyEntry2.mcaA,
            index112 + blockSelectionLegacyEntry2.index,
            index122 + blockSelectionLegacyEntry2.count);
      }
    }
  }

  @Override
  public void setUiRenderHelper(UiRenderHelper uiRenderHelper) {
    uiRenderHelper.applyInt(
        super.guiContainer.capacity,
        super.guiContainer.offset,
        super.guiContainer.delay,
        super.guiContainer.ticks);

    for (int index21 = 0; index21 < this.fastArrayList.getIndex(); index21++) {
      BlockSelectionLegacyEntry blockSelectionLegacyEntry;
      if ((blockSelectionLegacyEntry =
              (BlockSelectionLegacyEntry) this.fastArrayList.getObject(index21))
          .enabled) {
        int sum = super.mode + blockSelectionLegacyEntry.index;
        int sum2 = super.state + blockSelectionLegacyEntry.count;
        int sum3 = super.mode + blockSelectionLegacyEntry.size;
        int sum4 = super.state + blockSelectionLegacyEntry.length;
        uiRenderHelper.applyInt(sum, sum2, sum3, sum4, super.clickGuiTheme2.getInt7());
      }

      if (index21 == this.index18) {
        int sum5 = super.mode + blockSelectionLegacyEntry.index;
        int sum6 = super.state + blockSelectionLegacyEntry.count;
        int sum7 = super.mode + blockSelectionLegacyEntry.size;
        int sum8 = super.state + blockSelectionLegacyEntry.length;
        uiRenderHelper.applyInt(sum5, sum6, sum7, sum8, super.clickGuiTheme3.getInt7());
      }
    }

    if (this.index18 != -1) {
      int progress2 = (int) this.progress;
      super.guiActionListener.applyProtectedString(
          ((BlockSelectionLegacyEntry) this.fastArrayList.getObject(this.index18)).protectedString,
          progress2,
          (int) this.opacity);
    }

    UiItemRenderer uiItemRenderer =
        this.readGuiActionListener().getUiItemRenderer(uiRenderHelper.x * this.lineWidth);

    for (int index22 = 0; index22 < this.fastArrayList.getIndex(); index22++) {
      BlockSelectionLegacyEntry blockSelectionLegacyEntry2 =
          (BlockSelectionLegacyEntry) this.fastArrayList.getObject(index22);
      if (super.state + blockSelectionLegacyEntry2.count <= super.ticks
          && super.state + blockSelectionLegacyEntry2.length >= super.offset) {
        uiRenderHelper.applyUiItemRenderer(
            uiItemRenderer,
            blockSelectionLegacyEntry2.mcaA,
            super.mode + blockSelectionLegacyEntry2.index,
            super.state + blockSelectionLegacyEntry2.count);
      }
    }
  }

  public void setLoaded(boolean loaded2) {
    this.loaded = loaded2;
  }

  public boolean isLoaded() {
    return this.loaded;
  }

  @Override
  public void setProtectedCharSeque(ProtectedCharSequence protectedCharSequence22) {
    this.applyProtectedCharSeque(protectedCharSequence22);
    this.refresh();
    this.protectedCharSequence2 = protectedCharSequence22;
  }

  @Override
  public void dispatch() {
    for (int index21 = this.fastArrayList.getIndex() - 1; index21 >= 0; index21 += -1) {
      if (!((BlockSelectionLegacyEntry) this.fastArrayList.getObject(index21)).enabled) {
        this.fastArrayList.findObject(index21);
      }
    }

    this.applyFloat9(this.progress, this.opacity);
    this.refresh();
  }

  private String getString(MC_CLASS8A block) {
    StringBuilder builder;
    (builder = new StringBuilder()).append(block);
    return builder.toString();
  }

  public boolean matchesMc8A(MC_CLASS8A block, int intValue) {
    MC_CLASSaA itemStack;
    if ((itemStack = new MC_CLASSaA(block, 1, intValue)).MC_METHODvA() == null) {
      return true;
    } else {
      return (MC_CLASS8A.MC_METHODfD(MC_CLASS8A.MC_METHODeD(itemStack.MC_METHODvA())) == 0);
    }
  }

  private void applyProtectedCharSeque(ProtectedCharSequence protectedCharSequence3) {
    this.fastArrayList.update();
    int intValue = protectedCharSequence3 != null && protectedCharSequence3.getInt() != 0 ? 0 : 1;
    Iterator iterator = MC_CLASS8A.MC_FIELDUB.MC_METHODcD();

    while (iterator.hasNext()) {
      MC_CLASS8A item;
      if ((item = (MC_CLASS8A) iterator.next()) != MC_CLASSDB.MC_FIELD2B) {
        int count2 = 0;
        MC_CLASSRB mcRB;
        if ((mcRB = this.getMcRB(item)) != null) {
          int count3 = 0;
          Iterator iterator2 = mcRB.MC_METHODxB().iterator();

          while (iterator2.hasNext()) {
            iterator2.next();
            BlockSelectionLegacyEntry blockSelectionLegacyEntry =
                new BlockSelectionLegacyEntry(
                    item, new MC_CLASSaA(item, 1, count3), 0, 0, this.matchesMc8A(item, count3));
            String text = this.getString(blockSelectionLegacyEntry);
            blockSelectionLegacyEntry.protectedString = new ProtectedString(text);
            if (intValue != 0
                || IdentifierParser.matchesProtectedString(
                    blockSelectionLegacyEntry.protectedString, protectedCharSequence3)
                || IdentifierParser.supportsString(this.getString(item), protectedCharSequence3)) {
              this.fastArrayList.matchesObject(blockSelectionLegacyEntry);
            }

            count3++;
            count2++;
            if (item == MC_CLASSDB.MC_FIELD3F && count3 > 2) {
              break;
            }
          }
        }

        MC_CLASSRB mcRB2;
        if ((mcRB2 = this.fromMc8A(item)) != null) {
          int count4 = 0;

          for (Iterator index21 = mcRB2.MC_METHODxB().iterator(); index21.hasNext(); count2++) {
            index21.next();
            BlockSelectionLegacyEntry blockSelectionLegacyEntry2 =
                new BlockSelectionLegacyEntry(
                    item, new MC_CLASSaA(item, 1, count4), 0, 0, this.matchesMc8A(item, count4));
            String text2 = this.getString(blockSelectionLegacyEntry2);
            blockSelectionLegacyEntry2.protectedString = new ProtectedString(text2);
            if (intValue != 0
                || IdentifierParser.matchesProtectedString(
                    blockSelectionLegacyEntry2.protectedString, protectedCharSequence3)
                || IdentifierParser.supportsString(this.getString(item), protectedCharSequence3)) {
              this.fastArrayList.matchesObject(blockSelectionLegacyEntry2);
            }

            count4++;
          }
        }

        MC_CLASSRB mcRB3;
        if ((mcRB3 = this.findMcRB(item)) != null) {
          int count5 = 0;

          for (Iterator index22 = mcRB3.MC_METHODxB().iterator(); index22.hasNext(); count2++) {
            index22.next();
            BlockSelectionLegacyEntry blockSelectionLegacyEntry3 =
                new BlockSelectionLegacyEntry(
                    item, new MC_CLASSaA(item, 1, count5), 0, 0, this.matchesMc8A(item, count5));
            String text3 = this.getString(blockSelectionLegacyEntry3);
            blockSelectionLegacyEntry3.protectedString = new ProtectedString(text3);
            if (intValue != 0
                || IdentifierParser.matchesProtectedString(
                    blockSelectionLegacyEntry3.protectedString, protectedCharSequence3)
                || IdentifierParser.supportsString(this.getString(item), protectedCharSequence3)) {
              this.fastArrayList.matchesObject(blockSelectionLegacyEntry3);
            }

            count5++;
          }
        }

        MC_CLASSRB iProperty;
        if ((iProperty = this.parseMcRB(item)) != null) {
          int count6 = 0;

          for (Iterator index23 = iProperty.MC_METHODxB().iterator(); index23.hasNext(); count2++) {
            index23.next();
            BlockSelectionLegacyEntry blockSelectionLegacyEntry4 =
                new BlockSelectionLegacyEntry(
                    item, new MC_CLASSaA(item, 1, count6), 0, 0, this.matchesMc8A(item, count6));
            String text4 = this.getString(blockSelectionLegacyEntry4);
            blockSelectionLegacyEntry4.protectedString = new ProtectedString(text4);
            if (intValue != 0
                || IdentifierParser.matchesProtectedString(
                    blockSelectionLegacyEntry4.protectedString, protectedCharSequence3)
                || IdentifierParser.supportsString(this.getString(item), protectedCharSequence3)) {
              this.fastArrayList.matchesObject(blockSelectionLegacyEntry4);
            }

            count6++;
          }
        }

        if ((mcRB2 = this.createMcRB(item)) != null) {
          int count7 = 0;

          for (Iterator index24 = mcRB2.MC_METHODxB().iterator(); index24.hasNext(); count2++) {
            index24.next();
            BlockSelectionLegacyEntry blockSelectionLegacyEntry5 =
                new BlockSelectionLegacyEntry(
                    item, new MC_CLASSaA(item, 1, count7), 0, 0, this.matchesMc8A(item, count7));
            String text5 = this.getString(blockSelectionLegacyEntry5);
            blockSelectionLegacyEntry5.protectedString = new ProtectedString(text5);
            if (intValue != 0
                || IdentifierParser.matchesProtectedString(
                    blockSelectionLegacyEntry5.protectedString, protectedCharSequence3)
                || IdentifierParser.supportsString(this.getString(item), protectedCharSequence3)) {
              this.fastArrayList.matchesObject(blockSelectionLegacyEntry5);
            }

            count7++;
          }
        }

        if (count2 == 0) {
          BlockSelectionLegacyEntry blockSelectionLegacyEntry6 =
              new BlockSelectionLegacyEntry(
                  item, new MC_CLASSaA(item), 0, 0, this.matchesMc8A(item, 0));
          String text6 = this.getString(blockSelectionLegacyEntry6);
          blockSelectionLegacyEntry6.protectedString = new ProtectedString(text6);
          if (intValue != 0
              || IdentifierParser.matchesProtectedString(
                  blockSelectionLegacyEntry6.protectedString, protectedCharSequence3)
              || IdentifierParser.supportsString(this.getString(item), protectedCharSequence3)) {
            this.fastArrayList.matchesObject(blockSelectionLegacyEntry6);
          }
        }
      }
    }

    super.protectedCharSequence = protectedCharSequence3;
    this.setFastArrayList(this.fastArrayList);
    this.applyFloat9(this.progress, this.opacity);
  }

  private String getString(BlockSelectionLegacyEntry blockSelectionLegacyEntry) {
    return this.createString(
        blockSelectionLegacyEntry.mcaA,
        blockSelectionLegacyEntry.mc8A,
        blockSelectionLegacyEntry.isActive());
  }

  private String createString(MC_CLASSaA itemStack, MC_CLASS8A block, boolean flag) {
    int metadata = 0;
    if (itemStack.MC_METHODvA() != null) {
      metadata = itemStack.MC_METHODXD();
    }

    if (!flag) {
      if (block == MC_CLASSDB.MC_FIELD5C) {
        return "Brown " + itemStack.MC_METHODdD() + " " + this.computeString(block, metadata);
      } else {
        return block == MC_CLASSDB.MC_FIELD6C
            ? "Red " + itemStack.MC_METHODdD() + " " + this.computeString(block, metadata)
            : itemStack.MC_METHODvA().MC_METHODgD(itemStack);
      }
    } else {
      String text = "";
      String text2;
      if ((text2 = this.computeString(block, metadata)) != null) {
        text = text2;
      }

      String text3;
      if ((text3 = this.findString(block, metadata)) != null) {
        text = text3;
      }

      String text4;
      if ((text4 = this.createString(block, metadata)) != null) {
        text = text4;
      }

      String text5;
      if ((text5 = this.readString(block, metadata)) != null) {
        text = text5;
      }

      String text6;
      if ((text6 = this.getString(block, metadata)) != null) {
        text = text6;
      }

      return this.getString(block) + " " + text;
    }
  }

  @Override
  public void update() {
    super.update();
    this.reset5();
    if (this.ready) {
      if (super.guiActionListener != null) {
        this.applyFloat9(
            (float) super.guiActionListener.getMinX(), (float) super.guiActionListener.getMinY());
        return;
      }

      this.applyFloat9(this.progress, this.opacity);
    }
  }

  public void refresh() {
    this.index19 = 0;
    this.index20 = 0;
    this.reset5();
  }

  public void reset5() {
    int index192 = super.button - super.color;
    int index202 = super.ticks - super.offset;
    String string2 = this.mcAA.MC_FIELDAA.MC_FIELD7C;
    int intValue = this.mcAA.MC_FIELDAA.MC_FIELD7C.equals(this.string) ? 0 : 1;
    if (this.index19 != index192 || this.index20 != index202 || intValue != 0) {
      int index21 = 1;
      int count2 = 1;
      int intValue2 = MathHelper.getInt(16.0F * this.lineWidth);
      if (super.guiActionListener != null) {
        intValue2 = (int) (intValue2 * super.guiActionListener.getFloat());
      }

      for (int index22 = 0; index22 < this.fastArrayList.getIndex(); index22++) {
        if (index21 + intValue2 > index192) {
          index21 = 1;
          count2 += intValue2 + 1;
        }

        BlockSelectionLegacyEntry blockSelectionLegacyEntry;
        (blockSelectionLegacyEntry =
                    (BlockSelectionLegacyEntry) this.fastArrayList.getObject(index22))
                .index =
            index21;
        blockSelectionLegacyEntry.count = count2;
        blockSelectionLegacyEntry.size = index21 + intValue2;
        blockSelectionLegacyEntry.length = count2 + intValue2;
        index21 += intValue2 + 1;
        if (intValue != 0) {
          blockSelectionLegacyEntry.protectedString =
              new ProtectedString(
                  this.createString(
                      blockSelectionLegacyEntry.mcaA,
                      blockSelectionLegacyEntry.mc8A,
                      blockSelectionLegacyEntry.active));
        }
      }

      int intValue3;
      float floatValue = intValue3 = count2 + intValue2 + 1;
      float floatValue2;
      if ((floatValue2 = intValue3) < index202 && super.running) {
        floatValue2 = index202;
      }

      if (super.guiActionListener != null) {
        floatValue /= super.guiActionListener.getFloat();
        floatValue2 /= super.guiActionListener.getFloat();
      }

      this.string = string2;
      this.index20 = index202;
      this.index19 = index192;
      this.applyFloat7(floatValue, floatValue2);
    }
  }

  private void applyFloat9(float floatValue, float floatValue2) {
    this.index18 = -1;
    if (super.guiContainer != null) {
      for (int index182 = 0; index182 < this.fastArrayList.getIndex(); index182++) {
        BlockSelectionLegacyEntry blockSelectionLegacyEntry =
            (BlockSelectionLegacyEntry) this.fastArrayList.getObject(index182);
        float sum = super.mode + blockSelectionLegacyEntry.index;
        float sum2 = super.state + blockSelectionLegacyEntry.count;
        float sum3 = super.mode + blockSelectionLegacyEntry.size;
        float sum4 = super.state + blockSelectionLegacyEntry.length;
        if ((floatValue >= computeFloat(super.guiContainer.capacity, sum)
                    && floatValue <= findFloat(super.guiContainer.delay, sum3)
                    && floatValue2 >= computeFloat(super.guiContainer.offset, sum2)
                    && floatValue2 <= findFloat(super.guiContainer.ticks, sum4)
                ? 1
                : 0)
            != 0) {
          this.index18 = index182;
          return;
        }
      }
    }
  }

  @Override
  public void applyFloat(float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {
    if (this.index18 >= 0) {
      BlockSelectionLegacyEntry blockEntryResolver2 =
          (BlockSelectionLegacyEntry) this.fastArrayList.getObject(this.index18);
      if (keyNameRegistry == KeyCode.keyNameRegistry33) {
        blockEntryResolver2.enabled = !(blockEntryResolver2.enabled);
        if (super.blockPickerComponentAdapte != null) {
          super.blockPickerComponentAdapte.applyBlockPickerCompone(this, blockEntryResolver2);
          return;
        }
      } else {
        if (super.blockEntryResolver == blockEntryResolver2) {
          super.blockEntryResolver = null;
        } else {
          super.blockEntryResolver = blockEntryResolver2;
        }

        if (super.blockPickerComponentEntry != null) {
          super.blockPickerComponentEntry.setBlockEntryResolver(blockEntryResolver2);
        }

        if (super.blockPickerComponentAdapte != null) {
          super.blockPickerComponentAdapte.updateBlockPickerCompone(this, blockEntryResolver2);
        }
      }
    }
  }

  @Override
  public void dispatch(float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {
    super.dispatch(floatValue, floatValue2, keyNameRegistry);
  }

  @Override
  public void applyFloat(float progress2, float opacity2) {
    this.applyFloat9(progress2, opacity2);
    this.progress = progress2;
    this.opacity = opacity2;
    this.ready = true;
  }

  @Override
  public void applyFloat(float progress2, float opacity2, float floatValue, float floatValue2) {
    if (this.ready) {
      this.applyFloat9(progress2, opacity2);
      this.progress = progress2;
      this.opacity = opacity2;
    }
  }

  @Override
  public void applyFloat(float progress2, float opacity2, int intValue) {
    if (this.ready) {
      this.applyFloat9(progress2, opacity2);
      this.progress = progress2;
      this.opacity = opacity2;
    }
  }

  public MC_CLASSRB getMcRB(MC_CLASS8A block) {
    Iterator iterator = block.MC_METHODuB().MC_METHODvB().iterator();

    while (iterator.hasNext()) {
      MC_CLASSRB mcRB;
      if ((mcRB = (MC_CLASSRB) iterator.next()).MC_METHODwB().equals("variant")) {
        return mcRB;
      }
    }

    return null;
  }

  public MC_CLASSRB findMcRB(MC_CLASS8A block) {
    Iterator iterator = block.MC_METHODuB().MC_METHODvB().iterator();

    while (iterator.hasNext()) {
      MC_CLASSRB mcRB;
      if ((mcRB = (MC_CLASSRB) iterator.next()).MC_METHODwB().equals("type")) {
        return mcRB;
      }
    }

    return null;
  }

  public MC_CLASSRB fromMc8A(MC_CLASS8A block) {
    Iterator iterator = block.MC_METHODuB().MC_METHODvB().iterator();

    while (iterator.hasNext()) {
      MC_CLASSRB item;
      if ((item = (MC_CLASSRB) iterator.next()).MC_METHODwB().equals("color")) {
        return item;
      }
    }

    return null;
  }

  public MC_CLASSRB parseMcRB(MC_CLASS8A block) {
    Iterator iterator = block.MC_METHODuB().MC_METHODvB().iterator();

    while (iterator.hasNext()) {
      MC_CLASSRB item;
      if ((item = (MC_CLASSRB) iterator.next()).MC_METHODwB().equals("damage")) {
        return item;
      }
    }

    return null;
  }

  public MC_CLASSRB createMcRB(MC_CLASS8A block) {
    Iterator iterator = block.MC_METHODuB().MC_METHODvB().iterator();

    while (iterator.hasNext()) {
      MC_CLASSRB mcRB;
      if ((mcRB = (MC_CLASSRB) iterator.next()).MC_METHODwB().equals("legacy_data")) {
        return mcRB;
      }
    }

    return null;
  }

  public String createString(MC_CLASS8A block, int intValue) {
    MC_CLASSRB iProperty;
    if ((iProperty = this.fromMc8A(block)) != null) {
      Collection allowedValues = iProperty.MC_METHODxB();
      int count2 = 0;

      for (Object value : allowedValues) {
        if (count2 == intValue) {
          return value.toString();
        }

        count2++;
      }
    }

    return null;
  }

  public String computeString(MC_CLASS8A block, int intValue) {
    MC_CLASSRB mcRB;
    if ((mcRB = this.getMcRB(block)) != null) {
      Collection allowedValues = mcRB.MC_METHODxB();
      int count2 = 0;

      for (Object value : allowedValues) {
        if (count2 == intValue) {
          return value.toString();
        }

        count2++;
      }
    }

    return null;
  }

  public String findString(MC_CLASS8A block, int intValue) {
    MC_CLASSRB mcRB;
    if ((mcRB = this.findMcRB(block)) != null) {
      Collection allowedValues = mcRB.MC_METHODxB();
      int count2 = 0;

      for (Object value : allowedValues) {
        if (count2 == intValue) {
          return value.toString();
        }

        count2++;
      }
    }

    return null;
  }

  public String readString(MC_CLASS8A block, int intValue) {
    MC_CLASSRB iProperty;
    if ((iProperty = this.parseMcRB(block)) != null) {
      Collection allowedValues = iProperty.MC_METHODxB();
      int count2 = 0;

      for (Object value : allowedValues) {
        if (count2 == intValue) {
          return value.toString();
        }

        count2++;
      }
    }

    return null;
  }

  public String getString(MC_CLASS8A block, int intValue) {
    String[] texts =
        new String[] {
          "empty",
          "rose",
          "dandelion",
          "oak_sapling",
          "spruce_sapling",
          "birch_sapling",
          "jungle_sapling",
          "mushroom_red",
          "mushroom_brown",
          "cactus",
          "dead_bush",
          "fern",
          "acacia_sapling",
          "dark_oak_sapling"
        };
    MC_CLASSRB mcRB;
    if ((mcRB = this.createMcRB(block)) != null) {
      Collection allowedValues = mcRB.MC_METHODxB();
      int textIndex = 0;

      for (Object value : allowedValues) {
        if (textIndex == intValue) {
          if (textIndex < texts.length) {
            return texts[textIndex];
          }

          return value.toString();
        }

        textIndex++;
      }
    }

    return null;
  }

  @Override
  public void execute() {
    this.index18 = -1;
  }

  @Override
  public void a_() {
    this.index18 = -1;
  }
}
