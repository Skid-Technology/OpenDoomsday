package com.doomsdayclient.render.font;

import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.gui.theme.AtlasTextureHandle;
import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.gui.theme.TextureResourceHandle;
import com.doomsdayclient.lib.png.PngDataSource;
import com.doomsdayclient.lib.png.PngRowBuffer;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.util.collections.CollectionPredicate;
import com.doomsdayclient.util.collections.FastHashMap;
import com.doomsdayclient.util.io.SeekableByteStream;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.io.DataInputStream;
import java.util.Iterator;

public abstract class PackedFontDataLoader extends FontFamily {
  private final FastHashMap fastHashMap = new FastHashMap();

  public abstract byte[] createByteArray(
      ProtectedString text, int intValue, int intValue2, int intValue3);

  public abstract byte[] createByteArray(ProtectedString text, ProtectedString text2);

  private PngDataSource getPngDataSource(ProtectedString text) {
    PngDataSource pngDataSource;
    if ((pngDataSource = (PngDataSource) this.fastHashMap.getObject(text)) == null) {
      PngDataSource pngDataSource2 = pngDataSource = new PngDataSource(text, this);

      try {
        byte[] bytes =
            pngDataSource2.packedFontDataLoader.createByteArray(
                pngDataSource2.protectedString,
                new ProtectedStringBuilder(pngDataSource2.protectedString)
                    .appendChar('.')
                    .appendString("data")
                    .getProtectedString());
        pngDataSource2.unicodeGlyphMetrics =
            new UnicodeGlyphMetrics(new DataInputStream(new SeekableByteStream(bytes)));
        UnsafeMemory.setByteArray(bytes);
        pngDataSource2.pngRowBuffers2 =
            new PngRowBuffer[pngDataSource2.unicodeGlyphMetrics.size + 1];
        pngDataSource2.glyphKerningPairs2 =
            new GlyphKerningPair[pngDataSource2.unicodeGlyphMetrics.size + 1][16];
      } catch (ClientRuntimeException clientRuntimeException) {
        throw clientRuntimeException;
      } catch (Exception exception) {
        throw new ClientRuntimeException(exception);
      }

      this.fastHashMap.createObject(text, pngDataSource);
    }

    return pngDataSource;
  }

  @Override
  public final int createInt(ProtectedString text, int intValue, int intValue2, int intValue3) {
    return this.getPngDataSource(text).createInt(intValue3, intValue, intValue2);
  }

  @Override
  public final boolean matchesProtectedString(ProtectedString text, int intValue) {
    return (!(text.getInt() == 0) && (this.getPngDataSource(text).matchesInt(intValue)));
  }

  @Override
  public final int getInt(FontDescriptor fontDescriptor) {
    return this.getPngDataSource(fontDescriptor.protectedString).findInt(fontDescriptor.count);
  }

  @Override
  public final boolean matchesFontDescriptor(FontDescriptor fontDescriptor, int intValue) {
    return this.getPngDataSource(fontDescriptor.protectedString).matchesInt(intValue);
  }

  @Override
  public final int createInt(FontDescriptor fontDescriptor, int intValue) {
    return this.getPngDataSource(fontDescriptor.protectedString)
        .createInt(intValue, fontDescriptor.index, fontDescriptor.count);
  }

  @Override
  public final void applyFontDescriptor(
      FontDescriptor fontDescriptor,
      int intValue,
      TextureResourceHandle textureResourceHandle,
      int intValue2,
      int intValue3) {
    this.getPngDataSource(fontDescriptor.protectedString)
        .applyInt(
            fontDescriptor.index,
            fontDescriptor.count,
            intValue,
            textureResourceHandle,
            intValue2,
            intValue3,
            ClickGuiTheme.CLICK_GUI_THEME);
  }

