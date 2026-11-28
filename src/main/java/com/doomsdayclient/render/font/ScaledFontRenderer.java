package com.doomsdayclient.render.font;

import com.doomsdayclient.exception.ClientIllegalArgumentException;
import com.doomsdayclient.gui.atlas.AtlasDrawQuad;
import com.doomsdayclient.gui.atlas.AtlasTextureUploadTask;
import com.doomsdayclient.gui.atlas.GlyphAtlas;
import com.doomsdayclient.jvm.GuiFontResourceCoordinator;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.text.ByteSlice;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.text.TextMetrics;
import com.doomsdayclient.util.collections.CollectionPredicate;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.collections.FastHashMap;
import com.doomsdayclient.util.math.GeometryHelper;
import com.doomsdayclient.util.math.MathHelper;
import com.doomsdayclient.util.memory.UnsafeMemory;

public class ScaledFontRenderer {
  public GuiFontResourceCoordinator guiFontResourceCoordinator;
  private double x = 1.0;
  private GlyphAtlas glyphAtlas;
  private static FastArrayList fastArrayList = new FastArrayList();
  private final FastHashMap fastHashMap = new FastHashMap();
  private static boolean enabled = true;
  private GeometryHelper geometryHelper = new GeometryHelper();

  public static int getInt(ByteSlice byteSlice) {
    fastArrayList.matchesObject(new TextMetrics(byteSlice));
    return fastArrayList.getIndex() - 1;
  }

  public ScaledFontRenderer(GlyphAtlas glyphAtlas2) {
    this.glyphAtlas = glyphAtlas2;
  }

  private static byte createByte(
      byte[] bytes, int intValue, int intValue2, int intValue3, int intValue4) {
    return intValue3 >= 0 && intValue3 < intValue && intValue4 >= 0 && intValue4 < intValue2
        ? bytes[intValue4 * intValue + intValue3]
        : 0;
  }

