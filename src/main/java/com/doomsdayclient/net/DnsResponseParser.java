package com.doomsdayclient.net;

import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;

public final class DnsResponseParser {
  private byte[] bytes;
  private int index;
  private int count;
  private int size;
  private int length;
  private int capacity;
  private int offset;
  private int delay;
  private int ticks;
  private int color;
  private int width;
  private int height;
  private byte[] bytes2;
  private int x;
  public FastArrayList fastArrayList;
  private FastArrayList fastArrayList2;

  public DnsResponseParser() {
    this.fastArrayList = new FastArrayList();
    this.fastArrayList2 = new FastArrayList();
  }

  public DnsResponseParser(byte[] bytes3, int x2, byte[] bytes22) {
    this.x = x2;
    this.bytes2 = bytes22;
    this.bytes = new byte[2];
    byte[] bytes4 = bytes3;
    DnsResponseParser dnsResponseParser = this;
    this.bytes[0] = bytes3[0];
    this.bytes[1] = bytes3[1];
    byte byteValue = bytes3[2];
    this.index = (byteValue & 128) >> 7;
    this.count = (byteValue & 120) >> 3;
    this.size = (byteValue & 4) >> 2;
    this.length = (byteValue & 2) >> 1;
    this.capacity = byteValue & 1;
    byteValue = bytes3[3];
    this.offset = (byteValue & 128) >> 7;
    this.delay = (byteValue & 112) >> 4;
    this.ticks = byteValue & 15;
    this.color = bytes3[6] << 8 | bytes3[7];
    this.width = bytes3[8] << 8 | bytes3[9];
    this.height = bytes3[10] << 8 | bytes3[11];
    DnsResponseParser dnsResponseParser2 = this;

    for (int byteIndex = 0; byteIndex < 2; byteIndex++) {
      if (dnsResponseParser2.bytes[byteIndex] != dnsResponseParser2.bytes2[byteIndex]) {
        throw new ClientRuntimeException(StringTable.STR_THE_RESPONSE_ID_AND_THE_REQUEST_ID);
      }
    }

    switch (this.ticks) {
      case 1:
        throw new ClientRuntimeException(StringTable.STR_THE_NAME_SERVER_WAS_UNABLE_TO_INTE);
      case 2:
        throw new ClientRuntimeException(StringTable.STR_SERVER_FAILURE_THE_NAME_SERVER_WAS);
      case 3:
        throw new ClientRuntimeException(StringTable.STR_NOTFOUND);
      case 4:
        throw new ClientRuntimeException(StringTable.STR_NOT_IMPLEMENTED_THE_NAME_SERVER_DO);
      case 5:
        throw new ClientRuntimeException(StringTable.STR_REFUSED_THE_NAME_SERVER_REFUSES_TO);
      default:
        int index2 = this.x;
        this.fastArrayList = new FastArrayList();

        for (int index3 = 0; index3 < dnsResponseParser.color; index3++) {
          dnsResponseParser.fastArrayList.matchesObject(
              new DnsPacketReader(bytes4, index2, dnsResponseParser.size));
          if ((index2 =
                  ((DnsPacketReader) dnsResponseParser.fastArrayList.getObject(index3)).getIndex())
              == -1) {
            dnsResponseParser.fastArrayList.findObject(index3);
            break;
          }
        }

        for (int index4 = dnsResponseParser.color;
            index4 < dnsResponseParser.width + dnsResponseParser.color;
            index4++) {
          dnsResponseParser.fastArrayList.matchesObject(
              new DnsPacketReader(bytes4, index2, dnsResponseParser.size));
          if ((index2 =
                  ((DnsPacketReader) dnsResponseParser.fastArrayList.getObject(index4)).getIndex())
              == -1) {
            dnsResponseParser.fastArrayList.findObject(index4);
            break;
          }
        }

        dnsResponseParser.fastArrayList2 = new FastArrayList();

        for (int index5 = 0; index5 < dnsResponseParser.height; index5++) {
          dnsResponseParser.fastArrayList2.matchesObject(
              new DnsPacketReader(bytes4, index2, dnsResponseParser.size));
          if ((index2 =
                  ((DnsPacketReader) dnsResponseParser.fastArrayList2.getObject(index5)).getIndex())
              == -1) {
            dnsResponseParser.fastArrayList.findObject(index5);
            return;
          }
        }
    }
  }

  public final byte[] getByteArray() {
    return this.fastArrayList.getIndex() > 0
        ? ((DnsPacketReader) this.fastArrayList.getObject(0)).getByteArray()
        : null;
  }

  public final byte[] getByteArray(int intValue) {
    return this.fastArrayList.getIndex() > 0
        ? WindowsEnvironmentKeys.getByteArray(
            ((DnsPacketReader) this.fastArrayList.getObject(intValue)).getByteArray())
        : null;
  }
}
