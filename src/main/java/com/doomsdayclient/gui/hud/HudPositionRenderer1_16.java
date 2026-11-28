package com.doomsdayclient.gui.hud;

import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.mc.effect.PotionEffectAccess;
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
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSEA;

public class HudPositionRenderer1_16 extends Hud {
  public FastArrayList fastArrayList2 = new FastArrayList();
  private float height = -1.0F;
  private float yaw = -1.0F;
  public long handle;
  public float[] floats = new float[4];
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public double scale;
  public boolean running;
  public PotionEffectAccess potionEffectAccess = PotionEffectAccess.getPotionEffectAccess();
  public boolean loaded = true;
  public FontDescriptor fontDescriptor;
  public ProtectedString[] protectedStrings2;
  public FontDescriptor fontDescriptor2;
  public ProtectedString[] protectedStrings3;

  public HudPositionRenderer1_16(Hud hud) {
    super(hud);
    this.floats[0] = 1.0F;
    this.floats[1] = 1.0F;
    this.floats[2] = 1.0F;
    this.floats[3] = 1.0F;
  }

  @Override
  public void tick() {}

  @Override
  public void dispatch() {}

  @Override
  public void execute() {
    this.running =
        !((!this.mcAA.MC_FIELDAA.MC_FIELD3H || this.mcAA.MC_FIELDRA != null)
            && !this.mcAA.MC_FIELDAA.MC_FIELDWC);
  }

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

  @Override
  public void setRenderHelper(RenderHelper renderHelper) {
    if (this.mcAA.MC_FIELDFA != null) {
      if (!this.running) {
        long address2 = this.getLong();
        MC_CLASSEA object =
            (MC_CLASSEA) super.moduleManager.minecraftBridge.gameWindowTimer.buildObject();
        this.height = (float) object.MC_METHODbA();
        float scale2 = super.floatSetting13 == null ? 1.0F : super.floatSetting13.getX();
        int intValue =
            getInt(super.buttonSetting.getFontDescriptor2().count * this.height * scale2);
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
          this.fontDescriptor2 = super.buttonSetting5.getFontDescriptor2();
          this.protectedStrings3 = super.buttonSetting5.getProtectedStrings2();
        }

        if (this.fontDescriptor2 != super.buttonSetting5.getFontDescriptor2()
            && !super.buttonSetting5
                .getFontDescriptor2()
                .matchesFontDescriptor(this.fontDescriptor2)) {
          bitmapFontRenderer.applyFontDescriptor(super.buttonSetting5.getFontDescriptor2());
          this.fontDescriptor2 = super.buttonSetting5.getFontDescriptor2();
        }

        if (this.protectedStrings3 != super.buttonSetting5.getProtectedStrings2()) {
          bitmapFontRenderer.setProtectedStringArray(super.buttonSetting5.getProtectedStrings2());
          this.protectedStrings3 = super.buttonSetting5.getProtectedStrings2();
        }

        if (this.height != this.yaw
            || scale2 != this.scale
            || this.fontDescriptor != super.buttonSetting.getFontDescriptor2()
            || super.buttonSetting.getProtectedStrings2() != this.protectedStrings2) {
          bitmapFontRenderer.setDouble(this.height);
          this.setAbstractFontRender(abstractFontRender);
          this.yaw = this.height;
          this.fontDescriptor = super.buttonSetting.getFontDescriptor2();
          this.protectedStrings2 = super.buttonSetting.getProtectedStrings2();
          this.scale = scale2;
          super.address = address2;
        }

        if (address2 - super.address > 1500L) {
          this.setAbstractFontRender(abstractFontRender);
          super.address = address2;
        }

        renderHelper.setVertexAttributeModArray(VertexAttributeMode.VALUES5);
        renderHelper.execute6();
        renderHelper.reset3();
        renderHelper.applyFloat(1.0F / this.height, 1.0F / this.height, 1.0F);
        renderHelper.execute();
        if (super.booleanSetting28.isActive() && !super.moduleManager.terminal.initialized) {
          int intValue2;
          if ((intValue2 = (int) this.height / 3) <= 0) {
            intValue2 = 1;
          }

          float floatValue;
          float floatValue2 = floatValue = intValue2 + 2;
          ProtectedStringBuilder protectedStringBuilder =
              super.moduleManager.doomsDay.protectedStringBuilder;
          bitmapFontRenderer.createFloat(
              renderHelper, protectedStringBuilder, floatValue2, floatValue, -16777216);
          float floatValue3 = 2.0F;
          float floatValue4 = 2.0F;
          ProtectedStringBuilder protectedStringBuilder2 =
              super.moduleManager.doomsDay.protectedStringBuilder;
          bitmapFontRenderer.createFloat(
              renderHelper, protectedStringBuilder2, floatValue4, floatValue3, -1);
        }

        int width2 = object.MC_METHODcA();
        int total = super.intSetting36.getIndex();
        int index2 = abstractFontRender.getInt();
        if (!super.intSetting5.isActive()) {
          index2 = super.intSetting5.getIndex();
        }

        if ((scale2 = (int) this.height / 3) <= 0.0F) {
          scale2 = 1.0F;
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
              float sum = width2 - index4 - 6.0F + scale2;
              float sum2 = total + scale2;
              int intValue3 =
                  ClickGuiTheme.createInt(moduleFactory3.buildInt(), super.floatSetting12.getX());
              abstractFontRender.createFloat(renderHelper, protectedString4, sum, sum2, intValue3);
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
              float difference = width2 - index6 - 6.0F;
              float floatValue5 = total;
              int intValue4 = moduleFactory4.buildInt();
              abstractFontRender.createFloat(
                  renderHelper, protectedString5, difference, floatValue5, intValue4);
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
              float sum3 = scale2 + 2.0F;
              float sum4 = total + scale2;
              int intValue5 =
                  ClickGuiTheme.createInt(moduleFactory5.buildInt(), super.floatSetting12.getX());
              abstractFontRender.createFloat(renderHelper, protectedString6, sum3, sum4, intValue5);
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
              float floatValue6 = total;
              int intValue6 = moduleFactory6.buildInt();
              float floatValue7 = 2.0F;
              abstractFontRender.createFloat(
                  renderHelper, protectedString7, floatValue7, floatValue6, intValue6);
              total += index2;
            }
          }
        }

        renderHelper.dispatch();
        if (abstractFontRender.getGlyphAtlas().isReady()) {
          renderHelper.setInt(abstractFontRender.getGlyphAtlas().getLength());
          renderHelper.setBoolean(false);
        }

        renderHelper.execute8();
        super.moduleManager.minecraftBridge.hudOverlayHelper.execute();
      }
    }
  }
}
