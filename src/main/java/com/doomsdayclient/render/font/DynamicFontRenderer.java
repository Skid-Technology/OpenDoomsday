package com.doomsdayclient.render.font;

import com.doomsdayclient.gui.atlas.AtlasDrawQuad;
import com.doomsdayclient.gui.atlas.AtlasDrawQuadEntry;
import com.doomsdayclient.gui.atlas.AtlasTextureUploadTask;
import com.doomsdayclient.gui.atlas.GlyphAtlas;
import com.doomsdayclient.gui.theme.AtlasTextureHandle;
import com.doomsdayclient.jvm.FontResourceEntry;
import com.doomsdayclient.jvm.FontResourceEntryAccessor;
import com.doomsdayclient.jvm.FontResourceEntryAdapter;
import com.doomsdayclient.jvm.FontResourceEntryDelegate;
import com.doomsdayclient.jvm.FontResourceEntryHandler;
import com.doomsdayclient.jvm.FontResourceEntryProvider;
import com.doomsdayclient.jvm.FontResourceEntryResolver;
import com.doomsdayclient.jvm.FontResourceEntryStrategy;
import com.doomsdayclient.jvm.GuiFontResourceCoordinator;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.util.io.VarIntCodec;
import com.doomsdayclient.util.math.GeometryHelper;
import com.doomsdayclient.util.math.MathHelper;
import java.util.HashMap;

public class DynamicFontRenderer {
  public GuiFontResourceCoordinator guiFontResourceCoordinator;
  private double x = 1.0;
  private GlyphAtlas glyphAtlas;
  private final AtlasDrawQuad[] atlasDrawQuads = new AtlasDrawQuad[1024];
  private final VarIntCodec varIntCodec = new VarIntCodec();
  private final GeometryHelper geometryHelper = new GeometryHelper();
  private final HashMap hashMap = new HashMap();
  private final HashMap hashMap2 = new HashMap();
  private final HashMap hashMap3 = new HashMap();
  private final HashMap hashMap4 = new HashMap();
  private final HashMap hashMap5 = new HashMap();
  private AtlasDrawQuad atlasDrawQuad;
  private final AtlasDrawQuad[] atlasDrawQuads2 = new AtlasDrawQuad[256];
  private final AtlasDrawQuadEntry[] atlasDrawQuadEntries = new AtlasDrawQuadEntry[256];
  private final HashMap hashMap6 = new HashMap();

  public DynamicFontRenderer(GlyphAtlas glyphAtlas2) {
    this.glyphAtlas = glyphAtlas2;
  }

  private final AtlasTextureHandle createAtlasTextureHandle(int intValue, int intValue2) {
    return new AtlasTextureHandle(intValue + 2, intValue2 + 2, 10);
  }

  public final void setInt(int atlasDrawQuadIndex) {
    AtlasTextureHandle atlasTextureHandle;
    byte[] bytes;
    WindowsEnvironmentKeys.applyByteArray(
        bytes =
            (byte[])
                (atlasTextureHandle =
                        this.createAtlasTextureHandle(atlasDrawQuadIndex, atlasDrawQuadIndex))
                    .getObject(),
        0);
    int index = atlasTextureHandle.getIndex();
    atlasTextureHandle.getCount();
    FontAlignmentHelper.applyByteArray(bytes, index, 1, 1, atlasDrawQuadIndex);
    this.atlasDrawQuads[atlasDrawQuadIndex] = this.createAtlasDrawQuad(atlasTextureHandle, false);
  }

  public final void update() {
    AtlasTextureHandle atlasTextureHandle;
    byte[] bytes;
    WindowsEnvironmentKeys.applyByteArray(
        bytes = (byte[]) (atlasTextureHandle = this.createAtlasTextureHandle(1, 1)).getObject(),
        -1);
    bytes[0] = -1;
    bytes[1] = -1;
    bytes[2] = -1;
    bytes[3] = -1;
    GlyphAtlas glyphAtlas2 = this.glyphAtlas;
    int index = atlasTextureHandle.getIndex();
    AtlasTextureUploadTask atlasTextureUploadTask = DynamicFontRenderer::readAtlasDrawQuad;
    this.atlasDrawQuad =
        glyphAtlas2.createAtlasDrawQuad(bytes, 0, 0, 1, 1, index, atlasTextureUploadTask);
  }

  public final void applyInt(int intValue, int intValue2) {
    AtlasTextureHandle atlasTextureHandle;
    byte[] bytes;
    WindowsEnvironmentKeys.applyByteArray(
        bytes =
            (byte[])
                (atlasTextureHandle = this.createAtlasTextureHandle(intValue, intValue))
                    .getObject(),
        0);
    int index = atlasTextureHandle.getIndex();
    atlasTextureHandle.getCount();
    FontAlignmentHelper.updateByteArray(bytes, index, intValue, intValue2);
    this.hashMap.put(
        new VarIntCodec(findInt(intValue, intValue2)),
        this.createAtlasDrawQuad(atlasTextureHandle, false));
  }

  public final void applyInt(int intValue, int intValue2, int intValue3) {
    AtlasTextureHandle atlasTextureHandle;
    byte[] bytes;
    WindowsEnvironmentKeys.applyByteArray(
        bytes =
            (byte[])
                (atlasTextureHandle = this.createAtlasTextureHandle(intValue, intValue2))
                    .getObject(),
        0);
    int index = atlasTextureHandle.getIndex();
    atlasTextureHandle.getCount();
    float floatValue = intValue3;
    int count = intValue + 1;
    int count2 = intValue2 + 1;
    int sum = intValue + -1;
    int sum2 = intValue2 + -1;
    float quotient = sum / 2.0F;
    float quotient2 = sum2 / 2.0F;
    float sum3 = quotient + 1.0F;
    float sum4 = quotient2 + 1.0F;
    float difference = quotient - floatValue;
    float difference2 = quotient2 - floatValue;
    double doubleValue3 = quotient;
    double doubleValue2 = quotient2;
    long[] longArray =
        FontAlignmentHelper.createLongArray(null, doubleValue3, null, doubleValue2, null);
    long[] longArray2 = null;
    if (floatValue > 0.0F) {
      double doubleValue4 = quotient - floatValue;
      double difference3 = quotient2 - floatValue;
      longArray2 = FontAlignmentHelper.createLongArray(null, doubleValue4, null, difference3, null);
    }

    for (int index2 = 1; index2 < count2; index2++) {
      int product = index2 * index;

      for (int index3 = 1; index3 < count; index3++) {
        if (floatValue == 0.0F) {
          float floatValue2 = index3;
          float floatValue3 = index2;
          float floatValue4 = quotient + 1.0F;
          float sum6 = quotient2 + 1.0F;
          if (FontAlignmentHelper.createFloat(
                  floatValue2, floatValue3, sum3, sum4, floatValue4, sum6)
              <= 1.0F) {
            float floatValue5 = index3;
            float floatValue6 = index2;
            float floatValue7 = quotient - 1.0F;
            float difference4 = quotient2 - 1.0F;
            if (FontAlignmentHelper.createFloat(
                    floatValue5, floatValue6, sum3, sum4, floatValue7, difference4)
                > 1.0F) {
              double doubleValue5 = index3;
              double doubleValue6 = index2;
              double doubleValue7 = sum3;
              double doubleValue8 = sum4;
              float floatValue8;
              if (!((floatValue8 =
                      (float)
                          FontAlignmentHelper.createDouble(
                              longArray,
                              doubleValue5,
                              doubleValue6,
                              doubleValue7,
                              doubleValue8,
                              quotient,
                              quotient2))
                  > 1.0F)) {
                floatValue8 = 1.0F - floatValue8;
                bytes[product + index3] = (byte) (255.0F * floatValue8);
              }
            }
          }
        } else {
          float floatValue9 = index3;
          float floatValue10 = index2;
          float sum7 = quotient + 1.0F;
          float sum8 = quotient2 + 1.0F;
          float floatValue11 = sum7;
          if (FontAlignmentHelper.createFloat(
                  floatValue9, floatValue10, sum3, sum4, floatValue11, sum8)
              <= 1.0F) {
            float floatValue12 = index3;
            float floatValue13 = index2;
            sum7 = quotient - 1.0F;
            float difference5 = quotient2 - 1.0F;
            float floatValue14 = sum7;
            if (FontAlignmentHelper.createFloat(
                    floatValue12, floatValue13, sum3, sum4, floatValue14, difference5)
                > 1.0F) {
              double doubleValue9 = index3;
              double doubleValue10 = index2;
              double doubleValue11 = sum3;
              double doubleValue12 = sum4;
              float floatValue15;
              if ((floatValue15 =
                      (float)
                          FontAlignmentHelper.createDouble(
                              longArray,
                              doubleValue9,
                              doubleValue10,
                              doubleValue11,
                              doubleValue12,
                              quotient,
                              quotient2))
                  > 1.0F) {
                continue;
              }

              floatValue15 = 1.0F - floatValue15;
              bytes[product + index3] = (byte) (255.0F * floatValue15);
            }
          }

          float floatValue16 = index3;
          float floatValue17 = index2;
          sum7 = difference + 1.0F;
          float sum9 = difference2 + 1.0F;
          float floatValue18 = sum7;
          if (FontAlignmentHelper.createFloat(
                  floatValue16, floatValue17, sum3, sum4, floatValue18, sum9)
              <= 1.0F) {
            float floatValue19 = index3;
            float floatValue20 = index2;
            sum7 = difference - 1.0F;
            float difference6 = difference2 - 1.0F;
            float floatValue21 = sum7;
            if (FontAlignmentHelper.createFloat(
                    floatValue19, floatValue20, sum3, sum4, floatValue21, difference6)
                > 1.0F) {
              double doubleValue13 = index3;
              double doubleValue14 = index2;
              double doubleValue15 = sum3;
              double doubleValue16 = sum4;
              float floatValue22;
              if (!((floatValue22 =
                      (float)
                          FontAlignmentHelper.createDouble(
                              longArray2,
                              doubleValue13,
                              doubleValue14,
                              doubleValue15,
                              doubleValue16,
                              difference,
                              difference2))
                  > 1.0F)) {
                floatValue22 = 1.0F - floatValue22;
                bytes[product + index3] = (byte) (255.0F * floatValue22);
              }
            }
          }
        }
      }
    }

    if (floatValue > 0.0F) {
      for (int index4 = 1; index4 < count2; index4++) {
        int product2 = index4 * index;

        for (int index5 = 1; index5 < count; index5++) {
          float floatValue23 = index5;
          float floatValue24 = index4;
          if (FontAlignmentHelper.createFloat(
                  floatValue23, floatValue24, sum3, sum4, quotient, quotient2)
              <= 1.0F) {
            float floatValue25 = index5;
            float floatValue26 = index4;
            if (FontAlignmentHelper.createFloat(
                    floatValue25, floatValue26, sum3, sum4, difference, difference2)
                > 1.0F) {
              bytes[product2 + index5] = -1;
            }
          }
        }
      }
    }

    WindowsEnvironmentKeys.setLongArray(longArray);
    if (longArray2 != null) {
      WindowsEnvironmentKeys.setLongArray(longArray2);
    }

    this.hashMap2.put(
        new GeometryHelper(createLong(intValue, intValue2, intValue3)),
        this.createAtlasDrawQuad(atlasTextureHandle, false));
  }