  public final void applyInt(int intValue, int length, int length2, int intValue2) {
    byte[] bytes;
    int glyph2;
    int floatValue =
        glyph2 =
            (int)
                MathHelper.getDouble7(
                    (bytes = ((TextMetrics) fastArrayList.getObject(intValue)).getByteArray())
                        .length);
    if (intValue2 != 0) {
      double doubleValue = intValue2;
      int count = floatValue;
      int count2 = glyph2;
      byte[] bytes2 = bytes;
      if (bytes.length != glyph2 * floatValue) {
        throw new ClientIllegalArgumentException(StringTable.STR_SIZE2);
      }

      byte[] byteValues = new byte[bytes.length];
      double doubleValue2;
      double doubleValue3 =
          MathHelper.getDouble14(doubleValue2 = MathHelper.createDouble(doubleValue));
      double doubleValue4 = MathHelper.getDouble13(doubleValue2);
      double quotient = glyph2 / 2.0;
      double quotient2 = floatValue / 2.0;

      for (int index = 0; index < count; index++) {
        for (int index2 = 0; index2 < count2; index2++) {
          double difference = index2 - quotient;
          double difference2 = index - quotient2;
          double sum = difference * doubleValue3 + difference2 * doubleValue4 + quotient;
          double sum2 = -difference * doubleValue4 + difference2 * doubleValue3 + quotient2;
          int intValue3 = (int) MathHelper.getDouble4(sum);
          int intValue4 = (int) MathHelper.getDouble4(sum2);
          int sum3 = intValue3 + 1;
          int sum4 = intValue4 + 1;
          if (intValue3 >= 0 && intValue3 < count2 && intValue4 >= 0 && intValue4 < count) {
            double difference3 = sum - intValue3;
            double difference4 = sum2 - intValue4;
            byte byteValue = createByte(bytes2, count2, count, intValue3, intValue4);
            byte byteValue2 = createByte(bytes2, count2, count, intValue3, sum4);
            byte byteValue3 = createByte(bytes2, count2, count, sum3, intValue4);
            byte byteValue4 = createByte(bytes2, count2, count, sum3, sum4);
            double sum5 =
                (1.0 - difference3) * (1.0 - difference4) * (byteValue & 255)
                    + difference3 * (1.0 - difference4) * (byteValue3 & 255)
                    + (1.0 - difference3) * difference4 * (byteValue2 & 255)
                    + difference3 * difference4 * (byteValue4 & 255);
            byteValues[index * count2 + index2] = (byte) MathHelper.getLong(sum5);
          } else {
            byteValues[index * count2 + index2] = 0;
          }
        }
      }

      bytes = byteValues;
    }

    if (length > 1 && length2 > 1 && enabled && (glyph2 != length || floatValue != length2)) {
      byte[] byteValues2 = new byte[length * length2];
      byte[] bytes3 = byteValues2;
      byte[] bytes4 = bytes;
      float[] floatValues = new float[bytes.length];

      for (int byteIndex = 0; byteIndex < bytes4.length; byteIndex++) {
        floatValues[byteIndex] = (bytes4[byteIndex] & 255) / 255.0F;
      }

      float[] floatValues2 = new float[byteValues2.length];
      int count3 = length2;
      int count4 = length;
      float[] floats = floatValues2;
      int count5 = floatValue;
      int intValue5 = glyph2;
      float[] floats2 = floatValues;
      float quotient3 = (float) glyph2 / length;
      float quotient4 = (float) floatValue / length2;
      float[][] floatValues3 = new float[length][6];
      int[][] intValues = new int[length][6];

      for (int index3 = 0; index3 < count4; index3++) {
        float floatValue2;
        int intValue6 =
            (int) MathHelper.getDouble4(floatValue2 = (index3 + 0.5F) * quotient3 - 0.5F);
        float total = 0.0F;

        for (int index4 = -2; index4 <= 3; index4++) {
          int sum6 = intValue6 + index4;
          float floatValue3 = getFloat((floatValue2 - sum6) / quotient3);
          intValues[index3][index4 + 3 - 1] = sum6;
          floatValues3[index3][index4 + 3 - 1] = floatValue3;
          total += floatValue3;
        }

        if (total > 0.0F) {
          for (int index5 = 0; index5 < 6; index5++) {
            floatValues3[index3][index5] = floatValues3[index3][index5] / total;
          }
        }
      }

      float[][] floatValues4 = new float[length2][6];
      int[][] intValues2 = new int[length2][6];

      for (int index6 = 0; index6 < count3; index6++) {
        float floatValue4;
        int intValue7 =
            (int) MathHelper.getDouble4(floatValue4 = (index6 + 0.5F) * quotient4 - 0.5F);
        float total2 = 0.0F;

        for (int index7 = -2; index7 <= 3; index7++) {
          int sum7 = intValue7 + index7;
          float floatValue5 = getFloat((floatValue4 - sum7) / quotient4);
          intValues2[index6][index7 + 3 - 1] = sum7;
          floatValues4[index6][index7 + 3 - 1] = floatValue5;
          total2 += floatValue5;
        }

        if (total2 > 0.0F) {
          for (int index8 = 0; index8 < 6; index8++) {
            floatValues4[index6][index8] = floatValues4[index6][index8] / total2;
          }
        }
      }

      float[] floatValues5 = new float[count4 * floatValue];

      for (int index9 = 0; index9 < count5; index9++) {
        int product = index9 * intValue5;
        int product2 = index9 * count4;

        for (int index10 = 0; index10 < count4; index10++) {
          float total3 = 0.0F;

          for (int index11 = 0; index11 < 6; index11++) {
            int intValue8;
            if ((intValue8 = intValues[index10][index11]) >= 0 && intValue8 < intValue5) {
              total3 += floats2[product + intValue8] * floatValues3[index10][index11];
            } else {
              int intValue9 = createInt(intValue8, intValue5);
              total3 += floats2[product + intValue9] * floatValues3[index10][index11];
            }
          }

          floatValues5[product2 + index10] = total3;
        }
      }

      for (int index12 = 0; index12 < count4; index12++) {
        for (int index13 = 0; index13 < count3; index13++) {
          float total4 = 0.0F;

          for (int index14 = 0; index14 < 6; index14++) {
            int intValue10;
            if ((intValue10 = intValues2[index13][index14]) >= 0 && intValue10 < count5) {
              total4 +=
                  floatValues5[intValue10 * count4 + index12] * floatValues4[index13][index14];
            } else {
              int intValue11 = createInt(intValue10, count5);
              total4 +=
                  floatValues5[intValue11 * count4 + index12] * floatValues4[index13][index14];
            }
          }

          floats[index13 * count4 + index12] = total4;
        }
      }

      UnsafeMemory.setFloatArray(floatValues3);
      UnsafeMemory.setIntArray(intValues);
      UnsafeMemory.setFloatArray(floatValues4);
      UnsafeMemory.setIntArray(intValues2);
      UnsafeMemory.setFloatArray(floatValues5);

      for (int byteIndex2 = 0; byteIndex2 < bytes3.length; byteIndex2++) {
        int byteValue5 =
            MathHelper.getInt(
                MathHelper.computeFloat(
                        0.0F, MathHelper.createFloat(1.0F, floatValues2[byteIndex2]))
                    * 255.0F);
        bytes3[byteIndex2] = (byte) byteValue5;
      }

      UnsafeMemory.setFloatArray(floatValues);
      UnsafeMemory.setFloatArray(floatValues2);
      WindowsEnvironmentKeys.applyByteArray(bytes, 0);
      bytes = byteValues2;
      glyph2 = length;
      floatValue = length2;
    }

    int port = 0;
    int code = 0;
    int count6 = glyph2;
    int count7 = 0;

    for (int byteIndex3 = 0; byteIndex3 < bytes.length; byteIndex3++) {
      if ((bytes[byteIndex3] & 255) > 0) {
        code = byteIndex3 / glyph2;
        break;
      }
    }

    for (int byteIndex4 = bytes.length - 1; byteIndex4 >= 0; byteIndex4 += -1) {
      if ((bytes[byteIndex4] & 255) > 0) {
        count7 = byteIndex4 / glyph2 + 1;
        break;
      }
    }

    boolean opaquePixelFound = false;
    for (int index15 = 0; (index15 < glyph2) && !opaquePixelFound; index15++) {
      for (int index16 = code; index16 < count7; index16++) {
        if ((bytes[index16 * glyph2 + index15] & 255) > 0) {
          port = index15;
          opaquePixelFound = true;
          break;
        }
      }
    }

    boolean opaquePixelFound2 = false;
    for (int index17 = glyph2 - 1; (index17 > 0) && !opaquePixelFound2; index17 += -1) {
      for (int index18 = code; index18 < count7; index18++) {
        if ((bytes[index18 * glyph2 + index17] & 255) > 0) {
          count6 = index17 + 1;
          opaquePixelFound2 = true;
          break;
        }
      }
    }

    port += -1;
    code += -1;
    count7++;
    count6++;
    if (port < 0) {
      port = 0;
    }

    if (code < 0) {
      code = 0;
    }

    if (count6 > glyph2) {
      count6 = glyph2;
    }

    if (count7 > floatValue) {
      count7 = floatValue;
    }

    if (intValue2 > 0) {
      port = 0;
      code = 0;
      count6 = glyph2;
      count7 = floatValue;
    }

    GlyphAtlas glyphAtlas2 = this.glyphAtlas;
    AtlasTextureUploadTask atlasTextureUploadTask = () -> new ScaledGlyphQuad();
    ScaledGlyphQuad atlasDrawQuad;
    (atlasDrawQuad =
                (ScaledGlyphQuad)
                    glyphAtlas2.createAtlasDrawQuad(
                        bytes, port, code, count6, count7, glyph2, atlasTextureUploadTask))
            .port =
        (short) port;
    atlasDrawQuad.code = (short) code;
    atlasDrawQuad.codePoint = (char) (count6 - port);
    atlasDrawQuad.separator = (char) (count7 - code);
    atlasDrawQuad.glyph2 = (char) glyph2;
    this.fastHashMap.createObject(
        new GeometryHelper(createLong(intValue, length, length2, intValue2)), atlasDrawQuad);
    WindowsEnvironmentKeys.applyByteArray(bytes, 0);
  }

