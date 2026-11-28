package com.doomsdayclient.module.combat;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.combat.autoclicker.AutoClickerMode1_13;
import com.doomsdayclient.module.combat.autoclicker.AutoClickerMode1_14;
import com.doomsdayclient.module.combat.autoclicker.AutoClickerMode1_17;
import com.doomsdayclient.module.combat.autoclicker.AutoClickerMode1_8_9;
import com.doomsdayclient.module.combat.autoclicker.AutoClickerMode1_9;
import com.doomsdayclient.module.combat.triggerbot.ClickIntervalTimer;
import com.doomsdayclient.platform.probe.ProbeUtil;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.FloatSetting;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.setting.PrecisionFloatSetting;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public class AutoClicker extends ClientModule {
  public final ModeSetting autoClicker;
  public final BooleanSetting allowBreak;
  public final BooleanSetting whenUseHand;
  public final BooleanSetting onlySwordOrAxe;
  public final ModeSetting mode;
  public final PrecisionFloatSetting cPS18;
  public final FloatSetting doubleClickChance;
  public final PrecisionFloatSetting cooldown;
  public ProbeUtil probeUtil2;
  public ClickIntervalTimer clickIntervalTimer;
  public byte tag;
  public byte opcode;
  public byte flags;
  public byte state;

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public static AutoClicker getAutoClicker(ModuleManager moduleManager2) {
    return new AutoClicker(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    AutoClicker moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_8_9)) {
        moduleFactory3 = (AutoClicker) createObject(AutoClickerMode1_8_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (AutoClicker) createObject(AutoClickerMode1_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (AutoClicker) createObject(AutoClickerMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (AutoClicker) createObject(AutoClickerMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (AutoClicker) createObject(AutoClickerMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(AutoClicker.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  private AutoClicker(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_AUTOCLICKER, (byte) 3);
    ModeSetting modeSetting = this.getModeSetting(StringTable.STR_HITSMODE);
    ProtectedString protectedString22 = StringTable.STR_HITS_MODE;
    ModeSetting autoClicker2 = modeSetting;
    modeSetting.protectedString2 = protectedString22;
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {
          StringTable.STR_ALWAYS, StringTable.STR_ONLY_CRITS, StringTable.STR_PRIORITIZE_CRITS
        };
    autoClicker2.protectedStrings = protectedStrings2;
    autoClicker2.visible = true;
    autoClicker2.initialized = true;
    this.autoClicker = autoClicker2;
    BooleanSetting allowBreak2 =
        this.getBooleanSetting(StringTable.STR_ALLOWBREAK).appendBoolean(true);
    protectedString22 = StringTable.STR_ALLOW_BREAK;

    allowBreak2.protectedString2 = protectedString22;
    this.allowBreak = allowBreak2;
    this.whenUseHand =
        this.getBooleanSetting(StringTable.STR_WHEN_USE_HAND)
            .appendBoolean(false)
            .appendProtectedString(StringTable.STR_ATTACK_WHEN_EATING_DRINKING_BLOCKI);
    BooleanSetting booleanSetting4 = this.getBooleanSetting(StringTable.STR_ONLYSWORDORAXE);
    protectedString22 = StringTable.STR_ONLY_WEAPON;

    booleanSetting4.protectedString2 = protectedString22;
    this.onlySwordOrAxe = booleanSetting4.appendBoolean(false);
    this.probeUtil2 = new ProbeUtil();
    this.clickIntervalTimer = new ClickIntervalTimer();
    this.tag = -1;
    this.opcode = -1;
    this.flags = -1;
    this.state = -1;
    if (moduleManager2.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_8, MinecraftVersion.V1_8_9)) {
      PrecisionFloatSetting precisionFloatSetting;
      (precisionFloatSetting =
                  this.getPrecisionFloatSett(StringTable.STR_CPS1_8)
                      .appendProtectedString2(StringTable.STR_CPS)
                      .append(11.0F, 11.0F))
              .height =
          1.0F;
      precisionFloatSetting.yaw = 30.0F;
      this.cPS18 = precisionFloatSetting.append().configure();
      FloatSetting floatSetting2 = this.getFloatSetting(StringTable.STR_DOUBLECLICKCHANCE);
      protectedString22 = StringTable.STR_DOUBLE_CLICK_CHANCE;

      floatSetting2.protectedString2 = protectedString22;
      FloatSetting doubleClickChance2;
      (doubleClickChance2 = floatSetting2.appendFloat(0.0F)).z = 0.0F;
      doubleClickChance2.width = 100.0F;
      doubleClickChance2.active = true;
      this.doubleClickChance = doubleClickChance2;
      this.cooldown = null;
      this.mode = null;
    } else {
      this.tag = 0;
      this.opcode = 1;
      this.flags = 2;
      modeSetting = this.getModeSetting(StringTable.STR_MODE2);
      ProtectedString[] protectedStrings3 =
          new ProtectedString[] {
            StringTable.STR_COOLDOWN, StringTable.STR_CPS, StringTable.protectedString33
          };
      autoClicker2 = modeSetting;
      modeSetting.protectedStrings = protectedStrings3;
      ModeSetting mode2;
      (mode2 = autoClicker2.appendInt(0)).visible = true;
      mode2.initialized = true;
      this.mode = mode2;
      PrecisionFloatSetting precisionFloatSetting2;
      (precisionFloatSetting2 =
                  this.getPrecisionFloatSett(StringTable.STR_COOLDOWN)
                      .appendProtectedString2(StringTable.STR_COOLDOWN)
                      .append(90.0F, 120.0F))
              .height =
          75.0F;
      precisionFloatSetting2.yaw = 200.0F;
      this.cooldown = precisionFloatSetting2.build().build(this.mode, 0, 2);
      PrecisionFloatSetting precisionFloatSetting3;
      (precisionFloatSetting3 =
                  this.getPrecisionFloatSett(StringTable.STR_CPS)
                      .appendProtectedString2(StringTable.STR_CPS)
                      .append(8.0F, 8.0F))
              .height =
          1.0F;
      precisionFloatSetting3.yaw = 30.0F;
      this.cPS18 = precisionFloatSetting3.append().build(this.mode, 1).configure();
      FloatSetting floatSetting4 = this.getFloatSetting(StringTable.STR_DOUBLECLICKCHANCE);
      protectedString22 = StringTable.STR_DOUBLE_CLICK_CHANCE;

      floatSetting4.protectedString2 = protectedString22;
      FloatSetting floatSetting5;
      (floatSetting5 = floatSetting4.appendFloat(0.0F)).z = 0.0F;
      floatSetting5.width = 100.0F;
      floatSetting5.active = true;
      this.doubleClickChance = floatSetting5.build(this.mode, 1);
    }
  }

  public AutoClicker(AutoClicker autoClicker2) {
    super(autoClicker2);
    ModeSetting autoClicker3 = this.getModeSetting(StringTable.STR_HITSMODE);

    autoClicker3.protectedString2 = StringTable.STR_HITS_MODE;
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {
          StringTable.STR_ALWAYS, StringTable.STR_ONLY_CRITS, StringTable.STR_PRIORITIZE_CRITS
        };
    autoClicker3.protectedStrings = protectedStrings2;
    autoClicker3.visible = true;
    autoClicker3.initialized = true;
    this.autoClicker = autoClicker3;
    BooleanSetting allowBreak2 =
        this.getBooleanSetting(StringTable.STR_ALLOWBREAK).appendBoolean(true);

    allowBreak2.protectedString2 = StringTable.STR_ALLOW_BREAK;
    this.allowBreak = allowBreak2;
    this.whenUseHand =
        this.getBooleanSetting(StringTable.STR_WHEN_USE_HAND)
            .appendBoolean(false)
            .appendProtectedString(StringTable.STR_ATTACK_WHEN_EATING_DRINKING_BLOCKI);
    BooleanSetting booleanSetting4 = this.getBooleanSetting(StringTable.STR_ONLYSWORDORAXE);

    booleanSetting4.protectedString2 = StringTable.STR_ONLY_WEAPON;
    this.onlySwordOrAxe = booleanSetting4.appendBoolean(false);
    this.probeUtil2 = new ProbeUtil();
    this.clickIntervalTimer = new ClickIntervalTimer();
    this.tag = -1;
    this.opcode = -1;
    this.flags = -1;
    this.state = -1;
    this.cPS18 = autoClicker2.cPS18;
    this.cooldown = autoClicker2.cooldown;
    this.mode = autoClicker2.mode;
    this.doubleClickChance = autoClicker2.doubleClickChance;
  }

  public Object getObject() {
    AutoClicker autoClicker2;
    return (autoClicker2 = (AutoClicker) this.append()) != null ? autoClicker2.getObject() : null;
  }

  public boolean matchesObject5(Object value) {
    return (super.moduleManager.shieldBreaker != null
        && super.moduleManager.shieldBreaker.initialized
        && super.moduleManager.shieldBreaker.matchesObject5(value));
  }

  public boolean isActive() {
    return (super.moduleManager.shieldBreaker != null
        && super.moduleManager.shieldBreaker.initialized
        && super.moduleManager.shieldBreaker.isActive());
  }

  public void execute2() {
    if (super.moduleManager.shieldBreaker != null
        && super.moduleManager.shieldBreaker.initialized) {
      super.moduleManager.shieldBreaker.clearState();
    }
  }

  @Override
  public float getFloat() {
    return 132.0F;
  }

  @Override
  public float createFloat() {
    return 132.0F;
  }

  public boolean matchesBoolean(boolean flag, boolean flag2) {
    AutoClicker autoClicker2;
    return (autoClicker2 = (AutoClicker) this.append()) != null
        ? autoClicker2.matchesBoolean(flag, flag2)
        : flag2;
  }
}
