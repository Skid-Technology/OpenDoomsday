package com.doomsdayclient.module;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.render.GlScissorManager;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.render.RenderSystemSettings;
import com.doomsdayclient.render.pipeline.DrawContextHelper;
import com.doomsdayclient.render.texture.DynamicTexture;

public class ModuleConfigSerializer implements Runnable {
  private ModuleManager moduleManager;
  private boolean enabled;

  public ModuleConfigSerializer(ModuleManager moduleManager2, boolean enabled2) {
    this.moduleManager = moduleManager2;
    this.enabled = enabled2;
  }

  @Override
  public void run() {
    try {
      for (int index = 0; index < this.moduleManager.fastArrayList.getIndex(); index++) {
        try {
          if (((ModuleFactory) this.moduleManager.fastArrayList.getObject(index)).isSupported()) {
            ((ModuleFactory) this.moduleManager.fastArrayList.getObject(index)).execute9();
            ((ModuleFactory) this.moduleManager.fastArrayList.getObject(index)).update();
          }
        } catch (Throwable exception) {
          ClientLog.applyThrowable(exception);
        }
      }
    } catch (Throwable exception2) {
      ClientLog.applyThrowable(exception2);
    }

    this.moduleManager.bitmapFontInstance.tick();
    RenderHelper renderHelper2 = this.moduleManager.renderHelper;
    if (this.moduleManager.renderHelper != null) {
      this.moduleManager.renderHelper = null;
      renderHelper2.tick();
    }

    renderHelper2 = this.moduleManager.renderHelper2;
    if (this.moduleManager.renderHelper2 != null) {
      this.moduleManager.renderHelper2 = null;
      renderHelper2.tick();
    }

    if (this.enabled) {
      try {
        throw new NullPointerException();
      } catch (Throwable exception3) {
        try {
          RenderSystemSettings.initialize();
          DynamicTexture.initialize();
        } catch (Throwable exception4) {
          ClientLog.applyThrowable(exception4);
        }
      }
    }

    try {
      UiRenderHelper.initialize();
      if (ClientState.isActive()) {
        GlScissorManager.initialize();
      }
    } catch (Throwable exception5) {
      ClientLog.applyThrowable(exception5);
    }

    if (this.enabled) {
      try {
        DrawContextHelper.initialize12();
        return;
      } catch (Throwable exception6) {
        ClientLog.applyThrowable(exception6);
      }
    }
  }
}
