package com.doomsdayclient.module.render;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.setting.BlockListSetting;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastHashMap;

public class NameProtect extends ClientModule {
  public BlockListSetting nameProtect = this.getBlockListSetting(StringTable.STR_NAME);
  public BooleanSetting scoreboard =
      this.getBooleanSetting(StringTable.STR_SCOREBOARD).appendBoolean(true);
  public ModeSetting scoreboardOther;
  public BooleanSetting tab;
  public ModeSetting tabOther;
  public BooleanSetting chat;
  public ModeSetting chatOther;
  public BooleanSetting nametags;
  public ModeSetting otherNametags;
  public static FastHashMap fastHashMap = new FastHashMap();
  public BooleanSetting skin;
  public BooleanSetting skinOther;
  public long address;
  public long handle;
  public long timestamp;
  public long startTime;
  public long lastTime;
  public long duration;
  public long pointer;

  public NameProtect(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_NAMEPROTECT, (byte) 6);
    ModeSetting modeSetting2 = this.getModeSetting(StringTable.STR_SCOREBOARDOTHER);

    modeSetting2.protectedString2 = StringTable.STR_OTHER_PLAYERS_IN_SCOREBOARD;
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {
          StringTable.STR_KEEP,
          StringTable.STR_RANDOM_USERNAME_FROM_CURRENT_SERVE,
          StringTable.STR_PLAYERXXX
        };
    modeSetting2.protectedStrings = protectedStrings2;
    ModeSetting scoreboardOther2;
    (scoreboardOther2 = modeSetting2.appendByte((byte) 1)).visible = true;
    scoreboardOther2.initialized = true;
    this.scoreboardOther = scoreboardOther2;
    this.tab = this.getBooleanSetting(StringTable.STR_TAB2).appendBoolean(true);
    ModeSetting modeSetting3 = this.getModeSetting(StringTable.STR_TABOTHER);

    modeSetting3.protectedString2 = StringTable.STR_OTHER_PLAYERS_IN_TAB;
    ProtectedString[] protectedStrings3 =
        new ProtectedString[] {
          StringTable.STR_KEEP,
          StringTable.STR_RANDOM_USERNAME_FROM_CURRENT_SERVE,
          StringTable.STR_PLAYERXXX
        };
    modeSetting3.protectedStrings = protectedStrings3;
    ModeSetting tabOther2;
    (tabOther2 = modeSetting3.appendByte((byte) 1)).visible = true;
    tabOther2.initialized = true;
    this.tabOther = tabOther2;
    this.chat = this.getBooleanSetting(StringTable.STR_CHAT).appendBoolean(true);
    ModeSetting modeSetting4 = this.getModeSetting(StringTable.STR_CHATOTHER);

    modeSetting4.protectedString2 = StringTable.STR_OTHER_PLAYERS_IN_CHAT;
    ProtectedString[] protectedStrings4 =
        new ProtectedString[] {
          StringTable.STR_KEEP,
          StringTable.STR_RANDOM_USERNAME_FROM_CURRENT_SERVE,
          StringTable.STR_PLAYERXXX
        };
    modeSetting4.protectedStrings = protectedStrings4;
    ModeSetting chatOther2;
    (chatOther2 = modeSetting4.appendByte((byte) 1)).visible = true;
    chatOther2.initialized = true;
    this.chatOther = chatOther2;
    this.nametags = this.getBooleanSetting(StringTable.STR_NAMETAGS2).appendBoolean(true);
    ModeSetting modeSetting5 = this.getModeSetting(StringTable.protectedString26);

