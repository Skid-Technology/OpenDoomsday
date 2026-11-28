package com.doomsdayclient.mc.block;

import com.doomsdayclient.util.memory.UnsafeMemory;
import net.minecraft.obf.MC_CLASS2C;
import net.minecraft.obf.MC_CLASS4C;

public class BlockPosAccess26_2 extends ModernBlockPosAccess26_3 {
  @Override
  public Object createObject(Object gpuBuffer, int intValue, int intValue2) {
    return ((MC_CLASS4C) gpuBuffer).MC_METHOD1F(intValue, intValue2);
  }

  @Override
  public Object createObject(int intValue, int intValue2) {
    return MC_CLASS2C.MC_METHODjB().MC_METHOD5F(UnsafeMemory.directBufferUtil, intValue, intValue2);
  }
}
