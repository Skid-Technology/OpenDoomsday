package com.doomsdayclient.mc.registry;

import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.FastArrayList;
import net.minecraft.obf.MC_CLASS5A;
import net.minecraft.obf.MC_CLASS6A;
import net.minecraft.obf.MC_CLASSFA;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSTA;
import net.minecraft.obf.MC_CLASSUA;
import net.minecraft.obf.MC_CLASSmB;

public class RegistryHolderAccess1_19_3 extends RegistryHolderAccess {
  public static MC_CLASSTA[] mcTAs;

  static {
    (mcTAs = new MC_CLASSTA[40])[1] = MC_CLASSUA.MC_FIELDXA;
    mcTAs[2] = MC_CLASSUA.MC_FIELDYA;
    mcTAs[3] = MC_CLASSUA.MC_FIELDZA;
    mcTAs[4] = MC_CLASSUA.MC_FIELDaA;
    mcTAs[5] = MC_CLASSUA.MC_FIELDbA;
    mcTAs[6] = MC_CLASSUA.MC_FIELDcA;
    mcTAs[7] = MC_CLASSUA.MC_FIELDdA;
    mcTAs[8] = MC_CLASSUA.MC_FIELDeA;
    mcTAs[9] = MC_CLASSUA.MC_FIELDfA;
    mcTAs[10] = MC_CLASSUA.MC_FIELDgA;
    mcTAs[11] = MC_CLASSUA.MC_FIELDhA;
    mcTAs[12] = MC_CLASSUA.MC_FIELDiA;
    mcTAs[13] = MC_CLASSUA.MC_FIELDjA;
    mcTAs[14] = MC_CLASSUA.MC_FIELDkA;
    mcTAs[15] = MC_CLASSUA.MC_FIELDlA;
    mcTAs[16] = MC_CLASSUA.MC_FIELDmA;
    mcTAs[17] = MC_CLASSUA.MC_FIELDnA;
    mcTAs[18] = MC_CLASSUA.MC_FIELDoA;
    mcTAs[19] = MC_CLASSUA.MC_FIELDpA;
    mcTAs[20] = MC_CLASSUA.MC_FIELDqA;
    mcTAs[21] = MC_CLASSUA.MC_FIELDrA;
    mcTAs[22] = MC_CLASSUA.MC_FIELDsA;
    mcTAs[23] = MC_CLASSUA.MC_FIELDtA;
    mcTAs[24] = MC_CLASSUA.MC_FIELDuA;
    mcTAs[25] = MC_CLASSUA.MC_FIELDvA;
    mcTAs[26] = MC_CLASSUA.MC_FIELDwA;
    mcTAs[27] = MC_CLASSUA.MC_FIELDxA;
    mcTAs[28] = MC_CLASSUA.MC_FIELDyA;
    mcTAs[29] = MC_CLASSUA.MC_FIELDzA;
    mcTAs[30] = MC_CLASSUA.MC_FIELD1A;
    mcTAs[31] = MC_CLASSUA.MC_FIELD2A;
    mcTAs[32] = MC_CLASSUA.MC_FIELD3A;
    mcTAs[33] = MC_CLASSUA.MC_FIELDJA;
  }

  @Override
  public ProtectedString getProtectedString(int mcTAIndex) {
    if (mcTAIndex > 0 && mcTAIndex < mcTAs.length) {
      MC_CLASSNA displayName = mcTAs[mcTAIndex].MC_METHOD0D();
      return new ProtectedString(super.potionEffectAccess.findString(displayName));
    } else {
      return null;
    }
  }

  @Override
  public Object findObject(int intValue) {
    return MC_CLASSTA.MC_METHODjA(intValue);
  }

  @Override
  public int getInt(Object mobEffectInstance) {
    return MC_CLASSTA.MC_METHODkA(((MC_CLASS5A) mobEffectInstance).MC_METHODXB());
  }

  @Override
  public Object createObject(int intValue, int intValue2, int intValue3) {
    MC_CLASSTA mobEffect;
    return (mobEffect = (MC_CLASSTA) this.findObject(intValue)) == null
        ? null
        : new MC_CLASS5A(mobEffect, intValue2, intValue3);
  }

