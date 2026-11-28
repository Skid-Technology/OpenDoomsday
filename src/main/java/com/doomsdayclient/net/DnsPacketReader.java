package com.doomsdayclient.net;

import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.platform.probe.ProbeUtil;

public final class DnsPacketReader {
  private DnsRecordType dnsRecordType;
  private byte[] bytes;
  private byte[] bytes2;
  private int index;
  private boolean enabled;
  private final int count = 1;
  private int size;
  private int length;
  private byte[] bytes3;
  private byte[] bytes4;
  private int capacity = 0;
  private int offset;

  public DnsPacketReader(DnsRecordType dnsRecordType2, byte[] bytes5) {
    this.dnsRecordType = dnsRecordType2;
    this.bytes3 = (byte[]) bytes5.clone();
    this.bytes = new byte[0];
    this.refresh();
    this.update();
  }

  public DnsPacketReader(byte[] bytes5, int index2, int offset2) {
    this.index = index2;
    int byteIndex = this.index;
    if (bytes5[byteIndex] != 0) {
      this.enabled = true;
      byte[] byteValues = new byte[bytes5.length];
      int intValue = this.createInt(bytes5, byteIndex, byteValues, 0);
      this.bytes = WindowsEnvironmentKeys.createByteArray(byteValues, intValue - 1);
      this.refresh();
      this.setByteArray(byteValues);
    }

    int selector = bytes5[this.index++] << 8 | bytes5[this.index++];
    byte byteValue;
    switch (selector) {
      case 1:
        this.dnsRecordType = DnsRecordType.DNS_RECORD_TYPE3;
        byteValue = 1;
        break;
      case 2:
        this.dnsRecordType = DnsRecordType.DNS_RECORD_TYPE2;
        byteValue = 1;
        break;
      case 5:
        this.dnsRecordType = DnsRecordType.DNS_RECORD_TYPE5;
        byteValue = 1;
        break;
      case 15:
        this.dnsRecordType = DnsRecordType.DNS_RECORD_TYPE;
        byteValue = 1;
        break;
      case 28:
        this.dnsRecordType = DnsRecordType.DNS_RECORD_TYPE4;
        byteValue = 1;
        break;
      default:
        this.index = -1;
        byteValue = 0;
    }

    if (byteValue != 0) {
      if ((bytes5[this.index++] << 8 | bytes5[this.index++]) != 1) {
        this.index = -1;
      } else {
        this.index++;
        this.size = bytes5[this.index++] << 8 | bytes5[this.index++];
        this.length = bytes5[this.index++] << 8 | bytes5[this.index++];
        byte[] bytes32;
        if (bytes5[this.index] == 0) {
          bytes32 = new byte[0];
        } else {
          this.enabled = true;
          if (this.dnsRecordType == DnsRecordType.DNS_RECORD_TYPE3) {
            int byteIndex2 = this.index;
            byte[] bytes6 = bytes5;
            if (bytes5[byteIndex2] == 0) {
              bytes32 = new byte[0];
            } else {
              byteIndex = bytes5[byteIndex2] & 255;
              byteIndex2++;
              byte[] byteValues2 = new byte[byteIndex];

              for (int byteValueIndex = 0; byteValueIndex < byteIndex; byteValueIndex++) {
                byteValues2[byteValueIndex] = (byte) bytes6[byteValueIndex + byteIndex2];
              }

              if (this.enabled) {
                this.index += byteIndex + 1;
              }

              bytes32 = byteValues2;
            }
          } else if (this.dnsRecordType != DnsRecordType.DNS_RECORD_TYPE4) {
            if (this.dnsRecordType == DnsRecordType.DNS_RECORD_TYPE2) {
              this.index++;
              byte[] byteValues3 = new byte[bytes5.length];
              int index3 = this.index;
              int intValue2 = this.createInt(bytes5, index3, byteValues3, 0);
              byte[] bytes7 = WindowsEnvironmentKeys.createByteArray(byteValues3, intValue2 - 1);
              this.setByteArray(byteValues3);
              bytes32 = bytes7;
            } else if (this.dnsRecordType == DnsRecordType.DNS_RECORD_TYPE) {
              this.index++;
              this.capacity = bytes5[this.index++] << 8 | bytes5[this.index++];
              byte[] byteValues4 = new byte[bytes5.length];
              int index4 = this.index;
              int intValue3 = this.createInt(bytes5, index4, byteValues4, 0);
              byte[] bytes8 = WindowsEnvironmentKeys.createByteArray(byteValues4, intValue3 - 1);
              this.setByteArray(byteValues4);
              bytes32 = bytes8;
            } else {
              this.index++;
              byte[] byteValues5 = new byte[bytes5.length];
              int index5 = this.index;
              int intValue4 = this.createInt(bytes5, index5, byteValues5, 0);
              byte[] bytes9 = WindowsEnvironmentKeys.createByteArray(byteValues5, intValue4 - 1);
              this.setByteArray(byteValues5);
              bytes32 = bytes9;
            }
          } else {
            int byteIndex3 = this.index;
            byte[] bytes10 = bytes5;
            if (bytes5[byteIndex3] == 0) {
              bytes32 = new byte[0];
            } else {
              byte[] byteValues6 = new byte[byteIndex = bytes5[byteIndex3] & 255];
              byteIndex3++;

              for (int byteValueIndex2 = 0; byteValueIndex2 < byteIndex; byteValueIndex2++) {
                byteValues6[byteValueIndex2] = (byte) bytes10[byteValueIndex2 + byteIndex3];
              }

              if (this.enabled) {
                this.index += byteIndex + 1;
              }

              bytes32 = byteValues6;
            }
          }
        }

        this.bytes3 = bytes32;
        this.update();
      }
    }

    this.offset = offset2;
  }