  public final void applyInt(int intValue, int intValue2, int intValue3, int intValue4) {
    long longValue = createLong(intValue, intValue2, intValue3, intValue4);
    AtlasTextureHandle atlasTextureHandle;
    byte[] bytes;
    WindowsEnvironmentKeys.applyByteArray(
        bytes =
            (byte[])
                (atlasTextureHandle = this.createAtlasTextureHandle(intValue, intValue))
                    .getObject(),
        0);
    int index = atlasTextureHandle.getIndex();
    atlasTextureHandle.getCount();
    FontAlignmentHelper.applyByteArray(bytes, index, intValue, intValue2, intValue3, intValue4);
    this.hashMap5.put(
        new GeometryHelper(longValue), this.createAtlasDrawQuad(atlasTextureHandle, true));
  }

  public final void updateInt(int intValue, int intValue2) {
    int intValue3 = createInt(intValue, intValue2);
    AtlasTextureHandle atlasTextureHandle;
    byte[] bytes;
    WindowsEnvironmentKeys.applyByteArray(
        bytes =
            (byte[])
                (atlasTextureHandle = this.createAtlasTextureHandle(intValue, intValue2))
                    .getObject(),
        0);
    int index = atlasTextureHandle.getIndex();
    atlasTextureHandle.getCount();
    int count = intValue + 1;
    int count2 = intValue2 + 1;
    int sum = intValue + -1;
    int sum2 = intValue2 + -1;
    float quotient = sum / 2.0F;
    float quotient2 = sum2 / 2.0F;
    float sum3 = quotient + 1.0F;
    float sum4 = quotient2 + 1.0F;
    long[] longArray = null;

    for (int index2 = 1; index2 < count2; index2++) {
      int product = index2 * index;

      for (int index3 = 1; index3 < count; index3++) {
        float floatValue = index3;
        float floatValue2 = index2;
        float floatValue3 = floatValue;
        if (FontAlignmentHelper.createFloat(
                floatValue3, floatValue2, sum3, sum4, quotient, quotient2)
            < 1.0F) {
          bytes[product + index3] = -1;
        } else {
          floatValue = index3;
          float floatValue4 = index2;
          float sum5 = quotient + 2.0F;
          float sum6 = quotient2 + 2.0F;
          float floatValue5 = floatValue;
          if (FontAlignmentHelper.createFloat(floatValue5, floatValue4, sum3, sum4, sum5, sum6)
              <= 1.0F) {
            if (longArray == null) {
              double doubleValue = quotient;
              double doubleValue2 = quotient2;
              longArray =
                  FontAlignmentHelper.createLongArray(null, doubleValue, null, doubleValue2, null);
            }

            double doubleValue3 = index3;
            double doubleValue4 = index2;
            double doubleValue5 = sum3;
            double doubleValue6 = sum4;
            float floatValue6;
            if (!((floatValue6 =
                    (float)
                        FontAlignmentHelper.createDouble(
                            longArray,
                            doubleValue3,
                            doubleValue4,
                            doubleValue5,
                            doubleValue6,
                            quotient,
                            quotient2))
                > 1.0F)) {
              floatValue6 = 1.0F - floatValue6;
              bytes[product + index3] = (byte) (255.0F * floatValue6);
            }
          }
        }
      }
    }

    if (longArray != null) {
      WindowsEnvironmentKeys.setLongArray(longArray);
    }

    AtlasDrawQuad atlasDrawQuad2 = this.createAtlasDrawQuad(atlasTextureHandle, false);
    this.hashMap3.put(new VarIntCodec(intValue3), atlasDrawQuad2);
  }

  public final void applyInt(int atlasDrawQuadEntryIndex) {
    int sum = atlasDrawQuadEntryIndex * 3 + 1;
    byte[] bytes;
    AtlasTextureHandle atlasTextureHandle;
    WindowsEnvironmentKeys.applyByteArray(
        bytes = (byte[]) (atlasTextureHandle = this.createAtlasTextureHandle(sum, sum)).getObject(),
        0);
    int index = atlasTextureHandle.getIndex();
    atlasTextureHandle.getCount();
    FontAlignmentHelper.applyByteArray(bytes, index, atlasDrawQuadEntryIndex);
    this.atlasDrawQuadEntries[atlasDrawQuadEntryIndex] =
        (AtlasDrawQuadEntry) this.createAtlasDrawQuad(atlasTextureHandle, true);
  }

  public final void writeInt(int intValue, int intValue2) {
    AtlasTextureHandle atlasTextureHandle;
    byte[] bytes;
    WindowsEnvironmentKeys.applyByteArray(
        bytes =
            (byte[])
                (atlasTextureHandle = this.createAtlasTextureHandle(intValue << 1, intValue << 1))
                    .getObject(),
        0);
    int index = atlasTextureHandle.getIndex();
    atlasTextureHandle.getCount();
    FontAlignmentHelper.applyByteArray(bytes, index, intValue, intValue2);
    this.hashMap6.put(
        new VarIntCodec(computeInt(intValue, intValue2)),
        (AtlasDrawQuadEntry) this.createAtlasDrawQuad(atlasTextureHandle, true));
  }

  private AtlasDrawQuad createAtlasDrawQuad(AtlasTextureHandle atlasTextureHandle, boolean flag) {
    byte[] bytes = (byte[]) atlasTextureHandle.getObject();
    int count = atlasTextureHandle.getIndex();
    int count2 = atlasTextureHandle.getCount();
    int port = 0;
    int code = 0;
    int intValue = count;
    int count3 = 0;

    for (int byteIndex = 0; byteIndex < bytes.length; byteIndex++) {
      if ((bytes[byteIndex] & 255) > 0) {
        code = byteIndex / count;
        break;
      }
    }

    for (int byteIndex2 = bytes.length - 1; byteIndex2 >= 0; byteIndex2 += -1) {
      if ((bytes[byteIndex2] & 255) > 0) {
        count3 = byteIndex2 / count + 1;
        break;
      }
    }

    boolean opaquePixelFound = false;
    for (int index = 0; (index < count) && !opaquePixelFound; index++) {
      for (int index2 = code; index2 < count3; index2++) {
        if ((bytes[index2 * count + index] & 255) > 0) {
          port = index;
          opaquePixelFound = true;
          break;
        }
      }
    }

    boolean opaquePixelFound2 = false;
    for (int index3 = count - 1; (index3 > 0) && !opaquePixelFound2; index3 += -1) {
      for (int index4 = code; index4 < count3; index4++) {
        if ((bytes[index4 * count + index3] & 255) > 0) {
          intValue = index3 + 1;
          opaquePixelFound2 = true;
          break;
        }
      }
    }

    if (port < 0) {
      port = 0;
    }

    if (code < 0) {
      code = 0;
    }

    if (intValue > count) {
      intValue = count;
    }

    if (count3 > count2) {
      count3 = count2;
    }

    if (flag) {
      GlyphAtlas glyphAtlas2 = this.glyphAtlas;
      AtlasTextureUploadTask atlasTextureUploadTask = () -> new AtlasDrawQuadEntry((byte) 0);
      AtlasDrawQuadEntry atlasDrawQuad2;
      (atlasDrawQuad2 =
                  (AtlasDrawQuadEntry)
                      glyphAtlas2.createAtlasDrawQuad(
                          bytes, port, code, intValue, count3, count, atlasTextureUploadTask))
              .port =
          (short) port;
      atlasDrawQuad2.code = (short) code;
      atlasDrawQuad2.flags = (short) (intValue - port);
      atlasDrawQuad2.offset = (short) (count3 - code);
      return atlasDrawQuad2;
    } else {
      GlyphAtlas glyphAtlas3 = this.glyphAtlas;
      AtlasTextureUploadTask atlasTextureUploadTask2 = DynamicFontRenderer::buildAtlasDrawQuad;
      return glyphAtlas3.createAtlasDrawQuad(
          bytes, port, code, intValue, count3, count, atlasTextureUploadTask2);
    }
  }

  private AtlasDrawQuad createAtlasDrawQuad(
      int intValue, int intValue2, int intValue3, int intValue4) {
    if (intValue < 0) {
      intValue = 0;
    }

    long address = createLong(intValue, intValue2, intValue3, intValue4);
    HashMap hashMap52 = this.hashMap5;
    GeometryHelper geometryHelper2 = this.geometryHelper;
    this.geometryHelper.address = address;
    AtlasDrawQuad atlasDrawQuad2;
    if ((atlasDrawQuad2 = (AtlasDrawQuad) hashMap52.get(geometryHelper2)) == null) {
      if (this.guiFontResourceCoordinator != null) {
        this.guiFontResourceCoordinator.setFontResourceTask(
            new FontResourceEntry(this, intValue, intValue2, intValue3, intValue4));
      } else {
        this.applyInt(intValue, intValue2, intValue3, intValue4);
      }

      hashMap52 = this.hashMap5;
      geometryHelper2 = this.geometryHelper;
      this.geometryHelper.address = address;
      atlasDrawQuad2 = (AtlasDrawQuad) hashMap52.get(geometryHelper2);
    }

    return atlasDrawQuad2;
  }

  private AtlasDrawQuad getAtlasDrawQuad(int atlasDrawQuadIndex) {
    if (atlasDrawQuadIndex < 0) {
      atlasDrawQuadIndex = 0;
    }

    AtlasDrawQuad atlasDrawQuad2;
    if ((atlasDrawQuad2 = this.atlasDrawQuads[atlasDrawQuadIndex]) == null) {
      if (this.guiFontResourceCoordinator != null) {
        this.guiFontResourceCoordinator.setFontResourceTask(
            new FontResourceEntryAdapter(this, atlasDrawQuadIndex));
      } else {
        this.setInt(atlasDrawQuadIndex);
      }

      atlasDrawQuad2 = this.atlasDrawQuads[atlasDrawQuadIndex];
    }

    return atlasDrawQuad2;
  }

  private AtlasDrawQuad getAtlasDrawQuad() {
    if (this.atlasDrawQuad == null) {
      if (this.guiFontResourceCoordinator != null) {
        this.guiFontResourceCoordinator.setFontResourceTask(new FontResourceEntryAccessor(this));
      } else {
        this.update();
      }
    }

    return this.atlasDrawQuad;
  }

