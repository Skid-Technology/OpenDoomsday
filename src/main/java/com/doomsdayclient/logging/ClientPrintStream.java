package com.doomsdayclient.logging;

import java.io.PrintStream;

public final class ClientPrintStream extends PrintStream {
  static {
    new ClientPrintStream();
  }

  public ClientPrintStream() {
    super(new ClientOutputStream());
  }
}
