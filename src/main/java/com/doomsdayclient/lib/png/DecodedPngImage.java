package com.doomsdayclient.lib.png;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.render.TesselatorHelper;
import com.doomsdayclient.render.font.FontCodePointTables;
import com.doomsdayclient.util.io.NativeByteBufferHelper;
import com.doomsdayclient.util.io.SeekableByteStream;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.nio.Buffer;
import java.nio.ByteBuffer;

public final class DecodedPngImage {
  private int index = -1;
  public static DecodedPngImage decodedPngImage;
  public static byte[] bytes;
  private int count;
  private int size;
  private ByteBuffer byteBuffer;

  private DecodedPngImage() {}

  public static DecodedPngImage getDecodedPngImage(byte[] bytes2) {
    PngDecoder pngDecoder = new PngDecoder(new SeekableByteStream(bytes2));
    DecodedPngImage decodedPngImage2;
    (decodedPngImage2 = new DecodedPngImage()).byteBuffer =
        NativeByteBufferHelper.getByteBuffer(
            pngDecoder.getLength() * pngDecoder.getCapacity() << 2);
    decodedPngImage2.count = pngDecoder.getLength();
    decodedPngImage2.size = pngDecoder.getCapacity();
    pngDecoder.applyByteBuffer(
        decodedPngImage2.byteBuffer,
        pngDecoder.getLength() << 2,
        FontCodePointTables.FONT_CODE_POINT_TABLES5);
    ((Buffer) decodedPngImage2.byteBuffer).position(0);
    return decodedPngImage2;
  }

  public final void update() {
    ByteBuffer byteBuffer2 = this.byteBuffer;
    if (!(this.index != -1)) {
      this.index = TesselatorHelper.readInt();
    }

    TesselatorHelper.setInt(this.index);
    TesselatorHelper.applyInt(3553, 33085, 0);
    TesselatorHelper.applyInt(3553, 33082, 0);
    TesselatorHelper.applyInt(3553, 33083, 0);
    TesselatorHelper.applyInt(3312, 0);
    TesselatorHelper.applyInt(3313, 0);
    if (ClientState.dirty) {
      TesselatorHelper.applyInt(3314, this.count);
    } else {
      TesselatorHelper.applyInt(3314, 0);
    }

    TesselatorHelper.applyInt(3315, 0);
    TesselatorHelper.applyInt(3316, 0);
    TesselatorHelper.applyInt(3317, 4);
    TesselatorHelper.applyInt(3553, 10242, 10497);
    TesselatorHelper.applyInt(3553, 10243, 10497);
    TesselatorHelper.applyInt(3553, 10241, 9729);
    TesselatorHelper.applyInt(3553, 10240, 9729);
    TesselatorHelper.applyInt(3553, 0, 6408, this.count, this.size, 0, 6408, 5121, byteBuffer2);
    UnsafeMemory.setByteBuffer(this.byteBuffer);
    this.byteBuffer = null;
  }

  public final int getIndex() {
    return this.index;
  }

  public final void refresh() {
    if (this.index > 0) {
      TesselatorHelper.onInt(this.index);
      this.index = -1;
    }
  }
}
