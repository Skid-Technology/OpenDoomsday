package com.doomsdayclient.command.chat;

import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.text.ProtectedString;
import java.util.Collection;
import net.minecraft.obf.MC_CLASS.B;
import net.minecraft.obf.MC_CLASS0B;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSCC;
import net.minecraft.obf.MC_CLASSFB;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASS_B;

public class ChatScreen1_19 extends B implements ChatScreenProxy {
  public final MC_CLASSLA mcLA;
  public final B b;
  public final Object object;
  public final ModuleManager moduleManager;
  public MC_CLASSFB mcFB;
  public ProtectedString protectedString;
  public Object object2;

  public ChatScreen1_19(
      Object mcFB2, String text, Object object3, Object b2, ModuleManager moduleManager2) {
    super(MC_CLASSAA.MC_METHODAA().MC_FIELDEA.MC_METHODsE(), text);
    this.mcLA = null;
    this.object = object3;
    this.b = (B) b2;
    this.moduleManager = moduleManager2;
    this.mcFB = (MC_CLASSFB) mcFB2;
  }

  public ChatScreen1_19(ProtectedString text, MC_CLASSLA mcLA2, ModuleManager moduleManager2) {
    super(mcLA2.MC_METHOD$D(), mcLA2.MC_METHODNB() + mcLA2.MC_METHODSF());
    this.mcLA = mcLA2;
    this.object = null;
    this.b = (B) mcLA2.MC_METHODxE();
    this.moduleManager = moduleManager2;
    this.setProtectedString(text);
  }

  public ChatScreen1_19(Object mcFB2, MC_CLASSLA mcLA2, ModuleManager moduleManager2) {
    super(mcLA2.MC_METHOD$D(), mcLA2.MC_METHODNB() + mcLA2.MC_METHODSF());
    this.mcLA = mcLA2;
    this.object = null;
    if (mcLA2.MC_METHODxE() instanceof B) {
      this.b = (B) mcLA2.MC_METHODxE();
    } else {
      this.b = null;
    }

    this.moduleManager = moduleManager2;
    this.mcFB = (MC_CLASSFB) mcFB2;
  }

  @Override
  public Object getMcIE() {
    return this.b;
  }

  public Object getMcLA() {
    return this.mcLA;
  }

  public ProtectedString getProtectedString() {
    return this.protectedString;
  }

  @Override
  public String MC_METHOD8F(String text) {
    Object value = this.mcLA == null ? this.object : this.mcLA.MC_METHODNB();
    String text2;
    if (this.b == null) {
      text2 = super.MC_METHOD8F(text);
    } else {
      text2 = this.b.MC_METHOD8F(text);
    }

    return this.mcFB == null || !value.equals(text) && value != null
        ? text2
        : this.mcFB.MC_METHODMB();
  }

  public void setProtectedString(ProtectedString protectedString2) {
    this.protectedString = protectedString2;
    if (protectedString2 == null) {
      this.mcFB = null;
    } else {
      this.mcFB =
          (MC_CLASSFB)
              this.moduleManager.doomsDay.commandManager.chatCommand.findObject(
                  protectedString2.readString());
    }
  }

  @Override
  public MC_CLASSCC MC_METHODBF() {
    return this.b == null ? super.MC_METHODBF() : this.b.MC_METHODBF();
  }

  @Override
  public MC_CLASS_B MC_METHODyE() {
    return this.b == null ? super.MC_METHODyE() : this.b.MC_METHODyE();
  }

  @Override
  public MC_CLASS_B MC_METHOD9F() {
    return this.b == null ? super.MC_METHOD9F() : this.b.MC_METHOD9F();
  }

  @Override
  public void MC_METHODzE(MC_CLASS_B enumVisible) {
    if (this.b == null) {
      super.MC_METHODzE(enumVisible);
    } else {
      this.b.MC_METHODzE(enumVisible);
    }
  }

  @Override
  public boolean MC_METHODuG(MC_CLASS0B team) {
    if (this.b == null) {
      return super.MC_METHODuG(team);
    } else {
      return ((this.b.MC_METHODuG(team)) || (super.MC_METHODuG(team)));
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
  public Collection MC_METHODvG() {
    return this.b == null ? super.MC_METHODvG() : this.b.MC_METHODvG();
  }
}
