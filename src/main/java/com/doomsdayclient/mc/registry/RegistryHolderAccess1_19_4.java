package com.doomsdayclient.mc.registry;

import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.FastArrayList;
import net.minecraft.obf.MC_CLASS2A;
import net.minecraft.obf.MC_CLASS3A;
import net.minecraft.obf.MC_CLASS5A;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSmB;

public class RegistryHolderAccess1_19_4 extends RegistryHolderAccess {
  public static MC_CLASSMA[] mcMAs;

  static {
    (mcMAs = new MC_CLASSMA[40])[1] = MC_CLASSNA.MC_FIELDRA;
    mcMAs[2] = MC_CLASSNA.MC_FIELDSA;
    mcMAs[3] = MC_CLASSNA.MC_FIELDTA;
    mcMAs[4] = MC_CLASSNA.MC_FIELDUA;
    mcMAs[5] = MC_CLASSNA.MC_FIELDVA;
    mcMAs[6] = MC_CLASSNA.MC_FIELDWA;
    mcMAs[7] = MC_CLASSNA.MC_FIELDXA;
    mcMAs[8] = MC_CLASSNA.MC_FIELDYA;
    mcMAs[9] = MC_CLASSNA.MC_FIELDZA;
    mcMAs[10] = MC_CLASSNA.MC_FIELDaA;
    mcMAs[11] = MC_CLASSNA.MC_FIELDbA;
    mcMAs[12] = MC_CLASSNA.MC_FIELDcA;
    mcMAs[13] = MC_CLASSNA.MC_FIELDdA;
    mcMAs[14] = MC_CLASSNA.MC_FIELDeA;
    mcMAs[15] = MC_CLASSNA.MC_FIELDfA;
    mcMAs[16] = MC_CLASSNA.MC_FIELDgA;
    mcMAs[17] = MC_CLASSNA.MC_FIELDhA;
    mcMAs[18] = MC_CLASSNA.MC_FIELDiA;
    mcMAs[19] = MC_CLASSNA.MC_FIELDjA;
    mcMAs[20] = MC_CLASSNA.MC_FIELDkA;
    mcMAs[21] = MC_CLASSNA.MC_FIELDlA;
    mcMAs[22] = MC_CLASSNA.MC_FIELDmA;
    mcMAs[23] = MC_CLASSNA.MC_FIELDnA;
    mcMAs[24] = MC_CLASSNA.MC_FIELDoA;
    mcMAs[25] = MC_CLASSNA.MC_FIELDpA;
    mcMAs[26] = MC_CLASSNA.MC_FIELDqA;
    mcMAs[27] = MC_CLASSNA.MC_FIELDrA;
    mcMAs[28] = MC_CLASSNA.MC_FIELDsA;
    mcMAs[29] = MC_CLASSNA.MC_FIELDtA;
    mcMAs[30] = MC_CLASSNA.MC_FIELDuA;
    mcMAs[31] = MC_CLASSNA.MC_FIELDvA;
    mcMAs[32] = MC_CLASSNA.MC_FIELDwA;
    mcMAs[33] = MC_CLASSNA.MC_FIELDDA;
  }

  @Override
  public ProtectedString getProtectedString(int mcMAIndex) {
    if (mcMAIndex > 0 && mcMAIndex < mcMAs.length) {
      MC_CLASSHA displayName = mcMAs[mcMAIndex].MC_METHOD$D();
      return new ProtectedString(super.potionEffectAccess.findString(displayName));
    } else {
      return null;
    }
  }

  @Override
  public Object findObject(int intValue) {
    return MC_CLASSMA.MC_METHODfA(intValue);
  }

  @Override
  public int getInt(Object mobEffectInstance) {
    return MC_CLASSMA.MC_METHODgA(((MC_CLASS2A) mobEffectInstance).MC_METHODYB());
  }

  @Override
  public Object createObject(int intValue, int intValue2, int intValue3) {
    MC_CLASSMA mobEffect;
    return (mobEffect = (MC_CLASSMA) this.findObject(intValue)) == null
        ? null
        : new MC_CLASS2A(mobEffect, intValue2, intValue3);
  }

