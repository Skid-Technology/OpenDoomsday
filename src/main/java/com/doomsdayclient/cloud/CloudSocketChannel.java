package com.doomsdayclient.cloud;

import com.doomsdayclient.crypto.ChaCha20Cipher;
import com.doomsdayclient.crypto.CipherStreamException;
import com.doomsdayclient.crypto.Curve25519Field;
import com.doomsdayclient.crypto.KeyDerivationHelper;
import com.doomsdayclient.crypto.PacketPadding;
import com.doomsdayclient.exception.ClientException;
import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.exception.NativeSocketException;
import com.doomsdayclient.jvm.CloudReconnectDelayHelper;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.net.AbstractSocketStream;
import com.doomsdayclient.platform.probe.ProbeUtil;
import com.doomsdayclient.text.HexCodec;
import com.doomsdayclient.text.ProtectedAppendable;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.io.ByteBufferWriter;
import com.doomsdayclient.util.memory.UnsafeMemory;

public final class CloudSocketChannel extends EncryptedCloudChannel {
  private ChaCha20Cipher chaCha20Cipher;
  private ChaCha20Cipher chaCha20Cipher2;
  private AbstractSocketStream abstractSocketStream;
  private int index;
  private int count;
  private CloudHttpEndpoint cloudHttpEndpoint;
  public int size;

  public CloudSocketChannel(AbstractSocketStream abstractSocketStream2, int count2) {
    this.abstractSocketStream = abstractSocketStream2;
    this.index = 0;
    this.count = count2;
  }

  public final int getInt(CloudHttpEndpoint cloudHttpEndpoint2) {
    ProtectedAppendable protectedAppendable = new ProtectedAppendable();
    PacketPadding packetPadding = new PacketPadding();
    KeyDerivationHelper keyDerivationHelper = new KeyDerivationHelper();
    new CloudSendWorker(
            this, cloudHttpEndpoint2, packetPadding, keyDerivationHelper, protectedAppendable)
        .tick();
    protectedAppendable.setInt(6000);
    if (keyDerivationHelper.object != null) {
      cloudHttpEndpoint2.endpointSelector.setInt(0);
      UnsafeMemory.setThrowable((Throwable) keyDerivationHelper.object);
      return 0;
    } else if (!packetPadding.enabled) {
      cloudHttpEndpoint2.endpointSelector.setInt(0);
      throw new ClientRuntimeException(StringTable.STR_CONNECT_TIMEOUT);
    } else {
      this.cloudHttpEndpoint = cloudHttpEndpoint2;
      return 0;
    }
  }

  public final CloudHttpEndpoint getCloudHttpEndpoint() {
    return this.cloudHttpEndpoint;
  }

  private byte[] createByteArray(byte[] bytes, int length) {
    int count2;
    if ((count2 = length - bytes.length) == 0) {
      return bytes;
    } else if (count2 > 0) {
      byte[] byteValues = new byte[length];

      for (int byteIndex = 0; byteIndex < bytes.length; byteIndex++) {
        byteValues[count2 + byteIndex] = bytes[byteIndex];
      }

      return byteValues;
    } else {
      count2 = 0;

      for (int byteIndex2 = 0; byteIndex2 < bytes.length && bytes[byteIndex2] == 0; byteIndex2++) {
        count2++;
      }

      if (count2 == 0) {
        throw new ClientRuntimeException(StringTable.STR_ZERO_0);
      } else {
        byte[] byteValues2 = new byte[length];

        for (int byteValueIndex = 0; byteValueIndex < byteValues2.length; byteValueIndex++) {
          byteValues2[byteValueIndex] = bytes[count2 + byteValueIndex];
        }

        return byteValues2;
      }
    }
  }

  private int getInt(int intValue) {
    if (intValue == 0) {
      return 32;
    } else if (intValue == 1) {
      return 64;
    } else if (intValue == 2) {
      return 96;
    } else if (intValue == 3) {
      return 128;
    } else if (intValue == 4) {
      return 192;
    } else if (intValue == 5) {
      return 256;
    } else {
      return intValue == 6 ? 384 : 0;
    }
  }

