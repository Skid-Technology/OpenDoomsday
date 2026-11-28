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
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.io.NativeByteBufferHelper;
import com.doomsdayclient.util.io.VarIntCodecEntry;
import com.doomsdayclient.util.io.VarIntCodecEntry1_21_6;
import com.doomsdayclient.util.math.MathHelper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import net.minecraft.obf.MC_CLASS.B;
import net.minecraft.obf.MC_CLASS0A;
import net.minecraft.obf.MC_CLASS5C;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSOA;
import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASSRC;
import net.minecraft.obf.MC_CLASSXC;
import net.minecraft.obf.MC_CLASSYB;
import net.minecraft.obf.MC_CLASSmA;
import net.minecraft.obf.MC_CLASSoC;
import net.minecraft.obf.MC_CLASStA;
import net.minecraft.obf.MC_CLASStE;
import net.minecraft.obf.MC_CLASSuE;
import net.minecraft.obf.MC_CLASSvA;
import net.minecraft.obf.MC_CLASSvB;
import net.minecraft.obf.MC_CLASSyB;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL14;

public class UiItemRendererPotion1_13 extends UiItemRenderer implements VarIntCodecEntry1_21_6 {
  public int length = -1;
  public FramebufferAdapter framebufferAdapter;
  public final IdentityHashMap identityHashMap = new IdentityHashMap();
  public final IdentityHashMap identityHashMap2 = new IdentityHashMap();
  public FastArrayList fastArrayList2 = new FastArrayList();
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public long handle;
  public boolean active;
  public long timestamp;
  public List list;
  public int ticks;
  public MC_CLASSvB mcvB;
  public MC_CLASSXC mcXC;
  public String string = StringTable.STR_POTION.readString();
  public String string2 = StringTable.STR_MINECRAFT_STRONG_HARMING.readString();
  public String string3 = StringTable.STR_MINECRAFT_STRONG_HEALING.readString();
  public MC_CLASSmA mcmA;
  public MC_CLASSmA mcmA2;
  public MC_CLASSmA mcmA3;

