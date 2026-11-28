package com.doomsdayclient.mc.world;

import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSDA;

public class ClientWorldEntitiesAccess1_21_2 extends ClientWorldEntitiesAccess {
  @Override
  public void applyObject(Object clientInput, boolean flag, float floatValue) {
    ((MC_CLASSCA) clientInput).MC_METHODAA(flag, floatValue);
  }

  @Override
  public boolean supportsObject(Object clientInput) {
    return ((MC_CLASSCA) clientInput).MC_FIELDBA.MC_METHODBA();
  }

  @Override
  public void updateObject(Object clientInput, boolean flag) {
    MC_CLASSCA clientInput2;
    MC_CLASSDA keyPresses = (clientInput2 = (MC_CLASSCA) clientInput).MC_FIELDBA;
    clientInput2.MC_FIELDBA =
        new MC_CLASSDA(
            flag,
            keyPresses.MC_METHODCA(),
            keyPresses.MC_METHODDA(),
            keyPresses.MC_METHODEA(),
            keyPresses.MC_METHODFA(),
            keyPresses.MC_METHODGA(),
            keyPresses.MC_METHODHA());
  }

  @Override
  public void setObject(Object object) {
    MC_CLASSCA clientInput = (MC_CLASSCA) object;
    float floatValue = fromObject(object);
    float floatValue2 = parseFloat(object);
    clientInput.MC_FIELDBA =
        new MC_CLASSDA(
            floatValue > 0.0F,
            floatValue < 0.0F,
            floatValue2 > 0.0F,
            floatValue2 < 0.0F,
            clientInput.MC_FIELDBA.MC_METHODFA(),
            clientInput.MC_FIELDBA.MC_METHODGA(),
            clientInput.MC_FIELDBA.MC_METHODHA());
  }

  @Override
  public boolean containsObject(Object clientInput) {
    return ((MC_CLASSCA) clientInput).MC_FIELDBA.MC_METHODCA();
  }

  @Override
  public void writeObject(Object clientInput, boolean flag) {
    MC_CLASSCA clientInput2;
    MC_CLASSDA keyPresses = (clientInput2 = (MC_CLASSCA) clientInput).MC_FIELDBA;
    clientInput2.MC_FIELDBA =
        new MC_CLASSDA(
            keyPresses.MC_METHODBA(),
            flag,
            keyPresses.MC_METHODDA(),
            keyPresses.MC_METHODEA(),
            keyPresses.MC_METHODFA(),
            keyPresses.MC_METHODGA(),
            keyPresses.MC_METHODHA());
  }

  @Override
  public boolean checkObject(Object clientInput) {
    return ((MC_CLASSCA) clientInput).MC_FIELDBA.MC_METHODDA();
  }

  @Override
  public void processObject(Object clientInput, boolean flag) {
    MC_CLASSCA clientInput2;
    MC_CLASSDA keyPresses = (clientInput2 = (MC_CLASSCA) clientInput).MC_FIELDBA;
    clientInput2.MC_FIELDBA =
        new MC_CLASSDA(
            keyPresses.MC_METHODBA(),
            keyPresses.MC_METHODCA(),
            flag,
            keyPresses.MC_METHODEA(),
            keyPresses.MC_METHODFA(),
            keyPresses.MC_METHODGA(),
            keyPresses.MC_METHODHA());
  }

  @Override
  public boolean isValidObject(Object clientInput) {
    return ((MC_CLASSCA) clientInput).MC_FIELDBA.MC_METHODEA();
  }

  @Override
  public void dispatch(Object clientInput, boolean flag) {
    MC_CLASSCA clientInput2;
    MC_CLASSDA keyPresses = (clientInput2 = (MC_CLASSCA) clientInput).MC_FIELDBA;
    clientInput2.MC_FIELDBA =
        new MC_CLASSDA(
            keyPresses.MC_METHODBA(),
            keyPresses.MC_METHODCA(),
            keyPresses.MC_METHODDA(),
            flag,
            keyPresses.MC_METHODFA(),
            keyPresses.MC_METHODGA(),
            keyPresses.MC_METHODHA());
  }

  @Override
  public boolean matchesObject2(Object clientInput) {
    return ((MC_CLASSCA) clientInput).MC_FIELDBA.MC_METHODFA();
  }

  @Override
  public void applyObject2(Object clientInput, boolean flag) {
    MC_CLASSCA clientInput2;
    MC_CLASSDA keyPresses = (clientInput2 = (MC_CLASSCA) clientInput).MC_FIELDBA;
    clientInput2.MC_FIELDBA =
        new MC_CLASSDA(
            keyPresses.MC_METHODBA(),
            keyPresses.MC_METHODCA(),
            keyPresses.MC_METHODDA(),
            keyPresses.MC_METHODEA(),
            flag,
            keyPresses.MC_METHODGA(),
            keyPresses.MC_METHODHA());
  }

  @Override
  public boolean matchesObject(Object clientInput) {
    return ((MC_CLASSCA) clientInput).MC_FIELDBA.MC_METHODGA();
  }

  @Override
  public void applyObject(Object clientInput, boolean flag) {
    MC_CLASSCA clientInput2;
    MC_CLASSDA keyPresses = (clientInput2 = (MC_CLASSCA) clientInput).MC_FIELDBA;
    clientInput2.MC_FIELDBA =
        new MC_CLASSDA(
            keyPresses.MC_METHODBA(),
            keyPresses.MC_METHODCA(),
            keyPresses.MC_METHODDA(),
            keyPresses.MC_METHODEA(),
            keyPresses.MC_METHODFA(),
            flag,
            keyPresses.MC_METHODHA());
  }

  @Override
  public boolean matchesObject3(Object clientInput) {
    return ((MC_CLASSCA) clientInput).MC_FIELDBA.MC_METHODHA();
  }

  @Override
  public void applyObject3(Object clientInput, boolean flag) {
    MC_CLASSCA clientInput2;
    MC_CLASSDA keyPresses = (clientInput2 = (MC_CLASSCA) clientInput).MC_FIELDBA;
    clientInput2.MC_FIELDBA =
        new MC_CLASSDA(
            keyPresses.MC_METHODBA(),
            keyPresses.MC_METHODCA(),
            keyPresses.MC_METHODDA(),
            keyPresses.MC_METHODEA(),
            keyPresses.MC_METHODFA(),
            keyPresses.MC_METHODGA(),
            flag);
  }

  @Override
  public void applyObject(Object clientInput, Object clientInput2) {
    MC_CLASSDA entityState = ((MC_CLASSCA) clientInput).MC_FIELDBA;
    ((MC_CLASSCA) clientInput2).MC_FIELDBA =
        new MC_CLASSDA(
            entityState.MC_METHODBA(),
            entityState.MC_METHODCA(),
            entityState.MC_METHODDA(),
            entityState.MC_METHODEA(),
            entityState.MC_METHODFA(),
            entityState.MC_METHODGA(),
            entityState.MC_METHODHA());
  }

  @Override
  public float getFloat(Object clientInput) {
    return ((MC_CLASSCA) clientInput).MC_FIELDFA;
  }

  @Override
  public float findFloat(Object clientInput) {
    return ((MC_CLASSCA) clientInput).MC_FIELDGA;
  }

  @Override
  public void applyObject(Object clientInput, float forwardImpulse, float leftImpulse) {
    MC_CLASSCA clientInput2;
    (clientInput2 = (MC_CLASSCA) clientInput).MC_FIELDFA = forwardImpulse;
    clientInput2.MC_FIELDGA = leftImpulse;
  }
}
