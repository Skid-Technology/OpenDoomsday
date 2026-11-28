package com.doomsdayclient.gui.component.picker;

import com.doomsdayclient.gui.render.UiItemRenderer;
import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.render.UiRenderHelperEntry;
import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.mc.block.BlockSelectionAdapter1_14;
import com.doomsdayclient.text.IdentifierParser;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.math.MathHelper;
import java.util.Iterator;
import net.minecraft.obf.MC_CLASS.A;
import net.minecraft.obf.MC_CLASS0A;
import net.minecraft.obf.MC_CLASS5B;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSVB;
import net.minecraft.obf.MC_CLASSpA;

public class BlockPickerComponent1_14 extends BlockPickerComponent {
  public boolean loaded;
  public float progress;
  public float opacity;
  public float lineWidth = 1.25F;
  public final float minValue = 16.0F;
  public float maxValue = 1.0F;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public ProtectedCharSequence protectedCharSequence2;
  public FastArrayList fastArrayList = new FastArrayList();
  public String string;
  private int index18;
  private int index19;
  public boolean ready;
  public int index20 = -1;

  public BlockPickerComponent1_14() {}

  public BlockPickerComponent1_14(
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
      BlockSelectionAdapter1_14 blockSelectionAdapter1_14;
      if ((blockSelectionAdapter1_14 =
              (BlockSelectionAdapter1_14) this.fastArrayList.getObject(index21))
          .enabled) {
        int intValue2;
        int intValue3;
        int intValue4;
        int intValue5;
        if (quotient != 1.0F) {
          intValue2 = MathHelper.getInt(index112 + blockSelectionAdapter1_14.index * quotient);
          intValue3 = MathHelper.getInt(index122 + blockSelectionAdapter1_14.count * quotient);
          intValue4 = MathHelper.getInt(index112 + blockSelectionAdapter1_14.size * quotient);
          intValue5 = MathHelper.getInt(index122 + blockSelectionAdapter1_14.length * quotient);
        } else {
          intValue2 = index112 + blockSelectionAdapter1_14.index;
          intValue3 = index122 + blockSelectionAdapter1_14.count;
          intValue4 = index112 + blockSelectionAdapter1_14.size;
          intValue5 = index122 + blockSelectionAdapter1_14.length;
        }

        if (intValue == 0) {
          uiRenderHelper.applyInt(
              intValue2, intValue3, intValue4, intValue5, super.clickGuiTheme2.getInt7());
        } else {
          uiRenderHelper.applyInt(
              intValue2, intValue3, intValue4, intValue5, intValue, super.clickGuiTheme2.getInt7());
        }
      }

      if (index21 == this.index20) {
        int intValue6;
        int intValue7;
        int intValue8;
        int intValue9;
        if (quotient != 1.0F) {
          intValue6 = MathHelper.getInt(index112 + blockSelectionAdapter1_14.index * quotient);
          intValue7 = MathHelper.getInt(index122 + blockSelectionAdapter1_14.count * quotient);
          intValue8 = MathHelper.getInt(index112 + blockSelectionAdapter1_14.size * quotient);
          intValue9 = MathHelper.getInt(index122 + blockSelectionAdapter1_14.length * quotient);
        } else {
          intValue6 = index112 + blockSelectionAdapter1_14.index;
          intValue7 = index122 + blockSelectionAdapter1_14.count;
          intValue8 = index112 + blockSelectionAdapter1_14.size;
          intValue9 = index122 + blockSelectionAdapter1_14.length;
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

    if (this.index20 != -1) {
      int progress2 = (int) this.progress;
      super.guiActionListener.applyProtectedString(
          ((BlockSelectionAdapter1_14) this.fastArrayList.getObject(this.index20)).protectedString,
          progress2,
          (int) this.opacity);
    }

    UiItemRenderer uiItemRenderer =
        this.readGuiActionListener().getUiItemRenderer(uiRenderHelper.x * this.lineWidth);

    for (int index22 = 0; index22 < this.fastArrayList.getIndex(); index22++) {
      BlockSelectionAdapter1_14 blockSelectionAdapter1_142 =
          (BlockSelectionAdapter1_14) this.fastArrayList.getObject(index22);
      if (quotient != 1.0F) {
        int intValue10 = MathHelper.getInt(index112 + blockSelectionAdapter1_142.index * quotient);
        int intValue11 = MathHelper.getInt(index122 + blockSelectionAdapter1_142.count * quotient);
        int intValue12 =
            MathHelper.getInt(
                (blockSelectionAdapter1_142.size - blockSelectionAdapter1_142.index) * quotient);
        intValue =
            MathHelper.getInt(
                (blockSelectionAdapter1_142.length - blockSelectionAdapter1_142.count) * quotient);
        if (intValue11 <= index62 && intValue11 + intValue >= index42) {
          uiRenderHelper.applyUiItemRenderer(
              uiItemRenderer,
              blockSelectionAdapter1_142.mcpA,
              intValue10,
              intValue11,
              intValue12,
              intValue);
        }
      } else if (index122 + blockSelectionAdapter1_142.count <= index62
          && index122 + blockSelectionAdapter1_142.length >= index42) {
        uiRenderHelper.applyUiItemRenderer(
            uiItemRenderer,
            blockSelectionAdapter1_142.mcpA,
            index112 + blockSelectionAdapter1_142.index,
            index122 + blockSelectionAdapter1_142.count);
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
      BlockSelectionAdapter1_14 blockSelectionAdapter1_14;
      if ((blockSelectionAdapter1_14 =
              (BlockSelectionAdapter1_14) this.fastArrayList.getObject(index21))
          .enabled) {
        int sum = super.mode + blockSelectionAdapter1_14.index;
        int sum2 = super.state + blockSelectionAdapter1_14.count;
        int sum3 = super.mode + blockSelectionAdapter1_14.size;
        int sum4 = super.state + blockSelectionAdapter1_14.length;
        uiRenderHelper.applyInt(sum, sum2, sum3, sum4, super.clickGuiTheme2.getInt7());
      }

      if (index21 == this.index20) {
        int sum5 = super.mode + blockSelectionAdapter1_14.index;
        int sum6 = super.state + blockSelectionAdapter1_14.count;
        int sum7 = super.mode + blockSelectionAdapter1_14.size;
        int sum8 = super.state + blockSelectionAdapter1_14.length;
        uiRenderHelper.applyInt(sum5, sum6, sum7, sum8, super.clickGuiTheme3.getInt7());
      }
    }

    if (this.index20 != -1) {
      int progress2 = (int) this.progress;
      super.guiActionListener.applyProtectedString(
          ((BlockSelectionAdapter1_14) this.fastArrayList.getObject(this.index20)).protectedString,
          progress2,
          (int) this.opacity);
    }

    UiItemRenderer uiItemRenderer =
        this.readGuiActionListener().getUiItemRenderer(uiRenderHelper.x * this.lineWidth);

    for (int index22 = 0; index22 < this.fastArrayList.getIndex(); index22++) {
      BlockSelectionAdapter1_14 blockSelectionAdapter1_142 =
          (BlockSelectionAdapter1_14) this.fastArrayList.getObject(index22);
      if (super.state + blockSelectionAdapter1_142.count <= super.ticks
          && super.state + blockSelectionAdapter1_142.length >= super.offset) {
        uiRenderHelper.applyUiItemRenderer(
            uiItemRenderer,
            blockSelectionAdapter1_142.mcpA,
            super.mode + blockSelectionAdapter1_142.index,
            super.state + blockSelectionAdapter1_142.count);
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
      if (!((BlockSelectionAdapter1_14) this.fastArrayList.getObject(index21)).enabled) {
        this.fastArrayList.findObject(index21);
      }
    }

    this.applyFloat9(this.progress, this.opacity);
    this.refresh();
  }

  private void applyProtectedCharSeque(ProtectedCharSequence protectedCharSequence3) {
    this.fastArrayList.update();
    int intValue = protectedCharSequence3 != null && protectedCharSequence3.getInt() != 0 ? 0 : 1;
    Iterator iterator = MC_CLASSVB.MC_FIELDOB.MC_METHOD$D();

    while (iterator.hasNext()) {
      A item;
      if ((item = (A) iterator.next()) != MC_CLASS0A.MC_FIELDPB) {
        BlockSelectionAdapter1_14 blockSelectionAdapter1_14 =
            new BlockSelectionAdapter1_14(item, new MC_CLASSpA(item), 0, 0);
        String text = this.getString(blockSelectionAdapter1_14);
        blockSelectionAdapter1_14.protectedString = new ProtectedString(text);
        if (intValue != 0
            || IdentifierParser.supportsString(text, protectedCharSequence3)
            || IdentifierParser.supportsString(item.MC_METHOD_D(), protectedCharSequence3)) {
          this.fastArrayList.matchesObject(blockSelectionAdapter1_14);
        }
      }
    }

    super.protectedCharSequence = protectedCharSequence3;
    this.setFastArrayList(this.fastArrayList);
    this.applyFloat9(this.progress, this.opacity);
  }

  private String getString(BlockSelectionAdapter1_14 blockSelectionAdapter1_14) {
    return this.createString(blockSelectionAdapter1_14.mcpA, blockSelectionAdapter1_14.a);
  }

  private String createString(MC_CLASSpA itemStack, A a) {
    return itemStack.MC_METHODVB() != MC_CLASS5B.MC_FIELD3C
        ? itemStack.MC_METHODAE().MC_METHODzD()
        : a.MC_METHOD_D();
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
    this.index18 = 0;
    this.index19 = 0;
    this.reset5();
  }

  public void reset5() {
    int index182 = super.button - super.color;
    int index192 = super.ticks - super.offset;
    String string2 = this.mcAA.MC_FIELDAA.MC_FIELD4C;
    int intValue = this.mcAA.MC_FIELDAA.MC_FIELD4C.equals(this.string) ? 0 : 1;
    if (this.index18 != index182 || this.index19 != index192 || intValue != 0) {
      int index21 = 1;
      int count2 = 1;
      int intValue2 = MathHelper.getInt(16.0F * this.lineWidth);
      if (super.guiActionListener != null) {
        intValue2 = (int) (intValue2 * super.guiActionListener.getFloat());
      }

      for (int index22 = 0; index22 < this.fastArrayList.getIndex(); index22++) {
        BlockSelectionAdapter1_14 blockSelectionAdapter1_14 =
            (BlockSelectionAdapter1_14) this.fastArrayList.getObject(index22);
        if (index21 + intValue2 > index182) {
          index21 = 1;
          count2 += intValue2 + 1;
        }

        blockSelectionAdapter1_14.index = index21;
        blockSelectionAdapter1_14.count = count2;
        blockSelectionAdapter1_14.size = index21 + intValue2;
        blockSelectionAdapter1_14.length = count2 + intValue2;
        index21 += intValue2 + 1;
        if (intValue != 0) {
          blockSelectionAdapter1_14.protectedString =
              new ProtectedString(
                  this.createString(blockSelectionAdapter1_14.mcpA, blockSelectionAdapter1_14.a));
        }
      }

      int intValue3;
      float floatValue = intValue3 = count2 + intValue2 + 1;
      float floatValue2;
      if ((floatValue2 = intValue3) < index192 && super.running) {
        floatValue2 = index192;
      }

      if (super.guiActionListener != null) {
        floatValue /= super.guiActionListener.getFloat();
        floatValue2 /= super.guiActionListener.getFloat();
      }

      this.string = string2;
      this.index19 = index192;
      this.index18 = index182;
      this.applyFloat7(floatValue, floatValue2);
    }
  }

  private void applyFloat9(float floatValue, float floatValue2) {
    this.index20 = -1;
    if (super.guiContainer != null) {
      for (int index202 = 0; index202 < this.fastArrayList.getIndex(); index202++) {
        BlockSelectionAdapter1_14 blockSelectionAdapter1_14 =
            (BlockSelectionAdapter1_14) this.fastArrayList.getObject(index202);
        float sum = super.mode + blockSelectionAdapter1_14.index;
        float sum2 = super.state + blockSelectionAdapter1_14.count;
        float sum3 = super.mode + blockSelectionAdapter1_14.size;
        float sum4 = super.state + blockSelectionAdapter1_14.length;
        if ((floatValue >= computeFloat(super.guiContainer.capacity, sum)
                    && floatValue <= findFloat(super.guiContainer.delay, sum3)
                    && floatValue2 >= computeFloat(super.guiContainer.offset, sum2)
                    && floatValue2 <= findFloat(super.guiContainer.ticks, sum4)
                ? 1
                : 0)
            != 0) {
          this.index20 = index202;
          return;
        }
      }
    }
  }

  @Override
  public void applyFloat(float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {
    if (this.index20 >= 0) {
      BlockSelectionAdapter1_14 blockEntryResolver2 =
          (BlockSelectionAdapter1_14) this.fastArrayList.getObject(this.index20);
      if (keyNameRegistry == KeyCode.keyNameRegistry33) {
        blockEntryResolver2.enabled = !(blockEntryResolver2.enabled);
        if (super.blockPickerComponentAdapte != null) {
          super.blockPickerComponentAdapte.applyBlockPickerCompone(this, blockEntryResolver2);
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

    super.applyFloat(floatValue, floatValue2, keyNameRegistry);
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

  @Override
  public void execute() {
    this.index20 = -1;
    this.ready = false;
  }

  @Override
  public void a_() {
    this.index20 = -1;
    this.ready = false;
  }

  @Override
  public FastArrayList getFastArrayList() {
    return this.fastArrayList;
  }
}
