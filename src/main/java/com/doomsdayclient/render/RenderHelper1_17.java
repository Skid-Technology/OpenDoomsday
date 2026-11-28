package com.doomsdayclient.render;

import com.doomsdayclient.render.mesh.GlVertexBufferRenderer1_19_3;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSUA;
import net.minecraft.obf.MC_CLASSfA;
import net.minecraft.obf.MC_CLASSrB;

public class RenderHelper1_17 extends GlVertexBufferRenderer1_19_3 {
  @Override
  public void applyObject(Object uniform, Object matrix4f) {
    if (matrix4f instanceof MC_CLASSAA) {
      ((MC_CLASSrB) uniform).MC_METHODVE((MC_CLASSAA) matrix4f);
    } else {
      ((MC_CLASSrB) uniform).MC_METHODVE(((MC_CLASSUA) matrix4f).MC_METHODVA().MC_METHODWA());
    }
  }

  @Override
  public Object getObject() {
    return MC_CLASSfA.MC_METHOD6A();
  }

  @Override
  public Object readObject() {
    return MC_CLASSfA.MC_METHODnE();
  }
}
