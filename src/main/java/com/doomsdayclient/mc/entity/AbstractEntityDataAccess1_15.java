package com.doomsdayclient.mc.entity;

import com.doomsdayclient.command.chat.ChatScreen1_14;
import com.doomsdayclient.command.chat.ChatScreenProxy;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.text.ProtectedString;
import net.minecraft.obf.MC_CLASS3A;
import net.minecraft.obf.MC_CLASS3B;
import net.minecraft.obf.MC_CLASS4A;
import net.minecraft.obf.MC_CLASS4B;
import net.minecraft.obf.MC_CLASS5B;
import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSZA;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSbA;
import net.minecraft.obf.MC_CLASSnA;
import net.minecraft.obf.MC_CLASSoB;
import net.minecraft.obf.MC_CLASSpA;
import net.minecraft.obf.MC_CLASSpB;
import net.minecraft.obf.MC_CLASSqB;
import net.minecraft.obf.MC_CLASSuB;
import net.minecraft.obf.MC_CLASSyB;

public class AbstractEntityDataAccess1_15 extends AbstractEntityDataAccess {
  public MC_CLASSHA mcHA = MC_CLASSHA.MC_METHODMA();

  @Override
  public boolean isValid() {
    return this.mcHA.MC_FIELDEA.MC_METHODAB().MC_METHODBB();
  }

  @Override
  public void execute() {
    this.mcHA.MC_METHOD6A().MC_METHOD_E(this.mcHA.MC_METHOD6A().MC_METHODCA());
  }

  @Override
  public boolean isReady() {
    return this.mcHA.MC_FIELDEA.MC_METHODAB().MC_METHODCB();
  }

  @Override
  public boolean isSupported() {
    return this.mcHA.MC_FIELDEA.MC_METHODAB() instanceof MC_CLASSpA;
  }

  @Override
  public void applyDouble(double x, double y, double z) {
    this.mcHA.MC_FIELDCA.MC_METHODLE(x, y, z);
  }

  @Override
  public Object getObject12(Object blockState) {
    return ((MC_CLASSMA) blockState).MC_METHODVA().MC_METHODKE();
  }

  @Override
  public boolean canRun() {
    return this.mcHA.MC_FIELDCA.MC_FIELDDA;
  }

  @Override
  public boolean matchesObject10(Object entity) {
    return ((MC_CLASSLA) entity).MC_FIELDFA;
  }

  @Override
  public boolean isActive5() {
    return this.mcHA.MC_FIELDCA.MC_METHODJE();
  }

  @Override
  public void setBoolean(boolean onGround) {
    this.mcHA.MC_FIELDCA.MC_FIELDDA = onGround;
  }

  @Override
  public void applyObject(Object keyBinding, boolean flag) {
    ((MC_CLASS4A) keyBinding).MC_METHODjD(flag);
  }

  @Override
  public String findString(Object iTextComponent) {
    return ((MC_CLASSJA) iTextComponent).MC_METHODyA();
  }

  @Override
  public int getInt8(Object blockState) {
    MC_CLASSNA fluidState;
    return (fluidState = ((MC_CLASSMA) blockState).MC_METHODVA()).MC_METHODWA()
        ? -1
        : fluidState.MC_METHODXA();
  }

  @Override
  public Object getObject11(Object blockPos) {
    return this.mcHA.MC_FIELDEA.MC_METHOD$A((MC_CLASSaA) blockPos);
  }

  @Override
  public Object createObject(
      Object rayTraceContext, Object iFluidState, Object iBlockReader, Object blockPos) {
    return ((MC_CLASSnA) rayTraceContext)
        .MC_METHOD_A((MC_CLASSNA) iFluidState, (MC_CLASSZA) iBlockReader, (MC_CLASSaA) blockPos);
  }

  @Override
  public Object getObject6() {
    return this.mcHA.MC_FIELDEA.MC_METHODbA();
  }

  @Override
  public Object getObject4(Object chatLine) {
    return ((MC_CLASSyB) chatLine).MC_METHODrE();
  }

  @Override
  public Object createObject(Object chatLine, Object iTextComponent) {
    MC_CLASSyB chatLine2 = (MC_CLASSyB) chatLine;
    MC_CLASSJA iTextComponent2 = (MC_CLASSJA) iTextComponent;
    return new MC_CLASSyB(chatLine2.MC_METHODsE(), iTextComponent2, chatLine2.MC_METHODtE());
  }

  @Override
  public int computeInt() {
    MC_CLASSpB potionSpriteUploader;
    MC_CLASSqB sprite;
    if ((potionSpriteUploader = this.mcHA.MC_METHODOE()) != null
        && (sprite = potionSpriteUploader.MC_METHODPE(MC_CLASS3A.MC_FIELDNC)) != null
        && this.mcHA.MC_METHODQE() != null) {
      MC_CLASSuB texture;
      if ((texture = this.mcHA.MC_METHODQE().MC_METHODTE(sprite.MC_METHODRE().MC_METHODSE()))
          == null) {
        this.mcHA.MC_METHODQE().MC_METHODUE(sprite.MC_METHODRE().MC_METHODSE());
        texture = this.mcHA.MC_METHODQE().MC_METHODTE(sprite.MC_METHODRE().MC_METHODSE());
        MC_CLASSoB.MC_METHODVE(0);
      }

      if (texture != null) {
        return texture.MC_METHODWE();
      }
    }

    return -1;
  }

  @Override
  public ChatScreenProxy createChatScreenProxy(
      Object value, Object value2, ModuleManager moduleManager2) {
    return new ChatScreen1_14(value, value2, moduleManager2);
  }

  @Override
  public ChatScreenProxy createChatScreenProxy(
      Object value, String text, Object value2, Object value3, ModuleManager moduleManager2) {
    return new ChatScreen1_14(value, text, value2, value3, moduleManager2);
  }

  @Override
  public ChatScreenProxy createChatScreenProxy(
      ProtectedString text, Object value, ModuleManager moduleManager2) {
    return new ChatScreen1_14(text, value, moduleManager2);
  }

  @Override
  public void execute3() {
    while (this.mcHA.MC_FIELDIA.MC_FIELDSC.MC_METHOD8E()) {
      if (!this.mcHA.MC_FIELDCA.MC_METHODHB()) {
        this.mcHA
            .MC_METHOD6E()
            .MC_METHOD7E(
                new MC_CLASS3B(
                    MC_CLASS4B.MC_FIELDPC, MC_CLASSaA.MC_FIELDQC, MC_CLASSbA.MC_FIELDRC));
      }
    }

    while (this.mcHA.MC_FIELDIA.MC_FIELDUC.MC_METHOD8E()) {
      if (!this.mcHA.MC_FIELDCA.MC_METHODHB()
          && this.mcHA.MC_FIELDCA.MC_METHOD9E(MC_CLASSCA.MC_METHODiA())) {
        this.mcHA.MC_FIELDCA.MC_METHOD0E(MC_CLASS5B.MC_FIELDTC);
      }
    }

    if (this.mcHA.MC_FIELDCA.MC_METHODRB() && !this.mcHA.MC_FIELDIA.MC_FIELDVC.MC_METHOD5B()) {
      this.mcHA.MC_FIELDQB.MC_METHOD$E(this.mcHA.MC_FIELDCA);
    }
  }
}
