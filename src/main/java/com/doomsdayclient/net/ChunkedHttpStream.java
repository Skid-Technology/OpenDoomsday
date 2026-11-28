package com.doomsdayclient.net;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.platform.probe.ProbeUtil;
import com.doomsdayclient.text.HexCodec;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.memory.UnsafeMemory;

public final class ChunkedHttpStream extends AbstractSocketStream {
  private static byte[] bytes = StringTable.STR_HTTP.buildByteArray();
  private static byte[] bytes2 = StringTable.STR_CONTENT_LENGTH.buildByteArray();
  private static byte[] bytes3 = StringTable.STR_R_N_R_N.buildByteArray();
  private static byte[] bytes4 = StringTable.STR_N_N.buildByteArray();
  private static byte[] bytes5 = StringTable.STR_TRANSFER_ENCODING_CHUNKED.buildByteArray();
  private static byte[] bytes6 = StringTable.STR_DATE.buildByteArray();
  private static int index;
  private static int count;
  private BufferedSocketChannel bufferedSocketChannel;
  private ProtectedString protectedString;
  private ProtectedString protectedString2;
  private ProtectedString protectedString3;
  private ChunkedTransferReader chunkedTransferReader = new ChunkedTransferReader((byte) 0);

  static {
    ProbeUtil probeUtil;
    index = (probeUtil = new ProbeUtil()).getInt();
    count = probeUtil.getInt();
    UnsafeMemory.applyByteArray(bytes, index, count);
    UnsafeMemory.applyByteArray(bytes2, index, count);
    UnsafeMemory.applyByteArray(bytes3, index, count);
    UnsafeMemory.applyByteArray(bytes4, index, count);
    UnsafeMemory.applyByteArray(bytes5, index, count);
    UnsafeMemory.applyByteArray(bytes6, index, count);
  }

  public ChunkedHttpStream(
      BufferedSocketChannel bufferedSocketChannel2,
      ProtectedString protectedString22,
      ProtectedString protectedString4) {
    this.bufferedSocketChannel = bufferedSocketChannel2;
    this.protectedString2 = protectedString22;
    this.protectedString = protectedString4;
  }

  @Override
  public final void applyByteArray(byte[] bytes7, int intValue, int intValue2) {
    this.protectedString3 = UnsafeMemory.getProtectedString();
    this.bufferedSocketChannel.applyByteArray(bytes7, 80, intValue2);
  }

  @Override
  public final int createInt(byte[] bytes7, int intValue, int intValue2) {
    ProtectedStringBuilder builder;
    (builder = new ProtectedStringBuilder()).appendProtectedCharSeque(StringTable.STR_POST);
    builder.appendProtectedCharSeque(this.protectedString);
    builder.appendProtectedCharSeque(StringTable.STR_HTTP_1_1_R_N);
    builder.appendProtectedCharSeque(StringTable.STR_HOST);
    builder.appendProtectedCharSeque(this.protectedString2);
    builder.appendProtectedCharSeque(StringTable.STR_R_N);
    builder.appendProtectedCharSeque(StringTable.STR_COOKIE);
    builder.appendProtectedCharSeque(StringTable.STR_DATA3);
    builder.appendProtectedCharSeque(this.protectedString3);
    builder.appendProtectedCharSeque(StringTable.STR_R_N);
    builder.appendProtectedCharSeque(StringTable.STR_CONTENT_TYPE_APPLICATION_OCTET_STR);
    builder.appendProtectedCharSeque(StringTable.STR_CONTENT_LENGTH);
    builder.appendInt(intValue2);
    builder.appendProtectedCharSeque(StringTable.STR_R_N);
    builder.appendProtectedCharSeque(StringTable.STR_CONNECTION_KEEP_ALIVE_R_N_R_N);
    byte[] bytes8 = builder.readByteArray();
    this.bufferedSocketChannel.findInt(bytes8, 0, bytes8.length);
    UnsafeMemory.setByteArray(bytes8);
    return this.bufferedSocketChannel.findInt(bytes7, intValue, intValue2);
  }

  @Override
  public final int computeInt(byte[] destination, int offset, int length) {
    if (this.chunkedTransferReader.getInt2() == 0) {
      this.chunkedTransferReader.tick();
    }
    for (int attempt = 0; attempt < 10 && this.chunkedTransferReader.getInt2() <= 0; attempt++) {
      this.readResponse();
    }
    return this.chunkedTransferReader.createInt(destination, offset, length);
  }

  @Override
  public final void update() {
    this.bufferedSocketChannel.update();
  }

  @Override
  public final int getCount() {
    return 80;
  }

  @Override
  public final int getInt(ChunkedTransferReader chunkedTransferReader2) {
    return 0;
  }

  @Override
  public final boolean isActive() {
    return this.bufferedSocketChannel.isActive();
  }

