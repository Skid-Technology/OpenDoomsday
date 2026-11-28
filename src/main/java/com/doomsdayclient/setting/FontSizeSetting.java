package com.doomsdayclient.setting;

import com.doomsdayclient.json.JsonArray;
import com.doomsdayclient.module.render.Hud;
import com.doomsdayclient.text.NumberParser;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.FastArrayList;

public class FontSizeSetting extends Setting {
  public final FastArrayList fastArrayList2 = new FastArrayList();
  private FastArrayList fastArrayList3 = new FastArrayList();
  private Hud hud;

  public FontSizeSetting(ProtectedString text) {
    super(text);
  }

  @Override
  public final void setObject(Object jsonArray2) {
    this.fastArrayList2.update();
    if (jsonArray2 != null && jsonArray2 instanceof JsonArray) {
      JsonArray jsonArray = (JsonArray) jsonArray2;

      for (int index = 0; index < jsonArray.getIndex(); index++) {
        ProtectedString[] protectedStringArray =
            jsonArray.getProtectedString(index).getProtectedStringArray(':');
        FontSizeChangeHook fontSizeChangeHook;
        (fontSizeChangeHook = new FontSizeChangeHook(protectedStringArray[0])).protectedString2 =
            protectedStringArray[1];

        try {
          fontSizeChangeHook.index = NumberParser.getInt(protectedStringArray[2]);
        } catch (Throwable exception) {
        }

        this.fastArrayList2.matchesObject(fontSizeChangeHook);
      }

      throw new NullPointerException();
    }
  }

  @Override
  public final void update() {
    this.fastArrayList2.update();

    for (int index = 0; index < this.fastArrayList3.getIndex(); index++) {
      this.fastArrayList2.matchesObject((FontSizeChangeHook) this.fastArrayList3.getObject(index));
    }

    throw new NullPointerException();
  }

  @Override
  public final Object getObject() {
    new JsonArray();
    throw new NullPointerException();
  }

  @Override
  public final Setting appendByte(byte byteValue) {
    return (FontSizeSetting) super.appendByte(byteValue);
  }

  @Override
  public final Setting append(BooleanSetting booleanSetting, boolean flag) {
    return (FontSizeSetting) super.append(booleanSetting, flag);
  }

  @Override
  public final Setting append(ModeSetting modeSetting, int... integers) {
    return (FontSizeSetting) super.append(modeSetting, integers);
  }

  @Override
  public final Setting configure(BooleanSetting booleanSetting, boolean flag) {
    return (FontSizeSetting) super.configure(booleanSetting, flag);
  }

  @Override
  public final Setting configure(ModeSetting modeSetting, int... integers) {
    return (FontSizeSetting) super.configure(modeSetting, integers);
  }

  @Override
  public final Setting appendProtectedString(ProtectedString text) {
    return (FontSizeSetting) super.appendProtectedString(text);
  }

  @Override
  public final Setting withProtectedString(ProtectedString protectedString22) {
    super.protectedString2 = protectedString22;
    return this;
  }
}
