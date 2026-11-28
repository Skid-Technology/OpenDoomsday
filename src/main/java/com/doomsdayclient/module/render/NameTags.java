package com.doomsdayclient.module.render;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ConfigSectionSerializable;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.render.font.FontDescriptor;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.ButtonSetting;
import com.doomsdayclient.setting.ColorSetting;
import com.doomsdayclient.setting.FloatSetting;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.setting.MultiSelectSetting;
import com.doomsdayclient.text.GlyphRangeFilter;
import com.doomsdayclient.text.GlyphSequence;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastHashMap;
import com.doomsdayclient.util.math.MathHelper;

public class NameTags extends ClientModule implements ConfigSectionSerializable {
  public static final int COUNT = 0;
  public static final int SIZE = 1;
  public static final int LENGTH = 2;
  public static final int CAPACITY = 3;
  public ModeSetting nameTags;
  public BooleanSetting items;
  public BooleanSetting enchants;
  public BooleanSetting effects;
  public ModeSetting healthMode;
  public ModeSetting healthResolve;
  public BooleanSetting ping;
  public BooleanSetting gamemode;
  public BooleanSetting username;
  public BooleanSetting distance2;
  public BooleanSetting booleanSetting2;
  public BooleanSetting ignoreSelf;
  public BooleanSetting friends;
  public BooleanSetting disableMinecraftNameTag;
  public FloatSetting maxDistance;
  public FloatSetting yOffset;
  public FloatSetting textScale;
  public FloatSetting itemsScale;
  public FloatSetting effectsScale;
  public ButtonSetting arial;
  public ModeSetting scaleMode;
  public BooleanSetting stabilizationScale;
  public FloatSetting minFixedDistanceScale;
  public FloatSetting maxFixedDistanceScale;
  public BooleanSetting booleanSetting3;
  public MultiSelectSetting itemsSplitter;
  public BooleanSetting skipEmpty;
  public BooleanSetting applyEnchants;
  public ModeSetting enchantsLang;
  public FloatSetting enchantsOffset;
  public ModeSetting durability;
  public BooleanSetting colorize;
  public MultiSelectSetting effectSplitter;
  public ModeSetting colorDecode;
  public MultiSelectSetting colorsSplitter;
  public ColorSetting background;
  public ColorSetting border;
  public ProtectedCharSequence protectedCharSequence;
  public ProtectedCharSequence protectedCharSequence2;
  public ProtectedCharSequence protectedCharSequence3;
  public ProtectedCharSequence protectedCharSequence4;
  public GlyphRangeFilter glyphRangeFilter;
  public GlyphSequence glyphSequence;
  public static FastHashMap fastHashMap;

