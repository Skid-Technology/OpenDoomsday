package com.doomsdayclient.lifecycle;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.util.thread.ClientWorkerThread;

public final class LateInitTask extends ClientWorkerThread {
  private final DoomsDay doomsDay;

  public LateInitTask(DoomsDay doomsDay2) {
    super();
    this.doomsDay = doomsDay2;
  }

  @Override
  public final void execute() {
    this.doomsDay.reset8();
  }
}
