package com.doomsdayclient.setting;

import com.doomsdayclient.gui.component.SliderValueFormatter;
import com.doomsdayclient.json.JsonArray;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.setting.visitor.ItemFilterSettingVisitor;
import com.doomsdayclient.setting.visitor.SettingVisitor;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.FastArrayList;

public class FloatBoundsSetting extends Setting {
  private float x;
  private float y;
  private float z;
  private float width;
  private int index;
  private int count;
  private float height;
  private float yaw;
  private float pitch;
  private int size;
  private FastArrayList fastArrayList2 = new FastArrayList(2);

  public FloatBoundsSetting(ProtectedString text) {
    super(text);
  }

  private void execute() {
    for (int index2 = 0; index2 < this.fastArrayList2.getIndex(); index2++) {
      SettingVisitor settingVisitor;
      if ((settingVisitor = (SettingVisitor) this.fastArrayList2.getObject(index2))
          instanceof ItemFilterSettingVisitor) {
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
        int index2 = ((Number) jsonArray.getObject(3)).intValue();
        super.enabled = true;
        if (y2 != this.y || z2 != this.z || width2 != this.width || index2 != this.index) {
          this.y = y2;
          this.z = z2;
          this.width = width2;
          this.index = index2;
          this.size = (index2 & 0xFF) << 24 | SliderValueFormatter.createInt(y2, z2, width2);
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
                && this.y == this.height
                && this.z == this.yaw
                && this.width == this.pitch
            ? 1
            : 0)
        != 0) {
      return null;
    } else {
      JsonArray jsonArray;
      (jsonArray = new JsonArray()).matchesObject(this.y);
      jsonArray.matchesObject(this.z);
      jsonArray.matchesObject(this.width);
      jsonArray.matchesObject(this.index);
      return jsonArray;
    }
  }

  @Override
  public final void update() {
    this.y = this.height;
    this.z = this.yaw;
    this.width = this.pitch;
    this.index = this.count;
    this.size =
        (this.index & 0xFF) << 24 | SliderValueFormatter.createInt(this.y, this.z, this.width);
    this.x = this.index / 255.0F;
    this.execute();
  }

  @Override
  public final Setting appendByte(byte byteValue) {
    return (FloatBoundsSetting) super.appendByte(byteValue);
  }

  @Override
  public final Setting append(BooleanSetting booleanSetting, boolean flag) {
    return (FloatBoundsSetting) super.append(booleanSetting, flag);
  }

  @Override
  public final Setting append(ModeSetting modeSetting, int... integers) {
    return (FloatBoundsSetting) super.append(modeSetting, integers);
  }

  @Override
  public final Setting configure(BooleanSetting booleanSetting, boolean flag) {
    return (FloatBoundsSetting) super.configure(booleanSetting, flag);
  }

  @Override
  public final Setting configure(ModeSetting modeSetting, int... integers) {
    return (FloatBoundsSetting) super.configure(modeSetting, integers);
  }

  @Override
  public final Setting appendProtectedString(ProtectedString text) {
    return (FloatBoundsSetting) super.appendProtectedString(text);
  }

  @Override
  public final Setting withProtectedString(ProtectedString text) {
    return (FloatBoundsSetting) super.withProtectedString(text);
  }
}
