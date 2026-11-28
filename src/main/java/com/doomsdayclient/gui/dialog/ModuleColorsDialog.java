package com.doomsdayclient.gui.dialog;

import com.doomsdayclient.gui.click.ClickGuiScreen;
import com.doomsdayclient.gui.component.CheckboxComponent;
import com.doomsdayclient.gui.component.ClickGuiRootPanel;
import com.doomsdayclient.gui.component.ComboBoxComponent;
import com.doomsdayclient.gui.component.ComboDropdownList;
import com.doomsdayclient.gui.component.ComboOptionItem;
import com.doomsdayclient.gui.component.DialogModalOverlay;
import com.doomsdayclient.gui.component.FlexPanelContainer;
import com.doomsdayclient.gui.component.ListItemComponent;
import com.doomsdayclient.gui.component.TextFieldComponent;
import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.json.JsonArray;
import com.doomsdayclient.json.JsonObject;
import com.doomsdayclient.module.ProfileManager;
import com.doomsdayclient.module.render.ClickGui;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.CollectionPredicate;
import java.util.Iterator;

public final class ModuleColorsDialog extends FlexPanelContainer {
  private ProtectedString protectedString2 = null;
  private JsonObject jsonObject = null;
  public JsonObject jsonObject2 = null;
  private JsonArray jsonArray = null;

