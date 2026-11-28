package com.doomsdayclient.mc.world;

import net.minecraft.obf.MC_CLASS3A;
import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASSXA;
import net.minecraft.obf.MC_CLASSiA;
import net.minecraft.obf.MC_CLASSnA;

public class WorldChunkBlockAccess1_20_2 extends WorldChunkBlockAccess {
  @Override
  public Object getObject() {
    return MC_CLASSXA.MC_FIELDtB;
  }

  @Override
  public Object readObject() {
    return MC_CLASSXA.MC_FIELD3A;
  }

  @Override
  public Object fromObject(Object resourceLocation) {
    return MC_CLASSXA.MC_FIELD3A.MC_METHODGB((MC_CLASSPA) resourceLocation);
  }

  @Override
  public Object parseObject(Object block) {
    return MC_CLASSXA.MC_FIELD3A.MC_METHODHB((MC_CLASS3A) block);
  }

  @Override
  public Object getObject(int intValue) {
    return MC_CLASSXA.MC_FIELD3A.MC_METHODIB(intValue);
  }

  @Override
  public String parseString(Object block) {
    return MC_CLASSXA.MC_FIELD3A.MC_METHODHB((MC_CLASS3A) block).MC_METHODQA();
  }

  @Override
  public String createString(Object block) {
    return MC_CLASSXA.MC_FIELD3A.MC_METHODHB((MC_CLASS3A) block).MC_METHODRA();
  }

  @Override
  public Object createObject(Object resourceLocation) {
    return MC_CLASSXA.MC_FIELDkA.MC_METHODwA((MC_CLASSPA) resourceLocation);
  }

  @Override
  public Object lookupObject(Object enchantment) {
    return MC_CLASSXA.MC_FIELDkA.MC_METHODJB((MC_CLASSnA) enchantment);
  }

  @Override
  public Object createObject(String text, String text2) {
    return new MC_CLASSPA(text, text2);
  }

  @Override
  public Object getObject(String text) {
    return new MC_CLASSPA(text);
  }

  @Override
  public Object getObject(Object resourceLocation) {
    return MC_CLASSXA.MC_FIELDtB.MC_METHODGB((MC_CLASSPA) resourceLocation);
  }

  @Override
  public Object findObject(Object item) {
    return MC_CLASSXA.MC_FIELDtB.MC_METHODHB((MC_CLASSiA) item);
  }

  @Override
  public String getString(Object item) {
    return MC_CLASSXA.MC_FIELDtB.MC_METHODHB((MC_CLASSiA) item).MC_METHODQA();
  }

  @Override
  public String findString(Object item) {
    return MC_CLASSXA.MC_FIELDtB.MC_METHODHB((MC_CLASSiA) item).MC_METHODRA();
  }
}
