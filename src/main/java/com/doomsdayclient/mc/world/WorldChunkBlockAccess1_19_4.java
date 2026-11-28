package com.doomsdayclient.mc.world;

import net.minecraft.obf.MC_CLASSBB;
import net.minecraft.obf.MC_CLASSMB;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASSbA;
import net.minecraft.obf.MC_CLASSzA;

public class WorldChunkBlockAccess1_19_4 extends WorldChunkBlockAccess {
  @Override
  public Object getObject() {
    return MC_CLASSBB.MC_FIELD7B;
  }

  @Override
  public Object readObject() {
    return MC_CLASSBB.MC_FIELDEB;
  }

  @Override
  public Object fromObject(Object resourceLocation) {
    return MC_CLASSBB.MC_FIELDEB.MC_METHOD_B((MC_CLASSbA) resourceLocation);
  }

  @Override
  public Object parseObject(Object block) {
    return MC_CLASSBB.MC_FIELDEB.MC_METHODAC((MC_CLASSMB) block);
  }

  @Override
  public Object getObject(int intValue) {
    return MC_CLASSBB.MC_FIELDEB.MC_METHODBC(intValue);
  }

  @Override
  public String parseString(Object block) {
    return MC_CLASSBB.MC_FIELDEB.MC_METHODAC((MC_CLASSMB) block).MC_METHOD$A();
  }

  @Override
  public String createString(Object block) {
    return MC_CLASSBB.MC_FIELDEB.MC_METHODAC((MC_CLASSMB) block).MC_METHOD_A();
  }

  @Override
  public Object createObject(Object resourceLocation) {
    return MC_CLASSBB.MC_FIELDyA.MC_METHODmB((MC_CLASSbA) resourceLocation);
  }

  @Override
  public Object lookupObject(Object enchantment) {
    return MC_CLASSBB.MC_FIELDyA.MC_METHODCC((MC_CLASS_A) enchantment);
  }

  @Override
  public Object createObject(String text, String text2) {
    return new MC_CLASSbA(text, text2);
  }

  @Override
  public Object getObject(String text) {
    return new MC_CLASSbA(text);
  }

  @Override
  public Object getObject(Object resourceLocation) {
    return MC_CLASSBB.MC_FIELD7B.MC_METHOD_B((MC_CLASSbA) resourceLocation);
  }

  @Override
  public Object findObject(Object item) {
    return MC_CLASSBB.MC_FIELD7B.MC_METHODAC((MC_CLASSzA) item);
  }

  @Override
  public String getString(Object item) {
    return MC_CLASSBB.MC_FIELD7B.MC_METHODAC((MC_CLASSzA) item).MC_METHOD$A();
  }

  @Override
  public String findString(Object item) {
    return MC_CLASSBB.MC_FIELD7B.MC_METHODAC((MC_CLASSzA) item).MC_METHOD_A();
  }
}