  public final float createFloat(
      RenderHelper renderHelper, float floatValue, float floatValue2, int intValue, int intValue2) {
    if (intValue < 0) {
      intValue = 0;
    }

    AtlasDrawQuad atlasDrawQuad2;
    if ((atlasDrawQuad2 = this.getAtlasDrawQuad(intValue)) != null) {
      float sum = floatValue + intValue;
      float sum2 = floatValue2 + intValue;
      float width = atlasDrawQuad2.width;
      float z = atlasDrawQuad2.z;
      float y = atlasDrawQuad2.y;
      float x2 = atlasDrawQuad2.x;
      renderHelper.writeFloat(floatValue, floatValue2, sum, sum2, x2, y, z, width, intValue2);
    }

    return floatValue + intValue;
  }

  private static int getInt(int total) {
    if ((total = total % 360) < 0) {
      total += 360;
    }

    return total;
  }

  private float createFloat(
      RenderHelper renderHelper,
      float floatValue,
      float floatValue2,
      int intValue,
      int intValue2,
      int total) {
    int intValue3 = intValue % 2 == 0 ? 1 : 0;

    while (total < intValue2) {
      total += 360;
    }

    total = MathHelper.getInt(total - intValue2);
    int total2 = 0;

    for (int index = 0; total2 < total && index < 360; index++) {
      int intValue4 = getInt(intValue2 + total2);
      int angleStep;
      if (intValue % 2 != 0) {
        angleStep = intValue4 == 359 ? 0 : (intValue4 % 45 == 44 ? 2 : 1);
      } else {
        angleStep = intValue4 % 90 == 44 ? 2 : 1;
      }

      if (angleStep == 0) {
        total2++;
      } else {
        if (intValue4 < 90) {
          AtlasDrawQuadEntry atlasDrawQuad2;
          if ((atlasDrawQuad2 =
                  (AtlasDrawQuadEntry)
                      this.createAtlasDrawQuad(intValue, 4, intValue4, intValue4 + angleStep))
              != null) {
            float difference = floatValue + atlasDrawQuad2.port - 1.0F;
            float floatValue3;
            float sum =
                (floatValue3 = floatValue2 + atlasDrawQuad2.code - 1.0F)
                    + (atlasDrawQuad2.prefix - atlasDrawQuad2.delimiter);
            float sum2 = difference + (atlasDrawQuad2.symbol - atlasDrawQuad2.glyph);
            float width = atlasDrawQuad2.width;
            float z = atlasDrawQuad2.z;
            float y = atlasDrawQuad2.y;
            float x2 = atlasDrawQuad2.x;
            renderHelper.writeFloat(
                difference, floatValue3, sum2, sum, x2, y, z, width, -573780788);
          }
        } else if (intValue4 < 180) {
          int difference2 = 90 - (intValue4 + angleStep - 90);
          intValue4 = 90 - (intValue4 - 90);
          AtlasDrawQuadEntry atlasDrawQuad3;
          if ((difference2 != 89 || intValue3 != 0)
              && (atlasDrawQuad3 =
                      (AtlasDrawQuadEntry)
                          this.createAtlasDrawQuad(intValue, 4, difference2, intValue4))
                  != null) {
            float difference3 = floatValue + atlasDrawQuad3.port - 1.0F;
            float sum3 = floatValue2 + intValue - atlasDrawQuad3.code + 1.0F;
            float sum4 = difference3 + (atlasDrawQuad3.symbol - atlasDrawQuad3.glyph);
            float difference4 = sum3 - (atlasDrawQuad3.prefix - atlasDrawQuad3.delimiter);
            float width2 = atlasDrawQuad3.width;
            float z2 = atlasDrawQuad3.z;
            float y2 = atlasDrawQuad3.y;
            float x3 = atlasDrawQuad3.x;
            renderHelper.writeFloat(
                difference3, difference4, sum4, sum3, x3, y2, z2, width2, -573780788, 2);
          }
        } else if (intValue4 < 270) {
          AtlasDrawQuadEntry atlasDrawQuad4 =
              (AtlasDrawQuadEntry)
                  this.createAtlasDrawQuad(
                      intValue, 4, intValue4 - 180, intValue4 + angleStep - 180);
          if ((intValue4 - 180 != 0 || intValue3 != 0) && atlasDrawQuad4 != null) {
            float sum5 = floatValue + intValue - atlasDrawQuad4.port + 1.0F;
            float sum6 = floatValue2 + intValue - atlasDrawQuad4.code + 1.0F;
            float difference5 = sum5 - (atlasDrawQuad4.symbol - atlasDrawQuad4.glyph);
            float difference6 = sum6 - (atlasDrawQuad4.prefix - atlasDrawQuad4.delimiter);
            float width3 = atlasDrawQuad4.width;
            float z3 = atlasDrawQuad4.z;
            float y3 = atlasDrawQuad4.y;
            float x4 = atlasDrawQuad4.x;
            renderHelper.writeFloat(
                difference5, difference6, sum5, sum6, x4, y3, z3, width3, -573780788, 3);
          }
        } else if (intValue4 < 360) {
          int difference7 = 90 - (intValue4 + angleStep - 270);
          intValue4 = 90 - (intValue4 - 270);
          AtlasDrawQuadEntry atlasDrawQuad5;
          if ((difference7 != 89 || intValue3 != 0)
              && (atlasDrawQuad5 =
                      (AtlasDrawQuadEntry)
                          this.createAtlasDrawQuad(intValue, 4, difference7, intValue4))
                  != null) {
            float difference8 = floatValue2 + atlasDrawQuad5.code - 1.0F;
            float sum7 = floatValue + intValue - atlasDrawQuad5.port + 1.0F;
            float sum8 = difference8 + (atlasDrawQuad5.prefix - atlasDrawQuad5.delimiter);
            float difference9 = sum7 - (atlasDrawQuad5.symbol - atlasDrawQuad5.glyph);
            float width4 = atlasDrawQuad5.width;
            float z4 = atlasDrawQuad5.z;
            float y4 = atlasDrawQuad5.y;
            float x5 = atlasDrawQuad5.x;
            renderHelper.writeFloat(
                difference9, difference8, sum7, sum8, x5, y4, z4, width4, -573780788, 1);
          }
        }

        total2 += angleStep;
      }
    }

    return floatValue;
  }

  public final float computeFloat(
      RenderHelper renderHelper, float floatValue, float floatValue2, int intValue, int intValue2) {
    int intValue3 = intValue % 2 == 0 ? 1 : 0;
    int intValue4 = intValue2 == 0 ? 0 : (int) MathHelper.getDouble5(intValue2 / 90.0) * 90;
    int arcDegrees2;
    if ((arcDegrees2 = (int) MathHelper.getDouble4(360.0 / 90.0) * 90) < intValue2) {
      this.createFloat(renderHelper, floatValue, floatValue2, intValue, intValue2, 360);
      return 0.0F;
    } else {
      AtlasDrawQuadEntry atlasDrawQuad2;
      if (arcDegrees2 != intValue4
          && (atlasDrawQuad2 = (AtlasDrawQuadEntry) this.createAtlasDrawQuad(intValue, 4, 0, 90))
              != null) {
        int intValue5 = intValue4;
        int arcDegrees = arcDegrees2;

        while (arcDegrees < intValue5) {
          arcDegrees += 360;
        }

        arcDegrees = MathHelper.getInt(arcDegrees - intValue5);
        float quotient = 1.0F / this.glyphAtlas.getColor();
        float quotient2 = 1.0F / this.glyphAtlas.getTicks();
        if (intValue3 != 0) {
          int total = 0;

          for (int index = 0; total < arcDegrees && index < 360; index += 90) {
            switch (getInt(intValue5 + total)) {
              case 0:
                float difference = floatValue + atlasDrawQuad2.port - 1.0F;
                float sum = difference + (atlasDrawQuad2.symbol - atlasDrawQuad2.glyph);
                float sum2 = floatValue2 + (atlasDrawQuad2.prefix - atlasDrawQuad2.delimiter);
                float width = atlasDrawQuad2.width;
                float z = atlasDrawQuad2.z;
                float y = atlasDrawQuad2.y;
                float x2 = atlasDrawQuad2.x;
                renderHelper.writeFloat(
                    difference, floatValue2, sum, sum2, x2, y, z, width, -573780788, 0);
                break;
              case 90:
                float difference2 = floatValue + atlasDrawQuad2.port - 1.0F;
                float difference3 = floatValue2 + atlasDrawQuad2.port - 1.0F;
                float sum3 = difference2 + (atlasDrawQuad2.symbol - atlasDrawQuad2.glyph);
                float sum4 = difference3 + (atlasDrawQuad2.prefix - atlasDrawQuad2.delimiter);
                float width2 = atlasDrawQuad2.width;
                float z2 = atlasDrawQuad2.z;
                float y2 = atlasDrawQuad2.y;
                float x3 = atlasDrawQuad2.x;
                renderHelper.writeFloat(
                    difference2, difference3, sum3, sum4, x3, y2, z2, width2, -573780788, 2);
                break;
              case 180:
                float difference4 = floatValue2 + atlasDrawQuad2.port - 1.0F;
                float sum5 = floatValue + (atlasDrawQuad2.symbol - atlasDrawQuad2.glyph);
                float sum6 = difference4 + (atlasDrawQuad2.prefix - atlasDrawQuad2.delimiter);
                float width3 = atlasDrawQuad2.width;
                float z3 = atlasDrawQuad2.z;
                float y3 = atlasDrawQuad2.y;
                float x4 = atlasDrawQuad2.x;
                renderHelper.writeFloat(
                    floatValue, difference4, sum5, sum6, x4, y3, z3, width3, -573780788, 3);
                break;
              case 270:
                float sum7 = floatValue + (atlasDrawQuad2.symbol - atlasDrawQuad2.glyph);
                float sum8 = floatValue2 + (atlasDrawQuad2.prefix - atlasDrawQuad2.delimiter);
                float width4 = atlasDrawQuad2.width;
                float z4 = atlasDrawQuad2.z;
                float y4 = atlasDrawQuad2.y;
                float x5 = atlasDrawQuad2.x;
                renderHelper.writeFloat(
                    floatValue, floatValue2, sum7, sum8, x5, y4, z4, width4, -573780788, 1);
            }

            total += 90;
          }
        } else {
          int total2 = 0;

          for (int index2 = 0; total2 < arcDegrees && index2 < 360; index2 += 90) {
            switch (getInt(intValue5 + total2)) {
              case 0:
                float sum9 = floatValue + atlasDrawQuad2.port;
                float sum10 = sum9 + (atlasDrawQuad2.symbol - atlasDrawQuad2.glyph);
                float sum11 = floatValue2 + (atlasDrawQuad2.prefix - atlasDrawQuad2.delimiter);
                float sum12 = atlasDrawQuad2.x + quotient2;
                float sum13 = atlasDrawQuad2.z + quotient2;
                float width5 = atlasDrawQuad2.width;
                float y5 = atlasDrawQuad2.y;
                renderHelper.writeFloat(
                    sum9, floatValue2, sum10, sum11, sum12, y5, sum13, width5, -573780788, 0);
                break;
              case 90:
                float difference5 = floatValue + atlasDrawQuad2.port - 1.0F;
                float sum14 = floatValue2 + atlasDrawQuad2.port;
                float sum15 = difference5 + (atlasDrawQuad2.symbol - atlasDrawQuad2.glyph);
                float difference6 =
                    sum14 + (atlasDrawQuad2.prefix - atlasDrawQuad2.delimiter) - 1.0F;
                float difference7 = atlasDrawQuad2.width - quotient;
                float z5 = atlasDrawQuad2.z;
                float y6 = atlasDrawQuad2.y;
                float x6 = atlasDrawQuad2.x;
                renderHelper.writeFloat(
                    difference5, sum14, sum15, difference6, x6, y6, z5, difference7, -573780788, 2);
                break;
              case 180:
                float difference8 = floatValue2 + atlasDrawQuad2.port - 1.0F;
                float difference9 =
                    floatValue + (atlasDrawQuad2.symbol - atlasDrawQuad2.glyph) - 1.0F;
                float sum16 = difference8 + (atlasDrawQuad2.prefix - atlasDrawQuad2.delimiter);
                float sum17 = atlasDrawQuad2.x + quotient2;
                float width6 = atlasDrawQuad2.width;
                float z6 = atlasDrawQuad2.z;
                float y7 = atlasDrawQuad2.y;
                renderHelper.writeFloat(
                    floatValue,
                    difference8,
                    difference9,
                    sum16,
                    sum17,
                    y7,
                    z6,
                    width6,
                    -573780788,
                    3);
                break;
              case 270:
                float difference10 = floatValue2 - 1.0F;
                float sum18 = floatValue + (atlasDrawQuad2.symbol - atlasDrawQuad2.glyph);
                float sum19 = difference10 + (atlasDrawQuad2.prefix - atlasDrawQuad2.delimiter);
                float difference11 = atlasDrawQuad2.y - quotient;
                float textureBottom = atlasDrawQuad2.width - quotient;
                float textureRight = atlasDrawQuad2.z;
                float x7 = atlasDrawQuad2.x;
                renderHelper.writeFloat(
                    floatValue,
                    difference10,
                    sum18,
                    sum19,
                    x7,
                    difference11,
                    textureRight,
                    textureBottom,
                    -573780788,
                    1);
            }

            total2 += 90;
          }
        }
      }

      if (intValue2 < intValue4) {
        this.createFloat(renderHelper, floatValue, floatValue2, intValue, intValue2, intValue4);
      }

      if (arcDegrees2 < 360) {
        this.createFloat(renderHelper, floatValue, floatValue2, intValue, arcDegrees2, 360);
      }

      return intValue;
    }
  }

