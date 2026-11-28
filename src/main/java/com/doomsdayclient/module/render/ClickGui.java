package com.doomsdayclient.module.render;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.gui.click.ClickGuiScreen;
import com.doomsdayclient.gui.component.ContainerScrollListener;
import com.doomsdayclient.gui.component.GuiActionListener;
import com.doomsdayclient.gui.component.ListItemComponent;
import com.doomsdayclient.gui.component.TextFieldComponent;
import com.doomsdayclient.gui.dialog.AuthDialogContainer;
import com.doomsdayclient.gui.dialog.LoginDialog;
import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.json.JsonObject;
import com.doomsdayclient.jvm.DoomsdayResourceUrlHelper;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.render.clickgui.ClickGuiAdapter1_13;
import com.doomsdayclient.module.render.clickgui.ClickGuiAdapter1_14;
import com.doomsdayclient.module.render.clickgui.ClickGuiAdapter1_17;
import com.doomsdayclient.module.render.clickgui.ClickGuiAdapter1_8;
import com.doomsdayclient.module.render.clickgui.ClickGuiSupport;
import com.doomsdayclient.module.render.clickgui.ClickGuiSupportAdapter;
import com.doomsdayclient.module.render.clickgui.ClickGuiSupportHandler;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.ColorSetting;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.setting.KeybindSetting;
import com.doomsdayclient.text.StringTable;

public class ClickGui extends AbstractOverlayModule {
  public static final boolean ENABLED = false;
  public static final int COUNT = 0;
  public static final int SIZE = 1;
  public static final int LENGTH = 2;
  private Object object;
  public final BooleanSetting gUI = this.readBooleanSetting();
  public final ColorSetting colorSetting2 = this.readColorSetting();
  public final ColorSetting colorSetting3 = this.buildColorSetting();
  public final ColorSetting colorSetting4 = this.createColorSetting();
  public final ColorSetting colorSetting5 = this.computeColorSetting();
  public final ColorSetting colorSetting6 = this.getColorSetting2();
  public final ColorSetting colorSetting7 = this.getColorSetting3();
  public final IntSetting intSetting = this.getIntSetting();
  public static final boolean ACTIVE = false;
  public GuiActionListener guiActionListener;
  public ClickGuiSupportAdapter clickGuiSupportAdapter;
  public ClickGuiScreen clickGuiScreen;

  public BooleanSetting readBooleanSetting() {
    return null;
  }

  private ColorSetting readColorSetting() {
    return this.getColorSetting(StringTable.STR_BUTTONCOLOR)
        .append(50, 50, 50, 110)
        .appendProtectedString2(StringTable.STR_BUTTON_COLOR);
  }

  private ColorSetting buildColorSetting() {
    return this.getColorSetting(StringTable.STR_ENABLEDBUTTONCOLOR)
        .append(60, 80, 230, 255)
        .appendProtectedString2(StringTable.STR_ENABLED_BUTTON_COLOR);
  }

  private ColorSetting createColorSetting() {
    return this.getColorSetting(StringTable.STR_PANELCOLOR)
        .append(10, 10, 10, 210)
        .appendProtectedString2(StringTable.STR_PANEL_COLOR);
  }

  private ColorSetting computeColorSetting() {
    return this.getColorSetting(StringTable.STR_CONTEXTCOLOR)
        .append(10, 10, 10, 170)
        .appendProtectedString2(StringTable.STR_CONTEXT_COLOR);
  }

  private ColorSetting getColorSetting2() {
    return this.getColorSetting(StringTable.STR_TITLEBARCOLOR)
        .append(10, 10, 10, 210)
        .appendProtectedString2(StringTable.STR_TITLEBAR_COLOR);
  }

  private ColorSetting getColorSetting3() {
    return this.getColorSetting(StringTable.STR_FONTCOLOR)
        .append(255, 255, 255, 255)
        .appendProtectedString2(StringTable.STR_FONT_COLOR);
  }

  private IntSetting getIntSetting() {
    IntSetting intSetting2;
    (intSetting2 = this.getIntSetting(StringTable.STR_TITLEBARWIDTH)).size = 110;
    intSetting2.length = 130;
    return intSetting2.appendInt(120).withProtectedString(StringTable.STR_TITLEBAR_WIDTH);
  }

  @Override
  public Object getObject() {
    return super.moduleManager;
  }

