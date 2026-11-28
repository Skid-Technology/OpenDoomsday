package com.doomsdayclient.gui.component;

import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.util.math.MathHelper;

public class FlowContainerComponent extends SettingsColumnContainer {
  private GuiContainer guiContainer2;

  public FlowContainerComponent() {}

  public FlowContainerComponent(byte byteValue) {
    this.updateFloat(18.0F, 0.0F, 120.0F, 120.0F);
  }

  @Override
  public void setRenderHelper(RenderHelper renderHelper) {
    super.guiActionListener.setRenderHelper(renderHelper);
  }

  @Override
  public void applyRenderHelper(RenderHelper renderHelper, float floatValue) {
    super.applyRenderHelper(renderHelper, floatValue);
  }

  @Override
  public void applyFloat(float floatValue, float floatValue2) {
    super.applyFloat(floatValue, floatValue2);
  }

  @Override
  public void execute() {
    super.execute();
  }

  public final void setGuiContainer2(GuiContainer guiContainer22) {
    this.guiContainer2 = guiContainer22;
  }

  @Override
  public boolean isActive() {
    if (super.index16 != 0 && super.guiActionListener != null) {
      int intValue = super.guiActionListener.buildInt();
      int intValue2 = super.guiActionListener.getInt(super.index16);
      if (intValue - super.priority < intValue2) {
        return true;
      }
    }

    return super.active;
  }

  @Override
  public boolean matchesFloat(float floatValue, float index17) {
    if (!super.active) {
      return false;
    } else if (this.guiContainer2 != null && !this.guiContainer2.isActive()) {
      return false;
    } else {
      return ((floatValue >= super.index
              && floatValue <= super.size
              && index17 >= super.count
              && index17 <= super.length)
          || (super.matchesFloat(floatValue, index17)));
    }
  }

  @Override
  public void update() {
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

    super.capacity = super.color;
    super.offset = super.keyCode;
    super.delay = super.button;
    super.ticks = super.slot;
    this.reset4();

    for (int index17 = 0; index17 < super.fastArrayList.getIndex(); index17++) {
      GuiComponent guiComponent;
      if ((guiComponent = (GuiComponent) super.fastArrayList.getObject(index17)).hasActive()) {
        guiComponent.d_();
        guiComponent.update();
        if (guiComponent.expandableModulePanel != null) {
          guiComponent.expandableModulePanel.d_();
          guiComponent.expandableModulePanel.update();
        }
      }
    }
  }
}
