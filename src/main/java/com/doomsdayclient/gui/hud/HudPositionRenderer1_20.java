package com.doomsdayclient.gui.hud;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.gui.atlas.AtlasDrawQuad;
import com.doomsdayclient.gui.atlas.AtlasTextureUploadTask;
import com.doomsdayclient.gui.atlas.GlyphAtlas;
import com.doomsdayclient.gui.theme.CustomFontTextureHandle;
import com.doomsdayclient.mc.effect.PotionEffectAccess;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.helper.HudModuleHelper;
import com.doomsdayclient.module.render.Hud;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.render.font.BitmapFontRenderer;
import com.doomsdayclient.render.font.DynamicFontRenderer;
import com.doomsdayclient.render.font.FontDescriptor;
import com.doomsdayclient.render.font.ScaledFontRenderer;
import com.doomsdayclient.render.font.UnicodeFontRenderer;
import com.doomsdayclient.render.mesh.VertexAttributeMode;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.CompactArrayList;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.math.MathHelper;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSEA;
import org.lwjgl.opengl.GL11;

public class HudPositionRenderer1_20 extends Hud {
  public FastArrayList fastArrayList2 = new FastArrayList();
  private float height = -1.0F;
  private float yaw = -1.0F;
  public long handle;
  public float[] floats = new float[4];
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public GlyphAtlas glyphAtlas = new GlyphAtlas();
  public byte[] bytes;
  public BitmapFontRenderer arial =
      BitmapFontRenderer.createBitmapFontRenderer(
          new FontDescriptor(StringTable.STR_ARIAL, 0, 76),
          this.moduleManager.doomsDay.fontFamily,
          this.glyphAtlas);
  public UnicodeFontRenderer arial2 =
      UnicodeFontRenderer.createUnicodeFontRendere(
          new FontDescriptor(StringTable.STR_ARIAL, 0, 36),
          this.moduleManager.doomsDay.fontFamily,
          this.glyphAtlas);
  public DynamicFontRenderer dynamicFontRenderer = new DynamicFontRenderer(this.glyphAtlas);
  public ScaledFontRenderer scaledFontRenderer = new ScaledFontRenderer(this.glyphAtlas);
  public boolean running = true;
  public HudScaleProvider1_20 hudScaleProvider1_20;
  public HudScaleProvider1_20 hudScaleProvider1_202;
  public HudScaleProvider1_20 hudScaleProvider1_203;
  public CompactArrayList compactArrayList = new CompactArrayList();
  public boolean loaded;
  public PotionEffectAccess potionEffectAccess = PotionEffectAccess.getPotionEffectAccess();
  public boolean ready = true;

