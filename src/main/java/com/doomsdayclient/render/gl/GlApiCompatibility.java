package com.doomsdayclient.render.gl;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import org.lwjgl.opengl.GL11;

/** Buffer entry points whose names changed between LWJGL 2 and LWJGL 3. */
public final class GlApiCompatibility {
  private static final MethodHandle LOAD_MATRIX =
      resolve("glLoadMatrixf", "glLoadMatrix", FloatBuffer.class);
  private static final MethodHandle GET_FLOAT =
      resolve("glGetFloatv", "glGetFloat", int.class, FloatBuffer.class);
  private static final MethodHandle GET_INTEGER =
      resolve("glGetIntegerv", "glGetInteger", int.class, IntBuffer.class);

  private GlApiCompatibility() {}

  private static MethodHandle resolve(
      String modernName, String legacyName, Class<?>... parameters) {
    MethodType signature = MethodType.methodType(void.class, parameters);
    try {
      return MethodHandles.publicLookup().findStatic(GL11.class, modernName, signature);
    } catch (NoSuchMethodException | IllegalAccessException modernFailure) {
      try {
        return MethodHandles.publicLookup().findStatic(GL11.class, legacyName, signature);
      } catch (NoSuchMethodException | IllegalAccessException legacyFailure) {
        legacyFailure.addSuppressed(modernFailure);
        throw new ExceptionInInitializerError(legacyFailure);
      }
    }
  }

  public static void loadMatrix(FloatBuffer matrix) {
    try {
      LOAD_MATRIX.invokeExact(matrix);
    } catch (RuntimeException | Error failure) {
      throw failure;
    } catch (Throwable failure) {
      throw new IllegalStateException("Cannot load the OpenGL matrix", failure);
    }
  }

  public static void getFloat(int parameter, FloatBuffer values) {
    try {
      GET_FLOAT.invokeExact(parameter, values);
    } catch (RuntimeException | Error failure) {
      throw failure;
    } catch (Throwable failure) {
      throw new IllegalStateException("Cannot read OpenGL float state", failure);
    }
  }

  public static void getInteger(int parameter, IntBuffer values) {
    try {
      GET_INTEGER.invokeExact(parameter, values);
    } catch (RuntimeException | Error failure) {
      throw failure;
    } catch (Throwable failure) {
      throw new IllegalStateException("Cannot read OpenGL integer state", failure);
    }
  }
}
