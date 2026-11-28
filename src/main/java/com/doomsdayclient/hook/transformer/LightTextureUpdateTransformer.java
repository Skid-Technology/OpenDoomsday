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
import com.doomsdayclient.lib.asm.tree.JumpInsnNode;
import com.doomsdayclient.lib.asm.tree.LabelNode;
import com.doomsdayclient.lib.asm.tree.MethodInsnNode;
import com.doomsdayclient.lib.asm.tree.MethodNode;
import com.doomsdayclient.lib.asm.tree.VarInsnNode;

public final class LightTextureUpdateTransformer extends ClassTransformer {
  public LightTextureUpdateTransformer(HookRegistry hookRegistry2, DoomsDay doomsDay2) {
    super(
        doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
            ? doomsDay2
                .bootstrapContext
                .getMappingRegistry2()
                .classMappingTable
                .getClassMappings_1_13()
                .mappedClass11
            : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                    MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                ? doomsDay2
                    .bootstrapContext
                    .getMappingRegistry5()
                    .classMappingTable
                    .getClassMappings_1_16()
                    .mappedClass10
                : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                        MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                    ? doomsDay2
                        .bootstrapContext
                        .getMappingRegistry17()
                        .classMappingTable
                        .readClassMappings_1_8_()
                        .mappedClass30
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
              .getMappingRegistry2()
              .methodMappingTable
              .createMethodMappings_1_1()
              .mappedMethod19
              .matchesString(methodNode.string, methodNode.string2)
          : (minecraftVersion.matchesMinecraftVersion(
                  MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
              ? bootstrapContext
                  .getMappingRegistry5()
                  .methodMappingTable
                  .getMethodMappings_1_13()
                  .mappedMethod14
                  .matchesString(methodNode.string, methodNode.string2)
              : (minecraftVersion.matchesMinecraftVersion(
                      MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                  ? bootstrapContext
                      .getMappingRegistry17()
                      .methodMappingTable
                      .readMethodMappings_1_8()
                      .mappedMethod32
                      .matchesString(methodNode.string, methodNode.string2)
                  : false)))) {
        HookCallEmitter hookCallEmitter20 = super.hookRegistry.hookCallEmitter20;
        InsnList insnList = new InsnList();
        if (hookCallEmitter20.isActive()) {
          int intValue = this.createInt(methodNode, insnList, hookCallEmitter20);
          LabelNode labelNode = new LabelNode();
          insnList.setAbstractInsnNode(new JumpInsnNode(198, labelNode));
          insnList.setAbstractInsnNode(new VarInsnNode(25, intValue));
          insnList.setAbstractInsnNode(new MethodInsnNode(185, "java/lang/Runnable", "run", "()V"));
          insnList.setAbstractInsnNode(labelNode);
        } else {
          insnList.setHookCallEmitter(hookCallEmitter20);
        }

        methodNode.insnList.setInsnList(insnList);
        AbstractInsnNode abstractInsnNode = methodNode.insnList.getAbstractInsnNode2();

        while (abstractInsnNode != null && abstractInsnNode.getIndex() != 177) {
          abstractInsnNode = abstractInsnNode.getAbstractInsnNode();
        }

        HookCallEmitter hookCallEmitter21 = super.hookRegistry.hookCallEmitter21;
        InsnList insnList2 = new InsnList();
        if (hookCallEmitter21.isActive()) {
          int intValue2 = this.createInt(methodNode, insnList2, hookCallEmitter21);
          LabelNode labelNode2 = new LabelNode();
          insnList2.setAbstractInsnNode(new JumpInsnNode(198, labelNode2));
          insnList2.setAbstractInsnNode(new VarInsnNode(25, intValue2));
          insnList2.setAbstractInsnNode(
              new MethodInsnNode(185, "java/lang/Runnable", "run", "()V"));
          insnList2.setAbstractInsnNode(labelNode2);
        } else {
          insnList2.setHookCallEmitter(hookCallEmitter21);
        }

        methodNode.insnList.updateAbstractInsnNode(abstractInsnNode, insnList2);
      }
    }

    ClassWriter classWriter = new ClassWriter(classReader, 2);
    classNode.setClassWriter(classWriter);
    return classWriter.getByteArray();
  }
}