  static {
    (fastHashMap = new FastHashMap())
        .createObject(
            StringTable.STR_ENCHANTMENT_MINECRAFT_AQUA_AFFINIT, StringTable.STR_AQUA_AFFINITY);
    fastHashMap.createObject(
        StringTable.STR_ENCHANTMENT_MINECRAFT_BANE_OF_ARTH, StringTable.STR_BANE_OF_ARTHROPODS);
    fastHashMap.createObject(
        StringTable.STR_ENCHANTMENT_MINECRAFT_BINDING_CURS, StringTable.STR_CURSE_OF_BINDING);
    fastHashMap.createObject(
        StringTable.STR_ENCHANTMENT_MINECRAFT_BLAST_PROTEC, StringTable.STR_BLAST_PROTECTION);
    fastHashMap.createObject(StringTable.STR_ENCHANTMENT_MINECRAFT_BREACH, StringTable.STR_BREACH);
    fastHashMap.createObject(
        StringTable.STR_ENCHANTMENT_MINECRAFT_CHANNELING, StringTable.protectedString11);
    fastHashMap.createObject(
        StringTable.STR_ENCHANTMENT_MINECRAFT_DENSITY, StringTable.STR_DENSITY);
    fastHashMap.createObject(StringTable.protectedString52, StringTable.STR_DEPTH_STRIDER);
    fastHashMap.createObject(
        StringTable.STR_ENCHANTMENT_MINECRAFT_EFFICIENCY, StringTable.STR_EFFICIENCY);
    fastHashMap.createObject(
        StringTable.STR_ENCHANTMENT_MINECRAFT_FEATHER_FALL, StringTable.STR_FEATHER_FALLING);
    fastHashMap.createObject(
        StringTable.STR_ENCHANTMENT_MINECRAFT_FIRE_ASPECT, StringTable.STR_FIRE_ASPECT);
    fastHashMap.createObject(
        StringTable.STR_ENCHANTMENT_MINECRAFT_FIRE_PROTECT, StringTable.STR_FIRE_PROTECTION);
    fastHashMap.createObject(StringTable.STR_ENCHANTMENT_MINECRAFT_FLAME, StringTable.STR_FLAME);
    fastHashMap.createObject(
        StringTable.STR_ENCHANTMENT_MINECRAFT_FORTUNE, StringTable.STR_FORTUNE);
    fastHashMap.createObject(
        StringTable.STR_ENCHANTMENT_MINECRAFT_FROST_WALKER, StringTable.STR_FROST_WALKER);
    fastHashMap.createObject(
        StringTable.STR_ENCHANTMENT_MINECRAFT_IMPALING, StringTable.STR_IMPALING);
    fastHashMap.createObject(
        StringTable.STR_ENCHANTMENT_MINECRAFT_INFINITY, StringTable.STR_INFINITY);
    fastHashMap.createObject(
        StringTable.STR_ENCHANTMENT_MINECRAFT_KNOCKBACK, StringTable.STR_KNOCKBACK);
    fastHashMap.createObject(
        StringTable.STR_ENCHANTMENT_MINECRAFT_LOOTING, StringTable.STR_LOOTING);
    fastHashMap.createObject(
        StringTable.STR_ENCHANTMENT_MINECRAFT_LOYALTY, StringTable.STR_LOYALTY);
    fastHashMap.createObject(
        StringTable.STR_ENCHANTMENT_MINECRAFT_LUCK_OF_THE, StringTable.STR_LUCK_OF_THE_SEA);
    fastHashMap.createObject(StringTable.STR_ENCHANTMENT_MINECRAFT_LURE, StringTable.STR_LURE);
    fastHashMap.createObject(
        StringTable.STR_ENCHANTMENT_MINECRAFT_MENDING, StringTable.STR_MENDING);
    fastHashMap.createObject(
        StringTable.STR_ENCHANTMENT_MINECRAFT_MULTISHOT, StringTable.STR_MULTISHOT);
    fastHashMap.createObject(
        StringTable.STR_ENCHANTMENT_MINECRAFT_PIERCING, StringTable.STR_PIERCING);
    fastHashMap.createObject(StringTable.STR_ENCHANTMENT_MINECRAFT_POWER, StringTable.STR_POWER);
    fastHashMap.createObject(
        StringTable.STR_ENCHANTMENT_MINECRAFT_PROJECTILE_P, StringTable.STR_PROJECTILE_PROTECTION);
    fastHashMap.createObject(
        StringTable.STR_ENCHANTMENT_MINECRAFT_PROTECTION, StringTable.STR_PROTECTION);
    fastHashMap.createObject(StringTable.STR_ENCHANTMENT_MINECRAFT_PUNCH, StringTable.STR_PUNCH);
    fastHashMap.createObject(
        StringTable.STR_ENCHANTMENT_MINECRAFT_QUICK_CHARGE, StringTable.STR_QUICK_CHARGE);
    fastHashMap.createObject(
        StringTable.STR_ENCHANTMENT_MINECRAFT_RESPIRATION, StringTable.STR_RESPIRATION);
    fastHashMap.createObject(
        StringTable.STR_ENCHANTMENT_MINECRAFT_RIPTIDE, StringTable.STR_RIPTIDE);
    fastHashMap.createObject(
        StringTable.STR_ENCHANTMENT_MINECRAFT_SHARPNESS, StringTable.STR_SHARPNESS);
    fastHashMap.createObject(
        StringTable.STR_ENCHANTMENT_MINECRAFT_SILK_TOUCH, StringTable.STR_SILK_TOUCH);
    fastHashMap.createObject(StringTable.STR_ENCHANTMENT_MINECRAFT_SMITE, StringTable.STR_SMITE);
    fastHashMap.createObject(
        StringTable.STR_ENCHANTMENT_MINECRAFT_SOUL_SPEED, StringTable.STR_SOUL_SPEED);
    fastHashMap.createObject(
        StringTable.STR_ENCHANTMENT_MINECRAFT_SWEEPING_EDG, StringTable.STR_SWEEPING_EDGE);
    fastHashMap.createObject(
        StringTable.STR_ENCHANTMENT_MINECRAFT_SWIFT_SNEAK, StringTable.STR_SWIFT_SNEAK);
    fastHashMap.createObject(StringTable.STR_ENCHANTMENT_MINECRAFT_THORNS, StringTable.STR_THORNS);
    fastHashMap.createObject(
        StringTable.STR_ENCHANTMENT_MINECRAFT_UNBREAKING, StringTable.STR_UNBREAKING);
    fastHashMap.createObject(
        StringTable.STR_ENCHANTMENT_MINECRAFT_VANISHING_CU, StringTable.STR_CURSE_OF_VANISHING);
    fastHashMap.createObject(
        StringTable.STR_ENCHANTMENT_MINECRAFT_WIND_BURST, StringTable.STR_WIND_BURST);
  }

  private BooleanSetting readBooleanSetting() {
    return null;
  }

