package com.doomsdayclient.mc.effect;

import com.doomsdayclient.util.math.MathHelper;
import java.util.List;
import net.minecraft.obf.MC_CLASS1A;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSKD;
import net.minecraft.obf.MC_CLASSMD;
import net.minecraft.obf.MC_CLASSzA;

public class PotionEffectAccess1_14 extends PotionEffectAccess {
  public MC_CLASSJA mcJA;

  @Override
  public Object getObject(String text) {
    return new MC_CLASSIA(text);
  }

  @Override
  public void applyObject(Object textComponent, int intValue, String text) {
    MC_CLASSIA stringTextComponent;
    (stringTextComponent = new MC_CLASSIA(text))
        .MC_METHOD7H(new MC_CLASSzA().MC_METHODsH(getMc1A(intValue)));
    ((MC_CLASSKD) textComponent).MC_METHOD8H().add(stringTextComponent);
  }

  @Override
  public void applyObject(
      Object textComponent, StatusEffectAppearance statusEffectAppearance2, Object text) {
    if (text instanceof String) {
      this.applyObject(textComponent, statusEffectAppearance2, (String) text);
    } else {
      ((MC_CLASSKD) textComponent).MC_METHOD8H().add((MC_CLASSKD) text);
    }
  }

  public static MC_CLASS1A getMc1A(int intValue) {
    MC_CLASS1A[] values = MC_CLASS1A.MC_METHOD9H();

    for (int index = 0; index < values.length; index++) {
      if (values[index].MC_METHODkG() != null && intValue == values[index].MC_METHODkG()) {
        return values[index];
      }
    }

    int intValue2 = intValue >>> 16 & 0xFF;
    int intValue3 = intValue >>> 8 & 0xFF;
    intValue &= 255;
    double doubleValue = 255.0;
    MC_CLASS1A mc1A = MC_CLASS1A.MC_FIELDKE;

    for (int index2 = 0; index2 < values.length; index2++) {
      if (values[index2].MC_METHODkG() != null) {
        int color;
        int intValue4 = (color = values[index2].MC_METHODkG()) >>> 16 & 0xFF;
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
          mc1A = values[index2];
          doubleValue = doubleValue2;
        }
      }
    }

