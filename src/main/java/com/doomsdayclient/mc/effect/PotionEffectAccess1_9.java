package com.doomsdayclient.mc.effect;

import com.doomsdayclient.util.math.MathHelper;
import java.util.List;
import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSLD;
import net.minecraft.obf.MC_CLASShE;
import net.minecraft.obf.MC_CLASSiE;
import net.minecraft.obf.MC_CLASSlF;

public class PotionEffectAccess1_9 extends PotionEffectAccess {
  public MC_CLASSLA mcLA;
  public static final int[] INTS =
      new int[] {
        0, 170, 43520, 43690, 11141120, 11141290, 16755200, 11184810, 5592405, 5592575, 5635925,
        5636095, 16733525, 16733695, 16777045, 16777215
      };

  @Override
  public Object getObject(String text) {
    return new MC_CLASSKA(text);
  }

  @Override
  public void applyObject(Object iTextComponent, int intValue, String text) {
    MC_CLASSKA textComponentString;
    (textComponentString = new MC_CLASSKA(text))
        .MC_METHODVN(new MC_CLASShE().MC_METHODUN(getMciE(intValue)));
    ((MC_CLASSLA) iTextComponent).MC_METHODcL().add(textComponentString);
  }

  @Override
  public void applyObject(
      Object iTextComponent, StatusEffectAppearance statusEffectAppearance2, Object text) {
    if (text instanceof String) {
      this.applyObject(iTextComponent, statusEffectAppearance2, (String) text);
    } else {
      ((MC_CLASSLA) iTextComponent).MC_METHODcL().add((MC_CLASSLA) text);
    }
  }

  @Override
  public String getString(Object iTextComponent) {
    return ((MC_CLASSLA) iTextComponent).MC_METHODVE();
  }

  public static MC_CLASSiE getMciE(int intValue) {
    if (intValue == Integer.MIN_VALUE) {
      return null;
    } else {
      MC_CLASSiE[] values = MC_CLASSiE.MC_METHODWN();

      for (int index = 0; index < values.length; index++) {
        int iNTSIndex;
        if ((iNTSIndex = values[index].MC_METHODbL()) >= 0
            && iNTSIndex < INTS.length
            && intValue == INTS[iNTSIndex]) {
          return values[index];
        }
      }

      int intValue2 = intValue >>> 16 & 0xFF;
      int intValue3 = intValue >>> 8 & 0xFF;
      intValue &= 255;
      double doubleValue = 255.0;
      MC_CLASSiE mciE = MC_CLASSiE.MC_FIELDzJ;

      for (int index2 = 0; index2 < values.length; index2++) {
        int iNTSIndex2;
        if ((iNTSIndex2 = values[index2].MC_METHODbL()) >= 0 && iNTSIndex2 < INTS.length) {
          int intValue4;
          int intValue5 = (intValue4 = INTS[iNTSIndex2]) >>> 16 & 0xFF;
          int intValue6 = intValue4 >>> 8 & 0xFF;
          iNTSIndex2 = intValue4 & 0xFF;
          intValue5 = intValue2 - intValue5;
          intValue6 = intValue3 - intValue6;
          iNTSIndex2 = intValue - iNTSIndex2;
          double doubleValue2;
          if ((doubleValue2 =
                  MathHelper.getDouble7(
                      intValue5 * intValue5 + intValue6 * intValue6 + iNTSIndex2 * iNTSIndex2))
              < doubleValue) {
            mciE = values[index2];
            doubleValue = doubleValue2;
          }
        }
      }

      return mciE;
    }
  }

  @Override
  public void applyObject(
      Object iTextComponent, StatusEffectAppearance statusEffectAppearance2, String text) {
    MC_CLASSKA textComponentString = new MC_CLASSKA(text);
    MC_CLASShE style =
        new MC_CLASShE()
            .MC_METHODUN(getMciE(statusEffectAppearance2.index))
            .MC_METHODXN(statusEffectAppearance2.enabled)
            .MC_METHODYN(statusEffectAppearance2.active)
            .MC_METHODZN(statusEffectAppearance2.visible)
            .MC_METHODaN(statusEffectAppearance2.initialized)
            .MC_METHODbN(statusEffectAppearance2.running);
    textComponentString.MC_METHODVN(style);
    ((MC_CLASSLA) iTextComponent).MC_METHODcL().add(textComponentString);
  }

