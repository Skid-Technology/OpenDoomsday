package com.doomsdayclient.gui.component;

import com.doomsdayclient.gui.click.ClickGuiModeSettingActionAdapter;
import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.render.GlStateGuard1_15;
import com.doomsdayclient.render.RenderHelper;
import java.util.ArrayList;

public final class CheckableToggleRow extends GuiContainer implements CheckboxToggleListener {
  private ArrayList arrayList = new ArrayList(5);
  private boolean ready;
  private int index17;
  private ClickGuiModeSettingActionAdapter clickGuiModeSettingActionA;

  public CheckableToggleRow() {}

  public CheckableToggleRow(float floatValue, float floatValue2) {
    this.updateFloat(0.0F, 0.0F, floatValue, floatValue2);
  }

  @Override
  public final void setUiRenderHelper(UiRenderHelper uiRenderHelper) {
    uiRenderHelper.applyInt(
        super.guiContainer.capacity,
        super.guiContainer.offset,
        super.guiContainer.delay,
        super.guiContainer.ticks);
    if (super.clickGuiTheme != null && super.z >= 0.0F && super.width >= 0.0F) {
      uiRenderHelper.applyInt(
          super.mode, super.state, super.flags, super.limit, super.clickGuiTheme.getInt7());
      if (super.accountStatusHeader != null) {
        super.accountStatusHeader.applyUiRenderHelper(uiRenderHelper, this, false);
      }
    }

    super.setUiRenderHelper(uiRenderHelper);
  }

  @Override
  public final void applyRenderHelper(RenderHelper renderHelper, float floatValue) {
    GlStateGuard1_15 glStateGuard1_15 = renderHelper.glStateGuard1_15;
    renderHelper.writeFloat(
        super.guiContainer.capacity,
        super.guiContainer.offset,
        super.guiContainer.delay,
        super.guiContainer.ticks);
    if (super.clickGuiTheme != null) {
      super.clickGuiTheme.render();
      if (super.z >= 0.0F && super.width >= 0.0F) {
        glStateGuard1_15.draw(super.mode, super.state, super.flags, super.limit);
        if (super.accountStatusHeader != null) {
          super.accountStatusHeader.applyGlStateGuard1_15(glStateGuard1_15, this, floatValue);
        }
      }
    }

    super.applyRenderHelper(renderHelper, floatValue);
  }

  @Override
  public final boolean matchesCheckboxComponent(CheckboxComponent checkboxComponent, boolean flag) {
    if (!flag) {
      if (this.ready) {
        int index172 = this.index17;
        this.index17 = -1;
        this.applyInt(index172, true);
        return flag;
      } else {
        return true;
      }
    } else {
      int index173 = this.index17;
      int index174 = 0;

      for (int index18 = this.arrayList.size(); index174 < index18; index174++) {
        if (this.arrayList.get(index174) == checkboxComponent) {
          this.index17 = index174;
        } else {
          ((CheckboxComponent) this.arrayList.get(index174)).initialized = false;
        }
      }

      this.applyInt(index173, true);
      return flag;
    }
  }

  public final boolean matchesCheckboxComponent(CheckboxComponent checkboxComponent) {
    if (this.matchesGuiComponent(checkboxComponent)) {
      checkboxComponent.checkableToggleRow = this;
      if (this.index17 == this.arrayList.size()) {
        checkboxComponent.initialized = true;
      } else {
        checkboxComponent.initialized = false;
      }

      this.arrayList.add(checkboxComponent);
      return true;
    } else {
      return false;
    }
  }

  public final boolean supportsInt(int index172) {
    int index173 = this.index17;
    this.index17 = index172;
    byte byteValue = 0;

    for (int arrayListIndex = 0; arrayListIndex < this.arrayList.size(); arrayListIndex++) {
      if (arrayListIndex == index172) {
        ((CheckboxComponent) this.arrayList.get(arrayListIndex)).initialized = true;
        byteValue = 1;
      } else {
        ((CheckboxComponent) this.arrayList.get(arrayListIndex)).initialized = false;
      }
    }

    this.applyInt(index173, false);
    return (byteValue != 0);
  }

  public final int getIndex17() {
    return this.index17;
  }

  public final void setReady(boolean ready2) {
    this.ready = ready2;
  }

  public final void setClickGuiModeSettingActionA(
      ClickGuiModeSettingActionAdapter clickGuiModeSettingActionA2) {
    this.clickGuiModeSettingActionA = clickGuiModeSettingActionA2;
  }

  private void applyInt(int intValue, boolean flag) {
    if (this.clickGuiModeSettingActionA != null) {
      this.clickGuiModeSettingActionA.applyCheckableToggleRow(this, intValue, flag);
    }
  }
}
