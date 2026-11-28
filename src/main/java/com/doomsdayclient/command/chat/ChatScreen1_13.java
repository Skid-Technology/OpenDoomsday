package com.doomsdayclient.command.chat;

import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.text.ProtectedString;
import java.util.Collection;
import net.minecraft.obf.MC_CLASS1A;
import net.minecraft.obf.MC_CLASSBB;
import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSCD;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSnC;
import net.minecraft.obf.MC_CLASSoC;
import net.minecraft.obf.MC_CLASSpC;

public class ChatScreen1_13 extends MC_CLASSoC implements ChatScreenProxy {
  public final MC_CLASSBB mcBB;
  public final MC_CLASSoC mcoC;
  public final Object object;
  public final ModuleManager moduleManager;
  public MC_CLASSJA mcJA;
  public ProtectedString protectedString;
  public Object object2;

  public ChatScreen1_13(
      Object mcJA2, String text, Object object3, Object mcoC2, ModuleManager moduleManager2) {
    super(MC_CLASSCA.MC_METHODCA().MC_FIELDRA.MC_METHODFG(), text);
    this.mcBB = null;
    this.object = object3;
    this.mcoC = (MC_CLASSoC) mcoC2;
    this.moduleManager = moduleManager2;
    this.mcJA = (MC_CLASSJA) mcJA2;
  }

  public ChatScreen1_13(ProtectedString text, Object mcBB2, ModuleManager moduleManager2) {
    super(
        ((MC_CLASSBB) mcBB2).MC_METHODZF(),
        ((MC_CLASSBB) mcBB2).MC_METHODdH() + ((MC_CLASSBB) mcBB2).MC_METHODyG());
    this.mcBB = (MC_CLASSBB) mcBB2;
    this.object = null;
    if (((MC_CLASSBB) mcBB2).MC_METHODaG() instanceof MC_CLASSoC) {
      this.mcoC = (MC_CLASSoC) ((MC_CLASSBB) mcBB2).MC_METHODaG();
    } else {
      this.mcoC = null;
    }

    this.moduleManager = moduleManager2;
    this.setProtectedString(text);
  }

  public ChatScreen1_13(Object mcJA2, Object mcBB2, ModuleManager moduleManager2) {
    super(
        ((MC_CLASSBB) mcBB2).MC_METHODZF(),
        ((MC_CLASSBB) mcBB2).MC_METHODdH() + ((MC_CLASSBB) mcBB2).MC_METHODyG());
    this.mcBB = (MC_CLASSBB) mcBB2;
    this.object = null;
    if (((MC_CLASSBB) mcBB2).MC_METHODaG() instanceof MC_CLASSoC) {
      this.mcoC = (MC_CLASSoC) ((MC_CLASSBB) mcBB2).MC_METHODaG();
    } else {
      this.mcoC = null;
    }

    this.moduleManager = moduleManager2;
    this.mcJA = (MC_CLASSJA) mcJA2;
  }

  @Override
  public Object getMcIE() {
    return this.mcoC;
  }

  public Object getMcBB() {
    return this.mcBB;
  }

  public ProtectedString getProtectedString() {
    return this.protectedString;
  }

  @Override
  public MC_CLASSJA MC_METHODeH(MC_CLASSJA iTextComponent) {
    Object value = this.mcBB == null ? this.object : this.mcBB.MC_METHODZB();
    MC_CLASSJA iTextComponent2;
    if (this.mcoC == null) {
      iTextComponent2 = super.MC_METHODeH(iTextComponent);
    } else {
      iTextComponent2 = this.mcoC.MC_METHODeH(iTextComponent);
    }

    return this.mcJA == null || !value.equals(iTextComponent) && value != null
        ? iTextComponent2
        : this.mcJA;
  }

  public void setProtectedString(ProtectedString protectedString2) {
    this.protectedString = protectedString2;
    if (protectedString2 == null) {
      this.mcJA = null;
    } else {
      this.mcJA =
          (MC_CLASSJA)
              this.moduleManager.doomsDay.commandManager.chatCommand.findObject(
                  protectedString2.readString());
    }
  }

  @Override
  public MC_CLASS1A MC_METHODfH() {
    return this.mcoC == null ? super.MC_METHODfH() : this.mcoC.MC_METHODfH();
  }

  @Override
  public MC_CLASSCD MC_METHODgH() {
    return this.mcoC == null ? super.MC_METHODgH() : this.mcoC.MC_METHODgH();
  }

  @Override
  public MC_CLASSJA MC_METHODhH() {
    return this.mcoC == null ? super.MC_METHODhH() : this.mcoC.MC_METHODhH();
  }

  @Override
  public MC_CLASSpC MC_METHODbG() {
    return this.mcoC == null ? super.MC_METHODbG() : this.mcoC.MC_METHODbG();
  }

  @Override
  public MC_CLASSpC MC_METHODiH() {
    return this.mcoC == null ? super.MC_METHODiH() : this.mcoC.MC_METHODiH();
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
  public void MC_METHODcG(MC_CLASSpC visible) {
    if (this.mcoC == null) {
      super.MC_METHODcG(visible);
    } else {
      this.mcoC.MC_METHODcG(visible);
    }
  }

  @Override
  public boolean MC_METHOD0H(MC_CLASSnC team) {
    if (this.mcoC == null) {
      return super.MC_METHOD0H(team);
    } else {
      return ((this.mcoC.MC_METHOD0H(team)) || (super.MC_METHOD0H(team)));
    }
  }

  @Override
  public Collection MC_METHODGI() {
    return this.mcoC == null ? super.MC_METHODGI() : this.mcoC.MC_METHODGI();
  }
}
