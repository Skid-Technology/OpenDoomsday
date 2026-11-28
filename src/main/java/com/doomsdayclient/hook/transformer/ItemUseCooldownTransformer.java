package com.doomsdayclient.hook.transformer;

import com.doomsdayclient.BootstrapContext;
import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.hook.ClassTransformer;
import com.doomsdayclient.hook.HookCallEmitter;
import com.doomsdayclient.hook.HookRegistry;
import com.doomsdayclient.lib.asm.ClassReader;
import com.doomsdayclient.lib.asm.ClassWriter;
import com.doomsdayclient.lib.asm.tree.AbstractInsnNode;
import com.doomsdayclient.lib.asm.tree.ClassNode;
import com.doomsdayclient.lib.asm.tree.InsnList;
import com.doomsdayclient.lib.asm.tree.InsnNode;
import com.doomsdayclient.lib.asm.tree.JumpInsnNode;
import com.doomsdayclient.lib.asm.tree.LabelNode;
import com.doomsdayclient.lib.asm.tree.MethodInsnNode;
import com.doomsdayclient.lib.asm.tree.MethodNode;
import com.doomsdayclient.lib.asm.tree.VarInsnNode;

public final class ItemUseCooldownTransformer extends ClassTransformer {
  public ItemUseCooldownTransformer(HookRegistry hookRegistry2, DoomsDay doomsDay2) {
    super(
        doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
            ? doomsDay2.bootstrapContext.getClassMappings_1_13().mappedClass76
            : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                    MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                ? doomsDay2.bootstrapContext.getClassMappings_1_16().mappedClass104
                : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                        MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                    ? doomsDay2.bootstrapContext.getClassMappings_1_8_().mappedClass121
                    : null)),
        hookRegistry2,
        doomsDay2);
  }

  @Override
  public final byte[] getByteArray(byte[] bytes) {
    ClassReader classReader = new ClassReader(bytes);
    ClassNode classNode = new ClassNode();
    classReader.applyClassVisitor(classNode, 0);

    for (int list12Index = 0; list12Index < classNode.list12.size(); list12Index++) {
      MethodNode methodNode = (MethodNode) classNode.list12.get(list12Index);
      DoomsDay doomsDay2 = super.doomsDay;
      BootstrapContext bootstrapContext = super.doomsDay.bootstrapContext;
      MinecraftVersion minecraftVersion;
      if (((minecraftVersion = doomsDay2.clientState.minecraftVersion)
              .matchesMinecraftVersion(MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
          ? bootstrapContext
              .getMethodMappings_1_12()
              .mappedMethod80
              .matchesString(methodNode.string, methodNode.string2)
          : (minecraftVersion.matchesMinecraftVersion(
                  MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
              ? bootstrapContext
                  .buildMethodMappings_1_1()
                  .mappedMethod112
                  .matchesString(methodNode.string, methodNode.string2)
              : (minecraftVersion.matchesMinecraftVersion(
                      MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                  ? bootstrapContext
                      .getMethodMappings_1_8()
                      .mappedMethod85
                      .matchesString(methodNode.string, methodNode.string2)
                  : false)))) {
        HookCallEmitter hookCallEmitter110 = super.hookRegistry.hookCallEmitter110;
        InsnList insnList = new InsnList();
        int intValue = this.findInt(methodNode, insnList, hookCallEmitter110);
        LabelNode labelNode = new LabelNode();
        insnList.setAbstractInsnNode(new JumpInsnNode(198, labelNode));
        insnList.setAbstractInsnNode(new VarInsnNode(25, intValue));
        insnList.setAbstractInsnNode(new InsnNode(1));
        insnList.setAbstractInsnNode(
            new MethodInsnNode(
                185,
                "java/util/function/Function",
                "apply",
                "(Ljava/lang/Object;)Ljava/lang/Object;"));
        insnList.setAbstractInsnNode(new InsnNode(87));
        insnList.setAbstractInsnNode(labelNode);
        methodNode.insnList.setInsnList(insnList);

        for (AbstractInsnNode index = methodNode.insnList.getAbstractInsnNode();
            index != null;
            index = index.getAbstractInsnNode2()) {
          if (index.getIndex() == 177) {
            insnList = new InsnList();
            if (hookCallEmitter110.isActive()) {
              int intValue2 = this.findInt(methodNode, insnList, hookCallEmitter110);
              labelNode = new LabelNode();
              insnList.setAbstractInsnNode(new JumpInsnNode(198, labelNode));
              insnList.setAbstractInsnNode(new VarInsnNode(25, intValue2));
              insnList.setAbstractInsnNode(new VarInsnNode(25, 0));
              insnList.setAbstractInsnNode(
                  new MethodInsnNode(
                      185,
                      "java/util/function/Function",
                      "apply",
                      "(Ljava/lang/Object;)Ljava/lang/Object;"));
              insnList.setAbstractInsnNode(new InsnNode(87));
              insnList.setAbstractInsnNode(labelNode);
            }

            methodNode.insnList.updateAbstractInsnNode(index, insnList);
          }
        }
      }
    }

    ClassWriter classWriter = new ClassWriter(classReader, 2);
    classNode.setClassWriter(classWriter);
    return classWriter.getByteArray();
  }
}
