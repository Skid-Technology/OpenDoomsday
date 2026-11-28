package com.doomsdayclient.command.chat;

import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.text.ProtectedString;
import java.util.Collection;
import net.minecraft.obf.MC_CLASSFB;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSiA;
import net.minecraft.obf.MC_CLASSiB;
import net.minecraft.obf.MC_CLASSkB;
import net.minecraft.obf.MC_CLASSlB;
import net.minecraft.obf.MC_CLASStA;

public class ChatScreen1_14 extends MC_CLASSiB implements ChatScreenProxy {
  public final MC_CLASStA mctA;
  public final MC_CLASSiB mciB;
  public final Object object;
  public final ModuleManager moduleManager;
  public MC_CLASSJA mcJA;
  public ProtectedString protectedString;
  public Object object2;

  public ChatScreen1_14(
      Object mcJA2, String text, Object object3, Object mciB2, ModuleManager moduleManager2) {
    super(MC_CLASSHA.MC_METHODMA().MC_FIELDEA.MC_METHODHE(), text);
    this.mctA = null;
    this.object = object3;
    this.mciB = (MC_CLASSiB) mciB2;
    this.moduleManager = moduleManager2;
    this.mcJA = (MC_CLASSJA) mcJA2;
  }

  public ChatScreen1_14(ProtectedString text, Object mctA2, ModuleManager moduleManager2) {
    super(
        ((MC_CLASStA) mctA2).MC_METHOD8D(),
        ((MC_CLASStA) mctA2).MC_METHOD9D() + ((MC_CLASStA) mctA2).MC_METHOD0D());
    this.mctA = (MC_CLASStA) mctA2;
    this.object = null;
    this.mciB = (MC_CLASSiB) ((MC_CLASStA) mctA2).MC_METHOD$D();
    this.moduleManager = moduleManager2;
    this.setProtectedString(text);
  }

  public ChatScreen1_14(Object mcJA2, Object mctA2, ModuleManager moduleManager2) {
    super(
        ((MC_CLASStA) mctA2).MC_METHOD8D(),
        ((MC_CLASStA) mctA2).MC_METHOD9D() + ((MC_CLASStA) mctA2).MC_METHOD0D());
    this.mctA = (MC_CLASStA) mctA2;
    this.object = null;
    if (((MC_CLASStA) mctA2).MC_METHOD$D() instanceof MC_CLASSiB) {
      this.mciB = (MC_CLASSiB) ((MC_CLASStA) mctA2).MC_METHOD$D();
    } else {
      this.mciB = null;
    }

    this.moduleManager = moduleManager2;
    this.mcJA = (MC_CLASSJA) mcJA2;
  }

  @Override
  public Object getMcIE() {
    return this.mciB;
  }

  public Object getMctA() {
    return this.mctA;
  }

  public ProtectedString getProtectedString() {
    return this.protectedString;
  }

  @Override
  public MC_CLASSJA MC_METHODAE(MC_CLASSJA iTextComponent) {
    Object value = this.mctA == null ? this.object : this.mctA.MC_METHODBE();
    MC_CLASSJA iTextComponent2;
    if (this.mciB == null) {
      iTextComponent2 = super.MC_METHODAE(iTextComponent);
    } else {
      iTextComponent2 = this.mciB.MC_METHODAE(iTextComponent);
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
  public MC_CLASSiA MC_METHODCE() {
    return this.mciB == null ? super.MC_METHODCE() : this.mciB.MC_METHODCE();
  }

  @Override
  public MC_CLASSkB MC_METHODDE() {
    return this.mciB == null ? super.MC_METHODDE() : this.mciB.MC_METHODDE();
  }

  @Override
  public MC_CLASSJA MC_METHODEE() {
    return this.mciB == null ? super.MC_METHODEE() : this.mciB.MC_METHODEE();
  }

  @Override
  public MC_CLASSlB MC_METHODFE() {
    return this.mciB == null ? super.MC_METHODFE() : this.mciB.MC_METHODFE();
  }

  @Override
  public MC_CLASSlB MC_METHODGE() {
    return this.mciB == null ? super.MC_METHODGE() : this.mciB.MC_METHODGE();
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
  public void MC_METHODnE(MC_CLASSlB visible) {
    if (this.mciB == null) {
      super.MC_METHODnE(visible);
    } else {
      this.mciB.MC_METHODnE(visible);
    }
  }

  @Override
  public boolean MC_METHODoE(MC_CLASSFB team) {
    if (this.mciB == null) {
      return super.MC_METHODoE(team);
    } else {
      return ((this.mciB.MC_METHODoE(team)) || (super.MC_METHODoE(team)));
    }
  }

  @Override
  public Collection MC_METHODyE() {
    return this.mciB == null ? super.MC_METHODyE() : this.mciB.MC_METHODyE();
  }
}
