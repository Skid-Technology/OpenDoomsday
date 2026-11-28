package com.doomsdayclient.render;

public class TesselatorBufferBuilder {
  public boolean enabled;
  public boolean active;
  public boolean visible;
  public boolean initialized;
  public boolean running;
  public boolean loaded;
  public boolean ready;

  public TesselatorBufferBuilder() {}

  public TesselatorBufferBuilder(TesselatorHelper tesselatorHelper) {
    this.setTesselatorHelper(tesselatorHelper);
  }

  public final void setTesselatorHelper(TesselatorHelper tesselatorHelper) {
    tesselatorHelper.reset6();
    this.enabled = TesselatorHelper.matchesTesselatorHelper(tesselatorHelper);
    this.active = TesselatorHelper.supportsTesselatorHelper(tesselatorHelper);
    this.visible = TesselatorHelper.containsTesselatorHelper(tesselatorHelper);
    this.loaded = TesselatorHelper.checkTesselatorHelper(tesselatorHelper);
    if (!tesselatorHelper.isActive()) {
      this.initialized = TesselatorHelper.isValidTesselatorHelper(tesselatorHelper);
      this.running = TesselatorHelper.matchesTesselatorHelper2(tesselatorHelper);
      this.ready = TesselatorHelper.matchesTesselatorHelper3(tesselatorHelper);
    }
  }
}
