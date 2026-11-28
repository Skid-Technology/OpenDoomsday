package com.doomsdayclient.setting;

import com.doomsdayclient.gui.component.picker.BlockPickerComponentAdapter1_8;
import com.doomsdayclient.json.JsonArray;
import com.doomsdayclient.mc.block.BlockPropertyInfo;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.text.ProtectedString;

public class KeybindListSetting extends Setting {
  private BlockPropertyInfo blockPropertyInfo;
  private JsonArray jsonArray;

  public KeybindListSetting(ProtectedString text, ModuleManager moduleManager) {
    super(text);
    this.blockPropertyInfo = BlockPropertyInfo.getBlockPropertyInfo(moduleManager);
  }

  @Override
  public final void setObject(Object object) {
    if (object != null && object instanceof JsonArray && this.blockPropertyInfo != null) {
      this.blockPropertyInfo.setJsonArray((JsonArray) object);
      this.blockPropertyInfo.tick();
    }

    super.enabled = true;
  }

  public final KeybindListSetting appendBlockPickerCompone(
      BlockPickerComponentAdapter1_8 blockPickerComponentAdapter1_8) {
    if (this.blockPropertyInfo != null) {
      this.blockPropertyInfo.setBlockPickerComponentAdapte(blockPickerComponentAdapter1_8);
    }

    return this;
  }

  @Override
  public final void update() {
    if (this.blockPropertyInfo != null) {
      this.blockPropertyInfo.execute();
      this.blockPropertyInfo.tick();
    }
  }

  public final BlockPropertyInfo getBlockPropertyInfo() {
    return this.blockPropertyInfo;
  }

  @Override
  public final Object getObject() {
    return this.blockPropertyInfo == null
        ? null
        : this.blockPropertyInfo.getJsonArray().configure();
  }

  @Override
  public final Setting appendByte(byte byteValue) {
    return (KeybindListSetting) super.appendByte(byteValue);
  }

  @Override
  public final Setting append(ModeSetting modeSetting, int... integers) {
    return (KeybindListSetting) super.append(modeSetting, integers);
  }

  @Override
  public final Setting configure(ModeSetting modeSetting, int... integers) {
    return (KeybindListSetting) super.configure(modeSetting, integers);
  }

  @Override
  public final Setting appendProtectedString(ProtectedString text) {
    return (KeybindListSetting) super.appendProtectedString(text);
  }

  @Override
  public final Setting withProtectedString(ProtectedString protectedString22) {
    super.protectedString2 = protectedString22;
    return this;
  }
}
