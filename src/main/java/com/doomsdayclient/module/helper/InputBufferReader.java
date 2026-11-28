package com.doomsdayclient.module.helper;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.reflect.Reflector;

public abstract class InputBufferReader {
  public ModuleManager moduleManager;
  public static boolean enabled;

  public static InputBufferReader getInputBufferReader(ModuleManager moduleManager2) {
    InputBufferReader inputBufferReader = null;

    try {
      MinecraftVersion minecraftVersion = moduleManager2.doomsDay.clientState.minecraftVersion;
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_12_2)) {
        inputBufferReader = (InputBufferReader) Reflector.getObject(Lwjgl2InputBufferReader.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, minecraftVersion, MinecraftVersion.V1_13_2)) {
        inputBufferReader = (InputBufferReader) Reflector.getObject(GlfwInputBufferReader.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, minecraftVersion, MinecraftVersion.V1_16_5)) {
        inputBufferReader = (InputBufferReader) Reflector.getObject(NativeInputBufferReader.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V1_21_8)) {
        inputBufferReader = (InputBufferReader) Reflector.getObject(ModernInputBufferReader.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_9, minecraftVersion, MinecraftVersion.V26_2)) {
        inputBufferReader = (InputBufferReader) Reflector.getObject(WindowInputBufferReader.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V26_3, minecraftVersion, MinecraftVersion.V26_3)) {
        inputBufferReader = (InputBufferReader) Reflector.getObject(SdlInputBufferReader.class);
      }

      inputBufferReader.moduleManager = moduleManager2;
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(InputBufferReader.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return inputBufferReader;
  }

  public abstract void execute();

  public abstract void tick();
}
