package com.doomsdayclient.net;

import com.doomsdayclient.platform.probe.ProbeUtil;
import com.doomsdayclient.text.ProtectedString;

public final class DnsQueryPacket {
  private ProtectedString protectedString;
  private DnsRecordType dnsRecordType;
  public byte[] bytes;

  public DnsQueryPacket(ProtectedString protectedString2, DnsRecordType dnsRecordType2) {
    this.protectedString = protectedString2;
    this.dnsRecordType = dnsRecordType2;
    this.bytes = new byte[2];
    new ProbeUtil().setByteArray(this.bytes);
  }

  public final byte[] getByteArray() {
    int total = 0;
    ProtectedString protectedString2 = this.protectedString;
    int index = 1;

    for (int index2 = 0; index2 < protectedString2.getInt(); index2++) {
      if (protectedString2.getChar(index2) == '.') {
        index++;
      }
    }

    int[] intValues = new int[index];
    int byteValueIndex = 0;
    index = 0;

    for (int index3 = 0; index3 < protectedString2.getInt(); index3++) {
      if (protectedString2.getChar(index3) == '.') {
        intValues[index++] = index3 - byteValueIndex;
        byteValueIndex = index3 + 1;
      }
    }

    intValues[index] = protectedString2.getInt() - byteValueIndex;

    for (int index4 = 0; index4 < intValues.length; index4++) {
      total += intValues[index4] + 1;
    }

    byte[] byteValues = new byte[total + 12 + 5];
    byteValues[0] = this.bytes[0];
    byteValues[1] = this.bytes[1];
    byteValues[2] = 1;
    byteValues[3] = 0;
    byteValues[4] = 0;
    byteValues[5] = 1;
    byteValues[6] = 0;
    byteValues[7] = 0;
    byteValues[8] = 0;
    byteValues[9] = 0;
    byteValues[10] = 0;
    byteValues[11] = 0;
    byteValueIndex = 12;
    int intValue = 0;
    index = 0;

    for (int index5 = 0; index5 < this.protectedString.getInt(); index5++) {
      if (this.protectedString.getChar(index5) == '.') {
        byteValues[byteValueIndex++] = (byte) intValues[index];

        for (int index6 = 0; index6 < intValues[index]; index6++) {
          byteValues[byteValueIndex++] = (byte) this.protectedString.getChar(intValue + index6);
        }

        index++;
        intValue = index5 + 1;
      }
    }

    byteValues[byteValueIndex++] = (byte) intValues[index];

    for (int index7 = 0; index7 < intValues[index]; index7++) {
      byteValues[byteValueIndex++] = (byte) this.protectedString.getChar(intValue + index7);
    }

    byteValues[byteValueIndex++] = 0;
    byteValues[byteValueIndex++] = 0;
    if (this.dnsRecordType == DnsRecordType.DNS_RECORD_TYPE3) {
      byteValues[byteValueIndex++] = 1;
    } else if (this.dnsRecordType == DnsRecordType.DNS_RECORD_TYPE4) {
      byteValues[byteValueIndex++] = 28;
    } else if (this.dnsRecordType == DnsRecordType.DNS_RECORD_TYPE2) {
      byteValues[byteValueIndex++] = 2;
    } else if (this.dnsRecordType == DnsRecordType.DNS_RECORD_TYPE) {
      byteValues[byteValueIndex++] = 15;
    }

    byteValues[byteValueIndex++] = 0;
    byteValues[byteValueIndex] = 1;
    return byteValues;
  }
}
