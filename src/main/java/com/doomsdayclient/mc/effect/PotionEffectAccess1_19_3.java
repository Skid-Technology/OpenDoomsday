package com.doomsdayclient.mc.effect;

import java.util.List;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSfB;
import net.minecraft.obf.MC_CLASSgB;
import net.minecraft.obf.MC_CLASShB;
import net.minecraft.obf.MC_CLASSiA;
import net.minecraft.obf.MC_CLASSiB;
import net.minecraft.obf.MC_CLASSjB;

public class PotionEffectAccess1_19_3 extends PotionEffectAccess {
  public MC_CLASSNA mcNA;

  @Override
  public Object getObject(String text) {
    return MC_CLASSfB.MC_METHOD2C(new MC_CLASSjB(text));
  }

  @Override
  public void applyObject(Object component, int intValue, String text) {
    MC_CLASSfB mutableComponent;
    (mutableComponent = MC_CLASSfB.MC_METHOD2C(new MC_CLASSjB(text)))
        .MC_METHOD4C(MC_CLASSgB.MC_FIELD0B.MC_METHOD3C(intValue));
    ((MC_CLASSNA) component).MC_METHODpC().add(mutableComponent);
  }

  @Override
  public void applyObject(
      Object component, StatusEffectAppearance statusEffectAppearance2, String text) {
    MC_CLASSfB mutableComponent;
    (mutableComponent = MC_CLASSfB.MC_METHOD2C(new MC_CLASSjB(text)))
        .MC_METHOD4C(
            MC_CLASSgB.MC_FIELD0B
                .MC_METHOD3C(statusEffectAppearance2.index)
                .MC_METHODbD(statusEffectAppearance2.enabled)
                .MC_METHODcD(statusEffectAppearance2.active)
                .MC_METHODdD(statusEffectAppearance2.visible)
                .MC_METHODeD(statusEffectAppearance2.initialized)
                .MC_METHODfD(statusEffectAppearance2.running)
                .MC_METHODgD((MC_CLASSiA) statusEffectAppearance2.object));
    ((MC_CLASSNA) component).MC_METHODpC().add(mutableComponent);
  }

  @Override
  public void applyObject(
      Object component, StatusEffectAppearance statusEffectAppearance2, Object text) {
    if (text instanceof String) {
      this.applyObject(component, statusEffectAppearance2, (String) text);
    } else {
      ((MC_CLASSNA) component).MC_METHODpC().add((MC_CLASSNA) text);
    }
  }

  @Override
  public PotionEffectAccess getPotionEffectAccess(Object mcNA2) {
    this.mcNA = (MC_CLASSNA) mcNA2;
    return this;
  }

  @Override
  public void setStatusEffectConsum(StatusEffectConsumer statusEffectConsum) {
    if (this.mcNA != null) {
      this.applyStatusEffectConsum(statusEffectConsum, this.mcNA, this.mcNA.MC_METHODfC());
    }
  }

  private void setMcgB(MC_CLASSgB mcgB) {
    MC_CLASShB color;
    if ((color = mcgB.MC_METHODgC()) == null) {
      super.statusEffectAppearance.index = -1;
    } else {
      super.statusEffectAppearance.index = color.MC_METHODhC();
    }

    super.statusEffectAppearance.enabled = mcgB.MC_METHODiC();
    super.statusEffectAppearance.active = mcgB.MC_METHODjC();
    super.statusEffectAppearance.visible = mcgB.MC_METHODkC();
    super.statusEffectAppearance.initialized = mcgB.MC_METHODlC();
    super.statusEffectAppearance.running = mcgB.MC_METHODmC();
    super.statusEffectAppearance.integer = 0;
    super.statusEffectAppearance.object = mcgB.MC_METHODhD();
  }

  private void applyStatusEffectConsum(
      StatusEffectConsumer statusEffectConsumer, MC_CLASSNA component, MC_CLASSgB style) {
    this.setMcgB(style);
    if (component.MC_METHODnC() instanceof MC_CLASSjB) {
      statusEffectConsumer.applyString(
          ((MC_CLASSjB) component.MC_METHODnC()).MC_METHODoC(), super.statusEffectAppearance);
    } else if (component.MC_METHODnC() != MC_CLASSiB.MC_FIELD9B) {
      statusEffectConsumer.applyString(component.MC_METHOD3A(), super.statusEffectAppearance);
    }

    List siblings = component.MC_METHODpC();

    for (int siblingIndex = 0; siblingIndex < siblings.size(); siblingIndex++) {
      this.applyStatusEffectConsum(
          statusEffectConsumer,
          (MC_CLASSNA) siblings.get(siblingIndex),
          ((MC_CLASSNA) siblings.get(siblingIndex)).MC_METHODfC().MC_METHODqC(style));
    }
  }

  @Override
  public Object getObject(Object component) {
    return ((MC_CLASSNA) component).MC_METHODvD();
  }

  @Override
  public boolean matchesObject(Object value, Object value2) {
    return value.equals(value2);
  }

  @Override
  public boolean matchesObject(Object value) {
    return value instanceof MC_CLASSNA;
  }

  @Override
  public int getInt(Object value) {
    return value != null ? value.hashCode() : 0;
  }
}
