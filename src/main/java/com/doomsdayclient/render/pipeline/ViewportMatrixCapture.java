package com.doomsdayclient.render.pipeline;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.render.CameraViewportData;
import com.doomsdayclient.reflect.Reflector;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;

public abstract class ViewportMatrixCapture {
  public FloatBuffer floatBuffer = getFloatBuffer(16);
  public FloatBuffer floatBuffer2 = getFloatBuffer(16);
  public final MatrixCaptureHelper matrixCaptureHelper = new MatrixCaptureHelper();
  public final MatrixCaptureHelper matrixCaptureHelper2 = new MatrixCaptureHelper();
  public final MatrixCaptureHelper matrixCaptureHelper3 = new MatrixCaptureHelper();
  public CameraViewportData cameraViewportData = new CameraViewportData();
  public CameraViewportData cameraViewportData2 = new CameraViewportData();
  public CameraViewportData cameraViewportData3 = new CameraViewportData();
  public CameraViewportData cameraViewportData4 = new CameraViewportData();

  public static ViewportMatrixCapture getViewportMatrixCapt(MinecraftVersion minecraftVersion) {
    ViewportMatrixCapture viewportMatrixCapt = null;

    try {
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_12_2)) {
        viewportMatrixCapt =
            (ViewportMatrixCapture) Reflector.getObject(ViewportMatrixCapture1_8.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, minecraftVersion, MinecraftVersion.V1_13_2)) {
        viewportMatrixCapt =
            (ViewportMatrixCapture) Reflector.getObject(ViewportMatrixCapture1_13.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, minecraftVersion, MinecraftVersion.V1_14_4)) {
        viewportMatrixCapt =
            (ViewportMatrixCapture) Reflector.getObject(ViewportMatrixCapture1_14.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_15, minecraftVersion, MinecraftVersion.V1_16_5)) {
        viewportMatrixCapt =
            (ViewportMatrixCapture) Reflector.getObject(ViewportMatrixCapture1_15.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V1_19_2)) {
        viewportMatrixCapt =
            (ViewportMatrixCapture) Reflector.getObject(ViewportMatrixCapture1_17.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19_3, minecraftVersion, MinecraftVersion.V26_3)) {
        viewportMatrixCapt =
            (ViewportMatrixCapture) Reflector.getObject(ViewportMatrixCapture1_19_3.class);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(ViewportMatrixCapture.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return viewportMatrixCapt;
  }

  public static synchronized ByteBuffer getByteBuffer(int intValue) {
    return ByteBuffer.allocateDirect(intValue).order(ByteOrder.nativeOrder());
  }

  public static IntBuffer getIntBuffer(int intValue) {
    return getByteBuffer(intValue << 2).asIntBuffer();
  }

  public static FloatBuffer getFloatBuffer(int intValue) {
    return getByteBuffer(intValue << 2).asFloatBuffer();
  }

  public abstract void applyDouble(
      double doubleValue, double doubleValue2, double doubleValue3, double[] doubles);

  public abstract void applyDouble(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double[] doubles,
      float floatValue,
      float floatValue2,
      float floatValue3);

  public abstract void execute();

  public final boolean isActive() {
    return (this.matrixCaptureHelper2.minX > 0.0);
  }
}
