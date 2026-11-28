package com.doomsdayclient.gui.hud;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.mc.entity.MinecraftGameBridge;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.helper.HudModuleHelper;
import com.doomsdayclient.module.render.Hud;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.render.font.AbstractFontRenderer;
import com.doomsdayclient.render.font.BitmapFontRenderer;
import com.doomsdayclient.render.font.FontDescriptor;
import com.doomsdayclient.render.mesh.VertexAttributeMode;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.util.collections.FastArrayList;

public class HudTextWidget extends Hud {
  public FastArrayList fastArrayList2 = new FastArrayList();
  private float height = -1.0F;
  private float yaw = -1.0F;
  public long handle;
  public double scale;
  public boolean running;
  public FontDescriptor fontDescriptor;
  public ProtectedString[] protectedStrings2;
  public UiRenderHelper uiRenderHelper;
  public boolean loaded = true;
  public ProtectedString[] protectedStrings3;
  public FontDescriptor fontDescriptor2;

  public HudTextWidget(Hud hud) {
    super(hud);
  }

  @Override
  public float readFloat() {
    return this.getFloat5();
  }

  @Override
  public void update() {}

  @Override
  public void tick() {}

  @Override
  public void execute() {
    if (this.createObject() != null) {
      this.running = super.moduleManager.minecraftBridge.minecraftGameBridge.isActive();
    }
  }

  @Override
  public void execute2() {}

  @Override
  public void dispatch() {}

  @Override
  public void applyRenderHelper(RenderHelper renderHelper) {
    if (ClientState.silent) {
      this.height = this.getFloat5();
      this.setRenderHelper4(renderHelper);
    }
  }

  @Override
  public void setRenderHelper(RenderHelper renderHelper) {
    if (!ClientState.silent) {
      this.height = this.getFloat5();
      if (ClientState.dirty) {
        float height2 = this.height;
        renderHelper.execute6();
        renderHelper.applyFloat(1.0F / height2, 1.0F / height2, 1.0F);
        this.setRenderHelper4(renderHelper);
        renderHelper.execute8();
        return;
      }

      renderHelper.execute6();
      int intValue = this.computeInt();
      int intValue2 = this.getInt2();
      renderHelper.applyInt(intValue, intValue2);
      this.setRenderHelper4(renderHelper);
      renderHelper.onUpdate();
      renderHelper.execute8();
    }
  }

  public void setRenderHelper3(RenderHelper renderHelper3) {
    if (!super.moduleManager.clickGui.isActive9()) {
      FastArrayList fastArrayList3 = this.readFastArrayList();
      if (this.uiRenderHelper == null) {
        this.uiRenderHelper = new UiRenderHelper(renderHelper3, super.moduleManager);
      }

      this.uiRenderHelper.setRenderHelper(renderHelper3);
      if (this.createObject() != null) {
        if (!this.running) {
          if (this.loaded) {
            this.loaded = false;
          }

          long address2 = this.getLong();
          BitmapFontRenderer bitmapFontRenderer =
              super.moduleManager.bitmapFontInstance.bitmapFontRenderer;
          if (super.moduleManager.bitmapFontInstance.bitmapFontRenderer == null) {
            bitmapFontRenderer =
                super.moduleManager.bitmapFontInstance.createBitmapFontRenderer(
                    super.buttonSetting5.getFontDescriptor2(),
                    super.buttonSetting5.getProtectedStrings2());
            super.moduleManager.bitmapFontInstance.bitmapFontRenderer = bitmapFontRenderer;
            this.fontDescriptor = super.buttonSetting5.getFontDescriptor2();
            this.protectedStrings2 = super.buttonSetting5.getProtectedStrings2();
          }

          if (this.fontDescriptor != super.buttonSetting5.getFontDescriptor2()
              && !super.buttonSetting5
                  .getFontDescriptor2()
                  .matchesFontDescriptor(this.fontDescriptor)) {
            bitmapFontRenderer.applyFontDescriptor(super.buttonSetting5.getFontDescriptor2());
            this.fontDescriptor = super.buttonSetting5.getFontDescriptor2();
          }

          if (this.protectedStrings2 != super.buttonSetting5.getProtectedStrings2()) {
            bitmapFontRenderer.setProtectedStringArray(super.buttonSetting5.getProtectedStrings2());
            this.protectedStrings2 = super.buttonSetting5.getProtectedStrings2();
          }

          if (this.height != this.yaw) {
            bitmapFontRenderer.setDouble(this.height);
            this.yaw = this.height;
            super.address = address2;
          }

          this.uiRenderHelper.x = this.height;
          renderHelper3.reset3();
          renderHelper3.setVertexAttributeModArray(VertexAttributeMode.VALUES5);
          renderHelper3.execute();

          for (int index2 = 0; index2 < fastArrayList3.getIndex(); index2++) {
            HudElement hudElement;
            (hudElement = (HudElement) fastArrayList3.getObject(index2)).update();
            hudElement.setUiRenderHelper(this.uiRenderHelper);
          }

          for (int index3 = 0; index3 < fastArrayList3.getIndex(); index3++) {
            ((HudElement) fastArrayList3.getObject(index3))
                .applyUiRenderHelper(this.uiRenderHelper);
          }

          renderHelper3.dispatch();
          renderHelper3.setUiRenderHelper(this.uiRenderHelper);
        }
      }
    }
  }

