package com.doomsdayclient.mc.effect;

import java.util.List;
import net.minecraft.obf.MC_CLASSFA;
import net.minecraft.obf.MC_CLASSIB;
import net.minecraft.obf.MC_CLASSQC;
import net.minecraft.obf.MC_CLASSRC;
import net.minecraft.obf.MC_CLASSSC;
import net.minecraft.obf.MC_CLASSTC;
import net.minecraft.obf.MC_CLASSUC;

public class PotionEffectAccess1_19 extends PotionEffectAccess {
  public MC_CLASSFA mcFA;

  @Override
  public Object getObject(String text) {
    return MC_CLASSQC.MC_METHODdG(new MC_CLASSUC(text));
  }

  @Override
  public void applyObject(Object component, int intValue, String text) {
    MC_CLASSQC mutableComponent;
    (mutableComponent = MC_CLASSQC.MC_METHODdG(new MC_CLASSUC(text)))
        .MC_METHODfG(MC_CLASSRC.MC_FIELD1D.MC_METHODeG(intValue));
    ((MC_CLASSFA) component).MC_METHODNG().add(mutableComponent);
  }

  @Override
  public void applyObject(
      Object component, StatusEffectAppearance statusEffectAppearance2, String text) {
    MC_CLASSQC mutableComponent;
    (mutableComponent = MC_CLASSQC.MC_METHODdG(new MC_CLASSUC(text)))
        .MC_METHODfG(
            MC_CLASSRC.MC_FIELD1D.MC_METHODeG(statusEffectAppearance2.index)
                .MC_METHODEH(statusEffectAppearance2.enabled)
                .MC_METHODFH(statusEffectAppearance2.active)
                .MC_METHODGH(statusEffectAppearance2.visible)
                .MC_METHODHH(statusEffectAppearance2.initialized)
                .MC_METHODIH(statusEffectAppearance2.running)
                .MC_METHODJH((MC_CLASSIB) statusEffectAppearance2.object));
    ((MC_CLASSFA) component).MC_METHODNG().add(mutableComponent);
  }

  @Override
  public void applyObject(
      Object component, StatusEffectAppearance statusEffectAppearance2, Object text) {
    if (text instanceof String) {
      this.applyObject(component, statusEffectAppearance2, (String) text);
    } else {
      ((MC_CLASSFA) component).MC_METHODNG().add((MC_CLASSFA) text);
    }
  }

  @Override
  public PotionEffectAccess getPotionEffectAccess(Object mcFA2) {
    this.mcFA = (MC_CLASSFA) mcFA2;
    return this;
  }

  @Override
  public void setStatusEffectConsum(StatusEffectConsumer statusEffectConsum) {
    if (this.mcFA != null) {
      this.applyStatusEffectConsum(statusEffectConsum, this.mcFA, this.mcFA.MC_METHODDG());
    }
  }

  private void setMcRC(MC_CLASSRC mcRC) {
    MC_CLASSSC color;
    if ((color = mcRC.MC_METHODEG()) == null) {
      super.statusEffectAppearance.index = -1;
    } else {
      super.statusEffectAppearance.index = color.MC_METHODFG();
    }

    super.statusEffectAppearance.enabled = mcRC.MC_METHODGG();
    super.statusEffectAppearance.active = mcRC.MC_METHODHG();
    super.statusEffectAppearance.visible = mcRC.MC_METHODIG();
    super.statusEffectAppearance.initialized = mcRC.MC_METHODJG();
    super.statusEffectAppearance.running = mcRC.MC_METHODKG();
    super.statusEffectAppearance.integer = 0;
    super.statusEffectAppearance.object = mcRC.MC_METHODKH();
  }

  private void applyStatusEffectConsum(
      StatusEffectConsumer statusEffectConsumer, MC_CLASSFA component, MC_CLASSRC style) {
    this.setMcRC(style);
    if (component.MC_METHODLG() instanceof MC_CLASSUC) {
      statusEffectConsumer.applyString(
          ((MC_CLASSUC) component.MC_METHODLG()).MC_METHODMG(), super.statusEffectAppearance);
    } else if (component.MC_METHODLG() != MC_CLASSTC.MC_FIELDzD) {
      statusEffectConsumer.applyString(component.MC_METHODRE(), super.statusEffectAppearance);
    }

    List siblings = component.MC_METHODNG();

    for (int siblingIndex = 0; siblingIndex < siblings.size(); siblingIndex++) {
      this.applyStatusEffectConsum(
          statusEffectConsumer,
          (MC_CLASSFA) siblings.get(siblingIndex),
          ((MC_CLASSFA) siblings.get(siblingIndex)).MC_METHODDG().MC_METHODOG(style));
    }
  }

  @Override
  public Object getObject(Object component) {
    return ((MC_CLASSFA) component).MC_METHODYH();
  }

  @Override
  public boolean matchesObject(Object value, Object value2) {
    return value.equals(value2);
  }

  @Override
  public boolean matchesObject(Object value) {
    return value instanceof MC_CLASSFA;
  }

  @Override
  public int getInt(Object value) {
    return value != null ? value.hashCode() : 0;
  }
}
