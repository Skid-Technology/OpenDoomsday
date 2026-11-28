package com.doomsdayclient.render.mesh;

import com.doomsdayclient.exception.ClientIllegalStateException;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.helper.ClientSessionStateAdapter;
import com.doomsdayclient.module.helper.ModuleSessionAdapter;
import com.doomsdayclient.render.matrix.PoseStack1_21_5;
import com.doomsdayclient.render.pipeline.DrawContextHelper;
import com.doomsdayclient.setting.ColorSetting;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.io.NativeByteBufferHelper;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSFA;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSQA;
import net.minecraft.obf.MC_CLASSRA;
import net.minecraft.obf.MC_CLASSlB;
import org.lwjgl.opengl.GL11C;
import org.lwjgl.system.MemoryUtil;

public class VertexBufferRenderer1_21_5 extends VertexBufferRenderer {
  public MeshVertexFormats meshVertexFormats;
  public int index;
  public static MC_CLASSMA mcMA = MC_CLASSMA.MC_METHODPA();
  public ByteBuffer byteBuffer;
  public long address;
  public long handle;
  public long timestamp;
  public long startTime;
  public ByteBuffer byteBuffer2;
  public long lastTime;
  public long duration;
  public long pointer;
  public int count;
  public int size;
  public boolean active;
  public long windowHandle;
  public long seed;
  public int length;
  public int capacity;
  public boolean visible;
  public boolean initialized;
  public VertexAttributeMode[] vertexAttributeModes;
  public ClientSessionStateAdapter clientSessionStateAdapter;
  public boolean running;
  private MC_CLASSDA mcDA = PoseStack1_21_5.MC_DA2;
  private MC_CLASSFA mcFA = this.mcDA.MC_METHODDA();
  public int offset = -1;
  public boolean loaded;

  public Object buildObject() {
    return this.getMcHA();
  }

  public Object createObject() {
    return this.readMcHA();
  }

  public Object getMcDA() {
    return this.mcDA;
  }

  public Object getMcFA() {
    return this.mcFA;
  }

  public Object computeObject() {
    return mcMA.MC_METHODQA();
  }

  public MC_CLASSHA getMcHA() {
    ((Buffer) this.byteBuffer).limit((int) (this.startTime - this.timestamp));
    return this.mcFA.MC_METHODFA(this.byteBuffer);
  }

  public MC_CLASSHA readMcHA() {
    ((Buffer) this.byteBuffer2).limit(this.size << 2);
    return this.mcFA.MC_METHODNA(this.byteBuffer2);
  }

  @Override
  public void execute() {}

  @Override
  public void tick() {}

  @Override
  public void update() {}

  @Override
  public void applyModuleSessionAdapt(
      ModuleSessionAdapter clientSessionStateAdapter2,
      MeshVertexFormats meshVertexFormats2,
      VertexAttributeMode... vertexAttributeModes2) {
    this.count = 0;
    this.size = 0;
    this.active = false;
    this.vertexAttributeModes = vertexAttributeModes2;
    this.clientSessionStateAdapter = (ClientSessionStateAdapter) clientSessionStateAdapter2;
    this.capacity = 0;

    for (VertexAttributeMode vertexAttributeMode : vertexAttributeModes2) {
      this.capacity = this.capacity + vertexAttributeMode.count;
    }

    this.meshVertexFormats = meshVertexFormats2;
    this.index = this.capacity * meshVertexFormats2.index;
    this.byteBuffer = NativeByteBufferHelper.getByteBuffer(this.index << 8 << 2);
    this.startTime = MemoryUtil.memAddress0(this.byteBuffer);
    this.address = this.startTime;
    this.timestamp = this.startTime;
    this.handle = this.address + this.byteBuffer.capacity();
    this.byteBuffer2 = NativeByteBufferHelper.getByteBuffer(meshVertexFormats2.index << 9 << 2);
    this.lastTime = MemoryUtil.memAddress0(this.byteBuffer2);
    this.pointer = this.lastTime;
    this.duration = this.lastTime + this.byteBuffer2.capacity();
    this.reset7();
    this.running = true;
  }