  private void update() {
    this.bytes4 = new byte[this.bytes3.length];
    new ProbeUtil().setByteArray(this.bytes4);

    for (int bytes3Index = 0; bytes3Index < this.bytes3.length; bytes3Index++) {
      this.bytes3[bytes3Index] = (byte) (this.bytes3[bytes3Index] ^ this.bytes4[bytes3Index]);
    }
  }

  public final int getIndex() {
    return this.index;
  }

  public final byte[] getByteArray() {
    byte[] byteValues = new byte[this.bytes3.length];

    for (int byteValueIndex = 0; byteValueIndex < byteValues.length; byteValueIndex++) {
      byteValues[byteValueIndex] =
          (byte) (this.bytes3[byteValueIndex] ^ this.bytes4[byteValueIndex]);
    }

    return byteValues;
  }

  private boolean matchesByte(byte byteValue) {
    return ((byteValue & 192) == 192);
  }

  private int createInt(byte byteValue, byte byteValue2) {
    return (byteValue & 63) << 8 | byteValue2;
  }

  private void refresh() {
    this.bytes2 = new byte[this.bytes.length];
    new ProbeUtil().setByteArray(this.bytes2);

    for (int byteIndex = 0; byteIndex < this.bytes.length; byteIndex++) {
      this.bytes[byteIndex] = (byte) (this.bytes[byteIndex] ^ this.bytes2[byteIndex]);
    }
  }

  private void setByteArray(byte[] byteArray) {
    for (int byteIndex = 0; byteIndex < byteArray.length; byteIndex++) {
      byteArray[byteIndex] = 0;
    }
  }

  private int createInt(byte[] bytes5, int byteIndex, byte[] bytes6, int count2) {
    while (bytes5[byteIndex] != 0) {
      if (this.matchesByte(bytes5[byteIndex])) {
        this.index += 2;
        this.enabled = false;
        byteIndex = this.createInt(bytes5[byteIndex], bytes5[byteIndex + 1]);
      } else {
        int count3 = bytes5[byteIndex] & 255;

        for (int index2 = 1; index2 <= count3; index2++) {
          bytes6[count2++] = bytes5[index2 + byteIndex];
        }

        if (this.enabled) {
          this.index += count3 + 1;
        }

        bytes6[count2++] = 46;
        byteIndex = byteIndex + count3 + 1;
      }
    }

    return count2;
  }
}
