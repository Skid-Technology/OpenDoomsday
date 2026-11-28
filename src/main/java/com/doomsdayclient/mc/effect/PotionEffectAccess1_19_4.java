package com.doomsdayclient.mc.effect;

import java.util.List;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSbA;
import net.minecraft.obf.MC_CLASSfB;
import net.minecraft.obf.MC_CLASSgB;
import net.minecraft.obf.MC_CLASShB;
import net.minecraft.obf.MC_CLASSiB;
import net.minecraft.obf.MC_CLASSjB;

public class PotionEffectAccess1_19_4 extends PotionEffectAccess {
  public MC_CLASSHA mcHA;

  @Override
  public Object getObject(String text) {
    return MC_CLASSfB.MC_METHOD3C(new MC_CLASSjB(text));
  }

  @Override
  public void applyObject(Object component, int intValue, String text) {
    MC_CLASSfB mutableComponent;
    (mutableComponent = MC_CLASSfB.MC_METHOD3C(new MC_CLASSjB(text)))
        .MC_METHOD5C(MC_CLASSgB.MC_FIELD4B.MC_METHOD4C(intValue));
    ((MC_CLASSHA) component).MC_METHODqC().add(mutableComponent);
  }

  @Override
  public void applyObject(
      Object component, StatusEffectAppearance statusEffectAppearance2, String text) {
    MC_CLASSfB mutableComponent;
    (mutableComponent = MC_CLASSfB.MC_METHOD3C(new MC_CLASSjB(text)))
        .MC_METHOD5C(
            MC_CLASSgB.MC_FIELD4B
                .MC_METHOD4C(statusEffectAppearance2.index)
                .MC_METHODcD(statusEffectAppearance2.enabled)
                .MC_METHODdD(statusEffectAppearance2.active)
                .MC_METHODeD(statusEffectAppearance2.visible)
                .MC_METHODfD(statusEffectAppearance2.initialized)
                .MC_METHODgD(statusEffectAppearance2.running)
                .MC_METHODhD((MC_CLASSbA) statusEffectAppearance2.object));
    ((MC_CLASSHA) component).MC_METHODqC().add(mutableComponent);
  }

  @Override
  public void applyObject(
      Object component, StatusEffectAppearance statusEffectAppearance2, Object text) {
    if (text instanceof String) {
      this.applyObject(component, statusEffectAppearance2, (String) text);
    } else {
      ((MC_CLASSHA) component).MC_METHODqC().add((MC_CLASSHA) text);
    }
  }

  @Override
  public PotionEffectAccess getPotionEffectAccess(Object mcHA2) {
    this.mcHA = (MC_CLASSHA) mcHA2;
    return this;
  }

  @Override
  public void setStatusEffectConsum(StatusEffectConsumer statusEffectConsum) {
    if (this.mcHA != null) {
      this.applyStatusEffectConsum(statusEffectConsum, this.mcHA, this.mcHA.MC_METHODgC());
    }
  }

  private void setMcgB(MC_CLASSgB mcgB) {
    MC_CLASShB color;
    if ((color = mcgB.MC_METHODhC()) == null) {
      super.statusEffectAppearance.index = -1;
    } else {
      super.statusEffectAppearance.index = color.MC_METHODiC();
    }

    super.statusEffectAppearance.enabled = mcgB.MC_METHODjC();
    super.statusEffectAppearance.active = mcgB.MC_METHODkC();
    super.statusEffectAppearance.visible = mcgB.MC_METHODlC();
    super.statusEffectAppearance.initialized = mcgB.MC_METHODmC();
    super.statusEffectAppearance.running = mcgB.MC_METHODnC();
    super.statusEffectAppearance.integer = 0;
    super.statusEffectAppearance.object = mcgB.MC_METHODiD();
  }

  private void applyStatusEffectConsum(
      StatusEffectConsumer statusEffectConsumer, MC_CLASSHA component, MC_CLASSgB style) {
    this.setMcgB(style);
    if (component.MC_METHODoC() instanceof MC_CLASSjB) {
      statusEffectConsumer.applyString(
          ((MC_CLASSjB) component.MC_METHODoC()).MC_METHODpC(), super.statusEffectAppearance);
    } else if (component.MC_METHODoC() != MC_CLASSiB.MC_FIELD3B) {
      statusEffectConsumer.applyString(component.MC_METHOD2A(), super.statusEffectAppearance);
    }

    List siblings = component.MC_METHODqC();

    for (int siblingIndex = 0; siblingIndex < siblings.size(); siblingIndex++) {
      this.applyStatusEffectConsum(
          statusEffectConsumer,
          (MC_CLASSHA) siblings.get(siblingIndex),
          ((MC_CLASSHA) siblings.get(siblingIndex)).MC_METHODgC().MC_METHODrC(style));
    }
  }

  @Override
  public Object getObject(Object component) {
    return ((MC_CLASSHA) component).MC_METHODwD();
  }

  @Override
  public boolean matchesObject(Object value, Object value2) {
    return value.equals(value2);
  }

  @Override
  public boolean matchesObject(Object value) {
    return value instanceof MC_CLASSHA;
  }

  @Override
  public int getInt(Object value) {
    return value != null ? value.hashCode() : 0;
  }
}
