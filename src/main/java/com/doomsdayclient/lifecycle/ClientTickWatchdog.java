package com.doomsdayclient.lifecycle;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.jvm.DoomsdayResourceUrlHelper;
import com.doomsdayclient.util.thread.ClientWorkerThread;

public class ClientTickWatchdog extends ClientWorkerThread {
  private DoomsDay doomsDay;
  private DoomsdayResourceUrlHelper doomsdayResourceUrlHelper;

  public ClientTickWatchdog(
      DoomsDay doomsDay2, DoomsdayResourceUrlHelper doomsdayResourceUrlHelper2) {
    this.doomsDay = doomsDay2;
    this.doomsdayResourceUrlHelper = doomsdayResourceUrlHelper2;
  }

  @Override
  public void execute() {
    this.doomsDay.sleep(this.doomsdayResourceUrlHelper);
  }
}
