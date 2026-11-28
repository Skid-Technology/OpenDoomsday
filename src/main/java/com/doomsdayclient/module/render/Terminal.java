package com.doomsdayclient.module.render;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.command.Command;
import com.doomsdayclient.command.CommandSender;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.gui.component.BindInputField;
import com.doomsdayclient.gui.component.ClickGuiRootPanel;
import com.doomsdayclient.gui.component.ContainerScrollListener;
import com.doomsdayclient.gui.component.DialogModalOverlay;
import com.doomsdayclient.gui.component.DialogOptionRow;
import com.doomsdayclient.gui.component.GuiActionListener;
import com.doomsdayclient.gui.component.HueSaturationPanel;
import com.doomsdayclient.gui.component.ListItemComponent;
import com.doomsdayclient.gui.component.SettingRowPanel;
import com.doomsdayclient.gui.component.TextFieldComponent;
import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.render.terminal.TerminalBindAction;
import com.doomsdayclient.module.render.terminal.TerminalCommandParser;
import com.doomsdayclient.module.render.terminal.TerminalInputField;
import com.doomsdayclient.module.render.terminal.TerminalKeyListener;
import com.doomsdayclient.module.render.terminal.TerminalSubmitAction;
import com.doomsdayclient.render.font.AbstractFontRenderer;
import com.doomsdayclient.render.font.BitmapFontInstance;
import com.doomsdayclient.render.font.FontDescriptor;
import com.doomsdayclient.render.ui.ClickGuiInputAdapter1_13;
import com.doomsdayclient.render.ui.ClickGuiInputAdapter1_16;
import com.doomsdayclient.render.ui.ClickGuiInputAdapter1_20;
import com.doomsdayclient.render.ui.ClickGuiInputAdapterLegacy;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.KeybindSetting;
import com.doomsdayclient.text.NumberParser;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;

public class Terminal extends AbstractOverlayModule implements CommandSender {
  public static final int COUNT = 0;
  public static final int SIZE = 1;
  public static final int LENGTH = 2;
  public GuiActionListener guiActionListener;
  private Object object;
  public AbstractFontRenderer abstractFontRenderer;
  public TextFieldComponent terminal = null;
  public SettingRowPanel settingRowPanel;
  public FastArrayList fastArrayList2 = new FastArrayList();
  public int index;
  public FastArrayList fastArrayList3 = new FastArrayList();

  @Override
  public BooleanSetting getBooleanSetting() {
    return this.getBooleanSetting(StringTable.STR_VISIBLE)
        .appendBoolean(false)
        .appendByte((byte) 3);
  }

