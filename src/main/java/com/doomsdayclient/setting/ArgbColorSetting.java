package com.doomsdayclient.setting;

import com.doomsdayclient.json.JsonArray;
import com.doomsdayclient.json.JsonObject;
import com.doomsdayclient.text.ProtectedString;

public class ArgbColorSetting extends Setting {
  public final ColorSetting colorSetting;
  public final ColorSetting colorSetting2;
  public int index;

  public ArgbColorSetting(ProtectedString text, ProtectedString text2, ProtectedString text3) {
    super(text);
    this.colorSetting = new ColorSetting(text2);
    this.colorSetting2 = new ColorSetting(text3);
  }

  private JsonObject getJsonObject() {
    JsonObject jsonObject = new JsonObject();

    try {
      JsonArray jsonArray;
      (jsonArray = new JsonArray()).matchesObject(this.colorSetting.count);
      jsonArray.matchesObject(this.colorSetting.size);
      jsonArray.matchesObject(this.colorSetting.length);
      jsonArray.matchesObject(this.colorSetting.index);
      jsonObject.createObject(this.colorSetting.protectedString, jsonArray);
    } catch (Exception exception) {
    }

    try {
      JsonArray jsonArray2;
      (jsonArray2 = new JsonArray()).matchesObject(this.colorSetting2.count);
      jsonArray2.matchesObject(this.colorSetting2.size);
      jsonArray2.matchesObject(this.colorSetting2.length);
      jsonArray2.matchesObject(this.colorSetting2.index);
      jsonObject.createObject(this.colorSetting2.protectedString, jsonArray2);
    } catch (Exception exception2) {
    }

    return jsonObject;
  }

  @Override
  public final Object getObject() {
    return this.colorSetting.isActive() && this.colorSetting2.isActive()
        ? null
        : this.getJsonObject();
  }

  @Override
  public final void update() {
    this.colorSetting.update();
    this.colorSetting2.update();
  }

  @Override
  public final void setObject(Object jsonObject2) {
    if (jsonObject2 instanceof JsonObject) {
      JsonObject jsonObject = (JsonObject) jsonObject2;

      try {
        JsonArray jsonArray;
        int intValue =
            ((Number)
                    (jsonArray =
                            (JsonArray) jsonObject.getObject(this.colorSetting.protectedString))
                        .getObject(0))
                .intValue();
        int intValue2 = ((Number) jsonArray.getObject(1)).intValue();
        int intValue3 = ((Number) jsonArray.getObject(2)).intValue();
        int intValue4 = ((Number) jsonArray.getObject(3)).intValue();
        this.colorSetting.applyInt(intValue, intValue2, intValue3, intValue4, null);
        super.enabled = true;
      } catch (Exception exception) {
      }

      try {
        JsonArray jsonArray2;
        int intValue5 =
            ((Number)
                    (jsonArray2 =
                            (JsonArray) jsonObject.getObject(this.colorSetting2.protectedString))
                        .getObject(0))
                .intValue();
        int intValue6 = ((Number) jsonArray2.getObject(1)).intValue();
        int intValue7 = ((Number) jsonArray2.getObject(2)).intValue();
        int intValue8 = ((Number) jsonArray2.getObject(3)).intValue();
        this.colorSetting2.applyInt(intValue5, intValue6, intValue7, intValue8, null);
        super.enabled = true;
        return;
      } catch (Exception exception2) {
      }
    }
  }

  public final ArgbColorSetting append(int intValue, int intValue2, int intValue3, int intValue4) {
    this.colorSetting.append(intValue, intValue2, intValue3, intValue4);
    return this;
  }

  public final ArgbColorSetting configure(
      int intValue, int intValue2, int intValue3, int intValue4) {
    this.colorSetting2.append(intValue, intValue2, intValue3, intValue4);
    return this;
  }

  public final int getInt() {
    return this.colorSetting.getIndex();
  }

  public final int readInt() {
    return this.colorSetting.getCount();
  }

  public final int buildInt() {
    return this.colorSetting.getLength();
  }

  public final int createInt() {
    return this.colorSetting.getSize();
  }

  public final int computeInt() {
    return this.colorSetting2.getIndex();
  }

  public final int getInt2() {
    return this.colorSetting2.getCount();
  }

  public final int getInt3() {
    return this.colorSetting2.getLength();
  }

  public final int getInt4() {
    return this.colorSetting2.getSize();
  }

  public final ArgbColorSetting appendByte(byte byteValue) {
    return (ArgbColorSetting) super.appendByte(byteValue);
  }

  public final ArgbColorSetting build(BooleanSetting booleanSetting, boolean flag) {
    return (ArgbColorSetting) super.configure(booleanSetting, flag);
  }

  public final ArgbColorSetting append2(BooleanSetting booleanSetting, boolean flag) {
    return (ArgbColorSetting) super.append(booleanSetting, flag);
  }

  @Override
  public final Setting append(ModeSetting modeSetting, int... integers) {
    return (ArgbColorSetting) super.append(modeSetting, integers);
  }

  @Override
  public final Setting configure(ModeSetting modeSetting, int... integers) {
    return (ArgbColorSetting) super.configure(modeSetting, integers);
  }

  @Override
  public final Setting appendProtectedString(ProtectedString text) {
    return (ArgbColorSetting) super.appendProtectedString(text);
  }

  @Override
  public final Setting withProtectedString(ProtectedString protectedString22) {
    super.protectedString2 = protectedString22;
    return this;
  }
}
