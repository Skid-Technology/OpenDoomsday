package com.doomsdayclient.gui.render;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.gui.atlas.AtlasDrawQuadAdapter;
import com.doomsdayclient.gui.atlas.AtlasDrawQuadHandler;
import com.doomsdayclient.gui.atlas.AtlasQuadSupplierEntry;
import com.doomsdayclient.gui.atlas.GlyphAtlas;
import com.doomsdayclient.jvm.FontResource;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.entity.MinecraftGameBridge;
import com.doomsdayclient.mc.render.FramebufferAdapter;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.render.TesselatorHelper;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.io.NativeByteBufferHelper;
import com.doomsdayclient.util.io.VarIntCodecEntry;
import com.doomsdayclient.util.io.VarIntCodecEntry1_21_6;
import com.doomsdayclient.util.math.MathHelper;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map.Entry;
import net.minecraft.obf.MC_CLASS5B;
import net.minecraft.obf.MC_CLASS6C;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSEC;
import net.minecraft.obf.MC_CLASSEG;
import net.minecraft.obf.MC_CLASSWD;
import net.minecraft.obf.MC_CLASSYC;
import net.minecraft.obf.MC_CLASSZC;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASShC;
import net.minecraft.obf.MC_CLASSpA;
import net.minecraft.obf.MC_CLASSvA;
import net.minecraft.obf.MC_CLASSvF;
import net.minecraft.obf.MC_CLASSwF;
import net.minecraft.obf.MC_CLASSxA;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL14;

public class UiItemRenderer1_14 extends UiItemRenderer implements VarIntCodecEntry1_21_6 {
  public int length = -1;
  public FramebufferAdapter framebufferAdapter;
  public final IdentityHashMap identityHashMap = new IdentityHashMap();
  public final IdentityHashMap identityHashMap2 = new IdentityHashMap();
  public FastArrayList fastArrayList2 = new FastArrayList();
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public long handle;
  public boolean active;
  public boolean visible;
  public int ticks;
  public MC_CLASSYC mcYC;
  public MC_CLASShC mchC;

  public void setMcpA(MC_CLASSpA mcpA) {
    synchronized (this.identityHashMap) {
      this.identityHashMap.put(mcpA, mcpA);
    }
  }

  public void setInt(int intValue) {
    synchronized (this.identityHashMap2) {
      this.identityHashMap2.put(intValue, intValue);
    }
  }

  public boolean isActive() {
    synchronized (this.identityHashMap2) {
      return (this.identityHashMap2.size() > 0);
    }
  }

  public UiItemRenderer1_14(Object glyphAtlas2) {
    super((GlyphAtlas) glyphAtlas2);
  }