  public final float createFloat(
      RenderHelper renderHelper,
      float floatValue,
      float floatValue2,
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4,
      int intValue5) {
    boolean usesQuarterTurns =
        intValue3 % 90 == 0
            && intValue4 % 90 == 0
            && (intValue3 == 0 && (intValue4 == 90 || intValue4 == 180)
                || intValue3 == 90 && (intValue4 == 180 || intValue4 == 270)
                || intValue3 == 180 && (intValue4 == 270 || intValue4 == 360)
                || intValue3 == 270 && (intValue4 == 360 || intValue4 == 90));

    if (usesQuarterTurns) {
      int intValue6 = intValue2;
      int intValue7 = intValue;
      if (intValue < 0) {
        intValue7 = 0;
      }

      if (intValue2 < 0) {
        intValue6 = 0;
      }

      int index = createInt(intValue7, intValue6);
      HashMap hashMap32 = this.hashMap3;
      VarIntCodec varIntCodec2 = this.varIntCodec;
      this.varIntCodec.index = index;
      AtlasDrawQuad atlasDrawQuad2;
      if ((atlasDrawQuad2 = (AtlasDrawQuad) hashMap32.get(varIntCodec2)) == null) {
        if (this.guiFontResourceCoordinator != null) {
          this.guiFontResourceCoordinator.setFontResourceTask(
              new FontResourceEntryDelegate(this, intValue7, intValue6));
        } else {
          this.updateInt(intValue7, intValue6);
        }

        HashMap hashMap33 = this.hashMap3;
        varIntCodec2 = this.varIntCodec;
        this.varIntCodec.index = index;
        atlasDrawQuad2 = (AtlasDrawQuad) hashMap33.get(varIntCodec2);
      }

      if (atlasDrawQuad2 != null) {
        float sum = floatValue + intValue;
        float sum2 = floatValue2 + intValue2;
        float total = atlasDrawQuad2.x;
        float z = atlasDrawQuad2.z;
        float total2 = atlasDrawQuad2.y;
        float width = atlasDrawQuad2.width;
        float difference = z - total;
        float difference2 = width - total2;
        float floatValue3 = intValue;
        if (intValue3 == 0) {
          if (intValue4 == 90) {
            total += difference / 2.0F;
            width -= difference2 / 2.0F;
            sum = floatValue + intValue / 2.0F;
            sum2 = floatValue2 + intValue2 / 2.0F;
            floatValue3 = intValue / 2;
          } else {
            total += difference / 2.0F;
            sum = floatValue + intValue / 2.0F;
            floatValue3 = intValue / 2;
          }
        } else if (intValue3 == 90) {
          if (intValue4 == 180) {
            total += difference / 2.0F;
            total2 += difference2 / 2.0F;
            sum = floatValue + intValue / 2.0F;
            sum2 = floatValue2 + intValue2 / 2.0F;
            floatValue3 = intValue / 2;
          } else {
            total2 += difference2 / 2.0F;
            sum2 = floatValue2 + intValue2 / 2.0F;
          }
        } else if (intValue3 == 180) {
          if (intValue4 == 270) {
            total2 += difference2 / 2.0F;
            z -= difference / 2.0F;
            sum = floatValue + intValue / 2.0F;
            sum2 = floatValue2 + intValue2 / 2.0F;
            floatValue3 = intValue / 2;
          } else {
            z -= difference / 2.0F;
            sum = floatValue + intValue / 2.0F;
            floatValue3 = intValue / 2;
          }
        } else if (intValue3 == 270) {
          if (intValue4 == 360) {
            width -= difference2 / 2.0F;
            z -= difference / 2.0F;
            sum = floatValue + intValue / 2.0F;
            sum2 = floatValue2 + intValue2 / 2.0F;
            floatValue3 = intValue / 2;
          } else {
            width -= difference2 / 2.0F;
            sum2 = floatValue2 + intValue2 / 2.0F;
          }
        }

        renderHelper.writeFloat(
            floatValue, floatValue2, sum, sum2, total, total2, z, width, intValue5);
        return floatValue3;
      }
    }

    return intValue;
  }

  public final float computeFloat(
      RenderHelper renderHelper,
      float floatValue,
      float floatValue2,
      int intValue,
      int intValue2,
      int intValue3) {
    int intValue4 = intValue % 2 == 0 ? 1 : 0;
    AtlasDrawQuadEntry atlasDrawQuad2 =
        (AtlasDrawQuadEntry) this.createAtlasDrawQuad(intValue, intValue2, 0, 90);
    float quotient = 1.0F / this.glyphAtlas.getColor();
    float quotient2 = 1.0F / this.glyphAtlas.getTicks();
    if (atlasDrawQuad2 != null) {
      if (intValue4 != 0) {
        float difference = floatValue + atlasDrawQuad2.port - 1.0F;
        float sum = difference + (atlasDrawQuad2.symbol - atlasDrawQuad2.glyph);
        float sum2 = floatValue2 + (atlasDrawQuad2.prefix - atlasDrawQuad2.delimiter);
        float width = atlasDrawQuad2.width;
        float z = atlasDrawQuad2.z;
        float y = atlasDrawQuad2.y;
        float x2 = atlasDrawQuad2.x;
        renderHelper.writeFloat(difference, floatValue2, sum, sum2, x2, y, z, width, intValue3, 0);
        float difference2 = floatValue + atlasDrawQuad2.port - 1.0F;
        float difference3 = floatValue2 + atlasDrawQuad2.port - 1.0F;
        sum = difference2 + (atlasDrawQuad2.symbol - atlasDrawQuad2.glyph);
        sum2 = difference3 + (atlasDrawQuad2.prefix - atlasDrawQuad2.delimiter);
        float width2 = atlasDrawQuad2.width;
        float z2 = atlasDrawQuad2.z;
        float y2 = atlasDrawQuad2.y;
        float x3 = atlasDrawQuad2.x;
        renderHelper.writeFloat(
            difference2, difference3, sum, sum2, x3, y2, z2, width2, intValue3, 2);
        difference3 = floatValue2 + atlasDrawQuad2.port - 1.0F;
        sum = floatValue + (atlasDrawQuad2.symbol - atlasDrawQuad2.glyph);
        sum2 = difference3 + (atlasDrawQuad2.prefix - atlasDrawQuad2.delimiter);
        float width3 = atlasDrawQuad2.width;
        float z3 = atlasDrawQuad2.z;
        float y3 = atlasDrawQuad2.y;
        float x4 = atlasDrawQuad2.x;
        renderHelper.writeFloat(
            floatValue, difference3, sum, sum2, x4, y3, z3, width3, intValue3, 3);
        sum = floatValue + (atlasDrawQuad2.symbol - atlasDrawQuad2.glyph);
        sum2 = floatValue2 + (atlasDrawQuad2.prefix - atlasDrawQuad2.delimiter);
        float width4 = atlasDrawQuad2.width;
        float z4 = atlasDrawQuad2.z;
        float y4 = atlasDrawQuad2.y;
        float x5 = atlasDrawQuad2.x;
        renderHelper.writeFloat(
            floatValue, floatValue2, sum, sum2, x5, y4, z4, width4, intValue3, 1);
      } else {
        float sum3 = floatValue + atlasDrawQuad2.port;
        float sum4 = sum3 + (atlasDrawQuad2.symbol - atlasDrawQuad2.glyph);
        float sum5 = floatValue2 + (atlasDrawQuad2.prefix - atlasDrawQuad2.delimiter);
        float sum6 = atlasDrawQuad2.x + quotient2;
        float sum7 = atlasDrawQuad2.z + quotient2;
        float width5 = atlasDrawQuad2.width;
        float y5 = atlasDrawQuad2.y;
        float floatValue3 = sum6;
        renderHelper.writeFloat(
            sum3, floatValue2, sum4, sum5, floatValue3, y5, sum7, width5, intValue3, 0);
        float difference4 = floatValue + atlasDrawQuad2.port - 1.0F;
        float sum8 = floatValue2 + atlasDrawQuad2.port;
        sum4 = difference4 + (atlasDrawQuad2.symbol - atlasDrawQuad2.glyph);
        sum5 = sum8 + (atlasDrawQuad2.prefix - atlasDrawQuad2.delimiter) - 1.0F;
        float difference5 = atlasDrawQuad2.width - quotient;
        float z5 = atlasDrawQuad2.z;
        float y6 = atlasDrawQuad2.y;
        float x6 = atlasDrawQuad2.x;
        renderHelper.writeFloat(
            difference4, sum8, sum4, sum5, x6, y6, z5, difference5, intValue3, 2);
        sum8 = floatValue2 + atlasDrawQuad2.port - 1.0F;
        sum4 = floatValue + (atlasDrawQuad2.symbol - atlasDrawQuad2.glyph) - 1.0F;
        sum5 = sum8 + (atlasDrawQuad2.prefix - atlasDrawQuad2.delimiter);
        sum6 = atlasDrawQuad2.x + quotient2;
        float width6 = atlasDrawQuad2.width;
        float z6 = atlasDrawQuad2.z;
        float y7 = atlasDrawQuad2.y;
        renderHelper.writeFloat(floatValue, sum8, sum4, sum5, sum6, y7, z6, width6, intValue3, 3);
        sum8 = floatValue2 - 1.0F;
        sum4 = floatValue + (atlasDrawQuad2.symbol - atlasDrawQuad2.glyph);
        sum5 = sum8 + (atlasDrawQuad2.prefix - atlasDrawQuad2.delimiter);
        float difference6 = atlasDrawQuad2.y - quotient;
        float difference7 = atlasDrawQuad2.width - quotient;
        float z7 = atlasDrawQuad2.z;
        float x7 = atlasDrawQuad2.x;
        renderHelper.writeFloat(
            floatValue, sum8, sum4, sum5, x7, difference6, z7, difference7, intValue3, 1);
      }
    }

    return 0.0F;
  }