  @Override
  public PotionEffectAccess getPotionEffectAccess(Object mcLA2) {
    this.mcLA = (MC_CLASSLA) mcLA2;
    return this;
  }

  @Override
  public void setStatusEffectConsum(StatusEffectConsumer statusEffectConsum) {
    if (this.mcLA != null) {
      this.applyStatusEffectConsum(statusEffectConsum, this.mcLA, this.mcLA.MC_METHODZL());
    }
  }

  private void setMchE(MC_CLASShE mchE) {
    MC_CLASSiE color;
    if ((color = mchE.MC_METHODaL()) == null) {
      super.statusEffectAppearance.index = Integer.MIN_VALUE;
    } else {
      int iNTSIndex;
      if ((iNTSIndex = color.MC_METHODbL()) >= 0 && iNTSIndex < INTS.length) {
        super.statusEffectAppearance.index = INTS[iNTSIndex];
      } else {
        super.statusEffectAppearance.index = -1;
      }
    }

    super.statusEffectAppearance.enabled = mchE.MC_METHODcN();
    super.statusEffectAppearance.active = mchE.MC_METHODdN();
    super.statusEffectAppearance.visible = mchE.MC_METHODeN();
    super.statusEffectAppearance.initialized = mchE.MC_METHODfN();
    super.statusEffectAppearance.running = mchE.MC_METHODgN();
    super.statusEffectAppearance.integer = 0;
    super.statusEffectAppearance.object = null;
  }

  private void applyStatusEffectConsum(
      StatusEffectConsumer statusEffectConsumer, MC_CLASSLA textComponentString, MC_CLASShE style) {
    this.setMchE(style);
    if (textComponentString instanceof MC_CLASSKA) {
      statusEffectConsumer.applyString(
          ((MC_CLASSKA) textComponentString).MC_METHODhN(), super.statusEffectAppearance);
    } else {
      statusEffectConsumer.applyString(
          textComponentString.MC_METHODVE(), super.statusEffectAppearance);
    }

    List siblings = textComponentString.MC_METHODcL();

    for (int siblingIndex = 0; siblingIndex < siblings.size(); siblingIndex++) {
      this.applyStatusEffectConsum(
          statusEffectConsumer,
          (MC_CLASSLA) siblings.get(siblingIndex),
          this.createMchE(((MC_CLASSLA) siblings.get(siblingIndex)).MC_METHODZL(), style));
    }
  }

  public MC_CLASShE createMchE(MC_CLASShE style, MC_CLASShE mchE) {
    if (style.MC_METHODiN()) {
      return mchE;
    } else {
      return mchE.MC_METHODiN()
          ? style
          : new MC_CLASShE()
              .MC_METHODUN(style.MC_METHODaL() != null ? style.MC_METHODaL() : mchE.MC_METHODaL())
              .MC_METHODXN(style.MC_METHODcN() ? style.MC_METHODcN() : mchE.MC_METHODcN())
              .MC_METHODYN(style.MC_METHODdN() ? style.MC_METHODdN() : mchE.MC_METHODdN())
              .MC_METHODZN(style.MC_METHODeN() ? style.MC_METHODeN() : mchE.MC_METHODeN())
              .MC_METHODaN(style.MC_METHODfN() ? style.MC_METHODfN() : mchE.MC_METHODfN())
              .MC_METHODbN(style.MC_METHODgN() ? style.MC_METHODgN() : mchE.MC_METHODgN())
              .MC_METHODkN(style.MC_METHODjN() != null ? style.MC_METHODjN() : mchE.MC_METHODjN())
              .MC_METHODmN(style.MC_METHODlN() != null ? style.MC_METHODlN() : mchE.MC_METHODlN())
              .MC_METHODoN(style.MC_METHODnN() != null ? style.MC_METHODnN() : mchE.MC_METHODnN());
    }
  }

