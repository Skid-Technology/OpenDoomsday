package com.doomsdayclient.platform.probe;

import net.minecraft.SharedConstants;

public final class WorldVersionProbe extends WorldVersionClassMetadata {
  @Override
  public final String getString() {
    return SharedConstants.getCurrentVersion().name();
  }
}
