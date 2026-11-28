package com.doomsdayclient.gui.component;

import com.doomsdayclient.gui.click.ClickGuiRangeSliderAction;
import com.doomsdayclient.gui.click.ClickGuiScreenActionIndexPredicateAction;
import com.doomsdayclient.gui.click.ClickGuiScreenActionListenerEntry;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.math.MathHelper;

public class SettingRowPanel extends AbstractSettingPanel {
  public ComponentStyle componentStyle;
  public ClickGuiScreenActionListenerEntry clickGuiScreenActionListen;
  public boolean ready;
  public float speed;
  public FastArrayList fastArrayList2 = new FastArrayList();
  public ClickGuiRangeSliderAction clickGuiRangeSliderAction;
  public boolean cancelled = true;
  private SettingRowFilterPredicate settingRowFilterPredicate = new SettingRowFilterPredicate(this);
  private boolean dirty;
  private boolean focused;

  public static float getFloat(GuiComponent guiComponent) {
    return guiComponent.getY() + findFloat(guiComponent) / 2.0F;
  }

  private static float findFloat(GuiComponent moduleToggleCard) {
    float total = moduleToggleCard.getWidth();
    if (moduleToggleCard instanceof ModuleToggleCard) {
      ModuleToggleCard moduleToggleCard2;
      ScrollableListContainer scrollableListContainer =
          (moduleToggleCard2 = (ModuleToggleCard) moduleToggleCard).getScrollableListContainer();
      if (moduleToggleCard2.getIndex19() == 1
          && scrollableListContainer != null
          && scrollableListContainer.isActive()) {
        total += scrollableListContainer.getWidth();
      }
    }

    return total;
  }

  public final boolean matchesGuiContainer(GuiContainer guiContainer2) {
    int count2;
    if ((count2 = this.fastArrayList2.getInt(guiContainer2)) < 0) {
      return false;
    } else {
      this.fastArrayList2.findObject(count2);
      float y2 = guiContainer2.getY();
      float total = 0.0F;
      int intValue = 0;

      for (int index17 = 0; index17 < this.fastArrayList2.getIndex(); index17++) {
        GuiComponent guiComponent;
        if ((guiComponent = (GuiComponent) this.fastArrayList2.getObject(index17)).hasActive()) {
          float floatValue = findFloat(guiComponent);
          float sum = total + floatValue / 2.0F;
          sum = (index17 < count2 ? 1 : 0) != 0 ? sum : sum + this.speed;
          if (y2 >= sum) {
            intValue = index17 + 1;
          }

          total += floatValue + this.speed;
        }
      }

      this.fastArrayList2.applyInt(intValue, guiContainer2);
      return (intValue != count2);
    }
  }

  public SettingRowPanel() {}

  @Override
  public ComponentStyle getComponentStyle() {
    return this.componentStyle;
  }

  @Override
  public void tick() {
    this.componentStyle = null;
  }

  public SettingRowPanel(float floatValue, float floatValue2) {
    this.updateFloat(0.0F, 0.0F, floatValue, floatValue2);
  }

  @Override
  public void dispatch(float floatValue, float floatValue2) {
    super.dispatch(floatValue, floatValue2);
  }

  public final void setFloat9(float speed2) {
    this.speed = speed2;
    this.execute2();
  }

  public final void refresh() {
    this.ready = true;
  }

  @Override
  public final void applyGuiComponent(
      GuiComponent guiComponent, float floatValue, float floatValue2) {
    super.applyGuiComponent(guiComponent, floatValue, floatValue2);
    this.execute2();
  }

