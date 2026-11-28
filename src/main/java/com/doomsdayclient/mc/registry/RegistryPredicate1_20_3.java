package com.doomsdayclient.mc.registry;

import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.FastArrayList;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSBA;
import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSFA;
import net.minecraft.obf.MC_CLASSOB;
import net.minecraft.obf.MC_CLASSRA;
import net.minecraft.obf.MC_CLASSSA;
import net.minecraft.obf.MC_CLASSkB;

public class RegistryPredicate1_20_3 extends RegistryPredicateBase {
  public static MC_CLASSAA[] mcAAs;

  static {
    (mcAAs = new MC_CLASSAA[40])[1] = MC_CLASSCA.MC_FIELDAA;
    mcAAs[2] = MC_CLASSCA.MC_FIELDBA;
    mcAAs[3] = MC_CLASSCA.MC_FIELDCA;
    mcAAs[4] = MC_CLASSCA.MC_FIELDDA;
    mcAAs[5] = MC_CLASSCA.MC_FIELDEA;
    mcAAs[6] = MC_CLASSCA.MC_FIELDFA;
    mcAAs[7] = MC_CLASSCA.MC_FIELDGA;
    mcAAs[8] = MC_CLASSCA.MC_FIELDHA;
    mcAAs[9] = MC_CLASSCA.MC_FIELDIA;
    mcAAs[10] = MC_CLASSCA.MC_FIELDJA;
    mcAAs[11] = MC_CLASSCA.MC_FIELDKA;
    mcAAs[12] = MC_CLASSCA.MC_FIELDLA;
    mcAAs[13] = MC_CLASSCA.MC_FIELDMA;
    mcAAs[14] = MC_CLASSCA.MC_FIELDNA;
    mcAAs[15] = MC_CLASSCA.MC_FIELDOA;
    mcAAs[16] = MC_CLASSCA.MC_FIELDPA;
    mcAAs[17] = MC_CLASSCA.MC_FIELDQA;
    mcAAs[18] = MC_CLASSCA.MC_FIELDRA;
    mcAAs[19] = MC_CLASSCA.MC_FIELDSA;
    mcAAs[20] = MC_CLASSCA.MC_FIELDTA;
    mcAAs[21] = MC_CLASSCA.MC_FIELDUA;
    mcAAs[22] = MC_CLASSCA.MC_FIELDVA;
    mcAAs[23] = MC_CLASSCA.MC_FIELDWA;
    mcAAs[24] = MC_CLASSCA.MC_FIELDXA;
    mcAAs[25] = MC_CLASSCA.MC_FIELDYA;
    mcAAs[26] = MC_CLASSCA.MC_FIELDZA;
    mcAAs[27] = MC_CLASSCA.MC_FIELDaA;
    mcAAs[28] = MC_CLASSCA.MC_FIELDbA;
    mcAAs[29] = MC_CLASSCA.MC_FIELDcA;
    mcAAs[30] = MC_CLASSCA.MC_FIELDdA;
    mcAAs[31] = MC_CLASSCA.MC_FIELDeA;
    mcAAs[32] = MC_CLASSCA.MC_FIELDfA;
    mcAAs[33] = MC_CLASSCA.MC_FIELDgA;
  }

  @Override
  public ProtectedString getProtectedString(int mcAAIndex) {
    if (mcAAIndex > 0 && mcAAIndex < mcAAs.length) {
      MC_CLASSkB displayName = mcAAs[mcAAIndex].MC_METHODfC();
      return new ProtectedString(super.potionEffectAccess.findString(displayName));
    } else {
      return null;
    }
  }

  @Override
  public Object findObject(int mcAAIndex) {
    return mcAAIndex > 0 && mcAAIndex < mcAAs.length
        ? mcAAs[mcAAIndex]
        : MC_CLASSEA.MC_FIELDhA.MC_METHOD9A(mcAAIndex - 1);
  }

  @Override
  public int getInt(Object mobEffectInstance) {
    return MC_CLASSEA.MC_FIELDhA.MC_METHODCA(((MC_CLASSFA) mobEffectInstance).MC_METHODBA()) + 1;
  }

