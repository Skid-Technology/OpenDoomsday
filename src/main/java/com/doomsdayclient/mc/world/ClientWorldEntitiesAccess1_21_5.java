package com.doomsdayclient.mc.world;

import com.doomsdayclient.event.listener.UpdatePlayerMoveListener;
import com.doomsdayclient.module.helper.ClientSessionStateAdapter;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSYC;
import net.minecraft.obf.MC_CLASSoB;
import net.minecraft.obf.MC_CLASSuG;

public class ClientWorldEntitiesAccess1_21_5 extends ClientWorldEntitiesAccess {
  public MC_CLASSuG mcuG = new MC_CLASSuG(true, false, false, false, false, false, false);
  public MC_CLASSuG mcuG2 = new MC_CLASSuG(true, false, true, false, false, false, false);
  public MC_CLASSuG mcuG3 = new MC_CLASSuG(true, false, false, true, false, false, false);
  public MC_CLASSuG mcuG4 = new MC_CLASSuG(false, true, false, false, false, false, false);
  public MC_CLASSuG mcuG5 = new MC_CLASSuG(false, true, true, false, false, false, false);
  public MC_CLASSuG mcuG6 = new MC_CLASSuG(false, true, false, true, false, false, false);
  public MC_CLASSuG mcuG7 = new MC_CLASSuG(false, false, true, false, false, false, false);
  public MC_CLASSuG mcuG8 = new MC_CLASSuG(false, false, false, true, false, false, false);
  public MC_CLASSuG mcuG9 = new MC_CLASSuG(false, false, false, false, false, false, false);
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();

  @Override
  public void applyObject(Object clientInput, boolean flag, float floatValue) {
    ((MC_CLASSoB) clientInput).MC_METHODrO();
  }

  @Override
  public boolean supportsObject(Object clientInput) {
    return ((MC_CLASSoB) clientInput).MC_FIELDFG.MC_METHODbM();
  }

  @Override
  public void setObject(Object object) {
    MC_CLASSoB clientInput = (MC_CLASSoB) object;
    float floatValue = fromObject(object);
    float floatValue2 = parseFloat(object);
    clientInput.MC_FIELDFG =
        new MC_CLASSuG(
            floatValue > 0.0F,
            floatValue < 0.0F,
            floatValue2 > 0.0F,
            floatValue2 < 0.0F,
            clientInput.MC_FIELDFG.MC_METHODfM(),
            clientInput.MC_FIELDFG.MC_METHODaM(),
            clientInput.MC_FIELDFG.MC_METHODgM());
  }

  @Override
  public void updateObject(Object clientInput, boolean flag) {
    MC_CLASSoB clientInput2;
    MC_CLASSuG keyPresses = (clientInput2 = (MC_CLASSoB) clientInput).MC_FIELDFG;
    clientInput2.MC_FIELDFG =
        new MC_CLASSuG(
            flag,
            keyPresses.MC_METHODcM(),
            keyPresses.MC_METHODdM(),
            keyPresses.MC_METHODeM(),
            keyPresses.MC_METHODfM(),
            keyPresses.MC_METHODaM(),
            keyPresses.MC_METHODgM());
  }

  @Override
  public boolean containsObject(Object clientInput) {
    return ((MC_CLASSoB) clientInput).MC_FIELDFG.MC_METHODcM();
  }

  @Override
  public void writeObject(Object clientInput, boolean flag) {
    MC_CLASSoB clientInput2;
    MC_CLASSuG keyPresses = (clientInput2 = (MC_CLASSoB) clientInput).MC_FIELDFG;
    clientInput2.MC_FIELDFG =
        new MC_CLASSuG(
            keyPresses.MC_METHODbM(),
            flag,
            keyPresses.MC_METHODdM(),
            keyPresses.MC_METHODeM(),
            keyPresses.MC_METHODfM(),
            keyPresses.MC_METHODaM(),
            keyPresses.MC_METHODgM());
  }

  @Override
  public boolean checkObject(Object clientInput) {
    return ((MC_CLASSoB) clientInput).MC_FIELDFG.MC_METHODdM();
  }

