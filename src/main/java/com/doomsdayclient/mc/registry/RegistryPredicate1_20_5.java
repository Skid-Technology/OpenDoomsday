package com.doomsdayclient.mc.registry;

import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.FastArrayList;
import java.util.Collection;
import net.minecraft.obf.MC_CLASS5A;
import net.minecraft.obf.MC_CLASS6A;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSRA;
import net.minecraft.obf.MC_CLASSTB;
import net.minecraft.obf.MC_CLASSWA;
import net.minecraft.obf.MC_CLASSXA;
import net.minecraft.obf.MC_CLASSYA;
import net.minecraft.obf.MC_CLASShA;
import net.minecraft.obf.MC_CLASSqB;

public class RegistryPredicate1_20_5 extends RegistryPredicateBase {
  public static MC_CLASSJA[] mcJAs;

  static {
    (mcJAs = new MC_CLASSJA[40])[1] = MC_CLASSLA.MC_FIELDDA;
    mcJAs[2] = MC_CLASSLA.MC_FIELDEA;
    mcJAs[3] = MC_CLASSLA.MC_FIELDFA;
    mcJAs[4] = MC_CLASSLA.MC_FIELDGA;
    mcJAs[5] = MC_CLASSLA.MC_FIELDHA;
    mcJAs[6] = MC_CLASSLA.MC_FIELDIA;
    mcJAs[7] = MC_CLASSLA.MC_FIELDJA;
    mcJAs[8] = MC_CLASSLA.MC_FIELDKA;
    mcJAs[9] = MC_CLASSLA.MC_FIELDLA;
    mcJAs[10] = MC_CLASSLA.MC_FIELDMA;
    mcJAs[11] = MC_CLASSLA.MC_FIELDNA;
    mcJAs[12] = MC_CLASSLA.MC_FIELDOA;
    mcJAs[13] = MC_CLASSLA.MC_FIELDPA;
    mcJAs[14] = MC_CLASSLA.MC_FIELDQA;
    mcJAs[15] = MC_CLASSLA.MC_FIELDRA;
    mcJAs[16] = MC_CLASSLA.MC_FIELDSA;
    mcJAs[17] = MC_CLASSLA.MC_FIELDTA;
    mcJAs[18] = MC_CLASSLA.MC_FIELDUA;
    mcJAs[19] = MC_CLASSLA.MC_FIELDVA;
    mcJAs[20] = MC_CLASSLA.MC_FIELDWA;
    mcJAs[21] = MC_CLASSLA.MC_FIELDXA;
    mcJAs[22] = MC_CLASSLA.MC_FIELDYA;
    mcJAs[23] = MC_CLASSLA.MC_FIELDZA;
    mcJAs[24] = MC_CLASSLA.MC_FIELDaA;
    mcJAs[25] = MC_CLASSLA.MC_FIELDbA;
    mcJAs[26] = MC_CLASSLA.MC_FIELDcA;
    mcJAs[27] = MC_CLASSLA.MC_FIELDdA;
    mcJAs[28] = MC_CLASSLA.MC_FIELDeA;
    mcJAs[29] = MC_CLASSLA.MC_FIELDfA;
    mcJAs[30] = MC_CLASSLA.MC_FIELDgA;
    mcJAs[31] = MC_CLASSLA.MC_FIELDhA;
    mcJAs[32] = MC_CLASSLA.MC_FIELDiA;
    mcJAs[33] = MC_CLASSLA.MC_FIELDjA;
    mcJAs[34] = MC_CLASSLA.MC_FIELDkA;
    mcJAs[35] = MC_CLASSLA.MC_FIELDlA;
    mcJAs[36] = MC_CLASSLA.MC_FIELDmA;
    mcJAs[37] = MC_CLASSLA.MC_FIELDnA;
    mcJAs[38] = MC_CLASSLA.MC_FIELDoA;
    mcJAs[39] = MC_CLASSLA.MC_FIELDpA;
  }

  @Override
  public ProtectedString getProtectedString(int mcJAIndex) {
    if (mcJAIndex > 0 && mcJAIndex < mcJAs.length) {
      MC_CLASSqB displayName = ((MC_CLASSYA) mcJAs[mcJAIndex].MC_METHODIA()).MC_METHODYC();
      return new ProtectedString(super.potionEffectAccess.findString(displayName));
    } else {
      return null;
    }
  }

  @Override
  public Object findObject(int mcJAIndex) {
    return mcJAIndex > 0 && mcJAIndex < mcJAs.length
        ? mcJAs[mcJAIndex]
        : MC_CLASSWA.MC_FIELDuA.MC_METHODZA(mcJAIndex - 1);
  }

  @Override
  public int getInt(Object mobEffectInstance) {
    return MC_CLASSWA.MC_FIELDuA.MC_METHODJA(
            (MC_CLASSYA) ((MC_CLASSXA) mobEffectInstance).MC_METHODHA().MC_METHODIA())
        + 1;
  }