  @Override
  public Object getObject(Object iTextComponent) {
    return iTextComponent instanceof String
        ? new String(iTextComponent.toString())
        : ((MC_CLASSLA) iTextComponent).MC_METHODrN();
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
      if (textComponentString instanceof MC_CLASSKA) {
        MC_CLASSKA textComponentString3 = (MC_CLASSKA) textComponentString;
        MC_CLASSKA textComponentString4 = (MC_CLASSKA) textComponentString2;
        if (!textComponentString3.MC_METHODhN().equals(textComponentString4.MC_METHODhN())) {
          return false;
        }
      }

      if (textComponentString instanceof MC_CLASSlF) {
        MC_CLASSlF textComponentScore = (MC_CLASSlF) textComponentString;
        MC_CLASSlF textComponentScore2 = (MC_CLASSlF) textComponentString;
        if (!textComponentScore.MC_METHODCO().equals(textComponentScore2.MC_METHODCO())) {
          return false;
        }

        if (!textComponentScore.MC_METHODDO().equals(textComponentScore2.MC_METHODDO())) {
          return false;
        }
      }

      if (textComponentString instanceof MC_CLASSLD) {
        MC_CLASSLD textComponentBase = (MC_CLASSLD) textComponentString;
        MC_CLASSLD textComponentBase2 = (MC_CLASSLD) textComponentString2;
        return (!(!textComponentBase.MC_METHODEO().equals(textComponentBase2.MC_METHODEO()))
            && (this.matchesMchE(
                textComponentBase.MC_METHODFO(), textComponentBase2.MC_METHODFO())));
      } else {
        return textComponentString.equals(textComponentString2);
      }
    }
  }

  private boolean matchesMchE(MC_CLASShE style, MC_CLASShE style2) {
    return (style.MC_METHODcN() == style2.MC_METHODcN()
        && style.MC_METHODaL() == style2.MC_METHODaL()
        && style.MC_METHODdN() == style2.MC_METHODdN()
        && style.MC_METHODgN() == style2.MC_METHODgN()
        && style.MC_METHODfN() == style2.MC_METHODfN()
        && style.MC_METHODeN() == style2.MC_METHODeN()
        && (style.MC_METHODjN() != null
            ? style.MC_METHODjN().MC_METHODGO(style2.MC_METHODjN())
            : style2.MC_METHODjN() == null)
        && (style.MC_METHODlN() != null
            ? style.MC_METHODlN().MC_METHODHO(style2.MC_METHODlN())
            : style2.MC_METHODlN() == null)
        && (style.MC_METHODnN() != null
            ? style.MC_METHODnN().equals(style2.MC_METHODnN())
            : style2.MC_METHODnN() == null));
  }

  @Override
  public boolean matchesObject(Object value) {
    return value instanceof MC_CLASSLA;
  }

  private int getInt(MC_CLASShE style) {
    int intValue = 0;
    if (style.MC_METHODaL() != null) {
      intValue = style.MC_METHODaL().hashCode();
    }

    intValue =
        ((((intValue * 31 + Boolean.hashCode(style.MC_METHODcN())) * 31
                                    + Boolean.hashCode(style.MC_METHODdN()))
                                * 31
                            + Boolean.hashCode(style.MC_METHODeN()))
                        * 31
                    + Boolean.hashCode(style.MC_METHODfN()))
                * 31
            + Boolean.hashCode(style.MC_METHODgN());
    if (style.MC_METHODnN() != null) {
      intValue = intValue * 31 + style.MC_METHODnN().hashCode();
    }

    return intValue;
  }

  @Override
  public int getInt(Object textComponentBase) {
    if (textComponentBase == null) {
      return 0;
    } else if (textComponentBase instanceof MC_CLASSLD) {
      MC_CLASSLD mcClassld = (MC_CLASSLD) textComponentBase;
      return 31 * this.getInt(mcClassld.MC_METHODFO()) + mcClassld.MC_METHODEO().hashCode();
    } else {
      return textComponentBase.hashCode();
    }
  }
}
