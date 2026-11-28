package com.doomsdayclient.render.font;

import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.jvm.ClientDiagnosticsRunner;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.net.HttpClient;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.memory.UnsafeMemory;

public final class CloudFontAssetLoader extends PackedFontDataLoader {
  private ProtectedString[] protectedStrings;
  private ProtectedString[] protectedStrings2;
  private ProtectedString[] protectedStrings3;
  private int index;

  public CloudFontAssetLoader(ProtectedString[] protectedStrings4) {
    this.protectedStrings = protectedStrings4;
    this.protectedStrings2 = new ProtectedString[this.protectedStrings.length];
    this.protectedStrings3 = new ProtectedString[this.protectedStrings.length];

    for (int protectedStringIndex = 0;
        protectedStringIndex < protectedStrings4.length;
        protectedStringIndex++) {
      this.protectedStrings2[protectedStringIndex] =
          this.protectedStrings[protectedStringIndex].append(
              0, this.protectedStrings[protectedStringIndex].fromInt(47));
      this.protectedStrings3[protectedStringIndex] =
          this.protectedStrings[protectedStringIndex].withInt(
              this.protectedStrings[protectedStringIndex].fromInt(47));
    }

    byte[] bytes = this.createByteArray(null, StringTable.STR_FONTS_TXT);
    SystemFontLoader.protectedStrings = new ProtectedString(bytes).getProtectedStringArray('\n');
    UnsafeMemory.setByteArray(bytes);
  }

  @Override
  public final byte[] createByteArray(ProtectedString text, ProtectedString text2) {
    Throwable clientRuntimeException = null;
    byte count = 1;
    if (this.index > 0) {
      count = 2;
    }

    for (int index2 = 0; index2 < count; index2++) {
      for (int index3 = this.index; index3 < this.protectedStrings.length; index3++) {
        try {
          ProtectedStringBuilder builder =
              new ProtectedStringBuilder(this.protectedStrings3[index3]);
          if (text != null) {
            builder.appendProtectedCharSeque(text);
            builder.appendChar('/');
          }

          builder.appendProtectedCharSeque(text2);
          ProtectedString path =
              builder.getProtectedString().append(StringTable.STR_SPACE, StringTable.STR_20);
          HttpClient httpClient;
          if ((httpClient = HttpClient.createHttpClient(this.protectedStrings2[index3], path))
              != null) {
            ClientDiagnosticsRunner.clientDiagnosticsRunner.setProtectedString(
                httpClient.protectedString4);
            if (httpClient.protectedString4 != null) {
              ClientDiagnosticsRunner.clientDiagnosticsRunner.setBoolean(false);
            }
          }

          if (httpClient.size == 200) {
            if (httpClient.count == httpClient.bytes3.length) {
              this.index = index3;
              return httpClient.bytes3;
            }

            ClientLog.setProtectedCharSeque(
                new ProtectedStringBuilder(StringTable.STR_NOT_FULLY_RECEIVED_IMAGE)
                    .appendInt(httpClient.count)
                    .appendChar(' ')
                    .appendInt(httpClient.bytes3.length));
          }
        } catch (Throwable exception) {
          clientRuntimeException = exception;
        }
      }

      this.index = 0;
    }

    if (clientRuntimeException instanceof ClientRuntimeException) {
      throw (ClientRuntimeException) clientRuntimeException;
    } else {
      ClientLog.applyThrowable(clientRuntimeException);
      throw new ClientRuntimeException(clientRuntimeException);
    }
  }

  @Override
  public final byte[] createByteArray(
      ProtectedString text, int intValue, int intValue2, int intValue3) {
    ProtectedStringBuilder builder = new ProtectedStringBuilder(text);
    if (intValue == -1 && intValue3 == -1) {
      builder.appendChar('_');
      builder.appendInt(intValue2);
      builder.appendChar('_');
      builder.appendChar('S');
    } else {
      builder.appendChar('_');
      builder.appendInt(intValue);
      builder.appendChar('_');
      builder.appendInt(intValue2);
      builder.appendChar('_');
      builder.appendInt(intValue3);
    }

    builder.appendChar('.');
    builder.appendString("png");
    ProtectedString text2 = builder.getProtectedString();
    Throwable clientRuntimeException = null;
    byte count = 1;
    if (this.index > 0) {
      count = 2;
    }

    for (int index2 = 0; index2 < count; index2++) {
      for (int index3 = this.index; index3 < this.protectedStrings.length; index3++) {
        try {
          ProtectedString host = this.protectedStrings2[index3];
          ProtectedString path = this.protectedStrings3[index3];
          ProtectedStringBuilder builder2 = new ProtectedStringBuilder(path);
          if (text != null) {
            builder2.appendProtectedCharSeque(text);
            builder2.appendChar('/');
          }

          builder2.appendProtectedCharSeque(text2);
          path = builder2.getProtectedString().append(StringTable.STR_SPACE, StringTable.STR_20);
          HttpClient httpClient;
          if ((httpClient = HttpClient.createHttpClient(host, path)) != null) {
            ClientDiagnosticsRunner.clientDiagnosticsRunner.setProtectedString(
                httpClient.protectedString4);
            if (httpClient.protectedString4 != null) {
              ClientDiagnosticsRunner.clientDiagnosticsRunner.setBoolean(false);
            }
          }

          if (httpClient.size == 200) {
            if (httpClient.count == httpClient.bytes3.length) {
              this.index = index3;
              return httpClient.bytes3;
            }

            ClientLog.setProtectedCharSeque(
                new ProtectedStringBuilder(StringTable.STR_NOT_FULLY_RECEIVED_IMAGE)
                    .appendInt(httpClient.count)
                    .appendChar(' ')
                    .appendInt(httpClient.bytes3.length));
          }
        } catch (Throwable exception) {
          clientRuntimeException = exception;
        }
      }

      this.index = 0;
    }

    if (clientRuntimeException instanceof ClientRuntimeException) {
      throw (ClientRuntimeException) clientRuntimeException;
    } else {
      throw new ClientRuntimeException(clientRuntimeException);
    }
  }
}
