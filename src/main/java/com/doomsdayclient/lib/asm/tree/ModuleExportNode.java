package com.doomsdayclient.lib.asm.tree;

import java.util.List;

public final class ModuleExportNode {
  public String string;
  public int index;
  public List list;

  public ModuleExportNode(String string2, int index2, List list2) {
    this.string = string2;
    this.index = index2;
    this.list = list2;
  }
}
