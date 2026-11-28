package com.doomsdayclient.setting;

import com.doomsdayclient.setting.visitor.LongSettingVisitor;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.FastArrayList;

public class LongSetting extends Setting {
  private long address;
  private long handle;
  private FastArrayList fastArrayList2 = new FastArrayList(2);

  public LongSetting(ProtectedString text) {
    super(text);
  }

  private void execute() {
    for (int index = 0; index < this.fastArrayList2.getIndex(); index++) {
      LongSettingVisitor longSettingVisitor =
          (LongSettingVisitor) this.fastArrayList2.getObject(index);
    }
  }

  @Override
  public final void update() {
    this.address = this.handle;
    this.execute();
  }

  public final boolean matchesInt(int shift) {
    long longValue = 1L << shift;
    return ((this.address & longValue) == longValue);
  }

  @Override
  public final void setObject(Object object) {
    if (object != null && object instanceof Number) {
      this.address = ((Number) object).intValue();
      super.enabled = true;
      this.execute();
    }
  }

  @Override
  public final Object getObject() {
    return this.address == this.handle ? null : this.address;
  }

  @Override
  public final Setting appendByte(byte byteValue) {
    return (LongSetting) super.appendByte(byteValue);
  }

  @Override
  public final Setting append(BooleanSetting booleanSetting, boolean flag) {
    return (LongSetting) super.append(booleanSetting, flag);
  }

  @Override
  public final Setting append(ModeSetting modeSetting, int... integers) {
    return (LongSetting) super.append(modeSetting, integers);
  }

  @Override
  public final Setting configure(BooleanSetting booleanSetting, boolean flag) {
    return (LongSetting) super.configure(booleanSetting, flag);
  }

  @Override
  public final Setting configure(ModeSetting modeSetting, int... integers) {
    return (LongSetting) super.configure(modeSetting, integers);
  }

  @Override
  public final Setting appendProtectedString(ProtectedString text) {
    return (LongSetting) super.appendProtectedString(text);
  }

  @Override
  public final Setting withProtectedString(ProtectedString text) {
    return (LongSetting) super.withProtectedString(text);
  }
}
