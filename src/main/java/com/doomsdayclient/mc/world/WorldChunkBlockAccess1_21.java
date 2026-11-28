package com.doomsdayclient.mc.world;

import net.minecraft.obf.MC_CLASSFA;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSOA;
import net.minecraft.obf.MC_CLASSSA;
import net.minecraft.obf.MC_CLASSUA;
import net.minecraft.obf.MC_CLASSiA;

public class WorldChunkBlockAccess1_21 extends WorldChunkBlockAccess {
  public MC_CLASSLA mcLA = MC_CLASSLA.MC_METHODBA();

  @Override
  public Object getObject() {
    return MC_CLASSNA.MC_FIELDEB;
  }

  @Override
  public Object readObject() {
    return MC_CLASSNA.MC_FIELDHA;
  }

  @Override
  public Object fromObject(Object resourceLocation) {
    return MC_CLASSNA.MC_FIELDHA.MC_METHODCA((MC_CLASSOA) resourceLocation);
  }

  @Override
  public Object parseObject(Object block) {
    return MC_CLASSNA.MC_FIELDHA.MC_METHODDA((MC_CLASSFA) block);
  }

  @Override
  public Object getObject(int intValue) {
    return MC_CLASSNA.MC_FIELDHA.MC_METHODEA(intValue);
  }

  @Override
  public String parseString(Object block) {
    return MC_CLASSNA.MC_FIELDHA.MC_METHODDA((MC_CLASSFA) block).MC_METHODFA();
  }

  @Override
  public String createString(Object block) {
    return MC_CLASSNA.MC_FIELDHA.MC_METHODDA((MC_CLASSFA) block).MC_METHODvB();
  }

  @Override
  public Object createObject(Object resourceLocation) {
    return this.mcLA
        .MC_FIELDIA
        .MC_METHODGA()
        .MC_METHODHA(MC_CLASSSA.MC_FIELDJA)
        .MC_METHODIA((MC_CLASSOA) resourceLocation);
  }

  @Override
  public Object lookupObject(Object enchantment) {
    return this.mcLA
        .MC_FIELDIA
        .MC_METHODGA()
        .MC_METHODHA(MC_CLASSSA.MC_FIELDJA)
        .MC_METHODJA((MC_CLASSUA) enchantment);
  }

  @Override
  public Object createObject(String text, String text2) {
    return MC_CLASSOA.MC_METHODKA(text, text2);
  }

  @Override
  public Object getObject(String text) {
    return text.indexOf(58) >= 0 ? MC_CLASSOA.MC_METHODLA(text) : MC_CLASSOA.MC_METHODMA(text);
  }

  @Override
  public Object getObject(Object resourceLocation) {
    return MC_CLASSNA.MC_FIELDEB.MC_METHODCA((MC_CLASSOA) resourceLocation);
  }

  @Override
  public Object findObject(Object item) {
    return MC_CLASSNA.MC_FIELDEB.MC_METHODDA((MC_CLASSiA) item);
  }

  @Override
  public String getString(Object item) {
    return MC_CLASSNA.MC_FIELDEB.MC_METHODDA((MC_CLASSiA) item).MC_METHODFA();
  }

  @Override
  public String findString(Object item) {
    return MC_CLASSNA.MC_FIELDEB.MC_METHODDA((MC_CLASSiA) item).MC_METHODvB();
  }
}
