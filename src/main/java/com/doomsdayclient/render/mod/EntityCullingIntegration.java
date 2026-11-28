package com.doomsdayclient.render.mod;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.reflect.Reflector;

public class EntityCullingIntegration {
  private static EntityCullingIntegration entityCullingIntegration;

  public static EntityCullingIntegration getEntityCullingInteg() {
    if (entityCullingIntegration == null) {
      entityCullingIntegration =
          ClientState.pending
              ? (EntityCullingIntegration) Reflector.getObject(EntityCullingBridge.class)
              : new EntityCullingIntegration();
    }

    return entityCullingIntegration;
  }

  public void execute() {}

  public void tick() {}

  public void update() {}
}
