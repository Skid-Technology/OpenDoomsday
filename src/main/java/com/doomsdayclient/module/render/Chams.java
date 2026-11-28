package com.doomsdayclient.module.render;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ConfigSectionSerializable;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.render.chams.ChamsAdapter1_13;
import com.doomsdayclient.module.render.chams.ChamsAdapter1_14;
import com.doomsdayclient.module.render.chams.ChamsAdapter1_15;
import com.doomsdayclient.module.render.chams.ChamsAdapter1_17;
import com.doomsdayclient.module.render.chams.ChamsAdapter1_21;
import com.doomsdayclient.module.render.chams.ChamsAdapter1_21_11;
import com.doomsdayclient.module.render.chams.ChamsAdapter1_21_2;
import com.doomsdayclient.module.render.chams.ChamsAdapter1_21_4;
import com.doomsdayclient.module.render.chams.ChamsAdapter1_21_5;
import com.doomsdayclient.module.render.chams.ChamsAdapter1_21_6;
import com.doomsdayclient.module.render.chams.ChamsAdapter1_8_9;
import com.doomsdayclient.module.render.chams.ChamsAdapter1_9;
import com.doomsdayclient.module.render.chams.ChamsAdapter26_1;
import com.doomsdayclient.module.render.chams.ChamsAdapter26_2;
import com.doomsdayclient.module.render.chams.ChamsAdapter26_3;
import com.doomsdayclient.module.render.chams.ChamsAdapterHandler1_21;
import com.doomsdayclient.module.render.chams.ChamsAdapterHandler1_21_4;
import com.doomsdayclient.module.render.chams.ChamsAdapterHandler26_3;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.FloatSetting;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.text.StringTable;

public class Chams extends ClientModule implements ConfigSectionSerializable {
  public final IntSetting chams;
  public BooleanSetting booleanSetting2;
  public BooleanSetting players;
  public BooleanSetting friends;
  public BooleanSetting monsters;
  public BooleanSetting animals;
  public BooleanSetting waterMobs;
  public BooleanSetting other;
  public IntSetting opacity;
  public FloatSetting maxDistance;
  public BooleanSetting booleanSetting3;

  public Chams(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_CHAMS, (byte) 6);
    IntSetting intSetting;
    (intSetting =
                this.getIntSetting(StringTable.STR_FPSLIMIT)
                    .withProtectedString(StringTable.STR_FPS_LIMIT))
            .size =
        50;
    IntSetting intSetting2;
    (intSetting2 = intSetting.appendInt(100)).length = 144;
    this.chams = intSetting2.withInt(144).appendByte((byte) 1);
    this.booleanSetting2 = this.buildBooleanSetting();
    this.players = this.getBooleanSetting(StringTable.STR_PLAYERS).appendBoolean(true);
    this.friends = this.getBooleanSetting(StringTable.STR_FRIENDS).appendBoolean(true);
    this.monsters = this.getBooleanSetting(StringTable.STR_MONSTERS).appendBoolean(true);
    this.animals =
        this.getBooleanSetting(StringTable.STR_ANIMALS).appendBoolean(false).appendByte((byte) 1);
    BooleanSetting booleanSetting5 = this.getBooleanSetting(StringTable.STR_WATERMOBS);

    booleanSetting5.protectedString2 = StringTable.STR_WATER_MOBS;
    this.waterMobs = booleanSetting5.appendBoolean(false).appendByte((byte) 1);
    this.other =
        this.getBooleanSetting(StringTable.STR_OTHER).appendBoolean(false).appendByte((byte) 1);
    IntSetting intSetting3;
    (intSetting3 = this.getIntSetting(StringTable.STR_OPACITY)).size = 10;
    intSetting3.length = 100;
    this.opacity = intSetting3.appendInt(100);
    FloatSetting floatSetting2 = this.getFloatSetting(StringTable.STR_MAXDISTANCE);

    floatSetting2.protectedString2 = StringTable.STR_MAX_DISTANCE;
    floatSetting2.z = 10.0F;
    floatSetting2.width = 256.0F;
    FloatSetting floatSetting4 = floatSetting2.withFloat(256.0F);

