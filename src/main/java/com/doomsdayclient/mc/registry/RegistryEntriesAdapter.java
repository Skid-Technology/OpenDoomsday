package com.doomsdayclient.mc.registry;

import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.FastArrayList;
import java.util.Collection;
import net.minecraft.obf.MC_CLASS.A;
import net.minecraft.obf.MC_CLASS1F;
import net.minecraft.obf.MC_CLASS8B;
import net.minecraft.obf.MC_CLASSQB;
import net.minecraft.obf.MC_CLASSUI;
import net.minecraft.obf.MC_CLASSWI;
import net.minecraft.obf.MC_CLASSeA;
import net.minecraft.obf.MC_CLASSjB;
import net.minecraft.obf.MC_CLASSlH;

public abstract class RegistryEntriesAdapter extends RegistryPredicateBase {
  public static MC_CLASS8B[] mc8Bs;

  static {
    (mc8Bs = new MC_CLASS8B[41])[1] = MC_CLASSUI.MC_FIELDNI;
    mc8Bs[2] = MC_CLASSUI.MC_FIELDOI;
    mc8Bs[3] = MC_CLASSUI.MC_FIELDPI;
    mc8Bs[4] = MC_CLASSUI.MC_FIELDQI;
    mc8Bs[5] = MC_CLASSUI.MC_FIELDRI;
    mc8Bs[6] = MC_CLASSUI.MC_FIELDSI;
    mc8Bs[7] = MC_CLASSUI.MC_FIELDTI;
    mc8Bs[8] = MC_CLASSUI.MC_FIELDUI;
    mc8Bs[9] = MC_CLASSUI.MC_FIELDVI;
    mc8Bs[10] = MC_CLASSUI.MC_FIELDWI;
    mc8Bs[11] = MC_CLASSUI.MC_FIELDXI;
    mc8Bs[12] = MC_CLASSUI.MC_FIELDYI;
    mc8Bs[13] = MC_CLASSUI.MC_FIELDZI;
    mc8Bs[14] = MC_CLASSUI.MC_FIELDaI;
    mc8Bs[15] = MC_CLASSUI.MC_FIELDbI;
    mc8Bs[16] = MC_CLASSUI.MC_FIELDcI;
    mc8Bs[17] = MC_CLASSUI.MC_FIELDdI;
    mc8Bs[18] = MC_CLASSUI.MC_FIELDeI;
    mc8Bs[19] = MC_CLASSUI.MC_FIELDfI;
    mc8Bs[20] = MC_CLASSUI.MC_FIELDgI;
    mc8Bs[21] = MC_CLASSUI.MC_FIELDhI;
    mc8Bs[22] = MC_CLASSUI.MC_FIELDiI;
    mc8Bs[23] = MC_CLASSUI.MC_FIELDjI;
    mc8Bs[24] = MC_CLASSUI.MC_FIELDkI;
    mc8Bs[25] = MC_CLASSUI.MC_FIELDlI;
    mc8Bs[26] = MC_CLASSUI.MC_FIELDmI;
    mc8Bs[27] = MC_CLASSUI.MC_FIELDnI;
    mc8Bs[28] = MC_CLASSUI.MC_FIELDoI;
    mc8Bs[29] = MC_CLASSUI.MC_FIELDpI;
    mc8Bs[30] = MC_CLASSUI.MC_FIELDqI;
    mc8Bs[31] = MC_CLASSUI.MC_FIELDrI;
    mc8Bs[32] = MC_CLASSUI.MC_FIELDsI;
    mc8Bs[33] = MC_CLASSUI.MC_FIELDtI;
    mc8Bs[34] = MC_CLASSUI.MC_FIELDuI;
    mc8Bs[35] = MC_CLASSUI.MC_FIELDvI;
    mc8Bs[36] = MC_CLASSUI.MC_FIELDwI;
    mc8Bs[37] = MC_CLASSUI.MC_FIELDxI;
    mc8Bs[38] = MC_CLASSUI.MC_FIELDyI;
    mc8Bs[39] = MC_CLASSUI.MC_FIELDzI;
  }

  @Override
  public ProtectedString getProtectedString(int mc8BIndex) {
    if (mc8BIndex > 0 && mc8BIndex < mc8Bs.length && mc8Bs[mc8BIndex] != null) {
      MC_CLASSQB displayName = ((MC_CLASSjB) mc8Bs[mc8BIndex].MC_METHODqQ()).MC_METHODrQ();
      return new ProtectedString(super.potionEffectAccess.findString(displayName));
    } else {
      return null;
    }
  }

