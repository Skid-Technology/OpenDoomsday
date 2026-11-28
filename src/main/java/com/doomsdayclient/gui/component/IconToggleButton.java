package com.doomsdayclient.gui.component;

import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.render.GlStateGuard1_15;
import com.doomsdayclient.render.RenderHelper;

public final class IconToggleButton extends ImageButtonComponent {
  private ClickGuiTheme clickGuiTheme6;
  private ClickGuiTheme clickGuiTheme7;
  private boolean loaded;
  public ButtonClickListener buttonClickListener2;
  private ClickGuiTheme clickGuiTheme8;

  public IconToggleButton() {}

  public IconToggleButton(float floatValue) {
    this.updateFloat(floatValue, 0.0F, 16.0F, 16.0F);
  }

  @Override
  public final void applyUiRenderHelper(UiRenderHelper uiRenderHelper) {
    ClickGuiTheme clickGuiTheme9 = null;
    if (this.loaded) {
      if (this.clickGuiTheme6 != null) {
        if (super.initialized) {
          clickGuiTheme9 = this.clickGuiTheme7;
        } else {
          clickGuiTheme9 = this.clickGuiTheme6;
        }
      }
    } else if (super.initialized) {
      clickGuiTheme9 = super.clickGuiTheme2;
    } else if (super.clickGuiTheme != null) {
      clickGuiTheme9 = super.clickGuiTheme;
    }

    if (clickGuiTheme9 != null) {
      uiRenderHelper.applyInt(
          super.mode, super.state, super.flags, super.limit, clickGuiTheme9.getInt7());
    }
  }

  @Override
  public final void applyRenderHelper(RenderHelper renderHelper) {
    GlStateGuard1_15 glStateGuard1_15 = renderHelper.glStateGuard1_15;
    ClickGuiTheme clickGuiTheme9 = null;
    if (this.loaded) {
      if (this.clickGuiTheme6 != null) {
        if (super.initialized) {
          clickGuiTheme9 = this.clickGuiTheme7;
        } else {
          clickGuiTheme9 = this.clickGuiTheme6;
        }
      }
    } else if (super.initialized) {
      clickGuiTheme9 = super.clickGuiTheme2;
    } else if (super.clickGuiTheme != null) {
      clickGuiTheme9 = super.clickGuiTheme;
    }

    if (clickGuiTheme9 != null) {
      clickGuiTheme9.render();
      glStateGuard1_15.draw(super.mode, super.state, super.flags, super.limit);
    }
  }

  @Override
  public final void setClickGuiTheme(ClickGuiTheme clickGuiTheme82) {
    super.setClickGuiTheme(clickGuiTheme82);
    this.clickGuiTheme8 = clickGuiTheme82;
  }

  @Override
  public final void updateFloat(
      float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {
    if (keyNameRegistry == KeyCode.keyNameRegistry33) {
      this.loaded = !(this.loaded);
      if (this.loaded) {
        this.clickGuiTheme8 = super.clickGuiTheme;
        if (super.accountStatusHeader2 != null
            && super.accountStatusHeader2.clickGuiTheme == super.clickGuiTheme) {
          super.accountStatusHeader2.clickGuiTheme = this.clickGuiTheme6;
        }

        super.clickGuiTheme = this.clickGuiTheme6;
      } else {
        if (super.accountStatusHeader2 != null
            && super.accountStatusHeader2.clickGuiTheme == super.clickGuiTheme) {
          super.accountStatusHeader2.clickGuiTheme = this.clickGuiTheme8;
        }

        super.clickGuiTheme = this.clickGuiTheme8;
      }

      if (this.buttonClickListener2 != null) {
        this.buttonClickListener2.applyGuiComponent(this, floatValue, floatValue2, keyNameRegistry);
      }
    }
  }

  public final void onClickGuiTheme(ClickGuiTheme clickGuiTheme62) {
    this.clickGuiTheme6 = clickGuiTheme62;
    this.clickGuiTheme7 = this.clickGuiTheme6.withFloat(0.4F);
  }

  public final boolean isLoaded() {
    return this.loaded;
  }
}
