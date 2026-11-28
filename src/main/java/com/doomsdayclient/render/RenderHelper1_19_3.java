package com.doomsdayclient.render;

import com.doomsdayclient.render.mesh.GlVertexBufferRenderer1_19_3;
import net.minecraft.obf.MC_CLASS0A;
import net.minecraft.obf.MC_CLASS2A;
import net.minecraft.obf.MC_CLASSBB;
import org.joml.Matrix4f;

public class RenderHelper1_19_3 extends GlVertexBufferRenderer1_19_3 {
  @Override
  public void applyObject(Object uniform, Object matrix4f) {
    if (matrix4f instanceof Matrix4f) {
      ((MC_CLASS0A) uniform).MC_METHODUF((Matrix4f) matrix4f);
    } else {
      ((MC_CLASS0A) uniform).MC_METHODUF(((MC_CLASSBB) matrix4f).MC_METHODVF().MC_METHODWF());
    }
  }

  @Override
  public Object getObject() {
    return MC_CLASS2A.MC_METHODqA();
  }

  @Override
  public Object readObject() {
    return MC_CLASS2A.MC_METHODpA();
  }
}
