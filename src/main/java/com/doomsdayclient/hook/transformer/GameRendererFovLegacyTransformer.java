package com.doomsdayclient.hook.transformer;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.hook.HookRegistry;
import com.doomsdayclient.lib.asm.ClassReader;
import com.doomsdayclient.lib.asm.ClassWriter;
import com.doomsdayclient.lib.asm.tree.ClassNode;
import com.doomsdayclient.lib.asm.tree.MethodNode;

public final class GameRendererFovLegacyTransformer extends GameRendererPipelineTransformer {
  public GameRendererFovLegacyTransformer(HookRegistry hookRegistry2, DoomsDay doomsDay2) {
    super(
        doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V26_2)
            ? doomsDay2.bootstrapContext.getClassMappings_1_8_().mappedClass94
            : null,
        hookRegistry2,
        doomsDay2);
  }

  @Override
  public final boolean isActive() {
    return super.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V26_2);
  }

  @Override
  public final byte[] getByteArray(byte[] bytes) {
    ClassReader classReader = new ClassReader(bytes);
    ClassNode classNode = new ClassNode();
    classReader.applyClassVisitor(classNode, 0);

    for (int list12Index = 0; list12Index < classNode.list12.size(); list12Index++) {
      MethodNode methodNode = (MethodNode) classNode.list12.get(list12Index);
      DoomsDay doomsDay2 = super.doomsDay;
      if ((super.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V26_2)
          ? doomsDay2
              .bootstrapContext
              .getMethodMappings_1_8()
              .mappedMethod2
              .matchesString(methodNode.string, methodNode.string2)
          : false)) {
        this.setMethodNode(methodNode);
      }
    }

    ClassWriter classWriter = new ClassWriter(classReader, 2);
    classNode.setClassWriter(classWriter);
    return classWriter.getByteArray();
  }
}
