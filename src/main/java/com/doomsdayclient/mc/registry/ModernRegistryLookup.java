package com.doomsdayclient.mc.registry;

import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.FastArrayList;
import net.minecraft.obf.MC_CLASS6B;
import net.minecraft.obf.MC_CLASSFA;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSQA;
import net.minecraft.obf.MC_CLASSVB;
import net.minecraft.obf.MC_CLASSWB;
import net.minecraft.obf.MC_CLASSXC;
import net.minecraft.obf.MC_CLASSnB;

public abstract class ModernRegistryLookup extends RegistryHolderAccess {
  public static MC_CLASSVB[] mcVBs;

  static {
    (mcVBs = new MC_CLASSVB[40])[1] = MC_CLASSWB.MC_FIELDXC;
    mcVBs[2] = MC_CLASSWB.MC_FIELDYC;
    mcVBs[3] = MC_CLASSWB.MC_FIELDZC;
    mcVBs[4] = MC_CLASSWB.MC_FIELDaC;
    mcVBs[5] = MC_CLASSWB.MC_FIELDbC;
    mcVBs[6] = MC_CLASSWB.MC_FIELDcC;
    mcVBs[7] = MC_CLASSWB.MC_FIELDdC;
    mcVBs[8] = MC_CLASSWB.MC_FIELDeC;
    mcVBs[9] = MC_CLASSWB.MC_FIELDfC;
    mcVBs[10] = MC_CLASSWB.MC_FIELDgC;
    mcVBs[11] = MC_CLASSWB.MC_FIELDhC;
    mcVBs[12] = MC_CLASSWB.MC_FIELDiC;
    mcVBs[13] = MC_CLASSWB.MC_FIELDjC;
    mcVBs[14] = MC_CLASSWB.MC_FIELDkC;
    mcVBs[15] = MC_CLASSWB.MC_FIELDAC;
    mcVBs[16] = MC_CLASSWB.MC_FIELDlC;
    mcVBs[17] = MC_CLASSWB.MC_FIELDmC;
    mcVBs[18] = MC_CLASSWB.MC_FIELDnC;
    mcVBs[19] = MC_CLASSWB.MC_FIELDoC;
    mcVBs[20] = MC_CLASSWB.MC_FIELDpC;
    mcVBs[21] = MC_CLASSWB.MC_FIELDqC;
    mcVBs[22] = MC_CLASSWB.MC_FIELDrC;
    mcVBs[23] = MC_CLASSWB.MC_FIELDsC;
    mcVBs[24] = MC_CLASSWB.MC_FIELDtC;
    mcVBs[25] = MC_CLASSWB.MC_FIELDuC;
    mcVBs[26] = MC_CLASSWB.MC_FIELDvC;
    mcVBs[27] = MC_CLASSWB.MC_FIELDwC;
    mcVBs[28] = MC_CLASSWB.MC_FIELDxC;
    mcVBs[29] = MC_CLASSWB.MC_FIELDyC;
    mcVBs[30] = MC_CLASSWB.MC_FIELDzC;
    mcVBs[31] = MC_CLASSWB.MC_FIELD1C;
    mcVBs[32] = MC_CLASSWB.MC_FIELD2C;
  }

  @Override
  public ProtectedString getProtectedString(int mcVBIndex) {
    if (mcVBIndex > 0 && mcVBIndex < mcVBs.length) {
      MC_CLASSFA displayName = mcVBs[mcVBIndex].MC_METHODmH();
      return new ProtectedString(super.potionEffectAccess.findString(displayName));
    } else {
      return null;
    }
  }

  @Override
  public Object findObject(int intValue) {
    return MC_CLASSVB.MC_METHODlC(intValue);
  }

  @Override
  public int getInt(Object mobEffectInstance) {
    return MC_CLASSVB.MC_METHODmC(((MC_CLASSnB) mobEffectInstance).MC_METHODLF());
  }

