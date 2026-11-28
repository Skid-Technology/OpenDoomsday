package com.doomsdayclient.mc.registry;

import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.FastArrayList;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSQB;
import net.minecraft.obf.MC_CLASSUA;
import net.minecraft.obf.MC_CLASSVA;
import net.minecraft.obf.MC_CLASSXA;
import net.minecraft.obf.MC_CLASSYA;
import net.minecraft.obf.MC_CLASSZA;
import net.minecraft.obf.MC_CLASSaA;

public class RegistryPredicate1_20_2 extends RegistryPredicateBase {
  public static MC_CLASSUA[] mcUAs;

  static {
    (mcUAs = new MC_CLASSUA[40])[1] = MC_CLASSVA.MC_FIELDBA;
    mcUAs[2] = MC_CLASSVA.MC_FIELDCA;
    mcUAs[3] = MC_CLASSVA.MC_FIELDDA;
    mcUAs[4] = MC_CLASSVA.MC_FIELDEA;
    mcUAs[5] = MC_CLASSVA.MC_FIELDFA;
    mcUAs[6] = MC_CLASSVA.MC_FIELDGA;
    mcUAs[7] = MC_CLASSVA.MC_FIELDHA;
    mcUAs[8] = MC_CLASSVA.MC_FIELDIA;
    mcUAs[9] = MC_CLASSVA.MC_FIELDJA;
    mcUAs[10] = MC_CLASSVA.MC_FIELDKA;
    mcUAs[11] = MC_CLASSVA.MC_FIELDLA;
    mcUAs[12] = MC_CLASSVA.MC_FIELDMA;
    mcUAs[13] = MC_CLASSVA.MC_FIELDNA;
    mcUAs[14] = MC_CLASSVA.MC_FIELDOA;
    mcUAs[15] = MC_CLASSVA.MC_FIELDPA;
    mcUAs[16] = MC_CLASSVA.MC_FIELDQA;
    mcUAs[17] = MC_CLASSVA.MC_FIELDRA;
    mcUAs[18] = MC_CLASSVA.MC_FIELDSA;
    mcUAs[19] = MC_CLASSVA.MC_FIELDTA;
    mcUAs[20] = MC_CLASSVA.MC_FIELDUA;
    mcUAs[21] = MC_CLASSVA.MC_FIELDVA;
    mcUAs[22] = MC_CLASSVA.MC_FIELDWA;
    mcUAs[23] = MC_CLASSVA.MC_FIELDXA;
    mcUAs[24] = MC_CLASSVA.MC_FIELDYA;
    mcUAs[25] = MC_CLASSVA.MC_FIELDZA;
    mcUAs[26] = MC_CLASSVA.MC_FIELDaA;
    mcUAs[27] = MC_CLASSVA.MC_FIELDbA;
    mcUAs[28] = MC_CLASSVA.MC_FIELDcA;
    mcUAs[29] = MC_CLASSVA.MC_FIELDdA;
    mcUAs[30] = MC_CLASSVA.MC_FIELDeA;
    mcUAs[31] = MC_CLASSVA.MC_FIELDfA;
    mcUAs[32] = MC_CLASSVA.MC_FIELDgA;
    mcUAs[33] = MC_CLASSVA.MC_FIELDhA;
  }

  @Override
  public ProtectedString getProtectedString(int mcUAIndex) {
    if (mcUAIndex > 0 && mcUAIndex < mcUAs.length) {
      MC_CLASSIA displayName = mcUAs[mcUAIndex].MC_METHOD6C();
      return new ProtectedString(super.potionEffectAccess.findString(displayName));
    } else {
      return null;
    }
  }

  @Override
  public Object findObject(int mcUAIndex) {
    return mcUAIndex > 0 && mcUAIndex < mcUAs.length
        ? mcUAs[mcUAIndex]
        : MC_CLASSXA.MC_FIELDiA.MC_METHODAB(mcUAIndex - 1);
  }

  @Override
  public int getInt(Object mobEffectInstance) {
    return MC_CLASSXA.MC_FIELDiA.MC_METHODbA(((MC_CLASSYA) mobEffectInstance).MC_METHODaA()) + 1;
  }

