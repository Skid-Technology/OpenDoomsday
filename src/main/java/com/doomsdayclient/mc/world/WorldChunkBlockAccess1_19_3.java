package com.doomsdayclient.mc.world;

import net.minecraft.obf.MC_CLASS3A;
import net.minecraft.obf.MC_CLASSBB;
import net.minecraft.obf.MC_CLASSDB;
import net.minecraft.obf.MC_CLASSOB;
import net.minecraft.obf.MC_CLASSiA;

public class WorldChunkBlockAccess1_19_3 extends WorldChunkBlockAccess {
  @Override
  public Object getObject() {
    return MC_CLASSDB.MC_FIELDAC;
  }

  @Override
  public Object readObject() {
    return MC_CLASSDB.MC_FIELDKB;
  }

  @Override
  public Object fromObject(Object resourceLocation) {
    return MC_CLASSDB.MC_FIELDKB.MC_METHOD$B((MC_CLASSiA) resourceLocation);
  }

  @Override
  public Object parseObject(Object block) {
    return MC_CLASSDB.MC_FIELDKB.MC_METHOD_B((MC_CLASSOB) block);
  }

  @Override
  public Object getObject(int intValue) {
    return MC_CLASSDB.MC_FIELDKB.MC_METHODAC(intValue);
  }

  @Override
  public String parseString(Object block) {
    return MC_CLASSDB.MC_FIELDKB.MC_METHOD_B((MC_CLASSOB) block).MC_METHOD_A();
  }

  @Override
  public String createString(Object block) {
    return MC_CLASSDB.MC_FIELDKB.MC_METHOD_B((MC_CLASSOB) block).MC_METHODAB();
  }

  @Override
  public Object createObject(Object resourceLocation) {
    return MC_CLASSDB.MC_FIELD5A.MC_METHODlB((MC_CLASSiA) resourceLocation);
  }

  @Override
  public Object lookupObject(Object enchantment) {
    return MC_CLASSDB.MC_FIELD5A.MC_METHODBC((MC_CLASSBB) enchantment);
  }

  @Override
  public Object createObject(String text, String text2) {
    return new MC_CLASSiA(text, text2);
  }

  @Override
  public Object getObject(String text) {
    return new MC_CLASSiA(text);
  }

  @Override
  public Object getObject(Object resourceLocation) {
    return MC_CLASSDB.MC_FIELDAC.MC_METHOD$B((MC_CLASSiA) resourceLocation);
  }

  @Override
  public Object findObject(Object item) {
    return MC_CLASSDB.MC_FIELDAC.MC_METHOD_B((MC_CLASS3A) item);
  }

  @Override
  public String getString(Object item) {
    return MC_CLASSDB.MC_FIELDAC.MC_METHOD_B((MC_CLASS3A) item).MC_METHOD_A();
  }

  @Override
  public String findString(Object item) {
    return MC_CLASSDB.MC_FIELDAC.MC_METHOD_B((MC_CLASS3A) item).MC_METHODAB();
  }
}
