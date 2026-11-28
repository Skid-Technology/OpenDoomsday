package com.doomsdayclient.render.font;

import com.doomsdayclient.gui.theme.TextureResourceHandle;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.memory.UnsafeMemory;

public final class SystemFontLoader extends FontFamily {
  private CloudFontAssetLoader cloudFontAssetLoader;
  private AwtFontAtlasBuilder awtFontAtlasBuilder;
  public static ProtectedString[] protectedStrings;
  private int index;

  static {
    ProtectedString[] texts =
        new ProtectedString[] {
          StringTable.STR_ARIAL, StringTable.STR_VERDANA, StringTable.STR_SEGOE_UI
        };
  }

  public SystemFontLoader(ProtectedString[] texts) {
    try {
      this.cloudFontAssetLoader = new CloudFontAssetLoader(texts);
    } catch (Throwable exception) {
      this.getAwtFontAtlasBuilde();
      ClientLog.applyThrowable(exception);
    }
  }

  private AwtFontAtlasBuilder getAwtFontAtlasBuilde() {
    if (this.awtFontAtlasBuilder == null) {
      ProtectedString arialMs = StringTable.STR_ARIAL_MS;
      this.awtFontAtlasBuilder = new AwtFontAtlasBuilder(arialMs);
    }

    return this.awtFontAtlasBuilder;
  }

  @Override
  public final int getInt(FontDescriptor fontDescriptor) {
    if (this.awtFontAtlasBuilder != null) {
      return this.awtFontAtlasBuilder.getInt(fontDescriptor);
    } else {
      try {
        if (this.cloudFontAssetLoader != null) {
          return this.cloudFontAssetLoader.getInt(fontDescriptor);
        }
      } catch (Throwable exception) {
      }

      return this.getAwtFontAtlasBuilde().getInt(fontDescriptor);
    }
  }

  @Override
  public final boolean matchesFontDescriptor(FontDescriptor fontDescriptor, int intValue) {
    if (this.awtFontAtlasBuilder != null) {
      return this.awtFontAtlasBuilder.matchesFontDescriptor(fontDescriptor, intValue);
    } else {
      try {
        if (this.cloudFontAssetLoader != null) {
          return this.cloudFontAssetLoader.matchesFontDescriptor(fontDescriptor, intValue);
        }
      } catch (Throwable exception) {
      }

      return this.getAwtFontAtlasBuilde().matchesFontDescriptor(fontDescriptor, intValue);
    }
  }

  @Override
  public final int createInt(FontDescriptor fontDescriptor, int intValue) {
    if (this.awtFontAtlasBuilder != null) {
      return this.awtFontAtlasBuilder.createInt(fontDescriptor, intValue);
    } else {
      try {
        if (this.cloudFontAssetLoader != null) {
          return this.cloudFontAssetLoader.createInt(fontDescriptor, intValue);
        }
      } catch (Throwable exception) {
      }

      return this.getAwtFontAtlasBuilde().createInt(fontDescriptor, intValue);
    }
  }

  @Override
  public final void applyFontDescriptor(
      FontDescriptor fontDescriptor,
      int intValue,
      TextureResourceHandle textureResourceHandle,
      int intValue2,
      int intValue3) {
    if (this.awtFontAtlasBuilder != null) {
      this.awtFontAtlasBuilder.applyFontDescriptor(
          fontDescriptor,
          intValue,
          textureResourceHandle.getTextureResourceHan(),
          intValue2,
          intValue3);
    } else {
      try {
        this.cloudFontAssetLoader.applyFontDescriptor(
            fontDescriptor, intValue, textureResourceHandle, intValue2, intValue3);
      } catch (Throwable exception) {
        this.index++;
        if (this.index < 5) {
          UnsafeMemory.setThrowable(exception);
        }

        this.getAwtFontAtlasBuilde()
            .applyFontDescriptor(
                fontDescriptor,
                intValue,
                textureResourceHandle.getTextureResourceHan(),
                intValue2,
                intValue3);
      }
    }
  }

  @Override
  public final void execute() {
    if (this.cloudFontAssetLoader != null) {
      this.cloudFontAssetLoader.execute();
    }

    if (this.awtFontAtlasBuilder != null) {
      this.awtFontAtlasBuilder.execute();
    }
  }

  @Override
  public final TextureResourceHandle createTextureResourceHan(
      int intValue, int intValue2, int intValue3) {
    return this.awtFontAtlasBuilder != null
        ? this.awtFontAtlasBuilder.createTextureResourceHan(intValue, intValue2, intValue3)
        : this.cloudFontAssetLoader.createTextureResourceHan(intValue, intValue2, intValue3);
  }

  @Override
  public final boolean matchesProtectedString(ProtectedString text, int intValue) {
    if (text.getInt() == 0) {
      return false;
    } else if (this.awtFontAtlasBuilder != null) {
      return this.awtFontAtlasBuilder.matchesProtectedString(text, intValue);
    } else {
      try {
        if (this.cloudFontAssetLoader != null) {
          return this.cloudFontAssetLoader.matchesProtectedString(text, intValue);
        }
      } catch (Throwable exception) {
      }

      return this.getAwtFontAtlasBuilde().matchesProtectedString(text, intValue);
    }
  }

  @Override
  public final int createInt(ProtectedString text, int intValue, int intValue2, int intValue3) {
    if (this.awtFontAtlasBuilder != null) {
      return this.awtFontAtlasBuilder.createInt(text, intValue, intValue2, intValue3);
    } else {
      try {
        if (this.cloudFontAssetLoader != null) {
          return this.cloudFontAssetLoader.createInt(text, intValue, intValue2, intValue3);
        }
      } catch (Throwable exception) {
      }

      return this.getAwtFontAtlasBuilde().createInt(text, intValue, intValue2, intValue3);
    }
  }
}