  public void setUiRenderHelper(UiRenderHelper uiRenderHelper2) {}

  private void setAbstractFontRender(AbstractFontRenderer abstractFontRender) {
    byte byteValue = 0;
    if (this.fastArrayList2.getIndex() == super.moduleManager.fastArrayList.getIndex()) {
      for (int index2 = 0; index2 < this.fastArrayList2.getIndex(); index2++) {
        HudModuleHelper hudModuleHelper = (HudModuleHelper) this.fastArrayList2.getObject(index2);
        int index3;
        if ((index3 = abstractFontRender.getInt(hudModuleHelper.moduleFactory.protectedString))
            != hudModuleHelper.index) {
          hudModuleHelper.index = index3;
          byteValue = 1;
        }
      }
    } else {
      this.fastArrayList2.update();
      byteValue = 1;

      for (int index4 = 0; index4 < super.moduleManager.fastArrayList.getIndex(); index4++) {
        ModuleFactory moduleFactory3 =
            (ModuleFactory) super.moduleManager.fastArrayList.getObject(index4);
        HudModuleHelper hudModuleHelper2;
        (hudModuleHelper2 = new HudModuleHelper(moduleFactory3)).index =
            abstractFontRender.getInt(moduleFactory3.protectedString);
        this.fastArrayList2.matchesObject(hudModuleHelper2);
      }
    }

    if (byteValue != 0) {
      this.setFastArrayList(this.fastArrayList2);
    }
  }

