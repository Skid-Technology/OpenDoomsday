package com.doomsdayclient.mc.effect;

import java.util.List;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSbA;
import net.minecraft.obf.MC_CLASSdA;
import net.minecraft.obf.MC_CLASSmA;
import net.minecraft.obf.MC_CLASSyA;

public class PotionEffectAccess1_17 extends PotionEffectAccess {
  public MC_CLASSdA mcdA;

  @Override
  public Object getObject(String text) {
    return new MC_CLASSmA(text);
  }

  @Override
  public void applyObject(Object component, int intValue, String text) {
    MC_CLASSmA textComponent;
    (textComponent = new MC_CLASSmA(text)).MC_METHODAE(MC_CLASSaA.MC_FIELDaC.MC_METHOD_D(intValue));
    ((MC_CLASSdA) component).MC_METHODnA().add(textComponent);
  }

  @Override
  public void applyObject(
      Object component, StatusEffectAppearance statusEffectAppearance2, String text) {
    MC_CLASSmA textComponent;
    (textComponent = new MC_CLASSmA(text))
        .MC_METHODAE(
            MC_CLASSaA.MC_FIELDaC.MC_METHOD_D(statusEffectAppearance2.index)
                .MC_METHODjE(statusEffectAppearance2.enabled)
                .MC_METHODkE(statusEffectAppearance2.active)
                .MC_METHODlE(statusEffectAppearance2.visible)
                .MC_METHODmE(statusEffectAppearance2.initialized)
                .MC_METHODnE(statusEffectAppearance2.running)
                .MC_METHODoE((MC_CLASSyA) statusEffectAppearance2.object));
    ((MC_CLASSdA) component).MC_METHODnA().add(textComponent);
  }

  @Override
  public void applyObject(
      Object component, StatusEffectAppearance statusEffectAppearance2, Object text) {
    if (text instanceof String) {
      this.applyObject(component, statusEffectAppearance2, (String) text);
    } else {
      ((MC_CLASSdA) component).MC_METHODnA().add((MC_CLASSdA) text);
    }
  }

  @Override
  public PotionEffectAccess getPotionEffectAccess(Object mcdA2) {
    this.mcdA = (MC_CLASSdA) mcdA2;
    return this;
  }

  @Override
  public void setStatusEffectConsum(StatusEffectConsumer statusEffectConsum) {
    if (this.mcdA != null) {
      this.applyStatusEffectConsum(statusEffectConsum, this.mcdA, this.mcdA.MC_METHODmA());
    }
  }

  private void setMcaA(MC_CLASSaA mcaA) {
    MC_CLASSbA color;
    if ((color = mcaA.MC_METHODbA()) == null) {
      super.statusEffectAppearance.index = -1;
    } else {
      super.statusEffectAppearance.index = color.MC_METHODcA();
    }

    super.statusEffectAppearance.enabled = mcaA.MC_METHODgA();
    super.statusEffectAppearance.active = mcaA.MC_METHODhA();
    super.statusEffectAppearance.visible = mcaA.MC_METHODiA();
    super.statusEffectAppearance.initialized = mcaA.MC_METHODkA();
    super.statusEffectAppearance.running = mcaA.MC_METHODjA();
    super.statusEffectAppearance.integer = 0;
    super.statusEffectAppearance.object = mcaA.MC_METHODpE();
  }

  private void applyStatusEffectConsum(
      StatusEffectConsumer statusEffectConsumer, MC_CLASSdA textComponent, MC_CLASSaA style) {
    this.setMcaA(style);
    if (textComponent instanceof MC_CLASSmA) {
      statusEffectConsumer.applyString(
          ((MC_CLASSmA) textComponent).MC_METHODED(), super.statusEffectAppearance);
    } else {
      statusEffectConsumer.applyString(textComponent.MC_METHODsB(), super.statusEffectAppearance);
    }

    List siblings = textComponent.MC_METHODnA();

    for (int siblingIndex = 0; siblingIndex < siblings.size(); siblingIndex++) {
      this.applyStatusEffectConsum(
          statusEffectConsumer,
          (MC_CLASSdA) siblings.get(siblingIndex),
          ((MC_CLASSdA) siblings.get(siblingIndex)).MC_METHODmA().MC_METHODFD(style));
    }
  }

  @Override
  public Object getObject(Object component) {
    return ((MC_CLASSdA) component).MC_METHOD2E();
  }

  @Override
  public boolean matchesObject(Object value, Object value2) {
    return value.equals(value2);
  }

  @Override
  public boolean matchesObject(Object value) {
    return value instanceof MC_CLASSdA;
  }

  @Override
  public int getInt(Object value) {
    return value != null ? value.hashCode() : 0;
  }
}