  @Override
  public void tick() {
    long handle2 = DoomsDay.getLong();
    this.ticks = (int) ((handle2 - super.address) / 50L);
    if (super.moduleManager.minecraftBridge.gameWindowTimer != null) {
      if (this.visible) {
        if (this.mcAA.MC_FIELDAI == null || !(this.mcAA.MC_FIELDAI instanceof MC_CLASSEG)) {
          this.visible = false;
          this.execute();
        }
      } else if (this.mcAA.MC_FIELDAI != null && this.mcAA.MC_FIELDAI instanceof MC_CLASSEG) {
        this.visible = true;
      }

      this.reset2();
      MC_CLASSEA object =
          (MC_CLASSEA) super.moduleManager.minecraftBridge.gameWindowTimer.buildObject();
      super.y = (float) object.MC_METHODbA();
      byte byteValue = 0;
      if (!this.active && this.mcAA.MC_FIELDFA != null && this.mcAA.MC_FIELDFA.MC_FIELDAC > 30) {
        this.active = true;
        if (this.fastArrayList2 != null && this.fastArrayList2.getIndex() > 0) {
          this.update();
          byteValue = 1;
          this.fastArrayList2.update();
          this.fastArrayList2 = null;
        }
      }

      synchronized (this.identityHashMap) {
        if (this.identityHashMap.size() > 0) {
          byteValue = 1;
          Iterator iterator = this.identityHashMap.entrySet().iterator();

          while (iterator.hasNext() && isValid()) {
            MC_CLASSpA key = (MC_CLASSpA) ((Entry) iterator.next()).getKey();
            iterator.remove();
            if (!key.MC_METHODZF() && this.matchesMcpA(key)) {
              index++;
            }
          }
        }
      }

      synchronized (this.identityHashMap2) {
        if (this.identityHashMap2.size() > 0) {
          byteValue = 1;
          Iterator iterator2 = this.identityHashMap2.entrySet().iterator();

          while (iterator2.hasNext() && isValid()) {
            Integer key2 = (Integer) ((Entry) iterator2.next()).getKey();
            iterator2.remove();
            if (this.matchesInteger(key2)) {
              index++;
            }
          }
        }
      }

      if (handle2 - this.handle > 50L) {
        for (int index2 = super.fastArrayList.getIndex() - 1;
            index2 >= 0 && isValid();
            index2 += -1) {
          AtlasQuadSupplierEntry atlasQuadSupplierEntry;
          AtlasDrawQuadHandler atlasDrawQuadHandler =
              (atlasQuadSupplierEntry =
                      (AtlasQuadSupplierEntry) super.fastArrayList.getObject(index2))
                  .atlasDrawQuadHandler;
          if (handle2 - atlasQuadSupplierEntry.address > 8000L) {
            this.createAtlasDrawQuadAdapt(
                (MC_CLASSpA) atlasQuadSupplierEntry.object2, atlasDrawQuadHandler);
            index++;
            byteValue = 1;
            super.fastArrayList.findObject(index2);
          } else if (handle2 - atlasQuadSupplierEntry.handle > 1000L) {
            this.createAtlasDrawQuadAdapt(
                (MC_CLASSpA) atlasQuadSupplierEntry.object2, atlasDrawQuadHandler);
            index++;
            atlasQuadSupplierEntry.handle = handle2;
            byteValue = 1;
          }
        }

        this.handle = handle2;
      }

      if (byteValue != 0) {
        FramebufferAdapter.initialize();
      }
    }
  }

  public boolean matchesMcpA(MC_CLASSpA itemStack) {
    if (!this.supportsMcpA(itemStack)) {
      return false;
    } else {
      if (this.fastArrayList2 != null) {
        this.fastArrayList2.matchesObject(itemStack.MC_METHODnJ());
      }

      return true;
    }
  }

  public boolean matchesInteger(Integer intValue) {
    return this.supportsInteger(intValue);
  }

  public void update() {
    if (this.fastArrayList2 != null) {
      if (this.framebufferAdapter != null) {
        this.framebufferAdapter.update();
        this.framebufferAdapter = null;
      }

      this.length = -1;
      super.fastArrayList.update();
      super.varIntCodecEntry.setGlyphAtlas(super.glyphAtlas);
      super.varIntCodecEntry2.setGlyphAtlas(super.glyphAtlas);

      for (Entry entry : super.hashMap.entrySet()) {
        super.glyphAtlas.matchesAtlasDrawQuad((AtlasDrawQuadAdapter) entry.getValue());
      }

      super.hashMap.clear();
      this.reset3();

      for (int index2 = 0; index2 < this.fastArrayList2.getIndex(); index2++) {
        MC_CLASSpA itemStack = (MC_CLASSpA) this.fastArrayList2.getObject(index2);
        this.setMcpA(itemStack);
      }
    }
  }