  private NameTags(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_NAMETAGS, (byte) 6);
    ModeSetting nameTags2 = this.getModeSetting(StringTable.STR_NAME);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_FORMAT, StringTable.STR_RAW};

    nameTags2.protectedStrings = protectedStrings2;
    nameTags2.initialized = true;
    nameTags2.visible = true;
    this.nameTags = nameTags2;
    this.items = this.getBooleanSetting(StringTable.STR_ITEMS).appendBoolean(true);
    this.enchants =
        this.getBooleanSetting(StringTable.STR_ENCHANTS)
            .appendBoolean(false)
            .append2(this.items, true);
    this.effects = this.getBooleanSetting(StringTable.STR_EFFECTS).appendBoolean(false);
    ModeSetting healthMode2 = this.getModeSetting(StringTable.STR_HEALTHMODE).appendInt(0);

    healthMode2.protectedString2 = StringTable.STR_HEALTH;
    protectedStrings2 =
        new ProtectedString[] {
          StringTable.STR_PLAYER_S, StringTable.STR_RELATIVE, StringTable.STR_NONE2
        };
    healthMode2.protectedStrings = protectedStrings2;
    healthMode2.initialized = true;
    healthMode2.visible = true;
    this.healthMode = healthMode2;
    ModeSetting modeSetting2 = this.getModeSetting(StringTable.STR_HEALTHRESOLVE);
    protectedStrings2 =
        new ProtectedString[] {
          StringTable.STR_AUTO,
          StringTable.STR_DEFAULT2,
          StringTable.STR_BELOW_NAME,
          StringTable.STR_TAB2
        };

    modeSetting2.protectedStrings = protectedStrings2;
    ModeSetting modeSetting3;
    (modeSetting3 = modeSetting2.append(this.items, true)).initialized = true;
    ModeSetting healthResolve2;
    (healthResolve2 = modeSetting3.append2(this.healthMode, 0, 1).appendByte((byte) 1)).visible =
        true;

    healthResolve2.protectedString2 = StringTable.STR_HEALTH_RESOLVE;
    this.healthResolve = healthResolve2;
    this.ping = this.getBooleanSetting(StringTable.STR_PING).appendBoolean(true);
    this.gamemode = this.getBooleanSetting(StringTable.STR_GAMEMODE).appendBoolean(false);
    this.username = this.getBooleanSetting(StringTable.STR_USERNAME).appendBoolean(true);
    this.distance2 = this.getBooleanSetting(StringTable.STR_DISTANCE).appendBoolean(false);
    this.booleanSetting2 = this.readBooleanSetting();
    BooleanSetting booleanSetting5 = this.getBooleanSetting(StringTable.STR_IGNORESELF);

    booleanSetting5.protectedString2 = StringTable.STR_IGNORE_SELF;
    this.ignoreSelf = booleanSetting5.appendBoolean(false).appendByte((byte) 1);
    this.friends =
        this.getBooleanSetting(StringTable.STR_FRIENDS).appendBoolean(true).appendByte((byte) 1);
    BooleanSetting booleanSetting7 =
        this.getBooleanSetting(StringTable.STR_DISABLEMINECRAFTNAMETAG);

    booleanSetting7.protectedString2 = StringTable.STR_DISABLE_MINECRAFT_NAMETAG;
    this.disableMinecraftNameTag = booleanSetting7.appendBoolean(true).appendByte((byte) 1);
    FloatSetting floatSetting2 = this.getFloatSetting(StringTable.STR_MAXDISTANCE);

    floatSetting2.protectedString2 = StringTable.STR_MAX_DISTANCE;
    floatSetting2.z = 10.0F;
    floatSetting2.width = 120.0F;
    FloatSetting floatSetting4 = floatSetting2.withFloat(120.0F);

    floatSetting4.protectedString4 = StringTable.STR_INFINITY;
    this.maxDistance = floatSetting4.appendFloat(120.0F).appendByte((byte) 1);
    FloatSetting floatSetting5;
    (floatSetting5 = this.getFloatSetting(StringTable.STR_YOFFSET).appendFloat(0.0F)).z = -1.0F;
    floatSetting5.width = 1.0F;
    this.yOffset = floatSetting5.appendByte((byte) 1);
    FloatSetting textScale2;
    (textScale2 = this.getFloatSetting(StringTable.STR_TEXTSCALE).appendFloat(1.0F)).z = 0.25F;
    textScale2.width = 3.0F;
    this.textScale = textScale2;
    FloatSetting floatSetting6;
    (floatSetting6 = this.getFloatSetting(StringTable.STR_ITEMSSCALE).appendFloat(1.0F)).z = 0.25F;
    floatSetting6.width = 2.0F;
    this.itemsScale = floatSetting6.append2(this.items, true);
    FloatSetting floatSetting7;
    (floatSetting7 = this.getFloatSetting(StringTable.STR_EFFECTSSCALE).appendFloat(1.0F)).z =
        0.25F;
    floatSetting7.width = 2.0F;
    this.effectsScale = floatSetting7.append2(this.effects, true);
    this.arial =
        this.getButtonSetting(StringTable.STR_FONT)
            .append(new FontDescriptor(StringTable.STR_ARIAL, 0, 48), StringTable.STR_ARIAL)
            .appendByte((byte) 1);
    ModeSetting modeSetting4 = this.getModeSetting(StringTable.STR_SCALEMODE).appendInt(0);

    modeSetting4.protectedString2 = StringTable.STR_SCALE_MODE;
    protectedStrings2 =
        new ProtectedString[] {
          StringTable.STR_STATIC, StringTable.STR_DISTANCE, StringTable.STR_FOV
        };
    modeSetting4.protectedStrings = protectedStrings2;
    ModeSetting scaleMode2;
    (scaleMode2 = modeSetting4.appendByte((byte) 1)).visible = true;
    scaleMode2.initialized = true;
    this.scaleMode = scaleMode2;
    BooleanSetting stabilizationScale2 =
        this.getBooleanSetting(StringTable.STR_STABILIZATIONSCALE)
            .appendBoolean(true)
            .appendByte((byte) 1)
            .append2(this.scaleMode, 1);

    stabilizationScale2.protectedString2 = StringTable.STR_STABILIZATION_SCALE;
    this.stabilizationScale = stabilizationScale2;
    FloatSetting floatSetting8;
    (floatSetting8 = this.getFloatSetting(StringTable.STR_MINFIXEDDISTANCESCALE).appendFloat(10.0F))
            .z =
        1.0F;
    floatSetting8.width = 25.0F;

    floatSetting8.protectedString2 = StringTable.STR_MINIMAL_FIXED_DISTANCE_SCALE;
    this.minFixedDistanceScale =
        floatSetting8
            .appendByte((byte) 1)
            .append2(this.scaleMode, 1)
            .append2(this.stabilizationScale, true);
    FloatSetting floatSetting9;
    (floatSetting9 = this.getFloatSetting(StringTable.STR_MAXFIXEDDISTANCESCALE).appendFloat(25.0F))
            .z =
        10.0F;
    floatSetting9.width = 50.0F;

    floatSetting9.protectedString2 = StringTable.STR_MAXIMUM_FIXED_DISTANCE_SCALE;
    this.maxFixedDistanceScale =
        floatSetting9
            .appendByte((byte) 1)
            .append2(this.scaleMode, 1)
            .append2(this.stabilizationScale, true);
    this.booleanSetting3 = this.buildBooleanSetting();
    this.itemsSplitter =
        this.getMultiSelectSetting(StringTable.STR_ITEMSSPLITTER)
            .append(this.items, true)
            .appendByte((byte) 1)
            .appendProtectedString2(StringTable.STR_ITEMS);
    BooleanSetting skipEmpty2 =
        this.getBooleanSetting(StringTable.STR_SKIPEMPTY)
            .appendBoolean(true)
            .append2(this.items, true)
            .appendByte((byte) 1);

    skipEmpty2.protectedString2 = StringTable.STR_SKIP_EMPTY_ITEMS;
    this.skipEmpty = skipEmpty2;
    BooleanSetting applyEnchants2 =
        this.getBooleanSetting(StringTable.STR_APPLYENCHANTS)
            .appendBoolean(false)
            .append2(this.items, true)
            .append2(this.enchants, true)
            .appendByte((byte) 1);

    applyEnchants2.protectedString2 = StringTable.STR_ONLY_APPLICABLE_ENCHANTMENTS;
    this.applyEnchants = applyEnchants2;
    ModeSetting modeSetting5 = this.getModeSetting(StringTable.STR_ENCHANTSLANG);
    protectedStrings2 = new ProtectedString[] {StringTable.STR_MINECRAFT, StringTable.STR_ENG};

    modeSetting5.protectedStrings = protectedStrings2;

    modeSetting5.protectedString2 = StringTable.STR_ENCHANTS_LANGUAGE;
    ModeSetting modeSetting6;
    (modeSetting6 = modeSetting5.append(this.items, true)).initialized = true;
    ModeSetting enchantsLang2;
    (enchantsLang2 = modeSetting6.append(this.enchants, true).appendByte((byte) 1)).visible = true;
    this.enchantsLang = enchantsLang2;
    FloatSetting floatSetting10;
    (floatSetting10 = this.getFloatSetting(StringTable.STR_ENCHANTSOFFSET).appendFloat(0.0F)).z =
        0.0F;
    floatSetting10.width = 1.0F;

    floatSetting10.protectedString2 = StringTable.STR_ENCHANTS_OFFSET;
    this.enchantsOffset = floatSetting10.appendByte((byte) 1).append2(this.items, true);
    ModeSetting modeSetting7 = this.getModeSetting(StringTable.STR_DURABILITY);
    protectedStrings2 =
        new ProtectedString[] {
          StringTable.STR_OFF,
          StringTable.STR_LINE,
          StringTable.STR_SYMBOL_25,
          StringTable.protectedString27
        };

    modeSetting7.protectedStrings = protectedStrings2;
    ModeSetting modeSetting8;
    (modeSetting8 = modeSetting7.appendInt(1)).visible = true;
    modeSetting8.initialized = true;
    this.durability = modeSetting8.append(this.items, true).appendByte((byte) 1);
    this.colorize =
        this.getBooleanSetting(StringTable.STR_COLORIZE)
            .appendBoolean(true)
            .append2(this.durability, 2, 3)
            .append2(this.items, true)
            .appendByte((byte) 1);
    this.effectSplitter =
        this.getMultiSelectSetting(StringTable.STR_EFFECTSPLITTER)
            .append(this.effects, true)
            .appendByte((byte) 1)
            .appendProtectedString2(StringTable.STR_EFFECTS);
    ModeSetting modeSetting9 = this.getModeSetting(StringTable.STR_COLORDECODE);

    modeSetting9.protectedString2 = StringTable.STR_COLOR_DECODE;
    protectedStrings2 =
        new ProtectedString[] {
          StringTable.STR_OFF2,
          StringTable.STR_1_8_1_19_3,
          StringTable.STR_1_19_4_1_20_4,
          StringTable.STR_1_20_52
        };
    modeSetting9.protectedStrings = protectedStrings2;
    ModeSetting modeSetting10;
    (modeSetting10 = modeSetting9.appendInt(1)).initialized = true;
    modeSetting10.visible = true;
    this.colorDecode = modeSetting10.appendByte((byte) 1);
    this.colorsSplitter =
        this.getMultiSelectSetting(StringTable.STR_COLORSSPLITTER)
            .appendProtectedString2(StringTable.STR_COLORS);
    this.background = this.getColorSetting(StringTable.STR_BACKGROUND).append(0, 0, 0, 127);
    this.border = this.getColorSetting(StringTable.STR_BORDER).append(0, 0, 0, 255);
    this.protectedCharSequence = StringTable.STR_A3;
    this.protectedCharSequence2 = StringTable.STR_C5;
    this.protectedCharSequence3 = StringTable.STR_SP2;
    this.protectedCharSequence4 = StringTable.STR_S2;
    this.glyphRangeFilter = new GlyphRangeFilter();
    this.glyphSequence = new GlyphSequence();
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  private BooleanSetting buildBooleanSetting() {
    if (ClientState.dirty) {
      return null;
    } else {
      BooleanSetting booleanSetting5 =
          this.getBooleanSetting(StringTable.STR_CACHEDRENDER)
              .appendBoolean(false)
              .appendByte((byte) 1);

      booleanSetting5.protectedString2 = StringTable.STR_CACHED_RENDER_EXPERIMENTAL;
      return booleanSetting5;
    }
  }

  public final boolean isActive() {
    return (this.booleanSetting3 != null && this.booleanSetting3.isActive());
  }

  public NameTags(NameTags nameTags2) {
    super(nameTags2);
    ModeSetting nameTags3 = this.getModeSetting(StringTable.STR_NAME);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_FORMAT, StringTable.STR_RAW};

    nameTags3.protectedStrings = protectedStrings2;
    nameTags3.initialized = true;
    nameTags3.visible = true;
    this.nameTags = nameTags3;
    this.items = this.getBooleanSetting(StringTable.STR_ITEMS).appendBoolean(true);
    this.enchants =
        this.getBooleanSetting(StringTable.STR_ENCHANTS)
            .appendBoolean(false)
            .append2(this.items, true);
    this.effects = this.getBooleanSetting(StringTable.STR_EFFECTS).appendBoolean(false);
    ModeSetting healthMode2 = this.getModeSetting(StringTable.STR_HEALTHMODE).appendInt(0);

    healthMode2.protectedString2 = StringTable.STR_HEALTH;
    protectedStrings2 =
        new ProtectedString[] {
          StringTable.STR_PLAYER_S, StringTable.STR_RELATIVE, StringTable.STR_NONE2
        };
    healthMode2.protectedStrings = protectedStrings2;
    healthMode2.initialized = true;
    healthMode2.visible = true;
    this.healthMode = healthMode2;
    ModeSetting modeSetting2 = this.getModeSetting(StringTable.STR_HEALTHRESOLVE);
    protectedStrings2 =
        new ProtectedString[] {
          StringTable.STR_AUTO,
          StringTable.STR_DEFAULT2,
          StringTable.STR_BELOW_NAME,
          StringTable.STR_TAB2
        };

    modeSetting2.protectedStrings = protectedStrings2;
    ModeSetting modeSetting3;
    (modeSetting3 = modeSetting2.append(this.items, true)).initialized = true;
    ModeSetting healthResolve2;
    (healthResolve2 = modeSetting3.append2(this.healthMode, 0, 1).appendByte((byte) 1)).visible =
        true;

    healthResolve2.protectedString2 = StringTable.STR_HEALTH_RESOLVE;
    this.healthResolve = healthResolve2;
    this.ping = this.getBooleanSetting(StringTable.STR_PING).appendBoolean(true);
    this.gamemode = this.getBooleanSetting(StringTable.STR_GAMEMODE).appendBoolean(false);
    this.username = this.getBooleanSetting(StringTable.STR_USERNAME).appendBoolean(true);
    this.distance2 = this.getBooleanSetting(StringTable.STR_DISTANCE).appendBoolean(false);
    this.booleanSetting2 = this.readBooleanSetting();
    BooleanSetting booleanSetting5 = this.getBooleanSetting(StringTable.STR_IGNORESELF);

    booleanSetting5.protectedString2 = StringTable.STR_IGNORE_SELF;
    this.ignoreSelf = booleanSetting5.appendBoolean(false).appendByte((byte) 1);
    this.friends =
        this.getBooleanSetting(StringTable.STR_FRIENDS).appendBoolean(true).appendByte((byte) 1);
    BooleanSetting booleanSetting7 =
        this.getBooleanSetting(StringTable.STR_DISABLEMINECRAFTNAMETAG);

    booleanSetting7.protectedString2 = StringTable.STR_DISABLE_MINECRAFT_NAMETAG;
    this.disableMinecraftNameTag = booleanSetting7.appendBoolean(true).appendByte((byte) 1);
    FloatSetting floatSetting2 = this.getFloatSetting(StringTable.STR_MAXDISTANCE);

    floatSetting2.protectedString2 = StringTable.STR_MAX_DISTANCE;
    floatSetting2.z = 10.0F;
    floatSetting2.width = 120.0F;
    FloatSetting floatSetting4 = floatSetting2.withFloat(120.0F);

    floatSetting4.protectedString4 = StringTable.STR_INFINITY;
    this.maxDistance = floatSetting4.appendFloat(120.0F).appendByte((byte) 1);
    FloatSetting floatSetting5;
    (floatSetting5 = this.getFloatSetting(StringTable.STR_YOFFSET).appendFloat(0.0F)).z = -1.0F;
    floatSetting5.width = 1.0F;
    this.yOffset = floatSetting5.appendByte((byte) 1);
    FloatSetting textScale2;
    (textScale2 = this.getFloatSetting(StringTable.STR_TEXTSCALE).appendFloat(1.0F)).z = 0.25F;
    textScale2.width = 3.0F;
    this.textScale = textScale2;
    FloatSetting floatSetting6;
    (floatSetting6 = this.getFloatSetting(StringTable.STR_ITEMSSCALE).appendFloat(1.0F)).z = 0.25F;
    floatSetting6.width = 2.0F;
    this.itemsScale = floatSetting6.append2(this.items, true);
    FloatSetting floatSetting7;
    (floatSetting7 = this.getFloatSetting(StringTable.STR_EFFECTSSCALE).appendFloat(1.0F)).z =
        0.25F;
    floatSetting7.width = 2.0F;
    this.effectsScale = floatSetting7.append2(this.effects, true);
    this.arial =
        this.getButtonSetting(StringTable.STR_FONT)
            .append(new FontDescriptor(StringTable.STR_ARIAL, 0, 48), StringTable.STR_ARIAL)
            .appendByte((byte) 1);
    ModeSetting modeSetting4 = this.getModeSetting(StringTable.STR_SCALEMODE).appendInt(0);

    modeSetting4.protectedString2 = StringTable.STR_SCALE_MODE;
    protectedStrings2 =
        new ProtectedString[] {
          StringTable.STR_STATIC, StringTable.STR_DISTANCE, StringTable.STR_FOV
        };
    modeSetting4.protectedStrings = protectedStrings2;
    ModeSetting scaleMode2;
    (scaleMode2 = modeSetting4.appendByte((byte) 1)).visible = true;
    scaleMode2.initialized = true;
    this.scaleMode = scaleMode2;
    BooleanSetting stabilizationScale2 =
        this.getBooleanSetting(StringTable.STR_STABILIZATIONSCALE)
            .appendBoolean(true)
            .appendByte((byte) 1)
            .append2(this.scaleMode, 1);

    stabilizationScale2.protectedString2 = StringTable.STR_STABILIZATION_SCALE;
    this.stabilizationScale = stabilizationScale2;
    FloatSetting floatSetting8;
    (floatSetting8 = this.getFloatSetting(StringTable.STR_MINFIXEDDISTANCESCALE).appendFloat(10.0F))
            .z =
        1.0F;
    floatSetting8.width = 25.0F;

    floatSetting8.protectedString2 = StringTable.STR_MINIMAL_FIXED_DISTANCE_SCALE;
    this.minFixedDistanceScale =
        floatSetting8
            .appendByte((byte) 1)
            .append2(this.scaleMode, 1)
            .append2(this.stabilizationScale, true);
    FloatSetting floatSetting9;
    (floatSetting9 = this.getFloatSetting(StringTable.STR_MAXFIXEDDISTANCESCALE).appendFloat(25.0F))
            .z =
        10.0F;
    floatSetting9.width = 50.0F;

    floatSetting9.protectedString2 = StringTable.STR_MAXIMUM_FIXED_DISTANCE_SCALE;
    this.maxFixedDistanceScale =
        floatSetting9
            .appendByte((byte) 1)
            .append2(this.scaleMode, 1)
            .append2(this.stabilizationScale, true);
    this.booleanSetting3 = this.buildBooleanSetting();
    this.itemsSplitter =
        this.getMultiSelectSetting(StringTable.STR_ITEMSSPLITTER)
            .append(this.items, true)
            .appendByte((byte) 1)
            .appendProtectedString2(StringTable.STR_ITEMS);
    BooleanSetting skipEmpty2 =
        this.getBooleanSetting(StringTable.STR_SKIPEMPTY)
            .appendBoolean(true)
            .append2(this.items, true)
            .appendByte((byte) 1);

    skipEmpty2.protectedString2 = StringTable.STR_SKIP_EMPTY_ITEMS;
    this.skipEmpty = skipEmpty2;
    BooleanSetting applyEnchants2 =
        this.getBooleanSetting(StringTable.STR_APPLYENCHANTS)
            .appendBoolean(false)
            .append2(this.items, true)
            .append2(this.enchants, true)
            .appendByte((byte) 1);

    applyEnchants2.protectedString2 = StringTable.STR_ONLY_APPLICABLE_ENCHANTMENTS;
    this.applyEnchants = applyEnchants2;
    ModeSetting modeSetting5 = this.getModeSetting(StringTable.STR_ENCHANTSLANG);
    protectedStrings2 = new ProtectedString[] {StringTable.STR_MINECRAFT, StringTable.STR_ENG};

    modeSetting5.protectedStrings = protectedStrings2;

    modeSetting5.protectedString2 = StringTable.STR_ENCHANTS_LANGUAGE;
    ModeSetting modeSetting6;
    (modeSetting6 = modeSetting5.append(this.items, true)).initialized = true;
    ModeSetting enchantsLang2;
    (enchantsLang2 = modeSetting6.append(this.enchants, true).appendByte((byte) 1)).visible = true;
    this.enchantsLang = enchantsLang2;
    FloatSetting floatSetting10;
    (floatSetting10 = this.getFloatSetting(StringTable.STR_ENCHANTSOFFSET).appendFloat(0.0F)).z =
        0.0F;
    floatSetting10.width = 1.0F;

    floatSetting10.protectedString2 = StringTable.STR_ENCHANTS_OFFSET;
    this.enchantsOffset = floatSetting10.appendByte((byte) 1).append2(this.items, true);
    ModeSetting modeSetting7 = this.getModeSetting(StringTable.STR_DURABILITY);
    protectedStrings2 =
        new ProtectedString[] {
          StringTable.STR_OFF,
          StringTable.STR_LINE,
          StringTable.STR_SYMBOL_25,
          StringTable.protectedString27
        };

    modeSetting7.protectedStrings = protectedStrings2;
    ModeSetting modeSetting8;
    (modeSetting8 = modeSetting7.appendInt(1)).visible = true;
    modeSetting8.initialized = true;
    this.durability = modeSetting8.append(this.items, true).appendByte((byte) 1);
    this.colorize =
        this.getBooleanSetting(StringTable.STR_COLORIZE)
            .appendBoolean(true)
            .append2(this.durability, 2, 3)
            .append2(this.items, true)
            .appendByte((byte) 1);
    this.effectSplitter =
        this.getMultiSelectSetting(StringTable.STR_EFFECTSPLITTER)
            .append(this.effects, true)
            .appendByte((byte) 1)
            .appendProtectedString2(StringTable.STR_EFFECTS);
    ModeSetting modeSetting9 = this.getModeSetting(StringTable.STR_COLORDECODE);

    modeSetting9.protectedString2 = StringTable.STR_COLOR_DECODE;
    protectedStrings2 =
        new ProtectedString[] {
          StringTable.STR_OFF2,
          StringTable.STR_1_8_1_19_3,
          StringTable.STR_1_19_4_1_20_4,
          StringTable.STR_1_20_52
        };
    modeSetting9.protectedStrings = protectedStrings2;
    ModeSetting modeSetting10;
    (modeSetting10 = modeSetting9.appendInt(1)).initialized = true;
    modeSetting10.visible = true;
    this.colorDecode = modeSetting10.appendByte((byte) 1);
    this.colorsSplitter =
        this.getMultiSelectSetting(StringTable.STR_COLORSSPLITTER)
            .appendProtectedString2(StringTable.STR_COLORS);
    this.background = this.getColorSetting(StringTable.STR_BACKGROUND).append(0, 0, 0, 127);
    this.border = this.getColorSetting(StringTable.STR_BORDER).append(0, 0, 0, 255);
    this.protectedCharSequence = StringTable.STR_A3;
    this.protectedCharSequence2 = StringTable.STR_C5;
    this.protectedCharSequence3 = StringTable.STR_SP2;
    this.protectedCharSequence4 = StringTable.STR_S2;
    this.glyphRangeFilter = new GlyphRangeFilter();
    this.glyphSequence = new GlyphSequence();
  }

  public static NameTags getNameTags(ModuleManager moduleManager2) {
    return new NameTags(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    NameTags moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (NameTags) createObject(NameTags1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13_1, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (NameTags) createObject(NameTags1_13_1.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (NameTags) createObject(NameTags1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V1_19_3)) {
        moduleFactory3 = (NameTags) createObject(NameTags1_17.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19_4, MinecraftVersion.V26_3)) {
        moduleFactory3 = (NameTags) createObject(NameTags1_19_4.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(NameTags.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  public boolean matchesObject5(Object value) {
    NameTags nameTags2;
    return (((nameTags2 = this.append()) != null) && (nameTags2.matchesObject5(value)));
  }

  public NameTags append() {
    return (NameTags) super.append();
  }

  public static final int createInt(float floatValue, float floatValue2) {
    if (floatValue2 > floatValue) {
      floatValue2 = floatValue;
    }

    return createInt(MathHelper.computeFloat(0.0F, floatValue2 / floatValue) / 3.0F, 1.0F, 1.0F);
  }

  public final int readInt(float floatValue, float floatValue2, float floatValue3) {
    if (floatValue2 > floatValue) {
      floatValue2 = floatValue;
    }

    return computeInt(
        MathHelper.computeFloat(0.0F, floatValue2 / floatValue) / 3.0F, 1.0F, floatValue3);
  }

  public final int createInt(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    if (floatValue3 > floatValue2) {
      floatValue3 = floatValue2;
    }

    if (floatValue3 < floatValue) {
      floatValue3 = floatValue;
    }

    return computeInt(
        (floatValue3 - floatValue) / (floatValue2 - floatValue) / 3.0F, 1.0F, floatValue4);
  }

  public final int getInt(float floatValue, float floatValue2, float floatValue3) {
    if (floatValue2 > floatValue) {
      floatValue2 = floatValue;
    }

    return findInt(
            MathHelper.computeFloat(0.0F, floatValue2 / floatValue) / 3.0F, 1.0F, floatValue3)
        | 0xFF000000;
  }

  public int parseInt(Object value) {
    NameTags nameTags2;
    return (nameTags2 = this.append()) != null ? nameTags2.parseInt(value) : -1;
  }

  @Override
  public float createFloat() {
    return 115.0F;
  }

  @Override
  public float getFloat() {
    return 115.0F;
  }

  @Override
  public void execute2() {
    NameTags nameTags2;
    if ((nameTags2 = this.append()) != null) {
      nameTags2.execute2();
    }
  }

  public static ProtectedCharSequence createProtectedCharSeque(
      int intValue, ProtectedStringBuilder builder) {
    if (intValue != -1 && intValue <= 72000) {
      return createProtectedStringBui(intValue, builder);
    } else {
      builder.appendProtectedCharSeque(StringTable.STR_SYMBOL_D1BA);
      return builder;
    }
  }

  public static ProtectedStringBuilder createProtectedStringBui(
      int intValue, ProtectedStringBuilder protectedStringBui) {
    int intValue2;
    int quotient = (intValue2 = intValue / 20) / 60;
    intValue = intValue2 % 60;
    if (quotient == 0) {
      protectedStringBui.appendInt(intValue);
      return protectedStringBui;
    } else if (intValue < 10) {
      protectedStringBui.appendInt(quotient);
      protectedStringBui.appendString(":0");
      protectedStringBui.appendInt(intValue);
      return protectedStringBui;
    } else {
      protectedStringBui.appendInt(quotient);
      protectedStringBui.appendString(":");
      protectedStringBui.appendInt(intValue);
      return protectedStringBui;
    }
  }
}
