package com.doomsdayclient.render.mesh;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.helper.ClientSessionStateAdapter;
import com.doomsdayclient.module.helper.ModuleSessionAdapter;
import com.doomsdayclient.render.matrix.PoseStackOps;
import com.doomsdayclient.render.matrix.PoseStackProvider;
import com.doomsdayclient.render.pipeline.DrawContextHelper;
import com.doomsdayclient.render.shader.PositionColorPipeline;
import com.doomsdayclient.render.shader.PositionColorQuadFormat;
import com.doomsdayclient.render.shader.PositionTexColorVertexFormat;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.io.NativeByteBufferHelper;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import net.minecraft.obf.MC_CLASS2A;
import net.minecraft.obf.MC_CLASS5A;
import net.minecraft.obf.MC_CLASS7A;
import net.minecraft.obf.MC_CLASS7B;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSeC;
import net.minecraft.obf.MC_CLASSjB;
import net.minecraft.obf.MC_CLASSzA;
import org.lwjgl.opengl.GL15C;
import org.lwjgl.system.MemoryUtil;

public abstract class GlVertexBufferRenderer1_19_3 extends GlVertexBufferRenderer {
  public MC_CLASSzA mczA;
  public static MC_CLASSLA mcLA = MC_CLASSLA.MC_METHODBA();
  public boolean ready;
  public static boolean cancelled = false;
  private static boolean dirty = true;

  @Override
  public void execute() {
    this.setObject(PositionColorPipeline.createObject());
    if (ClientState.running) {
      Object value = DrawContextHelper.createObject();
      DrawContextHelper.setObject4(PositionColorPipeline.buildObject());
      PoseStackOps poseStackOps;
      (poseStackOps =
              PoseStackProvider.computePoseStackOps(MC_CLASS5A.MC_FIELDjA, MC_CLASS7A.MC_FIELDFC))
          .createPoseStackOps(0.0F, 0.0F, 0.0F)
          .createPoseStackOps(0, 0, 0, 0)
          .execute();
      poseStackOps.createPoseStackOps(0.0F, 0.0F, 0.0F).createPoseStackOps(0, 0, 0, 0).execute();
      poseStackOps.createPoseStackOps(0.0F, 0.0F, 0.0F).createPoseStackOps(0, 0, 0, 0).execute();
      poseStackOps.createPoseStackOps(0.0F, 0.0F, 0.0F).createPoseStackOps(0, 0, 0, 0).execute();
      PoseStackProvider.resetState();
      DrawContextHelper.setObject4(value);
    }
  }

  @Override
  public void tick() {
    this.setObject(PositionTexColorVertexFormat.createObject());
    if (ClientState.running) {
      Object value = DrawContextHelper.createObject();
      DrawContextHelper.setObject4(PositionTexColorVertexFormat.buildObject());
      PoseStackOps poseStackOps;
      (poseStackOps =
              PoseStackProvider.computePoseStackOps(MC_CLASS5A.MC_FIELDjA, MC_CLASS7A.MC_FIELDkA))
          .createPoseStackOps(0.0F, 0.0F, 0.0F)
          .createPoseStackOps(0.0F, 0.0F)
          .createPoseStackOps(0, 0, 0, 0)
          .execute();
      poseStackOps
          .createPoseStackOps(0.0F, 0.0F, 0.0F)
          .createPoseStackOps(0.0F, 0.0F)
          .createPoseStackOps(0, 0, 0, 0)
          .execute();
      poseStackOps
          .createPoseStackOps(0.0F, 0.0F, 0.0F)
          .createPoseStackOps(0.0F, 0.0F)
          .createPoseStackOps(0, 0, 0, 0)
          .execute();
      poseStackOps
          .createPoseStackOps(0.0F, 0.0F, 0.0F)
          .createPoseStackOps(0.0F, 0.0F)
          .createPoseStackOps(0, 0, 0, 0)
          .execute();
      PoseStackProvider.resetState();
      DrawContextHelper.setObject4(value);
    }
  }

  @Override
  public void update() {
    this.setObject(PositionColorQuadFormat.createObject());
    if (ClientState.running) {
      Object value = DrawContextHelper.createObject();
      DrawContextHelper.setObject4(PositionColorQuadFormat.buildObject());
      PoseStackOps poseStackOps;
      (poseStackOps =
              PoseStackProvider.computePoseStackOps(MC_CLASS5A.MC_FIELDjA, MC_CLASS7A.MC_FIELDDC))
          .createPoseStackOps(0.0F, 0.0F, 0.0F)
          .createPoseStackOps(0.0F, 0.0F)
          .execute();
      poseStackOps.createPoseStackOps(0.0F, 0.0F, 0.0F).createPoseStackOps(0.0F, 0.0F).execute();
      poseStackOps.createPoseStackOps(0.0F, 0.0F, 0.0F).createPoseStackOps(0.0F, 0.0F).execute();
      poseStackOps.createPoseStackOps(0.0F, 0.0F, 0.0F).createPoseStackOps(0.0F, 0.0F).execute();
      PoseStackProvider.resetState();
      DrawContextHelper.setObject4(value);
    }
  }

