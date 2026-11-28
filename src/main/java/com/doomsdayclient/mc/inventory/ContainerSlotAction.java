package com.doomsdayclient.mc.inventory;

public final class ContainerSlotAction extends ContainerSlotActionBase {
  private ContainerSlotActionBase[] containerSlotActionBases;

  public ContainerSlotAction(ContainerSlotActionBase... containerSlotActionBases2) {
    this.containerSlotActionBases = containerSlotActionBases2;
  }

  @Override
  public final boolean isActive() {
    for (int containerSlotActionBasIndex = 0;
        containerSlotActionBasIndex < this.containerSlotActionBases.length;
        containerSlotActionBasIndex++) {
      this.containerSlotActionBases[containerSlotActionBasIndex].update();
    }

    return false;
  }
}
