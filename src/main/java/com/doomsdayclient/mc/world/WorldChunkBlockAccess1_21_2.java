package com.doomsdayclient.mc.world;

import java.util.Optional;
import net.minecraft.obf.MC_CLASS6C;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSaB;
import net.minecraft.obf.MC_CLASSfH;
import net.minecraft.obf.MC_CLASSkB;
import net.minecraft.obf.MC_CLASSlH;
import net.minecraft.obf.MC_CLASSmH;
import net.minecraft.obf.MC_CLASSzF;

public class WorldChunkBlockAccess1_21_2 extends WorldChunkBlockAccess {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();

  @Override
  public Object getObject() {
    return MC_CLASSlH.MC_FIELD_G;
  }

  @Override
  public Object readObject() {
    Thread.currentThread()
        .setContextClassLoader(super.moduleManager.doomsDay.clientState.classLoader);
    return MC_CLASSlH.MC_FIELDAH;
  }

  @Override
  public Object fromObject(Object identifier) {
    Optional optional;
    return !(optional = MC_CLASSlH.MC_FIELDAH.MC_METHODxO((MC_CLASSkB) identifier)).isPresent()
        ? null
        : ((MC_CLASSfH) optional.get()).MC_METHODyO();
  }

  @Override
  public Object parseObject(Object block) {
    return MC_CLASSlH.MC_FIELDAH.MC_METHODzO((MC_CLASSaB) block);
  }

  @Override
  public Object getObject(int intValue) {
    return MC_CLASSlH.MC_FIELDAH.MC_METHOD1O(intValue);
  }

  @Override
  public String parseString(Object block) {
    return MC_CLASSlH.MC_FIELDAH.MC_METHODzO((MC_CLASSaB) block).MC_METHODsK();
  }

  @Override
  public String createString(Object block) {
    return MC_CLASSlH.MC_FIELDAH.MC_METHODzO((MC_CLASSaB) block).MC_METHODrK();
  }

  @Override
  public Object createObject(Object identifier) {
    Optional optional;
    return (optional =
                this.mcAA
                    .MC_FIELDiB
                    .MC_METHODWO()
                    .MC_METHOD2O(MC_CLASSmH.MC_FIELDBH)
                    .MC_METHOD3O((MC_CLASSkB) identifier))
            .isPresent()
        ? ((MC_CLASSfH) optional.get()).MC_METHODyO()
        : null;
  }

  @Override
  public Object lookupObject(Object enchantment) {
    return this.mcAA
        .MC_FIELDiB
        .MC_METHODWO()
        .MC_METHOD2O(MC_CLASSmH.MC_FIELDBH)
        .MC_METHOD4O((MC_CLASSzF) enchantment);
  }

  @Override
  public Object createObject(String text, String text2) {
    return MC_CLASSkB.MC_METHOD5O(text, text2);
  }

  @Override
  public Object getObject(String text) {
    return text.indexOf(58) >= 0 ? MC_CLASSkB.MC_METHOD6O(text) : MC_CLASSkB.MC_METHODmM(text);
  }

  @Override
  public Object getObject(Object identifier) {
    Optional optional;
    return !(optional = MC_CLASSlH.MC_FIELD_G.MC_METHODxO((MC_CLASSkB) identifier)).isPresent()
        ? null
        : ((MC_CLASSfH) optional.get()).MC_METHODyO();
  }

  @Override
  public Object findObject(Object item) {
    return MC_CLASSlH.MC_FIELD_G.MC_METHODzO((MC_CLASS6C) item);
  }

  @Override
  public String getString(Object item) {
    return MC_CLASSlH.MC_FIELD_G.MC_METHODzO((MC_CLASS6C) item).MC_METHODsK();
  }

  @Override
  public String findString(Object item) {
    return MC_CLASSlH.MC_FIELD_G.MC_METHODzO((MC_CLASS6C) item).MC_METHODrK();
  }
}