  private ScaledGlyphQuad createScaledGlyphQuad(
      int intValue, int intValue2, int intValue3, int intValue4) {
    if ((intValue2 < 2 || intValue3 < 2) && intValue2 != 0 && intValue3 != 0) {
      return null;
    } else {
      long address = createLong(intValue, intValue2, intValue3, intValue4);
      FastHashMap fastHashMap2 = this.fastHashMap;
      GeometryHelper geometryHelper2 = this.geometryHelper;
      this.geometryHelper.address = address;
      ScaledGlyphQuad scaledGlyphQuad;
      if ((scaledGlyphQuad = (ScaledGlyphQuad) fastHashMap2.getObject(geometryHelper2)) == null) {
        if (this.guiFontResourceCoordinator != null) {
          this.guiFontResourceCoordinator.setFontResourceTask(
              new ScaledFontTextureTask(this, intValue, intValue2, intValue3, intValue4));
        } else {
          this.applyInt(intValue, intValue2, intValue3, intValue4);
        }

        fastHashMap2 = this.fastHashMap;
        geometryHelper2 = this.geometryHelper;
        this.geometryHelper.address = address;
        scaledGlyphQuad = (ScaledGlyphQuad) fastHashMap2.getObject(geometryHelper2);
      }

      return scaledGlyphQuad;
    }
  }

