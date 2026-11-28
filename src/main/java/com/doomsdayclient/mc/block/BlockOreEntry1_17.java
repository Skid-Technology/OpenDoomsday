package com.doomsdayclient.mc.block;

import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.json.JsonObject;
import com.doomsdayclient.mc.world.WorldChunkBlockAccess;
import com.doomsdayclient.setting.BindActionMapping;
import com.doomsdayclient.setting.ColorSetting;
import com.doomsdayclient.setting.visitor.ColorPickerSettingVisitor;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSaB;

public class BlockOreEntry1_17 extends BlockStateMatcher1_17 implements BlockSelectionEntry {
  public BindActionMapping bindActionMapping = new BindActionMapping(this);
  public BindActionMapping bindActionMapping2 = new BindActionMapping(this);
  public boolean enabled;
  public String string2;

  public BlockOreEntry1_17(
      String text, MC_CLASSaB block, ColorPickerSettingVisitor colorPickerSettingVisitor) {
    super(text, block);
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
      if (super.string.endsWith("_ore")) {
        if (this.string2 == null) {
          this.string2 = StringTable.STR_DEEPSLATE.readString();
        }

        MC_CLASSaB block;
        if ((block =
                (MC_CLASSaB)
                    WorldChunkBlockAccess.getObject2(
                        WorldChunkBlockAccess.findObject(
                            super.string.replace("_ore", "_block").replace(this.string2, ""))))
            != null) {
          int intValue =
              block.MC_METHODVG().MC_METHODaG(null, MC_CLASSMA.MC_FIELDNC).MC_FIELD_C & 16777215;
          return new ClickGuiTheme(intValue | 0xFF000000);
        }
      }

      int intValue2 =
          super.mcaB.MC_METHODVG().MC_METHODaG(null, MC_CLASSMA.MC_FIELDNC).MC_FIELD_C & 16777215;
      return new ClickGuiTheme(intValue2 | 0xFF000000);
    } catch (Throwable exception) {
      return ClickGuiTheme.CLICK_GUI_THEME6;
    }
  }

  public ClickGuiTheme readClickGuiTheme() {
    try {
      if (super.string.endsWith("_ore")) {
        if (this.string2 == null) {
          this.string2 = StringTable.STR_DEEPSLATE.readString();
        }

        MC_CLASSaB block;
        if ((block =
                (MC_CLASSaB)
                    WorldChunkBlockAccess.getObject2(
                        WorldChunkBlockAccess.findObject(
                            super.string.replace("_ore", "_block").replace(this.string2, ""))))
            != null) {
          int intValue =
              block.MC_METHODVG().MC_METHODaG(null, MC_CLASSMA.MC_FIELDNC).MC_FIELD_C & 16777215;
          return new ClickGuiTheme(intValue | 1140850688);
        }
      }

      int intValue2 =
          super.mcaB.MC_METHODVG().MC_METHODaG(null, MC_CLASSMA.MC_FIELDNC).MC_FIELD_C & 16777215;
      return new ClickGuiTheme(intValue2 | 1140850688);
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
