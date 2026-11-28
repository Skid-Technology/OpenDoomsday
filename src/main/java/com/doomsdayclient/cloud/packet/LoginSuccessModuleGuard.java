package com.doomsdayclient.cloud.packet;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.jvm.LifecycleBarrier;
import com.doomsdayclient.text.StringTable;

public final class LoginSuccessModuleGuard extends LifecycleBarrier {
  private DoomsDay doomsDay;

  public LoginSuccessModuleGuard(DoomsDay doomsDay2) {
    this.doomsDay = doomsDay2;
  }

  @Override
  public final void execute() {
    this.doomsDay.applyProtectedString(StringTable.STR_USER, StringTable.STR_USER, false, 0);
  }

  @Override
  public final int getInt() {
    return 15000;
  }
}