  public Terminal(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_TERMINAL, (byte) 6);
  }

  public Terminal(Terminal terminal2) {
    super(terminal2);
  }

  @Override
  public Object getObject() {
    return super.moduleManager;
  }

  @Override
  public KeybindSetting getKeybindSetting() {
    return super.getKeybindSetting().appendKeyNameRegistry(KeyCode.keyNameRegistry11).append();
  }

  public static Terminal getTerminal(ModuleManager moduleManager2) {
    return new Terminal(moduleManager2);
  }

  public void setObject7(Object object2) {
    if (super.moduleFactory != null) {
      ((Terminal) super.moduleFactory).setObject7(object2);
    } else {
      this.object = object2;
    }
  }

  public Object computeObject() {
    return super.moduleFactory != null ? ((Terminal) super.moduleFactory).object : this.object;
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return true;
  }

  @Override
  public ModuleFactory getModuleFactory() {
    Terminal moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.clientState.minecraftVersion;
      if (super.moduleManager.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (Terminal) createObject(ClickGuiInputAdapterLegacy.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (Terminal) createObject(ClickGuiInputAdapter1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (Terminal) createObject(ClickGuiInputAdapter1_16.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (Terminal) createObject(ClickGuiInputAdapter1_20.class, this);
      }

      ProtectedString protectedString22 = DoomsDay.protectedString2;
      BitmapFontInstance bitmapFontInstance = super.moduleManager.bitmapFontInstance;
      this.abstractFontRenderer =
          bitmapFontInstance.createBitmapFontRenderer(
              new FontDescriptor(protectedString22, 0, 10), StringTable.STR_ARIAL);
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(Terminal.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  public void execute2() {
    Terminal terminal2;
    if ((terminal2 = this.append()) != null) {
      terminal2.execute2();
    }
  }

  public Terminal append() {
    return (Terminal) super.append();
  }

  public boolean matchesGuiActionListener(GuiActionListener guiActionListener2) {
    TerminalCommandParser terminalCommandParser;
    (terminalCommandParser =
            new TerminalCommandParser(
                this,
                guiActionListener2.readFloat() / 2.0F,
                guiActionListener2.buildFloat() / 2.0F,
                guiActionListener2))
        .setInt(15);
    terminalCommandParser.setClickGuiTheme(new ClickGuiTheme(0.0F, 0.0F, 0.0F, 0.65F));
    float difference = guiActionListener2.buildFloat() / 2.0F - 32.0F;
    float quotient = guiActionListener2.readFloat() / 2.0F;
    float floatValue = 16.0F;
    HueSaturationPanel hueSaturationPanel;
    (hueSaturationPanel = new HueSaturationPanel(floatValue, quotient, difference, (byte) 0))
        .setInt(15);
    this.settingRowPanel =
        new SettingRowPanel(hueSaturationPanel.getZ2(), hueSaturationPanel.getWidth());
    this.settingRowPanel.setDialogModalOverlay(new DialogModalOverlay(2.0F, 2.0F, 2.0F, 0.0F));
    this.settingRowPanel.setInt(15);
    this.settingRowPanel.refresh();

    for (int index2 = 0; index2 < this.fastArrayList3.getIndex(); index2++) {
      DialogOptionRow dialogOptionRow;
      (dialogOptionRow = new DialogOptionRow(this.settingRowPanel.getPitch(), 0.0F))
          .setAbstractFontRender(this.abstractFontRenderer);
      dialogOptionRow.setProtectedCharSeque(
          (ProtectedCharSequence) this.fastArrayList3.getObject(index2));
      this.settingRowPanel.matchesGuiComponent(dialogOptionRow);
    }

    hueSaturationPanel.matchesGuiComponent(this.settingRowPanel);
    ListItemComponent listItemComponent;
    (listItemComponent =
            new ListItemComponent(
                2.0F,
                0.0F,
                this.abstractFontRenderer.getFloat(StringTable.STR_TERMINAL) + 4.0F,
                16.0F))
        .setAbstractFontRender(this.abstractFontRenderer);
    listItemComponent.setProtectedCharSeque(StringTable.STR_TERMINAL);
    listItemComponent.setAccountStatusHeade(null);
    listItemComponent.setInt(3);
    BindInputField bindInputField;
    (bindInputField =
            new BindInputField(super.keybindSetting, listItemComponent.getZ2(), 2.0F, 70.0F))
        .setClickGuiTheme2(ClickGuiTheme.CLICK_GUI_THEME);
    TerminalBindAction terminalBindAction = new TerminalBindAction(this, bindInputField);
    super.keybindSetting.fastArrayList2.matchesObject(terminalBindAction);
    bindInputField.setAbstractFontRender(this.abstractFontRenderer);
    ProtectedString none;
    if (super.keybindSetting.getKeyNameRegistry() == null) {
      none = StringTable.STR_NONE;
    } else {
      none = super.keybindSetting.getKeyNameRegistry().protectedString2;
    }

    ProtectedStringBuilder builder;
    (builder = new ProtectedStringBuilder())
        .appendProtectedCharSeque(super.keybindSetting.protectedString2);
    builder.appendProtectedCharSeque(StringTable.STR_COLON_SPACE);
    builder.appendProtectedCharSeque(none);
    bindInputField.setProtectedCharSeque(builder);
    bindInputField.setInt(3);
    bindInputField.setClickGuiTheme(new ClickGuiTheme(80, 80, 80, 100));
    ListItemComponent listItemComponent2;
    (listItemComponent2 =
            new ListItemComponent(2.0F, hueSaturationPanel.getWidth() + 16.0F, 18.0F, 16.0F))
        .setAbstractFontRender(this.abstractFontRenderer);
    listItemComponent2.setProtectedCharSeque(StringTable.STR_SYMBOL_F66);
    listItemComponent2.setAccountStatusHeade(null);
    listItemComponent2.setInt(9);
    this.terminal =
        new TextFieldComponent(
            16.0F,
            hueSaturationPanel.getWidth() + 16.0F,
            hueSaturationPanel.getZ2() - 14.0F,
            16.0F);
    this.terminal.setAccountStatusHeade(null);
    this.terminal.setAbstractFontRender(this.abstractFontRenderer);
    this.terminal.setInt(13);
    this.terminal.terminalKeyListener = new TerminalKeyListener(this);
    this.terminal.terminalInputField =
        new TerminalInputField(this, guiActionListener2, hueSaturationPanel);
    listItemComponent2.buttonClickListener =
        new TerminalSubmitAction(this, hueSaturationPanel, listItemComponent, bindInputField);
    terminalCommandParser.matchesGuiComponent(listItemComponent);
    terminalCommandParser.matchesGuiComponent(bindInputField);
    terminalCommandParser.matchesGuiComponent(listItemComponent2);
    terminalCommandParser.matchesGuiComponent(hueSaturationPanel);
    terminalCommandParser.matchesGuiComponent(this.terminal);
    this.guiActionListener.setTextFieldComponent(this.terminal);
    guiActionListener2.setGuiComponent(terminalCommandParser);
    return false;
  }

  public void execute28() {
    this.settingRowPanel.dispatch();
  }

  public void applyCommandSender(CommandSender commandSender, ProtectedCharSequence text) {
    if (super.moduleManager.doomsDay.running) {
      commandSender.setProtectedCharSeque(StringTable.STR_ERROR_DOOMSDAY_WAS_SELF_DESTRUCTED);
    } else {
      try {
        ProtectedCharSequence text2 = text;
        ProtectedString[] texts;
        if (text.getInt() == 0) {
          texts = new ProtectedString[] {new ProtectedString(text)};
        } else {
          int length = 1;
          int intValue = 0;
          byte byteValue = 0;

          for (int index2 = 0; index2 < text2.getInt(); index2++) {
            if (text2.getChar(index2) == '"') {
              intValue = intValue != 0 ? 0 : 1;
            }

            if (intValue == 0) {
              if (text2.getChar(index2) == ' ') {
                if (byteValue == 0) {
                  length++;
                  byteValue = 1;
                }
              } else {
                byteValue = 0;
              }
            }

            if (text2.getChar(index2) == '\\') {
              index2++;
            }
          }

          ProtectedStringBuilder builder = new ProtectedStringBuilder(text2.getInt());
          ProtectedString[] texts2 = new ProtectedString[length];
          intValue = 0;
          byteValue = 0;
          int total = 0;

          for (int index3 = 0; total < text2.getInt(); total++) {
            if (text2.getChar(total) == '"') {
              intValue = intValue != 0 ? 0 : 1;
            }

            if (intValue == 0) {
              if (text2.getChar(total) == ' ') {
                if (byteValue == 0) {
                  texts2[index3++] = builder.getProtectedString();
                  builder.append(0, builder.getInt());
                  byteValue = 1;
                }
                continue;
              }

              byteValue = 0;
            }

            if (text2.getChar(total) == '\\') {
              if (++total < text2.getInt()) {
                if (text2.getChar(total) == '\\') {
                  builder.appendChar('\\');
                } else if (text2.getChar(total) == 't') {
                  builder.appendChar('\t');
                } else if (text2.getChar(total) == 'b') {
                  builder.appendChar('\b');
                } else if (text2.getChar(total) == 'r') {
                  builder.appendChar('\r');
                } else if (text2.getChar(total) == 'n') {
                  builder.appendChar('\n');
                } else if (text2.getChar(total) == 'f') {
                  builder.appendChar('\f');
                } else if (text2.getChar(total) == '"') {
                  builder.appendChar('"');
                } else if (text2.getChar(total) == 'u') {
                  if (total + 4 < text2.getInt()) {
                    ProtectedCharSequence text3 =
                        text2.createProtectedCharSeque(total + 1, total + 5);
                    builder.appendChar((char) NumberParser.createInt(text3, 0, text3.getInt()));
                    total += 4;
                  } else {
                    total = text2.getInt() - 1;
                  }
                }
              }
            } else if (text2.getChar(total) != '"') {
              builder.appendChar(text2.getChar(total));
            }

            if (total >= text2.getInt() - 1) {
              texts2[index3++] = builder.getProtectedString();
              builder.append(0, builder.getInt());
            }
          }

          for (int textIndex = 0; textIndex < texts2.length; textIndex++) {
            if (texts2[textIndex] == null) {
              texts2[textIndex] = ProtectedString.PROTECTED_STRING2;
            }
          }

          texts = texts2;
        }

        Command command;
        if ((command = super.moduleManager.doomsDay.commandManager.getCommand(texts[0])) == null) {
          command = super.moduleManager.doomsDay.commandManager.getCommand(texts[0].append());
        }

        if (command != null
            && command.matchesConstantTimeEquals(super.moduleManager.doomsDay.constantTimeEquals)) {
          if (commandSender != null) {
            command.matchesProtectedCharSeque(text, texts, commandSender);
          } else {
            command.matchesProtectedCharSeque(text, texts, null);
          }

          if (command == super.moduleManager.doomsDay.commandManager.selfDestructCommand) {
            this.setBoolean(false);
            return;
          }
        } else if (commandSender != null) {
          ProtectedStringBuilder builder2;
          (builder2 = new ProtectedStringBuilder(StringTable.STR_UNKNOWN_COMMAND))
              .appendProtectedCharSeque(texts[0]);
          commandSender.setProtectedCharSeque(builder2);
          return;
        }
      } catch (Exception exception) {
        ClientLog.applyThrowable(exception);
      }
    }
  }

  public GuiActionListener getGuiActionListener(ContainerScrollListener containerScrollListener) {
    this.guiActionListener = new ClickGuiRootPanel(containerScrollListener, (byte) 0);
    this.guiActionListener.setGuiActionListenerEntry(super.moduleManager.guiActionListenerEntry);
    this.matchesGuiActionListener(this.guiActionListener);
    return this.guiActionListener;
  }

  @Override
  public void setProtectedCharSeque(ProtectedCharSequence protectedCharSeque) {
    if (this.settingRowPanel == null) {
      this.fastArrayList3.matchesObject(protectedCharSeque);
    } else {
      DialogOptionRow dialogOptionRow;
      (dialogOptionRow = new DialogOptionRow(this.settingRowPanel.getPitch(), 0.0F))
          .setAbstractFontRender(this.abstractFontRenderer);
      dialogOptionRow.setProtectedCharSeque(protectedCharSeque);
      this.settingRowPanel.matchesGuiComponent(dialogOptionRow);
    }
  }

  public boolean isActive9() {
    return false;
  }
}
