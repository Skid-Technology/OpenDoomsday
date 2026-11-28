package com.doomsdayclient.render;

import com.doomsdayclient.util.collections.FastArrayList;

public final class GlScissorPushAction {
  public final FastArrayList fastArrayList = new FastArrayList();

  public final boolean isActive() {
    return (this.fastArrayList.getIndex() == 0);
  }

  public final void execute() {
    if (0 >= this.fastArrayList.getIndex()) {
      this.fastArrayList.update();
    } else {
      GlScissorState glScissorState = (GlScissorState) this.fastArrayList.getObject(0);
      throw null;
    }
  }
}