  @Override
  public Object findObject(int mc8BIndex) {
    return mc8BIndex > 0 && mc8BIndex < mc8Bs.length
        ? mc8Bs[mc8BIndex]
        : MC_CLASSlH.MC_FIELD1I.MC_METHODsQ(mc8BIndex - 1);
  }

  @Override
  public int getInt(Object a) {
    return MC_CLASSlH.MC_FIELD1I.MC_METHODtQ((MC_CLASSjB) ((A) a).MC_METHODpQ().MC_METHODqQ()) + 1;
  }

  @Override
  public Object createObject(int mc8BIndex, int intValue, int intValue2) {
    return new A(mc8Bs[mc8BIndex], intValue, intValue2);
  }

  public Object createObject(int mc8BIndex) {
    return mc8Bs[mc8BIndex];
  }

  public static Object[] getMc8Bs() {
    return mc8Bs;
  }

  @Override
  public boolean matchesObject(Object livingEntity, int mc8BIndex) {
    MC_CLASSeA livingEntity2 = (MC_CLASSeA) livingEntity;
    return ((mc8BIndex > 0 && mc8BIndex < mc8Bs.length)
        && (livingEntity2.MC_METHOD7A(mc8Bs[mc8BIndex])));
  }

  @Override
  public boolean supportsObject(Object livingEntity, int mc8BIndex) {
    MC_CLASSeA livingEntity2 = (MC_CLASSeA) livingEntity;
    return ((mc8BIndex > 0 && mc8BIndex < mc8Bs.length)
        && (livingEntity2.MC_METHODuQ(mc8Bs[mc8BIndex])));
  }

  @Override
  public Object createObject(Object livingEntity, int mc8BIndex) {
    MC_CLASSeA livingEntity2 = (MC_CLASSeA) livingEntity;
    return mc8BIndex > 0 && mc8BIndex < mc8Bs.length
        ? livingEntity2.MC_METHODvQ(mc8Bs[mc8BIndex])
        : null;
  }

  @Override
  public void applyObject(Object livingEntity, Object a) {
    ((MC_CLASSeA) livingEntity).MC_METHODwQ().put(((A) a).MC_METHODpQ(), (A) a);
  }

  @Override
  public int findInt(Object clientboundRemoveMobEffectPacket) {
    MC_CLASS1F clientboundRemoveMobEffectPacket2 = (MC_CLASS1F) clientboundRemoveMobEffectPacket;

    for (int mc8BIndex = 0; mc8BIndex < mc8Bs.length; mc8BIndex++) {
      if (mc8Bs[mc8BIndex] == clientboundRemoveMobEffectPacket2.MC_METHODxQ()) {
        return mc8BIndex;
      }
    }

    return -1;
  }

  @Override
  public boolean matchesInt(int mc8BIndex, Object value) {
    if (mc8BIndex <= 0 || mc8BIndex >= mc8Bs.length) {
      return false;
    } else if (value instanceof MC_CLASS8B) {
      return (mc8Bs[mc8BIndex] == value);
    } else {
      return (mc8Bs[mc8BIndex].MC_METHODqQ() == value);
    }
  }

  @Override
  public Object findObject(Object a) {
    if (a == null) {
      return null;
    } else {
      MC_CLASS8B effect;
      return (effect = ((A) a).MC_METHODpQ()) == null ? null : effect.MC_METHODqQ();
    }
  }

  public static int createInt(int intValue, int intValue2, int intValue3, int intValue4) {
    return intValue << 24 | intValue2 << 16 | intValue3 << 8 | intValue4;
  }

  @Override
  public void writeObject(Object value, FastArrayList colors) {
    if (value instanceof Number number) {
      colors.matchesObject(number.intValue());
    } else if (value instanceof Collection<?> collection) {
      for (Object entry : collection) {
        if (entry instanceof MC_CLASSWI color) {
          colors.matchesObject(
              createInt(
                  0,
                  (int) (color.MC_METHODyQ() * 255.0F),
                  (int) (color.MC_METHODzQ() * 255.0F),
                  (int) (color.MC_METHOD1Q() * 255.0F)));
        }
      }
    }
  }

  @Override
  public FastArrayList getFastArrayList() {
    FastArrayList fastArrayList = new FastArrayList(3);
    A a = new A(MC_CLASSUI.MC_FIELDNI, 1800, 1);
    A a2 = new A(MC_CLASSUI.MC_FIELDRI, 160, 2);
    A a3 = new A(MC_CLASSUI.MC_FIELDiI, 2400, 3);
    fastArrayList.matchesObject(a);
    fastArrayList.matchesObject(a2);
    fastArrayList.matchesObject(a3);
    return fastArrayList;
  }
}
