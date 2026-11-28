package com.doomsdayclient.gui.component;

import com.doomsdayclient.gui.click.GuiActionListenerAction;
import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.render.UiRenderHelperEntry;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.render.GlStateGuard1_15;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.util.collections.FastArrayList;

public final class GuiContainer1_20 extends GuiContainer {
  public GuiActionListenerAction guiActionListenerAction;
  private GuiContainerAdapter1_20 guiContainerAdapter1_20;
  private GuiContainerHandler1_20 guiContainerHandler1_20;

  public GuiContainer1_20(
      ClickGuiRootPanel guiActionListener2, float floatValue, float floatValue2) {
    this.updateFloat(0.0F, 0.0F, floatValue, floatValue2);
    super.guiActionListener = guiActionListener2;
  }

  @Override
  public final void applyFloat(float floatValue, float floatValue2) {}

  @Override
  public final void execute() {}

  @Override
  public final void updateFloat(
      float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {
    if (this.guiActionListenerAction != null) {
      this.guiActionListenerAction.execute();
    }
  }

  @Override
  public final void applyUiRenderHelper(
      UiRenderHelper uiRenderHelper, UiRenderHelperEntry uiRenderHelperEntry) {
    uiRenderHelper.applyInt(super.index, super.count, super.size, super.length);
    this.applyUiRenderHelperEntr(uiRenderHelperEntry);
    if (super.clickGuiTheme != null || super.accountStatusHeader != null) {
      if (super.clickGuiTheme != null) {
        uiRenderHelper.applyInt(
            super.mode,
            super.state,
            super.flags,
            super.limit,
            super.clickGuiTheme.getInt(uiRenderHelperEntry));
      }

      if (super.accountStatusHeader != null) {
        super.accountStatusHeader.applyUiRenderHelper(uiRenderHelper, this);
      }
    }

    try {
      super.applyUiRenderHelper(uiRenderHelper, uiRenderHelperEntry);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }

  @Override
  public final void updateUiRenderHelper(
      UiRenderHelper uiRenderHelper, UiRenderHelperEntry uiRenderHelperEntry) {
    for (int index17 = 0; index17 < super.fastArrayList.getIndex(); index17++) {
      GuiComponent guiComponent;
      if (!((guiComponent = (GuiComponent) super.fastArrayList.getObject(index17))
          instanceof FocusableComponent)) {
        if (guiComponent.isActive()) {
          guiComponent.applyUiRenderHelper(uiRenderHelper, uiRenderHelperEntry);
        }

        ExpandableModulePanel expandableModulePanel2;
        if ((expandableModulePanel2 = guiComponent.expandableModulePanel) != null
            && expandableModulePanel2.isActive()) {
          expandableModulePanel2.applyUiRenderHelper(uiRenderHelper, uiRenderHelperEntry);
        }
      }
    }
  }

  @Override
  public final void setUiRenderHelper(UiRenderHelper uiRenderHelper) {
    uiRenderHelper.applyInt(super.index, super.count, super.size, super.length);
    if (super.clickGuiTheme != null || super.accountStatusHeader != null) {
      if (super.clickGuiTheme != null) {
        uiRenderHelper.applyInt(
            super.mode, super.state, super.flags, super.limit, super.clickGuiTheme.getInt7());
      }

      if (super.accountStatusHeader != null) {
        super.accountStatusHeader.applyUiRenderHelper(uiRenderHelper, this, false);
      }
    }

    try {
      super.setUiRenderHelper(uiRenderHelper);
    } catch (Exception exception) {
      exception.printStackTrace();
    }
  }

  @Override
  public final void applyRenderHelper(RenderHelper renderHelper, float floatValue) {
    GlStateGuard1_15 glStateGuard1_15 = renderHelper.glStateGuard1_15;
    renderHelper.writeFloat(super.index, super.count, super.size, super.length);
    if (super.clickGuiTheme != null) {
      super.clickGuiTheme.render();
      glStateGuard1_15.draw(super.mode, super.state, super.flags, super.limit);
    }

    if (super.accountStatusHeader != null) {
      super.accountStatusHeader.applyGlStateGuard1_15(glStateGuard1_15, this, floatValue);
    }

    super.applyRenderHelper(renderHelper, floatValue);
  }

  @Override
  public final void setRenderHelper(RenderHelper renderHelper) {
    renderHelper.writeFloat(super.index, super.count, super.size, super.length);
  }

  @Override
  public final boolean matchesFloat(float floatValue, float index17) {
    if (!super.active) {
      return false;
    } else {
      return (floatValue >= super.index
          && floatValue <= super.size
          && index17 >= super.count
          && index17 <= super.length);
    }
  }

  @Override
  public final FastArrayList getFastArrayList() {
    return super.fastArrayList;
  }
}
