package com.doomsdayclient.mc.block;

import com.doomsdayclient.mc.physics.BoundingBoxAccess;
import java.util.Optional;
import net.minecraft.obf.MC_CLASS7E;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSJC;
import net.minecraft.obf.MC_CLASSRD;
import net.minecraft.obf.MC_CLASSYC;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASSjE;
import net.minecraft.obf.MC_CLASSkE;
import net.minecraft.obf.MC_CLASSmE;
import net.minecraft.obf.MC_CLASSnH;
import net.minecraft.obf.MC_CLASSqB;
import net.minecraft.obf.MC_CLASSxA;
import net.minecraft.obf.MC_CLASSxD;
import net.minecraft.obf.MC_CLASSzA;

public abstract class MutableBlockPosAccess extends BlockPosAccess implements Runnable {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();

  @Override
  public void applyObject(Object renderSection, int intValue, int intValue2, int intValue3) {
    ((MC_CLASSqB) renderSection)
        .MC_METHODYQ(MC_CLASSJC.MC_METHODXQ(intValue, intValue2, intValue3));
  }

  @Override
  public boolean isValidObject(Object success) {
    return (success instanceof MC_CLASSnH
        && BoundingBoxAccess.matchesObject13(((MC_CLASSnH) success).MC_METHODZQ()));
  }

  @Override
  public Object createObject(boolean flag, boolean flag2) {
    return new MC_CLASSxA(flag, flag2);
  }

  @Override
  public Object createObject(float floatValue, float floatValue2, boolean flag, boolean flag2) {
    return new MC_CLASSmE(floatValue, floatValue2, flag, flag2);
  }

  @Override
  public Object createObject(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      float floatValue,
      float floatValue2,
      boolean flag,
      boolean flag2) {
    return new MC_CLASSkE(
        doubleValue, doubleValue2, doubleValue3, floatValue, floatValue2, flag, flag2);
  }

  @Override
  public Object createObject(
      double doubleValue, double doubleValue2, double doubleValue3, boolean flag, boolean flag2) {
    return new MC_CLASSjE(doubleValue, doubleValue2, doubleValue3, flag, flag2);
  }

  @Override
  public boolean checkObject(Object value) {
    return (value instanceof MC_CLASSnH);
  }

  @Override
  public double getDouble(Object clientboundExplodePacket) {
    Optional optional;
    return !(optional = ((MC_CLASSzA) clientboundExplodePacket).MC_METHOD6F()).isPresent()
        ? 0.0
        : ((MC_CLASSDA) optional.get()).MC_FIELDlA;
  }

  @Override
  public double findDouble(Object clientboundExplodePacket) {
    Optional optional;
    return !(optional = ((MC_CLASSzA) clientboundExplodePacket).MC_METHOD6F()).isPresent()
        ? 0.0
        : ((MC_CLASSDA) optional.get()).MC_FIELDnA;
  }

  @Override
  public Object getObject5() {
    return MC_CLASS7E.MC_FIELDEI;
  }

  @Override
  public float parseFloat(Object item) {
    if (item instanceof MC_CLASS_A) {
      item = ((MC_CLASS_A) item).MC_METHODlB();
    }

    if (item == MC_CLASSRD.MC_FIELDsH
        || item == MC_CLASSRD.MC_FIELDrH
        || item == MC_CLASSRD.MC_FIELDtH
        || item == MC_CLASSRD.MC_FIELDuH) {
      return 3.0F;
    } else {
      return item != MC_CLASSRD.MC_FIELDaF
              && item != MC_CLASSRD.MC_FIELDhF
              && item != MC_CLASSRD.MC_FIELDnF
              && item != MC_CLASSRD.MC_FIELDtF
          ? 0.0F
          : 2.0F;
    }
  }

  @Override
  public float findFloat(Object item) {
    if (item instanceof MC_CLASS_A) {
      item = ((MC_CLASS_A) item).MC_METHODlB();
    }

    if (item == MC_CLASSRD.MC_FIELDxF || item == MC_CLASSRD.MC_FIELDeF) {
      return 1.0F;
    } else if (item == MC_CLASSRD.MC_FIELDrF) {
      return 2.0F;
    } else if (item == MC_CLASSRD.MC_FIELDlF) {
      return 3.0F;
    } else if (item == MC_CLASSRD.MC_FIELDvF) {
      return 1.0F;
    } else if (item == MC_CLASSRD.MC_FIELDcF) {
      return 2.0F;
    } else if (item == MC_CLASSRD.MC_FIELDpF) {
      return 4.0F;
    } else if (item == MC_CLASSRD.MC_FIELDjF) {
      return 5.0F;
    } else if (item == MC_CLASSRD.MC_FIELDuF) {
      return 2.0F;
    } else if (item == MC_CLASSRD.MC_FIELDbF) {
      return 2.0F;
    } else if (item == MC_CLASSRD.MC_FIELDoF) {
      return 5.0F;
    } else if (item == MC_CLASSRD.MC_FIELDiF) {
      return 6.0F;
    } else if (item == MC_CLASSRD.MC_FIELDwF) {
      return 1.0F;
    } else if (item == MC_CLASSRD.MC_FIELDdF) {
      return 2.0F;
    } else if (item == MC_CLASSRD.MC_FIELDqF) {
      return 3.0F;
    } else if (item == MC_CLASSRD.MC_FIELDkF) {
      return 5.0F;
    } else if (item == MC_CLASSRD.MC_FIELDtF || item == MC_CLASSRD.MC_FIELDuH) {
      return 3.0F;
    } else if (item == MC_CLASSRD.MC_FIELDaF || item == MC_CLASSRD.MC_FIELDsH) {
      return 3.0F;
    } else if (item == MC_CLASSRD.MC_FIELDnF || item == MC_CLASSRD.MC_FIELDtH) {
      return 6.0F;
    } else if (item == MC_CLASSRD.MC_FIELDhF || item == MC_CLASSRD.MC_FIELDrH) {
      return 8.0F;
    } else {
      return item == MC_CLASSRD.MC_FIELDfF ? 2.0F : 0.0F;
    }
  }

  @Override
  public Object createObject(
      Object value, double doubleValue, double doubleValue2, double doubleValue3) {
    return null;
  }

  @Override
  public Object createObject(
      Object value,
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      float floatValue) {
    return null;
  }

  @Override
  public Object lookupObject(Object clientboundEntityPositionSyncPacket) {
    return BoundingBoxAccess.getObject5((MC_CLASSxD) clientboundEntityPositionSyncPacket);
  }

  @Override
  public Object createObject(Object clientboundEntityPositionSyncPacket) {
    MC_CLASSxD clientboundEntityPositionSyncPacket2 =
        (MC_CLASSxD) clientboundEntityPositionSyncPacket;
    return new MC_CLASSYC(
        BoundingBoxAccess.getFloat3(clientboundEntityPositionSyncPacket2),
        BoundingBoxAccess.getFloat4(clientboundEntityPositionSyncPacket2));
  }

  @Override
  public void run() {}
}
