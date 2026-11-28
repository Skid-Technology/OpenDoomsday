package com.doomsdayclient.render.font;

public final class FontGlyphColorHelper {
  public static int getInt(char character) {
    if (character >= '0' && character <= '9') {
      return character - 48;
    } else if (character >= 'a' && character <= 'f') {
      return character - 87;
    } else if (character >= 'k' && character <= 'o') {
      return character - 91;
    } else if (character == 'r') {
      return 21;
    } else if (character >= 'A' && character <= 'F') {
      return character - 55;
    } else if (character >= 'K' && character <= 'O') {
      return character - 59;
    } else {
      return character == 82 ? 21 : 15;
    }
  }
}
