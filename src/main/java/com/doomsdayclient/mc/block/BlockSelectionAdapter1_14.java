package com.doomsdayclient.mc.block;

import com.doomsdayclient.gui.component.picker.BlockEntryResolver;
import com.doomsdayclient.text.ProtectedString;
import net.minecraft.obf.MC_CLASS.A;
import net.minecraft.obf.MC_CLASSpA;

public class BlockSelectionAdapter1_14 implements BlockEntryResolver {
  public ProtectedString protectedString;
  public A a;
  public boolean enabled;
  public MC_CLASSpA mcpA;
  public int index;
  public int count;
  public int size;
  public int length;

  public BlockSelectionAdapter1_14(A a2, MC_CLASSpA mcpA2, int index2, int count2) {
    this.mcpA = mcpA2;
    this.a = a2;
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

  public A getA() {
    return this.a;
  }

  @Override
  public Object getMc_A() {
    return this.mcpA;
  }
}
