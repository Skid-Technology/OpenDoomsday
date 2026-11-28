package com.doomsdayclient.gui.render;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.gui.atlas.AtlasDrawQuadAdapter;
import com.doomsdayclient.gui.atlas.AtlasDrawQuadHandler;
import com.doomsdayclient.gui.atlas.AtlasQuadSupplierEntry;
import com.doomsdayclient.gui.atlas.GlyphAtlas;
import com.doomsdayclient.jvm.FontResource;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.block.BlockPosAccess;
import com.doomsdayclient.mc.entity.MinecraftGameBridge;
import com.doomsdayclient.mc.registry.RegistryAccessor;
import com.doomsdayclient.mc.render.FramebufferAdapter;
import com.doomsdayclient.mc.render.ModernFramebufferTarget;
import com.doomsdayclient.module.helper.ClientSessionStateAdapter;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.render.TesselatorHelper;
import com.doomsdayclient.render.matrix.PoseStackOps;
import com.doomsdayclient.render.matrix.PoseStackProvider;
import com.doomsdayclient.render.pipeline.DrawContextHelper;
import com.doomsdayclient.render.shader.ShaderUniformBridge;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.io.NativeByteBufferHelper;
import com.doomsdayclient.util.io.VarIntCodecEntry;
import com.doomsdayclient.util.io.VarIntCodecEntry1_21_6;
import com.doomsdayclient.util.math.MathHelper;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map.Entry;
import net.minecraft.obf.MC_CLASSAB;
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSIB;
import net.minecraft.obf.MC_CLASSJB;
import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSLB;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSgB;
import net.minecraft.obf.MC_CLASShB;
import net.minecraft.obf.MC_CLASSlB;
import net.minecraft.obf.MC_CLASSmB;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.lwjgl.opengl.GL11;

public class UiItemRenderer1_21_5 extends UiItemRenderer implements VarIntCodecEntry1_21_6 {
  public int length = -1;
  public ModernFramebufferTarget modernFramebufferTarget;
  public final IdentityHashMap identityHashMap = new IdentityHashMap();
  public FastArrayList fastArrayList2 = new FastArrayList();
  public final IdentityHashMap identityHashMap2 = new IdentityHashMap();
  public MC_CLASSMA mcMA = MC_CLASSMA.MC_METHODPA();
  public long handle;
  public boolean active;
  public boolean visible;
  public int ticks;
  public boolean initialized;
  public MC_CLASS_A mc_A;
  public Matrix4f[] matrix4fs = new Matrix4f[8];
  public int color;
  public Vector3f vector3f;
  public Vector3f vector3f2;
  public Object object;

