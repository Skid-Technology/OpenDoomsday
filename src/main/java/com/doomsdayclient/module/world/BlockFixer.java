package com.doomsdayclient.module.world;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.event.listener.GameCallbackListener;
import com.doomsdayclient.event.listener.GetCollisionShapeBlockListener;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.world.blockfixer.BlockFixerMode1_13;
import com.doomsdayclient.module.world.blockfixer.BlockFixerMode1_14;
import com.doomsdayclient.module.world.blockfixer.BlockFixerMode1_17;
import com.doomsdayclient.module.world.blockfixer.BlockFixerMode1_8;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.MultiSelectSetting;
import com.doomsdayclient.text.StringTable;

public class BlockFixer extends ClientModule {
  public final BooleanSetting blockFixer =
      this.getBooleanSetting(StringTable.STR_CACTUS).appendBoolean(true);
  public final BooleanSetting fire =
      this.getBooleanSetting(StringTable.STR_FIRE).appendBoolean(true);
  public final BooleanSetting web =
      this.getBooleanSetting(StringTable.STR_WEB).appendBoolean(false);
  public MultiSelectSetting multiSelectSetting = this.getMultiSelectSetting(StringTable.STR_EMPTY4);
  public final BooleanSetting topSide;

  public BlockFixer(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_BLOCKFIXER, (byte) 7);
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_TOPSIDE);

    booleanSetting3.protectedString2 = StringTable.STR_TOP_SIDE;
    this.topSide = booleanSetting3.appendBoolean(true);
  }

  public BlockFixer(BlockFixer blockFixer2) {
    super(blockFixer2);
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_TOPSIDE);

    booleanSetting3.protectedString2 = StringTable.STR_TOP_SIDE;
    this.topSide = booleanSetting3.appendBoolean(true);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public static BlockFixer getBlockFixer(ModuleManager moduleManager2) {
    return new BlockFixer(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    BlockFixer moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (BlockFixer) createObject(BlockFixerMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (BlockFixer) createObject(BlockFixerMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (BlockFixer) createObject(BlockFixerMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (BlockFixer) createObject(BlockFixerMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(BlockFixer.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  public Object[] createObjectArray(Object value, Object value2) {
    BlockFixer blockFixer2;
    return (blockFixer2 = this.append()) != null
        ? blockFixer2.createObjectArray(value, value2)
        : null;
  }

  public Object[] computeObjectArray(Object value, Object value2) {
    BlockFixer blockFixer2;
    return (blockFixer2 = this.append()) != null
        ? blockFixer2.computeObjectArray(value, value2)
        : null;
  }

  public Object[] findObjectArray(Object value, Object value2) {
    BlockFixer blockFixer2;
    return (blockFixer2 = this.append()) != null
        ? blockFixer2.findObjectArray(value, value2)
        : null;
  }

  public Object[] createObjectArray(
      GameCallbackListener gameCallbackListener,
      Object value,
      Object value2,
      Object value3,
      Object value4,
      Object value5) {
    BlockFixer blockFixer2;
    return (blockFixer2 = this.append()) != null
        ? blockFixer2.createObjectArray(gameCallbackListener, value, value2, value3, value4, value5)
        : null;
  }

  public Object[] createObject(
      GetCollisionShapeBlockListener getCollisionShapeBlockListener,
      Object value,
      Object value2,
      Object value3,
      Object value4,
      Object value5) {
    BlockFixer blockFixer2;
    return (blockFixer2 = this.append()) != null
        ? blockFixer2.createObject(
            getCollisionShapeBlockListener, value, value2, value3, value4, value5)
        : null;
  }

  public BlockFixer append() {
    return (BlockFixer) super.append();
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return this.append();
  }
}
