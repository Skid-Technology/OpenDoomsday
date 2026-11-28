package com.doomsdayclient.gui.component;

import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.render.UiRenderHelperEntry;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.math.MathHelper;

public abstract class GuiContainer extends GuiComponent {
  public FastArrayList fastArrayList = new FastArrayList();
  public boolean initialized = true;
  public boolean running = true;
  public boolean loaded = true;
  private ButtonClickListener buttonClickListener;
  private float speed;
  private float range;
  private boolean ready;
  private float distance;
  private float factor;
  private float progress;
  private float opacity;
  private float lineWidth;
  private float minValue;
  private float maxValue;
  private boolean cancelled;

  @Override
  public void execute6() {
    for (int index17 = 0; index17 < this.fastArrayList.getIndex(); index17++) {
      GuiComponent guiComponent;
      (guiComponent = (GuiComponent) this.fastArrayList.getObject(index17)).execute6();
      ExpandableModulePanel expandableModulePanel2;
      if ((expandableModulePanel2 = guiComponent.expandableModulePanel) != null
          && expandableModulePanel2.isActive()) {
        expandableModulePanel2.execute6();
      }
    }

    super.execute6();
  }

  public final void setFactor(float factor2) {
    this.factor = factor2;
  }

  public final void setProgress(float progress2) {
    this.progress = progress2;
  }

  public final void setLineWidth(float lineWidth2) {
    this.lineWidth = lineWidth2;
  }

  public final void setMaxValue(float maxValue2) {
    this.maxValue = maxValue2;
  }

  public final boolean isCancelled() {
    return this.cancelled;
  }

  public final void reset5() {
    this.cancelled = true;
  }

  private void execute13() {
    if (super.guiContainer != null) {
      if (this.progress != 0.0F
          || this.factor != 0.0F
          || this.maxValue != 0.0F
          || this.lineWidth != 0.0F) {
        float factor2 = this.getZ2();
        float progress2 = this.getWidth();
        if (this.progress != 0.0F) {
          progress2 = this.progress;
        }

        if (this.factor != 0.0F) {
          factor2 = this.factor;
        }

        if (this.lineWidth != 0.0F && factor2 > super.guiContainer.getZ2() * this.lineWidth) {
          factor2 = super.guiContainer.getZ2() * this.lineWidth;
        }

        if (this.maxValue != 0.0F && progress2 > super.guiContainer.getWidth() * this.maxValue) {
          progress2 = super.guiContainer.getWidth() * this.maxValue;
        }

        this.applyFloat2(factor2, progress2);
      }

      if (this.cancelled) {
        this.dispatch(
            (super.guiContainer.getZ2() - this.getZ2()) / 2.0F,
            (super.guiContainer.getWidth() - this.getWidth()) / 2.0F);
      }
    }
  }

  @Override
  public void updateFloat(float floatValue, float floatValue2) {
    super.updateFloat(floatValue, floatValue2);
    this.execute13();
  }

  @Override
  public void setFloat(float floatValue) {
    super.setFloat(floatValue);
    this.execute13();
  }

  @Override
  public void applyFloat(float floatValue, boolean flag) {
    super.applyFloat(floatValue, flag);
    this.execute13();
  }

  @Override
  public void execute3() {
    super.execute3();
    this.execute13();
  }

