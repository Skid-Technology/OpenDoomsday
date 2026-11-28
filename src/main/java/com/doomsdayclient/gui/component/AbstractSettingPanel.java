package com.doomsdayclient.gui.component;

import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.render.UiRenderHelperEntry;

public abstract class AbstractSettingPanel extends FlexPanelContainer {
  private ComponentStyle componentStyle;

  @Override
  public ComponentStyle getComponentStyle() {
    return this.componentStyle;
  }

  @Override
  public void tick() {
    this.componentStyle = null;
  }

  @Override
  public void applyUiRenderHelper(
      UiRenderHelper uiRenderHelper, UiRenderHelperEntry uiRenderHelperEntry) {
    super.applyUiRenderHelper(uiRenderHelper, uiRenderHelperEntry);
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

  @Override
  public boolean isActive() {
    return (super.isActive());
  }
}
