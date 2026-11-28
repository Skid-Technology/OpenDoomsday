package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.BlockStateGetCollisionShapeBlockHook;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.movement.Spider;
import com.doomsdayclient.util.collections.FastArrayList;

public class BlockStateGetCollisionShapeBlockListener extends BlockStateGetCollisionShapeBlockHook {
  public FastArrayList fastArrayList = new FastArrayList();
  public final EventDispatchGuard eventDispatchGuard;
  public Spider spider;

  public BlockStateGetCollisionShapeBlockListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.setClientModule(moduleManager.blockFixer);
    this.setClientModule(moduleManager.waterWalk);
    this.spider = moduleManager.spider;
    blockStateGetCollisionShap = this;
  }

  @Override
  public Object createObject(Object value, Object value2, Object value3, Object value4) {
    HookProfiler.setObject(this);
    Object[] objectArray = null;

    for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
      ClientModule clientModule;
      if ((clientModule = (ClientModule) this.fastArrayList.getObject(index)).initialized) {
        try {
          if ((objectArray = clientModule.createObjectArray(this, value, value2, value3, value4))
              != null) {
            break;
          }
        } catch (Throwable exception) {
          this.eventDispatchGuard.applyModuleFactory(clientModule, exception);
        }
      }
    }

    try {
      if (this.spider != null && this.spider.initialized) {
        objectArray = this.spider.createObjectArray(objectArray, value, value2, value3, value4);
      }
    } catch (Throwable exception2) {
      this.eventDispatchGuard.applyModuleFactory(this.spider, exception2);
    }

    return objectArray;
  }

  public void setClientModule(ClientModule clientModule) {
    if (clientModule != null) {
      this.fastArrayList.matchesObject(clientModule);
    }
  }
}
