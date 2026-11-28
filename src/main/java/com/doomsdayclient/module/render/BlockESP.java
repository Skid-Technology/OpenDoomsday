package com.doomsdayclient.module.render;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.gui.component.picker.BlockEntryResolver;
import com.doomsdayclient.gui.component.picker.BlockPickerComponent;
import com.doomsdayclient.gui.component.picker.BlockPickerComponentAdapter1_8;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.block.BlockSelectionEntry;
import com.doomsdayclient.mc.render.Vec3d;
import com.doomsdayclient.mc.target.EntityTargetMatcher;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.render.blockesp.BlockESPAdapter1_13_1;
import com.doomsdayclient.module.render.blockesp.BlockESPAdapter1_14;
import com.doomsdayclient.module.render.blockesp.BlockESPAdapter1_15;
import com.doomsdayclient.module.render.blockesp.BlockESPAdapter1_17;
import com.doomsdayclient.module.render.blockesp.BlockESPAdapter1_18;
import com.doomsdayclient.module.render.blockesp.BlockESPAdapter1_8_9;
import com.doomsdayclient.module.render.blockesp.BlockESPAdapter1_9;
import com.doomsdayclient.module.render.blockesp.BlockEspScanCoordinator;
import com.doomsdayclient.module.render.blockesp.ChunkBlockScanner;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.ColorPickerSetting;
import com.doomsdayclient.setting.ColorSetting;
import com.doomsdayclient.setting.FloatSetting;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.setting.visitor.ColorPickerSettingVisitor;
import com.doomsdayclient.text.CharSink;
import com.doomsdayclient.text.ProtectedAppendable;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public class BlockESP extends ClientModule
    implements ColorPickerSettingVisitor, BlockPickerComponentAdapter1_8 {
  public BooleanSetting blockESP;
  public BooleanSetting tracers;
  public IntSetting exposedDepth;
  public FloatSetting renderRadius;
  public BooleanSetting antiCrash;
  public final ModeSetting depthMode;
  public final ColorPickerSetting blocks;
  public static final CharSink CHAR_SINK = new ProtectedAppendable();
  public static volatile int index;
  public Vec3d vec3d;

  public BlockESP(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_BLOCKESP, (byte) 6);
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_FASTRENDER);

    booleanSetting3.protectedString2 = StringTable.STR_FAST_RENDER;
    this.blockESP = booleanSetting3.appendBoolean(false);
    this.tracers = this.getBooleanSetting(StringTable.STR_TRACERS).appendBoolean(false);
    IntSetting exposedDepth2;
    (exposedDepth2 =
                this.getIntSetting(StringTable.STR_EXPOSEDDEPTH)
                    .withProtectedString(StringTable.STR_EXPOSED_DEPTH)
                    .appendInt(0))
            .size =
        0;
    exposedDepth2.length = 10;
    this.exposedDepth = exposedDepth2;
    FloatSetting floatSetting2 = this.getFloatSetting(StringTable.STR_RENDERRADIUS);

    floatSetting2.protectedString2 = StringTable.STR_RENDER_RADIUS;
    FloatSetting floatSetting3;
    (floatSetting3 = floatSetting2.appendFloat(160.0F)).z = 10.0F;
    floatSetting3.width = 160.0F;
    FloatSetting renderRadius2 = floatSetting3.withFloat(160.0F);

    renderRadius2.protectedString4 = StringTable.STR_INFINITY;
    this.renderRadius = renderRadius2;
    BooleanSetting booleanSetting4 = this.getBooleanSetting(StringTable.STR_ANTICRASH);

    booleanSetting4.protectedString2 = StringTable.STR_ANTI_CRASH;
    this.antiCrash = booleanSetting4.appendBoolean(true).appendByte((byte) 1);
    ModeSetting modeSetting2 = this.getModeSetting(StringTable.STR_DEPTHMODE);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_PATH, StringTable.STR_STRAIGHT};

    modeSetting2.protectedStrings = protectedStrings2;
    modeSetting2.visible = true;
    modeSetting2.initialized = true;

    modeSetting2.protectedString2 = StringTable.STR_DEPTH_MODE;
    this.depthMode = modeSetting2.appendByte((byte) 1);
    this.blocks =
        this.getColorPickerSetting(StringTable.STR_BLOCKS).appendBlockESP(this).withBlockESP(this);
    this.vec3d = new Vec3d();
  }

  public BlockESP(BlockESP blockESP2) {
    super(blockESP2);
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_FASTRENDER);

    booleanSetting3.protectedString2 = StringTable.STR_FAST_RENDER;
    this.blockESP = booleanSetting3.appendBoolean(false);
    this.tracers = this.getBooleanSetting(StringTable.STR_TRACERS).appendBoolean(false);
    IntSetting exposedDepth2;
    (exposedDepth2 =
                this.getIntSetting(StringTable.STR_EXPOSEDDEPTH)
                    .withProtectedString(StringTable.STR_EXPOSED_DEPTH)
                    .appendInt(0))
            .size =
        0;
    exposedDepth2.length = 10;
    this.exposedDepth = exposedDepth2;
    FloatSetting floatSetting2 = this.getFloatSetting(StringTable.STR_RENDERRADIUS);

    floatSetting2.protectedString2 = StringTable.STR_RENDER_RADIUS;
    FloatSetting floatSetting3;
    (floatSetting3 = floatSetting2.appendFloat(160.0F)).z = 10.0F;
    floatSetting3.width = 160.0F;
    FloatSetting renderRadius2 = floatSetting3.withFloat(160.0F);

    renderRadius2.protectedString4 = StringTable.STR_INFINITY;
    this.renderRadius = renderRadius2;
    BooleanSetting booleanSetting4 = this.getBooleanSetting(StringTable.STR_ANTICRASH);

    booleanSetting4.protectedString2 = StringTable.STR_ANTI_CRASH;
    this.antiCrash = booleanSetting4.appendBoolean(true).appendByte((byte) 1);
    ModeSetting modeSetting2 = this.getModeSetting(StringTable.STR_DEPTHMODE);
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {StringTable.STR_PATH, StringTable.STR_STRAIGHT};

    modeSetting2.protectedStrings = protectedStrings2;
    modeSetting2.visible = true;
    modeSetting2.initialized = true;

    modeSetting2.protectedString2 = StringTable.STR_DEPTH_MODE;
    this.depthMode = modeSetting2.appendByte((byte) 1);
    this.blocks =
        this.getColorPickerSetting(StringTable.STR_BLOCKS).appendBlockESP(this).withBlockESP(this);
    this.vec3d = new Vec3d();
  }

  public static BlockESP getBlockESP(ModuleManager moduleManager2) {
    return new BlockESP(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    BlockESP blockESP2 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_8_9)) {
        blockESP2 = (BlockESP) createObject(BlockESPAdapter1_8_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, MinecraftVersion.V1_12_2)) {
        blockESP2 = (BlockESP) createObject(BlockESPAdapter1_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13_1, MinecraftVersion.V1_13_2)) {
        blockESP2 = (BlockESP) createObject(BlockESPAdapter1_13_1.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_14_4)) {
        blockESP2 = (BlockESP) createObject(BlockESPAdapter1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_15, MinecraftVersion.V1_16_5)) {
        blockESP2 = (BlockESP) createObject(BlockESPAdapter1_15.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V1_17_1)) {
        blockESP2 = (BlockESP) createObject(BlockESPAdapter1_17.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_18, MinecraftVersion.V26_3)) {
        blockESP2 = (BlockESP) createObject(BlockESPAdapter1_18.class, this);
      }

      ChunkBlockScanner.blockESP = blockESP2;
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(BlockESP.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return blockESP2;
  }

  @Override
  public float getFloat() {
    return 150.0F;
  }

  @Override
  public float computeFloat() {
    return 600.0F;
  }

  public BlockESP append() {
    return (BlockESP) super.append();
  }

  @Override
  public void applyBlockPickerCompone(
      BlockPickerComponent blockPickerComponent, BlockEntryResolver blockEntryResolver) {
    if (blockEntryResolver != null) {
      this.blocks.getBlockSelectionGroup().setObject(blockEntryResolver);
    }

    if (super.initialized) {
      BlockESP blockESP2;
      if ((blockESP2 = this.append()) != null) {
        blockESP2.applyBlockPickerCompone(blockPickerComponent, blockEntryResolver);
      }
    }
  }

  @Override
  public void updateBlockPickerCompone(
      BlockPickerComponent blockPickerComponent, BlockEntryResolver blockEntryResolver) {}

  public ChunkBlockScanner createChunkBlockScanner(int intValue, int intValue2, int intValue3) {
    BlockESP blockESP2;
    return (blockESP2 = this.append()) != null
        ? blockESP2.createChunkBlockScanner(intValue, intValue2, intValue3)
        : null;
  }

  public BlockEspScanCoordinator createBlockEspScanCoordi(Object value, int intValue) {
    BlockESP blockESP2;
    return (blockESP2 = this.append()) != null
        ? blockESP2.createBlockEspScanCoordi(value, intValue)
        : null;
  }

  public BlockEspScanCoordinator createBlockEspScanCoordi(
      Object value, int intValue, int intValue2) {
    BlockESP blockESP2;
    return (blockESP2 = this.append()) != null
        ? blockESP2.createBlockEspScanCoordi(value, intValue, intValue2)
        : null;
  }

  public void setBlockEspScanCoordi(BlockEspScanCoordinator blockEspScanCoordi) {
    BlockESP blockESP2;
    if ((blockESP2 = this.append()) != null) {
      blockESP2.setBlockEspScanCoordi(blockEspScanCoordi);
    }
  }

  public void setObject7(Object object7) {
    BlockESP blockESP2;
    if ((blockESP2 = this.append()) != null) {
      blockESP2.setObject7(object7);
    }
  }

  @Override
  public void applyBlockSelectionEntr(
      BlockSelectionEntry blockSelectionEntry, ColorSetting colorSetting2) {
    BlockESP blockESP2;
    if ((blockESP2 = this.append()) != null) {
      blockESP2.applyBlockSelectionEntr(blockSelectionEntry, colorSetting2);
    }
  }

  public Object createObject(Object value) {
    BlockESP blockESP2;
    if ((blockESP2 = this.append()) != null) {
      blockESP2.createObject(value);
    }

    return null;
  }

  public void applyLong(long longValue, ChunkBlockScanner chunkBlockScanner) {
    BlockESP blockESP2;
    if ((blockESP2 = this.append()) != null) {
      blockESP2.applyLong(longValue, chunkBlockScanner);
    }
  }

  public void setObject8(Object object8) {
    BlockESP blockESP2;
    if ((blockESP2 = this.append()) != null) {
      blockESP2.setObject8(object8);
    }
  }

  public void setObject9(Object object9) {
    BlockESP blockESP2;
    if ((blockESP2 = this.append()) != null) {
      blockESP2.setObject9(object9);
    }
  }

  public ChunkBlockScanner getChunkBlockScanner(long longValue) {
    BlockESP blockESP2;
    if ((blockESP2 = this.append()) != null) {
      blockESP2.getChunkBlockScanner(longValue);
    }

    return null;
  }

  public ChunkBlockScanner findChunkBlockScanner(long longValue) {
    BlockESP blockESP2;
    if ((blockESP2 = this.append()) != null) {
      blockESP2.findChunkBlockScanner(longValue);
    }

    return null;
  }

  public void setChunkBlockScanner(ChunkBlockScanner chunkBlockScanner) {
    BlockESP blockESP2;
    if ((blockESP2 = this.append()) != null) {
      blockESP2.setChunkBlockScanner(chunkBlockScanner);
    }
  }

  public void applyObject(Object value, boolean flag) {}

  public void applyInt(
      int intValue, int intValue2, int intValue3, Object value, Object value2, boolean flag) {}

  public void updateInt(
      int intValue, int intValue2, int intValue3, Object value, Object value2, boolean flag) {}

  public void updateInt(int intValue, int intValue2, int intValue3, int intValue4) {}

  public void execute2() {}

  public boolean matchesEntityTargetMatche(
      EntityTargetMatcher entityTargetMatcher,
      int intValue,
      int intValue2,
      Object value,
      boolean flag) {
    BlockESP blockESP2;
    return (((blockESP2 = this.append()) != null)
        && (blockESP2.matchesEntityTargetMatche(
            entityTargetMatcher, intValue, intValue2, value, flag)));
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return this.append();
  }
}