  private void render(MC_CLASSpA itemStack, Integer intValue) {
    GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
    GL11.glPushMatrix();
    float x = this.getX();
    if (this.framebufferAdapter == null) {
      this.framebufferAdapter = FramebufferAdapter.getFramebufferAdapter();
      FramebufferAdapter framebufferAdapter2 = this.framebufferAdapter;
      int intValue2 = (int) MathHelper.getDouble4(16.0F * x * 1.25F);
      int intValue3 = (int) MathHelper.getDouble4(16.0F * x * 1.25F);
      boolean isRunningOnMac = MC_CLASSAA.MC_FIELD0C;
      framebufferAdapter2.applyInt(intValue2, intValue3, true, isRunningOnMac, false);
      super.byteBuffer =
          NativeByteBufferHelper.getByteBuffer(
              this.framebufferAdapter.size * this.framebufferAdapter.length << 2);
      super.count = this.framebufferAdapter.getSize();
      super.size = this.framebufferAdapter.getLength();
      super.intBuffer = super.byteBuffer.asIntBuffer();
      this.framebufferAdapter.applyFloat(0.25F, 0.25F, 0.25F, 0.0F);
      this.framebufferAdapter.applyInt(9728);
    }

    this.framebufferAdapter.tick();
    this.framebufferAdapter.applyBoolean(true);
    MC_CLASSEA object =
        (MC_CLASSEA) super.moduleManager.minecraftBridge.gameWindowTimer.buildObject();
    if (this.framebufferAdapter.size > object.MC_METHODcA()
        && this.framebufferAdapter.length > object.MC_METHODpA()) {
      MC_CLASSZC.MC_METHODSG(0, 0, this.framebufferAdapter.size, this.framebufferAdapter.length);
      float quotient = (float) object.MC_METHODcA() / this.framebufferAdapter.size;
      float quotient2 = (float) object.MC_METHODpA() / this.framebufferAdapter.length;
      GL11.glScalef(quotient, quotient2, 1.0F);
      GL11.glScalef(1.0F / super.y, 1.0F / super.y, 1.0F);
      GL11.glScalef(x, x, 1.0F);
    } else {
      MC_CLASSZC.MC_METHODSG(0, 0, object.MC_METHODcA(), object.MC_METHODpA());
      GL11.glScalef(1.0F / super.y, 1.0F / super.y, 1.0F / super.y);
      GL11.glTranslatef(0.0F, object.MC_METHODpA() - this.framebufferAdapter.length, 0.0F);
      GL11.glScalef(x, x, x);
    }

    GL14.glBlendFuncSeparate(770, 771, 1, 771);
    MC_CLASSZC.MC_METHODIG();
    if (itemStack != null) {
      this.mcAA.MC_METHOD8D().MC_FIELD2C = -150.0F;
      if (super.moduleManager.minecraftBridge.renderMatrixSyncHelper != null) {
        super.moduleManager.minecraftBridge.renderMatrixSyncHelper.execute();
      }

      try {
        this.mcAA.MC_METHOD8D().MC_METHODfE(itemStack, 0, 0);
      } catch (Throwable exception) {
        super.delay++;
        if (super.delay < 16) {
          ClientLog.applyThrowable(exception);
        }
      }

      if (super.moduleManager.minecraftBridge.renderMatrixSyncHelper != null) {
        super.moduleManager.minecraftBridge.renderMatrixSyncHelper.tick();
      }
    } else {
      if (this.length == -1) {
        this.length = MinecraftGameBridge.getInt7();
      }

      MC_CLASSvA effect = MC_CLASSvA.MC_METHODBB(intValue);
      MC_CLASS6C sprite = this.mcAA.MC_METHOD4F().MC_METHOD5F(effect);
      MC_CLASSZC.MC_METHOD0D(this.length);
      MC_CLASSZC.MC_METHODJN();
      GL11.glBegin(7);
      GL11.glTexCoord2f(sprite.MC_METHOD$F(), sprite.MC_METHODAG());
      GL11.glVertex2f(0.0F, 0.0F);
      GL11.glTexCoord2f(sprite.MC_METHOD$F(), sprite.MC_METHODBG());
      GL11.glVertex2f(0.0F, 18.0F);
      GL11.glTexCoord2f(sprite.MC_METHOD_F(), sprite.MC_METHODBG());
      GL11.glVertex2f(18.0F, 18.0F);
      GL11.glTexCoord2f(sprite.MC_METHOD_F(), sprite.MC_METHODAG());
      GL11.glVertex2f(18.0F, 0.0F);
      GL11.glEnd();
    }

    MC_CLASSZC.MC_METHODnG();
    this.mcAA.MC_METHOD8D().MC_FIELD2C = 0.0F;
    GL11.glPopMatrix();
    if (this.framebufferAdapter.getInt() >= 0) {
      if (enabled) {
        this.framebufferAdapter.applyBoolean(true);
        GL11.glPixelStorei(3333, 4);
        GL11.glPixelStorei(3330, 0);
        GL11.glPixelStorei(3332, 0);
        GL11.glPixelStorei(3331, 0);
        GL11.glReadPixels(
            0,
            0,
            this.framebufferAdapter.getSize(),
            this.framebufferAdapter.getLength(),
            6408,
            5121,
            super.intBuffer);
        return;
      }

      GL11.glPixelStorei(3333, 4);
      GL11.glPixelStorei(3330, 0);
      GL11.glPixelStorei(3332, 0);
      GL11.glPixelStorei(3331, 0);
      TesselatorHelper.setInt(this.framebufferAdapter.getCapacity());
      TesselatorHelper.applyInt(3553, 0, 6408, 5121, super.byteBuffer);
      MC_CLASSZC.MC_METHOD0D(0);
    }
  }

