package com.doomsdayclient.gui.hud;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.gui.atlas.AtlasDrawQuad;
import com.doomsdayclient.gui.atlas.AtlasTextureUploadTask;
import com.doomsdayclient.gui.atlas.GlyphAtlas;
import com.doomsdayclient.gui.theme.CustomFontTextureHandle;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.helper.HudModuleHelper;
import com.doomsdayclient.module.render.Hud;
import com.doomsdayclient.reflect.MemberAccessorBase;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.render.font.FontDescriptor;
import com.doomsdayclient.render.font.ScaledFontRenderer;
import com.doomsdayclient.render.mesh.VertexAttributeMode;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.CompactArrayList;
import com.doomsdayclient.util.collections.FastArrayList;
import java.util.Random;
import net.minecraft.obf.MC_CLASS6B;
import net.minecraft.obf.MC_CLASSAA;

public class HudPositionRenderer26_1 extends Hud {
  public FastArrayList fastArrayList2 = new FastArrayList();
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();
  private float height = -1.0F;
  private float yaw = -1.0F;
  public long handle;
  public boolean running = true;
  public GlyphAtlas glyphAtlas = new GlyphAtlas();
  public ScaledFontRenderer scaledFontRenderer = new ScaledFontRenderer(this.glyphAtlas);
  public CompactArrayList compactArrayList = new CompactArrayList();
  public boolean loaded;
  public MemberAccessorBase memberAccessorBase;
  public MemberAccessorBase memberAccessorBase2;

  public HudPositionRenderer26_1(Hud hud) {
    super(hud);
  }

  @Override
  public void update() {
    if (this.running) {
      super.moduleManager.setRenderHelper2(null);
      this.glyphAtlas.reset2();
      this.scaledFontRenderer.execute();
    }
  }

  private AtlasDrawQuad getAtlasDrawQuad(char glyph3) {
    if (glyph3 == 0) {
      return null;
    } else {
      FontDescriptor fontDescriptor = new FontDescriptor(StringTable.STR_ARIAL, 0, 36);
      int total = super.moduleManager.doomsDay.fontFamily.getInt(fontDescriptor);
      if (!super.moduleManager.doomsDay.fontFamily.matchesFontDescriptor(fontDescriptor, glyph3)) {
        return null;
      } else {
        CustomFontTextureHandle customFontTextureHandle;
        byte[] bytes =
            (byte[])
                (customFontTextureHandle = new CustomFontTextureHandle(total + total, total, 10))
                    .getObject();
        int count = customFontTextureHandle.getIndex();
        int count2 = customFontTextureHandle.getCount();
        int codePoint = super.moduleManager.doomsDay.fontFamily.createInt(fontDescriptor, glyph3);

        try {
          super.moduleManager.doomsDay.fontFamily.applyFontDescriptor(
              fontDescriptor, glyph3, customFontTextureHandle, fontDescriptor.count / 2, 0);
        } catch (Exception exception) {
          synchronized (this) {
            super.moduleManager.doomsDay.fontFamily.applyFontDescriptor(
                fontDescriptor, glyph3, customFontTextureHandle, fontDescriptor.count / 2, 0);
          }
        }

        total = 0;
        int code = 0;
        int count3 = codePoint;
        int count4 = 0;

        for (int byteIndex = 0; byteIndex < bytes.length; byteIndex++) {
          if (bytes[byteIndex] >>> 24 > 0) {
            code = byteIndex / count;
            break;
          }
        }

        for (int byteIndex2 = bytes.length - 1; byteIndex2 >= 0; byteIndex2 += -1) {
          if (bytes[byteIndex2] >>> 24 > 0) {
            count4 = byteIndex2 / count + 1;
            break;
          }
        }

        boolean opaquePixelFound = false;
        for (int index2 = 0; (index2 < count) && !opaquePixelFound; index2++) {
          for (int index3 = code; index3 < count4; index3++) {
            if (bytes[index3 * count + index2] >>> 24 > 0) {
              total = index2;
              opaquePixelFound = true;
              break;
            }
          }
        }

        boolean opaquePixelFound2 = false;
        for (int index4 = count - 1; (index4 > 0) && !opaquePixelFound2; index4 += -1) {
          for (int index5 = code; index5 < count4; index5++) {
            if (bytes[index5 * count + index4] >>> 24 > 0) {
              count3 = index4 + 1;
              opaquePixelFound2 = true;
              break;
            }
          }
        }

        total += -1;
        code += -1;
        count4++;
        count3++;
        if (total < 0) {
          total = 0;
        }

        if (code < 0) {
          code = 0;
        }

        if (count3 > count) {
          count3 = count;
        }

        if (count4 > count2) {
          count4 = count2;
        }

        int separator = count3 - total;
        int glyph2 = count4 - code;
        GlyphAtlas glyphAtlas2 = this.glyphAtlas;
        AtlasTextureUploadTask atlasTextureUploadTask = () -> new HudScaleProvider26_1();
        HudScaleProvider26_1 atlasDrawQuad;
        (atlasDrawQuad =
                    (HudScaleProvider26_1)
                        glyphAtlas2.createAtlasDrawQuad(
                            bytes, total, code, count3, count4, count, atlasTextureUploadTask))
                .port =
            (short) (total - fontDescriptor.count / 2);
        atlasDrawQuad.code = (short) code;
        atlasDrawQuad.codePoint = (char) codePoint;
        atlasDrawQuad.glyph2 = (char) glyph2;
        atlasDrawQuad.separator = (char) separator;
        atlasDrawQuad.glyph3 = glyph3;
        return atlasDrawQuad;
      }
    }
  }

