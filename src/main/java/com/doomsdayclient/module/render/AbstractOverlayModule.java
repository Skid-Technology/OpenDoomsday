package com.doomsdayclient.module.render;

import com.doomsdayclient.ClientConfig;
import com.doomsdayclient.ClientState;
import com.doomsdayclient.gui.component.ContainerScrollListener;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.setting.KeybindSetting;
import com.doomsdayclient.text.ProtectedString;

public abstract class AbstractOverlayModule extends ClientModule
    implements ContainerScrollListener {
  public AbstractOverlayModule(ModuleManager moduleManager2, ProtectedString text, byte byteValue) {
    super(moduleManager2, text, byteValue);
  }

  public AbstractOverlayModule(ModuleFactory moduleFactory3) {
    super(moduleFactory3);
  }

  public boolean matchesLong(long longValue, double doubleValue, double doubleValue2) {
    AbstractOverlayModule abstractOverlayModule;
    return (((abstractOverlayModule = (AbstractOverlayModule) this.append()) != null)
        && (abstractOverlayModule.matchesLong(longValue, doubleValue, doubleValue2)));
  }

  public boolean supportsLong(long longValue, double doubleValue, double doubleValue2) {
    AbstractOverlayModule abstractOverlayModule;
    return (((abstractOverlayModule = (AbstractOverlayModule) this.append()) != null)
        && (abstractOverlayModule.supportsLong(longValue, doubleValue, doubleValue2)));
  }

  public boolean matchesLong(long longValue, KeyNameRegistry keyNameRegistry, int intValue) {
    AbstractOverlayModule abstractOverlayModule;
    return (((abstractOverlayModule = (AbstractOverlayModule) this.append()) != null)
        && (abstractOverlayModule.matchesLong(longValue, keyNameRegistry, intValue)));
  }

  public boolean isActive3() {
    AbstractOverlayModule abstractOverlayModule;
    return (((abstractOverlayModule = (AbstractOverlayModule) this.append()) != null)
        && (abstractOverlayModule.isActive3()));
  }

  public boolean isActive4() {
    AbstractOverlayModule abstractOverlayModule;
    return (((abstractOverlayModule = (AbstractOverlayModule) this.append()) != null)
        && (abstractOverlayModule.isActive4()));
  }

  public boolean matchesLong(
      long longValue, KeyNameRegistry keyNameRegistry, int intValue, int intValue2, int intValue3) {
    AbstractOverlayModule abstractOverlayModule;
    return (((abstractOverlayModule = (AbstractOverlayModule) this.append()) != null)
        && (abstractOverlayModule.matchesLong(
            longValue, keyNameRegistry, intValue, intValue2, intValue3)));
  }

  public boolean matchesLong(long longValue, int intValue, int intValue2) {
    AbstractOverlayModule abstractOverlayModule;
    return (((abstractOverlayModule = (AbstractOverlayModule) this.append()) != null)
        && (abstractOverlayModule.matchesLong(longValue, intValue, intValue2)));
  }

  @Override
  public KeybindSetting readKeybindSetting() {
    return super.keybindSetting;
  }

  @Override
  public boolean matchesKeyNameRegistry(KeyNameRegistry keyNameRegistry) {
    AbstractOverlayModule abstractOverlayModule;
    return (((abstractOverlayModule = (AbstractOverlayModule) this.append()) != null)
        && (abstractOverlayModule.matchesKeyNameRegistry(keyNameRegistry)));
  }

  @Override
  public void setString(String string) {
    AbstractOverlayModule abstractOverlayModule;
    if ((abstractOverlayModule = (AbstractOverlayModule) this.append()) != null) {
      abstractOverlayModule.setString(string);
    }
  }

  @Override
  public String getString() {
    AbstractOverlayModule abstractOverlayModule;
    return (abstractOverlayModule = (AbstractOverlayModule) this.append()) != null
        ? abstractOverlayModule.getString()
        : null;
  }

  @Override
  public int getInt() {
    AbstractOverlayModule abstractOverlayModule;
    return (abstractOverlayModule = (AbstractOverlayModule) this.append()) != null
        ? abstractOverlayModule.getInt()
        : 0;
  }

  @Override
  public int readInt() {
    AbstractOverlayModule abstractOverlayModule;
    return (abstractOverlayModule = (AbstractOverlayModule) this.append()) != null
        ? abstractOverlayModule.readInt()
        : 0;
  }

  @Override
  public float readFloat() {
    AbstractOverlayModule abstractOverlayModule;
    return (abstractOverlayModule = (AbstractOverlayModule) this.append()) != null
        ? abstractOverlayModule.readFloat()
        : 0.0F;
  }

  @Override
  public float buildFloat() {
    AbstractOverlayModule abstractOverlayModule;
    return (abstractOverlayModule = (AbstractOverlayModule) this.append()) != null
        ? abstractOverlayModule.buildFloat()
        : 1.0F;
  }

  @Override
  public boolean isActive() {
    AbstractOverlayModule abstractOverlayModule;
    return (((abstractOverlayModule = (AbstractOverlayModule) this.append()) != null)
        && (abstractOverlayModule.isActive()));
  }

  public boolean isActive8() {
    if (ClientConfig.packetReadBuffer != null) {
      return ClientConfig.packetReadBuffer.enabled;
    } else {
      return (!(!ClientState.inverted && !ClientState.silent));
    }
  }
}
