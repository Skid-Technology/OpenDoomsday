package com.doomsdayclient.setting;

import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.json.JsonArray;
import com.doomsdayclient.module.ModuleCategory;
import com.doomsdayclient.setting.visitor.ColorSettingVisitor;
import com.doomsdayclient.setting.visitor.SettingVisitor;
import com.doomsdayclient.text.HexCodec;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.FastArrayList;

public class ColorSetting extends Setting {
  public float x;
  public float y;
  public float z;
  public float width;
  public int index;
  public int count;
  public int size;
  public int length;
  private int capacity;
  private int offset;
  private int delay;
  private int ticks;
  public int color;
  public int height;
  public FastArrayList fastArrayList2 = new FastArrayList(2);

  public ColorSetting(ProtectedString text) {
    super(text);
  }

  public final boolean isActive() {
    return (this.index == this.capacity
        && this.count == this.offset
        && this.size == this.delay
        && this.length == this.ticks);
  }

  public void setColorSettingVisito(ColorSettingVisitor colorSettingVisito) {
    for (int index2 = 0; index2 < this.fastArrayList2.getIndex(); index2++) {
      SettingVisitor colorSettingVisitor;
      ColorSettingVisitor colorSettingVisitor2;
      if ((colorSettingVisitor = (SettingVisitor) this.fastArrayList2.getObject(index2))
              instanceof ColorSettingVisitor
          && (colorSettingVisitor2 = (ColorSettingVisitor) colorSettingVisitor)
              != colorSettingVisito) {
        colorSettingVisitor2.setColorSetting(this);
      }
    }
  }

  @Override
  public final void setObject(Object jsonArray2) {
    if (jsonArray2 instanceof JsonArray) {
      JsonArray jsonArray = (JsonArray) jsonArray2;

      try {
        int intValue = ((Number) jsonArray.getObject(0)).intValue();
        int intValue2 = ((Number) jsonArray.getObject(1)).intValue();
        int intValue3 = ((Number) jsonArray.getObject(2)).intValue();
        int intValue4 = ((Number) jsonArray.getObject(3)).intValue();
        this.applyInt(intValue, intValue2, intValue3, intValue4, null);
      } catch (Exception exception) {
        exception.printStackTrace();
      }
    } else if (jsonArray2 instanceof Integer) {
      int intValue5 = (Integer) jsonArray2;

      try {
        int intValue6 = intValue5 >>> 24;
        int intValue7 = intValue5 >> 16 & 0xFF;
        int intValue8 = intValue5 >> 8 & 0xFF;
        int intValue9 = intValue5 & 0xFF;
        this.applyInt(intValue7, intValue8, intValue9, intValue6, null);
      } catch (Exception exception2) {
        exception2.printStackTrace();
      }
    } else {
      if (jsonArray2 instanceof ProtectedString) {
        try {
          int intValue10;
          int intValue11 = (intValue10 = HexCodec.getInt((ProtectedString) jsonArray2)) >>> 24;
          int intValue12 = intValue10 >> 16 & 0xFF;
          int intValue13 = intValue10 >> 8 & 0xFF;
          intValue10 &= 255;
          this.applyInt(intValue12, intValue13, intValue10, intValue11, null);
          return;
        } catch (Exception exception3) {
          exception3.printStackTrace();
        }
      }
    }
  }

  @Override
  public final Object getObject() {
    return this.isActive()
        ? null
        : HexCodec.getProtectedString(
            this.index << 24 | this.count << 16 | this.size << 8 | this.length);
  }

  public final void setByte(byte byteValue) {
    ClickGuiTheme clickGuiTheme = ModuleCategory.getClickGuiTheme(byteValue);
    this.applyInt(
        clickGuiTheme.getInt(),
        clickGuiTheme.readInt(),
        clickGuiTheme.buildInt(),
        clickGuiTheme.createInt(),
        null);
  }

  @Override
  public final void update() {
    this.count = this.offset;
    this.size = this.delay;
    this.length = this.ticks;
    this.index = this.capacity;
    this.height =
        (this.index & 0xFF) << 24
            | (this.length & 0xFF) << 16
            | (this.size & 0xFF) << 8
            | this.count & 0xFF;
    this.x = this.index / 255.0F;
    this.y = this.count / 255.0F;
    this.z = this.size / 255.0F;
    this.width = this.length / 255.0F;
    this.setColorSettingVisito(null);
  }

  public final void applyInt(
      int count2, int size2, int length2, int index2, ColorSettingVisitor colorSettingVisitor) {
    super.enabled = true;
    if (count2 != this.count
        || size2 != this.size
        || length2 != this.length
        || index2 != this.index) {
      this.count = count2;
      this.size = size2;
      this.length = length2;
      this.index = index2;
      this.height =
          (index2 & 0xFF) << 24 | (length2 & 0xFF) << 16 | (size2 & 0xFF) << 8 | count2 & 0xFF;
      this.x = index2 / 255.0F;
      this.y = count2 / 255.0F;
      this.z = size2 / 255.0F;
      this.width = length2 / 255.0F;
      this.setColorSettingVisito(colorSettingVisitor);
    }
  }

  public final ColorSetting append(int offset2, int delay2, int ticks2, int capacity2) {
    this.offset = offset2;
    this.delay = delay2;
    this.ticks = ticks2;
    this.capacity = capacity2;
    if (!super.enabled) {
      this.count = offset2;
      this.size = delay2;
      this.length = ticks2;
      this.index = capacity2;
      this.height =
          (capacity2 & 0xFF) << 24 | (ticks2 & 0xFF) << 16 | (delay2 & 0xFF) << 8 | offset2 & 0xFF;
      this.x = capacity2 / 255.0F;
      this.y = offset2 / 255.0F;
      this.z = delay2 / 255.0F;
      this.width = ticks2 / 255.0F;
    }

    return this;
  }

  public final int getIndex() {
    return this.index;
  }

  public final int getCount() {
    return this.count;
  }

  public final int getLength() {
    return this.length;
  }

  public final int getSize() {
    return this.size;
  }

  public final ColorSetting appendByte(byte byteValue) {
    return (ColorSetting) super.appendByte(byteValue);
  }

  public final ColorSetting appendProtectedString2(ProtectedString text) {
    return (ColorSetting) super.withProtectedString(text);
  }

  public final ColorSetting build(BooleanSetting booleanSetting, boolean flag) {
    return (ColorSetting) super.configure(booleanSetting, flag);
  }

  public final ColorSetting append2(BooleanSetting booleanSetting, boolean flag) {
    return (ColorSetting) super.append(booleanSetting, flag);
  }

  @Override
  public final Setting append(ModeSetting modeSetting, int... integers) {
    return (ColorSetting) super.append(modeSetting, integers);
  }

  @Override
  public final Setting configure(ModeSetting modeSetting, int... integers) {
    return (ColorSetting) super.configure(modeSetting, integers);
  }

  @Override
  public final Setting withProtectedString(ProtectedString text) {
    return this.appendProtectedString2(text);
  }
}
