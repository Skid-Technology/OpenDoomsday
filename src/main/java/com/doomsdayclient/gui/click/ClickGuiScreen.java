package com.doomsdayclient.gui.click;

import com.doomsdayclient.ClientConfig;
import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.gui.component.AccountStatusHeader;
import com.doomsdayclient.gui.component.BindInputField;
import com.doomsdayclient.gui.component.CategoryHeaderLabel;
import com.doomsdayclient.gui.component.CheckableToggleRow;
import com.doomsdayclient.gui.component.CheckboxComponent;
import com.doomsdayclient.gui.component.ClickGuiRootPanel;
import com.doomsdayclient.gui.component.ColorPickerDialogComponent;
import com.doomsdayclient.gui.component.ColorSwatchButton;
import com.doomsdayclient.gui.component.ComboBoxComponent;
import com.doomsdayclient.gui.component.ComboDropdownList;
import com.doomsdayclient.gui.component.ComboOptionItem;
import com.doomsdayclient.gui.component.ConfigTagContainer;
import com.doomsdayclient.gui.component.ContainerScrollListener;
import com.doomsdayclient.gui.component.DialogModalOverlay;
import com.doomsdayclient.gui.component.ExpandableModulePanel;
import com.doomsdayclient.gui.component.FlexPanelContainer;
import com.doomsdayclient.gui.component.FlowContainerComponent;
import com.doomsdayclient.gui.component.GuiComponent;
import com.doomsdayclient.gui.component.GuiContainer;
import com.doomsdayclient.gui.component.HueSaturationPanel;
import com.doomsdayclient.gui.component.IconToggleButton;
import com.doomsdayclient.gui.component.ImageButtonComponent;
import com.doomsdayclient.gui.component.KeybindChipComponent;
import com.doomsdayclient.gui.component.ListItemComponent;
import com.doomsdayclient.gui.component.ModuleHeaderLabel;
import com.doomsdayclient.gui.component.ModuleToggleCard;
import com.doomsdayclient.gui.component.NumberSliderComponent;
import com.doomsdayclient.gui.component.OptionLabelItem;
import com.doomsdayclient.gui.component.ScrollableListContainer;
import com.doomsdayclient.gui.component.SettingDescriptionLabel;
import com.doomsdayclient.gui.component.SettingRowPanel;
import com.doomsdayclient.gui.component.SettingSubtitleLabel;
import com.doomsdayclient.gui.component.SettingTitleLabel;
import com.doomsdayclient.gui.component.SettingsColumnContainer;
import com.doomsdayclient.gui.component.SliderTrackComponent;
import com.doomsdayclient.gui.component.TextFieldComponent;
import com.doomsdayclient.gui.component.TooltipComponent;
import com.doomsdayclient.gui.component.picker.BlockIconButton;
import com.doomsdayclient.gui.component.picker.BlockPickerComponent;
import com.doomsdayclient.gui.component.picker.ItemPickerComponent;
import com.doomsdayclient.gui.dialog.AuthDialogContainer;
import com.doomsdayclient.gui.dialog.ConfigBrowserDialog;
import com.doomsdayclient.gui.dialog.ConfirmRegistrationDialog;
import com.doomsdayclient.gui.dialog.DialogItemClickAction;
import com.doomsdayclient.gui.dialog.DialogRowSelectAction;
import com.doomsdayclient.gui.dialog.DialogRowToggleAction;
import com.doomsdayclient.gui.dialog.LoginDialog;
import com.doomsdayclient.gui.dialog.RegisterDialog;
import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.json.JsonArray;
import com.doomsdayclient.json.JsonObject;
import com.doomsdayclient.jvm.DoomsdayResourceUrlHelper;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.block.BlockPropertyInfo;
import com.doomsdayclient.mc.block.BlockSelectionGroup;
import com.doomsdayclient.mc.item.ItemSelectionFilter;
import com.doomsdayclient.mc.item.ItemSelectionGroup;
import com.doomsdayclient.mc.window.ScaledResolutionAccess;
import com.doomsdayclient.module.ModuleCategory;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.ProfileDescriptor;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.platform.mod.ModHiderRegistry;
import com.doomsdayclient.render.font.BitmapFontInstance;
import com.doomsdayclient.render.font.BitmapFontRenderer;
import com.doomsdayclient.render.font.FontDescriptor;
import com.doomsdayclient.setting.ArgbColorSetting;
import com.doomsdayclient.setting.BindSetting;
import com.doomsdayclient.setting.BlockListSetting;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.ChatColorSetting;
import com.doomsdayclient.setting.ColorOpacitySetting;
import com.doomsdayclient.setting.ColorPickerSetting;
import com.doomsdayclient.setting.ColorSetting;
import com.doomsdayclient.setting.DoubleSetting;
import com.doomsdayclient.setting.EmptySetting;
import com.doomsdayclient.setting.FloatSetting;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.setting.ItemFilterSetting;
import com.doomsdayclient.setting.KeybindListSetting;
import com.doomsdayclient.setting.KeybindSetting;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.setting.MultiSelectSetting;
import com.doomsdayclient.setting.PrecisionFloatSetting;
import com.doomsdayclient.setting.RangeIntSetting;
import com.doomsdayclient.setting.Setting;
import com.doomsdayclient.setting.SettingOption;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.CollectionPredicate;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.collections.FastHashMap;
import com.doomsdayclient.util.math.MathHelper;
import java.util.Iterator;

public class ClickGuiScreen {
  public volatile ClickGuiRootPanel clickGuiRootPanel;
  public final ModuleManager moduleManager;
  public FastHashMap fastHashMap = new FastHashMap();
  private FastHashMap fastHashMap2 = new FastHashMap();
  private SettingsColumnContainer settingsColumnContainer;
  public ClickGuiTheme clickGuiTheme = new ClickGuiTheme(10, 10, 10, 210);
  public ClickGuiTheme clickGuiTheme2 = new ClickGuiTheme(10, 10, 10, 210);
  public ClickGuiTheme clickGuiTheme3 = new ClickGuiTheme(10, 10, 10, 170);
  public ClickGuiTheme clickGuiTheme4 = new ClickGuiTheme(60, 80, 230, 255);
  private ClickGuiTheme clickGuiTheme5 = this.clickGuiTheme4;
  public ClickGuiTheme clickGuiTheme6 = new ClickGuiTheme(50, 50, 50, 110);
  public ClickGuiTheme clickGuiTheme7 = new ClickGuiTheme(1.0F, 1.0F, 1.0F, 1.0F);
  private DialogModalOverlay dialogModalOverlay = new DialogModalOverlay(2.0F, 0.0F, 0.0F, 0.0F);
  private DialogModalOverlay dialogModalOverlay2 = new DialogModalOverlay(2.0F, 2.0F, 0.0F, 2.0F);
  private BitmapFontRenderer bitmapFontRenderer;
  public BitmapFontRenderer bitmapFontRenderer2;
  public BitmapFontRenderer bitmapFontRenderer3;
  private BitmapFontRenderer bitmapFontRenderer4;
  public ScrollableListContainer scrollableListContainer;
  public FlexPanelContainer flexPanelContainer;
  private int index = 120;
  private int count = 110;
  private int size = 16;
  public float x;
  public CheckboxComponent checkboxComponent;
  public CheckboxComponent checkboxComponent2;
  public CheckboxComponent checkboxComponent3;
  public CheckboxComponent checkboxComponent4;
  public CheckboxComponent checkboxComponent5;
  public CheckboxComponent checkboxComponent6;
  public CheckboxComponent checkboxComponent7;
  public CheckboxComponent checkboxComponent8;
  public CheckboxComponent checkboxComponent9;
  public CheckboxComponent checkboxComponent10;
  public CheckboxComponent checkboxComponent11;
  private KeybindChipComponent keybindChipComponent;
  public ComboBoxComponent comboBoxComponent;
  public SettingRowPanel settingRowPanel;
  public HueSaturationPanel hueSaturationPanel;
  public FlexPanelContainer flexPanelContainer2;
  public FastHashMap fastHashMap3 = new FastHashMap();
  public SliderTrackComponent sliderTrackComponent;
  private ListItemComponent listItemComponent;
  private ListItemComponent listItemComponent2;
  private ListItemComponent listItemComponent3;
  public TextFieldComponent textFieldComponent;
  public ListItemComponent listItemComponent4;
  private ConfirmRegistrationDialog confirmRegistrationDialog;
  private RegisterDialog registerDialog;
  private AuthDialogContainer authDialogContainer;
  private LoginDialog loginDialog;
  public TooltipComponent tooltipComponent;
  public TooltipComponent tooltipComponent2;
  public TooltipComponent tooltipComponent3;
  public TooltipComponent tooltipComponent4;
  public FlexPanelContainer flexPanelContainer3;
  public FlexPanelContainer flexPanelContainer4;
  private FlexPanelContainer flexPanelContainer5;
  private FlexPanelContainer flexPanelContainer6;
  public ConfigTagContainer configTagContainer;
  public FastArrayList fastArrayList = new FastArrayList(120);
  private JsonObject jsonObject;

  public ClickGuiScreen(ModuleManager moduleManager2) {
    this.moduleManager = moduleManager2;
    BitmapFontInstance bitmapFontInstance = moduleManager2.bitmapFontInstance;
    if (moduleManager2.doomsDay.x != 1) {
      ProtectedString protectedString2 = DoomsDay.protectedString2;
      this.bitmapFontRenderer =
          bitmapFontInstance.createBitmapFontRenderer(
              new FontDescriptor(protectedString2, 0, 15), StringTable.STR_ARIAL);
      this.bitmapFontRenderer2 =
          bitmapFontInstance.createBitmapFontRenderer(
              new FontDescriptor(protectedString2, 0, 11), StringTable.STR_ARIAL);
      this.bitmapFontRenderer3 =
          bitmapFontInstance.createBitmapFontRenderer(
              new FontDescriptor(protectedString2, 0, 10), StringTable.STR_ARIAL);
      this.bitmapFontRenderer4 = this.bitmapFontRenderer3;
      this.bitmapFontRenderer4 = this.bitmapFontRenderer3;
    }
  }

  public final FlexPanelContainer getFlexPanelContainer(ProtectedString text) {
    ProfileDescriptor profileDescriptor =
        this.moduleManager.profileManager.getProfileDescriptor(text);
    FlexPanelContainer flexPanelContainer7;
    (flexPanelContainer7 = new FlexPanelContainer()).setProgress(180.0F);
    flexPanelContainer7.setFactor(230.0F);
    flexPanelContainer7.setMaxValue(0.75F);
    flexPanelContainer7.setLineWidth(0.75F);
    flexPanelContainer7.reset5();
    flexPanelContainer7.setDialogModalOverlay(new DialogModalOverlay(2.0F));
    flexPanelContainer7.applyFloat2(230.0F, 180.0F);
    flexPanelContainer7.setClickGuiTheme(this.clickGuiTheme3);
    ListItemComponent listItemComponent5;
    (listItemComponent5 = new ListItemComponent()).setFloat4(226.0F);
    listItemComponent5.setFloat2(16.0F);
    listItemComponent5.dispatch(0.0F, 160.0F);
    listItemComponent5.setProtectedCharSeque(StringTable.STR_SAVE);
    listItemComponent5.reset5();
    listItemComponent5.applyInt(1);
    listItemComponent5.setInt(13);
    listItemComponent5.setAbstractFontRender(this.bitmapFontRenderer3);
    listItemComponent5.applyClickGuiTheme(this.clickGuiTheme7);
    listItemComponent5.setClickGuiTheme(ClickGuiTheme.CLICK_GUI_THEME9);
    listItemComponent5.setClickGuiTheme2(ClickGuiTheme.CLICK_GUI_THEME5);
    ListItemComponent listItemComponent6;
    (listItemComponent6 = new ListItemComponent(0.0F, 0.0F, 226.0F, 16.0F))
        .setAbstractFontRender(this.bitmapFontRenderer3);
    listItemComponent6.applyClickGuiTheme(this.clickGuiTheme7);
    if (profileDescriptor != null) {
      listItemComponent6.setProtectedCharSeque(StringTable.STR_EDIT_CONFIG);
    } else {
      listItemComponent6.setProtectedCharSeque(StringTable.STR_CREATE_CONFIG_OF_CURRENT_CONFIGURA);
    }

    listItemComponent6.applyInt(1);
    listItemComponent6.setInt(7);
    flexPanelContainer7.matchesGuiComponent(listItemComponent6);
    flexPanelContainer7.matchesGuiComponent(listItemComponent5);
    float sum = this.bitmapFontRenderer3.getFloat(StringTable.STR_SAVE_MODULES) + 6.0F;
    ListItemComponent listItemComponent7;
    (listItemComponent7 = new ListItemComponent()).setFloat4(sum);
    listItemComponent7.setFloat2(16.0F);
    listItemComponent7.dispatch(0.0F, 16.0F);
    listItemComponent7.setProtectedCharSeque(StringTable.STR_CONFIG_NAME);
    listItemComponent7.setAbstractFontRender(this.bitmapFontRenderer3);
    listItemComponent7.applyClickGuiTheme(this.clickGuiTheme7);
    flexPanelContainer7.matchesGuiComponent(listItemComponent7);
    TextFieldComponent textFieldComponent2;
    (textFieldComponent2 = new TextFieldComponent(sum, 16.0F, 226.0F - sum, 16.0F))
        .setAbstractFontRender(this.bitmapFontRenderer3);
    textFieldComponent2.applyClickGuiTheme(this.clickGuiTheme7);
    textFieldComponent2.setInt(7);
    textFieldComponent2.applyInt(64);
    if (profileDescriptor != null) {
      textFieldComponent2.applyProtectedCharSeque(profileDescriptor.protectedString);
    }

    flexPanelContainer7.matchesGuiComponent(textFieldComponent2);
    (listItemComponent7 = new ListItemComponent(0.0F, 34.0F, 226.0F, 16.0F))
        .setAbstractFontRender(this.bitmapFontRenderer3);
    listItemComponent7.applyClickGuiTheme(this.clickGuiTheme7);
    listItemComponent7.setProtectedCharSeque(StringTable.STR_LOAD_WHEN_JOIN_TO_SERVERS);
    listItemComponent7.applyInt(1);
    listItemComponent7.setInt(7);
    flexPanelContainer7.matchesGuiComponent(listItemComponent7);
    float floatValue = 108.0F;
    float floatValue2 = 226.0F;
    float floatValue3 = 50.0F;
    HueSaturationPanel hueSaturationPanel2;
    (hueSaturationPanel2 = new HueSaturationPanel(floatValue3, floatValue2, floatValue, (byte) 0))
        .setInt(15);
    SettingRowPanel settingRowPanel2;
    (settingRowPanel2 =
            new SettingRowPanel(hueSaturationPanel2.getZ2() - 4.0F, hueSaturationPanel2.getWidth()))
        .setFloat9(1.0F);
    settingRowPanel2.refresh();
    settingRowPanel2.setInt(15);
    this.x = 0.0F;
    if (profileDescriptor != null && profileDescriptor.protectedStrings != null) {
      for (int protectedStringIndex = 0;
          protectedStringIndex < profileDescriptor.protectedStrings.length;
          protectedStringIndex++) {
        this.applyProtectedString(
            profileDescriptor.protectedStrings[protectedStringIndex],
            226.0F,
            settingRowPanel2,
            hueSaturationPanel2,
            226.0F);
        this.x += 15.0F;
      }
    }

    this.applyProtectedString(null, 226.0F, settingRowPanel2, hueSaturationPanel2, 226.0F);
    this.x += 15.0F;
    hueSaturationPanel2.matchesGuiComponent(settingRowPanel2);
    flexPanelContainer7.matchesGuiComponent(hueSaturationPanel2);
    listItemComponent5.buttonClickListener =
        new ProfileDescriptorConfigNameIsEmptyAction(
            this, textFieldComponent2, profileDescriptor, settingRowPanel2);
    return flexPanelContainer7;
  }

  void applyProtectedString(
      ProtectedString text,
      float floatValue,
      SettingRowPanel settingRowPanel2,
      HueSaturationPanel hueSaturationPanel2,
      float floatValue2) {
    FlexPanelContainer flexPanelContainer7 =
        new FlexPanelContainer(0.0F, this.x, floatValue - 4.0F, 15.0F);
    TextFieldComponent textFieldComponent2;
    (textFieldComponent2 = new TextFieldComponent(0.0F, 0.0F, floatValue - 18.0F - 4.0F, 15.0F))
        .setAbstractFontRender(this.bitmapFontRenderer3);
    textFieldComponent2.applyClickGuiTheme(this.clickGuiTheme7);
    if (text != null) {
      textFieldComponent2.applyProtectedCharSeque(text);
    }

    textFieldComponent2.setInt(7);
    flexPanelContainer7.matchesGuiComponent(textFieldComponent2);
    ImageButtonComponent imageButtonComponent =
        new ImageButtonComponent(floatValue - 16.0F - 4.0F, 0.0F, 16.0F, 15.0F);
    if (text != null) {
      imageButtonComponent.index18 = 1;
    } else {
      imageButtonComponent.index18 = 0;
    }

    imageButtonComponent.applyClickGuiTheme(this.clickGuiTheme7);
    imageButtonComponent.setInt(6);
    imageButtonComponent.setRunning(true);
    imageButtonComponent.setClickGuiTheme2(new ClickGuiTheme(1.0F, 1.0F, 1.0F, 0.2F));
    imageButtonComponent.buttonClickListener =
        new ClickGuiButtonClickActionDelegate(
            this,
            imageButtonComponent,
            hueSaturationPanel2,
            floatValue2,
            settingRowPanel2,
            flexPanelContainer7);
    flexPanelContainer7.matchesGuiComponent(imageButtonComponent);
    settingRowPanel2.matchesGuiComponent(flexPanelContainer7);
  }

  private ConfigBrowserDialog createConfigBrowserDialo(ProtectedString text, float floatValue) {
    ConfigBrowserDialog configBrowserDialo;
    (configBrowserDialo =
            new ConfigBrowserDialog(text, this.clickGuiRootPanel, this.moduleManager, floatValue))
        .setInt(7);
    return configBrowserDialo;
  }

  private synchronized void execute() {
    this.settingRowPanel.dispatch();
    float quotient = (this.hueSaturationPanel.getZ2() - 20.0F) / 2.0F;

    for (CollectionPredicate collectionPredicate :
        this.moduleManager.friendManager.caseInsensitiveMap) {
      this.applyFloat(
          this.hueSaturationPanel.getZ2(),
          quotient,
          this.hueSaturationPanel,
          this.settingRowPanel,
          (ProtectedString) collectionPredicate.object,
          (ProtectedString) collectionPredicate.object2);
    }
  }

  public final void applyFloat(
      float floatValue,
      float floatValue2,
      HueSaturationPanel hueSaturationPanel2,
      SettingRowPanel settingRowPanel2,
      ProtectedString text,
      ProtectedString text2) {
    FlexPanelContainer flexPanelContainer7 = new FlexPanelContainer(0.0F, 0.0F, floatValue, 15.0F);
    TextFieldComponent textFieldComponent2;
    (textFieldComponent2 = new TextFieldComponent(0.0F, 0.0F, floatValue2, 15.0F))
        .setAbstractFontRender(this.bitmapFontRenderer3);
    if (text != null) {
      textFieldComponent2.applyProtectedCharSeque(text);
    }

    textFieldComponent2.setInt(9);
    flexPanelContainer7.matchesGuiComponent(textFieldComponent2);
    TextFieldComponent textFieldComponent3 =
        new TextFieldComponent(
            floatValue2 + 2.0F,
            0.0F,
            floatValue2
                - (hueSaturationPanel2.getHueSpectrumBar().hasActive()
                    ? hueSaturationPanel2.getHueSpectrumBar().getZ2()
                    : 0.0F),
            15.0F);
    ImageButtonComponent imageButtonComponent;
    (imageButtonComponent =
            new ImageButtonComponent(
                textFieldComponent3.getX() + textFieldComponent3.getZ2() + 2.0F,
                0.0F,
                16.0F,
                15.0F))
        .applyClickGuiTheme(this.clickGuiTheme7);
    textFieldComponent3.setAbstractFontRender(this.bitmapFontRenderer3);
    if (text2 != null) {
      textFieldComponent3.applyProtectedCharSeque(text2);
    }

    ClickGuiScreenActionSupplier clickGuiScreenActionSupplier =
        new ClickGuiScreenActionSupplier(
            flexPanelContainer7,
            textFieldComponent2,
            textFieldComponent3,
            imageButtonComponent,
            text,
            text2);
    textFieldComponent3.setInt(13);
    ClickGuiScreenActionResolver colorHexInputActionEntryAd =
        new ClickGuiScreenActionResolver(
            this,
            textFieldComponent3,
            clickGuiScreenActionSupplier,
            textFieldComponent2,
            imageButtonComponent);
    textFieldComponent3.colorHexInputActionEntryAd = colorHexInputActionEntryAd;
    textFieldComponent2.colorHexInputActionEntryAd = textFieldComponent3.colorHexInputActionEntryAd;
    flexPanelContainer7.matchesGuiComponent(textFieldComponent3);
    imageButtonComponent.index18 = 1;
    imageButtonComponent.setAbstractFontRender(this.bitmapFontRenderer3);
    imageButtonComponent.applyClickGuiTheme(this.clickGuiTheme7);
    imageButtonComponent.setInt(12);
    imageButtonComponent.setRunning(true);
    imageButtonComponent.setClickGuiTheme2(new ClickGuiTheme(1.0F, 1.0F, 1.0F, 0.2F));
    imageButtonComponent.buttonClickListener =
        new FriendButtonClickAction(
            this,
            imageButtonComponent,
            clickGuiScreenActionSupplier,
            textFieldComponent2,
            textFieldComponent3);
    flexPanelContainer7.matchesGuiComponent(imageButtonComponent);
    settingRowPanel2.matchesGuiComponent(flexPanelContainer7);
    this.fastHashMap3.createObject(text, clickGuiScreenActionSupplier);
  }

