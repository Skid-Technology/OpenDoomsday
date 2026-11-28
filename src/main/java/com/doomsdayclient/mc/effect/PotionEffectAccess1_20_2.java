package com.doomsdayclient.mc.effect;

import java.util.List;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSKB;
import net.minecraft.obf.MC_CLASSLB;
import net.minecraft.obf.MC_CLASSMB;
import net.minecraft.obf.MC_CLASSNB;
import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASSSB;

public class PotionEffectAccess1_20_2 extends PotionEffectAccess {
  public MC_CLASSIA mcIA;

  @Override
  public Object getObject(String text) {
    return MC_CLASSSB.MC_METHOD8B(new MC_CLASSNB(text));
  }

  @Override
  public void applyObject(Object component, int intValue, String text) {
    MC_CLASSSB mutableComponent;
    (mutableComponent = MC_CLASSSB.MC_METHOD8B(new MC_CLASSNB(text)))
        .MC_METHOD0B(MC_CLASSKB.MC_FIELDqB.MC_METHOD9B(intValue));
    ((MC_CLASSIA) component).MC_METHODvB().add(mutableComponent);
  }

  @Override
  public void applyObject(
      Object component, StatusEffectAppearance statusEffectAppearance2, String text) {
    MC_CLASSSB mutableComponent;
    (mutableComponent = MC_CLASSSB.MC_METHOD8B(new MC_CLASSNB(text)))
        .MC_METHOD0B(
            MC_CLASSKB.MC_FIELDqB.MC_METHOD9B(statusEffectAppearance2.index)
                .MC_METHODhC(statusEffectAppearance2.enabled)
                .MC_METHODiC(statusEffectAppearance2.active)
                .MC_METHODjC(statusEffectAppearance2.visible)
                .MC_METHODkC(statusEffectAppearance2.initialized)
                .MC_METHODlC(statusEffectAppearance2.running)
                .MC_METHODmC((MC_CLASSPA) statusEffectAppearance2.object));
    ((MC_CLASSIA) component).MC_METHODvB().add(mutableComponent);
  }

  @Override
  public void applyObject(
      Object component, StatusEffectAppearance statusEffectAppearance2, Object text) {
    if (text instanceof String) {
      this.applyObject(component, statusEffectAppearance2, (String) text);
    } else {
      ((MC_CLASSIA) component).MC_METHODvB().add((MC_CLASSIA) text);
    }
  }

  @Override
  public PotionEffectAccess getPotionEffectAccess(Object mcIA2) {
    this.mcIA = (MC_CLASSIA) mcIA2;
    return this;
  }

  @Override
  public void setStatusEffectConsum(StatusEffectConsumer statusEffectConsum) {
    if (this.mcIA != null) {
      this.applyStatusEffectConsum(statusEffectConsum, this.mcIA, this.mcIA.MC_METHODlB());
    }
  }

  private void setMcKB(MC_CLASSKB mcKB) {
    MC_CLASSLB color;
    if ((color = mcKB.MC_METHODmB()) == null) {
      super.statusEffectAppearance.index = -1;
    } else {
      super.statusEffectAppearance.index = color.MC_METHODnB();
    }

    super.statusEffectAppearance.enabled = mcKB.MC_METHODoB();
    super.statusEffectAppearance.active = mcKB.MC_METHODpB();
    super.statusEffectAppearance.visible = mcKB.MC_METHODqB();
    super.statusEffectAppearance.initialized = mcKB.MC_METHODrB();
    super.statusEffectAppearance.running = mcKB.MC_METHODsB();
    super.statusEffectAppearance.integer = 0;
    super.statusEffectAppearance.object = mcKB.MC_METHODnC();
  }

  private void applyStatusEffectConsum(
      StatusEffectConsumer statusEffectConsumer, MC_CLASSIA component, MC_CLASSKB style) {
    this.setMcKB(style);
    if (component.MC_METHODtB() instanceof MC_CLASSNB) {
      statusEffectConsumer.applyString(
          ((MC_CLASSNB) component.MC_METHODtB()).MC_METHODuB(), super.statusEffectAppearance);
    } else if (component.MC_METHODtB() != MC_CLASSMB.MC_FIELDoB) {
      statusEffectConsumer.applyString(component.MC_METHODJA(), super.statusEffectAppearance);
    }

    List siblings = component.MC_METHODvB();

    for (int siblingIndex = 0; siblingIndex < siblings.size(); siblingIndex++) {
      this.applyStatusEffectConsum(
          statusEffectConsumer,
          (MC_CLASSIA) siblings.get(siblingIndex),
          ((MC_CLASSIA) siblings.get(siblingIndex)).MC_METHODlB().MC_METHODwB(style));
    }
  }

  @Override
  public Object getObject(Object component) {
    return ((MC_CLASSIA) component).MC_METHODwC();
  }

  @Override
  public boolean matchesObject(Object value, Object value2) {
    return value.equals(value2);
  }

  @Override
  public boolean matchesObject(Object value) {
    return value instanceof MC_CLASSIA;
  }

  @Override
  public int getInt(Object value) {
    return value != null ? value.hashCode() : 0;
  }
}
