package com.doomsdayclient.render.pipeline;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.event.listener.PreTickListener;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.render.RenderBackend;
import com.doomsdayclient.render.mesh.VertexBufferRenderer;

public abstract class DrawContextHelper {
  private static final DrawContextHelper DRAW_CONTEXT_HELPER = getDrawContextHelper();
  private static volatile Thread thread;

  private static final DrawContextHelper getDrawContextHelper() {
    DrawContextHelper drawContextHelper = null;
    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_17, MinecraftVersion.V1_19_2)) {
      drawContextHelper = (DrawContextHelper) Reflector.getObject(DrawContext1_20.class);
    }

    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_19_3, MinecraftVersion.V1_21_1)) {
      drawContextHelper = (DrawContextHelper) Reflector.getObject(DrawContext1_20_5.class);
    }

    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_21_2, MinecraftVersion.V1_21_3)) {
      drawContextHelper = (DrawContextHelper) Reflector.getObject(DrawContext1_21_2.class);
    }

    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_21_4, MinecraftVersion.V1_21_4)) {
      drawContextHelper = (DrawContextHelper) Reflector.getObject(DrawContext1_21_4.class);
    }

    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_21_5, MinecraftVersion.V1_21_5)) {
      drawContextHelper = (DrawContextHelper) Reflector.getObject(DrawContext1_21_5.class);
    }

    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_21_6, MinecraftVersion.V1_21_8)) {
      drawContextHelper = (DrawContextHelper) Reflector.getObject(DrawContext1_21_6.class);
    }

    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_21_9, MinecraftVersion.V1_21_10)) {
      drawContextHelper = (DrawContextHelper) Reflector.getObject(DrawContext1_21_9.class);
    }

    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_21_11, MinecraftVersion.V1_21_11)) {
      drawContextHelper = (DrawContextHelper) Reflector.getObject(DrawContext1_21_11.class);
    }

    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V26_1, MinecraftVersion.V26_1_2)) {
      drawContextHelper = (DrawContextHelper) Reflector.getObject(DrawContext26_1.class);
    }

    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V26_2, MinecraftVersion.V26_2)) {
      if (RenderBackend.isActive()) {
        drawContextHelper = (DrawContextHelper) Reflector.getObject(DrawContextSampler26_2.class);
      } else {
        drawContextHelper = (DrawContextHelper) Reflector.getObject(DrawContext26_2.class);
      }
    }

    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V26_3, MinecraftVersion.V26_3)) {
      if (RenderBackend.isActive()) {
        drawContextHelper = (DrawContextHelper) Reflector.getObject(DrawContextSampler26_3.class);
      } else {
        drawContextHelper = (DrawContextHelper) Reflector.getObject(DrawContext26_3.class);
      }
    }

    PreTickListener.drawContextHelper = drawContextHelper;
    return drawContextHelper;
  }

  public static final void updateObject(Object value, Object value2, Object value3) {
    DRAW_CONTEXT_HELPER.applyObject(value, value2, value3);
  }

  public void applyObject(Object value, Object value2, Object value3) {}

  public static final void updateObject(Object value) {
    DRAW_CONTEXT_HELPER.onObject(value);
  }

  public void onObject(Object value) {}

  public static final Object computeObject(
      Object value, Object value2, Object value3, Object value4) {
    return DRAW_CONTEXT_HELPER.createObject(value, value2, value3, value4);
  }

  public abstract Object createObject(Object value, Object value2, Object value3, Object value4);

  public static final void initialize() {
    DRAW_CONTEXT_HELPER.execute8();
  }

  public void execute8() {}

  public static final void writeInt(int intValue) {
    DRAW_CONTEXT_HELPER.onInt(intValue);
  }

  public static final void resetState() {
    DRAW_CONTEXT_HELPER.refresh();
  }

  public static final void cleanup() {
    DRAW_CONTEXT_HELPER.update();
    setThread(Thread.currentThread());
  }

  public static final void initialize2() {
    DRAW_CONTEXT_HELPER.clearState();
  }

  public static final void updateInt(int intValue, int intValue2) {
    DRAW_CONTEXT_HELPER.applyInt(intValue, intValue2);
  }

  public static final void updateObject(Object value, String text, int intValue) {
    DRAW_CONTEXT_HELPER.applyObject(value, text, intValue);
  }

  public static final Object buildObject() {
    return DRAW_CONTEXT_HELPER.getObject();
  }

  public abstract Object getObject();

  public static final void updateString(String text, int intValue) {
    DRAW_CONTEXT_HELPER.applyString(text, intValue);
  }

  public static final void updateInt(int intValue) {
    DRAW_CONTEXT_HELPER.setInt(intValue);
  }

  public static final void setInt2(int int2) {
    DRAW_CONTEXT_HELPER.applyInt(int2);
  }

  public static final void initialize3() {
    DRAW_CONTEXT_HELPER.dispatch();
  }

  public static final void initialize4() {
    DRAW_CONTEXT_HELPER.execute2();
  }

  public static final void initialize5() {
    DRAW_CONTEXT_HELPER.execute3();
  }

  public static final void initialize6() {
    DRAW_CONTEXT_HELPER.execute4();
  }

  public static final void applyDeferredRenderTask(
      DeferredRenderTaskQueue deferredRenderTaskQueue) {
    DRAW_CONTEXT_HELPER.setDeferredRenderTask(deferredRenderTaskQueue);
  }

  public static void setThread(Thread thread2) {
    thread = thread2;
  }

  public static boolean isReady() {
    if (DRAW_CONTEXT_HELPER == null) {
      Thread thread2 = thread;
      return !(thread != null && thread2 != Thread.currentThread());
    } else {
      return DRAW_CONTEXT_HELPER.isValid();
    }
  }

  public abstract void setDeferredRenderTask(DeferredRenderTaskQueue deferredRenderTask);

  public static void initialize7() {
    DRAW_CONTEXT_HELPER.tick();
  }

  public static void initialize8() {
    DRAW_CONTEXT_HELPER.onUpdate();
  }

  public static void writeInt(int intValue, int intValue2, int intValue3, int intValue4) {
    DRAW_CONTEXT_HELPER.applyInt(intValue, intValue2, intValue3, intValue4);
  }

  public static final void initialize9() {
    DRAW_CONTEXT_HELPER.execute();
  }

  public static final void updateBoolean(
      boolean flag, boolean flag2, boolean flag3, boolean flag4) {
    DRAW_CONTEXT_HELPER.applyBoolean(flag, flag2, flag3, flag4);
  }

  public static final void setObject2(Object object2) {
    DRAW_CONTEXT_HELPER.setObject(object2);
  }

  public static final void updateObject(Object value, float floatValue) {
    DRAW_CONTEXT_HELPER.applyObject(value, floatValue);
  }

  public static final void writeFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6) {
    DRAW_CONTEXT_HELPER.applyFloat(
        floatValue, floatValue2, floatValue3, floatValue4, floatValue5, floatValue6);
  }

  public static final Object computeObject(int intValue, int intValue2) {
    return DRAW_CONTEXT_HELPER.createObject(intValue, intValue2);
  }

  public static final void setObject3(Object object3) {
    DRAW_CONTEXT_HELPER.applyObject(object3);
  }

  public static final void initialize10() {
    DRAW_CONTEXT_HELPER.execute7();
  }

  public static final void processFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6) {
    DRAW_CONTEXT_HELPER.updateFloat(
        floatValue, floatValue2, floatValue3, floatValue4, floatValue5, floatValue6);
  }

  public static final boolean isSupported() {
    return DRAW_CONTEXT_HELPER.isActive();
  }

  public static final int getInt3() {
    return DRAW_CONTEXT_HELPER.readInt();
  }

  public static final int getInt4() {
    return DRAW_CONTEXT_HELPER.buildInt();
  }

  public static final int getInt5() {
    return DRAW_CONTEXT_HELPER.computeInt();
  }

  public static final int getInt6() {
    return DRAW_CONTEXT_HELPER.getInt2();
  }

  public static final void processInt(int intValue, int intValue2, int intValue3, int intValue4) {
    DRAW_CONTEXT_HELPER.updateInt(intValue, intValue2, intValue3, intValue4);
  }

  public static final void initialize11() {
    DRAW_CONTEXT_HELPER.execute6();
  }

  public static void updateObject(Object value, Object value2) {
    DRAW_CONTEXT_HELPER.applyObject(value, value2);
  }

  public abstract void applyObject(Object value, Object value2);

  public abstract void execute6();

  public abstract void updateInt(int intValue, int intValue2, int intValue3, int intValue4);

  public abstract int readInt();

  public abstract int buildInt();

  public abstract int computeInt();

  public abstract int getInt2();

  public abstract boolean isActive();

  public abstract void applyFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6);

  public abstract Object createObject(int intValue, int intValue2);

  public abstract void execute7();

  public abstract void updateFloat(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6);

  public abstract void applyObject(Object value, float floatValue);

  public abstract void setObject(Object object);

  public abstract void applyObject(Object value);

  public abstract void applyBoolean(boolean flag, boolean flag2, boolean flag3, boolean flag4);

  public abstract boolean isValid();

  public abstract void execute();

  public abstract void applyInt(int intValue, int intValue2, int intValue3, int intValue4);

  public abstract void tick();

  public abstract void onUpdate();

  public abstract void dispatch();

  public abstract void execute2();

  public abstract void execute3();

  public abstract void execute4();

  public abstract void refresh();

  public abstract void clearState();

  public abstract void applyInt(int intValue, int intValue2);

  public abstract void setInt(int intValue);

  public abstract void applyInt(int intValue, boolean flag);

  public abstract void applyObject(Object value, String text, int intValue);

  public abstract void applyString(String text, int intValue);

  public abstract void applyInt(int intValue);

  public abstract void onInt(int intValue);

  public static final int getInt7() {
    return DRAW_CONTEXT_HELPER.createInt();
  }

  public abstract int createInt();

  public abstract void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4);

  public abstract float[] getFloats();

  public abstract void update();

  public static final Object createObject() {
    return DRAW_CONTEXT_HELPER.readObject();
  }

  public static final void setObject4(Object object4) {
    DRAW_CONTEXT_HELPER.writeObject(object4);
  }

  public static final float[] getFloatArray() {
    return DRAW_CONTEXT_HELPER.getFloats();
  }

  public static final void updateFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    DRAW_CONTEXT_HELPER.applyFloat(floatValue, floatValue2, floatValue3, floatValue4);
  }

  public abstract Object readObject();

  public abstract void writeObject(Object value);

  public static void initialize12() {
    if (DRAW_CONTEXT_HELPER != null) {
      DRAW_CONTEXT_HELPER.execute5();
    }
  }

  public static Object computeObject(
      float floatValue, float floatValue2, float floatValue3, float floatValue4, boolean flag) {
    return DRAW_CONTEXT_HELPER.createObject(
        floatValue, floatValue2, floatValue3, floatValue4, flag);
  }

  public abstract Object createObject(
      float floatValue, float floatValue2, float floatValue3, float floatValue4, boolean flag);

  public static int getInt8() {
    return DRAW_CONTEXT_HELPER.getInt();
  }

  public abstract int getInt();

  public void execute5() {}

  public static void updateObject(Object value, int intValue) {
    DRAW_CONTEXT_HELPER.applyObject(value, intValue);
  }

  public abstract void applyObject(Object value, int intValue);

  public static void updateObject(Object value, int intValue, Object value2, double doubleValue) {
    DRAW_CONTEXT_HELPER.applyObject(value, intValue, value2, doubleValue);
  }

  public abstract void applyObject(Object value, int intValue, Object value2, double doubleValue);

  public static Object computeObject(
      String text,
      int intValue,
      Object value,
      int intValue2,
      int intValue3,
      int intValue4,
      int intValue5) {
    return DRAW_CONTEXT_HELPER.createObject(
        text, intValue, value, intValue2, intValue3, intValue4, intValue5);
  }

  public abstract Object createObject(
      String text,
      int intValue,
      Object value,
      int intValue2,
      int intValue3,
      int intValue4,
      int intValue5);

  public static Object findObject(Object value) {
    return DRAW_CONTEXT_HELPER.getObject(value);
  }

  public static void updateVertexBufferRender(
      VertexBufferRenderer vertexBufferRenderer, Object value, Object value2) {
    DRAW_CONTEXT_HELPER.applyVertexBufferRender(vertexBufferRenderer, value, value2);
  }

  public abstract void applyVertexBufferRender(
      VertexBufferRenderer vertexBufferRenderer, Object value, Object value2);

  public abstract Object getObject(Object value);
}