  @Override
  public Object createObject(int mcJAIndex, int intValue, int intValue2) {
    return new MC_CLASSXA(mcJAs[mcJAIndex], intValue, intValue2);
  }

  @Override
  public boolean matchesObject(Object livingEntity, int mcJAIndex) {
    MC_CLASSRA livingEntity2 = (MC_CLASSRA) livingEntity;
    return ((mcJAIndex > 0 && mcJAIndex < mcJAs.length)
        && (livingEntity2.MC_METHODRA(mcJAs[mcJAIndex])));
  }

  @Override
  public boolean supportsObject(Object livingEntity, int mcJAIndex) {
    MC_CLASSRA livingEntity2 = (MC_CLASSRA) livingEntity;
    return ((mcJAIndex > 0 && mcJAIndex < mcJAs.length)
        && (livingEntity2.MC_METHODSA(mcJAs[mcJAIndex])));
  }

  @Override
  public Object createObject(Object livingEntity, int mcJAIndex) {
    MC_CLASSRA livingEntity2 = (MC_CLASSRA) livingEntity;
    return mcJAIndex > 0 && mcJAIndex < mcJAs.length
        ? livingEntity2.MC_METHODTA(mcJAs[mcJAIndex])
        : null;
  }

  @Override
  public void applyObject(Object livingEntity, Object mobEffectInstance) {
    ((MC_CLASSRA) livingEntity)
        .MC_METHODjB()
            .put(((MC_CLASSXA) mobEffectInstance).MC_METHODHA(), (MC_CLASSXA) mobEffectInstance);
  }

  @Override
  public int findInt(Object clientboundRemoveMobEffectPacket) {
    MC_CLASSTB clientboundRemoveMobEffectPacket2 = (MC_CLASSTB) clientboundRemoveMobEffectPacket;

    for (int mcJAIndex = 0; mcJAIndex < mcJAs.length; mcJAIndex++) {
      if (mcJAs[mcJAIndex] == clientboundRemoveMobEffectPacket2.MC_METHODkB()) {
        return mcJAIndex;
      }
    }

    return -1;
  }

  @Override
  public boolean matchesInt(int mcJAIndex, Object value) {
    if (mcJAIndex <= 0 || mcJAIndex >= mcJAs.length) {
      return false;
    } else if (value instanceof MC_CLASSJA) {
      return (mcJAs[mcJAIndex] == value);
    } else {
      return (mcJAs[mcJAIndex].MC_METHODIA() == value);
    }
  }

  @Override
  public Object getObject(int mcJAIndex) {
    MC_CLASShA mobEffectTextures;
    return (mobEffectTextures = MC_CLASSIA.MC_METHODAA().MC_METHODUA()) != null
        ? mobEffectTextures.MC_METHODVA(mcJAs[mcJAIndex])
        : null;
  }

  @Override
  public Object getObject(Object mobEffectInstance) {
    MC_CLASShA mobEffectTextures;
    return (mobEffectTextures = MC_CLASSIA.MC_METHODAA().MC_METHODUA()) != null
        ? mobEffectTextures.MC_METHODVA(((MC_CLASSXA) mobEffectInstance).MC_METHODHA())
        : null;
  }

  @Override
  public Object findObject(Object mobEffectInstance) {
    if (mobEffectInstance == null) {
      return null;
    } else {
      MC_CLASSJA effect;
      return (effect = ((MC_CLASSXA) mobEffectInstance).MC_METHODHA()) == null
          ? null
          : effect.MC_METHODIA();
    }
  }

  public void writeObject(Object value, FastArrayList colors) {
    if (value instanceof Number number) {
      colors.matchesObject(number.intValue());
    } else if (value instanceof Collection<?> collection) {
      for (Object element : collection) {
        if (element instanceof MC_CLASS5A color) {
          colors.matchesObject(
              MC_CLASS6A.MC_METHODrA(
                  0,
                  (int) (color.MC_METHODoA() * 255.0F),
                  (int) (color.MC_METHODpA() * 255.0F),
                  (int) (color.MC_METHODqA() * 255.0F)));
        }
      }
    }
  }

  @Override
  public FastArrayList getFastArrayList() {
    FastArrayList fastArrayList = new FastArrayList(3);
    MC_CLASSXA mobEffectInstance = new MC_CLASSXA(MC_CLASSLA.MC_FIELDDA, 1800, 1);
    MC_CLASSXA mobEffectInstance2 = new MC_CLASSXA(MC_CLASSLA.MC_FIELDHA, 160, 2);
    MC_CLASSXA mobEffectInstance3 = new MC_CLASSXA(MC_CLASSLA.MC_FIELDYA, 2400, 3);
    fastArrayList.matchesObject(mobEffectInstance);
    fastArrayList.matchesObject(mobEffectInstance2);
    fastArrayList.matchesObject(mobEffectInstance3);
    return fastArrayList;
  }
}