  @Override
  public void processObject(Object clientInput, boolean flag) {
    MC_CLASSoB clientInput2;
    MC_CLASSuG keyPresses = (clientInput2 = (MC_CLASSoB) clientInput).MC_FIELDFG;
    clientInput2.MC_FIELDFG =
        new MC_CLASSuG(
            keyPresses.MC_METHODbM(),
            keyPresses.MC_METHODcM(),
            flag,
            keyPresses.MC_METHODeM(),
            keyPresses.MC_METHODfM(),
            keyPresses.MC_METHODaM(),
            keyPresses.MC_METHODgM());
  }

  @Override
  public boolean isValidObject(Object clientInput) {
    return ((MC_CLASSoB) clientInput).MC_FIELDFG.MC_METHODeM();
  }

  @Override
  public void dispatch(Object clientInput, boolean flag) {
    MC_CLASSoB clientInput2;
    MC_CLASSuG keyPresses = (clientInput2 = (MC_CLASSoB) clientInput).MC_FIELDFG;
    clientInput2.MC_FIELDFG =
        new MC_CLASSuG(
            keyPresses.MC_METHODbM(),
            keyPresses.MC_METHODcM(),
            keyPresses.MC_METHODdM(),
            flag,
            keyPresses.MC_METHODfM(),
            keyPresses.MC_METHODaM(),
            keyPresses.MC_METHODgM());
  }

  @Override
  public boolean matchesObject2(Object clientInput) {
    return ((MC_CLASSoB) clientInput).MC_FIELDFG.MC_METHODfM();
  }

  @Override
  public void applyObject2(Object clientInput, boolean flag) {
    MC_CLASSoB clientInput2;
    MC_CLASSuG keyPresses = (clientInput2 = (MC_CLASSoB) clientInput).MC_FIELDFG;
    clientInput2.MC_FIELDFG =
        new MC_CLASSuG(
            keyPresses.MC_METHODbM(),
            keyPresses.MC_METHODcM(),
            keyPresses.MC_METHODdM(),
            keyPresses.MC_METHODeM(),
            flag,
            keyPresses.MC_METHODaM(),
            keyPresses.MC_METHODgM());
  }

  @Override
  public boolean matchesObject(Object clientInput) {
    return ((MC_CLASSoB) clientInput).MC_FIELDFG.MC_METHODaM();
  }

  @Override
  public void applyObject(Object clientInput, boolean flag) {
    MC_CLASSoB clientInput2;
    MC_CLASSuG keyPresses = (clientInput2 = (MC_CLASSoB) clientInput).MC_FIELDFG;
    clientInput2.MC_FIELDFG =
        new MC_CLASSuG(
            keyPresses.MC_METHODbM(),
            keyPresses.MC_METHODcM(),
            keyPresses.MC_METHODdM(),
            keyPresses.MC_METHODeM(),
            keyPresses.MC_METHODfM(),
            flag,
            keyPresses.MC_METHODgM());
  }

  @Override
  public boolean matchesObject3(Object clientInput) {
    return ((MC_CLASSoB) clientInput).MC_FIELDFG.MC_METHODgM();
  }

  @Override
  public void applyObject3(Object clientInput, boolean flag) {
    MC_CLASSoB clientInput2;
    MC_CLASSuG keyPresses = (clientInput2 = (MC_CLASSoB) clientInput).MC_FIELDFG;
    clientInput2.MC_FIELDFG =
        new MC_CLASSuG(
            keyPresses.MC_METHODbM(),
            keyPresses.MC_METHODcM(),
            keyPresses.MC_METHODdM(),
            keyPresses.MC_METHODeM(),
            keyPresses.MC_METHODfM(),
            keyPresses.MC_METHODaM(),
            flag);
  }

  @Override
  public void applyObject(Object clientInput, Object clientInput2) {
    MC_CLASSuG entityState = ((MC_CLASSoB) clientInput).MC_FIELDFG;
    ((MC_CLASSoB) clientInput2).MC_FIELDFG =
        new MC_CLASSuG(
            entityState.MC_METHODbM(),
            entityState.MC_METHODcM(),
            entityState.MC_METHODdM(),
            entityState.MC_METHODeM(),
            entityState.MC_METHODfM(),
            entityState.MC_METHODaM(),
            entityState.MC_METHODgM());
  }

