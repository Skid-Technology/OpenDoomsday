package com.doomsdayclient.gui.hud;

import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.theme.OverlayRenderMetrics;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.render.Hud;
import com.doomsdayclient.render.font.AbstractFontRenderer;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.math.MathHelper;

public abstract class HudMetricElement extends HudElement {
  @Deprecated private HudMetricElement hudMetricElement;
  @Deprecated private HudMetricElement hudMetricElement2;
  public int count;
  public int color;
  private float x;
  public final FastArrayList fastArrayList2 = new FastArrayList();

  public HudMetricElement(Hud hud2) {
    super(hud2);
  }

  public final HudMetricElement append() {
    HudMetricElement current = this;
    while (current != null) {
      HudMetricElement next = null;
      FastArrayList elements = current.hud.readFastArrayList();
      for (int index = 0; index < elements.getIndex(); index++) {
        if (elements.getObject(index) instanceof HudMetricElement candidate
            && candidate != current
            && candidate.hudElement == current
            && candidate.capacity == 3) {
          next = candidate;
          break;
        }
      }
      if (next != null && next.isActive()) {
        return next;
      }
      current = next;
    }
    return null;
  }

  @Override
  public AbstractFontRenderer getAbstractFontRender() {
    return super.hud.getHudWatermarkElemen().getAbstractFontRender();
  }

  @Override
  public final int createInt(int total, int intValue) {
    if (super.hudElement != null && super.hudElement.isActive()) {
      if (super.capacity == 3) {
        total = super.hudElement.getInt(total);
        if (super.size == 3 || super.size == 1) {
          total += intValue;
        }

        if (super.hudElement instanceof HudMetricElement) {
          return total;
        }

        return total;
      }

      if (super.capacity == 2) {
        total = super.hudElement.findInt(total);
        if (super.size == 0 || super.size == 2) {
          total -= intValue;
        }

        return total;
      }
    }

    return super.createInt(total, intValue);
  }

  @Override
  public void setUiRenderHelper(UiRenderHelper uiRenderHelper) {
    this.count = 0;
    this.color = 5;

    for (int index2 = 0; index2 < this.fastArrayList2.getIndex(); index2++) {
      HudTextFormatter hudTextFormatter;
      (hudTextFormatter = (HudTextFormatter) this.fastArrayList2.getObject(index2)).execute();
      int count2;
      if ((count2 = hudTextFormatter.getInt(uiRenderHelper)) > this.count) {
        this.count = count2;
      }
    }

    if (super.hud.booleanSetting23.isActive()) {
      super.delay = ModuleFactory.getInt(super.hud.intSetting17.getIndex() * uiRenderHelper.x);
    } else {
      super.delay = this.count;
    }

    if (this.fastArrayList2.getIndex() == 0) {
      super.offset = 0;
    } else {
      int offset2 = 0 + MathHelper.computeInt((super.delay - this.count) / 2, 0);

      for (int index3 = 0; index3 < this.fastArrayList2.getIndex(); index3++) {
        HudTextFormatter hudTextFormatter2 =
            (HudTextFormatter) this.fastArrayList2.getObject(index3);
        offset2 += hudTextFormatter2.findInt(uiRenderHelper);
        if (index3 < this.fastArrayList2.getIndex() - 1) {
          offset2 += this.color;
        }
      }

      offset2 += MathHelper.computeInt((super.delay - this.count) / 2, 0);
      super.offset = offset2;
      if (this.append() != null && super.hud.booleanSetting24.isActive()) {
        super.offset += 6;
      }
    }
  }

  @Override
  public final void applyUiRenderHelper(UiRenderHelper uiRenderHelper) {
    if (!super.enabled) {
      super.enabled = true;
      if (this.isActive()) {
        int intValue = this.createInt(uiRenderHelper.getRenderHelper().index, super.offset);
        int intValue2 = this.computeInt(uiRenderHelper.getRenderHelper().count, super.delay);
        int index2 = super.size;
        int length2 = super.length;
        if (index2 == 1 || index2 == 3) {
          intValue -= super.offset;
        }

        if (length2 == 1 || length2 == 3) {
          intValue2 -= super.delay;
        }

        if (index2 == 4) {
          intValue -= super.offset;
        }

        if (length2 == 4) {
          intValue2 -= super.delay;
        }

        length2 =
            MathHelper.createInt(
                ModuleFactory.getInt(super.hud.intSetting18.getIndex() * uiRenderHelper.x),
                super.delay / 2);
        index2 = intValue + MathHelper.computeInt((super.delay - this.count) / 2, 0);

        for (int index3 = 0; index3 < this.fastArrayList2.getIndex(); index3++) {
          HudTextFormatter hudTextFormatter;
          (hudTextFormatter = (HudTextFormatter) this.fastArrayList2.getObject(index3)).index =
              index2;
          hudTextFormatter.count =
              intValue2 + (super.delay - hudTextFormatter.getInt(uiRenderHelper)) / 2;
          index2 += hudTextFormatter.findInt(uiRenderHelper);
          if (index3 < this.fastArrayList2.getIndex() - 1) {
            index2 += this.color;
          }
        }

        index2 += MathHelper.computeInt((super.delay - this.count) / 2, 0);
        HudElement hudElement2 = super.hudElement;
        HudMetricElement hudMetricElement3;
        if (super.hudElement instanceof HudMetricElement && super.capacity == 3) {
          while (hudElement2 != null && !hudElement2.isActive()) {
            hudElement2 = hudElement2.hudElement;
          }

          hudMetricElement3 = (HudMetricElement) hudElement2;
        } else {
          hudMetricElement3 = null;
        }

        HudMetricElement hudMetricElement4 = this.append();
        if (super.hud.booleanSetting23.isActive() && this.fastArrayList2.getIndex() > 0) {
          if (hudMetricElement3 != null
              && hudMetricElement3.isActive()
              && hudMetricElement4 != null
              && hudMetricElement4.isActive()) {
            length2 = 0;
          } else if (hudMetricElement3 != null && hudMetricElement3.isActive()) {
            length2 = OverlayRenderMetrics.createInt(0, length2, length2, 0);
          } else if (hudMetricElement4 != null && hudMetricElement4.isActive()) {
            length2 = OverlayRenderMetrics.createInt(length2, 0, 0, length2);
          } else {
            length2 = OverlayRenderMetrics.createInt(length2, length2, length2, length2);
          }

          if (hudMetricElement4 != null) {
            index2 =
                hudMetricElement4.createInt(
                    uiRenderHelper.getRenderHelper().index, hudMetricElement4.offset);
          }

          float floatValue = intValue;
          float floatValue2 = intValue2;
          float floatValue3 = index2;
          float sum = intValue2 + super.delay;
          int height = super.hud.colorSetting9.height;
          uiRenderHelper.writeFloat(floatValue, floatValue2, floatValue3, sum, length2, height);
        }

        for (int index4 = 0; index4 < this.fastArrayList2.getIndex(); index4++) {
          ((HudTextFormatter) this.fastArrayList2.getObject(index4))
              .setUiRenderHelper(uiRenderHelper);
        }

        if (hudMetricElement4 != null && super.hud.booleanSetting24.isActive()) {
          intValue = intValue2 + (super.delay - 10) / 2;
          intValue2 = index2 - 4 - 2;
          index2 += -2;
          uiRenderHelper.applyInt(intValue2, intValue, index2, intValue + 10, 2, -1711276033);
        }
      }
    }
  }

  @Override
  public final int getInt(int intValue) {
    return super.getInt(intValue);
  }

  @Override
  public float getFloat() {
    return this.x;
  }
}
