package com.doomsdayclient.gui.component.picker;

import com.doomsdayclient.gui.render.UiItemRenderer;
import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.render.UiRenderHelperEntry;
import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.mc.item.ItemEntryAdapter1_8;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.math.MathHelper;
import java.util.Iterator;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSYC;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSbA;

public class ItemPickerComponent1_8 extends ItemPickerComponent {
  public boolean loaded;
  public FastArrayList fastArrayList = new FastArrayList();
  public float factor;
  public float progress;
  public float opacity = 1.25F;
  public final float lineWidth = 16.0F;
  public float minValue = 1.0F;
  public int index18 = -1;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public FastArrayList fastArrayList2 = new FastArrayList(1);
  public int[] ints = new int[1];
  public String string;
  private int index19;
  private int index20;
  public boolean ready;

  public ItemPickerComponent1_8() {}

  public ItemPickerComponent1_8(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.refresh();
    this.updateFloat(floatValue, floatValue2, floatValue3, floatValue4);
    this.reset5();
  }

  @Override
  public void setEntityIconRenderer(EntityIconRenderer entityIconRenderer) {
    this.fastArrayList2.matchesObject(entityIconRenderer);
    this.refresh();
  }

  public void setFloat9(float minValue2) {
    this.minValue = minValue2;
    this.reset5();
  }

  public float getMinValue() {
    return this.minValue;
  }

  public void setFloat10(float opacity2) {
    this.opacity = opacity2;
    this.reset5();
  }

  public float getOpacity() {
    return this.opacity;
  }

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
    int intValue = MathHelper.getInt(super.speed * uiRenderHelper.x);
    float quotient = (float) (index92 - index72) / (super.button - super.color);

