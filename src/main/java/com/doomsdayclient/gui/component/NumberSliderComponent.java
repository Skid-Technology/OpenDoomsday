package com.doomsdayclient.gui.component;

import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.render.UiRenderHelperEntry;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.math.MathHelper;

public final class NumberSliderComponent extends SliderTrackComponent
    implements SliderChangeListener {
  private byte kind = 0;
  private SliderMinValuePredicate sliderMinValuePredicate = new SliderMinValuePredicate(this);
  private SliderMaxValuePredicate sliderMaxValuePredicate = new SliderMaxValuePredicate(this);

  @Override
  public final void applyUiRenderHelper(
      UiRenderHelper uiRenderHelper, UiRenderHelperEntry uiRenderHelperEntry) {
    try {
      uiRenderHelperEntry.update();
      this.setUiRenderHelperEntr(uiRenderHelperEntry);
      this.applyUiRenderHelperEntr(uiRenderHelperEntry);
      int index32 = super.guiContainer.index3;
      int index42 = super.guiContainer.index4;
      int index52 = super.guiContainer.index5;
      int index62 = super.guiContainer.index6;
      uiRenderHelper.applyInt(index32, index42, index52, index62);
      if (super.z >= 0.0F && super.width >= 0.0F) {
        if (super.clickGuiTheme != null) {
          this.applyUiRenderHelper(
              uiRenderHelper, uiRenderHelperEntry, super.clickGuiTheme.getInt(uiRenderHelperEntry));
        }

        if (super.accountStatusHeader != null) {
          super.accountStatusHeader.applyUiRenderHelper(uiRenderHelper, this);
        }

        if (super.accountStatusHeader2 != null) {
          super.accountStatusHeader2.applyUiRenderHelper(uiRenderHelper, this);
        }
      }

      super.applyUiRenderHelper(uiRenderHelper, uiRenderHelperEntry);
    } finally {
      uiRenderHelperEntry.refresh();
    }
  }

  public NumberSliderComponent() {}

  public NumberSliderComponent(float floatValue, float floatValue2) {
    this.updateFloat(0.0F, 0.0F, floatValue, floatValue2);
  }

  @Override
  public final void setGuiContainer(GuiContainer guiContainer2) {
    if (guiContainer2.getY() < 0.0F) {
      guiContainer2.dispatch(guiContainer2.getX(), 0.0F);
    }

    if (guiContainer2.getY() + guiContainer2.getWidth() > super.scale) {
      guiContainer2.dispatch(guiContainer2.getX(), super.scale - guiContainer2.getWidth());
    }

    this.matchesGuiContainer(guiContainer2);
    if (super.clickGuiRangeSliderAction != null) {
      super.clickGuiRangeSliderAction.execute();
    }

    this.execute2();
    if (super.index17 != super.fastArrayList2.getInt(guiContainer2)) {
      this.kind = 0;
    }
  }

  public final FastArrayList readFastArrayList() {
    FastArrayList fastArrayList3 = new FastArrayList(super.fastArrayList2.getIndex());

    for (int index18 = 0; index18 < super.fastArrayList2.getIndex(); index18++) {
      if (super.fastArrayList2.getObject(index18) instanceof ModuleToggleCard) {
        ModuleToggleCard moduleToggleCard =
            (ModuleToggleCard) super.fastArrayList2.getObject(index18);
        fastArrayList3.matchesObject(moduleToggleCard.moduleFactory.protectedString);
      }
    }

    return fastArrayList3;
  }

  public final void setFastArrayList(FastArrayList fastArrayList3) {
    FastArrayList fastArrayList22 = new FastArrayList(super.fastArrayList2.getIndex());

    for (int index18 = 0; index18 < fastArrayList3.getIndex(); index18++) {
      ProtectedString text = (ProtectedString) fastArrayList3.getObject(index18);
      ModuleToggleCard moduleToggleCard = null;

      for (int index19 = 0; index19 < super.fastArrayList2.getIndex(); index19++) {
        ModuleToggleCard moduleToggleCard2;
        if (super.fastArrayList2.getObject(index19) instanceof ModuleToggleCard
            && (moduleToggleCard2 = (ModuleToggleCard) super.fastArrayList2.getObject(index19))
                .moduleFactory.protectedString.matchesProtectedCharSeque(text)) {
          moduleToggleCard = moduleToggleCard2;
          super.fastArrayList2.findObject(index19);
          break;
        }
      }

      if (moduleToggleCard != null) {
        fastArrayList22.matchesObject(moduleToggleCard);
      }
    }

    for (int index20 = 0; index20 < super.fastArrayList2.getIndex(); index20++) {
      fastArrayList22.matchesObject((GuiComponent) super.fastArrayList2.getObject(index20));
    }

    super.fastArrayList2.update();
    super.fastArrayList2 = fastArrayList22;
  }

  public final void setByte(byte kind2) {
    this.kind = kind2;
    this.execute14();
  }

  @Override
  public final boolean matchesGuiComponent(GuiComponent guiComponent) {
    boolean flag = super.matchesGuiComponent(guiComponent);
    this.execute14();
    return flag;
  }

  @Override
  public final boolean supportsGuiComponent(GuiComponent guiComponent) {
    boolean flag = super.supportsGuiComponent(guiComponent);
    this.execute14();
    return flag;
  }

  @Override
  public final void execute2() {
    float total = 0.0F;

    for (int index18 = 0; index18 < super.fastArrayList2.getIndex(); index18++) {
      GuiComponent moduleToggleCard;
      if ((moduleToggleCard = (GuiComponent) super.fastArrayList2.getObject(index18)).hasActive()) {
        moduleToggleCard.dispatch(moduleToggleCard.getX(), total);
        total += moduleToggleCard.getWidth() + super.speed;
        ModuleToggleCard moduleToggleCard2;
        if (moduleToggleCard instanceof ModuleToggleCard
            && (moduleToggleCard2 = (ModuleToggleCard) moduleToggleCard).getIndex19() == 1
            && moduleToggleCard2.getScrollableListContainer() != null
            && moduleToggleCard2.getScrollableListContainer().isActive()) {
          total += moduleToggleCard2.getScrollableListContainer().getWidth();
        }
      }
    }

    this.getWidth();
    if (super.ready) {
      float difference = total - super.speed;
      if ((MathHelper.parseFloat(this.getRed() - difference) > 0.01 ? 1 : 0) != 0) {
        total = this.getFloat13();
        this.getBlue();
        this.getRed();
        if (this.getRed() < difference + total) {
          this.setFloat6(difference + total);
          this.setFloat8(difference + total);
        } else {
          this.setFloat8(difference + total);
          this.setFloat6(difference + total);
        }

        if (super.clickGuiScreenActionListen != null) {
          super.clickGuiScreenActionListen.setSettingRowPanel(this);
        }
      }
    }
  }

  @Override
  public final void applyGuiContainer(GuiContainer guiContainer2) {
    this.matchesGuiContainer(guiContainer2);
    float total = 0.0F;

    for (int index18 = 0; index18 < super.fastArrayList2.getIndex(); index18++) {
      GuiComponent moduleToggleCard;
      if ((moduleToggleCard = (GuiComponent) super.fastArrayList2.getObject(index18)).hasActive()) {
        if (moduleToggleCard != guiContainer2) {
          moduleToggleCard.dispatch(moduleToggleCard.getX(), total);
        }

        total += moduleToggleCard.getWidth() + super.speed;
        ModuleToggleCard moduleToggleCard2;
        if (moduleToggleCard instanceof ModuleToggleCard
            && (moduleToggleCard2 = (ModuleToggleCard) moduleToggleCard).getIndex19() == 1
            && moduleToggleCard2.getScrollableListContainer() != null
            && moduleToggleCard2.getScrollableListContainer().isActive()) {
          total += moduleToggleCard2.getScrollableListContainer().getWidth();
        }
      }
    }

    if (super.clickGuiRangeSliderAction != null) {
      super.clickGuiRangeSliderAction.execute();
    }
  }

  private void execute14() {
    try {
      if (this.kind == 1) {
        super.fastArrayList2.setIndexPredicate(this.sliderMinValuePredicate);
      } else if (this.kind == 2) {
        super.fastArrayList2.setIndexPredicate(this.sliderMaxValuePredicate);
      }
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    this.execute2();
  }

  public final boolean isActive6() {
    try {
      FastArrayList fastArrayList3;
      (fastArrayList3 = new FastArrayList(super.fastArrayList2))
          .setIndexPredicate(this.sliderMinValuePredicate);

      for (int index18 = 0; index18 < fastArrayList3.getIndex(); index18++) {
        if (fastArrayList3.getObject(index18) != super.fastArrayList2.getObject(index18)) {
          return false;
        }
      }
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return true;
  }

  public final boolean isActive7() {
    try {
      FastArrayList fastArrayList3;
      (fastArrayList3 = new FastArrayList(super.fastArrayList2))
          .setIndexPredicate(this.sliderMaxValuePredicate);

      for (int index18 = 0; index18 < fastArrayList3.getIndex(); index18++) {
        if (fastArrayList3.getObject(index18) != super.fastArrayList2.getObject(index18)) {
          return false;
        }
      }
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return true;
  }

  @Override
  public final int getInt() {
    return 0;
  }

  @Override
  public final int getInt(GuiComponent guiComponent) {
    int intValue = 0;

    for (int index18 = 0; index18 < super.fastArrayList2.getIndex(); index18++) {
      GuiComponent moduleToggleCard;
      if ((moduleToggleCard = (GuiComponent) super.fastArrayList2.getObject(index18))
          == guiComponent) {
        return intValue;
      }

      ScrollableListContainer scrollableListContainer;
      if (moduleToggleCard instanceof ModuleToggleCard
          && (scrollableListContainer =
                  ((ModuleToggleCard) moduleToggleCard).getScrollableListContainer())
              != null) {
        int intValue2 = super.guiActionListener.getInt(scrollableListContainer.index15);
        int intValue3;
        float quotient = (float) (intValue3 = scrollableListContainer.readInt()) / intValue2;
        if (intValue3 < intValue2) {
          intValue =
              (int)
                  (intValue
                      - (scrollableListContainer.ticks - scrollableListContainer.offset)
                          * (1.0F - quotient));
        }

        intValue2 = super.guiActionListener.getInt(scrollableListContainer.index16);
        quotient = (float) (intValue3 = scrollableListContainer.buildInt()) / intValue2;
        if (intValue3 < intValue2) {
          intValue =
              (int)
                  (intValue
                      + (scrollableListContainer.ticks - scrollableListContainer.offset)
                          * (1.0F - quotient));
        }
      }
    }

    return 0;
  }
}
