package com.doomsdayclient.setting;

import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.setting.visitor.KeybindSettingVisitor;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;

public class KeybindSetting extends Setting {
  private KeyNameRegistry keyNameRegistry;
  private KeyNameRegistry keyNameRegistry2;
  private boolean active = true;
  public FastArrayList fastArrayList2 = new FastArrayList(2);
  private boolean visible;

  public KeybindSetting(ProtectedString text) {
    super(text);
  }

  private void execute() {
    for (int index = 0; index < this.fastArrayList2.getIndex(); index++) {
      KeybindSettingVisitor keybindSettingVisitor;
      if ((keybindSettingVisitor = (KeybindSettingVisitor) this.fastArrayList2.getObject(index))
          != null) {
        keybindSettingVisitor.setKeybindSetting(this);
      }
    }
  }

  public final KeybindSetting append() {
    this.active = false;
    return this;
  }

  public final KeybindSetting appendKeyNameRegistry(KeyNameRegistry keyNameRegistry3) {
    this.keyNameRegistry2 = keyNameRegistry3;
    if (!super.enabled) {
      this.keyNameRegistry = keyNameRegistry3;
    }

    return this;
  }

  @Override
  public final void update() {
    this.keyNameRegistry = this.keyNameRegistry2;
    this.execute();
  }

  @Override
  public final void setObject(Object typedValue2) {
    if (typedValue2 != null) {
      if (typedValue2 instanceof ProtectedString) {
        ProtectedString typedValue = (ProtectedString) typedValue2;
        if (!typedValue.checkProtectedString(StringTable.STR_NONE)) {
          KeyNameRegistry keyNameRegistry3 = KeyCode.getKeyNameRegistry(typedValue);
          this.keyNameRegistry = keyNameRegistry3;
          super.enabled = true;
          this.execute();
          return;
        }

        if (!this.active) {
          this.keyNameRegistry = null;
          super.enabled = true;
          this.execute();
          return;
        }
      } else {
        String text = typedValue2.toString();
        if (!StringTable.STR_NONE.containsString(text)) {
          KeyNameRegistry keyNameRegistry4 = KeyCode.getKeyNameRegistry(new ProtectedString(text));
          this.keyNameRegistry = keyNameRegistry4;
          super.enabled = true;
          this.execute();
          return;
        }

        if (!this.active) {
          this.keyNameRegistry = null;
          super.enabled = true;
          this.execute();
        }
      }
    }
  }

  public final void setKeyNameRegistry(KeyNameRegistry keyNameRegistry3) {
    this.keyNameRegistry = keyNameRegistry3;
    super.enabled = true;
    this.execute();
  }

  public final KeybindSetting appendByte(byte byteValue) {
    return (KeybindSetting) super.appendByte(byteValue);
  }

  public final KeybindSetting appendProtectedString2(ProtectedString text) {
    return (KeybindSetting) super.withProtectedString(text);
  }

  public final KeybindSetting build(ModeSetting modeSetting, int... integers) {
    return (KeybindSetting) super.configure(modeSetting, integers);
  }

  public final KeybindSetting build(BooleanSetting booleanSetting, boolean flag) {
    return (KeybindSetting) super.configure(booleanSetting, flag);
  }

  public final KeyNameRegistry getKeyNameRegistry() {
    return this.keyNameRegistry;
  }

  @Override
  public final Object getObject() {
    if (this.keyNameRegistry == null) {
      return !this.active ? StringTable.STR_NONE : null;
    } else {
      return this.keyNameRegistry.protectedString;
    }
  }

  public final KeybindSetting configure() {
    this.visible = true;
    return this;
  }

  public final boolean isVisible() {
    return this.visible;
  }

  @Override
  public final Setting configure(BooleanSetting booleanSetting, boolean flag) {
    return this.build(booleanSetting, flag);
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
