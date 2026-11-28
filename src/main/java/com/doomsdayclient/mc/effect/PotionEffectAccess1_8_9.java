package com.doomsdayclient.mc.effect;

import com.doomsdayclient.util.math.MathHelper;
import java.util.List;
import net.minecraft.obf.MC_CLASS2C;
import net.minecraft.obf.MC_CLASSBC;
import net.minecraft.obf.MC_CLASSCC;
import net.minecraft.obf.MC_CLASSFB;
import net.minecraft.obf.MC_CLASSwC;
import net.minecraft.obf.MC_CLASSxC;

public class PotionEffectAccess1_8_9 extends PotionEffectAccess {
  public MC_CLASSFB mcFB;
  public static final int[] INTS =
      new int[] {
        0, 170, 43520, 43690, 11141120, 11141290, 16755200, 11184810, 5592405, 5592575, 5635925,
        5636095, 16733525, 16733695, 16777045, 16777215
      };

  @Override
  public Object getObject(String text) {
    return new MC_CLASSxC(text);
  }

  @Override
  public void applyObject(Object iChatComponent, int intValue, String text) {
    MC_CLASSxC chatComponentText;
    (chatComponentText = new MC_CLASSxC(text))
        .MC_METHODaG(new MC_CLASSBC().MC_METHODZG(getMcCC(intValue)));
    ((MC_CLASSFB) iChatComponent).MC_METHOD_E().add(chatComponentText);
  }

  @Override
  public void applyObject(
      Object iChatComponent, StatusEffectAppearance statusEffectAppearance2, Object text) {
    if (text instanceof String) {
      this.applyObject(iChatComponent, statusEffectAppearance2, (String) text);
    } else {
      ((MC_CLASSFB) iChatComponent).MC_METHOD_E().add((MC_CLASSFB) text);
    }
  }

  @Override
  public String getString(Object iChatComponent) {
    return ((MC_CLASSFB) iChatComponent).MC_METHODMB();
  }

  public static MC_CLASSCC getMcCC(int intValue) {
    MC_CLASSCC[] values = MC_CLASSCC.MC_METHODbG();

    for (int index = 0; index < values.length; index++) {
      int iNTSIndex;
      if ((iNTSIndex = values[index].MC_METHOD$E()) >= 0
          && iNTSIndex < INTS.length
          && intValue == INTS[iNTSIndex]) {
        return values[index];
      }
    }

    int intValue2 = intValue >>> 16 & 0xFF;
    int intValue3 = intValue >>> 8 & 0xFF;
    intValue &= 255;
    double doubleValue = 255.0;
    MC_CLASSCC mcCC = MC_CLASSCC.MC_FIELD5E;

    for (int index2 = 0; index2 < values.length; index2++) {
      int iNTSIndex2;
      if ((iNTSIndex2 = values[index2].MC_METHOD$E()) >= 0 && iNTSIndex2 < INTS.length) {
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
          mcCC = values[index2];
          doubleValue = doubleValue2;
        }
      }
    }

