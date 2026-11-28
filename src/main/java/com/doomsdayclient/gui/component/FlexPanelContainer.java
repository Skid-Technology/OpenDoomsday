package com.doomsdayclient.gui.component;

import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.render.UiRenderHelperEntry;
import com.doomsdayclient.render.GlStateGuard1_15;
import com.doomsdayclient.render.RenderHelper;

public class FlexPanelContainer extends GuiContainer {
  public FlexPanelContainer() {}

  public FlexPanelContainer(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.updateFloat(floatValue, floatValue2, floatValue3, floatValue4);
  }

  @Override
  public void applyUiRenderHelper(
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

  @Override
  public void setUiRenderHelper(UiRenderHelper uiRenderHelper) {
    uiRenderHelper.applyInt(
        super.guiContainer.capacity,
        super.guiContainer.offset,
        super.guiContainer.delay,
        super.guiContainer.ticks);
    if (super.z >= 0.0F && super.width >= 0.0F) {
      if (super.clickGuiTheme != null) {
        uiRenderHelper.applyInt(
            super.mode, super.state, super.flags, super.limit, super.clickGuiTheme.getInt7());
      }

      if (super.accountStatusHeader != null) {
        super.accountStatusHeader.applyUiRenderHelper(uiRenderHelper, this, false);
      }

      if (super.accountStatusHeader2 != null) {
        super.accountStatusHeader2.applyUiRenderHelper(uiRenderHelper, this, false);
      }
    }

    super.setUiRenderHelper(uiRenderHelper);
  }

  @Override
  public void applyRenderHelper(RenderHelper renderHelper, float floatValue) {
    GlStateGuard1_15 glStateGuard1_15 = renderHelper.glStateGuard1_15;
    this.setRenderHelper(renderHelper);
    if (super.z >= 0.0F && super.width >= 0.0F) {
      if (super.clickGuiTheme != null) {
        super.clickGuiTheme.render();
        glStateGuard1_15.draw(super.mode, super.state, super.flags, super.limit);
      }

      if (super.accountStatusHeader != null) {
        super.accountStatusHeader.applyGlStateGuard1_15(glStateGuard1_15, this, floatValue);
      }
    }

    super.applyRenderHelper(renderHelper, floatValue);
  }
}
