package com.doomsdayclient.module;

import com.doomsdayclient.event.listener.BlockStateGetCollisionShapeBlockListener;
import com.doomsdayclient.event.listener.GetCollisionShapeBlockListener;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.mc.registry.RegistryAccessor;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.text.ProtectedString;

public abstract class ClientModule extends ModuleFactory {
  public ClientModule(ModuleManager moduleManager2, ProtectedString text, byte byteValue) {
    super(moduleManager2, text, byteValue);
  }

  public ClientModule(ModuleFactory moduleFactory3) {
    super(moduleFactory3);
  }

  public Object getObject(Object value) {
    ClientModule clientModule;
    return (clientModule = this.append()) != null ? clientModule.getObject(value) : value;
  }

  public void setKeyNameRegistry(KeyNameRegistry keyNameRegistry) {
    ClientModule clientModule;
    if ((clientModule = this.append()) != null) {
      clientModule.setKeyNameRegistry(keyNameRegistry);
    }
  }

  public boolean matchesKeyNameRegistry(KeyNameRegistry keyNameRegistry, int intValue) {
    ClientModule clientModule;
    return (((clientModule = this.append()) != null)
        && (clientModule.matchesKeyNameRegistry(keyNameRegistry, intValue)));
  }

  @Override
  public void execute5() {
    ClientModule clientModule;
    if ((clientModule = this.append()) != null) {
      clientModule.execute5();
    }
  }

  public Object createObject(Object value, Object value2) {
    ClientModule clientModule;
    return (clientModule = this.append()) != null
        ? clientModule.createObject(value, value2)
        : value2;
  }

  public void applyObject(Object value, Object value2) {
    ClientModule clientModule;
    if ((clientModule = this.append()) != null) {
      clientModule.applyObject(value, value2);
    }
  }

  public void writeObject(Object value) {
    ClientModule clientModule;
    if ((clientModule = this.append()) != null) {
      clientModule.writeObject(value);
    }
  }

  public void execute13() {
    ClientModule clientModule;
    if ((clientModule = this.append()) != null) {
      clientModule.execute13();
    }
  }

  public void execute14() {
    ClientModule clientModule;
    if ((clientModule = this.append()) != null) {
      clientModule.execute14();
    }
  }

  public Object createObject(
      Object value, Object value2, double doubleValue, double doubleValue2, double doubleValue3) {
    ClientModule clientModule;
    return (clientModule = this.append()) != null
        ? clientModule.createObject(value, value2, doubleValue, doubleValue2, doubleValue3)
        : value;
  }

  public Object computeObject(Object value, Object value2) {
    ClientModule clientModule;
    return (clientModule = this.append()) != null
        ? clientModule.computeObject(value, value2)
        : value2;
  }

  public void execute() {
    ClientModule clientModule;
    if ((clientModule = this.append()) != null) {
      clientModule.execute();
    }
  }

  public void execute15() {
    ClientModule clientModule;
    if ((clientModule = this.append()) != null) {
      clientModule.execute15();
    }
  }

  public void execute16() {
    ClientModule clientModule;
    if ((clientModule = this.append()) != null) {
      clientModule.execute16();
    }
  }

  public void execute17() {
    ClientModule clientModule;
    if ((clientModule = this.append()) != null) {
      clientModule.execute17();
    }
  }

  public void applyBoolean(boolean flag) {
    ClientModule clientModule;
    if ((clientModule = this.append()) != null) {
      clientModule.applyBoolean(flag);
    }
  }

  public void execute18() {
    ClientModule clientModule;
    if ((clientModule = this.append()) != null) {
      clientModule.execute18();
    }
  }

  public void onBoolean(boolean flag) {
    ClientModule clientModule;
    if ((clientModule = this.append()) != null) {
      clientModule.onBoolean(flag);
    }
  }

  public void execute19() {
    ClientModule clientModule;
    if ((clientModule = this.append()) != null) {
      clientModule.execute19();
    }
  }

  public void execute6() {
    ClientModule clientModule;
    if ((clientModule = this.append()) != null) {
      clientModule.execute6();
    }
  }

