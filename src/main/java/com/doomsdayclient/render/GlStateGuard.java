package com.doomsdayclient.render;

import com.doomsdayclient.ClientState;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL14;
import org.lwjgl.opengl.GLCapabilities;

public final class GlStateGuard {
  public static GLCapabilities createGLCapabilities() {
    try {
      return GL.getCapabilities();
    } catch (Throwable exception) {
      return null;
    }
  }

  private static boolean isActive() {
    return (ClientState.focused);
  }

  public static void render(int intValue) {
    if (!isActive()) {
      GL11.glEnable(intValue);
    }
  }

  public static void draw(int intValue) {
    if (!isActive()) {
      GL11.glDisable(intValue);
    }
  }

  public static boolean createBoolean(int intValue) {
    return (!(isActive()) && (GL11.glIsEnabled(intValue)));
  }

  public static void render(int intValue, int intValue2, int intValue3, int intValue4) {
    if (!isActive()) {
      GL11.glViewport(intValue, intValue2, intValue3, intValue4);
    }
  }

  public static void draw(int intValue, int intValue2, int intValue3, int intValue4) {
    if (!isActive()) {
      GL11.glScissor(intValue, intValue2, intValue3, intValue4);
    }
  }

  public static int createInt() {
    return isActive() ? 0 : GL11.glGetError();
  }

  public static void render(float floatValue) {
    if (!isActive()) {
      GL11.glLineWidth(floatValue);
    }
  }

  public static void render() {
    if (!isActive()) {
      GL14.glBlendFuncSeparate(770, 771, 1, 771);
    }
  }

  public static void draw() {
    if (!isActive()) {
      GL11.glColorMask(false, false, false, true);
    }
  }
}
