package com.doomsdayclient.net;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.text.HexCodec;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.io.ByteBufferWriter;
import com.doomsdayclient.util.memory.UnsafeMemory;
import com.doomsdayclient.util.thread.ClientWorkerThread;

public final class HttpRequestTask extends ClientWorkerThread {
  private HttpClient httpClient;
  public long address;

  public HttpRequestTask(HttpClient client) {
    super((byte) 0);
    this.httpClient = client;
    this.address = DoomsDay.getLong();
  }

  @Override
  public final void execute() {
    ProtectedString responseDate = null;
    int contentLength = -1;
    int bodyOffset = -1;
    int statusCode = -1;
    byte[] primaryAddress = null;
    byte[] fallbackAddress = null;
    ByteBufferWriter response = null;
    byte[] httpPrefix = StringTable.STR_HTTP.buildByteArray();
    byte[] contentLengthHeader = StringTable.STR_CONTENT_LENGTH.buildByteArray();
    byte[] headerSeparator = StringTable.STR_R_N_R_N.buildByteArray();
    byte[] shortHeaderSeparator = StringTable.STR_N_N.buildByteArray();
    byte[] chunkedHeader = StringTable.STR_TRANSFER_ENCODING_CHUNKED.buildByteArray();
    byte[] dateHeader = StringTable.STR_DATE.buildByteArray();
    try {
      try {
        DnsResponseParser dnsResponse;
        if ((dnsResponse = DnsResolver.getDnsResponseParser(this.httpClient.protectedString))
                == null
            || dnsResponse.getByteArray() == null) {
          throw new RuntimeException();
        }

        primaryAddress = dnsResponse.getByteArray();
      } catch (Exception dnsFailure) {
        primaryAddress = (byte[]) this.httpClient.bytes.clone();
      }

      try {
        if (primaryAddress == null) {
          throw new NullPointerException();
        }

        this.httpClient.httpSocketChannel.transfer(primaryAddress, this.httpClient.index);
        UnsafeMemory.setByteArray(primaryAddress);
      } catch (Throwable connectionFailure) {
        try {
          DnsResponseParser fallbackDnsResponse;
          if ((fallbackDnsResponse =
                      DnsResolver.findDnsResponseParser(this.httpClient.protectedString))
                  .fastArrayList.getIndex()
              <= 0) {
            throw new RuntimeException();
          }

          fallbackAddress =
              (byte[])
                  ((DnsPacketReader) fallbackDnsResponse.fastArrayList.getObject(0))
                      .getByteArray()
                      .clone();
        } catch (Exception ignoredDnsFailure) {
        }

        this.httpClient.httpSocketChannel.transfer(fallbackAddress, this.httpClient.index);
      }

      ProtectedStringBuilder request;
      (request = new ProtectedStringBuilder()).appendProtectedCharSeque(StringTable.STR_GET2);
      request.appendProtectedCharSeque(this.httpClient.protectedString3);
      request.appendProtectedCharSeque(StringTable.STR_HTTP_1_1_R_N);
      request.appendProtectedCharSeque(StringTable.STR_USER_AGENT_JAVA_R_N);
      request.appendProtectedCharSeque(StringTable.STR_HOST);
      request.appendProtectedCharSeque(this.httpClient.protectedString);
      request.appendProtectedCharSeque(StringTable.STR_R_N);
      request.appendProtectedCharSeque(StringTable.STR_ACCEPT_TEXT_HTML_IMAGE_GIF_IMAGE_J);
      request.appendProtectedCharSeque(StringTable.STR_CONNECTION_CLOSE_R_N_R_N);
      byte[] requestBytes = request.readByteArray();
      this.httpClient.httpSocketChannel.sendPacket(requestBytes, requestBytes.length);
      UnsafeMemory.setByteArray(requestBytes);
      int responseOffset = (response = new ByteBufferWriter()).buildInt();
      boolean chunked = false;
      int chunkBytesRemaining = 0;
      int headersOffset = -1;
      int headersEnd = -1;
      boolean needsRead = true;
      for (int iterations = 0; iterations <= 100000; iterations++) {
        if (iterations == 100000) {
          ClientLog.setProtectedCharSeque(StringTable.STR_2_INFINITY_HTTP_LOOP);
          return;
        }

        if (needsRead) {
          if (this.httpClient.httpSocketChannel.transfer(response) <= 0) {
            return;
          }

          this.address = DoomsDay.getLong();
        }

        if (statusCode == -1) {
          if ((headersOffset = response.createInt(httpPrefix, responseOffset)) == -1) {
            ClientLog.setProtectedCharSeque(StringTable.STR_2_NO_HEADERS_WTF);
            return;
          }

          int statusStart;
          if ((statusStart = response.createInt((byte) 32, headersOffset)) < 0) {
            ClientLog.setProtectedCharSeque(StringTable.STR_2_SECONDSPACE_0);
            return;
          }

          int statusEnd;
          if ((statusEnd = response.createInt((byte) 32, statusStart + 1)) < 0) {
            ClientLog.setProtectedCharSeque(StringTable.STR_2_SECONDSPACE_0);
            return;
          }

          try {
            statusCode = response.createInt(statusStart + 1, statusEnd);
          } catch (Throwable parseFailure) {
            ClientLog.setProtectedCharSeque(StringTable.STR_2_PARSERESPONSECODE);
            ClientLog.applyThrowable(parseFailure);
            return;
          }
        }

        if (bodyOffset == -1) {
          if ((bodyOffset = response.createInt(headerSeparator, headersOffset)) >= 0) {
            bodyOffset += headerSeparator.length;
          } else if ((bodyOffset = response.createInt(shortHeaderSeparator, headersOffset)) >= 0) {
            bodyOffset += shortHeaderSeparator.length;
          }

          headersEnd = bodyOffset;
          if (bodyOffset < 0) {
            needsRead = true;
          }

          if (bodyOffset < 0 && response.buildInt() - headersOffset > 8192) {
            ClientLog.setProtectedCharSeque(StringTable.STR_2_NOT_FOUND_HEADERS_END_8192);
            return;
          }
        }

        if (headersEnd >= 0) {
          int headerStart;
          int headerEnd;
          if (responseDate == null
              && (headerStart = response.computeInt(dateHeader, headersOffset, headersEnd)) > 0
              && (headerEnd = response.createInt((byte) 10, headerStart)) > 0) {
            if (response.findByte(headerEnd - 1) == 13) {
              headerEnd--;
            }

            responseDate =
                response.createProtectedString(
                    headerStart + dateHeader.length, headerEnd - (headerStart + dateHeader.length));
            this.httpClient.protectedString4 = responseDate;
          }

          if (contentLength == -1 && !chunked) {
            if ((headerStart = response.computeInt(contentLengthHeader, headersOffset, headersEnd))
                    > 0
                && (headerEnd = response.createInt((byte) 10, headerStart)) > 0) {
              if (response.findByte(headerEnd - 1) == 13) {
                headerEnd--;
              }

              contentLength =
                  response.createInt(headerStart + contentLengthHeader.length, headerEnd);
              this.httpClient.count = contentLength;
            }

            chunked = response.computeInt(chunkedHeader, headersOffset, headersEnd) >= 0;
            response.writeInt(headersOffset, headersEnd);
            response.setCount(headersOffset);
            headersEnd = headersOffset;
          }

          if (chunked) {
            if (chunkBytesRemaining == 0) {
              if (response.getInt2() >= 4) {
                chunkBytesRemaining = HexCodec.getInt(response.createProtectedString());
                this.httpClient.count += chunkBytesRemaining;
                if (chunkBytesRemaining == 0) {
                  response.createProtectedString();
                  if (response.getInt2() == 0) {
                    break;
                  }

                  responseOffset = response.getCount();
                  contentLength = -1;
                  bodyOffset = -1;
                  statusCode = -1;
                  chunked = false;
                  chunkBytesRemaining = 0;
                  headersOffset = -1;
                  headersEnd = -1;
                  needsRead = false;
                }
              } else {
                needsRead = true;
              }
            }

            if (chunkBytesRemaining > 0) {
              if (response.getInt2() >= chunkBytesRemaining + 2) {
                response.setInt2(chunkBytesRemaining);
                response.createProtectedString();
                chunkBytesRemaining = 0;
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

            if (response.getInt2() == contentLength) {
              break;
            }

            if (response.getInt2() > contentLength) {
              responseOffset = response.getCount() + contentLength;
              contentLength = -1;
              bodyOffset = -1;
              statusCode = -1;
              chunked = false;
              chunkBytesRemaining = 0;
              headersOffset = -1;
              headersEnd = -1;
              needsRead = false;
            } else {
              needsRead = true;
            }
          }
        }
      }

      this.httpClient.bytes3 = response.createByteArray(0, response.buildInt());
      this.httpClient.size = statusCode;
    } catch (Throwable failure) {
      if (bodyOffset != -1 && response != null) {
        contentLength = response.getIndex() - bodyOffset;
        this.httpClient.bytes3 = response.createByteArray(bodyOffset, contentLength);
        this.httpClient.size = statusCode;
      } else {
        this.httpClient.throwable = failure;
        ClientLog.setProtectedCharSeque(StringTable.protectedString9);
        ClientLog.applyThrowable(failure);
      }
    } finally {
      if (primaryAddress != null) {
        UnsafeMemory.setByteArray(primaryAddress);
      }
      if (fallbackAddress != null) {
        UnsafeMemory.setByteArray(fallbackAddress);
      }
      if (response != null) {
        response.tick();
      }
      UnsafeMemory.setByteArray(httpPrefix);
      UnsafeMemory.setByteArray(dateHeader);
      UnsafeMemory.setByteArray(contentLengthHeader);
      UnsafeMemory.setByteArray(chunkedHeader);
      UnsafeMemory.setByteArray(headerSeparator);
      UnsafeMemory.setByteArray(shortHeaderSeparator);
      try {
        this.httpClient.httpSocketChannel.transfer();
      } catch (Throwable closeFailure) {
        // The request failure, if any, is retained on the client.
      }
    }
  }
}
