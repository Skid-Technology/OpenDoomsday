package com.doomsdayclient.jvm;

public final class ClientDiagnosticsThread extends Thread {
  private final boolean enabled = true;
  private final ClientDiagnosticsRunner clientDiagnosticsRunner;

  public ClientDiagnosticsThread(ClientDiagnosticsRunner clientDiagnosticsRunner2) {
    super();
    this.clientDiagnosticsRunner = clientDiagnosticsRunner2;
  }

  @Override
  public final void run() {
    this.clientDiagnosticsRunner.nativeBridge.sleep(6000L);
    this.clientDiagnosticsRunner.setBoolean(this.enabled);
  }
}