  @Override
  public Object createObject(int intValue, int intValue2, int intValue3) {
    MC_CLASSVB mobEffect;
    return (mobEffect = (MC_CLASSVB) this.findObject(intValue)) == null
        ? null
        : new MC_CLASSnB(mobEffect, intValue2, intValue3);
  }

  @Override
  public boolean matchesObject(Object livingEntity, int mcVBIndex) {
    MC_CLASSHA livingEntity2 = (MC_CLASSHA) livingEntity;
    return ((mcVBIndex > 0 && mcVBIndex < mcVBs.length)
        && (livingEntity2.MC_METHODMF(mcVBs[mcVBIndex])));
  }

  @Override
  public boolean supportsObject(Object livingEntity, int mcVBIndex) {
    MC_CLASSHA livingEntity2 = (MC_CLASSHA) livingEntity;
    return ((mcVBIndex > 0 && mcVBIndex < mcVBs.length)
        && (livingEntity2.MC_METHODNF(mcVBs[mcVBIndex])));
  }

  @Override
  public Object createObject(Object livingEntity, int mcVBIndex) {
    MC_CLASSHA livingEntity2 = (MC_CLASSHA) livingEntity;
    return mcVBIndex > 0 && mcVBIndex < mcVBs.length
        ? livingEntity2.MC_METHODOF(mcVBs[mcVBIndex])
        : null;
  }

  @Override
  public void applyObject(Object livingEntity, Object mobEffectInstance) {
    ((MC_CLASSHA) livingEntity)
        .MC_METHODaG()
            .put(((MC_CLASSnB) mobEffectInstance).MC_METHODLF(), (MC_CLASSnB) mobEffectInstance);
  }

  @Override
  public int findInt(Object clientboundRemoveMobEffectPacket) {
    MC_CLASSXC clientboundRemoveMobEffectPacket2 = (MC_CLASSXC) clientboundRemoveMobEffectPacket;

    for (int mcVBIndex = 0; mcVBIndex < mcVBs.length; mcVBIndex++) {
      if (mcVBs[mcVBIndex] == clientboundRemoveMobEffectPacket2.MC_METHODbG()) {
        return mcVBIndex;
      }
    }

    return -1;
  }

  @Override
  public boolean matchesInt(int mcVBIndex, Object value) {
    if (mcVBIndex > 0 && mcVBIndex < mcVBs.length) {
      return (mcVBs[mcVBIndex] == value);
    } else {
      return false;
    }
  }

  @Override
  public Object getObject(int mcVBIndex) {
    MC_CLASS6B mobEffectTextures;
    return (mobEffectTextures = MC_CLASSQA.MC_METHODDA().MC_METHODPF()) != null
        ? mobEffectTextures.MC_METHODQF(mcVBs[mcVBIndex])
        : null;
  }

  @Override
  public Object getObject(Object mobEffectInstance) {
    MC_CLASS6B mobEffectTextures;
    return (mobEffectTextures = MC_CLASSQA.MC_METHODDA().MC_METHODPF()) != null
        ? mobEffectTextures.MC_METHODQF(((MC_CLASSnB) mobEffectInstance).MC_METHODLF())
        : null;
  }

  @Override
  public Object findObject(Object mobEffectInstance) {
    return mobEffectInstance == null ? null : ((MC_CLASSnB) mobEffectInstance).MC_METHODLF();
  }

  @Override
  public FastArrayList getFastArrayList() {
    FastArrayList fastArrayList = new FastArrayList(3);
    MC_CLASSnB mobEffectInstance = new MC_CLASSnB(MC_CLASSWB.MC_FIELDXC, 1800, 1);
    MC_CLASSnB mobEffectInstance2 = new MC_CLASSnB(MC_CLASSWB.MC_FIELDbC, 160, 2);
    MC_CLASSnB mobEffectInstance3 = new MC_CLASSnB(MC_CLASSWB.MC_FIELDrC, 2400, 3);
    fastArrayList.matchesObject(mobEffectInstance);
    fastArrayList.matchesObject(mobEffectInstance2);
    fastArrayList.matchesObject(mobEffectInstance3);
    return fastArrayList;
  }
}
