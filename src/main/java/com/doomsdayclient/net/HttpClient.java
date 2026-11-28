package com.doomsdayclient.net;

import com.doomsdayclient.text.ProtectedString;

public final class HttpClient {
  public ProtectedString protectedString;
  public ProtectedString protectedString2;
  public ProtectedString protectedString3;
  public byte[] bytes;
  public byte[] bytes2;
  public int index;
  public HttpSocketChannel httpSocketChannel;
  public HttpHeaderConstants httpHeaderConstants;
  public byte[] bytes3;
  public int count;
  public ProtectedString protectedString4;
  public int size;
  public Throwable throwable;

  public static HttpClient createHttpClient(ProtectedString host, ProtectedString path)
      throws Exception {
    return createHttpClient(host, DnsResolver.getByteArray(), path, new HttpSocketChannel());
  }

  private static HttpClient createHttpClient(
      ProtectedString host, byte[] fallbackAddress, ProtectedString path, HttpSocketChannel channel)
      throws Exception {
    try {
      HttpClient client = new HttpClient();
      client.protectedString = host;
      client.protectedString2 = null;
      client.protectedString3 = path;
      client.index = 80;
      client.httpSocketChannel = channel;
      client.httpHeaderConstants = null;
      client.bytes = fallbackAddress;
      client.bytes2 = null;
      HttpRequestTask request = new HttpRequestTask(client);
      HttpTimeoutThread timeout = new HttpTimeoutThread();
      timeout.httpRequestTask = request;
      request.tick();
      timeout.tick();
      request.dispatch();
      timeout.update();
      if (client.throwable != null) {
        if (client.throwable instanceof Exception failure) {
          throw failure;
        }

        throw new RuntimeException(client.throwable);
      }

      return client;
    } finally {
      try {
        channel.transfer();
      } catch (Throwable ignoredCloseFailure) {
      }
    }
  }
}
