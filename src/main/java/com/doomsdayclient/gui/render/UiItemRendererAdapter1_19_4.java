package com.doomsdayclient.gui.render;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.gui.atlas.AtlasDrawQuadAdapter;
import com.doomsdayclient.gui.atlas.AtlasDrawQuadHandler;
import com.doomsdayclient.gui.atlas.AtlasQuadSupplierEntry;
import com.doomsdayclient.gui.atlas.GlyphAtlas;
import com.doomsdayclient.jvm.FontResource;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.block.BlockPosAccess;
import com.doomsdayclient.mc.entity.MinecraftGameBridge;
import com.doomsdayclient.mc.physics.Vec3dAccess;
import com.doomsdayclient.mc.registry.RegistryAccessor;
import com.doomsdayclient.mc.render.Framebuffer1_17;
import com.doomsdayclient.mc.render.FramebufferAdapter;
import com.doomsdayclient.mc.render.Vec3f;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.render.TesselatorHelper;
import com.doomsdayclient.render.matrix.PoseStackOps;
import com.doomsdayclient.render.matrix.PoseStackProvider;
import com.doomsdayclient.render.pipeline.DrawContextHelper;
import com.doomsdayclient.render.shader.PositionTexColorVertexFormat;
import com.doomsdayclient.render.shader.ShaderUniformBridge;
import com.doomsdayclient.render.vulkan.VulkanShaderPipeline;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.io.NativeByteBufferHelper;
import com.doomsdayclient.util.io.VarIntCodecEntry;
import com.doomsdayclient.util.io.VarIntCodecEntry1_21_6;
import com.doomsdayclient.util.math.MathHelper;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map.Entry;
import net.minecraft.obf.MC_CLASS.A;
import net.minecraft.obf.MC_CLASS3I;
import net.minecraft.obf.MC_CLASS6B;
import net.minecraft.obf.MC_CLASS6C;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSAJ;
import net.minecraft.obf.MC_CLASSJB;
import net.minecraft.obf.MC_CLASSPF;
import net.minecraft.obf.MC_CLASSRD;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASSbG;
import net.minecraft.obf.MC_CLASSgF;
import net.minecraft.obf.MC_CLASSlB;
import org.lwjgl.opengl.GL11;

