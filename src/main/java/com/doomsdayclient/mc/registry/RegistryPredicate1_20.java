package com.doomsdayclient.mc.registry;

import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.FastArrayList;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSYB;
import net.minecraft.obf.MC_CLASSeA;
import net.minecraft.obf.MC_CLASSfA;
import net.minecraft.obf.MC_CLASSiA;
import net.minecraft.obf.MC_CLASSjA;
import net.minecraft.obf.MC_CLASSkA;

public class RegistryPredicate1_20 extends RegistryPredicateBase {
  public static MC_CLASSeA[] mceAs;

  static {
    (mceAs = new MC_CLASSeA[40])[1] = MC_CLASSfA.MC_FIELDKA;
    mceAs[2] = MC_CLASSfA.MC_FIELDLA;
    mceAs[3] = MC_CLASSfA.MC_FIELDMA;
    mceAs[4] = MC_CLASSfA.MC_FIELDNA;
    mceAs[5] = MC_CLASSfA.MC_FIELDOA;
    mceAs[6] = MC_CLASSfA.MC_FIELDPA;
    mceAs[7] = MC_CLASSfA.MC_FIELDQA;
    mceAs[8] = MC_CLASSfA.MC_FIELDRA;
    mceAs[9] = MC_CLASSfA.MC_FIELDSA;
    mceAs[10] = MC_CLASSfA.MC_FIELDTA;
    mceAs[11] = MC_CLASSfA.MC_FIELDUA;
    mceAs[12] = MC_CLASSfA.MC_FIELDVA;
    mceAs[13] = MC_CLASSfA.MC_FIELDWA;
    mceAs[14] = MC_CLASSfA.MC_FIELDXA;
    mceAs[15] = MC_CLASSfA.MC_FIELDYA;
    mceAs[16] = MC_CLASSfA.MC_FIELDZA;
    mceAs[17] = MC_CLASSfA.MC_FIELDaA;
    mceAs[18] = MC_CLASSfA.MC_FIELDbA;
    mceAs[19] = MC_CLASSfA.MC_FIELDcA;
    mceAs[20] = MC_CLASSfA.MC_FIELDdA;
    mceAs[21] = MC_CLASSfA.MC_FIELDeA;
    mceAs[22] = MC_CLASSfA.MC_FIELDfA;
    mceAs[23] = MC_CLASSfA.MC_FIELDgA;
    mceAs[24] = MC_CLASSfA.MC_FIELDhA;
    mceAs[25] = MC_CLASSfA.MC_FIELDiA;
    mceAs[26] = MC_CLASSfA.MC_FIELDjA;
    mceAs[27] = MC_CLASSfA.MC_FIELDkA;
    mceAs[28] = MC_CLASSfA.MC_FIELDlA;
    mceAs[29] = MC_CLASSfA.MC_FIELDmA;
    mceAs[30] = MC_CLASSfA.MC_FIELDnA;
    mceAs[31] = MC_CLASSfA.MC_FIELDoA;
    mceAs[32] = MC_CLASSfA.MC_FIELDpA;
    mceAs[33] = MC_CLASSfA.MC_FIELDqA;
  }

  @Override
  public ProtectedString getProtectedString(int mceAIndex) {
    if (mceAIndex > 0 && mceAIndex < mceAs.length) {
      MC_CLASSIA displayName = mceAs[mceAIndex].MC_METHODKD();
      return new ProtectedString(super.potionEffectAccess.findString(displayName));
    } else {
      return null;
    }
  }

  @Override
  public Object findObject(int intValue) {
    return MC_CLASSeA.MC_METHODTB(intValue);
  }

  @Override
  public int getInt(Object mobEffectInstance) {
    return MC_CLASSeA.MC_METHODJD(((MC_CLASSiA) mobEffectInstance).MC_METHODtA());
  }

