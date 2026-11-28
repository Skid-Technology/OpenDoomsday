package com.doomsdayclient.render;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.util.collections.FastArrayList;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import org.lwjgl.opengl.GL11;
import org.lwjgl.system.MemoryUtil;

public abstract class TesselatorHelper {
  public static TesselatorHelper tesselatorHelper;
  public static boolean enabled = true;
  private boolean active;
  private boolean visible;
  private boolean initialized;
  private boolean running;
  private boolean loaded;
  private boolean ready;
  private boolean cancelled;
  public boolean dirty;
  public FastArrayList fastArrayList = new FastArrayList();
  public TesselatorBufferBuilder tesselatorBufferBuilder = new TesselatorBufferBuilder();
  private static final ImmediateDrawer IMMEDIATE_DRAWER = ImmediateDrawer.getImmediateDrawer();
  public static boolean focused;
  public static int index;

  public static TesselatorHelper getTesselatorHelper() {
    MinecraftVersion minecraftVersion = MinecraftVersion.minecraftVersion;
    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
      return (TesselatorHelper) Reflector.getObject(TesselatorBackend1_8.class);
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
      return (TesselatorHelper) Reflector.getObject(TesselatorBackend1_13.class);
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
      return (TesselatorHelper) Reflector.getObject(TesselatorBackend1_14.class);
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_17, MinecraftVersion.V1_19_2)) {
      return (TesselatorHelper) Reflector.getObject(TesselatorBackend1_17.class);
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_19_3, MinecraftVersion.V1_21_4)) {
      return (TesselatorHelper) Reflector.getObject(TesselatorBackend1_21_2.class);
    } else if (minecraftVersion.matchesMinecraftVersion(
            MinecraftVersion.V26_2, MinecraftVersion.V26_2)
        && RenderBackend.isActive()) {
      return (TesselatorHelper) Reflector.getObject(TesselatorBackend26_2.class);
    } else if (minecraftVersion.matchesMinecraftVersion(
            MinecraftVersion.V26_3, MinecraftVersion.V26_3)
        && RenderBackend.isActive()) {
      return (TesselatorHelper) Reflector.getObject(TesselatorBackend26_3.class);
    } else {
      return minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_21_5)
          ? (TesselatorHelper) Reflector.getObject(TesselatorBackend1_21_5.class)
          : null;
    }
  }

  public TesselatorHelper() {
    tesselatorHelper = this;
  }

  public static void setInt(int intValue) {
    try {
      if (intValue >= 0) {
        if (ClientState.isActive()) {
          IMMEDIATE_DRAWER.render(GlScissorManager.fromInt(intValue));
          return;
        }

        IMMEDIATE_DRAWER.render(intValue);
        return;
      }
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }

  public final void execute15() {
    if (this.dirty) {
      if (this.active) {
        this.tick();
      } else {
        this.update();
      }

      if (this.visible) {
        this.onUpdate();
      } else {
        this.dispatch();
      }

      if (this.initialized) {
        this.execute8();
      } else {
        this.execute9();
      }

      if (this.running) {
        this.execute10();
      } else {
        this.execute11();
      }

      if (this.loaded) {
        this.execute6();
      } else {
        this.execute7();
      }

      if (this.ready) {
        this.execute2();
      } else {
        this.execute3();
      }

      if (this.cancelled) {
        this.execute12();
        return;
      }

      this.execute14();
    }
  }

  public final void reset6() {
    try {
      if (!focused) {
        if (ClientState.cancelled && this.dirty) {
          this.active = true;
          this.visible = true;
          this.initialized = true;
          this.ready = false;
          return;
        }

        this.active = GlStateGuard.createBoolean(3042);
        this.visible = GlStateGuard.createBoolean(2929);
        this.initialized = GlStateGuard.createBoolean(2884);
        this.ready = GlStateGuard.createBoolean(3089);
        if (!this.isActive()) {
          this.running = GlStateGuard.createBoolean(3008);
          this.loaded = GlStateGuard.createBoolean(3553);
          this.cancelled = GlStateGuard.createBoolean(2896);
          return;
        }
      }
    } catch (Throwable exception) {
      focused = true;
      ClientLog.applyThrowable(exception);
    }
  }

  public void execute16() {
    if (this.fastArrayList.getIndex() == 0) {
      this.tesselatorBufferBuilder.setTesselatorHelper(this);
      this.fastArrayList.matchesObject(this.tesselatorBufferBuilder);
    } else {
      this.fastArrayList.matchesObject(new TesselatorBufferBuilder(this));
    }
  }

  public void execute17() {
    TesselatorBufferBuilder tesselatorBufferBuilder2;
    if ((tesselatorBufferBuilder2 =
            (TesselatorBufferBuilder)
                this.fastArrayList.findObject(this.fastArrayList.getIndex() - 1))
        .enabled) {
      this.reset11();
    } else {
      this.reset12();
    }

    if (tesselatorBufferBuilder2.active) {
      this.reset9();
    } else {
      this.reset10();
    }

    if (tesselatorBufferBuilder2.visible) {
      this.reset7();
    } else {
      this.reset8();
    }

    if (tesselatorBufferBuilder2.initialized) {
      this.reset4();
    } else {
      this.reset5();
    }

    if (tesselatorBufferBuilder2.running) {
      this.reset2();
    } else {
      this.reset3();
    }

    if (tesselatorBufferBuilder2.loaded) {
      this.reset13();
    } else {
      this.reset14();
    }

    if (tesselatorBufferBuilder2.ready) {
      this.reset15();
    } else {
      this.reset16();
    }
  }

  public void reset2() {
    if (!this.loaded) {
      this.loaded = true;
      if (this.dirty) {
        this.execute6();
        return;
      }

      GlStateGuard.render(3553);
    }
  }

  public void reset3() {
    if (this.loaded) {
      this.loaded = false;
      if (this.dirty) {
        this.execute7();
        return;
      }

      GlStateGuard.draw(3553);
    }
  }

  public final void reset7() {
    if (!this.initialized) {
      this.initialized = true;
      if (this.dirty) {
        this.execute8();
        return;
      }

      GlStateGuard.render(2884);
    }
  }

  public final void reset8() {
    if (this.initialized) {
      this.initialized = false;
      if (this.dirty) {
        this.execute9();
        return;
      }

      GlStateGuard.draw(2884);
    }
  }

  public void reset4() {
    if (!this.running) {
      this.running = true;
      if (this.dirty) {
        this.execute10();
        return;
      }

      GlStateGuard.render(3008);
    }
  }

  public void reset5() {
    if (this.running) {
      this.running = false;
      if (this.dirty) {
        this.execute11();
        return;
      }

      GlStateGuard.draw(3008);
    }
  }

  public final void reset9() {
    if (!this.visible) {
      this.visible = true;
      if (this.dirty) {
        this.onUpdate();
        return;
      }

      GlStateGuard.render(2929);
    }
  }

  public final void reset10() {
    if (this.visible) {
      this.visible = false;
      if (this.dirty) {
        this.dispatch();
        return;
      }

      GlStateGuard.draw(2929);
    }
  }

  public final void reset11() {
    if (!this.active) {
      this.active = true;
      if (this.dirty) {
        this.tick();
        return;
      }

      GlStateGuard.render(3042);
    }
  }

  public final void reset12() {
    if (this.active) {
      this.active = false;
      if (this.dirty) {
        this.update();
        return;
      }

      GlStateGuard.draw(3042);
    }
  }

  public void reset13() {
    if (!this.ready) {
      this.ready = true;
      if (this.dirty) {
        this.execute2();
        return;
      }

      GlStateGuard.render(3089);
    }
  }

  public void reset14() {
    if (this.ready) {
      this.ready = false;
      if (this.dirty) {
        this.execute3();
        return;
      }

      GlStateGuard.draw(3089);
    }
  }

  public void bind() {
    if (this.dirty) {
      this.execute13();
    } else {
      GL11.glShadeModel(7425);
    }
  }

  public void reset15() {
    if (!this.cancelled) {
      this.cancelled = true;
      if (this.dirty) {
        this.execute12();
        return;
      }

      GlStateGuard.render(2896);
    }
  }

  public void render(float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    if (this.dirty) {
      this.updateFloat(floatValue, floatValue2, floatValue3, floatValue4);
    } else {
      GL11.glColor4f(floatValue, floatValue2, floatValue3, floatValue4);
    }
  }

  public void reset16() {
    if (this.cancelled) {
      this.cancelled = false;
      if (this.dirty) {
        this.execute14();
        return;
      }

      GlStateGuard.draw(2896);
    }
  }

  public void applyInt(int intValue, int intValue2, int intValue3, int intValue4) {
    GlStateGuard.draw(intValue, intValue2, intValue3, intValue4);
  }

  public final void render(float floatValue, float floatValue2, float floatValue3) {
    if (this.dirty) {
      this.applyFloat(floatValue, floatValue2, floatValue3);
    } else {
      GL11.glScalef(floatValue, floatValue2, floatValue3);
    }
  }

  public final void draw(float floatValue, float floatValue2, float floatValue3) {
    if (this.dirty) {
      this.updateFloat(floatValue, floatValue2, floatValue3);
    } else {
      GL11.glTranslatef(floatValue, floatValue2, floatValue3);
    }
  }

  public final void render(float floatValue) {
    if (this.dirty) {
      this.applyFloat(floatValue);
    } else {
      GL11.glRotatef(floatValue, -1.0F, 0.0F, 0.0F);
    }
  }

  public final void draw(float floatValue) {
    if (this.dirty) {
      this.setFloat(floatValue);
    } else {
      GL11.glRotatef(floatValue, 1.0F, 0.0F, 0.0F);
    }
  }

  public final void bind(float floatValue) {
    if (this.dirty) {
      this.writeFloat(floatValue);
    } else {
      GL11.glRotatef(floatValue, 0.0F, -1.0F, 0.0F);
    }
  }

  public final void applyRenderState(float floatValue) {
    if (this.dirty) {
      this.onFloat(floatValue);
    } else {
      GL11.glRotatef(floatValue, 0.0F, 1.0F, 0.0F);
    }
  }

  public final void render2(float floatValue) {
    if (this.dirty) {
      this.setFloat2(floatValue);
    } else {
      GL11.glRotatef(floatValue, 0.0F, 0.0F, -1.0F);
    }
  }

  public final void render3(float floatValue) {
    if (this.dirty) {
      this.updateFloat(floatValue);
    } else {
      GL11.glRotatef(floatValue, 0.0F, 0.0F, 1.0F);
    }
  }

  public void draw(float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    if (this.dirty) {
      this.applyFloat(floatValue, floatValue2, floatValue3, floatValue4);
    } else {
      GL11.glRotatef(floatValue, floatValue2, floatValue3, floatValue4);
    }
  }

  public final void applyRenderState() {
    if (this.dirty) {
      this.clearState();
    } else {
      GL11.glPushMatrix();
    }
  }

  public final void render2() {
    if (this.dirty) {
      this.refresh();
    } else {
      GL11.glPopMatrix();
    }
  }

  public void render3() {
    if (this.dirty) {
      this.execute4();
    } else {
      GL11.glMatrixMode(5888);
      GL11.glLoadIdentity();
    }
  }

  public abstract void execute4();

  public void execute5() {}

  public abstract void refresh();

  public abstract void clearState();

  public abstract void applyFloat(float floatValue, float floatValue2, float floatValue3);

  public abstract void updateFloat(float floatValue, float floatValue2, float floatValue3);

  public abstract void applyFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4);

  public abstract void execute6();

  public abstract void execute7();

  public abstract void execute8();

  public abstract void execute9();

  public abstract void execute10();

  public abstract void execute11();

  public abstract void tick();

  public abstract void update();

  public abstract void onUpdate();

  public abstract void dispatch();

  public abstract void execute2();

  public abstract void execute3();

  public abstract void execute12();

  public abstract void execute13();

  public abstract void updateFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4);

  public abstract void execute14();

  public abstract void setFloat(float floatValue);

  public abstract void applyFloat(float floatValue);

  public abstract void onFloat(float floatValue);

  public abstract void writeFloat(float floatValue);

  public abstract void updateFloat(float floatValue);

  public abstract void setFloat2(float float2);

  public boolean isActive() {
    return false;
  }

  public abstract void execute();

  public void render(int intValue, int intValue2) {
    GL11.glMatrixMode(5889);
    GL11.glPushMatrix();
    GL11.glLoadIdentity();
    GL11.glOrtho(0.0, intValue, intValue2, 0.0, 1000.0, 3000.0);
    GL11.glMatrixMode(5888);
    GL11.glPushMatrix();
    GL11.glLoadIdentity();
    GL11.glTranslatef(0.0F, 0.0F, -2000.0F);
    GlStateGuard.render(0, 0, intValue, intValue2);
  }

  public void render() {
    GL11.glMatrixMode(5888);
    GL11.glLoadIdentity();
    GL11.glTranslatef(0.0F, 0.0F, -2000.0F);
  }

  public void draw() {
    GL11.glMatrixMode(5889);
    GL11.glPopMatrix();
    GL11.glMatrixMode(5888);
    GL11.glPopMatrix();
  }

  public static void initialize() {
    GL11.glPushMatrix();
  }

  public static void resetState() {
    GL11.glPopMatrix();
  }

  public static void render(int intValue) {
    GL11.glMatrixMode(intValue);
  }

  public static void cleanup() {
    GL11.glLoadIdentity();
  }

  public static void updateInt(int intValue, int intValue2, int intValue3, int intValue4) {
    GlStateGuard.render(intValue, intValue2, intValue3, intValue4);
  }

  public static void draw(int intValue) {
    GL11.glBegin(intValue);
  }

  public static void render4() {
    GL11.glEnd();
  }

  public static void render(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5,
      double doubleValue6) {
    GL11.glOrtho(doubleValue, doubleValue2, doubleValue3, doubleValue4, doubleValue5, doubleValue6);
  }

  public static void render(FloatBuffer buffer) {
    GL11.glLoadMatrixf(buffer);
  }

  public static void applyInt(int intValue) {
    GlStateGuard.render(intValue);
  }

  public static void bind(float floatValue, float floatValue2, float floatValue3) {
    GL11.glTranslatef(floatValue, floatValue2, floatValue3);
  }

  public static void bind(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    GL11.glRotatef(floatValue, floatValue2, floatValue3, floatValue4);
  }

  public static void render(int intValue, float[] floats) {
    GL11.glGetFloatv(intValue, floats);
  }

  public static int getInt() {
    return GlStateGuard.createInt();
  }

  public static void applyRenderState(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    GL11.glColor4f(floatValue, floatValue2, floatValue3, floatValue4);
  }

  public static void render(float floatValue, float floatValue2) {
    GL11.glVertex2f(floatValue, floatValue2);
  }

  public static void draw(float floatValue, float floatValue2) {
    GL11.glTexCoord2f(floatValue, floatValue2);
  }

  public static ImmediateDrawer getIMMEDIATE_DRAWER() {
    return IMMEDIATE_DRAWER;
  }

  public static void applyInt(int intValue, int intValue2) {
    if (ClientState.isActive()) {
      IMMEDIATE_DRAWER.render(intValue, intValue2);
      GlScissorManager.updateInt(intValue, intValue2);
    } else {
      IMMEDIATE_DRAWER.render(intValue, intValue2);
    }
  }

  public static void applyInt(int intValue, int intValue2, int intValue3) {
    if (ClientState.isActive()) {
      IMMEDIATE_DRAWER.render(intValue, intValue2, intValue3);
      GlScissorManager.updateInt(intValue, intValue2, intValue3);
    } else {
      IMMEDIATE_DRAWER.render(intValue, intValue2, intValue3);
    }
  }

  public static void applyInt(
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4,
      int intValue5,
      int intValue6,
      int intValue7,
      int intValue8,
      ByteBuffer buffer) {
    if (ClientState.isActive()) {
      IMMEDIATE_DRAWER.render(
          intValue, intValue2, intValue3, intValue4, intValue5, intValue6, intValue7, intValue8,
          buffer);
      GlScissorManager.updateInt(intValue, intValue2, intValue3, intValue4, intValue5);
    } else {
      IMMEDIATE_DRAWER.render(
          intValue, intValue2, intValue3, intValue4, intValue5, intValue6, intValue7, intValue8,
          buffer);
    }
  }

  public static void updateInt(
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4,
      int intValue5,
      int intValue6,
      int intValue7,
      int intValue8,
      ByteBuffer buffer) {
    if (ClientState.isActive()) {
      long longValue = buffer == null ? 0L : MemoryUtil.memAddress(buffer);
      IMMEDIATE_DRAWER.draw(
          intValue, intValue2, intValue3, intValue4, intValue5, intValue6, intValue7, intValue8,
          buffer);
      GlScissorManager.updateInt(intValue, intValue2, longValue);
    } else {
      IMMEDIATE_DRAWER.draw(
          intValue, intValue2, intValue3, intValue4, intValue5, intValue6, intValue7, intValue8,
          buffer);
    }
  }

  public static void applyInt(
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4,
      int intValue5,
      int intValue6,
      int intValue7,
      int intValue8,
      IntBuffer buffer) {
    if (ClientState.isActive()) {
      long longValue = buffer == null ? 0L : MemoryUtil.memAddress(buffer);
      IMMEDIATE_DRAWER.render(
          intValue, intValue2, intValue3, intValue4, intValue5, intValue6, intValue7, intValue8,
          buffer);
      GlScissorManager.updateInt(intValue, intValue2, longValue);
    } else {
      IMMEDIATE_DRAWER.render(
          intValue, intValue2, intValue3, intValue4, intValue5, intValue6, intValue7, intValue8,
          buffer);
    }
  }

  public static void applyInt(
      int intValue, int intValue2, int intValue3, int intValue4, ByteBuffer buffer) {
    ClientState.isActive();
    IMMEDIATE_DRAWER.render(intValue, intValue2, intValue3, intValue4, buffer);
  }

  public static int[] getIntArray(int intValue) {
    int[] intArray;
    if ((intArray = IMMEDIATE_DRAWER.getIntArray(intValue)) == null && ClientState.isActive()) {
      intArray = GlScissorManager.findIntArray(intValue);
    }

    return intArray;
  }

  public static int readInt() {
    ClientState.isActive();
    return IMMEDIATE_DRAWER.createInt();
  }

  public static void onInt(int intValue) {
    if (ClientState.isActive()) {
      if ((intValue = GlScissorManager.parseInt(intValue)) >= 0) {
        IMMEDIATE_DRAWER.draw(intValue);
      }
    } else {
      IMMEDIATE_DRAWER.draw(intValue);
    }
  }

  public static int buildInt() {
    if (index == 0) {
      int index2 = readInt();
      applyInt(3553, 33085, 0);
      applyInt(3553, 33082, 0);
      applyInt(3553, 33083, 0);
      setInt(index2);
      applyInt(3553, 10242, 10497);
      applyInt(3553, 10243, 10497);
      applyInt(3553, 10241, 9728);
      applyInt(3553, 10240, 9728);
      applyInt(3553, 0, 6408, 1, 1, 0, 6408, 5121, (ByteBuffer) null);
      index = index2;
    }

    return index;
  }

  public static void initialize2() {
    if (index != 0) {
      onInt(index);
      index = 0;
    }
  }

  public static boolean matchesTesselatorHelper(TesselatorHelper tesselatorHelper2) {
    return tesselatorHelper2.active;
  }

  public static boolean supportsTesselatorHelper(TesselatorHelper tesselatorHelper2) {
    return tesselatorHelper2.visible;
  }

  public static boolean containsTesselatorHelper(TesselatorHelper tesselatorHelper2) {
    return tesselatorHelper2.initialized;
  }

  public static boolean checkTesselatorHelper(TesselatorHelper tesselatorHelper2) {
    return tesselatorHelper2.ready;
  }

  public static boolean isValidTesselatorHelper(TesselatorHelper tesselatorHelper2) {
    return tesselatorHelper2.running;
  }

  public static boolean matchesTesselatorHelper2(TesselatorHelper tesselatorHelper2) {
    return tesselatorHelper2.loaded;
  }

  public static boolean matchesTesselatorHelper3(TesselatorHelper tesselatorHelper2) {
    return tesselatorHelper2.cancelled;
  }
}
