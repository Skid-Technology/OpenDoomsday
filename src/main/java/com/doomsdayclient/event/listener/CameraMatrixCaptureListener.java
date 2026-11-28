package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.CameraMatrixCaptureHook;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.render.WorldProjectionHelper;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.render.pipeline.ViewportMatrixCapture;
import com.doomsdayclient.util.collections.FastArrayList;

public class CameraMatrixCaptureListener extends CameraMatrixCaptureHook {
  public FastArrayList fastArrayList = new FastArrayList();
  private final EventDispatchGuard eventDispatchGuard;
  private ViewportMatrixCapture viewportMatrixCapture;
  private WorldProjectionHelper worldProjectionHelper;
  public ModuleManager moduleManager;

  public CameraMatrixCaptureListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    this.moduleManager = doomsDay.moduleManager;
    this.setClientModule(this.moduleManager.scaffold);
    this.setClientModule(this.moduleManager.nameTags);
    this.setClientModule(this.moduleManager.eSP);
    this.setClientModule(this.moduleManager.tracers);
    this.setClientModule(this.moduleManager.itemESP);
    this.setClientModule(this.moduleManager.storageESP);
    this.setClientModule(this.moduleManager.blockESP);
    this.setClientModule(this.moduleManager.noSwing);
    this.setClientModule(this.moduleManager.noHurtCam);
    this.setClientModule(this.moduleManager.chams);
    this.setClientModule(this.moduleManager.staticFOV);
    this.viewportMatrixCapture = this.moduleManager.viewportMatrixCapture;
    this.worldProjectionHelper = this.moduleManager.worldProjectionHelper;
    cameraMatrixCaptureHook = this;
  }

  @Override
  public void execute() {
    HookProfiler.setObject(this);

    try {
      if (this.viewportMatrixCapture != null) {
        this.viewportMatrixCapture.execute();
      }

      if (this.worldProjectionHelper != null) {
        this.worldProjectionHelper.execute();
        this.worldProjectionHelper.update();
      }
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    int count = 0;

    for (int index = this.fastArrayList.getIndex(); count < index; count++) {
      ClientModule clientModule;
      if ((clientModule = (ClientModule) this.fastArrayList.getObject(count)).initialized) {
        try {
          clientModule.execute7();
        } catch (Throwable exception2) {
          this.eventDispatchGuard.applyModuleFactory(clientModule, exception2);
        }
      }
    }

    try {
      if (this.moduleManager.glMatrixHelper != null) {
        this.moduleManager.glMatrixHelper.update();
        return;
      }
    } catch (Throwable exception3) {
      ClientLog.applyThrowable(exception3);
    }
  }

  public void setClientModule(ClientModule clientModule) {
    if (clientModule != null) {
      this.fastArrayList.matchesObject(clientModule);
    }
  }
}
