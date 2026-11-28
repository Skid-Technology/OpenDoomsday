package com.doomsdayclient.module.misc;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.misc.nofrienddamage.NoFriendDamageMode1_13;
import com.doomsdayclient.module.misc.nofrienddamage.NoFriendDamageMode1_14;
import com.doomsdayclient.module.misc.nofrienddamage.NoFriendDamageMode1_17;
import com.doomsdayclient.module.misc.nofrienddamage.NoFriendDamageMode1_8;
import com.doomsdayclient.text.StringTable;

public class NoFriendDamage extends ClientModule {
  public static NoFriendDamage getNoFriendDamage(ModuleManager moduleManager2) {
    return new NoFriendDamage(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return true;
  }

  @Override
  public ModuleFactory getModuleFactory() {
    NoFriendDamage moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.doomsDay.clientState.minecraftVersion;
      if (super.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (NoFriendDamage) createObject(NoFriendDamageMode1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (NoFriendDamage) createObject(NoFriendDamageMode1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (NoFriendDamage) createObject(NoFriendDamageMode1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (NoFriendDamage) createObject(NoFriendDamageMode1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(NoFriendDamage.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  private NoFriendDamage(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_NOFRIENDDAMAGE, (byte) 5);
  }

  public NoFriendDamage(NoFriendDamage noFriendDamage) {
    super(noFriendDamage);
  }

  public void setObject7(Object object7) {
    if (this.append() != null) {
      this.append().setObject7(object7);
    }
  }

  public void setObject8(Object object8) {
    if (this.append() != null) {
      this.append().setObject8(object8);
    }
  }

  public NoFriendDamage append() {
    return (NoFriendDamage) super.append();
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return this.append();
  }
}