    floatSetting4.protectedString4 = StringTable.STR_INFINITY;
    this.maxDistance = floatSetting4.appendFloat(256.0F);
    this.booleanSetting3 = this.readBooleanSetting();
  }

  public Chams(Chams chams2) {
    super(chams2);
    IntSetting intSetting;
    (intSetting =
                this.getIntSetting(StringTable.STR_FPSLIMIT)
                    .withProtectedString(StringTable.STR_FPS_LIMIT))
            .size =
        50;
    IntSetting intSetting2;
    (intSetting2 = intSetting.appendInt(100)).length = 144;
    this.chams = intSetting2.withInt(144).appendByte((byte) 1);
    this.booleanSetting2 = this.buildBooleanSetting();
    this.players = this.getBooleanSetting(StringTable.STR_PLAYERS).appendBoolean(true);
    this.friends = this.getBooleanSetting(StringTable.STR_FRIENDS).appendBoolean(true);
    this.monsters = this.getBooleanSetting(StringTable.STR_MONSTERS).appendBoolean(true);
    this.animals =
        this.getBooleanSetting(StringTable.STR_ANIMALS).appendBoolean(false).appendByte((byte) 1);
    BooleanSetting booleanSetting5 = this.getBooleanSetting(StringTable.STR_WATERMOBS);

    booleanSetting5.protectedString2 = StringTable.STR_WATER_MOBS;
    this.waterMobs = booleanSetting5.appendBoolean(false).appendByte((byte) 1);
    this.other =
        this.getBooleanSetting(StringTable.STR_OTHER).appendBoolean(false).appendByte((byte) 1);
    IntSetting intSetting3;
    (intSetting3 = this.getIntSetting(StringTable.STR_OPACITY)).size = 10;
    intSetting3.length = 100;
    this.opacity = intSetting3.appendInt(100);
    FloatSetting floatSetting2 = this.getFloatSetting(StringTable.STR_MAXDISTANCE);

    floatSetting2.protectedString2 = StringTable.STR_MAX_DISTANCE;
    floatSetting2.z = 10.0F;
    floatSetting2.width = 256.0F;
    FloatSetting floatSetting4 = floatSetting2.withFloat(256.0F);

    floatSetting4.protectedString4 = StringTable.STR_INFINITY;
    this.maxDistance = floatSetting4.appendFloat(256.0F);
    this.booleanSetting3 = this.readBooleanSetting();
  }

  private BooleanSetting readBooleanSetting() {
    return !MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_15)
        ? this.getBooleanSetting(StringTable.STR_LIGHT).appendBoolean(false).appendBoolean(true)
        : null;
  }

  private BooleanSetting buildBooleanSetting() {
    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_15)) {
      if (super.moduleManager.doomsDay.clientState.ready) {
        BooleanSetting booleanSetting5 = this.getBooleanSetting(StringTable.STR_FASTRENDERIRIS);

        booleanSetting5.protectedString2 = StringTable.STR_FAST_RENDER;
        return booleanSetting5.appendBoolean(false).appendByte((byte) 1);
      } else {
        BooleanSetting booleanSetting7 = this.getBooleanSetting(StringTable.STR_FASTRENDER);

        booleanSetting7.protectedString2 = StringTable.STR_FAST_RENDER;
        return booleanSetting7.appendBoolean(true).appendByte((byte) 1);
      }
    } else {
      return null;
    }
  }

  public static Chams getChams(ModuleManager moduleManager2) {
    return new Chams(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    Chams moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_8_9)) {
        moduleFactory3 = (Chams) createObject(ChamsAdapter1_8_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (Chams) createObject(ChamsAdapter1_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (Chams) createObject(ChamsAdapter1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_14_4)) {
        moduleFactory3 = (Chams) createObject(ChamsAdapter1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_15, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (Chams) createObject(ChamsAdapter1_15.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V1_19_2)) {
        moduleFactory3 = (Chams) createObject(ChamsAdapter1_17.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19_3, MinecraftVersion.V1_21_1)) {
        if (ClientState.dirty
            && minecraftVersion.matchesMinecraftVersion(
                MinecraftVersion.V1_21, MinecraftVersion.V1_21_1)) {
          moduleFactory3 = (Chams) createObject(ChamsAdapterHandler1_21.class, this);
        } else {
          moduleFactory3 = (Chams) createObject(ChamsAdapter1_21.class, this);
        }
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_2, MinecraftVersion.V1_21_3)) {
        moduleFactory3 = (Chams) createObject(ChamsAdapter1_21_2.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_4, MinecraftVersion.V1_21_4)) {
        if (ClientState.dirty) {
          moduleFactory3 = (Chams) createObject(ChamsAdapterHandler1_21_4.class, this);
        } else {
          moduleFactory3 = (Chams) createObject(ChamsAdapter1_21_4.class, this);
        }
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_5, MinecraftVersion.V1_21_5)) {
        moduleFactory3 = (Chams) createObject(ChamsAdapter1_21_5.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_6, MinecraftVersion.V1_21_8)) {
        moduleFactory3 = (Chams) createObject(ChamsAdapter1_21_6.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_9, MinecraftVersion.V26_3)) {
        if (ClientState.dirty
            && minecraftVersion.matchesMinecraftVersion(
                MinecraftVersion.V1_21_11, MinecraftVersion.V1_21_11)) {
          moduleFactory3 = (Chams) createObject(ChamsAdapter1_21_11.class, this);
        } else if (ClientState.dirty
            && minecraftVersion.matchesMinecraftVersion(
                MinecraftVersion.V26_1, MinecraftVersion.V26_1_2)) {
          moduleFactory3 = (Chams) createObject(ChamsAdapter26_1.class, this);
        } else if (ClientState.dirty
            && minecraftVersion.matchesMinecraftVersion(
                MinecraftVersion.V26_2, MinecraftVersion.V26_2)) {
          moduleFactory3 = (Chams) createObject(ChamsAdapter26_2.class, this);
        } else if (ClientState.dirty
            && minecraftVersion.matchesMinecraftVersion(
                MinecraftVersion.V26_3, MinecraftVersion.V26_3)) {
          moduleFactory3 = (Chams) createObject(ChamsAdapterHandler26_3.class, this);
        } else {
          moduleFactory3 = (Chams) createObject(ChamsAdapter26_3.class, this);
        }
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(Chams.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  @Override
  public void execute3() {
    Chams chams2;
    if ((chams2 = this.append()) != null) {
      chams2.execute3();
    }
  }

  @Override
  public boolean isValid() {
    Chams chams2;
    return (((chams2 = this.append()) != null) && (chams2.isValid()));
  }

  public double getDouble(Object value) {
    Chams chams2;
    return (chams2 = this.append()) != null ? chams2.getDouble(value) : 0.0;
  }

  public boolean matchesObject5(Object value) {
    Chams chams2;
    return (((chams2 = this.append()) != null) && (chams2.matchesObject5(value)));
  }

  public boolean matchesObject6(Object value) {
    Chams chams2;
    return (((chams2 = this.append()) != null) && (chams2.matchesObject6(value)));
  }

  public boolean matchesObject7(Object value) {
    Chams chams2;
    return (((chams2 = this.append()) != null) && (chams2.matchesObject7(value)));
  }

  public boolean matchesObject8(Object value) {
    Chams chams2;
    return (((chams2 = this.append()) != null) && (chams2.matchesObject8(value)));
  }

  public final boolean matchesObject9(Object value) {
    if (this.matchesObject5(value)) {
      return false;
    } else if (this.matchesObject6(value)) {
      return false;
    } else if (this.matchesObject7(value)) {
      return false;
    } else {
      return (!(this.matchesObject8(value)));
    }
  }

  public Chams append() {
    return (Chams) super.append();
  }

  @Override
  public void execute2() {
    Chams chams2;
    if ((chams2 = this.append()) != null) {
      chams2.execute2();
    }
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return this.append();
  }
}
