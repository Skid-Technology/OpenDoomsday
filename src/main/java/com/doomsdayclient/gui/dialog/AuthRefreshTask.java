package com.doomsdayclient.gui.dialog;

import com.doomsdayclient.module.ConfigSectionSerializable;
import com.doomsdayclient.util.concurrent.LockGuard;

public final class AuthRefreshTask extends LockGuard {
  private ConfigSectionSerializable configSectionSerializable;

  public AuthRefreshTask(ConfigSectionSerializable configSectionSerializable2) {
    this.configSectionSerializable = configSectionSerializable2;
  }

  @Override
  public final void execute() {
    this.configSectionSerializable.execute2();
  }
}
