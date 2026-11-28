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
import net.minecraft.obf.MC_CLASS2C;
import net.minecraft.obf.MC_CLASS4C;
import net.minecraft.obf.MC_CLASS7C;
import net.minecraft.obf.MC_CLASSME;
import net.minecraft.obf.MC_CLASSNB;
import net.minecraft.obf.MC_CLASSVD;
import net.minecraft.obf.MC_CLASSYD;
import net.minecraft.obf.MC_CLASSbD;
import net.minecraft.obf.MC_CLASSgD;
import net.minecraft.obf.MC_CLASStC;
import net.minecraft.obf.MC_CLASSvB;
import net.minecraft.obf.MC_CLASSwC;

public final class GlFramebufferPool1_21_5 {
  private static final int INDEX = 40;
  private static final int COUNT = 72;
  private static final Map MAP = new IdentityHashMap();
  private static final Map MAP2 = new IdentityHashMap();
  private static MC_CLASSbD mcbD;
  private static MC_CLASSME mcME;

  private GlFramebufferPool1_21_5() {}

  public static MC_CLASSgD createMcgD(
      MC_CLASSgD builder, MC_CLASSNB vertexFormat, MC_CLASS7C primitiveTopology) {
    return builder.MC_METHODtD(0, vertexFormat).MC_METHODdD(primitiveTopology);
  }

  public static Optional getOptional(int intValue) {
    return Optional.of(MC_CLASSVD.MC_METHODfD(intValue));
  }

  public static Optional getOptional() {
    return Optional.empty();
  }

  public static MC_CLASS4C createMc4C(MC_CLASSNB vertexFormat, ByteBuffer buffer) {
    MC_CLASS4C gpuBuffer = (MC_CLASS4C) MAP.get(vertexFormat);
    MC_CLASS4C mc4C = createMc4C(gpuBuffer, buffer, 40);
    MAP.put(vertexFormat, mc4C);
    return mc4C;
  }

  public static MC_CLASS4C computeMc4C(MC_CLASSNB vertexFormat, ByteBuffer buffer) {
    MC_CLASS4C gpuBuffer = (MC_CLASS4C) MAP2.get(vertexFormat);
    MC_CLASS4C mc4C = createMc4C(gpuBuffer, buffer, 72);
    MAP2.put(vertexFormat, mc4C);
    return mc4C;
  }

  private static MC_CLASS4C createMc4C(MC_CLASS4C mc4C, ByteBuffer buffer, int intValue) {
    MC_CLASStC device = MC_CLASS2C.MC_METHODjB();
    if (mc4C != null && !mc4C.MC_METHOD_E() && mc4C.MC_METHODAF() >= buffer.remaining()) {
      device.MC_METHODkB().MC_METHODBF(mc4C.MC_METHODyB(), buffer);
      return mc4C;
    } else {
      if (mc4C != null && !mc4C.MC_METHOD_E()) {
        mc4C.MC_METHOD9E();
      }

      return device.MC_METHOD8E(UnsafeMemory.directBufferUtil, intValue, buffer);
    }
  }

  public static MC_CLASSvB createMcvB(MC_CLASS7C primitiveTopology, MC_CLASSNB vertexFormat) {
    if (mcME == null) {
      mcME = new MC_CLASSME(786432);
    }

    return new MC_CLASSvB(mcME, primitiveTopology, vertexFormat);
  }

  public static void initialize() {
    setMap(MAP);
    setMap(MAP2);
    if (mcME != null) {
      mcME.MC_METHODCF();
      mcME = null;
    }

    mcbD = null;
  }

  private static void setMap(Map map) {
    Iterator iterator = map.values().iterator();

    while (iterator.hasNext()) {
      MC_CLASS4C item;
      if ((item = (MC_CLASS4C) iterator.next()) != null && !item.MC_METHOD_E()) {
        item.MC_METHOD9E();
      }
    }

    map.clear();
  }

  public static int createInt(Object directStateAccess, Object glTexture, Object glTexture2) {
    return getMcbD()
        .MC_METHODDF(
            (MC_CLASSwC) directStateAccess,
            Collections.singletonList((MC_CLASSYD) glTexture),
            (MC_CLASSYD) glTexture2);
  }

  public static MC_CLASSbD getMcbD() {
    if (mcbD == null) {
      try {
        Object value;
        Method declaredMethod;
        (declaredMethod =
                (value =
                        ClientSessionStateAdapter.memberAccessorBase69.readObject(
                            MC_CLASS2C.MC_METHODjB()))
                    .getClass()
                    .getDeclaredMethod("frameBufferCache"))
            .setAccessible(true);
        mcbD = (MC_CLASSbD) declaredMethod.invoke(value);
      } catch (Throwable exception) {
        ClientLog.applyThrowable(exception);
      }
    }

    return mcbD;
  }
}
