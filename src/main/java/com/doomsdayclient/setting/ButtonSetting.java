package com.doomsdayclient.setting;

import com.doomsdayclient.json.JsonArray;
import com.doomsdayclient.render.font.FontDescriptor;
import com.doomsdayclient.setting.visitor.FloatSettingVisitor;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.FastArrayList;

public class ButtonSetting extends Setting {
  private FontDescriptor fontDescriptor;
  private ProtectedString[] protectedStrings;
  private FontDescriptor fontDescriptor2;
  private ProtectedString[] protectedStrings2;
  private FastArrayList fastArrayList2 = new FastArrayList(2);

  public ButtonSetting(ProtectedString text) {
    super(text);
  }

  public final ButtonSetting append(FontDescriptor fontDescriptor3, ProtectedString text) {
    ProtectedString[] protectedStrings3 = new ProtectedString[] {text};
    this.fontDescriptor = fontDescriptor3;
    this.protectedStrings = protectedStrings3;
    if (!super.enabled) {
      this.fontDescriptor2 = fontDescriptor3;
      this.protectedStrings2 = protectedStrings3;
    }

    return this;
  }

  @Override
  public final void update() {
    this.fontDescriptor2 = this.fontDescriptor;
    this.protectedStrings2 = this.protectedStrings;
    ButtonSetting buttonSetting = this;

    for (int index = 0; index < buttonSetting.fastArrayList2.getIndex(); index++) {
      FloatSettingVisitor floatSettingVisitor =
          (FloatSettingVisitor) buttonSetting.fastArrayList2.getObject(index);
    }
  }

  @Override
  public final void setObject(Object settings2) {
    if (settings2 != null && settings2 instanceof JsonArray) {
      JsonArray settings = (JsonArray) settings2;
      JsonArray jsonArray = settings.appendInt(0);
      JsonArray labels = settings.appendInt(1);
      if (jsonArray != null) {
        ProtectedString text = jsonArray.getProtectedString(0);
        int intValue = jsonArray.findInt(1);
        int intValue2 = jsonArray.findInt(2);
        if (text != null && intValue >= 0 && intValue2 >= 0) {
          this.fontDescriptor2 = new FontDescriptor(text, intValue, intValue2);
        }
      }

      if (labels != null) {
        this.protectedStrings2 = new ProtectedString[labels.getIndex()];

        for (int protectedStrings2Index = 0;
            protectedStrings2Index < labels.getIndex();
            protectedStrings2Index++) {
          this.protectedStrings2[protectedStrings2Index] =
              labels.getProtectedString(protectedStrings2Index);
        }
      } else {
        this.protectedStrings2 = null;
      }

      super.enabled = true;
    }
  }

  public final ButtonSetting appendByte(byte byteValue) {
    return (ButtonSetting) super.appendByte(byteValue);
  }

  public final ButtonSetting appendProtectedString2(ProtectedString text) {
    return (ButtonSetting) super.withProtectedString(text);
  }

  public final FontDescriptor getFontDescriptor2() {
    return this.fontDescriptor2;
  }

  public final ProtectedString[] getProtectedStrings2() {
    return this.protectedStrings2;
  }

  @Override
  public final Object getObject() {
    ButtonSetting buttonSetting = this;
    JsonArray jsonArray = new JsonArray();
    JsonArray jsonArray2;
    (jsonArray2 = new JsonArray()).matchesObject(this.fontDescriptor2.protectedString);
    jsonArray2.matchesObject(this.fontDescriptor2.index);
    jsonArray2.matchesObject(this.fontDescriptor2.count);
    JsonArray jsonArray3 = new JsonArray();
    if (this.protectedStrings2 != null) {
      for (int protectedStrings2Index = 0;
          protectedStrings2Index < buttonSetting.protectedStrings2.length;
          protectedStrings2Index++) {
        jsonArray3.matchesObject(buttonSetting.protectedStrings2[protectedStrings2Index]);
      }
    }

    jsonArray.matchesObject(jsonArray2);
    jsonArray.matchesObject(jsonArray3);
    return jsonArray;
  }

  @Override
  public final Setting append(BooleanSetting booleanSetting, boolean flag) {
    return (ButtonSetting) super.append(booleanSetting, flag);
  }

  @Override
  public final Setting append(ModeSetting modeSetting, int... integers) {
    return (ButtonSetting) super.append(modeSetting, integers);
  }

  @Override
  public final Setting configure(BooleanSetting booleanSetting, boolean flag) {
    return (ButtonSetting) super.configure(booleanSetting, flag);
  }

  @Override
  public final Setting configure(ModeSetting modeSetting, int... integers) {
    return (ButtonSetting) super.configure(modeSetting, integers);
  }

  @Override
  public final Setting withProtectedString(ProtectedString text) {
    return this.appendProtectedString2(text);
  }
}
