package com.doomsdayclient.setting;

import com.doomsdayclient.gui.component.picker.EntityIconRenderer;
import com.doomsdayclient.gui.component.picker.PickerIconDrawer;
import com.doomsdayclient.json.JsonArray;
import com.doomsdayclient.mc.item.ItemSelectionGroup;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.text.ProtectedString;

public class ItemFilterSetting extends Setting {
  private ItemSelectionGroup itemSelectionGroup;
  private JsonArray jsonArray;
  private boolean active;
  private EntityIconRenderer entityIconRenderer;

  public ItemFilterSetting(ProtectedString text, ModuleManager moduleManager) {
    super(text);
    this.itemSelectionGroup = ItemSelectionGroup.getItemSelectionGroup(moduleManager);
  }

  @Override
  public final void setObject(Object object) {
    if (object != null && object instanceof JsonArray) {
      this.itemSelectionGroup.setJsonArray((JsonArray) object);
      this.itemSelectionGroup.execute();
    }

    super.enabled = true;
  }

  public final ItemFilterSetting appendPickerIconDrawer(PickerIconDrawer pickerIconDrawer) {
    if (this.itemSelectionGroup != null) {
      this.itemSelectionGroup.setPickerIconDrawer(pickerIconDrawer);
    }

    return this;
  }

  public final ItemFilterSetting appendJsonArray(JsonArray jsonArray2) {
    this.jsonArray = jsonArray2;
    if (!super.enabled) {
      this.update();
    }

    return this;
  }

  public final ItemFilterSetting append() {
    this.active = false;
    return this;
  }

  public final ItemFilterSetting appendEntityIconRenderer(EntityIconRenderer entityIconRenderer2) {
    this.entityIconRenderer = entityIconRenderer2;
    return this;
  }

  public final EntityIconRenderer getEntityIconRenderer() {
    return this.entityIconRenderer;
  }

  @Override
  public final void update() {
    if (this.jsonArray == null) {
      this.itemSelectionGroup.update();
    } else {
      this.itemSelectionGroup.setJsonArray(this.jsonArray);
    }

    this.itemSelectionGroup.execute();
  }

  public final ItemSelectionGroup getItemSelectionGroup() {
    return this.itemSelectionGroup;
  }

  @Override
  public final Object getObject() {
    return this.itemSelectionGroup.getJsonArray().configure();
  }

  @Override
  public final Setting appendByte(byte byteValue) {
    return (ItemFilterSetting) super.appendByte(byteValue);
  }

  @Override
  public final Setting append(ModeSetting modeSetting, int... integers) {
    return (ItemFilterSetting) super.append(modeSetting, integers);
  }

  @Override
  public final Setting configure(ModeSetting modeSetting, int... integers) {
    return (ItemFilterSetting) super.configure(modeSetting, integers);
  }

  @Override
  public final Setting appendProtectedString(ProtectedString text) {
    return (ItemFilterSetting) super.appendProtectedString(text);
  }

  @Override
  public final Setting withProtectedString(ProtectedString protectedString22) {
    super.protectedString2 = protectedString22;
    return this;
  }
}