  public ModuleColorsDialog(ProtectedString text, JsonObject jsonObject3, ClickGui clickGui) {
    ProfileManager profileManager = clickGui.moduleManager.profileManager;
    Iterator iterator;
    if ((iterator = jsonObject3.iterator()).hasNext()) {
      CollectionPredicate item = (CollectionPredicate) iterator.next();
      this.protectedString2 = (ProtectedString) item.object;
      this.jsonObject2 = (JsonObject) item.object2;
      this.jsonObject = (JsonObject) this.jsonObject2.getObject(StringTable.STR_MODULES);
      this.jsonArray = (JsonArray) this.jsonObject2.getObject(StringTable.STR_SERVERS);
    }

    ClickGuiScreen clickGuiScreen = clickGui.clickGuiScreen;
    this.setProgress(180.0F);
    this.setFactor(230.0F);
    this.setMaxValue(0.75F);
    this.setLineWidth(0.75F);
    this.reset5();
    this.setDialogModalOverlay(new DialogModalOverlay(2.0F));
    this.applyFloat2(230.0F, 180.0F);
    this.setClickGuiTheme(clickGuiScreen.clickGuiTheme3);
    ListItemComponent listItemComponent;
    (listItemComponent = new ListItemComponent()).setFloat4(226.0F);
    listItemComponent.setFloat2(16.0F);
    listItemComponent.dispatch(0.0F, 160.0F);
    listItemComponent.setProtectedCharSeque(StringTable.STR_IMPORT);
    listItemComponent.reset5();
    listItemComponent.applyInt(1);
    listItemComponent.setInt(13);
    listItemComponent.setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
    listItemComponent.applyClickGuiTheme(clickGuiScreen.clickGuiTheme7);
    listItemComponent.setClickGuiTheme(ClickGuiTheme.CLICK_GUI_THEME9);
    listItemComponent.setClickGuiTheme2(ClickGuiTheme.CLICK_GUI_THEME5);
    ListItemComponent listItemComponent2;
    (listItemComponent2 = new ListItemComponent()).setFloat4(226.0F);
    listItemComponent2.setFloat2(16.0F);
    listItemComponent2.dispatch(0.0F, 144.0F);
    listItemComponent2.setProtectedCharSeque(StringTable.STR_EMPTY4);
    listItemComponent2.applyInt(1);
    listItemComponent2.setInt(13);
    listItemComponent2.setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
    listItemComponent2.applyClickGuiTheme(clickGuiScreen.clickGuiTheme7);
    listItemComponent2.applyClickGuiTheme(ClickGuiTheme.CLICK_GUI_THEME2);
    ListItemComponent listItemComponent3;
    (listItemComponent3 = new ListItemComponent(0.0F, 0.0F, 226.0F, 16.0F))
        .setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
    listItemComponent3.applyClickGuiTheme(clickGuiScreen.clickGuiTheme7);
    listItemComponent3.setProtectedCharSeque(
        new ProtectedStringBuilder(StringTable.STR_IMPORT_CONFIG).appendProtectedCharSeque(text));
    listItemComponent3.applyInt(1);
    listItemComponent3.setInt(7);
    this.matchesGuiComponent(listItemComponent3);
    this.matchesGuiComponent(listItemComponent2);
    this.matchesGuiComponent(listItemComponent);
    float sum = clickGuiScreen.bitmapFontRenderer3.getFloat(StringTable.STR_MODULE_COLORS2) + 6.0F;
    (listItemComponent3 = new ListItemComponent()).setFloat4(sum);
    listItemComponent3.setFloat2(16.0F);
    listItemComponent3.dispatch(0.0F, 16.0F);
    listItemComponent3.setProtectedCharSeque(StringTable.STR_CONFIG_NAME);
    listItemComponent3.setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
    listItemComponent3.applyClickGuiTheme(clickGuiScreen.clickGuiTheme7);
    this.matchesGuiComponent(listItemComponent3);
    TextFieldComponent textFieldComponent;
    (textFieldComponent = new TextFieldComponent(sum, 16.0F, 226.0F - sum, 16.0F))
        .setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
    textFieldComponent.setInt(7);
    textFieldComponent.applyInt(64);
    textFieldComponent.applyProtectedCharSeque(this.protectedString2);
    this.matchesGuiComponent(textFieldComponent);
    ListItemComponent listItemComponent4;
    (listItemComponent4 = new ListItemComponent()).setFloat4(sum);
    listItemComponent4.setFloat2(16.0F);
    listItemComponent4.dispatch(0.0F, 34.0F);
    listItemComponent4.setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
    listItemComponent4.applyClickGuiTheme(clickGuiScreen.clickGuiTheme7);
    listItemComponent4.setProtectedCharSeque(StringTable.STR_KEYBINDS);
    this.matchesGuiComponent(listItemComponent4);
    ComboBoxComponent comboBoxComponent;
    (comboBoxComponent = new ComboBoxComponent(sum, 34.0F, 226.0F - sum, 16.0F)).setInt(13);
    comboBoxComponent.setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
    comboBoxComponent.applyClickGuiTheme(clickGuiScreen.clickGuiTheme7);
    ProtectedString[] texts;
    if (profileManager.matchesJsonObject(this.jsonObject)) {
      texts =
          new ProtectedString[] {
            StringTable.STR_CURRENT, StringTable.STR_RESET_TO_DEFAULT, StringTable.STR_IMPORT
          };
    } else {
      texts = new ProtectedString[] {StringTable.STR_CURRENT, StringTable.STR_RESET_TO_DEFAULT};
    }

    ComboDropdownList comboDropdownList;
    (comboDropdownList =
            new ComboDropdownList(
                comboBoxComponent, 16.0F, comboBoxComponent.getZ2(), 16 * texts.length))
        .setInt(7);
    comboDropdownList.setClickGuiTheme(clickGuiScreen.clickGuiTheme3);
    float total = 0.0F;

    for (int textIndex = 0; textIndex < texts.length; textIndex++) {
      ComboOptionItem comboOptionItem;
      (comboOptionItem = new ComboOptionItem(total, comboDropdownList.getZ2())).setInt(7);
      comboOptionItem.setClickGuiTheme(clickGuiScreen.clickGuiTheme6);
      comboOptionItem.setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
      comboOptionItem.applyClickGuiTheme(clickGuiScreen.clickGuiTheme7);
      comboOptionItem.setDialogModalOverlay(new DialogModalOverlay(5.0F, 0.0F, 5.0F, 0.0F));
      comboOptionItem.setProtectedCharSeque(texts[textIndex]);
      comboDropdownList.matchesComboOptionItem(comboOptionItem);
      total += 16.0F;
    }

    comboBoxComponent.reset6();
    comboBoxComponent.setClickGuiTheme(clickGuiScreen.clickGuiTheme6);
    comboBoxComponent.matchesGuiComponent(comboDropdownList);
    comboBoxComponent.setComboDropdownList(comboDropdownList);
    if (texts.length == 3) {
      comboBoxComponent.applyInt(2);
    } else {
      comboBoxComponent.applyInt(0);
    }

    this.matchesGuiComponent(comboBoxComponent);
    ListItemComponent listItemComponent5;
    (listItemComponent5 = new ListItemComponent()).setFloat4(sum);
    listItemComponent5.setFloat2(16.0F);
    listItemComponent5.dispatch(0.0F, 52.0F);
    listItemComponent5.setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
    listItemComponent5.applyClickGuiTheme(clickGuiScreen.clickGuiTheme7);
    listItemComponent5.setProtectedCharSeque(StringTable.STR_MODULE_COLORS);
    this.matchesGuiComponent(listItemComponent5);
    ComboBoxComponent comboBoxComponent2;
    (comboBoxComponent2 = new ComboBoxComponent(sum, 52.0F, 226.0F - sum, 16.0F)).setInt(13);
    comboBoxComponent2.setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
    comboBoxComponent2.applyClickGuiTheme(clickGuiScreen.clickGuiTheme7);
    Iterator iterator2 = this.jsonObject.iterator();

    boolean hasStoredColors = false;
    while (iterator2.hasNext()) {
      if (((JsonObject) ((CollectionPredicate) iterator2.next()).object2)
              .getObject(StringTable.protectedString128)
          != null) {
        hasStoredColors = true;
        break;
      }
    }

    ProtectedString[] texts2;
    if (hasStoredColors) {
      texts2 =
          new ProtectedString[] {
            StringTable.STR_CURRENT, StringTable.STR_RESET_TO_DEFAULT, StringTable.STR_IMPORT
          };
    } else {
      texts2 = new ProtectedString[] {StringTable.STR_CURRENT, StringTable.STR_RESET_TO_DEFAULT};
    }

    ComboDropdownList comboDropdownList2;
    (comboDropdownList2 =
            new ComboDropdownList(
                comboBoxComponent2, 16.0F, comboBoxComponent2.getZ2(), 16 * texts2.length))
        .setInt(7);
    comboDropdownList2.setClickGuiTheme(clickGuiScreen.clickGuiTheme3);
    float total2 = 0.0F;

    for (int textIndex2 = 0; textIndex2 < texts2.length; textIndex2++) {
      ComboOptionItem comboOptionItem2;
      (comboOptionItem2 = new ComboOptionItem(total2, comboDropdownList2.getZ2())).setInt(7);
      comboOptionItem2.setClickGuiTheme(clickGuiScreen.clickGuiTheme6);
      comboOptionItem2.setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
      comboOptionItem2.applyClickGuiTheme(clickGuiScreen.clickGuiTheme7);
      comboOptionItem2.setDialogModalOverlay(new DialogModalOverlay(5.0F, 0.0F, 5.0F, 0.0F));
      comboOptionItem2.setProtectedCharSeque(texts2[textIndex2]);
      comboDropdownList2.matchesComboOptionItem(comboOptionItem2);
      total2 += 16.0F;
    }

    comboBoxComponent2.reset6();
    comboBoxComponent2.setClickGuiTheme(clickGuiScreen.clickGuiTheme6);
    comboBoxComponent2.matchesGuiComponent(comboDropdownList2);
    comboBoxComponent2.setComboDropdownList(comboDropdownList2);
    if (texts2.length == 3) {
      comboBoxComponent2.applyInt(2);
    } else {
      comboBoxComponent2.applyInt(0);
    }

    this.matchesGuiComponent(comboBoxComponent2);
    CheckboxComponent checkboxComponent;
    if (this.jsonArray != null && this.jsonArray.getIndex() > 0) {
      ListItemComponent listItemComponent6;
      (listItemComponent6 = new ListItemComponent()).setFloat4(sum);
      listItemComponent6.setFloat2(16.0F);
      listItemComponent6.dispatch(0.0F, 70.0F);
      listItemComponent6.setAbstractFontRender(clickGuiScreen.bitmapFontRenderer3);
      listItemComponent6.applyClickGuiTheme(clickGuiScreen.clickGuiTheme7);
      listItemComponent6.setProtectedCharSeque(StringTable.STR_IMPORT_SERVERS);
      this.matchesGuiComponent(listItemComponent6);
      (checkboxComponent = new CheckboxComponent(sum, 70.0F, 226.0F - sum, 16.0F))
          .setClickGuiTheme3(clickGuiScreen.clickGuiTheme4);
      checkboxComponent.setInt(7);
      checkboxComponent.setBoolean(true);
      this.matchesGuiComponent(checkboxComponent);
    } else {
      checkboxComponent = null;
    }

    ClickGuiRootPanel clickGuiRootPanel = clickGuiScreen.clickGuiRootPanel;
    listItemComponent.buttonClickListener =
        new ModuleColorsCloseAction(
            this,
            textFieldComponent,
            clickGuiRootPanel,
            profileManager,
            comboBoxComponent,
            comboBoxComponent2,
            checkboxComponent,
            clickGuiScreen,
            listItemComponent2);
  }
}
