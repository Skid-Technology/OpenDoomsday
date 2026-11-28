package com.doomsdayclient.render.texture;

public final class GlTextureUploader1_21 implements TextureUploadCallback {
  public final GlTextureUploadHandle1_21 glTextureUploadHandle1_21;

  public GlTextureUploader1_21(GlTextureUploadHandle1_21 glTextureUploadHandle1_212) {
    this.glTextureUploadHandle1_21 = glTextureUploadHandle1_212;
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
    this.glTextureUploadHandle1_21.textureAllocatorCallback.applyLong(
        longValue, intValue3, intValue4);
  }
}
