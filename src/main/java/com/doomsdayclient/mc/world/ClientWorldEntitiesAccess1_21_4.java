package com.doomsdayclient.mc.world;

import net.minecraft.obf.MC_CLASSJB;
import net.minecraft.obf.MC_CLASSKB;

public class ClientWorldEntitiesAccess1_21_4 extends ClientWorldEntitiesAccess {
  @Override
  public void applyObject(Object clientInput, boolean flag, float floatValue) {
    ((MC_CLASSJB) clientInput).MC_METHODRC();
  }

  @Override
  public boolean supportsObject(Object clientInput) {
    return ((MC_CLASSJB) clientInput).MC_FIELDwA.MC_METHODSC();
  }

  @Override
  public void updateObject(Object clientInput, boolean flag) {
    MC_CLASSJB clientInput2;
    MC_CLASSKB keyPresses = (clientInput2 = (MC_CLASSJB) clientInput).MC_FIELDwA;
    clientInput2.MC_FIELDwA =
        new MC_CLASSKB(
            flag,
            keyPresses.MC_METHODTC(),
            keyPresses.MC_METHODUC(),
            keyPresses.MC_METHODVC(),
            keyPresses.MC_METHODWC(),
            keyPresses.MC_METHODXC(),
            keyPresses.MC_METHODYC());
  }

  @Override
  public void setObject(Object object) {
    MC_CLASSJB clientInput = (MC_CLASSJB) object;
    float floatValue = fromObject(object);
    float floatValue2 = parseFloat(object);
    clientInput.MC_FIELDwA =
        new MC_CLASSKB(
            floatValue > 0.0F,
            floatValue < 0.0F,
            floatValue2 > 0.0F,
            floatValue2 < 0.0F,
            clientInput.MC_FIELDwA.MC_METHODWC(),
            clientInput.MC_FIELDwA.MC_METHODXC(),
            clientInput.MC_FIELDwA.MC_METHODYC());
  }

  @Override
  public boolean containsObject(Object clientInput) {
    return ((MC_CLASSJB) clientInput).MC_FIELDwA.MC_METHODTC();
  }

  @Override
  public void writeObject(Object clientInput, boolean flag) {
    MC_CLASSJB clientInput2;
    MC_CLASSKB keyPresses = (clientInput2 = (MC_CLASSJB) clientInput).MC_FIELDwA;
    clientInput2.MC_FIELDwA =
        new MC_CLASSKB(
            keyPresses.MC_METHODSC(),
            flag,
            keyPresses.MC_METHODUC(),
            keyPresses.MC_METHODVC(),
            keyPresses.MC_METHODWC(),
            keyPresses.MC_METHODXC(),
            keyPresses.MC_METHODYC());
  }

  @Override
  public boolean checkObject(Object clientInput) {
    return ((MC_CLASSJB) clientInput).MC_FIELDwA.MC_METHODUC();
  }

  @Override
  public void processObject(Object clientInput, boolean flag) {
    MC_CLASSJB clientInput2;
    MC_CLASSKB keyPresses = (clientInput2 = (MC_CLASSJB) clientInput).MC_FIELDwA;
    clientInput2.MC_FIELDwA =
        new MC_CLASSKB(
            keyPresses.MC_METHODSC(),
            keyPresses.MC_METHODTC(),
            flag,
            keyPresses.MC_METHODVC(),
            keyPresses.MC_METHODWC(),
            keyPresses.MC_METHODXC(),
            keyPresses.MC_METHODYC());
  }

  @Override
  public boolean isValidObject(Object clientInput) {
    return ((MC_CLASSJB) clientInput).MC_FIELDwA.MC_METHODVC();
  }

