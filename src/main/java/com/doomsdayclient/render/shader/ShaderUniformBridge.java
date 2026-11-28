package com.doomsdayclient.render.shader;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.render.vulkan.VulkanShaderPipeline;

public abstract class ShaderUniformBridge {
  public static ShaderUniformBridge shaderUniformBridge;

  public static ShaderUniformBridge getShaderUniformBridg() {
    if (shaderUniformBridge == null) {
      if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V26_2)) {
        shaderUniformBridge = new NoopShaderUniforms((byte) 0);
      } else {
        shaderUniformBridge = (ShaderUniformBridge) Reflector.getObject(VulkanShaderPipeline.class);
      }
    }

    return shaderUniformBridge;
  }

  public abstract void applyInt(int intValue, int intValue2, int intValue3);

  public abstract Object getObject(int intValue);

  public abstract Object createObject(Object value, Object value2);

  public abstract boolean matchesObject(Object value, Object value2, int intValue, int intValue2);

  public abstract void execute();

  public abstract void setObject(Object object);

  public abstract boolean isActive();

  public abstract int getInt(Object value);

  public abstract boolean isValid();

  public abstract Object getObject();

  public abstract int getInt();

  public abstract Object readObject();
}
