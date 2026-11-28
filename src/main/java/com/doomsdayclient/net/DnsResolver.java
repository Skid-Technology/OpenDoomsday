package com.doomsdayclient.net;

import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastHashMap;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.util.Arrays;

public final class DnsResolver {
  private static byte[] bytes = new byte[] {8, 8, 8, 8};
  private static byte[] bytes2 =
      new byte[] {32, 1, 72, 96, 72, 96, 0, 0, 0, 0, 0, 0, 0, 0, -120, -120};
  public static SocketFactory socketFactory;
  private static FastHashMap fastHashMap = new FastHashMap();
  private static FastHashMap fastHashMap2 = new FastHashMap();

  static {
    ProtectedString ddImgUcozNet = StringTable.STR_LOCALHOST;
    fastHashMap.createObject(
        ddImgUcozNet,
        createDnsResponseParser(DnsRecordType.DNS_RECORD_TYPE3, new byte[] {127, 0, 0, 1}));
    fastHashMap2.createObject(
        ddImgUcozNet,
        createDnsResponseParser(
            DnsRecordType.DNS_RECORD_TYPE4,
            new byte[] {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1}));
    ddImgUcozNet = StringTable.STR_DD_IMG_UCOZ_NET;
    fastHashMap.createObject(
        ddImgUcozNet,
        createDnsResponseParser(DnsRecordType.DNS_RECORD_TYPE3, new byte[] {-63, 109, -9, 7}));
    ddImgUcozNet = StringTable.STR_DD_IMG2_UCOZ_NET;
    fastHashMap.createObject(
        ddImgUcozNet,
        createDnsResponseParser(DnsRecordType.DNS_RECORD_TYPE3, new byte[] {-63, 109, -9, 7}));
  }

  public static byte[] getByteArray() {
    return new byte[] {-91, 22, -60, 0};
  }

  private static DnsResponseParser createDnsResponseParser(
      DnsRecordType dnsRecordType, byte[] bytes3) {
    DnsResponseParser dnsResponseParser = new DnsResponseParser();
    DnsPacketReader dnsPacketReader = new DnsPacketReader(dnsRecordType, bytes3);
    dnsResponseParser.fastArrayList.matchesObject(dnsPacketReader);
    return dnsResponseParser;
  }

  public static DnsResponseParser getDnsResponseParser(ProtectedString hostname) {
    return resolve(bytes, hostname, DnsRecordType.DNS_RECORD_TYPE3);
  }

  public static DnsResponseParser findDnsResponseParser(ProtectedString hostname) {
    return resolve(bytes2, hostname, DnsRecordType.DNS_RECORD_TYPE4);
  }

  private static DnsResponseParser resolve(
      byte[] serverAddress, ProtectedString hostname, DnsRecordType recordType) {
    FastHashMap cache =
        recordType == DnsRecordType.DNS_RECORD_TYPE3
            ? fastHashMap
            : recordType == DnsRecordType.DNS_RECORD_TYPE4 ? fastHashMap2 : null;
    DnsResponseParser cachedResponse =
        cache == null ? null : (DnsResponseParser) cache.getObject(hostname);
    if (cachedResponse != null) {
      return cachedResponse;
    }

    byte[] responseBytes = new byte[1024];
    try {
      PlainSocketChannel channel = socketFactory.getPlainSocketChannel();
      for (int attempt = 0; attempt < 4; attempt++) {
        byte[] queryBytes = null;
        byte[] requestId = null;
        DnsResponseParser response;
        try {
          for (int connectionAttempt = 0; connectionAttempt < 4; connectionAttempt++) {
            try {
              channel.setByteArray(serverAddress);
              DnsQueryPacket query = new DnsQueryPacket(hostname, recordType);
              queryBytes = query.getByteArray();
              requestId = query.bytes;
              break;
            } catch (Exception connectionFailure) {
              Thread.sleep(20L);
              if (queryBytes != null) {
                Arrays.fill(queryBytes, (byte) 0);
              }
            }
          }
          channel.createInt(queryBytes, queryBytes.length);
          channel.getInt(responseBytes);
          response = new DnsResponseParser(responseBytes, queryBytes.length, requestId);
        } catch (Exception lookupFailure) {
          Thread.sleep(20L);
          continue;
        } finally {
          if (queryBytes != null) {
            Arrays.fill(queryBytes, (byte) 0);
          }
          channel.update();
        }
        if (cache != null) {
          cache.createObject(hostname, response);
        }
        return response;
      }
      return null;
    } catch (InterruptedException interruption) {
      UnsafeMemory.setThrowable(interruption);
      return null;
    } catch (Exception failure) {
      throw new RuntimeException(failure);
    } finally {
      Arrays.fill(responseBytes, 0, serverAddress.length, (byte) 0);
    }
  }
}
