package com.doomsdayclient.render;

import com.doomsdayclient.exception.ClientIllegalStateException;
import com.doomsdayclient.text.StringTable;
import net.minecraft.obf.MC_CLASS2C;
import net.minecraft.obf.MC_CLASStC;

public class VulkanDeviceProbe extends RenderDeviceProbe {
  @Override
  public int getInt() {
    MC_CLASStC gpuDevice;
    if ((gpuDevice = MC_CLASS2C.MC_METHODyF()) == null) {
      throw new ClientIllegalStateException(StringTable.STR_RENDER_DEVICE_IS_NOT_CREATED);
    } else {
      String text = gpuDevice.MC_METHODeF().MC_METHODzF();
      if (StringTable.STR_VULKAN2.readString().equals(text)) {
        return 2;
      } else {
        return StringTable.STR_OPENGL.readString().equals(text) ? 1 : 3;
      }
    }
  }
}