  private final void reset7() {
    if (this.meshVertexFormats == MeshVertexFormats.MESH_VERTEX_FORMATS) {
      if (this.vertexAttributeModes == VertexAttributeMode.VALUES3
          || this.vertexAttributeModes == VertexAttributeMode.VALUES) {
        this.mcDA = PoseStack1_21_5.MC_DA13;
      }
    } else if (this.meshVertexFormats == MeshVertexFormats.MESH_VERTEX_FORMATS2) {
      if (this.vertexAttributeModes == VertexAttributeMode.VALUES3
          || this.vertexAttributeModes == VertexAttributeMode.VALUES) {
        this.mcDA = PoseStack1_21_5.MC_DA10;
      } else if (this.vertexAttributeModes == VertexAttributeMode.VALUES2
          || this.vertexAttributeModes == VertexAttributeMode.VALUES2) {
        this.mcDA = PoseStack1_21_5.MC_DA11;
      } else if (this.vertexAttributeModes == VertexAttributeMode.VALUES6
          || this.vertexAttributeModes == VertexAttributeMode.VALUES5) {
        this.mcDA = PoseStack1_21_5.MC_DA9;
      }
    }

    this.mcFA = this.mcDA.MC_METHODDA();
  }

  @Override
  public final VertexAttributeMode[] getVertexAttributeModes() {
    return this.vertexAttributeModes;
  }

  @Override
  public final void setVertexAttributeModArray(VertexAttributeMode... vertexAttributeModes2) {
    if (this.vertexAttributeModes != vertexAttributeModes2) {
      if (this.running) {
        this.capacity = 0;

        for (VertexAttributeMode vertexAttributeMode : vertexAttributeModes2) {
          this.capacity = this.capacity + vertexAttributeMode.count;
        }

        this.vertexAttributeModes = vertexAttributeModes2;
        this.reset7();
      }
    }
  }

  @Override
  public void reset6() {}

  @Override
  public void reset2() {
    if (!MC_CLASSKA.MC_METHODJB()) {
      DrawContextHelper.applyDeferredRenderTask(new MeshDrawTask(this));
    } else {
      this.reset6();
    }

    this.running = false;
  }

  @Override
  public void clearState() {
    if (!this.visible && !this.initialized) {
      this.visible = true;
      this.length = this.size;
      this.windowHandle = this.pointer + ((long) this.size << 2);
      this.seed = this.startTime;
    } else {
      throw new ClientIllegalStateException(StringTable.STR_STARTCACHE_CALLED_WHILE_ALREADY_CA);
    }
  }

  @Override
  public MeshRenderTarget getMeshRenderTarget() {
    if (!this.visible) {
      throw new ClientIllegalStateException(StringTable.STR_ENDCACHE_CALLED_WHILE_NOT_CACHING);
    } else {
      this.visible = false;
      return this.size == 0 ? null : null;
    }
  }

  @Override
  public VertexDrawCallback createVertexDrawCallback(double doubleValue, double doubleValue2) {
    if (!this.visible) {
      throw new ClientIllegalStateException(StringTable.STR_ENDCACHE_CALLED_WHILE_NOT_CACHING);
    } else {
      this.visible = false;
      return this.size == 0 ? null : null;
    }
  }

