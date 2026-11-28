package com.doomsdayclient.command.chat;

import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.text.ProtectedString;
import java.util.Collection;
import net.minecraft.obf.MC_CLASS7E;
import net.minecraft.obf.MC_CLASS8E;
import net.minecraft.obf.MC_CLASS9E;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSDF;
import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSTA;
import net.minecraft.obf.MC_CLASSdF;

public class ChatScreen1_12 extends MC_CLASS8E implements ChatScreenProxy {
  public final MC_CLASSKA mcKA;
  public final MC_CLASS8E mc8E;
  public final Object object;
  public final ModuleManager moduleManager;
  public MC_CLASSTA mcTA;
  public ProtectedString protectedString;
  public Object object2;

  public ChatScreen1_12(
      Object mcTA2, String text, Object object3, Object mc8E2, ModuleManager moduleManager2) {
    super(MC_CLASSAA.MC_METHODAA().MC_FIELDjA.MC_METHODtL(), text);
    this.mcKA = null;
    this.object = object3;
    this.mc8E = (MC_CLASS8E) mc8E2;
    this.moduleManager = moduleManager2;
    this.mcTA = (MC_CLASSTA) mcTA2;
  }

  public ChatScreen1_12(ProtectedString text, MC_CLASSKA mcKA2, ModuleManager moduleManager2) {
    super(mcKA2.MC_METHODeK(), mcKA2.MC_METHODrN() + mcKA2.MC_METHOD2M());
    this.mcKA = mcKA2;
    this.object = null;
    if (mcKA2.MC_METHODLM() instanceof MC_CLASS8E) {
      this.mc8E = (MC_CLASS8E) mcKA2.MC_METHODLM();
    } else {
      this.mc8E = null;
    }

    this.moduleManager = moduleManager2;
    this.setProtectedString(text);
    mcKA2.MC_METHODjE();
  }

  public ChatScreen1_12(Object mcTA2, MC_CLASSKA mcKA2, ModuleManager moduleManager2) {
    super(mcKA2.MC_METHODeK(), mcKA2.MC_METHODrN() + mcKA2.MC_METHOD2M());
    this.mcKA = mcKA2;
    this.object = null;
    if (mcKA2.MC_METHODLM() instanceof MC_CLASS8E) {
      this.mc8E = (MC_CLASS8E) mcKA2.MC_METHODLM();
    } else {
      this.mc8E = null;
    }

    this.moduleManager = moduleManager2;
    this.mcTA = (MC_CLASSTA) mcTA2;
  }

  @Override
  public Object getMcIE() {
    return this.mc8E;
  }

  public Object getMcKA() {
    return this.mcKA;
  }

  @Override
  public MC_CLASSTA MC_METHODsN(MC_CLASSTA iTextComponent) {
    Object value = this.mcKA == null ? this.object : this.mcKA.MC_METHODkE();
    MC_CLASSTA iTextComponent2;
    if (this.mc8E == null) {
      iTextComponent2 = super.MC_METHODsN(iTextComponent);
    } else {
      iTextComponent2 = this.mc8E.MC_METHODsN(iTextComponent);
    }

    return this.mcTA == null || !value.equals(iTextComponent) && value != null
        ? iTextComponent2
        : this.mcTA;
  }

  public ProtectedString getProtectedString() {
    return this.protectedString;
  }

  public void setProtectedString(ProtectedString protectedString2) {
    this.protectedString = protectedString2;
    if (protectedString2 == null) {
      this.mcTA = null;
    } else {
      this.mcTA =
          (MC_CLASSTA)
              this.moduleManager.doomsDay.commandManager.chatCommand.findObject(
                  protectedString2.readString());
    }
  }

  @Override
  public MC_CLASSDF MC_METHODtN() {
    return this.mc8E == null ? super.MC_METHODtN() : super.MC_METHODtN();
  }

  @Override
  public MC_CLASSdF MC_METHODuN() {
    return this.mc8E == null ? super.MC_METHODuN() : this.mc8E.MC_METHODuN();
  }

  @Override
  public MC_CLASSTA MC_METHODvN() {
    return this.mc8E == null ? super.MC_METHODvN() : this.mc8E.MC_METHODvN();
  }

  @Override
  public MC_CLASS9E MC_METHODMM() {
    return this.mc8E == null ? super.MC_METHODMM() : this.mc8E.MC_METHODMM();
  }

  @Override
  public MC_CLASS9E MC_METHODwN() {
    return this.mc8E == null ? super.MC_METHODwN() : this.mc8E.MC_METHODwN();
  }

  @Override
  public void MC_METHODNM(MC_CLASS9E enumVisible) {
    if (this.mc8E == null) {
      super.MC_METHODNM(enumVisible);
    } else {
      this.mc8E.MC_METHODNM(enumVisible);
    }
  }

  @Override
  public boolean MC_METHOD1O(MC_CLASS7E team) {
    if (this.mc8E == null) {
      return super.MC_METHOD1O(team);
    } else {
      return ((this.mc8E.MC_METHOD1O(team)) || (super.MC_METHOD1O(team)));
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
  public Collection MC_METHOD2O() {
    return this.mc8E == null ? super.MC_METHOD2O() : this.mc8E.MC_METHOD2O();
  }
}