  public void execute2() {
    float total = 0.0F;

    for (int index17 = 0; index17 < this.fastArrayList2.getIndex(); index17++) {
      GuiComponent guiComponent;
      if ((guiComponent = (GuiComponent) this.fastArrayList2.getObject(index17)).isActive()) {
        guiComponent.dispatch(guiComponent.getX(), total);
        total += guiComponent.getWidth() + this.speed;
      }
    }

    this.getWidth();
    if (this.ready) {
      float difference = total - this.speed;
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

        if (this.clickGuiScreenActionListen != null) {
          this.clickGuiScreenActionListen.setSettingRowPanel(this);
        }
      }
    }
  }

  public final float getFloat13() {
    float total = 0.0F;
    if (super.dialogModalOverlay != null) {
      total = 0.0F + (super.dialogModalOverlay.width + super.dialogModalOverlay.y);
    }

    if (super.accountStatusHeader != null) {
      total += super.accountStatusHeader.width + super.accountStatusHeader.y;
    }

    return total;
  }

  public final FastArrayList getFastArrayList2() {
    return this.fastArrayList2;
  }

  public final void setClickGuiScreenActi(
      ClickGuiScreenActionIndexPredicateAction clickGuiScreenActi) {
    try {
      this.fastArrayList2.setIndexPredicate(clickGuiScreenActi);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    if (this.clickGuiRangeSliderAction != null) {
      this.clickGuiRangeSliderAction.execute();
    }

    this.execute2();
  }

  @Override
  public final void applyGuiComponent(GuiComponent guiComponent, float floatValue) {
    super.applyGuiComponent(guiComponent, floatValue);
    this.execute2();
  }

  @Override
  public final void updateGuiComponent(GuiComponent guiComponent, float floatValue) {
    super.updateGuiComponent(guiComponent, floatValue);
    guiComponent.dispatch(guiComponent.getX(), guiComponent.getY() + floatValue);
    this.execute2();
  }

  @Override
  public final void applyGuiComponent(GuiComponent guiComponent, boolean flag) {
    super.applyGuiComponent(guiComponent, flag);
    if (this.cancelled) {
      this.execute2();
    }
  }

  @Override
  public final void dispatch() {
    super.dispatch();
  }

  @Override
  public final boolean containsGuiComponent(GuiComponent guiComponent) {
    this.fastArrayList2.containsObject(guiComponent);
    boolean flag = super.containsGuiComponent(guiComponent);
    this.execute2();
    return flag;
  }

  private float getFloat14() {
    if (this.fastArrayList2.getIndex() != 0) {
      for (int index17 = this.fastArrayList2.getIndex() - 1; index17 >= 0; index17 += -1) {
        GuiComponent guiComponent;
        if ((guiComponent = (GuiComponent) this.fastArrayList2.getObject(index17)).hasActive()) {
          return guiComponent.getFloat3();
        }
      }
    }

    return 0.0F;
  }

  @Override
  public boolean matchesGuiComponent(GuiComponent guiComponent) {
    if (super.matchesGuiComponent(guiComponent)) {
      guiComponent.setInt(7);
      float sum = this.getFloat14() + this.speed;
      guiComponent.dispatch(guiComponent.getX(), sum);
      this.fastArrayList2.matchesObject(guiComponent);
      if (this.ready && guiComponent.hasActive()) {
        float floatValue = this.getFloat13();
        this.getBlue();
        this.getRed();
        this.setFloat6(sum + guiComponent.getWidth() + floatValue);
        this.setFloat8(sum + guiComponent.getWidth() + floatValue);
        if (this.clickGuiScreenActionListen != null) {
          this.clickGuiScreenActionListen.setSettingRowPanel(this);
        }
      }

      return true;
    } else {
      return false;
    }
  }

  @Override
  public boolean supportsGuiComponent(GuiComponent guiComponent) {
    if (super.supportsGuiComponent(guiComponent)) {
      guiComponent.setInt(7);
      float sum = this.getFloat14() + this.speed;
      guiComponent.dispatch(guiComponent.getX(), sum);
      this.fastArrayList2.matchesObject(guiComponent);
      if (this.ready && guiComponent.hasActive()) {
        float floatValue = this.getFloat13();
        this.getBlue();
        this.getRed();
        this.setFloat6(sum + guiComponent.getWidth() + floatValue);
        this.setFloat8(sum + guiComponent.getWidth() + floatValue);
        if (this.clickGuiScreenActionListen != null) {
          this.clickGuiScreenActionListen.setSettingRowPanel(this);
        }
      }

      return true;
    } else {
      return false;
    }
  }

  @Override
  public float getFloat() {
    return super.getX();
  }

  @Override
  public float readFloat() {
    return super.getY();
  }

  @Override
  public float buildFloat() {
    return super.getZ2();
  }

  @Override
  public float createFloat() {
    return super.getWidth();
  }
}
