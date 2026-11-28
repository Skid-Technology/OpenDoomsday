package com.doomsdayclient.mc.block;

import com.doomsdayclient.util.memory.UnsafeMemory;
import net.minecraft.obf.MC_CLASSoA;
import net.minecraft.obf.MC_CLASSqA;

public class BlockPosAccess26_1 extends ModernBlockPosAccess26_3 {
  @Override
  public Object createObject(Object gpuBuffer, int intValue, int intValue2) {
    return ((MC_CLASSqA) gpuBuffer).MC_METHODBE(intValue, intValue2);
  }

  @Override
  public Object createObject(int intValue, int intValue2) {
    return MC_CLASSoA.MC_METHODWA().MC_METHODCD(UnsafeMemory.directBufferUtil, intValue, intValue2);
  }
}
