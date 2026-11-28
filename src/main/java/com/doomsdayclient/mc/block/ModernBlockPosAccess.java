package com.doomsdayclient.mc.block;

import com.doomsdayclient.mc.physics.BoundingBoxAccess;
import com.doomsdayclient.module.helper.ClientSessionStateAdapter;
import com.doomsdayclient.util.memory.UnsafeMemory;
import net.minecraft.obf.MC_CLASS.A;
import net.minecraft.obf.MC_CLASS6C;
import net.minecraft.obf.MC_CLASS9B;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSDG;
import net.minecraft.obf.MC_CLASSDI;
import net.minecraft.obf.MC_CLASSFE;
import net.minecraft.obf.MC_CLASSFI;
import net.minecraft.obf.MC_CLASSII;
import net.minecraft.obf.MC_CLASSJI;
import net.minecraft.obf.MC_CLASSLI;
import net.minecraft.obf.MC_CLASSMI;
import net.minecraft.obf.MC_CLASSNC;
import net.minecraft.obf.MC_CLASSRD;
import net.minecraft.obf.MC_CLASSVA;
import net.minecraft.obf.MC_CLASSVF;
import net.minecraft.obf.MC_CLASS_A;

public abstract class ModernBlockPosAccess extends MutableBlockPosAccess {
  public MC_CLASSAA mcAA2 = MC_CLASSAA.MC_METHODuA();
  public static final MC_CLASS6C[] MC6CS =
      new MC_CLASS6C[] {
        MC_CLASSRD.MC_FIELDjF,
        MC_CLASSRD.MC_FIELDiF,
        MC_CLASSRD.MC_FIELDlF,
        MC_CLASSRD.MC_FIELDkF,
        MC_CLASSRD.MC_FIELDhF,
        MC_CLASSRD.MC_FIELDrH,
        MC_CLASSRD.MC_FIELDcF,
        MC_CLASSRD.MC_FIELDbF,
        MC_CLASSRD.MC_FIELDeF,
        MC_CLASSRD.MC_FIELDdF,
        MC_CLASSRD.MC_FIELDaF,
        MC_CLASSRD.MC_FIELDsH,
        MC_CLASSRD.MC_FIELDpF,
        MC_CLASSRD.MC_FIELDoF,
        MC_CLASSRD.MC_FIELDrF,
        MC_CLASSRD.MC_FIELDqF,
        MC_CLASSRD.MC_FIELDnF,
        MC_CLASSRD.MC_FIELDtH,
        MC_CLASSRD.MC_FIELDvF,
        MC_CLASSRD.MC_FIELDuF,
        MC_CLASSRD.MC_FIELDxF,
        MC_CLASSRD.MC_FIELDwF,
        MC_CLASSRD.MC_FIELDtF,
        MC_CLASSRD.MC_FIELDuH
      };
  public final MC_CLASSNC mcNC = new MC_CLASSNC();

  @Override
  public void setBoolean(boolean booleanValue) {}

  @Override
  public Object parseObject(Object entity) {
    return MC_CLASSDI.MC_METHODLQ((MC_CLASSVA) entity);
  }

  @Override
  public float getFloat(Object entity) {
    return (float) ((MC_CLASSVA) entity).MC_FIELDvH;
  }

  @Override
  public void updateObject(Object entity, float fallDistance) {
    ((MC_CLASSVA) entity).MC_FIELDvH = fallDistance;
  }

  @Override
  public Object createObject(
      ClientSessionStateAdapter clientSessionStateAdapter, Object itemStack) {
    Object value;
    return (value = ((MC_CLASS_A) itemStack).MC_METHODOQ(MC_CLASSII.MC_FIELDxH)) == null
            && (value = ((MC_CLASS_A) itemStack).MC_METHODOQ(MC_CLASSII.MC_FIELDyH)) == null
        ? ((MC_CLASS_A) itemStack).MC_METHODlB()
        : value;
  }

