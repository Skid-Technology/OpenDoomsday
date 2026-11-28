package com.doomsdayclient.mc.effect;

import java.util.List;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSOA;
import net.minecraft.obf.MC_CLASSSB;
import net.minecraft.obf.MC_CLASSTB;
import net.minecraft.obf.MC_CLASSUB;
import net.minecraft.obf.MC_CLASSVB;
import net.minecraft.obf.MC_CLASSZB;

public class PotionEffectAccess1_20 extends PotionEffectAccess {
  public MC_CLASSIA mcIA;

  @Override
  public Object getObject(String text) {
    return MC_CLASSZB.MC_METHODOC(new MC_CLASSVB(text));
  }

  @Override
  public void applyObject(Object component, int intValue, String text) {
    MC_CLASSZB mutableComponent;
    (mutableComponent = MC_CLASSZB.MC_METHODOC(new MC_CLASSVB(text)))
        .MC_METHODQC(MC_CLASSSB.MC_FIELDxB.MC_METHODPC(intValue));
    ((MC_CLASSIA) component).MC_METHODCC().add(mutableComponent);
  }

  @Override
  public void applyObject(
      Object component, StatusEffectAppearance statusEffectAppearance2, String text) {
    MC_CLASSZB mutableComponent;
    (mutableComponent = MC_CLASSZB.MC_METHODOC(new MC_CLASSVB(text)))
        .MC_METHODQC(
            MC_CLASSSB.MC_FIELDxB.MC_METHODPC(statusEffectAppearance2.index)
                .MC_METHODxC(statusEffectAppearance2.enabled)
                .MC_METHODyC(statusEffectAppearance2.active)
                .MC_METHODzC(statusEffectAppearance2.visible)
                .MC_METHOD1C(statusEffectAppearance2.initialized)
                .MC_METHOD2C(statusEffectAppearance2.running)
                .MC_METHOD3C((MC_CLASSOA) statusEffectAppearance2.object));
    ((MC_CLASSIA) component).MC_METHODCC().add(mutableComponent);
  }

  @Override
  public void applyObject(
      Object component, StatusEffectAppearance statusEffectAppearance2, Object text) {
    if (text instanceof String) {
      this.applyObject(component, statusEffectAppearance2, (String) text);
    } else {
      ((MC_CLASSIA) component).MC_METHODCC().add((MC_CLASSIA) text);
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
      this.applyStatusEffectConsum(statusEffectConsum, this.mcIA, this.mcIA.MC_METHOD5B());
    }
  }

  private void setMcSB(MC_CLASSSB mcSB) {
    MC_CLASSTB color;
    if ((color = mcSB.MC_METHOD6B()) == null) {
      super.statusEffectAppearance.index = -1;
    } else {
      super.statusEffectAppearance.index = color.MC_METHOD7B();
    }

    super.statusEffectAppearance.enabled = mcSB.MC_METHOD8B();
    super.statusEffectAppearance.active = mcSB.MC_METHOD9B();
    super.statusEffectAppearance.visible = mcSB.MC_METHOD0B();
    super.statusEffectAppearance.initialized = mcSB.MC_METHOD$B();
    super.statusEffectAppearance.running = mcSB.MC_METHOD_B();
    super.statusEffectAppearance.integer = 0;
    super.statusEffectAppearance.object = mcSB.MC_METHOD4C();
  }

  private void applyStatusEffectConsum(
      StatusEffectConsumer statusEffectConsumer, MC_CLASSIA component, MC_CLASSSB style) {
    this.setMcSB(style);
    if (component.MC_METHODAC() instanceof MC_CLASSVB) {
      statusEffectConsumer.applyString(
          ((MC_CLASSVB) component.MC_METHODAC()).MC_METHODBC(), super.statusEffectAppearance);
    } else if (component.MC_METHODAC() != MC_CLASSUB.MC_FIELDwB) {
      statusEffectConsumer.applyString(component.MC_METHODHA(), super.statusEffectAppearance);
    }

    List siblings = component.MC_METHODCC();

    for (int siblingIndex = 0; siblingIndex < siblings.size(); siblingIndex++) {
      this.applyStatusEffectConsum(
          statusEffectConsumer,
          (MC_CLASSIA) siblings.get(siblingIndex),
          ((MC_CLASSIA) siblings.get(siblingIndex)).MC_METHOD5B().MC_METHODDC(style));
    }
  }

  @Override
  public Object getObject(Object component) {
    return ((MC_CLASSIA) component).MC_METHODBD();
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
