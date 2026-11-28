package com.doomsdayclient.mc.entity;

import com.doomsdayclient.command.chat.ChatScreen1_16;
import com.doomsdayclient.command.chat.ChatScreenProxy;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.text.ProtectedString;
import net.minecraft.obf.MC_CLASS3B;
import net.minecraft.obf.MC_CLASS5C;
import net.minecraft.obf.MC_CLASS6B;
import net.minecraft.obf.MC_CLASS6C;
import net.minecraft.obf.MC_CLASS6F;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSBB;
import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSCB;
import net.minecraft.obf.MC_CLASSDB;
import net.minecraft.obf.MC_CLASSGH;
import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASSRB;
import net.minecraft.obf.MC_CLASSZA;
import net.minecraft.obf.MC_CLASSZC;
import net.minecraft.obf.MC_CLASSbB;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSnA;
import net.minecraft.obf.MC_CLASSrB;

public class AbstractEntityDataAccess1_16 extends AbstractEntityDataAccess {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  @Override
  public boolean isValid() {
    return this.mcAA.MC_FIELDjA.MC_METHOD9J().MC_METHOD0J().MC_METHOD9B().equals("the_nether");
  }

  @Override
  public boolean isReady() {
    return this.mcAA.MC_FIELDjA.MC_METHOD9J().MC_METHOD0J().MC_METHOD9B().equals("overworld");
  }

  @Override
  public void execute() {
    this.mcAA.MC_METHODDA().MC_METHOD9S(this.mcAA.MC_METHODDA().MC_METHODbA());
  }

  @Override
  public boolean isSupported() {
    return this.mcAA.MC_FIELDjA.MC_METHOD9J().MC_METHOD0J().MC_METHOD9B().equals("the_end");
  }

  @Override
  public void applyDouble(double x, double y, double z) {
    this.mcAA.MC_FIELDFA.MC_METHODDS(x, y, z);
  }

  @Override
  public void applyObject(Object keyBinding, boolean flag) {
    ((MC_CLASSCA) keyBinding).MC_METHODvN(flag);
  }

  @Override
  public boolean isActive5() {
    return this.mcAA.MC_FIELDFA.MC_METHOD5R();
  }

  @Override
  public void setBoolean(boolean booleanValue) {
    this.mcAA.MC_FIELDFA.MC_METHOD3R(booleanValue);
  }

  @Override
  public boolean canRun() {
    return this.mcAA.MC_FIELDFA.MC_METHODEB();
  }

  @Override
  public boolean matchesObject10(Object entity) {
    return ((MC_CLASSPA) entity).MC_METHOD6D();
  }

  @Override
  public int getInt8(Object blockState) {
    MC_CLASSRB fluidState;
    return (fluidState = ((MC_CLASSnA) blockState).MC_METHODWC()).MC_METHODbC()
        ? -1
        : fluidState.MC_METHODcC();
  }

  @Override
  public Object getObject11(Object blockPos) {
    return this.mcAA.MC_FIELDjA.MC_METHODpJ((MC_CLASSkA) blockPos);
  }

  @Override
  public Object getObject12(Object blockState) {
    return ((MC_CLASSnA) blockState).MC_METHODWC().MC_METHOD1B();
  }

  @Override
  public Object createObject(
      Object rayTraceContext, Object fluidState, Object iBlockReader, Object blockPos) {
    return ((MC_CLASS6B) rayTraceContext)
        .MC_METHODqJ((MC_CLASSRB) fluidState, (MC_CLASSrB) iBlockReader, (MC_CLASSkA) blockPos);
  }

  @Override
  public Object getObject6() {
    return this.mcAA.MC_FIELDjA.MC_METHODyB();
  }

  @Override
  public int computeInt() {
    MC_CLASS5C potionSpriteUploader;
    MC_CLASS6C sprite;
    if ((potionSpriteUploader = this.mcAA.MC_METHOD4F()) != null
        && (sprite = potionSpriteUploader.MC_METHOD5F(MC_CLASSbB.MC_FIELDqG)) != null
        && this.mcAA.MC_METHODnE() != null) {
      MC_CLASS6F texture;
      if ((texture = this.mcAA.MC_METHODnE().MC_METHODbO(sprite.MC_METHOD6F().MC_METHOD7F()))
          == null) {
        this.mcAA.MC_METHODnE().MC_METHODoE(sprite.MC_METHOD6F().MC_METHOD7F());
        texture = this.mcAA.MC_METHODnE().MC_METHODbO(sprite.MC_METHOD6F().MC_METHOD7F());
        MC_CLASSZC.MC_METHOD0D(0);
      }

      if (texture != null) {
        return texture.MC_METHODcO();
      }
    }

    return -1;
  }

  @Override
  public boolean matchesObject29(Object value) {
    return value instanceof MC_CLASSGH;
  }

  @Override
  public ChatScreenProxy createChatScreenProxy(
      Object value, Object value2, ModuleManager moduleManager2) {
    return new ChatScreen1_16(value, value2, moduleManager2);
  }

  @Override
  public ChatScreenProxy createChatScreenProxy(
      Object value, String text, Object value2, Object value3, ModuleManager moduleManager2) {
    return new ChatScreen1_16(value, text, value2, value3, moduleManager2);
  }

  @Override
  public ChatScreenProxy createChatScreenProxy(
      ProtectedString text, Object value, ModuleManager moduleManager2) {
    return new ChatScreen1_16(text, value, moduleManager2);
  }

  @Override
  public void execute3() {
    while (this.mcAA.MC_FIELDAA.MC_FIELDRL.MC_METHODbQ()) {
      if (!this.mcAA.MC_FIELDFA.MC_METHODDL()) {
        this.mcAA
            .MC_METHODbN()
            .MC_METHODFB(
                new MC_CLASSBB(
                    MC_CLASSCB.MC_FIELDkH, MC_CLASSkA.MC_FIELDlH, MC_CLASSDB.MC_FIELDmC));
      }
    }

    while (this.mcAA.MC_FIELDAA.MC_FIELDSL.MC_METHODbQ()) {
      if (!this.mcAA.MC_FIELDFA.MC_METHODDL()
          && this.mcAA.MC_FIELDFA.MC_METHOD7S(MC_CLASSZA.MC_METHODEE())) {
        this.mcAA.MC_FIELDFA.MC_METHODVD(MC_CLASS3B.MC_FIELDnC);
      }
    }

    if (this.mcAA.MC_FIELDFA.MC_METHODVA() && !this.mcAA.MC_FIELDAA.MC_FIELDrH.MC_METHODdA()) {
      this.mcAA.MC_FIELDnA.MC_METHOD4R(this.mcAA.MC_FIELDFA);
    }
  }
}
