package com.doomsdayclient.gui.theme;

import com.doomsdayclient.util.memory.UnsafeMemory;
import java.awt.color.ColorSpace;
import java.awt.image.BufferedImage;
import java.awt.image.ComponentColorModel;
import java.awt.image.DataBufferByte;
import java.awt.image.DataBufferInt;
import java.awt.image.Raster;
import java.awt.image.WritableRaster;

public class CustomFontTextureHandle extends TextureResourceHandle {
  public final BufferedImage bufferedImage;

  public CustomFontTextureHandle(int intValue, int intValue2, int intValue3) {
    super(intValue, intValue2, intValue3);
    this.bufferedImage = new BufferedImage(intValue, intValue2, intValue3);
  }

  public CustomFontTextureHandle(byte[] bytes, int intValue, int intValue2, int intValue3) {
    super(intValue, intValue2, intValue3);
    DataBufferByte dataBufferByte = new DataBufferByte(bytes, bytes.length);
    ColorSpace instance = ColorSpace.getInstance(1003);
    ComponentColorModel componentColorModel = new ComponentColorModel(instance, false, false, 1, 0);
    WritableRaster interleavedRaster =
        Raster.createInterleavedRaster(
            dataBufferByte, intValue, intValue2, intValue, 1, new int[1], null);
    this.bufferedImage = new BufferedImage(componentColorModel, interleavedRaster, false, null);
  }

  @Override
  public Object getObject() {
    return this.bufferedImage.getRaster().getDataBuffer() instanceof DataBufferByte
        ? ((DataBufferByte) this.bufferedImage.getRaster().getDataBuffer()).getData()
        : ((DataBufferInt) this.bufferedImage.getRaster().getDataBuffer()).getData();
  }

  @Override
  public Object readObject() {
    return this.bufferedImage.getGraphics();
  }

  public BufferedImage getBufferedImage() {
    return this.bufferedImage;
  }

  @Override
  public void execute() {
    if (this.bufferedImage.getRaster().getDataBuffer() instanceof DataBufferByte) {
      UnsafeMemory.setByteArray(
          ((DataBufferByte) this.bufferedImage.getRaster().getDataBuffer()).getData());
    } else {
      UnsafeMemory.setIntArray(
          ((DataBufferInt) this.bufferedImage.getRaster().getDataBuffer()).getData());
    }
  }

  @Override
  public TextureResourceHandle getTextureResourceHan() {
    return this;
  }
}