  public void setRenderHelper4(RenderHelper renderHelper4) {
    if (this.createObject() != null) {
      if (!this.running) {
        long address2 = this.getLong();
        int intValue =
            getInt(
                super.buttonSetting.getFontDescriptor2().count
                    * this.height
                    * super.floatSetting13.getX());
        AbstractFontRenderer abstractFontRender =
            super.moduleManager.bitmapFontInstance.createAbstractFontRender(
                super.buttonSetting.getFontDescriptor2(),
                super.buttonSetting.getProtectedStrings2(),
                intValue);
        BitmapFontRenderer bitmapFontRenderer =
            super.moduleManager.bitmapFontInstance.bitmapFontRenderer;
        if (super.moduleManager.bitmapFontInstance.bitmapFontRenderer == null) {
          bitmapFontRenderer =
              super.moduleManager.bitmapFontInstance.createBitmapFontRenderer(
                  super.buttonSetting5.getFontDescriptor2(),
                  super.buttonSetting5.getProtectedStrings2());
          super.moduleManager.bitmapFontInstance.bitmapFontRenderer = bitmapFontRenderer;
          this.fontDescriptor = super.buttonSetting5.getFontDescriptor2();
          this.protectedStrings2 = super.buttonSetting5.getProtectedStrings2();
        }

        if (this.fontDescriptor != super.buttonSetting5.getFontDescriptor2()
            && !super.buttonSetting5
                .getFontDescriptor2()
                .matchesFontDescriptor(this.fontDescriptor)) {
          bitmapFontRenderer.applyFontDescriptor(super.buttonSetting5.getFontDescriptor2());
          this.fontDescriptor = super.buttonSetting5.getFontDescriptor2();
        }

        if (this.protectedStrings2 != super.buttonSetting5.getProtectedStrings2()) {
          bitmapFontRenderer.setProtectedStringArray(super.buttonSetting5.getProtectedStrings2());
          this.protectedStrings2 = super.buttonSetting5.getProtectedStrings2();
        }

        if (this.height != this.yaw
            || super.floatSetting13.getX() != this.scale
            || this.fontDescriptor2 != super.buttonSetting.getFontDescriptor2()
            || super.buttonSetting.getProtectedStrings2() != this.protectedStrings3) {
          bitmapFontRenderer.setDouble(this.height);
          this.setAbstractFontRender(abstractFontRender);
          this.yaw = this.height;
          this.fontDescriptor2 = super.buttonSetting.getFontDescriptor2();
          this.protectedStrings3 = super.buttonSetting.getProtectedStrings2();
          this.scale = super.floatSetting13.getX();
          super.address = address2;
        }

        if (address2 - super.address > 1500L) {
          this.setAbstractFontRender(abstractFontRender);
          super.address = address2;
        }

        renderHelper4.reset3();
        renderHelper4.setVertexAttributeModArray(VertexAttributeMode.VALUES5);
        renderHelper4.execute();
        if (super.booleanSetting28.isActive() && !super.moduleManager.terminal.initialized) {
          int intValue2;
          if ((intValue2 = (int) this.height / 2) <= 0) {
            intValue2 = 1;
          }

          float floatValue;
          float floatValue2 = floatValue = intValue2 + 2;
          ProtectedStringBuilder protectedStringBuilder =
              super.moduleManager.doomsDay.protectedStringBuilder;
          bitmapFontRenderer.createFloat(
              renderHelper4, protectedStringBuilder, floatValue2, floatValue, -16777216);
          float floatValue3 = 2.0F;
          float floatValue4 = 2.0F;
          ProtectedStringBuilder protectedStringBuilder2 =
              super.moduleManager.doomsDay.protectedStringBuilder;
          bitmapFontRenderer.createFloat(
              renderHelper4, protectedStringBuilder2, floatValue4, floatValue3, -1);
        }

        int intValue3 = this.computeInt();
        int total = super.intSetting36.getIndex();
        int index2 = abstractFontRender.getInt();
        if (!super.intSetting5.isActive()) {
          index2 = super.intSetting5.getIndex();
        }

        float floatValue5;
        if ((floatValue5 = this.height / 3.0F) <= 0.0F) {
          floatValue5 = 1.0F;
        }

        if (super.modeSetting31.getInt() == 0) {
          for (int index3 = 0; index3 < this.fastArrayList2.getIndex(); index3++) {
            ModuleFactory moduleFactory3;
            if ((moduleFactory3 =
                        ((HudModuleHelper) this.fastArrayList2.getObject(index3)).moduleFactory)
                    .initialized
                && moduleFactory3.booleanSetting != null
                && moduleFactory3.booleanSetting.isActive()) {
              float index4 = ((HudModuleHelper) this.fastArrayList2.getObject(index3)).index;
              ProtectedString protectedString4 = moduleFactory3.protectedString;
              float sum = intValue3 - index4 - 6.0F + floatValue5;
              float sum2 = total + floatValue5;
              int intValue4 =
                  ClickGuiTheme.createInt(moduleFactory3.buildInt(), super.floatSetting12.getX());
              abstractFontRender.createFloat(renderHelper4, protectedString4, sum, sum2, intValue4);
              total += index2;
            }
          }

          total = super.intSetting36.getIndex();

          for (int index5 = 0; index5 < this.fastArrayList2.getIndex(); index5++) {
            ModuleFactory moduleFactory4;
            if ((moduleFactory4 =
                        ((HudModuleHelper) this.fastArrayList2.getObject(index5)).moduleFactory)
                    .initialized
                && moduleFactory4.booleanSetting != null
                && moduleFactory4.booleanSetting.isActive()) {
              float index6 = ((HudModuleHelper) this.fastArrayList2.getObject(index5)).index;
              ProtectedString protectedString5 = moduleFactory4.protectedString;
              float difference = intValue3 - index6 - 6.0F;
              float floatValue6 = total;
              int intValue5 = moduleFactory4.buildInt();
              abstractFontRender.createFloat(
                  renderHelper4, protectedString5, difference, floatValue6, intValue5);
              total += index2;
            }
          }
        } else if (!super.moduleManager.terminal.initialized) {
          if (super.booleanSetting28.isActive()) {
            total = bitmapFontRenderer.getInt();
          } else {
            total = 0;
          }

          total += super.intSetting36.getIndex();

          for (int index7 = 0; index7 < this.fastArrayList2.getIndex(); index7++) {
            ModuleFactory moduleFactory5;
            if ((moduleFactory5 =
                        ((HudModuleHelper) this.fastArrayList2.getObject(index7)).moduleFactory)
                    .initialized
                && moduleFactory5.booleanSetting != null
                && moduleFactory5.booleanSetting.isActive()) {
              ProtectedString protectedString6 = moduleFactory5.protectedString;
              float sum3 = floatValue5 + 2.0F;
              float sum4 = total + floatValue5;
              int intValue6 =
                  ClickGuiTheme.createInt(moduleFactory5.buildInt(), super.floatSetting12.getX());
              abstractFontRender.createFloat(
                  renderHelper4, protectedString6, sum3, sum4, intValue6);
              total += index2;
            }
          }

          if (super.booleanSetting28.isActive()) {
            total = bitmapFontRenderer.getInt();
          } else {
            total = 0;
          }

          total += super.intSetting36.getIndex();

          for (int index8 = 0; index8 < this.fastArrayList2.getIndex(); index8++) {
            ModuleFactory moduleFactory6;
            if ((moduleFactory6 =
                        ((HudModuleHelper) this.fastArrayList2.getObject(index8)).moduleFactory)
                    .initialized
                && moduleFactory6.booleanSetting != null
                && moduleFactory6.booleanSetting.isActive()) {
              ProtectedString protectedString7 = moduleFactory6.protectedString;
              float floatValue7 = total;
              int intValue7 = moduleFactory6.buildInt();
              float floatValue8 = 2.0F;
              abstractFontRender.createFloat(
                  renderHelper4, protectedString7, floatValue8, floatValue7, intValue7);
              total += index2;
            }
          }
        }

        renderHelper4.dispatch();
        if (abstractFontRender.getGlyphAtlas().isReady()) {
          renderHelper4.setInt(abstractFontRender.getGlyphAtlas().getLength());
          renderHelper4.setBoolean(false);
        }
      }
    }
  }

  @Override
  public int getInt() {
    return MinecraftGameBridge.getInt4();
  }

  @Override
  public double getDouble() {
    return super.moduleManager.chatScreenAdapter.getDouble();
  }

  @Override
  public int readInt() {
    return super.moduleManager.chatScreenAdapter.getInt();
  }
}
