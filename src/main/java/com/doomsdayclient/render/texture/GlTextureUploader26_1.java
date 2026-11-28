package com.doomsdayclient.render.texture;

public final class GlTextureUploader26_1 implements TextureUploadCallback {
  public final GlTextureUploadHandle26_1 glTextureUploadHandle26_1;

  public GlTextureUploader26_1(GlTextureUploadHandle26_1 glTextureUploadHandle26_12) {
    this.glTextureUploadHandle26_1 = glTextureUploadHandle26_12;
  }

  @Override
  public final void applyLong(
      long longValue,
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4,
      int intValue5,
      int intValue6) {
    this.glTextureUploadHandle26_1.textureAllocatorCallback.applyLong(
        longValue, intValue3, intValue4);
  }
}
