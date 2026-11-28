package com.doomsdayclient.module.movement;

import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.movement.entitycontrol.EntityControlMode;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.text.StringTable;

public class EntityControl extends ClientModule {
  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  public static EntityControl getEntityControl(ModuleManager moduleManager2) {
    return new EntityControl(moduleManager2);
  }

  public EntityControl(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_ENTITYCONTROL, (byte) 2);
    if (WindowsEnvironmentKeys.getProtectedString5().matchesProtectedString(StringTable.STR_RU)) {
      super.protectedString3 = StringTable.STR_SYMBOL_BDA8;
    } else {
      super.protectedString3 = StringTable.STR_ALLOWS_USE_HORSE_WITHOUT_A_SADDLE;
    }
  }

  public EntityControl(EntityControl entityControl) {
    super(entityControl);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    try {
      return (ModuleFactory) createObject(EntityControlMode.class, this);
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(EntityControl.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  public boolean matchesObject5(Object value) {
    EntityControl entityControl;
    return (!((entityControl = this.append()) != null) || (entityControl.matchesObject5(value)));
  }

  public boolean matchesObject6(Object value) {
    EntityControl entityControl;
    return (!((entityControl = this.append()) != null) || (entityControl.matchesObject6(value)));
  }

  public EntityControl append() {
    return (EntityControl) super.append();
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return this.append();
  }
}