  private AtlasDrawQuadAdapter getAtlasDrawQuadAdapt(Integer intValue) {
    this.render(null, intValue);
    AtlasDrawQuadAdapter atlasDrawQuadAdapt = new AtlasDrawQuadAdapter();
    float x;
    int intValue2 = (int) MathHelper.getDouble5(x = this.getX());
    super.guiFontResourceCoordinator.setFontResourceTask(
        new FontResource(
            this,
            this.getIntArray(),
            atlasDrawQuadAdapt,
            null,
            this.framebufferAdapter.getSize(),
            this.framebufferAdapter.getLength(),
            this.getLength(),
            0,
            x / intValue2));
    return atlasDrawQuadAdapt;
  }

  private AtlasDrawQuadAdapter getAtlasDrawQuadAdapt(MC_CLASSpA itemStack) {
    return this.createAtlasDrawQuadAdapt(itemStack, null);
  }

  private AtlasDrawQuadAdapter createAtlasDrawQuadAdapt(
      MC_CLASSpA itemStack, AtlasDrawQuadAdapter atlasDrawQuadAdapter) {
    this.render(itemStack, null);
    Object atlasDrawQuadAdapt;
    if (atlasDrawQuadAdapter == null) {
      if (itemStack.MC_METHODVB() == MC_CLASS5B.MC_FIELDdK) {
        atlasDrawQuadAdapt = new AtlasDrawQuadHandler();
      } else {
        atlasDrawQuadAdapt = new AtlasDrawQuadAdapter();
      }
    } else {
      atlasDrawQuadAdapt = atlasDrawQuadAdapter;
    }

    ((AtlasDrawQuadAdapter) atlasDrawQuadAdapt).setActive(false);
    int intValue = 0;
    if (atlasDrawQuadAdapter != null) {
      intValue = (int) (DoomsDay.getLong() % 65536L);
    }

    super.guiFontResourceCoordinator.setFontResourceTask(
        new FontResource(
            this,
            this.getIntArray(),
            (AtlasDrawQuadAdapter) atlasDrawQuadAdapt,
            atlasDrawQuadAdapter,
            this.framebufferAdapter.size,
            this.framebufferAdapter.length,
            this.getLength(),
            intValue));
    return (AtlasDrawQuadAdapter) atlasDrawQuadAdapt;
  }

  public boolean supportsInteger(Integer intValue) {
    if (this.findAtlasDrawQuadAdapt(intValue) != null) {
      return false;
    } else {
      super.hashMap.put(intValue, this.getAtlasDrawQuadAdapt(intValue));
      return true;
    }
  }

