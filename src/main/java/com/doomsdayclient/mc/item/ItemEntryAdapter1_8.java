package com.doomsdayclient.mc.item;

import com.doomsdayclient.gui.component.picker.ItemEntryResolver;
import com.doomsdayclient.text.ProtectedString;
import net.minecraft.obf.MC_CLASSaA;

public class ItemEntryAdapter1_8 implements ItemEntryResolver {
  public ProtectedString protectedString;
  public boolean enabled;
  public MC_CLASSaA mcaA;
  public int index;
  public int count;
  public int size;
  public int length;

  public ItemEntryAdapter1_8(MC_CLASSaA mcaA2, int index2, int count2) {
    this.mcaA = mcaA2;
    this.index = index2;
    this.count = count2;
  }

  public ItemEntryAdapter1_8(MC_CLASSaA mcaA2) {
    this.mcaA = mcaA2;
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

  public boolean hasEnabled() {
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

  @Override
  public boolean isEnabled() {
    return this.enabled;
  }
}
