package com.doomsdayclient.gui.atlas;

import com.doomsdayclient.DoomsDay;

public final class AtlasQuadSupplierEntry implements AtlasQuadSupplier {
  public Object object;
  public Object object2;
  public AtlasDrawQuadHandler atlasDrawQuadHandler;
  public final long address = DoomsDay.getLong();
  public long handle;
}
