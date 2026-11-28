package com.doomsdayclient.mc.world;

import net.minecraft.obf.MC_CLASS5A;
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASShA;
import net.minecraft.obf.MC_CLASSpA;

public class WorldChunkBlockAccess1_20_3 extends WorldChunkBlockAccess {
  @Override
  public Object getObject() {
    return MC_CLASSEA.MC_FIELDuB;
  }

  @Override
  public Object readObject() {
    return MC_CLASSEA.MC_FIELD6A;
  }

  @Override
  public Object fromObject(Object resourceLocation) {
    return MC_CLASSEA.MC_FIELD6A.MC_METHODCB((MC_CLASShA) resourceLocation);
  }

  @Override
  public Object parseObject(Object block) {
    return MC_CLASSEA.MC_FIELD6A.MC_METHODDB((MC_CLASS5A) block);
  }

  @Override
  public Object getObject(int intValue) {
    return MC_CLASSEA.MC_FIELD6A.MC_METHODEB(intValue);
  }

  @Override
  public String parseString(Object block) {
    return MC_CLASSEA.MC_FIELD6A.MC_METHODDB((MC_CLASS5A) block).MC_METHODjA();
  }

  @Override
  public String createString(Object block) {
    return MC_CLASSEA.MC_FIELD6A.MC_METHODDB((MC_CLASS5A) block).MC_METHODkA();
  }

  @Override
  public Object createObject(Object resourceLocation) {
    return MC_CLASSEA.MC_FIELDnA.MC_METHODsA((MC_CLASShA) resourceLocation);
  }

  @Override
  public Object lookupObject(Object enchantment) {
    return MC_CLASSEA.MC_FIELDnA.MC_METHODFB((MC_CLASSpA) enchantment);
  }

  @Override
  public Object createObject(String text, String text2) {
    return new MC_CLASShA(text, text2);
  }

  @Override
  public Object getObject(String text) {
    return new MC_CLASShA(text);
  }

  @Override
  public Object getObject(Object resourceLocation) {
    return MC_CLASSEA.MC_FIELDuB.MC_METHODCB((MC_CLASShA) resourceLocation);
  }

  @Override
  public Object findObject(Object item) {
    return MC_CLASSEA.MC_FIELDuB.MC_METHODDB((MC_CLASSaA) item);
  }

  @Override
  public String getString(Object item) {
    return MC_CLASSEA.MC_FIELDuB.MC_METHODDB((MC_CLASSaA) item).MC_METHODjA();
  }

  @Override
  public String findString(Object item) {
    return MC_CLASSEA.MC_FIELDuB.MC_METHODDB((MC_CLASSaA) item).MC_METHODkA();
  }
}
