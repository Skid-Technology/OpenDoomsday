package com.doomsdayclient.command.chat;

import com.doomsdayclient.mc.physics.Vec3dAccess;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.text.ProtectedString;
import java.util.Collection;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSIE;
import net.minecraft.obf.MC_CLASSJE;
import net.minecraft.obf.MC_CLASSKE;
import net.minecraft.obf.MC_CLASSQB;
import net.minecraft.obf.MC_CLASSRJ;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSyF;

public class ChatScreen1_21 extends MC_CLASSIE implements ChatScreenProxy {
  public final MC_CLASSkA mckA;
  public final MC_CLASSIE mcIE;
  public final Object object;
  public final ModuleManager moduleManager;
  public MC_CLASSKE mcKE;
  public ProtectedString protectedString;
  private Object object2;

  public ChatScreen1_21(
      Object mcKE2, String text, Object object3, Object mcIE2, ModuleManager moduleManager2) {
    super(MC_CLASSAA.MC_METHODuA().MC_FIELDiB.MC_METHODMJ(), text);
    this.mckA = null;
    this.object = object3;
    this.mcIE = (MC_CLASSIE) mcIE2;
    this.moduleManager = moduleManager2;
    this.mcKE = (MC_CLASSKE) mcKE2;
    this.execute();
  }

  public ChatScreen1_21(ProtectedString text, MC_CLASSkA mckA2, ModuleManager moduleManager2) {
    super(
        MC_CLASSAA.MC_METHODuA().MC_FIELDiB.MC_METHODMJ(),
        mckA2.MC_METHODZD() + mckA2.MC_METHOD1F());
    this.mckA = mckA2;
    this.object = null;
    this.mcIE = (MC_CLASSIE) moduleManager2.minecraftBridge.minecraftGameBridge.lookupObject(mckA2);
    this.moduleManager = moduleManager2;
    this.setProtectedString(text);
    this.execute();
  }

  public ChatScreen1_21(Object mcKE2, MC_CLASSkA mckA2, ModuleManager moduleManager2) {
    super(
        MC_CLASSAA.MC_METHODuA().MC_FIELDiB.MC_METHODMJ(),
        mckA2.MC_METHODZD() + mckA2.MC_METHOD1F());
    this.mckA = mckA2;
    this.object = null;
    this.mcIE = (MC_CLASSIE) moduleManager2.minecraftBridge.minecraftGameBridge.lookupObject(mckA2);
    this.moduleManager = moduleManager2;
    this.mcKE = (MC_CLASSKE) mcKE2;
    this.execute();
  }

  @Override
  public Object getObject2() {
    return this.object2;
  }

  @Override
  public void setObject2(Object object22) {
    this.object2 = object22;
  }

  public ProtectedString getProtectedString() {
    return this.protectedString;
  }

  @Override
  public Object getMcIE() {
    return this.mcIE;
  }

  public Object getMckA() {
    return this.mckA;
  }

  public void setProtectedString(ProtectedString protectedString2) {
    this.protectedString = protectedString2;
    if (protectedString2 == null) {
      this.mcKE = null;
    } else {
      this.mcKE =
          (MC_CLASSKE)
              this.moduleManager.doomsDay.commandManager.chatCommand.findObject(
                  protectedString2.readString());
    }
  }

  @Override
  public MC_CLASSKE MC_METHODQU(MC_CLASSQB component) {
    Object value = this.mckA == null ? this.object : this.mckA.MC_METHODXB();
    if (this.mcKE == null || !value.equals(component) && value != null) {
      return this.mcIE == null ? super.MC_METHODQU(component) : this.mcIE.MC_METHODQU(component);
    } else {
      return this.mcKE;
    }
  }

  private void execute() {
    if (this.mcIE != null) {
      Vec3dAccess.writeObject(this.mcIE, this);
    }
  }

  @Override
  public MC_CLASSRJ MC_METHODRU() {
    return this.mcIE == null ? super.MC_METHODRU() : this.mcIE.MC_METHODRU();
  }

  @Override
  public MC_CLASSQB MC_METHODSU() {
    return this.mcIE == null ? super.MC_METHODSU() : this.mcIE.MC_METHODSU();
  }

  @Override
  public MC_CLASSyF MC_METHODaK() {
    return this.mcIE == null ? super.MC_METHODaK() : this.mcIE.MC_METHODaK();
  }

  @Override
  public MC_CLASSKE MC_METHODTU() {
    return this.mcIE == null ? super.MC_METHODTU() : this.mcIE.MC_METHODTU();
  }

  @Override
  public void MC_METHODZK(MC_CLASSyF visibility) {
    if (this.mcIE == null) {
      super.MC_METHODZK(visibility);
    } else {
      this.mcIE.MC_METHODZK(visibility);
    }
  }

  @Override
  public MC_CLASSyF MC_METHODUU() {
    return this.mcIE == null ? super.MC_METHODUU() : this.mcIE.MC_METHODUU();
  }

  @Override
  public Collection MC_METHODOK() {
    return this.mcIE == null ? super.MC_METHODOK() : this.mcIE.MC_METHODOK();
  }

  @Override
  public boolean MC_METHODVU(MC_CLASSJE team) {
    if (this.mcIE == null) {
      return super.MC_METHODVU(team);
    } else {
      return ((this.mcIE.MC_METHODVU(team)) || (super.MC_METHODVU(team)));
    }
  }
}
