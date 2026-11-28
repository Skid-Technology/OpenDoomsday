package com.doomsdayclient.gui.component;

import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.render.UiRenderHelperEntry;
import com.doomsdayclient.util.math.MathHelper;

public final class ScrollableListContainer extends FlowContainerComponent {
  private GuiComponent guiComponent;
  private ComponentStyle componentStyle;
  private int index17;

  public ScrollableListContainer() {}

  public ScrollableListContainer(float floatValue, float floatValue2) {
    this.updateFloat(floatValue, 0.0F, floatValue2, 0.0F);
  }

  @Override
  public final ComponentStyle getComponentStyle() {
    return this.componentStyle;
  }

  @Override
  public final void tick() {
    this.componentStyle = null;
  }

  @Override
  public final void applyUiRenderHelper(
      UiRenderHelper uiRenderHelper, UiRenderHelperEntry uiRenderHelperEntry) {
    if (!(super.z <= 0.0F) && !(super.width <= 0.0F)) {
      try {
        uiRenderHelperEntry.update();
        this.setUiRenderHelperEntr(uiRenderHelperEntry);
        this.applyUiRenderHelperEntr(uiRenderHelperEntry);
        int index32 = super.index3;
        int index42 = super.index4;
        int index52 = super.index5;
        int index62 = super.index6;
        uiRenderHelper.applyInt(index32, index42, index52, index62);
        if (super.clickGuiTheme != null) {
          this.applyUiRenderHelper(
              uiRenderHelper, uiRenderHelperEntry, super.clickGuiTheme.getInt(uiRenderHelperEntry));
        }

        if (super.accountStatusHeader != null) {
          byte opcode2 = super.tag;
          if (super.tag == 0) {
            opcode2 = super.opcode;
          }

          if (!this.supportsInt(opcode2)) {
            opcode2 = 0;
          }

          if (super.accountStatusHeader.clickGuiTheme2 != null) {
            index42 = super.accountStatusHeader.clickGuiTheme2.getInt7();
          } else {
            index42 = super.accountStatusHeader.clickGuiTheme.fromFloat(0.15F);
          }

          uiRenderHelper.panelHeaderBar.appendInt(
              super.accountStatusHeader.clickGuiTheme.getInt(uiRenderHelper.uiRenderHelperEntry));
          uiRenderHelper.panelHeaderBar.applyInt(opcode2, index42);
          super.accountStatusHeader.applyUiRenderHelper(
              uiRenderHelper, this, uiRenderHelper.panelHeaderBar);
        }

        if (super.accountStatusHeader2 != null) {
          super.accountStatusHeader2.applyUiRenderHelper(uiRenderHelper, this);
        }

        this.updateUiRenderHelper(uiRenderHelper, uiRenderHelperEntry);
      } finally {
        uiRenderHelperEntry.refresh();
      }
    }
  }

  @Override
  public final boolean matchesFloat(float floatValue, float index18) {
    if (!super.active) {
      return false;
    } else if (super.guiContainer != null && super.guiContainer instanceof ModuleToggleCard) {
      return ((((ModuleToggleCard) super.guiContainer).getIndex19() != 1
              && floatValue >= super.index
              && floatValue <= super.size
              && index18 >= super.count
              && index18 <= super.length)
          || (this.supportsFloat(floatValue, index18)));
    } else {
      return super.matchesFloat(floatValue, index18);
    }
  }

  @Override
  public final void update() {
    if (super.guiContainer != null) {
      super.color =
          MathHelper.getInt(
              this.findFloat(super.guiContainer.getFloat11() + super.x + super.height));
      super.keyCode =
          MathHelper.getInt(this.findFloat(super.guiContainer.getFloat10() + super.y + super.yaw));
      super.button =
          MathHelper.getInt(
              this.findFloat(
                  super.guiContainer.getFloat11() + super.x + super.height + super.pitch));
      super.slot =
          MathHelper.getInt(
              this.findFloat(super.guiContainer.getFloat10() + super.y + super.yaw + super.scale));
    } else {
      super.color = MathHelper.getInt(this.findFloat(super.height) + super.index);
      super.keyCode = MathHelper.getInt(this.findFloat(super.yaw) + super.count);
      super.button = MathHelper.getInt(this.findFloat(super.height + super.pitch) + super.index);
      super.slot = MathHelper.getInt(this.findFloat(super.yaw + super.scale) + super.count);
    }

    if (super.guiContainer != null) {
      if (super.guiContainer instanceof ModuleToggleCard
          && ((ModuleToggleCard) super.guiContainer).getIndex19() == 1) {
        super.capacity = computeInt(super.index, super.guiContainer.guiContainer.capacity);
        super.offset = computeInt(super.count, super.guiContainer.guiContainer.offset);
        super.delay = findInt(super.size, super.guiContainer.guiContainer.delay);
        super.ticks = findInt(super.length, super.guiContainer.guiContainer.ticks);
      } else {
        super.capacity = super.index;
        super.offset = super.count;
        super.delay = super.size;
        super.ticks = super.length;
      }
    } else {
      super.capacity = super.color;
      super.offset = super.keyCode;
      super.delay = super.button;
      super.ticks = super.slot;
    }

    for (int index18 = 0; index18 < super.fastArrayList.getIndex(); index18++) {
      GuiComponent guiComponent2;
      if ((guiComponent2 = (GuiComponent) super.fastArrayList.getObject(index18)).hasActive()) {
        guiComponent2.d_();
        guiComponent2.update();
        if (guiComponent2.expandableModulePanel != null) {
          guiComponent2.expandableModulePanel.d_();
          guiComponent2.expandableModulePanel.update();
        }
      }
    }
  }

  @Override
  public final float getFloat() {
    return super.getX();
  }

  @Override
  public final float readFloat() {
    return super.getY();
  }

  @Override
  public final float buildFloat() {
    return super.getZ2();
  }

  @Override
  public final float createFloat() {
    return super.getWidth();
  }

  @Override
  public final boolean isActive() {
    return (super.isActive());
  }
}
