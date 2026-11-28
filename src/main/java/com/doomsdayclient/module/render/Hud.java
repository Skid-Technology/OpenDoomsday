package com.doomsdayclient.module.render;

import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.gui.hud.HudArmorElement;
import com.doomsdayclient.gui.hud.HudElement;
import com.doomsdayclient.gui.hud.HudFpsElement;
import com.doomsdayclient.gui.hud.HudKeybindsElement;
import com.doomsdayclient.gui.hud.HudModuleListElement;
import com.doomsdayclient.gui.hud.HudNotificationElement;
import com.doomsdayclient.gui.hud.HudPingElement;
import com.doomsdayclient.gui.hud.HudPotionEffectsElement;
import com.doomsdayclient.gui.hud.HudTpsElement;
import com.doomsdayclient.gui.hud.HudValueWidget;
import com.doomsdayclient.gui.hud.HudWatermarkElement;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.helper.HudModuleHelper;
import com.doomsdayclient.render.font.FontDescriptor;
import com.doomsdayclient.setting.ArgbColorSetting;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.ButtonSetting;
import com.doomsdayclient.setting.ColorSetting;
import com.doomsdayclient.setting.FloatSetting;
import com.doomsdayclient.setting.FloatSliderRangeSetting;
import com.doomsdayclient.setting.FontSizeChangeHook;
import com.doomsdayclient.setting.FontSizeSetting;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.setting.LongSetting;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.setting.MultiSelectSetting;
import com.doomsdayclient.text.NumberParser;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;