  @Override
  public void writeFloat(float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {
    if (super.guiActionListener != null) {
      float quotient = floatValue / super.guiActionListener.getFloat();
      floatValue2 /= super.guiActionListener.getFloat();
    }

    if (this.isValid()) {
      this.distance = super.y - floatValue2;
      this.speed = super.y;
      if (super.guiContainer instanceof SliderTrackComponent) {
        ((SliderTrackComponent) super.guiContainer).writeGuiContainer(this);
      }
    }
  }

  @Override
  public void applyFloat(
      float range2,
      float floatValue,
      float floatValue2,
      float floatValue3,
      KeyNameRegistry keyNameRegistry) {
    if (super.guiActionListener != null) {
      float quotient = range2 / super.guiActionListener.getFloat();
      floatValue /= super.guiActionListener.getFloat();
    }

    if (this.isValid()) {
      range2 = this.distance + floatValue;
      if ((range2 = MathHelper.parseFloat(this.speed - range2)) > this.range) {
        this.range = range2;
      }

      this.dispatch(this.getX(), this.distance + floatValue);
      if (super.guiContainer instanceof SliderTrackComponent) {
        ((SliderTrackComponent) super.guiContainer).applyGuiContainer(this);
      }
    }
  }

  @Override
  public void processFloat(float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {
    if (this.isValid()) {
      this.ready = (this.range > super.width / 4.0F);
      this.range = 0.0F;
      super.processFloat(floatValue, floatValue2, keyNameRegistry);
      if (super.guiContainer instanceof SliderTrackComponent) {
        ((SliderTrackComponent) super.guiContainer).setGuiContainer(this);
      }
    }
  }

  public boolean isValid() {
    if (super.guiContainer == null) {
      return false;
    } else {
      return ((super.guiContainer instanceof SliderTrackComponent)
          && (((SliderTrackComponent) super.guiContainer).isFocused()));
    }
  }

  @Override
  public void updateFloat(float floatValue, float floatValue2, KeyNameRegistry keyNameRegistry) {}

  public void applyGuiComponent(
      GuiComponent guiComponent,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {}

  public void updateGuiComponent(GuiComponent guiComponent, float floatValue, float floatValue2) {}

  public void applyGuiComponent(GuiComponent guiComponent, float floatValue, float floatValue2) {}

  public void writeGuiComponent(GuiComponent guiComponent, float floatValue) {}

  public void processGuiComponent(GuiComponent guiComponent, float floatValue) {}

  public void applyGuiComponent(GuiComponent guiComponent, float floatValue) {}

  public void updateGuiComponent(GuiComponent guiComponent, float floatValue) {}

  public void applyGuiComponent(GuiComponent guiComponent, boolean flag) {}

  @Override
  public void setUiRenderHelper(UiRenderHelper uiRenderHelper) {
    this.applyUiRenderHelper(uiRenderHelper);
  }

  @Override
  public void applyUiRenderHelper(
      UiRenderHelper uiRenderHelper, UiRenderHelperEntry uiRenderHelperEntry) {
    this.updateUiRenderHelper(uiRenderHelper, uiRenderHelperEntry);
  }

  public final void applyUiRenderHelper(UiRenderHelper uiRenderHelper) {
    for (int index17 = 0; index17 < this.fastArrayList.getIndex(); index17++) {
      GuiComponent guiComponent;
      if ((guiComponent = (GuiComponent) this.fastArrayList.getObject(index17)).isActive()) {
        guiComponent.setUiRenderHelper(uiRenderHelper);
      }

      ExpandableModulePanel expandableModulePanel2;
      if ((expandableModulePanel2 = guiComponent.expandableModulePanel) != null
          && expandableModulePanel2.isActive()) {
        expandableModulePanel2.setUiRenderHelper(uiRenderHelper);
      }
    }
  }

  public void updateUiRenderHelper(
      UiRenderHelper uiRenderHelper, UiRenderHelperEntry uiRenderHelperEntry) {
    for (int index17 = 0; index17 < this.fastArrayList.getIndex(); index17++) {
      GuiComponent guiComponent;
      if ((guiComponent = (GuiComponent) this.fastArrayList.getObject(index17)).isActive()) {
        guiComponent.applyUiRenderHelper(uiRenderHelper, uiRenderHelperEntry);
      }

      ExpandableModulePanel expandableModulePanel2;
      if ((expandableModulePanel2 = guiComponent.expandableModulePanel) != null
          && expandableModulePanel2.isActive()) {
        expandableModulePanel2.applyUiRenderHelper(uiRenderHelper, uiRenderHelperEntry);
      }
    }
  }

  @Override
  public void applyRenderHelper(RenderHelper renderHelper, float floatValue) {
    this.updateRenderHelper(renderHelper, floatValue);
  }

  public final void updateRenderHelper(RenderHelper renderHelper, float floatValue) {
    for (int index17 = 0; index17 < this.fastArrayList.getIndex(); index17++) {
      GuiComponent guiComponent;
      if ((guiComponent = (GuiComponent) this.fastArrayList.getObject(index17)).isActive()) {
        guiComponent.applyRenderHelper(renderHelper, floatValue);
      }

      ExpandableModulePanel expandableModulePanel2;
      if ((expandableModulePanel2 = guiComponent.expandableModulePanel) != null
          && expandableModulePanel2.isActive()) {
        expandableModulePanel2.applyRenderHelper(renderHelper, floatValue);
      }
    }
  }

  @Override
  public void applyFloat3(float pitch2, float scale2) {
    if (pitch2 < 0.0F) {
      pitch2 = 0.0F;
    }

    if (scale2 < 0.0F) {
      scale2 = 0.0F;
    }

    byte byteValue = 0;
    float pitch3 = super.pitch;
    float scale3 = super.scale;
    if (super.pitch != pitch2) {
      super.pitch = pitch2;
      byteValue = 1;
    }

    if (super.scale != scale2) {
      super.scale = scale2;
      byteValue = 1;
    }

    if (byteValue != 0) {
      if (this.loaded) {
        pitch2 = super.pitch - pitch3;
        scale2 = super.scale - scale3;

        for (int index17 = 0; index17 < this.fastArrayList.getIndex(); index17++) {
          ((GuiComponent) this.fastArrayList.getObject(index17)).updateFloat(pitch2, scale2);
        }
      }

      this.update();
      this.writeFloat(pitch3, scale3);
    }
  }

  @Override
  public void writeFloat(float pitch2, boolean flag) {
    float pitch3 = super.pitch;
    if (pitch2 < 0.0F) {
      pitch2 = 0.0F;
    }

    if (super.pitch != pitch2) {
      float pitch4 = super.pitch;
      super.pitch = pitch2;
      if (this.loaded) {
        pitch2 = super.pitch - pitch3;

        for (int index17 = 0; index17 < this.fastArrayList.getIndex(); index17++) {
          ((GuiComponent) this.fastArrayList.getObject(index17)).applyFloat(pitch2, flag);
        }
      }

      this.update();
      this.writeFloat(pitch4, super.scale);
    }
  }

  @Override
  public void setFloat3(float scale2) {
    float scale3 = super.scale;
    if (scale2 < 0.0F) {
      scale2 = 0.0F;
    }

    if (super.scale != scale2) {
      float scale4 = super.scale;
      super.scale = scale2;
      if (this.loaded) {
        scale2 = super.scale - scale3;

        for (int index17 = 0; index17 < this.fastArrayList.getIndex(); index17++) {
          ((GuiComponent) this.fastArrayList.getObject(index17)).setFloat(scale2);
        }
      }

      this.update();
      this.writeFloat(super.pitch, scale4);
    }
  }

  @Override
  public void e_() {
    for (int index17 = 0; index17 < this.fastArrayList.getIndex(); index17++) {
      ((GuiComponent) this.fastArrayList.getObject(index17)).e_();
    }
  }

  public final boolean supportsFloat(float floatValue, float floatValue2) {
    if (!super.active) {
      return false;
    } else if (super.matchesFloat(floatValue, floatValue2)) {
      return true;
    } else {
      if (this.running) {
        for (int index17 = this.fastArrayList.getIndex() - 1; index17 >= 0; index17 += -1) {
          if (((GuiComponent) this.fastArrayList.getObject(index17))
              .matchesFloat(floatValue, floatValue2)) {
            return true;
          }
        }
      }

      return false;
    }
  }

  @Override
  public boolean matchesFloat(float floatValue, float floatValue2) {
    return this.supportsFloat(floatValue, floatValue2);
  }

  public void dispatch() {
    for (int index17 = this.fastArrayList.getIndex() - 1; index17 >= 0; index17 += -1) {
      this.containsGuiComponent((GuiComponent) this.fastArrayList.getObject(index17));
    }
  }

  public boolean matchesGuiComponent(GuiComponent guiComponent) {
    if (this == guiComponent || guiComponent == null || guiComponent.guiContainer == this) {
      return false;
    } else if (guiComponent instanceof ExpandableModulePanel) {
      return false;
    } else {
      int intValue;
      if ((intValue = guiComponent.guiContainer != null ? 1 : 0) != 0) {
        guiComponent.guiContainer.containsGuiComponent(guiComponent);
      }

      guiComponent.onGuiContainer(this);
      this.fastArrayList.matchesObject(guiComponent);
      if (intValue == 0
          && guiComponent.canRun()
          && super.guiActionListener != null
          && super.guiActionListener.canRun()) {
        guiComponent.clearState();
      }

      return true;
    }
  }

  @Override
  public void clearState() {
    for (int index17 = 0; index17 < this.fastArrayList.getIndex(); index17++) {
      if (((GuiComponent) this.fastArrayList.getObject(index17)).hasActive()) {
        ((GuiComponent) this.fastArrayList.getObject(index17)).clearState();
      }
    }

    super.clearState();
  }

  @Override
  public void reset2() {
    for (int index17 = 0; index17 < this.fastArrayList.getIndex(); index17++) {
      if (((GuiComponent) this.fastArrayList.getObject(index17)).hasActive()) {
        ((GuiComponent) this.fastArrayList.getObject(index17)).reset2();
      }
    }

    super.reset2();
  }

  public boolean supportsGuiComponent(GuiComponent guiComponent) {
    if (this == guiComponent || guiComponent == null || guiComponent.guiContainer == this) {
      return false;
    } else if (guiComponent instanceof ExpandableModulePanel) {
      return false;
    } else {
      int intValue;
      if ((intValue = guiComponent.guiContainer != null ? 1 : 0) != 0) {
        guiComponent.guiContainer.containsGuiComponent(guiComponent);
      }

      guiComponent.onGuiContainer(this);
      this.fastArrayList.applyInt(0, guiComponent);
      if (intValue == 0
          && guiComponent.canRun()
          && super.guiActionListener != null
          && super.guiActionListener.canRun()) {
        guiComponent.clearState();
      }

      return true;
    }
  }

  public boolean containsGuiComponent(GuiComponent guiComponent) {
    int intValue;
    if (guiComponent != null && (intValue = this.fastArrayList.getInt(guiComponent)) >= 0) {
      guiComponent.onGuiContainer(null);
      this.fastArrayList.findObject(intValue);
      return true;
    } else {
      return false;
    }
  }

  @Override
  public void setGuiActionListener(GuiActionListener guiActionListener2) {
    super.setGuiActionListener(guiActionListener2);

    for (int index17 = 0; index17 < this.fastArrayList.getIndex(); index17++) {
      GuiComponent guiComponent;
      (guiComponent = (GuiComponent) this.fastArrayList.getObject(index17))
          .setGuiActionListener(guiActionListener2);
      if (guiComponent.getExpandableModulePanel() != null) {
        guiComponent.getExpandableModulePanel().setGuiActionListener(guiActionListener2);
      }
    }
  }

  @Override
  public void update() {
    super.update();

    for (int index17 = 0; index17 < this.fastArrayList.getIndex(); index17++) {
      GuiComponent guiComponent;
      if ((guiComponent = (GuiComponent) this.fastArrayList.getObject(index17)).isActive2()) {
        guiComponent.d_();
        guiComponent.update();
        if (guiComponent.expandableModulePanel != null) {
          guiComponent.expandableModulePanel.d_();
          guiComponent.expandableModulePanel.update();
        }
      }
    }
  }

  @Override
  public void execute7() {
    this.execute3();

    for (int index17 = 0; index17 < this.fastArrayList.getIndex(); index17++) {
      ((GuiComponent) this.fastArrayList.getObject(index17)).execute7();
    }
  }

  public FastArrayList getFastArrayList() {
    return this.fastArrayList;
  }

  @Override
  public boolean isReady() {
    if (super.guiActionListener == null) {
      return false;
    } else if (this == super.guiActionListener.getGuiComponent4()) {
      return true;
    } else {
      for (int index17 = 0; index17 < this.fastArrayList.getIndex(); index17++) {
        if (((GuiComponent) this.fastArrayList.getObject(index17)).isReady()) {
          return true;
        }
      }

      return false;
    }
  }
}
