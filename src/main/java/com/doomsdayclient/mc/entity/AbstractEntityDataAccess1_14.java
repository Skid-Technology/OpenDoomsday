package com.doomsdayclient.mc.entity;

import com.doomsdayclient.command.chat.ChatScreen1_13;
import com.doomsdayclient.command.chat.ChatScreenProxy;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.text.ProtectedString;
import net.minecraft.obf.MC_CLASS5B;
import net.minecraft.obf.MC_CLASS7B;
import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSDC;
import net.minecraft.obf.MC_CLASSFD;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSGB;
import net.minecraft.obf.MC_CLASSGD;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSLD;
import net.minecraft.obf.MC_CLASSMC;
import net.minecraft.obf.MC_CLASSNC;
import net.minecraft.obf.MC_CLASSOA;
import net.minecraft.obf.MC_CLASSOC;
import net.minecraft.obf.MC_CLASSOD;
import net.minecraft.obf.MC_CLASSPD;
import net.minecraft.obf.MC_CLASSVA;
import net.minecraft.obf.MC_CLASSVB;
import net.minecraft.obf.MC_CLASSWA;
import net.minecraft.obf.MC_CLASSeC;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSlA;
import net.minecraft.obf.MC_CLASSmA;
import net.minecraft.obf.MC_CLASSoC;

public class AbstractEntityDataAccess1_14 extends AbstractEntityDataAccess {
  public MC_CLASSCA mcCA = MC_CLASSCA.MC_METHODCA();
  private MC_CLASSGB mcGB = new MC_CLASSGB();

  @Override
  public boolean isValid() {
    return this.mcCA.MC_FIELDRA.MC_METHODnD().MC_METHODoD();
  }

  @Override
  public void execute() {
    this.mcCA.MC_FIELDAA.MC_METHODXI(this.mcCA.MC_FIELDAA.MC_METHODKA());
  }

  @Override
  public boolean isReady() {
    return this.mcCA.MC_FIELDRA.MC_METHODnD().MC_METHODpD();
  }

  @Override
  public boolean isSupported() {
    return this.mcCA.MC_FIELDRA.MC_METHODnD() instanceof MC_CLASS7B;
  }

  @Override
  public boolean canRun() {
    return this.mcCA.MC_FIELDDA.MC_FIELDEA;
  }

  @Override
  public void applyDouble(double posX, double posY, double posZ) {
    this.mcCA.MC_FIELDDA.MC_FIELDdA = posX;
    this.mcCA.MC_FIELDDA.MC_FIELDeA = posY;
    this.mcCA.MC_FIELDDA.MC_FIELDfA = posZ;
  }

  @Override
  public boolean matchesObject10(Object entity) {
    return ((MC_CLASSOA) entity).MC_FIELDVA;
  }

  @Override
  public boolean isActive5() {
    return (this.mcCA.MC_FIELDDA.MC_METHODnH()
        || this.mcCA.MC_FIELDDA.MC_METHODoH() == MC_CLASSGD.MC_FIELDHE
            && !this.mcCA.MC_FIELDDA.MC_METHODRE());
  }

  @Override
  public void setBoolean(boolean onGround) {
    this.mcCA.MC_FIELDDA.MC_FIELDEA = onGround;
  }

  @Override
  public void applyObject(Object keyBinding, boolean flag) {
    MC_CLASSDC.MC_METHODLH(((MC_CLASSDC) keyBinding).MC_METHODgF(), flag);
  }

  @Override
  public String findString(Object iTextComponent) {
    return ((MC_CLASSJA) iTextComponent).MC_METHODYB();
  }

  @Override
  public Object getObject12(Object blockState) {
    return ((MC_CLASSVA) blockState).MC_METHODhA().MC_METHODpH();
  }

  @Override
  public int getInt8(Object blockState) {
    MC_CLASSWA fluidState;
    return (fluidState = ((MC_CLASSVA) blockState).MC_METHODhA()).MC_METHODiA()
        ? -1
        : fluidState.MC_METHODjA();
  }

  @Override
  public Object getObject11(Object blockPos) {
    return this.mcCA.MC_FIELDRA.MC_METHODlD((MC_CLASSlA) blockPos);
  }

  @Override
  public Object createObject(
      Object rayTraceContext, Object iFluidState, Object iBlockReader, Object blockPos) {
    return ((MC_CLASS5B) rayTraceContext)
        .MC_METHODmD((MC_CLASSWA) iFluidState, (MC_CLASSkA) iBlockReader, (MC_CLASSlA) blockPos);
  }

  @Override
  public Object getObject6() {
    return this.mcCA.MC_FIELDRA.MC_METHODoA();
  }

