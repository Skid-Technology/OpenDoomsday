package com.doomsdayclient.setting;

import com.doomsdayclient.exception.ClientIllegalStateException;
import com.doomsdayclient.setting.visitor.NumberSettingVisitor;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.math.MathHelper;

public class FloatSetting extends NumberSetting {
  private float x;
  private float y;
  public float z;
  public float width;
  private Float floatRef;
  private int index = -1;

  public FloatSetting(ProtectedString text) {
    super(text);
  }

  @Override
  public final void update() {
    this.x = this.y;
    this.setNumberSettingVisit(null);
  }

  public final FloatSetting append() {
    this.index = 2;
    return this;
  }

  @Override
  public final void setObject(Object object) {
    if (object != null && object instanceof Number) {
      this.x = ((Number) object).floatValue();
      super.enabled = true;
      this.setNumberSettingVisit(null);
    }
  }

  public final FloatSetting appendFloat(float y2) {
    this.y = y2;
    if (!super.enabled) {
      this.x = y2;
    }

    return this;
  }

  public final void applyFloat(float x2, NumberSettingVisitor numberSettingVisitor) {
    super.enabled = true;
    if (this.x != x2) {
      this.x = x2;
      this.setNumberSettingVisit(numberSettingVisitor);
    }
  }

  public final FloatSetting appendProtectedString(ProtectedString text) {
    return (FloatSetting) super.appendProtectedString(text);
  }

  public final FloatSetting appendByte(byte byteValue) {
    return (FloatSetting) super.appendByte(byteValue);
  }

  public final FloatSetting build(ModeSetting modeSetting, int... integers) {
    return (FloatSetting) super.configure(modeSetting, integers);
  }

  public final FloatSetting build(BooleanSetting booleanSetting, boolean flag) {
    return (FloatSetting) super.configure(booleanSetting, flag);
  }

  public final FloatSetting append2(ModeSetting modeSetting, int... integers) {
    return (FloatSetting) super.append(modeSetting, integers);
  }

  public final FloatSetting append2(BooleanSetting booleanSetting, boolean flag) {
    return (FloatSetting) super.append(booleanSetting, flag);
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

  public final float getX() {
    return this.x;
  }

  public final boolean isValid() {
    if (super.active) {
      return (probeUtil.findInt(100) < this.x);
    } else {
      throw new ClientIllegalStateException();
    }
  }

  @Override
  public final Object getObject() {
    return this.x == this.y ? null : this.x;
  }

  public final FloatSetting withFloat(float floatRef2) {
    this.floatRef = floatRef2;
    return this;
  }

  @Override
  public final boolean isActive() {
    return (this.floatRef != null && this.floatRef == this.x);
  }

  @Override
  public final double getDouble() {
    return this.z;
  }

  @Override
  public final double readDouble() {
    return this.width;
  }

  @Override
  public final double buildDouble() {
    return this.index >= 0 ? NumberSetting.createDouble(this.x, this.index) : this.x;
  }

  @Override
  public final void applyDouble(double floatValue, NumberSettingVisitor numberSettingVisitor) {
    if (MathHelper.getDouble2(this.x - floatValue) > 1.0E-7) {
      this.applyFloat((float) floatValue, numberSettingVisitor);
    }
  }

  @Override
  public final Setting withProtectedString(ProtectedString protectedString22) {
    super.protectedString2 = protectedString22;
    return this;
  }
}