  @Override
  public BooleanSetting getBooleanSetting() {
    return this.getBooleanSetting(StringTable.STR_VISIBLE)
        .appendBoolean(false)
        .appendByte((byte) 3);
  }

  public ClickGui(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_GUI, (byte) 6);
    super.protectedString2 = StringTable.STR_CLICKGUI;
    super.booleanSetting.applyBoolean(false, null);
  }

  public ClickGui(ClickGui clickGui) {
    super(clickGui);
    super.booleanSetting.applyBoolean(false, null);
  }

  @Override
  public KeybindSetting getKeybindSetting() {
    return super.getKeybindSetting().appendKeyNameRegistry(KeyCode.keyNameRegistry29);
  }

  public static ClickGui getClickGui(ModuleManager moduleManager2) {
    return new ClickGui(moduleManager2);
  }

  public void setObject7(Object object2) {
    if (super.moduleFactory != null) {
      ((ClickGui) super.moduleFactory).setObject7(object2);
    } else {
      this.object = object2;
    }
  }

  public Object computeObject() {
    return super.moduleFactory != null ? ((ClickGui) super.moduleFactory).object : this.object;
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return true;
  }

  @Override
  public float getFloat() {
    return 130.0F;
  }

  @Override
  public float createFloat() {
    return 130.0F;
  }

  @Override
  public ModuleFactory getModuleFactory() {
    ClickGui moduleFactory3 = null;

    try {
      MinecraftVersion minecraftVersion = super.moduleManager.clientState.minecraftVersion;
      if (super.moduleManager.clientState.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        moduleFactory3 = (ClickGui) createObject(ClickGuiAdapter1_8.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        moduleFactory3 = (ClickGui) createObject(ClickGuiAdapter1_13.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        moduleFactory3 = (ClickGui) createObject(ClickGuiAdapter1_14.class, this);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
        moduleFactory3 = (ClickGui) createObject(ClickGuiAdapter1_17.class, this);
      }
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(ClickGui.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return moduleFactory3;
  }

  public final void setClickGuiSupport(ClickGuiSupport clickGuiSupport) {
    ClickGui current = this;
    ClickGui clickGui;
    while ((clickGui = current.append()) == null) {
      if (current.moduleFactory == null) {
        return;
      }

      current = (ClickGui) current.moduleFactory;
    }

    current.updateContainerScrollLis(clickGui, clickGuiSupport);
    clickGui.guiActionListener = current.guiActionListener;
  }

  public void execute2() {
    if (this.clickGuiScreen != null) {
      ClickGuiScreen clickGuiScreen2 = this.clickGuiScreen;
      DoomsdayResourceUrlHelper doomsdayResourceUrlHelper =
          this.clickGuiScreen.moduleManager.doomsDay.doomsdayResourceUrlHelper;
      if (clickGuiScreen2.checkboxComponent != null) {
        clickGuiScreen2.checkboxComponent.setBoolean(doomsdayResourceUrlHelper.running);
      }

      if (clickGuiScreen2.checkboxComponent2 != null) {
        clickGuiScreen2.checkboxComponent2.setBoolean(doomsdayResourceUrlHelper.active);
      }

      if (clickGuiScreen2.checkboxComponent3 != null) {
        clickGuiScreen2.checkboxComponent3.setBoolean(doomsdayResourceUrlHelper.enabled);
      }

      if (clickGuiScreen2.checkboxComponent5 != null) {
        clickGuiScreen2.checkboxComponent5.setBoolean(doomsdayResourceUrlHelper.visible);
      }

      if (clickGuiScreen2.checkboxComponent4 != null) {
        clickGuiScreen2.checkboxComponent4.setBoolean(doomsdayResourceUrlHelper.initialized);
      }

      if (clickGuiScreen2.checkboxComponent6 != null) {
        clickGuiScreen2.checkboxComponent6.setBoolean(doomsdayResourceUrlHelper.loaded);
      }

      if (clickGuiScreen2.checkboxComponent11 != null) {
        clickGuiScreen2.checkboxComponent11.setBoolean(doomsdayResourceUrlHelper.pressed);
      }

      if (clickGuiScreen2.comboBoxComponent != null) {
        clickGuiScreen2.comboBoxComponent.applyInt(doomsdayResourceUrlHelper.index);
      }
    }

    if (this.clickGuiSupportAdapter != null) {
      ;
    }
  }

  @Override
  public void setConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    if (this.clickGuiSupportAdapter != null) {
      ;
    }

    if (this.clickGuiScreen != null) {
      ClickGuiScreen clickGuiScreen2 = this.clickGuiScreen;
      if (this.clickGuiScreen.tooltipComponent != null) {
        clickGuiScreen2.tooltipComponent.getZ2();
        clickGuiScreen2.tooltipComponent2.getZ2();
        clickGuiScreen2.tooltipComponent3.getZ2();
        clickGuiScreen2.tooltipComponent4.setVisible(constantTimeEquals.isActive());
      }
    }
  }

  @Override
  public void execute() {
    if (this.clickGuiSupportAdapter != null) {
      ;
    }

    if (this.clickGuiScreen != null) {
      ClickGuiScreen clickGuiScreen2 = this.clickGuiScreen;
      if (this.clickGuiScreen.moduleManager.minecraftBridge.minecraftClientAccess != null) {
        TextFieldComponent textFieldComponent = clickGuiScreen2.textFieldComponent;
        ListItemComponent listItemComponent4 = clickGuiScreen2.listItemComponent4;
        if (textFieldComponent != null) {
          if (clickGuiScreen2.moduleManager.minecraftBridge.minecraftClientAccess.readObject()
              != null) {
            textFieldComponent.applyBoolean(false);
            listItemComponent4.applyBoolean(false);
          } else {
            textFieldComponent.applyBoolean(true);
            listItemComponent4.applyBoolean(true);
          }
        }
      }
    }

    ClickGui clickGui;
    if ((clickGui = this.append()) != null) {
      clickGui.execute();
    }
  }

  public AuthDialogContainer getAuthDialogContaine() {
    return this.clickGuiScreen != null ? this.clickGuiScreen.getAuthDialogContaine() : null;
  }

  public LoginDialog getLoginDialog() {
    return this.clickGuiScreen != null ? this.clickGuiScreen.getLoginDialog() : null;
  }

  public void execute28() {
    if (this.clickGuiSupportAdapter == null) {
      if (this.clickGuiScreen != null) {
        this.clickGuiScreen.reset2();
      }
    }
  }

  public boolean isActive9() {
    return (!(this.clickGuiSupportAdapter == null) && (this.clickGuiSupportAdapter.isValid()));
  }

  private synchronized void applyContainerScrollLis(
      ContainerScrollListener containerScrollListener, ClickGuiSupport clickGuiSupport) {
    if (this.clickGuiSupportAdapter != null) {
      try {
        if (this.clickGuiSupportAdapter.isActive()) {
          super.moduleManager.execute();
        }
      } finally {
        ;
      }
    }

    this.clickGuiSupportAdapter =
        (ClickGuiSupportAdapter)
            Reflector.createObject(
                ClickGuiSupportHandler.class,
                StringTable.STR_LJAVA_LANG_OBJECT_V,
                super.moduleManager);
    this.guiActionListener = this.clickGuiSupportAdapter.getGuiActionListener();
    if (super.moduleManager.profileManager.readJsonObject() != null) {
      super.moduleManager.profileManager.readJsonObject();
    }
  }

  private final void updateContainerScrollLis(
      ContainerScrollListener containerScrollListener, ClickGuiSupport clickGuiSupport) {
    super.moduleManager.execute();
    this.clickGuiScreen = new ClickGuiScreen(super.moduleManager);
    this.clickGuiScreen.getClickGuiRootPanel(containerScrollListener);
    this.guiActionListener = this.clickGuiScreen.clickGuiRootPanel;
  }

  public void setJsonObject(JsonObject jsonObject) {
    if (this.clickGuiSupportAdapter != null) {
      if (jsonObject.appendProtectedString(StringTable.STR_PREFERENCES) != null) {
        ClickGuiSupport clickGuiSupport = this.clickGuiSupportAdapter.getClickGuiSupport();
        this.setClickGuiSupport(clickGuiSupport);
      }
    } else if (this.clickGuiScreen != null) {
      this.clickGuiScreen.setJsonObject(jsonObject);
    }
  }

  public JsonObject getJsonObject() {
    if (this.clickGuiSupportAdapter != null) {
      return this.clickGuiSupportAdapter.getJsonObject();
    } else {
      return this.clickGuiScreen != null ? this.clickGuiScreen.getJsonObject() : null;
    }
  }

  public ClickGui append() {
    return (ClickGui) super.append();
  }
}
