package com.doomsdayclient.module.render.terminal;

import com.doomsdayclient.gui.component.FlexPanelContainer;
import com.doomsdayclient.gui.component.GuiActionListener;
import com.doomsdayclient.module.render.Terminal;

public final class TerminalCommandParser extends FlexPanelContainer {
  private final Terminal terminal;
  private final GuiActionListener guiActionListener2;

  public TerminalCommandParser(
      Terminal terminal2,
      float floatValue,
      float floatValue2,
      GuiActionListener guiActionListener22) {
    super(0.0F, 0.0F, floatValue, floatValue2);
    this.terminal = terminal2;
    this.guiActionListener2 = guiActionListener22;
  }

  @Override
  public final void updateFloat(float floatValue, boolean flag) {
    super.updateFloat(this.guiActionListener2.readFloat() / 2.0F, flag);
  }

  @Override
  public final void updateFloat(float floatValue) {
    super.updateFloat(this.guiActionListener2.readFloat() / 2.0F);
  }

  @Override
  public final void setFloat2(float float2) {
    super.setFloat2(this.guiActionListener2.buildFloat() / 2.0F);
  }

  @Override
  public final void applyFloat(float floatValue) {
    super.applyFloat(this.guiActionListener2.buildFloat() / 2.0F);
  }

  @Override
  public final void applyFloat2(float floatValue, float floatValue2) {
    super.applyFloat2(
        this.guiActionListener2.readFloat() / 2.0F, this.guiActionListener2.buildFloat() / 2.0F);
  }

  @Override
  public final void updateFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    super.updateFloat(
        floatValue,
        floatValue2,
        this.guiActionListener2.readFloat() / 2.0F,
        this.guiActionListener2.buildFloat() / 2.0F);
  }
}
