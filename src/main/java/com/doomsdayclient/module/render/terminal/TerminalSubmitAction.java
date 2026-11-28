package com.doomsdayclient.module.render.terminal;

import com.doomsdayclient.gui.component.BindInputField;
import com.doomsdayclient.gui.component.ButtonClickListener;
import com.doomsdayclient.gui.component.GuiComponent;
import com.doomsdayclient.gui.component.HueSaturationPanel;
import com.doomsdayclient.gui.component.ListItemComponent;
import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.module.render.Terminal;

public final class TerminalSubmitAction implements ButtonClickListener {
  private final Terminal terminal;
  private final HueSaturationPanel hueSaturationPanel;
  private final ListItemComponent listItemComponent;
  private final BindInputField bindInputField;

  private boolean enabled;

  public TerminalSubmitAction(
      Terminal terminal2,
      HueSaturationPanel hueSaturationPanel2,
      ListItemComponent listItemComponent2,
      BindInputField bindInputField2) {
    super();
    this.terminal = terminal2;
    this.hueSaturationPanel = hueSaturationPanel2;
    this.listItemComponent = listItemComponent2;
    this.bindInputField = bindInputField2;
  }

  @Override
  public final void applyGuiComponent(
      GuiComponent guiComponent,
      float floatValue,
      float floatValue2,
      KeyNameRegistry keyNameRegistry) {
    if (keyNameRegistry == KeyCode.keyNameRegistry33) {
      this.enabled = (!(this.enabled));
      if (this.enabled) {
        this.hueSaturationPanel.dispatch(0.0F, 0.0F);
        this.hueSaturationPanel.setFloat2(this.hueSaturationPanel.getWidth() + 16.0F);
        this.listItemComponent.applyBoolean(false);
        this.bindInputField.applyBoolean(false);
        return;
      }

      this.hueSaturationPanel.dispatch(0.0F, 16.0F);
      this.hueSaturationPanel.setFloat2(this.hueSaturationPanel.getWidth() - 16.0F);
      this.listItemComponent.applyBoolean(true);
      this.bindInputField.applyBoolean(true);
    }
  }
}
