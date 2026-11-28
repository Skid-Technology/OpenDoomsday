package com.doomsdayclient.render.mod;

import com.doomsdayclient.logging.ClientLog;
import dev.tr7zw.entityculling.EntityCullingModBase;

public class EntityCullingBridge extends EntityCullingIntegration {
  private boolean enabled;
  private boolean active;

  @Override
  public final void execute() {
    if (!this.active) {
      try {
        this.enabled = EntityCullingModBase.instance.config.skipEntityCulling;
      } catch (Throwable exception) {
        this.active = true;
        ClientLog.resetState();
      }
    }
  }

  @Override
  public final void tick() {
    if (!this.active) {
      try {
        EntityCullingModBase.instance.config.skipEntityCulling = true;
      } catch (Throwable exception) {
        this.active = true;
        ClientLog.resetState();
      }
    }
  }

  @Override
  public final void update() {
    if (!this.active) {
      try {
        EntityCullingModBase.instance.config.skipEntityCulling = this.enabled;
      } catch (Throwable exception) {
        this.active = true;
        ClientLog.resetState();
      }
    }
  }
}
