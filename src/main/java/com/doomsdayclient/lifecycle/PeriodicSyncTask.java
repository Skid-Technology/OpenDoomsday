package com.doomsdayclient.lifecycle;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.util.concurrent.LockGuard;

public final class PeriodicSyncTask extends LockGuard {
  private DoomsDay doomsDay;

  public PeriodicSyncTask(DoomsDay doomsDay2) {
    this.doomsDay = doomsDay2;
  }

  @Override
  public final void execute() {}
}
