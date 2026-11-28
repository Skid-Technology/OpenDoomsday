package com.doomsdayclient.gui.component;

public class LabeledComponent extends GuiComponent {
  public ComponentStyle componentStyle;

  @Override
  public ComponentStyle getComponentStyle() {
    return this.componentStyle;
  }

  @Override
  public void tick() {
    this.componentStyle = null;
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