  public boolean supportsMcpA(MC_CLASSpA itemStack) {
    int quotient = this.ticks / offset;
    int capacity2 = capacity;
    quotient %= capacity2;
    if (this.createAtlasDrawQuadAdapt(itemStack, quotient) != null) {
      return false;
    } else {
      MC_CLASS_A item = itemStack.MC_METHODVB();
      if (itemStack.MC_METHODZE()) {
        VarIntCodecEntry varIntCodecEntry22 = super.varIntCodecEntry2;
        if (item instanceof MC_CLASSwF) {
          MC_CLASSwF item2 = (MC_CLASSwF) itemStack.MC_METHODVB();
          itemStack = itemStack.MC_METHODnJ();
          item2.MC_METHOD$N(itemStack, -1);
        }

        if (item instanceof MC_CLASSWD || item instanceof MC_CLASSvF) {
          MC_CLASSEC itemModelWithOverrides;
          if ((itemModelWithOverrides =
                  this.mcAA
                      .MC_METHOD8D()
                      .MC_METHODOF(itemStack, this.mcAA.MC_FIELDjA, this.mcAA.MC_FIELDFA))
              == null) {
            return false;
          }

          varIntCodecEntry22.matchesObject(
              itemModelWithOverrides, quotient, this.getAtlasDrawQuadAdapt(itemStack));
        } else if (item == MC_CLASS5B.MC_FIELDlJ) {
          varIntCodecEntry22.matchesObject(item, quotient, this.getAtlasDrawQuadAdapt(itemStack));
        } else if (item == MC_CLASS5B.MC_FIELDUD) {
          int intValue = this.getInt(itemStack);
          varIntCodecEntry22.matchesInt(intValue, quotient, this.getAtlasDrawQuadAdapt(itemStack));
        } else if (item == MC_CLASS5B.MC_FIELDVD) {
          int intValue2 = this.getInt(itemStack);
          varIntCodecEntry22.supportsInt(
              intValue2, quotient, this.getAtlasDrawQuadAdapt(itemStack));
        } else if (item == MC_CLASS5B.MC_FIELDWD) {
          int intValue3 = this.getInt(itemStack);
          varIntCodecEntry22.containsInt(
              intValue3, quotient, this.getAtlasDrawQuadAdapt(itemStack));
        } else if (item == MC_CLASS5B.MC_FIELDXD) {
          int intValue4 = this.getInt(itemStack);
          varIntCodecEntry22.checkInt(intValue4, quotient, this.getAtlasDrawQuadAdapt(itemStack));
        } else if (item == MC_CLASS5B.MC_FIELDdK) {
          Object object = MinecraftGameBridge.getObject17(itemStack);
          AtlasDrawQuadHandler atlasDrawQuadHandler =
              (AtlasDrawQuadHandler) this.getAtlasDrawQuadAdapt(itemStack);
          varIntCodecEntry22.matchesObject(object, atlasDrawQuadHandler);
          AtlasQuadSupplierEntry atlasQuadSupplierEntry;
          (atlasQuadSupplierEntry = new AtlasQuadSupplierEntry()).object2 = itemStack.MC_METHODnJ();
          atlasQuadSupplierEntry.object = object;
          atlasQuadSupplierEntry.atlasDrawQuadHandler = atlasDrawQuadHandler;
          atlasQuadSupplierEntry.handle = atlasQuadSupplierEntry.address;
          super.fastArrayList.matchesObject(atlasQuadSupplierEntry);
        } else {
          MC_CLASSEC itemModelWithOverrides2 =
              this.mcAA
                  .MC_METHOD8D()
                  .MC_METHODOF(itemStack, this.mcAA.MC_FIELDjA, this.mcAA.MC_FIELDFA);
          varIntCodecEntry22.matchesObject(
              item, itemModelWithOverrides2, quotient, this, itemStack);
        }

        return true;
      } else {
        VarIntCodecEntry varIntCodecEntry3 = super.varIntCodecEntry;
        if (item instanceof MC_CLASSwF) {
          MC_CLASSwF item3 = (MC_CLASSwF) itemStack.MC_METHODVB();
          itemStack = itemStack.MC_METHODnJ();
          item3.MC_METHOD$N(itemStack, -1);
        }

        if (item instanceof MC_CLASSWD || item instanceof MC_CLASSvF) {
          MC_CLASSEC itemModelWithOverrides3;
          if ((itemModelWithOverrides3 =
                  this.mcAA
                      .MC_METHOD8D()
                      .MC_METHODOF(itemStack, this.mcAA.MC_FIELDjA, this.mcAA.MC_FIELDFA))
              == null) {
            return false;
          }

          varIntCodecEntry3.matchesObject(
              itemModelWithOverrides3, this.getAtlasDrawQuadAdapt(itemStack));
        } else if (item == MC_CLASS5B.MC_FIELDlJ) {
          varIntCodecEntry3.hashMap.put(item, this.getAtlasDrawQuadAdapt(itemStack));
        } else if (item == MC_CLASS5B.MC_FIELDUD) {
          int intValue5 = this.getInt(itemStack);
          varIntCodecEntry3.matchesInt(intValue5, this.getAtlasDrawQuadAdapt(itemStack));
        } else if (item == MC_CLASS5B.MC_FIELDVD) {
          int intValue6 = this.getInt(itemStack);
          varIntCodecEntry3.supportsInt(intValue6, this.getAtlasDrawQuadAdapt(itemStack));
        } else if (item == MC_CLASS5B.MC_FIELDWD) {
          int intValue7 = this.getInt(itemStack);
          varIntCodecEntry3.containsInt(intValue7, this.getAtlasDrawQuadAdapt(itemStack));
        } else if (item == MC_CLASS5B.MC_FIELDXD) {
          int intValue8 = this.getInt(itemStack);
          varIntCodecEntry3.checkInt(intValue8, this.getAtlasDrawQuadAdapt(itemStack));
        } else if (item == MC_CLASS5B.MC_FIELDdK) {
          Object object2 = MinecraftGameBridge.getObject17(itemStack);
          AtlasDrawQuadHandler atlasDrawQuadHandler2 =
              (AtlasDrawQuadHandler) this.getAtlasDrawQuadAdapt(itemStack);
          varIntCodecEntry3.matchesObject(object2, atlasDrawQuadHandler2);
          AtlasQuadSupplierEntry atlasQuadSupplierEntry2;
          (atlasQuadSupplierEntry2 = new AtlasQuadSupplierEntry()).object = object2;
          atlasQuadSupplierEntry2.object2 = itemStack.MC_METHODnJ();
          atlasQuadSupplierEntry2.atlasDrawQuadHandler = atlasDrawQuadHandler2;
          atlasQuadSupplierEntry2.handle = atlasQuadSupplierEntry2.address;
          super.fastArrayList.matchesObject(atlasQuadSupplierEntry2);
        } else {
          MC_CLASSEC itemModelWithOverrides4 =
              this.mcAA
                  .MC_METHOD8D()
                  .MC_METHODOF(itemStack, this.mcAA.MC_FIELDjA, this.mcAA.MC_FIELDFA);
          varIntCodecEntry3.matchesObject(item, itemModelWithOverrides4, this, itemStack);
        }

        return true;
      }
    }
  }