  public final float createFloat(RenderHelper renderHelper, int intValue) {
    int intValue2 = intValue;
    if (intValue < 0) {
      intValue2 = 0;
    }

    long address = createLong(500, intValue2, 3);
    HashMap hashMap22 = this.hashMap2;
    GeometryHelper geometryHelper2 = this.geometryHelper;
    this.geometryHelper.address = address;
    AtlasDrawQuad atlasDrawQuad2;
    if ((atlasDrawQuad2 = (AtlasDrawQuad) hashMap22.get(geometryHelper2)) == null) {
      if (this.guiFontResourceCoordinator != null) {
        this.guiFontResourceCoordinator.setFontResourceTask(
            new FontResourceEntryProvider(this, intValue2));
      } else {
        this.applyInt(500, intValue2, 3);
      }

      hashMap22 = this.hashMap2;
      geometryHelper2 = this.geometryHelper;
      this.geometryHelper.address = address;
      atlasDrawQuad2 = (AtlasDrawQuad) hashMap22.get(geometryHelper2);
    }

    if (atlasDrawQuad2 != null) {
      float sum = 500.0F + intValue;
      float width = atlasDrawQuad2.width;
      float z = atlasDrawQuad2.z;
      float y = atlasDrawQuad2.y;
      float x2 = atlasDrawQuad2.x;
      float floatValue = 1000.0F;
      float floatValue2 = 500.0F;
      float floatValue3 = 500.0F;
      renderHelper.writeFloat(floatValue3, floatValue2, floatValue, sum, x2, y, z, width, -1);
    }

    return 1000.0F;
  }

  public final float createFloat(
      RenderHelper renderHelper,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      int intValue,
      int intValue2) {
    float floatValue5 = floatValue3;
    int intValue3 = intValue & 65535;
    int intValue4 = (intValue & 65536) == 65536 ? 1 : 0;
    int intValue5 = (intValue & 131072) == 131072 ? 1 : 0;
    int intValue6 = (intValue & 262144) == 262144 ? 1 : 0;
    intValue = (intValue & 524288) == 524288 ? 1 : 0;
    int atlasDrawQuadEntryIndex = intValue3;
    if (intValue3 <= 0) {
      atlasDrawQuadEntryIndex = 1;
    }

    AtlasDrawQuadEntry atlasDrawQuadEntry;
    if ((atlasDrawQuadEntry = this.atlasDrawQuadEntries[atlasDrawQuadEntryIndex]) == null) {
      if (this.guiFontResourceCoordinator != null) {
        this.guiFontResourceCoordinator.setFontResourceTask(
            new FontResourceEntryStrategy(this, atlasDrawQuadEntryIndex));
      } else {
        this.applyInt(atlasDrawQuadEntryIndex);
      }

      atlasDrawQuadEntry = this.atlasDrawQuadEntries[atlasDrawQuadEntryIndex];
    }

    if (atlasDrawQuadEntry != null) {
      atlasDrawQuadEntryIndex = intValue3 * 3 + 1;
      float total = floatValue - intValue3 / 2;
      float sum = floatValue3 + intValue3 / 2;
      float total2 = floatValue2 - intValue3 / 2;
      float sum2 = floatValue4 + intValue3 / 2;
      total += atlasDrawQuadEntry.port / 1.5F;
      total2 += atlasDrawQuadEntry.code / 1.5F;
      floatValue5 = sum - atlasDrawQuadEntry.port / 1.5F;
      sum2 -= atlasDrawQuadEntry.code / 1.5F;
      float floatValue6 = atlasDrawQuadEntryIndex;
      float floatValue7 = atlasDrawQuadEntryIndex;
      float x2 = atlasDrawQuadEntry.x;
      float z = atlasDrawQuadEntry.z;
      float y = atlasDrawQuadEntry.y;
      float width = atlasDrawQuadEntry.width;
      float quotient = (sum2 - total2) / 2.0F;
      float quotient2 = (floatValue5 - total) / 2.0F;
      float quotient3 = 1.0F / this.glyphAtlas.getTicks();
      if (floatValue6 > quotient) {
        width -= (floatValue6 - quotient) * quotient3;
        floatValue6 = quotient;
      }

      if (floatValue7 > quotient2) {
        z -= (floatValue7 - quotient2) * quotient3;
        floatValue7 = quotient2;
      }

      z -= quotient3;
      width -= quotient3;
      if (intValue5 != 0) {
        if (intValue4 != 0) {
          float sum3 = total + floatValue7;
          float sum4 = total2 + floatValue6;
          renderHelper.writeFloat(total, total2, sum3, sum4, x2, y, z, width, intValue2);
        } else {
          float sum5 = total + floatValue7;
          float sum6 = total2 + floatValue6;
          renderHelper.writeFloat(floatValue, total2, sum5, sum6, z, y, z, width, intValue2);
        }

        if (intValue6 != 0) {
          float difference = floatValue5 - floatValue7;
          float sum7 = total2 + floatValue6;
          renderHelper.writeFloat(
              difference, total2, floatValue5, sum7, x2, y, z, width, intValue2, 1);
        } else {
          float difference2 = floatValue5 - floatValue7;
          float sum8 = total2 + floatValue6;
          renderHelper.writeFloat(
              difference2, total2, floatValue3, sum8, z, y, z, width, intValue2);
        }

        float sum9 = total + floatValue7;
        float difference3 = floatValue5 - floatValue7;
        float sum10 = total2 + floatValue6;
        renderHelper.writeFloat(sum9, total2, difference3, sum10, z, y, z, width, intValue2);
      } else {
        if (intValue4 != 0) {
          float sum11 = total + floatValue7;
          float sum12 = total2 + floatValue6;
          renderHelper.writeFloat(total, floatValue2, sum11, sum12, x2, width, z, width, intValue2);
        } else {
          float sum13 = total + floatValue7;
          float sum14 = total2 + floatValue6;
          this.createFloat(renderHelper, floatValue, floatValue2, sum13, sum14, intValue2);
        }

        if (intValue6 != 0) {
          float difference4 = floatValue5 - floatValue7;
          float sum15 = total2 + floatValue6;
          renderHelper.writeFloat(
              difference4, floatValue2, floatValue5, sum15, z, width, x2, width, intValue2);
        } else {
          float difference5 = floatValue5 - floatValue7;
          float sum16 = total2 + floatValue6;
          this.createFloat(renderHelper, difference5, floatValue2, floatValue3, sum16, intValue2);
        }

        float sum17 = total + floatValue7;
        float difference6 = floatValue5 - floatValue7;
        float sum18 = total2 + floatValue6;
        this.createFloat(renderHelper, sum17, floatValue2, difference6, sum18, intValue2);
      }

      if (intValue != 0) {
        if (intValue4 != 0) {
          float difference7 = sum2 - floatValue6;
          float sum19 = total + floatValue7;
          renderHelper.writeFloat(total, difference7, sum19, sum2, x2, y, z, width, intValue2, 2);
        } else {
          float difference8 = sum2 - floatValue6;
          float sum20 = total + floatValue7;
          renderHelper.writeFloat(floatValue, difference8, sum20, sum2, z, width, z, y, intValue2);
        }

        if (intValue6 != 0) {
          float difference9 = floatValue5 - floatValue7;
          float difference10 = sum2 - floatValue6;
          renderHelper.writeFloat(
              difference9, difference10, floatValue5, sum2, x2, y, z, width, intValue2, 3);
        } else {
          float difference11 = floatValue5 - floatValue7;
          float difference12 = sum2 - floatValue6;
          renderHelper.writeFloat(
              difference11, difference12, floatValue3, sum2, z, width, z, y, intValue2);
        }

        float sum21 = total + floatValue7;
        float difference13 = sum2 - floatValue6;
        float difference14 = floatValue5 - floatValue7;
        renderHelper.writeFloat(sum21, difference13, difference14, sum2, z, width, z, y, intValue2);
      } else {
        if (intValue4 != 0) {
          float difference15 = sum2 - floatValue6;
          float sum22 = total + floatValue7;
          renderHelper.writeFloat(
              total, difference15, sum22, floatValue4, x2, width, z, width, intValue2);
        } else {
          float difference16 = sum2 - floatValue6;
          float sum23 = total + floatValue7;
          this.createFloat(renderHelper, floatValue, difference16, sum23, floatValue4, intValue2);
        }

        if (intValue6 != 0) {
          float difference17 = floatValue5 - floatValue7;
          float difference18 = sum2 - floatValue6;
          renderHelper.writeFloat(
              difference17, difference18, floatValue5, floatValue4, z, width, x2, width, intValue2);
        } else {
          float difference19 = floatValue5 - floatValue7;
          float difference20 = sum2 - floatValue6;
          this.createFloat(
              renderHelper, difference19, difference20, floatValue3, floatValue4, intValue2);
        }

        float sum24 = total + floatValue7;
        float difference21 = sum2 - floatValue6;
        float difference22 = floatValue5 - floatValue7;
        this.createFloat(renderHelper, sum24, difference21, difference22, floatValue4, intValue2);
      }

      if (intValue4 != 0) {
        float sum25 = total2 + floatValue6;
        float sum26 = total + floatValue7;
        float difference23 = sum2 - floatValue6;
        renderHelper.writeFloat(total, sum25, sum26, difference23, x2, width, z, width, intValue2);
      } else {
        float sum27 = total2 + floatValue6;
        float sum28 = total + floatValue7;
        float difference24 = sum2 - floatValue6;
        this.createFloat(renderHelper, floatValue, sum27, sum28, difference24, intValue2);
      }

      if (intValue6 != 0) {
        float difference25 = floatValue5 - floatValue7;
        float sum29 = total2 + floatValue6;
        float difference26 = sum2 - floatValue6;
        renderHelper.writeFloat(
            difference25, sum29, floatValue5, difference26, z, width, x2, width, intValue2);
      } else {
        float difference27 = floatValue5 - floatValue7;
        float sum30 = total2 + floatValue6;
        float difference28 = sum2 - floatValue6;
        this.createFloat(renderHelper, difference27, sum30, floatValue3, difference28, intValue2);
      }

      float sum31 = total + floatValue7;
      float sum32 = total2 + floatValue6;
      float difference29 = floatValue5 - floatValue7;
      float difference30 = sum2 - floatValue6;
      this.createFloat(renderHelper, sum31, sum32, difference29, difference30, intValue2);
    }

    return floatValue5;
  }

