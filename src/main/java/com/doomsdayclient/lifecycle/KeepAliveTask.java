package com.doomsdayclient.lifecycle;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.thread.BridgeWorkerTask;

public final class KeepAliveTask extends BridgeWorkerTask {
  private final DoomsDay doomsDay;
  private final ProtectedString protectedString;
  private final ProtectedString protectedString2;
  private final boolean enabled;
  private final int index;

  public KeepAliveTask(
      DoomsDay doomsDay2,
      ProtectedString protectedString3,
      ProtectedString protectedString22,
      boolean enabled2,
      int index2) {
    super();
    this.doomsDay = doomsDay2;
    this.protectedString = protectedString3;
    this.protectedString2 = protectedString22;
    this.enabled = enabled2;
    this.index = index2;
  }

  @Override
  public final void execute() {
    this.doomsDay.updateProtectedString(
        this.protectedString, this.protectedString2, this.enabled, this.index);
  }
}
