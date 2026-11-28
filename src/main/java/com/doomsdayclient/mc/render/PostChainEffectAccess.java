package com.doomsdayclient.mc.render;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.VersionedAccessor;
import com.doomsdayclient.reflect.Reflector;
import java.util.function.BiConsumer;

public abstract class PostChainEffectAccess extends VersionedAccessor {
  public static PostChainEffectAccess getPostChainEffectAcc(MinecraftVersion minecraftVersion) {
    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, minecraftVersion, MinecraftVersion.V1_14_4)) {
        return (PostChainEffectAccess) Reflector.getObject(PostChainEffectAccess1_14.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_15, minecraftVersion, MinecraftVersion.V1_15_2)) {
        return (PostChainEffectAccess) Reflector.getObject(PostChainEffectAccess1_15.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_16, minecraftVersion, MinecraftVersion.V1_16_1)) {
        return (PostChainEffectAccess) Reflector.getObject(PostChainEffectAccess1_16.class);
      }

      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_16_2, minecraftVersion, MinecraftVersion.V1_16_5)) {
        return (PostChainEffectAccess) Reflector.getObject(PostChainEffectAccess1_16_2.class);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(PostChainEffectAccess.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  public abstract void applyObject(Object value, int intValue);

  public void setObject(Object object) {}

  public void execute() {}

  public abstract boolean isActive();

  public abstract boolean isValid();

  public abstract boolean isReady();

  public abstract void applyObject(Object value, BiConsumer biConsumer);
}
