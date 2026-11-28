package com.doomsdayclient.module.render.terminal;

import com.doomsdayclient.gui.component.DialogOptionRow;
import com.doomsdayclient.gui.component.GuiActionListener;
import com.doomsdayclient.gui.component.HueSaturationPanel;
import com.doomsdayclient.gui.component.TextFieldComponent;
import com.doomsdayclient.module.render.Terminal;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public final class TerminalInputField implements TerminalInputFieldEntry {
  private final Terminal terminal;
  private final GuiActionListener guiActionListener;
  private final HueSaturationPanel hueSaturationPanel;

  public TerminalInputField(
      Terminal terminal2,
      GuiActionListener guiActionListener2,
      HueSaturationPanel hueSaturationPanel2) {
    super();
    this.terminal = terminal2;
    this.guiActionListener = guiActionListener2;
    this.hueSaturationPanel = hueSaturationPanel2;
  }

  @Override
  public final boolean matchesTextFieldComponent(TextFieldComponent textFieldComponent) {
    if (textFieldComponent.getProtectedCharSequence().getInt() == 0) {
      return false;
    } else {
      DialogOptionRow dialogOptionRow;
      (dialogOptionRow =
              new DialogOptionRow(
                  this.terminal.settingRowPanel.getPitch(),
                  this.guiActionListener.buildFloat() / 2.0F))
          .setAbstractFontRender(this.terminal.abstractFontRenderer);
      ProtectedStringBuilder builder = new ProtectedStringBuilder(StringTable.STR_SYMBOL_DD7A);
      ProtectedString text;
      ProtectedString text2 =
          text = new ProtectedString(this.terminal.terminal.getProtectedCharSequence());
      builder.appendProtectedCharSeque(this.terminal.terminal.getProtectedCharSequence());
      dialogOptionRow.setProtectedCharSeque(builder);
      this.terminal.settingRowPanel.matchesGuiComponent(dialogOptionRow);
      this.terminal.applyCommandSender(this.terminal, text2);
      this.terminal.fastArrayList2.matchesObject(text);
      this.terminal.index = this.terminal.fastArrayList2.getIndex();
      this.terminal.terminal.applyProtectedCharSeque(ProtectedString.PROTECTED_STRING2);
      this.hueSaturationPanel.execute17();
      return false;
    }
  }
}
