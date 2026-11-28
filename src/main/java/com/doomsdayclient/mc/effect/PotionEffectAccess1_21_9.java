package com.doomsdayclient.mc.effect;

import java.util.List;
import net.minecraft.obf.MC_CLASSGE;
import net.minecraft.obf.MC_CLASSHE;
import net.minecraft.obf.MC_CLASSKE;
import net.minecraft.obf.MC_CLASSQB;
import net.minecraft.obf.MC_CLASSlG;
import net.minecraft.obf.MC_CLASSnG;
import net.minecraft.obf.MC_CLASSoG;

public class PotionEffectAccess1_21_9 extends PotionEffectAccess {
  public MC_CLASSQB mcQB;

  @Override
  public Object getObject(String text) {
    return MC_CLASSKE.MC_METHOD$L(new MC_CLASSlG(text));
  }

  @Override
  public void applyObject(Object component, int intValue, String text) {
    MC_CLASSKE mutableComponent;
    (mutableComponent = MC_CLASSKE.MC_METHOD$L(new MC_CLASSlG(text)))
        .MC_METHODAM(MC_CLASSHE.MC_FIELDBG.MC_METHOD_L(intValue));
    ((MC_CLASSQB) component).MC_METHODrF().add(mutableComponent);
  }

  @Override
  public void applyObject(
      Object component, StatusEffectAppearance statusEffectAppearance2, String text) {
    MC_CLASSKE mutableComponent = MC_CLASSKE.MC_METHOD$L(new MC_CLASSlG(text));
    MC_CLASSHE style =
        MC_CLASSHE
            .MC_FIELDBG
            .MC_METHOD_L(statusEffectAppearance2.index)
            .MC_METHODBM(statusEffectAppearance2.enabled)
            .MC_METHODCM(statusEffectAppearance2.active)
            .MC_METHODDM(statusEffectAppearance2.visible)
            .MC_METHODEM(statusEffectAppearance2.initialized)
            .MC_METHODFM(statusEffectAppearance2.running)
            .MC_METHODGM((MC_CLASSnG) statusEffectAppearance2.object);
    if (statusEffectAppearance2.integer != statusEffectAppearance2.integer) {
      style =
          style.MC_METHODHM(
              statusEffectAppearance2.integer == null ? 0 : statusEffectAppearance2.integer);
    }

    mutableComponent.MC_METHODAM(style);
    ((MC_CLASSQB) component).MC_METHODrF().add(mutableComponent);
  }

  @Override
  public void applyObject(
      Object component, StatusEffectAppearance statusEffectAppearance2, Object text) {
    if (text instanceof String) {
      this.applyObject(component, statusEffectAppearance2, (String) text);
    } else {
      ((MC_CLASSQB) component).MC_METHODrF().add((MC_CLASSQB) text);
    }
  }

  @Override
  public PotionEffectAccess getPotionEffectAccess(Object mcQB2) {
    this.mcQB = (MC_CLASSQB) mcQB2;
    return this;
  }

  @Override
  public void setStatusEffectConsum(StatusEffectConsumer statusEffectConsum) {
    if (this.mcQB != null) {
      this.applyStatusEffectConsum(statusEffectConsum, this.mcQB, this.mcQB.MC_METHODpF());
    }
  }

  private void setMcHE(MC_CLASSHE mcHE) {
    MC_CLASSGE color;
    if ((color = mcHE.MC_METHODqF()) == null) {
      super.statusEffectAppearance.index = -1;
    } else {
      super.statusEffectAppearance.index = color.MC_METHODnF();
    }

    super.statusEffectAppearance.enabled = mcHE.MC_METHODIM();
    super.statusEffectAppearance.active = mcHE.MC_METHODJM();
    super.statusEffectAppearance.visible = mcHE.MC_METHODKM();
    super.statusEffectAppearance.initialized = mcHE.MC_METHODLM();
    super.statusEffectAppearance.running = mcHE.MC_METHODMM();
    super.statusEffectAppearance.integer = mcHE.MC_METHODNM();
    super.statusEffectAppearance.object = mcHE.MC_METHODOM();
  }

  private void applyStatusEffectConsum(
      StatusEffectConsumer statusEffectConsumer, MC_CLASSQB component, MC_CLASSHE style) {
    this.setMcHE(style);
    if (component.MC_METHODPM() instanceof MC_CLASSoG) {
      statusEffectConsumer.applyString(
          ((MC_CLASSoG) component.MC_METHODPM()).MC_METHODQM(), super.statusEffectAppearance);
    } else if (component.MC_METHODPM() != MC_CLASSoG.MC_FIELDCG) {
      statusEffectConsumer.applyString(component.MC_METHODYB(), super.statusEffectAppearance);
    }

    List siblings = component.MC_METHODrF();

    for (int siblingIndex = 0; siblingIndex < siblings.size(); siblingIndex++) {
      this.applyStatusEffectConsum(
          statusEffectConsumer,
          (MC_CLASSQB) siblings.get(siblingIndex),
          ((MC_CLASSQB) siblings.get(siblingIndex)).MC_METHODpF().MC_METHODRM(style));
    }
  }

  @Override
  public Object getObject(Object component) {
    return ((MC_CLASSQB) component).MC_METHODCK();
  }

  @Override
  public boolean matchesObject(Object value, Object value2) {
    return value.equals(value2);
  }

  @Override
  public boolean matchesObject(Object value) {
    return value instanceof MC_CLASSQB;
  }

  @Override
  public int getInt(Object value) {
    return value != null ? value.hashCode() : 0;
  }
}
