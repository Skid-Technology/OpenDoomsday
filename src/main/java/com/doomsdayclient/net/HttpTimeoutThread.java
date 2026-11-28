package com.doomsdayclient.net;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.util.thread.ClientWorkerThread;

public final class HttpTimeoutThread extends ClientWorkerThread {
  public HttpRequestTask httpRequestTask;
  private int index = 5000;
  private int count = 15000;

  public HttpTimeoutThread() {
    super((byte) 0);
  }

  @Override
  public final void execute() {
    long longValue = DoomsDay.getLong();

    try {
      while (!this.isValid()) {
        long longValue2;
        if ((longValue2 = DoomsDay.getLong()) > longValue + this.count) {
          if (this.httpRequestTask.isActive()) {
            this.httpRequestTask.update();
          }

          return;
        }

        if (longValue2 > this.httpRequestTask.address + this.index) {
          if (this.httpRequestTask.isActive()) {
            this.httpRequestTask.update();
          }

          return;
        }

        Thread.sleep(100L);
      }
    } catch (Throwable exception) {
    }
  }
}
