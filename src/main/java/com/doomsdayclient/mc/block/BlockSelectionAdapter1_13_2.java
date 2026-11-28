package com.doomsdayclient.mc.block;

import com.doomsdayclient.gui.component.picker.BlockEntryResolver;
import com.doomsdayclient.text.ProtectedString;
import net.minecraft.obf.MC_CLASSWA;
import net.minecraft.obf.MC_CLASSmA;

public class BlockSelectionAdapter1_13_2 implements BlockEntryResolver {
  public ProtectedString protectedString;
  public MC_CLASSWA mcWA;
  public boolean enabled;
  public MC_CLASSmA mcmA;
  public int index;
  public int count;
  public int size;
  public int length;

  public BlockSelectionAdapter1_13_2(MC_CLASSWA mcWA2, MC_CLASSmA mcmA2, int index2, int count2) {
    this.mcmA = mcmA2;
    this.mcWA = mcWA2;
    this.index = index2;
    this.count = count2;
  }

  @Override
  public ProtectedString getProtectedString() {
    return this.protectedString;
  }

  public float getFloat() {
    return this.index;
  }

  public float readFloat() {
    return this.count;
  }

  public boolean isEnabled() {
    return this.enabled;
  }

  public void setEnabled(boolean enabled2) {
    this.enabled = enabled2;
  }

  public MC_CLASSWA getMcWA() {
    return this.mcWA;
  }

  @Override
  public Object getMc_A() {
    return this.mcmA;
  }
}