  @Override
  public boolean supportsObject(Object abstractArrowEntity) {
    ((MC_CLASSFD) abstractArrowEntity).MC_METHODlH(this.mcGB);
    return (this.mcGB.MC_METHODmH("inGround") == 1);
  }

  @Override
  public Object getObject4(Object chatLine) {
    return ((MC_CLASSLD) chatLine).MC_METHODAI();
  }

  @Override
  public Object createObject(Object chatLine, Object iTextComponent) {
    MC_CLASSLD chatLine2 = (MC_CLASSLD) chatLine;
    MC_CLASSJA iTextComponent2 = (MC_CLASSJA) iTextComponent;
    return new MC_CLASSLD(chatLine2.MC_METHODBI(), iTextComponent2, chatLine2.MC_METHODCI());
  }

  @Override
  public int computeInt() {
    MC_CLASSeC texture;
    if ((texture = this.mcCA.MC_METHOD9B().MC_METHODDG(MC_CLASSVB.MC_FIELDGB)) == null) {
      this.mcCA.MC_METHOD9B().MC_METHOD0B(MC_CLASSVB.MC_FIELDGB);
      texture = this.mcCA.MC_METHOD9B().MC_METHODDG(MC_CLASSVB.MC_FIELDGB);
      MC_CLASSGA.MC_METHODIA(0);
    }

    return texture != null ? texture.MC_METHODEG() : -1;
  }

  @Override
  public ChatScreenProxy createChatScreenProxy(
      Object value, Object value2, ModuleManager moduleManager2) {
    return new ChatScreen1_13(value, value2, moduleManager2);
  }

  @Override
  public ChatScreenProxy createChatScreenProxy(
      Object value, String text, Object value2, Object value3, ModuleManager moduleManager2) {
    return new ChatScreen1_13(value, text, value2, value3, moduleManager2);
  }

  @Override
  public ChatScreenProxy createChatScreenProxy(
      ProtectedString text, Object value, ModuleManager moduleManager2) {
    return new ChatScreen1_13(text, value, moduleManager2);
  }

  @Override
  public void applyEntityVelocityCons(EntityVelocityConsumer entityVelocityConsumer, Object value) {
    MC_CLASSMC scoreboard = this.mcCA.MC_FIELDRA.MC_METHODFG();
    MC_CLASSNC objectiveInDisplaySlot = null;
    MC_CLASSoC playersTeam;
    int colorIndex;
    if ((playersTeam = scoreboard.MC_METHOD$H(this.mcCA.MC_FIELDDA.MC_METHODDI())) != null
        && (colorIndex = playersTeam.MC_METHODfH().MC_METHODkH()) >= 0) {
      objectiveInDisplaySlot = scoreboard.MC_METHODaF(colorIndex + 3);
    }

    MC_CLASSNC scoreObjective;
    if ((scoreObjective =
            objectiveInDisplaySlot != null ? objectiveInDisplaySlot : scoreboard.MC_METHODaF(1))
        != null) {
      for (MC_CLASSOC score : scoreboard.MC_METHODEI(scoreObjective)) {
        playersTeam = scoreboard.MC_METHOD$H(score.MC_METHODFI());
        MC_CLASSIA stringTextComponent = new MC_CLASSIA(score.MC_METHODFI());
        entityVelocityConsumer.applyObject(
            playersTeam, stringTextComponent, score.MC_METHODFI(), value);
      }
    }
  }

  @Override
  public void execute3() {
    while (this.mcCA.MC_FIELDgA.MC_FIELDPE.MC_METHODUI()) {
      if (!this.mcCA.MC_FIELDDA.MC_METHOD4D()) {
        this.mcCA
            .MC_METHODSI()
            .MC_METHODTI(
                new MC_CLASSOD(
                    MC_CLASSPD.MC_FIELDNE, MC_CLASSlA.MC_FIELDOE, MC_CLASSmA.MC_FIELD9B));
      }
    }

    while (this.mcCA.MC_FIELDgA.MC_FIELDQE.MC_METHODUI()) {
      if (!this.mcCA.MC_FIELDDA.MC_METHOD4D()) {
        this.mcCA.MC_FIELDDA.MC_METHODVI(MC_CLASSHA.MC_METHODvA());
      }
    }

    if (this.mcCA.MC_FIELDDA.MC_METHODAE() && !this.mcCA.MC_FIELDgA.MC_FIELDRE.MC_METHODlE()) {
      this.mcCA.MC_FIELD0C.MC_METHODWI(this.mcCA.MC_FIELDDA);
    }
  }
}