  @Override
  public void applyModuleSessionAdapt(
      ModuleSessionAdapter clientSessionStateAdapter2,
      MeshVertexFormats meshVertexFormats2,
      VertexAttributeMode... vertexAttributeModes2) {
    this.setObject(PositionColorPipeline.createObject());
    render();
    super.capacity = 0;
    super.offset = 0;
    super.visible = false;
    super.vertexAttributeModes = vertexAttributeModes2;
    super.clientSessionStateAdapter = (ClientSessionStateAdapter) clientSessionStateAdapter2;
    super.ticks = 0;

    for (VertexAttributeMode vertexAttributeMode : vertexAttributeModes2) {
      super.ticks = super.ticks + vertexAttributeMode.count;
    }

    super.meshVertexFormats = meshVertexFormats2;
    super.index = super.ticks * meshVertexFormats2.index;
    super.byteBuffer = NativeByteBufferHelper.getByteBuffer(super.index << 8 << 2);
    super.startTime = MemoryUtil.memAddress0(super.byteBuffer);
    super.address = super.startTime;
    super.handle = super.startTime;
    super.timestamp = super.address + super.byteBuffer.capacity();
    super.byteBuffer2 = NativeByteBufferHelper.getByteBuffer(meshVertexFormats2.index << 9 << 2);
    super.lastTime = MemoryUtil.memAddress0(super.byteBuffer2);
    super.duration = super.lastTime;
    super.pointer = super.lastTime + super.byteBuffer2.capacity();
    super.count = MC_CLASS7B.MC_METHODXF();
    this.applyInt(super.count);
    super.size = this.readInt();
    this.onInt(super.size);
    super.length = this.readInt();
    this.writeInt(super.length);
    if (vertexAttributeModes2 == VertexAttributeMode.VALUES3
        || vertexAttributeModes2 == VertexAttributeMode.VALUES3) {
      MC_CLASS7A.MC_FIELDFC.MC_METHODYF();
    } else if (vertexAttributeModes2 == VertexAttributeMode.VALUES2
        || vertexAttributeModes2 == VertexAttributeMode.VALUES4) {
      MC_CLASS7A.MC_FIELDDC.MC_METHODYF();
    } else if (vertexAttributeModes2 != VertexAttributeMode.VALUES5
        && vertexAttributeModes2 != VertexAttributeMode.VALUES6) {
      int total = 0;

      for (int vertexAttributeModeIndex = 0;
          vertexAttributeModeIndex < vertexAttributeModes2.length;
          vertexAttributeModeIndex++) {
        VertexAttributeMode vertexAttributeMode2 = vertexAttributeModes2[vertexAttributeModeIndex];
        this.setInt2(vertexAttributeModeIndex);
        this.applyInt(
            vertexAttributeModeIndex,
            vertexAttributeMode2.index,
            vertexAttributeMode2.getInt(),
            vertexAttributeMode2.enabled,
            super.ticks,
            total);
        total += vertexAttributeMode2.count;
      }
    } else {
      MC_CLASS7A.MC_FIELDkA.MC_METHODYF();
    }

    this.applyInt(0);
    this.onInt(0);
    this.writeInt(0);
    super.loaded = true;
  }

  @Override
  public final void setVertexAttributeModArray(VertexAttributeMode... vertexAttributeModes2) {
    if (super.vertexAttributeModes != vertexAttributeModes2) {
      if (super.loaded) {
        render();
        this.applyInt(super.count);
        this.onInt(super.size);
        this.writeInt(super.length);
        super.ticks = 0;

        for (VertexAttributeMode vertexAttributeMode : vertexAttributeModes2) {
          super.ticks = super.ticks + vertexAttributeMode.count;
        }

        if (vertexAttributeModes2 == VertexAttributeMode.VALUES3
            || vertexAttributeModes2 == VertexAttributeMode.VALUES3) {
          MC_CLASS7A.MC_FIELDFC.MC_METHODYF();
        } else if (vertexAttributeModes2 == VertexAttributeMode.VALUES2
            || vertexAttributeModes2 == VertexAttributeMode.VALUES4) {
          MC_CLASS7A.MC_FIELDDC.MC_METHODYF();
        } else if (vertexAttributeModes2 != VertexAttributeMode.VALUES5
            && vertexAttributeModes2 != VertexAttributeMode.VALUES6) {
          int total = 0;

          for (int vertexAttributeModIndex = 0;
              vertexAttributeModIndex < vertexAttributeModes2.length;
              vertexAttributeModIndex++) {
            VertexAttributeMode vertexAttributeMode2 =
                vertexAttributeModes2[vertexAttributeModIndex];
            this.setInt2(vertexAttributeModIndex);
            this.applyInt(
                vertexAttributeModIndex,
                vertexAttributeMode2.index,
                vertexAttributeMode2.getInt(),
                vertexAttributeMode2.enabled,
                super.ticks,
                total);
            total += vertexAttributeMode2.count;
          }
        } else {
          MC_CLASS7A.MC_FIELDkA.MC_METHODYF();
        }

        super.vertexAttributeModes = vertexAttributeModes2;
        this.applyInt(0);
        this.onInt(0);
        this.writeInt(0);
      }
    }
  }

