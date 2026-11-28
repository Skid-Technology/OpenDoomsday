package com.doomsdayclient.mc.block;

import com.doomsdayclient.gui.component.picker.BlockEntryResolver;
import com.doomsdayclient.text.ProtectedString;
import net.minecraft.obf.MC_CLASS8A;
import net.minecraft.obf.MC_CLASSaA;

public class BlockSelectionLegacyEntry implements BlockEntryResolver {
  public ProtectedString protectedString;
  public MC_CLASS8A mc8A;
  public boolean enabled;
  public MC_CLASSaA mcaA;
  public int index;
  public int count;
  public int size;
  public int length;
  public boolean active;

  public BlockSelectionLegacyEntry(
      MC_CLASS8A mc8A2, MC_CLASSaA mcaA2, int index2, int count2, boolean active2) {
    this.mcaA = mcaA2;
    this.mc8A = mc8A2;
    this.index = index2;
    this.count = count2;
    this.active = active2;
  }

  public MC_CLASS8A getMc8A() {
    return this.mc8A;
  }

  public int getInt() {
    try {
      return this.mcaA.MC_METHODXD();
    } catch (Throwable exception) {
      return 0;
    }
  }

  public void setEnabled(boolean enabled2) {
    this.enabled = enabled2;
  }

  public boolean isEnabled() {
    return this.enabled;
  }

  public MC_CLASSaA getMc_A() {
    return this.mcaA;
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

  public boolean hasEnabled() {
    return this.enabled;
  }

  public boolean isActive() {
    return this.active;
  }
}
