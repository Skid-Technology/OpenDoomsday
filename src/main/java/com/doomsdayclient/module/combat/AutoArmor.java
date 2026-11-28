package com.doomsdayclient.module.combat;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.combat.autoarmor.AutoArmorMode1_13;
import com.doomsdayclient.module.combat.autoarmor.AutoArmorMode1_14;
import com.doomsdayclient.module.combat.autoarmor.AutoArmorMode1_17;
import com.doomsdayclient.module.combat.autoarmor.AutoArmorMode1_8;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.FloatSetting;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public class AutoArmor extends ClientModule {
  public final ModeSetting autoArmor;
  public final IntSetting delay;
  public final BooleanSetting ignoreElytra;
  public final BooleanSetting antiBreak;
  public final FloatSetting durability;
  public final BooleanSetting useRightClick;
  public final BooleanSetting instantRightClick;
  public final BooleanSetting useTempHotbarSlot;
  public final IntSetting tempHotbarSlot;
  public final BooleanSetting onlyWithOpenedInventory;
  public static final boolean ENABLED = false;

  public static AutoArmor getAutoArmor(ModuleManager moduleManager2) {
    return new AutoArmor(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    AutoArmor moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (AutoArmor) createObject(AutoArmorMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (AutoArmor) createObject(AutoArmorMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (AutoArmor) createObject(AutoArmorMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (AutoArmor) createObject(AutoArmorMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(AutoArmor.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  private AutoArmor(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_AUTOARMOR, (byte) 3);
    ModeSetting modeSetting2 = this.getModeSetting(StringTable.STR_PRIORITY);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {
          StringTable.STR_PROTECTION,
          StringTable.STR_FIRE,
          StringTable.STR_BLAST,
          StringTable.STR_PROJECTILE
        };

    modeSetting2.protectedStrings = protectedStrings2;
    ModeSetting autoArmor2;
    (autoArmor2 = modeSetting2.appendInt(0)).visible = true;
    autoArmor2.initialized = true;
    this.autoArmor = autoArmor2;
    IntSetting intSetting;
    (intSetting = this.getIntSetting(StringTable.STR_DELAY)).size = 50;
    intSetting.length = 180;
    this.delay = intSetting.appendInt(75);
    BooleanSetting ignoreElytra2 =
        this.getBooleanSetting(StringTable.STR_IGNOREELYTRA).appendBoolean(true);

    ignoreElytra2.protectedString2 = StringTable.STR_IGNORE_ELYTRA;
    this.ignoreElytra = ignoreElytra2;
    BooleanSetting antiBreak2 =
        this.getBooleanSetting(StringTable.STR_ANTIBREAK).appendBoolean(false);

    antiBreak2.protectedString2 = StringTable.STR_ANTI_BREAK;
    this.antiBreak = antiBreak2;
    FloatSetting floatSetting;
    (floatSetting = this.getFloatSetting(StringTable.STR_DURABILITY)).z = 0.0F;
    floatSetting.width = 50.0F;
    FloatSetting floatSetting2;
    (floatSetting2 = floatSetting.appendFloat(10.0F)).active = true;
    this.durability = floatSetting2.append2(this.antiBreak, true);
    BooleanSetting useRightClick2 =
        this.getBooleanSetting(StringTable.STR_USERIGHTCLICK)
            .appendBoolean(true)
            .appendByte((byte) 1);

    useRightClick2.protectedString2 = StringTable.STR_USE_RIGHT_CLICK;
    this.useRightClick = useRightClick2;
    BooleanSetting instantRightClick2 =
        this.getBooleanSetting(StringTable.STR_INSTANTRIGHTCLICK)
            .appendBoolean(false)
            .appendByte((byte) 1)
            .append2(this.useRightClick, true);

    instantRightClick2.protectedString2 = StringTable.STR_INSTANT_RIGHT_CLICK;
    this.instantRightClick = instantRightClick2;
    BooleanSetting useTempHotbarSlot2 =
        this.getBooleanSetting(StringTable.STR_USETEMPHOTBARSLOT)
            .appendBoolean(true)
            .appendByte((byte) 1);

    useTempHotbarSlot2.protectedString2 = StringTable.STR_USE_TEMP_HOTBAR_SLOT;
    this.useTempHotbarSlot = useTempHotbarSlot2;
    IntSetting intSetting2;
    (intSetting2 = this.getIntSetting(StringTable.STR_TEMPHOTBARSLOT)).size = 1;
    intSetting2.length = 9;
    this.tempHotbarSlot =
        intSetting2
            .appendInt(9)
            .appendByte((byte) 1)
            .append2(this.useTempHotbarSlot, true)
            .withProtectedString(StringTable.STR_TEMP_HOTBAR_SLOT);
    BooleanSetting onlyWithOpenedInventory2 =
        this.getBooleanSetting(StringTable.STR_ONLYWITHOPENEDINVENTORY)
            .appendBoolean(false)
            .appendByte((byte) 1);

    onlyWithOpenedInventory2.protectedString2 = StringTable.STR_ONLY_WITH_OPENED_INVENTORY;
    this.onlyWithOpenedInventory = onlyWithOpenedInventory2;
  }

  public AutoArmor(AutoArmor autoArmor2) {
    super(autoArmor2);
    ModeSetting modeSetting2 = this.getModeSetting(StringTable.STR_PRIORITY);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {
          StringTable.STR_PROTECTION,
          StringTable.STR_FIRE,
          StringTable.STR_BLAST,
          StringTable.STR_PROJECTILE
        };

    modeSetting2.protectedStrings = protectedStrings2;
    ModeSetting autoArmor3;
    (autoArmor3 = modeSetting2.appendInt(0)).visible = true;
    autoArmor3.initialized = true;
    this.autoArmor = autoArmor3;
    IntSetting intSetting;
    (intSetting = this.getIntSetting(StringTable.STR_DELAY)).size = 50;
    intSetting.length = 180;
    this.delay = intSetting.appendInt(75);
    BooleanSetting ignoreElytra2 =
        this.getBooleanSetting(StringTable.STR_IGNOREELYTRA).appendBoolean(true);

    ignoreElytra2.protectedString2 = StringTable.STR_IGNORE_ELYTRA;
    this.ignoreElytra = ignoreElytra2;
    BooleanSetting antiBreak2 =
        this.getBooleanSetting(StringTable.STR_ANTIBREAK).appendBoolean(false);

    antiBreak2.protectedString2 = StringTable.STR_ANTI_BREAK;
    this.antiBreak = antiBreak2;
    FloatSetting floatSetting;
    (floatSetting = this.getFloatSetting(StringTable.STR_DURABILITY)).z = 0.0F;
    floatSetting.width = 50.0F;
    FloatSetting floatSetting2;
    (floatSetting2 = floatSetting.appendFloat(10.0F)).active = true;
    this.durability = floatSetting2.append2(this.antiBreak, true);
    BooleanSetting useRightClick2 =
        this.getBooleanSetting(StringTable.STR_USERIGHTCLICK)
            .appendBoolean(true)
            .appendByte((byte) 1);

    useRightClick2.protectedString2 = StringTable.STR_USE_RIGHT_CLICK;
    this.useRightClick = useRightClick2;
    BooleanSetting instantRightClick2 =
        this.getBooleanSetting(StringTable.STR_INSTANTRIGHTCLICK)
            .appendBoolean(false)
            .appendByte((byte) 1)
            .append2(this.useRightClick, true);

    instantRightClick2.protectedString2 = StringTable.STR_INSTANT_RIGHT_CLICK;
    this.instantRightClick = instantRightClick2;
    BooleanSetting useTempHotbarSlot2 =
        this.getBooleanSetting(StringTable.STR_USETEMPHOTBARSLOT)
            .appendBoolean(true)
            .appendByte((byte) 1);

    useTempHotbarSlot2.protectedString2 = StringTable.STR_USE_TEMP_HOTBAR_SLOT;
    this.useTempHotbarSlot = useTempHotbarSlot2;
    IntSetting intSetting2;
    (intSetting2 = this.getIntSetting(StringTable.STR_TEMPHOTBARSLOT)).size = 1;
    intSetting2.length = 9;
    this.tempHotbarSlot =
        intSetting2
            .appendInt(9)
            .appendByte((byte) 1)
            .append2(this.useTempHotbarSlot, true)
            .withProtectedString(StringTable.STR_TEMP_HOTBAR_SLOT);
    BooleanSetting onlyWithOpenedInventory2 =
        this.getBooleanSetting(StringTable.STR_ONLYWITHOPENEDINVENTORY)
            .appendBoolean(false)
            .appendByte((byte) 1);

    onlyWithOpenedInventory2.protectedString2 = StringTable.STR_ONLY_WITH_OPENED_INVENTORY;
    this.onlyWithOpenedInventory = onlyWithOpenedInventory2;
  }

  public Object getObject() {
    return null;
  }

  public boolean isActive() {
    if (super.moduleManager.elytraSwap != null
        && super.moduleManager.elytraSwap.initialized
        && super.moduleManager.elytraSwap.isActive3()) {
      return false;
    } else {
      return (!(super.moduleManager.autoTotem != null
          && super.moduleManager.autoTotem.initialized
          && super.moduleManager.autoTotem.isActive3()));
    }
  }

  public boolean isActive3() {
    AutoArmor autoArmor2;
    return (((autoArmor2 = (AutoArmor) this.append()) != null) && (autoArmor2.isActive3()));
  }
}
