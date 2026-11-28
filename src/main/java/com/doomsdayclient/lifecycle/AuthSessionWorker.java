package com.doomsdayclient.lifecycle;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.cloud.packet.KeepAlivePongPacket;
import com.doomsdayclient.jvm.LifecycleBarrier;
import com.doomsdayclient.logging.ClientLog;

public final class AuthSessionWorker extends LifecycleBarrier {
  private final DoomsDay doomsDay;

  public AuthSessionWorker(DoomsDay doomsDay2) {
    super();
    this.doomsDay = doomsDay2;
  }

  @Override
  public final void execute() {
    try {
      this.doomsDay.cloudClient.setCloudPacket(new KeepAlivePongPacket(this.doomsDay.cloudClient));
    } catch (Exception exception) {
      ClientLog.applyThrowable(exception);
    }
  }

  @Override
  public final int getInt() {
    return 600000;
  }
}