  public void execute20() {
    ClientModule clientModule;
    if ((clientModule = this.append()) != null) {
      clientModule.execute20();
    }
  }

  public void execute21() {
    ClientModule clientModule;
    if ((clientModule = this.append()) != null) {
      clientModule.execute21();
    }
  }

  public void execute22() {
    ClientModule clientModule;
    if ((clientModule = this.append()) != null) {
      clientModule.execute22();
    }
  }

  public boolean isActive2() {
    ClientModule clientModule;
    return (((clientModule = this.append()) != null) && (clientModule.isActive2()));
  }

  public void onUpdate() {
    ClientModule clientModule;
    if ((clientModule = this.append()) != null) {
      clientModule.onUpdate();
    }
  }

  public void execute23() {
    ClientModule clientModule;
    if ((clientModule = this.append()) != null) {
      clientModule.execute23();
    }
  }

  public boolean matchesFloat(float floatValue, float floatValue2) {
    ClientModule clientModule;
    return (((clientModule = this.append()) != null)
        && (clientModule.matchesFloat(floatValue, floatValue2)));
  }

  public void execute24() {
    ClientModule clientModule;
    if ((clientModule = this.append()) != null) {
      clientModule.execute24();
    }
  }

  public void updateObject(Object value) {
    ClientModule clientModule;
    if ((clientModule = this.append()) != null) {
      clientModule.updateObject(value);
    }
  }

  public void setObject2(Object object2) {
    ClientModule clientModule;
    if ((clientModule = this.append()) != null) {
      clientModule.setObject2(object2);
    }
  }

  public void execute7() {
    ClientModule clientModule;
    if ((clientModule = this.append()) != null) {
      clientModule.execute7();
    }
  }

  @Override
  public void updateRenderHelper(RenderHelper renderHelper) {
    ClientModule clientModule;
    if ((clientModule = this.append()) != null) {
      clientModule.updateRenderHelper(renderHelper);
    }
  }

  @Override
  public void onRenderHelper(RenderHelper renderHelper) {
    ClientModule clientModule;
    if ((clientModule = this.append()) != null) {
      clientModule.onRenderHelper(renderHelper);
    }
  }

  public void execute25() {
    ClientModule clientModule;
    if ((clientModule = this.append()) != null) {
      clientModule.execute25();
    }
  }

  @Override
  public void writeRenderHelper(RenderHelper renderHelper) {
    ClientModule clientModule;
    if ((clientModule = this.append()) != null) {
      clientModule.writeRenderHelper(renderHelper);
    }
  }

  @Override
  public void applyRenderHelper(RenderHelper renderHelper) {
    ClientModule clientModule;
    if ((clientModule = this.append()) != null) {
      clientModule.applyRenderHelper(renderHelper);
    }
  }

  public void setRenderHelper2(RenderHelper renderHelper2) {
    ClientModule clientModule;
    if ((clientModule = this.append()) != null) {
      clientModule.setRenderHelper2(renderHelper2);
    }
  }

  @Override
  public void setRenderHelper(RenderHelper renderHelper) {
    ClientModule clientModule;
    if ((clientModule = this.append()) != null) {
      clientModule.setRenderHelper(renderHelper);
    }
  }

  public void setObject3(Object object3) {
    ClientModule clientModule;
    if ((clientModule = this.append()) != null) {
      clientModule.setObject3(object3);
    }
  }

  public boolean matchesObject(Object value, boolean flag) {
    ClientModule clientModule;
    return (clientModule = this.append()) != null ? clientModule.matchesObject(value, flag) : flag;
  }

  public boolean isActive6() {
    ClientModule clientModule;
    return (((clientModule = this.append()) != null) && (clientModule.isActive6()));
  }

  public void setObject(Object object) {
    ClientModule clientModule;
    if ((clientModule = this.append()) != null) {
      clientModule.setObject(object);
    }
  }

  public void applyObject(Object value) {
    ClientModule clientModule;
    if ((clientModule = this.append()) != null) {
      clientModule.applyObject(value);
    }
  }

