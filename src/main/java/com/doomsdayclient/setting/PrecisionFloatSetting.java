package com.doomsdayclient.setting;

import com.doomsdayclient.gui.click.PrecisionFloatSettingAction;
import com.doomsdayclient.json.JsonArray;
import com.doomsdayclient.platform.probe.ProbeUtil;
import com.doomsdayclient.setting.visitor.PrecisionFloatSettingVisitor;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.math.MathHelper;

public class PrecisionFloatSetting extends Setting {
  private static ProbeUtil probeUtil2 = new ProbeUtil();
  public boolean active;
  private float x;
  private float y;
  private float z;
  private float width;
  public float height;
  public float yaw;
  private float pitch;
  private float scale;
  private int index = 3;
  public FastArrayList fastArrayList2 = new FastArrayList(2);

  public PrecisionFloatSetting(ProtectedString text) {
    super(text);
  }

  private void setPrecisionFloatSett(PrecisionFloatSettingAction precisionFloatSett) {
    for (int index2 = 0; index2 < this.fastArrayList2.getIndex(); index2++) {
      PrecisionFloatSettingVisitor precisionFloatSettingVisitor;
      if ((precisionFloatSettingVisitor =
              (PrecisionFloatSettingVisitor) this.fastArrayList2.getObject(index2))
          != precisionFloatSett) {
        precisionFloatSettingVisitor.setPrecisionFloatSett(this);
      }
    }
  }

  @Override
  public final void update() {
    this.x = this.z;
    this.y = this.width;
    this.setPrecisionFloatSett(null);
  }

  public final void applyFloat(
      float floatValue,
      float floatValue2,
      PrecisionFloatSettingAction precisionFloatSettingAction) {
    float floatValue3 = MathHelper.createFloat(floatValue, floatValue2);
    float floatValue4 = MathHelper.computeFloat(floatValue, floatValue2);
    super.enabled = true;
    if (floatValue3 != this.x || floatValue4 != this.y) {
      this.x = MathHelper.createFloat(floatValue, floatValue2);
      this.y = MathHelper.computeFloat(floatValue, floatValue2);
      this.setPrecisionFloatSett(precisionFloatSettingAction);
    }
  }

  @Override
  public final void setObject(Object typedValue2) {
    if (typedValue2 != null) {
      if (typedValue2 instanceof JsonArray) {
        JsonArray typedValue = (JsonArray) typedValue2;
        if (typedValue.getObject(0) instanceof Number) {
          this.x = ((Number) typedValue.getObject(0)).floatValue();
        }

        if (typedValue.getObject(1) instanceof Number) {
          this.y = ((Number) typedValue.getObject(1)).floatValue();
        }

        super.enabled = true;
        this.setPrecisionFloatSett(null);
        return;
      }

      if (typedValue2 instanceof Number) {
        this.x = ((Number) typedValue2).floatValue();
        this.y = this.x;
        super.enabled = true;
        this.setPrecisionFloatSett(null);
      }
    }
  }

  public final PrecisionFloatSetting append(float z2, float width2) {
    this.z = z2;
    this.width = width2;
    if (!super.enabled) {
      this.x = z2;
      this.y = width2;
    }

    return this;
  }

  public final PrecisionFloatSetting build(ModeSetting modeSetting, int... integers) {
    return (PrecisionFloatSetting) super.configure(modeSetting, integers);
  }

  public final PrecisionFloatSetting append(BooleanSetting booleanSetting, boolean flag) {
    return (PrecisionFloatSetting) super.append(booleanSetting, flag);
  }

  public final PrecisionFloatSetting append() {
    this.index = 1;
    return this;
  }

  public final int getIndex() {
    return this.index;
  }

  public final float getX() {
    return this.x;
  }

  public final float getY() {
    return this.y;
  }

  public final PrecisionFloatSetting configure() {
    this.pitch = 5.0F;
    return this;
  }

  public final PrecisionFloatSetting appendFloat(float scale2) {
    this.scale = scale2;
    return this;
  }

  public final float getPitch() {
    return this.pitch;
  }

  public final float getScale() {
    return this.scale;
  }

  public final PrecisionFloatSetting appendProtectedString2(ProtectedString text) {
    return (PrecisionFloatSetting) super.withProtectedString(text);
  }

  public final boolean isActive() {
    return (this.x == this.y);
  }

  @Override
  public final Object getObject() {
    if (this.x == this.z && this.y == this.width) {
      return null;
    } else {
      JsonArray jsonArray;
      (jsonArray = new JsonArray()).matchesObject(this.x);
      jsonArray.matchesObject(this.y);
      return jsonArray;
    }
  }

  public final PrecisionFloatSetting build() {
    this.active = true;
    this.index = 1;
    return this;
  }

  public final float getFloat() {
    float floatValue;
    return (floatValue = this.y - this.x) <= 0.0F
        ? this.x
        : this.x + probeUtil2.getFloat() * floatValue;
  }

  @Override
  public final Setting appendByte(byte byteValue) {
    return (PrecisionFloatSetting) super.appendByte(byteValue);
  }

  @Override
  public final Setting configure(BooleanSetting booleanSetting, boolean flag) {
    return (PrecisionFloatSetting) super.configure(booleanSetting, flag);
  }

  @Override
  public final Setting configure(ModeSetting modeSetting, int... integers) {
    return this.build(modeSetting, integers);
  }

  @Override
  public final Setting withProtectedString(ProtectedString text) {
    return this.appendProtectedString2(text);
  }
}