  public AtlasDrawQuadAdapter findAtlasDrawQuadAdapt(Integer intValue) {
    return (AtlasDrawQuadAdapter) super.hashMap.get(intValue);
  }

  public AtlasDrawQuadAdapter getAtlasDrawQuadAdapt(MC_CLASSxA effectInstance) {
    return (AtlasDrawQuadAdapter)
        super.hashMap.get(MC_CLASSvA.MC_METHOD3F(effectInstance.MC_METHODaF()));
  }

  public AtlasDrawQuadAdapter createAtlasDrawQuadAdapt(MC_CLASSpA itemStack, int intValue) {
    MC_CLASS_A item = itemStack.MC_METHODVB();
    if (itemStack.MC_METHODZE()) {
      VarIntCodecEntry varIntCodecEntry22 = super.varIntCodecEntry2;
      if (item instanceof MC_CLASSWD || item instanceof MC_CLASSvF) {
        MC_CLASSEC itemModelWithOverrides =
            this.mcAA
                .MC_METHOD8D()
                .MC_METHODOF(itemStack, this.mcAA.MC_FIELDjA, this.mcAA.MC_FIELDFA);
        return varIntCodecEntry22.createAtlasDrawQuadAdapt(itemModelWithOverrides, intValue);
      } else if (item == MC_CLASS5B.MC_FIELDlJ) {
        return varIntCodecEntry22.createAtlasDrawQuadAdapt(item, intValue);
      } else if (itemStack.MC_METHODVB() == MC_CLASS5B.MC_FIELDUD) {
        int intValue2 = this.getInt(itemStack);
        return varIntCodecEntry22.createAtlasDrawQuadAdapt(intValue2, intValue);
      } else if (itemStack.MC_METHODVB() == MC_CLASS5B.MC_FIELDVD) {
        int intValue3 = this.getInt(itemStack);
        return varIntCodecEntry22.computeAtlasDrawQuadAdapt(intValue3, intValue);
      } else if (itemStack.MC_METHODVB() == MC_CLASS5B.MC_FIELDWD) {
        int intValue4 = this.getInt(itemStack);
        return varIntCodecEntry22.findAtlasDrawQuadAdapt(intValue4, intValue);
      } else if (itemStack.MC_METHODVB() == MC_CLASS5B.MC_FIELDXD) {
        int intValue5 = this.getInt(itemStack);
        return varIntCodecEntry22.readAtlasDrawQuadAdapt(intValue5, intValue);
      } else if (item == MC_CLASS5B.MC_FIELDdK) {
        Object value = MinecraftGameBridge.getObject17(itemStack);
        return varIntCodecEntry22.getAtlasDrawQuadAdapt(value);
      } else {
        MC_CLASSEC itemModelWithOverrides2 =
            this.mcAA
                .MC_METHOD8D()
                .MC_METHODOF(itemStack, this.mcAA.MC_FIELDjA, this.mcAA.MC_FIELDFA);
        return varIntCodecEntry22.createAtlasDrawQuadAdapt(item, itemModelWithOverrides2, intValue);
      }
    } else {
      VarIntCodecEntry varIntCodecEntry3 = super.varIntCodecEntry;
      if (item instanceof MC_CLASSWD || item instanceof MC_CLASSvF) {
        MC_CLASSEC itemModelWithOverrides3 =
            this.mcAA
                .MC_METHOD8D()
                .MC_METHODOF(itemStack, this.mcAA.MC_FIELDjA, this.mcAA.MC_FIELDFA);
        return varIntCodecEntry3.getAtlasDrawQuadAdapt(itemModelWithOverrides3);
      } else if (item == MC_CLASS5B.MC_FIELDlJ) {
        return varIntCodecEntry3.getAtlasDrawQuadAdapt(item);
      } else if (itemStack.MC_METHODVB() == MC_CLASS5B.MC_FIELDUD) {
        int intValue6 = this.getInt(itemStack);
        return (AtlasDrawQuadAdapter) varIntCodecEntry3.getObject(intValue6);
      } else if (itemStack.MC_METHODVB() == MC_CLASS5B.MC_FIELDVD) {
        int intValue7 = this.getInt(itemStack);
        return varIntCodecEntry3.getAtlasDrawQuadAdapt(intValue7);
      } else if (itemStack.MC_METHODVB() == MC_CLASS5B.MC_FIELDWD) {
        int intValue8 = this.getInt(itemStack);
        return varIntCodecEntry3.findAtlasDrawQuadAdapt(intValue8);
      } else if (itemStack.MC_METHODVB() == MC_CLASS5B.MC_FIELDXD) {
        int intValue9 = this.getInt(itemStack);
        return varIntCodecEntry3.fromInt(intValue9);
      } else if (item == MC_CLASS5B.MC_FIELDdK) {
        Object value2 = MinecraftGameBridge.getObject17(itemStack);
        return varIntCodecEntry3.getAtlasDrawQuadAdapt(value2);
      } else {
        MC_CLASSEC itemModelWithOverrides4 =
            this.mcAA
                .MC_METHOD8D()
                .MC_METHODOF(itemStack, this.mcAA.MC_FIELDjA, this.mcAA.MC_FIELDFA);
        return varIntCodecEntry3.createAtlasDrawQuadAdapt(item, itemModelWithOverrides4);
      }
    }
  }