    modeSetting5.protectedString2 = StringTable.STR_OTHER_NAMETAGS;
    ProtectedString[] protectedStrings5 =
        new ProtectedString[] {
          StringTable.STR_KEEP,
          StringTable.STR_RANDOM_USERNAME_FROM_CURRENT_SERVE,
          StringTable.STR_PLAYERXXX
        };
    modeSetting5.protectedStrings = protectedStrings5;
    ModeSetting otherNametags2;
    (otherNametags2 = modeSetting5.appendByte((byte) 1)).visible = true;
    otherNametags2.initialized = true;
    this.otherNametags = otherNametags2;
    this.skin = this.getBooleanSetting(StringTable.STR_SKIN).appendBoolean(false);
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_SKINOTHER);

    booleanSetting3.protectedString2 = StringTable.STR_SKIN_OTHER_PLAYERS;
    this.skinOther = booleanSetting3.appendBoolean(false);
  }

  public NameProtect(NameProtect nameProtect2) {
    super(nameProtect2);
    ModeSetting modeSetting2 = this.getModeSetting(StringTable.STR_SCOREBOARDOTHER);

    modeSetting2.protectedString2 = StringTable.STR_OTHER_PLAYERS_IN_SCOREBOARD;
    ProtectedString[] protectedStrings2 =
        new ProtectedString[] {
          StringTable.STR_KEEP,
          StringTable.STR_RANDOM_USERNAME_FROM_CURRENT_SERVE,
          StringTable.STR_PLAYERXXX
        };
    modeSetting2.protectedStrings = protectedStrings2;
    ModeSetting scoreboardOther2;
    (scoreboardOther2 = modeSetting2.appendByte((byte) 1)).visible = true;
    scoreboardOther2.initialized = true;
    this.scoreboardOther = scoreboardOther2;
    this.tab = this.getBooleanSetting(StringTable.STR_TAB2).appendBoolean(true);
    ModeSetting modeSetting3 = this.getModeSetting(StringTable.STR_TABOTHER);

    modeSetting3.protectedString2 = StringTable.STR_OTHER_PLAYERS_IN_TAB;
    ProtectedString[] protectedStrings3 =
        new ProtectedString[] {
          StringTable.STR_KEEP,
          StringTable.STR_RANDOM_USERNAME_FROM_CURRENT_SERVE,
          StringTable.STR_PLAYERXXX
        };
    modeSetting3.protectedStrings = protectedStrings3;
    ModeSetting tabOther2;
    (tabOther2 = modeSetting3.appendByte((byte) 1)).visible = true;
    tabOther2.initialized = true;
    this.tabOther = tabOther2;
    this.chat = this.getBooleanSetting(StringTable.STR_CHAT).appendBoolean(true);
    ModeSetting modeSetting4 = this.getModeSetting(StringTable.STR_CHATOTHER);

    modeSetting4.protectedString2 = StringTable.STR_OTHER_PLAYERS_IN_CHAT;
    ProtectedString[] protectedStrings4 =
        new ProtectedString[] {
          StringTable.STR_KEEP,
          StringTable.STR_RANDOM_USERNAME_FROM_CURRENT_SERVE,
          StringTable.STR_PLAYERXXX
        };
    modeSetting4.protectedStrings = protectedStrings4;
    ModeSetting chatOther2;
    (chatOther2 = modeSetting4.appendByte((byte) 1)).visible = true;
    chatOther2.initialized = true;
    this.chatOther = chatOther2;
    this.nametags = this.getBooleanSetting(StringTable.STR_NAMETAGS2).appendBoolean(true);
    ModeSetting modeSetting5 = this.getModeSetting(StringTable.protectedString26);

    modeSetting5.protectedString2 = StringTable.STR_OTHER_NAMETAGS;
    ProtectedString[] protectedStrings5 =
        new ProtectedString[] {
          StringTable.STR_KEEP,
          StringTable.STR_RANDOM_USERNAME_FROM_CURRENT_SERVE,
          StringTable.STR_PLAYERXXX
        };
    modeSetting5.protectedStrings = protectedStrings5;
    ModeSetting otherNametags2;
    (otherNametags2 = modeSetting5.appendByte((byte) 1)).visible = true;
    otherNametags2.initialized = true;
    this.otherNametags = otherNametags2;
    this.skin = this.getBooleanSetting(StringTable.STR_SKIN).appendBoolean(false);
    BooleanSetting booleanSetting3 = this.getBooleanSetting(StringTable.STR_SKINOTHER);

    booleanSetting3.protectedString2 = StringTable.STR_SKIN_OTHER_PLAYERS;
    this.skinOther = booleanSetting3.appendBoolean(false);
  }

  public static NameProtect getNameProtect(ModuleManager moduleManager2) {
    return new NameProtect(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    NameProtect moduleFactory3 = null;
    MinecraftVersion minecraftVersion = super.moduleManager.clientState.minecraftVersion;

    try {
      if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_8_9)) {
        moduleFactory3 = (NameProtect) createObject(NameProtect1_8_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (NameProtect) createObject(NameProtect1_9.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (NameProtect) createObject(NameProtect1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (NameProtect) createObject(NameProtect1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (NameProtect) createObject(NameProtect1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(NameProtect.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  public NameProtect append() {
    return (NameProtect) super.append();
  }

  public void execute2() {
    NameProtect nameProtect2;
    if ((nameProtect2 = this.append()) != null) {
      nameProtect2.execute2();
    }
  }

  public Object createObject(Object value) {
    NameProtect nameProtect2;
    return (nameProtect2 = this.append()) != null ? nameProtect2.createObject(value) : null;
  }

  public void clearState() {
    synchronized (this) {
      if (this.lastTime > 0L) {
        this.lastTime--;
      }

      if (this.startTime > 0L) {
        this.startTime--;
      }

      if (this.handle > 0L) {
        this.handle--;
      }

      if (this.address > 0L) {
        this.address--;
      }

      if (this.timestamp > 0L) {
        this.timestamp--;
      }

      if (this.pointer > 0L) {
        this.pointer--;
      }
    }
  }

  public void applyInt(int lastTime2) {
    synchronized (this) {
      this.lastTime = lastTime2;
      this.startTime = lastTime2;
      this.handle = lastTime2;
      this.timestamp = lastTime2;
      this.address = lastTime2;
      this.duration = lastTime2;
      this.pointer = lastTime2;
    }
  }

  public void onInt(int lastTime2) {
    synchronized (this) {
      this.lastTime = lastTime2;
    }
  }

  public void writeInt(int startTime2) {
    synchronized (this) {
      this.startTime = startTime2;
    }
  }

  public void updateInt(int startTime2) {
    synchronized (this) {
      this.startTime = startTime2;
    }
  }

  public void setInt2(int handle2) {
    synchronized (this) {
      this.handle = handle2;
    }
  }

  public void setInt3(int address2) {
    synchronized (this) {
      this.address = address2;
    }
  }

  public void setInt4(int timestamp2) {
    synchronized (this) {
      this.timestamp = timestamp2;
    }
  }

  public void setInt5(int pointer2) {
    synchronized (this) {
      this.pointer = pointer2;
    }
  }

  public boolean isActive() {
    synchronized (this) {
      return (this.lastTime > 0L);
    }
  }

  public boolean isActive3() {
    synchronized (this) {
      return (this.startTime > 0L);
    }
  }

  public boolean isActive4() {
    synchronized (this) {
      return (this.duration > 0L);
    }
  }

  public boolean isActive8() {
    synchronized (this) {
      return (this.handle > 0L);
    }
  }

  public boolean isActive9() {
    synchronized (this) {
      return (this.address > 0L);
    }
  }

  public boolean isActive10() {
    synchronized (this) {
      return (this.pointer > 0L);
    }
  }

  public String getString(Object value) {
    NameProtect nameProtect2;
    return (nameProtect2 = this.append()) != null ? nameProtect2.getString(value) : null;
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return this.append();
  }
}