  public final ConfirmRegistrationDialog createConfirmRegistratio(
      RegisterDialog registerDialog2, ProtectedString text) {
    if (this.confirmRegistrationDialog != null) {
      return this.confirmRegistrationDialog;
    } else {
      ConfirmRegistrationDialog confirmRegistrationDialog2 =
          new ConfirmRegistrationDialog(
              this.clickGuiRootPanel.readFloat() / 2.0F - 280.0F / 2.0F,
              this.clickGuiRootPanel.buildFloat() / 2.0F - 200.0F / 2.0F,
              this.moduleManager,
              text,
              registerDialog2);
      this.confirmRegistrationDialog = confirmRegistrationDialog2;
      ConfirmRegistrationDialog confirmRegistrationDialog3 = this.confirmRegistrationDialog;
      float z2 = confirmRegistrationDialog3.getZ2();
      float width = confirmRegistrationDialog3.getWidth();
      confirmRegistrationDialog3.dispatch(
          this.clickGuiRootPanel.readFloat() / 2.0F - z2 / 2.0F,
          this.clickGuiRootPanel.buildFloat() / 2.0F - width / 2.0F);
      this.clickGuiRootPanel.setGuiComponent(confirmRegistrationDialog3);
      if (this.configTagContainer != null) {
        this.configTagContainer.applyBoolean(false);
      }

      if (this.flexPanelContainer3 != null) {
        this.flexPanelContainer3.applyBoolean(false);
      }

      return confirmRegistrationDialog2;
    }
  }

  public final void setRegisterDialog(RegisterDialog registerDialog2) {
    this.registerDialog = registerDialog2;
    float z2 = registerDialog2.getZ2();
    float width = registerDialog2.getWidth();
    registerDialog2.dispatch(
        this.clickGuiRootPanel.readFloat() / 2.0F - z2 / 2.0F,
        this.clickGuiRootPanel.buildFloat() / 2.0F - width / 2.0F);
    this.clickGuiRootPanel.setGuiComponent(registerDialog2);
    if (this.configTagContainer != null) {
      this.configTagContainer.applyBoolean(false);
    }

    if (this.flexPanelContainer3 != null) {
      this.flexPanelContainer3.applyBoolean(false);
    }
  }

  public final RegisterDialog getRegisterDialog() {
    if (this.registerDialog != null) {
      return this.registerDialog;
    } else {
      RegisterDialog registerDialog2 =
          new RegisterDialog(
              this.clickGuiRootPanel.readFloat() / 2.0F - 140.0F,
              this.clickGuiRootPanel.buildFloat() / 2.0F - 100.0F,
              this.moduleManager);
      this.registerDialog = registerDialog2;
      this.setRegisterDialog(this.registerDialog);
      return registerDialog2;
    }
  }

  private void setAuthDialogContaine(AuthDialogContainer authDialogContaine) {
    float z2 = authDialogContaine.getZ2();
    float width = authDialogContaine.getWidth();
    authDialogContaine.dispatch(
        this.clickGuiRootPanel.readFloat() / 2.0F - z2 / 2.0F,
        this.clickGuiRootPanel.buildFloat() / 2.0F - width / 2.0F);
    this.clickGuiRootPanel.setGuiComponent(authDialogContaine);
    if (this.configTagContainer != null) {
      this.configTagContainer.applyBoolean(false);
    }

    if (this.flexPanelContainer3 != null) {
      this.flexPanelContainer3.applyBoolean(false);
    }
  }

  public final AuthDialogContainer getAuthDialogContaine() {
    if (this.authDialogContainer != null) {
      return this.authDialogContainer;
    } else if (this.clickGuiRootPanel == null) {
      return null;
    } else {
      AuthDialogContainer authDialogContainer2 =
          new AuthDialogContainer(
              this.clickGuiRootPanel.readFloat() / 2.0F - 140.0F,
              this.clickGuiRootPanel.buildFloat() / 2.0F - 100.0F,
              this.moduleManager);
      this.authDialogContainer = authDialogContainer2;
      this.setAuthDialogContaine(this.authDialogContainer);
      return authDialogContainer2;
    }
  }

  private void setLoginDialog(LoginDialog loginDialog2) {
    float z2 = loginDialog2.getZ2();
    float width = loginDialog2.getWidth();
    loginDialog2.dispatch(
        this.clickGuiRootPanel.readFloat() / 2.0F - z2 / 2.0F,
        this.clickGuiRootPanel.buildFloat() / 2.0F - width / 2.0F);
    this.clickGuiRootPanel.setGuiComponent(loginDialog2);
    this.clickGuiRootPanel.onGuiComponent(loginDialog2.textFieldComponent);
    if (this.configTagContainer != null) {
      this.configTagContainer.applyBoolean(false);
    }

    if (this.flexPanelContainer3 != null) {
      this.flexPanelContainer3.applyBoolean(false);
    }
  }

  public final LoginDialog getLoginDialog() {
    if (this.loginDialog != null) {
      return this.loginDialog;
    } else {
      LoginDialog loginDialog2 =
          new LoginDialog(
              this.clickGuiRootPanel.readFloat() / 2.0F - 140.0F,
              this.clickGuiRootPanel.buildFloat() / 2.0F - 100.0F,
              this.moduleManager);
      this.loginDialog = loginDialog2;
      this.setLoginDialog(this.loginDialog);
      return loginDialog2;
    }
  }

  public final void update() {
    if (this.confirmRegistrationDialog != null) {
      this.clickGuiRootPanel.applyGuiComponent(this.confirmRegistrationDialog);
      this.confirmRegistrationDialog = null;
    }
  }

  public final RegisterDialog readRegisterDialog() {
    if (this.registerDialog != null) {
      RegisterDialog registerDialog2 = this.registerDialog;
      this.clickGuiRootPanel.applyGuiComponent(this.registerDialog);
      this.registerDialog = null;
      return registerDialog2;
    } else {
      return null;
    }
  }

  public final void refresh() {
    if (this.authDialogContainer != null) {
      this.clickGuiRootPanel.applyGuiComponent(this.authDialogContainer);
      this.authDialogContainer = null;
    }
  }

  public final void clearState() {
    if (this.loginDialog != null) {
      this.clickGuiRootPanel.applyGuiComponent(this.loginDialog);
      this.loginDialog = null;
    }
  }

  public final void reset2() {
    for (CollectionPredicate collectionPredicate : this.fastHashMap) {
      this.flexPanelContainer3.containsGuiComponent(
          ((ClickGuiScreenActionConsumer) collectionPredicate.object2).settingsColumnContainer);
    }

    this.fastHashMap.execute();
    byte total = 20;

    for (int index2 = 0; index2 < 8; index2++) {
      ProtectedString text = ModuleCategory.getProtectedString(index2);
      ExpandableModulePanel expandableModulePanel;
      (expandableModulePanel = new ExpandableModulePanel(total, this.index))
          .setClickGuiTheme(this.clickGuiTheme);
      expandableModulePanel.setAbstractFontRender(this.bitmapFontRenderer);
      expandableModulePanel.setClickGuiTheme2(this.clickGuiTheme7);
      expandableModulePanel.setProtectedString(text);
      int total2 = 0;

      for (int index3 = 0; index3 < this.moduleManager.fastArrayList.getIndex(); index3++) {
        ModuleFactory moduleFactory;
        if ((moduleFactory = (ModuleFactory) this.moduleManager.fastArrayList.getObject(index3))
                    .kind
                == index2
            && moduleFactory.matchesConstantTimeEquals(
                this.moduleManager.doomsDay.constantTimeEquals)) {
          total2 += this.size;
        }
      }

      if (total2 != 0) {
        SettingsColumnContainer settingsColumnContainer2;
        (settingsColumnContainer2 =
                new SettingsColumnContainer(
                    20 + (this.index - this.count) / 2, total + 20, this.count, total2 + 2))
            .setClickGuiTheme(this.clickGuiTheme2);
        settingsColumnContainer2.setExpandableModulePa(expandableModulePanel);
        settingsColumnContainer2.applyBoolean(false);
        settingsColumnContainer2.setAccountStatusHeade(
            new AccountStatusHeader(0.0F, 0.0F, 2.0F, ClickGuiTheme.CLICK_GUI_THEME4));
        settingsColumnContainer2.setFloat8(this.size);
        NumberSliderComponent numberSliderComponent;
        (numberSliderComponent = new NumberSliderComponent(this.count, total2)).setInt(15);
        numberSliderComponent.refresh();
        total2 = 0;

        for (int index4 = 0; index4 < this.moduleManager.fastArrayList.getIndex(); index4++) {
          ModuleFactory moduleFactory2;
          if ((moduleFactory2 = (ModuleFactory) this.moduleManager.fastArrayList.getObject(index4))
                      .kind
                  == index2
              && moduleFactory2.matchesConstantTimeEquals(
                  this.moduleManager.doomsDay.constantTimeEquals)) {
            ClickGuiScreenActionBridge clickGuiScreenActionBridge =
                new ClickGuiScreenActionBridge(
                    this, moduleFactory2, total2, this.count, this.size, numberSliderComponent);
            if (moduleFactory2.protectedString3 != null) {
              clickGuiScreenActionBridge.protectedString = moduleFactory2.protectedString3;
            }

            clickGuiScreenActionBridge.applyClickGuiTheme(this.clickGuiTheme4);
            clickGuiScreenActionBridge.setClickGuiTheme(this.clickGuiTheme6);
            clickGuiScreenActionBridge.setInt(7);
            (new AccountStatusHeader()).clickGuiTheme = ClickGuiTheme.CLICK_GUI_THEME4;
            clickGuiScreenActionBridge.setAbstractFontRender(this.bitmapFontRenderer2);
            clickGuiScreenActionBridge.setClickGuiTheme5(this.clickGuiTheme7);
            numberSliderComponent.matchesGuiComponent(clickGuiScreenActionBridge);
            ScrollableListContainer scrollableListCont =
                this.createScrollableListCont(moduleFactory2, clickGuiScreenActionBridge, 0);
            clickGuiScreenActionBridge.setScrollableListCont(null);
            clickGuiScreenActionBridge.dispatch();
            clickGuiScreenActionBridge.setScrollableListCont(scrollableListCont);
            clickGuiScreenActionBridge.matchesGuiComponent(scrollableListCont);
            total2 += this.size;
          }
        }

        numberSliderComponent.clickGuiScreenActionListen =
            new ClickGuiScreenActionFactory(this, settingsColumnContainer2);
        settingsColumnContainer2.setFloat6(numberSliderComponent.getRed() + 2.0F);
        float count2 = this.count;
        float difference = settingsColumnContainer2.getWidth() - 2.0F;
        float floatValue = 0.0F;
        HueSaturationPanel hueSaturationPanel2;
        (hueSaturationPanel2 = new HueSaturationPanel(floatValue, count2, difference, (byte) 0))
                .getHueSpectrumBar()
                .guiComponentEntry =
            new ClickGuiScreenActionProxy(this, numberSliderComponent);
        hueSaturationPanel2.setInt(15);
        hueSaturationPanel2.matchesGuiComponent(numberSliderComponent);
        settingsColumnContainer2.matchesGuiComponent(hueSaturationPanel2);
        numberSliderComponent.setByte((byte) 1);
        this.fastHashMap.createObject(
            text,
            new ClickGuiScreenActionConsumer(
                settingsColumnContainer2,
                hueSaturationPanel2,
                numberSliderComponent,
                expandableModulePanel));
        this.flexPanelContainer3.matchesGuiComponent(settingsColumnContainer2);
        total += 30;
      }
    }

    ClickGuiRootPanel clickGuiRootPanel2 = this.clickGuiRootPanel;
    ClickGuiScreen clickGuiScreen = this;
    ExpandableModulePanel expandableModulePanel2;
    (expandableModulePanel2 = new ExpandableModulePanel(total, this.index))
        .setClickGuiTheme(this.clickGuiTheme);
    expandableModulePanel2.setAbstractFontRender(this.bitmapFontRenderer);
    expandableModulePanel2.setClickGuiTheme2(this.clickGuiTheme7);
    expandableModulePanel2.setProtectedString(StringTable.STR_SEARCH);
    SettingsColumnContainer settingsColumnContainer3;
    (settingsColumnContainer3 =
            new SettingsColumnContainer(
                20 + (this.index - this.count) / 2, total + 20, this.count, 12 * this.size))
        .setClickGuiTheme(this.clickGuiTheme2);
    settingsColumnContainer3.setExpandableModulePa(expandableModulePanel2);
    settingsColumnContainer3.applyBoolean(false);
    settingsColumnContainer3.setAccountStatusHeade(
        new AccountStatusHeader(0.0F, 0.0F, 2.0F, ClickGuiTheme.CLICK_GUI_THEME4));
    settingsColumnContainer3.setFloat8(this.size << 1);
    TextFieldComponent textFieldComponent2;
    (textFieldComponent2 = new TextFieldComponent(0.0F, 0.0F, this.count, 16.0F))
        .setAbstractFontRender(this.bitmapFontRenderer2);
    textFieldComponent2.applyClickGuiTheme(this.clickGuiTheme7);
    textFieldComponent2.setInt(7);
    NumberSliderComponent numberSliderComponent2;
    (numberSliderComponent2 = new NumberSliderComponent(this.count, 0.0F)).setInt(15);
    numberSliderComponent2.refresh();
    numberSliderComponent2.cancelled = false;
    textFieldComponent2.colorHexInputActionEntryAd =
        new ClickGuiScreenActionSupport(this, numberSliderComponent2);

    for (int index5 = 0; index5 < clickGuiScreen.moduleManager.fastArrayList.getIndex(); index5++) {
      ModuleFactory moduleFactory3 =
          (ModuleFactory) clickGuiScreen.moduleManager.fastArrayList.getObject(index5);
      ClickGuiScreenActionTracker clickGuiScreenActionTracker =
          new ClickGuiScreenActionTracker(
              clickGuiScreen,
              moduleFactory3,
              clickGuiScreen.count,
              clickGuiScreen.size,
              numberSliderComponent2,
              clickGuiRootPanel2);
      if (moduleFactory3.protectedString3 != null) {
        clickGuiScreenActionTracker.protectedString = moduleFactory3.protectedString3;
      }

      clickGuiScreenActionTracker.applyClickGuiTheme(clickGuiScreen.clickGuiTheme4);
      clickGuiScreenActionTracker.setClickGuiTheme(clickGuiScreen.clickGuiTheme6);
      clickGuiScreenActionTracker.setInt(7);
      (new AccountStatusHeader()).clickGuiTheme = ClickGuiTheme.CLICK_GUI_THEME4;
      clickGuiScreenActionTracker.setAbstractFontRender(clickGuiScreen.bitmapFontRenderer2);
      clickGuiScreenActionTracker.setClickGuiTheme5(clickGuiScreen.clickGuiTheme7);
      ScrollableListContainer scrollableListCont2 =
          clickGuiScreen.createScrollableListCont(moduleFactory3, clickGuiScreenActionTracker, 2);
      clickGuiScreenActionTracker.setScrollableListCont(null);
      clickGuiScreenActionTracker.dispatch();
      clickGuiScreenActionTracker.setScrollableListCont(scrollableListCont2);
      clickGuiScreenActionTracker.matchesGuiComponent(scrollableListCont2);
      clickGuiScreenActionTracker.applyBoolean(false);
      numberSliderComponent2.matchesGuiComponent(clickGuiScreenActionTracker);
      clickGuiScreen.fastArrayList.matchesObject(clickGuiScreenActionTracker);
    }

    numberSliderComponent2.reset6();
    float count3 = clickGuiScreen.count;
    float difference2 = settingsColumnContainer3.getWidth() - textFieldComponent2.getWidth();
    float floatValue2 = 16.0F;
    HueSaturationPanel hueSaturationPanel3;
    (hueSaturationPanel3 = new HueSaturationPanel(floatValue2, count3, difference2, (byte) 0))
        .setClickGuiTheme(ClickGuiTheme.CLICK_GUI_THEME3);
    hueSaturationPanel3.getHueSpectrumBar().guiComponentEntry =
        new ClickGuiScreenActionManager(clickGuiScreen, numberSliderComponent2);
    settingsColumnContainer3.setFloat6(12 * clickGuiScreen.size);
    hueSaturationPanel3.setInt(15);
    hueSaturationPanel3.matchesGuiComponent(numberSliderComponent2);
    settingsColumnContainer3.matchesGuiComponent(textFieldComponent2);
    settingsColumnContainer3.matchesGuiComponent(hueSaturationPanel3);
    clickGuiScreen.fastHashMap.createObject(
        StringTable.STR_SEARCH,
        new ClickGuiScreenActionConsumer(
            settingsColumnContainer3,
            hueSaturationPanel3,
            numberSliderComponent2,
            expandableModulePanel2));
    clickGuiScreen.flexPanelContainer3.matchesGuiComponent(settingsColumnContainer3);
    this.settingsColumnContainer = settingsColumnContainer3;
  }

