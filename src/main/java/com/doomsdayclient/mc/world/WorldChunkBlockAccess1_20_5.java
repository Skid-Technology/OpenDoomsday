package com.doomsdayclient.mc.world;

import net.minecraft.obf.MC_CLASS4A;
import net.minecraft.obf.MC_CLASSBB;
import net.minecraft.obf.MC_CLASSGB;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSWA;

public class WorldChunkBlockAccess1_20_5 extends WorldChunkBlockAccess {
  @Override
  public Object getObject() {
    return MC_CLASSWA.MC_FIELD$B;
  }

  @Override
  public Object readObject() {
    return MC_CLASSWA.MC_FIELDGB;
  }

  @Override
  public Object fromObject(Object resourceLocation) {
    return MC_CLASSWA.MC_FIELDGB.MC_METHOD9A((MC_CLASSGB) resourceLocation);
  }

  @Override
  public Object parseObject(Object block) {
    return MC_CLASSWA.MC_FIELDGB.MC_METHOD0A((MC_CLASSBB) block);
  }

  @Override
  public Object getObject(int intValue) {
    return MC_CLASSWA.MC_FIELDGB.MC_METHOD$A(intValue);
  }

  @Override
  public String parseString(Object block) {
    return MC_CLASSWA.MC_FIELDGB.MC_METHOD0A((MC_CLASSBB) block).MC_METHOD_A();
  }

  @Override
  public String createString(Object block) {
    return MC_CLASSWA.MC_FIELDGB.MC_METHOD0A((MC_CLASSBB) block).MC_METHODpB();
  }

  @Override
  public Object createObject(Object resourceLocation) {
    return MC_CLASSWA.MC_FIELDHB.MC_METHODAB((MC_CLASSGB) resourceLocation);
  }

  @Override
  public Object lookupObject(Object enchantment) {
    return MC_CLASSWA.MC_FIELDHB.MC_METHODBB((MC_CLASS4A) enchantment);
  }

  @Override
  public Object createObject(String text, String text2) {
    return new MC_CLASSGB(text, text2);
  }

  @Override
  public Object getObject(String text) {
    return new MC_CLASSGB(text);
  }

  @Override
  public Object getObject(Object resourceLocation) {
    return MC_CLASSWA.MC_FIELD$B.MC_METHOD9A((MC_CLASSGB) resourceLocation);
  }

  @Override
  public Object findObject(Object item) {
    return MC_CLASSWA.MC_FIELD$B.MC_METHOD0A((MC_CLASSMA) item);
  }

  @Override
  public String getString(Object item) {
    return MC_CLASSWA.MC_FIELD$B.MC_METHOD0A((MC_CLASSMA) item).MC_METHOD_A();
  }

  @Override
  public String findString(Object item) {
    return MC_CLASSWA.MC_FIELD$B.MC_METHOD0A((MC_CLASSMA) item).MC_METHODpB();
  }
}
