package com.doomsdayclient;

import com.doomsdayclient.gui.component.picker.BlockEntryResolver;
import com.doomsdayclient.text.ProtectedString;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASSaB;

public class MinecraftVersionEntryAdapter1_17 implements BlockEntryResolver {
  public ProtectedString protectedString;
  public MC_CLASSaB mcaB;
  public boolean enabled;
  private final MinecraftVersionEntry minecraftVersionEntry;
  public int index;
  public int count;
  public int size;
  public int length;

  public MinecraftVersionEntryAdapter1_17(MC_CLASSaB mcaB2, int index2, int count2) {
    this.minecraftVersionEntry = MinecraftVersionEntry.getMinecraftVersionEn(mcaB2);
    this.mcaB = mcaB2;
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

  public MC_CLASSaB getMcaB() {
    return this.mcaB;
  }

  public MC_CLASS_A getMc_A() {
    return (MC_CLASS_A) this.minecraftVersionEntry.getMc_A();
  }
}