    return mcCC;
  }

  @Override
  public void applyObject(
      Object iChatComponent, StatusEffectAppearance statusEffectAppearance2, String text) {
    MC_CLASSxC chatComponentText = new MC_CLASSxC(text);
    MC_CLASSBC chatStyle =
        new MC_CLASSBC()
            .MC_METHODZG(getMcCC(statusEffectAppearance2.index))
            .MC_METHODcG(statusEffectAppearance2.enabled)
            .MC_METHODdG(statusEffectAppearance2.active)
            .MC_METHODeG(statusEffectAppearance2.visible)
            .MC_METHODfG(statusEffectAppearance2.initialized)
            .MC_METHODgG(statusEffectAppearance2.running);
    chatComponentText.MC_METHODaG(chatStyle);
    ((MC_CLASSFB) iChatComponent).MC_METHOD_E().add(chatComponentText);
  }

  @Override
  public PotionEffectAccess getPotionEffectAccess(Object mcFB2) {
    this.mcFB = (MC_CLASSFB) mcFB2;
    return this;
  }

  @Override
  public void setStatusEffectConsum(StatusEffectConsumer statusEffectConsum) {
    if (this.mcFB != null) {
      this.applyStatusEffectConsum(statusEffectConsum, this.mcFB, this.mcFB.MC_METHOD9E());
    }
  }

  private void setMcBC(MC_CLASSBC mcBC) {
    MC_CLASSCC color;
    if ((color = mcBC.MC_METHOD0E()) == null) {
      super.statusEffectAppearance.index = -1;
    } else {
      int iNTSIndex;
      if ((iNTSIndex = color.MC_METHOD$E()) >= 0 && iNTSIndex < INTS.length) {
        super.statusEffectAppearance.index = INTS[iNTSIndex];
      } else {
        super.statusEffectAppearance.index = -1;
      }
    }

    super.statusEffectAppearance.enabled = mcBC.MC_METHODhG();
    super.statusEffectAppearance.active = mcBC.MC_METHODiG();
    super.statusEffectAppearance.visible = mcBC.MC_METHODjG();
    super.statusEffectAppearance.initialized = mcBC.MC_METHODkG();
    super.statusEffectAppearance.running = mcBC.MC_METHODlG();
    super.statusEffectAppearance.integer = 0;
    super.statusEffectAppearance.object = null;
  }

  private void applyStatusEffectConsum(
      StatusEffectConsumer statusEffectConsumer,
      MC_CLASSFB chatComponentText,
      MC_CLASSBC chatStyle) {
    this.setMcBC(chatStyle);
    if (chatComponentText instanceof MC_CLASSxC) {
      statusEffectConsumer.applyString(
          ((MC_CLASSxC) chatComponentText).MC_METHODmG(), super.statusEffectAppearance);
    } else {
      statusEffectConsumer.applyString(
          chatComponentText.MC_METHODMB(), super.statusEffectAppearance);
    }

    List siblings = chatComponentText.MC_METHOD_E();

    for (int siblingIndex = 0; siblingIndex < siblings.size(); siblingIndex++) {
      this.applyStatusEffectConsum(
          statusEffectConsumer,
          (MC_CLASSFB) siblings.get(siblingIndex),
          this.createMcBC(((MC_CLASSFB) siblings.get(siblingIndex)).MC_METHOD9E(), chatStyle));
    }
  }

  public MC_CLASSBC createMcBC(MC_CLASSBC chatStyle, MC_CLASSBC mcBC) {
    if (chatStyle.MC_METHODnG()) {
      return mcBC;
    } else {
      return mcBC.MC_METHODnG()
          ? chatStyle
          : new MC_CLASSBC()
              .MC_METHODZG(
                  chatStyle.MC_METHOD0E() != null ? chatStyle.MC_METHOD0E() : mcBC.MC_METHOD0E())
              .MC_METHODcG(chatStyle.MC_METHODhG() ? chatStyle.MC_METHODhG() : mcBC.MC_METHODhG())
              .MC_METHODdG(chatStyle.MC_METHODiG() ? chatStyle.MC_METHODiG() : mcBC.MC_METHODiG())
              .MC_METHODeG(chatStyle.MC_METHODjG() ? chatStyle.MC_METHODjG() : mcBC.MC_METHODjG())
              .MC_METHODfG(chatStyle.MC_METHODkG() ? chatStyle.MC_METHODkG() : mcBC.MC_METHODkG())
              .MC_METHODgG(chatStyle.MC_METHODlG() ? chatStyle.MC_METHODlG() : mcBC.MC_METHODlG())
              .MC_METHODpG(
                  chatStyle.MC_METHODoG() != null ? chatStyle.MC_METHODoG() : mcBC.MC_METHODoG())
              .MC_METHODrG(
                  chatStyle.MC_METHODqG() != null ? chatStyle.MC_METHODqG() : mcBC.MC_METHODqG())
              .MC_METHODtG(
                  chatStyle.MC_METHODsG() != null ? chatStyle.MC_METHODsG() : mcBC.MC_METHODsG());
    }
  }

  @Override
  public Object getObject(Object iChatComponent) {
    return iChatComponent instanceof String
        ? new String(iChatComponent.toString())
        : ((MC_CLASSFB) iChatComponent).MC_METHODwG();
  }

  @Override
  public boolean matchesObject(Object chatComponentText, Object chatComponentText2) {
    if (chatComponentText == chatComponentText2) {
      return true;
    } else if (chatComponentText2 == null) {
      return false;
    } else if (chatComponentText.getClass() != chatComponentText2.getClass()) {
      return false;
    } else {
      if (chatComponentText instanceof MC_CLASSxC) {
        MC_CLASSxC chatComponentText3 = (MC_CLASSxC) chatComponentText;
        MC_CLASSxC chatComponentText4 = (MC_CLASSxC) chatComponentText2;
        if (!chatComponentText3.MC_METHOD4G().equals(chatComponentText4.MC_METHOD4G())) {
          return false;
        }
      }

      if (chatComponentText instanceof MC_CLASS2C) {
        MC_CLASS2C chatComponentScore = (MC_CLASS2C) chatComponentText;
        MC_CLASS2C chatComponentScore2 = (MC_CLASS2C) chatComponentText;
        if (!chatComponentScore.MC_METHOD5G().equals(chatComponentScore2.MC_METHOD5G())) {
          return false;
        }

        if (!chatComponentScore.MC_METHOD6G().equals(chatComponentScore2.MC_METHOD6G())) {
          return false;
        }
      }

      if (chatComponentText instanceof MC_CLASSwC) {
        MC_CLASSwC chatComponentStyle = (MC_CLASSwC) chatComponentText;
        MC_CLASSwC chatComponentStyle2 = (MC_CLASSwC) chatComponentText2;
        return (!(!chatComponentStyle.MC_METHOD7G().equals(chatComponentStyle2.MC_METHOD7G()))
            && (this.matchesMcBC(
                chatComponentStyle.MC_METHOD8G(), chatComponentStyle2.MC_METHOD8G())));
      } else {
        return chatComponentText.equals(chatComponentText2);
      }
    }
  }

  private boolean matchesMcBC(MC_CLASSBC chatStyle, MC_CLASSBC chatStyle2) {
    return (chatStyle.MC_METHODhG() == chatStyle2.MC_METHODhG()
        && chatStyle.MC_METHOD0E() == chatStyle2.MC_METHOD0E()
        && chatStyle.MC_METHODiG() == chatStyle2.MC_METHODiG()
        && chatStyle.MC_METHODlG() == chatStyle2.MC_METHODlG()
        && chatStyle.MC_METHODkG() == chatStyle2.MC_METHODkG()
        && chatStyle.MC_METHODjG() == chatStyle2.MC_METHODjG()
        && (chatStyle.MC_METHODoG() != null
            ? chatStyle.MC_METHODoG().MC_METHOD9G(chatStyle2.MC_METHODoG())
            : chatStyle2.MC_METHODoG() == null)
        && (chatStyle.MC_METHODqG() != null
            ? chatStyle.MC_METHODqG().MC_METHOD0G(chatStyle2.MC_METHODqG())
            : chatStyle2.MC_METHODqG() == null)
        && (chatStyle.MC_METHODsG() != null
            ? chatStyle.MC_METHODsG().equals(chatStyle2.MC_METHODsG())
            : chatStyle2.MC_METHODsG() == null));
  }

  @Override
  public boolean matchesObject(Object value) {
    return value instanceof MC_CLASSFB;
  }

  private int getInt(MC_CLASSBC chatStyle) {
    int intValue = 0;
    if (chatStyle.MC_METHOD0E() != null) {
      intValue = chatStyle.MC_METHOD0E().hashCode();
    }

    intValue =
        ((((intValue * 31 + Boolean.hashCode(chatStyle.MC_METHODhG())) * 31
                                    + Boolean.hashCode(chatStyle.MC_METHODiG()))
                                * 31
                            + Boolean.hashCode(chatStyle.MC_METHODjG()))
                        * 31
                    + Boolean.hashCode(chatStyle.MC_METHODkG()))
                * 31
            + Boolean.hashCode(chatStyle.MC_METHODlG());
    if (chatStyle.MC_METHODsG() != null) {
      intValue = intValue * 31 + chatStyle.MC_METHODsG().hashCode();
    }

    return intValue;
  }

  @Override
  public int getInt(Object chatComponentStyle) {
    if (chatComponentStyle == null) {
      return 0;
    } else if (chatComponentStyle instanceof MC_CLASSwC) {
      MC_CLASSwC mC_CLASSwC = (MC_CLASSwC) chatComponentStyle;
      return 31 * this.getInt(mC_CLASSwC.MC_METHOD8G()) + mC_CLASSwC.MC_METHOD7G().hashCode();
    } else {
      return chatComponentStyle.hashCode();
    }
  }
}