  public final float findFloat(
      RenderHelper renderHelper,
      float floatValue,
      float floatValue2,
      int intValue,
      int intValue2,
      int intValue3) {
    int intValue4 = intValue2;
    if (intValue2 <= 0) {
      intValue4 = 1;
    }

    int index = computeInt(intValue, intValue4);
    HashMap hashMap62 = this.hashMap6;
    VarIntCodec varIntCodec2 = this.varIntCodec;
    this.varIntCodec.index = index;
    AtlasDrawQuadEntry atlasDrawQuadEntry;
    if ((atlasDrawQuadEntry = (AtlasDrawQuadEntry) hashMap62.get(varIntCodec2)) == null) {
      if (this.guiFontResourceCoordinator != null) {
        this.guiFontResourceCoordinator.setFontResourceTask(
            new FontResourceEntryResolver(this, intValue, intValue4));
      } else {
        this.writeInt(intValue, intValue4);
      }

      hashMap62 = this.hashMap6;
      varIntCodec2 = this.varIntCodec;
      this.varIntCodec.index = index;
      atlasDrawQuadEntry = (AtlasDrawQuadEntry) hashMap62.get(varIntCodec2);
    }

    float sum = floatValue + intValue;
    if (atlasDrawQuadEntry != null) {
      float sum2 = floatValue + intValue / 2;
      float sum3 = floatValue2 + intValue / 2;
      floatValue = sum2 - intValue;
      sum = sum2 + intValue;
      floatValue2 = sum3 - intValue;
      float sum4 = sum3 + intValue;
      float floatValue3 = intValue;
      float floatValue4 = intValue;
      float x2 = atlasDrawQuadEntry.x;
      float z = atlasDrawQuadEntry.z;
      float y = atlasDrawQuadEntry.y;
      float width = atlasDrawQuadEntry.width;
      float quotient = (sum4 - floatValue2) / 2.0F;
      float quotient2 = (sum - floatValue) / 2.0F;
      float quotient3 = 1.0F / this.glyphAtlas.getTicks();
      if (floatValue3 > quotient) {
        floatValue3 = quotient;
      }

      if (floatValue4 > quotient2) {
        floatValue4 = quotient2;
      }

      z -= quotient3;
      float difference = width - quotient3;
      float sum5 = floatValue + floatValue4;
      float sum6 = floatValue2 + floatValue3;
      renderHelper.writeFloat(floatValue, floatValue2, sum5, sum6, x2, y, z, difference, intValue3);
      float difference2 = sum - floatValue4;
      float sum7 = floatValue2 + floatValue3;
      float floatValue5 = difference2;
      renderHelper.writeFloat(
          floatValue5, floatValue2, sum, sum7, x2, y, z, difference, intValue3, 1);
      float difference3 = sum4 - floatValue3;
      float sum8 = floatValue + floatValue4;
      renderHelper.writeFloat(
          floatValue, difference3, sum8, sum4, x2, y, z, difference, intValue3, 2);
      difference2 = sum - floatValue4;
      float difference4 = sum4 - floatValue3;
      renderHelper.writeFloat(
          difference2, difference4, sum, sum4, x2, y, z, difference, intValue3, 3);
    }

    return sum;
  }

  public final float createFloat(
      RenderHelper renderHelper,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      int intValue) {
    AtlasDrawQuad atlasDrawQuad2;
    if ((atlasDrawQuad2 = this.getAtlasDrawQuad()) != null) {
      float sum = atlasDrawQuad2.x + (atlasDrawQuad2.z - atlasDrawQuad2.x) / 2.0F;
      float sum2 = atlasDrawQuad2.y + (atlasDrawQuad2.width - atlasDrawQuad2.y) / 2.0F;
      renderHelper.writeFloat(
          floatValue, floatValue2, floatValue3, floatValue4, sum, sum2, sum, sum2, intValue);
    }

    return floatValue3;
  }

  public final float computeFloat(
      RenderHelper renderHelper,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      int intValue,
      int intValue2) {
    AtlasDrawQuad atlasDrawQuad2;
    if ((atlasDrawQuad2 = this.getAtlasDrawQuad()) != null) {
      float sum = atlasDrawQuad2.x + (atlasDrawQuad2.z - atlasDrawQuad2.x) / 2.0F;
      float sum2 = atlasDrawQuad2.y + (atlasDrawQuad2.width - atlasDrawQuad2.y) / 2.0F;
      renderHelper.processFloat(
          floatValue,
          floatValue2,
          floatValue3,
          floatValue4,
          sum,
          sum2,
          sum,
          sum2,
          intValue,
          intValue2);
    }

    return floatValue3;
  }

  public final float findFloat(
      RenderHelper renderHelper,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      int intValue,
      int intValue2) {
    AtlasDrawQuad atlasDrawQuad2;
    if ((atlasDrawQuad2 = this.getAtlasDrawQuad()) != null) {
      float sum = atlasDrawQuad2.x + (atlasDrawQuad2.z - atlasDrawQuad2.x) / 2.0F;
      float sum2 = atlasDrawQuad2.y + (atlasDrawQuad2.width - atlasDrawQuad2.y) / 2.0F;
      renderHelper.dispatch(
          floatValue,
          floatValue2,
          floatValue3,
          floatValue4,
          sum,
          sum2,
          sum,
          sum2,
          intValue,
          intValue2);
    }

    return floatValue3;
  }

  public final float createFloat(
      RenderHelper renderHelper,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      int intValue,
      int intValue2,
      int intValue3) {
    AtlasDrawQuad atlasDrawQuad2 = this.getAtlasDrawQuad();
    int intValue4 = intValue2 << 1;
    int difference = intValue - 1;
    if (intValue4 < 0) {
      intValue4 = 0;
    }

    int index = findInt(intValue4, difference);
    HashMap hashMap7 = this.hashMap;
    VarIntCodec varIntCodec2 = this.varIntCodec;
    this.varIntCodec.index = index;
    AtlasDrawQuad atlasDrawQuad3;
    if ((atlasDrawQuad3 = (AtlasDrawQuad) hashMap7.get(varIntCodec2)) == null) {
      if (this.guiFontResourceCoordinator != null) {
        this.guiFontResourceCoordinator.setFontResourceTask(
            new FontResourceEntryHandler(this, intValue4, difference));
      } else {
        this.applyInt(intValue4, difference);
      }

      hashMap7 = this.hashMap;
      varIntCodec2 = this.varIntCodec;
      this.varIntCodec.index = index;
      atlasDrawQuad3 = (AtlasDrawQuad) hashMap7.get(varIntCodec2);
    }

    if (atlasDrawQuad2 != null && atlasDrawQuad3 != null) {
      float sum = atlasDrawQuad2.x + (atlasDrawQuad2.z - atlasDrawQuad2.x) / 2.0F;
      float sum2 = atlasDrawQuad2.y + (atlasDrawQuad2.width - atlasDrawQuad2.y) / 2.0F;
      float difference2 = atlasDrawQuad3.z - atlasDrawQuad3.x;
      float difference3 = atlasDrawQuad3.width - atlasDrawQuad3.y;
      float sum3 = floatValue + intValue2;
      float difference4 = floatValue3 - intValue2;
      float sum4 = floatValue2 + intValue;
      float floatValue5 = difference4;
      renderHelper.writeFloat(
          sum3, floatValue2, floatValue5, sum4, sum, sum2, sum, sum2, intValue3);
      float sum5 = floatValue + intValue2;
      float difference5 = floatValue4 - intValue;
      float difference6 = floatValue3 - intValue2;
      float floatValue6 = difference5;
      renderHelper.writeFloat(
          sum5, floatValue6, difference6, floatValue4, sum, sum2, sum, sum2, intValue3);
      difference5 = floatValue2 + intValue2;
      difference4 = floatValue + intValue;
      float difference7 = floatValue4 - intValue2;
      float floatValue7 = difference4;
      float floatValue8 = difference5;
      renderHelper.writeFloat(
          floatValue, floatValue8, floatValue7, difference7, sum, sum2, sum, sum2, intValue3);
      float difference8 = floatValue3 - intValue;
      difference5 = floatValue2 + intValue2;
      float difference9 = floatValue4 - intValue2;
      float floatValue9 = difference5;
      renderHelper.writeFloat(
          difference8, floatValue9, floatValue3, difference9, sum, sum2, sum, sum2, intValue3);
      difference4 = floatValue + intValue2;
      float sum6 = floatValue2 + intValue2;
      float sum7 = atlasDrawQuad3.x + difference2 / 2.0F;
      float sum8 = atlasDrawQuad3.y + difference3 / 2.0F;
      float floatValue10 = sum7;
      float y = atlasDrawQuad3.y;
      float x2 = atlasDrawQuad3.x;
      float floatValue11 = sum6;
      float floatValue12 = difference4;
      renderHelper.writeFloat(
          floatValue,
          floatValue2,
          floatValue12,
          floatValue11,
          x2,
          y,
          floatValue10,
          sum8,
          intValue3);
      float difference10 = floatValue3 - intValue2;
      sum6 = floatValue2 + intValue2;
      float sum9 = atlasDrawQuad3.x + difference2 / 2.0F;
      float sum10 = atlasDrawQuad3.y + difference3 / 2.0F;
      float z = atlasDrawQuad3.z;
      float y2 = atlasDrawQuad3.y;
      float floatValue13 = sum9;
      renderHelper.writeFloat(
          difference10, floatValue2, floatValue3, sum6, floatValue13, y2, z, sum10, intValue3);
      difference5 = floatValue4 - intValue2;
      difference4 = floatValue + intValue2;
      float sum11 = atlasDrawQuad3.y + difference3 / 2.0F;
      sum7 = atlasDrawQuad3.x + difference2 / 2.0F;
      float width = atlasDrawQuad3.width;
      float floatValue14 = sum11;
      float x3 = atlasDrawQuad3.x;
      float floatValue15 = difference5;
      renderHelper.writeFloat(
          floatValue,
          floatValue15,
          difference4,
          floatValue4,
          x3,
          floatValue14,
          sum7,
          width,
          intValue3);
      float difference11 = floatValue3 - intValue2;
      difference5 = floatValue4 - intValue2;
      sum9 = atlasDrawQuad3.x + difference2 / 2.0F;
      sum11 = atlasDrawQuad3.y + difference3 / 2.0F;
      float width2 = atlasDrawQuad3.width;
      float z2 = atlasDrawQuad3.z;
      renderHelper.writeFloat(
          difference11, difference5, floatValue3, floatValue4, sum9, sum11, z2, width2, intValue3);
    }

    return floatValue3;
  }