    for (int index21 = 0; index21 < this.fastArrayList.getIndex(); index21++) {
      ItemEntryAdapter1_8 itemEntryAdapter1_8;
      if ((itemEntryAdapter1_8 = (ItemEntryAdapter1_8) this.fastArrayList.getObject(index21))
          .enabled) {
        int intValue2;
        int intValue3;
        int intValue4;
        int intValue5;
        if (quotient != 1.0F) {
          intValue2 = MathHelper.getInt(index112 + itemEntryAdapter1_8.index * quotient);
          intValue3 = MathHelper.getInt(index122 + itemEntryAdapter1_8.count * quotient);
          intValue4 = MathHelper.getInt(index112 + itemEntryAdapter1_8.size * quotient);
          intValue5 = MathHelper.getInt(index122 + itemEntryAdapter1_8.length * quotient);
        } else {
          intValue2 = index112 + itemEntryAdapter1_8.index;
          intValue3 = index122 + itemEntryAdapter1_8.count;
          intValue4 = index112 + itemEntryAdapter1_8.size;
          intValue5 = index122 + itemEntryAdapter1_8.length;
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
          intValue6 = MathHelper.getInt(index112 + itemEntryAdapter1_8.index * quotient);
          intValue7 = MathHelper.getInt(index122 + itemEntryAdapter1_8.count * quotient);
          intValue8 = MathHelper.getInt(index112 + itemEntryAdapter1_8.size * quotient);
          intValue9 = MathHelper.getInt(index122 + itemEntryAdapter1_8.length * quotient);
        } else {
          intValue6 = index112 + itemEntryAdapter1_8.index;
          intValue7 = index122 + itemEntryAdapter1_8.count;
          intValue8 = index112 + itemEntryAdapter1_8.size;
          intValue9 = index122 + itemEntryAdapter1_8.length;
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
      int factor2 = (int) this.factor;
      super.guiActionListener.applyProtectedString(
          ((ItemEntryAdapter1_8) this.fastArrayList.getObject(this.index18)).protectedString,
          factor2,
          (int) this.progress);
    }

    UiItemRenderer uiItemRenderer =
        this.readGuiActionListener().getUiItemRenderer(uiRenderHelper.x * this.opacity);

    for (int index22 = 0; index22 < this.fastArrayList.getIndex(); index22++) {
      ItemEntryAdapter1_8 itemEntryAdapter1_82 =
          (ItemEntryAdapter1_8) this.fastArrayList.getObject(index22);
      if (quotient != 1.0F) {
        int intValue10 = MathHelper.getInt(index112 + itemEntryAdapter1_82.index * quotient);
        int intValue11 = MathHelper.getInt(index122 + itemEntryAdapter1_82.count * quotient);
        int intValue12 =
            MathHelper.getInt((itemEntryAdapter1_82.size - itemEntryAdapter1_82.index) * quotient);
        intValue =
            MathHelper.getInt(
                (itemEntryAdapter1_82.length - itemEntryAdapter1_82.count) * quotient);
        if (intValue11 <= index62 && intValue11 + intValue >= index42) {
          uiRenderHelper.applyUiItemRenderer(
              uiItemRenderer,
              itemEntryAdapter1_82.mcaA,
              intValue10,
              intValue11,
              intValue12,
              intValue);
        }
      } else if (index122 + itemEntryAdapter1_82.count <= index62
          && index122 + itemEntryAdapter1_82.length >= index42) {
        uiRenderHelper.applyUiItemRenderer(
            uiItemRenderer,
            itemEntryAdapter1_82.mcaA,
            index112 + itemEntryAdapter1_82.index,
            index122 + itemEntryAdapter1_82.count);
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
      ItemEntryAdapter1_8 itemEntryAdapter1_8;
      if ((itemEntryAdapter1_8 = (ItemEntryAdapter1_8) this.fastArrayList.getObject(index21))
          .enabled) {
        int sum = super.mode + itemEntryAdapter1_8.index;
        int sum2 = super.state + itemEntryAdapter1_8.count;
        int sum3 = super.mode + itemEntryAdapter1_8.size;
        int sum4 = super.state + itemEntryAdapter1_8.length;
        uiRenderHelper.applyInt(sum, sum2, sum3, sum4, super.clickGuiTheme2.getInt7());
      }

      if (index21 == this.index18) {
        int sum5 = super.mode + itemEntryAdapter1_8.index;
        int sum6 = super.state + itemEntryAdapter1_8.count;
        int sum7 = super.mode + itemEntryAdapter1_8.size;
        int sum8 = super.state + itemEntryAdapter1_8.length;
        uiRenderHelper.applyInt(sum5, sum6, sum7, sum8, super.clickGuiTheme3.getInt7());
      }
    }

    if (this.index18 != -1) {
      int factor2 = (int) this.factor;
      super.guiActionListener.applyProtectedString(
          ((ItemEntryAdapter1_8) this.fastArrayList.getObject(this.index18)).protectedString,
          factor2,
          (int) this.progress);
    }

    UiItemRenderer uiItemRenderer =
        this.readGuiActionListener().getUiItemRenderer(uiRenderHelper.x * this.opacity);

    for (int index22 = 0; index22 < this.fastArrayList.getIndex(); index22++) {
      ItemEntryAdapter1_8 itemEntryAdapter1_82 =
          (ItemEntryAdapter1_8) this.fastArrayList.getObject(index22);
      if (super.state + itemEntryAdapter1_82.count <= super.ticks
          && super.state + itemEntryAdapter1_82.length >= super.offset) {
        uiRenderHelper.applyUiItemRenderer(
            uiItemRenderer,
            itemEntryAdapter1_82.mcaA,
            super.mode + itemEntryAdapter1_82.index,
            super.state + itemEntryAdapter1_82.count);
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
  public void dispatch() {
    this.refresh();
    this.reset5();
  }

  @Override
  public void execute2() {
    for (int index21 = this.fastArrayList.getIndex() - 1; index21 >= 0; index21 += -1) {
      if (!((ItemEntryAdapter1_8) this.fastArrayList.getObject(index21)).enabled) {
        this.fastArrayList.findObject(index21);
      }
    }

    this.applyFloat9(this.factor, this.progress);
    this.reset5();
  }

  private void refresh() {
    this.fastArrayList.update();
    Iterator iterator = MC_CLASSbA.MC_FIELDZJ.MC_METHODxM();

    while (iterator.hasNext()) {
      int[] intValues;
      MC_CLASSbA item;
      if ((item = (MC_CLASSbA) iterator.next()) == MC_CLASSYC.MC_FIELDUJ) {
        intValues = new int[] {0, 1};
      } else {
        intValues = this.ints;
      }

      for (int index21 = 0; index21 < intValues.length; index21++) {
        ItemEntryAdapter1_8 itemEntryAdapter1_8 =
            new ItemEntryAdapter1_8(new MC_CLASSaA(item, 1, intValues[index21]));
        byte byteValue = 1;

        for (int index22 = 0; index22 < this.fastArrayList2.getIndex(); index22++) {
          if (!((EntityIconRenderer) this.fastArrayList2.getObject(index22))
              .matchesObject(itemEntryAdapter1_8.mcaA)) {
            byteValue = 0;
            break;
          }
        }

        if (byteValue != 0) {
          itemEntryAdapter1_8.protectedString =
              new ProtectedString(this.getString(itemEntryAdapter1_8.mcaA));
          this.fastArrayList.matchesObject(itemEntryAdapter1_8);
        }
      }
    }

    this.setFastArrayList(this.fastArrayList);
    this.applyFloat9(this.factor, this.progress);
    this.reset5();
  }

  private String getString(MC_CLASSaA itemStack) {
    return itemStack.MC_METHODdD();
  }

  @Override
  public void update() {
    super.update();
    this.reset6();
    if (this.ready) {
      if (super.guiActionListener != null) {
        this.applyFloat9(
            (float) super.guiActionListener.getMinX(), (float) super.guiActionListener.getMinY());
        return;
      }

      this.applyFloat9(this.factor, this.progress);
    }
  }

  public void reset5() {
    this.index19 = 0;
    this.index20 = 0;
    this.reset6();
  }

  public void reset6() {
    int index192 = super.button - super.color;
    int index202 = super.ticks - super.offset;
    String string2 = this.mcAA.MC_FIELDAA.MC_FIELD7C;
    int intValue = this.mcAA.MC_FIELDAA.MC_FIELD7C.equals(this.string) ? 0 : 1;
    if (this.index19 != index192 || this.index20 != index202 || intValue != 0) {
      int index21 = 1;
      int count2 = 1;
      int intValue2 = MathHelper.getInt(16.0F * this.opacity);
      if (super.guiActionListener != null) {
        intValue2 = (int) (intValue2 * super.guiActionListener.getFloat());
      }

      int intValue3 = 0;

      for (int index22 = 0; index22 < this.fastArrayList.getIndex(); index22++) {
        if (index21 + intValue2 > index192) {
          index21 = 1;
          count2 += intValue2 + 1;
        }

        intValue3 = count2 + intValue2 + 1;
        ItemEntryAdapter1_8 itemEntryAdapter1_8;
        (itemEntryAdapter1_8 = (ItemEntryAdapter1_8) this.fastArrayList.getObject(index22)).index =
            index21;
        itemEntryAdapter1_8.count = count2;
        itemEntryAdapter1_8.size = index21 + intValue2;
        itemEntryAdapter1_8.length = count2 + intValue2;
        index21 += intValue2 + 1;
        if (intValue != 0) {
          itemEntryAdapter1_8.protectedString =
              new ProtectedString(this.getString(itemEntryAdapter1_8.mcaA));
        }
      }

      float floatValue = intValue3;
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
        ItemEntryAdapter1_8 itemEntryAdapter1_8 =
            (ItemEntryAdapter1_8) this.fastArrayList.getObject(index182);
        float sum = super.mode + itemEntryAdapter1_8.index;
        float sum2 = super.state + itemEntryAdapter1_8.count;
        float sum3 = super.mode + itemEntryAdapter1_8.size;
        float sum4 = super.state + itemEntryAdapter1_8.length;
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
      ItemEntryAdapter1_8 itemEntryResolver2 =
          (ItemEntryAdapter1_8) this.fastArrayList.getObject(this.index18);
      if (keyNameRegistry == KeyCode.keyNameRegistry33) {
        itemEntryResolver2.enabled = !(itemEntryResolver2.enabled);
        if (super.pickerIconDrawer != null) {
          super.pickerIconDrawer.applyItemPickerComponen(this, itemEntryResolver2);
        }
      } else {
        if (super.itemEntryResolver == itemEntryResolver2) {
          super.itemEntryResolver = null;
        } else {
          super.itemEntryResolver = itemEntryResolver2;
        }

        if (super.itemFilterPredicateActionE != null) {
          super.itemFilterPredicateActionE.setItemEntryResolver(itemEntryResolver2);
        }

        if (super.pickerIconDrawer != null) {
          ;
        }
      }
    }

    super.applyFloat(floatValue, floatValue2, keyNameRegistry);
  }

  @Override
  public void applyFloat(float factor2, float progress2) {
    this.applyFloat9(factor2, progress2);
    this.factor = factor2;
    this.progress = progress2;
    this.ready = true;
  }

  @Override
  public void applyFloat(float factor2, float progress2, float floatValue, float floatValue2) {
    this.applyFloat9(factor2, progress2);
    this.factor = factor2;
    this.progress = progress2;
  }

  @Override
  public void applyFloat(float factor2, float progress2, int intValue) {
    this.applyFloat9(factor2, progress2);
    this.factor = factor2;
    this.progress = progress2;
  }

  @Override
  public void a_() {
    this.index18 = -1;
  }

  @Override
  public void execute() {
    this.index18 = -1;
  }
}
