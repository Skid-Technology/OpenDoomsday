package com.doomsdayclient.lifecycle;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.util.thread.ClientWorkerThread;

public final class BootstrapTask extends ClientWorkerThread {
  private final DoomsDay doomsDay;

  public BootstrapTask(DoomsDay doomsDay2) {
    super();
    this.doomsDay = doomsDay2;
  }

  @Override
  public final void execute() {
    this.doomsDay.initializeClient();
  }
}