  @Override
  public void dispatch(Object clientInput, boolean flag) {
    MC_CLASSJB clientInput2;
    MC_CLASSKB keyPresses = (clientInput2 = (MC_CLASSJB) clientInput).MC_FIELDwA;
    clientInput2.MC_FIELDwA =
        new MC_CLASSKB(
            keyPresses.MC_METHODSC(),
            keyPresses.MC_METHODTC(),
            keyPresses.MC_METHODUC(),
            flag,
            keyPresses.MC_METHODWC(),
            keyPresses.MC_METHODXC(),
            keyPresses.MC_METHODYC());
  }

  @Override
  public boolean matchesObject2(Object clientInput) {
    return ((MC_CLASSJB) clientInput).MC_FIELDwA.MC_METHODWC();
  }

  @Override
  public void applyObject2(Object clientInput, boolean flag) {
    MC_CLASSJB clientInput2;
    MC_CLASSKB keyPresses = (clientInput2 = (MC_CLASSJB) clientInput).MC_FIELDwA;
    clientInput2.MC_FIELDwA =
        new MC_CLASSKB(
            keyPresses.MC_METHODSC(),
            keyPresses.MC_METHODTC(),
            keyPresses.MC_METHODUC(),
            keyPresses.MC_METHODVC(),
            flag,
            keyPresses.MC_METHODXC(),
            keyPresses.MC_METHODYC());
  }

  @Override
  public boolean matchesObject(Object clientInput) {
    return ((MC_CLASSJB) clientInput).MC_FIELDwA.MC_METHODXC();
  }

  @Override
  public void applyObject(Object clientInput, boolean flag) {
    MC_CLASSJB clientInput2;
    MC_CLASSKB keyPresses = (clientInput2 = (MC_CLASSJB) clientInput).MC_FIELDwA;
    clientInput2.MC_FIELDwA =
        new MC_CLASSKB(
            keyPresses.MC_METHODSC(),
            keyPresses.MC_METHODTC(),
            keyPresses.MC_METHODUC(),
            keyPresses.MC_METHODVC(),
            keyPresses.MC_METHODWC(),
            flag,
            keyPresses.MC_METHODYC());
  }

  @Override
  public boolean matchesObject3(Object clientInput) {
    return ((MC_CLASSJB) clientInput).MC_FIELDwA.MC_METHODYC();
  }

  @Override
  public void applyObject3(Object clientInput, boolean flag) {
    MC_CLASSJB clientInput2;
    MC_CLASSKB keyPresses = (clientInput2 = (MC_CLASSJB) clientInput).MC_FIELDwA;
    clientInput2.MC_FIELDwA =
        new MC_CLASSKB(
            keyPresses.MC_METHODSC(),
            keyPresses.MC_METHODTC(),
            keyPresses.MC_METHODUC(),
            keyPresses.MC_METHODVC(),
            keyPresses.MC_METHODWC(),
            keyPresses.MC_METHODXC(),
            flag);
  }

  @Override
  public void applyObject(Object clientInput, Object clientInput2) {
    MC_CLASSKB entityState = ((MC_CLASSJB) clientInput).MC_FIELDwA;
    ((MC_CLASSJB) clientInput2).MC_FIELDwA =
        new MC_CLASSKB(
            entityState.MC_METHODSC(),
            entityState.MC_METHODTC(),
            entityState.MC_METHODUC(),
            entityState.MC_METHODVC(),
            entityState.MC_METHODWC(),
            entityState.MC_METHODXC(),
            entityState.MC_METHODYC());
  }

  @Override
  public float getFloat(Object clientInput) {
    return ((MC_CLASSJB) clientInput).MC_FIELDxA;
  }

  @Override
  public float findFloat(Object clientInput) {
    return ((MC_CLASSJB) clientInput).MC_FIELDyA;
  }

  @Override
  public void applyObject(Object clientInput, float forwardImpulse, float leftImpulse) {
    MC_CLASSJB clientInput2;
    (clientInput2 = (MC_CLASSJB) clientInput).MC_FIELDxA = forwardImpulse;
    clientInput2.MC_FIELDyA = leftImpulse;
  }
}
