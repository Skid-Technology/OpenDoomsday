package com.doomsdayclient.net;

import com.doomsdayclient.bridge.NativeBridge;

public final class SocketFactory extends AbstractSocketFactory {
  private NativeBridge nativeBridge;

  public SocketFactory(NativeBridge nativeBridge2) {
    this.nativeBridge = nativeBridge2;
  }

  @Override
  public final PlainSocketChannel getPlainSocketChannel() {
    return new PlainSocketChannel(this.nativeBridge);
  }
}
