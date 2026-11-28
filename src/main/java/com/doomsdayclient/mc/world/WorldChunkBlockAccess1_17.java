package com.doomsdayclient.mc.world;

import net.minecraft.obf.MC_CLASSCB;
import net.minecraft.obf.MC_CLASSIB;
import net.minecraft.obf.MC_CLASSJB;
import net.minecraft.obf.MC_CLASSKB;
import net.minecraft.obf.MC_CLASSdA;

public class WorldChunkBlockAccess1_17 extends WorldChunkBlockAccess {
  @Override
  public Object getObject() {
    return MC_CLASSdA.MC_FIELD4D;
  }

  @Override
  public Object readObject() {
    return MC_CLASSdA.MC_FIELDQA;
  }

  @Override
  public Object fromObject(Object resourceLocation) {
    return MC_CLASSdA.MC_FIELDQA.MC_METHODBC((MC_CLASSIB) resourceLocation);
  }

  @Override
  public Object parseObject(Object block) {
    return MC_CLASSdA.MC_FIELDQA.MC_METHODCC((MC_CLASSJB) block);
  }

  @Override
  public Object getObject(int intValue) {
    return MC_CLASSdA.MC_FIELDQA.MC_METHODDC(intValue);
  }

  @Override
  public String parseString(Object block) {
    return MC_CLASSdA.MC_FIELDQA.MC_METHODCC((MC_CLASSJB) block).MC_METHODGC();
  }

  @Override
  public String createString(Object block) {
    return MC_CLASSdA.MC_FIELDQA.MC_METHODCC((MC_CLASSJB) block).MC_METHODeE();
  }

  @Override
  public Object createObject(Object resourceLocation) {
    return MC_CLASSdA.MC_FIELDIB.MC_METHODEC((MC_CLASSIB) resourceLocation);
  }

  @Override
  public Object lookupObject(Object enchantment) {
    return MC_CLASSdA.MC_FIELDIB.MC_METHODFC((MC_CLASSKB) enchantment);
  }

  @Override
  public Object createObject(String text, String text2) {
    return new MC_CLASSIB(text, text2);
  }

  @Override
  public Object getObject(String text) {
    return new MC_CLASSIB(text);
  }

  @Override
  public Object getObject(Object resourceLocation) {
    return MC_CLASSdA.MC_FIELD4D.MC_METHODBC((MC_CLASSIB) resourceLocation);
  }

  @Override
  public Object findObject(Object item) {
    return MC_CLASSdA.MC_FIELD4D.MC_METHODCC((MC_CLASSCB) item);
  }

  @Override
  public String getString(Object item) {
    return MC_CLASSdA.MC_FIELD4D.MC_METHODCC((MC_CLASSCB) item).MC_METHODGC();
  }

  @Override
  public String findString(Object item) {
    return MC_CLASSdA.MC_FIELD4D.MC_METHODCC((MC_CLASSCB) item).MC_METHODeE();
  }
}