  public void setMcIB(MC_CLASSIB mcIB) {
    synchronized (this.identityHashMap) {
      this.identityHashMap.put(mcIB, mcIB);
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

  public UiItemRenderer1_21_5(Object glyphAtlas2) {
    super((GlyphAtlas) glyphAtlas2);

    for (int matrix4fIndex = 0; matrix4fIndex < this.matrix4fs.length; matrix4fIndex++) {
      this.matrix4fs[matrix4fIndex] = new Matrix4f();
    }

    this.vector3f = new Vector3f(-22.7F, 15.0F, 1.0F);
    this.vector3f2 = new Vector3f(0.0F, 0.0F, 0.0F);
    this.object = new Object[4];
  }

  public boolean matchesMcIB(MC_CLASSIB itemStack) {
    if (!this.supportsMcIB(itemStack)) {
      return false;
    } else {
      if (this.fastArrayList2 != null) {
        this.fastArrayList2.matchesObject(itemStack.MC_METHODAE());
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
      if (this.mcMA.MC_METHODBE() == null || !(this.mcMA.MC_METHODBE() instanceof MC_CLASSlB)) {
        this.visible = false;
        this.execute();
      }
    } else if (this.mcMA.MC_METHODBE() != null && this.mcMA.MC_METHODBE() instanceof MC_CLASSlB) {
      this.visible = true;
    } else {
      this.reset2();
      if (!ClientState.dirty || ShaderUniformBridge.getShaderUniformBridg().isActive()) {
        MC_CLASSmB window = this.mcMA.MC_METHODCE();
        if (!this.isActive()
            || this.initialized
            || this.mcMA.MC_FIELDaA == null && ClientState.dirty) {
          this.refresh();

          try {
            this.onUpdate();
            super.y = (float) window.MC_METHODDE() / window.MC_METHODEE();
            byte byteValue = 0;
            if (!this.active
                && this.mcMA.MC_FIELDaA != null
                && this.mcMA.MC_FIELDaA.MC_FIELDSC > 30) {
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
                  MC_CLASSIB key = (MC_CLASSIB) ((Entry) iterator.next()).getKey();
                  iterator.remove();
                  if (!key.MC_METHODKE() && this.matchesMcIB(key)) {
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
                      (MC_CLASSIB) atlasQuadSupplierEntry.object2, atlasDrawQuadHandler);
                  index++;
                  byteValue = 1;
                  super.fastArrayList.findObject(index2);
                } else if (handle2 - atlasQuadSupplierEntry.handle > 1000L) {
                  this.createAtlasDrawQuadAdapt(
                      (MC_CLASSIB) atlasQuadSupplierEntry.object2, atlasDrawQuadHandler);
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
                ShaderUniformBridge.getShaderUniformBridg().isActive();
                MC_CLASSaA.MC_METHODEB(0, 0, window.MC_METHODDE(), window.MC_METHODFE());
              }
            }
          } catch (Throwable exception) {
            ClientLog.applyThrowable(exception);
          }

          this.clearState();
        } else {
          if (this.length == -1) {
            this.length = MinecraftGameBridge.getInt7();
          }

          MC_CLASSgB textureAtlasSprite = (MC_CLASSgB) RegistryAccessor.parseObject(22);
          TesselatorHelper.setInt(this.length);
          DrawContextHelper.updateInt(0, this.length);
          PoseStackOps poseStackOps;
          (poseStackOps =
                  PoseStackProvider.computePoseStackOps(
                      MC_CLASSEA.MC_FIELDCA, MC_CLASSGA.MC_FIELDDA))
              .createPoseStackOps(0.0F, 0.0F, 0.0F)
              .createPoseStackOps(
                  textureAtlasSprite.MC_METHOD0E(), textureAtlasSprite.MC_METHOD$E())
              .createPoseStackOps(1.0F, 1.0F, 1.0F, 1.0F)
              .execute();
          poseStackOps
              .createPoseStackOps(0.0F, 1.0F, 0.0F)
              .createPoseStackOps(
                  textureAtlasSprite.MC_METHOD0E(), textureAtlasSprite.MC_METHOD_E())
              .createPoseStackOps(1.0F, 1.0F, 1.0F, 1.0F)
              .execute();
          poseStackOps
              .createPoseStackOps(1.0F, 1.0F, 0.0F)
              .createPoseStackOps(
                  textureAtlasSprite.MC_METHODAF(), textureAtlasSprite.MC_METHOD_E())
              .createPoseStackOps(1.0F, 1.0F, 1.0F, 1.0F)
              .execute();
          poseStackOps
              .createPoseStackOps(1.0F, 0.0F, 0.0F)
              .createPoseStackOps(
                  textureAtlasSprite.MC_METHODAF(), textureAtlasSprite.MC_METHOD$E())
              .createPoseStackOps(1.0F, 1.0F, 1.0F, 1.0F)
              .execute();
          PoseStackProvider.resetState();
          this.initialized = true;
        }
      }
    }
  }

  public void update() {
    if (this.fastArrayList2 != null) {
      if (this.modernFramebufferTarget != null) {
        this.modernFramebufferTarget.update();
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

      for (int index2 = 0; index2 < this.fastArrayList2.getIndex(); index2++) {
        MC_CLASSIB itemStack = (MC_CLASSIB) this.fastArrayList2.getObject(index2);
        this.setMcIB(itemStack);
      }
    }
  }

  public Object getObject() {
    return this.mc_A.MC_METHODND();
  }

  public void setObject(Object object2) {
    this.mc_A.MC_METHODGE((MC_CLASSIB) object2, 0, 0);
    MinecraftGameBridge.setObject5(this.mc_A);
  }

  public void refresh() {
    this.matrix4fs[this.color++].set(MC_CLASSKA.MC_METHODHE());
    MinecraftGameBridge.initialize2();
  }

  public void clearState() {
    MC_CLASSKA.MC_METHODHE().set(this.matrix4fs[--this.color]);
    MinecraftGameBridge.initialize3();
  }

  public void onUpdate() {
    MC_CLASSKA.MC_METHODHE().identity();
    MC_CLASSKA.MC_METHODHE().translate(0.0F, 0.0F, -2000.0F);
    MinecraftGameBridge.initialize4();
  }

  public void applyFloat(float floatValue, float floatValue2) {
    MC_CLASSKA.MC_METHODHE().translate(floatValue, floatValue2, 0.0F);
    MinecraftGameBridge.initialize4();
  }

  public void applyFloat(float floatValue, float floatValue2, float floatValue3) {
    MC_CLASSKA.MC_METHODHE().scale(floatValue, floatValue2, floatValue3);
    MinecraftGameBridge.initialize4();
  }

  public void render(MC_CLASSIB itemStack, Integer intValue) {
    float x = this.getX();
    if (this.mc_A == null) {
      this.mc_A = (MC_CLASS_A) MinecraftGameBridge.getObject7();
    }

    MinecraftGameBridge.setObject5(this.mc_A);
    if (this.modernFramebufferTarget == null) {
      this.modernFramebufferTarget =
          (ModernFramebufferTarget) FramebufferAdapter.getFramebufferTarget(true);
      if (this.modernFramebufferTarget == null) {
        return;
      }

      ModernFramebufferTarget modernFramebufferTarget2 = this.modernFramebufferTarget;
      int intValue2 = (int) MathHelper.getDouble4(16.0F * x * 1.25F);
      int intValue3 = (int) MathHelper.getDouble4(16.0F * x * 1.25F);
      boolean onOsx = MC_CLASSMA.MC_FIELDTC;
      modernFramebufferTarget2.applyInt(intValue2, intValue3, true, onOsx, true);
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
    MC_CLASSAB poseStack;
    (poseStack = (MC_CLASSAB) this.getObject()).MC_METHOD0D();
    MC_CLASSmB window = this.mcMA.MC_METHODCE();
    if (!this.modernFramebufferTarget.isActive()) {
      if (itemStack != null) {
        float quotient = (float) window.MC_METHODDE() / this.modernFramebufferTarget.getSize();
        float quotient2 = (float) window.MC_METHODFE() / this.modernFramebufferTarget.getLength();
        poseStack.MC_METHOD$D(quotient, quotient2, 1.0F);
        poseStack.MC_METHOD$D(1.0F / super.y, 1.0F / super.y, 1.0F);
        poseStack.MC_METHOD$D(x, x, 1.0F);
        DrawContextHelper.updateObject(this.vector3f, this.vector3f2);
      }

      DrawContextHelper.initialize9();
      MC_CLASSaA.MC_METHODIB();
      this.applyObject(this.modernFramebufferTarget, this.object);

      try {
        if (itemStack != null) {
          try {
            this.setObject(itemStack);
          } catch (Throwable exception) {
            super.delay++;
            if (super.delay < 16) {
              ClientLog.applyThrowable(exception);
            }
          }
        } else {
          if (this.length == -1) {
            this.length = MinecraftGameBridge.getInt7();
          }

          MC_CLASSKA.MC_METHODHE().identity();
          MC_CLASSKA.MC_METHODHE().translate(0.0F, 0.0F, -2000.0F);
          MC_CLASSgB textureAtlasSprite =
              (MC_CLASSgB) RegistryAccessor.parseObject(intValue.intValue());
          TesselatorHelper.setInt(this.length);
          DrawContextHelper.updateInt(0, this.length);
          double quotient3 = window.MC_METHODDE() / window.MC_METHOD9E() / 1.25;
          quotient3 = window.MC_METHODFE() / window.MC_METHOD9E() / 1.25;
          float quotient4 = (float) window.MC_METHODDE() / this.modernFramebufferTarget.getSize();
          float quotient5 = (float) window.MC_METHODFE() / this.modernFramebufferTarget.getLength();
          MC_CLASSKA.MC_METHODHE().scale(quotient4, quotient5, 1.0F);
          MC_CLASSKA.MC_METHODHE().scale(1.0F / super.y, 1.0F / super.y, 1.0F);
          MC_CLASSKA.MC_METHODHE().scale(x, x, 1.0F);
          PoseStackOps poseStackOps;
          (poseStackOps =
                  PoseStackProvider.computePoseStackOps(
                      MC_CLASSEA.MC_FIELDCA, MC_CLASSGA.MC_FIELDDA))
              .createPoseStackOps(0.0F, 0.0F, 0.0F)
              .createPoseStackOps(
                  textureAtlasSprite.MC_METHOD0E(), textureAtlasSprite.MC_METHOD$E())
              .createPoseStackOps(1.0F, 1.0F, 1.0F, 1.0F)
              .execute();
          poseStackOps
              .createPoseStackOps(0.0F, 18.0F, 0.0F)
              .createPoseStackOps(
                  textureAtlasSprite.MC_METHOD0E(), textureAtlasSprite.MC_METHOD_E())
              .createPoseStackOps(1.0F, 1.0F, 1.0F, 1.0F)
              .execute();
          poseStackOps
              .createPoseStackOps(18.0F, 18.0F, 0.0F)
              .createPoseStackOps(
                  textureAtlasSprite.MC_METHODAF(), textureAtlasSprite.MC_METHOD_E())
              .createPoseStackOps(1.0F, 1.0F, 1.0F, 1.0F)
              .execute();
          poseStackOps
              .createPoseStackOps(18.0F, 0.0F, 0.0F)
              .createPoseStackOps(
                  textureAtlasSprite.MC_METHODAF(), textureAtlasSprite.MC_METHOD$E())
              .createPoseStackOps(1.0F, 1.0F, 1.0F, 1.0F)
              .execute();
          PoseStackProvider.resetState();
        }
      } finally {
        this.applyObject(this.object);
      }
    }

    poseStack.MC_METHOD9D();

    try {
      if (this.modernFramebufferTarget.getInt() >= 0) {
        if (enabled) {
          MC_CLASSaA.MC_METHOD6E(36008, this.modernFramebufferTarget.getInt());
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
          MC_CLASSaA.MC_METHOD6E(36160, 0);
          return;
        }

        GL11.glPixelStorei(3333, 4);
        GL11.glPixelStorei(3330, 0);
        GL11.glPixelStorei(3332, 0);
        GL11.glPixelStorei(3331, 0);
        TesselatorHelper.setInt(this.modernFramebufferTarget.getCapacity());
        TesselatorHelper.applyInt(3553, 0, 6408, 5121, super.byteBuffer);
        TesselatorHelper.setInt(0);
        return;
      }
    } catch (Throwable exception2) {
      ClientLog.applyThrowable(exception2);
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
            this.modernFramebufferTarget.getSize(),
            this.modernFramebufferTarget.getLength(),
            this.getLength(),
            0,
            x / intValue2));
    return atlasDrawQuadAdapt;
  }

  private AtlasDrawQuadAdapter getAtlasDrawQuadAdapt(MC_CLASSIB itemStack) {
    return this.createAtlasDrawQuadAdapt(itemStack, null);
  }

  private AtlasDrawQuadAdapter createAtlasDrawQuadAdapt(
      MC_CLASSIB itemStack, AtlasDrawQuadAdapter atlasDrawQuadAdapter) {
    this.render(itemStack, null);
    Object atlasDrawQuadAdapt;
    if (atlasDrawQuadAdapter == null) {
      if (itemStack.MC_METHODfD() == MC_CLASSLB.MC_FIELDMC) {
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
            this.modernFramebufferTarget.getSize(),
            this.modernFramebufferTarget.getLength(),
            this.getLength(),
            intValue));
    return (AtlasDrawQuadAdapter) atlasDrawQuadAdapt;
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
      float total,
      float total2,
      float floatValue,
      float floatValue2) {
    MC_CLASSIB itemStack = (MC_CLASSIB) itemStack2;
    if (!itemStack.MC_METHODKE()) {
      int intValue = 0;
      boolean flag;
      if (flag = itemStack.MC_METHODJE()) {
        int quotient = this.ticks / offset;
        int capacity2 = capacity;
        intValue = quotient % capacity2;
      }

      AtlasDrawQuadAdapter atlasDrawQuadAdapt = this.createAtlasDrawQuadAdapt(itemStack, intValue);
      if (flag) {
        if (atlasDrawQuadAdapt == null) {
          this.setMcIB(itemStack);
          atlasDrawQuadAdapt = this.createAtlasDrawQuadAdapt(itemStack, -1);
        } else if (atlasDrawQuadAdapt.isValid()) {
          atlasDrawQuadAdapt = this.createAtlasDrawQuadAdapt(itemStack, -1);
        }

        if (atlasDrawQuadAdapt == null) {
          return;
        }
      } else if (atlasDrawQuadAdapt == null) {
        this.setMcIB(itemStack);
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

  public boolean supportsMcIB(MC_CLASSIB itemStack) {
    int quotient = this.ticks / offset;
    int capacity2 = capacity;
    quotient %= capacity2;
    if (this.createAtlasDrawQuadAdapt(itemStack, quotient) != null) {
      return false;
    } else {
      MC_CLASSJB item = itemStack.MC_METHODfD();
      if (itemStack.MC_METHODJE()) {
        VarIntCodecEntry varIntCodecEntry22 = super.varIntCodecEntry2;
        if (MinecraftGameBridge.getInt14(itemStack) != -1) {
          MinecraftGameBridge.writeObject(itemStack = itemStack.MC_METHODAE(), -1);
        }

        if (BlockPosAccess.matchesObject6(itemStack) || BlockPosAccess.matchesObject5(item)) {
          itemStack = (MC_CLASSIB) BlockPosAccess.getObject7(itemStack);
          Object value =
              BlockPosAccess.computeObject(
                  super.moduleManager.clientSessionStateAdapter, itemStack);
          varIntCodecEntry22.matchesObject(value, quotient, this.getAtlasDrawQuadAdapt(itemStack));
        } else if (item == MC_CLASSLB.MC_FIELDUC) {
          varIntCodecEntry22.matchesObject(item, quotient, this.getAtlasDrawQuadAdapt(itemStack));
        } else if (item != MC_CLASSLB.MC_FIELDVC
            && (super.moduleManager.minecraftBridge.minecraftGameBridge == null
                || !super.moduleManager.minecraftBridge.minecraftGameBridge.matchesObject15(
                    item))) {
          if (item == MC_CLASSLB.MC_FIELDWC) {
            int intValue = this.getInt(itemStack);
            varIntCodecEntry22.supportsInt(
                intValue, quotient, this.getAtlasDrawQuadAdapt(itemStack));
          } else if (item == MC_CLASSLB.MC_FIELDXC) {
            int intValue2 = this.getInt(itemStack);
            varIntCodecEntry22.containsInt(
                intValue2, quotient, this.getAtlasDrawQuadAdapt(itemStack));
          } else if (item == MC_CLASSLB.MC_FIELDYC) {
            int intValue3 = this.getInt(itemStack);
            varIntCodecEntry22.checkInt(intValue3, quotient, this.getAtlasDrawQuadAdapt(itemStack));
          } else if (item == MC_CLASSLB.MC_FIELDMC) {
            Object object2 = MinecraftGameBridge.getObject17(itemStack);
            AtlasDrawQuadHandler atlasDrawQuadHandler =
                (AtlasDrawQuadHandler) this.getAtlasDrawQuadAdapt(itemStack);
            varIntCodecEntry22.matchesObject(object2, atlasDrawQuadHandler);
            AtlasQuadSupplierEntry atlasQuadSupplierEntry;
            (atlasQuadSupplierEntry = new AtlasQuadSupplierEntry()).object2 =
                itemStack.MC_METHODAE();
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
          MinecraftGameBridge.writeObject(itemStack = itemStack.MC_METHODAE(), -1);
        }

        if (BlockPosAccess.matchesObject6(itemStack) || BlockPosAccess.matchesObject5(item)) {
          itemStack = (MC_CLASSIB) BlockPosAccess.getObject7(itemStack);
          Object value3 =
              BlockPosAccess.computeObject(
                  super.moduleManager.clientSessionStateAdapter, itemStack);
          varIntCodecEntry3.matchesObject(value3, this.getAtlasDrawQuadAdapt(itemStack));
        } else if (item == MC_CLASSLB.MC_FIELDUC) {
          varIntCodecEntry3.matchesObject(item, this.getAtlasDrawQuadAdapt(itemStack));
        } else if (item != MC_CLASSLB.MC_FIELDVC
            && (super.moduleManager.minecraftBridge.minecraftGameBridge == null
                || !super.moduleManager.minecraftBridge.minecraftGameBridge.matchesObject15(
                    item))) {
          if (item == MC_CLASSLB.MC_FIELDWC) {
            int intValue5 = this.getInt(itemStack);
            varIntCodecEntry3.supportsInt(intValue5, this.getAtlasDrawQuadAdapt(itemStack));
          } else if (item == MC_CLASSLB.MC_FIELDXC) {
            int intValue6 = this.getInt(itemStack);
            varIntCodecEntry3.containsInt(intValue6, this.getAtlasDrawQuadAdapt(itemStack));
          } else if (item == MC_CLASSLB.MC_FIELDYC) {
            int intValue7 = this.getInt(itemStack);
            varIntCodecEntry3.checkInt(intValue7, this.getAtlasDrawQuadAdapt(itemStack));
          } else if (item == MC_CLASSLB.MC_FIELDMC) {
            Object object3 = MinecraftGameBridge.getObject17(itemStack);
            AtlasDrawQuadHandler atlasDrawQuadHandler2 =
                (AtlasDrawQuadHandler) this.getAtlasDrawQuadAdapt(itemStack);
            varIntCodecEntry3.matchesObject(object3, atlasDrawQuadHandler2);
            AtlasQuadSupplierEntry atlasQuadSupplierEntry2;
            (atlasQuadSupplierEntry2 = new AtlasQuadSupplierEntry()).object2 =
                itemStack.MC_METHODAE();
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

  public AtlasDrawQuadAdapter getAtlasDrawQuadAdapt(MC_CLASShB mobEffectInstance) {
    return (AtlasDrawQuadAdapter) super.hashMap.get(RegistryAccessor.parseInt(mobEffectInstance));
  }

  public AtlasDrawQuadAdapter createAtlasDrawQuadAdapt(MC_CLASSIB itemStack, int intValue) {
    MC_CLASSJB item = itemStack.MC_METHODfD();
    if (itemStack.MC_METHODJE()) {
      VarIntCodecEntry varIntCodecEntry22 = super.varIntCodecEntry2;
      if (!BlockPosAccess.matchesObject6(itemStack) && !BlockPosAccess.matchesObject5(item)) {
        if (item != MC_CLASSLB.MC_FIELDUC
            && (super.moduleManager.minecraftBridge.minecraftGameBridge == null
                || !super.moduleManager.minecraftBridge.minecraftGameBridge.matchesObject15(
                    item))) {
          if (itemStack.MC_METHODfD() == MC_CLASSLB.MC_FIELDVC) {
            int intValue2 = this.getInt(itemStack);
            return varIntCodecEntry22.createAtlasDrawQuadAdapt(intValue2, intValue);
          } else if (itemStack.MC_METHODfD() == MC_CLASSLB.MC_FIELDWC) {
            int intValue3 = this.getInt(itemStack);
            return varIntCodecEntry22.computeAtlasDrawQuadAdapt(intValue3, intValue);
          } else if (itemStack.MC_METHODfD() == MC_CLASSLB.MC_FIELDXC) {
            int intValue4 = this.getInt(itemStack);
            return varIntCodecEntry22.findAtlasDrawQuadAdapt(intValue4, intValue);
          } else if (itemStack.MC_METHODfD() == MC_CLASSLB.MC_FIELDYC) {
            int intValue5 = this.getInt(itemStack);
            return varIntCodecEntry22.readAtlasDrawQuadAdapt(intValue5, intValue);
          } else if (item == MC_CLASSLB.MC_FIELDMC) {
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
        itemStack = (MC_CLASSIB) BlockPosAccess.getObject7(itemStack);
        Object value3 =
            BlockPosAccess.computeObject(super.moduleManager.clientSessionStateAdapter, itemStack);
        return varIntCodecEntry22.createAtlasDrawQuadAdapt(value3, intValue);
      }
    } else {
      VarIntCodecEntry varIntCodecEntry3 = super.varIntCodecEntry;
      if (!BlockPosAccess.matchesObject6(itemStack) && !BlockPosAccess.matchesObject5(item)) {
        if (item != MC_CLASSLB.MC_FIELDUC
            && (super.moduleManager.minecraftBridge.minecraftGameBridge == null
                || !super.moduleManager.minecraftBridge.minecraftGameBridge.matchesObject15(
                    item))) {
          if (itemStack.MC_METHODfD() == MC_CLASSLB.MC_FIELDVC) {
            int intValue6 = this.getInt(itemStack);
            return (AtlasDrawQuadAdapter) varIntCodecEntry3.getObject(intValue6);
          } else if (itemStack.MC_METHODfD() == MC_CLASSLB.MC_FIELDWC) {
            int intValue7 = this.getInt(itemStack);
            return varIntCodecEntry3.getAtlasDrawQuadAdapt(intValue7);
          } else if (itemStack.MC_METHODfD() == MC_CLASSLB.MC_FIELDXC) {
            int intValue8 = this.getInt(itemStack);
            return varIntCodecEntry3.findAtlasDrawQuadAdapt(intValue8);
          } else if (itemStack.MC_METHODfD() == MC_CLASSLB.MC_FIELDYC) {
            int intValue9 = this.getInt(itemStack);
            return varIntCodecEntry3.fromInt(intValue9);
          } else if (item == MC_CLASSLB.MC_FIELDMC) {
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
        itemStack = (MC_CLASSIB) BlockPosAccess.getObject7(itemStack);
        Object value6 =
            BlockPosAccess.computeObject(super.moduleManager.clientSessionStateAdapter, itemStack);
        return varIntCodecEntry3.getAtlasDrawQuadAdapt(value6);
      }
    }
  }

  public int getInt(MC_CLASSIB itemStack) {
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
      this.modernFramebufferTarget.update();
      this.modernFramebufferTarget = null;
      byteValue = 1;
    }

    this.reset3();
    if (byteValue != 0) {
      FramebufferAdapter.initialize();
    }
  }

  public void applyObject(Object renderTarget, Object arguments) {
    Object value =
        ClientSessionStateAdapter.unsafeFieldAccessor.readObject(this.mcMA.MC_METHODQA());
    Object value2 =
        ClientSessionStateAdapter.unsafeFieldAccessor2.readObject(this.mcMA.MC_METHODQA());
    if (arguments instanceof Object[]) {
      Object[] arguments2;
      (arguments2 = (Object[]) arguments)[0] = value;
      arguments2[1] = value2;
    }

    MC_CLASSNA renderTarget2 = (MC_CLASSNA) renderTarget;
    ClientSessionStateAdapter.unsafeFieldAccessor.writeObject(
        this.mcMA.MC_METHODQA(), renderTarget2.MC_METHODTA());
    ClientSessionStateAdapter.unsafeFieldAccessor2.writeObject(
        this.mcMA.MC_METHODQA(), renderTarget2.MC_METHODUA());
  }

  public void applyObject(Object arguments) {
    if (arguments instanceof Object[]) {
      Object[] arguments2;
      Object value = (arguments2 = (Object[]) arguments)[0];
      arguments = arguments2[1];
      ClientSessionStateAdapter.unsafeFieldAccessor.writeObject(this.mcMA.MC_METHODQA(), value);
      ClientSessionStateAdapter.unsafeFieldAccessor2.writeObject(
          this.mcMA.MC_METHODQA(), arguments);
    }
  }

  @Override
  public Object getObject(Object itemStack) {
    return this.getAtlasDrawQuadAdapt((MC_CLASSIB) itemStack);
  }
}
