package com.doomsdayclient.render;

import com.doomsdayclient.exception.ClientIllegalStateException;
import com.doomsdayclient.text.StringTable;
import net.minecraft.obf.MC_CLASSKF;
import net.minecraft.obf.MC_CLASSuC;

public class GlDeviceProbe extends RenderDeviceProbe {
  @Override
  public int getInt() {
    MC_CLASSuC gpuDevice;
    if ((gpuDevice = MC_CLASSKF.MC_METHODFU()) == null) {
      throw new ClientIllegalStateException(StringTable.STR_RENDER_DEVICE_IS_NOT_CREATED);
    } else {
      String text = gpuDevice.MC_METHODxT().MC_METHODGU();
      if (StringTable.STR_VULKAN2.readString().equals(text)) {
        return 2;
      } else {
        return StringTable.STR_OPENGL.readString().equals(text) ? 1 : 3;
      }
    }
  }
}