  @Override
  public boolean matchesClientSessionState(
      ClientSessionStateAdapter clientSessionStateAdapter, Object value, Object itemStack) {
    MC_CLASS_A itemStack2;
    if ((itemStack2 = (MC_CLASS_A) itemStack).MC_METHODHC()) {
      return true;
    } else {
      this.mcAA2
          .MC_METHODMQ()
          .MC_METHODNQ(
              this.mcNC, itemStack2, MC_CLASSFI.MC_FIELDwH, this.mcAA2.MC_FIELDiB, null, 0);
      return this.mcNC.MC_METHODPQ();
    }
  }

  @Override
  public boolean containsObject(Object item) {
    if (item instanceof MC_CLASS_A) {
      item = ((MC_CLASS_A) item).MC_METHODlB();
    }

    return (!(item != MC_CLASSRD.MC_FIELDzH
        && item != MC_CLASSRD.MC_FIELD1H
        && item != MC_CLASSRD.MC_FIELD2H
        && item != MC_CLASSRD.MC_FIELD3H
        && item != MC_CLASSRD.MC_FIELD4H
        && item != MC_CLASSRD.MC_FIELD5H));
  }

  @Override
  public void setObject(Object object) {
    ((A) object).MC_METHODQQ();
  }

  @Override
  public boolean matchesObject(Object value) {
    return (!(value != MC_CLASSDG.MC_FIELD6H && value != MC_CLASSDG.MC_FIELDEF));
  }

  @Override
  public boolean supportsObject(Object item) {
    if (item instanceof MC_CLASS_A) {
      MC_CLASSJI equippable = (MC_CLASSJI) ((MC_CLASS_A) item).MC_METHODOQ(MC_CLASSII.MC_FIELD7H);
      item = ((MC_CLASS_A) item).MC_METHODlB();
      MC_CLASSVF equipmentSlot;
      if (equippable != null
          && item != MC_CLASSRD.MC_FIELD8H
          && item != MC_CLASSRD.MC_FIELDfF
          && item != MC_CLASSRD.MC_FIELD9H
          && item != MC_CLASSRD.MC_FIELD0H
          && item != MC_CLASSRD.MC_FIELD$H
          && item != MC_CLASSRD.MC_FIELD_H
          && item != MC_CLASSRD.MC_FIELDAI
          && ((equipmentSlot = equippable.MC_METHODRQ()) == MC_CLASSVF.MC_FIELDgF
              || equipmentSlot == MC_CLASSVF.MC_FIELDmF
              || equipmentSlot == MC_CLASSVF.MC_FIELDZF
              || equipmentSlot == MC_CLASSVF.MC_FIELDsF)) {
        return true;
      }
    }

    return (UnsafeMemory.createInt(MC6CS, item) >= 0);
  }

  @Override
  public boolean isValid() {
    return (this.mcAA2.MC_FIELDBI.MC_METHODSQ(MC_CLASSLI.MC_FIELDCI) != MC_CLASSMI.MC_FIELDDI);
  }

  @Override
  public Object fromObject(Object clientboundAddEntityPacket) {
    return ((MC_CLASSFE) clientboundAddEntityPacket).MC_METHODTQ();
  }

  @Override
  public void applyObject(Object value, Object value2) {
    BoundingBoxAccess.processObject(value, value2);
  }

  @Override
  public float createFloat(Object abstractClientPlayer, float floatValue) {
    return ((MC_CLASS9B) abstractClientPlayer).MC_METHODUQ().MC_METHODVQ(floatValue);
  }

  @Override
  public float computeFloat(Object abstractClientPlayer, float floatValue) {
    return ((MC_CLASS9B) abstractClientPlayer).MC_METHODUQ().MC_METHODWQ(floatValue);
  }

  @Override
  public void applyObject(
      Object value,
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      float floatValue,
      float floatValue2,
      Object value2,
      Object value3,
      int intValue) {}

  @Override
  public void applyObject(
      Object value,
      Object value2,
      Object value3,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {}
}
