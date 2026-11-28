package com.doomsdayclient.setting;

import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.setting.visitor.DoubleSettingVisitor;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;

public final class BindSetting extends Setting {
  private KeyNameRegistry[] keyNameRegistries;
  private FastArrayList fastArrayList2 = new FastArrayList(2);

  public BindSetting(ProtectedString text) {
    super(text);
  }

  private void execute() {
    for (int index = 0; index < this.fastArrayList2.getIndex(); index++) {
      DoubleSettingVisitor doubleSettingVisitor =
          (DoubleSettingVisitor) this.fastArrayList2.getObject(index);
    }
  }

  @Override
  public final void setObject(Object typedValue2) {
    if (typedValue2 != null) {
      if (typedValue2 instanceof ProtectedString) {
        ProtectedString typedValue = (ProtectedString) typedValue2;
        if (!typedValue.checkProtectedString(StringTable.STR_NONE)) {
          ProtectedString[] protectedStringArray = typedValue.getProtectedStringArray('+');
          this.keyNameRegistries = new KeyNameRegistry[protectedStringArray.length];

          for (int protectedStringIndex = 0;
              protectedStringIndex < protectedStringArray.length;
              protectedStringIndex++) {
            KeyNameRegistry keyNameRegistry =
                KeyCode.getKeyNameRegistry(protectedStringArray[protectedStringIndex]);
            this.keyNameRegistries[protectedStringIndex] = keyNameRegistry;
          }

          this.execute();
          return;
        }
      } else {
        String text = typedValue2.toString();
        if (!StringTable.STR_NONE.containsString(text)) {
          ProtectedString[] protectedStringArray2 =
              new ProtectedString(text).getProtectedStringArray('+');
          this.keyNameRegistries = new KeyNameRegistry[protectedStringArray2.length];

          for (int protectedStringIndex2 = 0;
              protectedStringIndex2 < protectedStringArray2.length;
              protectedStringIndex2++) {
            KeyNameRegistry keyNameRegistry2 =
                KeyCode.getKeyNameRegistry(protectedStringArray2[protectedStringIndex2]);
            this.keyNameRegistries[protectedStringIndex2] = keyNameRegistry2;
          }

          this.execute();
        }
      }
    }
  }

  public final void setKeyNameRegistryArray(KeyNameRegistry[] keyNameRegistries2) {
    this.keyNameRegistries = keyNameRegistries2;
    this.execute();
  }

  public final KeyNameRegistry[] getKeyNameRegistries() {
    return this.keyNameRegistries;
  }

  @Override
  public final Object getObject() {
    return this.keyNameRegistries == null ? null : this.getProtectedString();
  }

  public final ProtectedString getProtectedString() {
    if (this.keyNameRegistries != null && this.keyNameRegistries.length != 0) {
      ProtectedStringBuilder builder = new ProtectedStringBuilder();

      for (int keyNameRegistryIndex = 0;
          keyNameRegistryIndex < this.keyNameRegistries.length;
          keyNameRegistryIndex++) {
        builder.appendProtectedCharSeque(
            this.keyNameRegistries[keyNameRegistryIndex].protectedString);
        if (keyNameRegistryIndex < this.keyNameRegistries.length - 1) {
          builder.appendChar('+');
        }
      }

      return builder.getProtectedString();
    } else {
      return StringTable.STR_NONE;
    }
  }

  public final ProtectedString readProtectedString() {
    return this.getProtectedString();
  }

  @Override
  public final void update() {}

  @Override
  public final Setting appendByte(byte byteValue) {
    return (BindSetting) super.appendByte(byteValue);
  }

  @Override
  public final Setting append(BooleanSetting booleanSetting, boolean flag) {
    return (BindSetting) super.append(booleanSetting, flag);
  }

  @Override
  public final Setting append(ModeSetting modeSetting, int... integers) {
    return (BindSetting) super.append(modeSetting, integers);
  }

  @Override
  public final Setting configure(BooleanSetting booleanSetting, boolean flag) {
    return (BindSetting) super.configure(booleanSetting, flag);
  }

  @Override
  public final Setting configure(ModeSetting modeSetting, int... integers) {
    return (BindSetting) super.configure(modeSetting, integers);
  }

  @Override
  public final Setting appendProtectedString(ProtectedString text) {
    return (BindSetting) super.appendProtectedString(text);
  }

  @Override
  public final Setting withProtectedString(ProtectedString text) {
    return (BindSetting) super.withProtectedString(text);
  }
}
