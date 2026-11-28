package com.doomsdayclient.gui.render;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.gui.atlas.AtlasDrawQuadAdapter;
import com.doomsdayclient.gui.atlas.AtlasDrawQuadHandler;
import com.doomsdayclient.gui.atlas.AtlasQuadSupplierEntry;
import com.doomsdayclient.gui.atlas.GlyphAtlas;
import com.doomsdayclient.jvm.FontResource;
import com.doomsdayclient.jvm.FontResource1_21_6;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.block.BlockPosAccess;
import com.doomsdayclient.mc.entity.MinecraftGameBridge;
import com.doomsdayclient.mc.physics.Vec3dAccess;
import com.doomsdayclient.mc.registry.Registry1_21_6;
import com.doomsdayclient.mc.registry.RegistryAccessor;
import com.doomsdayclient.mc.render.FramebufferAdapter;
import com.doomsdayclient.mc.render.ModernFramebufferTarget;
import com.doomsdayclient.module.helper.ClientSessionStateAdapter;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.render.RenderBackend;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.render.TesselatorHelper;
import com.doomsdayclient.render.pipeline.DrawContextHelper;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.io.NativeByteBufferHelper;
import com.doomsdayclient.util.io.VarIntCodecEntry;
import com.doomsdayclient.util.io.VarIntCodecEntry1_21_6;
import com.doomsdayclient.util.math.MathHelper;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map.Entry;
import net.minecraft.obf.MC_CLASS.A;
import net.minecraft.obf.MC_CLASS6B;
import net.minecraft.obf.MC_CLASS6C;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSAJ;
import net.minecraft.obf.MC_CLASSJB;
import net.minecraft.obf.MC_CLASSKF;
import net.minecraft.obf.MC_CLASSRD;
import net.minecraft.obf.MC_CLASSTF;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASSbB;
import net.minecraft.obf.MC_CLASSbG;
import net.minecraft.obf.MC_CLASSfF;
import net.minecraft.obf.MC_CLASSlB;
import net.minecraft.obf.MC_CLASSyG;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.lwjgl.opengl.GL11;

public class UiItemRenderer1_21_6 extends UiItemRenderer implements VarIntCodecEntry1_21_6 {
  public ModernFramebufferTarget modernFramebufferTarget;
  public int length = -1;
  public final IdentityHashMap identityHashMap = new IdentityHashMap();
  public final IdentityHashMap identityHashMap2 = new IdentityHashMap();
  public FastArrayList fastArrayList2 = new FastArrayList();
  public final MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();
  public long handle;
  public boolean active;
  public boolean visible;
  public int ticks;
  public MC_CLASSbB mcbB;
  public Matrix4f[] matrix4fs = new Matrix4f[8];
  public int color;
  public Matrix4f matrix4f;
  public Vector3f vector3f;
  public Vector3f vector3f2;
  public Object object;
  public long timestamp;

