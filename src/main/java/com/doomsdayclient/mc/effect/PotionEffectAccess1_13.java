package com.doomsdayclient.mc.effect;

import com.doomsdayclient.util.math.MathHelper;
import java.util.List;
import net.minecraft.obf.MC_CLASSCF;
import net.minecraft.obf.MC_CLASSDF;
import net.minecraft.obf.MC_CLASSJG;
import net.minecraft.obf.MC_CLASSSA;
import net.minecraft.obf.MC_CLASSTA;
import net.minecraft.obf.MC_CLASSmD;

public class PotionEffectAccess1_13 extends PotionEffectAccess {
  public MC_CLASSTA mcTA;

  @Override
  public Object getObject(String text) {
    return new MC_CLASSSA(text);
  }

  @Override
  public void applyObject(Object iTextComponent, int intValue, String text) {
    MC_CLASSSA textComponentString;
    (textComponentString = new MC_CLASSSA(text))
        .MC_METHODgO(new MC_CLASSCF().MC_METHODfO(getMcDF(intValue)));
    ((MC_CLASSTA) iTextComponent).MC_METHODYM().add(textComponentString);
  }

  @Override
  public void applyObject(
      Object iTextComponent, StatusEffectAppearance statusEffectAppearance2, Object text) {
    if (text instanceof String) {
      this.applyObject(iTextComponent, statusEffectAppearance2, (String) text);
    } else {
      ((MC_CLASSTA) iTextComponent).MC_METHODYM().add((MC_CLASSTA) text);
    }
  }

  public static MC_CLASSDF getMcDF(int intValue) {
    MC_CLASSDF[] values = MC_CLASSDF.MC_METHODhO();

    for (int index = 0; index < values.length; index++) {
      if (values[index].MC_METHODXM() != null && intValue == values[index].MC_METHODXM()) {
        return values[index];
      }
    }

    int intValue2 = intValue >>> 16 & 0xFF;
    int intValue3 = intValue >>> 8 & 0xFF;
    intValue &= 255;
    double doubleValue = 255.0;
    MC_CLASSDF mcDF = MC_CLASSDF.MC_FIELDXK;

    for (int index2 = 0; index2 < values.length; index2++) {
      if (values[index2].MC_METHODXM() != null) {
        int color;
        int intValue4 = (color = values[index2].MC_METHODXM()) >>> 16 & 0xFF;
        int intValue5 = color >>> 8 & 0xFF;
        color &= 255;
        intValue4 = intValue2 - intValue4;
        intValue5 = intValue3 - intValue5;
        color = intValue - color;
        double doubleValue2;
        if ((doubleValue2 =
                MathHelper.getDouble7(
                    intValue4 * intValue4 + intValue5 * intValue5 + color * color))
            < doubleValue) {
          mcDF = values[index2];
          doubleValue = doubleValue2;
        }
      }
    }

    return mcDF;
  }

  @Override
  public void applyObject(
      Object iTextComponent, StatusEffectAppearance statusEffectAppearance2, String text) {
    MC_CLASSSA textComponentString = new MC_CLASSSA(text);
    MC_CLASSCF style =
        new MC_CLASSCF()
            .MC_METHODfO(getMcDF(statusEffectAppearance2.index))
                .MC_METHODiO(statusEffectAppearance2.enabled)
                .MC_METHODjO(statusEffectAppearance2.active)
                .MC_METHODkO(statusEffectAppearance2.visible)
                .MC_METHODlO(statusEffectAppearance2.initialized)
                .MC_METHODmO(statusEffectAppearance2.running);
    textComponentString.MC_METHODgO(style);
    ((MC_CLASSTA) iTextComponent).MC_METHODYM().add(textComponentString);
  }

  @Override
  public PotionEffectAccess getPotionEffectAccess(Object mcTA2) {
    this.mcTA = (MC_CLASSTA) mcTA2;
    return this;
  }

  @Override
  public void setStatusEffectConsum(StatusEffectConsumer statusEffectConsum) {
    if (this.mcTA != null) {
      this.applyStatusEffectConsum(statusEffectConsum, this.mcTA, this.mcTA.MC_METHODVM());
    }
  }

  @Override
  public String getString(Object iTextComponent) {
    return ((MC_CLASSTA) iTextComponent).MC_METHODeD();
  }

  private void setMcCF(MC_CLASSCF mcCF) {
    MC_CLASSDF color;
    if ((color = mcCF.MC_METHODWM()) == null) {
      super.statusEffectAppearance.index = -1;
    } else {
      super.statusEffectAppearance.index = color.MC_METHODXM();
    }

    super.statusEffectAppearance.enabled = mcCF.MC_METHODnO();
    super.statusEffectAppearance.active = mcCF.MC_METHODoO();
    super.statusEffectAppearance.visible = mcCF.MC_METHODpO();
    super.statusEffectAppearance.initialized = mcCF.MC_METHODqO();
    super.statusEffectAppearance.running = mcCF.MC_METHODrO();
    super.statusEffectAppearance.integer = 0;
    super.statusEffectAppearance.object = null;
  }

  private void applyStatusEffectConsum(
      StatusEffectConsumer statusEffectConsumer, MC_CLASSTA textComponentString, MC_CLASSCF style) {
    this.setMcCF(style);
    if (textComponentString instanceof MC_CLASSSA) {
      statusEffectConsumer.applyString(
          ((MC_CLASSSA) textComponentString).MC_METHODsO(), super.statusEffectAppearance);
    } else {
      statusEffectConsumer.applyString(
          textComponentString.MC_METHODvD(), super.statusEffectAppearance);
    }

    List siblings = textComponentString.MC_METHODYM();

    for (int siblingIndex = 0; siblingIndex < siblings.size(); siblingIndex++) {
      this.applyStatusEffectConsum(
          statusEffectConsumer,
          (MC_CLASSTA) siblings.get(siblingIndex),
          this.createMcCF(((MC_CLASSTA) siblings.get(siblingIndex)).MC_METHODVM(), style));
    }
  }

