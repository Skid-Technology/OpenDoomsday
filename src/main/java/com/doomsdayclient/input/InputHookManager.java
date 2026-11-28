package com.doomsdayclient.input;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.reflect.Reflector;

public class InputHookManager {
  public DoomsDay doomsDay;

  public static InputHookManager getInputHookManager(DoomsDay doomsDay2) {
    InputHookManager inputHookManager = null;

    try {
      MinecraftVersion minecraftVersion = doomsDay2.clientState.minecraftVersion;
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_12_2)) {
        inputHookManager = (InputHookManager) Reflector.getObject(Lwjgl2InputHook.class);
      } else if (minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V26_3)) {
        inputHookManager = (InputHookManager) Reflector.getObject(SdlInputHook.class);
      } else {
        inputHookManager = (InputHookManager) Reflector.getObject(GlfwInputHook.class);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(InputHookManager.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    if (inputHookManager == null) {
      inputHookManager = new InputHookManager();
    }

    inputHookManager.doomsDay = doomsDay2;
    return inputHookManager;
  }

  public boolean isActive() {
    return false;
  }

  public void execute() {}

  public void update() {}

  public void tick() {}

  public void applyLong(long longValue, int intValue, int intValue2) {}
}
