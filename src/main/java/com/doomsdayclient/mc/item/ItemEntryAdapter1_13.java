package com.doomsdayclient.mc.item;

import com.doomsdayclient.gui.component.picker.ItemEntryResolver;
import com.doomsdayclient.text.ProtectedString;
import net.minecraft.obf.MC_CLASSmA;

public class ItemEntryAdapter1_13 implements ItemEntryResolver {
  public ProtectedString protectedString;
  public boolean enabled;
  public MC_CLASSmA mcmA;
  public int index;
  public int count;
  public int size;
  public int length;

  public ItemEntryAdapter1_13(MC_CLASSmA mcmA2, int index2, int count2) {
    this.mcmA = mcmA2;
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

  @Override
  public boolean isEnabled() {
    return this.enabled;
  }

  public void setEnabled(boolean enabled2) {
    this.enabled = enabled2;
  }

  public MC_CLASSmA getMc_A() {
    return this.mcmA;
  }
}