  public final ClickGuiRootPanel getClickGuiRootPanel(
      ContainerScrollListener containerScrollListener) {
    ClickGuiRootPanel clickGuiRootPanel2 = new ClickGuiRootPanel(containerScrollListener, (byte) 0);
    this.flexPanelContainer3 = new FlexPanelContainer();
    this.flexPanelContainer4 = new FlexPanelContainer();
    this.flexPanelContainer4.applyBoolean(false);
    clickGuiRootPanel2.setFlexPanelContainer(this.flexPanelContainer4);
    this.flexPanelContainer5 = new FlexPanelContainer();
    this.flexPanelContainer5.applyBoolean(false);
    clickGuiRootPanel2.setFlexPanelContainer(this.flexPanelContainer5);
    this.flexPanelContainer6 = new FlexPanelContainer();
    this.flexPanelContainer6.applyBoolean(false);
    clickGuiRootPanel2.setFlexPanelContainer(this.flexPanelContainer6);
    clickGuiRootPanel2.setBitmapFontRenderer(this.bitmapFontRenderer4);
    clickGuiRootPanel2.setGuiActionListenerA(new GuiActionListenerAction(this, clickGuiRootPanel2));
    clickGuiRootPanel2.setGuiActionListenerP(
        new GuiActionListenerPanelLayoutAction(this, clickGuiRootPanel2));
    this.reset2();
    this.clickGuiRootPanel = clickGuiRootPanel2;
    this.clickGuiRootPanel.setGuiActionListenerEntry(this.moduleManager.guiActionListenerEntry);
    int intValue = ScaledResolutionAccess.getScaledResolutionAc().readInt();
    int intValue2;
    float floatValue;
    if ((intValue2 = ScaledResolutionAccess.getScaledResolutionAc().getInt()) >= 4096
        && intValue >= 2160) {
      floatValue = 2.25F;
    } else if (intValue2 >= 2560 && intValue >= 1440) {
      floatValue = 2.0F;
    } else if (intValue2 >= 1920 && intValue >= 1080) {
      floatValue = 1.625F;
    } else {
      floatValue = 1.375F;
    }

    this.moduleManager.guiActionListenerEntry.setDouble(floatValue);
    ClickGuiScreen clickGuiScreen = this;
    this.index = this.moduleManager.clickGui.intSetting.getIndex();
    Iterator iterator = this.fastHashMap.iterator();

    while (iterator.hasNext()) {
      ExpandableModulePanel expandableModulePanel;
      ExpandableModulePanel expandableModulePanel2 =
          expandableModulePanel =
              ((ClickGuiScreenActionConsumer) ((CollectionPredicate) iterator.next()).object2)
                  .expandableModulePanel;
      expandableModulePanel2.dispatch(
          expandableModulePanel2.getX()
              + (expandableModulePanel.getZ2() - clickGuiScreen.index) / 2.0F,
          expandableModulePanel.getY());
      expandableModulePanel.setFloat4(clickGuiScreen.index);
    }

    clickGuiScreen.clickGuiTheme7.setColorSetting(
        clickGuiScreen.moduleManager.clickGui.colorSetting7);
    if (clickGuiScreen.clickGuiTheme7.getWidth() < 0.2F) {
      clickGuiScreen.clickGuiTheme7.setWidth(0.2F);
    }

    clickGuiScreen.clickGuiTheme6.setColorSetting(
        clickGuiScreen.moduleManager.clickGui.colorSetting2);
    clickGuiScreen.clickGuiTheme4.setColorSetting(
        clickGuiScreen.moduleManager.clickGui.colorSetting3);
    clickGuiScreen.clickGuiTheme3.setColorSetting(
        clickGuiScreen.moduleManager.clickGui.colorSetting5);
    clickGuiScreen.clickGuiTheme.setColorSetting(
        clickGuiScreen.moduleManager.clickGui.colorSetting6);
    clickGuiScreen.clickGuiTheme2.setColorSetting(
        clickGuiScreen.moduleManager.clickGui.colorSetting4);
    clickGuiScreen.moduleManager.clickGui.colorSetting7.fastArrayList2.matchesObject(
        new ClickGuiColorSettingAction(clickGuiScreen));
    clickGuiScreen.moduleManager.clickGui.intSetting.fastArrayList2.matchesObject(
        new ClickGuiIntSettingAction(clickGuiScreen));
    clickGuiScreen.moduleManager.clickGui.colorSetting4.fastArrayList2.matchesObject(
        new ClickGuiColorSettingActionAdapter(clickGuiScreen));
    clickGuiScreen.moduleManager.clickGui.colorSetting2.fastArrayList2.matchesObject(
        new ClickGuiColorSettingActionHandler(clickGuiScreen));
    clickGuiScreen.moduleManager.clickGui.colorSetting3.fastArrayList2.matchesObject(
        new ClickGuiColorSettingActionDelegate(clickGuiScreen));
    clickGuiScreen.moduleManager.clickGui.colorSetting5.fastArrayList2.matchesObject(
        new ClickGuiColorSettingActionProvider(clickGuiScreen));
    clickGuiScreen.moduleManager.clickGui.colorSetting6.fastArrayList2.matchesObject(
        new ClickGuiColorSettingActionResolver(clickGuiScreen));
    if (ClientConfig.enabled11) {
      clickGuiScreen.moduleManager.clickGui.colorSetting7.update();
      clickGuiScreen.moduleManager.clickGui.colorSetting6.update();
      clickGuiScreen.moduleManager.clickGui.colorSetting5.update();
      clickGuiScreen.moduleManager.clickGui.colorSetting3.update();
      clickGuiScreen.moduleManager.clickGui.colorSetting2.update();
      clickGuiScreen.moduleManager.clickGui.colorSetting4.update();
      ClientConfig.enabled11 = false;
    }

    clickGuiScreen.flexPanelContainer3.loaded = false;
    clickGuiScreen.flexPanelContainer4.loaded = false;
    clickGuiScreen.flexPanelContainer5.loaded = false;
    clickGuiScreen.flexPanelContainer3.applyFloat2(
        clickGuiRootPanel2.readFloat(), clickGuiRootPanel2.buildFloat());
    clickGuiScreen.flexPanelContainer4.applyFloat2(
        clickGuiRootPanel2.readFloat(), clickGuiRootPanel2.buildFloat());
    clickGuiScreen.flexPanelContainer5.applyFloat2(
        clickGuiRootPanel2.readFloat(), clickGuiRootPanel2.buildFloat());
    clickGuiScreen.flexPanelContainer6.applyFloat2(
        clickGuiRootPanel2.readFloat(), clickGuiRootPanel2.buildFloat());
    FlexPanelContainer flexPanelContainer7;
    (flexPanelContainer7 = new FlexPanelContainer()).setProgress(196.0F);
    flexPanelContainer7.setFactor(230.0F);
    flexPanelContainer7.setMaxValue(0.75F);
    flexPanelContainer7.setLineWidth(0.75F);
    flexPanelContainer7.reset5();
    flexPanelContainer7.setDialogModalOverlay(new DialogModalOverlay(2.0F));
    flexPanelContainer7.applyFloat2(230.0F, 196.0F);
    flexPanelContainer7.setClickGuiTheme(clickGuiScreen.clickGuiTheme3);
    float quotient = 224.0F / 2.0F;
    ListItemComponent listItemComponent5;
    (listItemComponent5 = new ListItemComponent()).setFloat4(112.0F);
    listItemComponent5.setFloat2(16.0F);
    listItemComponent5.dispatch(0.0F, 176.0F);
    listItemComponent5.setProtectedCharSeque(StringTable.STR_CREATE);
    listItemComponent5.applyInt(1);
    listItemComponent5.setInt(13);
    listItemComponent5.setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
    listItemComponent5.applyClickGuiTheme(clickGuiScreen.clickGuiTheme7);
    listItemComponent5.setClickGuiTheme(ClickGuiTheme.CLICK_GUI_THEME9);
    listItemComponent5.reset5();
    listItemComponent5.setClickGuiTheme2(ClickGuiTheme.CLICK_GUI_THEME5);
    listItemComponent5.buttonClickListener = new ClickGuiButtonClickActionAdapter(clickGuiScreen);
    flexPanelContainer7.matchesGuiComponent(listItemComponent5);
    ListItemComponent listItemComponent6;
    (listItemComponent6 = new ListItemComponent()).setFloat4(112.0F);
    listItemComponent6.setFloat2(16.0F);
    listItemComponent6.dispatch(114.0F, 176.0F);
    listItemComponent6.setProtectedCharSeque(StringTable.STR_IMPORT);
    listItemComponent6.applyInt(1);
    listItemComponent6.setInt(13);
    listItemComponent6.setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
    listItemComponent6.applyClickGuiTheme(clickGuiScreen.clickGuiTheme7);
    listItemComponent6.setClickGuiTheme(ClickGuiTheme.CLICK_GUI_THEME9);
    listItemComponent6.reset5();
    listItemComponent6.setClickGuiTheme2(ClickGuiTheme.CLICK_GUI_THEME5);
    listItemComponent6.buttonClickListener = new ClickGuiButtonClickActionHandler(clickGuiScreen);
    flexPanelContainer7.matchesGuiComponent(listItemComponent6);
    ListItemComponent listItemComponent7;
    (listItemComponent7 = new ListItemComponent(0.0F, 0.0F, 226.0F, 16.0F))
        .setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
    listItemComponent7.applyClickGuiTheme(clickGuiScreen.clickGuiTheme7);
    listItemComponent7.setProtectedCharSeque(StringTable.STR_CONFIG_MANAGER);
    listItemComponent7.applyInt(1);
    listItemComponent7.setInt(7);
    flexPanelContainer7.matchesGuiComponent(listItemComponent7);
    float floatValue2 = 144.0F;
    float floatValue3 = 226.0F;
    float floatValue4 = 16.0F;
    HueSaturationPanel hueSaturationPanel2;
    (hueSaturationPanel2 = new HueSaturationPanel(floatValue4, floatValue3, floatValue2, (byte) 0))
        .setInt(15);
    clickGuiScreen.sliderTrackComponent =
        new SliderTrackComponent(hueSaturationPanel2.getZ2(), hueSaturationPanel2.getWidth());
    clickGuiScreen.sliderTrackComponent.refresh();
    clickGuiScreen.sliderTrackComponent.setInt(7);
    clickGuiScreen.sliderTrackComponent.setFloat9(1.0F);
    clickGuiScreen.sliderTrackComponent.clickGuiRangeSliderAction =
        new ClickGuiRangeSliderAction(clickGuiScreen);
    clickGuiScreen.moduleManager.profileManager.clickGuiConfigChangeAction =
        new ClickGuiConfigChangeAction(clickGuiScreen);
    hueSaturationPanel2.matchesGuiComponent(clickGuiScreen.sliderTrackComponent);
    flexPanelContainer7.matchesGuiComponent(hueSaturationPanel2);
    ClickGuiScreen clickGuiScreen2 = clickGuiScreen;
    clickGuiScreen.sliderTrackComponent.dispatch();
    FastArrayList fastArrayList2;
    int count2 =
        (fastArrayList2 = clickGuiScreen.moduleManager.profileManager.getFastArrayList())
            .getIndex();

    for (int index2 = 0; index2 < count2; index2++) {
      ConfigBrowserDialog configBrowserDialo =
          clickGuiScreen2.createConfigBrowserDialo(
              ((ProfileDescriptor) fastArrayList2.getObject(index2)).protectedString,
              clickGuiScreen2.sliderTrackComponent.getZ2());
      clickGuiScreen2.sliderTrackComponent.matchesGuiComponent(configBrowserDialo);
    }

    clickGuiScreen.flexPanelContainer4.matchesGuiComponent(flexPanelContainer7);
    flexPanelContainer7.dispatch(
        (flexPanelContainer7.getGuiContainer().getZ2() - flexPanelContainer7.getZ2()) / 2.0F,
        (flexPanelContainer7.getGuiContainer().getWidth() - flexPanelContainer7.getWidth()) / 2.0F);
    ClickGuiScreen clickGuiScreen3 = clickGuiScreen;
    DoomsdayResourceUrlHelper doomsdayResourceUrlHelper =
        clickGuiScreen.moduleManager.doomsDay.doomsdayResourceUrlHelper;
    FlexPanelContainer flexPanelContainer8;
    (flexPanelContainer8 = new FlexPanelContainer()).setProgress(180.0F);
    flexPanelContainer8.setFactor(420.0F);
    flexPanelContainer8.setMaxValue(0.75F);
    flexPanelContainer8.setLineWidth(0.75F);
    flexPanelContainer8.reset5();
    flexPanelContainer8.setDialogModalOverlay(new DialogModalOverlay(2.0F));
    flexPanelContainer8.applyFloat2(420.0F, 180.0F);
    flexPanelContainer8.setClickGuiTheme(clickGuiScreen.clickGuiTheme3);
    ListItemComponent listItemComponent8;
    (listItemComponent8 = new ListItemComponent()).setFloat4(420.0F / 3.0F);
    listItemComponent8.setFloat2(16.0F);
    listItemComponent8.dispatch(420.0F / 2.0F - listItemComponent8.getZ2() / 2.0F, 160.0F);
    listItemComponent8.setProtectedCharSeque(StringTable.STR_SELFDESTRUCT);
    listItemComponent8.applyInt(1);
    listItemComponent8.setInt(13);
    listItemComponent8.setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
    listItemComponent8.applyClickGuiTheme(clickGuiScreen.clickGuiTheme7);
    listItemComponent8.setClickGuiTheme(clickGuiScreen.clickGuiTheme4);
    listItemComponent8.reset5();
    listItemComponent8.setClickGuiTheme2(new ClickGuiTheme(90, 110, 250, 255));
    flexPanelContainer8.matchesGuiComponent(listItemComponent8);
    BindSetting bindSetting = clickGuiScreen.moduleManager.bindSetting;
    clickGuiScreen.keybindChipComponent = new KeybindChipComponent(bindSetting);
    clickGuiScreen.keybindChipComponent.setInt(13);
    clickGuiScreen.keybindChipComponent.setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
    clickGuiScreen.keybindChipComponent.setClickGuiTheme(ClickGuiTheme.CLICK_GUI_THEME9);
    clickGuiScreen.keybindChipComponent.setClickGuiTheme2(clickGuiScreen.clickGuiTheme7);
    flexPanelContainer8.matchesGuiComponent(clickGuiScreen.keybindChipComponent);
    float floatValue5 = 142.0F;
    float floatValue6 = 415.0F;
    float floatValue7 = 18.0F;
    HueSaturationPanel hueSaturationPanel3 =
        new HueSaturationPanel(floatValue7, floatValue6, floatValue5, (byte) 0);
    byte total = 0;
    if (clickGuiScreen.moduleManager.doomsDay.clientConfig.getProtectedString3() != null
        && clickGuiScreen.moduleManager.doomsDay.clientConfig.getProtectedString3().getInt() > 0) {
      clickGuiScreen.checkboxComponent2 = new CheckboxComponent(0.0F, 0.0F, 415.0F, 16.0F);
      total = 18;
      clickGuiScreen.checkboxComponent2.setInt(13);
      clickGuiScreen.checkboxComponent2.setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
      clickGuiScreen.checkboxComponent2.applyClickGuiTheme(clickGuiScreen.clickGuiTheme7);
      clickGuiScreen.checkboxComponent2.setClickGuiTheme3(clickGuiScreen.clickGuiTheme4);
      clickGuiScreen.checkboxComponent2.setBoolean(doomsdayResourceUrlHelper.active);
      clickGuiScreen.checkboxComponent2.setCheckboxComponentEntry(
          new ClickGuiScreenActionStrategy(clickGuiScreen, doomsdayResourceUrlHelper));
      ProtectedStringBuilder builder;
      (builder = new ProtectedStringBuilder(StringTable.STR_REMOVE_LOADER))
          .appendProtectedCharSeque(
              clickGuiScreen.moduleManager.doomsDay.clientConfig.getProtectedString3());
      clickGuiScreen.checkboxComponent2.setProtectedCharSeque(builder);
      hueSaturationPanel3.matchesGuiComponent(clickGuiScreen.checkboxComponent2);
    } else {
      clickGuiScreen.checkboxComponent2 = null;
    }

    if ((clickGuiScreen.moduleManager.doomsDay.ticks == DoomsDay.offset
            || clickGuiScreen.moduleManager.doomsDay.ticks == DoomsDay.size)
        && DoomsdayResourceUrlHelper.getFileSystemProbe(clickGuiScreen.moduleManager.doomsDay)
            != null) {
      clickGuiScreen.checkboxComponent3 = new CheckboxComponent(0.0F, total, 415.0F, 16.0F);
      total += 18;
      clickGuiScreen.checkboxComponent3.setInt(13);
      clickGuiScreen.checkboxComponent3.setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
      clickGuiScreen.checkboxComponent3.applyClickGuiTheme(clickGuiScreen.clickGuiTheme7);
      clickGuiScreen.checkboxComponent3.setClickGuiTheme3(clickGuiScreen.clickGuiTheme4);
      clickGuiScreen.checkboxComponent3.setBoolean(doomsdayResourceUrlHelper.enabled);
      clickGuiScreen.checkboxComponent3.setCheckboxComponentEntry(
          new ClickGuiScreenActionContext(clickGuiScreen, doomsdayResourceUrlHelper));
      ProtectedStringBuilder builder2;
      (builder2 = new ProtectedStringBuilder(StringTable.STR_REMOVE_VERSION))
          .appendProtectedCharSeque(
              DoomsdayResourceUrlHelper.getFileSystemProbe(clickGuiScreen.moduleManager.doomsDay)
                  .getProtectedString());
      clickGuiScreen.checkboxComponent3.setProtectedCharSeque(builder2);
      hueSaturationPanel3.matchesGuiComponent(clickGuiScreen.checkboxComponent3);
    } else {
      clickGuiScreen.checkboxComponent3 = null;
    }

    if ((clickGuiScreen.moduleManager.doomsDay.ticks == DoomsDay.length
            || clickGuiScreen.moduleManager.doomsDay.ticks == DoomsDay.capacity)
        && ModHiderRegistry.isActive()) {
      clickGuiScreen.checkboxComponent5 = new CheckboxComponent(0.0F, total, 415.0F, 16.0F);
      total += 18;
      clickGuiScreen.checkboxComponent5.setInt(13);
      clickGuiScreen.checkboxComponent5.setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
      clickGuiScreen.checkboxComponent5.applyClickGuiTheme(clickGuiScreen.clickGuiTheme7);
      clickGuiScreen.checkboxComponent5.setClickGuiTheme3(clickGuiScreen.clickGuiTheme4);
      clickGuiScreen.checkboxComponent5.setBoolean(doomsdayResourceUrlHelper.active);
      clickGuiScreen.checkboxComponent5.setCheckboxComponentEntry(
          new ClickGuiScreenActionState(clickGuiScreen, doomsdayResourceUrlHelper));
      ProtectedStringBuilder builder3 =
          new ProtectedStringBuilder(StringTable.STR_REMOVE_DOOMSDAY_FROM_MOD_LIST);
      clickGuiScreen.checkboxComponent5.setProtectedCharSeque(builder3);
      hueSaturationPanel3.matchesGuiComponent(clickGuiScreen.checkboxComponent5);
    } else {
      clickGuiScreen.checkboxComponent5 = null;
    }

    if (clickGuiScreen.moduleManager.doomsDay.ticks != DoomsDay.length
        && clickGuiScreen.moduleManager.doomsDay.ticks != DoomsDay.capacity) {
      clickGuiScreen.checkboxComponent4 = null;
    } else {
      clickGuiScreen.checkboxComponent4 = new CheckboxComponent(0.0F, total, 415.0F, 16.0F);
      total += 18;
      clickGuiScreen.checkboxComponent4.setInt(13);
      clickGuiScreen.checkboxComponent4.setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
      clickGuiScreen.checkboxComponent4.applyClickGuiTheme(clickGuiScreen.clickGuiTheme7);
      clickGuiScreen.checkboxComponent4.setClickGuiTheme3(clickGuiScreen.clickGuiTheme4);
      clickGuiScreen.checkboxComponent4.setBoolean(doomsdayResourceUrlHelper.initialized);
      clickGuiScreen.checkboxComponent4.setCheckboxComponentEntry(
          new ClickGuiScreenActionEntry(clickGuiScreen, doomsdayResourceUrlHelper));
      ProtectedStringBuilder builder4 =
          new ProtectedStringBuilder(
              new ProtectedStringBuilder(StringTable.STR_REMOVE_MOD_FILE)
                  .appendProtectedCharSeque(
                      ModHiderRegistry.getProtectedString(StringTable.STR_DD.readString())));
      clickGuiScreen.checkboxComponent4.setProtectedCharSeque(builder4);
      hueSaturationPanel3.matchesGuiComponent(clickGuiScreen.checkboxComponent4);
    }

    (listItemComponent7 = new ListItemComponent(0.0F, total, 35.0F, 16.0F))
        .setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
    listItemComponent7.applyClickGuiTheme(clickGuiScreen.clickGuiTheme7);
    listItemComponent7.setProtectedCharSeque(StringTable.STR_MODE);
    clickGuiScreen.comboBoxComponent =
        new ComboBoxComponent(40.0F, total, hueSaturationPanel3.getPitch() - 40.0F, 16.0F);
    int total2 = total + 18;
    clickGuiScreen.comboBoxComponent.setInt(13);
    clickGuiScreen.comboBoxComponent.setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
    clickGuiScreen.comboBoxComponent.applyClickGuiTheme(clickGuiScreen.clickGuiTheme7);
    clickGuiScreen.comboBoxComponent.setClickGuiScreenActionEntryA(
        new ClickGuiScreenActionTask(clickGuiScreen, doomsdayResourceUrlHelper));
    ComboDropdownList comboDropdownList;
    (comboDropdownList =
            new ComboDropdownList(
                clickGuiScreen.comboBoxComponent,
                16.0F,
                clickGuiScreen.comboBoxComponent.getZ2(),
                48.0F))
        .setInt(7);
    comboDropdownList.setClickGuiTheme(clickGuiScreen.clickGuiTheme3);
    float total3 = 0.0F;
    ProtectedString[] texts =
        new ProtectedString[] {
          StringTable.STR_FULL, StringTable.STR_UNHOOK_HIDE, StringTable.STR_UNHOOK
        };

    for (int textIndex = 0; textIndex < texts.length; textIndex++) {
      ComboOptionItem comboOptionItem;
      (comboOptionItem = new ComboOptionItem(total3, comboDropdownList.getZ2())).setInt(7);
      comboOptionItem.setClickGuiTheme(clickGuiScreen3.clickGuiTheme6);
      comboOptionItem.setAbstractFontRender(clickGuiScreen3.bitmapFontRenderer3);
      comboOptionItem.applyClickGuiTheme(clickGuiScreen3.clickGuiTheme7);
      comboOptionItem.setDialogModalOverlay(new DialogModalOverlay(5.0F, 0.0F, 5.0F, 0.0F));
      comboOptionItem.setProtectedCharSeque(texts[textIndex]);
      comboDropdownList.matchesComboOptionItem(comboOptionItem);
      total3 += 16.0F;
    }

    clickGuiScreen3.comboBoxComponent.reset6();
    clickGuiScreen3.comboBoxComponent.setClickGuiTheme(clickGuiScreen3.clickGuiTheme6);
    clickGuiScreen3.comboBoxComponent.matchesGuiComponent(comboDropdownList);
    clickGuiScreen3.comboBoxComponent.setComboDropdownList(comboDropdownList);
    clickGuiScreen3.comboBoxComponent.applyInt(doomsdayResourceUrlHelper.index);
    hueSaturationPanel3.matchesGuiComponent(clickGuiScreen3.comboBoxComponent);
    hueSaturationPanel3.matchesGuiComponent(listItemComponent7);
    if (!ClientConfig.isReady() && !ClientConfig.isActive()) {
      clickGuiScreen3.checkboxComponent = new CheckboxComponent(0.0F, total2, 415.0F, 16.0F);
      total2 += 18;
      clickGuiScreen3.checkboxComponent.setInt(13);
      clickGuiScreen3.checkboxComponent.setAbstractFontRender(clickGuiScreen3.bitmapFontRenderer3);
      clickGuiScreen3.checkboxComponent.applyClickGuiTheme(clickGuiScreen3.clickGuiTheme7);
      clickGuiScreen3.checkboxComponent.setClickGuiTheme3(clickGuiScreen3.clickGuiTheme4);
      clickGuiScreen3.checkboxComponent.setBoolean(doomsdayResourceUrlHelper.running);
      clickGuiScreen3.checkboxComponent.setCheckboxComponentEntry(
          new ClickGuiScreenActionFilter(clickGuiScreen3, doomsdayResourceUrlHelper));
      ProtectedStringBuilder builder5;
      (builder5 = new ProtectedStringBuilder(StringTable.STR_REMOVE))
          .appendProtectedCharSeque(
              clickGuiScreen3.moduleManager.doomsDay.clientConfig.getProtectedString());
      clickGuiScreen3.checkboxComponent.setProtectedCharSeque(builder5);
      hueSaturationPanel3.matchesGuiComponent(clickGuiScreen3.checkboxComponent);
    } else {
      clickGuiScreen3.checkboxComponent = null;
    }

    if (clickGuiScreen3.moduleManager.doomsDay.clientConfig.getOffset() != 0) {
      clickGuiScreen3.checkboxComponent6 = new CheckboxComponent(0.0F, total2, 415.0F, 16.0F);
      total2 += 18;
      clickGuiScreen3.checkboxComponent6.setInt(13);
      clickGuiScreen3.checkboxComponent6.setAbstractFontRender(clickGuiScreen3.bitmapFontRenderer3);
      clickGuiScreen3.checkboxComponent6.applyClickGuiTheme(clickGuiScreen3.clickGuiTheme7);
      clickGuiScreen3.checkboxComponent6.setClickGuiTheme3(clickGuiScreen3.clickGuiTheme4);
      clickGuiScreen3.checkboxComponent6.setBoolean(doomsdayResourceUrlHelper.loaded);
      clickGuiScreen3.checkboxComponent6.setCheckboxComponentEntry(
          new ClickGuiScreenActionComparator(clickGuiScreen3, doomsdayResourceUrlHelper));
      ProtectedString text = WindowsEnvironmentKeys.getProtectedString5();
      if (StringTable.STR_PL.matchesProtectedString(text)) {
        ProtectedStringBuilder builder6 =
            new ProtectedStringBuilder(StringTable.STR_CLEAR_EXPLORER_NIESTABILNY_NIEZALE);
        clickGuiScreen3.checkboxComponent6.setProtectedCharSeque(builder6);
      } else if (StringTable.STR_TR.matchesProtectedString(text)) {
        ProtectedStringBuilder builder7 =
            new ProtectedStringBuilder(StringTable.STR_CLEAR_EXPLORER_KARARS_Z_NERILMEZ);
        clickGuiScreen3.checkboxComponent6.setProtectedCharSeque(builder7);
      } else if (!StringTable.STR_RU.matchesProtectedString(text)
          && !StringTable.STR_RU_RU.matchesProtectedString(text)) {
        ProtectedStringBuilder builder8 =
            new ProtectedStringBuilder(StringTable.STR_CLEAR_EXPLORER_UNSTABLE_NOT_RECOMM);
        clickGuiScreen3.checkboxComponent6.setProtectedCharSeque(builder8);
      } else {
        ProtectedStringBuilder builder9 =
            new ProtectedStringBuilder(StringTable.STR_CLEAR_EXPLORER);
        clickGuiScreen3.checkboxComponent6.setProtectedCharSeque(builder9);
      }

      hueSaturationPanel3.matchesGuiComponent(clickGuiScreen3.checkboxComponent6);
    } else {
      clickGuiScreen3.checkboxComponent6 = null;
    }

    if (clickGuiScreen3.moduleManager.doomsDay.clientConfig.getProtectedString3() != null) {
      byte byteValue = 0;
      int intValue3 = 0;
      quotient = 415.0F / 4.0F;
      if (ClientConfig.enabled4) {
        clickGuiScreen3.checkboxComponent7 = new CheckboxComponent(0.0F, total2, 103.75F, 16.0F);
        byteValue = 18;
        intValue3 = 103;
        clickGuiScreen3.checkboxComponent7.setInt(13);
        clickGuiScreen3.checkboxComponent7.setAbstractFontRender(
            clickGuiScreen3.bitmapFontRenderer3);
        clickGuiScreen3.checkboxComponent7.applyClickGuiTheme(clickGuiScreen3.clickGuiTheme7);
        clickGuiScreen3.checkboxComponent7.setClickGuiTheme3(clickGuiScreen3.clickGuiTheme4);
        clickGuiScreen3.checkboxComponent7.setBoolean(doomsdayResourceUrlHelper.ready);
        clickGuiScreen3.checkboxComponent7.setCheckboxComponentEntry(
            new ClickGuiScreenAction(clickGuiScreen3, doomsdayResourceUrlHelper));
        clickGuiScreen3.checkboxComponent7.setProtectedCharSeque(StringTable.STR_CLEAR_DCOMLAUNCH);
        hueSaturationPanel3.matchesGuiComponent(clickGuiScreen3.checkboxComponent7);
      } else {
        clickGuiScreen3.checkboxComponent7 = null;
      }

      if (ClientConfig.enabled6) {
        clickGuiScreen3.checkboxComponent9 =
            new CheckboxComponent(intValue3, total2, 103.75F, 16.0F);
        byteValue = 18;
        intValue3 = (int) (intValue3 + 103.75F);
        clickGuiScreen3.checkboxComponent9.setInt(13);
        clickGuiScreen3.checkboxComponent9.setAbstractFontRender(
            clickGuiScreen3.bitmapFontRenderer3);
        clickGuiScreen3.checkboxComponent9.applyClickGuiTheme(clickGuiScreen3.clickGuiTheme7);
        clickGuiScreen3.checkboxComponent9.setClickGuiTheme3(clickGuiScreen3.clickGuiTheme4);
        clickGuiScreen3.checkboxComponent9.setBoolean(doomsdayResourceUrlHelper.dirty);
        clickGuiScreen3.checkboxComponent9.setCheckboxComponentEntry(
            new ClickGuiScreenActionAdapter(clickGuiScreen3, doomsdayResourceUrlHelper));
        clickGuiScreen3.checkboxComponent9.setProtectedCharSeque(StringTable.STR_CLEAR_DIAGTRACK);
        hueSaturationPanel3.matchesGuiComponent(clickGuiScreen3.checkboxComponent9);
      } else {
        clickGuiScreen3.checkboxComponent9 = null;
      }

      if (ClientConfig.enabled5) {
        clickGuiScreen3.checkboxComponent8 =
            new CheckboxComponent(intValue3, total2, 103.75F, 16.0F);
        byteValue = 18;
        intValue3 = (int) (intValue3 + 103.75F);
        clickGuiScreen3.checkboxComponent8.setInt(13);
        clickGuiScreen3.checkboxComponent8.setAbstractFontRender(
            clickGuiScreen3.bitmapFontRenderer3);
        clickGuiScreen3.checkboxComponent8.applyClickGuiTheme(clickGuiScreen3.clickGuiTheme7);
        clickGuiScreen3.checkboxComponent8.setClickGuiTheme3(clickGuiScreen3.clickGuiTheme4);
        clickGuiScreen3.checkboxComponent8.setBoolean(doomsdayResourceUrlHelper.cancelled);
        clickGuiScreen3.checkboxComponent8.setCheckboxComponentEntry(
            new ClickGuiScreenActionHandler(clickGuiScreen3, doomsdayResourceUrlHelper));
        clickGuiScreen3.checkboxComponent8.setProtectedCharSeque(StringTable.STR_CLEAR_PCASVC);
        hueSaturationPanel3.matchesGuiComponent(clickGuiScreen3.checkboxComponent8);
      } else {
        clickGuiScreen3.checkboxComponent8 = null;
      }

      if (ClientConfig.enabled7) {
        clickGuiScreen3.checkboxComponent10 =
            new CheckboxComponent(intValue3, total2, 103.75F, 16.0F);
        byteValue = 18;
        clickGuiScreen3.checkboxComponent10.setInt(13);
        clickGuiScreen3.checkboxComponent10.setAbstractFontRender(
            clickGuiScreen3.bitmapFontRenderer3);
        clickGuiScreen3.checkboxComponent10.applyClickGuiTheme(clickGuiScreen3.clickGuiTheme7);
        clickGuiScreen3.checkboxComponent10.setClickGuiTheme3(clickGuiScreen3.clickGuiTheme4);
        clickGuiScreen3.checkboxComponent10.setBoolean(doomsdayResourceUrlHelper.focused);
        clickGuiScreen3.checkboxComponent10.setCheckboxComponentEntry(
            new ClickGuiScreenActionDelegate(clickGuiScreen3, doomsdayResourceUrlHelper));
        clickGuiScreen3.checkboxComponent10.setProtectedCharSeque(StringTable.STR_CLEAR_WINMGMT);
        hueSaturationPanel3.matchesGuiComponent(clickGuiScreen3.checkboxComponent10);
      } else {
        clickGuiScreen3.checkboxComponent10 = null;
      }

      total2 += byteValue;
    } else {
      clickGuiScreen3.checkboxComponent7 = null;
      clickGuiScreen3.checkboxComponent8 = null;
      clickGuiScreen3.checkboxComponent9 = null;
    }

    if (ClientConfig.isValid()) {
      clickGuiScreen3.checkboxComponent11 = new CheckboxComponent(0.0F, total2, 415.0F, 16.0F);
      clickGuiScreen3.checkboxComponent11.setInt(13);
      clickGuiScreen3.checkboxComponent11.setAbstractFontRender(
          clickGuiScreen3.bitmapFontRenderer3);
      clickGuiScreen3.checkboxComponent11.applyClickGuiTheme(clickGuiScreen3.clickGuiTheme7);
      clickGuiScreen3.checkboxComponent11.setClickGuiTheme3(clickGuiScreen3.clickGuiTheme4);
      clickGuiScreen3.checkboxComponent11.setBoolean(doomsdayResourceUrlHelper.pressed);
      clickGuiScreen3.checkboxComponent11.setCheckboxComponentEntry(
          new ClickGuiScreenActionProvider(clickGuiScreen3, doomsdayResourceUrlHelper));
      ProtectedStringBuilder builder10 =
          new ProtectedStringBuilder(StringTable.STR_FULL_RESET_CONFIG);
      clickGuiScreen3.checkboxComponent11.setProtectedCharSeque(builder10);
      hueSaturationPanel3.matchesGuiComponent(clickGuiScreen3.checkboxComponent11);
    } else {
      clickGuiScreen3.checkboxComponent11 = null;
    }

    listItemComponent8.buttonClickListener = new ClickGuiButtonClickAction(clickGuiScreen3);
    flexPanelContainer8.matchesGuiComponent(hueSaturationPanel3);
    clickGuiScreen.flexPanelContainer5.matchesGuiComponent(flexPanelContainer8);
    flexPanelContainer8.dispatch(
        (flexPanelContainer8.getGuiContainer().getZ2() - flexPanelContainer8.getZ2()) / 2.0F,
        (flexPanelContainer8.getGuiContainer().getWidth() - flexPanelContainer8.getWidth()) / 2.0F);
    clickGuiScreen.flexPanelContainer2 = new FlexPanelContainer();
    clickGuiScreen.flexPanelContainer2.setMaxValue(0.8F);
    clickGuiScreen.flexPanelContainer2.setLineWidth(0.75F);
    clickGuiScreen.flexPanelContainer2.reset5();
    clickGuiScreen.flexPanelContainer2.setDialogModalOverlay(new DialogModalOverlay(2.0F));
    clickGuiScreen.flexPanelContainer2.applyFloat2(230.0F, 200.0F);
    clickGuiScreen.flexPanelContainer2.setClickGuiTheme(clickGuiScreen.clickGuiTheme3);
    clickGuiScreen.flexPanelContainer2.setFloat6(200.0F);
    quotient = 206.0F / 2.0F;
    (listItemComponent5 = new ListItemComponent())
        .setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
    listItemComponent5.applyClickGuiTheme(clickGuiScreen.clickGuiTheme7);
    listItemComponent5.setProtectedCharSeque(StringTable.STR_NAME);
    listItemComponent5.setFloat4(103.0F);
    listItemComponent5.setFloat2(16.0F);
    listItemComponent5.applyInt(1);
    clickGuiScreen.flexPanelContainer2.matchesGuiComponent(listItemComponent5);
    (listItemComponent5 = new ListItemComponent())
        .setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
    listItemComponent5.applyClickGuiTheme(clickGuiScreen.clickGuiTheme7);
    listItemComponent5.setProtectedCharSeque(StringTable.STR_ALIAS);
    listItemComponent5.setFloat4(103.0F);
    listItemComponent5.setFloat2(16.0F);
    listItemComponent5.dispatch(105.0F, 0.0F);
    listItemComponent5.applyInt(1);
    clickGuiScreen.flexPanelContainer2.matchesGuiComponent(listItemComponent5);
    float floatValue8 = 160.0F;
    float floatValue9 = 226.0F;
    float floatValue10 = 18.0F;
    clickGuiScreen.hueSaturationPanel =
        new HueSaturationPanel(floatValue10, floatValue9, floatValue8, (byte) 0);
    clickGuiScreen.hueSaturationPanel.setFloat6(160.0F);
    clickGuiScreen.hueSaturationPanel.setInt(15);
    clickGuiScreen.flexPanelContainer2.matchesGuiComponent(clickGuiScreen.hueSaturationPanel);
    clickGuiScreen.settingRowPanel = new SettingRowPanel(226.0F, 0.0F);
    clickGuiScreen.settingRowPanel.refresh();
    clickGuiScreen.settingRowPanel.setFloat6(160.0F);
    clickGuiScreen.settingRowPanel.setFloat9(1.0F);
    clickGuiScreen.settingRowPanel.setInt(15);
    clickGuiScreen.hueSaturationPanel.matchesGuiComponent(clickGuiScreen.settingRowPanel);
    clickGuiScreen.flexPanelContainer2.matchesGuiComponent(clickGuiScreen.hueSaturationPanel);
    TextFieldComponent textFieldComponent2;
    (textFieldComponent2 = new TextFieldComponent(0.0F, 180.0F, 103.0F, 16.0F))
        .setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
    textFieldComponent2.applyClickGuiTheme(clickGuiScreen.clickGuiTheme7);
    textFieldComponent2.setInt(9);
    clickGuiScreen.flexPanelContainer2.matchesGuiComponent(textFieldComponent2);
    TextFieldComponent textFieldComponent3;
    (textFieldComponent3 = new TextFieldComponent(105.0F, 180.0F, 103.0F, 16.0F))
        .setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
    textFieldComponent3.applyClickGuiTheme(clickGuiScreen.clickGuiTheme7);
    textFieldComponent3.setInt(13);
    clickGuiScreen.flexPanelContainer2.matchesGuiComponent(textFieldComponent3);
    ImageButtonComponent imageButtonComponent;
    (imageButtonComponent = new ImageButtonComponent(210.0F, 180.0F, 16.0F, 16.0F))
        .applyClickGuiTheme(clickGuiScreen.clickGuiTheme7);
    imageButtonComponent.setInt(12);
    imageButtonComponent.setRunning(true);
    imageButtonComponent.setClickGuiTheme2(new ClickGuiTheme(1.0F, 1.0F, 1.0F, 0.2F));
    imageButtonComponent.index18 = 0;
    imageButtonComponent.buttonClickListener =
        new FriendAlreadyExistsAction(clickGuiScreen, textFieldComponent2, textFieldComponent3);
    clickGuiScreen.moduleManager.friendManager.setClickGuiFriendChan(
        new ClickGuiFriendChangeAction(clickGuiScreen));
    clickGuiScreen.flexPanelContainer2.matchesGuiComponent(imageButtonComponent);
    clickGuiScreen.execute();
    FlexPanelContainer flexPanelContainer22 = clickGuiScreen.flexPanelContainer2;
    clickGuiScreen.flexPanelContainer6.matchesGuiComponent(flexPanelContainer22);
    flexPanelContainer22.dispatch(
        (flexPanelContainer22.getGuiContainer().getZ2() - flexPanelContainer22.getZ2()) / 2.0F,
        (flexPanelContainer22.getGuiContainer().getWidth() - flexPanelContainer22.getWidth())
            / 2.0F);
    clickGuiRootPanel2.reset4();
    clickGuiScreen.flexPanelContainer3.setInt(15);
    clickGuiScreen.flexPanelContainer4.setInt(15);
    clickGuiScreen.flexPanelContainer4.reset5();
    clickGuiScreen.flexPanelContainer5.setInt(15);
    clickGuiScreen.flexPanelContainer6.setInt(15);
    clickGuiScreen.tooltipComponent =
        new TooltipComponent(50.0F, clickGuiScreen.bitmapFontRenderer3);
    clickGuiScreen.tooltipComponent2 =
        new TooltipComponent(50.0F, clickGuiScreen.bitmapFontRenderer3);
    clickGuiScreen.tooltipComponent3 =
        new TooltipComponent(50.0F, clickGuiScreen.bitmapFontRenderer3);
    clickGuiScreen.tooltipComponent4 =
        new TooltipComponent(60.0F, clickGuiScreen.bitmapFontRenderer3);
    clickGuiScreen.tooltipComponent.setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
    clickGuiScreen.tooltipComponent.applyClickGuiTheme(clickGuiScreen.clickGuiTheme7);
    clickGuiScreen.tooltipComponent.setClickGuiTheme(ClickGuiTheme.CLICK_GUI_THEME4);
    clickGuiScreen.tooltipComponent.reset6();
    clickGuiScreen.tooltipComponent.reset5();
    clickGuiScreen.tooltipComponent.clickGuiTheme4 = clickGuiScreen.clickGuiTheme5;
    clickGuiScreen.tooltipComponent.setProtectedString(StringTable.STR_MODULES);
    clickGuiScreen.tooltipComponent.clickGuiButtonClickActionP =
        new ClickGuiButtonClickActionProvider(clickGuiScreen);
    clickGuiScreen.tooltipComponent2.applyClickGuiTheme(clickGuiScreen.clickGuiTheme7);
    clickGuiScreen.tooltipComponent2.reset6();
    clickGuiScreen.tooltipComponent2.setClickGuiTheme(ClickGuiTheme.CLICK_GUI_THEME4);
    clickGuiScreen.tooltipComponent2.setProtectedString(StringTable.STR_CONFIGS);
    clickGuiScreen.tooltipComponent2.reset5();
    clickGuiScreen.tooltipComponent3.applyClickGuiTheme(clickGuiScreen.clickGuiTheme7);
    clickGuiScreen.tooltipComponent3.reset6();
    clickGuiScreen.tooltipComponent3.setClickGuiTheme(ClickGuiTheme.CLICK_GUI_THEME4);
    clickGuiScreen.tooltipComponent3.setProtectedString(StringTable.STR_FRIENDS);
    clickGuiScreen.tooltipComponent3.reset5();
    clickGuiScreen.tooltipComponent4.applyClickGuiTheme(clickGuiScreen.clickGuiTheme7);
    clickGuiScreen.tooltipComponent4.reset6();
    clickGuiScreen.tooltipComponent4.setClickGuiTheme(ClickGuiTheme.CLICK_GUI_THEME4);
    clickGuiScreen.tooltipComponent4.setProtectedString(StringTable.STR_SELF_DESTRUCT);
    clickGuiScreen.tooltipComponent4.reset5();
    clickGuiRootPanel2.setFlexPanelContainer(clickGuiScreen.flexPanelContainer3);
    float sum =
        clickGuiScreen.tooltipComponent.getZ2()
            + clickGuiScreen.tooltipComponent2.getZ2()
            + clickGuiScreen.tooltipComponent3.getZ2()
            + clickGuiScreen.tooltipComponent4.getZ2();
    clickGuiScreen.configTagContainer =
        new ConfigTagContainer(clickGuiRootPanel2.readFloat() / 2.0F - sum / 2.0F, sum);
    clickGuiScreen.configTagContainer.setInt(2);
    clickGuiScreen.configTagContainer.setClickGuiTheme2(clickGuiScreen.clickGuiTheme5);
    clickGuiScreen.configTagContainer.applyTooltipComponent(
        clickGuiScreen.tooltipComponent, clickGuiScreen.flexPanelContainer3);
    clickGuiScreen.configTagContainer.applyTooltipComponent(
        clickGuiScreen.tooltipComponent2, clickGuiScreen.flexPanelContainer4);
    clickGuiScreen.configTagContainer.applyTooltipComponent(
        clickGuiScreen.tooltipComponent3, clickGuiScreen.flexPanelContainer6);
    clickGuiScreen.configTagContainer.applyTooltipComponent(
        clickGuiScreen.tooltipComponent4, clickGuiScreen.flexPanelContainer5);
    if (clickGuiScreen.moduleManager.doomsDay.constantTimeEquals == null
        || !clickGuiScreen.moduleManager.doomsDay.constantTimeEquals.isActive()) {
      clickGuiScreen.tooltipComponent4.setVisible(false);
    }

    clickGuiRootPanel2.setGuiComponent(clickGuiScreen.configTagContainer);
    float floatValue11 = clickGuiScreen.bitmapFontRenderer2.getFloat();
    float floatValue12 = clickGuiScreen.bitmapFontRenderer2.getFloat(StringTable.STR_MC_USERNAME);
    clickGuiScreen.listItemComponent4 =
        new ListItemComponent(
            clickGuiScreen.clickGuiRootPanel.readFloat() - floatValue12 - 100.0F - 6.0F,
            2.0F,
            floatValue12 + 6.0F,
            16.0F);
    clickGuiScreen.listItemComponent4.setAbstractFontRender(clickGuiScreen.bitmapFontRenderer2);
    clickGuiScreen.listItemComponent4.setInt(6);
    clickGuiScreen.listItemComponent4.setProtectedCharSeque(StringTable.STR_MC_USERNAME);
    clickGuiScreen.listItemComponent4.ready = true;
    clickGuiScreen.listItemComponent4.cancelled = true;
    clickGuiScreen.flexPanelContainer3.matchesGuiComponent(clickGuiScreen.listItemComponent4);
    clickGuiScreen.textFieldComponent =
        new TextFieldComponent(
            clickGuiScreen.listItemComponent4.getX() + clickGuiScreen.listItemComponent4.getZ2(),
            2.0F,
            100.0F,
            16.0F);
    clickGuiScreen.textFieldComponent.setAbstractFontRender(clickGuiScreen.bitmapFontRenderer2);
    clickGuiScreen.textFieldComponent.dirty = true;
    clickGuiScreen.textFieldComponent.setInt(6);
    clickGuiScreen.textFieldComponent.applyProtectedCharSeque(
        new ProtectedString(
            clickGuiScreen.moduleManager.minecraftBridge.minecraftClientAccess
                .getProtectedString()));
    clickGuiScreen.textFieldComponent.colorHexInputActionEntryAd =
        new ClickGuiScreenActionAccessor(clickGuiScreen);
    clickGuiScreen.flexPanelContainer3.matchesGuiComponent(clickGuiScreen.textFieldComponent);
    ProtectedString text2 = WindowsEnvironmentKeys.getProtectedString5();
    ProtectedString doomsdayFreeVersion;
    if (!StringTable.STR_RU.matchesProtectedString(text2)
        && !StringTable.STR_RU_RU.matchesProtectedString(text2)) {
      doomsdayFreeVersion = StringTable.STR_DOOMSDAY_FREE_VERSION;
    } else {
      doomsdayFreeVersion = StringTable.STR_DOOMSDAY4;
    }

    float floatValue13 =
        (float)
            (clickGuiScreen.bitmapFontRenderer3.getInt(doomsdayFreeVersion)
                    / clickGuiScreen.bitmapFontRenderer3.getX()
                + 2.0);
    clickGuiScreen.listItemComponent =
        new ListItemComponent(
            clickGuiScreen.clickGuiRootPanel.readFloat() - floatValue13,
            clickGuiScreen.clickGuiRootPanel.buildFloat() - floatValue11 * 3.0F,
            floatValue13,
            16.0F);
    clickGuiScreen.listItemComponent.setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
    clickGuiScreen.listItemComponent.setInt(12);
    clickGuiScreen.listItemComponent.setProtectedCharSeque(doomsdayFreeVersion);
    clickGuiScreen.listItemComponent.applyClickGuiTheme(new ClickGuiTheme(255, 255, 255, 127));
    float sum2 = clickGuiScreen.bitmapFontRenderer3.getFloat(StringTable.STR_DISCORD) + 2.0F;
    clickGuiScreen.listItemComponent2 =
        new ListItemComponent(
            clickGuiScreen.clickGuiRootPanel.readFloat() - floatValue13,
            clickGuiScreen.clickGuiRootPanel.buildFloat() - floatValue11 * 2.0F,
            sum2,
            16.0F);
    clickGuiScreen.listItemComponent2.setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
    clickGuiScreen.listItemComponent2.setInt(12);
    clickGuiScreen.listItemComponent2.setProtectedCharSeque(StringTable.STR_DISCORD);
    clickGuiScreen.listItemComponent2.setClickGuiTheme6(new ClickGuiTheme(100, 100, 255, 255));
    clickGuiScreen.listItemComponent2.applyClickGuiTheme(new ClickGuiTheme(255, 255, 255, 127));
    clickGuiScreen.listItemComponent2.buttonClickListener =
        new DialogItemClickAction(
            clickGuiScreen.moduleManager.doomsDay.nativeBridge,
            StringTable.STR_HTTPS_DISCORD_COM_INVITE_EFCQMNWJK);
    float sum3 = clickGuiScreen.bitmapFontRenderer3.getFloat(StringTable.STR_SITE) + 2.0F;
    clickGuiScreen.listItemComponent3 =
        new ListItemComponent(
            clickGuiScreen.clickGuiRootPanel.readFloat() - sum3,
            clickGuiScreen.clickGuiRootPanel.buildFloat() - floatValue11 * 2.0F,
            sum3,
            16.0F);
    clickGuiScreen.listItemComponent3.setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
    clickGuiScreen.listItemComponent3.setInt(12);
    clickGuiScreen.listItemComponent3.setProtectedCharSeque(StringTable.STR_SITE);
    clickGuiScreen.listItemComponent3.setClickGuiTheme6(new ClickGuiTheme(100, 100, 255, 255));
    clickGuiScreen.listItemComponent3.applyClickGuiTheme(new ClickGuiTheme(255, 255, 255, 127));
    clickGuiScreen.listItemComponent3.buttonClickListener =
        new DialogItemClickAction(
            clickGuiScreen.moduleManager.doomsDay.nativeBridge,
            StringTable.STR_HTTPS_DOOMSDAYCLIENT_COM);
    clickGuiRootPanel2.setGuiComponent(clickGuiScreen.listItemComponent);
    clickGuiRootPanel2.setGuiComponent(clickGuiScreen.listItemComponent2);
    clickGuiRootPanel2.setGuiComponent(clickGuiScreen.listItemComponent3);
    if (clickGuiScreen.loginDialog != null) {
      clickGuiScreen.setLoginDialog(clickGuiScreen.loginDialog);
    }

    if (clickGuiScreen.authDialogContainer != null) {
      clickGuiScreen.setAuthDialogContaine(clickGuiScreen.authDialogContainer);
    }

    if (clickGuiScreen.registerDialog != null) {
      clickGuiScreen.setRegisterDialog(clickGuiScreen.registerDialog);
    }

    clickGuiScreen.flexPanelContainer3.loaded = true;
    clickGuiScreen.flexPanelContainer4.loaded = true;
    clickGuiScreen.flexPanelContainer5.loaded = true;
    return clickGuiRootPanel2;
  }

