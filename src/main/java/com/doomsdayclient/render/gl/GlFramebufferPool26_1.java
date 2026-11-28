package com.doomsdayclient.render.gl;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.helper.ClientSessionStateAdapter;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Optional;
import net.minecraft.obf.MC_CLASS1G;
import net.minecraft.obf.MC_CLASSGJ;
import net.minecraft.obf.MC_CLASSKF;
import net.minecraft.obf.MC_CLASSMF;
import net.minecraft.obf.MC_CLASSOB;
import net.minecraft.obf.MC_CLASSPF;
import net.minecraft.obf.MC_CLASSaG;
import net.minecraft.obf.MC_CLASSdG;
import net.minecraft.obf.MC_CLASSgG;
import net.minecraft.obf.MC_CLASSuC;
import net.minecraft.obf.MC_CLASSwB;
import net.minecraft.obf.MC_CLASSyC;

public final class GlFramebufferPool26_1 {
  private static final int INDEX = 40;
  private static final int COUNT = 72;
  private static final Map MAP = new IdentityHashMap();
  private static final Map MAP2 = new IdentityHashMap();
  private static MC_CLASSgG mcgG;
  private static MC_CLASSGJ mcGJ;

  private GlFramebufferPool26_1() {}

  public static MC_CLASS1G createMc1G(
      MC_CLASS1G builder, MC_CLASSOB vertexFormat, MC_CLASSPF primitiveTopology) {
    return builder.MC_METHODLP(0, vertexFormat).MC_METHODBN(primitiveTopology);
  }

  public static Optional getOptional(int intValue) {
    return Optional.of(MC_CLASSaG.MC_METHODDN(intValue));
  }

  public static Optional getOptional() {
    return Optional.empty();
  }

  public static MC_CLASSMF createMcMF(MC_CLASSOB vertexFormat, ByteBuffer buffer) {
    MC_CLASSMF gpuBuffer = (MC_CLASSMF) MAP.get(vertexFormat);
    MC_CLASSMF mcMF = createMcMF(gpuBuffer, buffer, 40);
    MAP.put(vertexFormat, mcMF);
    return mcMF;
  }

  public static MC_CLASSMF computeMcMF(MC_CLASSOB vertexFormat, ByteBuffer buffer) {
    MC_CLASSMF gpuBuffer = (MC_CLASSMF) MAP2.get(vertexFormat);
    MC_CLASSMF mcMF = createMcMF(gpuBuffer, buffer, 72);
    MAP2.put(vertexFormat, mcMF);
    return mcMF;
  }

  private static MC_CLASSMF createMcMF(MC_CLASSMF mcMF, ByteBuffer buffer, int intValue) {
    MC_CLASSuC device = MC_CLASSKF.MC_METHODkI();
    if (mcMF != null && !mcMF.MC_METHODFT() && mcMF.MC_METHODGT() >= buffer.remaining()) {
      device.MC_METHODlI().MC_METHODHT(mcMF.MC_METHOD2I(), buffer);
      return mcMF;
    } else {
      if (mcMF != null && !mcMF.MC_METHODFT()) {
        mcMF.MC_METHOD2S();
      }

      return device.MC_METHOD1S(UnsafeMemory.directBufferUtil, intValue, buffer);
    }
  }

  public static MC_CLASSwB createMcwB(MC_CLASSPF primitiveTopology, MC_CLASSOB vertexFormat) {
    if (mcGJ == null) {
      mcGJ = new MC_CLASSGJ(786432);
    }

    return new MC_CLASSwB(mcGJ, primitiveTopology, vertexFormat);
  }

  public static void initialize() {
    setMap(MAP);
    setMap(MAP2);
    if (mcGJ != null) {
      mcGJ.MC_METHODIT();
      mcGJ = null;
    }

    mcgG = null;
  }

  private static void setMap(Map map) {
    Iterator iterator = map.values().iterator();

    while (iterator.hasNext()) {
      MC_CLASSMF item;
      if ((item = (MC_CLASSMF) iterator.next()) != null && !item.MC_METHODFT()) {
        item.MC_METHOD2S();
      }
    }

    map.clear();
  }

  public static int createInt(Object directStateAccess, Object glTexture, Object glTexture2) {
    return getMcgG()
        .MC_METHODJT(
            (MC_CLASSyC) directStateAccess,
            Collections.singletonList((MC_CLASSdG) glTexture),
            (MC_CLASSdG) glTexture2);
  }

  public static MC_CLASSgG getMcgG() {
    if (mcgG == null) {
      try {
        Object value;
        Method declaredMethod;
        (declaredMethod =
                (value =
                        ClientSessionStateAdapter.memberAccessorBase69.readObject(
                            MC_CLASSKF.MC_METHODkI()))
                    .getClass()
                    .getDeclaredMethod("frameBufferCache"))
            .setAccessible(true);
        mcgG = (MC_CLASSgG) declaredMethod.invoke(value);
      } catch (Throwable exception) {
        ClientLog.applyThrowable(exception);
      }
    }

    return mcgG;
  }
}
