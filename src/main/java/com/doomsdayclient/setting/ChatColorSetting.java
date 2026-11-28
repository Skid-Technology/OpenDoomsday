package com.doomsdayclient.setting;

import com.doomsdayclient.gui.click.ChatColorSettingAction;
import com.doomsdayclient.setting.visitor.ChatColorSettingVisitor;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;

public class ChatColorSetting extends Setting {
  public static final ProtectedString[] PROTECTED_STRINGS =
      new ProtectedString[] {
        StringTable.STR_BLACK,
        StringTable.STR_DARK_BLUE,
        StringTable.STR_DARK_GREEN,
        StringTable.STR_DARK_AQUA,
        StringTable.STR_DARK_RED,
        StringTable.STR_DARK_PURPLE,
        StringTable.STR_GOLD,
        StringTable.STR_GRAY,
        StringTable.STR_DARK_GRAY,
        StringTable.STR_BLUE,
        StringTable.STR_GREEN,
        StringTable.STR_AQUA,
        StringTable.STR_RED,
        StringTable.STR_LIGHT_PURPLE,
        StringTable.STR_YELLOW,
        StringTable.STR_WHITE
      };
  public static final int[] INTS =
      new int[] {
        0, 170, 43520, 43690, 11141120, 11141290, 16755200, 11184810, 5592405, 5592575, 5635925,
        5636095, 16733525, 16733695, 16777045, 16777215
      };
  private int index;
  private int count;
  public FastArrayList fastArrayList2 = new FastArrayList(2);

  public ChatColorSetting(ProtectedString text) {
    super(text);
  }

  private void setChatColorSettingAc(ChatColorSettingAction chatColorSettingAc) {
    for (int index2 = 0; index2 < this.fastArrayList2.getIndex(); index2++) {
      ChatColorSettingVisitor chatColorSettingVisitor;
      if ((chatColorSettingVisitor =
              (ChatColorSettingVisitor) this.fastArrayList2.getObject(index2))
          != chatColorSettingAc) {
        chatColorSettingVisitor.setChatColorSetting(this);
      }
    }
  }

  public final boolean matchesInt(int shift) {
    return ((this.index >>> shift & 1) == 1);
  }

  public final boolean supportsInt(int selector) {
    switch (selector) {
      case 0:
        if ((this.index & 1) == 1) {
          return true;
        }

        return false;
      case 170:
        if ((this.index >>> 1 & 1) == 1) {
          return true;
        }

        return false;
      case 43520:
        if ((this.index >>> 2 & 1) == 1) {
          return true;
        }

        return false;
      case 43690:
        if ((this.index >>> 3 & 1) == 1) {
          return true;
        }

        return false;
      case 5592405:
        if ((this.index >>> 8 & 1) == 1) {
          return true;
        }

        return false;
      case 5592575:
        if ((this.index >>> 9 & 1) == 1) {
          return true;
        }

        return false;
      case 5635925:
        if ((this.index >>> 10 & 1) == 1) {
          return true;
        }

        return false;
      case 5636095:
        if ((this.index >>> 11 & 1) == 1) {
          return true;
        }

        return false;
      case 11141120:
        if ((this.index >>> 4 & 1) == 1) {
          return true;
        }

        return false;
      case 11141290:
        if ((this.index >>> 5 & 1) == 1) {
          return true;
        }

        return false;
      case 11184810:
        if ((this.index >>> 7 & 1) == 1) {
          return true;
        }

        return false;
      case 16733525:
        if ((this.index >>> 12 & 1) == 1) {
          return true;
        }

        return false;
      case 16733695:
        if ((this.index >>> 13 & 1) == 1) {
          return true;
        }

        return false;
      case 16755200:
        if ((this.index >>> 6 & 1) == 1) {
          return true;
        }

        return false;
      case 16777045:
        if ((this.index >>> 14 & 1) == 1) {
          return true;
        }

        return false;
      case 16777215:
        if ((this.index >>> 15 & 1) == 1) {
          return true;
        }

        return false;
      default:
        return false;
    }
  }

  @Override
  public final void update() {
    this.index = this.count;
    this.setChatColorSettingAc(null);
  }

  public final void applyInt(
      int shift, boolean flag, ChatColorSettingAction chatColorSettingAction) {
    int index2 = this.index;
    if (flag) {
      this.index |= 1 << shift;
    } else {
      this.index &= ~(1 << shift);
    }

    super.enabled = true;
    if (index2 != this.index) {
      this.setChatColorSettingAc(chatColorSettingAction);
    }
  }

  @Override
  public final void setObject(Object object) {
    if (object != null && object instanceof Number) {
      this.index = ((Number) object).intValue();
      super.enabled = true;
      this.setChatColorSettingAc(null);
    }
  }

  public final ChatColorSetting build(ModeSetting modeSetting, int... integers) {
    return (ChatColorSetting) super.configure(modeSetting, integers);
  }

  @Override
  public final Object getObject() {
    return this.index == this.count ? null : this.index;
  }

  @Override
  public final Setting appendByte(byte byteValue) {
    return (ChatColorSetting) super.appendByte(byteValue);
  }

  @Override
  public final Setting append(BooleanSetting booleanSetting, boolean flag) {
    return (ChatColorSetting) super.append(booleanSetting, flag);
  }

  @Override
  public final Setting configure(BooleanSetting booleanSetting, boolean flag) {
    return (ChatColorSetting) super.configure(booleanSetting, flag);
  }

  @Override
  public final Setting configure(ModeSetting modeSetting, int... integers) {
    return this.build(modeSetting, integers);
  }

  @Override
  public final Setting appendProtectedString(ProtectedString text) {
    return (ChatColorSetting) super.appendProtectedString(text);
  }

  @Override
  public final Setting withProtectedString(ProtectedString text) {
    return (ChatColorSetting) super.withProtectedString(text);
  }
}