  @Override
  public Object getObject(Object mobEffectInstance) {
    MC_CLASS3A mobEffectTextures;
    return (mobEffectTextures = MC_CLASSAA.MC_METHODAA().MC_METHODZB()) != null
        ? mobEffectTextures.MC_METHODaB(((MC_CLASS2A) mobEffectInstance).MC_METHODYB())
        : null;
  }

  @Override
  public boolean matchesObject(Object livingEntity, int mcMAIndex) {
    MC_CLASS5A livingEntity2 = (MC_CLASS5A) livingEntity;
    return ((mcMAIndex > 0 && mcMAIndex < mcMAs.length)
        && (livingEntity2.MC_METHODbB(mcMAs[mcMAIndex])));
  }

  @Override
  public boolean supportsObject(Object livingEntity, int mcMAIndex) {
    MC_CLASS5A livingEntity2 = (MC_CLASS5A) livingEntity;
    return ((mcMAIndex > 0 && mcMAIndex < mcMAs.length)
        && (livingEntity2.MC_METHODcB(mcMAs[mcMAIndex])));
  }

  @Override
  public Object createObject(Object livingEntity, int mcMAIndex) {
    MC_CLASS5A livingEntity2 = (MC_CLASS5A) livingEntity;
    return mcMAIndex > 0 && mcMAIndex < mcMAs.length
        ? livingEntity2.MC_METHODdB(mcMAs[mcMAIndex])
        : null;
  }

  @Override
  public void applyObject(Object livingEntity, Object mobEffectInstance) {
    ((MC_CLASS5A) livingEntity)
        .MC_METHODzC()
            .put(((MC_CLASS2A) mobEffectInstance).MC_METHODYB(), (MC_CLASS2A) mobEffectInstance);
  }

  @Override
  public int findInt(Object clientboundRemoveMobEffectPacket) {
    MC_CLASSmB clientboundRemoveMobEffectPacket2 = (MC_CLASSmB) clientboundRemoveMobEffectPacket;

    for (int mcMAIndex = 0; mcMAIndex < mcMAs.length; mcMAIndex++) {
      if (mcMAs[mcMAIndex] == clientboundRemoveMobEffectPacket2.MC_METHOD1C()) {
        return mcMAIndex;
      }
    }

    return -1;
  }

  @Override
  public boolean matchesInt(int mcMAIndex, Object value) {
    if (mcMAIndex > 0 && mcMAIndex < mcMAs.length) {
      return (mcMAs[mcMAIndex] == value);
    } else {
      return false;
    }
  }

  @Override
  public Object getObject(int mcMAIndex) {
    MC_CLASS3A mobEffectTextures;
    return (mobEffectTextures = MC_CLASSAA.MC_METHODAA().MC_METHODZB()) != null
        ? mobEffectTextures.MC_METHODaB(mcMAs[mcMAIndex])
        : null;
  }

  @Override
  public Object findObject(Object mobEffectInstance) {
    return mobEffectInstance == null ? null : ((MC_CLASS2A) mobEffectInstance).MC_METHODYB();
  }

  @Override
  public FastArrayList getFastArrayList() {
    FastArrayList fastArrayList = new FastArrayList(3);
    MC_CLASS2A mobEffectInstance = new MC_CLASS2A(MC_CLASSNA.MC_FIELDRA, 1800, 1);
    MC_CLASS2A mobEffectInstance2 = new MC_CLASS2A(MC_CLASSNA.MC_FIELDVA, 160, 2);
    MC_CLASS2A mobEffectInstance3 = new MC_CLASS2A(MC_CLASSNA.MC_FIELDmA, 2400, 3);
    fastArrayList.matchesObject(mobEffectInstance);
    fastArrayList.matchesObject(mobEffectInstance2);
    fastArrayList.matchesObject(mobEffectInstance3);
    return fastArrayList;
  }

  @Override
  public boolean matchesObject(Object mobEffectInstance) {
    return ((MC_CLASS2A) mobEffectInstance).MC_METHOD0D();
  }
}
