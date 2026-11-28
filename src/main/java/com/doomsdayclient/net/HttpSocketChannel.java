package com.doomsdayclient.net;

import com.doomsdayclient.util.io.ByteBufferWriter;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;

public final class HttpSocketChannel {
  private SocketChannel socketChannel;

  public final void transfer(byte[] bytes, int intValue) {
    try {
      SocketChannel socketChannel2;
      (socketChannel2 = SocketChannel.open())
          .connect(new InetSocketAddress(InetAddress.getByAddress(bytes), intValue));
      this.socketChannel = socketChannel2;
    } catch (Exception exception) {
      throw new RuntimeException(exception);
    }
  }

  public final int sendPacket(byte[] bytes, int length) {
    try {
      ByteBuffer buffer;
      (buffer = ByteBuffer.allocateDirect(length)).put(bytes, 0, length);
      ((Buffer) buffer).position(0);
      int intValue = this.socketChannel.write(buffer);
      ((Buffer) buffer).position(0);
      buffer.put(new byte[length]);
      return intValue;
    } catch (Exception exception) {
      throw new RuntimeException(exception);
    }
  }

  public final int transfer(ByteBufferWriter byteBufferWriter) {
    try {
      byteBufferWriter.execute();
      ByteBuffer buffer = ByteBuffer.allocateDirect(16384);
      int intValue = this.socketChannel.read(buffer);
      ((Buffer) buffer).position(0);
      buffer.get(byteBufferWriter.getBytes(), byteBufferWriter.buildInt(), 16384);
      byteBufferWriter.setIndex(byteBufferWriter.buildInt() + intValue);
      ((Buffer) buffer).position(0);
      buffer.put(new byte[16384]);
      return intValue;
    } catch (Exception exception) {
      exception.printStackTrace();
      throw new RuntimeException(exception);
    }
  }

  public final void transfer() {
    try {
      this.socketChannel.close();
    } catch (Exception exception) {
      throw new RuntimeException(exception);
    }
  }
}
