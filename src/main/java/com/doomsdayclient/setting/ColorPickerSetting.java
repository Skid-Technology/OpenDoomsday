package com.doomsdayclient.setting;

import com.doomsdayclient.json.JsonArray;
import com.doomsdayclient.mc.block.BlockSelectionGroup;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.render.BlockESP;
import com.doomsdayclient.text.ProtectedString;

public class ColorPickerSetting extends Setting {
  private BlockSelectionGroup blockSelectionGroup;
  private JsonArray jsonArray;

  public ColorPickerSetting(ProtectedString text, ModuleManager moduleManager) {
    super(text);
    this.blockSelectionGroup = BlockSelectionGroup.getBlockSelectionGrou(moduleManager);
  }

  @Override
  public final void setObject(Object object) {
    if (object != null && object instanceof JsonArray) {
      this.blockSelectionGroup.setJsonArray((JsonArray) object);
      this.blockSelectionGroup.tick();
    }

    super.enabled = true;
  }

  public final ColorPickerSetting appendBlockESP(BlockESP blockESP) {
    if (this.blockSelectionGroup != null) {
      this.blockSelectionGroup.setBlockPickerComponentAdapte(blockESP);
    }

    return this;
  }

  public final ColorPickerSetting withBlockESP(BlockESP blockESP) {
    if (this.blockSelectionGroup != null) {
      this.blockSelectionGroup.setColorPickerSettingVisitor(blockESP);
    }

    return this;
  }

  @Override
  public final void update() {
    this.blockSelectionGroup.execute();
    this.blockSelectionGroup.tick();
  }

  public final BlockSelectionGroup getBlockSelectionGroup() {
    return this.blockSelectionGroup;
  }

  @Override
  public final Object getObject() {
    return this.blockSelectionGroup.getJsonArray().configure();
  }

  @Override
  public final Setting appendByte(byte byteValue) {
    return (ColorPickerSetting) super.appendByte(byteValue);
  }

  @Override
  public final Setting append(ModeSetting modeSetting, int... integers) {
    return (ColorPickerSetting) super.append(modeSetting, integers);
  }

  @Override
  public final Setting configure(ModeSetting modeSetting, int... integers) {
    return (ColorPickerSetting) super.configure(modeSetting, integers);
  }

  @Override
  public final Setting appendProtectedString(ProtectedString text) {
    return (ColorPickerSetting) super.appendProtectedString(text);
  }

  @Override
  public final Setting withProtectedString(ProtectedString protectedString22) {
    super.protectedString2 = protectedString22;
    return this;
  }
}
