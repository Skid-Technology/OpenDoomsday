package com.doomsdayclient.gui.component.picker;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.gui.component.ActionButtonComponent;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.MinecraftBridge;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.ProtectedString;

public abstract class BlockIconButton extends ActionButtonComponent {
  public float speed = 1.0F;
  public boolean loaded;
  public MinecraftBridge minecraftBridge;
  public float range = 1.25F;

  public void setRange(float range2) {
    this.range = range2;
  }

  public float getRange() {
    return this.range;
  }

  public BlockIconButton() {}

  public BlockIconButton(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.updateFloat(floatValue, floatValue2, floatValue3, floatValue4);
  }

  public static BlockIconButton createBlockIconButton(
      ModuleManager moduleManager,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    try {
      MinecraftVersion minecraftVersion = moduleManager.doomsDay.clientState.minecraftVersion;
      Class<? extends BlockIconButton> classValue = null;
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_12_2)) {
        classValue = BlockIconButton1_8.class;
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13_1, minecraftVersion, MinecraftVersion.V1_13_2)) {
        classValue = BlockIconButton1_13_1.class;
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, minecraftVersion, MinecraftVersion.V1_16_5)) {
        classValue = BlockIconButton1_14.class;
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V26_3)) {
        classValue = BlockIconButton1_17.class;
      }

      if (classValue == null) {
        return null;
      }

      BlockIconButton blockIconButton;
      (blockIconButton =
                  (BlockIconButton)
                      Reflector.createJvmFieldAccessor(
                              classValue, float.class, float.class, float.class, float.class)
                          .getObject(floatValue, floatValue2, floatValue3, floatValue4))
              .loaded =
          minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_19_4);
      blockIconButton.minecraftBridge = moduleManager.minecraftBridge;
      return blockIconButton;
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(BlockPickerComponent.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  public abstract void setObject(Object object2);

  public abstract void setProtectedString2(ProtectedString protectedString2);
}
