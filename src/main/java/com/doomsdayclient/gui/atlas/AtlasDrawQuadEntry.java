package com.doomsdayclient.gui.atlas;

public final class AtlasDrawQuadEntry extends AtlasDrawQuad {
  public short port;
  public short code;
  public short flags;
  public short offset;

  private AtlasDrawQuadEntry() {}

  public AtlasDrawQuadEntry(byte byteValue) {
    this();
  }
}