  @Override
  public Object createObject(int intValue, int intValue2, int intValue3) {
    MC_CLASSAA mobEffect;
    return (mobEffect = (MC_CLASSAA) this.findObject(intValue)) == null
        ? null
        : new MC_CLASSFA(mobEffect, intValue2, intValue3);
  }

  @Override
  public boolean matchesObject(Object livingEntity, int mcAAIndex) {
    MC_CLASSRA livingEntity2 = (MC_CLASSRA) livingEntity;
    return ((mcAAIndex > 0 && mcAAIndex < mcAAs.length)
        && (livingEntity2.MC_METHODNA(mcAAs[mcAAIndex])));
  }

  @Override
  public boolean supportsObject(Object livingEntity, int mcAAIndex) {
    MC_CLASSRA livingEntity2 = (MC_CLASSRA) livingEntity;
    return ((mcAAIndex > 0 && mcAAIndex < mcAAs.length)
        && (livingEntity2.MC_METHODOA(mcAAs[mcAAIndex])));
  }

  @Override
  public void applyObject(Object livingEntity, Object mobEffectInstance) {
    ((MC_CLASSRA) livingEntity)
        .MC_METHODpB()
            .put(((MC_CLASSFA) mobEffectInstance).MC_METHODBA(), (MC_CLASSFA) mobEffectInstance);
  }

  @Override
  public int findInt(Object clientboundRemoveMobEffectPacket) {
    MC_CLASSOB clientboundRemoveMobEffectPacket2 = (MC_CLASSOB) clientboundRemoveMobEffectPacket;

    for (int mcAAIndex = 0; mcAAIndex < mcAAs.length; mcAAIndex++) {
      if (mcAAs[mcAAIndex] == clientboundRemoveMobEffectPacket2.MC_METHODqB()) {
        return mcAAIndex;
      }
    }

    return -1;
  }

  @Override
  public Object createObject(Object livingEntity, int mcAAIndex) {
    MC_CLASSRA livingEntity2 = (MC_CLASSRA) livingEntity;
    return mcAAIndex > 0 && mcAAIndex < mcAAs.length
        ? livingEntity2.MC_METHODPA(mcAAs[mcAAIndex])
        : null;
  }

  @Override
  public boolean matchesInt(int mcAAIndex, Object value) {
    if (mcAAIndex > 0 && mcAAIndex < mcAAs.length) {
      return (mcAAs[mcAAIndex] == value);
    } else {
      return false;
    }
  }

  @Override
  public Object getObject(int mcAAIndex) {
    MC_CLASSSA mobEffectTextures;
    return (mobEffectTextures = MC_CLASSBA.MC_METHODAA().MC_METHODRA()) != null
        ? mobEffectTextures.MC_METHODSA(mcAAs[mcAAIndex])
        : null;
  }

  @Override
  public Object getObject(Object mobEffectInstance) {
    MC_CLASSSA mobEffectTextures;
    return (mobEffectTextures = MC_CLASSBA.MC_METHODAA().MC_METHODRA()) != null
        ? mobEffectTextures.MC_METHODSA(((MC_CLASSFA) mobEffectInstance).MC_METHODBA())
        : null;
  }

  @Override
  public Object findObject(Object mobEffectInstance) {
    return mobEffectInstance == null ? null : ((MC_CLASSFA) mobEffectInstance).MC_METHODBA();
  }

  @Override
  public FastArrayList getFastArrayList() {
    FastArrayList fastArrayList = new FastArrayList(3);
    MC_CLASSFA mobEffectInstance = new MC_CLASSFA(MC_CLASSCA.MC_FIELDAA, 1800, 1);
    MC_CLASSFA mobEffectInstance2 = new MC_CLASSFA(MC_CLASSCA.MC_FIELDEA, 160, 2);
    MC_CLASSFA mobEffectInstance3 = new MC_CLASSFA(MC_CLASSCA.MC_FIELDVA, 2400, 3);
    fastArrayList.matchesObject(mobEffectInstance);
    fastArrayList.matchesObject(mobEffectInstance2);
    fastArrayList.matchesObject(mobEffectInstance3);
    return fastArrayList;
  }
}
