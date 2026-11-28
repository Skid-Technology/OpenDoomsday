package com.doomsdayclient.module.movement;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.movement.inventorymove.InventoryMoveMode1_13;
import com.doomsdayclient.module.movement.inventorymove.InventoryMoveMode1_14;
import com.doomsdayclient.module.movement.inventorymove.InventoryMoveMode1_17;
import com.doomsdayclient.module.movement.inventorymove.InventoryMoveMode1_8_9;
import com.doomsdayclient.module.movement.inventorymove.InventoryMoveMode1_9;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.setting.MultiSelectSetting;
import com.doomsdayclient.text.StringTable;

public class InventoryMove extends ClientModule {
  public final BooleanSetting inventoryMove = this.getBooleanSetting(StringTable.STR_LEGIT);
  public final IntSetting delayBeforeClick;
  public final IntSetting delayAfterClick;
  public final BooleanSetting legitClose;
  public final BooleanSetting disableRotation;
  private final MultiSelectSetting multiSelectSetting;
  public final BooleanSetting allowShiftingWhenGuiIsOpen;
  public final BooleanSetting chat;
  public final BooleanSetting sign;
  public final BooleanSetting containers;

  public InventoryMove(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_INVENTORYMOVE, (byte) 2);
    IntSetting intSetting;
    (intSetting =
                this.getIntSetting(StringTable.STR_DELAYBEFORECLICK)
                    .withProtectedString(StringTable.STR_DELAY_BEFORE_CLICK))
            .size =
        0;
    intSetting.length = 5;
    this.delayBeforeClick = intSetting.appendInt(1).build(this.inventoryMove, true);
    IntSetting intSetting2;
    (intSetting2 =
                this.getIntSetting(StringTable.STR_DELAYAFTERCLICK)
                    .withProtectedString(StringTable.STR_DELAY_AFTER_CLICK))
            .size =
        0;
    intSetting2.length = 5;
    this.delayAfterClick = intSetting2.appendInt(1).build(this.inventoryMove, true);
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_LEGITCLOSE);

    booleanSetting3.protectedString2 = StringTable.STR_LEGIT_CLOSE;
    this.legitClose = booleanSetting3.appendByte((byte) 1).build(this.inventoryMove, true);
    BooleanSetting booleanSetting4 = this.getBooleanSetting(StringTable.STR_DISABLEROTATION);

    booleanSetting4.protectedString2 = StringTable.STR_DISABLE_ROTATION;
    this.disableRotation = booleanSetting4.appendByte((byte) 1).build(this.inventoryMove, true);
    this.multiSelectSetting = this.getMultiSelectSetting(StringTable.STR_EMPTY4);
    this.allowShiftingWhenGuiIsOpen =
        this.getBooleanSetting(StringTable.protectedString34)
            .appendProtectedString(StringTable.STR_ALLOW_SHIFTING_WHEN_GUI_IS_OPEN);
    this.chat =
        this.getBooleanSetting(StringTable.STR_CHAT)
            .appendProtectedString(StringTable.STR_ALLOWS_MOVE_WHEN_CHAT_IS_OPEN);
    this.sign =
        this.getBooleanSetting(StringTable.STR_SIGN)
            .appendProtectedString(StringTable.STR_ALLOWS_MOVE_WHEN_YOU_EDIT_A_SIGN);
    this.containers =
        this.getBooleanSetting(StringTable.STR_CONTAINERS)
            .appendBoolean(true)
            .appendProtectedString(StringTable.STR_ALLOWS_MOVE_WHEN_CHESTS_HOPPERS_SH);
  }

  public InventoryMove(InventoryMove inventoryMove2) {
    super(inventoryMove2);
    IntSetting intSetting;
    (intSetting =
                this.getIntSetting(StringTable.STR_DELAYBEFORECLICK)
                    .withProtectedString(StringTable.STR_DELAY_BEFORE_CLICK))
            .size =
        0;
    intSetting.length = 5;
    this.delayBeforeClick = intSetting.appendInt(1).build(this.inventoryMove, true);
    IntSetting intSetting2;
    (intSetting2 =
                this.getIntSetting(StringTable.STR_DELAYAFTERCLICK)
                    .withProtectedString(StringTable.STR_DELAY_AFTER_CLICK))
            .size =
        0;
    intSetting2.length = 5;
    this.delayAfterClick = intSetting2.appendInt(1).build(this.inventoryMove, true);
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_LEGITCLOSE);

    booleanSetting3.protectedString2 = StringTable.STR_LEGIT_CLOSE;
    this.legitClose = booleanSetting3.appendByte((byte) 1).build(this.inventoryMove, true);
    BooleanSetting booleanSetting4 = this.getBooleanSetting(StringTable.STR_DISABLEROTATION);

    booleanSetting4.protectedString2 = StringTable.STR_DISABLE_ROTATION;
    this.disableRotation = booleanSetting4.appendByte((byte) 1).build(this.inventoryMove, true);
    this.multiSelectSetting = this.getMultiSelectSetting(StringTable.STR_EMPTY4);
    this.allowShiftingWhenGuiIsOpen =
        this.getBooleanSetting(StringTable.protectedString34)
            .appendProtectedString(StringTable.STR_ALLOW_SHIFTING_WHEN_GUI_IS_OPEN);
    this.chat =
        this.getBooleanSetting(StringTable.STR_CHAT)
            .appendProtectedString(StringTable.STR_ALLOWS_MOVE_WHEN_CHAT_IS_OPEN);
    this.sign =
        this.getBooleanSetting(StringTable.STR_SIGN)
            .appendProtectedString(StringTable.STR_ALLOWS_MOVE_WHEN_YOU_EDIT_A_SIGN);
    this.containers =
        this.getBooleanSetting(StringTable.STR_CONTAINERS)
            .appendBoolean(true)
            .appendProtectedString(StringTable.STR_ALLOWS_MOVE_WHEN_CHESTS_HOPPERS_SH);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public static InventoryMove getInventoryMove(ModuleManager moduleManager2) {
    return new InventoryMove(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    InventoryMove moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.clientState.minecraftVersion;
      if (super.moduleManager.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_8_9)) {
        moduleFactory3 = (InventoryMove) createObject(InventoryMoveMode1_8_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (InventoryMove) createObject(InventoryMoveMode1_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (InventoryMove) createObject(InventoryMoveMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (InventoryMove) createObject(InventoryMoveMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (InventoryMove) createObject(InventoryMoveMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(InventoryMove.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  public void setObject7(Object object7) {
    InventoryMove inventoryMove2;
    if ((inventoryMove2 = (InventoryMove) this.append()) != null) {
      inventoryMove2.setObject7(object7);
    }
  }

  @Override
  public boolean matchesInt(int intValue, int intValue2, int intValue3, int intValue4) {
    InventoryMove inventoryMove2;
    return (((inventoryMove2 = (InventoryMove) this.append()) != null)
        && (inventoryMove2.matchesInt(intValue, intValue2, intValue3, intValue4)));
  }
}
