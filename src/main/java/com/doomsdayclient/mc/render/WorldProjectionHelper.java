package com.doomsdayclient.mc.render;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.util.io.NativeByteBufferHelper;
import java.nio.FloatBuffer;

public abstract class WorldProjectionHelper {
  private final ProjectedVertex[] projectedVertexs = new ProjectedVertex[6];
  private double x;
  private double y;
  private double z;
  public CameraViewportData cameraViewportData = new CameraViewportData();
  public CameraViewportData cameraViewportData2 = new CameraViewportData();
  public FloatBuffer floatBuffer = NativeByteBufferHelper.getFloatBuffer();
  public FloatBuffer floatBuffer2 = NativeByteBufferHelper.getFloatBuffer();
  public ProjectedVertex projectedVertex = new ProjectedVertex((byte) 0);

  public static WorldProjectionHelper getWorldProjectionHel(MinecraftVersion minecraftVersion) {
    WorldProjectionHelper worldProjectionHel = null;

    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_12_2)) {
        worldProjectionHel =
            (WorldProjectionHelper) Reflector.getObject(WorldProjectionHelper1_8.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, minecraftVersion, MinecraftVersion.V1_13_2)) {
        worldProjectionHel =
            (WorldProjectionHelper) Reflector.getObject(WorldProjectionHelper1_13.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, minecraftVersion, MinecraftVersion.V1_14_4)) {
        worldProjectionHel =
            (WorldProjectionHelper) Reflector.getObject(WorldProjectionHelper1_14.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_15, minecraftVersion, MinecraftVersion.V1_16_5)) {
        worldProjectionHel =
            (WorldProjectionHelper) Reflector.getObject(WorldProjectionHelper1_15.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V1_19_2)) {
        worldProjectionHel =
            (WorldProjectionHelper) Reflector.getObject(WorldProjectionHelper1_17.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19_3, minecraftVersion, MinecraftVersion.V26_3)) {
        worldProjectionHel =
            (WorldProjectionHelper) Reflector.getObject(WorldProjectionHelper1_19_3.class);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(WorldProjectionHelper.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return worldProjectionHel;
  }

  public WorldProjectionHelper() {
    for (int projectedVertexIndex = 0;
        projectedVertexIndex < this.projectedVertexs.length;
        projectedVertexIndex++) {
      this.projectedVertexs[projectedVertexIndex] = new ProjectedVertex((byte) 0);
    }
  }

  public abstract void execute();

  public void applyDouble(double x2, double y2, double z2) {
    this.x = x2;
    this.y = y2;
    this.z = z2;
  }

  public abstract void tick();

  public void update() {
    this.tick();
    CameraViewportData cameraViewportData22 = this.cameraViewportData2;
    this.cameraViewportData2.setCameraViewportData(this.cameraViewportData);
    float y2 = cameraViewportData22.height;
    cameraViewportData22.height = cameraViewportData22.y;
    cameraViewportData22.y = y2;
    y2 = cameraViewportData22.alpha;
    cameraViewportData22.alpha = cameraViewportData22.z;
    cameraViewportData22.z = y2;
    y2 = cameraViewportData22.red;
    cameraViewportData22.red = cameraViewportData22.pitch;
    cameraViewportData22.pitch = y2;
    y2 = cameraViewportData22.speed;
    cameraViewportData22.speed = cameraViewportData22.width;
    cameraViewportData22.width = y2;
    y2 = cameraViewportData22.range;
    cameraViewportData22.range = cameraViewportData22.scale;
    cameraViewportData22.scale = y2;
    y2 = cameraViewportData22.distance;
    cameraViewportData22.distance = cameraViewportData22.blue;
    cameraViewportData22.blue = y2;
    this.applyCameraViewportData(cameraViewportData22, -1, 0, 0, 0);
    this.applyCameraViewportData(cameraViewportData22, 1, 0, 0, 1);
    this.applyCameraViewportData(cameraViewportData22, 0, -1, 0, 2);
    this.applyCameraViewportData(cameraViewportData22, 0, 1, 0, 3);
    this.applyCameraViewportData(cameraViewportData22, 0, 0, -1, 4);
    this.applyCameraViewportData(cameraViewportData22, 0, 0, 1, 5);
  }

  private void applyCameraViewportData(
      CameraViewportData cameraViewportData3,
      int intValue,
      int intValue2,
      int intValue3,
      int projectedVertexIndex) {
    ProjectedVertex projectedVertex2;
    (projectedVertex2 = this.projectedVertexs[projectedVertexIndex])
        .append(intValue, intValue2, intValue3);
    projectedVertex2.setCameraViewportData(cameraViewportData3);
    projectedVertex2.isActive();
    this.projectedVertexs[projectedVertexIndex] = projectedVertex2;
  }

  public abstract boolean matchesObject(Object value);

  public abstract boolean supportsObject(Object value);

  public boolean matchesDouble(double doubleValue, double doubleValue2, double doubleValue3) {
    return this.matchesDouble(
        doubleValue - 0.125,
        doubleValue2 - 0.125,
        doubleValue3 - 0.125,
        doubleValue + 0.125,
        doubleValue2 + 0.125,
        doubleValue3 + 0.125);
  }

  public boolean matchesDouble(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5,
      double doubleValue6) {
    float floatValue = (float) (doubleValue - this.x);
    float floatValue2 = (float) (doubleValue2 - this.y);
    float floatValue3 = (float) (doubleValue3 - this.z);
    float floatValue4 = (float) (doubleValue4 - this.x);
    float floatValue5 = (float) (doubleValue5 - this.y);
    float floatValue6 = (float) (doubleValue6 - this.z);
    return this.matchesFloat(
        floatValue, floatValue2, floatValue3, floatValue4, floatValue5, floatValue6);
  }

  private boolean matchesFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6) {
    for (int projectedVertexIndex = 0; projectedVertexIndex < 6; projectedVertexIndex++) {
      ProjectedVertex projectedVertex2;
      if (!((projectedVertex2 = this.projectedVertexs[projectedVertexIndex])
                  .getFloat(this.projectedVertex.append(floatValue, floatValue2, floatValue3))
              > 0.0F)
          && !(projectedVertex2.getFloat(
                  this.projectedVertex.append(floatValue4, floatValue2, floatValue3))
              > 0.0F)
          && !(projectedVertex2.getFloat(
                  this.projectedVertex.append(floatValue, floatValue5, floatValue3))
              > 0.0F)
          && !(projectedVertex2.getFloat(
                  this.projectedVertex.append(floatValue4, floatValue5, floatValue3))
              > 0.0F)
          && !(projectedVertex2.getFloat(
                  this.projectedVertex.append(floatValue, floatValue2, floatValue6))
              > 0.0F)
          && !(projectedVertex2.getFloat(
                  this.projectedVertex.append(floatValue4, floatValue2, floatValue6))
              > 0.0F)
          && !(projectedVertex2.getFloat(
                  this.projectedVertex.append(floatValue, floatValue5, floatValue6))
              > 0.0F)
          && !(projectedVertex2.getFloat(
                  this.projectedVertex.append(floatValue4, floatValue5, floatValue6))
              > 0.0F)) {
        return false;
      }
    }

    return true;
  }
}
