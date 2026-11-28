package com.doomsdayclient.module.misc;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.misc.itemscroller.ItemScrollerMode1_13;
import com.doomsdayclient.module.misc.itemscroller.ItemScrollerMode1_14;
import com.doomsdayclient.module.misc.itemscroller.ItemScrollerMode1_17;
import com.doomsdayclient.module.misc.itemscroller.ItemScrollerMode1_8_9;
import com.doomsdayclient.module.misc.itemscroller.ItemScrollerMode1_9;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.RangeIntSetting;
import com.doomsdayclient.text.StringTable;

public class ItemScroller extends ClientModule {
  public final RangeIntSetting itemScroller;
  public final BooleanSetting shift;

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public static ItemScroller getItemScroller(ModuleManager moduleManager2) {
    return new ItemScroller(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    try {
      ItemScroller moduleFactory3 = null;
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_8_9)) {
        moduleFactory3 = (ItemScroller) createObject(ItemScrollerMode1_8_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (ItemScroller) createObject(ItemScrollerMode1_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (ItemScroller) createObject(ItemScrollerMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (ItemScroller) createObject(ItemScrollerMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (ItemScroller) createObject(ItemScrollerMode1_17.class, this);
      }

      return moduleFactory3;
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(ItemScroller.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  private ItemScroller(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_ITEMSCROLLER, (byte) 5);
    RangeIntSetting rangeIntSetting;
    (rangeIntSetting = this.getRangeIntSetting(StringTable.STR_DELAY)).capacity = 0;
    rangeIntSetting.offset = 200;
    this.itemScroller = rangeIntSetting.append(70, 70);
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_SHIFT);

    booleanSetting3.protectedString2 = StringTable.STR_ONLY_WITH_SHIFT;
    this.shift = booleanSetting3.appendBoolean(true);
  }

  public ItemScroller(ItemScroller itemScroller2) {
    super(itemScroller2);
    RangeIntSetting rangeIntSetting;
    (rangeIntSetting = this.getRangeIntSetting(StringTable.STR_DELAY)).capacity = 0;
    rangeIntSetting.offset = 200;
    this.itemScroller = rangeIntSetting.append(70, 70);
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_SHIFT);

    booleanSetting3.protectedString2 = StringTable.STR_ONLY_WITH_SHIFT;
    this.shift = booleanSetting3.appendBoolean(true);
  }

  public void execute2() {
    ItemScroller itemScroller2;
    if ((itemScroller2 = (ItemScroller) this.append()) != null) {
      itemScroller2.execute2();
    }
  }
}
