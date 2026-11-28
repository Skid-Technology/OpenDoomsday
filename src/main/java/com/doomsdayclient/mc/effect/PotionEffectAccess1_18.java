package com.doomsdayclient.mc.effect;

import java.util.List;
import net.minecraft.obf.MC_CLASSYA;
import net.minecraft.obf.MC_CLASSZA;
import net.minecraft.obf.MC_CLASSbA;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSwA;

public class PotionEffectAccess1_18 extends PotionEffectAccess {
  public MC_CLASSbA mcbA;

  @Override
  public Object getObject(String text) {
    return new MC_CLASSkA(text);
  }

  @Override
  public void applyObject(Object component, int intValue, String text) {
    MC_CLASSkA textComponent;
    (textComponent = new MC_CLASSkA(text)).MC_METHODpD(MC_CLASSYA.MC_FIELDQC.MC_METHODoD(intValue));
    ((MC_CLASSbA) component).MC_METHODmA().add(textComponent);
  }

  @Override
  public void applyObject(
      Object component, StatusEffectAppearance statusEffectAppearance2, String text) {
    MC_CLASSkA textComponent;
    (textComponent = new MC_CLASSkA(text))
        .MC_METHODpD(
            MC_CLASSYA.MC_FIELDQC.MC_METHODoD(statusEffectAppearance2.index)
                .MC_METHODKE(statusEffectAppearance2.enabled)
                .MC_METHODLE(statusEffectAppearance2.active)
                .MC_METHODME(statusEffectAppearance2.visible)
                .MC_METHODNE(statusEffectAppearance2.initialized)
                .MC_METHODOE(statusEffectAppearance2.running)
                .MC_METHODPE((MC_CLASSwA) statusEffectAppearance2.object));
    ((MC_CLASSbA) component).MC_METHODmA().add(textComponent);
  }

  @Override
  public void applyObject(
      Object component, StatusEffectAppearance statusEffectAppearance2, Object text) {
    if (text instanceof String) {
      this.applyObject(component, statusEffectAppearance2, (String) text);
    } else {
      ((MC_CLASSbA) component).MC_METHODmA().add((MC_CLASSbA) text);
    }
  }

  @Override
  public PotionEffectAccess getPotionEffectAccess(Object mcbA2) {
    this.mcbA = (MC_CLASSbA) mcbA2;
    return this;
  }

  @Override
  public void setStatusEffectConsum(StatusEffectConsumer statusEffectConsum) {
    if (this.mcbA != null) {
      this.applyStatusEffectConsum(statusEffectConsum, this.mcbA, this.mcbA.MC_METHODlA());
    }
  }

  private void setMcYA(MC_CLASSYA mcYA) {
    MC_CLASSZA color;
    if ((color = mcYA.MC_METHODaA()) == null) {
      super.statusEffectAppearance.index = -1;
    } else {
      super.statusEffectAppearance.index = color.MC_METHODbA();
    }

    super.statusEffectAppearance.enabled = mcYA.MC_METHODfA();
    super.statusEffectAppearance.active = mcYA.MC_METHODgA();
    super.statusEffectAppearance.visible = mcYA.MC_METHODhA();
    super.statusEffectAppearance.initialized = mcYA.MC_METHODjA();
    super.statusEffectAppearance.running = mcYA.MC_METHODiA();
    super.statusEffectAppearance.integer = 0;
    super.statusEffectAppearance.object = mcYA.MC_METHODQE();
  }

  private void applyStatusEffectConsum(
      StatusEffectConsumer statusEffectConsumer, MC_CLASSbA textComponent, MC_CLASSYA style) {
    this.setMcYA(style);
    if (textComponent instanceof MC_CLASSkA) {
      statusEffectConsumer.applyString(
          ((MC_CLASSkA) textComponent).MC_METHODvC(), super.statusEffectAppearance);
    } else {
      statusEffectConsumer.applyString(textComponent.MC_METHODgB(), super.statusEffectAppearance);
    }

    List siblings = textComponent.MC_METHODmA();

    for (int siblingIndex = 0; siblingIndex < siblings.size(); siblingIndex++) {
      this.applyStatusEffectConsum(
          statusEffectConsumer,
          (MC_CLASSbA) siblings.get(siblingIndex),
          ((MC_CLASSbA) siblings.get(siblingIndex)).MC_METHODlA().MC_METHODwC(style));
    }
  }

  @Override
  public Object getObject(Object component) {
    return ((MC_CLASSbA) component).MC_METHODcE();
  }

  @Override
  public boolean matchesObject(Object value, Object value2) {
    return value.equals(value2);
  }

  @Override
  public boolean matchesObject(Object value) {
    return value instanceof MC_CLASSbA;
  }

  @Override
  public int getInt(Object value) {
    return value != null ? value.hashCode() : 0;
  }
}
