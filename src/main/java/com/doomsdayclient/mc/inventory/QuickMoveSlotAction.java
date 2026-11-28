package com.doomsdayclient.mc.inventory;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.reflect.Reflector;

public abstract class QuickMoveSlotAction extends ContainerSlotActionBase {
  public int count;
  public int size;
  public int length;
  public int capacity;
  public Object object;

  public static QuickMoveSlotAction createQuickMoveSlotActio(
      ModuleManager moduleManager,
      int count2,
      int size2,
      int length2,
      int capacity2,
      Object object2) {
    QuickMoveSlotAction quickMoveSlotActio = null;
    MinecraftVersion minecraftVersion = moduleManager.doomsDay.clientState.minecraftVersion;

    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_8_9)) {
        quickMoveSlotActio =
            (QuickMoveSlotAction) Reflector.getObject(QuickMoveSlotAction1_8_9.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, minecraftVersion, MinecraftVersion.V1_12_2)) {
        quickMoveSlotActio =
            (QuickMoveSlotAction) Reflector.getObject(QuickMoveSlotAction1_9.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, minecraftVersion, MinecraftVersion.V1_13_2)) {
        quickMoveSlotActio =
            (QuickMoveSlotAction) Reflector.getObject(QuickMoveSlotAction1_13.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, minecraftVersion, MinecraftVersion.V1_16_5)) {
        quickMoveSlotActio =
            (QuickMoveSlotAction) Reflector.getObject(QuickMoveSlotAction1_14.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V26_3)) {
        quickMoveSlotActio =
            (QuickMoveSlotAction) Reflector.getObject(QuickMoveSlotAction1_17.class);
      }

      quickMoveSlotActio.count = count2;
      quickMoveSlotActio.size = size2;
      quickMoveSlotActio.length = length2;
      quickMoveSlotActio.capacity = capacity2;
      quickMoveSlotActio.object = object2;
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(InventoryHelper.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return quickMoveSlotActio;
  }

  @Override
  public int hashCode() {
    return ((((31 + this.length) * 31 + (this.object == null ? 0 : this.object.hashCode())) * 31
                        + this.size)
                    * 31
                + this.capacity)
            * 31
        + this.count;
  }

  @Override
  public boolean equals(Object other2) {
    if (this == other2) {
      return true;
    } else if (other2 == null) {
      return false;
    } else if (this.getClass() != other2.getClass()) {
      return false;
    } else {
      QuickMoveSlotAction other = (QuickMoveSlotAction) other2;
      if (this.length != other.length) {
        return false;
      } else {
        if (this.object == null) {
          if (other.object != null) {
            return false;
          }
        } else if (!this.object.equals(other.object)) {
          return false;
        }

        if (this.size != other.size) {
          return false;
        } else if (this.capacity != other.capacity) {
          return false;
        } else {
          return (!(this.count != other.count));
        }
      }
    }
  }
}