  @Override
  public void tick() {
    if (this.running) {
      this.glyphAtlas.reset2();
      this.glyphAtlas = new GlyphAtlas();
      this.compactArrayList.update();

      for (int index2 = 0; index2 < 410; index2++) {
        new Random();
        HudScaleProvider26_1 atlasDrawQuad =
            (HudScaleProvider26_1) this.getAtlasDrawQuad((char) (index2 + 65));
        this.compactArrayList.matchesObject(atlasDrawQuad);
      }
    }
  }

  @Override
  public void execute() {
    if (this.mcAA.MC_FIELDWA != null) {
      this.loaded = super.moduleManager.minecraftBridge.minecraftGameBridge.isActive();
    }
  }

  @Override
  public void execute2() {}

  @Override
  public void dispatch() {}

  @Override
  public void setRenderHelper(RenderHelper renderHelper) {
    if (this.mcAA.MC_FIELDWA != null) {
      if (!this.loaded) {
        if (this.running) {
          this.glyphAtlas.canRun();
        }

        if (super.moduleManager.bitmapFontInstance.bitmapFontRenderer == null) {
          FontDescriptor fontDescriptor =
              new FontDescriptor(DoomsDay.protectedString2, 0, (int) (16.0F * this.height));
          super.moduleManager.bitmapFontInstance.bitmapFontRenderer =
              super.moduleManager.bitmapFontInstance.createBitmapFontRenderer(
                  fontDescriptor, StringTable.STR_ARIAL);
        } else {
          renderHelper.setVertexAttributeModArray(VertexAttributeMode.VALUES5);
          renderHelper.execute6();
          MC_CLASS6B window = this.mcAA.MC_METHODhB();
          this.height = (float) window.MC_METHODqG() / window.MC_METHODtJ();
          if (this.height != this.yaw) {
            int quotient = (int) this.height / 2;
            new FontDescriptor(DoomsDay.protectedString2, 0, (int) (16.0F * this.height));
            if (this.fastArrayList2.getIndex() == super.moduleManager.fastArrayList.getIndex()) {
              if (0 < this.fastArrayList2.getIndex()) {
                throw new NullPointerException();
              }
            } else {
              this.fastArrayList2.update();
              if (0 < super.moduleManager.fastArrayList.getIndex()) {
                ModuleFactory moduleFactory3 =
                    (ModuleFactory) super.moduleManager.fastArrayList.getObject(0);
                new HudModuleHelper(moduleFactory3);
                throw new NullPointerException();
              }
            }

            this.setFastArrayList(this.fastArrayList2);
          }

          renderHelper.applyFloat(1.0F / this.height, 1.0F / this.height, 1.0F / this.height);
          float x2 = super.floatSetting13.getX();
          renderHelper.applyFloat(x2, x2, 1.0F);
          if (this.running) {
            renderHelper.execute();
            renderHelper.setInt(this.glyphAtlas.getLength());
            float floatValue = 1.0F;
            float floatValue2 = 1.0F;
            float floatValue3 = 0.0F;
            float floatValue4 = 0.0F;
            float floatValue5 = 1024.0F;
            float floatValue6 = 512.0F;
            float floatValue7 = 0.0F;
            float floatValue8 = 0.0F;
            renderHelper.writeFloat(
                floatValue8,
                floatValue7,
                floatValue6,
                floatValue5,
                floatValue4,
                floatValue3,
                floatValue2,
                floatValue,
                -16711681);
            renderHelper.execute2();
          }

          if (super.booleanSetting28.isActive() && !super.moduleManager.terminal.initialized) {
            renderHelper.execute();
          }

          renderHelper.execute();
          window.MC_METHODqG();
          super.intSetting36.getIndex();
          throw new NullPointerException();
        }
      }
    }
  }
}
