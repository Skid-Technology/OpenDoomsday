package com.doomsdayclient.gui.component;

import com.doomsdayclient.module.render.terminal.TerminalInputFieldEntry;

public final class NumericTextField extends FlexPanelContainer
    implements TextFieldComponentEntry, TerminalInputFieldEntry {
  @Override
  public final boolean matchesTextFieldComponent(TextFieldComponent textFieldComponent) {
    throw null;
  }

  @Override
  public final void setGuiComponent(GuiComponent guiComponent) {}

  @Override
  public final ComponentStyle getComponentStyle() {
    throw null;
  }

  @Override
  public final void tick() {
    throw null;
  }

  @Override
  public final float getFloat() {
    throw null;
  }

  @Override
  public final float readFloat() {
    throw null;
  }

  @Override
  public final float buildFloat() {
    throw null;
  }

  @Override
  public final float createFloat() {
    throw null;
  }

  @Override
  public final boolean isActive() {
    if (super.isActive()) {
      return true;
    } else {
      throw null;
    }
  }

  @Override
  public final void setIndex15(int index152) {
    super.setIndex15(index152);
    throw null;
  }

  @Override
  public final void setIndex16(int index162) {
    super.setIndex16(index162);
    throw null;
  }
}
