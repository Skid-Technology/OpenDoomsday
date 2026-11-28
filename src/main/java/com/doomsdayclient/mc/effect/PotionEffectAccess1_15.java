package com.doomsdayclient.mc.effect;

import java.util.List;
import net.minecraft.obf.MC_CLASS2B;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASShA;
import net.minecraft.obf.MC_CLASSiA;
import net.minecraft.obf.MC_CLASSxB;

public class PotionEffectAccess1_15 extends PotionEffectAccess {
  public MC_CLASSJA mcJA;

  @Override
  public Object getObject(String text) {
    return new MC_CLASSIA(text);
  }

  @Override
  public void applyObject(Object textComponent, int intValue, String text) {
    MC_CLASSIA stringTextComponent;
    (stringTextComponent = new MC_CLASSIA(text))
        .MC_METHODlE(new MC_CLASShA().MC_METHODZE(MC_CLASSiA.MC_FIELDOC));
    ((MC_CLASSxB) textComponent).MC_METHODmE().add(stringTextComponent);
  }

  @Override
  public void applyObject(
      Object textComponent, StatusEffectAppearance statusEffectAppearance2, String text) {
    MC_CLASSIA stringTextComponent;
    (stringTextComponent = new MC_CLASSIA(text))
        .MC_METHODlE(new MC_CLASShA().MC_METHODZE(MC_CLASSiA.MC_FIELDOC));
    ((MC_CLASSxB) textComponent).MC_METHODmE().add(stringTextComponent);
  }

  @Override
  public void applyObject(
      Object textComponent, StatusEffectAppearance statusEffectAppearance2, Object text) {
    if (text instanceof String) {
      this.applyObject(textComponent, statusEffectAppearance2, (String) text);
    } else {
      ((MC_CLASSxB) textComponent).MC_METHODmE().add((MC_CLASSxB) text);
    }
  }

  @Override
  public String getString(Object iTextComponent) {
    return ((MC_CLASSJA) iTextComponent).MC_METHODyA();
  }

  @Override
  public PotionEffectAccess getPotionEffectAccess(Object mcJA2) {
    this.mcJA = (MC_CLASSJA) mcJA2;
    return this;
  }

  @Override
  public void setStatusEffectConsum(StatusEffectConsumer statusEffectConsum) {
    if (this.mcJA != null) {
      this.applyStatusEffectConsum(statusEffectConsum, this.mcJA, this.mcJA.MC_METHOD9C());
    }
  }

  private void setMchA(MC_CLASShA mchA) {
    MC_CLASSiA color;
    if ((color = mchA.MC_METHODrA()) == null) {
      super.statusEffectAppearance.index = -1;
    } else {
      super.statusEffectAppearance.index = color.MC_METHOD0C();
    }

    super.statusEffectAppearance.enabled = mchA.MC_METHODsA();
    super.statusEffectAppearance.active = mchA.MC_METHODtA();
    super.statusEffectAppearance.visible = mchA.MC_METHODuA();
    super.statusEffectAppearance.initialized = mchA.MC_METHODwA();
    super.statusEffectAppearance.running = mchA.MC_METHODvA();
    super.statusEffectAppearance.integer = 0;
    super.statusEffectAppearance.object = null;
  }

  private void applyStatusEffectConsum(
      StatusEffectConsumer statusEffectConsumer, MC_CLASSJA stringTextComponent, MC_CLASShA style) {
    this.setMchA(style);
    if (stringTextComponent instanceof MC_CLASSIA) {
      statusEffectConsumer.applyString(
          ((MC_CLASSIA) stringTextComponent).MC_METHODXE(), super.statusEffectAppearance);
    } else {
      statusEffectConsumer.applyString(
          stringTextComponent.MC_METHOD_C(), super.statusEffectAppearance);
    }

    List siblings = stringTextComponent.MC_METHOD$C();

    for (int siblingIndex = 0; siblingIndex < siblings.size(); siblingIndex++) {
      this.applyStatusEffectConsum(
          statusEffectConsumer,
          (MC_CLASSJA) siblings.get(siblingIndex),
          this.createMchA(((MC_CLASSJA) siblings.get(siblingIndex)).MC_METHOD9C(), style));
    }
  }