  public MC_CLASSCF createMcCF(MC_CLASSCF style, MC_CLASSCF mcCF) {
    if (style.MC_METHODtO()) {
      return mcCF;
    } else {
      return mcCF.MC_METHODtO()
          ? style
          : new MC_CLASSCF()
              .MC_METHODfO(style.MC_METHODWM() != null ? style.MC_METHODWM() : mcCF.MC_METHODWM())
                  .MC_METHODiO(style.MC_METHODnO() ? style.MC_METHODnO() : mcCF.MC_METHODnO())
                  .MC_METHODjO(style.MC_METHODoO() ? style.MC_METHODoO() : mcCF.MC_METHODoO())
                  .MC_METHODkO(style.MC_METHODpO() ? style.MC_METHODpO() : mcCF.MC_METHODpO())
                  .MC_METHODlO(style.MC_METHODqO() ? style.MC_METHODqO() : mcCF.MC_METHODqO())
                  .MC_METHODmO(style.MC_METHODrO() ? style.MC_METHODrO() : mcCF.MC_METHODrO())
                  .MC_METHODvO(
                      style.MC_METHODuO() != null ? style.MC_METHODuO() : mcCF.MC_METHODuO())
                  .MC_METHODxO(
                      style.MC_METHODwO() != null ? style.MC_METHODwO() : mcCF.MC_METHODwO())
                  .MC_METHODzO(
                      style.MC_METHODyO() != null ? style.MC_METHODyO() : mcCF.MC_METHODyO());
    }
  }

  @Override
  public Object getObject(Object iTextComponent) {
    return iTextComponent instanceof String
        ? new String(iTextComponent.toString())
        : this.getMcTA((MC_CLASSTA) iTextComponent);
  }

  public MC_CLASSTA getMcTA(MC_CLASSTA iTextComponent) {
    MC_CLASSTA mcTA2;
    (mcTA2 = iTextComponent.MC_METHOD3O()).MC_METHOD5O(iTextComponent.MC_METHODVM().MC_METHOD4O());

    for (MC_CLASSTA child : iTextComponent.MC_METHODYM()) {
      mcTA2.MC_METHOD6O(this.getMcTA(child));
    }

    return mcTA2;
  }

  @Override
  public boolean matchesObject(Object textComponentString, Object textComponentString2) {
    if (textComponentString == textComponentString2) {
      return true;
    } else if (textComponentString2 == null) {
      return false;
    } else if (textComponentString.getClass() != textComponentString2.getClass()) {
      return false;
    } else {
      if (textComponentString instanceof MC_CLASSSA) {
        MC_CLASSSA textComponentString3 = (MC_CLASSSA) textComponentString;
        MC_CLASSSA textComponentString4 = (MC_CLASSSA) textComponentString2;
        if (!textComponentString3.MC_METHODsO().equals(textComponentString4.MC_METHODsO())) {
          return false;
        }
      }

      if (textComponentString instanceof MC_CLASSJG) {
        MC_CLASSJG textComponentScore = (MC_CLASSJG) textComponentString;
        MC_CLASSJG textComponentScore2 = (MC_CLASSJG) textComponentString;
        if (!textComponentScore.MC_METHODZP().equals(textComponentScore2.MC_METHODZP())) {
          return false;
        }

        if (!textComponentScore.MC_METHODaP().equals(textComponentScore2.MC_METHODaP())) {
          return false;
        }
      }

      if (textComponentString instanceof MC_CLASSmD) {
        MC_CLASSmD textComponentBase = (MC_CLASSmD) textComponentString;
        MC_CLASSmD textComponentBase2 = (MC_CLASSmD) textComponentString2;
        return (!(!textComponentBase.MC_METHODbP().equals(textComponentBase2.MC_METHODbP()))
            && (this.matchesMcCF(
                textComponentBase.MC_METHODcP(), textComponentBase2.MC_METHODcP())));
      } else {
        return textComponentString.equals(textComponentString2);
      }
    }
  }

  private boolean matchesMcCF(MC_CLASSCF style, MC_CLASSCF style2) {
    return (style.MC_METHODnO() == style2.MC_METHODnO()
        && style.MC_METHODWM() == style2.MC_METHODWM()
        && style.MC_METHODoO() == style2.MC_METHODoO()
        && style.MC_METHODrO() == style2.MC_METHODrO()
        && style.MC_METHODqO() == style2.MC_METHODqO()
        && style.MC_METHODpO() == style2.MC_METHODpO()
        && (style.MC_METHODuO() != null
            ? style.MC_METHODuO().MC_METHODdP(style2.MC_METHODuO())
            : style2.MC_METHODuO() == null)
        && (style.MC_METHODwO() != null
            ? style.MC_METHODwO().MC_METHODeP(style2.MC_METHODwO())
            : style2.MC_METHODwO() == null)
        && (style.MC_METHODyO() != null
            ? style.MC_METHODyO().equals(style2.MC_METHODyO())
            : style2.MC_METHODyO() == null));
  }

  @Override
  public boolean matchesObject(Object value) {
    return value instanceof MC_CLASSTA;
  }

  @Override
  public int getInt(Object value) {
    return value == null ? 0 : value.hashCode();
  }
}
