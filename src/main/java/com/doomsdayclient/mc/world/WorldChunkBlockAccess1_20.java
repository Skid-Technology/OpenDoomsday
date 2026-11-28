package com.doomsdayclient.mc.world;

import net.minecraft.obf.MC_CLASSOA;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASShA;
import net.minecraft.obf.MC_CLASSsA;
import net.minecraft.obf.MC_CLASSxA;

public class WorldChunkBlockAccess1_20 extends WorldChunkBlockAccess {
  @Override
  public Object getObject() {
    return MC_CLASShA.MC_FIELD1B;
  }

  @Override
  public Object readObject() {
    return MC_CLASShA.MC_FIELD$A;
  }

  @Override
  public Object fromObject(Object resourceLocation) {
    return MC_CLASShA.MC_FIELD$A.MC_METHODZB((MC_CLASSOA) resourceLocation);
  }

  @Override
  public Object parseObject(Object block) {
    return MC_CLASShA.MC_FIELD$A.MC_METHODaB((MC_CLASS_A) block);
  }

  @Override
  public Object getObject(int intValue) {
    return MC_CLASShA.MC_FIELD$A.MC_METHODbB(intValue);
  }

  @Override
  public String parseString(Object block) {
    return MC_CLASShA.MC_FIELD$A.MC_METHODaB((MC_CLASS_A) block).MC_METHODQA();
  }

  @Override
  public String createString(Object block) {
    return MC_CLASShA.MC_FIELD$A.MC_METHODaB((MC_CLASS_A) block).MC_METHODRA();
  }

  @Override
  public Object createObject(Object resourceLocation) {
    return MC_CLASShA.MC_FIELDtA.MC_METHODDB((MC_CLASSOA) resourceLocation);
  }

  @Override
  public Object lookupObject(Object enchantment) {
    return MC_CLASShA.MC_FIELDtA.MC_METHODcB((MC_CLASSxA) enchantment);
  }

  @Override
  public Object createObject(String text, String text2) {
    return new MC_CLASSOA(text, text2);
  }

  @Override
  public Object getObject(String text) {
    return new MC_CLASSOA(text);
  }

  @Override
  public Object getObject(Object resourceLocation) {
    return MC_CLASShA.MC_FIELD1B.MC_METHODZB((MC_CLASSOA) resourceLocation);
  }

  @Override
  public Object findObject(Object item) {
    return MC_CLASShA.MC_FIELD1B.MC_METHODaB((MC_CLASSsA) item);
  }

  @Override
  public String getString(Object item) {
    return MC_CLASShA.MC_FIELD1B.MC_METHODaB((MC_CLASSsA) item).MC_METHODQA();
  }

  @Override
  public String findString(Object item) {
    return MC_CLASShA.MC_FIELD1B.MC_METHODaB((MC_CLASSsA) item).MC_METHODRA();
  }
}