  public MC_CLASShA createMchA(MC_CLASShA style, MC_CLASShA mchA) {
    if (style.MC_METHODYE()) {
      return mchA;
    } else {
      return mchA.MC_METHODYE()
          ? style
          : new MC_CLASShA()
              .MC_METHODZE(style.MC_METHODrA() != null ? style.MC_METHODrA() : mchA.MC_METHODrA())
              .MC_METHODaE(style.MC_METHODsA() ? style.MC_METHODsA() : mchA.MC_METHODsA())
              .MC_METHODbE(style.MC_METHODtA() ? style.MC_METHODtA() : mchA.MC_METHODtA())
              .MC_METHODcE(style.MC_METHODuA() ? style.MC_METHODuA() : mchA.MC_METHODuA())
              .MC_METHODdE(style.MC_METHODwA() ? style.MC_METHODwA() : mchA.MC_METHODwA())
              .MC_METHODeE(style.MC_METHODvA() ? style.MC_METHODvA() : mchA.MC_METHODvA())
              .MC_METHODgE(style.MC_METHODfE() != null ? style.MC_METHODfE() : mchA.MC_METHODfE())
              .MC_METHODiE(style.MC_METHODhE() != null ? style.MC_METHODhE() : mchA.MC_METHODhE())
              .MC_METHODkE(style.MC_METHODjE() != null ? style.MC_METHODjE() : mchA.MC_METHODjE());
    }
  }

  @Override
  public Object getObject(Object iTextComponent) {
    return iTextComponent instanceof String
        ? new String(iTextComponent.toString())
        : ((MC_CLASSJA) iTextComponent).MC_METHODzE();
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
        if (!stringTextComponent3.MC_METHODXE().equals(stringTextComponent4.MC_METHODXE())) {
          return false;
        }
      }

      if (stringTextComponent instanceof MC_CLASS2B) {
        MC_CLASS2B scoreTextComponent = (MC_CLASS2B) stringTextComponent;
        MC_CLASS2B scoreTextComponent2 = (MC_CLASS2B) stringTextComponent;
        if (!scoreTextComponent.MC_METHOD1E().equals(scoreTextComponent2.MC_METHOD1E())) {
          return false;
        }

        if (!scoreTextComponent.MC_METHOD2E().equals(scoreTextComponent2.MC_METHOD2E())) {
          return false;
        }
      }

      if (stringTextComponent instanceof MC_CLASSxB) {
        MC_CLASSxB textComponent = (MC_CLASSxB) stringTextComponent;
        MC_CLASSxB textComponent2 = (MC_CLASSxB) stringTextComponent2;
        return (!(!textComponent.MC_METHODmE().equals(textComponent2.MC_METHODmE()))
            && (this.matchesMchA(textComponent.MC_METHOD3E(), textComponent2.MC_METHOD3E())));
      } else {
        return stringTextComponent.equals(stringTextComponent2);
      }
    }
  }

  private boolean matchesMchA(MC_CLASShA style, MC_CLASShA style2) {
    return (style.MC_METHODsA() == style2.MC_METHODsA()
        && style.MC_METHODrA() == style2.MC_METHODrA()
        && style.MC_METHODtA() == style2.MC_METHODtA()
        && style.MC_METHODvA() == style2.MC_METHODvA()
        && style.MC_METHODwA() == style2.MC_METHODwA()
        && style.MC_METHODuA() == style2.MC_METHODuA()
        && (style.MC_METHODfE() != null
            ? style.MC_METHODfE().MC_METHOD4E(style2.MC_METHODfE())
            : style2.MC_METHODfE() == null)
        && (style.MC_METHODhE() != null
            ? style.MC_METHODhE().MC_METHOD5E(style2.MC_METHODhE())
            : style2.MC_METHODhE() == null)
        && (style.MC_METHODjE() != null
            ? style.MC_METHODjE().equals(style2.MC_METHODjE())
            : style2.MC_METHODjE() == null));
  }

  @Override
  public boolean matchesObject(Object value) {
    return value instanceof MC_CLASSJA;
  }

  @Override
  public int getInt(Object value) {
    return value == null ? 0 : value.hashCode();
  }

  @Override
  public int hashCode() {
    return 31 + (this.mcJA == null ? 0 : this.mcJA.hashCode());
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) {
      return true;
    } else if (other == null) {
      return false;
    } else if (this.getClass() != other.getClass()) {
      return false;
    } else {
      PotionEffectAccess1_15 potionEffectAccess1_15 = (PotionEffectAccess1_15) other;
      if (this.mcJA == null) {
        if (potionEffectAccess1_15.mcJA != null) {
          return false;
        }
      } else if (!this.mcJA.equals(potionEffectAccess1_15.mcJA)) {
        return false;
      }

      return true;
    }
  }
}
