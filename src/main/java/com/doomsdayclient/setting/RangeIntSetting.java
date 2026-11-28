package com.doomsdayclient.setting;

import com.doomsdayclient.gui.click.RangeIntSettingAction;
import com.doomsdayclient.json.JsonArray;
import com.doomsdayclient.platform.probe.RenderSettingsInitializer;
import com.doomsdayclient.setting.visitor.RangeIntSettingVisitor;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.math.MathHelper;

public class RangeIntSetting extends Setting {
  private static RenderSettingsInitializer renderSettingsInitializer =
      new RenderSettingsInitializer();
  private int index;
  private int count;
  private int size;
  private int length;
  public int capacity;
  public int offset;
  public FastArrayList fastArrayList2 = new FastArrayList(2);

  public RangeIntSetting(ProtectedString text) {
    super(text);
  }

  private void setRangeIntSettingAct(RangeIntSettingAction rangeIntSettingAct) {
    for (int index2 = 0; index2 < this.fastArrayList2.getIndex(); index2++) {
      RangeIntSettingVisitor rangeIntSettingVisitor;
      if ((rangeIntSettingVisitor = (RangeIntSettingVisitor) this.fastArrayList2.getObject(index2))
          != rangeIntSettingAct) {
        rangeIntSettingVisitor.setRangeIntSetting(this);
      }
    }
  }

  @Override
  public final void update() {
    this.index = this.size;
    this.count = this.length;
    this.setRangeIntSettingAct(null);
  }

  public final void applyInt(
      int intValue, int intValue2, RangeIntSettingAction rangeIntSettingAction) {
    int intValue3 = MathHelper.createInt(intValue, intValue2);
    int intValue4 = MathHelper.computeInt(intValue, intValue2);
    super.enabled = true;
    if (intValue3 != this.index || intValue4 != this.count) {
      this.index = MathHelper.createInt(intValue, intValue2);
      this.count = MathHelper.computeInt(intValue, intValue2);
      this.setRangeIntSettingAct(rangeIntSettingAction);
    }
  }

  @Override
  public final void setObject(Object typedValue2) {
    if (typedValue2 != null) {
      if (typedValue2 instanceof JsonArray) {
        JsonArray typedValue = (JsonArray) typedValue2;
        if (typedValue.getObject(0) instanceof Number) {
          this.index = ((Number) typedValue.getObject(0)).intValue();
        }

        if (typedValue.getObject(1) instanceof Number) {
          this.count = ((Number) typedValue.getObject(1)).intValue();
        }

        super.enabled = true;
        this.setRangeIntSettingAct(null);
        return;
      }

      if (typedValue2 instanceof Number) {
        this.index = ((Number) typedValue2).intValue();
        this.count = this.index;
        super.enabled = true;
        this.setRangeIntSettingAct(null);
      }
    }
  }

  public final RangeIntSetting append(int size2, int length2) {
    this.size = size2;
    this.length = length2;
    if (!super.enabled) {
      this.index = size2;
      this.count = length2;
    }

    return this;
  }

  public final RangeIntSetting appendProtectedString(ProtectedString text) {
    return (RangeIntSetting) super.appendProtectedString(text);
  }

  public final RangeIntSetting appendByte(byte byteValue) {
    return (RangeIntSetting) super.appendByte(byteValue);
  }

  public final RangeIntSetting build(ModeSetting modeSetting, int... integers) {
    return (RangeIntSetting) super.configure(modeSetting, integers);
  }

  public final RangeIntSetting build(BooleanSetting booleanSetting, boolean flag) {
    return (RangeIntSetting) super.configure(booleanSetting, flag);
  }

  public final int getInt() {
    return (this.count + this.index) / 2;
  }

  public final int getIndex() {
    return this.index;
  }

  public final int getCount() {
    return this.count;
  }

  public final RangeIntSetting withProtectedString(ProtectedString text) {
    return (RangeIntSetting) super.withProtectedString(text);
  }

  public final boolean isActive() {
    return (this.index == this.count);
  }

  public final boolean isValid() {
    if (this.index == this.count) {
      return (this.index == 0);
    } else {
      return false;
    }
  }

  @Override
  public final Object getObject() {
    if (this.index == this.size && this.count == this.length) {
      return null;
    } else {
      JsonArray jsonArray;
      (jsonArray = new JsonArray()).matchesObject(this.index);
      jsonArray.matchesObject(this.count);
      return jsonArray;
    }
  }

  public final int readInt() {
    int intValue;
    return (intValue = this.count - this.index) <= 0
        ? this.index
        : this.index + renderSettingsInitializer.findInt(intValue + 1);
  }

  public final float getFloat() {
    return (this.count + this.index) / 2;
  }

  @Override
  public final Setting configure(BooleanSetting booleanSetting, boolean flag) {
    return this.build(booleanSetting, flag);
  }

  @Override
  public final Setting configure(ModeSetting modeSetting, int... integers) {
    return this.build(modeSetting, integers);
  }
}
