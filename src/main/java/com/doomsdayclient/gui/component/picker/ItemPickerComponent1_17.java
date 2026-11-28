package com.doomsdayclient.gui.component.picker;

import com.doomsdayclient.MinecraftVersionEntryHandler1_17;
import com.doomsdayclient.gui.render.UiItemRenderer;
import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.render.UiRenderHelperEntry;
import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.mc.world.WorldChunkBlockAccess;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.math.MathHelper;
import net.minecraft.obf.MC_CLASS6C;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASSkH;

public class ItemPickerComponent1_17 extends ItemPickerComponent {
  public boolean loaded;
  public float factor;
  public float progress;
  public float opacity = 1.25F;
  public final float lineWidth = 16.0F;
  public float minValue = 1.0F;
  private MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();
  public FastArrayList fastArrayList = new FastArrayList();
  public FastArrayList fastArrayList2 = new FastArrayList(1);
  public String string;
  private int index18;
  private int index19;
  public boolean ready;
  public int index20 = -1;

  public ItemPickerComponent1_17() {}

  public ItemPickerComponent1_17(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.refresh();
    this.updateFloat(floatValue, floatValue2, floatValue3, floatValue4);
    this.reset5();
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
      MinecraftVersionEntryHandler1_17 minecraftVersionEntryHandler1_17;
      if ((minecraftVersionEntryHandler1_17 =
              (MinecraftVersionEntryHandler1_17) this.fastArrayList.getObject(index21))
          .enabled) {
        int intValue2;
        int intValue3;
        int intValue4;
        int intValue5;
        if (quotient != 1.0F) {
          intValue2 =
              MathHelper.getInt(index112 + minecraftVersionEntryHandler1_17.index * quotient);
          intValue3 =
              MathHelper.getInt(index122 + minecraftVersionEntryHandler1_17.count * quotient);
          intValue4 =
              MathHelper.getInt(index112 + minecraftVersionEntryHandler1_17.size * quotient);
          intValue5 =
              MathHelper.getInt(index122 + minecraftVersionEntryHandler1_17.length * quotient);
        } else {
          intValue2 = index112 + minecraftVersionEntryHandler1_17.index;
          intValue3 = index122 + minecraftVersionEntryHandler1_17.count;
          intValue4 = index112 + minecraftVersionEntryHandler1_17.size;
          intValue5 = index122 + minecraftVersionEntryHandler1_17.length;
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
          intValue6 =
              MathHelper.getInt(index112 + minecraftVersionEntryHandler1_17.index * quotient);
          intValue7 =
              MathHelper.getInt(index122 + minecraftVersionEntryHandler1_17.count * quotient);
          intValue8 =
              MathHelper.getInt(index112 + minecraftVersionEntryHandler1_17.size * quotient);
          intValue9 =
              MathHelper.getInt(index122 + minecraftVersionEntryHandler1_17.length * quotient);
        } else {
          intValue6 = index112 + minecraftVersionEntryHandler1_17.index;
          intValue7 = index122 + minecraftVersionEntryHandler1_17.count;
          intValue8 = index112 + minecraftVersionEntryHandler1_17.size;
          intValue9 = index122 + minecraftVersionEntryHandler1_17.length;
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
      int factor2 = (int) this.factor;
      super.guiActionListener.applyProtectedString(
          ((MinecraftVersionEntryHandler1_17) this.fastArrayList.getObject(this.index20))
              .protectedString,
          factor2,
          (int) this.progress);
    }

    UiItemRenderer uiItemRenderer =
        this.readGuiActionListener().getUiItemRenderer(uiRenderHelper.x * this.opacity);

    for (int index22 = 0; index22 < this.fastArrayList.getIndex(); index22++) {
      MinecraftVersionEntryHandler1_17 minecraftVersionEntryHandler1_172 =
          (MinecraftVersionEntryHandler1_17) this.fastArrayList.getObject(index22);
      if (quotient != 1.0F) {
        int intValue10 =
            MathHelper.getInt(index112 + minecraftVersionEntryHandler1_172.index * quotient);
        int intValue11 =
            MathHelper.getInt(index122 + minecraftVersionEntryHandler1_172.count * quotient);
        int intValue12 =
            MathHelper.getInt(
                (minecraftVersionEntryHandler1_172.size - minecraftVersionEntryHandler1_172.index)
                    * quotient);
        intValue =
            MathHelper.getInt(
                (minecraftVersionEntryHandler1_172.length - minecraftVersionEntryHandler1_172.count)
                    * quotient);
        if (intValue11 <= index62 && intValue11 + intValue >= index42) {
          uiRenderHelper.applyUiItemRenderer(
              uiItemRenderer,
              minecraftVersionEntryHandler1_172.getMc_A(),
              intValue10,
              intValue11,
              intValue12,
              intValue);
        }
      } else if (index122 + minecraftVersionEntryHandler1_172.count <= index62
          && index122 + minecraftVersionEntryHandler1_172.length >= index42) {
        uiRenderHelper.applyUiItemRenderer(
            uiItemRenderer,
            minecraftVersionEntryHandler1_172.getMc_A(),
            index112 + minecraftVersionEntryHandler1_172.index,
            index122 + minecraftVersionEntryHandler1_172.count);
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
      MinecraftVersionEntryHandler1_17 minecraftVersionEntryHandler1_17;
      if ((minecraftVersionEntryHandler1_17 =
              (MinecraftVersionEntryHandler1_17) this.fastArrayList.getObject(index21))
          .enabled) {
        int sum = super.mode + minecraftVersionEntryHandler1_17.index;
        int sum2 = super.state + minecraftVersionEntryHandler1_17.count;
        int sum3 = super.mode + minecraftVersionEntryHandler1_17.size;
        int sum4 = super.state + minecraftVersionEntryHandler1_17.length;
        uiRenderHelper.applyInt(sum, sum2, sum3, sum4, super.clickGuiTheme2.getInt7());
      }

      if (index21 == this.index20) {
        int sum5 = super.mode + minecraftVersionEntryHandler1_17.index;
        int sum6 = super.state + minecraftVersionEntryHandler1_17.count;
        int sum7 = super.mode + minecraftVersionEntryHandler1_17.size;
        int sum8 = super.state + minecraftVersionEntryHandler1_17.length;
        uiRenderHelper.applyInt(sum5, sum6, sum7, sum8, super.clickGuiTheme3.getInt7());
      }
    }

    if (this.index20 != -1) {
      int factor2 = (int) this.factor;
      super.guiActionListener.applyProtectedString(
          ((MinecraftVersionEntryHandler1_17) this.fastArrayList.getObject(this.index20))
              .protectedString,
          factor2,
          (int) this.progress);
    }

    UiItemRenderer uiItemRenderer =
        this.readGuiActionListener().getUiItemRenderer(uiRenderHelper.x * this.opacity);

    for (int index22 = 0; index22 < this.fastArrayList.getIndex(); index22++) {
      MinecraftVersionEntryHandler1_17 minecraftVersionEntryHandler1_172 =
          (MinecraftVersionEntryHandler1_17) this.fastArrayList.getObject(index22);
      if (super.state + minecraftVersionEntryHandler1_172.count <= super.ticks
          && super.state + minecraftVersionEntryHandler1_172.length >= super.offset) {
        uiRenderHelper.applyUiItemRenderer(
            uiItemRenderer,
            minecraftVersionEntryHandler1_172.getMc_A(),
            super.mode + minecraftVersionEntryHandler1_172.index,
            super.state + minecraftVersionEntryHandler1_172.count);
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
  public void setEntityIconRenderer(EntityIconRenderer entityIconRenderer) {
    this.fastArrayList2.matchesObject(entityIconRenderer);
    this.refresh();
  }

  @Override
  public void execute2() {
    for (int index21 = this.fastArrayList.getIndex() - 1; index21 >= 0; index21 += -1) {
      if (!((MinecraftVersionEntryHandler1_17) this.fastArrayList.getObject(index21)).enabled) {
        this.fastArrayList.findObject(index21);
      }
    }

    this.applyFloat9(this.factor, this.progress);
    this.reset5();
  }

  private void refresh() {
    this.fastArrayList.update();

    for (Object registeredItem : (MC_CLASSkH) WorldChunkBlockAccess.buildObject()) {
      MC_CLASS6C registeredItem2 = (MC_CLASS6C) registeredItem;
      MinecraftVersionEntryHandler1_17 minecraftVersionEntryHandler1_17 =
          new MinecraftVersionEntryHandler1_17(registeredItem2, 0, 0);
      byte byteValue = 1;

      for (int index21 = 0; index21 < this.fastArrayList2.getIndex(); index21++) {
        if (!((EntityIconRenderer) this.fastArrayList2.getObject(index21))
            .matchesObject(minecraftVersionEntryHandler1_17.getMc_A())) {
          byteValue = 0;
          break;
        }
      }

      if (byteValue != 0) {
        String text = this.getString(minecraftVersionEntryHandler1_17);
        minecraftVersionEntryHandler1_17.protectedString = new ProtectedString(text);
        this.fastArrayList.matchesObject(minecraftVersionEntryHandler1_17);
      }
    }

    this.setFastArrayList(this.fastArrayList);
    this.applyFloat9(this.factor, this.progress);
  }

  private String getString(MinecraftVersionEntryHandler1_17 minecraftVersionEntryHandler1_17) {
    return this.getString(minecraftVersionEntryHandler1_17.getMc_A());
  }

  private String getString(MC_CLASS_A itemStack) {
    try {
      return itemStack.MC_METHODRC().MC_METHODYB();
    } catch (Throwable exception) {
      try {
        return itemStack.MC_METHODlB().MC_METHODkS();
      } catch (Throwable exception2) {
        try {
          return itemStack.MC_METHODlS();
        } catch (Throwable exception3) {
          return "";
        }
      }
    }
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
    this.index18 = 0;
    this.index19 = 0;
    this.reset6();
  }

  public void reset6() {
    String string2 = this.mcAA.MC_FIELDxB.MC_FIELDnE;
    int intValue = this.mcAA.MC_FIELDxB.MC_FIELDnE.equals(this.string) ? 0 : 1;
    int index182 = super.button - super.color;
    int index192 = super.ticks - super.offset;
    if (this.index18 != index182 || this.index19 != index192 || intValue != 0) {
      int index21 = 1;
      int count2 = 1;
      int intValue2 = MathHelper.getInt(16.0F * this.opacity);
      if (super.guiActionListener != null) {
        intValue2 = (int) (intValue2 * super.guiActionListener.getFloat());
      }

      int intValue3 = 0;

      for (int index22 = 0; index22 < this.fastArrayList.getIndex(); index22++) {
        if (index21 + intValue2 > index182) {
          index21 = 1;
          count2 += intValue2 + 1;
        }

        intValue3 = count2 + intValue2 + 1;
        MinecraftVersionEntryHandler1_17 minecraftVersionEntryHandler1_17;
        (minecraftVersionEntryHandler1_17 =
                    (MinecraftVersionEntryHandler1_17) this.fastArrayList.getObject(index22))
                .index =
            index21;
        minecraftVersionEntryHandler1_17.count = count2;
        minecraftVersionEntryHandler1_17.size = index21 + intValue2;
        minecraftVersionEntryHandler1_17.length = count2 + intValue2;
        index21 += intValue2 + 1;
        if (intValue != 0) {
          minecraftVersionEntryHandler1_17.protectedString =
              new ProtectedString(this.getString(minecraftVersionEntryHandler1_17.getMc_A()));
        }
      }

      float floatValue = intValue3;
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
        MinecraftVersionEntryHandler1_17 minecraftVersionEntryHandler1_17 =
            (MinecraftVersionEntryHandler1_17) this.fastArrayList.getObject(index202);
        float sum = super.mode + minecraftVersionEntryHandler1_17.index;
        float sum2 = super.state + minecraftVersionEntryHandler1_17.count;
        float sum3 = super.mode + minecraftVersionEntryHandler1_17.size;
        float sum4 = super.state + minecraftVersionEntryHandler1_17.length;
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
      MinecraftVersionEntryHandler1_17 itemEntryResolver2 =
          (MinecraftVersionEntryHandler1_17) this.fastArrayList.getObject(this.index20);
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
    if (this.ready) {
      this.applyFloat9(factor2, progress2);
      this.factor = factor2;
      this.progress = progress2;
    }
  }

  @Override
  public void applyFloat(float factor2, float progress2, int intValue) {
    if (this.ready) {
      this.applyFloat9(factor2, progress2);
      this.factor = factor2;
      this.progress = progress2;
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

  public FastArrayList getFastArrayList() {
    return this.fastArrayList;
  }
}
