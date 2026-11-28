package com.doomsdayclient.platform;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import org.lwjgl.Version;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.system.APIUtil;
import org.lwjgl.system.JNI;

public class Win32WindowNativeHandle extends WindowNativeHandle {
  public static long address;
  public boolean enabled;

  public Win32WindowNativeHandle() {
    String version;
    int length = (version = Version.getVersion()).length();

    for (int versionIndex = 0; versionIndex < version.length(); versionIndex++) {
      char character;
      if ((character = version.charAt(versionIndex)) != '.' && !Character.isDigit(character)) {
        length = versionIndex;
        break;
      }
    }

    version = version.substring(0, length);
    this.enabled =
        (MinecraftVersion.getInt(new ProtectedString(version), StringTable.STR_3_2_1) <= 0);
  }

  @Override
  public long getLong() {
    return 0L;
  }

  @Override
  public long getLong(long longValue) {
    return 0L;
  }

  @Override
  public long findLong(long longValue) {
    if (address == 0L) {
      address =
          APIUtil.apiGetFunctionAddress(
              GLFW.getLibrary(), StringTable.STR_GLFWGETWIN32WINDOW.readString());
    }

    if (address == 0L) {
      return 0L;
    } else {
      return this.enabled ? JNI.invokePP(address, longValue) : JNI.invokePP(longValue, address);
    }
  }

  @Override
  public long fromLong(long longValue) {
    return 0L;
  }
}
