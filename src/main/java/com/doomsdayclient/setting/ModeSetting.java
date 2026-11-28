package com.doomsdayclient.setting;

import com.doomsdayclient.gui.click.ModeSettingAction;
import com.doomsdayclient.module.render.RenderSettings;
import com.doomsdayclient.setting.visitor.ModeSettingVisitor;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;

public class ModeSetting extends Setting {
  public ProtectedString[] protectedStrings;
  private int index;
  private int count;
  public boolean active;
  public boolean visible;
  public boolean initialized;
  private boolean[] flags;
  private RenderSettings renderSettings;
  public FastArrayList fastArrayList2 = new FastArrayList(2);

  @Override
  public final void setObject(Object object) {
    if (object != null) {
      if (object instanceof ProtectedString) {
        this.index = this.getInt((ProtectedString) object);
        super.enabled = true;
        this.setModeSettingVisitor(null);
        return;
      }

      this.index = this.getInt(new ProtectedString(object.toString()));
      super.enabled = true;
      this.setModeSettingVisitor(null);
    }
  }

  public ModeSetting(ProtectedString text) {
    super(text);
  }

  public final ModeSetting appendBooleanArray(boolean... flags2) {
    this.flags = flags2;
    return this;
  }

  public final boolean isActive() {
    return (this.flags != null);
  }

  public final boolean matchesInt(int flagIndex) {
    if (this.flags == null) {
      return true;
    } else {
      return (!(flagIndex >= 0 && flagIndex < this.flags.length) || (this.flags[flagIndex]));
    }
  }

  @Override
  public final void update() {
    this.index = this.count;
    this.setModeSettingVisitor(null);
  }

  public final ModeSetting appendInt(int count2) {
    this.count = count2;
    if (!super.enabled) {
      this.index = count2;
    }

    return this;
  }

  public final ModeSetting appendByte(byte byteValue) {
    return (ModeSetting) super.appendByte(byteValue);
  }

  public final ModeSetting build(ModeSetting modeSetting, int... integers) {
    return (ModeSetting) super.configure(modeSetting, integers);
  }

  public final ModeSetting append2(ModeSetting modeSetting, int... integers) {
    return (ModeSetting) super.append(modeSetting, integers);
  }

  public final ModeSetting append(BooleanSetting booleanSetting, boolean flag) {
    return (ModeSetting) super.append(booleanSetting, flag);
  }

  private void setModeSettingVisitor(ModeSettingVisitor modeSettingVisitor) {
    for (int index2 = 0; index2 < this.fastArrayList2.getIndex(); index2++) {
      ModeSettingVisitor modeSettingVisitor2;
      if ((modeSettingVisitor2 = (ModeSettingVisitor) this.fastArrayList2.getObject(index2))
          != modeSettingVisitor) {
        modeSettingVisitor2.setModeSetting(this);
      }
    }
  }

  public final ModeSetting appendRenderSettings(RenderSettings renderSettings2) {
    this.renderSettings = renderSettings2;
    return this;
  }

  public final void applyProtectedString(
      ProtectedString text, ModeSettingAction modeSettingAction) {
    this.index = this.getInt(text);
    if (this.index == -1) {
      this.index = this.count;
    }

    super.enabled = true;
    this.setModeSettingVisitor(modeSettingAction);
  }

  public final void applyInt(int index2, ModeSettingVisitor modeSettingVisitor) {
    this.index = index2;
    super.enabled = true;
    this.setModeSettingVisitor(modeSettingVisitor);
  }

  public final int getInt(ProtectedString text) {
    for (int protectedStringIndex = 0;
        protectedStringIndex < this.protectedStrings.length;
        protectedStringIndex++) {
      if (text.matchesProtectedCharSeque(this.protectedStrings[protectedStringIndex])) {
        return protectedStringIndex;
      }
    }

    return -1;
  }

  public final ProtectedString getProtectedString() {
    ProtectedStringBuilder builder = new ProtectedStringBuilder();

    for (int protectedStringIndex = 0;
        protectedStringIndex < this.protectedStrings.length;
        protectedStringIndex++) {
      if (this.matchesInt(protectedStringIndex)) {
        builder.appendProtectedCharSeque(this.protectedStrings[protectedStringIndex]);
        if (protectedStringIndex < this.protectedStrings.length - 1) {
          builder.appendChar(',');
          builder.appendChar(' ');
        }
      }
    }

    return builder.getProtectedString();
  }

  public final ProtectedString readProtectedString() {
    return this.protectedStrings[this.getInt()];
  }

  public final int getInt() {
    return this.renderSettings != null ? this.renderSettings.getInt() : this.index;
  }

  @Override
  public final Object getObject() {
    if (this.index == this.count) {
      return null;
    } else if (this.index < 0) {
      return StringTable.STR_NULL2;
    } else {
      return this.index < this.protectedStrings.length ? this.protectedStrings[this.index] : null;
    }
  }

  @Override
  public final Setting configure(BooleanSetting booleanSetting, boolean flag) {
    return (ModeSetting) super.configure(booleanSetting, flag);
  }

  @Override
  public final Setting withProtectedString(ProtectedString protectedString22) {
    super.protectedString2 = protectedString22;
    return this;
  }
}