  @Override
  public float getFloat(Object clientInput) {
    return ((MC_CLASSoB) clientInput).MC_METHODsO().MC_FIELDaC;
  }

  @Override
  public float findFloat(Object clientInput) {
    return ((MC_CLASSoB) clientInput).MC_METHODsO().MC_FIELDbC;
  }

  private MC_CLASSuG createMcuG(float floatValue, float floatValue2) {
    if (floatValue > 0.0F) {
      if (floatValue2 > 0.0F) {
        return this.mcuG2;
      } else {
        return floatValue2 < 0.0F ? this.mcuG3 : this.mcuG;
      }
    } else if (floatValue < 0.0F) {
      if (floatValue2 > 0.0F) {
        return this.mcuG5;
      } else {
        return floatValue2 < 0.0F ? this.mcuG6 : this.mcuG4;
      }
    } else if (floatValue2 > 0.0F) {
      return this.mcuG7;
    } else {
      return floatValue2 < 0.0F ? this.mcuG8 : this.mcuG9;
    }
  }

  @Override
  public void applyObject(Object clientInput, float floatValue, float floatValue2) {
    MC_CLASSoB clientInput2;
    MC_CLASSuG keyPresses = (clientInput2 = (MC_CLASSoB) clientInput).MC_FIELDFG;
    MC_CLASSuG keyPresses2 = this.createMcuG(floatValue, floatValue2);
    if (floatValue < 0.0F) {
      floatValue = -1.0F;
    } else if (floatValue > 0.0F) {
      floatValue = 1.0F;
    }

    if (floatValue2 < 0.0F) {
      floatValue2 = -1.0F;
    } else if (floatValue2 > 0.0F) {
      floatValue2 = 1.0F;
    }

    MC_CLASSYC vec2 = new MC_CLASSYC(floatValue2, floatValue).MC_METHODtO();
    boolean down = this.mcAA.MC_FIELDxB.MC_FIELD0C.MC_METHODeC();
    boolean down2 = this.mcAA.MC_FIELDxB.MC_FIELDDD.MC_METHODeC();
    boolean down3 = this.mcAA.MC_FIELDxB.MC_FIELDED.MC_METHODeC();
    boolean down4 = this.mcAA.MC_FIELDxB.MC_FIELDFD.MC_METHODeC();
    this.mcAA.MC_FIELDxB.MC_FIELD0C.MC_METHODJC(keyPresses2.MC_METHODbM());
    this.mcAA.MC_FIELDxB.MC_FIELDDD.MC_METHODJC(keyPresses2.MC_METHODcM());
    this.mcAA.MC_FIELDxB.MC_FIELDED.MC_METHODJC(keyPresses2.MC_METHODdM());
    this.mcAA.MC_FIELDxB.MC_FIELDFD.MC_METHODJC(keyPresses2.MC_METHODeM());
    clientInput2.MC_FIELDFG = keyPresses2;
    UpdatePlayerMoveListener.enabled = true;

    try {
      clientInput2.MC_METHODrO();
      MC_CLASSYC moveVector;
      if (((moveVector = clientInput2.MC_METHODsO()).MC_FIELDbC != vec2.MC_FIELDbC
              || moveVector.MC_FIELDaC != vec2.MC_FIELDaC)
          && ClientSessionStateAdapter.unsafeFieldAccessor5 != null) {
        ClientSessionStateAdapter.unsafeFieldAccessor5.writeObject(clientInput2, vec2);
      }
    } finally {
      UpdatePlayerMoveListener.enabled = false;
    }

    this.mcAA.MC_FIELDxB.MC_FIELD0C.MC_METHODJC(down);
    this.mcAA.MC_FIELDxB.MC_FIELDDD.MC_METHODJC(down2);
    this.mcAA.MC_FIELDxB.MC_FIELDED.MC_METHODJC(down3);
    this.mcAA.MC_FIELDxB.MC_FIELDFD.MC_METHODJC(down4);
    clientInput2.MC_FIELDFG = keyPresses;
  }
}
