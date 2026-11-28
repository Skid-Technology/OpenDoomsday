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
import net.minecraft.obf.MC_CLASS1A;
import net.minecraft.obf.MC_CLASS3A;
import net.minecraft.obf.MC_CLASS4A;
import net.minecraft.obf.MC_CLASS5B;
import net.minecraft.obf.MC_CLASSBA;
import net.minecraft.obf.MC_CLASSCB;
import net.minecraft.obf.MC_CLASSDB;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASScA;
import net.minecraft.obf.MC_CLASSzA;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL15C;
import org.lwjgl.system.MemoryUtil;

public class GlVertexBufferRenderer1_21_4 extends GlVertexBufferRenderer {
  public MC_CLASSCB mcCB;
  public static MC_CLASSIA mcIA = MC_CLASSIA.MC_METHODDA();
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
              PoseStackProvider.computePoseStackOps(MC_CLASS1A.MC_FIELDZA, MC_CLASS3A.MC_FIELDdB))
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
              PoseStackProvider.computePoseStackOps(MC_CLASS1A.MC_FIELDZA, MC_CLASS3A.MC_FIELDoA))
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
              PoseStackProvider.computePoseStackOps(MC_CLASS1A.MC_FIELDZA, MC_CLASS3A.MC_FIELDbB))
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
    super.count = MC_CLASSzA.MC_METHODhD();
    this.applyInt(super.count);
    super.size = this.readInt();
    this.onInt(super.size);
    super.length = this.readInt();
    this.writeInt(super.length);
    if (vertexAttributeModes2 == VertexAttributeMode.VALUES3
        || vertexAttributeModes2 == VertexAttributeMode.VALUES3) {
      MC_CLASS3A.MC_FIELDdB.MC_METHODiD();
    } else if (vertexAttributeModes2 == VertexAttributeMode.VALUES2
        || vertexAttributeModes2 == VertexAttributeMode.VALUES4) {
      MC_CLASS3A.MC_FIELDbB.MC_METHODiD();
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
      MC_CLASS3A.MC_FIELDoA.MC_METHODiD();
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
          MC_CLASS3A.MC_FIELDdB.MC_METHODiD();
        } else if (vertexAttributeModes2 == VertexAttributeMode.VALUES2
            || vertexAttributeModes2 == VertexAttributeMode.VALUES4) {
          MC_CLASS3A.MC_FIELDbB.MC_METHODiD();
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
          MC_CLASS3A.MC_FIELDoA.MC_METHODiD();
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
      if (mcIA.MC_METHODjD() == null || !(mcIA.MC_METHODjD() instanceof MC_CLASS5B)) {
        this.applyModuleSessionAdapt(
            super.clientSessionStateAdapter, super.meshVertexFormats, super.vertexAttributeModes);
        ClientLog.setProtectedCharSeque(StringTable.STR_INIT_MESH);
        this.ready = false;
        return;
      }
    } else if (mcIA.MC_METHODjD() != null && mcIA.MC_METHODjD() instanceof MC_CLASS5B) {
      this.ready = true;
      this.execute2();
      ClientLog.setProtectedCharSeque(StringTable.STR_RELEASE_MESH);
    }
  }

  @Override
  public void reset7() {
    if (this.mcCB != null) {
      if (super.color != -1) {
        int color2 = super.color;
        String text = "Sampler0";
        MC_CLASSCB mcCB2 = this.mcCB;
        DrawContextHelper.updateObject(mcCB2, text, color2);
      }

      try {
        if (this.mcCB.MC_FIELDgB != null) {
          if (cancelled) {
            FloatBuffer floatBuffer;
            (floatBuffer = this.mcCB.MC_FIELDgB.MC_METHODkD()).position(0);
            floatBuffer.put(FLOATS);
            ((Buffer) floatBuffer).position(0);
          } else {
            try {
              this.mcCB.MC_FIELDgB.MC_METHODlD(FLOATS);
            } catch (Throwable exception) {
              cancelled = true;
              FloatBuffer floatBuffer2;
              (floatBuffer2 = this.mcCB.MC_FIELDgB.MC_METHODkD()).position(0);
              floatBuffer2.put(FLOATS);
              ((Buffer) floatBuffer2).position(0);
            }
          }
        }
      } catch (Throwable exception2) {
      }

      this.applyObject(this.mcCB.MC_FIELDhB, this.readObject());
      this.applyObject(this.mcCB.MC_FIELDiB, this.getObject());
      this.mcCB.MC_METHODPC();
    }
  }

  @Override
  public void setObject(Object mcCB2) {
    this.mcCB = (MC_CLASSCB) mcCB2;
  }

  @Override
  public void applyInt(int intValue) {
    MC_CLASSzA.MC_METHODmD(intValue);
    if (dirty && super.clientSessionStateAdapter.memberAccessorBase26 != null) {
      super.clientSessionStateAdapter.memberAccessorBase26.writeObject(MC_CLASSBA.class, null);
    }
  }

  @Override
  public void onInt(int intValue) {
    MC_CLASSzA.MC_METHODnD(34962, intValue);
  }

  @Override
  public int readInt() {
    return MC_CLASSzA.MC_METHODoD();
  }

  @Override
  public void writeInt(int intValue) {
    if (intValue != 0) {
      height = width;
      MC_CLASSzA.MC_METHODnD(34963, intValue);
    } else {
      MC_CLASSzA.MC_METHODnD(34963, height);
    }
  }

  @Override
  public void updateInt(int intValue) {
    MC_CLASSzA.MC_METHODpD(intValue);
  }

  @Override
  public void setInt2(int int2) {
    MC_CLASSzA.MC_METHODqD(int2);
  }

  @Override
  public void applyInt(
      int intValue, int intValue2, int intValue3, boolean flag, int intValue4, long longValue) {
    MC_CLASSzA.MC_METHODrD(intValue, intValue2, intValue3, flag, intValue4, longValue);
  }

  @Override
  public void setInt3(int int3) {
    MC_CLASSzA.MC_METHODsD(int3);
  }

  @Override
  public void render(int intValue, long longValue, int intValue2, int intValue3) {
    if (ClientState.cancelled) {
      MC_CLASS4A.MC_METHODtD(intValue, MemoryUtil.memByteBuffer(longValue, intValue2), intValue3);
    } else {
      GL15C.nglBufferData(intValue, intValue2, longValue, intValue3);
    }
  }

  @Override
  public void updateInt(int intValue, int intValue2, int intValue3) {
    MC_CLASSzA.MC_METHODuD(intValue, intValue2, intValue3, 0L);
  }

  @Override
  public void dispatch() {
    this.mcCB.MC_METHODQC();
  }

  @Override
  public void applyObject(Object uniform, Object matrix4f) {
    if (matrix4f instanceof Matrix4f) {
      ((MC_CLASSDB) uniform).MC_METHODvD((Matrix4f) matrix4f);
    } else {
      ((MC_CLASSDB) uniform).MC_METHODvD(((MC_CLASScA) matrix4f).MC_METHODwD().MC_METHODxD());
    }
  }

  @Override
  public Object getObject() {
    return MC_CLASS4A.MC_METHOD7B();
  }

  @Override
  public Object readObject() {
    return MC_CLASS4A.MC_METHOD6B();
  }
}