  public final float computeFloat(
      RenderHelper renderHelper,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      int intValue,
      int intValue2,
      int intValue3) {
    int intValue4 = intValue >>> 24;
    int intValue5 = intValue >> 16 & 0xFF;
    int intValue6 = intValue >> 8 & 0xFF;
    intValue &= 255;
    AtlasDrawQuad atlasDrawQuad2;
    if ((atlasDrawQuad2 = this.getAtlasDrawQuad()) != null) {
      float sum = atlasDrawQuad2.x + (atlasDrawQuad2.z - atlasDrawQuad2.x) / 2.0F;
      float sum2 = atlasDrawQuad2.y + (atlasDrawQuad2.width - atlasDrawQuad2.y) / 2.0F;
      float floatValue5 = MathHelper.computeInt(intValue4, intValue5);
      float floatValue6 = MathHelper.computeInt(intValue, intValue6);
      float floatValue7 = floatValue2 + floatValue5;
      float difference = floatValue4 - floatValue6;
      renderHelper.processFloat(
          floatValue,
          floatValue7,
          floatValue3,
          difference,
          sum,
          sum2,
          sum,
          sum2,
          intValue2,
          intValue3);
      AtlasDrawQuad atlasDrawQuad3;
      if (intValue4 > 0 && (atlasDrawQuad3 = this.getAtlasDrawQuad(intValue4 << 1)) != null) {
        floatValue6 = atlasDrawQuad3.z - atlasDrawQuad3.x;
        float difference2 = atlasDrawQuad3.width - atlasDrawQuad3.y;
        float sum4 = floatValue + intValue4;
        float sum5 = floatValue2 + intValue4;
        float sum6 = atlasDrawQuad3.x + floatValue6 / 2.0F;
        float sum7 = atlasDrawQuad3.y + difference2 / 2.0F;
        float y = atlasDrawQuad3.y;
        float x2 = atlasDrawQuad3.x;
        renderHelper.processFloat(
            floatValue, floatValue2, sum4, sum5, x2, y, sum6, sum7, intValue2, intValue2);
      }

      AtlasDrawQuad atlasDrawQuad4;
      if (intValue5 > 0 && (atlasDrawQuad4 = this.getAtlasDrawQuad(intValue5 << 1)) != null) {
        floatValue6 = atlasDrawQuad4.z - atlasDrawQuad4.x;
        float difference3 = atlasDrawQuad4.width - atlasDrawQuad4.y;
        float difference4 = floatValue3 - intValue5;
        float sum8 = floatValue2 + intValue5;
        float sum9 = atlasDrawQuad4.x + floatValue6 / 2.0F;
        float sum10 = atlasDrawQuad4.y + difference3 / 2.0F;
        float z = atlasDrawQuad4.z;
        float y2 = atlasDrawQuad4.y;
        renderHelper.processFloat(
            difference4, floatValue2, floatValue3, sum8, sum9, y2, z, sum10, intValue2, intValue2);
      }

      if (intValue4 > 0 || intValue5 > 0) {
        float sum11 = floatValue + intValue4;
        float difference5 = floatValue3 - intValue5;
        float sum12 = floatValue2 + MathHelper.createInt(intValue4, intValue5);
        float floatValue8 = difference5;
        float floatValue9 = sum11;
        renderHelper.processFloat(
            floatValue9,
            floatValue2,
            floatValue8,
            sum12,
            sum,
            sum2,
            sum,
            sum2,
            intValue2,
            intValue2);
        if (intValue4 < intValue5) {
          float floatValue11 = floatValue2 + intValue4;
          difference5 = floatValue3 - intValue5;
          float sum13 = floatValue2 + intValue5;
          float floatValue10 = difference5;
          renderHelper.processFloat(
              floatValue,
              floatValue11,
              floatValue10,
              sum13,
              sum,
              sum2,
              sum,
              sum2,
              intValue2,
              intValue2);
        } else if (intValue5 < intValue4) {
          sum11 = floatValue + intValue4;
          float floatValue12 = floatValue2 + intValue5;
          float sum14 = floatValue2 + intValue4;
          float floatValue13 = sum11;
          renderHelper.processFloat(
              floatValue13,
              floatValue12,
              floatValue3,
              sum14,
              sum,
              sum2,
              sum,
              sum2,
              intValue2,
              intValue2);
        }
      }

      AtlasDrawQuad atlasDrawQuad5;
      if (intValue > 0 && (atlasDrawQuad5 = this.getAtlasDrawQuad(intValue << 1)) != null) {
        floatValue6 = atlasDrawQuad5.z - atlasDrawQuad5.x;
        float difference6 = atlasDrawQuad5.width - atlasDrawQuad5.y;
        float floatValue14 = floatValue4 - intValue;
        float sum15 = floatValue + intValue;
        float sum16 = atlasDrawQuad5.y + difference6 / 2.0F;
        float sum17 = atlasDrawQuad5.x + floatValue6 / 2.0F;
        float width = atlasDrawQuad5.width;
        float x3 = atlasDrawQuad5.x;
        renderHelper.processFloat(
            floatValue,
            floatValue14,
            sum15,
            floatValue4,
            x3,
            sum16,
            sum17,
            width,
            intValue3,
            intValue3);
      }

      AtlasDrawQuad atlasDrawQuad6;
      if (intValue6 > 0 && (atlasDrawQuad6 = this.getAtlasDrawQuad(intValue6 << 1)) != null) {
        floatValue6 = atlasDrawQuad6.z - atlasDrawQuad6.x;
        float difference7 = atlasDrawQuad6.width - atlasDrawQuad6.y;
        float difference8 = floatValue3 - intValue6;
        float floatValue15 = floatValue4 - intValue6;
        float sum18 = atlasDrawQuad6.x + floatValue6 / 2.0F;
        float sum19 = atlasDrawQuad6.y + difference7 / 2.0F;
        float width2 = atlasDrawQuad6.width;
        float z2 = atlasDrawQuad6.z;
        renderHelper.processFloat(
            difference8,
            floatValue15,
            floatValue3,
            floatValue4,
            sum18,
            sum19,
            z2,
            width2,
            intValue3,
            intValue3);
      }

      if (intValue > 0 || intValue6 > 0) {
        float sum20 = floatValue + intValue;
        float floatValue16 = floatValue4 - MathHelper.createInt(intValue, intValue6);
        float difference9 = floatValue3 - intValue6;
        float floatValue17 = sum20;
        renderHelper.processFloat(
            floatValue17,
            floatValue16,
            difference9,
            floatValue4,
            sum,
            sum2,
            sum,
            sum2,
            intValue3,
            intValue3);
        if (intValue < intValue6) {
          float floatValue18 = floatValue4 - intValue6;
          float difference10 = floatValue3 - intValue6;
          float difference11 = floatValue4 - intValue;
          renderHelper.processFloat(
              floatValue,
              floatValue18,
              difference10,
              difference11,
              sum,
              sum2,
              sum,
              sum2,
              intValue3,
              intValue3);
        } else if (intValue6 < intValue) {
          sum20 = floatValue + intValue;
          float floatValue19 = floatValue4 - intValue;
          float difference12 = floatValue4 - intValue6;
          float floatValue20 = sum20;
          renderHelper.processFloat(
              floatValue20,
              floatValue19,
              floatValue3,
              difference12,
              sum,
              sum2,
              sum,
              sum2,
              intValue3,
              intValue3);
        }
      }
    }

    return floatValue3;
  }