  @Override
  public void refresh() {
    if (this.ready) {
      if (mcLA.MC_METHODZF() == null || !(mcLA.MC_METHODZF() instanceof MC_CLASSeC)) {
        this.applyModuleSessionAdapt(
            super.clientSessionStateAdapter, super.meshVertexFormats, super.vertexAttributeModes);
        ClientLog.setProtectedCharSeque(StringTable.STR_INIT_MESH);
        this.ready = false;
        return;
      }
    } else if (mcLA.MC_METHODZF() != null && mcLA.MC_METHODZF() instanceof MC_CLASSeC) {
      this.ready = true;
      this.execute2();
      ClientLog.setProtectedCharSeque(StringTable.STR_RELEASE_MESH);
    }
  }

  @Override
  public void reset7() {
    if (this.mczA != null) {
      if (super.color != -1) {
        int color2 = super.color;
        String text = "Sampler0";
        MC_CLASSzA mczA2 = this.mczA;
        DrawContextHelper.updateObject(mczA2, text, color2);
      }

      try {
        if (this.mczA.MC_FIELDHC != null) {
          if (cancelled) {
            FloatBuffer floatBuffer;
            (floatBuffer = this.mczA.MC_FIELDHC.MC_METHODaF()).position(0);
            floatBuffer.put(FLOATS);
            ((Buffer) floatBuffer).position(0);
          } else {
            try {
              this.mczA.MC_FIELDHC.MC_METHODbF(FLOATS);
            } catch (Throwable exception) {
              cancelled = true;
              FloatBuffer floatBuffer2;
              (floatBuffer2 = this.mczA.MC_FIELDHC.MC_METHODaF()).position(0);
              floatBuffer2.put(FLOATS);
              ((Buffer) floatBuffer2).position(0);
            }
          }
        }
      } catch (Throwable exception2) {
      }

      this.applyObject(this.mczA.MC_FIELDIC, this.readObject());
      this.applyObject(this.mczA.MC_FIELDJC, this.getObject());
      this.mczA.MC_METHODcF();
    }
  }

  @Override
  public void setObject(Object mczA2) {
    this.mczA = (MC_CLASSzA) mczA2;
  }

  @Override
  public void applyInt(int intValue) {
    MC_CLASS7B.MC_METHODdF(intValue);
    if (dirty && super.clientSessionStateAdapter.memberAccessorBase26 != null) {
      super.clientSessionStateAdapter.memberAccessorBase26.writeObject(MC_CLASSjB.class, null);
    }
  }

  @Override
  public void onInt(int intValue) {
    MC_CLASS7B.MC_METHODeF(34962, intValue);
  }

  @Override
  public int readInt() {
    return MC_CLASS7B.MC_METHODfF();
  }

  @Override
  public void writeInt(int intValue) {
    if (intValue != 0) {
      height = width;
      MC_CLASS7B.MC_METHODeF(34963, intValue);
    } else {
      MC_CLASS7B.MC_METHODeF(34963, height);
    }
  }

  @Override
  public void updateInt(int intValue) {
    MC_CLASS7B.MC_METHODgF(intValue);
  }

  @Override
  public void setInt2(int int2) {
    MC_CLASS7B.MC_METHODhF(int2);
  }

  @Override
  public void applyInt(
      int intValue, int intValue2, int intValue3, boolean flag, int intValue4, long longValue) {
    MC_CLASS7B.MC_METHODiF(intValue, intValue2, intValue3, flag, intValue4, longValue);
  }

  @Override
  public void setInt3(int int3) {
    MC_CLASS7B.MC_METHODjF(int3);
  }

  @Override
  public void render(int intValue, long longValue, int intValue2, int intValue3) {
    if (ClientState.cancelled) {
      MC_CLASS2A.MC_METHODkF(intValue, MemoryUtil.memByteBuffer(longValue, intValue2), intValue3);
    } else {
      GL15C.nglBufferData(intValue, intValue2, longValue, intValue3);
    }
  }

  @Override
  public void updateInt(int intValue, int intValue2, int intValue3) {
    MC_CLASS7B.MC_METHODlF(intValue, intValue2, intValue3, 0L);
  }

  @Override
  public void dispatch() {
    this.mczA.MC_METHODmF();
  }
}
