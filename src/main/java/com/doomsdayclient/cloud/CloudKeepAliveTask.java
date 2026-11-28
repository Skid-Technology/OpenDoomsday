package com.doomsdayclient.cloud;

import com.doomsdayclient.util.thread.BridgeWorkerTask;

public final class CloudKeepAliveTask extends BridgeWorkerTask {
  private final CloudClient cloudClient;

  public CloudKeepAliveTask(CloudClient cloudClient2) {
    super();
    this.cloudClient = cloudClient2;
  }

  @Override
  public final void execute() {
    CloudClient.setCloudClient(this.cloudClient);
  }
}
