package com.doomsdayclient.setting;

import com.doomsdayclient.gui.component.picker.ItemIconDrawer;
import com.doomsdayclient.json.JsonArray;
import com.doomsdayclient.mc.item.ItemSelectionFilter;
import com.doomsdayclient.mc.item.ItemSelectionGroup;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.render.Projectiles;
import com.doomsdayclient.text.ProtectedString;

public class ColorOpacitySetting extends Setting {
  private ItemSelectionFilter itemSelectionFilter;
  private JsonArray jsonArray;
  private boolean active;
  private ItemIconDrawer itemIconDrawer;

  public ColorOpacitySetting(ProtectedString text, ModuleManager moduleManager) {
    super(text);
    this.itemSelectionFilter = ItemSelectionGroup.getItemSelectionFilte(moduleManager);
  }

  @Override
  public final void setObject(Object object) {
    if (object != null && object instanceof JsonArray) {
      this.itemSelectionFilter.setJsonArray((JsonArray) object);
      this.itemSelectionFilter.execute();
    }

    super.enabled = true;
  }

  public final ColorOpacitySetting appendProjectiles(Projectiles projectiles) {
    if (this.itemSelectionFilter != null) {
      this.itemSelectionFilter.setBlockHighlightVisitor(projectiles);
    }

    return this;
  }

  public final ColorOpacitySetting withProjectiles(Projectiles projectiles) {
    if (this.itemSelectionFilter != null) {
      this.itemSelectionFilter.setPickerIconDrawer(projectiles);
    }

    return this;
  }

  public final ColorOpacitySetting appendJsonArray(JsonArray jsonArray2) {
    this.jsonArray = jsonArray2;
    if (!super.enabled) {
      this.update();
    }

    return this;
  }

  public final ColorOpacitySetting append() {
    this.active = false;
    return this;
  }

  public final ColorOpacitySetting appendItemIconDrawer(ItemIconDrawer itemIconDrawer2) {
    this.itemIconDrawer = itemIconDrawer2;
    return this;
  }

  public final ItemIconDrawer getItemIconDrawer() {
    return this.itemIconDrawer;
  }

  @Override
  public final void update() {
    if (this.jsonArray == null) {
      this.itemSelectionFilter.update();
    } else {
      this.itemSelectionFilter.setJsonArray(this.jsonArray);
    }

    this.itemSelectionFilter.execute();
  }

  public final ItemSelectionGroup getItemSelectionGroup() {
    return (ItemSelectionGroup) this.itemSelectionFilter;
  }

  @Override
  public final Object getObject() {
    return this.itemSelectionFilter.getJsonArray().configure();
  }

  @Override
  public final Setting appendByte(byte byteValue) {
    return (ColorOpacitySetting) super.appendByte(byteValue);
  }

  @Override
  public final Setting append(ModeSetting modeSetting, int... integers) {
    return (ColorOpacitySetting) super.append(modeSetting, integers);
  }

  @Override
  public final Setting configure(ModeSetting modeSetting, int... integers) {
    return (ColorOpacitySetting) super.configure(modeSetting, integers);
  }

  @Override
  public final Setting appendProtectedString(ProtectedString text) {
    return (ColorOpacitySetting) super.appendProtectedString(text);
  }

  @Override
  public final Setting withProtectedString(ProtectedString protectedString22) {
    super.protectedString2 = protectedString22;
    return this;
  }
}
