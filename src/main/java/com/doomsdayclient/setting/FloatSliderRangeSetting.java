package com.doomsdayclient.setting;

import com.doomsdayclient.gui.component.SliderValueFormatter;
import com.doomsdayclient.json.JsonArray;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.setting.visitor.FontSettingVisitor;
import com.doomsdayclient.setting.visitor.SettingVisitor;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.FastArrayList;

public class FloatSliderRangeSetting extends Setting {
  private float x;
  public float y;
  public float z;
  public float width;
  public float height;
  private int index;
  private int count;
  private float yaw;
  private float pitch;
  private float scale;
  private float alpha;
  private int size;
  private int length;
  private FastArrayList fastArrayList2 = new FastArrayList(2);

  public FloatSliderRangeSetting(ProtectedString text) {
    super(text);
  }

  private void execute() {
    for (int index2 = 0; index2 < this.fastArrayList2.getIndex(); index2++) {
      SettingVisitor settingVisitor;
      if ((settingVisitor = (SettingVisitor) this.fastArrayList2.getObject(index2))
          instanceof FontSettingVisitor) {
        ;
      }
    }
  }

  @Override
  public final void setObject(Object jsonArray2) {
    if (jsonArray2 instanceof JsonArray) {
      JsonArray jsonArray = (JsonArray) jsonArray2;

      try {
        float y2 = ((Number) jsonArray.getObject(0)).floatValue();
        float z2 = ((Number) jsonArray.getObject(1)).floatValue();
        float width2 = ((Number) jsonArray.getObject(2)).floatValue();
        float height2 = ((Number) jsonArray.getObject(3)).floatValue();
        int index2 = ((Number) jsonArray.getObject(4)).intValue();
        super.enabled = true;
        if (y2 != this.y
            || z2 != this.z
            || width2 != this.width
            || height2 != this.height
            || index2 != this.index) {
          this.y = y2;
          this.z = z2;
          this.width = width2;
          this.height = height2;
          this.index = index2;
          this.size = (index2 & 0xFF) << 24 | SliderValueFormatter.createInt(y2, width2, height2);
          this.length = (index2 & 0xFF) << 24 | SliderValueFormatter.createInt(z2, width2, height2);
          this.x = index2 / 255.0F;
          this.execute();
        }

        return;
      } catch (Throwable exception) {
        ClientLog.applyThrowable(exception);
      }
    }
  }

  @Override
  public final Object getObject() {
    if ((this.index == this.count
                && this.y == this.yaw
                && this.z == this.pitch
                && this.width == this.scale
                && this.height == this.alpha
            ? 1
            : 0)
        != 0) {
      return null;
    } else {
      JsonArray jsonArray;
      (jsonArray = new JsonArray()).matchesObject(this.y);
      jsonArray.matchesObject(this.z);
      jsonArray.matchesObject(this.width);
      jsonArray.matchesObject(this.height);
      jsonArray.matchesObject(this.index);
      return jsonArray;
    }
  }

  @Override
  public final void update() {
    this.y = this.yaw;
    this.z = this.pitch;
    this.width = this.scale;
    this.height = this.alpha;
    this.index = this.count;
    this.size =
        (this.index & 0xFF) << 24 | SliderValueFormatter.createInt(this.y, this.width, this.height);
    this.length =
        (this.index & 0xFF) << 24 | SliderValueFormatter.createInt(this.z, this.width, this.height);
    this.x = this.index / 255.0F;
    this.execute();
  }

  @Override
  public final Setting appendByte(byte byteValue) {
    return (FloatSliderRangeSetting) super.appendByte(byteValue);
  }

  @Override
  public final Setting append(BooleanSetting booleanSetting, boolean flag) {
    return (FloatSliderRangeSetting) super.append(booleanSetting, flag);
  }

  @Override
  public final Setting append(ModeSetting modeSetting, int... integers) {
    return (FloatSliderRangeSetting) super.append(modeSetting, integers);
  }

  @Override
  public final Setting configure(BooleanSetting booleanSetting, boolean flag) {
    return (FloatSliderRangeSetting) super.configure(booleanSetting, flag);
  }

  @Override
  public final Setting configure(ModeSetting modeSetting, int... integers) {
    return (FloatSliderRangeSetting) super.configure(modeSetting, integers);
  }

  @Override
  public final Setting appendProtectedString(ProtectedString text) {
    return (FloatSliderRangeSetting) super.appendProtectedString(text);
  }

  @Override
  public final Setting withProtectedString(ProtectedString text) {
    return (FloatSliderRangeSetting) super.withProtectedString(text);
  }
}
