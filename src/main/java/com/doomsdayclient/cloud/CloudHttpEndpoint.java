package com.doomsdayclient.cloud;

import com.doomsdayclient.bridge.CallMarker;
import com.doomsdayclient.bridge.NativeBridge;
import com.doomsdayclient.net.AbstractSocketStream;
import com.doomsdayclient.net.BufferedSocketChannel;
import com.doomsdayclient.net.ChunkedHttpStream;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public final class CloudHttpEndpoint extends CloudEndpoint implements CallMarker {
  private final IpAddressParser ipAddressParser;
  public final EndpointSelector endpointSelector = new EndpointSelector();
  private ProtectedString protectedString2;

  public CloudHttpEndpoint(ProtectedString text, int intValue) {
    super(text, intValue);
    this.ipAddressParser = IpAddressParser.getIpAddressParser(text);
  }

  public CloudHttpEndpoint(
      ProtectedString text, IpAddressParser ipAddressParser2, int intValue, int intValue2) {
    super(text, intValue, intValue2);
    this.ipAddressParser = ipAddressParser2;
  }

  public final IpAddressParser getIpAddressParser() {
    return this.ipAddressParser;
  }

  public final ProtectedString getProtectedString2() {
    return this.protectedString2;
  }

  public final AbstractSocketStream getAbstractSocketStre(NativeBridge nativeBridge) {
    if (super.length == count) {
      ProtectedString protectedString3 = super.protectedString;
      return new ChunkedHttpStream(
          new BufferedSocketChannel(nativeBridge),
          protectedString3,
          StringTable.STR_FONT_ARIAL_3_128_2_PNG);
    } else {
      return new BufferedSocketChannel(nativeBridge);
    }
  }

  @Override
  public final ProtectedString getProtectedString() {
    ProtectedStringBuilder builder;
    (builder = new ProtectedStringBuilder()).appendCallMarker(this.ipAddressParser);
    builder.appendChar(' ');
    builder.appendInt(super.capacity);
    builder.appendChar(' ');
    if (super.length == 0) {
      builder.appendProtectedCharSeque(StringTable.STR_PAST_TLS);
    } else if (super.length == count) {
      builder.appendProtectedCharSeque(StringTable.STR_OVER_HTTP);
    } else if (super.length == size) {
      builder.appendProtectedCharSeque(StringTable.STR_CUSTOM_PORT);
    }

    return builder.getProtectedString();
  }

  @Override
  public final void setProtectedStringBui(ProtectedStringBuilder protectedStringBui) {
    protectedStringBui.appendProtectedCharSeque(this.getProtectedString());
  }

  @Override
  public final boolean equals(Object other2) {
    if (this == other2) {
      return true;
    } else if (other2 == null) {
      return false;
    } else if (this.getClass() != other2.getClass()) {
      return false;
    } else {
      CloudHttpEndpoint other = (CloudHttpEndpoint) other2;
      if (this.ipAddressParser == null) {
        if (other.ipAddressParser != null) {
          return false;
        }
      } else if (!this.ipAddressParser.equals(other.ipAddressParser)) {
        return false;
      }

      if (super.length != other.length) {
        return false;
      } else {
        return (!(super.capacity != other.capacity));
      }
    }
  }
}
