package com.doomsdayclient.mc.render;

import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSmF;
import net.minecraft.obf.MC_CLASSnA;

public class PerspectiveViewAccess {
  private final short port;
  private final MC_CLASSnA mcnA;
  private MC_CLASSmF mcmF;

  public PerspectiveViewAccess(MC_CLASSmF mcmF2, short port2, MC_CLASSnA mcnA2) {
    this.port = port2;
    this.mcnA = mcnA2;
    this.mcmF = mcmF2;
  }

  private MC_CLASSkA createMckA(int intValue, int intValue2, int intValue3) {
    return new MC_CLASSkA(
        (this.mcmF.MC_FIELDLJ << 4) + intValue, intValue2, (this.mcmF.MC_FIELDMJ << 4) + intValue3);
  }

  public MC_CLASSkA getMckA() {
    return new MC_CLASSkA(
        this.createMckA(this.port >> 12 & 15, this.port & 255, this.port >> 8 & 15));
  }

  public short getPort() {
    return this.port;
  }

  public MC_CLASSnA getMcnA() {
    return this.mcnA;
  }
}
