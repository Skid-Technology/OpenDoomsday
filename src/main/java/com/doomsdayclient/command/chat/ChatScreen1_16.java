package com.doomsdayclient.command.chat;

import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.text.ProtectedString;
import java.util.Collection;
import net.minecraft.obf.MC_CLASS5F;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSAG;
import net.minecraft.obf.MC_CLASSBE;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSSD;
import net.minecraft.obf.MC_CLASSTA;
import net.minecraft.obf.MC_CLASSmG;
import net.minecraft.obf.MC_CLASStC;

public class ChatScreen1_16 extends MC_CLASS5F implements ChatScreenProxy {
  public final MC_CLASSGA mcGA;
  public final MC_CLASS5F mc5F;
  public final Object object;
  public final ModuleManager moduleManager;
  public MC_CLASSBE mcBE;
  public ProtectedString protectedString;
  public Object object2;

  public ChatScreen1_16(
      Object mcBE2, String text, Object object3, Object mc5F2, ModuleManager moduleManager2) {
    super(MC_CLASSAA.MC_METHODAA().MC_FIELDjA.MC_METHODdO(), text);
    this.mcGA = null;
    this.object = object3;
    this.mc5F = (MC_CLASS5F) mc5F2;
    this.moduleManager = moduleManager2;
    this.mcBE = (MC_CLASSBE) mcBE2;
  }

  public ChatScreen1_16(ProtectedString text, Object mcGA2, ModuleManager moduleManager2) {
    super(
        ((MC_CLASSGA) mcGA2).MC_METHOD4M(),
        ((MC_CLASSGA) mcGA2).MC_METHODER() + ((MC_CLASSGA) mcGA2).MC_METHODyP());
    this.mcGA = (MC_CLASSGA) mcGA2;
    this.object = null;
    this.mc5F = (MC_CLASS5F) ((MC_CLASSGA) mcGA2).MC_METHOD4O();
    this.moduleManager = moduleManager2;
    this.setProtectedString(text);
  }

  public ChatScreen1_16(Object mcBE2, Object mcGA2, ModuleManager moduleManager2) {
    super(
        ((MC_CLASSGA) mcGA2).MC_METHOD4M(),
        ((MC_CLASSGA) mcGA2).MC_METHODER() + ((MC_CLASSGA) mcGA2).MC_METHODyP());
    this.mcGA = (MC_CLASSGA) mcGA2;
    this.object = null;
    if (((MC_CLASSGA) mcGA2).MC_METHOD4O() instanceof MC_CLASS5F) {
      this.mc5F = (MC_CLASS5F) ((MC_CLASSGA) mcGA2).MC_METHOD4O();
    } else {
      this.mc5F = null;
    }

    this.moduleManager = moduleManager2;
    this.mcBE = (MC_CLASSBE) mcBE2;
  }

  @Override
  public Object getMcIE() {
    return this.mc5F;
  }

  public Object getMcGA() {
    return this.mcGA;
  }

  @Override
  public MC_CLASSBE MC_METHODFR(MC_CLASSTA iTextComponent) {
    Object value = this.mcGA == null ? this.object : this.mcGA.MC_METHODUF();
    if (this.mcBE == null || !value.equals(iTextComponent) && value != null) {
      return this.mc5F == null
          ? super.MC_METHODFR(iTextComponent)
          : this.mc5F.MC_METHODFR(iTextComponent);
    } else {
      return this.mcBE;
    }
  }

  public ProtectedString getProtectedString() {
    return this.protectedString;
  }

  public void setProtectedString(ProtectedString protectedString2) {
    this.protectedString = protectedString2;
    if (protectedString2 == null) {
      this.mcBE = null;
    } else {
      this.mcBE =
          (MC_CLASSBE)
              this.moduleManager.doomsDay.commandManager.chatCommand.findObject(
                  protectedString2.readString());
    }
  }

  @Override
  public MC_CLASStC MC_METHODGR() {
    return this.mc5F == null ? super.MC_METHODGR() : this.mc5F.MC_METHODGR();
  }

  @Override
  public MC_CLASSmG MC_METHODHR() {
    return this.mc5F == null ? super.MC_METHODHR() : this.mc5F.MC_METHODHR();
  }

  @Override
  public MC_CLASSBE MC_METHODIR() {
    return this.mc5F == null ? super.MC_METHODIR() : this.mc5F.MC_METHODIR();
  }

  @Override
  public MC_CLASSAG MC_METHOD5O() {
    return this.mc5F == null ? super.MC_METHOD5O() : this.mc5F.MC_METHOD5O();
  }

  @Override
  public MC_CLASSAG MC_METHODJR() {
    return this.mc5F == null ? super.MC_METHODJR() : this.mc5F.MC_METHODJR();
  }

  @Override
  public void MC_METHOD6O(MC_CLASSAG visible) {
    if (this.mc5F == null) {
      super.MC_METHOD6O(visible);
    } else {
      this.mc5F.MC_METHOD6O(visible);
    }
  }

  @Override
  public boolean MC_METHODZS(MC_CLASSSD team) {
    if (this.mc5F == null) {
      return super.MC_METHODZS(team);
    } else {
      return ((this.mc5F.MC_METHODZS(team)) || (super.MC_METHODZS(team)));
    }
  }

  @Override
  public Collection MC_METHOD3S() {
    return this.mc5F == null ? super.MC_METHOD3S() : this.mc5F.MC_METHOD3S();
  }

  @Override
  public Object getObject2() {
    return this.object2;
  }

  @Override
  public void setObject2(Object object22) {
    this.object2 = object22;
  }
}
