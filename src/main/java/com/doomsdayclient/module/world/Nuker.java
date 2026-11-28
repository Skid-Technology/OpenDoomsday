package com.doomsdayclient.module.world;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.gui.component.picker.BlockEntryResolver;
import com.doomsdayclient.gui.component.picker.BlockPickerComponent;
import com.doomsdayclient.gui.component.picker.BlockPickerComponentAdapter1_8;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.world.nuker.NukerMode1_13;
import com.doomsdayclient.module.world.nuker.NukerMode1_14;
import com.doomsdayclient.module.world.nuker.NukerMode1_17;
import com.doomsdayclient.module.world.nuker.NukerMode1_8_9;
import com.doomsdayclient.module.world.nuker.NukerMode1_9;
import com.doomsdayclient.setting.ArgbColorSetting;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.DoubleSetting;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.setting.KeybindListSetting;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public class Nuker extends ClientModule implements BlockPickerComponentAdapter1_8 {
  public final DoubleSetting nuker;
  public final IntSetting breakDelay;
  public final IntSetting maxBreakBlocks;
  public final BooleanSetting packetMine;
  public final BooleanSetting waitMode;
  public final BooleanSetting dontBreakBlocksBelow;
  public final ModeSetting breakMode;
  public final ModeSetting aim;
  public final BooleanSetting movementCorrection;
  public final BooleanSetting keepUnderBlock;
  public final BooleanSetting highlightTargetBlock;
  public final ArgbColorSetting breakColor;
  public final ArgbColorSetting waitColor;
  public final KeybindListSetting blocks;

  public Nuker(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_NUKER, (byte) 7);
    DoubleSetting doubleSetting;
    (doubleSetting = this.getDoubleSetting(StringTable.STR_REACH)).minX = 2.0;
    doubleSetting.z = 6.0;
    DoubleSetting nuker2 = doubleSetting.appendDouble(4.5).withDouble(2.0);

    nuker2.protectedString4 = StringTable.STR_DEFAULT2;
    this.nuker = nuker2;
    IntSetting intSetting;
    (intSetting = this.getIntSetting(StringTable.STR_BREAKDELAY)).size = 0;
    intSetting.length = 5;
    this.breakDelay = intSetting.appendInt(5).withProtectedString(StringTable.STR_BREAK_DELAY);
    IntSetting intSetting2;
    (intSetting2 = this.getIntSetting(StringTable.STR_MAXBREAKBLOCKS)).size = 1;
    intSetting2.length = 4;
    this.maxBreakBlocks =
        intSetting2
            .appendInt(1)
            .withProtectedString(StringTable.STR_MAX_BREAK_BLOCKS)
            .appendByte((byte) 1);
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_PACKETMINE);

    booleanSetting3.protectedString2 = StringTable.STR_PACKET_MINE;
    this.packetMine = booleanSetting3.appendByte((byte) 1);
    BooleanSetting booleanSetting5 = this.getBooleanSetting(StringTable.STR_WAITMODE);

    booleanSetting5.protectedString2 = StringTable.STR_WAIT_FOR_BREAK;
    this.waitMode = booleanSetting5.build(this.packetMine, true).appendByte((byte) 1);
    BooleanSetting booleanSetting7 = this.getBooleanSetting(StringTable.STR_DONTBREAKBLOCKSBELOW);

    booleanSetting7.protectedString2 = StringTable.STR_DON_T_BREAK_BLOCKS_BELOW_Y_LEVEL;
    this.dontBreakBlocksBelow = booleanSetting7.appendByte((byte) 1);
    ModeSetting modeSetting2 = this.getModeSetting(StringTable.STR_BREAKMODE);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {
          StringTable.STR_ONLY_VISIBLE,
          StringTable.protectedString10,
          StringTable.STR_BREAK_THROUGH_BLOCKS
        };

    modeSetting2.protectedStrings = protectedStrings2;
    ModeSetting breakMode2;
    (breakMode2 = modeSetting2.appendInt(0)).visible = true;
    breakMode2.initialized = true;

    breakMode2.protectedString2 = StringTable.STR_BREAK_MODE;
    this.breakMode = breakMode2;
    ModeSetting modeSetting4 = this.getModeSetting(StringTable.STR_AIM);
    ProtectedString[] protectedStrings3 =
        new ProtectedString[] {StringTable.STR_INSTANT, StringTable.STR_WIND};

    modeSetting4.protectedStrings = protectedStrings3;
    ModeSetting aim2;
    (aim2 = modeSetting4.appendInt(0)).visible = true;
    aim2.initialized = true;
    this.aim = aim2;
    BooleanSetting movementCorrection2 =
        this.getBooleanSetting(StringTable.STR_MOVEMENTCORRECTION)
            .appendBoolean(true)
            .appendByte((byte) 1);

    movementCorrection2.protectedString2 = StringTable.STR_MOVEMENT_CORRECTION;
    this.movementCorrection = movementCorrection2;
    BooleanSetting keepUnderBlock2 =
        this.getBooleanSetting(StringTable.STR_KEEPUNDERBLOCK).appendBoolean(true);

    keepUnderBlock2.protectedString2 = StringTable.STR_KEEP_STANDING_BLOCK;
    this.keepUnderBlock = keepUnderBlock2;
    BooleanSetting booleanSetting11 =
        this.getBooleanSetting(StringTable.protectedString19).appendBoolean(false);

    booleanSetting11.protectedString2 = StringTable.STR_HIGHLIGHT_TARGET_BLOCK;
    this.highlightTargetBlock = booleanSetting11.appendByte((byte) 1);
    this.breakColor =
        this.createArgbColorSetting(
                StringTable.STR_BREAKCOLOR, StringTable.STR_FILL, StringTable.STR_OUTLINE)
            .appendByte((byte) 1)
            .build(this.highlightTargetBlock, true)
            .append(255, 0, 0, 80)
            .configure(255, 0, 0, 255);
    this.waitColor =
        this.createArgbColorSetting(
                StringTable.STR_WAITCOLOR, StringTable.STR_FILL, StringTable.STR_OUTLINE)
            .appendByte((byte) 1)
            .build(this.highlightTargetBlock, true)
            .append(0, 255, 0, 80)
            .configure(0, 255, 0, 255);
    this.blocks = this.getKeybindListSetting(StringTable.STR_BLOCKS).appendBlockPickerCompone(this);
  }

  public Nuker(Nuker nuker2) {
    super(nuker2);
    DoubleSetting doubleSetting;
    (doubleSetting = this.getDoubleSetting(StringTable.STR_REACH)).minX = 2.0;
    doubleSetting.z = 6.0;
    DoubleSetting nuker3 = doubleSetting.appendDouble(4.5).withDouble(2.0);

    nuker3.protectedString4 = StringTable.STR_DEFAULT2;
    this.nuker = nuker3;
    IntSetting intSetting;
    (intSetting = this.getIntSetting(StringTable.STR_BREAKDELAY)).size = 0;
    intSetting.length = 5;
    this.breakDelay = intSetting.appendInt(5).withProtectedString(StringTable.STR_BREAK_DELAY);
    IntSetting intSetting2;
    (intSetting2 = this.getIntSetting(StringTable.STR_MAXBREAKBLOCKS)).size = 1;
    intSetting2.length = 4;
    this.maxBreakBlocks =
        intSetting2
            .appendInt(1)
            .withProtectedString(StringTable.STR_MAX_BREAK_BLOCKS)
            .appendByte((byte) 1);
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_PACKETMINE);

    booleanSetting3.protectedString2 = StringTable.STR_PACKET_MINE;
    this.packetMine = booleanSetting3.appendByte((byte) 1);
    BooleanSetting booleanSetting5 = this.getBooleanSetting(StringTable.STR_WAITMODE);

    booleanSetting5.protectedString2 = StringTable.STR_WAIT_FOR_BREAK;
    this.waitMode = booleanSetting5.build(this.packetMine, true).appendByte((byte) 1);
    BooleanSetting booleanSetting7 = this.getBooleanSetting(StringTable.STR_DONTBREAKBLOCKSBELOW);

    booleanSetting7.protectedString2 = StringTable.STR_DON_T_BREAK_BLOCKS_BELOW_Y_LEVEL;
    this.dontBreakBlocksBelow = booleanSetting7.appendByte((byte) 1);
    ModeSetting modeSetting2 = this.getModeSetting(StringTable.STR_BREAKMODE);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {
          StringTable.STR_ONLY_VISIBLE,
          StringTable.protectedString10,
          StringTable.STR_BREAK_THROUGH_BLOCKS
        };

    modeSetting2.protectedStrings = protectedStrings2;
    ModeSetting breakMode2;
    (breakMode2 = modeSetting2.appendInt(0)).visible = true;
    breakMode2.initialized = true;

    breakMode2.protectedString2 = StringTable.STR_BREAK_MODE;
    this.breakMode = breakMode2;
    ModeSetting modeSetting4 = this.getModeSetting(StringTable.STR_AIM);
    ProtectedString[] protectedStrings3 =
        new ProtectedString[] {StringTable.STR_INSTANT, StringTable.STR_WIND};

    modeSetting4.protectedStrings = protectedStrings3;
    ModeSetting aim2;
    (aim2 = modeSetting4.appendInt(0)).visible = true;
    aim2.initialized = true;
    this.aim = aim2;
    BooleanSetting movementCorrection2 =
        this.getBooleanSetting(StringTable.STR_MOVEMENTCORRECTION)
            .appendBoolean(true)
            .appendByte((byte) 1);

    movementCorrection2.protectedString2 = StringTable.STR_MOVEMENT_CORRECTION;
    this.movementCorrection = movementCorrection2;
    BooleanSetting keepUnderBlock2 =
        this.getBooleanSetting(StringTable.STR_KEEPUNDERBLOCK).appendBoolean(true);

    keepUnderBlock2.protectedString2 = StringTable.STR_KEEP_STANDING_BLOCK;
    this.keepUnderBlock = keepUnderBlock2;
    BooleanSetting booleanSetting11 =
        this.getBooleanSetting(StringTable.protectedString19).appendBoolean(false);

    booleanSetting11.protectedString2 = StringTable.STR_HIGHLIGHT_TARGET_BLOCK;
    this.highlightTargetBlock = booleanSetting11.appendByte((byte) 1);
    this.breakColor =
        this.createArgbColorSetting(
                StringTable.STR_BREAKCOLOR, StringTable.STR_FILL, StringTable.STR_OUTLINE)
            .appendByte((byte) 1)
            .build(this.highlightTargetBlock, true)
            .append(255, 0, 0, 80)
            .configure(255, 0, 0, 255);
    this.waitColor =
        this.createArgbColorSetting(
                StringTable.STR_WAITCOLOR, StringTable.STR_FILL, StringTable.STR_OUTLINE)
            .appendByte((byte) 1)
            .build(this.highlightTargetBlock, true)
            .append(0, 255, 0, 80)
            .configure(0, 255, 0, 255);
    this.blocks = this.getKeybindListSetting(StringTable.STR_BLOCKS).appendBlockPickerCompone(this);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public static Nuker getNuker(ModuleManager moduleManager2) {
    return new Nuker(moduleManager2);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    Nuker moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_8_9)) {
        moduleFactory3 = (Nuker) createObject(NukerMode1_8_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (Nuker) createObject(NukerMode1_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (Nuker) createObject(NukerMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (Nuker) createObject(NukerMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (Nuker) createObject(NukerMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(Nuker.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  public boolean matchesBoolean(boolean flag, boolean flag2) {
    Nuker nuker2;
    return (nuker2 = (Nuker) this.append()) != null ? nuker2.matchesBoolean(flag, flag2) : flag2;
  }

  public Object getObject() {
    Nuker nuker2;
    return (nuker2 = (Nuker) this.append()) != null ? nuker2.getObject() : null;
  }

  @Override
  public float getFloat() {
    return 150.0F;
  }

  @Override
  public float computeFloat() {
    return 600.0F;
  }

  @Override
  public void applyBlockPickerCompone(
      BlockPickerComponent blockPickerComponent, BlockEntryResolver blockEntryResolver) {
    if (blockEntryResolver != null) {
      this.blocks.getBlockPropertyInfo().setObject(blockEntryResolver);
    }

    if (super.initialized) {
      Nuker nuker2;
      if ((nuker2 = (Nuker) this.append()) != null) {
        nuker2.applyBlockPickerCompone(blockPickerComponent, blockEntryResolver);
      }
    }
  }

  public boolean isActive() {
    return (super.moduleManager.autoMine != null
        && super.moduleManager.autoMine.isSupported()
        && super.moduleManager.autoMine.isActive());
  }

  @Override
  public void updateBlockPickerCompone(
      BlockPickerComponent blockPickerComponent, BlockEntryResolver blockEntryResolver) {}
}
