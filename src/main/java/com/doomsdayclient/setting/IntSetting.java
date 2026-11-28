package com.doomsdayclient.setting;

import com.doomsdayclient.gui.click.IntSettingAction;
import com.doomsdayclient.setting.visitor.IntSettingVisitor;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;

public class IntSetting extends Setting {
  private int index;
  private int count;
  public int size;
  public int length;
  private Integer integer;
  public FastArrayList fastArrayList2 = new FastArrayList(2);
  public ProtectedString protectedString4 = StringTable.STR_OFF3;

  public IntSetting(ProtectedString text) {
    super(text);
  }

  private void setIntSettingAction(IntSettingAction intSettingAction) {
    for (int index2 = 0; index2 < this.fastArrayList2.getIndex(); index2++) {
      IntSettingVisitor intSettingVisitor;
      if ((intSettingVisitor = (IntSettingVisitor) this.fastArrayList2.getObject(index2))
          != intSettingAction) {
        intSettingVisitor.setIntSetting(this);
      }
    }
  }

  @Override
  public final void update() {
    this.index = this.count;
    this.setIntSettingAction(null);
  }

  public final void applyInt(int index2, IntSettingAction intSettingAction) {
    super.enabled = true;
    if (this.index != index2) {
      this.index = index2;
      this.setIntSettingAction(intSettingAction);
    }
  }

  @Override
  public final void setObject(Object object) {
    if (object != null && object instanceof Number) {
      this.index = ((Number) object).intValue();
      super.enabled = true;
      this.setIntSettingAction(null);
    }
  }

  public final IntSetting appendInt(int count2) {
    this.count = count2;
    if (!super.enabled) {
      this.index = count2;
    }

    return this;
  }

  public final IntSetting appendProtectedString(ProtectedString text) {
    return (IntSetting) super.appendProtectedString(text);
  }

  public final IntSetting appendByte(byte byteValue) {
    return (IntSetting) super.appendByte(byteValue);
  }

  public final IntSetting build(ModeSetting modeSetting, int... integers) {
    return (IntSetting) super.configure(modeSetting, integers);
  }

  public final IntSetting build(BooleanSetting booleanSetting, boolean flag) {
    return (IntSetting) super.configure(booleanSetting, flag);
  }

  public final IntSetting append2(ModeSetting modeSetting, int... integers) {
    return (IntSetting) super.append(modeSetting, integers);
  }

  public final IntSetting append2(BooleanSetting booleanSetting, boolean flag) {
    return (IntSetting) super.append(booleanSetting, flag);
  }

  public final int getIndex() {
    return this.index;
  }

  public final IntSetting withProtectedString(ProtectedString text) {
    return (IntSetting) super.withProtectedString(text);
  }

  @Override
  public final Object getObject() {
    return this.index == this.count ? null : this.index;
  }

  public final IntSetting withInt(int integer2) {
    this.integer = integer2;
    return this;
  }

  public final boolean isActive() {
    return (this.integer != null && this.integer == this.index);
  }
}