    return mc1A;
  }

  @Override
  public void applyObject(
      Object textComponent, StatusEffectAppearance statusEffectAppearance2, String text) {
    MC_CLASSIA stringTextComponent = new MC_CLASSIA(text);
    MC_CLASSzA style =
        new MC_CLASSzA()
            .MC_METHODsH(getMc1A(statusEffectAppearance2.index))
                .MC_METHODtH(statusEffectAppearance2.enabled)
                .MC_METHODuH(statusEffectAppearance2.active)
                .MC_METHODvH(statusEffectAppearance2.visible)
                .MC_METHODwH(statusEffectAppearance2.initialized)
                .MC_METHODxH(statusEffectAppearance2.running);
    stringTextComponent.MC_METHOD7H(style);
    ((MC_CLASSKD) textComponent).MC_METHOD8H().add(stringTextComponent);
  }

  @Override
  public PotionEffectAccess getPotionEffectAccess(Object mcJA2) {
    this.mcJA = (MC_CLASSJA) mcJA2;
    return this;
  }

  @Override
  public void setStatusEffectConsum(StatusEffectConsumer statusEffectConsum) {
    if (this.mcJA != null) {
      this.applyStatusEffectConsum(statusEffectConsum, this.mcJA, this.mcJA.MC_METHODjG());
    }
  }

  private void setMczA(MC_CLASSzA mczA) {
    MC_CLASS1A color;
    if ((color = mczA.MC_METHOD_A()) == null) {
      super.statusEffectAppearance.index = -1;
    } else {
      super.statusEffectAppearance.index = color.MC_METHODkG();
    }

    super.statusEffectAppearance.enabled = mczA.MC_METHODAB();
    super.statusEffectAppearance.active = mczA.MC_METHODBB();
    super.statusEffectAppearance.visible = mczA.MC_METHODCB();
    super.statusEffectAppearance.initialized = mczA.MC_METHODEB();
    super.statusEffectAppearance.running = mczA.MC_METHODDB();
    super.statusEffectAppearance.integer = 0;
    super.statusEffectAppearance.object = null;
  }

  private void applyStatusEffectConsum(
      StatusEffectConsumer statusEffectConsumer, MC_CLASSJA stringTextComponent, MC_CLASSzA style) {
    this.setMczA(style);
    if (stringTextComponent instanceof MC_CLASSIA) {
      statusEffectConsumer.applyString(
          ((MC_CLASSIA) stringTextComponent).MC_METHODqH(), super.statusEffectAppearance);
    } else {
      statusEffectConsumer.applyString(
          stringTextComponent.MC_METHODaB(), super.statusEffectAppearance);
    }

    List siblings = stringTextComponent.MC_METHODlG();

    for (int siblingIndex = 0; siblingIndex < siblings.size(); siblingIndex++) {
      this.applyStatusEffectConsum(
          statusEffectConsumer,
          (MC_CLASSJA) siblings.get(siblingIndex),
          this.createMczA(((MC_CLASSJA) siblings.get(siblingIndex)).MC_METHODjG(), style));
    }
  }

  @Override
  public String getString(Object iTextComponent) {
    return ((MC_CLASSJA) iTextComponent).MC_METHODYB();
  }

  public MC_CLASSzA createMczA(MC_CLASSzA style, MC_CLASSzA mczA) {
    if (style.MC_METHODrH()) {
      return mczA;
    } else {
      return mczA.MC_METHODrH()
          ? style
          : new MC_CLASSzA()
              .MC_METHODsH(style.MC_METHOD_A() != null ? style.MC_METHOD_A() : mczA.MC_METHOD_A())
                  .MC_METHODtH(style.MC_METHODAB() ? style.MC_METHODAB() : mczA.MC_METHODAB())
                  .MC_METHODuH(style.MC_METHODBB() ? style.MC_METHODBB() : mczA.MC_METHODBB())
                  .MC_METHODvH(style.MC_METHODCB() ? style.MC_METHODCB() : mczA.MC_METHODCB())
                  .MC_METHODwH(style.MC_METHODEB() ? style.MC_METHODEB() : mczA.MC_METHODEB())
                  .MC_METHODxH(style.MC_METHODDB() ? style.MC_METHODDB() : mczA.MC_METHODDB())
                  .MC_METHODzH(
                      style.MC_METHODyH() != null ? style.MC_METHODyH() : mczA.MC_METHODyH())
                  .MC_METHOD2H(
                      style.MC_METHOD1H() != null ? style.MC_METHOD1H() : mczA.MC_METHOD1H())
                  .MC_METHOD4H(
                      style.MC_METHOD3H() != null ? style.MC_METHOD3H() : mczA.MC_METHOD3H());
    }
  }

  @Override
  public Object getObject(Object iTextComponent) {
    return iTextComponent instanceof String
        ? new String(iTextComponent.toString())
        : ((MC_CLASSJA) iTextComponent).MC_METHODLI();
  }

  @Override
  public boolean matchesObject(Object stringTextComponent, Object stringTextComponent2) {
    if (stringTextComponent == stringTextComponent2) {
      return true;
    } else if (stringTextComponent2 == null) {
      return false;
    } else if (stringTextComponent.getClass() != stringTextComponent2.getClass()) {
      return false;
    } else {
      if (stringTextComponent instanceof MC_CLASSIA) {
        MC_CLASSIA stringTextComponent3 = (MC_CLASSIA) stringTextComponent;
        MC_CLASSIA stringTextComponent4 = (MC_CLASSIA) stringTextComponent2;
        if (!stringTextComponent3.MC_METHODqH().equals(stringTextComponent4.MC_METHODqH())) {
          return false;
        }
      }

      if (stringTextComponent instanceof MC_CLASSMD) {
        MC_CLASSMD scoreTextComponent = (MC_CLASSMD) stringTextComponent;
        MC_CLASSMD scoreTextComponent2 = (MC_CLASSMD) stringTextComponent;
        if (!scoreTextComponent.MC_METHODMI().equals(scoreTextComponent2.MC_METHODMI())) {
          return false;
        }

        if (!scoreTextComponent.MC_METHODNI().equals(scoreTextComponent2.MC_METHODNI())) {
          return false;
        }
      }

      if (stringTextComponent instanceof MC_CLASSKD) {
        MC_CLASSKD textComponent = (MC_CLASSKD) stringTextComponent;
        MC_CLASSKD textComponent2 = (MC_CLASSKD) stringTextComponent2;
        return (!(!textComponent.MC_METHOD8H().equals(textComponent2.MC_METHOD8H()))
            && (this.matchesMczA(textComponent.MC_METHODOI(), textComponent2.MC_METHODOI())));
      } else {
        return stringTextComponent.equals(stringTextComponent2);
      }
    }
  }

  private boolean matchesMczA(MC_CLASSzA style, MC_CLASSzA style2) {
    return (style.MC_METHODAB() == style2.MC_METHODAB()
        && style.MC_METHOD_A() == style2.MC_METHOD_A()
        && style.MC_METHODBB() == style2.MC_METHODBB()
        && style.MC_METHODDB() == style2.MC_METHODDB()
        && style.MC_METHODEB() == style2.MC_METHODEB()
        && style.MC_METHODCB() == style2.MC_METHODCB()
        && (style.MC_METHODyH() != null
            ? style.MC_METHODyH().MC_METHODJI(style2.MC_METHODyH())
            : style2.MC_METHODyH() == null)
        && (style.MC_METHOD1H() != null
            ? style.MC_METHOD1H().MC_METHODKI(style2.MC_METHOD1H())
            : style2.MC_METHOD1H() == null)
        && (style.MC_METHOD3H() != null
            ? style.MC_METHOD3H().equals(style2.MC_METHOD3H())
            : style2.MC_METHOD3H() == null));
  }

  @Override
  public boolean matchesObject(Object value) {
    return value instanceof MC_CLASSJA;
  }

  @Override
  public int getInt(Object value) {
    return value == null ? 0 : value.hashCode();
  }
}