  @Override
  public boolean matchesObject(Object livingEntity, int mcTAIndex) {
    MC_CLASSFA livingEntity2 = (MC_CLASSFA) livingEntity;
    return ((mcTAIndex > 0 && mcTAIndex < mcTAs.length)
        && (livingEntity2.MC_METHODYB(mcTAs[mcTAIndex])));
  }

  @Override
  public boolean supportsObject(Object livingEntity, int mcTAIndex) {
    MC_CLASSFA livingEntity2 = (MC_CLASSFA) livingEntity;
    return ((mcTAIndex > 0 && mcTAIndex < mcTAs.length)
        && (livingEntity2.MC_METHODZB(mcTAs[mcTAIndex])));
  }

  @Override
  public Object createObject(Object livingEntity, int mcTAIndex) {
    MC_CLASSFA livingEntity2 = (MC_CLASSFA) livingEntity;
    return mcTAIndex > 0 && mcTAIndex < mcTAs.length
        ? livingEntity2.MC_METHODaB(mcTAs[mcTAIndex])
        : null;
  }

  @Override
  public void applyObject(Object livingEntity, Object mobEffectInstance) {
    ((MC_CLASSFA) livingEntity)
        .MC_METHODyC()
            .put(((MC_CLASS5A) mobEffectInstance).MC_METHODXB(), (MC_CLASS5A) mobEffectInstance);
  }

  @Override
  public int findInt(Object clientboundRemoveMobEffectPacket) {
    MC_CLASSmB clientboundRemoveMobEffectPacket2 = (MC_CLASSmB) clientboundRemoveMobEffectPacket;

    for (int mcTAIndex = 0; mcTAIndex < mcTAs.length; mcTAIndex++) {
      if (mcTAs[mcTAIndex] == clientboundRemoveMobEffectPacket2.MC_METHODzC()) {
        return mcTAIndex;
      }
    }

    return -1;
  }

  @Override
  public boolean matchesInt(int mcTAIndex, Object value) {
    if (mcTAIndex > 0 && mcTAIndex < mcTAs.length) {
      return (mcTAs[mcTAIndex] == value);
    } else {
      return false;
    }
  }

  @Override
  public Object getObject(int mcTAIndex) {
    MC_CLASS6A mobEffectTextures;
    return (mobEffectTextures = MC_CLASSHA.MC_METHODEA().MC_METHODbB()) != null
            && mcTAIndex > 0
            && mcTAIndex < mcTAs.length
        ? mobEffectTextures.MC_METHODcB(mcTAs[mcTAIndex])
        : null;
  }

  @Override
  public Object getObject(Object mobEffectInstance) {
    MC_CLASS6A mobEffectTextures;
    return (mobEffectTextures = MC_CLASSHA.MC_METHODEA().MC_METHODbB()) != null
        ? mobEffectTextures.MC_METHODcB(((MC_CLASS5A) mobEffectInstance).MC_METHODXB())
        : null;
  }

  @Override
  public Object findObject(Object mobEffectInstance) {
    return mobEffectInstance == null ? null : ((MC_CLASS5A) mobEffectInstance).MC_METHODXB();
  }

  @Override
  public FastArrayList getFastArrayList() {
    FastArrayList fastArrayList = new FastArrayList(3);
    MC_CLASS5A mobEffectInstance = new MC_CLASS5A(MC_CLASSUA.MC_FIELDXA, 1800, 1);
    MC_CLASS5A mobEffectInstance2 = new MC_CLASS5A(MC_CLASSUA.MC_FIELDbA, 160, 2);
    MC_CLASS5A mobEffectInstance3 = new MC_CLASS5A(MC_CLASSUA.MC_FIELDsA, 2400, 3);
    fastArrayList.matchesObject(mobEffectInstance);
    fastArrayList.matchesObject(mobEffectInstance2);
    fastArrayList.matchesObject(mobEffectInstance3);
    return fastArrayList;
  }
}