  public void setMc_A(MC_CLASS_A mc_A) {
    synchronized (this.identityHashMap) {
      this.identityHashMap.put(mc_A, mc_A);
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

  public UiItemRenderer1_21_6(Object glyphAtlas2) {
    super((GlyphAtlas) glyphAtlas2);

    for (int matrix4fIndex = 0; matrix4fIndex < this.matrix4fs.length; matrix4fIndex++) {
      this.matrix4fs[matrix4fIndex] = new Matrix4f();
    }

    this.matrix4f = new Matrix4f();
    this.vector3f = new Vector3f(-22.7F, 15.0F, 1.0F);
    this.vector3f2 = new Vector3f(0.0F, 0.0F, 0.0F);
    this.object = new Object[4];
  }

  public boolean matchesMc_A(MC_CLASS_A itemStack) {
    if (!this.supportsMc_A(itemStack)) {
      return false;
    } else {
      if (this.fastArrayList2 != null) {
        this.fastArrayList2.matchesObject(itemStack.MC_METHODED());
      }

      return true;
    }
  }

  public boolean matchesInteger(Integer intValue) {
    return this.supportsInteger(intValue);
  }

  @Override
  public void tick() {
    long handle2 = DoomsDay.getLong();
    this.ticks = (int) ((handle2 - super.address) / 50L);
    if (this.visible) {
      if (Vec3dAccess.getObject10() == null || !(Vec3dAccess.getObject10() instanceof MC_CLASSAJ)) {
        this.visible = false;
        this.execute();
      }
    } else if (Vec3dAccess.getObject10() != null
        && Vec3dAccess.getObject10() instanceof MC_CLASSAJ) {
      this.visible = true;
    } else {
      this.reset2();
      this.refresh();

      try {
        this.onUpdate();
        MC_CLASS6B window = this.mcAA.MC_METHODhB();
        super.y = (float) window.MC_METHODqG() / window.MC_METHODtJ();
        byte byteValue = 0;
        if (!this.active && this.mcAA.MC_FIELDWA != null && this.mcAA.MC_FIELDWA.MC_FIELDZC > 30) {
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
              MC_CLASS_A key = (MC_CLASS_A) ((Entry) iterator.next()).getKey();
              iterator.remove();
              if (!key.MC_METHODHC() && this.matchesMc_A(key)) {
                index++;
              }
            }
          }
        }

        synchronized (this.identityHashMap2) {
          if (this.identityHashMap2.size() > 0) {
            if (this.length == -1) {
              this.length = MinecraftGameBridge.getInt7();
            }

            if (this.length > 0) {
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
        }

        if (handle2 - this.handle > 50L) {
          for (int index2 = super.fastArrayList.getIndex() - 1;
              index2 >= 0 && isValid();
              index2 += -1) {
            AtlasQuadSupplierEntry atlasQuadSupplierEntry;
            AtlasDrawQuadHandler atlasDrawQuadHandler;
            if ((atlasDrawQuadHandler =
                    (atlasQuadSupplierEntry =
                            (AtlasQuadSupplierEntry) super.fastArrayList.getObject(index2))
                        .atlasDrawQuadHandler)
                .isEnabled()) {
              super.fastArrayList.findObject(index2);
            } else if (handle2 - atlasQuadSupplierEntry.address > 8000L) {
              this.createAtlasDrawQuadAdapt(
                  (MC_CLASS_A) atlasQuadSupplierEntry.object2, atlasDrawQuadHandler);
              index++;
              byteValue = 1;
              super.fastArrayList.findObject(index2);
            } else if (handle2 - atlasQuadSupplierEntry.handle > 1000L) {
              this.createAtlasDrawQuadAdapt(
                  (MC_CLASS_A) atlasQuadSupplierEntry.object2, atlasDrawQuadHandler);
              index++;
              atlasQuadSupplierEntry.handle = handle2;
              byteValue = 1;
            }
          }

          this.handle = handle2;
        }

        if (byteValue != 0) {
          FramebufferAdapter.onBoolean(true);
          if (ClientState.dirty) {
            MC_CLASSbG.MC_METHODmS(0, 0, window.MC_METHODqG(), window.MC_METHODrG());
          }
        }
      } catch (Throwable exception) {
        ClientLog.applyThrowable(exception);
      }

      this.clearState();
    }
  }

  public void update() {
    if (this.fastArrayList2 != null) {
      if (this.modernFramebufferTarget != null) {
        if (this.modernFramebufferTarget != framebufferTarget) {
          this.modernFramebufferTarget.update();
        }

        this.modernFramebufferTarget = null;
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
      if (!RenderBackend.isValid()) {
        for (int index2 = 0; index2 < this.fastArrayList2.getIndex(); index2++) {
          MC_CLASS_A itemStack = (MC_CLASS_A) this.fastArrayList2.getObject(index2);
          this.setMc_A(itemStack);
        }
      }
    }
  }

  public Object getObject() {
    return this.mcbB.MC_METHODoO();
  }

  public void setObject(Object object2) {
    this.mcbB.MC_METHODsS((MC_CLASS_A) object2, 0, 0);
    MinecraftGameBridge.setObject5(this.mcbB);
  }

  public void applyInt(int intValue) {
    MC_CLASSlB textureAtlasSprite;
    if ((textureAtlasSprite = (MC_CLASSlB) RegistryAccessor.parseObject(intValue)) != null) {
      this.mcbB.MC_METHOD7S(
          MC_CLASSfF.MC_FIELDQE, textureAtlasSprite.MC_METHOD5S().MC_METHOD6S(), 0, 0, 18, 18);
      MinecraftGameBridge.setObject5(this.mcbB);
    }
  }

  public void applyObject(Object value, Integer intValue, float floatValue) {}

  public void refresh() {
    this.matrix4fs[this.color++].set((Matrix4fc) Vec3dAccess.getObject18());
    MinecraftGameBridge.initialize2();
  }

  public void clearState() {
    ((Matrix4f) Vec3dAccess.getObject18()).set(this.matrix4fs[--this.color]);
    MinecraftGameBridge.initialize3();
  }

  public void onUpdate() {
    ((Matrix4f) Vec3dAccess.getObject18()).identity();
    ((Matrix4f) Vec3dAccess.getObject18()).translate(0.0F, 0.0F, -2000.0F);
    MinecraftGameBridge.initialize4();
  }

  public void applyFloat(float floatValue, float floatValue2) {
    ((Matrix4f) Vec3dAccess.getObject18()).translate(floatValue, floatValue2, 0.0F);
    MinecraftGameBridge.initialize4();
  }

  public void applyFloat(float floatValue, float floatValue2, float floatValue3) {
    ((Matrix4f) Vec3dAccess.getObject18()).scale(floatValue, floatValue2, floatValue3);
    MinecraftGameBridge.initialize4();
  }

  public static int getInt(int intValue) {
    return intValue & -16711936 | intValue >> 16 & 0xFF | (intValue & 0xFF) << 16;
  }

  public void render(MC_CLASS_A itemStack, Integer intValue) {
    float x;
    int intValue2 = (int) MathHelper.getDouble5(x = this.getX());
    if (this.mcbB == null) {
      this.mcbB = (MC_CLASSbB) MinecraftGameBridge.getObject7();
    }

    if (RenderBackend.isValid()) {
      float floatValue = intValue2;
      this.applyObject(itemStack, intValue, floatValue);
    } else {
      if (this.modernFramebufferTarget == null) {
        this.modernFramebufferTarget =
            (ModernFramebufferTarget) FramebufferAdapter.getFramebufferTarget(true);
        if (this.modernFramebufferTarget == null) {
          return;
        }

        ModernFramebufferTarget modernFramebufferTarget2 = this.modernFramebufferTarget;
        int intValue3 = (int) MathHelper.getDouble4(16.0F * x * 1.5F);
        int intValue4 = (int) MathHelper.getDouble4(16.0F * x * 1.5F);
        boolean flag = WindowsEnvironmentKeys.canRun();
        modernFramebufferTarget2.applyInt(intValue3, intValue4, true, flag, false);
        super.byteBuffer =
            NativeByteBufferHelper.getByteBuffer(
                this.modernFramebufferTarget.getSize() * this.modernFramebufferTarget.getLength()
                    << 2);
        super.count = this.modernFramebufferTarget.getSize();
        super.size = this.modernFramebufferTarget.getLength();
        super.intBuffer = super.byteBuffer.asIntBuffer();
        this.modernFramebufferTarget.applyFloat(0.25F, 0.25F, 0.25F, 0.0F);
      }

      this.modernFramebufferTarget.tick();
      MinecraftGameBridge.setObject6(this.mcbB);
      MC_CLASS6B window = this.mcAA.MC_METHODhB();
      if (!this.modernFramebufferTarget.isActive()) {
        int width = window.MC_METHODqG();
        int height = window.MC_METHODrG();
        int guiScale = window.MC_METHODES();
        window.MC_METHODpS(this.modernFramebufferTarget.getSize());
        window.MC_METHODqS(this.modernFramebufferTarget.getLength());
        window.MC_METHODFS(intValue2);
        BlockPosAccess.updateInt(
            this.modernFramebufferTarget.getSize(),
            this.modernFramebufferTarget.getLength(),
            intValue2);
        DrawContextHelper.updateObject(this.vector3f, this.vector3f2);
        DrawContextHelper.initialize9();
        MC_CLASSbG.MC_METHODoS();
        this.applyObject(this.modernFramebufferTarget, this.object);
        MC_CLASSJB renderTarget = (MC_CLASSJB) Vec3dAccess.getObject12();

        try {
          if (itemStack != null) {
            ((Matrix4f) Vec3dAccess.getObject18()).identity();

            try {
              this.setObject(itemStack);
            } catch (Throwable exception) {
              super.delay++;
              if (super.delay < 16) {
                ClientLog.applyThrowable(exception);
              }
            }
          } else if (intValue != null) {
            ((Matrix4f) Vec3dAccess.getObject18()).identity();

            try {
              this.applyInt(intValue);
            } catch (Throwable exception2) {
              super.delay++;
              if (super.delay < 16) {
                ClientLog.applyThrowable(exception2);
              }
            }
          }
        } finally {
          this.applyObject(this.object);
          this.mcAA.MC_METHODhB().MC_METHODpS(width);
          this.mcAA.MC_METHODhB().MC_METHODqS(height);
          this.mcAA.MC_METHODhB().MC_METHODFS(guiScale);
          BlockPosAccess.updateInt(width, height, guiScale);
          float quotient =
              (float) this.mcAA.MC_METHODhB().MC_METHODqG() / this.mcAA.MC_METHODhB().MC_METHODES();
          float quotient2 =
              (float) this.mcAA.MC_METHODhB().MC_METHODrG() / this.mcAA.MC_METHODhB().MC_METHODES();
          float floatValue2 = 11000.0F;
          float floatValue3 = 1000.0F;
          MC_CLASSKF.MC_METHODsM(
              (MC_CLASSTF)
                  DrawContextHelper.computeObject(
                      quotient, quotient2, floatValue3, floatValue2, true),
              MC_CLASSyG.MC_FIELDIK);
        }
      }

      MinecraftGameBridge.setObject7(this.mcbB);

      try {
        if (this.modernFramebufferTarget.getInt() >= 0) {
          if (enabled) {
            MC_CLASSbG.MC_METHODwM(36008, this.modernFramebufferTarget.getInt());
            GL11.glPixelStorei(3333, 4);
            GL11.glPixelStorei(3330, 0);
            GL11.glPixelStorei(3332, 0);
            GL11.glPixelStorei(3331, 0);
            GL11.glReadPixels(
                0,
                0,
                this.modernFramebufferTarget.getSize(),
                this.modernFramebufferTarget.getLength(),
                6408,
                5121,
                super.intBuffer);
            MC_CLASSbG.MC_METHODwM(36160, 0);
            return;
          }

          DoomsDay.buildLong();
          GL11.glPixelStorei(3333, 4);
          GL11.glPixelStorei(3330, 0);
          GL11.glPixelStorei(3332, 0);
          GL11.glPixelStorei(3331, 0);
          TesselatorHelper.setInt(this.modernFramebufferTarget.getCapacity());
          TesselatorHelper.applyInt(3553, 0, 6408, 5121, super.byteBuffer);
          TesselatorHelper.setInt(0);
          return;
        }
      } catch (Throwable exception3) {
        ClientLog.applyThrowable(exception3);
      }
    }
  }

  @Override
  public void applyIntArray(
      int[] integers,
      AtlasDrawQuadAdapter atlasDrawQuadAdapter,
      AtlasDrawQuadAdapter atlasDrawQuadAdapter2,
      int intValue,
      int intValue2,
      int intValue3,
      float floatValue) {
    this.applyIntArray(integers, intValue, intValue2, floatValue, integers);
    super.applyIntArray(
        integers,
        atlasDrawQuadAdapter,
        atlasDrawQuadAdapter2,
        intValue,
        intValue2,
        intValue3,
        floatValue);
  }

  private void applyIntArray(
      int[] integers, int intValue, int intValue2, float floatValue, int[] integers2) {
    if (floatValue <= 0.0F) {
      throw new IllegalArgumentException("Scale must be positive");
    } else if (integers != null && integers2 != null) {
      int count2 = MathHelper.computeInt(1, MathHelper.getInt(intValue * floatValue));
      int count3 = MathHelper.computeInt(1, MathHelper.getInt(intValue2 * floatValue));
      int[] intValues = new int[intValue * intValue2];

      for (int index2 = 0; index2 < count3; index2++) {
        for (int index3 = 0; index3 < count2; index3++) {
          float quotient = index3 / floatValue;
          float quotient2 = index2 / floatValue;
          int intValue3 = (int) MathHelper.getDouble4(quotient);
          int intValue4 = (int) MathHelper.getDouble4(quotient2);
          int intValue5 = MathHelper.createInt(intValue3 + 1, intValue - 1);
          int intValue6 = MathHelper.createInt(intValue4 + 1, intValue2 - 1);
          quotient -= intValue3;
          quotient2 -= intValue4;
          int intValue7 = integers[intValue4 * intValue + intValue3];
          intValue4 = integers[intValue4 * intValue + intValue5];
          intValue3 = integers[intValue6 * intValue + intValue3];
          intValue5 = integers[intValue6 * intValue + intValue5];
          int intValue8 = this.findInt(intValue7);
          int intValue9 = this.findInt(intValue4);
          int intValue10 = this.findInt(intValue3);
          int intValue11 = this.findInt(intValue5);
          int intValue12 = intValue10;
          int intValue13 = intValue9;
          int intValue14 = intValue8;
          intValue6 =
              this.createInt(intValue14, intValue13, intValue12, intValue11, quotient, quotient2);
          intValue8 = this.fromInt(intValue7);
          intValue9 = this.fromInt(intValue4);
          intValue10 = this.fromInt(intValue3);
          int intValue15 = this.fromInt(intValue5);
          int intValue16 = intValue10;
          int intValue17 = intValue9;
          int intValue18 = intValue8;
          int intValue19 =
              this.createInt(intValue18, intValue17, intValue16, intValue15, quotient, quotient2);
          intValue8 = this.parseInt(intValue7);
          intValue9 = this.parseInt(intValue4);
          intValue10 = this.parseInt(intValue3);
          int intValue20 = this.parseInt(intValue5);
          int intValue21 = intValue10;
          int intValue22 = intValue9;
          int intValue23 = intValue8;
          int intValue24 =
              this.createInt(intValue23, intValue22, intValue21, intValue20, quotient, quotient2);
          intValue8 = this.createInt(intValue7);
          intValue9 = this.createInt(intValue4);
          intValue10 = this.createInt(intValue3);
          int intValue25 = this.createInt(intValue5);
          int intValue26 =
              this.createInt(intValue8, intValue9, intValue10, intValue25, quotient, quotient2);
          int intValue27 = intValue6 << 24 | intValue19 << 16 | intValue24 << 8 | intValue26;
          intValues[index2 * intValue + index3] = intValue27;
        }
      }

      int length2 = intValues.length;
      WindowsEnvironmentKeys.applyIntArray(intValues, 0, integers2, 0, length2);
    } else {
      throw new IllegalArgumentException("Input buffers cannot be null");
    }
  }

  private int findInt(int intValue) {
    return intValue >>> 24;
  }

  private int fromInt(int intValue) {
    return intValue >> 16 & 0xFF;
  }

  private int parseInt(int intValue) {
    return intValue >> 8 & 0xFF;
  }

  private int createInt(int intValue) {
    return intValue & 0xFF;
  }

  private int createInt(
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4,
      float floatValue,
      float floatValue2) {
    float sum = intValue + (intValue2 - intValue) * floatValue;
    float sum2 = intValue3 + (intValue4 - intValue3) * floatValue;
    float sum3 = sum + (sum2 - sum) * floatValue2;
    return MathHelper.createInt(255, MathHelper.computeInt(0, MathHelper.getInt(sum3)));
  }

  public boolean matchesObject(Object value, Integer intValue, Registry1_21_6 registry1_21_6) {
    return false;
  }

  private AtlasDrawQuadAdapter getAtlasDrawQuadAdapt(Integer intValue) {
    AtlasDrawQuadAdapter atlasDrawQuadAdapter = new AtlasDrawQuadAdapter();
    float x;
    int index2 = (int) MathHelper.getDouble5(x = this.getX());
    x /= index2;
    index2 = this.getLength();
    UiItemRendererAdapter1_21_6 uiItemRendererAdapter1_21_6;
    (uiItemRendererAdapter1_21_6 = new UiItemRendererAdapter1_21_6(null)).uiItemRenderer1_21_6 =
        this;
    uiItemRendererAdapter1_21_6.atlasDrawQuadAdapter = atlasDrawQuadAdapter;
    uiItemRendererAdapter1_21_6.atlasDrawQuadAdapter2 = null;
    uiItemRendererAdapter1_21_6.index = index2;
    uiItemRendererAdapter1_21_6.count = 0;
    uiItemRendererAdapter1_21_6.x = x;
    if (this.matchesObject(null, intValue, new FontResource1_21_6(uiItemRendererAdapter1_21_6))) {
      return atlasDrawQuadAdapter;
    } else {
      this.render(null, intValue);
      super.guiFontResourceCoordinator.setFontResourceTask(
          new FontResource(
              this,
              this.getIntArray(),
              atlasDrawQuadAdapter,
              null,
              super.count,
              super.size,
              this.getLength(),
              0,
              x));
      return atlasDrawQuadAdapter;
    }
  }

  private AtlasDrawQuadAdapter getAtlasDrawQuadAdapt(MC_CLASS_A itemStack) {
    return this.createAtlasDrawQuadAdapt(itemStack, null);
  }

  private AtlasDrawQuadAdapter createAtlasDrawQuadAdapt(
      MC_CLASS_A itemStack, AtlasDrawQuadAdapter atlasDrawQuadAdapter2) {
    Object atlasDrawQuadAdapter;
    if (atlasDrawQuadAdapter2 == null) {
      if (itemStack.MC_METHODlB() == MC_CLASSRD.MC_FIELD_H) {
        atlasDrawQuadAdapter = new AtlasDrawQuadHandler();
      } else {
        atlasDrawQuadAdapter = new AtlasDrawQuadAdapter();
      }
    } else {
      atlasDrawQuadAdapter = atlasDrawQuadAdapter2;
    }

    ((AtlasDrawQuadAdapter) atlasDrawQuadAdapter).setActive(false);
    int count2 = 0;
    if (atlasDrawQuadAdapter2 != null) {
      count2 = (int) (DoomsDay.getLong() % 65536L);
    }

    float x;
    int intValue = (int) MathHelper.getDouble5(x = this.getX());
    x /= intValue;
    UiItemRendererAdapter1_21_6 uiItemRendererAdapter1_21_6;
    (uiItemRendererAdapter1_21_6 = new UiItemRendererAdapter1_21_6(null)).uiItemRenderer1_21_6 =
        this;
    uiItemRendererAdapter1_21_6.atlasDrawQuadAdapter = (AtlasDrawQuadAdapter) atlasDrawQuadAdapter;
    uiItemRendererAdapter1_21_6.atlasDrawQuadAdapter2 = atlasDrawQuadAdapter2;
    uiItemRendererAdapter1_21_6.index = this.getLength();
    uiItemRendererAdapter1_21_6.count = count2;
    uiItemRendererAdapter1_21_6.x = x;
    if (this.matchesObject(itemStack, null, new FontResource1_21_6(uiItemRendererAdapter1_21_6))) {
      return (AtlasDrawQuadAdapter) atlasDrawQuadAdapter;
    } else {
      this.render(itemStack, null);
      super.guiFontResourceCoordinator.setFontResourceTask(
          new FontResource(
              this,
              this.getIntArray(),
              (AtlasDrawQuadAdapter) atlasDrawQuadAdapter,
              atlasDrawQuadAdapter2,
              super.count,
              super.size,
              this.getLength(),
              count2,
              x));
      return (AtlasDrawQuadAdapter) atlasDrawQuadAdapter;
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
    if ((atlasDrawQuadAdapt = this.getAtlasDrawQuadAdapt(intValue)) == null) {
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
      float total,
      float total2,
      float floatValue,
      float floatValue2) {
    MC_CLASS_A itemStack = (MC_CLASS_A) itemStack2;
    if (!itemStack.MC_METHODHC()) {
      int intValue = 0;
      boolean flag;
      if (flag = itemStack.MC_METHODxA()) {
        int quotient = this.ticks / offset;
        int capacity2 = capacity;
        intValue = quotient % capacity2;
      }

      AtlasDrawQuadAdapter atlasDrawQuadAdapt = this.createAtlasDrawQuadAdapt(itemStack, intValue);
      if (flag) {
        if (atlasDrawQuadAdapt == null) {
          this.setMc_A(itemStack);
          atlasDrawQuadAdapt = this.createAtlasDrawQuadAdapt(itemStack, -1);
        } else if (atlasDrawQuadAdapt.isValid()) {
          atlasDrawQuadAdapt = this.createAtlasDrawQuadAdapt(itemStack, -1);
        }

        if (atlasDrawQuadAdapt == null) {
          return;
        }
      } else if (atlasDrawQuadAdapt == null) {
        this.setMc_A(itemStack);
        return;
      }

      int intValue2 = MinecraftGameBridge.getInt14(itemStack);
      atlasDrawQuadAdapt.flags = 0;
      float floatValue3 = 1.0F;
      float floatValue4 = 1.0F;
      if (floatValue > 0.0F && floatValue2 > 0.0F) {
        floatValue3 = floatValue / (16.0F * this.getX());
        floatValue4 = floatValue2 / (16.0F * this.getX());
      }

      total += atlasDrawQuadAdapt.port * floatValue3;
      total2 += atlasDrawQuadAdapt.code * floatValue4;
      floatValue = total + atlasDrawQuadAdapt.codePoint * floatValue3;
      floatValue2 = total2 + atlasDrawQuadAdapt.separator * floatValue4;
      float width = atlasDrawQuadAdapt.width;
      float z = atlasDrawQuadAdapt.z;
      float y2 = atlasDrawQuadAdapt.y;
      float x = atlasDrawQuadAdapt.x;
      renderHelper.writeFloat(total, total2, floatValue, floatValue2, x, y2, z, width, intValue2);
    }
  }

  public boolean supportsInteger(Integer intValue) {
    if (this.findAtlasDrawQuadAdapt(intValue) != null) {
      return false;
    } else {
      super.hashMap.put(intValue, this.getAtlasDrawQuadAdapt(intValue));
      return true;
    }
  }

  public boolean supportsMc_A(MC_CLASS_A itemStack) {
    int quotient = this.ticks / offset;
    int capacity2 = capacity;
    quotient %= capacity2;
    if (this.createAtlasDrawQuadAdapt(itemStack, quotient) != null) {
      return false;
    } else {
      MC_CLASS6C item = itemStack.MC_METHODlB();
      if (itemStack.MC_METHODxA()) {
        VarIntCodecEntry varIntCodecEntry22 = super.varIntCodecEntry2;
        if (MinecraftGameBridge.getInt14(itemStack) != -1) {
          MinecraftGameBridge.writeObject(itemStack = itemStack.MC_METHODED(), -1);
        }

        if (BlockPosAccess.matchesObject6(itemStack) || BlockPosAccess.matchesObject5(item)) {
          itemStack = (MC_CLASS_A) BlockPosAccess.getObject7(itemStack);
          Object value =
              BlockPosAccess.computeObject(
                  super.moduleManager.clientSessionStateAdapter, itemStack);
          varIntCodecEntry22.matchesObject(value, quotient, this.getAtlasDrawQuadAdapt(itemStack));
        } else if (item == MC_CLASSRD.MC_FIELDTE) {
          varIntCodecEntry22.matchesObject(item, quotient, this.getAtlasDrawQuadAdapt(itemStack));
        } else if (item != MC_CLASSRD.MC_FIELDnG
            && (super.moduleManager.minecraftBridge.minecraftGameBridge == null
                || !super.moduleManager.minecraftBridge.minecraftGameBridge.matchesObject15(
                    item))) {
          if (item == MC_CLASSRD.MC_FIELD2C) {
            int intValue = this.getInt(itemStack);
            varIntCodecEntry22.supportsInt(
                intValue, quotient, this.getAtlasDrawQuadAdapt(itemStack));
          } else if (item == MC_CLASSRD.MC_FIELDFK) {
            int intValue2 = this.getInt(itemStack);
            varIntCodecEntry22.containsInt(
                intValue2, quotient, this.getAtlasDrawQuadAdapt(itemStack));
          } else if (item == MC_CLASSRD.MC_FIELDrE) {
            int intValue3 = this.getInt(itemStack);
            varIntCodecEntry22.checkInt(intValue3, quotient, this.getAtlasDrawQuadAdapt(itemStack));
          } else if (item == MC_CLASSRD.MC_FIELD_H) {
            Object object2 = MinecraftGameBridge.getObject17(itemStack);
            AtlasDrawQuadHandler atlasDrawQuadHandler =
                (AtlasDrawQuadHandler) this.getAtlasDrawQuadAdapt(itemStack);
            varIntCodecEntry22.matchesObject(object2, atlasDrawQuadHandler);
            AtlasQuadSupplierEntry atlasQuadSupplierEntry;
            (atlasQuadSupplierEntry = new AtlasQuadSupplierEntry()).object2 =
                itemStack.MC_METHODED();
            atlasQuadSupplierEntry.object = object2;
            atlasQuadSupplierEntry.atlasDrawQuadHandler = atlasDrawQuadHandler;
            atlasQuadSupplierEntry.handle = atlasQuadSupplierEntry.address;
            super.fastArrayList.matchesObject(atlasQuadSupplierEntry);
          } else {
            Object value2 =
                BlockPosAccess.computeObject(
                    super.moduleManager.clientSessionStateAdapter, itemStack);
            varIntCodecEntry22.matchesObject(item, value2, quotient, this, itemStack);
          }
        } else {
          int intValue4 = this.getInt(itemStack);
          varIntCodecEntry22.matchesInt(intValue4, quotient, this.getAtlasDrawQuadAdapt(itemStack));
        }

        return true;
      } else {
        VarIntCodecEntry varIntCodecEntry3 = super.varIntCodecEntry;
        if (MinecraftGameBridge.getInt14(itemStack) != -1) {
          MinecraftGameBridge.writeObject(itemStack = itemStack.MC_METHODED(), -1);
        }

        if (BlockPosAccess.matchesObject6(itemStack) || BlockPosAccess.matchesObject5(item)) {
          itemStack = (MC_CLASS_A) BlockPosAccess.getObject7(itemStack);
          Object value3 =
              BlockPosAccess.computeObject(
                  super.moduleManager.clientSessionStateAdapter, itemStack);
          varIntCodecEntry3.matchesObject(value3, this.getAtlasDrawQuadAdapt(itemStack));
        } else if (item == MC_CLASSRD.MC_FIELDTE) {
          varIntCodecEntry3.matchesObject(item, this.getAtlasDrawQuadAdapt(itemStack));
        } else if (item != MC_CLASSRD.MC_FIELDnG
            && (super.moduleManager.minecraftBridge.minecraftGameBridge == null
                || !super.moduleManager.minecraftBridge.minecraftGameBridge.matchesObject15(
                    item))) {
          if (item == MC_CLASSRD.MC_FIELD2C) {
            int intValue5 = this.getInt(itemStack);
            varIntCodecEntry3.supportsInt(intValue5, this.getAtlasDrawQuadAdapt(itemStack));
          } else if (item == MC_CLASSRD.MC_FIELDFK) {
            int intValue6 = this.getInt(itemStack);
            varIntCodecEntry3.containsInt(intValue6, this.getAtlasDrawQuadAdapt(itemStack));
          } else if (item == MC_CLASSRD.MC_FIELDrE) {
            int intValue7 = this.getInt(itemStack);
            varIntCodecEntry3.checkInt(intValue7, this.getAtlasDrawQuadAdapt(itemStack));
          } else if (item == MC_CLASSRD.MC_FIELD_H) {
            Object object3 = MinecraftGameBridge.getObject17(itemStack);
            AtlasDrawQuadHandler atlasDrawQuadHandler2 =
                (AtlasDrawQuadHandler) this.getAtlasDrawQuadAdapt(itemStack);
            varIntCodecEntry3.matchesObject(object3, atlasDrawQuadHandler2);
            AtlasQuadSupplierEntry atlasQuadSupplierEntry2;
            (atlasQuadSupplierEntry2 = new AtlasQuadSupplierEntry()).object2 =
                itemStack.MC_METHODED();
            atlasQuadSupplierEntry2.object = object3;
            atlasQuadSupplierEntry2.atlasDrawQuadHandler = atlasDrawQuadHandler2;
            atlasQuadSupplierEntry2.handle = atlasQuadSupplierEntry2.address;
            super.fastArrayList.matchesObject(atlasQuadSupplierEntry2);
          } else {
            Object value4 =
                BlockPosAccess.computeObject(
                    super.moduleManager.clientSessionStateAdapter, itemStack);
            varIntCodecEntry3.matchesObject(item, value4, this, itemStack);
          }
        } else {
          int intValue8 = this.getInt(itemStack);
          varIntCodecEntry3.matchesInt(intValue8, this.getAtlasDrawQuadAdapt(itemStack));
        }

        return true;
      }
    }
  }

  public AtlasDrawQuadAdapter findAtlasDrawQuadAdapt(Integer intValue) {
    return (AtlasDrawQuadAdapter) super.hashMap.get(intValue);
  }

  public AtlasDrawQuadAdapter getAtlasDrawQuadAdapt(A a) {
    return (AtlasDrawQuadAdapter) super.hashMap.get(RegistryAccessor.parseInt(a));
  }

  public AtlasDrawQuadAdapter getAtlasDrawQuadAdapt(int intValue) {
    return (AtlasDrawQuadAdapter) super.hashMap.get(intValue);
  }

  public AtlasDrawQuadAdapter createAtlasDrawQuadAdapt(MC_CLASS_A itemStack, int intValue) {
    MC_CLASS6C item = itemStack.MC_METHODlB();
    if (itemStack.MC_METHODxA()) {
      VarIntCodecEntry varIntCodecEntry22 = super.varIntCodecEntry2;
      if (!BlockPosAccess.matchesObject6(itemStack) && !BlockPosAccess.matchesObject5(item)) {
        if (item != MC_CLASSRD.MC_FIELDTE
            && (super.moduleManager.minecraftBridge.minecraftGameBridge == null
                || !super.moduleManager.minecraftBridge.minecraftGameBridge.matchesObject15(
                    item))) {
          if (itemStack.MC_METHODlB() == MC_CLASSRD.MC_FIELDnG) {
            int intValue2 = this.getInt(itemStack);
            return varIntCodecEntry22.createAtlasDrawQuadAdapt(intValue2, intValue);
          } else if (itemStack.MC_METHODlB() == MC_CLASSRD.MC_FIELD2C) {
            int intValue3 = this.getInt(itemStack);
            return varIntCodecEntry22.computeAtlasDrawQuadAdapt(intValue3, intValue);
          } else if (itemStack.MC_METHODlB() == MC_CLASSRD.MC_FIELDFK) {
            int intValue4 = this.getInt(itemStack);
            return varIntCodecEntry22.findAtlasDrawQuadAdapt(intValue4, intValue);
          } else if (itemStack.MC_METHODlB() == MC_CLASSRD.MC_FIELDrE) {
            int intValue5 = this.getInt(itemStack);
            return varIntCodecEntry22.readAtlasDrawQuadAdapt(intValue5, intValue);
          } else if (item == MC_CLASSRD.MC_FIELD_H) {
            Object value = MinecraftGameBridge.getObject17(itemStack);
            return varIntCodecEntry22.getAtlasDrawQuadAdapt(value);
          } else {
            Object value2 =
                BlockPosAccess.computeObject(
                    super.moduleManager.clientSessionStateAdapter, itemStack);
            return varIntCodecEntry22.createAtlasDrawQuadAdapt(item, value2, intValue);
          }
        } else {
          return varIntCodecEntry22.createAtlasDrawQuadAdapt(item, intValue);
        }
      } else {
        itemStack = (MC_CLASS_A) BlockPosAccess.getObject7(itemStack);
        Object value3 =
            BlockPosAccess.computeObject(super.moduleManager.clientSessionStateAdapter, itemStack);
        return varIntCodecEntry22.createAtlasDrawQuadAdapt(value3, intValue);
      }
    } else {
      VarIntCodecEntry varIntCodecEntry3 = super.varIntCodecEntry;
      if (!BlockPosAccess.matchesObject6(itemStack) && !BlockPosAccess.matchesObject5(item)) {
        if (item != MC_CLASSRD.MC_FIELDTE
            && (super.moduleManager.minecraftBridge.minecraftGameBridge == null
                || !super.moduleManager.minecraftBridge.minecraftGameBridge.matchesObject15(
                    item))) {
          if (itemStack.MC_METHODlB() == MC_CLASSRD.MC_FIELDnG) {
            int intValue6 = this.getInt(itemStack);
            return (AtlasDrawQuadAdapter) varIntCodecEntry3.getObject(intValue6);
          } else if (itemStack.MC_METHODlB() == MC_CLASSRD.MC_FIELD2C) {
            int intValue7 = this.getInt(itemStack);
            return varIntCodecEntry3.getAtlasDrawQuadAdapt(intValue7);
          } else if (itemStack.MC_METHODlB() == MC_CLASSRD.MC_FIELDFK) {
            int intValue8 = this.getInt(itemStack);
            return varIntCodecEntry3.findAtlasDrawQuadAdapt(intValue8);
          } else if (itemStack.MC_METHODlB() == MC_CLASSRD.MC_FIELDrE) {
            int intValue9 = this.getInt(itemStack);
            return varIntCodecEntry3.fromInt(intValue9);
          } else if (item == MC_CLASSRD.MC_FIELD_H) {
            Object value4 = MinecraftGameBridge.getObject17(itemStack);
            return varIntCodecEntry3.getAtlasDrawQuadAdapt(value4);
          } else {
            Object value5 =
                BlockPosAccess.computeObject(
                    super.moduleManager.clientSessionStateAdapter, itemStack);
            return varIntCodecEntry3.createAtlasDrawQuadAdapt(item, value5);
          }
        } else {
          return varIntCodecEntry3.getAtlasDrawQuadAdapt(item);
        }
      } else {
        itemStack = (MC_CLASS_A) BlockPosAccess.getObject7(itemStack);
        Object value6 =
            BlockPosAccess.computeObject(super.moduleManager.clientSessionStateAdapter, itemStack);
        return varIntCodecEntry3.getAtlasDrawQuadAdapt(value6);
      }
    }
  }

  public int getInt(MC_CLASS_A itemStack) {
    return BlockPosAccess.computeInt(super.moduleManager.clientSessionStateAdapter, itemStack);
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
    if (this.modernFramebufferTarget != null) {
      if (this.modernFramebufferTarget == framebufferTarget) {
        this.modernFramebufferTarget = null;
      } else {
        this.modernFramebufferTarget.update();
        this.modernFramebufferTarget = null;
        byteValue = 1;
      }
    }

    this.reset3();
    if (byteValue != 0) {
      FramebufferAdapter.initialize();
    }
  }

  @Override
  public Object getObject(Object itemStack) {
    return this.getAtlasDrawQuadAdapt((MC_CLASS_A) itemStack);
  }

  public void applyObject(Object renderTarget, Object arguments) {
    Object value =
        ClientSessionStateAdapter.unsafeFieldAccessor.readObject(Vec3dAccess.getObject12());
    Object value2 =
        ClientSessionStateAdapter.unsafeFieldAccessor2.readObject(Vec3dAccess.getObject12());
    Object value3 =
        ClientSessionStateAdapter.unsafeFieldAccessor3.readObject(Vec3dAccess.getObject12());
    Object value4 =
        ClientSessionStateAdapter.unsafeFieldAccessor4.readObject(Vec3dAccess.getObject12());
    if (arguments instanceof Object[]) {
      Object[] arguments2;
      (arguments2 = (Object[]) arguments)[0] = value;
      arguments2[1] = value2;
      arguments2[2] = value3;
      arguments2[3] = value4;
    }

    MC_CLASSJB renderTarget2 = (MC_CLASSJB) renderTarget;
    ClientSessionStateAdapter.unsafeFieldAccessor.writeObject(
        Vec3dAccess.getObject12(), renderTarget2.MC_METHODuL());
    ClientSessionStateAdapter.unsafeFieldAccessor2.writeObject(
        Vec3dAccess.getObject12(), renderTarget2.MC_METHODwL());
    ClientSessionStateAdapter.unsafeFieldAccessor3.writeObject(
        Vec3dAccess.getObject12(), renderTarget2.MC_METHODtI());
    ClientSessionStateAdapter.unsafeFieldAccessor4.writeObject(
        Vec3dAccess.getObject12(), renderTarget2.MC_METHODvI());
  }

  public void applyObject(Object arguments) {
    if (arguments instanceof Object[]) {
      Object[] arguments2;
      Object value = (arguments2 = (Object[]) arguments)[0];
      Object value2 = arguments2[1];
      Object value3 = arguments2[2];
      arguments = arguments2[3];
      ClientSessionStateAdapter.unsafeFieldAccessor.writeObject(Vec3dAccess.getObject12(), value);
      ClientSessionStateAdapter.unsafeFieldAccessor2.writeObject(Vec3dAccess.getObject12(), value2);
      ClientSessionStateAdapter.unsafeFieldAccessor3.writeObject(Vec3dAccess.getObject12(), value3);
      ClientSessionStateAdapter.unsafeFieldAccessor4.writeObject(
          Vec3dAccess.getObject12(), arguments);
    }
  }
}
