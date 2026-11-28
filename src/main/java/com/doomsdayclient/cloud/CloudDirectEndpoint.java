package com.doomsdayclient.cloud;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.net.DnsResolver;
import com.doomsdayclient.net.DnsResponseParser;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.FastArrayList;

public final class CloudDirectEndpoint extends CloudEndpoint {
  private FastArrayList fastArrayList;
  private long address;

  public CloudDirectEndpoint(ProtectedString text, int intValue) {
    super(text, intValue);
  }

  public final FastArrayList getFastArrayList() {
    if (this.fastArrayList == null) {
      this.fastArrayList = new FastArrayList();
    }

    int total = this.getOffset();
    if (this.fastArrayList.getIndex() == 0) {
      this.address = DoomsDay.getLong();
      DnsResponseParser dnsResponseParser;
      if ((dnsResponseParser = DnsResolver.getDnsResponseParser(super.protectedString)) != null) {
        for (int index2 = 0; index2 < dnsResponseParser.fastArrayList.getIndex(); index2++) {
          IpAddressParser ipAddressParser =
              new IpAddressParser(dnsResponseParser.getByteArray(index2));
          CloudHttpEndpoint cloudHttpEndpoint;
          (cloudHttpEndpoint =
                  new CloudHttpEndpoint(
                      super.protectedString, ipAddressParser, super.length, super.capacity))
              .appendInt(total);
          this.fastArrayList.matchesObject(cloudHttpEndpoint);
          total += 100;
        }
      }

      DnsResponseParser dnsResponseParser2;
      if ((dnsResponseParser2 = DnsResolver.findDnsResponseParser(super.protectedString)) != null) {
        for (int index3 = 0; index3 < dnsResponseParser2.fastArrayList.getIndex(); index3++) {
          IpAddressParser ipAddressParser2 =
              new IpAddressParser(dnsResponseParser2.getByteArray(index3));
          CloudHttpEndpoint cloudHttpEndpoint2;
          (cloudHttpEndpoint2 =
                  new CloudHttpEndpoint(
                      super.protectedString, ipAddressParser2, super.length, super.capacity))
              .appendInt(total);
          this.fastArrayList.matchesObject(cloudHttpEndpoint2);
          total += 100;
        }
      }
    }

    return this.fastArrayList;
  }

  public final long getAddress() {
    return this.address;
  }

  public final boolean isActive() {
    return (this.fastArrayList != null && this.fastArrayList.getIndex() > 0);
  }
}