  @Override
  public Object createObject(int intValue, int intValue2, int intValue3) {
    MC_CLASSUA mobEffect;
    return (mobEffect = (MC_CLASSUA) this.findObject(intValue)) == null
        ? null
        : new MC_CLASSYA(mobEffect, intValue2, intValue3);
  }

  @Override
  public boolean matchesObject(Object livingEntity, int mcUAIndex) {
    MC_CLASSZA livingEntity2 = (MC_CLASSZA) livingEntity;
    return ((mcUAIndex > 0 && mcUAIndex < mcUAs.length)
        && (livingEntity2.MC_METHODcA(mcUAs[mcUAIndex])));
  }

  @Override
  public boolean supportsObject(Object livingEntity, int mcUAIndex) {
    MC_CLASSZA livingEntity2 = (MC_CLASSZA) livingEntity;
    return ((mcUAIndex > 0 && mcUAIndex < mcUAs.length)
        && (livingEntity2.MC_METHODdA(mcUAs[mcUAIndex])));
  }

  @Override
  public Object createObject(Object livingEntity, int mcUAIndex) {
    MC_CLASSZA livingEntity2 = (MC_CLASSZA) livingEntity;
    return mcUAIndex > 0 && mcUAIndex < mcUAs.length
        ? livingEntity2.MC_METHODeA(mcUAs[mcUAIndex])
        : null;
  }

  @Override
  public void applyObject(Object livingEntity, Object mobEffectInstance) {
    ((MC_CLASSZA) livingEntity)
        .MC_METHOD5B()
        .put(((MC_CLASSYA) mobEffectInstance).MC_METHODaA(), (MC_CLASSYA) mobEffectInstance);
  }

  @Override
  public int findInt(Object clientboundRemoveMobEffectPacket) {
    MC_CLASSQB clientboundRemoveMobEffectPacket2 = (MC_CLASSQB) clientboundRemoveMobEffectPacket;

    for (int mcUAIndex = 0; mcUAIndex < mcUAs.length; mcUAIndex++) {
      if (mcUAs[mcUAIndex] == clientboundRemoveMobEffectPacket2.MC_METHOD6B()) {
        return mcUAIndex;
      }
    }

    return -1;
  }

  @Override
  public boolean matchesInt(int mcUAIndex, Object value) {
    if (mcUAIndex > 0 && mcUAIndex < mcUAs.length) {
      return (mcUAs[mcUAIndex] == value);
    } else {
      return false;
    }
  }

  @Override
  public Object getObject(int mcUAIndex) {
    MC_CLASSaA mobEffectTextures;
    return (mobEffectTextures = MC_CLASSAA.MC_METHODAA().MC_METHODgA()) != null
        ? mobEffectTextures.MC_METHODhA(mcUAs[mcUAIndex])
        : null;
  }

  @Override
  public Object getObject(Object mobEffectInstance) {
    MC_CLASSaA mobEffectTextures;
    return (mobEffectTextures = MC_CLASSAA.MC_METHODAA().MC_METHODgA()) != null
        ? mobEffectTextures.MC_METHODhA(((MC_CLASSYA) mobEffectInstance).MC_METHODaA())
        : null;
  }

  @Override
  public Object findObject(Object mobEffectInstance) {
    return mobEffectInstance == null ? null : ((MC_CLASSYA) mobEffectInstance).MC_METHODaA();
  }

  @Override
  public FastArrayList getFastArrayList() {
    FastArrayList fastArrayList = new FastArrayList(3);
    MC_CLASSYA mobEffectInstance = new MC_CLASSYA(MC_CLASSVA.MC_FIELDBA, 1800, 1);
    MC_CLASSYA mobEffectInstance2 = new MC_CLASSYA(MC_CLASSVA.MC_FIELDFA, 160, 2);
    MC_CLASSYA mobEffectInstance3 = new MC_CLASSYA(MC_CLASSVA.MC_FIELDWA, 2400, 3);
    fastArrayList.matchesObject(mobEffectInstance);
    fastArrayList.matchesObject(mobEffectInstance2);
    fastArrayList.matchesObject(mobEffectInstance3);
    return fastArrayList;
  }
}
