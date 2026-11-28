package com.doomsdayclient.render.shader;

public final class NoopShaderUniforms extends ShaderUniformBridge {
  private NoopShaderUniforms() {}

  @Override
  public final void applyInt(int intValue, int intValue2, int intValue3) {}

  @Override
  public final Object getObject(int intValue) {
    return null;
  }

  @Override
  public final Object createObject(Object value, Object value2) {
    return null;
  }

  @Override
  public final boolean matchesObject(Object value, Object value2, int intValue, int intValue2) {
    return false;
  }

  @Override
  public final void execute() {}

  @Override
  public final void setObject(Object object) {}

  @Override
  public final boolean isActive() {
    return true;
  }

  @Override
  public final int getInt(Object value) {
    return -1;
  }

  @Override
  public final boolean isValid() {
    return false;
  }

  @Override
  public final Object getObject() {
    return null;
  }

  @Override
  public final int getInt() {
    return -1;
  }

  @Override
  public final Object readObject() {
    return null;
  }

  public NoopShaderUniforms(byte byteValue) {
    this();
  }
}
