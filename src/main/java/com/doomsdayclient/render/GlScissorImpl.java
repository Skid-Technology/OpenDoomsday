package com.doomsdayclient.render;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.collections.FastHashMap;
import com.doomsdayclient.util.io.VarIntCodec;
import org.lwjgl.system.MemoryUtil;

public final class GlScissorImpl extends GlScissorManager {
  private static final Object OBJECT = new Object();
  private static final FastHashMap FAST_HASH_MAP = new FastHashMap();
  private static final FastArrayList FAST_ARRAY_LIST = new FastArrayList();
  private static final VarIntCodec VAR_INT_CODEC = new VarIntCodec();
  private static final GlScissorResetAction GL_SCISSOR_RESET_ACTION = new GlScissorResetAction();
  private static int index;

  static {
    new GlScissorResetAction();
    int[] intValues = new int[16];
    intValues = new int[16];
    MemoryUtil.memCalloc(4);
    new GlScissorPopAction();
  }

  @Override
  public final int getInt(int index2) {
    synchronized (OBJECT) {
      index = index2;
      GlScissorFrame glScissorFrame;
      if ((glScissorFrame = getGlScissorFrame(index2)) == null) {
        return index2;
      } else {
        setGlScissorFrame(glScissorFrame);
        return glScissorFrame.count;
      }
    }
  }

  @Override
  public final void applyInt(int selector, int index2) {
    synchronized (OBJECT) {
      GlScissorResetAction glScissorResetAction = GL_SCISSOR_RESET_ACTION;
      switch (selector) {
        case 3314:
          glScissorResetAction.index = index2;
          break;
        case 3315:
          glScissorResetAction.size = index2;
          break;
        case 3316:
          glScissorResetAction.count = index2;
          break;
        case 3317:
          glScissorResetAction.length = index2;
      }
    }
  }

  @Override
  public final void applyInt(int target, int parameter, int value) {
    if (target != 3553) {
      return;
    }
    synchronized (OBJECT) {
      GlScissorFrame frame = findGlScissorFrame(index);
      if (frame == null) {
        return;
      }
      for (int parameterIndex = 0; parameterIndex < frame.width; parameterIndex++) {
        if (frame.ints[parameterIndex] == parameter) {
          frame.ints2[parameterIndex] = value;
          frame.visible = true;
          return;
        }
      }
      frame.ints = createIntArray(frame.ints, frame.width, parameter);
      frame.ints2 = createIntArray(frame.ints2, frame.width, value);
      frame.width++;
      frame.visible = true;
    }
  }

  @Override
  public final void applyInt(int intValue, int intValue2, int delay, int ticks, int color) {
    if (intValue == 3553 && intValue2 == 0) {
      synchronized (OBJECT) {
        GlScissorFrame glScissorFrame;
        if ((glScissorFrame = findGlScissorFrame(index)) != null) {
          glScissorFrame.enabled = true;
          glScissorFrame.delay = delay;
          glScissorFrame.ticks = ticks;
          glScissorFrame.color = color;
        }
      }
    }
  }

  @Override
  public final void applyInt(int intValue, int intValue2, long longValue) {
    if (intValue == 3553 && intValue2 == 0 && longValue != 0L) {
      synchronized (OBJECT) {
        GlScissorFrame glScissorFrame;
        if ((glScissorFrame = findGlScissorFrame(index)) != null) {
          glScissorFrame.enabled = true;
        }
      }
    }
  }

  @Override
  public final int findInt(int intValue) {
    synchronized (OBJECT) {
      GlScissorFrame glScissorFrame;
      if ((glScissorFrame = parseGlScissorFrame(intValue)) == null) {
        return intValue;
      } else {
        glScissorFrame.glScissorPushAction.execute();
        glScissorFrame.glScissorPushAction2.execute();
        return glScissorFrame.count != 0 ? glScissorFrame.count : -1;
      }
    }
  }

  @Override
  public final void execute() {
    synchronized (OBJECT) {
      for (int index2 = FAST_ARRAY_LIST.getIndex() - 1; index2 >= 0; index2 += -1) {
        GlScissorFrame glScissorFrame;
        if (!(glScissorFrame = (GlScissorFrame) FAST_ARRAY_LIST.getObject(index2)).enabled) {
          parseGlScissorFrame(glScissorFrame.index);
          glScissorFrame.glScissorPushAction.execute();
          glScissorFrame.glScissorPushAction2.execute();
        }
      }
    }
  }

