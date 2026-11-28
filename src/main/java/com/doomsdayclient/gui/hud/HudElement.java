package com.doomsdayclient.gui.hud;

import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.render.Hud;
import com.doomsdayclient.render.font.AbstractFontRenderer;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.util.collections.FastArrayList;

public abstract class HudElement {
  public int index;
  private int count;
  public int size;
  public int length;
  public final Hud hud;
  public final ModuleManager moduleManager;
  public HudElement hudElement;
  public int capacity;
  public FastArrayList fastArrayList = new FastArrayList();
  public int offset;
  public int delay;
  public ModeSetting modeSetting;
  public ModeSetting modeSetting2;
  public IntSetting intSetting;
  public IntSetting intSetting2;
  public BooleanSetting booleanSetting;
  public boolean enabled;
  public boolean active;
  public int ticks;

  public HudElement(Hud hud2) {
    this.hud = hud2;
    this.moduleManager = hud2.moduleManager;
  }

  public final void update() {
    this.enabled = false;
  }

  public abstract void applyUiRenderHelper(UiRenderHelper uiRenderHelper);

  public final void refresh() {
    if (this.modeSetting.getInt() == 0) {
      this.size = 0;
    } else if (this.modeSetting.getInt() == 1) {
      this.size = 1;
    } else if (this.modeSetting.getInt() == 2) {
      this.size = 2;
    } else if (this.modeSetting.getInt() == 3) {
      this.size = 3;
    } else {
      this.size = 4;
    }

    if (this.modeSetting2.getInt() == 0) {
      this.length = 0;
    } else if (this.modeSetting2.getInt() == 1) {
      this.length = 1;
    } else if (this.modeSetting2.getInt() == 2) {
      this.length = 2;
    } else if (this.modeSetting2.getInt() == 3) {
      this.length = 3;
    } else {
      this.length = 4;
    }

    if (this.hudElement != null) {
      this.size = this.hudElement.size;
      this.length = this.hudElement.length;
    }

    this.index = this.intSetting.getIndex();
    this.count = this.intSetting2.getIndex();
  }

  public abstract void setUiRenderHelper(UiRenderHelper uiRenderHelper);

  private HudElement rootElement() {
    HudElement root = this;
    while (root.hudElement != null) {
      root = root.hudElement;
    }
    return root;
  }

  public final boolean isValid() {
    int alignment = this.rootElement().size;
    return alignment == 0 || alignment == 2;
  }

  public final boolean isReady() {
    int alignment = this.rootElement().length;
    return alignment == 0 || alignment == 2;
  }

  public final boolean isSupported() {
    int alignment = this.rootElement().length;
    return alignment == 3 || alignment == 1;
  }

  public final int findInt(int intValue) {
    intValue = this.createInt(intValue, this.offset);
    if (this.size == 1 || this.size == 3) {
      return intValue - this.offset;
    } else {
      return this.size == 4 ? intValue - this.offset : intValue;
    }
  }

  public int getInt(int intValue) {
    return this.findInt(intValue) + this.offset;
  }

  public final int fromInt(int intValue) {
    intValue = this.computeInt(intValue, this.delay);
    if (this.length == 1 || this.length == 3) {
      return intValue - this.delay;
    } else {
      return this.length == 4 ? intValue - this.delay : intValue;
    }
  }

  private int parseInt(int intValue) {
    return this.fromInt(intValue) + this.delay;
  }

  public int createInt(int total, int intValue) {
    if (this.hudElement != null) {
      if (this.capacity == 3) {
        total = this.hudElement.getInt(total);
        if (this.size == 3 || this.size == 1 || this.size == 4) {
          total += intValue;
        }

        return total;
      }

      if (this.capacity == 2) {
        total = this.hudElement.findInt(total);
        if (this.size == 0 || this.size == 2) {
          total -= intValue;
        }

        return total;
      }
    }

    if (this.size == 0) {
      return this.index;
    } else if (this.size == 1) {
      return total / 2 - this.index;
    } else if (this.size == 2) {
      return total / 2 + this.index;
    } else if (this.size == 3) {
      return total - this.index;
    } else {
      return this.size == 4 ? (total + intValue) / 2 + this.index : this.index;
    }
  }

  public final int computeInt(int total, int intValue) {
    if (this.hudElement != null) {
      if (this.capacity == 4) {
        total = this.hudElement.parseInt(total);
        if (this.length == 3 || this.length == 1 || this.length == 4) {
          total += intValue;
        }

        return total;
      }

      if (this.capacity == 1) {
        total = this.hudElement.fromInt(total);
        if (this.length == 0 || this.length == 2) {
          total -= intValue;
        }

        return total;
      }
    }

    if (this.length == 0) {
      return this.count;
    } else if (this.length == 1) {
      return total / 2 - this.count;
    } else if (this.length == 2) {
      return total / 2 + this.count;
    } else if (this.length == 3) {
      return total - this.count;
    } else {
      return this.length == 4 ? (total + intValue) / 2 + this.count : this.count;
    }
  }

  public boolean isActive() {
    return this.booleanSetting.isActive();
  }

  public AbstractFontRenderer getAbstractFontRender() {
    return null;
  }

  public float getFloat() {
    return 0.0F;
  }
}
