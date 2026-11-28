package com.doomsdayclient;

import com.doomsdayclient.gui.component.picker.ItemEntryResolver;
import com.doomsdayclient.text.ProtectedString;
import net.minecraft.obf.MC_CLASS6C;
import net.minecraft.obf.MC_CLASS_A;

public class MinecraftVersionEntryHandler1_17 implements ItemEntryResolver {
  public ProtectedString protectedString;
  public boolean enabled;
  private final MinecraftVersionEntry minecraftVersionEntry;
  public int index;
  public int count;
  public int size;
  public int length;

  public MinecraftVersionEntryHandler1_17(MC_CLASS6C item, int index2, int count2) {
    this.minecraftVersionEntry = MinecraftVersionEntry.getMinecraftVersionEn(item);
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

  public MC_CLASS_A getMc_A() {
    return (MC_CLASS_A) this.minecraftVersionEntry.getMc_A();
  }
}