  @Override
  public void reset3() {
    if (this.running) {
      if (this.active) {
        throw new ClientIllegalStateException(StringTable.STR_MESH_BEGIN_CALLED_WHILE_ALREADY_BU);
      } else {
        if (super.fastArrayList.getIndex() > 0) {
          long handle2 = this.address;
          long address2 = this.lastTime;

          for (int index2 = 0; index2 < super.fastArrayList.getIndex(); index2++) {
            MeshRenderTarget vulkanVertexRenderer;
            if ((vulkanVertexRenderer = (MeshRenderTarget) super.fastArrayList.getObject(index2))
                instanceof VulkanVertexRenderer) {
              VulkanVertexRenderer vulkanVertexRenderer2;
              int offset2 =
                  (vulkanVertexRenderer2 = (VulkanVertexRenderer) vulkanVertexRenderer).offset;
              if (vulkanVertexRenderer2.handle != handle2) {
                MemoryUtil.memCopy(vulkanVertexRenderer2.handle, handle2, offset2);
                vulkanVertexRenderer2.handle = handle2;
              }

              handle2 += offset2;
              offset2 = vulkanVertexRenderer2.index << 2;
              if (vulkanVertexRenderer2.address != address2) {
                MemoryUtil.memCopy(vulkanVertexRenderer2.address, address2, offset2);
                vulkanVertexRenderer2.address = address2;
              }

              address2 += offset2;
            }
          }

          this.timestamp = handle2;
          this.pointer = address2;
        } else {
          this.timestamp = this.address;
          this.pointer = this.lastTime;
        }

        this.startTime = this.timestamp;
        this.count = 0;
        this.size = 0;
        this.active = true;
      }
    }
  }

  public VertexBufferRenderer1_21_5 append(float floatValue, float floatValue2, float floatValue3) {
    long startTime2 = this.startTime;
    MemoryUtil.memPutFloat(this.startTime, floatValue);
    MemoryUtil.memPutFloat(startTime2 + 4L, floatValue2);
    MemoryUtil.memPutFloat(startTime2 + 8L, floatValue3);
    this.startTime += 12L;
    return this;
  }

  public VertexBufferRenderer1_21_5 append(float floatValue, float floatValue2) {
    long startTime2 = this.startTime;
    MemoryUtil.memPutFloat(this.startTime, floatValue);
    MemoryUtil.memPutFloat(startTime2 + 4L, floatValue2);
    this.startTime += 8L;
    return this;
  }

  public VertexBufferRenderer1_21_5 append(
      double floatValue, double floatValue2, double floatValue3) {
    long startTime2 = this.startTime;
    MemoryUtil.memPutFloat(this.startTime, (float) floatValue);
    MemoryUtil.memPutFloat(startTime2 + 4L, (float) floatValue2);
    MemoryUtil.memPutFloat(startTime2 + 8L, (float) floatValue3);
    this.startTime += 12L;
    return this;
  }

  public VertexBufferRenderer1_21_5 append(double floatValue, double floatValue2) {
    long startTime2 = this.startTime;
    MemoryUtil.memPutFloat(this.startTime, (float) floatValue);
    MemoryUtil.memPutFloat(startTime2 + 4L, (float) floatValue2);
    this.startTime += 8L;
    return this;
  }

  @Override
  public VertexBufferRenderer createVertexBufferRender(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    long startTime2 = this.startTime;
    MemoryUtil.memPutFloat(this.startTime, floatValue);
    MemoryUtil.memPutFloat(startTime2 + 4L, floatValue2);
    MemoryUtil.memPutFloat(startTime2 + 8L, floatValue);
    MemoryUtil.memPutFloat(startTime2 + 12L, floatValue2);
    this.startTime += 16L;
    return this;
  }

  @Override
  public VertexBufferRenderer getVertexBufferRender(ColorSetting colorSetting) {
    MemoryUtil.memPutInt(this.startTime, colorSetting.height);
    this.startTime += 4L;
    return this;
  }

  public VertexBufferRenderer1_21_5 appendPackedColorUtil(PackedColorUtil packedColorUtil) {
    MemoryUtil.memPutInt(this.startTime, packedColorUtil.size);
    this.startTime += 4L;
    return this;
  }

  @Override
  public VertexBufferRenderer getVertexBufferRender(int intValue) {
    MemoryUtil.memPutInt(this.startTime, intValue);
    this.startTime += 4L;
    return this;
  }

  @Override
  public int getInt() {
    return this.count++;
  }

  @Override
  public void applyInt(int intValue, int intValue2) {
    long longValue;
    MemoryUtil.memPutInt(longValue = this.pointer + ((long) this.size << 2), intValue);
    MemoryUtil.memPutInt(longValue + 4L, intValue2);
    this.size += 2;
    this.reset4();
  }

