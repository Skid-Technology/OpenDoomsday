package com.doomsdayclient.setting;

import com.doomsdayclient.gui.click.BooleanSettingAction;
import com.doomsdayclient.setting.visitor.BooleanSettingVisitor;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.FastArrayList;

public class BooleanSetting extends Setting {
  private boolean active;
  private boolean visible;
  public FastArrayList fastArrayList2 = new FastArrayList(2);

  public BooleanSetting(ProtectedString text) {
    super(text);
  }

  @Override
  public final void setObject(Object active2) {
    if (active2 != null && active2 instanceof Boolean) {
      this.active = (Boolean) active2;
      super.enabled = true;
      this.setBooleanSettingActi(null);
    }
  }

  @Override
  public final void update() {
    this.active = this.visible;
    this.setBooleanSettingActi(null);
  }

  private void setBooleanSettingActi(BooleanSettingAction booleanSettingActi) {
    for (int index = 0; index < this.fastArrayList2.getIndex(); index++) {
      BooleanSettingVisitor booleanSettingVisitor;
      if ((booleanSettingVisitor = (BooleanSettingVisitor) this.fastArrayList2.getObject(index))
          != booleanSettingActi) {
        booleanSettingVisitor.setBooleanSetting(this);
      }
    }
  }

  public final void applyBoolean(boolean active2, BooleanSettingAction booleanSettingAction) {
    if (this.active != active2) {
      this.active = active2;
      super.enabled = true;
      this.setBooleanSettingActi(booleanSettingAction);
    }
  }

  public final BooleanSetting appendBoolean(boolean visible2) {
    this.visible = visible2;
    if (!super.enabled) {
      this.active = visible2;
    }

    return this;
  }

  public final BooleanSetting appendProtectedString(ProtectedString text) {
    return (BooleanSetting) super.appendProtectedString(text);
  }

  public final BooleanSetting appendByte(byte byteValue) {
    return (BooleanSetting) super.appendByte(byteValue);
  }

  public final BooleanSetting build(ModeSetting modeSetting, int... integers) {
    return (BooleanSetting) super.configure(modeSetting, integers);
  }

  public final BooleanSetting build(BooleanSetting booleanSetting, boolean flag) {
    return (BooleanSetting) super.configure(booleanSetting, flag);
  }

  public final BooleanSetting append2(ModeSetting modeSetting, int... integers) {
    return (BooleanSetting) super.append(modeSetting, integers);
  }

  public final BooleanSetting append2(BooleanSetting booleanSetting, boolean flag) {
    return (BooleanSetting) super.append(booleanSetting, flag);
  }

  public final boolean isActive() {
    return this.active;
  }

  @Override
  public final Object getObject() {
    return this.active == this.visible ? null : this.active;
  }

  @Override
  public final Setting withProtectedString(ProtectedString protectedString22) {
    super.protectedString2 = protectedString22;
    return this;
  }
}