  public HudPositionRenderer1_20(Hud hud) {
    super(hud);
    this.floats[0] = 1.0F;
    this.floats[1] = 1.0F;
    this.floats[2] = 1.0F;
    this.floats[3] = 1.0F;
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
        byte[] bytes2 =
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

        for (int byteIndex = 0; byteIndex < bytes2.length; byteIndex++) {
          if (bytes2[byteIndex] >>> 24 > 0) {
            code = byteIndex / count;
            break;
          }
        }

        for (int byteIndex2 = bytes2.length - 1; byteIndex2 >= 0; byteIndex2 += -1) {
          if (bytes2[byteIndex2] >>> 24 > 0) {
            count4 = byteIndex2 / count + 1;
            break;
          }
        }

        boolean opaquePixelFound = false;
        for (int index2 = 0; (index2 < count) && !opaquePixelFound; index2++) {
          for (int index3 = code; index3 < count4; index3++) {
            if (bytes2[index3 * count + index2] >>> 24 > 0) {
              total = index2;
              opaquePixelFound = true;
              break;
            }
          }
        }

        boolean opaquePixelFound2 = false;
        for (int index4 = count - 1; (index4 > 0) && !opaquePixelFound2; index4 += -1) {
          for (int index5 = code; index5 < count4; index5++) {
            if (bytes2[index5 * count + index4] >>> 24 > 0) {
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
        AtlasTextureUploadTask atlasTextureUploadTask =
            HudPositionRenderer1_20::getHudScaleProvider1_;
        HudScaleProvider1_20 atlasDrawQuad;
        (atlasDrawQuad =
                    (HudScaleProvider1_20)
                        glyphAtlas2.createAtlasDrawQuad(
                            bytes2, total, code, count3, count4, count, atlasTextureUploadTask))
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
    this.glyphAtlas.reset2();
    this.glyphAtlas = new GlyphAtlas();
    this.dynamicFontRenderer = new DynamicFontRenderer(this.glyphAtlas);
    this.arial =
        BitmapFontRenderer.createBitmapFontRenderer(
            new FontDescriptor(StringTable.STR_ARIAL, 0, 76),
            super.moduleManager.doomsDay.fontFamily,
            this.glyphAtlas);
    this.scaledFontRenderer = new ScaledFontRenderer(this.glyphAtlas);
  }

  @Override
  public void dispatch() {
    if (this.running) {
      float guiScale = this.mcAA.MC_FIELDAA.MC_FIELDEG;
      if (this.glyphAtlas.isReady()) {
        GL11.glEnable(3042);
        GL11.glEnable(3553);
        GL11.glScalef(1.0F / guiScale, 1.0F / guiScale, 1.0F);
        GL11.glBindTexture(3553, this.glyphAtlas.getLength());
        this.glyphAtlas.draw();
        GL11.glDisable(3553);
        super.moduleManager.minecraftBridge.hudOverlayHelper.execute();
        GL11.glScalef(guiScale, guiScale, 1.0F);
      }
    }
  }

  @Override
  public void execute() {
    this.loaded =
        !((!this.mcAA.MC_FIELDAA.MC_FIELD3H || this.mcAA.MC_FIELDRA != null)
            && !this.mcAA.MC_FIELDAA.MC_FIELDWC);
  }

  @Override
  public void setRenderHelper(RenderHelper renderHelper) {
    if (this.mcAA.MC_FIELDFA != null) {
      if (!this.loaded) {
        renderHelper.setVertexAttributeModArray(VertexAttributeMode.VALUES5);
        if (this.running) {
          renderHelper.execute();
          renderHelper.setInt(this.glyphAtlas.getLength());
          renderHelper.applyInt(0, 0, 120, 60);
          float floatValue = 100.0F;
          float floatValue2 = 100.0F;
          ProtectedString stringqwertyuiop = StringTable.STR_STRINGQWERTYUIOP;
          this.arial.createFloat(renderHelper, stringqwertyuiop, floatValue2, floatValue, -1);
          renderHelper.reset3();
          this.dynamicFontRenderer.createFloat(renderHelper, 70);
          this.dynamicFontRenderer.createFloat(renderHelper, 69);
          float floatValue3 = 80.0F;
          float floatValue4 = 80.0F;
          float floatValue5 = 20.0F;
          float floatValue6 = -10.0F;
          renderHelper.processFloat(floatValue6, floatValue5, floatValue4, floatValue3, -1);
          renderHelper.dispatch();
          renderHelper.setBoolean(false);
          renderHelper.execute9();
          renderHelper.setVertexAttributeModArray(VertexAttributeMode.VALUES5);
          byte total = 20;
          byte total2 = 50;
          renderHelper.execute();
          MathHelper.getDouble7(this.compactArrayList.getIndex());

          for (int index2 = 0; index2 < this.compactArrayList.getIndex(); index2++) {
            HudScaleProvider1_20 hudScaleProvider1_204;
            if ((hudScaleProvider1_204 =
                    (HudScaleProvider1_20) this.compactArrayList.getObject(index2))
                != null) {
              float x2 = hudScaleProvider1_204.x;
              float z2 = hudScaleProvider1_204.z;
              float y2 = hudScaleProvider1_204.y;
              float width2 = hudScaleProvider1_204.width;
              float sum = total + hudScaleProvider1_204.port;
              float sum2 = total2 + hudScaleProvider1_204.code;
              float sum3 = total + hudScaleProvider1_204.port + hudScaleProvider1_204.separator;
              float sum4 = total2 + hudScaleProvider1_204.code + hudScaleProvider1_204.glyph2;
              renderHelper.writeFloat(sum, sum2, sum3, sum4, x2, y2, z2, width2, -1);
              total += 40;
              if (total > 2400) {
                total = 20;
                total2 += 45;
              }
            }
          }

          this.glyphAtlas.canRun();
          this.potionEffectAccess.getPotionEffectAccess(this.mcAA.MC_FIELDFA.MC_METHODFP());
          renderHelper.dispatch();
          renderHelper.setInt(this.glyphAtlas.getLength());
          renderHelper.setBoolean(false);
        }

        if (super.moduleManager.bitmapFontInstance.bitmapFontRenderer == null) {
          FontDescriptor fontDescriptor =
              new FontDescriptor(DoomsDay.protectedString2, 0, (int) (16.0F * this.height));
          super.moduleManager.bitmapFontInstance.bitmapFontRenderer =
              super.moduleManager.bitmapFontInstance.createBitmapFontRenderer(
                  fontDescriptor, StringTable.STR_ARIAL);
        } else {
          MC_CLASSEA object;
          if ((object =
                      (MC_CLASSEA)
                          super.moduleManager.minecraftBridge.gameWindowTimer.buildObject())
                  .MC_METHODbA()
              != this.height) {
            this.height = (float) object.MC_METHODbA();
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
          }

          renderHelper.applyFloat(1.0F / this.height, 1.0F / this.height, 1.0F);
          float x3 = super.floatSetting13.getX();
          renderHelper.applyFloat(x3, x3, 1.0F);
          if (super.booleanSetting28.isActive() && !super.moduleManager.terminal.initialized) {
            renderHelper.execute();
          }

          renderHelper.execute();
          object.MC_METHODdE();
          super.intSetting36.getIndex();
          throw new NullPointerException();
        }
      }
    }
  }

  private static HudScaleProvider1_20 getHudScaleProvider1_() {
    return new HudScaleProvider1_20();
  }
}