  public final int createInt(byte[] bytes, int intValue, int intValue2) {
    synchronized (this.chaCha20Cipher) {
      try {
        intValue2 = this.abstractSocketStream.computeInt(bytes, intValue, intValue2);
        this.chaCha20Cipher.applyByteArray(bytes, intValue, intValue2, bytes, intValue);
        this.cloudHttpEndpoint.endpointSelector.address += intValue2;
        return intValue2;
      } catch (NativeSocketException nativeSocketException) {
        this.cloudHttpEndpoint.endpointSelector.setInt(1);
        throw new ClientException(
            new ProtectedStringBuilder(StringTable.STR_FAILED_TO_RECV)
                .appendInt(nativeSocketException.getIndex()));
      }
    }
  }

  @Override
  public final byte[] getByteArray(int length) {
    synchronized (this.chaCha20Cipher) {
      byte[] byteValues = new byte[length];

      try {
        int intValue;
        if ((intValue = this.abstractSocketStream.createInt(byteValues, byteValues.length))
            < byteValues.length) {
          throw new ClientException(
              new ProtectedStringBuilder(StringTable.STR_FAILED_TO_RECV)
                  .appendInt(intValue)
                  .appendProtectedCharSeque(StringTable.STR_SYMBOL_7F84)
                  .appendInt(byteValues.length));
        }

        int length2 = byteValues.length;
        this.chaCha20Cipher.applyByteArray(byteValues, 0, length2, byteValues, 0);
        this.cloudHttpEndpoint.endpointSelector.address += intValue;
        return byteValues;
      } catch (NativeSocketException nativeSocketException) {
        this.cloudHttpEndpoint.endpointSelector.setInt(1);
        throw new ClientException(
            new ProtectedStringBuilder(StringTable.STR_FAILED_TO_RECV)
                .appendInt(nativeSocketException.getIndex()));
      }
    }
  }

  @Override
  public final int getInt() {
    synchronized (this.chaCha20Cipher) {
      try {
        byte[] byteValues = new byte[1];
        if (this.abstractSocketStream.computeInt(byteValues, 0, 1) == 0) {
          return -1;
        }

        int intValue2 = this.chaCha20Cipher.getByte(byteValues[0]) & 255;
        this.cloudHttpEndpoint.endpointSelector.address++;
        return intValue2;
      } catch (NativeSocketException nativeSocketException) {
        this.cloudHttpEndpoint.endpointSelector.setInt(1);
        throw new ClientException(
            new ProtectedStringBuilder(StringTable.STR_FAILED_TO_RECV)
                .appendInt(nativeSocketException.getIndex()));
      }
    }
  }

  public final void setByteBufferWriter(ByteBufferWriter byteBufferWriter) {
    synchronized (this.chaCha20Cipher2) {
      byte[] bytes = byteBufferWriter.getBytes();
      int index2 = byteBufferWriter.getIndex();
      this.chaCha20Cipher2.applyByteArray(bytes, 0, index2, bytes, 0);

      try {
        int intValue;
        if ((intValue = this.abstractSocketStream.findInt(bytes, 0, index2)) < index2) {
          ProtectedString text;
          ClientLog.applyProtectedCharSeque(
              text =
                  new ProtectedStringBuilder(StringTable.STR_FAILED_TO_SEND)
                      .appendInt(intValue)
                      .appendProtectedCharSeque(StringTable.STR_SYMBOL_7F84)
                      .appendInt(index2)
                      .getProtectedString());
          throw new ClientException(text);
        }

        this.cloudHttpEndpoint.endpointSelector.handle += intValue;
      } catch (NativeSocketException nativeSocketException) {
        this.cloudHttpEndpoint.endpointSelector.setInt(2);
        ProtectedString text2 =
            new ProtectedStringBuilder(StringTable.STR_FAILED_TO_SEND)
                .appendInt(nativeSocketException.getIndex())
                .getProtectedString();
        throw new ClientException(text2);
      }
    }
  }