  public final void setJsonObject(JsonObject jsonObject2) {
    this.jsonObject = jsonObject2;

    try {
      Object jsonObject3;
      if ((jsonObject3 = jsonObject2.getObject(StringTable.STR_GUI3)) != null
          && jsonObject3 instanceof JsonObject) {
        jsonObject3 = (JsonObject) jsonObject3;

        for (CollectionPredicate collectionPredicate : this.fastHashMap) {
          Object order2;
          if ((order2 =
                      (FastArrayList)
                          ((FastHashMap) jsonObject3).getObject(collectionPredicate.object))
                  != null
              && order2 instanceof JsonObject) {
            JsonObject jsonObject4 = (JsonObject) order2;
            SettingsColumnContainer settingsColumnContainer2 =
                ((ClickGuiScreenActionConsumer) collectionPredicate.object2)
                    .settingsColumnContainer;
            float x2 =
                ((ClickGuiScreenActionConsumer) collectionPredicate.object2)
                    .settingsColumnContainer.getX();
            float y = settingsColumnContainer2.getY();
            float red = settingsColumnContainer2.getWidth();
            float z2 = settingsColumnContainer2.getZ2();
            Object number;
            if ((number = jsonObject4.getObject(StringTable.STR_X2)) != null
                && number instanceof Number) {
              x2 = ((Number) number).floatValue();
            }

            Object number2;
            if ((number2 = jsonObject4.getObject(StringTable.STR_Y2)) != null
                && number2 instanceof Number) {
              y = ((Number) number2).floatValue();
            }

            if (x2 <= 0.0F) {
              x2 = 20.0F;
            }

            if (y <= 0.0F) {
              y = 20.0F;
            }

            settingsColumnContainer2.dispatch(x2, y);
            Object number3;
            if ((number3 = jsonObject4.getObject(StringTable.STR_HEIGHT2)) != null) {
              if (number3 instanceof Number) {
                red = ((Number) number3).floatValue();
              } else if (number3 instanceof ProtectedString
                  && number3.equals(StringTable.STR_MAX)) {
                red = settingsColumnContainer2.getRed();
              }
            }

            settingsColumnContainer2.setFloat2(red);
            Object number4;
            if ((number4 = jsonObject4.getObject(StringTable.STR_WIDTH2)) != null
                && number4 instanceof Number) {
              z2 = ((Number) number4).floatValue();
            }

            settingsColumnContainer2.setFloat4(z2);
            Object flag;
            if ((flag = jsonObject4.getObject(StringTable.STR_OPEN)) != null
                && flag instanceof Boolean) {
              settingsColumnContainer2.applyBoolean((Boolean) flag);
            }

            if (settingsColumnContainer2 != this.settingsColumnContainer) {
              if ((order2 = jsonObject4.getObject(StringTable.STR_CANREORDER)) != null
                  && order2 instanceof Boolean) {
                ((ClickGuiScreenActionConsumer) collectionPredicate.object2)
                    .numberSliderComponent.setFocused((Boolean) order2);
              }

              if ((order2 = jsonObject4.getObject(StringTable.STR_ORDER)) != null) {
                if (order2 instanceof JsonArray) {
                  JsonArray order = (JsonArray) order2;
                  FastArrayList fastArrayList2 = new FastArrayList(order.getIndex());

                  for (int index2 = 0; index2 < order.getIndex(); index2++) {
                    if (order.getObject(index2) instanceof ProtectedString) {
                      ProtectedString text = (ProtectedString) order.getObject(index2);
                      fastArrayList2.matchesObject(text);
                    }
                  }

                  ((ClickGuiScreenActionConsumer) collectionPredicate.object2)
                      .numberSliderComponent.setFastArrayList(fastArrayList2);
                } else if (order2 instanceof ProtectedString) {
                  if (order2.equals(StringTable.STR_NAMESIZE)) {
                    ((ClickGuiScreenActionConsumer) collectionPredicate.object2)
                        .numberSliderComponent.setByte((byte) 1);
                  } else if (order2.equals(StringTable.STR_ALPHABETICALLY)) {
                    ((ClickGuiScreenActionConsumer) collectionPredicate.object2)
                        .numberSliderComponent.setByte((byte) 2);
                  }
                }
              }
            }
          }
        }
      }

      if ((jsonObject3 = jsonObject2.getObject(StringTable.STR_MODULES2)) != null
          && jsonObject3 instanceof JsonObject) {
        JsonObject jsonObject5 = (JsonObject) jsonObject3;
        Iterator iterator = this.fastHashMap.iterator();

        while (iterator.hasNext()) {
          CollectionPredicate item;
          if (((ClickGuiScreenActionConsumer)
                      (item = (CollectionPredicate) iterator.next()).object2)
                  .settingsColumnContainer
              != this.settingsColumnContainer) {
            FastArrayList fastArrayList3 =
                ((ClickGuiScreenActionConsumer) item.object2)
                    .numberSliderComponent.getFastArrayList();
            int count2 = 0;

            for (int index3 = fastArrayList3.getIndex(); count2 < index3; count2++) {
              Object moduleToggleCard;
              if ((moduleToggleCard = (GuiComponent) fastArrayList3.getObject(count2))
                  instanceof ModuleToggleCard) {
                ModuleToggleCard moduleToggleCard2 = (ModuleToggleCard) moduleToggleCard;
                Object jsonObject6;
                if ((jsonObject6 =
                            jsonObject5.getObject(moduleToggleCard2.moduleFactory.protectedString))
                        != null
                    && jsonObject6 instanceof JsonObject) {
                  JsonObject jsonObject7;
                  Object flag2;
                  if ((flag2 =
                              (jsonObject7 = (JsonObject) jsonObject6)
                                  .getObject(StringTable.STR_CONTEXTOPEN))
                          != null
                      && flag2 instanceof Boolean) {
                    moduleToggleCard2.getScrollableListContainer().applyBoolean((Boolean) flag2);
                  }

                  if ((moduleToggleCard = jsonObject7.getObject(StringTable.STR_CONTEXTWIDTH))
                          != null
                      && moduleToggleCard instanceof Number) {
                    moduleToggleCard2
                        .getScrollableListContainer()
                        .setFloat4(((Number) moduleToggleCard).floatValue());
                  }

                  if ((moduleToggleCard = jsonObject7.getObject(StringTable.STR_CONTEXTHEIGHT))
                      != null) {
                    if (moduleToggleCard instanceof Number) {
                      float floatValue;
                      if ((floatValue = ((Number) moduleToggleCard).floatValue()) > 16.0F) {
                        moduleToggleCard2.getScrollableListContainer().setFloat2(floatValue);
                      } else {
                        moduleToggleCard2
                            .getScrollableListContainer()
                            .setFloat2(moduleToggleCard2.getScrollableListContainer().getRed());
                      }
                    } else if (moduleToggleCard instanceof ProtectedString
                        && moduleToggleCard.equals(StringTable.STR_MAX)) {
                      moduleToggleCard2
                          .getScrollableListContainer()
                          .setFloat2(moduleToggleCard2.getScrollableListContainer().getRed());
                    }
                  }
                }
              }
            }
          }
        }
      }

      float floatValue2 = 0.0F;
      Object number5 = jsonObject2.getObject(StringTable.STR_SCALE2);
      Object number6;
      if ((number6 = jsonObject2.getObject(StringTable.STR_NEW_SCALE)) != null
          && number6 instanceof Number) {
        floatValue2 = ((Number) number6).floatValue();
      } else if (number5 != null && number5 instanceof Number) {
        float floatValue3 = ((Number) number5).floatValue();
        int intValue = ScaledResolutionAccess.getScaledResolutionAc().getInt();
        int intValue2 = ScaledResolutionAccess.getScaledResolutionAc().readInt();
        if (floatValue3 < 2.25F && intValue >= 4096 && intValue2 >= 2160) {
          floatValue3 = 2.25F;
        } else if (floatValue3 < 2.0F && intValue >= 2560 && intValue2 >= 1440) {
          floatValue3 = 2.0F;
        } else if (floatValue3 < 1.625F && intValue >= 1920 && intValue2 >= 1080) {
          floatValue3 = 1.625F;
        } else {
          floatValue3 = 1.375F;
        }

        floatValue2 = floatValue3;
      }

      if (floatValue2 == 0.0F) {
        floatValue2 = 1.625F;
      }

      this.moduleManager.guiActionListenerEntry.setDouble(floatValue2);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }

  public final JsonObject getJsonObject() {
    if (this.jsonObject == null) {
      this.jsonObject = new JsonObject();
    }

    JsonObject jsonObject2;
    if ((jsonObject2 = (JsonObject) this.jsonObject.getObject(StringTable.STR_GUI3)) == null) {
      jsonObject2 = new JsonObject();
    }

    this.jsonObject.createObject(StringTable.STR_GUI3, jsonObject2);

    for (CollectionPredicate collectionPredicate : this.fastHashMap) {
      JsonObject jsonObject3 = new JsonObject();
      SettingsColumnContainer settingsColumnContainer2 =
          ((ClickGuiScreenActionConsumer) collectionPredicate.object2).settingsColumnContainer;
      jsonObject3.createObject(StringTable.STR_X2, settingsColumnContainer2.getX());
      jsonObject3.createObject(StringTable.STR_Y2, settingsColumnContainer2.getY());
      if (settingsColumnContainer2.getWidth() != settingsColumnContainer2.getRed()) {
        jsonObject3.createObject(StringTable.STR_HEIGHT2, settingsColumnContainer2.getWidth());
      }

      if (settingsColumnContainer2.getZ2() != this.count) {
        jsonObject3.createObject(StringTable.STR_WIDTH2, settingsColumnContainer2.getZ2());
      }

      jsonObject3.createObject(StringTable.STR_OPEN, settingsColumnContainer2.hasActive());
      if (settingsColumnContainer2 != this.settingsColumnContainer) {
        jsonObject3.createObject(
            StringTable.STR_CANREORDER,
            ((ClickGuiScreenActionConsumer) collectionPredicate.object2)
                .numberSliderComponent.isValid());
        if (((ClickGuiScreenActionConsumer) collectionPredicate.object2)
            .numberSliderComponent.isActive7()) {
          jsonObject3.createObject(StringTable.STR_ORDER, StringTable.STR_ALPHABETICALLY);
        } else if (((ClickGuiScreenActionConsumer) collectionPredicate.object2)
            .numberSliderComponent.isActive6()) {
          jsonObject3.createObject(StringTable.STR_ORDER, StringTable.STR_NAMESIZE);
        } else {
          JsonArray jsonArray = new JsonArray();
          FastArrayList fastArrayList2 =
              ((ClickGuiScreenActionConsumer) collectionPredicate.object2)
                  .numberSliderComponent.readFastArrayList();

          for (int index2 = 0; index2 < fastArrayList2.getIndex(); index2++) {
            jsonArray.matchesObject(fastArrayList2.getObject(index2));
          }

          jsonObject3.createObject(StringTable.STR_ORDER, jsonArray);
        }
      }

      jsonObject2.createObject(collectionPredicate.object, jsonObject3);
    }

    JsonObject jsonObject4 = new JsonObject();
    Iterator iterator = this.fastHashMap.iterator();

    while (iterator.hasNext()) {
      CollectionPredicate item;
      if (((ClickGuiScreenActionConsumer) (item = (CollectionPredicate) iterator.next()).object2)
              .settingsColumnContainer
          != this.settingsColumnContainer) {
        FastArrayList fastArrayList3 =
            ((ClickGuiScreenActionConsumer) item.object2).numberSliderComponent.getFastArrayList();
        int count2 = 0;

        for (int index3 = fastArrayList3.getIndex(); count2 < index3; count2++) {
          GuiComponent moduleToggleCard;
          if ((moduleToggleCard = (GuiComponent) fastArrayList3.getObject(count2))
              instanceof ModuleToggleCard) {
            ModuleToggleCard moduleToggleCard2 = (ModuleToggleCard) moduleToggleCard;
            JsonObject jsonObject5 = new JsonObject();
            if (moduleToggleCard2.getScrollableListContainer().hasActive()) {
              jsonObject5.createObject(StringTable.STR_CONTEXTOPEN, Boolean.TRUE);
            }

            if (moduleToggleCard2.getScrollableListContainer().getZ2() != this.count) {
              jsonObject5.createObject(
                  StringTable.STR_CONTEXTWIDTH,
                  moduleToggleCard2.getScrollableListContainer().getZ2());
            }

            if (moduleToggleCard2.getScrollableListContainer().getWidth()
                != moduleToggleCard2.getScrollableListContainer().getRed()) {
              jsonObject5.createObject(
                  StringTable.STR_CONTEXTHEIGHT,
                  moduleToggleCard2.getScrollableListContainer().getWidth());
            }

            if (jsonObject5.getInt() > 0) {
              jsonObject4.createObject(
                  moduleToggleCard2.moduleFactory.protectedString, jsonObject5);
            }
          }
        }
      }
    }

    this.jsonObject.createObject(StringTable.STR_MODULES2, jsonObject4);
    if (this.clickGuiRootPanel != null) {
      this.jsonObject.findObject(StringTable.STR_SCALE2);
      this.jsonObject.createObject(
          StringTable.STR_NEW_SCALE, this.moduleManager.guiActionListenerEntry.getX());
    }

    return this.jsonObject;
  }

  private void applyModuleFactory(ModuleFactory module, FlexPanelContainer panel) {
    for (int settingIndex = 0; settingIndex < module.fastArrayList.getIndex(); settingIndex++) {
      Setting setting = (Setting) module.fastArrayList.getObject(settingIndex);
      FastArrayList components = (FastArrayList) this.fastHashMap2.getObject(setting);
      if (components == null) {
        continue;
      }
      for (int componentIndex = 0; componentIndex < components.getIndex(); componentIndex++) {
        GuiComponent component = (GuiComponent) components.getObject(componentIndex);
        if (isDescendantOf(component, panel)) {
          component.applyBoolean(matchesSettingOptions(setting, 0));
          component.setVisible(matchesSettingOptions(setting, 1));
        }
      }
    }
  }

  private static boolean isDescendantOf(GuiComponent component, GuiContainer ancestor) {
    for (GuiContainer parent = component.getGuiContainer();
        parent != null;
        parent = parent.getGuiContainer()) {
      if (parent == ancestor) {
        return true;
      }
    }
    return false;
  }

  private static boolean matchesSettingOptions(Setting setting, int kind) {
    if (setting.fastArrayList == null) {
      return true;
    }
    for (int index = 0; index < setting.fastArrayList.getIndex(); index++) {
      SettingOption option = (SettingOption) setting.fastArrayList.getObject(index);
      if (option.kind == kind && !option.isActive()) {
        return false;
      }
    }
    return true;
  }

  private void applySetting(Setting setting, GuiComponent guiComponent) {
    FastArrayList fastArrayList2;
    if ((fastArrayList2 = (FastArrayList) this.fastHashMap2.getObject(setting)) == null) {
      fastArrayList2 = new FastArrayList(2);
      this.fastHashMap2.createObject(setting, fastArrayList2);
    }

    if (!fastArrayList2.supportsObject(guiComponent)) {
      fastArrayList2.matchesObject(guiComponent);
    }
  }

  private void applyModuleFactory(
      ModuleFactory moduleFactory,
      ModuleToggleCard moduleToggleCard,
      HueSaturationPanel hueSaturationPanel2,
      ScrollableListContainer scrollableListContainer2,
      Setting intSetting,
      SettingRowPanel settingRowPanel2,
      int intValue,
      int intValue2,
      FastArrayList fastArrayList2) {
    if (intSetting instanceof IntSetting) {
      IntSetting intSetting2 = (IntSetting) intSetting;
      ListItemComponent listItemComponent5;
      (listItemComponent5 =
              new ListItemComponent(4.0F, 0.0F, settingRowPanel2.getZ2() - intValue, 12.0F))
          .setAbstractFontRender(this.bitmapFontRenderer3);
      listItemComponent5.applyClickGuiTheme(this.clickGuiTheme7);
      listItemComponent5.setInt(7);
      if (intSetting2.isActive()) {
        listItemComponent5.setProtectedCharSeque(
            new ProtectedStringBuilder(intSetting2.protectedString2)
                .appendProtectedCharSeque(StringTable.STR_COLON_SPACE)
                .appendProtectedCharSeque(intSetting2.protectedString4));
      } else {
        listItemComponent5.setProtectedCharSeque(
            new ProtectedStringBuilder(intSetting2.protectedString2)
                .appendProtectedCharSeque(StringTable.STR_COLON_SPACE)
                .appendString(Integer.toString(intSetting2.getIndex())));
      }

      CategoryHeaderLabel categoryHeaderLabel;
      (categoryHeaderLabel = new CategoryHeaderLabel(settingRowPanel2.getZ2() - intValue))
          .setClickGuiTheme4(this.clickGuiTheme4);
      categoryHeaderLabel.setClickGuiTheme2(this.clickGuiTheme4);
      categoryHeaderLabel.setIndex18(intSetting2.length);
      categoryHeaderLabel.setIndex19(intSetting2.size);
      categoryHeaderLabel.applyInt(intSetting2.getIndex());
      if (intSetting2.protectedString3 != null) {
        categoryHeaderLabel.protectedString = intSetting2.protectedString3;
        listItemComponent5.protectedString = intSetting2.protectedString3;
      }

      categoryHeaderLabel.setInt(7);
      IntSettingAction intSettingAction =
          new IntSettingAction(this, categoryHeaderLabel, listItemComponent5);
      fastArrayList2.matchesObject(
          new ClickGuiScreenActionPredicate(intSettingAction, intSetting2.fastArrayList2));
      intSetting2.fastArrayList2.matchesObject(intSettingAction);
      categoryHeaderLabel.setIntSettingActionAdapter(
          new IntSettingActionAdapter(this, intSetting2, intSettingAction, listItemComponent5));
      settingRowPanel2.matchesGuiComponent(listItemComponent5);
      settingRowPanel2.matchesGuiComponent(categoryHeaderLabel);
      this.applySetting(intSetting2, listItemComponent5);
      this.applySetting(intSetting2, categoryHeaderLabel);
    } else if (intSetting instanceof RangeIntSetting) {
      RangeIntSetting rangeIntSetting = (RangeIntSetting) intSetting;
      ListItemComponent listItemComponent6;
      (listItemComponent6 =
              new ListItemComponent(4.0F, 0.0F, settingRowPanel2.getZ2() - intValue, 12.0F))
          .setAbstractFontRender(this.bitmapFontRenderer3);
      listItemComponent6.applyClickGuiTheme(this.clickGuiTheme7);
      listItemComponent6.setInt(7);
      if (rangeIntSetting.isActive()) {
        listItemComponent6.setProtectedCharSeque(
            new ProtectedStringBuilder(rangeIntSetting.protectedString2)
                .appendProtectedCharSeque(StringTable.STR_COLON_SPACE)
                .appendString(Integer.toString(rangeIntSetting.getIndex())));
      } else {
        listItemComponent6.setProtectedCharSeque(
            new ProtectedStringBuilder(rangeIntSetting.protectedString2)
                .appendProtectedCharSeque(StringTable.STR_COLON_SPACE)
                .appendString(Integer.toString(rangeIntSetting.getIndex()))
                .appendProtectedCharSeque(StringTable.STR_SYMBOL_7DB3)
                .appendString(Integer.toString(rangeIntSetting.getCount())));
      }

      SettingSubtitleLabel settingSubtitleLabel;
      (settingSubtitleLabel = new SettingSubtitleLabel(settingRowPanel2.getZ2() - intValue))
          .setClickGuiTheme4(this.clickGuiTheme4);
      settingSubtitleLabel.setClickGuiTheme2(this.clickGuiTheme4);
      settingSubtitleLabel.setIndex19(rangeIntSetting.offset);
      settingSubtitleLabel.setIndex20(rangeIntSetting.capacity);
      settingSubtitleLabel.applyInt(rangeIntSetting.getIndex());
      settingSubtitleLabel.onInt(rangeIntSetting.getCount());
      if (rangeIntSetting.protectedString3 != null) {
        settingSubtitleLabel.protectedString = rangeIntSetting.protectedString3;
        listItemComponent6.protectedString = rangeIntSetting.protectedString3;
      }

      settingSubtitleLabel.setInt(7);
      RangeIntSettingAction rangeIntSettingAction =
          new RangeIntSettingAction(this, settingSubtitleLabel, listItemComponent6);
      fastArrayList2.matchesObject(
          new ClickGuiScreenActionPredicate(rangeIntSettingAction, rangeIntSetting.fastArrayList2));
      rangeIntSetting.fastArrayList2.matchesObject(rangeIntSettingAction);
      settingSubtitleLabel.setRangeIntSettingActionAdapt(
          new RangeIntSettingActionAdapter(
              this, rangeIntSetting, rangeIntSettingAction, listItemComponent6));
      settingRowPanel2.matchesGuiComponent(listItemComponent6);
      settingRowPanel2.matchesGuiComponent(settingSubtitleLabel);
      this.applySetting(rangeIntSetting, listItemComponent6);
      this.applySetting(rangeIntSetting, settingSubtitleLabel);
    } else if (intSetting instanceof PrecisionFloatSetting) {
      PrecisionFloatSetting precisionFloatSetting = (PrecisionFloatSetting) intSetting;
      ListItemComponent listItemComponent7;
      (listItemComponent7 =
              new ListItemComponent(4.0F, 0.0F, settingRowPanel2.getZ2() - intValue, 12.0F))
          .setAbstractFontRender(this.bitmapFontRenderer3);
      listItemComponent7.applyClickGuiTheme(this.clickGuiTheme7);
      listItemComponent7.setInt(7);
      ProtectedStringBuilder builder;
      if ((builder = new ProtectedStringBuilder(precisionFloatSetting.protectedString2)).getInt()
          > 0) {
        builder.appendProtectedCharSeque(StringTable.STR_COLON_SPACE);
      }

      ProtectedString text = builder.getProtectedString();
      if (precisionFloatSetting.isActive()) {
        if (precisionFloatSetting.active) {
          listItemComponent7.setProtectedCharSeque(
              new ProtectedStringBuilder(text)
                  .appendString(Float.toString(precisionFloatSetting.getX()))
                  .appendChar('%'));
        } else {
          listItemComponent7.setProtectedCharSeque(
              new ProtectedStringBuilder(text)
                  .appendString(Float.toString(precisionFloatSetting.getX())));
        }
      } else if (precisionFloatSetting.active) {
        listItemComponent7.setProtectedCharSeque(
            new ProtectedStringBuilder(text)
                .appendString(Float.toString(precisionFloatSetting.getX()))
                .appendProtectedCharSeque(StringTable.STR_SYMBOL_7DB3)
                .appendString(Float.toString(precisionFloatSetting.getY()))
                .appendChar('%'));
      } else {
        listItemComponent7.setProtectedCharSeque(
            new ProtectedStringBuilder(text)
                .appendString(Float.toString(precisionFloatSetting.getX()))
                .appendProtectedCharSeque(StringTable.STR_SYMBOL_7DB3)
                .appendString(Float.toString(precisionFloatSetting.getY())));
      }

      SettingTitleLabel settingTitleLabel;
      (settingTitleLabel = new SettingTitleLabel(settingRowPanel2.getZ2() - intValue))
          .setClickGuiTheme4(this.clickGuiTheme4);
      settingTitleLabel.setClickGuiTheme2(this.clickGuiTheme4);
      settingTitleLabel.setMinZ(precisionFloatSetting.yaw);
      settingTitleLabel.setMaxX(precisionFloatSetting.height);
      settingTitleLabel.setFloat9(precisionFloatSetting.getX());
      settingTitleLabel.setFloat10(precisionFloatSetting.getY());
      if (precisionFloatSetting.getPitch() > 0.0F) {
        settingTitleLabel.progress = precisionFloatSetting.getPitch();
      }

      if (precisionFloatSetting.getScale() > 0.0F) {
        settingTitleLabel.opacity = precisionFloatSetting.getScale();
      }

      settingTitleLabel.setInt(7);
      if (precisionFloatSetting.active) {
        settingTitleLabel.applyInt(1);
      } else {
        settingTitleLabel.applyInt(precisionFloatSetting.getIndex());
      }

      PrecisionFloatSettingAction precisionFloatSettingAction =
          new PrecisionFloatSettingAction(
              this, settingTitleLabel, precisionFloatSetting, listItemComponent7, text);
      fastArrayList2.matchesObject(
          new ClickGuiScreenActionPredicate(
              precisionFloatSettingAction, precisionFloatSetting.fastArrayList2));
      precisionFloatSetting.fastArrayList2.matchesObject(precisionFloatSettingAction);
      settingTitleLabel.setPrecisionFloatSettingActio(
          new PrecisionFloatSettingActionAdapter(
              this, precisionFloatSetting, precisionFloatSettingAction, listItemComponent7, text));
      settingRowPanel2.matchesGuiComponent(listItemComponent7);
      settingRowPanel2.matchesGuiComponent(settingTitleLabel);
      this.applySetting(precisionFloatSetting, listItemComponent7);
      this.applySetting(precisionFloatSetting, settingTitleLabel);
    } else if (intSetting instanceof FloatSetting) {
      FloatSetting floatSetting = (FloatSetting) intSetting;
      ListItemComponent listItemComponent8;
      (listItemComponent8 =
              new ListItemComponent(4.0F, 0.0F, settingRowPanel2.getZ2() - intValue, 12.0F))
          .setAbstractFontRender(this.bitmapFontRenderer3);
      listItemComponent8.applyClickGuiTheme(this.clickGuiTheme7);
      listItemComponent8.setInt(7);
      ModuleHeaderLabel moduleHeaderLabel;
      (moduleHeaderLabel = new ModuleHeaderLabel(settingRowPanel2.getZ2() - intValue))
          .setClickGuiTheme4(this.clickGuiTheme4);
      moduleHeaderLabel.setClickGuiTheme2(this.clickGuiTheme4);
      moduleHeaderLabel.setRange((float) floatSetting.readDouble());
      moduleHeaderLabel.setDistance((float) floatSetting.getDouble());
      moduleHeaderLabel.setFloat10((float) floatSetting.buildDouble());
      if (floatSetting.active) {
        moduleHeaderLabel.applyInt(1);
      } else {
        moduleHeaderLabel.applyInt(3);
      }

      moduleHeaderLabel.setInt(7);
      if (floatSetting.isActive()) {
        listItemComponent8.setProtectedCharSeque(
            new ProtectedStringBuilder(floatSetting.protectedString2)
                .appendProtectedCharSeque(StringTable.STR_COLON_SPACE)
                .appendProtectedCharSeque(floatSetting.protectedString4));
      } else if (floatSetting.active) {
        listItemComponent8.setProtectedCharSeque(
            new ProtectedStringBuilder(floatSetting.protectedString2)
                .appendProtectedCharSeque(StringTable.STR_COLON_SPACE)
                .appendFloat(moduleHeaderLabel.getSpeed())
                .appendChar('%'));
      } else {
        listItemComponent8.setProtectedCharSeque(
            new ProtectedStringBuilder(floatSetting.protectedString2)
                .appendProtectedCharSeque(StringTable.STR_COLON_SPACE)
                .appendFloat(moduleHeaderLabel.getSpeed()));
      }

      ClickGuiNumberSettingAction clickGuiNumberSettingAction =
          new ClickGuiNumberSettingAction(this, moduleHeaderLabel, listItemComponent8);
      fastArrayList2.matchesObject(
          new ClickGuiScreenActionPredicate(
              clickGuiNumberSettingAction, floatSetting.fastArrayList2));
      floatSetting.fastArrayList2.matchesObject(clickGuiNumberSettingAction);
      moduleHeaderLabel.setClickGuiNumberSettingActio(
          new ClickGuiNumberSettingActionAdapter(
              this,
              floatSetting,
              clickGuiNumberSettingAction,
              listItemComponent8,
              moduleHeaderLabel));
      settingRowPanel2.matchesGuiComponent(listItemComponent8);
      settingRowPanel2.matchesGuiComponent(moduleHeaderLabel);
      this.applySetting(floatSetting, listItemComponent8);
      this.applySetting(floatSetting, moduleHeaderLabel);
    } else if (intSetting instanceof DoubleSetting) {
      DoubleSetting doubleSetting = (DoubleSetting) intSetting;
      ListItemComponent listItemComponent9;
      (listItemComponent9 =
              new ListItemComponent(4.0F, 0.0F, settingRowPanel2.getZ2() - intValue, 12.0F))
          .setAbstractFontRender(this.bitmapFontRenderer3);
      listItemComponent9.applyClickGuiTheme(this.clickGuiTheme7);
      listItemComponent9.setInt(7);
      if (doubleSetting.isActive()) {
        listItemComponent9.setProtectedCharSeque(
            new ProtectedStringBuilder(doubleSetting.protectedString2)
                .appendProtectedCharSeque(StringTable.STR_COLON_SPACE)
                .appendProtectedCharSeque(doubleSetting.protectedString4));
      } else {
        listItemComponent9.setProtectedCharSeque(
            new ProtectedStringBuilder(doubleSetting.protectedString2)
                .appendProtectedCharSeque(StringTable.STR_COLON_SPACE)
                .appendString(Double.toString(doubleSetting.getX())));
      }

      SettingDescriptionLabel settingDescriptionLabel;
      (settingDescriptionLabel = new SettingDescriptionLabel(settingRowPanel2.getZ2() - intValue))
          .setClickGuiTheme4(this.clickGuiTheme4);
      settingDescriptionLabel.setClickGuiTheme2(this.clickGuiTheme4);
      settingDescriptionLabel.setDouble(doubleSetting.z);
      settingDescriptionLabel.applyDouble(doubleSetting.minX);
      settingDescriptionLabel.onDouble(doubleSetting.getX());
      settingDescriptionLabel.refresh();
      settingDescriptionLabel.setInt(7);
      ClickGuiNumberSettingActionHandler clickGuiNumberSettingActionHandler =
          new ClickGuiNumberSettingActionHandler(this, settingDescriptionLabel, listItemComponent9);
      fastArrayList2.matchesObject(
          new ClickGuiScreenActionPredicate(
              clickGuiNumberSettingActionHandler, doubleSetting.fastArrayList2));
      doubleSetting.fastArrayList2.matchesObject(clickGuiNumberSettingActionHandler);
      settingDescriptionLabel.setClickGuiNumberSettingActio(
          new ClickGuiNumberSettingActionDelegate(
              this, doubleSetting, clickGuiNumberSettingActionHandler, listItemComponent9));
      settingRowPanel2.matchesGuiComponent(listItemComponent9);
      settingRowPanel2.matchesGuiComponent(settingDescriptionLabel);
      this.applySetting(doubleSetting, listItemComponent9);
      this.applySetting(doubleSetting, settingDescriptionLabel);
    } else if (intSetting instanceof BooleanSetting) {
      BooleanSetting booleanSetting = (BooleanSetting) intSetting;
      CheckboxComponent checkboxComponent12;
      (checkboxComponent12 =
              new CheckboxComponent(0.0F, 0.0F, settingRowPanel2.getZ2() - intValue, 14.0F))
          .setAbstractFontRender(this.bitmapFontRenderer3);
      checkboxComponent12.applyClickGuiTheme(this.clickGuiTheme7);
      checkboxComponent12.setClickGuiTheme3(this.clickGuiTheme4);
      checkboxComponent12.setClickGuiTheme2(ClickGuiTheme.CLICK_GUI_THEME5);
      checkboxComponent12.setBoolean(booleanSetting.isActive());
      checkboxComponent12.setProtectedCharSeque(booleanSetting.protectedString2);
      if (booleanSetting.protectedString3 != null) {
        checkboxComponent12.protectedString = booleanSetting.protectedString3;
      }

      BooleanSettingAction booleanSettingAction =
          new BooleanSettingAction(this, checkboxComponent12);
      fastArrayList2.matchesObject(
          new ClickGuiScreenActionPredicate(booleanSettingAction, booleanSetting.fastArrayList2));
      booleanSetting.fastArrayList2.matchesObject(booleanSettingAction);
      checkboxComponent12.setCheckboxComponentEntry(
          new BooleanSettingActionAdapter(
              this,
              booleanSetting,
              booleanSettingAction,
              moduleFactory,
              scrollableListContainer2,
              moduleToggleCard));
      settingRowPanel2.matchesGuiComponent(checkboxComponent12);
      this.applySetting(booleanSetting, checkboxComponent12);
    } else if (intSetting instanceof ModeSetting) {
      ModeSetting modeSetting;
      if ((modeSetting = (ModeSetting) intSetting).visible) {
        FlexPanelContainer flexPanelContainer7 = null;
        ComboBoxComponent comboBoxComponent2;
        if (modeSetting.initialized) {
          (flexPanelContainer7 =
                  new FlexPanelContainer(0.0F, 0.0F, settingRowPanel2.getZ2() - intValue, 17.0F))
              .setInt(7);
          float floatValue =
              (float)
                  (this.bitmapFontRenderer3.getInt(modeSetting.protectedString2)
                      / this.bitmapFontRenderer3.getX());
          ListItemComponent listItemComponent10;
          (listItemComponent10 = new ListItemComponent(4.0F, 2.0F, floatValue, 12.0F))
              .setAbstractFontRender(this.bitmapFontRenderer3);
          listItemComponent10.applyClickGuiTheme(this.clickGuiTheme7);
          listItemComponent10.setInt(3);
          listItemComponent10.setProtectedCharSeque(modeSetting.protectedString2);
          flexPanelContainer7.matchesGuiComponent(listItemComponent10);
          comboBoxComponent2 =
              new ComboBoxComponent(
                  floatValue + 5.0F,
                  0.0F,
                  settingRowPanel2.getZ2() - 5.0F - intValue - floatValue,
                  17.0F);
        } else {
          comboBoxComponent2 =
              new ComboBoxComponent(0.0F, 0.0F, settingRowPanel2.getZ2() - intValue, 17.0F);
        }

        comboBoxComponent2.setAbstractFontRender(this.bitmapFontRenderer3);
        comboBoxComponent2.applyClickGuiTheme(this.clickGuiTheme7);
        comboBoxComponent2.setInt(7);
        byte total = 0;

        for (int protectedStringIndex = 0;
            protectedStringIndex < modeSetting.protectedStrings.length;
            protectedStringIndex++) {
          if (modeSetting.matchesInt(protectedStringIndex)) {
            total += 16;
          }
        }

        ComboDropdownList comboDropdownList;
        (comboDropdownList =
                new ComboDropdownList(comboBoxComponent2, 20.0F, comboBoxComponent2.getZ2(), total))
            .setInt(7);
        comboDropdownList.setClickGuiTheme(this.clickGuiTheme3);
        float total2 = 0.0F;

        for (int protectedStringIndex2 = 0;
            protectedStringIndex2 < modeSetting.protectedStrings.length;
            protectedStringIndex2++) {
          if (modeSetting.matchesInt(protectedStringIndex2)) {
            ComboOptionItem comboOptionItem;
            (comboOptionItem = new ComboOptionItem(total2, comboDropdownList.getZ2())).setInt(7);
            comboOptionItem.setClickGuiTheme(this.clickGuiTheme6);
            comboOptionItem.setAbstractFontRender(this.bitmapFontRenderer3);
            comboOptionItem.applyClickGuiTheme(this.clickGuiTheme7);
            comboOptionItem.setDialogModalOverlay(new DialogModalOverlay(5.0F, 0.0F, 5.0F, 0.0F));
            comboOptionItem.setProtectedCharSeque(
                modeSetting.protectedStrings[protectedStringIndex2]);
            comboDropdownList.matchesComboOptionItem(comboOptionItem);
            total2 += 16.0F;
          }
        }

        comboBoxComponent2.reset6();
        comboBoxComponent2.setClickGuiTheme(this.clickGuiTheme6);
        comboBoxComponent2.matchesGuiComponent(comboDropdownList);
        comboBoxComponent2.setComboDropdownList(comboDropdownList);
        if (modeSetting.isActive()) {
          comboBoxComponent2.setProtectedString(modeSetting.readProtectedString());
        } else {
          comboBoxComponent2.applyInt(modeSetting.getInt());
        }

        ModeSettingAction modeSettingAction = new ModeSettingAction(this, comboBoxComponent2);
        fastArrayList2.matchesObject(
            new ClickGuiScreenActionPredicate(modeSettingAction, modeSetting.fastArrayList2));
        modeSetting.fastArrayList2.matchesObject(modeSettingAction);
        comboBoxComponent2.setClickGuiScreenActionEntryA(
            new ModeSettingActionAdapter(
                this,
                modeSetting,
                comboBoxComponent2,
                modeSettingAction,
                moduleFactory,
                scrollableListContainer2,
                moduleToggleCard));
        if (flexPanelContainer7 != null) {
          flexPanelContainer7.matchesGuiComponent(comboBoxComponent2);
          settingRowPanel2.matchesGuiComponent(flexPanelContainer7);
          this.applySetting(modeSetting, flexPanelContainer7);
        } else {
          settingRowPanel2.matchesGuiComponent(comboBoxComponent2);
          this.applySetting(modeSetting, comboBoxComponent2);
        }
      } else {
        int sum = modeSetting.protectedStrings.length * 15 + 3;
        CheckableToggleRow checkableToggleRow;
        (checkableToggleRow = new CheckableToggleRow(settingRowPanel2.getZ2() - intValue, sum))
            .setReady(modeSetting.active);
        byte total3 = 0;

        for (int protectedStringIndex3 = 0;
            protectedStringIndex3 < modeSetting.protectedStrings.length;
            protectedStringIndex3++) {
          CheckboxComponent checkboxComponent13;
          (checkboxComponent13 =
                  new CheckboxComponent(0.0F, total3, settingRowPanel2.getZ2() - intValue, 14.0F))
              .setAbstractFontRender(this.bitmapFontRenderer3);
          checkboxComponent13.setClickGuiTheme3(this.clickGuiTheme4);
          checkboxComponent13.setProtectedCharSeque(
              modeSetting.protectedStrings[protectedStringIndex3]);
          checkboxComponent13.reset5();
          checkableToggleRow.matchesCheckboxComponent(checkboxComponent13);
          total3 += 16;
        }

        checkableToggleRow.supportsInt(modeSetting.getInt());
        ClickGuiModeSettingAction clickGuiModeSettingAction =
            new ClickGuiModeSettingAction(this, checkableToggleRow);
        fastArrayList2.matchesObject(
            new ClickGuiScreenActionPredicate(
                clickGuiModeSettingAction, modeSetting.fastArrayList2));
        modeSetting.fastArrayList2.matchesObject(clickGuiModeSettingAction);
        checkableToggleRow.setClickGuiModeSettingActionA(
            new ClickGuiModeSettingActionAdapter(
                this,
                modeSetting,
                clickGuiModeSettingAction,
                moduleFactory,
                scrollableListContainer2,
                moduleToggleCard));
        this.applySetting(modeSetting, checkableToggleRow);
        settingRowPanel2.matchesGuiComponent(checkableToggleRow);
      }
    } else if (intSetting instanceof EmptySetting) {
      throw new NullPointerException();
    } else if (intSetting instanceof ColorSetting) {
      ColorSetting colorSetting = (ColorSetting) intSetting;
      int intValue3 =
          (int)
              MathHelper.getLong(
                  this.bitmapFontRenderer3.getInt(colorSetting.protectedString2)
                      / this.bitmapFontRenderer3.getX());

      for (int index2 = 0; index2 < moduleFactory.fastArrayList.getIndex(); index2++) {
        Setting colorSetting2 = (Setting) moduleFactory.fastArrayList.getObject(index2);
        if ((intValue2 == 1 ? intSetting.kind == 0 || intSetting.kind == 1 : intSetting.kind == 0)
            && colorSetting2 instanceof ColorSetting) {
          ColorSetting colorSetting3 = (ColorSetting) colorSetting2;
          int intValue4;
          if (colorSetting.color == colorSetting3.color
              && colorSetting.color != 0
              && (intValue4 =
                      (int)
                          MathHelper.getLong(
                              this.bitmapFontRenderer3.getInt(colorSetting2.protectedString2)
                                  / this.bitmapFontRenderer3.getX()))
                  > intValue3) {
            intValue3 = intValue4;
          }
        }
      }

      float sum2 =
          (float)
                  (this.bitmapFontRenderer3.getInt(colorSetting.protectedString2)
                      / this.bitmapFontRenderer3.getX())
              + 5.0F;
      ListItemComponent listItemComponent11;
      (listItemComponent11 = new ListItemComponent(0.0F, 0.0F, sum2, 16.0F))
          .setAbstractFontRender(this.bitmapFontRenderer3);
      listItemComponent11.applyClickGuiTheme(this.clickGuiTheme7);
      listItemComponent11.setInt(3);
      listItemComponent11.reset6();
      listItemComponent11.setProtectedCharSeque(colorSetting.protectedString2);
      ColorPickerDialogComponent colorPickerDialogComponent;
      (colorPickerDialogComponent = new ColorPickerDialogComponent(117.0F, 117.0F)).setInt(15);
      colorPickerDialogComponent.setAbstractFontRender(this.bitmapFontRenderer3);
      colorPickerDialogComponent.applyClickGuiTheme(this.clickGuiTheme7);
      colorPickerDialogComponent.applyInt(
          colorSetting.getCount(),
          colorSetting.getSize(),
          colorSetting.getLength(),
          colorSetting.getIndex());
      ClickGuiColorSettingActionStrategy clickGuiColorSettingActionStrategy =
          new ClickGuiColorSettingActionStrategy(this, colorPickerDialogComponent);
      fastArrayList2.matchesObject(
          new ClickGuiScreenActionPredicate(
              clickGuiColorSettingActionStrategy, colorSetting.fastArrayList2));
      colorSetting.fastArrayList2.matchesObject(clickGuiColorSettingActionStrategy);
      colorPickerDialogComponent.setColorHexInputActionEntry(
          new ClickGuiColorSettingActionAccessor(
              this, colorSetting, clickGuiColorSettingActionStrategy));
      FlexPanelContainer flexPanelContainer8 =
          new FlexPanelContainer(4.0F, 0.0F, settingRowPanel2.getZ2() - intValue, 16.0F);
      ColorSwatchButton colorSwatchButton;
      (colorSwatchButton = new ColorSwatchButton(intValue3 + 4, 0.0F)).cancelled = true;
      FlowContainerComponent flowContainerComponent = new FlowContainerComponent((byte) 0);
      AccountStatusHeader accountStatusHeader;
      (accountStatusHeader =
              new AccountStatusHeader(0.0F, 3.0F, 3.0F, ClickGuiTheme.CLICK_GUI_THEME4))
          .update();
      flowContainerComponent.setAccountStatusHeade(accountStatusHeader);
      flowContainerComponent.matchesGuiComponent(colorPickerDialogComponent);
      flowContainerComponent.setClickGuiTheme(this.clickGuiTheme3);
      flowContainerComponent.setFloat8(120.0F);
      flowContainerComponent.setFloat7(120.0F);
      flowContainerComponent.setFloat6(300.0F);
      flowContainerComponent.setFloat5(300.0F);
      colorPickerDialogComponent.setColorSwatchButton(colorSwatchButton);
      colorSwatchButton.setFlowContainerCompo(flowContainerComponent);
      colorSwatchButton.applyInt(
          colorPickerDialogComponent.getIndex19(),
          colorPickerDialogComponent.getIndex20(),
          colorPickerDialogComponent.getIndex21(),
          colorPickerDialogComponent.getIndex22());
      flexPanelContainer8.matchesGuiComponent(listItemComponent11);
      flexPanelContainer8.matchesGuiComponent(colorSwatchButton);
      this.applySetting(colorSetting, flexPanelContainer8);
      settingRowPanel2.matchesGuiComponent(flexPanelContainer8);
    } else if (!(intSetting instanceof ArgbColorSetting)) {
      if (intSetting instanceof MultiSelectSetting) {
        MultiSelectSetting multiSelectSetting = (MultiSelectSetting) intSetting;
        OptionLabelItem optionLabelItem;
        (optionLabelItem = new OptionLabelItem(settingRowPanel2.getZ2() - intValue)).applyInt(1);
        optionLabelItem.setAbstractFontRender(this.bitmapFontRenderer3);
        optionLabelItem.applyClickGuiTheme(this.clickGuiTheme7);
        optionLabelItem.setInt(7);
        optionLabelItem.setProtectedCharSeque(multiSelectSetting.protectedString2);
        this.applySetting(multiSelectSetting, optionLabelItem);
        settingRowPanel2.matchesGuiComponent(optionLabelItem);
      } else if (intSetting instanceof KeybindSetting) {
        KeybindSetting keybindSetting = (KeybindSetting) intSetting;
        BindInputField bindInputField;
        (bindInputField = new BindInputField(keybindSetting, 0.0F, 0.0F, settingRowPanel2.getZ2()))
                .initialized =
            keybindSetting.isVisible();
        bindInputField.setClickGuiTheme2(this.clickGuiTheme7);
        if (settingRowPanel2.getWidth() == 0.0F) {
          bindInputField.dispatch(0.0F, 0.0F);
        } else {
          bindInputField.dispatch(0.0F, settingRowPanel2.getWidth() + 2.0F);
        }

        ClickGuiNONEAction clickGuiNONEAction = new ClickGuiNONEAction(this, bindInputField);
        fastArrayList2.matchesObject(
            new ClickGuiScreenActionPredicate(clickGuiNONEAction, keybindSetting.fastArrayList2));
        keybindSetting.fastArrayList2.matchesObject(clickGuiNONEAction);
        bindInputField.setAbstractFontRender(this.bitmapFontRenderer3);
        ProtectedString none;
        if (keybindSetting.getKeyNameRegistry() == null) {
          none = StringTable.STR_NONE;
        } else {
          none = keybindSetting.getKeyNameRegistry().protectedString2;
        }

        ProtectedStringBuilder builder2;
        (builder2 = new ProtectedStringBuilder())
            .appendProtectedCharSeque(keybindSetting.protectedString2);
        builder2.appendProtectedCharSeque(StringTable.STR_COLON_SPACE);
        builder2.appendProtectedCharSeque(none);
        bindInputField.setProtectedCharSeque(builder2);
        bindInputField.setClickGuiTheme(new ClickGuiTheme(160, 160, 160, 100));
        bindInputField.setInt(13);
        this.applySetting(keybindSetting, bindInputField);
        settingRowPanel2.matchesGuiComponent(bindInputField);
      } else if (intSetting instanceof BlockListSetting) {
        BlockListSetting blockListSetting = (BlockListSetting) intSetting;
        TextFieldComponent textFieldComponent2;
        (textFieldComponent2 = new TextFieldComponent(0.0F, 0.0F, settingRowPanel2.getZ2(), 12.0F))
            .applyClickGuiTheme(this.clickGuiTheme7);
        if (settingRowPanel2.getWidth() == 0.0F) {
          textFieldComponent2.dispatch(0.0F, 0.0F);
        } else {
          textFieldComponent2.dispatch(0.0F, settingRowPanel2.getWidth() + 2.0F);
        }

        BlockListSettingAction blockListSettingAction =
            new BlockListSettingAction(this, textFieldComponent2);
        fastArrayList2.matchesObject(
            new ClickGuiScreenActionPredicate(
                blockListSettingAction, blockListSetting.fastArrayList2));
        blockListSetting.fastArrayList2.matchesObject(blockListSettingAction);
        textFieldComponent2.setAbstractFontRender(this.bitmapFontRenderer3);
        textFieldComponent2.applyProtectedCharSeque(blockListSetting.getProtectedString());
        textFieldComponent2.setInt(13);
        textFieldComponent2.colorHexInputActionEntryAd =
            new ClickGuiScreenActionNode(this, blockListSetting, blockListSettingAction);
        this.applySetting(blockListSetting, textFieldComponent2);
        settingRowPanel2.matchesGuiComponent(textFieldComponent2);
      } else if (intSetting instanceof ChatColorSetting) {
        ChatColorSetting chatColorSetting = (ChatColorSetting) intSetting;
        FlexPanelContainer flexPanelContainer9 =
            new FlexPanelContainer(0.0F, 0.0F, settingRowPanel2.getZ2(), 80.0F);
        byte total4 = 0;
        byte total5 = 0;
        FastArrayList fastArrayList3 = new FastArrayList(16);
        ChatColorSettingAction chatColorSettingAction =
            new ChatColorSettingAction(this, fastArrayList3);
        fastArrayList2.matchesObject(
            new ClickGuiScreenActionPredicate(
                chatColorSettingAction, chatColorSetting.fastArrayList2));
        chatColorSetting.fastArrayList2.matchesObject(chatColorSettingAction);

        for (int iNTSIndex = 0; iNTSIndex < 16; iNTSIndex++) {
          if (iNTSIndex % 5 == 0 && iNTSIndex > 0) {
            total5 += 20;
            total4 = 0;
          }

          CheckboxComponent checkboxComponent14 =
              new CheckboxComponent(total4, total5, 18.0F, 18.0F);
          total4 += 20;
          checkboxComponent14.setClickGuiTheme8(
              ClickGuiTheme.getClickGuiTheme(ChatColorSetting.INTS[iNTSIndex]));
          checkboxComponent14.setClickGuiTheme3(
              ClickGuiTheme.getClickGuiTheme(ChatColorSetting.INTS[iNTSIndex]));
          checkboxComponent14.setClickGuiTheme2(new ClickGuiTheme(0.12F, 0.12F, 0.12F, 1.0F));
          checkboxComponent14.protectedString = ChatColorSetting.PROTECTED_STRINGS[iNTSIndex];
          checkboxComponent14.setBoolean(
              chatColorSetting.supportsInt(ChatColorSetting.INTS[iNTSIndex]));
          ChatColorSettingActionAdapter chatColorSettingActionAdapter =
              new ChatColorSettingActionAdapter(
                  this, chatColorSetting, iNTSIndex, chatColorSettingAction);
          checkboxComponent14.setCheckboxComponentEntry(chatColorSettingActionAdapter);
          flexPanelContainer9.matchesGuiComponent(checkboxComponent14);
          fastArrayList3.matchesObject(checkboxComponent14);
        }

        this.applySetting(chatColorSetting, flexPanelContainer9);
        settingRowPanel2.matchesGuiComponent(flexPanelContainer9);
      } else {
        if (intSetting instanceof KeybindListSetting) {
          KeybindListSetting keybindListSetting = (KeybindListSetting) intSetting;
          FlexPanelContainer flexPanelContainer10;
          (flexPanelContainer10 =
                  new FlexPanelContainer(0.0F, 0.0F, settingRowPanel2.getZ2() - intValue, 16.0F))
              .setInt(7);
          TextFieldComponent textFieldComponent3;
          (textFieldComponent3 =
                  new TextFieldComponent(
                      0.0F, 0.0F, settingRowPanel2.getZ2() - intValue - 18.0F, 16.0F))
              .setInt(7);
          IconToggleButton iconToggleButton;
          (iconToggleButton = new IconToggleButton(settingRowPanel2.getZ2() - intValue - 16.0F))
                  .index18 =
              10;
          iconToggleButton.setInt(6);
          iconToggleButton.onClickGuiTheme(this.clickGuiTheme4);
          iconToggleButton.applyClickGuiTheme(this.clickGuiTheme7);
          iconToggleButton.setClickGuiTheme2(new ClickGuiTheme(1.0F, 1.0F, 1.0F, 0.2F));
          iconToggleButton.protectedString2 = StringTable.STR_SHOW_ONLY_SELECTED;
          BlockPickerComponent blockPickerCompone;
          if ((blockPickerCompone =
                  BlockPickerComponent.createBlockPickerCompone(
                      this.moduleManager, 0.0F, 0.0F, settingRowPanel2.getZ2() - intValue, 300.0F))
              != null) {
            textFieldComponent3.setAbstractFontRender(this.bitmapFontRenderer3);
            textFieldComponent3.applyClickGuiTheme(this.clickGuiTheme7);
            textFieldComponent3.colorHexInputActionEntryAd =
                new ClickGuiScreenActionWorker(
                    this, blockPickerCompone, keybindListSetting, iconToggleButton);
            iconToggleButton.buttonClickListener2 =
                new BlockPropertyInfoShowAllAction(
                    this,
                    iconToggleButton,
                    blockPickerCompone,
                    textFieldComponent3,
                    keybindListSetting);
            flexPanelContainer10.matchesGuiComponent(textFieldComponent3);
            flexPanelContainer10.matchesGuiComponent(iconToggleButton);
            settingRowPanel2.matchesGuiComponent(flexPanelContainer10);
            blockPickerCompone.setInt(15);
            blockPickerCompone.setClickGuiTheme2(this.clickGuiTheme4);
            settingRowPanel2.matchesGuiComponent(blockPickerCompone);

            try {
              BlockPropertyInfo blockPropertyInfo;
              if ((blockPropertyInfo = keybindListSetting.getBlockPropertyInfo()) != null) {
                blockPropertyInfo.setBlockPickerCompone(blockPickerCompone);
                blockPropertyInfo.tick();
                return;
              }
            } catch (Throwable exception) {
              return;
            }
          }
        } else if (intSetting instanceof ColorPickerSetting) {
          ColorPickerSetting colorPickerSetting = (ColorPickerSetting) intSetting;
          SettingRowPanel settingRowPanel3 =
              new SettingRowPanel(settingRowPanel2.getZ2() - intValue, 300.0F);
          FlexPanelContainer flexPanelContainer11;
          (flexPanelContainer11 =
                  new FlexPanelContainer(0.0F, 0.0F, settingRowPanel2.getZ2() - intValue, 16.0F))
              .setInt(7);
          TextFieldComponent textFieldComponent4;
          (textFieldComponent4 =
                  new TextFieldComponent(
                      0.0F, 0.0F, settingRowPanel2.getZ2() - intValue - 18.0F, 16.0F))
              .setInt(7);
          IconToggleButton iconToggleButton2;
          (iconToggleButton2 = new IconToggleButton(settingRowPanel2.getZ2() - intValue - 16.0F))
                  .index18 =
              10;
          iconToggleButton2.setInt(6);
          iconToggleButton2.onClickGuiTheme(this.clickGuiTheme4);
          iconToggleButton2.setClickGuiTheme2(new ClickGuiTheme(1.0F, 1.0F, 1.0F, 0.2F));
          iconToggleButton2.protectedString2 = StringTable.STR_SHOW_ONLY_SELECTED;
          iconToggleButton2.applyClickGuiTheme(this.clickGuiTheme7);
          settingRowPanel3.refresh();
          BlockPickerComponent blockPickerCompone2;
          if ((blockPickerCompone2 =
                  BlockPickerComponent.createBlockPickerCompone(
                      this.moduleManager, 0.0F, 0.0F, settingRowPanel2.getZ2() - intValue, 300.0F))
              != null) {
            textFieldComponent4.setAbstractFontRender(this.bitmapFontRenderer3);
            textFieldComponent4.applyClickGuiTheme(this.clickGuiTheme7);
            textFieldComponent4.colorHexInputActionEntryAd =
                new ClickGuiScreenActionCallback(
                    this, blockPickerCompone2, colorPickerSetting, iconToggleButton2);
            iconToggleButton2.buttonClickListener2 =
                new ClickGuiShowAllAction(
                    this,
                    iconToggleButton2,
                    blockPickerCompone2,
                    textFieldComponent4,
                    colorPickerSetting);
            settingRowPanel3.setInt(15);
            blockPickerCompone2.setInt(15);
            blockPickerCompone2.setClickGuiTheme2(this.clickGuiTheme4);
            flexPanelContainer11.matchesGuiComponent(textFieldComponent4);
            flexPanelContainer11.matchesGuiComponent(iconToggleButton2);
            settingRowPanel3.matchesGuiComponent(flexPanelContainer11);
            settingRowPanel3.matchesGuiComponent(blockPickerCompone2);
            settingRowPanel2.matchesGuiComponent(settingRowPanel3);
            FlexPanelContainer flexPanelContainer12;
            (flexPanelContainer12 =
                    new FlexPanelContainer(0.0F, 0.0F, hueSaturationPanel2.getZ2(), 90.0F))
                .setInt(7);
            ImageButtonComponent imageButtonComponent;
            (imageButtonComponent = new ImageButtonComponent(0.0F, 0.0F, 20.0F, 20.0F)).index18 = 8;
            imageButtonComponent.setRunning(true);
            imageButtonComponent.applyClickGuiTheme(this.clickGuiTheme7);
            imageButtonComponent.setClickGuiTheme2(new ClickGuiTheme(1.0F, 1.0F, 1.0F, 0.2F));
            flexPanelContainer12.matchesGuiComponent(imageButtonComponent);
            BlockIconButton blockIconButton =
                BlockIconButton.createBlockIconButton(
                    this.moduleManager, 0.0F, 22.0F, 24.0F, 24.0F);
            flexPanelContainer12.matchesGuiComponent(blockIconButton);
            float floatValue2 = this.bitmapFontRenderer3.getFloat(StringTable.STR_OUTLINE_COLOR);
            ListItemComponent listItemComponent12;
            (listItemComponent12 =
                    new ListItemComponent(0.0F, blockIconButton.getFloat3(), floatValue2, 16.0F))
                .setAbstractFontRender(this.bitmapFontRenderer3);
            listItemComponent12.applyClickGuiTheme(this.clickGuiTheme7);
            listItemComponent12.setProtectedCharSeque(StringTable.STR_OUTLINE_COLOR);
            flexPanelContainer12.matchesGuiComponent(listItemComponent12);
            ColorSwatchButton colorSwatchButton2 =
                new ColorSwatchButton(floatValue2 + 4.0F, listItemComponent12.getY());
            ColorPickerDialogComponent colorPickerDialogComponent2;
            (colorPickerDialogComponent2 = new ColorPickerDialogComponent(116.0F, 116.0F))
                .setInt(15);
            DialogRowToggleAction dialogRowToggleAction;
            (dialogRowToggleAction = new DialogRowToggleAction()).colorPickerDialogComponent =
                colorPickerDialogComponent2;
            DialogRowSelectAction dialogRowSelectAction = new DialogRowSelectAction();
            colorPickerDialogComponent2.setColorHexInputActionEntry(dialogRowSelectAction);
            colorSwatchButton2.cancelled = true;
            FlowContainerComponent flowContainerComponent2 = new FlowContainerComponent((byte) 0);
            AccountStatusHeader accountStatusHeader2;
            (accountStatusHeader2 =
                    new AccountStatusHeader(0.0F, 3.0F, 3.0F, ClickGuiTheme.CLICK_GUI_THEME4))
                .update();
            flowContainerComponent2.setAccountStatusHeade(accountStatusHeader2);
            flowContainerComponent2.matchesGuiComponent(colorPickerDialogComponent2);
            flowContainerComponent2.setClickGuiTheme(this.clickGuiTheme3);
            flowContainerComponent2.setFloat8(120.0F);
            flowContainerComponent2.setFloat7(120.0F);
            flowContainerComponent2.setFloat6(300.0F);
            flowContainerComponent2.setFloat5(300.0F);
            colorPickerDialogComponent2.setColorSwatchButton(colorSwatchButton2);
            colorSwatchButton2.setFlowContainerCompo(flowContainerComponent2);
            colorSwatchButton2.applyInt(
                colorPickerDialogComponent2.getIndex19(),
                colorPickerDialogComponent2.getIndex20(),
                colorPickerDialogComponent2.getIndex21(),
                colorPickerDialogComponent2.getIndex22());
            flexPanelContainer12.matchesGuiComponent(colorSwatchButton2);
            ListItemComponent listItemComponent13;
            (listItemComponent13 =
                    new ListItemComponent(
                        0.0F,
                        listItemComponent12.getFloat3(),
                        this.bitmapFontRenderer3.getFloat(StringTable.STR_OUTLINE_COLOR),
                        16.0F))
                .setAbstractFontRender(this.bitmapFontRenderer3);
            listItemComponent13.applyClickGuiTheme(this.clickGuiTheme7);
            listItemComponent13.setProtectedCharSeque(StringTable.STR_FILL_COLOR);
            flexPanelContainer12.matchesGuiComponent(listItemComponent13);
            ColorSwatchButton colorSwatchButton3 =
                new ColorSwatchButton(floatValue2 + 4.0F, listItemComponent13.getY());
            ColorPickerDialogComponent colorPickerDialogComponent3;
            (colorPickerDialogComponent3 = new ColorPickerDialogComponent(116.0F, 116.0F))
                .setInt(15);
            DialogRowToggleAction dialogRowToggleAction2;
            (dialogRowToggleAction2 = new DialogRowToggleAction()).colorPickerDialogComponent =
                colorPickerDialogComponent3;
            DialogRowSelectAction dialogRowSelectAction2 = new DialogRowSelectAction();
            colorPickerDialogComponent3.setColorHexInputActionEntry(dialogRowSelectAction2);
            colorSwatchButton3.cancelled = true;
            FlowContainerComponent flowContainerComponent3 = new FlowContainerComponent((byte) 0);
            AccountStatusHeader accountStatusHeader3;
            (accountStatusHeader3 =
                    new AccountStatusHeader(0.0F, 3.0F, 3.0F, ClickGuiTheme.CLICK_GUI_THEME4))
                .update();
            flowContainerComponent3.setAccountStatusHeade(accountStatusHeader3);
            flowContainerComponent3.matchesGuiComponent(colorPickerDialogComponent3);
            flowContainerComponent3.setClickGuiTheme(this.clickGuiTheme3);
            flowContainerComponent3.setFloat8(120.0F);
            flowContainerComponent3.setFloat7(120.0F);
            flowContainerComponent3.setFloat6(300.0F);
            flowContainerComponent3.setFloat5(300.0F);
            colorPickerDialogComponent3.setColorSwatchButton(colorSwatchButton3);
            colorSwatchButton3.setFlowContainerCompo(flowContainerComponent3);
            colorSwatchButton3.applyInt(
                colorPickerDialogComponent3.getIndex19(),
                colorPickerDialogComponent3.getIndex20(),
                colorPickerDialogComponent3.getIndex21(),
                colorPickerDialogComponent3.getIndex22());
            flexPanelContainer12.matchesGuiComponent(colorSwatchButton3);
            hueSaturationPanel2.matchesGuiComponent(flexPanelContainer12);
            flexPanelContainer12.applyBoolean(false);
            ClickGuiButtonClickActionResolver buttonClickListener =
                new ClickGuiButtonClickActionResolver(this, flexPanelContainer12, settingRowPanel2);
            imageButtonComponent.buttonClickListener = buttonClickListener;
            blockPickerCompone2.blockPickerComponentEntry =
                new BlockSelectionGroupAction(
                    this,
                    colorPickerSetting,
                    flexPanelContainer12,
                    hueSaturationPanel2,
                    settingRowPanel2,
                    blockIconButton,
                    dialogRowToggleAction,
                    dialogRowSelectAction,
                    colorPickerDialogComponent2,
                    dialogRowToggleAction2,
                    dialogRowSelectAction2,
                    colorPickerDialogComponent3);

            try {
              BlockSelectionGroup blockSelectionGroup;
              if ((blockSelectionGroup = colorPickerSetting.getBlockSelectionGroup()) != null) {
                blockSelectionGroup.setBlockPickerCompone(blockPickerCompone2);
                blockSelectionGroup.tick();
                return;
              }
            } catch (Throwable exception2) {
              return;
            }
          }
        } else if (intSetting instanceof ItemFilterSetting) {
          ItemFilterSetting itemFilterSetting = (ItemFilterSetting) intSetting;
          new FlexPanelContainer(0.0F, 0.0F, settingRowPanel2.getZ2() - intValue, 16.0F).setInt(7);
          ItemPickerComponent itemPickerComponen =
              ItemPickerComponent.createItemPickerComponen(
                  this.moduleManager, 0.0F, 0.0F, settingRowPanel2.getZ2() - intValue, 300.0F);
          if (itemFilterSetting.getEntityIconRenderer() != null && itemPickerComponen != null) {
            itemPickerComponen.setEntityIconRenderer(itemFilterSetting.getEntityIconRenderer());
          }

          if (itemPickerComponen != null) {
            itemPickerComponen.setInt(15);
            itemPickerComponen.setClickGuiTheme2(this.clickGuiTheme4);
            settingRowPanel2.matchesGuiComponent(itemPickerComponen);

            try {
              ItemSelectionGroup itemSelectionGroup;
              if ((itemSelectionGroup = itemFilterSetting.getItemSelectionGroup()) != null) {
                itemSelectionGroup.setItemPickerComponen(itemPickerComponen);
                itemSelectionGroup.execute();
                return;
              }
            } catch (Throwable exception3) {
              return;
            }
          }
        } else if (intSetting instanceof ColorOpacitySetting) {
          ColorOpacitySetting colorOpacitySetting = (ColorOpacitySetting) intSetting;
          SettingRowPanel settingRowPanel4;
          (settingRowPanel4 = new SettingRowPanel(settingRowPanel2.getZ2() - intValue, 300.0F))
              .refresh();
          ItemPickerComponent itemPickerComponen2 =
              ItemPickerComponent.createItemPickerComponen(
                  this.moduleManager, 0.0F, 0.0F, settingRowPanel2.getZ2() - intValue, 300.0F);
          if (colorOpacitySetting.getItemIconDrawer() != null && itemPickerComponen2 != null) {
            itemPickerComponen2.setEntityIconRenderer(colorOpacitySetting.getItemIconDrawer());
          }

          if (itemPickerComponen2 != null) {
            settingRowPanel4.setInt(15);
            itemPickerComponen2.setInt(15);
            itemPickerComponen2.setClickGuiTheme2(this.clickGuiTheme4);
            settingRowPanel4.matchesGuiComponent(itemPickerComponen2);
            settingRowPanel2.matchesGuiComponent(settingRowPanel4);
            FlexPanelContainer flexPanelContainer13;
            (flexPanelContainer13 =
                    new FlexPanelContainer(0.0F, 0.0F, hueSaturationPanel2.getZ2(), 90.0F))
                .setInt(7);
            ImageButtonComponent imageButtonComponent2;
            (imageButtonComponent2 = new ImageButtonComponent(0.0F, 0.0F, 20.0F, 20.0F)).index18 =
                8;
            imageButtonComponent2.setRunning(true);
            imageButtonComponent2.applyClickGuiTheme(this.clickGuiTheme7);
            imageButtonComponent2.setClickGuiTheme2(new ClickGuiTheme(1.0F, 1.0F, 1.0F, 0.2F));
            flexPanelContainer13.matchesGuiComponent(imageButtonComponent2);
            BlockIconButton blockIconButton2 =
                BlockIconButton.createBlockIconButton(
                    this.moduleManager, 0.0F, 22.0F, 32.0F, 32.0F);
            flexPanelContainer13.matchesGuiComponent(blockIconButton2);
            float floatValue3 = this.bitmapFontRenderer3.getFloat(StringTable.STR_OUTLINE_COLOR);
            ListItemComponent listItemComponent14;
            (listItemComponent14 = new ListItemComponent(0.0F, 56.0F, floatValue3, 16.0F))
                .setAbstractFontRender(this.bitmapFontRenderer3);
            listItemComponent14.applyClickGuiTheme(this.clickGuiTheme7);
            listItemComponent14.setProtectedCharSeque(StringTable.STR_OUTLINE_COLOR);
            flexPanelContainer13.matchesGuiComponent(listItemComponent14);
            ColorSwatchButton colorSwatchButton4 =
                new ColorSwatchButton(floatValue3 + 4.0F, listItemComponent14.getY());
            ColorPickerDialogComponent colorPickerDialogComponent4;
            (colorPickerDialogComponent4 = new ColorPickerDialogComponent(116.0F, 116.0F))
                .setInt(15);
            DialogRowToggleAction dialogRowToggleAction3;
            (dialogRowToggleAction3 = new DialogRowToggleAction()).colorPickerDialogComponent =
                colorPickerDialogComponent4;
            DialogRowSelectAction dialogRowSelectAction3 = new DialogRowSelectAction();
            colorPickerDialogComponent4.setColorHexInputActionEntry(dialogRowSelectAction3);
            colorSwatchButton4.cancelled = true;
            FlowContainerComponent flowContainerComponent4 = new FlowContainerComponent((byte) 0);
            AccountStatusHeader accountStatusHeader4;
            (accountStatusHeader4 =
                    new AccountStatusHeader(0.0F, 3.0F, 3.0F, ClickGuiTheme.CLICK_GUI_THEME4))
                .update();
            flowContainerComponent4.setAccountStatusHeade(accountStatusHeader4);
            flowContainerComponent4.matchesGuiComponent(colorPickerDialogComponent4);
            flowContainerComponent4.setClickGuiTheme(this.clickGuiTheme3);
            flowContainerComponent4.setFloat8(120.0F);
            flowContainerComponent4.setFloat7(120.0F);
            flowContainerComponent4.setFloat6(300.0F);
            flowContainerComponent4.setFloat5(300.0F);
            colorPickerDialogComponent4.setColorSwatchButton(colorSwatchButton4);
            colorSwatchButton4.setFlowContainerCompo(flowContainerComponent4);
            colorSwatchButton4.applyInt(
                colorPickerDialogComponent4.getIndex19(),
                colorPickerDialogComponent4.getIndex20(),
                colorPickerDialogComponent4.getIndex21(),
                colorPickerDialogComponent4.getIndex22());
            flexPanelContainer13.matchesGuiComponent(colorSwatchButton4);
            ListItemComponent listItemComponent15;
            (listItemComponent15 =
                    new ListItemComponent(
                        0.0F,
                        74.0F,
                        this.bitmapFontRenderer3.getFloat(StringTable.STR_OUTLINE_COLOR),
                        16.0F))
                .setAbstractFontRender(this.bitmapFontRenderer3);
            listItemComponent15.applyClickGuiTheme(this.clickGuiTheme7);
            listItemComponent15.setProtectedCharSeque(StringTable.STR_FILL_COLOR);
            flexPanelContainer13.matchesGuiComponent(listItemComponent15);
            ColorSwatchButton colorSwatchButton5 =
                new ColorSwatchButton(floatValue3 + 4.0F, listItemComponent15.getY());
            ColorPickerDialogComponent colorPickerDialogComponent5;
            (colorPickerDialogComponent5 = new ColorPickerDialogComponent(116.0F, 116.0F))
                .setInt(15);
            DialogRowToggleAction dialogRowToggleAction4;
            (dialogRowToggleAction4 = new DialogRowToggleAction()).colorPickerDialogComponent =
                colorPickerDialogComponent5;
            DialogRowSelectAction dialogRowSelectAction4 = new DialogRowSelectAction();
            colorPickerDialogComponent5.setColorHexInputActionEntry(dialogRowSelectAction4);
            colorSwatchButton5.cancelled = true;
            FlowContainerComponent flowContainerComponent5 = new FlowContainerComponent((byte) 0);
            AccountStatusHeader accountStatusHeader5;
            (accountStatusHeader5 =
                    new AccountStatusHeader(0.0F, 3.0F, 3.0F, ClickGuiTheme.CLICK_GUI_THEME4))
                .update();
            flowContainerComponent5.setAccountStatusHeade(accountStatusHeader5);
            flowContainerComponent5.matchesGuiComponent(colorPickerDialogComponent5);
            flowContainerComponent5.setClickGuiTheme(this.clickGuiTheme3);
            flowContainerComponent5.setFloat8(120.0F);
            flowContainerComponent5.setFloat7(120.0F);
            flowContainerComponent5.setFloat6(300.0F);
            flowContainerComponent5.setFloat5(300.0F);
            colorPickerDialogComponent5.setColorSwatchButton(colorSwatchButton5);
            colorSwatchButton5.setFlowContainerCompo(flowContainerComponent5);
            colorSwatchButton5.applyInt(
                colorPickerDialogComponent5.getIndex19(),
                colorPickerDialogComponent5.getIndex20(),
                colorPickerDialogComponent5.getIndex21(),
                colorPickerDialogComponent5.getIndex22());
            flexPanelContainer13.matchesGuiComponent(colorSwatchButton5);
            hueSaturationPanel2.matchesGuiComponent(flexPanelContainer13);
            flexPanelContainer13.applyBoolean(false);
            ClickGuiButtonClickActionStrategy buttonClickListener2 =
                new ClickGuiButtonClickActionStrategy(
                    this,
                    settingRowPanel2,
                    flexPanelContainer13,
                    hueSaturationPanel2,
                    scrollableListContainer2);
            imageButtonComponent2.buttonClickListener = buttonClickListener2;
            itemPickerComponen2.itemFilterPredicateActionE =
                new ItemFilterPredicateAction(
                    this,
                    colorOpacitySetting,
                    flexPanelContainer13,
                    hueSaturationPanel2,
                    settingRowPanel2,
                    blockIconButton2,
                    dialogRowToggleAction3,
                    dialogRowSelectAction3,
                    colorPickerDialogComponent4,
                    dialogRowToggleAction4,
                    dialogRowSelectAction4,
                    colorPickerDialogComponent5);

            try {
              ItemSelectionFilter itemSelectionGroup2;
              if ((itemSelectionGroup2 =
                      (ItemSelectionFilter) colorOpacitySetting.getItemSelectionGroup())
                  != null) {
                itemSelectionGroup2.setItemPickerComponen(itemPickerComponen2);
                itemSelectionGroup2.execute();
                return;
              }
            } catch (Throwable exception4) {
            }
          }
        }
      }
    } else {
      ArgbColorSetting argbColorSetting = (ArgbColorSetting) intSetting;
      int intValue5 =
          (int)
              MathHelper.getLong(
                  this.bitmapFontRenderer3.getInt(argbColorSetting.protectedString2)
                      / this.bitmapFontRenderer3.getX());

      for (int index3 = 0; index3 < moduleFactory.fastArrayList.getIndex(); index3++) {
        Setting argbColorSetting2 = (Setting) moduleFactory.fastArrayList.getObject(index3);
        if ((intValue2 == 1 ? intSetting.kind == 0 || intSetting.kind == 1 : intSetting.kind == 0)
            && argbColorSetting2 instanceof ArgbColorSetting) {
          ArgbColorSetting argbColorSetting3 = (ArgbColorSetting) argbColorSetting2;
          int intValue6;
          if (argbColorSetting.index == argbColorSetting3.index
              && argbColorSetting.index != 0
              && (intValue6 =
                      (int)
                          MathHelper.getLong(
                              this.bitmapFontRenderer3.getInt(argbColorSetting2.protectedString2)
                                  / this.bitmapFontRenderer3.getX()))
                  > intValue5) {
            intValue5 = intValue6;
          }
        }
      }

      float floatValue4 =
          (float)
              MathHelper.getLong(
                  this.bitmapFontRenderer3.getInt(argbColorSetting.protectedString2)
                      / this.bitmapFontRenderer3.getX());
      ListItemComponent listItemComponent16;
      (listItemComponent16 = new ListItemComponent(0.0F, 0.0F, floatValue4, 16.0F))
          .setAbstractFontRender(this.bitmapFontRenderer3);
      listItemComponent16.applyClickGuiTheme(this.clickGuiTheme7);
      listItemComponent16.setInt(3);
      listItemComponent16.reset6();
      listItemComponent16.setProtectedCharSeque(argbColorSetting.protectedString2);
      ColorSwatchButton colorSwatchButton6 = new ColorSwatchButton(intValue5 + 4, 0.0F);
      ColorPickerDialogComponent colorPickerDialogComponent6;
      (colorPickerDialogComponent6 = new ColorPickerDialogComponent(116.0F, 116.0F)).setInt(15);
      colorPickerDialogComponent6.setAbstractFontRender(this.bitmapFontRenderer3);
      colorPickerDialogComponent6.applyInt(
          argbColorSetting.readInt(),
          argbColorSetting.createInt(),
          argbColorSetting.buildInt(),
          argbColorSetting.getInt());
      ClickGuiColorSettingActionBridge clickGuiColorSettingActionBridge =
          new ClickGuiColorSettingActionBridge(this, colorPickerDialogComponent6);
      argbColorSetting.colorSetting.fastArrayList2.matchesObject(clickGuiColorSettingActionBridge);
      colorPickerDialogComponent6.setColorHexInputActionEntry(
          new ClickGuiColorSettingActionFactory(
              this, argbColorSetting, clickGuiColorSettingActionBridge));
      colorSwatchButton6.cancelled = true;
      FlowContainerComponent flowContainerComponent6 = new FlowContainerComponent((byte) 0);
      AccountStatusHeader accountStatusHeader6;
      (accountStatusHeader6 =
              new AccountStatusHeader(0.0F, 3.0F, 3.0F, ClickGuiTheme.CLICK_GUI_THEME4))
          .update();
      flowContainerComponent6.setAccountStatusHeade(accountStatusHeader6);
      flowContainerComponent6.matchesGuiComponent(colorPickerDialogComponent6);
      flowContainerComponent6.setClickGuiTheme(this.clickGuiTheme3);
      flowContainerComponent6.setFloat8(120.0F);
      flowContainerComponent6.setFloat7(120.0F);
      flowContainerComponent6.setFloat6(300.0F);
      flowContainerComponent6.setFloat5(300.0F);
      colorPickerDialogComponent6.setColorSwatchButton(colorSwatchButton6);
      colorSwatchButton6.setFlowContainerCompo(flowContainerComponent6);
      colorSwatchButton6.applyInt(
          colorPickerDialogComponent6.getIndex19(),
          colorPickerDialogComponent6.getIndex20(),
          colorPickerDialogComponent6.getIndex21(),
          colorPickerDialogComponent6.getIndex22());
      ColorSwatchButton colorSwatchButton7 = new ColorSwatchButton(intValue5 + 6 + 16, 0.0F);
      ColorPickerDialogComponent colorPickerDialogComponent7;
      (colorPickerDialogComponent7 = new ColorPickerDialogComponent(116.0F, 116.0F)).setInt(15);
      colorPickerDialogComponent7.setAbstractFontRender(this.bitmapFontRenderer3);
      colorPickerDialogComponent7.applyInt(
          argbColorSetting.getInt2(),
          argbColorSetting.getInt4(),
          argbColorSetting.getInt3(),
          argbColorSetting.computeInt());
      ClickGuiColorSettingActionProxy clickGuiColorSettingActionProxy =
          new ClickGuiColorSettingActionProxy(this, colorPickerDialogComponent7);
      argbColorSetting.colorSetting2.fastArrayList2.matchesObject(clickGuiColorSettingActionProxy);
      colorPickerDialogComponent7.setColorHexInputActionEntry(
          new ClickGuiColorSettingActionSupport(
              this, argbColorSetting, clickGuiColorSettingActionProxy));
      colorSwatchButton7.cancelled = false;
      FlowContainerComponent flowContainerComponent7 = new FlowContainerComponent((byte) 0);
      AccountStatusHeader accountStatusHeader7;
      (accountStatusHeader7 =
              new AccountStatusHeader(0.0F, 3.0F, 3.0F, ClickGuiTheme.CLICK_GUI_THEME4))
          .update();
      flowContainerComponent7.setAccountStatusHeade(accountStatusHeader7);
      flowContainerComponent7.matchesGuiComponent(colorPickerDialogComponent7);
      flowContainerComponent7.setClickGuiTheme(this.clickGuiTheme3);
      flowContainerComponent7.setFloat8(120.0F);
      flowContainerComponent7.setFloat7(120.0F);
      flowContainerComponent7.setFloat6(300.0F);
      flowContainerComponent7.setFloat5(300.0F);
      colorPickerDialogComponent7.setColorSwatchButton(colorSwatchButton7);
      colorSwatchButton7.setFlowContainerCompo(flowContainerComponent7);
      colorSwatchButton7.applyInt(
          colorPickerDialogComponent7.getIndex19(),
          colorPickerDialogComponent7.getIndex20(),
          colorPickerDialogComponent7.getIndex21(),
          colorPickerDialogComponent7.getIndex22());
      FlexPanelContainer flexPanelContainer14;
      (flexPanelContainer14 =
              new FlexPanelContainer(4.0F, 0.0F, settingRowPanel2.getZ2() - intValue, 16.0F))
          .matchesGuiComponent(listItemComponent16);
      flexPanelContainer14.matchesGuiComponent(colorSwatchButton6);
      flexPanelContainer14.matchesGuiComponent(colorSwatchButton7);
      this.applySetting(argbColorSetting, flexPanelContainer14);
      settingRowPanel2.matchesGuiComponent(flexPanelContainer14);
    }
  }

  public final ScrollableListContainer createScrollableListCont(
      ModuleFactory module, ModuleToggleCard moduleToggleCard, int intValue) {
    FastArrayList fastArrayList2 = new FastArrayList();
    ScrollableListContainer scrollableListCont =
        new ScrollableListContainer(moduleToggleCard.getZ2() + 1.0F, module.getFloat());
    if (intValue == 1) {
      scrollableListCont.setMaxValue(0.75F);
      scrollableListCont.setLineWidth(0.75F);
      scrollableListCont.reset5();
    }

    scrollableListCont.initialized = true;
    if (intValue == 1) {
      scrollableListCont.setInt(0);
    } else {
      scrollableListCont.setInt(6);
    }

    scrollableListCont.applyBoolean(false);
    scrollableListCont.setClickGuiTheme(this.clickGuiTheme3);
    if (intValue == 1) {
      scrollableListCont.setDialogModalOverlay(new DialogModalOverlay(2.0F, 2.0F, 0.0F, 2.0F));
    } else {
      scrollableListCont.setDialogModalOverlay(this.dialogModalOverlay);
      AccountStatusHeader accountStatusHeader;
      (accountStatusHeader =
                  new AccountStatusHeader(2.0F, 2.0F, 2.0F, ClickGuiTheme.CLICK_GUI_THEME4))
              .kind =
          10;
      scrollableListCont.setAccountStatusHeade(accountStatusHeader);
    }

    scrollableListCont.refresh();
    float difference = scrollableListCont.getZ2() - 4.0F;
    float floatValue = 0.0F;
    float floatValue2 = 0.0F;
    HueSaturationPanel hueSaturationPanel2;
    (hueSaturationPanel2 = new HueSaturationPanel(floatValue2, difference, floatValue, (byte) 0))
        .setInt(15);
    SettingRowPanel panel;
    (panel = new SettingRowPanel(hueSaturationPanel2.getZ2(), 0.0F)).setInt(15);
    panel.setFloat9(2.0F);
    panel.refresh();
    byte byteValue = 2;
    if (intValue == 1) {
      byteValue = 0;
    }

    for (int index2 = 0; index2 < module.fastArrayList.getIndex(); index2++) {
      Setting setting = (Setting) module.fastArrayList.getObject(index2);
      if ((intValue == 1 ? setting.kind == 0 || setting.kind == 1 : setting.kind == 0)
          && setting != module.keybindSetting) {
        this.applyModuleFactory(
            module,
            moduleToggleCard,
            hueSaturationPanel2,
            scrollableListCont,
            setting,
            panel,
            byteValue,
            intValue,
            fastArrayList2);
      }
    }

    if (intValue == 1) {
      for (int index3 = 0; index3 < module.fastArrayList.getIndex(); index3++) {
        Setting setting2;
        if ((setting2 = (Setting) module.fastArrayList.getObject(index3)).kind == 3
            && setting2 != module.keybindSetting) {
          this.applyModuleFactory(
              module,
              moduleToggleCard,
              hueSaturationPanel2,
              scrollableListCont,
              setting2,
              panel,
              byteValue,
              intValue,
              fastArrayList2);
        }
      }
    }

    this.applyModuleFactory(module, panel);
    float width = 0.0F;
    BindInputField bindInputField = null;
    if (module.keybindSetting != null && module.isActive5()) {
      bindInputField = new BindInputField(module.keybindSetting, 0.0F, 0.0F, panel.getZ2());
      if (panel.getWidth() == 0.0F) {
        bindInputField.dispatch(0.0F, 0.0F);
      } else {
        bindInputField.dispatch(0.0F, panel.getWidth() + 2.0F);
      }

      bindInputField.setAbstractFontRender(this.bitmapFontRenderer3);
      bindInputField.setClickGuiTheme2(this.clickGuiTheme7);
      ClickGuiNONEActionAdapter clickGuiNONEActionAdapter =
          new ClickGuiNONEActionAdapter(this, bindInputField);
      fastArrayList2.matchesObject(
          new ClickGuiScreenActionPredicate(
              clickGuiNONEActionAdapter, module.keybindSetting.fastArrayList2));
      module.keybindSetting.fastArrayList2.matchesObject(clickGuiNONEActionAdapter);
      ProtectedString none;
      if (module.keybindSetting.getKeyNameRegistry() == null) {
        none = StringTable.STR_NONE;
      } else {
        none = module.keybindSetting.getKeyNameRegistry().protectedString2;
      }

      ProtectedStringBuilder builder;
      (builder = new ProtectedStringBuilder())
          .appendProtectedCharSeque(module.keybindSetting.protectedString2);
      builder.appendProtectedCharSeque(StringTable.STR_COLON_SPACE);
      builder.appendProtectedCharSeque(none);
      bindInputField.setProtectedCharSeque(builder);
      bindInputField.setClickGuiTheme(new ClickGuiTheme(160, 160, 160, 100));
      bindInputField.setInt(13);
      width = bindInputField.getWidth();
    }

    hueSaturationPanel2.setFloat2(panel.getWidth());
    hueSaturationPanel2.matchesGuiComponent(panel);
    float total;
    if (panel.getWidth() == 0.0F) {
      total = width + 4.0F;
    } else {
      total = panel.getRed() + width + 4.0F + 2.0F;
    }

    if (intValue == 1) {
      total += 14.0F;
    }

    scrollableListCont.setFloat2(total);
    scrollableListCont.setFloat6(total);
    scrollableListCont.setFloat8(width + 4.0F);
    if (module.createFloat() > 0.0F) {
      scrollableListCont.setFloat7(module.createFloat());
    } else {
      scrollableListCont.setFloat7(scrollableListCont.getZ2());
    }

    if (intValue == 1) {
      scrollableListCont.setFloat5(scrollableListCont.getZ2() * 4.0F);
    } else {
      scrollableListCont.setFloat5(module.computeFloat());
    }

    panel.clickGuiScreenActionListen =
        new ClickGuiScreenActionListener(this, panel, width, intValue, scrollableListCont);
    if (intValue == 1) {
      hueSaturationPanel2.dispatch(0.0F, 14.0F);
      ListItemComponent listItemComponent5;
      (listItemComponent5 = new ListItemComponent(4.0F, 0.0F, panel.getZ2() - byteValue, 12.0F))
          .setAbstractFontRender(this.bitmapFontRenderer3);
      listItemComponent5.applyClickGuiTheme(this.clickGuiTheme7);
      listItemComponent5.setInt(7);
      ProtectedString renderMode = module.protectedString;
      if (!module.isActive5()) {
        renderMode = StringTable.STR_RENDER_MODE;
      }

      ProtectedStringBuilder builder2 =
          new ProtectedStringBuilder(StringTable.STR_SETTINGS_FOR)
              .appendProtectedCharSeque(renderMode);
      listItemComponent5.setProtectedCharSeque(builder2);
      listItemComponent5.cancelled = true;
      scrollableListCont.matchesGuiComponent(listItemComponent5);
      ImageButtonComponent imageButtonComponent;
      (imageButtonComponent =
                  new ImageButtonComponent(
                      scrollableListCont.getPitch() - 14.0F, 0.0F, 12.0F, 12.0F))
              .index18 =
          11;
      imageButtonComponent.applyClickGuiTheme(this.clickGuiTheme7);
      imageButtonComponent.setInt(6);
      imageButtonComponent.protectedString2 = StringTable.STR_RESET_TO_DEFAULT;
      imageButtonComponent.buttonClickListener =
          new ClickGuiButtonClickActionAccessor(this, module);
      scrollableListCont.matchesGuiComponent(imageButtonComponent);
      if (bindInputField != null) {
        bindInputField.dispatch(bindInputField.getX(), bindInputField.getY() + 14.0F);
      }
    }

    if (bindInputField != null) {
      scrollableListCont.matchesGuiComponent(bindInputField);
    }

    scrollableListCont.matchesGuiComponent(hueSaturationPanel2);
    if (total > 250.0F) {
      scrollableListCont.setFloat2(250.0F);
    }

    return scrollableListCont;
  }

  public final void applyScrollableListCont(
      ScrollableListContainer panel, ModuleToggleCard moduleToggleCard) {
    float total = panel.getWidth();
    float floatValue = 0.0F;
    HueSaturationPanel hueSaturationPanel2 = null;

    for (int index2 = 0; index2 < panel.getFastArrayList().getIndex(); index2++) {
      if (panel.getFastArrayList().getObject(index2) instanceof HueSaturationPanel) {
        hueSaturationPanel2 = (HueSaturationPanel) panel.getFastArrayList().getObject(index2);
        break;
      }
    }

    if (hueSaturationPanel2 != null) {
      floatValue = hueSaturationPanel2.getFloat13();
    }

    this.applyModuleFactory(moduleToggleCard.moduleFactory, panel);
    float floatValue2;
    if (hueSaturationPanel2 != null
        && (floatValue2 = hueSaturationPanel2.getFloat13() - floatValue) > 0.0F) {
      total += floatValue2;
    }

    panel.setFloat2(total);
  }

  public static void applyClickGuiScreen(
      ClickGuiScreen clickGuiScreen, ClickGuiRootPanel clickGuiRootPanel2) {
    if (clickGuiScreen.scrollableListContainer != null) {
      clickGuiScreen.scrollableListContainer.applyBoolean(false);
      clickGuiRootPanel2.applyGuiComponent(clickGuiScreen.scrollableListContainer);
      clickGuiScreen.scrollableListContainer = null;
      clickGuiScreen.flexPanelContainer3.applyBoolean(true);
      clickGuiScreen.configTagContainer.applyBoolean(true);
    }

    if (clickGuiScreen.flexPanelContainer != null) {
      clickGuiRootPanel2.applyGuiComponent(clickGuiScreen.flexPanelContainer);
      clickGuiScreen.flexPanelContainer = null;
      clickGuiScreen.flexPanelContainer4.applyBoolean(true);
      clickGuiScreen.configTagContainer.applyBoolean(true);
    }
  }

  public static ConfigBrowserDialog createConfigBrowserDialo(
      ClickGuiScreen clickGuiScreen, ProtectedString text, float floatValue) {
    return clickGuiScreen.createConfigBrowserDialo(text, floatValue);
  }
}
