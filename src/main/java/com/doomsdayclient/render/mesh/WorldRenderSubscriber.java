package com.doomsdayclient.render.mesh;

import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.render.RenderHelper;

public interface WorldRenderSubscriber {
  boolean isSupported();

  void onRenderHelper(RenderHelper renderHelper);

  void writeRenderHelper(RenderHelper renderHelper);

  void applyRenderHelper(RenderHelper renderHelper);

  void setRenderHelper(RenderHelper renderHelper);

  void updateRenderHelper(RenderHelper renderHelper);

  ModuleFactory configure();
}
