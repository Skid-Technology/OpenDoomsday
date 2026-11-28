package com.doomsdayclient.jvm;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class WorkerExecutorService {
  public ExecutorService executorService;

  public WorkerExecutorService(int intValue) {
    if (intValue > 4 && intValue <= 16) {
      intValue = (intValue << 1) / 3;
    } else if (intValue > 16) {
      intValue = 12;
    }

    if (intValue <= 0) {
      intValue = 1;
    }

    this.executorService =
        new ThreadPoolExecutor(
            intValue,
            intValue,
            30000L,
            TimeUnit.MILLISECONDS,
            new LinkedBlockingQueue<>(),
            new DaemonThreadFactory((byte) 0));
  }
}