  public int getInt(MC_CLASSpA itemStack) {
    if (this.mcYC != this.mcAA.MC_METHOD8D()) {
      this.mchC =
          (MC_CLASShC)
              super.moduleManager.worldStateAdapter.memberAccessorBase19.readObject(
                  this.mcAA.MC_METHOD8D());
      this.mcYC = this.mcAA.MC_METHOD8D();
    }

    return this.mchC.MC_METHODwF(itemStack, 0);
  }

  @Override
  public void execute() {
    if (super.guiFontResourceCoordinator != null) {
      super.guiFontResourceCoordinator.setObject(this);
    }

    if (this.fastArrayList2 != null) {
      this.fastArrayList2.update();
    }

    this.length = -1;
    super.fastArrayList.update();
    super.varIntCodecEntry.setGlyphAtlas(super.glyphAtlas);
    super.varIntCodecEntry2.setGlyphAtlas(super.glyphAtlas);

    for (Entry entry : super.hashMap.entrySet()) {
      super.glyphAtlas.matchesAtlasDrawQuad((AtlasDrawQuadAdapter) entry.getValue());
    }

    super.hashMap.clear();
    byte byteValue = 0;
    if (this.framebufferAdapter != null) {
      this.framebufferAdapter.update();
      this.framebufferAdapter = null;
      byteValue = 1;
    }

    this.reset3();
    if (byteValue != 0) {
      FramebufferAdapter.initialize();
    }
  }