public abstract class UiItemRendererAdapter1_19_4 extends UiItemRenderer
    implements VarIntCodecEntry1_21_6 {
  public int length = -1;
  public FramebufferAdapter framebufferAdapter;
  public static MC_CLASS3I mc3I;
  public final IdentityHashMap identityHashMap = new IdentityHashMap();
  public final IdentityHashMap identityHashMap2 = new IdentityHashMap();
  public FastArrayList fastArrayList2 = new FastArrayList();
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();
  public long handle;
  public boolean active;
  public boolean visible;
  public int ticks;
  public boolean initialized;
  public static boolean running =
      MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_20_6);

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

  public boolean isReady() {
    synchronized (this.identityHashMap2) {
      return (this.identityHashMap2.size() > 0);
    }
  }

  public UiItemRendererAdapter1_19_4(Object glyphAtlas2) {
    super((GlyphAtlas) glyphAtlas2);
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
      if (!ClientState.dirty || ShaderUniformBridge.getShaderUniformBridg().isActive()) {
        MC_CLASS6B window = this.mcAA.MC_METHODhB();
        this.refresh();

        try {
          this.execute2();
          super.y = (float) window.MC_METHODqG() / window.MC_METHODtJ();
          byte byteValue = 0;
          if (!this.active
              && this.mcAA.MC_FIELDWA != null
              && this.mcAA.MC_FIELDWA.MC_FIELDZC > 30) {
            this.active = true;
            if (this.fastArrayList2 != null && this.fastArrayList2.getIndex() > 0) {
              this.reset4();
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
              AtlasDrawQuadHandler atlasDrawQuadHandler =
                  (atlasQuadSupplierEntry =
                          (AtlasQuadSupplierEntry) super.fastArrayList.getObject(index2))
                      .atlasDrawQuadHandler;
              if (handle2 - atlasQuadSupplierEntry.address > 8000L) {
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
              ShaderUniformBridge.getShaderUniformBridg().isActive();
              MC_CLASSbG.MC_METHODmS(0, 0, window.MC_METHODqG(), window.MC_METHODrG());
            }
          }
        } catch (Throwable exception) {
          ClientLog.applyThrowable(exception);
        }

        this.clearState();
      }
    }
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

  public void reset4() {
    if (this.fastArrayList2 != null) {
      if (this.framebufferAdapter != null) {
        if (this.framebufferAdapter != framebufferTarget) {
          this.framebufferAdapter.update();
        }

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
      if (!ClientState.dirty) {
        for (int index2 = 0; index2 < this.fastArrayList2.getIndex(); index2++) {
          MC_CLASS_A itemStack = (MC_CLASS_A) this.fastArrayList2.getObject(index2);
          this.setMc_A(itemStack);
        }
      }
    }
  }

  public abstract void update();

  public abstract void onUpdate();

  public abstract void applyFloat(float floatValue, float floatValue2, float floatValue3);

  public abstract void applyDouble(double doubleValue, double doubleValue2, double doubleValue3);

  public abstract void setObject(Object object);

  public abstract void refresh();

  public abstract void execute2();

  public abstract void updateFloat(float floatValue, float floatValue2, float floatValue3);

  public abstract void applyFloat(float floatValue, float floatValue2);

  public abstract void clearState();

  public boolean isActive() {
    return false;
  }

  public static int getInt(int intValue) {
    return intValue & -16711936 | intValue >> 16 & 0xFF | (intValue & 0xFF) << 16;
  }

  public void render(MC_CLASS_A itemStack, Integer intValue) {
    float x = this.getX();
    MC_CLASS6B window = this.mcAA.MC_METHODhB();
    int pixel = (int) MathHelper.getDouble4(18.0F * x);
    if (ClientState.dirty) {
      if (this.framebufferAdapter == null) {
        this.framebufferAdapter = (FramebufferAdapter) framebufferTarget;
        if (this.framebufferAdapter == null) {
          this.framebufferAdapter = FramebufferAdapter.getFramebufferAdapter();
          framebufferTarget = this.framebufferAdapter;
        }

        if (this.framebufferAdapter == null) {
          return;
        }
      }

      int count2 = MathHelper.computeInt(pixel, 128);
      if (super.byteBuffer == null || super.byteBuffer.capacity() != count2 * count2 << 2) {
        super.byteBuffer = NativeByteBufferHelper.getByteBuffer(count2 * count2 << 2);
        super.count = count2;
        super.size = count2;
        super.intBuffer = super.byteBuffer.asIntBuffer();
      }

      if (this.framebufferAdapter.getSize() != count2
          || this.framebufferAdapter.getLength() != count2) {
        FramebufferAdapter framebufferAdapter2 = this.framebufferAdapter;
        boolean flag = WindowsEnvironmentKeys.canRun();
        framebufferAdapter2.applyInt(count2, count2, true, flag, false);
        this.framebufferAdapter.applyInt(9728);
        this.framebufferAdapter.applyFloat(0.25F, 0.25F, 0.25F, 0.0F);
        if (mc3I != null) {
          mc3I.MC_METHODnS();
        }

        mc3I = new MC_CLASS3I(this.framebufferAdapter.size, this.framebufferAdapter.length, false);
      }

      if (mc3I == null) {
        mc3I = new MC_CLASS3I(this.framebufferAdapter.size, this.framebufferAdapter.length, false);
      }
    } else if (this.framebufferAdapter == null) {
      this.framebufferAdapter = FramebufferAdapter.getFramebufferAdapter();
      if (this.framebufferAdapter == null) {
        return;
      }

      FramebufferAdapter framebufferAdapter3 = this.framebufferAdapter;
      boolean flag2 = WindowsEnvironmentKeys.canRun();
      framebufferAdapter3.applyInt(pixel, pixel, true, flag2, false);
      super.byteBuffer =
          NativeByteBufferHelper.getByteBuffer(
              this.framebufferAdapter.size * this.framebufferAdapter.length << 2);
      super.intBuffer = super.byteBuffer.asIntBuffer();
      super.count = this.framebufferAdapter.size;
      super.size = this.framebufferAdapter.length;
      this.framebufferAdapter.applyFloat(0.25F, 0.25F, 0.25F, 0.0F);
      this.framebufferAdapter.applyInt(9728);
    }

    this.framebufferAdapter.applyInt(9728);
    this.framebufferAdapter.tick();
    this.framebufferAdapter.applyBoolean(true);
    this.update();
    byte byteValue = 0;
    if (!(this.framebufferAdapter instanceof Framebuffer1_17)) {
      if (itemStack != null) {
        MC_CLASSbG.MC_METHODmS(0, 0, window.MC_METHODqG(), window.MC_METHODrG());
        float floatValue = MathHelper.createFloat(MathHelper.computeFloat(x, x) - 1.0F, 6.0F);
        if (!ClientState.dirty) {
          this.applyDouble(0.0, window.MC_METHODrG() - this.framebufferAdapter.length, 0.0);
        } else if (!MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
            MinecraftVersion.V1_21_2)) {
          this.applyDouble(
              0.0, this.framebufferAdapter.length - (int) MathHelper.getDouble4(16.0F * x), 0.0);
        }

        this.applyFloat(x, x, floatValue);
        Vec3f vec3f = new Vec3f(0.2F, 1.0F, -0.7F).append();
        Vec3f vec3f2 = new Vec3f(-0.2F, 1.0F, 0.7F).append();
        float z = vec3f2.z;
        float y2 = vec3f2.y;
        float x2 = vec3f2.x;
        float z2 = vec3f.z;
        float y3 = vec3f.y;
        float x3 = vec3f.x;
        DrawContextHelper.processFloat(x3, y3, z2, x2, y2, z);
      }

      MC_CLASSbG.MC_METHODoS();
      int intValue2 = FramebufferAdapter.createInt();
      int width = this.mcAA.MC_METHODhB().MC_METHODqG();
      int height = this.mcAA.MC_METHODhB().MC_METHODrG();
      MC_CLASSJB renderTarget = (MC_CLASSJB) Vec3dAccess.getObject12();

      try {
        this.mcAA.MC_METHODhB().MC_METHODpS(this.framebufferAdapter.getSize());
        this.mcAA.MC_METHODhB().MC_METHODqS(this.framebufferAdapter.getLength());
        FramebufferAdapter.onInt(this.framebufferAdapter.getInt());
        if (ClientState.dirty
            && super.moduleManager.clientSessionStateAdapter.memberAccessorBase82 != null) {
          super.moduleManager.clientSessionStateAdapter.memberAccessorBase82.writeObject(
              this.mcAA, this.framebufferAdapter.getObject());
        }

        if (ClientState.dirty
            && MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
                MinecraftVersion.V1_21_2)) {
          float size2 = this.framebufferAdapter.getSize();
          float length2 = this.framebufferAdapter.getLength();
          float floatValue2 = 3000.0F;
          float floatValue3 = 1000.0F;
          float floatValue4 = 0.0F;
          float floatValue5 = 0.0F;
          DrawContextHelper.writeFloat(
              floatValue5, size2, length2, floatValue4, floatValue3, floatValue2);
        }

        if (itemStack != null) {
          try {
            byteValue = 16;
            this.setObject(itemStack);
          } catch (Throwable exception) {
            super.delay++;
            if (super.delay < 16) {
              ClientLog.applyThrowable(exception);
            }
          }
        } else if (intValue != null) {
          if (this.length == -1) {
            this.length = MinecraftGameBridge.getInt7();
          }

          this.execute2();
          byteValue = 18;
          MC_CLASSlB textureAtlasSprite =
              (MC_CLASSlB) RegistryAccessor.parseObject(intValue.intValue());
          TesselatorHelper.setInt(this.length);
          DrawContextHelper.updateFloat(1.0F, 1.0F, 1.0F, 1.0F);
          DrawContextHelper.setObject4(PositionTexColorVertexFormat.buildObject());
          DrawContextHelper.updateInt(0, this.length);
          PoseStackOps poseStackOps =
              PoseStackProvider.computePoseStackOps(MC_CLASSPF.MC_FIELD_D, MC_CLASSgF.MC_FIELDRE);
          if (ClientState.dirty) {
            int difference = this.framebufferAdapter.getLength() - pixel;
            poseStackOps
                .createPoseStackOps(0.0F, (float) difference, 0.0F)
                .createPoseStackOps(
                    textureAtlasSprite.MC_METHODgK(), textureAtlasSprite.MC_METHODjK())
                .createPoseStackOps(1.0F, 1.0F, 1.0F, 1.0F)
                .execute();
            poseStackOps
                .createPoseStackOps(0.0F, (float) (difference + pixel), 0.0F)
                .createPoseStackOps(
                    textureAtlasSprite.MC_METHODgK(), textureAtlasSprite.MC_METHODiK())
                .createPoseStackOps(1.0F, 1.0F, 1.0F, 1.0F)
                .execute();
            poseStackOps
                .createPoseStackOps((float) pixel, (float) (difference + pixel), 0.0F)
                .createPoseStackOps(
                    textureAtlasSprite.MC_METHODhK(), textureAtlasSprite.MC_METHODiK())
                .createPoseStackOps(1.0F, 1.0F, 1.0F, 1.0F)
                .execute();
            poseStackOps
                .createPoseStackOps((float) pixel, (float) difference, 0.0F)
                .createPoseStackOps(
                    textureAtlasSprite.MC_METHODhK(), textureAtlasSprite.MC_METHODjK())
                .createPoseStackOps(1.0F, 1.0F, 1.0F, 1.0F)
                .execute();
          } else {
            poseStackOps
                .createPoseStackOps(0.0F, 0.0F, 0.0F)
                .createPoseStackOps(
                    textureAtlasSprite.MC_METHODgK(), textureAtlasSprite.MC_METHODiK())
                .createPoseStackOps(1.0F, 1.0F, 1.0F, 1.0F)
                .execute();
            poseStackOps
                .createPoseStackOps(0.0F, (float) pixel, 0.0F)
                .createPoseStackOps(
                    textureAtlasSprite.MC_METHODgK(), textureAtlasSprite.MC_METHODjK())
                .createPoseStackOps(1.0F, 1.0F, 1.0F, 1.0F)
                .execute();
            poseStackOps
                .createPoseStackOps((float) pixel, (float) pixel, 0.0F)
                .createPoseStackOps(
                    textureAtlasSprite.MC_METHODhK(), textureAtlasSprite.MC_METHODjK())
                .createPoseStackOps(1.0F, 1.0F, 1.0F, 1.0F)
                .execute();
            poseStackOps
                .createPoseStackOps((float) pixel, 0.0F, 0.0F)
                .createPoseStackOps(
                    textureAtlasSprite.MC_METHODhK(), textureAtlasSprite.MC_METHODiK())
                .createPoseStackOps(1.0F, 1.0F, 1.0F, 1.0F)
                .execute();
          }

          PoseStackProvider.resetState();
        }
      } finally {
        if (ClientState.dirty
            && super.moduleManager.clientSessionStateAdapter.memberAccessorBase82 != null) {
          super.moduleManager.clientSessionStateAdapter.memberAccessorBase82.writeObject(
              this.mcAA, renderTarget);
        }

        FramebufferAdapter.onInt(intValue2);
        this.mcAA.MC_METHODhB().MC_METHODpS(width);
        this.mcAA.MC_METHODhB().MC_METHODqS(height);
        MinecraftGameBridge.initialize6();
      }
    }

    this.onUpdate();
    if (this.framebufferAdapter.getInt() >= 0) {
      if (ClientState.dirty) {
        MC_CLASS3I nativeImage =
            (MC_CLASS3I)
                VulkanShaderPipeline.getShaderUniformBridg()
                    .createObject(this.framebufferAdapter, mc3I);
        if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_21_2)) {
          for (int index2 = 0; index2 < this.framebufferAdapter.getLength(); index2++) {
            int intValue3 = index2;

            for (int index3 = 0; index3 < this.framebufferAdapter.getSize(); index3++) {
              int intValue4 = getInt(nativeImage.MC_METHODrS(index3, intValue3));
              int sum = index2 * super.count + index3;
              super.intBuffer.put(sum, intValue4);
            }
          }

          return;
        }

        for (int index4 = 0; index4 < super.intBuffer.limit(); index4++) {
          super.intBuffer.put(index4, 0);
        }

        int intValue5 = (int) MathHelper.getDouble4(byteValue * x);
        int difference2 = this.framebufferAdapter.getLength() - intValue5;
        if (byteValue == 18) {
          for (int index5 = 0; index5 < this.framebufferAdapter.getLength(); index5++) {
            int intValue6 = index5;

            for (int index6 = 0; index6 < this.framebufferAdapter.getSize(); index6++) {
              pixel = nativeImage.MC_METHODrS(index6, intValue6);
              int sum2 = index5 * super.count + index6;
              super.intBuffer.put(sum2, pixel);
            }
          }

          return;
        }

        for (int index7 = difference2; index7 < this.framebufferAdapter.getLength(); index7++) {
          int intValue7 = index7;

          for (int index8 = 0; index8 < this.framebufferAdapter.getSize(); index8++) {
            pixel = nativeImage.MC_METHODrS(index8, intValue7);
            int sum3 =
                (this.framebufferAdapter.getLength() - 1 - index7 + difference2) * super.count
                    + index8;
            super.intBuffer.put(sum3, pixel);
          }
        }

        return;
      }

      if (enabled) {
        MC_CLASSbG.MC_METHODwM(36008, this.framebufferAdapter.getInt());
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
        MC_CLASSbG.MC_METHODwM(36160, 0);
        return;
      }

      DoomsDay.buildLong();
      GL11.glPixelStorei(3333, 4);
      GL11.glPixelStorei(3330, 0);
      GL11.glPixelStorei(3332, 0);
      GL11.glPixelStorei(3331, 0);
      TesselatorHelper.setInt(this.framebufferAdapter.getCapacity());
      TesselatorHelper.applyInt(3553, 0, 6408, 5121, super.byteBuffer);
      TesselatorHelper.setInt(0);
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

  private AtlasDrawQuadAdapter getAtlasDrawQuadAdapt(MC_CLASS_A itemStack) {
    return this.createAtlasDrawQuadAdapt(itemStack, null);
  }

  private AtlasDrawQuadAdapter createAtlasDrawQuadAdapt(
      MC_CLASS_A itemStack, AtlasDrawQuadAdapter atlasDrawQuadAdapter) {
    this.render(itemStack, null);
    Object atlasDrawQuadAdapt;
    if (atlasDrawQuadAdapter == null) {
      if (itemStack.MC_METHODlB() == MC_CLASSRD.MC_FIELD_H) {
        atlasDrawQuadAdapt = new AtlasDrawQuadHandler();
      } else {
        atlasDrawQuadAdapt = new AtlasDrawQuadAdapter();
      }
    } else {
      atlasDrawQuadAdapt = atlasDrawQuadAdapter;
    }

    int intValue = (int) (DoomsDay.getLong() % 65536L);
    super.guiFontResourceCoordinator.setFontResourceTask(
        new FontResource(
            this,
            this.getIntArray(),
            (AtlasDrawQuadAdapter) atlasDrawQuadAdapt,
            atlasDrawQuadAdapter,
            super.count,
            super.size,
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
            Object object = MinecraftGameBridge.getObject17(itemStack);
            AtlasDrawQuadHandler atlasDrawQuadHandler =
                (AtlasDrawQuadHandler) this.getAtlasDrawQuadAdapt(itemStack);
            varIntCodecEntry22.matchesObject(object, atlasDrawQuadHandler);
            AtlasQuadSupplierEntry atlasQuadSupplierEntry;
            (atlasQuadSupplierEntry = new AtlasQuadSupplierEntry()).object2 =
                itemStack.MC_METHODED();
            atlasQuadSupplierEntry.object = object;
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
            Object object2 = MinecraftGameBridge.getObject17(itemStack);
            AtlasDrawQuadHandler atlasDrawQuadHandler2 =
                (AtlasDrawQuadHandler) this.getAtlasDrawQuadAdapt(itemStack);
            varIntCodecEntry3.matchesObject(object2, atlasDrawQuadHandler2);
            AtlasQuadSupplierEntry atlasQuadSupplierEntry2;
            (atlasQuadSupplierEntry2 = new AtlasQuadSupplierEntry()).object2 =
                itemStack.MC_METHODED();
            atlasQuadSupplierEntry2.object = object2;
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
    if (this.framebufferAdapter != null) {
      if (this.framebufferAdapter == framebufferTarget) {
        this.framebufferAdapter = null;
      } else {
        this.framebufferAdapter.update();
        this.framebufferAdapter = null;
        byteValue = 1;
      }
    }

    if (mc3I != null) {
      mc3I.MC_METHODnS();
      mc3I = null;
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
}
