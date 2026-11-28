package com.doomsdayclient.gui.component.picker;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.gui.click.ItemFilterPredicateActionEntry;
import com.doomsdayclient.gui.component.GuiComponent;
import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.MinecraftBridge;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.math.MathHelper;

public abstract class ItemPickerComponent extends GuiComponent {
  public PickerIconDrawer pickerIconDrawer;
  public ItemFilterPredicateActionEntry itemFilterPredicateActionE;
  public boolean initialized;
  public MinecraftBridge minecraftBridge;
  public ItemEntryResolver itemEntryResolver;
  public ClickGuiTheme clickGuiTheme2 = new ClickGuiTheme(0.0F, 0.8F, 0.0F, 1.0F);
  public ClickGuiTheme clickGuiTheme3 = new ClickGuiTheme(1358954495);
  public boolean running = true;
  public float speed;
  public int index17;
  public float range;
  public float distance;

  public int getIndex17() {
    return this.index17;
  }

  public void applyInt(int intValue) {
    this.index17 = MathHelper.computeInt(0, intValue);
    this.dispatch();
  }

  public void setFastArrayList(FastArrayList fastArrayList) {
    if (this.index17 > 0) {
      for (int index18 = fastArrayList.getIndex() - 1; index18 >= this.index17; index18 += -1) {
        fastArrayList.findObject(index18);
      }
    }
  }

  public static ItemPickerComponent createItemPickerComponen(
      ModuleManager moduleManager,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    try {
      MinecraftVersion minecraftVersion = moduleManager.doomsDay.clientState.minecraftVersion;
      Class<? extends ItemPickerComponent> classValue = null;
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_12_2)) {
        classValue = ItemPickerComponent1_8.class;
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13_1, minecraftVersion, MinecraftVersion.V1_13_2)) {
        classValue = ItemPickerComponent1_13_1.class;
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, minecraftVersion, MinecraftVersion.V1_16_5)) {
        classValue = ItemPickerComponent1_14.class;
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V26_3)) {
        classValue = ItemPickerComponent1_17.class;
      }

      if (classValue == null) {
        return null;
      }

      ItemPickerComponent itemPickerComponen;
      (itemPickerComponen =
                  (ItemPickerComponent)
                      Reflector.createJvmFieldAccessor(
                              classValue, float.class, float.class, float.class, float.class)
                          .getObject(floatValue, floatValue2, floatValue3, floatValue4))
              .initialized =
          minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_19_4);
      itemPickerComponen.minecraftBridge = moduleManager.minecraftBridge;
      return itemPickerComponen;
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(ItemPickerComponent.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  public abstract void setEntityIconRenderer(EntityIconRenderer entityIconRenderer);

  public ItemPickerComponent() {}

  public void setClickGuiTheme3(ClickGuiTheme clickGuiTheme32) {
    this.clickGuiTheme3 = clickGuiTheme32;
  }

  public void setPickerIconDrawer(PickerIconDrawer pickerIconDrawer2) {
    this.pickerIconDrawer = pickerIconDrawer2;
  }

  public PickerIconDrawer getPickerIconDrawer() {
    return this.pickerIconDrawer;
  }

  public ItemPickerComponent(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.updateFloat(floatValue, floatValue2, floatValue3, floatValue4);
  }

  public abstract void dispatch();

  public abstract void execute2();

  @Override
  public void updateFloat(float floatValue, float floatValue2) {
    super.updateFloat(floatValue, floatValue2);
    this.execute13();
  }

  @Override
  public void setFloat(float floatValue) {
    super.setFloat(floatValue);
    this.execute13();
  }

  @Override
  public void applyFloat(float floatValue, boolean flag) {
    super.applyFloat(floatValue, flag);
    this.execute13();
  }

  public float getRange() {
    return this.range;
  }

  public void setRange(float range2) {
    this.range = range2;
  }

  public void setDistance(float distance2) {
    this.distance = distance2;
  }

  public float getDistance() {
    return this.distance;
  }

  public void setClickGuiTheme2(ClickGuiTheme clickGuiTheme22) {
    this.clickGuiTheme2 = clickGuiTheme22;
  }

  public ClickGuiTheme getClickGuiTheme2() {
    return this.clickGuiTheme2;
  }

  public void execute13() {
    if (super.guiContainer != null && (this.distance != 0.0F || this.range != 0.0F)) {
      float z2 = this.getZ2();
      float width2 = this.getWidth();
      if (this.distance != 0.0F && z2 > super.guiContainer.getZ2() * this.distance) {
        z2 = super.guiContainer.getZ2() * this.distance;
      }

      if (this.range != 0.0F && z2 < super.guiContainer.getZ2() * this.range) {
        z2 = super.guiContainer.getZ2() * this.range;
      }

      this.applyFloat2(z2, width2);
    }
  }
}
