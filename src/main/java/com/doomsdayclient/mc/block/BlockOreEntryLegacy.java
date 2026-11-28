package com.doomsdayclient.mc.block;

import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.json.JsonObject;
import com.doomsdayclient.mc.entity.MinecraftGameBridge;
import com.doomsdayclient.setting.BindActionMapping;
import com.doomsdayclient.setting.ColorSetting;
import com.doomsdayclient.setting.visitor.ColorPickerSettingVisitor;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import net.minecraft.obf.MC_CLASS8A;
import net.minecraft.obf.MC_CLASSoA;

public class BlockOreEntryLegacy extends BlockStateMatcherLegacy implements BlockSelectionEntry {
  public BindActionMapping bindActionMapping = new BindActionMapping(this);
  public BindActionMapping bindActionMapping2 = new BindActionMapping(this);
  public boolean enabled;
  public MinecraftGameBridge minecraftGameBridge;
  public int count;
  public MC_CLASSoA mcoA = new MC_CLASSoA(0, 0, 0);

  public BlockOreEntryLegacy(
      MC_CLASS8A block,
      int intValue,
      String text,
      String text2,
      MinecraftGameBridge minecraftGameBridge2,
      ColorPickerSettingVisitor colorPickerSettingVisitor) {
    super(block, intValue, text, text2);
    this.minecraftGameBridge = minecraftGameBridge2;
    ClickGuiTheme clickGuiTheme = this.getClickGuiTheme();
    ClickGuiTheme clickGuiTheme2 = this.readClickGuiTheme();
    this.bindActionMapping.append(
        clickGuiTheme.getInt(),
        clickGuiTheme.readInt(),
        clickGuiTheme.buildInt(),
        clickGuiTheme.createInt());
    this.bindActionMapping2.append(
        clickGuiTheme2.getInt(),
        clickGuiTheme2.readInt(),
        clickGuiTheme2.buildInt(),
        clickGuiTheme2.createInt());
    this.bindActionMapping.fastArrayList2.matchesObject(colorPickerSettingVisitor);
    this.bindActionMapping2.fastArrayList2.matchesObject(colorPickerSettingVisitor);
  }

  public ClickGuiTheme getClickGuiTheme() {
    try {
      MC_CLASS8A blockFromName;
      if (super.string.endsWith("_ore")
          && (blockFromName = MC_CLASS8A.MC_METHODTB(super.string.replace("_ore", "_block")))
              != null) {
        int intValue = this.minecraftGameBridge.computeInt(blockFromName, super.index) & 16777215;
        return new ClickGuiTheme(intValue | 0xFF000000);
      } else {
        int intValue2 = this.minecraftGameBridge.computeInt(super.mc8A, super.index) & 16777215;
        return new ClickGuiTheme(intValue2 | 0xFF000000);
      }
    } catch (Throwable exception) {
      return ClickGuiTheme.CLICK_GUI_THEME6;
    }
  }

  public ClickGuiTheme readClickGuiTheme() {
    try {
      MC_CLASS8A blockFromName;
      if (super.string.endsWith("_ore")
          && (blockFromName = MC_CLASS8A.MC_METHODTB(super.string.replace("_ore", "_block")))
              != null) {
        int intValue = this.minecraftGameBridge.computeInt(blockFromName, super.index) & 16777215;
        return new ClickGuiTheme(intValue | 1140850688);
      } else {
        int intValue2 = this.minecraftGameBridge.computeInt(super.mc8A, super.index) & 16777215;
        return new ClickGuiTheme(intValue2 | 1140850688);
      }
    } catch (Throwable exception) {
      return ClickGuiTheme.CLICK_GUI_THEME7;
    }
  }

  @Override
  public ColorSetting getBindActionMapping() {
    return this.bindActionMapping;
  }

  @Override
  public ColorSetting getBindActionMapping2() {
    return this.bindActionMapping2;
  }

  public JsonObject getJsonObject() {
    JsonObject jsonObject;
    (jsonObject = new JsonObject())
        .createObject(StringTable.STR_KEY, new ProtectedString(super.string));
    if (this.count != 0) {
      jsonObject.createObject(StringTable.STR_META, this.count);
    }

    Object value;
    if ((value = this.bindActionMapping.getObject()) != null) {
      jsonObject.createObject(StringTable.STR_OUTLINE2, value);
    }

    if ((value = this.bindActionMapping2.getObject()) != null) {
      jsonObject.createObject(StringTable.STR_FILL2, value);
    }

    if (this.enabled) {
      jsonObject.createObject(StringTable.STR_SELECTED2, Boolean.TRUE);
    }

    return jsonObject;
  }

  public JsonObject readJsonObject() {
    JsonObject jsonObject;
    return (jsonObject = this.getJsonObject()).getInt() <= 1 ? null : jsonObject;
  }

  @Override
  public boolean isEnabled() {
    return this.enabled;
  }
}