  public final void execute() {
    if (this.cloudHttpEndpoint != null) {
      this.cloudHttpEndpoint.endpointSelector.execute();
    }

    try {
      this.abstractSocketStream.update();
    } catch (Throwable exception) {
    }
  }

  public static void applyCloudSocketChannel(
      CloudSocketChannel cloudSocketChannel, CloudHttpEndpoint cloudHttpEndpoint2) {
    cloudSocketChannel.cloudHttpEndpoint = cloudHttpEndpoint2;

    try {
      if (!cloudSocketChannel.abstractSocketStream.isActive()) {
        byte[] bytes = cloudHttpEndpoint2.getIpAddressParser().getByteArray();
        cloudHttpEndpoint2.endpointSelector.index++;
        cloudSocketChannel.abstractSocketStream.applyByteArray(
            bytes, cloudHttpEndpoint2.capacity, cloudSocketChannel.count);
        UnsafeMemory.setByteArray(bytes);
        cloudHttpEndpoint2.endpointSelector.count++;
        cloudHttpEndpoint2.endpointSelector.update();
      }
    } catch (Throwable exception) {
      cloudHttpEndpoint2.endpointSelector.setInt(0);
      UnsafeMemory.setThrowable(exception);
    }

    try {
      Curve25519Field curve25519Field = Curve25519Field.getCurve25519Field(2L);
      Curve25519Field curve25519Field2 =
          new Curve25519Field(StringTable.STR_1117419801429464989838601291737629);
      int intValue = cloudSocketChannel.getInt(cloudSocketChannel.index);
      ProbeUtil probeUtil = new ProbeUtil();
      Curve25519Field curve25519Field3 = new Curve25519Field(intValue << 3, probeUtil);
      curve25519Field = curve25519Field.append(curve25519Field3, curve25519Field2, null);
      byte[] byteValues = new byte[intValue + 16];
      cloudSocketChannel.abstractSocketStream.getCount();
      byte[] bytes2 = byteValues;
      ProbeUtil probeUtil2 = new ProbeUtil();
      byteValues[0] = 22;
      byteValues[1] = 3;

      while (bytes2[0] == 22) {
        bytes2[0] = (byte) probeUtil2.getInt();
      }

      while (bytes2[1] == 3) {
        bytes2[1] = (byte) probeUtil2.getInt();
      }

      bytes2[2] = 0;
      bytes2[5] = (byte) (11 + probeUtil2.findInt(4));

      do {
        bytes2[3] = (byte) probeUtil2.getInt();
        bytes2[4] = (byte) probeUtil2.getInt();
        bytes2[6] = (byte) probeUtil2.getInt();
        bytes2[7] = (byte) probeUtil2.getInt();

        for (int byteIndex = 8; byteIndex < 16; byteIndex++) {
          bytes2[byteIndex] = (byte) probeUtil2.getInt();
        }
      } while (CloudReconnectDelayHelper.createInt(bytes2, 16) % 63 != 0);

      byte[] bytes3 = cloudSocketChannel.createByteArray(curve25519Field.getByteArray(), intValue);

      for (int byteValueIndex = 16; byteValueIndex < byteValues.length; byteValueIndex++) {
        byteValues[byteValueIndex] = bytes3[byteValueIndex - 16];
      }

      try {
        int length = byteValues.length;
        int intValue2;
        if ((intValue2 = cloudSocketChannel.abstractSocketStream.findInt(byteValues, 0, length))
            < length) {
          throw new CipherStreamException(
              new ProtectedStringBuilder(StringTable.STR_FAILED_TO_SEND_STAGE_1)
                  .appendInt(intValue2)
                  .appendProtectedCharSeque(StringTable.STR_SYMBOL_7F84)
                  .appendInt(length));
        }

        cloudSocketChannel.cloudHttpEndpoint.endpointSelector.handle += intValue2;
      } catch (NativeSocketException nativeSocketException) {
        throw new CipherStreamException(
            new ProtectedStringBuilder(StringTable.STR_FAILED_TO_SEND_STAGE_1)
                .appendInt(nativeSocketException.getIndex()));
      }

      byte[] byteValues2 = new byte[cloudSocketChannel.getInt(cloudSocketChannel.index)];
      int byteValueIndex2 =
          cloudSocketChannel.abstractSocketStream.createInt(byteValues2, byteValues2.length);

      try {
        if (byteValueIndex2 < byteValues2.length) {
          throw new CipherStreamException(
              new ProtectedStringBuilder(StringTable.STR_FAILED_TO_RECV_STAGE_2)
                  .appendInt(byteValueIndex2)
                  .appendProtectedCharSeque(StringTable.STR_SYMBOL_7F84)
                  .appendInt(byteValues2.length));
        }

        cloudSocketChannel.cloudHttpEndpoint.endpointSelector.address += byteValueIndex2;
      } catch (NativeSocketException nativeSocketException2) {
        throw new CipherStreamException(
            new ProtectedStringBuilder(StringTable.STR_FAILED_TO_RECV_STAGE_2)
                .appendInt(nativeSocketException2.getIndex()));
      }

      byte[] bytes4 =
          new Curve25519Field(1, byteValues2)
              .append(curve25519Field3, curve25519Field2, null)
              .getByteArray();
      byte[] bytes5;
      if ((bytes2 = cloudSocketChannel.createByteArray(bytes4, intValue)).length == 32) {
        bytes5 = UnsafeMemory.findByteArray(bytes2);
      } else {
        byte[] byteValues3 = new byte[32];
        int quotient = bytes2.length / 32;

        for (int byteValueIndex3 = 0; byteValueIndex3 < byteValues3.length; byteValueIndex3++) {
          byteValues3[byteValueIndex3] = bytes2[byteValueIndex3 * quotient];
        }

        bytes5 = byteValues3;
      }

      cloudSocketChannel.chaCha20Cipher = new ChaCha20Cipher();
      byte[] byteValues4 = new byte[] {72, 112, 94, 74, 124, 59, 27, 94};
      cloudSocketChannel.chaCha20Cipher.applyByteArray(
          UnsafeMemory.findByteArray(bytes5), byteValues4);
      cloudSocketChannel.chaCha20Cipher2 = new ChaCha20Cipher();
      byte[] byteValues5 = new byte[] {49, 25, 122, 79, 95, 31, 80, 74};
      cloudSocketChannel.chaCha20Cipher2.applyByteArray(
          UnsafeMemory.findByteArray(bytes5), byteValues5);
      int intValue3 = cloudSocketChannel.getInt();
      int intValue4 = cloudSocketChannel.getInt();
      cloudSocketChannel.size = (intValue3 << 8) + intValue4;
      long value;
      if ((value =
              ((long) (bytes2 = cloudSocketChannel.getByteArray(8))[0] << 56)
                  + ((long) (bytes2[1] & 255) << 48)
                  + ((long) (bytes2[2] & 255) << 40)
                  + ((long) (bytes2[3] & 255) << 32)
                  + ((long) (bytes2[4] & 255) << 24)
                  + ((bytes2[5] & 255) << 16)
                  + ((bytes2[6] & 255) << 8)
                  + (bytes2[7] & 255))
          != 62699508129976805L) {
        throw new CipherStreamException(
            new ProtectedStringBuilder(StringTable.STR_MAGIC_WRONG)
                .appendString(HexCodec.getString(value)));
      } else {
        cloudHttpEndpoint2.endpointSelector.size++;
      }
    } catch (Throwable exception2) {
      cloudHttpEndpoint2.endpointSelector.setInt(3);
      cloudHttpEndpoint2.endpointSelector.execute();
      UnsafeMemory.setThrowable(exception2);
    }
  }
}
