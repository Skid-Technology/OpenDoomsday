package com.doomsdayclient.lifecycle;

import com.doomsdayclient.util.io.ByteBufferWriter;
import com.doomsdayclient.util.io.PacketReadBuffer;
import com.doomsdayclient.util.io.PacketWriteBuffer;

public class SessionTokenHolder {
  public PacketReadBuffer packetReadBuffer;
  public PacketReadBuffer packetReadBuffer2;
  public PacketReadBuffer packetReadBuffer3;
  public PacketReadBuffer packetReadBuffer4;
  public PacketReadBuffer packetReadBuffer5;
  public PacketWriteBuffer packetWriteBuffer;
  public PacketReadBuffer packetReadBuffer6;
  public PacketReadBuffer packetReadBuffer7;
  public PacketReadBuffer packetReadBuffer8;
  public PacketReadBuffer packetReadBuffer9;
  public PacketReadBuffer packetReadBuffer10;
  public PacketReadBuffer packetReadBuffer11;
  public PacketReadBuffer packetReadBuffer12;
  public PacketReadBuffer packetReadBuffer13;
  public PacketReadBuffer packetReadBuffer14;
  public PacketReadBuffer packetReadBuffer15;
  public PacketReadBuffer packetReadBuffer16;

  public final void setByteBufferWriter(ByteBufferWriter byteBufferWriter) {
    int count = byteBufferWriter.readInt();

    for (int index = 0; index < count; index++) {
      int intValue;
      if ((intValue = byteBufferWriter.readInt()) == 0) {
        this.packetReadBuffer = PacketReadBuffer.getPacketReadBuffer(byteBufferWriter.isActive());
      } else if (intValue == 1) {
        this.packetReadBuffer2 = PacketReadBuffer.getPacketReadBuffer(byteBufferWriter.isActive());
      } else if (intValue == 2) {
        this.packetReadBuffer3 = PacketReadBuffer.getPacketReadBuffer(byteBufferWriter.isActive());
      } else if (intValue == 3) {
        this.packetReadBuffer4 = PacketReadBuffer.getPacketReadBuffer(byteBufferWriter.isActive());
      } else if (intValue == 4) {
        this.packetReadBuffer5 = PacketReadBuffer.getPacketReadBuffer(byteBufferWriter.isActive());
      } else if (intValue == 5) {
        this.packetWriteBuffer = new PacketWriteBuffer(byteBufferWriter.readInt());
      } else if (intValue == 6) {
        this.packetReadBuffer6 = PacketReadBuffer.getPacketReadBuffer(byteBufferWriter.isActive());
      } else if (intValue == 7) {
        this.packetReadBuffer7 = PacketReadBuffer.getPacketReadBuffer(byteBufferWriter.isActive());
      } else if (intValue == 8) {
        this.packetReadBuffer8 = PacketReadBuffer.getPacketReadBuffer(byteBufferWriter.isActive());
      } else if (intValue == 9) {
        this.packetReadBuffer9 = PacketReadBuffer.getPacketReadBuffer(byteBufferWriter.isActive());
      } else if (intValue == 10) {
        this.packetReadBuffer10 = PacketReadBuffer.getPacketReadBuffer(byteBufferWriter.isActive());
      } else if (intValue == 11) {
        this.packetReadBuffer11 = PacketReadBuffer.getPacketReadBuffer(byteBufferWriter.isActive());
      } else if (intValue == 12) {
        this.packetReadBuffer12 = PacketReadBuffer.getPacketReadBuffer(byteBufferWriter.isActive());
      } else if (intValue == 13) {
        this.packetReadBuffer13 = PacketReadBuffer.getPacketReadBuffer(byteBufferWriter.isActive());
      } else if (intValue == 14) {
        this.packetReadBuffer14 = PacketReadBuffer.getPacketReadBuffer(byteBufferWriter.isActive());
      } else if (intValue == 15) {
        this.packetReadBuffer15 = PacketReadBuffer.getPacketReadBuffer(byteBufferWriter.isActive());
      } else if (intValue == 16) {
        this.packetReadBuffer16 = PacketReadBuffer.getPacketReadBuffer(byteBufferWriter.isActive());
      }
    }
  }
}