  private static float getFloat(float floatValue) {
    if (MathHelper.parseFloat(floatValue) >= 3.0F) {
      return 0.0F;
    } else if (MathHelper.parseFloat(floatValue) < 1.0E-8) {
      return 1.0F;
    } else {
      floatValue = (float) (Math.PI * floatValue);
      return (float)
          (3.0
              * MathHelper.getDouble13(floatValue)
              * MathHelper.getDouble13(floatValue / 3.0F)
              / (floatValue * floatValue));
    }
  }

  private static int createInt(int intValue, int intValue2) {
    if (intValue < 0) {
      return -intValue - 1;
    } else {
      return intValue >= intValue2 ? 2 * intValue2 - intValue - 1 : intValue;
    }
  }

  public final int createInt(
      RenderHelper renderHelper,
      int intValue,
      int intValue2,
      int intValue3,
      int floatValue,
      int floatValue2,
      int intValue4) {
    if (floatValue != 0 && floatValue2 != 0) {
      ScaledGlyphQuad scaledGlyphQuad;
      if ((scaledGlyphQuad = this.createScaledGlyphQuad(intValue, floatValue, floatValue2, 0))
          != null) {
        float quotient = (float) floatValue / scaledGlyphQuad.glyph2;
        float quotient2 = (float) floatValue2 / scaledGlyphQuad.glyph2;
        float sum = intValue2 + scaledGlyphQuad.port * quotient;
        float sum2 = intValue3 + scaledGlyphQuad.code * quotient2;
        quotient = sum + scaledGlyphQuad.codePoint * quotient;
        float sum3 = sum2 + scaledGlyphQuad.separator * quotient2;
        float width = scaledGlyphQuad.width;
        float z = scaledGlyphQuad.z;
        float y = scaledGlyphQuad.y;
        float x2 = scaledGlyphQuad.x;
        renderHelper.writeFloat(sum, sum2, quotient, sum3, x2, y, z, width, intValue4);
      }

      return intValue2 + floatValue;
    } else {
      return intValue2 + floatValue;
    }
  }

  public final int createInt(
      RenderHelper renderHelper,
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4,
      int intValue5,
      int total,
      int intValue6) {
    if (intValue4 != 0 && intValue5 != 0) {
      if ((total = total % 360) < 0) {
        total += 360;
      }

      byte byteValue = 0;
      if (total < 90) {
        byteValue = 0;
      } else if (total < 180) {
        total = 180 - total;
        byteValue = 2;
      } else if (total < 270) {
        total += -180;
        byteValue = 3;
      } else if (total < 360) {
        total = 360 - total;
        byteValue = 1;
      }

      ScaledGlyphQuad scaledGlyphQuad;
      if ((scaledGlyphQuad = this.createScaledGlyphQuad(intValue, intValue4, intValue5, total))
          != null) {
        float sum = intValue2 + scaledGlyphQuad.port;
        float sum2 = intValue3 + scaledGlyphQuad.code;
        float sum3 = sum + scaledGlyphQuad.codePoint;
        float sum4 = sum2 + scaledGlyphQuad.separator;
        float width = scaledGlyphQuad.width;
        float z = scaledGlyphQuad.z;
        float y = scaledGlyphQuad.y;
        float x2 = scaledGlyphQuad.x;
        renderHelper.writeFloat(sum, sum2, sum3, sum4, x2, y, z, width, intValue6, byteValue);
      }

      return intValue2 + intValue4;
    } else {
      return intValue2 + intValue4;
    }
  }

  public final void execute() {
    for (CollectionPredicate collectionPredicate : this.fastHashMap) {
      this.glyphAtlas.matchesAtlasDrawQuad((AtlasDrawQuad) collectionPredicate.object2);
    }

    this.fastHashMap.execute();
  }

  private static long createLong(int intValue, int intValue2, int intValue3, int intValue4) {
    long longValue = (intValue & 65535L) << 48;
    if (enabled) {
      longValue = longValue | (intValue2 & 65535L) << 32 | (intValue3 & 65535L) << 16;
    }

    return longValue | intValue4 & 65535;
  }
}