  @Override
  public void applyInt(int intValue, int intValue2, int intValue3, int intValue4) {
    long longValue;
    MemoryUtil.memPutInt(longValue = this.pointer + ((long) this.size << 2), intValue);
    MemoryUtil.memPutInt(longValue + 4L, intValue2);
    MemoryUtil.memPutInt(longValue + 8L, intValue3);
    MemoryUtil.memPutInt(longValue + 12L, intValue3);
    MemoryUtil.memPutInt(longValue + 16L, intValue4);
    MemoryUtil.memPutInt(longValue + 20L, intValue);
    this.size += 6;
    this.reset4();
  }

  @Override
  public void applyInt(int intValue, int intValue2, int intValue3) {
    long longValue;
    MemoryUtil.memPutInt(longValue = this.pointer + ((long) this.size << 2), intValue);
    MemoryUtil.memPutInt(longValue + 4L, intValue2);
    MemoryUtil.memPutInt(longValue + 8L, intValue3);
    this.size += 3;
    this.reset4();
  }

  @Override
  public void reset4() {
    if (this.startTime + 10 * this.capacity >= this.handle) {
      int intValue = (int) (this.startTime - this.address);
      int total;
      if ((total = this.byteBuffer.capacity() * 3 / 2) % this.index != 0) {
        total += total % this.index;
      }

      ByteBuffer byteBuffer3 = NativeByteBufferHelper.getByteBuffer(total);
      MemoryUtil.memCopy(
          MemoryUtil.memAddress0(this.byteBuffer), MemoryUtil.memAddress0(byteBuffer3), intValue);
      this.byteBuffer = byteBuffer3;
      long address2 = MemoryUtil.memAddress0(this.byteBuffer);

      for (int index2 = 0; index2 < super.fastArrayList.getIndex(); index2++) {
        MeshRenderTarget vulkanVertexRenderer;
        if ((vulkanVertexRenderer = (MeshRenderTarget) super.fastArrayList.getObject(index2))
            instanceof VulkanVertexRenderer) {
          VulkanVertexRenderer vulkanVertexRenderer2;
          long difference =
              (vulkanVertexRenderer2 = (VulkanVertexRenderer) vulkanVertexRenderer).handle
                  - this.address;
          vulkanVertexRenderer2.handle = address2 + difference;
        }
      }

      this.seed = address2 + (this.seed - this.address);
      this.timestamp = address2 + (this.timestamp - this.address);
      this.address = address2;
      this.handle = this.address + this.byteBuffer.capacity();
      this.startTime = this.address + intValue;
    }

    if (this.pointer + (this.size << 2) * 10 >= this.duration) {
      int intValue2 = (int) (this.pointer + ((long) this.size << 2) - this.lastTime);
      int total2;
      if ((total2 = this.byteBuffer2.capacity() * 3 / 2) % this.meshVertexFormats.index != 0) {
        total2 += total2 % (this.meshVertexFormats.index << 2);
      }

      ByteBuffer byteBuffer22 = NativeByteBufferHelper.getByteBuffer(total2);
      MemoryUtil.memCopy(
          MemoryUtil.memAddress0(this.byteBuffer2),
          MemoryUtil.memAddress0(byteBuffer22),
          intValue2);
      this.byteBuffer2 = byteBuffer22;
      long lastTime2 = MemoryUtil.memAddress0(this.byteBuffer2);

      for (int index3 = 0; index3 < super.fastArrayList.getIndex(); index3++) {
        MeshRenderTarget vulkanVertexRenderer3;
        if ((vulkanVertexRenderer3 = (MeshRenderTarget) super.fastArrayList.getObject(index3))
            instanceof VulkanVertexRenderer) {
          VulkanVertexRenderer vulkanVertexRenderer4;
          long difference2 =
              (vulkanVertexRenderer4 = (VulkanVertexRenderer) vulkanVertexRenderer3).address
                  - this.lastTime;
          vulkanVertexRenderer4.address = lastTime2 + difference2;
        }
      }

      this.windowHandle = lastTime2 + (this.windowHandle - this.lastTime);
      this.pointer = lastTime2 + (this.pointer - this.lastTime);
      this.lastTime = lastTime2;
      this.duration = this.lastTime + this.byteBuffer2.capacity();
    }
  }