  public void setMcmA(MC_CLASSmA mcmA4) {
    synchronized (this.identityHashMap) {
      this.identityHashMap.put(mcmA4, mcmA4);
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

  public UiItemRendererPotion1_13(Object glyphAtlas2) {
    super((GlyphAtlas) glyphAtlas2);
  }

  public boolean isReady() {
    Collection enabledPacks = this.mcAA.MC_METHODQM().MC_METHODRM();
    if (this.list == null) {
      this.list = new ArrayList(enabledPacks);
      return false;
    } else if (this.list.size() != enabledPacks.size()) {
      this.list = new ArrayList(enabledPacks);
      return true;
    } else {
      for (Object value : enabledPacks) {
        if (!this.list.contains(value)) {
          this.list = new ArrayList(enabledPacks);
          return true;
        }
      }

      return false;
    }
  }

  @Override
  public void tick() {
    long handle2 = DoomsDay.getLong();
    this.ticks = (int) ((handle2 - super.address) / 50L);
    if (DoomsDay.getLong() - this.timestamp > 1000L && this.isReady()) {
      this.execute();
    }

    this.reset2();
    this.timestamp = DoomsDay.getLong();
    MC_CLASSOA mainWindow = this.mcAA.MC_FIELDUA;
    super.y = (float) mainWindow.MC_METHODfA();
    byte byteValue = 0;
    if (!this.active && this.mcAA.MC_FIELDAA != null && this.mcAA.MC_FIELDAA.MC_FIELD6B > 30) {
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
          MC_CLASSmA key = (MC_CLASSmA) ((Entry) iterator.next()).getKey();
          iterator.remove();
          if (!key.MC_METHODpE() && this.matchesMcmA(key)) {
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
              (MC_CLASSmA) atlasQuadSupplierEntry.object2, atlasDrawQuadHandler);
          index++;
          byteValue = 1;
          super.fastArrayList.findObject(index2);
        } else if (handle2 - atlasQuadSupplierEntry.handle > 1000L) {
          this.createAtlasDrawQuadAdapt(
              (MC_CLASSmA) atlasQuadSupplierEntry.object2, atlasDrawQuadHandler);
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

  public boolean matchesMcmA(MC_CLASSmA itemStack) {
    if (!this.supportsMcmA(itemStack)) {
      return false;
    } else {
      if (this.fastArrayList2 != null) {
        this.fastArrayList2.matchesObject(itemStack.MC_METHODvH());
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
        MC_CLASSmA itemStack = (MC_CLASSmA) this.fastArrayList2.getObject(index2);
        this.setMcmA(itemStack);
      }
    }
  }

  private void render(MC_CLASSmA itemStack, Integer intValue) {
    GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
    GL11.glPushMatrix();
    float x = this.getX();
    if (this.framebufferAdapter == null) {
      this.framebufferAdapter = FramebufferAdapter.getFramebufferAdapter();
      FramebufferAdapter framebufferAdapter2 = this.framebufferAdapter;
      int intValue2 = (int) MathHelper.getDouble4(16.0F * x * 1.25F);
      int intValue3 = (int) MathHelper.getDouble4(16.0F * x * 1.25F);
      boolean isRunningOnMac = MC_CLASSAA.MC_FIELDxD;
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
    MC_CLASSOA mainWindow = this.mcAA.MC_FIELDUA;
    if (this.framebufferAdapter.size > mainWindow.MC_METHODgA()
        && this.framebufferAdapter.length > mainWindow.MC_METHODqA()) {
      MC_CLASSPA.MC_METHODiF(0, 0, this.framebufferAdapter.size, this.framebufferAdapter.length);
      float quotient = (float) mainWindow.MC_METHODgA() / this.framebufferAdapter.size;
      float quotient2 = (float) mainWindow.MC_METHODqA() / this.framebufferAdapter.length;
      GL11.glScalef(quotient, quotient2, 1.0F);
      GL11.glScalef(1.0F / super.y, 1.0F / super.y, 1.0F);
      GL11.glScalef(x, x, 1.0F);
    } else {
      MC_CLASSPA.MC_METHODiF(0, 0, mainWindow.MC_METHODgA(), mainWindow.MC_METHODqA());
      GL11.glScalef(1.0F / super.y, 1.0F / super.y, 1.0F / super.y);
      GL11.glTranslatef(0.0F, mainWindow.MC_METHODqA() - this.framebufferAdapter.length, 0.0F);
      GL11.glScalef(x, x, x);
    }

    GL14.glBlendFuncSeparate(770, 771, 1, 771);
    MC_CLASSPA.MC_METHODTF();
    if (itemStack != null) {
      this.mcAA.MC_METHODpD().MC_FIELD6C = -150.0F;
      MC_CLASSRC.MC_METHODoD();

      try {
        this.mcAA.MC_METHODpD().MC_METHODqD(itemStack, 0, 0);
      } catch (Throwable exception) {
        super.delay++;
        if (super.delay < 16) {
          ClientLog.applyThrowable(exception);
        }
      }

      MC_CLASSRC.MC_METHODrD();
      MC_CLASSPA.MC_METHOD2F();
      this.mcAA.MC_METHODpD().MC_FIELD6C = 0.0F;
    } else {
      if (this.length == -1) {
        this.length = MinecraftGameBridge.getInt7();
      }

      int statusIconIndex = MC_CLASStA.MC_METHODBB(intValue).MC_METHOD7E();
      MC_CLASSPA.MC_METHODVA(this.length);
      MC_CLASSPA.MC_METHODrF();
      float product = statusIconIndex % 12 * 18;
      float sum = 198 + statusIconIndex / 12 * 18;
      GL11.glBegin(7);
      GL11.glTexCoord2f((product + 0.0F) * 0.00390625F, (sum + 18.0F) * 0.00390625F);
      GL11.glVertex2f(0.0F, 18.0F);
      GL11.glTexCoord2f((product + 18.0F) * 0.00390625F, (sum + 18.0F) * 0.00390625F);
      GL11.glVertex2f(18.0F, 18.0F);
      GL11.glTexCoord2f((product + 18.0F) * 0.00390625F, (sum + 0.0F) * 0.00390625F);
      GL11.glVertex2f(18.0F, 0.0F);
      GL11.glTexCoord2f((product + 0.0F) * 0.00390625F, (sum + 0.0F) * 0.00390625F);
      GL11.glVertex2f(0.0F, 0.0F);
      GL11.glEnd();
    }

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
      MC_CLASSPA.MC_METHODVA(0);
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

  private AtlasDrawQuadAdapter getAtlasDrawQuadAdapt(MC_CLASSmA itemStack) {
    return this.createAtlasDrawQuadAdapt(itemStack, null);
  }

  private AtlasDrawQuadAdapter createAtlasDrawQuadAdapt(
      MC_CLASSmA itemStack, AtlasDrawQuadAdapter atlasDrawQuadAdapter) {
    this.render(itemStack, null);
    Object atlasDrawQuadAdapt;
    if (atlasDrawQuadAdapter == null) {
      if (itemStack.MC_METHODXB() == MC_CLASSyB.MC_FIELDpJ) {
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

  public boolean supportsMcmA(MC_CLASSmA itemStack) {
    int quotient = this.ticks / offset;
    int capacity2 = capacity;
    quotient %= capacity2;
    if (this.createAtlasDrawQuadAdapt(itemStack, quotient) != null) {
      return false;
    } else {
      MC_CLASS0A item = itemStack.MC_METHODXB();
      if (itemStack.MC_METHOD_D()) {
        VarIntCodecEntry varIntCodecEntry22 = super.varIntCodecEntry2;
        if (item instanceof MC_CLASStE) {
          MC_CLASStE item2 = (MC_CLASStE) itemStack.MC_METHODXB();
          itemStack = itemStack.MC_METHODvH();
          item2.MC_METHODTL(itemStack, -1);
        }

        if (item instanceof MC_CLASS5C || item instanceof MC_CLASSuE) {
          B itemModelWithOverrides;
          if ((itemModelWithOverrides =
                  this.mcAA
                      .MC_METHODpD()
                      .MC_METHODbE(itemStack, this.mcAA.MC_FIELDjA, this.mcAA.MC_FIELDAA))
              == null) {
            return false;
          }

          varIntCodecEntry22.matchesObject(
              itemModelWithOverrides, quotient, this.getAtlasDrawQuadAdapt(itemStack));
        } else if (item == MC_CLASSyB.MC_FIELDqI) {
          varIntCodecEntry22.matchesObject(item, quotient, this.getAtlasDrawQuadAdapt(itemStack));
        } else if (item == MC_CLASSyB.MC_FIELDMD) {
          int intValue = this.getInt(itemStack);
          varIntCodecEntry22.matchesInt(intValue, quotient, this.getAtlasDrawQuadAdapt(itemStack));
        } else if (item == MC_CLASSyB.MC_FIELDND) {
          int intValue2 = this.getInt(itemStack);
          varIntCodecEntry22.supportsInt(
              intValue2, quotient, this.getAtlasDrawQuadAdapt(itemStack));
        } else if (item == MC_CLASSyB.MC_FIELDOD) {
          int intValue3 = this.getInt(itemStack);
          varIntCodecEntry22.containsInt(
              intValue3, quotient, this.getAtlasDrawQuadAdapt(itemStack));
        } else if (item == MC_CLASSyB.MC_FIELDPD) {
          int intValue4 = this.getInt(itemStack);
          varIntCodecEntry22.checkInt(intValue4, quotient, this.getAtlasDrawQuadAdapt(itemStack));
        } else if (item == MC_CLASSyB.MC_FIELDpJ) {
          Object object = MinecraftGameBridge.getObject17(itemStack);
          AtlasDrawQuadHandler atlasDrawQuadHandler =
              (AtlasDrawQuadHandler) this.getAtlasDrawQuadAdapt(itemStack);
          varIntCodecEntry22.matchesObject(object, atlasDrawQuadHandler);
          AtlasQuadSupplierEntry atlasQuadSupplierEntry;
          (atlasQuadSupplierEntry = new AtlasQuadSupplierEntry()).object2 = itemStack.MC_METHODvH();
          atlasQuadSupplierEntry.object = object;
          atlasQuadSupplierEntry.atlasDrawQuadHandler = atlasDrawQuadHandler;
          atlasQuadSupplierEntry.handle = atlasQuadSupplierEntry.address;
          super.fastArrayList.matchesObject(atlasQuadSupplierEntry);
        } else {
          B itemModelWithOverrides2 =
              this.mcAA
                  .MC_METHODpD()
                  .MC_METHODbE(itemStack, this.mcAA.MC_FIELDjA, this.mcAA.MC_FIELDAA);
          varIntCodecEntry22.matchesObject(
              item, itemModelWithOverrides2, quotient, this, itemStack);
        }

        return true;
      } else {
        if (item instanceof MC_CLASStE) {
          MC_CLASStE item3 = (MC_CLASStE) itemStack.MC_METHODXB();
          itemStack = itemStack.MC_METHODvH();
          item3.MC_METHODTL(itemStack, -1);
        }

        if (item instanceof MC_CLASS5C || item instanceof MC_CLASSuE) {
          B itemModelWithOverrides3;
          if ((itemModelWithOverrides3 =
                  this.mcAA
                      .MC_METHODpD()
                      .MC_METHODbE(itemStack, this.mcAA.MC_FIELDjA, this.mcAA.MC_FIELDAA))
              == null) {
            return false;
          }

          super.varIntCodecEntry.matchesObject(
              itemModelWithOverrides3, this.getAtlasDrawQuadAdapt(itemStack));
        } else if (item == MC_CLASSyB.MC_FIELDqI) {
          super.varIntCodecEntry.hashMap.put(item, this.getAtlasDrawQuadAdapt(itemStack));
        } else if (item == MC_CLASSyB.MC_FIELDMD) {
          int intValue5 = this.getInt(itemStack);
          super.varIntCodecEntry.matchesInt(intValue5, this.getAtlasDrawQuadAdapt(itemStack));
        } else if (item == MC_CLASSyB.MC_FIELDND) {
          int intValue6 = this.getInt(itemStack);
          super.varIntCodecEntry.supportsInt(intValue6, this.getAtlasDrawQuadAdapt(itemStack));
        } else if (item == MC_CLASSyB.MC_FIELDOD) {
          int intValue7 = this.getInt(itemStack);
          super.varIntCodecEntry.containsInt(intValue7, this.getAtlasDrawQuadAdapt(itemStack));
        } else if (item == MC_CLASSyB.MC_FIELDPD) {
          int intValue8 = this.getInt(itemStack);
          super.varIntCodecEntry.checkInt(intValue8, this.getAtlasDrawQuadAdapt(itemStack));
        } else if (item == MC_CLASSyB.MC_FIELDpJ) {
          Object object2 = MinecraftGameBridge.getObject17(itemStack);
          AtlasDrawQuadHandler atlasDrawQuadHandler2 =
              (AtlasDrawQuadHandler) this.getAtlasDrawQuadAdapt(itemStack);
          super.varIntCodecEntry.matchesObject(object2, atlasDrawQuadHandler2);
          AtlasQuadSupplierEntry atlasQuadSupplierEntry2;
          (atlasQuadSupplierEntry2 = new AtlasQuadSupplierEntry()).object = object2;
          atlasQuadSupplierEntry2.object2 = itemStack.MC_METHODvH();
          atlasQuadSupplierEntry2.atlasDrawQuadHandler = atlasDrawQuadHandler2;
          atlasQuadSupplierEntry2.handle = atlasQuadSupplierEntry2.address;
          super.fastArrayList.matchesObject(atlasQuadSupplierEntry2);
        } else {
          B itemModelWithOverrides4 =
              this.mcAA
                  .MC_METHODpD()
                  .MC_METHODbE(itemStack, this.mcAA.MC_FIELDjA, this.mcAA.MC_FIELDAA);
          super.varIntCodecEntry.matchesObject(item, itemModelWithOverrides4, this, itemStack);
        }

        return true;
      }
    }
  }

  public AtlasDrawQuadAdapter findAtlasDrawQuadAdapt(Integer intValue) {
    return (AtlasDrawQuadAdapter) super.hashMap.get(intValue);
  }

  public AtlasDrawQuadAdapter getAtlasDrawQuadAdapt(MC_CLASSvA potionEffect) {
    return (AtlasDrawQuadAdapter)
        super.hashMap.get(MC_CLASStA.MC_METHODPF(potionEffect.MC_METHODqE()));
  }

  public AtlasDrawQuadAdapter createAtlasDrawQuadAdapt(MC_CLASSmA itemStack, int intValue) {
    MC_CLASS0A item = itemStack.MC_METHODXB();
    if (itemStack.MC_METHOD_D()) {
      VarIntCodecEntry varIntCodecEntry22 = super.varIntCodecEntry2;
      if (item instanceof MC_CLASS5C || item instanceof MC_CLASSuE) {
        B itemModelWithOverrides =
            this.mcAA
                .MC_METHODpD()
                .MC_METHODbE(itemStack, this.mcAA.MC_FIELDjA, this.mcAA.MC_FIELDAA);
        return varIntCodecEntry22.createAtlasDrawQuadAdapt(itemModelWithOverrides, intValue);
      } else if (item == MC_CLASSyB.MC_FIELDqI) {
        return varIntCodecEntry22.createAtlasDrawQuadAdapt(item, intValue);
      } else if (itemStack.MC_METHODXB() == MC_CLASSyB.MC_FIELDMD) {
        int intValue2 = this.getInt(itemStack);
        return varIntCodecEntry22.createAtlasDrawQuadAdapt(intValue2, intValue);
      } else if (itemStack.MC_METHODXB() == MC_CLASSyB.MC_FIELDND) {
        int intValue3 = this.getInt(itemStack);
        return varIntCodecEntry22.computeAtlasDrawQuadAdapt(intValue3, intValue);
      } else if (itemStack.MC_METHODXB() == MC_CLASSyB.MC_FIELDOD) {
        int intValue4 = this.getInt(itemStack);
        return varIntCodecEntry22.findAtlasDrawQuadAdapt(intValue4, intValue);
      } else if (itemStack.MC_METHODXB() == MC_CLASSyB.MC_FIELDPD) {
        int intValue5 = this.getInt(itemStack);
        return varIntCodecEntry22.readAtlasDrawQuadAdapt(intValue5, intValue);
      } else if (item == MC_CLASSyB.MC_FIELDpJ) {
        Object value = MinecraftGameBridge.getObject17(itemStack);
        return varIntCodecEntry22.getAtlasDrawQuadAdapt(value);
      } else {
        B itemModelWithOverrides2 =
            this.mcAA
                .MC_METHODpD()
                .MC_METHODbE(itemStack, this.mcAA.MC_FIELDjA, this.mcAA.MC_FIELDAA);
        return varIntCodecEntry22.createAtlasDrawQuadAdapt(item, itemModelWithOverrides2, intValue);
      }
    } else {
      VarIntCodecEntry varIntCodecEntry3 = super.varIntCodecEntry;
      if (item instanceof MC_CLASS5C || item instanceof MC_CLASSuE) {
        B itemModelWithOverrides3 =
            this.mcAA
                .MC_METHODpD()
                .MC_METHODbE(itemStack, this.mcAA.MC_FIELDjA, this.mcAA.MC_FIELDAA);
        return varIntCodecEntry3.getAtlasDrawQuadAdapt(itemModelWithOverrides3);
      } else if (item == MC_CLASSyB.MC_FIELDqI) {
        return varIntCodecEntry3.getAtlasDrawQuadAdapt(item);
      } else if (itemStack.MC_METHODXB() == MC_CLASSyB.MC_FIELDMD) {
        int intValue6 = this.getInt(itemStack);
        return (AtlasDrawQuadAdapter) varIntCodecEntry3.getObject(intValue6);
      } else if (itemStack.MC_METHODXB() == MC_CLASSyB.MC_FIELDND) {
        int intValue7 = this.getInt(itemStack);
        return varIntCodecEntry3.getAtlasDrawQuadAdapt(intValue7);
      } else if (itemStack.MC_METHODXB() == MC_CLASSyB.MC_FIELDOD) {
        int intValue8 = this.getInt(itemStack);
        return varIntCodecEntry3.findAtlasDrawQuadAdapt(intValue8);
      } else if (itemStack.MC_METHODXB() == MC_CLASSyB.MC_FIELDPD) {
        int intValue9 = this.getInt(itemStack);
        return varIntCodecEntry3.fromInt(intValue9);
      } else if (item == MC_CLASSyB.MC_FIELDpJ) {
        Object value2 = MinecraftGameBridge.getObject17(itemStack);
        return varIntCodecEntry3.getAtlasDrawQuadAdapt(value2);
      } else {
        B itemModelWithOverrides4 =
            this.mcAA
                .MC_METHODpD()
                .MC_METHODbE(itemStack, this.mcAA.MC_FIELDjA, this.mcAA.MC_FIELDAA);
        return varIntCodecEntry3.createAtlasDrawQuadAdapt(item, itemModelWithOverrides4);
      }
    }
  }

  public int getInt(MC_CLASSmA itemStack) {
    if (this.mcvB != this.mcAA.MC_METHODpD()) {
      this.mcXC =
          (MC_CLASSXC)
              super.moduleManager.movementStateAdapter.memberAccessorBase18.readObject(
                  this.mcAA.MC_METHODpD());
      this.mcvB = this.mcAA.MC_METHODpD();
    }

    return this.mcXC.MC_METHODaE(itemStack, 0);
  }

  @Override
  public void execute() {
    if (super.guiFontResourceCoordinator != null) {
      super.guiFontResourceCoordinator.setObject(this);
    }

    this.length = -1;
    if (this.fastArrayList2 != null) {
      this.fastArrayList2.update();
    }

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
    if (intValue == MC_CLASStA.MC_METHODPF(MC_CLASSYB.MC_FIELDcD)) {
      if (this.mcmA == null) {
        MC_CLASSoC nBTTagCompound;
        (nBTTagCompound = new MC_CLASSoC()).MC_METHOD8E(this.string, this.string2);
        this.mcmA = new MC_CLASSmA(MC_CLASSyB.MC_FIELDMD);
        this.mcmA.MC_METHOD9E(nBTTagCompound);
      }

      MC_CLASSmA mcmA4 = this.mcmA;
      this.applyRenderHelper(renderHelper, mcmA4, total, total2, floatValue, floatValue2);
    } else if (intValue == MC_CLASStA.MC_METHODPF(MC_CLASSYB.MC_FIELDdD)) {
      if (this.mcmA2 == null) {
        MC_CLASSoC nBTTagCompound2;
        (nBTTagCompound2 = new MC_CLASSoC()).MC_METHOD8E(this.string, this.string3);
        this.mcmA2 = new MC_CLASSmA(MC_CLASSyB.MC_FIELDMD);
        this.mcmA2.MC_METHOD9E(nBTTagCompound2);
      }

      MC_CLASSmA mcmA22 = this.mcmA2;
      this.applyRenderHelper(renderHelper, mcmA22, total, total2, floatValue, floatValue2);
    } else if (intValue == MC_CLASStA.MC_METHODPF(MC_CLASSYB.MC_FIELDeD)) {
      if (this.mcmA3 == null) {
        this.mcmA3 = new MC_CLASSmA(MC_CLASSyB.MC_FIELDfD);
      }

      MC_CLASSmA mcmA32 = this.mcmA3;
      this.applyRenderHelper(renderHelper, mcmA32, total, total2, floatValue, floatValue2);
    } else {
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
    MC_CLASSmA itemStack = (MC_CLASSmA) itemStack2;
    if (!itemStack.MC_METHODpE()) {
      int intValue = 0;
      boolean flag;
      if (flag = itemStack.MC_METHOD_D()) {
        intValue = this.ticks / offset;
        int capacity2 = capacity;
        intValue %= capacity2;
      }

      AtlasDrawQuadAdapter atlasDrawQuadAdapt = this.createAtlasDrawQuadAdapt(itemStack, intValue);
      if (flag) {
        if (atlasDrawQuadAdapt == null) {
          this.setMcmA(itemStack);
          atlasDrawQuadAdapt = this.createAtlasDrawQuadAdapt(itemStack, -1);
        } else if (atlasDrawQuadAdapt.isValid()) {
          atlasDrawQuadAdapt = this.createAtlasDrawQuadAdapt(itemStack, -1);
        }

        if (atlasDrawQuadAdapt == null) {
          return;
        }
      } else if (atlasDrawQuadAdapt == null) {
        this.setMcmA(itemStack);
        return;
      }

      atlasDrawQuadAdapt.flags = 0;
      int color = -1;
      if (itemStack.MC_METHODXB() instanceof MC_CLASStE) {
        int intValue2 =
            (color = ((MC_CLASStE) itemStack.MC_METHODXB()).MC_METHODVL(itemStack)) >> 16 & 0xFF;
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
    return this.getAtlasDrawQuadAdapt((MC_CLASSmA) itemStack);
  }
}
