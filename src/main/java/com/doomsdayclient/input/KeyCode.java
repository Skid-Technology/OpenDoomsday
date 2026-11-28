package com.doomsdayclient.input;

import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import java.util.HashMap;

public final class KeyCode {
  private static KeyNameRegistry[] keyNameRegistries = new KeyNameRegistry[384];
  private static KeyNameRegistry[] keyNameRegistries2 = new KeyNameRegistry[256];
  private static KeyNameRegistry[] keyNameRegistries3 = new KeyNameRegistry[16];
  private static KeyNameRegistry[] keyNameRegistries4 = new KeyNameRegistry[512];
  private static KeyNameRegistry[] keyNameRegistries5 = new KeyNameRegistry[16];
  private static HashMap hashMap = new HashMap(256);
  public static KeyNameRegistry keyNameRegistry =
      getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_NONE, 0, 0, 0));
  public static KeyNameRegistry keyNameRegistry2 =
      getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_A, 65, 30, 4));
  public static KeyNameRegistry keyNameRegistry3 =
      getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_C4, 67, 46, 6));
  public static KeyNameRegistry keyNameRegistry4 =
      getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_L, 76, 38, 15));
  public static KeyNameRegistry keyNameRegistry5 =
      getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_O, 79, 24, 18));
  public static KeyNameRegistry keyNameRegistry6 =
      getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_S, 83, 31, 22));
  public static KeyNameRegistry keyNameRegistry7 =
      getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_V, 86, 47, 25));
  public static KeyNameRegistry keyNameRegistry8 =
      getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_X, 88, 45, 27));
  public static KeyNameRegistry keyNameRegistry9 =
      getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_Y, 89, 21, 28));
  public static KeyNameRegistry keyNameRegistry10 =
      getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_Z2, 90, 44, 29));
  public static KeyNameRegistry keyNameRegistry11 =
      getKeyNameRegistry(
          new KeyNameRegistry(StringTable.STR_GRAVE_ACCENT, StringTable.STR_SYMBOL_7E, 96, 41, 53));
  public static KeyNameRegistry keyNameRegistry12 =
      getKeyNameRegistry(
          new KeyNameRegistry(StringTable.STR_ESCAPE, StringTable.protectedString15, 256, 1, 41));
  public static KeyNameRegistry keyNameRegistry13 =
      getKeyNameRegistry(
          new KeyNameRegistry(StringTable.STR_ENTER, StringTable.STR_ENT, 257, 28, 40));
  public static KeyNameRegistry keyNameRegistry14 =
      getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_TAB, 258, 15, 43));
  public static KeyNameRegistry keyNameRegistry15 =
      getKeyNameRegistry(
          new KeyNameRegistry(StringTable.STR_BACKSPACE, StringTable.STR_BKSP, 259, 14, 42));
  public static KeyNameRegistry keyNameRegistry16 =
      getKeyNameRegistry(
          new KeyNameRegistry(StringTable.STR_DELETE, StringTable.STR_DEL, 261, 211, 76));
  public static KeyNameRegistry keyNameRegistry17 =
      getKeyNameRegistry(
          new KeyNameRegistry(StringTable.STR_RIGHT, StringTable.STR_RGT, 262, 205, 79));
  public static KeyNameRegistry keyNameRegistry18 =
      getKeyNameRegistry(
          new KeyNameRegistry(StringTable.STR_LEFT, StringTable.STR_LFT, 263, 203, 80));
  public static KeyNameRegistry keyNameRegistry19 =
      getKeyNameRegistry(
          new KeyNameRegistry(StringTable.STR_DOWN, StringTable.STR_DN, 264, 208, 81));
  public static KeyNameRegistry keyNameRegistry20 =
      getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_UP, 265, 200, 82));
  public static KeyNameRegistry keyNameRegistry21 =
      getKeyNameRegistry(
          new KeyNameRegistry(StringTable.STR_HOME, StringTable.STR_HM, 268, 199, 74));
  public static KeyNameRegistry keyNameRegistry22 =
      getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_END, 269, 207, 77));
  public static KeyNameRegistry keyNameRegistry23 =
      getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_F3, 292, 61, 60));
  public static KeyNameRegistry keyNameRegistry24 =
      getKeyNameRegistry(
          new KeyNameRegistry(StringTable.STR_KP_ENTER, StringTable.STR_NENT, 335, 28, 88));
  public static KeyNameRegistry keyNameRegistry25 =
      getKeyNameRegistry(
          new KeyNameRegistry(StringTable.STR_LEFT_SHIFT, StringTable.STR_LSHIFT, 340, 42, 225));
  public static KeyNameRegistry keyNameRegistry26 =
      getKeyNameRegistry(
          new KeyNameRegistry(StringTable.STR_LEFT_CONTROL, StringTable.STR_LCTRL, 341, 29, 224));
  public static KeyNameRegistry keyNameRegistry27 =
      getKeyNameRegistry(
          new KeyNameRegistry(StringTable.STR_LEFT_ALT, StringTable.STR_LALT, 342, 56, 226));
  public static KeyNameRegistry keyNameRegistry28 =
      getKeyNameRegistry(
          new KeyNameRegistry(StringTable.STR_LEFT_SUPER, StringTable.STR_LWIN, 343, -1, 227));
  public static KeyNameRegistry keyNameRegistry29 =
      getKeyNameRegistry(
          new KeyNameRegistry(StringTable.STR_RIGHT_SHIFT, StringTable.STR_RSHIFT, 344, 54, 229));
  public static KeyNameRegistry keyNameRegistry30 =
      getKeyNameRegistry(
          new KeyNameRegistry(StringTable.STR_RIGHT_CONTROL, StringTable.STR_RCTRL, 345, 157, 228));
  public static KeyNameRegistry keyNameRegistry31 =
      getKeyNameRegistry(
          new KeyNameRegistry(StringTable.STR_RIGHT_ALT, StringTable.STR_RALT, 346, 184, 230));
  public static KeyNameRegistry keyNameRegistry32 =
      getKeyNameRegistry(
          new KeyNameRegistry(StringTable.STR_RIGHT_SUPER, StringTable.STR_RWIN, 347, -1, 231));
  public static KeyNameRegistry keyNameRegistry33 =
      getKeyNameRegistry(
          new KeyNameRegistry(StringTable.STR_MOUSE_0, StringTable.STR_M0, -100, -100, -101));
  public static KeyNameRegistry keyNameRegistry34 =
      getKeyNameRegistry(
          new KeyNameRegistry(StringTable.STR_MOUSE_1, StringTable.STR_M1, -101, -101, -103));
  public static KeyNameRegistry keyNameRegistry35 =
      getKeyNameRegistry(
          new KeyNameRegistry(StringTable.STR_MOUSE_2, StringTable.STR_M2, -102, -102, -102));

  static {
    getKeyNameRegistry(
        new KeyNameRegistry(StringTable.STR_SPACE2, StringTable.STR_SPC, 32, 57, 44));
    getKeyNameRegistry(
        new KeyNameRegistry(StringTable.STR_APOSTROPHE, StringTable.STR_SYMBOL_27, 39, 40, 52));
    getKeyNameRegistry(
        new KeyNameRegistry(StringTable.STR_COMMA2, StringTable.STR_COMMA, 44, 51, 54));
    getKeyNameRegistry(
        new KeyNameRegistry(StringTable.STR_MINUS, StringTable.STR_DASH, 45, 12, 45));
    getKeyNameRegistry(
        new KeyNameRegistry(StringTable.STR_PERIOD, StringTable.STR_DOT, 46, 52, 55));
    getKeyNameRegistry(
        new KeyNameRegistry(StringTable.STR_SLASH2, StringTable.STR_SLASH, 47, 53, 56));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_02, 48, 11, 39));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_1, 49, 2, 30));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_22, 50, 3, 31));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_3, 51, 4, 32));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_4, 52, 5, 33));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_5, 53, 6, 34));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_6, 54, 7, 35));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_7, 55, 8, 36));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_8, 56, 9, 37));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_9, 57, 10, 38));
    getKeyNameRegistry(
        new KeyNameRegistry(StringTable.STR_SEMICOLON, StringTable.STR_SYMBOL_3B, 59, 39, 51));
    getKeyNameRegistry(
        new KeyNameRegistry(StringTable.STR_EQUAL, StringTable.STR_SYMBOL_3D, 61, 13, 46));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_B2, 66, 48, 5));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_D, 68, 32, 7));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_E, 69, 18, 8));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_F2, 70, 33, 9));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_G, 71, 34, 10));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_H, 72, 35, 11));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_I2, 73, 23, 12));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_J2, 74, 36, 13));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_K2, 75, 37, 14));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_M, 77, 50, 16));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_N3, 78, 49, 17));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_P, 80, 25, 19));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_Q, 81, 16, 20));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_R2, 82, 19, 21));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_T5, 84, 20, 23));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_U, 85, 22, 24));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_W, 87, 17, 26));
    getKeyNameRegistry(
        new KeyNameRegistry(StringTable.STR_LEFT_BRACKET, StringTable.STR_SYMBOL_5B, 91, 26, 47));
    getKeyNameRegistry(
        new KeyNameRegistry(StringTable.STR_BACKSLASH, StringTable.STR_SYMBOL_B80, 92, 43, 49));
    getKeyNameRegistry(
        new KeyNameRegistry(StringTable.STR_RIGHT_BRACKET, StringTable.STR_SYMBOL_5D, 93, 27, 48));
    getKeyNameRegistry(
        new KeyNameRegistry(StringTable.STR_WORLD_1, StringTable.STR_W1, 161, -1, -1));
    getKeyNameRegistry(
        new KeyNameRegistry(StringTable.STR_WORLD_2, StringTable.STR_W2, 162, 86, 100));
    getKeyNameRegistry(
        new KeyNameRegistry(StringTable.STR_INSERT, StringTable.STR_INS, 260, 210, 73));
    getKeyNameRegistry(
        new KeyNameRegistry(StringTable.STR_PAGE_UP, StringTable.STR_PGUP, 266, 201, 75));
    getKeyNameRegistry(
        new KeyNameRegistry(StringTable.STR_PAGE_DOWN, StringTable.STR_PGDN, 267, 209, 78));
    getKeyNameRegistry(
        new KeyNameRegistry(StringTable.STR_CAPS_LOCK, StringTable.STR_CAPS, 280, 58, 57));
    getKeyNameRegistry(
        new KeyNameRegistry(StringTable.STR_SCROLL_LOCK, StringTable.STR_SCRL, 281, 70, 71));
    getKeyNameRegistry(
        new KeyNameRegistry(StringTable.STR_NUM_LOCK, StringTable.STR_NUML, 282, 69, 83));
    getKeyNameRegistry(
        new KeyNameRegistry(StringTable.STR_PRINT_SCREEN, StringTable.STR_PRSC, 283, 183, 70));
    getKeyNameRegistry(
        new KeyNameRegistry(StringTable.STR_PAUSE, StringTable.STR_PAUS, 284, 197, 72));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_F1, 290, 59, 58));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_F22, 291, 60, 59));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_F4, 293, 62, 61));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_F5, 294, 63, 62));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_F6, 295, 64, 63));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_F7, 296, 65, 64));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_F8, 297, 66, 65));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_F9, 298, 67, 66));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_F10, 299, 68, 67));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_F11, 300, 87, 68));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_F12, 301, 88, 69));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_F13, 302, 100, 104));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_F14, 303, 101, 105));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_F15, 304, 102, 106));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_F16, 305, 103, 107));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_F17, 306, 104, 108));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_F18, 307, 105, 109));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_F19, 308, 113, 110));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_F20, 309, 107, 111));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_F21, 310, 108, 112));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_F222, 311, 109, 113));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_F23, 312, 110, 114));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_F24, 313, 118, 115));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_F25, 314, -1, -1));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_KP_0, StringTable.STR_N0, 320, 82, 98));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_KP_1, StringTable.STR_N1, 321, 79, 89));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_KP_2, StringTable.STR_N22, 322, 80, 90));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_KP_3, StringTable.STR_N32, 323, 81, 91));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_KP_4, StringTable.STR_N42, 324, 75, 92));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_KP_5, StringTable.STR_N52, 325, 76, 93));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_KP_6, StringTable.STR_N62, 326, 77, 94));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_KP_7, StringTable.STR_N72, 327, 71, 95));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_KP_8, StringTable.STR_N82, 328, 72, 96));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_KP_9, StringTable.STR_N9, 329, 73, 97));
    getKeyNameRegistry(
        new KeyNameRegistry(StringTable.STR_KP_DECIMAL, StringTable.STR_N7, 330, 83, 99));
    getKeyNameRegistry(
        new KeyNameRegistry(StringTable.STR_KP_DIVIDE, StringTable.STR_N8, 331, 181, 84));
    getKeyNameRegistry(
        new KeyNameRegistry(StringTable.STR_KP_MULTIPLY, StringTable.STR_N4, 332, 55, 85));
    getKeyNameRegistry(
        new KeyNameRegistry(StringTable.STR_KP_SUBTRACT, StringTable.STR_N6, 333, 74, 86));
    getKeyNameRegistry(
        new KeyNameRegistry(StringTable.STR_KP_ADD, StringTable.STR_N5, 334, 78, 87));
    getKeyNameRegistry(
        new KeyNameRegistry(StringTable.STR_KP_EQUAL, StringTable.STR_N10, 336, 89, 103));
    getKeyNameRegistry(new KeyNameRegistry(StringTable.STR_MENU, 348, -1, 101));
    getKeyNameRegistry(
        new KeyNameRegistry(StringTable.STR_MOUSE_3, StringTable.STR_M3, -103, -103, -104));
    getKeyNameRegistry(
        new KeyNameRegistry(StringTable.STR_MOUSE_4, StringTable.STR_M4, -104, -104, -105));
    getKeyNameRegistry(
        new KeyNameRegistry(StringTable.STR_MOUSE_5, StringTable.STR_M5, -105, -105, -106));
    getKeyNameRegistry(
        new KeyNameRegistry(StringTable.STR_MOUSE_6, StringTable.STR_M6, -106, -106, -107));
    getKeyNameRegistry(
        new KeyNameRegistry(StringTable.STR_MOUSE_7, StringTable.STR_M7, -107, -107, -108));
    getKeyNameRegistry(
        new KeyNameRegistry(StringTable.STR_MOUSE_8, StringTable.STR_M8, -108, -108, -109));
    getKeyNameRegistry(
        new KeyNameRegistry(StringTable.STR_MOUSE_9, StringTable.STR_M9, -109, -109, -110));
  }

  private static KeyNameRegistry getKeyNameRegistry(KeyNameRegistry keyNameRegistry36) {
    if (keyNameRegistry36.index <= -100) {
      int keyNameRegistries3Index = -keyNameRegistry36.index - 100;
      keyNameRegistries3[keyNameRegistries3Index] = keyNameRegistry36;
      if (keyNameRegistry36.size <= -100) {
        keyNameRegistries5[-keyNameRegistry36.size - 100] = keyNameRegistry36;
      }

      hashMap.put(keyNameRegistry36.protectedString, keyNameRegistry36);
      return keyNameRegistry36;
    } else if (keyNameRegistry36.index < 0) {
      return null;
    } else {
      keyNameRegistries[keyNameRegistry36.index] = keyNameRegistry36;
      if (keyNameRegistry36.count >= 0) {
        keyNameRegistries2[keyNameRegistry36.count] = keyNameRegistry36;
      }

      if (keyNameRegistry36.size >= 0) {
        keyNameRegistries4[keyNameRegistry36.size] = keyNameRegistry36;
      }

      hashMap.put(keyNameRegistry36.protectedString, keyNameRegistry36);
      return keyNameRegistry36;
    }
  }

  public static KeyNameRegistry getKeyNameRegistry(int keyNameRegistryIndex) {
    if (keyNameRegistryIndex == -1) {
      return null;
    } else {
      try {
        if (keyNameRegistryIndex < 0) {
          int keyNameRegistries3Index;
          return (keyNameRegistries3Index = -keyNameRegistryIndex - 100)
                  >= keyNameRegistries3.length
              ? null
              : keyNameRegistries3[keyNameRegistries3Index];
        } else {
          return keyNameRegistryIndex > keyNameRegistries.length
              ? null
              : keyNameRegistries[keyNameRegistryIndex];
        }
      } catch (Throwable exception) {
        return null;
      }
    }
  }

  public static KeyNameRegistry findKeyNameRegistry(int keyNameRegistries2Index) {
    try {
      if (keyNameRegistries2Index < 0) {
        int keyNameRegistries3Index;
        return (keyNameRegistries3Index = -keyNameRegistries2Index - 100)
                >= keyNameRegistries3.length
            ? null
            : keyNameRegistries3[keyNameRegistries3Index];
      } else {
        return keyNameRegistries2Index > keyNameRegistries2.length
            ? null
            : keyNameRegistries2[keyNameRegistries2Index];
      }
    } catch (Throwable exception) {
      return null;
    }
  }

  public static KeyNameRegistry fromInt(int keyNameRegistries4Index) {
    if (keyNameRegistries4Index <= -100) {
      int keyNameRegistries5Index;
      return (keyNameRegistries5Index = -keyNameRegistries4Index - 100) < keyNameRegistries5.length
          ? keyNameRegistries5[keyNameRegistries5Index]
          : null;
    } else {
      return keyNameRegistries4Index >= 0 && keyNameRegistries4Index < keyNameRegistries4.length
          ? keyNameRegistries4[keyNameRegistries4Index]
          : null;
    }
  }

  public static KeyNameRegistry parseKeyNameRegistry(int keyNameRegistries3Index) {
    return keyNameRegistries3Index >= 0 && keyNameRegistries3Index < keyNameRegistries3.length
        ? keyNameRegistries3[keyNameRegistries3Index]
        : null;
  }

  public static KeyNameRegistry getKeyNameRegistry(ProtectedString text) {
    return text == null ? null : (KeyNameRegistry) hashMap.get(text);
  }
}