  @Override
  public final void tick() {
    synchronized (OBJECT) {
      DoomsDay.getLong();
      int index2 = 0;

      for (int index3 = 0; index3 < FAST_ARRAY_LIST.getIndex(); index3++) {
        GlScissorFrame glScissorFrame;
        if (!(glScissorFrame = (GlScissorFrame) FAST_ARRAY_LIST.getObject(index3))
            .glScissorPushAction2.isActive()) {
          setGlScissorFrame(glScissorFrame);
          index2 = 1;
        }
      }

      if (index2 != 0) {
        ImmediateDrawer immediateDrawer = TesselatorHelper.getIMMEDIATE_DRAWER();
        index2 = index;
        GlScissorFrame glScissorFrame2;
        immediateDrawer.render(
            (glScissorFrame2 = getGlScissorFrame(index)) == null ? index2 : glScissorFrame2.count);
      }
    }
  }

  @Override
  public final int[] getIntArray(int intValue) {
    synchronized (OBJECT) {
      GlScissorFrame glScissorFrame;
      return (glScissorFrame = getGlScissorFrame(intValue)) != null
              && glScissorFrame.ticks > 0
              && glScissorFrame.color > 0
          ? new int[] {glScissorFrame.ticks, glScissorFrame.color}
          : null;
    }
  }

  private static void setGlScissorFrame(GlScissorFrame glScissorFrame) {
    if (glScissorFrame.count == 0) {
      glScissorFrame.count = TesselatorHelper.getIMMEDIATE_DRAWER().createInt();
      glScissorFrame.active = true;
    }

    if (glScissorFrame.active || !glScissorFrame.glScissorPushAction2.isActive()) {
      ImmediateDrawer immediateDrawer;
      (immediateDrawer = TesselatorHelper.getIMMEDIATE_DRAWER()).render(glScissorFrame.count);
      if (glScissorFrame.active) {
        for (int intIndex = 0; intIndex < glScissorFrame.width; intIndex++) {
          immediateDrawer.render(
              3553, glScissorFrame.ints[intIndex], glScissorFrame.ints2[intIndex]);
        }

        glScissorFrame.active = false;
      }

      if (!glScissorFrame.glScissorPushAction2.isActive()) {
        if (0 < glScissorFrame.glScissorPushAction2.fastArrayList.getIndex()) {
          GlScissorState glScissorState =
              (GlScissorState) glScissorFrame.glScissorPushAction2.fastArrayList.getObject(0);
          throw null;
        }

        setImmediateDrawer(immediateDrawer);
        glScissorFrame.glScissorPushAction2.execute();
      }
    }
  }

  private static void setImmediateDrawer(ImmediateDrawer immediateDrawer) {
    immediateDrawer.render(3314, GL_SCISSOR_RESET_ACTION.index);
    immediateDrawer.render(3316, GL_SCISSOR_RESET_ACTION.count);
    immediateDrawer.render(3315, GL_SCISSOR_RESET_ACTION.size);
    immediateDrawer.render(3317, GL_SCISSOR_RESET_ACTION.length);
  }

  private static int[] createIntArray(int[] intArray, int integerIndex, int intValue) {
    if (integerIndex >= intArray.length) {
      int[] intValues = new int[intArray.length << 1];
      System.arraycopy(intArray, 0, intValues, 0, intArray.length);
      intArray = intValues;
    }

    intArray[integerIndex] = intValue;
    return intArray;
  }

  private static GlScissorFrame getGlScissorFrame(int index2) {
    FastHashMap fastHashMap = FAST_HASH_MAP;
    VarIntCodec varIntCodec = VAR_INT_CODEC;
    VAR_INT_CODEC.index = index2;
    return (GlScissorFrame) fastHashMap.getObject(varIntCodec);
  }

  private static GlScissorFrame findGlScissorFrame(int intValue) {
    if (intValue <= 0) {
      return null;
    } else {
      GlScissorFrame glScissorFrame;
      if ((glScissorFrame = getGlScissorFrame(intValue)) == null) {
        (glScissorFrame = new GlScissorFrame(intValue)).count =
            intValue < 1073741824 ? intValue : 0;
        applyGlScissorFrame(glScissorFrame);
      }

      return glScissorFrame;
    }
  }

  private static void applyGlScissorFrame(GlScissorFrame glScissorFrame) {
    FAST_HASH_MAP.createObject(new VarIntCodec(glScissorFrame.index), glScissorFrame);
    FAST_ARRAY_LIST.matchesObject(glScissorFrame);
  }

  private static GlScissorFrame parseGlScissorFrame(int index2) {
    FastHashMap fastHashMap = FAST_HASH_MAP;
    VarIntCodec varIntCodec = VAR_INT_CODEC;
    VAR_INT_CODEC.index = index2;
    GlScissorFrame glScissorFrame;
    if ((glScissorFrame = (GlScissorFrame) fastHashMap.findObject(varIntCodec)) != null) {
      FAST_ARRAY_LIST.containsObject(glScissorFrame);
    }

    return glScissorFrame;
  }
}