  @Override
  public final void execute() {
    Iterator iterator = this.fastHashMap.iterator();

    while (iterator.hasNext()) {
      PngDataSource object2;
      if ((object2 = (PngDataSource) ((CollectionPredicate) iterator.next()).object2).pngRowBuffers
          != null) {
        for (int pngRowBufferIndex = 0;
            pngRowBufferIndex < object2.pngRowBuffers.length;
            pngRowBufferIndex++) {
          if (object2.pngRowBuffers[pngRowBufferIndex] != null) {
            for (int index = 0; index < object2.pngRowBuffers[pngRowBufferIndex].length; index++) {
              if (object2.pngRowBuffers[pngRowBufferIndex][index] != null) {
                for (int index2 = 0;
                    index2 < object2.pngRowBuffers[pngRowBufferIndex][index].length;
                    index2++) {
                  if (object2.pngRowBuffers[pngRowBufferIndex][index][index2] != null) {
                    UnsafeMemory.setByteArray(
                        object2.pngRowBuffers[pngRowBufferIndex][index][index2].bytes);
                  }

                  object2.pngRowBuffers[pngRowBufferIndex][index][index2] = null;
                }
              }

              object2.pngRowBuffers[pngRowBufferIndex][index] = null;
            }
          }

          object2.pngRowBuffers[pngRowBufferIndex] = null;
        }
      }

      if (object2.glyphKerningPairs != null) {
        for (int glyphKerningPairIndex = 0;
            glyphKerningPairIndex < object2.glyphKerningPairs.length;
            glyphKerningPairIndex++) {
          if (object2.glyphKerningPairs[glyphKerningPairIndex] != null) {
            for (int index3 = 0;
                index3 < object2.glyphKerningPairs[glyphKerningPairIndex].length;
                index3++) {
              if (object2.glyphKerningPairs[glyphKerningPairIndex][index3] != null) {
                for (int index4 = 0;
                    index4 < object2.glyphKerningPairs[glyphKerningPairIndex][index3].length;
                    index4++) {
                  if (object2.glyphKerningPairs[glyphKerningPairIndex][index3][index4] != null) {
                    for (int pngRowBufferIndex2 = 0;
                        pngRowBufferIndex2 < object2.pngRowBuffers.length;
                        pngRowBufferIndex2++) {
                      object2
                              .glyphKerningPairs[glyphKerningPairIndex][index3][index4][
                              pngRowBufferIndex2] =
                          null;
                    }
                  }

                  object2.glyphKerningPairs[glyphKerningPairIndex][index3][index4] = null;
                }
              }

              object2.glyphKerningPairs[glyphKerningPairIndex][index3] = null;
            }
          }

          object2.glyphKerningPairs[glyphKerningPairIndex] = null;
        }
      }

      if (object2.pngRowBuffers2 != null) {
        for (int pngRowBuffers2Index = 0;
            pngRowBuffers2Index < object2.pngRowBuffers2.length;
            pngRowBuffers2Index++) {
          if (object2.pngRowBuffers2[pngRowBuffers2Index] != null) {
            UnsafeMemory.setByteArray(object2.pngRowBuffers2[pngRowBuffers2Index].bytes);
          }

          object2.pngRowBuffers2[pngRowBuffers2Index] = null;
        }

        object2.pngRowBuffers2 = null;
      }

      if (object2.glyphKerningPairs2 != null) {
        for (int glyphKerningPairs2Index = 0;
            glyphKerningPairs2Index < object2.glyphKerningPairs2.length;
            glyphKerningPairs2Index++) {
          object2.glyphKerningPairs2[glyphKerningPairs2Index] = null;
        }

        object2.glyphKerningPairs2 = null;
      }

      object2.hashMap.clear();
    }

    this.fastHashMap.execute();
  }

  @Override
  public final TextureResourceHandle createTextureResourceHan(
      int intValue, int intValue2, int intValue3) {
    return new AtlasTextureHandle(intValue, intValue2, intValue3);
  }
}
