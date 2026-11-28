package com.doomsdayclient.setting;

import com.doomsdayclient.setting.visitor.NumberSettingVisitor;
import com.doomsdayclient.text.ProtectedString;

public class DoubleSetting extends NumberSetting {
  private double x;
  private double y;
  public double z;
  public double minX;
  private Double doubleRef;
  private int index = -1;

  public DoubleSetting(ProtectedString text) {
    super(text);
  }

  @Override
  public final void setObject(Object object) {
    if (object != null && object instanceof Number) {
      this.x = ((Number) object).doubleValue();
      super.enabled = true;
      this.setNumberSettingVisit(null);
    }
  }

  private void setNumberSettingVisit(NumberSettingVisitor numberSettingVisit) {
    for (int index2 = 0; index2 < super.fastArrayList2.getIndex(); index2++) {
      NumberSettingVisitor numberSettingVisitor;
      if ((numberSettingVisitor = (NumberSettingVisitor) super.fastArrayList2.getObject(index2))
          != numberSettingVisit) {
        numberSettingVisitor.setNumberSetting(this);
      }
    }
  }

  @Override
  public final void update() {
    this.x = this.y;
    this.setNumberSettingVisit(null);
  }

  @Override
  public final void applyDouble(double x2, NumberSettingVisitor numberSettingVisitor) {
    super.enabled = true;
    if (this.x != x2) {
      this.x = x2;
      this.setNumberSettingVisit(numberSettingVisitor);
    }
  }

  public final DoubleSetting appendDouble(double y2) {
    this.y = y2;
    if (!super.enabled) {
      this.x = y2;
    }

    return this;
  }

  public final DoubleSetting appendByte(byte byteValue) {
    return (DoubleSetting) super.appendByte(byteValue);
  }

  public final DoubleSetting build(ModeSetting modeSetting, int... integers) {
    return (DoubleSetting) super.configure(modeSetting, integers);
  }

  public final DoubleSetting append2(ModeSetting modeSetting, int... integers) {
    return (DoubleSetting) super.append(modeSetting, integers);
  }

  public final double getX() {
    return this.x;
  }

  @Override
  public final Object getObject() {
    return this.x == this.y ? null : this.x;
  }

  public final DoubleSetting withDouble(double doubleRef2) {
    this.doubleRef = doubleRef2;
    return this;
  }

  @Override
  public final boolean isActive() {
    return (this.doubleRef != null && this.doubleRef == this.x);
  }

  @Override
  public final double getDouble() {
    return this.minX;
  }

  @Override
  public final double readDouble() {
    return this.z;
  }

  @Override
  public final double buildDouble() {
    return this.x;
  }

  @Override
  public final Setting append(BooleanSetting booleanSetting, boolean flag) {
    return (DoubleSetting) super.append(booleanSetting, flag);
  }

  @Override
  public final Setting configure(BooleanSetting booleanSetting, boolean flag) {
    return (DoubleSetting) super.configure(booleanSetting, flag);
  }

  @Override
  public final Setting appendProtectedString(ProtectedString text) {
    return (DoubleSetting) super.appendProtectedString(text);
  }

  @Override
  public final Setting withProtectedString(ProtectedString protectedString22) {
    super.protectedString2 = protectedString22;
    return this;
  }
}