  public void execute26() {
    ClientModule clientModule;
    if ((clientModule = this.append()) != null) {
      clientModule.execute26();
    }
  }

  public void execute4() {
    ClientModule clientModule;
    if ((clientModule = this.append()) != null) {
      clientModule.execute4();
    }
  }

  public void dispatch() {
    ClientModule clientModule;
    if ((clientModule = this.append()) != null) {
      clientModule.dispatch();
    }
  }

  public Object[] createObjectArray(
      BlockStateGetCollisionShapeBlockListener blockStateGetCollisionShapeBlockListener,
      Object value,
      Object value2,
      Object value3,
      Object value4) {
    ClientModule clientModule;
    return (clientModule = this.append()) != null
        ? clientModule.createObjectArray(
            blockStateGetCollisionShapeBlockListener, value, value2, value3, value4)
        : null;
  }

  public Object createObject(
      GetCollisionShapeBlockListener getCollisionShapeBlockListener,
      Object value,
      Object value2,
      Object value3,
      Object value4,
      Object value5) {
    ClientModule clientModule;
    return (clientModule = this.append()) != null
        ? clientModule.createObject(
            getCollisionShapeBlockListener, value, value2, value3, value4, value5)
        : null;
  }

  public void execute27() {
    ClientModule clientModule;
    if ((clientModule = this.append()) != null) {
      clientModule.execute27();
    }
  }

  public boolean isReady() {
    ClientModule clientModule;
    return (((clientModule = this.append()) != null) && (clientModule.isReady()));
  }

  public void onObject(Object value) {
    ClientModule clientModule;
    if ((clientModule = this.append()) != null) {
      clientModule.onObject(value);
    }
  }

  public void execute3() {
    ClientModule clientModule;
    if ((clientModule = this.append()) != null) {
      clientModule.execute3();
    }
  }

  public void setObject4(Object object4) {
    ClientModule clientModule;
    if ((clientModule = this.append()) != null) {
      clientModule.setObject4(object4);
    }
  }

  public boolean matchesObject(Object value, Object value2) {
    ClientModule clientModule;
    return (((clientModule = this.append()) != null)
        && (clientModule.matchesObject(value, value2)));
  }

  public boolean isValid() {
    ClientModule clientModule;
    return (((clientModule = this.append()) != null) && (clientModule.isValid()));
  }

  public void setObject5(Object object5) {
    ClientModule clientModule;
    if ((clientModule = this.append()) != null) {
      clientModule.setObject5(object5);
    }
  }

  public boolean matchesObject(Object value, Object value2, Object value3) {
    ClientModule clientModule;
    return (((clientModule = this.append()) != null)
        && (clientModule.matchesObject(value, value2, value3)));
  }

  public void setObject6(Object object6) {
    ClientModule clientModule;
    if ((clientModule = this.append()) != null) {
      clientModule.setObject6(object6);
    }
  }

  public ClientModule append() {
    return (ClientModule) super.getModuleFactory2();
  }

  public boolean matchesInt(int intValue, Object value) {
    return RegistryAccessor.supportsInt(intValue, value);
  }

  public boolean matchesObject(Object value, int intValue) {
    return RegistryAccessor.checkObject(value, intValue);
  }

  public boolean supportsObject(Object value, int intValue) {
    return RegistryAccessor.containsObject(value, intValue);
  }

  public Object createObject(Object value, int intValue) {
    return RegistryAccessor.computeObject(value, intValue);
  }

  public void updateObject(Object value, Object value2) {
    RegistryAccessor.updateObject(value, value2);
  }

  public boolean matchesObject3(Object value) {
    return (super.moduleManager.teams.matchesObject5(value));
  }

  public boolean matchesObject4(Object value) {
    return super.moduleManager.matchesObject(value);
  }

  public void writeBoolean(boolean flag) {
    if (super.moduleManager.sprint != null) {
      super.moduleManager.sprint.updateBoolean(flag);
    }
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return this.append();
  }
}
