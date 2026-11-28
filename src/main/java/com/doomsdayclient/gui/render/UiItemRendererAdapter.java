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
import com.doomsdayclient.reflect.MemberAccessorBase;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.render.TesselatorHelper;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.io.NativeByteBufferHelper;
import com.doomsdayclient.util.io.VarIntCodecEntry;
import com.doomsdayclient.util.io.VarIntCodecEntryAdapter;
import com.doomsdayclient.util.math.MathHelper;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import net.minecraft.obf.MC_CLASS4B;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSGC;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSQD;
import net.minecraft.obf.MC_CLASSYC;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSbA;
import net.minecraft.obf.MC_CLASSdE;
import net.minecraft.obf.MC_CLASSrC;
import net.minecraft.obf.MC_CLASSuD;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL14;

public abstract class UiItemRendererAdapter extends UiItemRenderer {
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
  public MemberAccessorBase memberAccessorBase;
  public boolean visible;
  public boolean initialized;

  public UiItemRendererAdapter(Object glyphAtlas2) {
    super((GlyphAtlas) glyphAtlas2);
  }

  public void setMcaA(MC_CLASSaA mcaA) {
    synchronized (this.identityHashMap) {
      this.identityHashMap.put(mcaA, mcaA);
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

  @Override
  public VarIntCodecEntry getVarIntCodecEntry() {
    return new VarIntCodecEntryAdapter();
  }

  @Override
  public VarIntCodecEntry readVarIntCodecEntry() {
    return new VarIntCodecEntryAdapter();
  }

  public boolean isReady() {
    ArrayList items = Lists.newArrayList();

    for (MC_CLASSdE entry : this.mcAA.MC_METHODSL().MC_METHODTL()) {
      items.add(entry.MC_METHODUL());
    }

    if (this.mcAA.MC_METHODSL().MC_METHODVL() != null) {
      items.add(this.mcAA.MC_METHODSL().MC_METHODVL());
    }

    if (this.list == null) {
      this.list = new ArrayList(items);
      return false;
    } else if (this.list.size() != items.size()) {
      this.list = new ArrayList(items);
      return true;
    } else {
      for (Object value : items) {
        if (!this.list.contains(value)) {
          this.list = new ArrayList(items);
          return true;
        }
      }

      return false;
    }
  }

  @Override
  public void tick() {
    long timestamp2 = DoomsDay.getLong();
    this.ticks = (int) ((timestamp2 - super.address) / 50L);
    if (timestamp2 - this.timestamp > 1000L && this.isReady()) {
      this.execute();
    }

    this.reset2();
    this.timestamp = timestamp2;
    super.y = getInt(this.mcAA);
    byte byteValue = 0;
    if (!this.active && this.mcAA.MC_FIELDDA != null && this.mcAA.MC_FIELDDA.MC_FIELD$B > 30) {
      this.active = true;
      if (this.fastArrayList2.getIndex() > 0) {
        this.update();
        byteValue = 1;
      }
    }

    synchronized (this.identityHashMap) {
      if (this.identityHashMap.size() > 0) {
        byteValue = 1;
        Iterator iterator = this.identityHashMap.entrySet().iterator();

        while (iterator.hasNext() && isValid()) {
          MC_CLASSaA key = (MC_CLASSaA) ((Entry) iterator.next()).getKey();
          iterator.remove();
          if ((super.moduleManager.minecraftBridge.minecraftGameBridge == null
                  || !super.moduleManager.minecraftBridge.minecraftGameBridge.matchesObject8(key))
              && key != null
              && this.matchesMcaA(key)) {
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

    if (timestamp2 - this.handle > 50L) {
      for (int index2 = super.fastArrayList.getIndex() - 1;
          index2 >= 0 && isValid();
          index2 += -1) {
        AtlasQuadSupplierEntry atlasQuadSupplierEntry;
        AtlasDrawQuadHandler atlasDrawQuadHandler =
            (atlasQuadSupplierEntry =
                    (AtlasQuadSupplierEntry) super.fastArrayList.getObject(index2))
                .atlasDrawQuadHandler;
        if (timestamp2 - atlasQuadSupplierEntry.address > 8000L) {
          this.createAtlasDrawQuadAdapt(
              (MC_CLASSaA) atlasQuadSupplierEntry.object2, atlasDrawQuadHandler);
          index++;
          byteValue = 1;
          super.fastArrayList.findObject(index2);
        } else if (timestamp2 - atlasQuadSupplierEntry.handle > 1000L) {
          this.createAtlasDrawQuadAdapt(
              (MC_CLASSaA) atlasQuadSupplierEntry.object2, atlasDrawQuadHandler);
          index++;
          atlasQuadSupplierEntry.handle = timestamp2;
          byteValue = 1;
        }
      }

      this.handle = timestamp2;
    }

    if (byteValue != 0) {
      FramebufferAdapter.initialize();
    }
  }

  @Override
  public void execute3() {
    this.matchesGlyphAtlas(
        super.glyphAtlas, ((VarIntCodecEntryAdapter) super.varIntCodecEntry).objects);
    this.matchesGlyphAtlas(
        super.glyphAtlas, ((VarIntCodecEntryAdapter) super.varIntCodecEntry).objects2);
    this.matchesGlyphAtlas(
        super.glyphAtlas, ((VarIntCodecEntryAdapter) super.varIntCodecEntry2).objects);
    this.matchesGlyphAtlas(
        super.glyphAtlas, ((VarIntCodecEntryAdapter) super.varIntCodecEntry2).objects2);
  }

  public boolean matchesMcaA(MC_CLASSaA itemStack) {
    if (!this.containsMcaA(itemStack)) {
      return false;
    } else {
      if (this.fastArrayList2 != null) {
        this.fastArrayList2.matchesObject(itemStack.MC_METHODSH());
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

      super.fastArrayList.update();
      super.varIntCodecEntry.setGlyphAtlas(super.glyphAtlas);
      super.varIntCodecEntry2.setGlyphAtlas(super.glyphAtlas);

      for (Entry entry : super.hashMap.entrySet()) {
        super.glyphAtlas.matchesAtlasDrawQuad((AtlasDrawQuadAdapter) entry.getValue());
      }

      super.hashMap.clear();
      this.length = -1;
      this.reset3();

      for (int index2 = 0; index2 < this.fastArrayList2.getIndex(); index2++) {
        MC_CLASSaA itemStack = (MC_CLASSaA) this.fastArrayList2.getObject(index2);
        this.setMcaA(itemStack);
      }

      this.fastArrayList2.update();
    }
  }

  public abstract int getInt(int intValue);

  private void render(MC_CLASSaA itemStack, Integer intValue) {
    GL11.glPushMatrix();
    float x = this.getX();
    if (this.framebufferAdapter == null) {
      this.framebufferAdapter = FramebufferAdapter.getFramebufferAdapter();
      FramebufferAdapter framebufferAdapter2 = this.framebufferAdapter;
      int intValue2 = (int) MathHelper.getDouble4(16.0F * x * 1.25F);
      int intValue3 = (int) MathHelper.getDouble4(16.0F * x * 1.25F);
      boolean isRunningOnMac = MC_CLASSAA.MC_FIELDvD;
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
    if (this.framebufferAdapter.size > this.mcAA.MC_FIELDWA
        && this.framebufferAdapter.length > this.mcAA.MC_FIELDWA) {
      MC_CLASSIA.MC_METHODGF(0, 0, this.framebufferAdapter.size, this.framebufferAdapter.length);
      float quotient = (float) this.mcAA.MC_FIELDVA / this.framebufferAdapter.size;
      float quotient2 = (float) this.mcAA.MC_FIELDWA / this.framebufferAdapter.length;
      GL11.glScalef(quotient, quotient2, 1.0F);
      GL11.glScalef(1.0F / super.y, 1.0F / super.y, 1.0F);
      GL11.glScalef(x, x, 1.0F);
    } else {
      MC_CLASSIA.MC_METHODGF(0, 0, this.mcAA.MC_FIELDVA, this.mcAA.MC_FIELDWA);
      GL11.glScalef(1.0F / super.y, 1.0F / super.y, 1.0F / super.y);
      GL11.glTranslatef(0.0F, this.mcAA.MC_FIELDWA - this.framebufferAdapter.length, 0.0F);
      GL11.glScalef(x, x, x);
    }

    GL14.glBlendFuncSeparate(770, 771, 1, 771);
    MC_CLASSIA.MC_METHOD6E();
    if (itemStack != null) {
      this.mcAA.MC_METHODZD().MC_FIELD4C = -150.0F;
      MC_CLASSGC.MC_METHODYD();

      try {
        this.mcAA.MC_METHODZD().MC_METHODaD(itemStack, 0, 0);
      } catch (Throwable exception) {
        super.delay++;
        if (super.delay < 16) {
          ClientLog.applyThrowable(exception);
        }
      }

      MC_CLASSGC.MC_METHODbD();
      MC_CLASSIA.MC_METHODaF();
      this.mcAA.MC_METHODZD().MC_FIELD4C = 0.0F;
    } else {
      if (this.length == -1) {
        this.length = MinecraftGameBridge.getInt7();
      }

      int intValue4 = this.getInt(intValue.intValue());
      MC_CLASSIA.MC_METHODaA(this.length);
      MC_CLASSIA.MC_METHODRF();
      float product = intValue4 % 8 * 18;
      float sum = 198 + intValue4 / 8 * 18;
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
      MC_CLASSIA.MC_METHODaA(0);
    }
  }

  private static boolean supportsMcaA(MC_CLASSaA itemStack) {
    return (itemStack.MC_METHODvA() == MC_CLASSYC.MC_FIELDUJ
        && itemStack.MC_METHODXD() == 3
        && itemStack.MC_METHODqM());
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

  private AtlasDrawQuadAdapter getAtlasDrawQuadAdapt(MC_CLASSaA itemStack) {
    return this.createAtlasDrawQuadAdapt(itemStack, null);
  }

  private AtlasDrawQuadAdapter createAtlasDrawQuadAdapt(
      MC_CLASSaA itemStack, AtlasDrawQuadAdapter atlasDrawQuadAdapter) {
    this.render(itemStack, null);
    Object atlasDrawQuadAdapt;
    if (atlasDrawQuadAdapter == null) {
      if (supportsMcaA(itemStack)) {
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

  public boolean containsMcaA(MC_CLASSaA itemStack) {
    int objectIndex = this.ticks / offset;
    int capacity2 = capacity;
    objectIndex %= capacity2;
    if (this.createAtlasDrawQuadAdapt(itemStack, objectIndex) != null) {
      return false;
    } else {
      MC_CLASSrC itemArmor;
      MC_CLASSbA item;
      if ((item = itemStack.MC_METHODvA()) instanceof MC_CLASSrC
          && (itemArmor = (MC_CLASSrC) item).MC_METHODRH() == MC_CLASSQD.MC_FIELD4F) {
        itemStack = itemStack.MC_METHODSH();
        itemArmor.MC_METHODiK(itemStack, -1);
      }

      MC_CLASS4B iBakedModel = (MC_CLASS4B) this.getObject(itemStack);
      if (itemStack.MC_METHODwD()) {
        VarIntCodecEntryAdapter varIntCodecEntry22 =
            (VarIntCodecEntryAdapter) super.varIntCodecEntry2;
        if (iBakedModel.MC_METHODIE()) {
          if (item == MC_CLASSYC.MC_FIELDMD) {
            int metadata = itemStack.MC_METHODXD();
            AtlasDrawQuadAdapter atlasDrawQuadAdapt = this.getAtlasDrawQuadAdapt(itemStack);
            objectIndex = metadata;
            AtlasDrawQuadAdapter[] atlasDrawQuadAdapters;
            if ((atlasDrawQuadAdapters =
                    (AtlasDrawQuadAdapter[]) varIntCodecEntry22.objects[objectIndex])
                == null) {
              atlasDrawQuadAdapters = new AtlasDrawQuadAdapter[capacity];
              varIntCodecEntry22.objects[objectIndex] = atlasDrawQuadAdapters;
            }

            atlasDrawQuadAdapters[objectIndex] = atlasDrawQuadAdapt;
          } else if (item == MC_CLASSYC.MC_FIELDND) {
            int metadata2 = itemStack.MC_METHODXD();
            AtlasDrawQuadAdapter atlasDrawQuadAdapt2 = this.getAtlasDrawQuadAdapt(itemStack);
            objectIndex = metadata2;
            AtlasDrawQuadAdapter[] atlasDrawQuadAdapters2;
            if ((atlasDrawQuadAdapters2 =
                    (AtlasDrawQuadAdapter[]) varIntCodecEntry22.objects2[objectIndex])
                == null) {
              atlasDrawQuadAdapters2 = new AtlasDrawQuadAdapter[capacity];
              varIntCodecEntry22.objects2[objectIndex] = atlasDrawQuadAdapters2;
            }

            atlasDrawQuadAdapters2[objectIndex] = atlasDrawQuadAdapt2;
          } else if (supportsMcaA(itemStack)) {
            Object object = MinecraftGameBridge.getObject17(itemStack);
            AtlasDrawQuadHandler atlasDrawQuadHandler =
                (AtlasDrawQuadHandler) this.getAtlasDrawQuadAdapt(itemStack);
            varIntCodecEntry22.matchesObject(object, atlasDrawQuadHandler);
            AtlasQuadSupplierEntry atlasQuadSupplierEntry;
            (atlasQuadSupplierEntry = new AtlasQuadSupplierEntry()).object2 =
                itemStack.MC_METHODSH();
            atlasQuadSupplierEntry.object = object;
            atlasQuadSupplierEntry.atlasDrawQuadHandler = atlasDrawQuadHandler;
            atlasQuadSupplierEntry.handle = atlasQuadSupplierEntry.address;
            super.fastArrayList.matchesObject(atlasQuadSupplierEntry);
          } else {
            varIntCodecEntry22.matchesObject(
                iBakedModel, objectIndex, this.getAtlasDrawQuadAdapt(itemStack));
          }
        } else if (item instanceof MC_CLASSrC || item instanceof MC_CLASSuD) {
          varIntCodecEntry22.matchesObject(
              iBakedModel, objectIndex, this.getAtlasDrawQuadAdapt(itemStack));
        } else if (this.matchesObject(itemStack)) {
          capacity2 = this.getInt(itemStack);
          varIntCodecEntry22.supportsInt(
              capacity2, objectIndex, this.getAtlasDrawQuadAdapt(itemStack));
        } else if (item == MC_CLASSYC.MC_FIELDSI) {
          varIntCodecEntry22.matchesObject(
              item, objectIndex, this.getAtlasDrawQuadAdapt(itemStack));
        } else if (item == MC_CLASSYC.MC_FIELDOD) {
          capacity2 = this.getInt(itemStack);
          varIntCodecEntry22.matchesInt(
              capacity2, objectIndex, this.getAtlasDrawQuadAdapt(itemStack));
        } else if (item == this.readObject()) {
          capacity2 = this.getInt(itemStack);
          varIntCodecEntry22.containsInt(
              capacity2, objectIndex, this.getAtlasDrawQuadAdapt(itemStack));
        } else if (item == this.buildObject()) {
          capacity2 = this.getInt(itemStack);
          varIntCodecEntry22.checkInt(
              capacity2, objectIndex, this.getAtlasDrawQuadAdapt(itemStack));
        } else if (supportsMcaA(itemStack)) {
          varIntCodecEntry22.matchesObject(
              MinecraftGameBridge.getObject17(itemStack), this.getAtlasDrawQuadAdapt(itemStack));
        } else {
          varIntCodecEntry22.matchesObject(
              iBakedModel, objectIndex, this.getAtlasDrawQuadAdapt(itemStack));
        }

        return true;
      } else {
        VarIntCodecEntryAdapter varIntCodecEntry3 =
            (VarIntCodecEntryAdapter) super.varIntCodecEntry;
        if (iBakedModel.MC_METHODIE()) {
          if (item == MC_CLASSYC.MC_FIELDMD) {
            int metadata3 = itemStack.MC_METHODXD();
            AtlasDrawQuadAdapter atlasDrawQuadAdapt3 = this.getAtlasDrawQuadAdapt(itemStack);
            objectIndex = metadata3;
            varIntCodecEntry3.objects[objectIndex] = atlasDrawQuadAdapt3;
          } else if (item == MC_CLASSYC.MC_FIELDND) {
            int metadata4 = itemStack.MC_METHODXD();
            AtlasDrawQuadAdapter atlasDrawQuadAdapt4 = this.getAtlasDrawQuadAdapt(itemStack);
            objectIndex = metadata4;
            varIntCodecEntry3.objects2[objectIndex] = atlasDrawQuadAdapt4;
          } else if (supportsMcaA(itemStack)) {
            Object object2 = MinecraftGameBridge.getObject17(itemStack);
            AtlasDrawQuadHandler atlasDrawQuadHandler2 =
                (AtlasDrawQuadHandler) this.getAtlasDrawQuadAdapt(itemStack);
            varIntCodecEntry3.matchesObject(object2, atlasDrawQuadHandler2);
            AtlasQuadSupplierEntry atlasQuadSupplierEntry2;
            (atlasQuadSupplierEntry2 = new AtlasQuadSupplierEntry()).object2 =
                itemStack.MC_METHODSH();
            atlasQuadSupplierEntry2.object = object2;
            atlasQuadSupplierEntry2.atlasDrawQuadHandler = atlasDrawQuadHandler2;
            atlasQuadSupplierEntry2.handle = atlasQuadSupplierEntry2.address;
            super.fastArrayList.matchesObject(atlasQuadSupplierEntry2);
          } else {
            varIntCodecEntry3.matchesObject(iBakedModel, this.getAtlasDrawQuadAdapt(itemStack));
          }
        } else if (item instanceof MC_CLASSrC || item instanceof MC_CLASSuD) {
          varIntCodecEntry3.matchesObject(iBakedModel, this.getAtlasDrawQuadAdapt(itemStack));
        } else if (this.matchesObject(itemStack)) {
          capacity2 = this.getInt(itemStack);
          varIntCodecEntry3.supportsInt(capacity2, this.getAtlasDrawQuadAdapt(itemStack));
        } else if (item == MC_CLASSYC.MC_FIELDSI) {
          varIntCodecEntry3.matchesObject(item, this.getAtlasDrawQuadAdapt(itemStack));
        } else if (item == MC_CLASSYC.MC_FIELDOD) {
          capacity2 = this.getInt(itemStack);
          varIntCodecEntry3.matchesInt(capacity2, this.getAtlasDrawQuadAdapt(itemStack));
        } else if (item == this.readObject()) {
          capacity2 = this.getInt(itemStack);
          varIntCodecEntry3.containsInt(capacity2, this.getAtlasDrawQuadAdapt(itemStack));
        } else if (item == this.buildObject()) {
          capacity2 = this.getInt(itemStack);
          varIntCodecEntry3.checkInt(capacity2, this.getAtlasDrawQuadAdapt(itemStack));
        } else if (supportsMcaA(itemStack)) {
          varIntCodecEntry3.matchesObject(
              MinecraftGameBridge.getObject17(itemStack), this.getAtlasDrawQuadAdapt(itemStack));
        } else {
          varIntCodecEntry3.matchesObject(iBakedModel, this.getAtlasDrawQuadAdapt(itemStack));
        }

        return true;
      }
    }
  }

  public AtlasDrawQuadAdapter findAtlasDrawQuadAdapt(Integer intValue) {
    return (AtlasDrawQuadAdapter) super.hashMap.get(intValue);
  }

  public abstract AtlasDrawQuadAdapter getAtlasDrawQuadAdapt(Object value);

  public AtlasDrawQuadAdapter createAtlasDrawQuadAdapt(MC_CLASSaA itemStack, int objectIndex) {
    MC_CLASS4B iBakedModel = (MC_CLASS4B) this.getObject(itemStack);
    if (itemStack.MC_METHODwD()) {
      VarIntCodecEntryAdapter varIntCodecEntry22 =
          (VarIntCodecEntryAdapter) super.varIntCodecEntry2;
      MC_CLASSbA item = itemStack.MC_METHODvA();
      AtlasDrawQuadAdapter atlasDrawQuadAdapt;
      if (iBakedModel.MC_METHODIE()) {
        if (item == MC_CLASSYC.MC_FIELDMD) {
          atlasDrawQuadAdapt =
              varIntCodecEntry22.getAtlasDrawQuadAdapt(itemStack.MC_METHODXD(), objectIndex);
        } else if (item == MC_CLASSYC.MC_FIELDND) {
          atlasDrawQuadAdapt =
              varIntCodecEntry22.buildAtlasDrawQuadAdapt(itemStack.MC_METHODXD(), objectIndex);
        } else if (supportsMcaA(itemStack)) {
          atlasDrawQuadAdapt =
              varIntCodecEntry22.getAtlasDrawQuadAdapt(MinecraftGameBridge.getObject17(itemStack));
        } else {
          atlasDrawQuadAdapt =
              varIntCodecEntry22.createAtlasDrawQuadAdapt(iBakedModel, objectIndex);
        }
      } else {
        if (item instanceof MC_CLASSrC || item instanceof MC_CLASSuD) {
          return varIntCodecEntry22.createAtlasDrawQuadAdapt(iBakedModel, objectIndex);
        }

        if (this.matchesObject(itemStack)) {
          int intValue = this.getInt(itemStack);
          return varIntCodecEntry22.computeAtlasDrawQuadAdapt(intValue, objectIndex);
        }

        if (item == MC_CLASSYC.MC_FIELDSI) {
          return varIntCodecEntry22.createAtlasDrawQuadAdapt(item, objectIndex);
        }

        if (item == MC_CLASSYC.MC_FIELDOD) {
          int intValue2 = this.getInt(itemStack);
          return varIntCodecEntry22.createAtlasDrawQuadAdapt(intValue2, objectIndex);
        }

        if (item == this.readObject()) {
          int intValue3 = this.getInt(itemStack);
          return varIntCodecEntry22.findAtlasDrawQuadAdapt(intValue3, objectIndex);
        }

        if (item == this.buildObject()) {
          int intValue4 = this.getInt(itemStack);
          return varIntCodecEntry22.readAtlasDrawQuadAdapt(intValue4, objectIndex);
        }

        if (supportsMcaA(itemStack)) {
          return varIntCodecEntry22.getAtlasDrawQuadAdapt(
              MinecraftGameBridge.getObject17(itemStack));
        }

        atlasDrawQuadAdapt = varIntCodecEntry22.createAtlasDrawQuadAdapt(iBakedModel, objectIndex);
      }

      return atlasDrawQuadAdapt;
    } else {
      VarIntCodecEntryAdapter varIntCodecEntry3 = (VarIntCodecEntryAdapter) super.varIntCodecEntry;
      MC_CLASSbA item2 = itemStack.MC_METHODvA();
      AtlasDrawQuadAdapter atlasDrawQuadAdapt2;
      if (iBakedModel.MC_METHODIE()) {
        if (item2 == MC_CLASSYC.MC_FIELDMD) {
          objectIndex = itemStack.MC_METHODXD();
          atlasDrawQuadAdapt2 = (AtlasDrawQuadAdapter) varIntCodecEntry3.objects[objectIndex];
        } else if (item2 == MC_CLASSYC.MC_FIELDND) {
          objectIndex = itemStack.MC_METHODXD();
          atlasDrawQuadAdapt2 = (AtlasDrawQuadAdapter) varIntCodecEntry3.objects2[objectIndex];
        } else if (supportsMcaA(itemStack)) {
          atlasDrawQuadAdapt2 =
              varIntCodecEntry3.getAtlasDrawQuadAdapt(MinecraftGameBridge.getObject17(itemStack));
        } else {
          atlasDrawQuadAdapt2 = varIntCodecEntry3.getAtlasDrawQuadAdapt(iBakedModel);
        }
      } else {
        if (item2 instanceof MC_CLASSrC || item2 instanceof MC_CLASSuD) {
          return varIntCodecEntry3.getAtlasDrawQuadAdapt(iBakedModel);
        }

        if (this.matchesObject(itemStack)) {
          int intValue5 = this.getInt(itemStack);
          return varIntCodecEntry3.getAtlasDrawQuadAdapt(intValue5);
        }

        if (item2 == MC_CLASSYC.MC_FIELDSI) {
          return varIntCodecEntry3.getAtlasDrawQuadAdapt(item2);
        }

        if (item2 == MC_CLASSYC.MC_FIELDOD) {
          int intValue6 = this.getInt(itemStack);
          return (AtlasDrawQuadAdapter) varIntCodecEntry3.getObject(intValue6);
        }

        if (item2 == this.readObject()) {
          int intValue7 = this.getInt(itemStack);
          return varIntCodecEntry3.findAtlasDrawQuadAdapt(intValue7);
        }

        if (item2 == this.buildObject()) {
          int intValue8 = this.getInt(itemStack);
          return varIntCodecEntry3.fromInt(intValue8);
        }

        if (supportsMcaA(itemStack)) {
          return varIntCodecEntry3.getAtlasDrawQuadAdapt(
              MinecraftGameBridge.getObject17(itemStack));
        }

        atlasDrawQuadAdapt2 = varIntCodecEntry3.getAtlasDrawQuadAdapt(iBakedModel);
      }

      return atlasDrawQuadAdapt2;
    }
  }

  public abstract Object getObject(Object value);

  public abstract Object getObject();

  public abstract boolean matchesObject(Object value);

  public abstract Object readObject();

  public abstract Object buildObject();

  public abstract int getInt(Object value);

  public static int getInt(MC_CLASSAA minecraft) {
    int displayWidth = minecraft.MC_FIELDVA;
    int displayHeight = minecraft.MC_FIELDWA;
    int total = 1;
    boolean unicode = minecraft.MC_METHODTA();
    int guiScale;
    if ((guiScale = minecraft.MC_FIELDAA.MC_FIELDXA) == 0) {
      guiScale = 1000;
    }

    while (total < guiScale
        && displayWidth / (total + 1) >= 320
        && displayHeight / (total + 1) >= 240) {
      total++;
    }

    if (unicode && total % 2 != 0 && total != 1) {
      total += -1;
    }

    return total;
  }

  @Override
  public void execute() {
    if (super.guiFontResourceCoordinator != null) {
      super.guiFontResourceCoordinator.setObject(this);
    }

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
    this.length = -1;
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
    net.minecraft.obf.MC_CLASSaA itemStack = (net.minecraft.obf.MC_CLASSaA) itemStack2;
    if (itemStack != null) {
      if (super.moduleManager.minecraftBridge.minecraftGameBridge != null) {
        if (super.moduleManager.minecraftBridge.minecraftGameBridge.matchesObject8(itemStack)) {
          return;
        }
      } else if (MC_CLASSbA.MC_METHOD2F(itemStack.MC_METHODvA()) == 0) {
        return;
      }
      int intValue = 0;
      if (itemStack.MC_METHODvA() != null) {
        boolean flag;
        if (flag = itemStack.MC_METHODwD()) {
          intValue = this.ticks / offset;
          int capacity2 = capacity;
          intValue %= capacity2;
        }

        AtlasDrawQuadAdapter atlasDrawQuadAdapt =
            this.createAtlasDrawQuadAdapt(itemStack, intValue);
        if (flag) {
          if (atlasDrawQuadAdapt == null) {
            this.setMcaA(itemStack);
            atlasDrawQuadAdapt = this.createAtlasDrawQuadAdapt(itemStack, -1);
          } else if (atlasDrawQuadAdapt.isValid()) {
            atlasDrawQuadAdapt = this.createAtlasDrawQuadAdapt(itemStack, -1);
          }

          if (atlasDrawQuadAdapt == null) {
            return;
          }
        } else if (atlasDrawQuadAdapt == null) {
          this.setMcaA(itemStack);
          return;
        }

        atlasDrawQuadAdapt.flags = 0;
        int color = -1;
        MC_CLASSrC item;
        if (itemStack.MC_METHODvA() instanceof MC_CLASSrC
            && (item = (MC_CLASSrC) itemStack.MC_METHODvA()).MC_METHODRH()
                == MC_CLASSQD.MC_FIELD4F) {
          int intValue2 = (color = item.MC_METHODkK(itemStack)) >> 16 & 0xFF;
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
  }
}