public class Hud extends ClientModule {
  private final FastArrayList fastArrayList2 = new FastArrayList();
  private HudModuleListElement hudModuleListElement =
      (HudModuleListElement) this.getHudElement(new HudModuleListElement(this));
  private HudPotionEffectsElement hudPotionEffectsElement =
      (HudPotionEffectsElement) this.getHudElement(new HudPotionEffectsElement(this));
  private HudWatermarkElement hudWatermarkElement =
      (HudWatermarkElement) this.getHudElement(new HudWatermarkElement(this));
  private HudFpsElement hudFpsElement = (HudFpsElement) this.getHudElement(new HudFpsElement(this));
  private HudTpsElement hudTpsElement = (HudTpsElement) this.getHudElement(new HudTpsElement(this));
  private HudPingElement hudPingElement =
      (HudPingElement) this.getHudElement(new HudPingElement(this));
  private HudKeybindsElement hudKeybindsElement =
      (HudKeybindsElement) this.getHudElement(new HudKeybindsElement(this));
  private HudArmorElement hudArmorElement =
      (HudArmorElement) this.getHudElement(new HudArmorElement(this));
  private HudNotificationElement hudNotificationElement =
      (HudNotificationElement) this.getHudElement(new HudNotificationElement(this));
  public int index;
  public final FontSizeSetting fontSizeSetting = this.getFontSizeSetting();
  public final BooleanSetting booleanSetting2 = this.getBooleanSetting6();
  public final ButtonSetting buttonSetting = this.createButtonSetting();
  public final ModeSetting modeSetting = this.getModeSetting7();
  public final ModeSetting modeSetting2 = this.getModeSetting6();
  public final ColorSetting colorSetting2 = this.getColorSetting2();
  public final IntSetting intSetting = this.getIntSetting10();
  public final IntSetting intSetting2 = this.getIntSetting15();
  public final ModeSetting modeSetting3 = this.getModeSetting26();
  public final ModeSetting modeSetting4 = this.getModeSetting9();
  public final ModeSetting modeSetting5 = this.getModeSetting10();
  public final IntSetting intSetting3 = this.getIntSetting31();
  public final IntSetting intSetting4 = this.getIntSetting32();
  public final ColorSetting colorSetting3 = this.getColorSetting6();
  public final FloatSliderRangeSetting floatSliderRangeSetting = this.getFloatSliderRangeSe();
  public final ModeSetting modeSetting6 = this.getModeSetting27();
  public final FloatSetting floatSetting = this.getFloatSetting10();
  public final IntSetting intSetting5 = this.buildIntSetting();
  public final BooleanSetting booleanSetting3 = this.getBooleanSetting7();
  public final BooleanSetting booleanSetting4 = this.getBooleanSetting12();
  public final ButtonSetting buttonSetting2 = this.computeButtonSetting();
  public final ModeSetting modeSetting7 = this.getModeSetting25();
  public final ColorSetting colorSetting4 = this.getColorSetting3();
  public final FloatSetting floatSetting2 = this.getFloatSetting9();
  public final IntSetting intSetting6 = this.getIntSetting13();
  public final IntSetting intSetting7 = this.getIntSetting14();
  public final IntSetting intSetting8 = this.getIntSetting11();
  public final IntSetting intSetting9 = this.getIntSetting12();
  public final BooleanSetting booleanSetting5 = this.getBooleanSetting8();
  public final ColorSetting colorSetting5 = this.getColorSetting5();
  public final BooleanSetting booleanSetting6 = this.getBooleanSetting9();
  public final ModeSetting modeSetting8 = this.getModeSetting24();
  public final BooleanSetting booleanSetting7 = this.getBooleanSetting10();
  public final ColorSetting colorSetting6 = this.getColorSetting4();
  public final BooleanSetting booleanSetting8 = this.getBooleanSetting11();
  public final ModeSetting modeSetting9 = this.getModeSetting8();
  public final ModeSetting modeSetting10 = this.getModeSetting11();
  public final IntSetting intSetting10 = this.getIntSetting29();
  public final IntSetting intSetting11 = this.getIntSetting30();
  public final BooleanSetting booleanSetting9 = this.getBooleanSetting13();
  public final ButtonSetting buttonSetting3 = this.buildButtonSetting();
  public final FloatSetting floatSetting3 = this.getFloatSetting3();
  public final FloatSetting floatSetting4 = this.createFloatSetting();
  public final FloatSetting floatSetting5 = this.computeFloatSetting();
  public final FloatSetting floatSetting6 = this.getFloatSetting2();
  public final FloatSetting floatSetting7 = this.buildFloatSetting();
  public final FloatSetting floatSetting8 = this.readFloatSetting();
  public final ColorSetting colorSetting7 = this.readColorSetting();
  public final ArgbColorSetting argbColorSetting = this.getArgbColorSetting();
  public final BooleanSetting booleanSetting10 = this.createBooleanSetting();
  public final LongSetting longSetting = this.getLongSetting();
  public final BooleanSetting booleanSetting11 = this.buildBooleanSetting();
  public final BooleanSetting booleanSetting12 = this.getBooleanSetting17();
  public final ModeSetting modeSetting11 = this.getModeSetting12();
  public final ModeSetting modeSetting12 = this.getModeSetting17();
  public final IntSetting intSetting12 = this.getIntSetting24();
  public final IntSetting intSetting13 = this.getIntSetting28();
  public final BooleanSetting booleanSetting13 = this.getBooleanSetting15();
  public final BooleanSetting booleanSetting14 = this.getBooleanSetting16();
  public final ModeSetting modeSetting13 = this.getModeSetting16();
  public final BooleanSetting booleanSetting15 = this.getBooleanSetting18();
  public final ButtonSetting buttonSetting4 = this.getButtonSetting4();
  public final ModeSetting modeSetting14 = this.createModeSetting();
  public final ColorSetting colorSetting8 = this.createColorSetting();
  public final FloatSetting floatSetting9 = this.getFloatSetting5();
  public final FloatSetting floatSetting10 = this.getFloatSetting6();
  public final FloatSetting floatSetting11 = this.getFloatSetting7();
  public final ModeSetting modeSetting15 = this.computeModeSetting();
  public final ModeSetting modeSetting16 = this.getModeSetting5();
  public final BooleanSetting booleanSetting16 = this.getBooleanSetting21();
  public final BooleanSetting booleanSetting17 = this.getBooleanSetting20();
  public final IntSetting intSetting14 = this.getIntSetting7();
  public final BooleanSetting booleanSetting18 = this.getBooleanSetting22();
  public final ModeSetting modeSetting17 = this.getModeSetting3();
  public final ModeSetting modeSetting18 = this.getModeSetting4();
  public final IntSetting intSetting15 = this.getIntSetting8();
  public final IntSetting intSetting16 = this.getIntSetting9();
  public final BooleanSetting booleanSetting19 = this.getBooleanSetting5();
  public final BooleanSetting booleanSetting20 = this.getBooleanSetting23();
  public final BooleanSetting booleanSetting21 = this.getBooleanSetting25();
  public final BooleanSetting booleanSetting22 = this.getBooleanSetting24();
  public final ModeSetting modeSetting19 = this.getModeSetting15();
  public final BooleanSetting booleanSetting23 = this.getBooleanSetting4();
  public final IntSetting intSetting17 = this.getIntSetting26();
  public final IntSetting intSetting18 = this.getIntSetting25();
  public final ColorSetting colorSetting9 = this.getColorSetting7();
  public final BooleanSetting booleanSetting24 = this.computeBooleanSetting();
  public final IntSetting intSetting19 = this.getIntSetting27();
  public final BooleanSetting booleanSetting25 = this.getBooleanSetting2();
  public final BooleanSetting booleanSetting26 = this.getBooleanSetting3();
  public final FloatSetting floatSetting12 = this.getFloatSetting4();
  public final ButtonSetting buttonSetting5 = this.getButtonSetting2();
  public final ModeSetting modeSetting20 = this.getModeSetting13();
  public final ModeSetting modeSetting21 = this.getModeSetting14();
  public final IntSetting intSetting20 = this.getIntSetting16();
  public final IntSetting intSetting21 = this.getIntSetting17();
  public final ModeSetting modeSetting22 = this.getModeSetting18();
  public final ModeSetting modeSetting23 = this.getModeSetting19();
  public final IntSetting intSetting22 = this.getIntSetting18();
  public final IntSetting intSetting23 = this.getIntSetting19();
  public final ModeSetting modeSetting24 = this.getModeSetting20();
  public final ModeSetting modeSetting25 = this.getModeSetting21();
  public final IntSetting intSetting24 = this.getIntSetting20();
  public final IntSetting intSetting25 = this.getIntSetting21();
  public final ModeSetting modeSetting26 = this.getModeSetting22();
  public final ModeSetting modeSetting27 = this.getModeSetting23();
  public final IntSetting intSetting26 = this.getIntSetting22();
  public final IntSetting intSetting27 = this.getIntSetting23();
  public final BooleanSetting booleanSetting27 = this.getBooleanSetting14();
  public final ButtonSetting buttonSetting6 = this.getButtonSetting3();
  public final ColorSetting colorSetting10 = this.buildColorSetting();
  public final IntSetting intSetting28 = this.createIntSetting();
  public final IntSetting intSetting29 = this.computeIntSetting();
  public final IntSetting intSetting30 = this.getIntSetting2();
  public final IntSetting intSetting31 = this.getIntSetting6();
  public final ModeSetting modeSetting28 = this.getModeSetting2();
  public final IntSetting intSetting32 = this.getIntSetting5();
  public final ModeSetting modeSetting29 = this.readModeSetting();
  public final ModeSetting modeSetting30 = this.buildModeSetting();
  public final IntSetting intSetting33 = this.getIntSetting3();
  public final IntSetting intSetting34 = this.getIntSetting4();
  public final BooleanSetting booleanSetting28 = this.readBooleanSetting();
  public final FloatSetting floatSetting13 = this.getFloatSetting8();
  public final FloatSetting floatSetting14 = this.getFloatSetting();
  public final ButtonSetting buttonSetting7 = this.getButtonSetting();
  public final ButtonSetting buttonSetting8 = this.readButtonSetting();
  public final ModeSetting modeSetting31 = this.getModeSetting();
  public final IntSetting intSetting35 = this.readIntSetting();
  public final IntSetting intSetting36 = this.getIntSetting();
  public long address;