  @Override
  public void reset5() {
    if (this.active && this.running) {
      this.active = false;
    }
  }

  @Override
  public void refresh() {
    if (this.loaded) {
      if (mcMA.MC_METHODBE() == null || !(mcMA.MC_METHODBE() instanceof MC_CLASSlB)) {
        this.applyModuleSessionAdapt(
            this.clientSessionStateAdapter, this.meshVertexFormats, this.vertexAttributeModes);
        ClientLog.setProtectedCharSeque(StringTable.STR_INIT_MESH);
        this.loaded = false;
        return;
      }
    } else if (mcMA.MC_METHODBE() != null && mcMA.MC_METHODBE() instanceof MC_CLASSlB) {
      this.loaded = true;
      this.execute2();
      ClientLog.setProtectedCharSeque(StringTable.STR_RELEASE_MESH);
    }
  }

  @Override
  public void setInt(int offset2) {
    this.offset = offset2;
    DrawContextHelper.updateInt(0, offset2);
  }

  public void applyVulkanVertexMeshPa(VulkanVertexMeshPass vulkanVertexMeshPass, boolean flag) {
    if (this.running) {
      ;
    }
  }

  @Override
  public boolean isVisible() {
    return this.active;
  }

  public void dispatch() {}

  @Override
  public void setObject(Object object) {}

  public void setMeshRenderTarget(MeshRenderTarget meshRenderTarget) {
    super.fastArrayList.containsObject(meshRenderTarget);
  }

  @Override
  public void applyObject(Object value, Object value2) {}

  @Override
  public Object getObject() {
    return null;
  }

  @Override
  public Object readObject() {
    return null;
  }

  @Override
  public void onUpdate() {
    if (this.isVisible()) {
      this.reset5();
    }

    if (this.size != 0) {
      MC_CLASSHA object = (MC_CLASSHA) this.buildObject();
      MC_CLASSHA gpuBuffer = (MC_CLASSHA) this.createObject();
      MC_CLASSNA renderTarget = (MC_CLASSNA) this.computeObject();
      if (this.meshVertexFormats == MeshVertexFormats.MESH_VERTEX_FORMATS) {
        GL11C.glEnable(2848);
        GL11C.glLineWidth(1.0F);
      }

      MC_CLASSRA renderPass;
      (renderPass =
              MC_CLASSKA
                  .MC_METHODRA()
                  .MC_METHODSA()
                  .MC_METHODVA(
                      renderTarget.MC_METHODTA(),
                      OptionalInt.empty(),
                      renderTarget.MC_FIELDHA ? renderTarget.MC_METHODUA() : null,
                      OptionalDouble.empty()))
          .MC_METHODWA((MC_CLASSDA) this.getMcDA());
      renderPass.MC_METHODyA("ProjMat", MC_CLASSKA.MC_METHODxA());
      renderPass.MC_METHODyA("ModelViewMat", MC_CLASSKA.MC_METHODzA());
      renderPass.MC_METHOD2A("ColorModulator", MC_CLASSKA.MC_METHOD1A());
      MC_CLASSQA shaderTexture;
      if ((this.getMcFA() == MC_CLASSGA.MC_FIELDBA || this.getMcFA() == MC_CLASSGA.MC_FIELDDA)
          && (shaderTexture = MC_CLASSKA.MC_METHODaA(0)) != null) {
        renderPass.MC_METHODbA("Sampler0", shaderTexture);
      }

      renderPass.MC_METHODXA(0, object);
      renderPass.MC_METHODcA(gpuBuffer, MC_CLASSLA.MC_FIELDLA);
      renderPass.MC_METHODdA(0, this.size);
      renderPass.MC_METHODeA();
    }
  }
}