  private void readResponse() {
    int savedReadPosition = this.chunkedTransferReader.getCount();

    try {
      int searchOffset = this.chunkedTransferReader.buildInt();
      int contentLength = -1;
      int headerEnd = -1;
      int statusCode = -1;
      boolean chunkedEncoding = false;
      int chunkLength = 0;
      int headerStart = -1;
      int bodyOffset = -1;
      boolean needsRead = true;
      int iteration = 0;

      while (++iteration <= 100000) {
        if (needsRead && this.bufferedSocketChannel.getInt(this.chunkedTransferReader) <= 0) {
          return;
        }

        if (statusCode == -1) {
          UnsafeMemory.applyByteArray(bytes, index, count);
          headerStart = this.chunkedTransferReader.createInt(bytes, searchOffset);
          UnsafeMemory.applyByteArray(bytes, index, count);
          if (headerStart == -1) {
            ClientLog.setProtectedCharSeque(StringTable.STR_NO_HEADERS_WTF);
            return;
          }

          int statusStart;
          if ((statusStart = this.chunkedTransferReader.createInt((byte) 32, headerStart)) < 0) {
            ClientLog.setProtectedCharSeque(StringTable.STR_SECONDSPACE_0);
            return;
          }

          int statusEnd;
          if ((statusEnd = this.chunkedTransferReader.createInt((byte) 32, statusStart + 1)) < 0) {
            ClientLog.setProtectedCharSeque(StringTable.STR_SECONDSPACE_0);
            return;
          }

          try {
            statusCode = this.chunkedTransferReader.createInt(statusStart + 1, statusEnd);
          } catch (Throwable failure) {
            ClientLog.setProtectedCharSeque(StringTable.STR_PARSERESPONSECODE);
            ClientLog.applyThrowable(failure);
            return;
          }
        }

        if (headerEnd == -1) {
          UnsafeMemory.applyByteArray(bytes3, index, count);
          headerEnd = this.chunkedTransferReader.createInt(bytes3, headerStart);
          UnsafeMemory.applyByteArray(bytes3, index, count);
          if (headerEnd >= 0) {
            headerEnd += bytes3.length;
          } else {
            UnsafeMemory.applyByteArray(bytes4, index, count);
            headerEnd = this.chunkedTransferReader.createInt(bytes4, headerStart);
            UnsafeMemory.applyByteArray(bytes4, index, count);
            if (headerEnd >= 0) {
              headerEnd += bytes4.length;
            }
          }

          bodyOffset = headerEnd;
          if (headerEnd < 0) {
            needsRead = true;
          }

          if (headerEnd < 0 && this.chunkedTransferReader.buildInt() - headerStart > 8192) {
            ClientLog.setProtectedCharSeque(StringTable.STR_NOT_FOUND_HEADERS_END_8192);
            return;
          }
        }

        if (bodyOffset >= 0) {
          if (contentLength == -1 && !chunkedEncoding) {
            UnsafeMemory.applyByteArray(bytes2, index, count);
            int lengthHeader =
                this.chunkedTransferReader.computeInt(bytes2, headerStart, bodyOffset);
            UnsafeMemory.applyByteArray(bytes2, index, count);
            int lengthEnd;
            if (lengthHeader > 0
                && (lengthEnd = this.chunkedTransferReader.createInt((byte) 10, lengthHeader))
                    > 0) {
              if (this.chunkedTransferReader.findByte(lengthEnd - 1) == 13) {
                lengthEnd += -1;
              }

              contentLength =
                  this.chunkedTransferReader.createInt(lengthHeader + bytes2.length, lengthEnd);
            }

            UnsafeMemory.applyByteArray(bytes5, index, count);
            chunkedEncoding =
                this.chunkedTransferReader.computeInt(bytes5, headerStart, bodyOffset) >= 0;
            UnsafeMemory.applyByteArray(bytes5, index, count);
            this.chunkedTransferReader.writeInt(headerStart, bodyOffset);
            this.chunkedTransferReader.setCount(headerStart);
            bodyOffset = headerStart;
          }

          if (chunkedEncoding) {
            if (chunkLength == 0) {
              if (this.chunkedTransferReader.getInt2() >= 4) {
                if ((chunkLength =
                        HexCodec.getInt(this.chunkedTransferReader.createProtectedString()))
                    == 0) {
                  this.chunkedTransferReader.createProtectedString();
                  if (this.chunkedTransferReader.getInt2() == 0) {
                    return;
                  }

                  searchOffset = this.chunkedTransferReader.getCount();
                  contentLength = -1;
                  headerEnd = -1;
                  statusCode = -1;
                  chunkedEncoding = false;
                  chunkLength = 0;
                  headerStart = -1;
                  bodyOffset = -1;
                  needsRead = false;
                }
              } else {
                needsRead = true;
              }
            }

            if (chunkLength > 0) {
              if (this.chunkedTransferReader.getInt2() >= chunkLength + 2) {
                this.chunkedTransferReader.setInt2(chunkLength);
                this.chunkedTransferReader.createProtectedString();
                chunkLength = 0;
                needsRead = false;
              } else {
                needsRead = true;
              }
            }
          } else {
            if (contentLength < 0) {
              ClientLog.setProtectedCharSeque(StringTable.STR_HTTP_HEADERS_NOT_CONTAINS_CONTENT);
              return;
            }

            if (this.chunkedTransferReader.getInt2() == contentLength) {
              return;
            }

            if (this.chunkedTransferReader.getInt2() > contentLength) {
              searchOffset = this.chunkedTransferReader.getCount() + contentLength;
              contentLength = -1;
              headerEnd = -1;
              statusCode = -1;
              chunkedEncoding = false;
              chunkLength = 0;
              headerStart = -1;
              bodyOffset = -1;
              needsRead = false;
            } else {
              needsRead = true;
            }
          }
        }
      }

      ClientLog.setProtectedCharSeque(StringTable.STR_INFINITY_HTTP_LOOP);
    } finally {
      this.chunkedTransferReader.setCount(savedReadPosition);
    }
  }
}
