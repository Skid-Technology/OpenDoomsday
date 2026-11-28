package com.doomsdayclient.mc.inventory;

import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.util.collections.FastArrayList;

public class InventoryHelper {
  public FastArrayList fastArrayList = new FastArrayList();
  public ContainerSlotActionBase containerSlotActionBase;
  public ModuleManager moduleManager;

  public static InventoryHelper getInventoryHelper(ModuleManager moduleManager2) {
    InventoryHelper inventoryHelper;
    (inventoryHelper = new InventoryHelper()).moduleManager = moduleManager2;
    return inventoryHelper;
  }

  public void update() {
    if (this.containerSlotActionBase != null && this.containerSlotActionBase.isValid()) {
      this.containerSlotActionBase = null;
    }

    if (this.containerSlotActionBase == null && this.fastArrayList.getIndex() > 0) {
      this.containerSlotActionBase = (ContainerSlotActionBase) this.fastArrayList.findObject(0);
    }

    if (this.containerSlotActionBase != null) {
      this.containerSlotActionBase.update();
    }
  }

  public boolean isActive() {
    if (this.containerSlotActionBase != null && !this.containerSlotActionBase.isValid()) {
      return true;
    } else {
      return (this.fastArrayList.getIndex() > 0);
    }
  }

  public boolean matchesInt(int intValue, int intValue2) {
    ContainerSlotClickAction containerSlotClick =
        ContainerSlotClickAction.createContainerSlotClick(
            this.moduleManager, intValue, intValue2, -1);
    return this.supportsContainerSlotActio(containerSlotClick);
  }

  public boolean matchesInt(
      int intValue, int intValue2, int intValue3, int intValue4, Object value, int index) {
    ModuleManager moduleManager2 = this.moduleManager;
    QuickMoveSlotAction quickMoveSlotActio;
    (quickMoveSlotActio =
                QuickMoveSlotAction.createQuickMoveSlotActio(
                    moduleManager2, intValue, intValue2, intValue3, intValue4, value))
            .index =
        index;
    return this.supportsContainerSlotActio(quickMoveSlotActio);
  }

  public boolean matchesContainerSlotActio(ContainerSlotActionBase containerSlotActionBase2) {
    return (!(!this.fastArrayList.supportsObject(containerSlotActionBase2)
        && !containerSlotActionBase2.equals(this.containerSlotActionBase)));
  }

  public boolean supportsContainerSlotActio(ContainerSlotActionBase containerSlotActionBase2) {
    if (this.fastArrayList.getIndex() != 0) {
      return false;
    } else {
      this.fastArrayList.matchesObject(containerSlotActionBase2);
      return true;
    }
  }
}