  private HudElement getHudElement(HudElement hudElement) {
    hudElement.ticks = this.index++;
    this.fastArrayList2.matchesObject(hudElement);
    return hudElement;
  }

  public final FastArrayList readFastArrayList() {
    return super.moduleFactory != null
        ? ((Hud) super.moduleFactory).fastArrayList2
        : this.fastArrayList2;
  }

  public IntSetting getIntSetting() {
    IntSetting intSetting37;
    (intSetting37 = this.getIntSetting(StringTable.STR_YOFFSET)).size = 0;
    intSetting37.length = 120;
    return intSetting37.withProtectedString(StringTable.STR_TOP_OFFSET).appendInt(0);
  }

  public BooleanSetting readBooleanSetting() {
    BooleanSetting booleanSetting30 =
        this.getBooleanSetting(StringTable.STR_CLIENTNAME).appendBoolean(true);

    booleanSetting30.protectedString2 = StringTable.STR_CLIENT_NAME;
    return booleanSetting30;
  }

  public ModeSetting getModeSetting() {
    ModeSetting modeSetting33 = this.getModeSetting(StringTable.STR_PLACE);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_RIGHT2, StringTable.STR_LEFT2};

    modeSetting33.protectedStrings = protectedStrings2;
    modeSetting33.visible = true;
    modeSetting33.initialized = true;
    return modeSetting33;
  }

  public FloatSetting getFloatSetting() {
    FloatSetting floatSetting15;
    (floatSetting15 = this.getFloatSetting(StringTable.STR_SHADOWDARK)).z = 0.0F;
    floatSetting15.width = 1.0F;
    FloatSetting floatSetting16 = floatSetting15.appendFloat(0.25F);
    ProtectedString protectedString22 = StringTable.STR_SHADOW_DARKNESS;
    floatSetting15 = floatSetting16;
    floatSetting16.protectedString2 = protectedString22;
    return floatSetting15.append();
  }

  public ButtonSetting getButtonSetting() {
    return this.getButtonSetting(StringTable.STR_FONT)
        .append(new FontDescriptor(StringTable.STR_ARIAL, 0, 16), StringTable.STR_ARIAL)
        .appendByte((byte) 1)
        .appendProtectedString2(StringTable.STR_CLIENT_NAME_FONT);
  }

  public ButtonSetting readButtonSetting() {
    return this.getButtonSetting(StringTable.STR_MODULESFONT)
        .append(new FontDescriptor(StringTable.STR_ARIAL, 0, 16), StringTable.STR_ARIAL)
        .appendProtectedString2(StringTable.STR_FONT);
  }

  public IntSetting readIntSetting() {
    IntSetting intSetting37;
    (intSetting37 = this.getIntSetting(StringTable.STR_SPACE3)).size = 17;
    intSetting37.length = 30;
    IntSetting intSetting38 = intSetting37.withInt(17);
    ProtectedString protectedString4 = StringTable.STR_AUTO;
    intSetting37 = intSetting38;
    intSetting38.protectedString4 = protectedString4;
    return intSetting37.appendInt(17);
  }

  public MultiSelectSetting getMultiSelectSetting() {
    return null;
  }

  public MultiSelectSetting readMultiSelectSetting() {
    return null;
  }

  public ButtonSetting buildButtonSetting() {
    return null;
  }

  public ButtonSetting createButtonSetting() {
    return null;
  }

  public ButtonSetting computeButtonSetting() {
    return null;
  }

  public ButtonSetting getButtonSetting2() {
    return null;
  }

  public ColorSetting readColorSetting() {
    return null;
  }

  public FloatSetting readFloatSetting() {
    return null;
  }

  public BooleanSetting buildBooleanSetting() {
    return null;
  }

  public BooleanSetting createBooleanSetting() {
    return null;
  }

  public LongSetting getLongSetting() {
    return null;
  }

  public ArgbColorSetting getArgbColorSetting() {
    return null;
  }

  public FloatSetting buildFloatSetting() {
    return null;
  }

  public FloatSetting createFloatSetting() {
    return null;
  }

  public FloatSetting computeFloatSetting() {
    return null;
  }

  public FloatSetting getFloatSetting2() {
    return null;
  }

  public FloatSetting getFloatSetting3() {
    return null;
  }

  public BooleanSetting computeBooleanSetting() {
    return null;
  }

  public BooleanSetting getBooleanSetting2() {
    return null;
  }

  public BooleanSetting getBooleanSetting3() {
    return null;
  }

  public FloatSetting getFloatSetting4() {
    return null;
  }

  public BooleanSetting getBooleanSetting4() {
    return null;
  }

  public BooleanSetting getBooleanSetting5() {
    return null;
  }

  public BooleanSetting getBooleanSetting6() {
    return null;
  }

  public BooleanSetting getBooleanSetting7() {
    return null;
  }

  public BooleanSetting getBooleanSetting8() {
    return null;
  }

  public BooleanSetting getBooleanSetting9() {
    return null;
  }

  public BooleanSetting getBooleanSetting10() {
    return null;
  }

  public BooleanSetting getBooleanSetting11() {
    return null;
  }

  public BooleanSetting getBooleanSetting12() {
    return null;
  }

  public FontSizeSetting getFontSizeSetting() {
    return null;
  }

  public IntSetting buildIntSetting() {
    return null;
  }

  public BooleanSetting getBooleanSetting13() {
    return null;
  }

  public BooleanSetting getBooleanSetting14() {
    return null;
  }

  public ButtonSetting getButtonSetting3() {
    return null;
  }

  public ColorSetting buildColorSetting() {
    return null;
  }

  public IntSetting createIntSetting() {
    return null;
  }

  public IntSetting computeIntSetting() {
    return null;
  }

  public IntSetting getIntSetting2() {
    return null;
  }

  public ModeSetting readModeSetting() {
    return null;
  }

  public ModeSetting buildModeSetting() {
    return null;
  }

  public IntSetting getIntSetting3() {
    return null;
  }

  public IntSetting getIntSetting4() {
    return null;
  }

  public BooleanSetting getBooleanSetting15() {
    return null;
  }

  public BooleanSetting getBooleanSetting16() {
    return null;
  }

  public BooleanSetting getBooleanSetting17() {
    return null;
  }

  public MultiSelectSetting buildMultiSelectSetting() {
    return null;
  }

  public MultiSelectSetting createMultiSelectSetting() {
    return null;
  }

  public BooleanSetting getBooleanSetting18() {
    return null;
  }

  public ButtonSetting getButtonSetting4() {
    return null;
  }

  public ModeSetting createModeSetting() {
    return null;
  }

  public ColorSetting createColorSetting() {
    return null;
  }

  public ColorSetting computeColorSetting() {
    return null;
  }

  public IntSetting getIntSetting5() {
    return null;
  }

  public FloatSetting getFloatSetting5() {
    return null;
  }

  public FloatSetting getFloatSetting6() {
    return null;
  }

  public FloatSetting getFloatSetting7() {
    return null;
  }

  public ModeSetting computeModeSetting() {
    return null;
  }

  public BooleanSetting getBooleanSetting19() {
    return null;
  }

  public IntSetting getIntSetting6() {
    return null;
  }

  public ModeSetting getModeSetting2() {
    return null;
  }

  public BooleanSetting getBooleanSetting20() {
    return null;
  }

  public BooleanSetting getBooleanSetting21() {
    return null;
  }

  public IntSetting getIntSetting7() {
    return null;
  }

  public BooleanSetting getBooleanSetting22() {
    return null;
  }

  public ModeSetting getModeSetting3() {
    return null;
  }

  public ModeSetting getModeSetting4() {
    return null;
  }

  public IntSetting getIntSetting8() {
    return null;
  }

  public IntSetting getIntSetting9() {
    return null;
  }

  public ModeSetting getModeSetting5() {
    return null;
  }

  public FloatSetting getFloatSetting8() {
    FloatSetting floatSetting82;
    (floatSetting82 = this.getFloatSetting(StringTable.STR_TEXTSCALE)).z = 0.5F;
    floatSetting82.width = 1.25F;
    FloatSetting floatSetting15 = floatSetting82.appendFloat(1.0F);
    ProtectedString protectedString22 = StringTable.STR_SCALE;
    floatSetting82 = floatSetting15;
    floatSetting15.protectedString2 = protectedString22;
    return floatSetting82;
  }

  public ModeSetting getModeSetting6() {
    return null;
  }

  public ModeSetting getModeSetting7() {
    return null;
  }

  public ModeSetting getModeSetting8() {
    return null;
  }

  public ModeSetting getModeSetting9() {
    return null;
  }

  public ModeSetting getModeSetting10() {
    return null;
  }

  public ModeSetting getModeSetting11() {
    return null;
  }

  public ModeSetting getModeSetting12() {
    return null;
  }

  public ModeSetting getModeSetting13() {
    return null;
  }

  public ModeSetting getModeSetting14() {
    return null;
  }

  public ModeSetting getModeSetting15() {
    return null;
  }

  public ModeSetting getModeSetting16() {
    return null;
  }

  public ModeSetting getModeSetting17() {
    return null;
  }

  public ColorSetting getColorSetting2() {
    return null;
  }

  public ColorSetting getColorSetting3() {
    return null;
  }

  public ColorSetting getColorSetting4() {
    return null;
  }

  public ColorSetting getColorSetting5() {
    return null;
  }

  public IntSetting getIntSetting10() {
    return null;
  }

  public FloatSetting getFloatSetting9() {
    return null;
  }

  public IntSetting getIntSetting11() {
    return null;
  }

  public IntSetting getIntSetting12() {
    return null;
  }

  public IntSetting getIntSetting13() {
    return null;
  }

  public IntSetting getIntSetting14() {
    return null;
  }

  public IntSetting getIntSetting15() {
    return null;
  }

  public IntSetting getIntSetting16() {
    return null;
  }

  public IntSetting getIntSetting17() {
    return null;
  }

  public BooleanSetting getBooleanSetting23() {
    return null;
  }

  public ModeSetting getModeSetting18() {
    return null;
  }

  public ModeSetting getModeSetting19() {
    return null;
  }

  public IntSetting getIntSetting18() {
    return null;
  }

  public IntSetting getIntSetting19() {
    return null;
  }

  public BooleanSetting getBooleanSetting24() {
    return null;
  }

  public ModeSetting getModeSetting20() {
    return null;
  }

  public ModeSetting getModeSetting21() {
    return null;
  }

  public IntSetting getIntSetting20() {
    return null;
  }

  public IntSetting getIntSetting21() {
    return null;
  }

  public BooleanSetting getBooleanSetting25() {
    return null;
  }

  public ModeSetting getModeSetting22() {
    return null;
  }

  public ModeSetting getModeSetting23() {
    return null;
  }

  public IntSetting getIntSetting22() {
    return null;
  }

  public IntSetting getIntSetting23() {
    return null;
  }

  public IntSetting getIntSetting24() {
    return null;
  }

  public IntSetting getIntSetting25() {
    return null;
  }

  public IntSetting getIntSetting26() {
    return null;
  }

  public IntSetting getIntSetting27() {
    return null;
  }

  public IntSetting getIntSetting28() {
    return null;
  }

  public IntSetting getIntSetting29() {
    return null;
  }

  public IntSetting getIntSetting30() {
    return null;
  }

  public IntSetting getIntSetting31() {
    return null;
  }

  public IntSetting getIntSetting32() {
    return null;
  }

  public ModeSetting getModeSetting24() {
    return null;
  }

  public ModeSetting getModeSetting25() {
    return null;
  }

  public ModeSetting getModeSetting26() {
    return null;
  }

  public ColorSetting getColorSetting6() {
    return null;
  }

  public ColorSetting getColorSetting7() {
    return null;
  }

  public FloatSliderRangeSetting getFloatSliderRangeSe() {
    return null;
  }

  public ModeSetting getModeSetting27() {
    return null;
  }

  public FloatSetting getFloatSetting10() {
    return null;
  }

  public Hud(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_HUD, (byte) 6);
    super.initialized = true;
    super.booleanSetting.applyBoolean(false, null);
    this.hudModuleListElement.clearState();
    this.hudPotionEffectsElement.clearState();
    this.hudWatermarkElement.clearState();
    this.hudFpsElement.clearState();
    this.hudTpsElement.clearState();
    this.hudPingElement.clearState();
    this.hudKeybindsElement.clearState();
    this.hudArmorElement.clearState();
    this.hudNotificationElement.clearState();
  }

  public Hud(Hud hud) {
    super(hud);
    super.initialized = true;
    super.booleanSetting.applyBoolean(false, null);
  }

  public void setFastArrayList(FastArrayList fastArrayList3) {
    int count = fastArrayList3.getIndex();

    for (int index2 = 1; index2 < count; index2++) {
      HudModuleHelper hudModuleHelper = (HudModuleHelper) fastArrayList3.getObject(index2);

      int count2;
      for (count2 = index2 - 1;
          count2 >= 0
              && ((HudModuleHelper) fastArrayList3.getObject(count2)).index < hudModuleHelper.index;
          count2--) {
        fastArrayList3.createObject(count2 + 1, (HudModuleHelper) fastArrayList3.getObject(count2));
      }

      fastArrayList3.createObject(count2 + 1, hudModuleHelper);
    }
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return true;
  }

  @Override
  public boolean canRun() {
    return true;
  }

  public static Hud getHud(ModuleManager moduleManager2) {
    return new Hud(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    Hud moduleFactory3 = null;

    try {
      moduleFactory3 = (Hud) createObject(HudValueWidget.class, this);
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(Hud.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  public void execute2() {
    Hud hud;
    if ((hud = (Hud) this.append()) != null) {
      hud.execute2();
    }
  }

  public int getInt() {
    Hud hud;
    return (hud = (Hud) this.append()) != null ? hud.getInt() : 0;
  }

  public int readInt() {
    Hud hud;
    return (hud = (Hud) this.append()) != null ? hud.readInt() : -1;
  }

  public double getDouble() {
    Hud hud;
    return (hud = (Hud) this.append()) != null ? hud.getDouble() : 0.0;
  }

  public float readFloat() {
    Hud hud;
    return (hud = (Hud) this.append()) != null ? hud.readFloat() : 0.0F;
  }

  public void applyFastArrayList(FastArrayList fastArrayList3) {
    this.fastArrayList2.setFastArrayList(fastArrayList3);
    this.fastArrayList2.matchesFastArrayList(fastArrayList3);
  }

  private HudElement getHudElement(int intValue) {
    FastArrayList fastArrayList3 = this.readFastArrayList();

    for (int index2 = 0; index2 < fastArrayList3.getIndex(); index2++) {
      HudElement hudElement;
      if ((hudElement = (HudElement) fastArrayList3.getObject(index2)).ticks == intValue) {
        return hudElement;
      }
    }

    return null;
  }

  public void clearState() {
    FastArrayList fastArrayList3 = this.readFastArrayList();
    FastArrayList fastArrayList4 = new FastArrayList();

    for (int index2 = 0; index2 < fastArrayList3.getIndex(); index2++) {
      ((HudElement) fastArrayList3.getObject(index2)).hudElement = null;
      ((HudElement) fastArrayList3.getObject(index2)).capacity = 0;
    }

    for (int index3 = 0; index3 < this.fontSizeSetting.fastArrayList2.getIndex(); index3++) {
      try {
        FontSizeChangeHook fontSizeChangeHook =
            (FontSizeChangeHook) this.fontSizeSetting.fastArrayList2.getObject(index3);
        HudElement hudElement;
        if ((hudElement =
                this.getHudElement(NumberParser.getInt(fontSizeChangeHook.protectedString)))
            != null) {
          hudElement.hudElement =
              this.getHudElement(NumberParser.getInt(fontSizeChangeHook.protectedString2));
          hudElement.capacity = fontSizeChangeHook.index;
          if (!fastArrayList4.supportsObject(hudElement)) {
            fastArrayList4.matchesObject(hudElement);
          }
        }
      } catch (Throwable exception) {
        ClientLog.applyThrowable(exception);
      }
    }

    fastArrayList3.setFastArrayList(fastArrayList4);
    fastArrayList3.matchesFastArrayList(fastArrayList4);
  }

  public void applyProtectedString(ProtectedString text, int intValue, int intValue2) {
    if (this.hudNotificationElement != null) {
      this.hudNotificationElement.applyInt(intValue, intValue2, text);
    }
  }

  public void applyModuleFactory(ModuleFactory moduleFactory3, ProtectedString text) {
    if (this.hudNotificationElement != null) {
      this.hudNotificationElement.applyModuleFactory(moduleFactory3, text);
    }
  }

  public void setModuleFactory(ModuleFactory moduleFactory3) {
    if (this.hudNotificationElement != null) {
      this.hudNotificationElement.applyModuleFactory(moduleFactory3, null);
    }
  }

  public void updateModuleFactory(ModuleFactory moduleFactory3, ProtectedString text) {
    if (this.hudNotificationElement != null) {
      this.hudNotificationElement.updateModuleFactory(moduleFactory3, text);
    }
  }

  public void applyModuleFactory(ModuleFactory moduleFactory3) {
    if (this.hudNotificationElement != null) {
      this.hudNotificationElement.updateModuleFactory(moduleFactory3, null);
    }
  }

  public void onModuleFactory(ModuleFactory moduleFactory3) {
    if (this.hudNotificationElement != null) {
      this.hudNotificationElement.writeModuleFactory(moduleFactory3, null);
    }
  }

  public void writeModuleFactory(ModuleFactory moduleFactory3, ProtectedString text) {
    if (this.hudNotificationElement != null) {
      this.hudNotificationElement.writeModuleFactory(moduleFactory3, text);
    }
  }

  public HudWatermarkElement getHudWatermarkElemen() {
    return super.moduleFactory != null
        ? ((Hud) super.moduleFactory).getHudWatermarkElemen()
        : this.hudWatermarkElement;
  }
}
