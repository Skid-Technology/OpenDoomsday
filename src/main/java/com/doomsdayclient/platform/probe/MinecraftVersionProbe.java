package com.doomsdayclient.platform.probe;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.json.JsonObject;
import com.doomsdayclient.json.JsonParser;
import com.doomsdayclient.lib.asm.ClassReader;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import net.minecraft_26_3.SharedConstants;

public class MinecraftVersionProbe {
  public static MinecraftVersion getMinecraftVersion() {
    try {
      MinecraftVersion detected =
          getMinecraftVersion(getByteArray(StringTable.STR_VERSION_JSON.readString()));
      if (detected != null) {
        return detected;
      }
      try {
        SharedConstants.getCurrentVersion().name();
      } catch (Throwable ignored) {
      }
      detected =
          getMinecraftVersion(
              MinecraftVersionProbe.class.getResourceAsStream(
                  StringTable.STR_NET_MINECRAFT_REALMS_REALMSSHAREDC.readString()));
      if (detected != null) {
        return detected;
      }
      try (InputStream bridgeClass =
          MinecraftVersionProbe.class.getResourceAsStream(
              StringTable.STR_NET_MINECRAFT_REALMS_REALMSBRIDGE.readString())) {
        if (bridgeClass != null) {
          GameVersionClassVisitor visitor = new GameVersionClassVisitor();
          new ClassReader(bridgeClass).applyClassVisitor(visitor, 0);
          if (visitor.string != null) {
            return new MinecraftVersion(
                new ProtectedString(visitor.string),
                MinecraftVersion.getProtectedString(visitor.string),
                -1);
          }
        }
      }
      try {
        if (UnsafeMemory.getInt() > 21) {
          detected =
              getMinecraftVersion(
                  MinecraftVersionProbe.class.getResourceAsStream(
                      StringTable.STR_NET_MINECRAFT_SHAREDCONSTANTS_CLAS.readString()));
          if (detected != null) {
            return detected;
          }
        }
      } catch (Throwable ignored) {
      }
      try (InputStream serverClass =
          MinecraftVersionProbe.class.getResourceAsStream(
              StringTable.STR_NET_MINECRAFT_SERVER_MINECRAFTSERV.readString())) {
        if (serverClass != null) {
          RealmsConstantsClassVisitor visitor = new RealmsConstantsClassVisitor();
          new ClassReader(serverClass).applyClassVisitor(visitor, 0);
          if (visitor.string != null) {
            return new MinecraftVersion(
                new ProtectedString(visitor.string),
                MinecraftVersion.getProtectedString(visitor.string),
                visitor.index);
          }
        }
      }
      try (InputStream clientClass =
          MinecraftVersionProbe.class.getResourceAsStream(
              StringTable.STR_NET_MINECRAFT_CLIENT_MINECRAFT_CLA.readString())) {
        if (clientClass != null) {
          MainWindowTitleClassVisitor visitor = new MainWindowTitleClassVisitor();
          new ClassReader(clientClass).applyClassVisitor(visitor, 0);
          if (visitor.string != null) {
            return new MinecraftVersion(
                new ProtectedString(visitor.string),
                MinecraftVersion.getProtectedString(visitor.string),
                visitor.index);
          }
        }
      }
    } catch (Throwable failure) {
      ClientLog.applyThrowable(failure);
    }
    return null;
  }

  private static MinecraftVersion getMinecraftVersion(byte[] bytes) {
    if (bytes == null) {
      return null;
    } else {
      try {
        JsonObject jsonObject =
            (JsonObject)
                new JsonParser().getObject(new ProtectedString(bytes, StandardCharsets.UTF_8));

        for (int byteIndex = 0; byteIndex < bytes.length; byteIndex++) {
          bytes[byteIndex] = 0;
        }

        ProtectedString text = (ProtectedString) jsonObject.getObject(StringTable.STR_ID);
        if (StringTable.STR_26_3_SNAPSHOT_1.matchesProtectedCharSeque(text)) {
          MinecraftVersion.enabled = true;
          return MinecraftVersion.V26_3;
        }

        ProtectedString text2 = (ProtectedString) jsonObject.getObject(StringTable.STR_NAME3);
        ProtectedString text3 =
            (ProtectedString) jsonObject.getObject(StringTable.STR_RELEASE_TARGET);
        int intValue = 0;

        try {
          intValue = ((Number) jsonObject.getObject(StringTable.STR_PROTOCOL_VERSION2)).intValue();
        } catch (Throwable exception) {
        }

        if (text2 == null) {
          text2 = text;
        } else if (text != null && text.getInt() < text2.getInt()) {
          text2 = text;
        }

        if (text3 == null) {
          if (text2 != null && MinecraftVersion.matchesProtectedCharSeque(text2)) {
            text3 = text2;
          } else if (text != null && MinecraftVersion.matchesProtectedCharSeque(text)) {
            text3 = text;
          }
        }

        if (text2 != null && text3 != null) {
          return new MinecraftVersion(text2, text3, intValue);
        }
      } catch (Throwable exception2) {
        ClientLog.applyThrowable(exception2);
      }

      return null;
    }
  }

  private static MinecraftVersion getMinecraftVersion(InputStream input)
      throws java.io.IOException {
    ClientLog.setCharSequence("fromRealmsSharedConstants ".concat(String.valueOf(input)));
    if (input == null) {
      return null;
    } else {
      ClassReader classReader = new ClassReader(input);
      SharedConstantsClassVisitor sharedConstantsClassVisitor = new SharedConstantsClassVisitor();
      classReader.applyClassVisitor(sharedConstantsClassVisitor, 0);
      String string = sharedConstantsClassVisitor.string;
      int index = sharedConstantsClassVisitor.index;
      ClientLog.setCharSequence("versionName ".concat(String.valueOf(string)));
      ClientLog.setCharSequence("protocol ".concat(String.valueOf(index)));
      if (string == null && index > 0 && index < 1000) {
        return MinecraftVersion.getMinecraftVersion(index);
      } else {
        return string != null
            ? new MinecraftVersion(
                new ProtectedString(string), MinecraftVersion.getProtectedString(string), index)
            : null;
      }
    }
  }

  private static byte[] getByteArray(String resourceName) {
    try (InputStream input = MinecraftVersionProbe.class.getResourceAsStream(resourceName)) {
      return input == null ? null : input.readAllBytes();
    } catch (Throwable failure) {
      ClientLog.applyThrowable(failure);
      return null;
    }
  }

  public static boolean matchesString(String text) {
    ProtectedString text2;
    if (MinecraftVersion.matchesProtectedCharSeque(text2 = new ProtectedString(text))) {
      return true;
    } else if (MinecraftVersion.supportsProtectedCharSeque(text2)) {
      return true;
    } else if (MinecraftVersion.checkProtectedCharSeque(text2)) {
      return true;
    } else if (MinecraftVersion.containsProtectedCharSeque(text2)) {
      return true;
    } else if (MinecraftVersion.matchesProtectedString(text2)) {
      return true;
    } else if (MinecraftVersion.isValidProtectedCharSeque(text2)) {
      return true;
    } else {
      return (MinecraftVersion.supportsProtectedString(text2));
    }
  }
}