  @Override
  public Object createObject(int intValue, int intValue2, int intValue3) {
    MC_CLASSeA mobEffect;
    return (mobEffect = (MC_CLASSeA) this.findObject(intValue)) == null
        ? null
        : new MC_CLASSiA(mobEffect, intValue2, intValue3);
  }

  @Override
  public boolean matchesObject(Object livingEntity, int mceAIndex) {
    MC_CLASSjA livingEntity2 = (MC_CLASSjA) livingEntity;
    return ((mceAIndex > 0 && mceAIndex < mceAs.length)
        && (livingEntity2.MC_METHODwA(mceAs[mceAIndex])));
  }

  @Override
  public boolean supportsObject(Object livingEntity, int mceAIndex) {
    MC_CLASSjA livingEntity2 = (MC_CLASSjA) livingEntity;
    return ((mceAIndex > 0 && mceAIndex < mceAs.length)
        && (livingEntity2.MC_METHODxA(mceAs[mceAIndex])));
  }

  @Override
  public Object createObject(Object livingEntity, int mceAIndex) {
    MC_CLASSjA livingEntity2 = (MC_CLASSjA) livingEntity;
    return mceAIndex > 0 && mceAIndex < mceAs.length
        ? livingEntity2.MC_METHODyA(mceAs[mceAIndex])
        : null;
  }

  @Override
  public void applyObject(Object livingEntity, Object mobEffectInstance) {
    ((MC_CLASSjA) livingEntity)
        .MC_METHODLC()
        .put(((MC_CLASSiA) mobEffectInstance).MC_METHODtA(), (MC_CLASSiA) mobEffectInstance);
  }

  @Override
  public int findInt(Object clientboundRemoveMobEffectPacket) {
    MC_CLASSYB clientboundRemoveMobEffectPacket2 = (MC_CLASSYB) clientboundRemoveMobEffectPacket;

    for (int mceAIndex = 0; mceAIndex < mceAs.length; mceAIndex++) {
      if (mceAs[mceAIndex] == clientboundRemoveMobEffectPacket2.MC_METHODMC()) {
        return mceAIndex;
      }
    }

    return -1;
  }

  @Override
  public boolean matchesInt(int mceAIndex, Object value) {
    if (mceAIndex > 0 && mceAIndex < mceAs.length) {
      return (mceAs[mceAIndex] == value);
    } else {
      return false;
    }
  }

  @Override
  public Object getObject(int mceAIndex) {
    MC_CLASSkA mobEffectTextures;
    return (mobEffectTextures = MC_CLASSAA.MC_METHODAA().MC_METHODzA()) != null
        ? mobEffectTextures.MC_METHOD1A(mceAs[mceAIndex])
        : null;
  }

  @Override
  public Object getObject(Object mobEffectInstance) {
    MC_CLASSkA mobEffectTextures;
    return (mobEffectTextures = MC_CLASSAA.MC_METHODAA().MC_METHODzA()) != null
        ? mobEffectTextures.MC_METHOD1A(((MC_CLASSiA) mobEffectInstance).MC_METHODtA())
        : null;
  }

  @Override
  public Object findObject(Object mobEffectInstance) {
    return mobEffectInstance == null ? null : ((MC_CLASSiA) mobEffectInstance).MC_METHODtA();
  }

  @Override
  public FastArrayList getFastArrayList() {
    FastArrayList fastArrayList = new FastArrayList(3);
    MC_CLASSiA mobEffectInstance = new MC_CLASSiA(MC_CLASSfA.MC_FIELDKA, 1800, 1);
    MC_CLASSiA mobEffectInstance2 = new MC_CLASSiA(MC_CLASSfA.MC_FIELDOA, 160, 2);
    MC_CLASSiA mobEffectInstance3 = new MC_CLASSiA(MC_CLASSfA.MC_FIELDfA, 2400, 3);
    fastArrayList.matchesObject(mobEffectInstance);
    fastArrayList.matchesObject(mobEffectInstance2);
    fastArrayList.matchesObject(mobEffectInstance3);
    return fastArrayList;
  }
}
