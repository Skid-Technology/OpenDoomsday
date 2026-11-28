package com.doomsdayclient.module.combat;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.combat.refill.RefillMode1_13;
import com.doomsdayclient.module.combat.refill.RefillMode1_14;
import com.doomsdayclient.module.combat.refill.RefillMode1_17;
import com.doomsdayclient.module.combat.refill.RefillMode1_8;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.FloatSetting;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.setting.KeybindSetting;
import com.doomsdayclient.setting.RangeIntSetting;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.math.MathHelper;

public class Refill extends ClientModule {
  public RangeIntSetting refill;
  public BooleanSetting onlyWithOpenInventory;
  public BooleanSetting bindMode;
  public KeybindSetting refillBind;
  public FloatSetting missChance;
  public FloatSetting doubleClickChance;
  public IntSetting emptyHotbarSlots;

  public static Refill getRefill(ModuleManager moduleManager2) {
    return new Refill(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    Refill moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (Refill) createObject(RefillMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (Refill) createObject(RefillMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (Refill) createObject(RefillMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (Refill) createObject(RefillMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(Refill.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  private Refill(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_REFILL, (byte) 3);
    RangeIntSetting rangeIntSetting;
    (rangeIntSetting = this.getRangeIntSetting(StringTable.STR_DELAY)).capacity = 0;
    rangeIntSetting.offset = 500;
    this.refill = rangeIntSetting.append(100, 100);
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_ONLYWITHOPENINVENTORY);

    booleanSetting3.protectedString2 = StringTable.STR_ONLY_WITH_OPEN_INVENTORY;
    this.onlyWithOpenInventory = booleanSetting3.appendByte((byte) 1);
    BooleanSetting bindMode2 = this.getBooleanSetting(StringTable.STR_BINDMODE);

    bindMode2.protectedString2 = StringTable.STR_BIND_MODE;
    this.bindMode = bindMode2;
    this.refillBind =
        this.findKeybindSetting(StringTable.STR_REFILLBIND)
            .appendProtectedString2(StringTable.STR_REFILL_BIND)
            .build(this.bindMode, true);
    FloatSetting floatSetting2 = this.getFloatSetting(StringTable.STR_MISSCHANCE);

    floatSetting2.protectedString2 = StringTable.STR_MISS_CHANCE;
    floatSetting2.active = true;
    floatSetting2.z = 0.0F;
    floatSetting2.width = 50.0F;
    this.missChance = floatSetting2.appendByte((byte) 1);
    FloatSetting floatSetting4 = this.getFloatSetting(StringTable.STR_DOUBLECLICKCHANCE);

    floatSetting4.protectedString2 = StringTable.STR_DOUBLE_CLICK_CHANCE;
    floatSetting4.active = true;
    floatSetting4.z = 0.0F;
    floatSetting4.width = 50.0F;
    this.doubleClickChance = floatSetting4.appendByte((byte) 1);
    IntSetting intSetting;
    (intSetting =
                this.getIntSetting(StringTable.STR_EMPTYHOTBARSLOTS)
                    .withProtectedString(StringTable.STR_REFILL_IF_YOU_HAVE_EMTPY_SLOTS_IN))
            .size =
        1;
    intSetting.length = 8;
    this.emptyHotbarSlots =
        intSetting.appendInt(1).appendByte((byte) 1).build(this.bindMode, false);
  }

  public Refill(Refill refill2) {
    super(refill2);
    RangeIntSetting rangeIntSetting;
    (rangeIntSetting = this.getRangeIntSetting(StringTable.STR_DELAY)).capacity = 0;
    rangeIntSetting.offset = 500;
    this.refill = rangeIntSetting.append(100, 100);
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_ONLYWITHOPENINVENTORY);

    booleanSetting3.protectedString2 = StringTable.STR_ONLY_WITH_OPEN_INVENTORY;
    this.onlyWithOpenInventory = booleanSetting3.appendByte((byte) 1);
    BooleanSetting bindMode2 = this.getBooleanSetting(StringTable.STR_BINDMODE);

    bindMode2.protectedString2 = StringTable.STR_BIND_MODE;
    this.bindMode = bindMode2;
    this.refillBind =
        this.findKeybindSetting(StringTable.STR_REFILLBIND)
            .appendProtectedString2(StringTable.STR_REFILL_BIND)
            .build(this.bindMode, true);
    FloatSetting floatSetting2 = this.getFloatSetting(StringTable.STR_MISSCHANCE);

    floatSetting2.protectedString2 = StringTable.STR_MISS_CHANCE;
    floatSetting2.active = true;
    floatSetting2.z = 0.0F;
    floatSetting2.width = 50.0F;
    this.missChance = floatSetting2.appendByte((byte) 1);
    FloatSetting floatSetting4 = this.getFloatSetting(StringTable.STR_DOUBLECLICKCHANCE);

    floatSetting4.protectedString2 = StringTable.STR_DOUBLE_CLICK_CHANCE;
    floatSetting4.active = true;
    floatSetting4.z = 0.0F;
    floatSetting4.width = 50.0F;
    this.doubleClickChance = floatSetting4.appendByte((byte) 1);
    IntSetting intSetting;
    (intSetting =
                this.getIntSetting(StringTable.STR_EMPTYHOTBARSLOTS)
                    .withProtectedString(StringTable.STR_REFILL_IF_YOU_HAVE_EMTPY_SLOTS_IN))
            .size =
        1;
    intSetting.length = 8;
    this.emptyHotbarSlots =
        intSetting.appendInt(1).appendByte((byte) 1).build(this.bindMode, false);
  }

  @Override
  public void setKeyNameRegistry(KeyNameRegistry keyNameRegistry) {
    if (keyNameRegistry == this.refillBind.getKeyNameRegistry()) {
      this.execute2();
    }
  }

  public void execute2() {
    Refill refill2;
    if ((refill2 = (Refill) this.append()) != null) {
      refill2.execute2();
    }
  }

  public boolean isActive() {
    Refill refill2;
    return (((refill2 = (Refill) this.append()) != null) && (refill2.isActive()));
  }

  public double createDouble(int intValue, int intValue2) {
    int sum = intValue % 9 + 1;
    intValue = intValue / 9 + 1;
    int sum2 = intValue2 % 9 + 1;
    intValue2 = intValue2 / 9 + 1;
    sum -= sum2;
    intValue -= intValue2;
    return MathHelper.getDouble7(sum * sum + intValue * intValue);
  }
}