  @Override
  public void applyRenderHelper(
      RenderHelper renderHelper,
      int intValue,
      float total,
      float total2,
      float floatValue,
      float floatValue2,
      int intValue2) {
    AtlasDrawQuadAdapter atlasDrawQuadAdapt;
    if ((atlasDrawQuadAdapt = this.findAtlasDrawQuadAdapt(intValue)) == null) {
      this.setInt(intValue);
    } else {
      atlasDrawQuadAdapt.flags = 0;
      float floatValue3 = 1.0F;
      float floatValue4 = 1.0F;
      if (floatValue > 0.0F && floatValue2 > 0.0F) {
        floatValue3 = floatValue / (18.0F * this.getX());
        floatValue4 = floatValue2 / (18.0F * this.getX());
      }

      total += atlasDrawQuadAdapt.port * floatValue3;
      total2 += atlasDrawQuadAdapt.code * floatValue4;
      float sum = total + atlasDrawQuadAdapt.codePoint * floatValue3;
      floatValue = total2 + atlasDrawQuadAdapt.separator * floatValue4;
      float width = atlasDrawQuadAdapt.width;
      float z = atlasDrawQuadAdapt.z;
      float y2 = atlasDrawQuadAdapt.y;
      float x = atlasDrawQuadAdapt.x;
      renderHelper.writeFloat(total, total2, sum, floatValue, x, y2, z, width, intValue2);
    }
  }

  @Override
  public void applyRenderHelper(
      RenderHelper renderHelper, Object value, float floatValue, float floatValue2) {
    float floatValue3 = 0.0F;
    float floatValue4 = 0.0F;
    this.applyRenderHelper(renderHelper, value, floatValue, floatValue2, floatValue4, floatValue3);
  }

  @Override
  public void applyRenderHelper(
      RenderHelper renderHelper,
      Object itemStack2,
      float floatValue,
      float total,
      float floatValue2,
      float floatValue3) {
    MC_CLASSpA itemStack = (MC_CLASSpA) itemStack2;
    if (!itemStack.MC_METHODZF()) {
      int intValue = 0;
      boolean flag;
      if (flag = itemStack.MC_METHODZE()) {
        intValue = this.ticks / offset;
        int capacity2 = capacity;
        intValue %= capacity2;
      }

      AtlasDrawQuadAdapter atlasDrawQuadAdapt = this.createAtlasDrawQuadAdapt(itemStack, intValue);
      if (flag) {
        if (atlasDrawQuadAdapt == null) {
          this.setMcpA(itemStack);
          atlasDrawQuadAdapt = this.createAtlasDrawQuadAdapt(itemStack, -1);
        } else if (atlasDrawQuadAdapt.isValid()) {
          atlasDrawQuadAdapt = this.createAtlasDrawQuadAdapt(itemStack, -1);
        }

        if (atlasDrawQuadAdapt == null) {
          return;
        }
      } else if (atlasDrawQuadAdapt == null) {
        this.setMcpA(itemStack);
        return;
      }

      atlasDrawQuadAdapt.flags = 0;
      int color = -1;
      if (itemStack.MC_METHODVB() instanceof MC_CLASSwF) {
        int intValue2 =
            (color = ((MC_CLASSwF) itemStack.MC_METHODVB()).MC_METHODAO(itemStack)) >> 16 & 0xFF;
        int intValue3 = color >> 8 & 0xFF;
        color = (color & 0xFF) << 16 | intValue3 << 8 | intValue2 | 0xFF000000;
      }

      float floatValue4 = 1.0F;
      float floatValue5 = 1.0F;
      if (floatValue2 > 0.0F && floatValue3 > 0.0F) {
        floatValue4 = floatValue2 / (16.0F * this.getX());
        floatValue5 = floatValue3 / (16.0F * this.getX());
      }

      float sum = floatValue + atlasDrawQuadAdapt.port * floatValue4;
      total += atlasDrawQuadAdapt.code * floatValue5;
      floatValue = sum + atlasDrawQuadAdapt.codePoint * floatValue4;
      float sum2 = total + atlasDrawQuadAdapt.separator * floatValue5;
      float width = atlasDrawQuadAdapt.width;
      float z = atlasDrawQuadAdapt.z;
      float y2 = atlasDrawQuadAdapt.y;
      float x = atlasDrawQuadAdapt.x;
      renderHelper.writeFloat(sum, total, floatValue, sum2, x, y2, z, width, color);
    }
  }

  @Override
  public Object getObject(Object itemStack) {
    return this.getAtlasDrawQuadAdapt((MC_CLASSpA) itemStack);
  }
}