  public final float readFloat(
      RenderHelper renderHelper,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      int intValue,
      int intValue2) {
    int intValue3 = intValue >>> 24;
    int intValue4 = intValue >> 16 & 0xFF;
    int intValue5 = intValue >> 8 & 0xFF;
    intValue &= 255;
    if (intValue3 == intValue4 && intValue3 == intValue5 && intValue3 == intValue) {
      return this.getFloat(
          renderHelper, floatValue, floatValue2, floatValue3, floatValue4, intValue3, intValue2);
    } else {
      AtlasDrawQuad atlasDrawQuad2;
      if ((atlasDrawQuad2 = this.getAtlasDrawQuad()) != null) {
        float sum = atlasDrawQuad2.x + (atlasDrawQuad2.z - atlasDrawQuad2.x) / 2.0F;
        float sum2 = atlasDrawQuad2.y + (atlasDrawQuad2.width - atlasDrawQuad2.y) / 2.0F;
        float floatValue5 = MathHelper.computeInt(intValue3, intValue4);
        float floatValue6 = MathHelper.computeInt(intValue, intValue5);
        float floatValue7 = floatValue2 + floatValue5;
        float difference = floatValue4 - floatValue6;
        renderHelper.writeFloat(
            floatValue, floatValue7, floatValue3, difference, sum, sum2, sum, sum2, intValue2);
        AtlasDrawQuad atlasDrawQuad3;
        if (intValue3 > 0 && (atlasDrawQuad3 = this.getAtlasDrawQuad(intValue3 << 1)) != null) {
          floatValue6 = atlasDrawQuad3.z - atlasDrawQuad3.x;
          float difference2 = atlasDrawQuad3.width - atlasDrawQuad3.y;
          float sum4 = floatValue + intValue3;
          float sum5 = floatValue2 + intValue3;
          float sum6 = atlasDrawQuad3.x + floatValue6 / 2.0F;
          float sum7 = atlasDrawQuad3.y + difference2 / 2.0F;
          float y = atlasDrawQuad3.y;
          float x2 = atlasDrawQuad3.x;
          renderHelper.writeFloat(
              floatValue, floatValue2, sum4, sum5, x2, y, sum6, sum7, intValue2);
        }

        AtlasDrawQuad atlasDrawQuad4;
        if (intValue4 > 0 && (atlasDrawQuad4 = this.getAtlasDrawQuad(intValue4 << 1)) != null) {
          floatValue6 = atlasDrawQuad4.z - atlasDrawQuad4.x;
          float difference3 = atlasDrawQuad4.width - atlasDrawQuad4.y;
          float difference4 = floatValue3 - intValue4;
          float sum8 = floatValue2 + intValue4;
          float sum9 = atlasDrawQuad4.x + floatValue6 / 2.0F;
          float sum10 = atlasDrawQuad4.y + difference3 / 2.0F;
          float z = atlasDrawQuad4.z;
          float y2 = atlasDrawQuad4.y;
          renderHelper.writeFloat(
              difference4, floatValue2, floatValue3, sum8, sum9, y2, z, sum10, intValue2);
        }

        if (intValue3 > 0 || intValue4 > 0) {
          float sum11 = floatValue + intValue3;
          float difference5 = floatValue3 - intValue4;
          float sum12 = floatValue2 + MathHelper.createInt(intValue3, intValue4);
          float floatValue8 = difference5;
          float floatValue9 = sum11;
          renderHelper.writeFloat(
              floatValue9, floatValue2, floatValue8, sum12, sum, sum2, sum, sum2, intValue2);
          if (intValue3 < intValue4) {
            float floatValue11 = floatValue2 + intValue3;
            difference5 = floatValue3 - intValue4;
            float sum13 = floatValue2 + intValue4;
            float floatValue10 = difference5;
            renderHelper.writeFloat(
                floatValue, floatValue11, floatValue10, sum13, sum, sum2, sum, sum2, intValue2);
          } else if (intValue4 < intValue3) {
            sum11 = floatValue + intValue3;
            float floatValue12 = floatValue2 + intValue4;
            float sum14 = floatValue2 + intValue3;
            float floatValue13 = sum11;
            renderHelper.writeFloat(
                floatValue13, floatValue12, floatValue3, sum14, sum, sum2, sum, sum2, intValue2);
          }
        }

        AtlasDrawQuad atlasDrawQuad5;
        if (intValue > 0 && (atlasDrawQuad5 = this.getAtlasDrawQuad(intValue << 1)) != null) {
          floatValue6 = atlasDrawQuad5.z - atlasDrawQuad5.x;
          float difference6 = atlasDrawQuad5.width - atlasDrawQuad5.y;
          float floatValue14 = floatValue4 - intValue;
          float sum15 = floatValue + intValue;
          float sum16 = atlasDrawQuad5.y + difference6 / 2.0F;
          float sum17 = atlasDrawQuad5.x + floatValue6 / 2.0F;
          float width = atlasDrawQuad5.width;
          float x3 = atlasDrawQuad5.x;
          renderHelper.writeFloat(
              floatValue, floatValue14, sum15, floatValue4, x3, sum16, sum17, width, intValue2);
        }

        AtlasDrawQuad atlasDrawQuad6;
        if (intValue5 > 0 && (atlasDrawQuad6 = this.getAtlasDrawQuad(intValue5 << 1)) != null) {
          floatValue6 = atlasDrawQuad6.z - atlasDrawQuad6.x;
          float difference7 = atlasDrawQuad6.width - atlasDrawQuad6.y;
          float difference8 = floatValue3 - intValue5;
          float floatValue15 = floatValue4 - intValue5;
          float sum18 = atlasDrawQuad6.x + floatValue6 / 2.0F;
          float sum19 = atlasDrawQuad6.y + difference7 / 2.0F;
          float width2 = atlasDrawQuad6.width;
          float z2 = atlasDrawQuad6.z;
          renderHelper.writeFloat(
              difference8,
              floatValue15,
              floatValue3,
              floatValue4,
              sum18,
              sum19,
              z2,
              width2,
              intValue2);
        }

        if (intValue > 0 || intValue5 > 0) {
          float sum20 = floatValue + intValue;
          float floatValue16 = floatValue4 - MathHelper.createInt(intValue, intValue5);
          float difference9 = floatValue3 - intValue5;
          float floatValue17 = sum20;
          renderHelper.writeFloat(
              floatValue17,
              floatValue16,
              difference9,
              floatValue4,
              sum,
              sum2,
              sum,
              sum2,
              intValue2);
          if (intValue < intValue5) {
            float floatValue18 = floatValue4 - intValue5;
            float difference10 = floatValue3 - intValue5;
            float difference11 = floatValue4 - intValue;
            renderHelper.writeFloat(
                floatValue,
                floatValue18,
                difference10,
                difference11,
                sum,
                sum2,
                sum,
                sum2,
                intValue2);
          } else if (intValue5 < intValue) {
            sum20 = floatValue + intValue;
            float floatValue19 = floatValue4 - intValue;
            float difference12 = floatValue4 - intValue5;
            float floatValue20 = sum20;
            renderHelper.writeFloat(
                floatValue20,
                floatValue19,
                floatValue3,
                difference12,
                sum,
                sum2,
                sum,
                sum2,
                intValue2);
          }
        }
      }

      return floatValue3;
    }
  }

  public final float getFloat(
      RenderHelper renderHelper,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      int intValue,
      int intValue2) {
    AtlasDrawQuad atlasDrawQuad2 = this.getAtlasDrawQuad();
    AtlasDrawQuad atlasDrawQuad3 = this.getAtlasDrawQuad(intValue << 1);
    if (atlasDrawQuad2 != null && atlasDrawQuad3 != null) {
      float sum = atlasDrawQuad2.x + (atlasDrawQuad2.z - atlasDrawQuad2.x) / 2.0F;
      float sum2 = atlasDrawQuad2.y + (atlasDrawQuad2.width - atlasDrawQuad2.y) / 2.0F;
      float difference = atlasDrawQuad3.z - atlasDrawQuad3.x;
      float difference2 = atlasDrawQuad3.width - atlasDrawQuad3.y;
      float sum3 = floatValue + intValue;
      float difference3 = floatValue3 - intValue;
      float floatValue5 = sum3;
      renderHelper.writeFloat(
          floatValue5, floatValue2, difference3, floatValue4, sum, sum2, sum, sum2, intValue2);
      float sum4 = floatValue2 + intValue;
      float sum5 = floatValue + intValue;
      float difference4 = floatValue4 - intValue;
      float floatValue6 = sum5;
      float floatValue7 = sum4;
      renderHelper.writeFloat(
          floatValue, floatValue7, floatValue6, difference4, sum, sum2, sum, sum2, intValue2);
      sum3 = floatValue3 - intValue;
      sum4 = floatValue2 + intValue;
      float difference5 = floatValue4 - intValue;
      float floatValue8 = sum4;
      float floatValue9 = sum3;
      renderHelper.writeFloat(
          floatValue9, floatValue8, floatValue3, difference5, sum, sum2, sum, sum2, intValue2);
      sum5 = floatValue + intValue;
      float sum6 = floatValue2 + intValue;
      float sum7 = atlasDrawQuad3.x + difference / 2.0F;
      float sum8 = atlasDrawQuad3.y + difference2 / 2.0F;
      float floatValue10 = sum7;
      float y = atlasDrawQuad3.y;
      float x2 = atlasDrawQuad3.x;
      float floatValue11 = sum6;
      float floatValue12 = sum5;
      renderHelper.writeFloat(
          floatValue,
          floatValue2,
          floatValue12,
          floatValue11,
          x2,
          y,
          floatValue10,
          sum8,
          intValue2);
      sum3 = floatValue3 - intValue;
      sum6 = floatValue2 + intValue;
      float sum9 = atlasDrawQuad3.x + difference / 2.0F;
      float sum10 = atlasDrawQuad3.y + difference2 / 2.0F;
      float z = atlasDrawQuad3.z;
      float y2 = atlasDrawQuad3.y;
      float floatValue13 = sum9;
      float floatValue14 = sum3;
      renderHelper.writeFloat(
          floatValue14, floatValue2, floatValue3, sum6, floatValue13, y2, z, sum10, intValue2);
      sum4 = floatValue4 - intValue;
      sum5 = floatValue + intValue;
      float sum11 = atlasDrawQuad3.y + difference2 / 2.0F;
      sum7 = atlasDrawQuad3.x + difference / 2.0F;
      float width = atlasDrawQuad3.width;
      float floatValue15 = sum11;
      float x3 = atlasDrawQuad3.x;
      float floatValue16 = sum4;
      renderHelper.writeFloat(
          floatValue, floatValue16, sum5, floatValue4, x3, floatValue15, sum7, width, intValue2);
      sum3 = floatValue3 - intValue;
      sum4 = floatValue4 - intValue;
      sum9 = atlasDrawQuad3.x + difference / 2.0F;
      sum11 = atlasDrawQuad3.y + difference2 / 2.0F;
      float width2 = atlasDrawQuad3.width;
      float z2 = atlasDrawQuad3.z;
      renderHelper.writeFloat(
          sum3, sum4, floatValue3, floatValue4, sum9, sum11, z2, width2, intValue2);
    }

    return floatValue3;
  }

  private static long createLong(int intValue, int intValue2, int intValue3) {
    return (long) (intValue & 65535) << 48
        | (long) (intValue2 & 65535) << 32
        | (long) (intValue3 & 65535) << 16;
  }

  private static int createInt(int intValue, int intValue2) {
    return (intValue & 65535) << 16 | intValue2;
  }

  private static int computeInt(int intValue, int intValue2) {
    return (intValue & 65535) << 16 | intValue2;
  }

  private static int findInt(int intValue, int intValue2) {
    return (intValue2 & 65535) << 16 | intValue;
  }

  private static long createLong(int intValue, int intValue2, int intValue3, int intValue4) {
    return (long) (intValue & 65535) << 48
        | (long) (intValue2 & 65535) << 32
        | (long) (intValue3 & 65535) << 16
        | intValue4 & 65535;
  }

  private static AtlasDrawQuad readAtlasDrawQuad() {
    return new AtlasDrawQuad();
  }

  private static AtlasDrawQuad buildAtlasDrawQuad() {
    return new AtlasDrawQuad();
  }
}
