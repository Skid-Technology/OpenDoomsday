package com.doomsdayclient.command.chat;

import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.text.ProtectedString;
import java.util.Collection;
import net.minecraft.obf.MC_CLASS9E;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSYE;
import net.minecraft.obf.MC_CLASSaE;
import net.minecraft.obf.MC_CLASSbE;
import net.minecraft.obf.MC_CLASSiE;

public class ChatScreen1_8 extends MC_CLASSYE implements ChatScreenProxy {
  public final MC_CLASSNA mcNA;
  public final MC_CLASSYE mcYE;
  public final Object object;
  public final ModuleManager moduleManager;
  public MC_CLASSLA mcLA;
  public ProtectedString protectedString;
  public Object object2;

  public ChatScreen1_8(
      Object mcLA2, String text, Object object3, Object mcYE2, ModuleManager moduleManager2) {
    super(MC_CLASSAA.MC_METHODAA().MC_FIELDlA.MC_METHOD9K(), text);
    this.mcNA = null;
    this.object = object3;
    this.mcYE = (MC_CLASSYE) mcYE2;
    this.moduleManager = moduleManager2;
    this.mcLA = (MC_CLASSLA) mcLA2;
  }

  public ChatScreen1_8(ProtectedString text, MC_CLASSNA mcNA2, ModuleManager moduleManager2) {
    super(mcNA2.MC_METHODxJ(), mcNA2.MC_METHODWE() + mcNA2.MC_METHOD9L());
    this.mcNA = mcNA2;
    this.object = null;
    this.mcYE = (MC_CLASSYE) mcNA2.MC_METHODPL();
    this.moduleManager = moduleManager2;
    this.setProtectedString(text);
    mcNA2.MC_METHODUE();
  }

  public ChatScreen1_8(Object mcLA2, MC_CLASSNA mcNA2, ModuleManager moduleManager2) {
    super(mcNA2.MC_METHODxJ(), mcNA2.MC_METHODWE() + mcNA2.MC_METHOD9L());
    this.mcNA = mcNA2;
    this.object = null;
    if (mcNA2.MC_METHODPL() instanceof MC_CLASSYE) {
      this.mcYE = (MC_CLASSYE) mcNA2.MC_METHODPL();
    } else {
      this.mcYE = null;
    }

    this.moduleManager = moduleManager2;
    this.mcLA = (MC_CLASSLA) mcLA2;
  }

  @Override
  public Object getMcIE() {
    return this.mcYE;
  }

  public Object getMcNA() {
    return this.mcNA;
  }

  public ProtectedString getProtectedString() {
    return this.protectedString;
  }

  @Override
  public String MC_METHODkM(String text) {
    Object value = this.mcNA == null ? this.object : this.mcNA.MC_METHODWE();
    String text2;
    if (this.mcYE == null) {
      text2 = super.MC_METHODkM(text);
    } else {
      text2 = this.mcYE.MC_METHODkM(text);
    }

    return this.mcLA == null || !value.equals(text) && value != null
        ? text2
        : this.mcLA.MC_METHODVE();
  }

  public void setProtectedString(ProtectedString protectedString2) {
    this.protectedString = protectedString2;
    if (protectedString2 == null) {
      this.mcLA = null;
    } else {
      this.mcLA =
          (MC_CLASSLA)
              this.moduleManager.doomsDay.commandManager.chatCommand.findObject(
                  protectedString2.readString());
    }
  }

  @Override
  public MC_CLASSiE MC_METHODlM() {
    return this.mcYE == null ? super.MC_METHODlM() : this.mcYE.MC_METHODlM();
  }

  @Override
  public MC_CLASS9E MC_METHODmM() {
    return this.mcYE == null ? super.MC_METHODmM() : this.mcYE.MC_METHODmM();
  }

  @Override
  public String MC_METHODnM() {
    return this.mcYE == null ? super.MC_METHODnM() : this.mcYE.MC_METHODnM();
  }

  @Override
  public MC_CLASSbE MC_METHODQL() {
    return this.mcYE == null ? super.MC_METHODQL() : this.mcYE.MC_METHODQL();
  }

  @Override
  public MC_CLASSbE MC_METHODoM() {
    return this.mcYE == null ? super.MC_METHODoM() : this.mcYE.MC_METHODoM();
  }

  @Override
  public void MC_METHODRL(MC_CLASSbE enumVisible) {
    if (this.mcYE == null) {
      super.MC_METHODRL(enumVisible);
    } else {
      this.mcYE.MC_METHODRL(enumVisible);
    }
  }

  @Override
  public boolean MC_METHODpN(MC_CLASSaE team) {
    if (this.mcYE == null) {
      return super.MC_METHODpN(team);
    } else {
      return ((this.mcYE.MC_METHODpN(team)) || (super.MC_METHODpN(team)));
    }
  }

  @Override
  public Object getObject2() {
    return this.object2;
  }

  @Override
  public void setObject2(Object object22) {
    this.object2 = object22;
  }

  @Override
  public Collection MC_METHODqN() {
    return this.mcYE == null ? super.MC_METHODqN() : this.mcYE.MC_METHODqN();
  }
}
