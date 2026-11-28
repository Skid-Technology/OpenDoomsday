package com.doomsdayclient.mc.effect;

import java.util.List;
import net.minecraft.obf.MC_CLASSSA;
import net.minecraft.obf.MC_CLASSTA;
import net.minecraft.obf.MC_CLASSgG;
import net.minecraft.obf.MC_CLASSrC;
import net.minecraft.obf.MC_CLASSsC;

public class PotionEffectAccess1_16_2 extends PotionEffectAccess {
  public MC_CLASSTA mcTA;

  @Override
  public Object getObject(String text) {
    return new MC_CLASSSA(text);
  }

  @Override
  public void applyObject(Object textComponent, int intValue, String text) {
    MC_CLASSSA stringTextComponent;
    (stringTextComponent = new MC_CLASSSA(text))
        .MC_METHODyQ(MC_CLASSrC.MC_FIELDYK.MC_METHODxQ(MC_CLASSsC.MC_METHODwQ(intValue)));
    ((MC_CLASSgG) textComponent).MC_METHODUS().add(stringTextComponent);
  }

  @Override
  public void applyObject(
      Object textComponent, StatusEffectAppearance statusEffectAppearance2, String text) {
    MC_CLASSSA stringTextComponent;
    (stringTextComponent = new MC_CLASSSA(text))
        .MC_METHODyQ(
            MC_CLASSrC.MC_FIELDYK
                .MC_METHODxQ(MC_CLASSsC.MC_METHODwQ(statusEffectAppearance2.index))
                .MC_METHODVS(statusEffectAppearance2.enabled)
                .MC_METHODWS(statusEffectAppearance2.active)
                .MC_METHODYS(statusEffectAppearance2.visible));
    ((MC_CLASSgG) textComponent).MC_METHODUS().add(stringTextComponent);
  }

  @Override
  public void applyObject(
      Object textComponent, StatusEffectAppearance statusEffectAppearance2, Object text) {
    if (text instanceof String) {
      this.applyObject(textComponent, statusEffectAppearance2, (String) text);
    } else {
      ((MC_CLASSgG) textComponent).MC_METHODUS().add((MC_CLASSgG) text);
    }
  }

  @Override
  public PotionEffectAccess getPotionEffectAccess(Object mcTA2) {
    this.mcTA = (MC_CLASSTA) mcTA2;
    return this;
  }

  @Override
  public void setStatusEffectConsum(StatusEffectConsumer statusEffectConsum) {
    if (this.mcTA != null) {
      this.applyStatusEffectConsum(statusEffectConsum, this.mcTA, this.mcTA.MC_METHODRF());
    }
  }

  private void setMcrC(MC_CLASSrC mcrC) {
    MC_CLASSsC color;
    if ((color = mcrC.MC_METHOD_E()) == null) {
      super.statusEffectAppearance.index = -1;
    } else {
      super.statusEffectAppearance.index = color.MC_METHODAF();
    }

    super.statusEffectAppearance.enabled = mcrC.MC_METHODEF();
    super.statusEffectAppearance.active = mcrC.MC_METHODFF();
    super.statusEffectAppearance.visible = mcrC.MC_METHODGF();
    super.statusEffectAppearance.initialized = mcrC.MC_METHODIF();
    super.statusEffectAppearance.running = mcrC.MC_METHODHF();
    super.statusEffectAppearance.integer = 0;
    super.statusEffectAppearance.object = mcrC.MC_METHODXS();
  }

  private void applyStatusEffectConsum(
      StatusEffectConsumer statusEffectConsumer, MC_CLASSTA stringTextComponent, MC_CLASSrC style) {
    this.setMcrC(style);
    if (stringTextComponent instanceof MC_CLASSSA) {
      statusEffectConsumer.applyString(
          ((MC_CLASSSA) stringTextComponent).MC_METHODpP(), super.statusEffectAppearance);
    } else {
      statusEffectConsumer.applyString(
          stringTextComponent.MC_METHODzD(), super.statusEffectAppearance);
    }

    List siblings = stringTextComponent.MC_METHODSF();

    for (int siblingIndex = 0; siblingIndex < siblings.size(); siblingIndex++) {
      this.applyStatusEffectConsum(
          statusEffectConsumer,
          (MC_CLASSTA) siblings.get(siblingIndex),
          ((MC_CLASSTA) siblings.get(siblingIndex)).MC_METHODRF().MC_METHODqP(style));
    }
  }

  @Override
  public Object getObject(Object iTextComponent) {
    return ((MC_CLASSTA) iTextComponent).MC_METHOD4S();
  }

  @Override
  public boolean matchesObject(Object value, Object value2) {
    return value.equals(value2);
  }

  @Override
  public boolean matchesObject(Object value) {
    return value instanceof MC_CLASSTA;
  }

  @Override
  public int getInt(Object value) {
    return value != null ? value.hashCode() : 0;
  }
}
