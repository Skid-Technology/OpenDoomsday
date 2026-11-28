package com.doomsdayclient.mc.physics;

import net.minecraft.obf.MC_CLASS9B;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSQD;
import net.minecraft.obf.MC_CLASSRB;
import net.minecraft.obf.MC_CLASSRD;
import net.minecraft.obf.MC_CLASSTD;
import net.minecraft.obf.MC_CLASSUD;
import net.minecraft.obf.MC_CLASSVD;
import net.minecraft.obf.MC_CLASSWD;
import net.minecraft.obf.MC_CLASSdA;
import net.minecraft.obf.MC_CLASSoA;
import net.minecraft.obf.MC_CLASSsB;

public abstract class LegacyBoundingBoxAccess extends BoundingBoxAccess {
  public MC_CLASSLA mcLA = MC_CLASSLA.MC_METHODBA();

  @Override
  public boolean supportsObject(Object value) {
    return value instanceof MC_CLASSoA;
  }

  @Override
  public boolean containsObject(Object value) {
    return value instanceof MC_CLASSTD;
  }

  @Override
  public boolean checkObject(Object value) {
    return value instanceof MC_CLASSUD;
  }

  @Override
  public boolean isValidObject(Object value) {
    return value instanceof MC_CLASS9B;
  }

  @Override
  public void setObject(Object object) {
    this.mcLA.MC_FIELDLA.MC_METHODQA((MC_CLASSdA) object);
  }

  @Override
  public void applyObject(Object interactionHand) {
    this.mcLA.MC_FIELDLA.MC_METHODQA((MC_CLASSdA) interactionHand);
  }

  @Override
  public boolean matchesObject2(Object value) {
    return value instanceof MC_CLASSVD;
  }

  @Override
  public int createInt(Object clientboundAnimatePacket) {
    if (clientboundAnimatePacket instanceof MC_CLASSWD) {
      int action;
      if ((action = ((MC_CLASSWD) clientboundAnimatePacket).MC_METHODgH()) == 0) {
        return 1;
      }

      if (action == 3) {
        return 2;
      }
    }

    return 0;
  }

  @Override
  public int lookupInt(Object clientboundAnimatePacket) {
    return ((MC_CLASSWD) clientboundAnimatePacket).MC_METHODhH();
  }

  @Override
  public void onObject(Object livingEntity) {
    MC_CLASSRB livingEntity2;
    (livingEntity2 = (MC_CLASSRB) livingEntity).MC_FIELDqC = false;
    livingEntity2.MC_FIELDrC = 0;
    livingEntity2.MC_FIELDsC = 0.0F;
    livingEntity2.MC_FIELDtC = 0.0F;
  }

  @Override
  public void writeObject(Object livingEntity) {
    ((MC_CLASSRB) livingEntity).MC_FIELDtC = ((MC_CLASSRB) livingEntity).MC_FIELDsC;
  }

  @Override
  public Object findObject(Object serverboundUseItemPacket) {
    return ((MC_CLASSRD) serverboundUseItemPacket).MC_METHODiH();
  }

  @Override
  public Object parseObject(Object serverboundUseItemOnPacket) {
    return ((MC_CLASSQD) serverboundUseItemOnPacket).MC_METHODjH();
  }

  @Override
  public Object createObject(Object serverboundUseItemOnPacket) {
    return ((MC_CLASSQD) serverboundUseItemOnPacket).MC_METHODkH();
  }

  @Override
  public void updateObject(Object interactionHand) {
    this.mcLA.MC_FIELD9A.MC_FIELDuC.MC_METHODlH((MC_CLASSdA) interactionHand);
  }

  @Override
  public void setObject2(Object object2) {
    ((MC_CLASSsB) object2).MC_METHODmH();
  }

  @Override
  public boolean matchesObject3(Object window) {
    return ((MC_CLASSsB) window).MC_METHODnH();
  }
}
