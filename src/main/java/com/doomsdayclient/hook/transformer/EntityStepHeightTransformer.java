package com.doomsdayclient.hook.transformer;

import com.doomsdayclient.BootstrapContext;
import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.hook.ClassTransformer;
import com.doomsdayclient.hook.HookCallEmitter;
import com.doomsdayclient.hook.HookRegistry;
import com.doomsdayclient.lib.asm.ClassReader;
import com.doomsdayclient.lib.asm.ClassWriter;
import com.doomsdayclient.lib.asm.tree.ClassNode;
import com.doomsdayclient.lib.asm.tree.InsnList;
import com.doomsdayclient.lib.asm.tree.InsnNode;
import com.doomsdayclient.lib.asm.tree.JumpInsnNode;
import com.doomsdayclient.lib.asm.tree.LabelNode;
import com.doomsdayclient.lib.asm.tree.MethodInsnNode;
import com.doomsdayclient.lib.asm.tree.MethodNode;
import com.doomsdayclient.lib.asm.tree.VarInsnNode;

public final class EntityStepHeightTransformer extends ClassTransformer {
  public EntityStepHeightTransformer(HookRegistry hookRegistry2, DoomsDay doomsDay2) {
    super(
        doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
            ? doomsDay2
                .bootstrapContext
                .getMappingRegistry2()
                .classMappingTable
                .getClassMappings_1_13()
                .mappedClass21
            : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                    MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                ? doomsDay2
                    .bootstrapContext
                    .getMappingRegistry5()
                    .classMappingTable
                    .getClassMappings_1_16()
                    .mappedClass18
                : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                        MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                    ? doomsDay2
                        .bootstrapContext
                        .getMappingRegistry17()
                        .classMappingTable
                        .readClassMappings_1_8_()
                        .mappedClass37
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
      if (!((minecraftVersion = doomsDay2.clientState.minecraftVersion)
              .matchesMinecraftVersion(MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
          ? bootstrapContext
              .getMappingRegistry2()
              .methodMappingTable
              .createMethodMappings_1_1()
              .mappedMethod32
              .matchesString(methodNode.string, methodNode.string2)
          : (minecraftVersion.matchesMinecraftVersion(
                  MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
              ? bootstrapContext
                  .getMappingRegistry5()
                  .methodMappingTable
                  .getMethodMappings_1_13()
                  .mappedMethod26
                  .matchesString(methodNode.string, methodNode.string2)
              : (minecraftVersion.matchesMinecraftVersion(
                      MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                  ? bootstrapContext
                      .getMappingRegistry17()
                      .methodMappingTable
                      .readMethodMappings_1_8()
                      .mappedMethod39
                      .matchesString(methodNode.string, methodNode.string2)
                  : false)))) {
        doomsDay2 = super.doomsDay;
        bootstrapContext = super.doomsDay.bootstrapContext;
        MinecraftVersion minecraftVersion2;
        if (((minecraftVersion2 = doomsDay2.clientState.minecraftVersion)
                .matchesMinecraftVersion(MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
            ? bootstrapContext
                .buildMethodMappings_1_1()
                .mappedMethod83
                .matchesString(methodNode.string, methodNode.string2)
            : (minecraftVersion2.matchesMinecraftVersion(
                    MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                ? bootstrapContext
                    .getMethodMappings_1_8()
                    .mappedMethod58
                    .matchesString(methodNode.string, methodNode.string2)
                : false))) {
          HookCallEmitter hookCallEmitter92 = super.hookRegistry.hookCallEmitter92;
          InsnList insnList = new InsnList();
          if (hookCallEmitter92.isActive()) {
            int intValue = this.computeInt(methodNode, insnList, hookCallEmitter92);
            LabelNode labelNode = new LabelNode();
            insnList.setAbstractInsnNode(new JumpInsnNode(198, labelNode));
            insnList.setAbstractInsnNode(new VarInsnNode(25, intValue));
            insnList.setAbstractInsnNode(new VarInsnNode(25, 0));
            insnList.setAbstractInsnNode(new VarInsnNode(25, 1));
            insnList.setAbstractInsnNode(
                new MethodInsnNode(
                    185,
                    "java/util/function/BiFunction",
                    "apply",
                    "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"));
            insnList.setAbstractInsnNode(new JumpInsnNode(198, labelNode));
            insnList.setAbstractInsnNode(new InsnNode(177));
            insnList.setAbstractInsnNode(labelNode);
          } else {
            insnList.setAbstractInsnNode(new VarInsnNode(25, 0));
            insnList.setAbstractInsnNode(new VarInsnNode(25, 1));
            insnList.setHookCallEmitter(hookCallEmitter92);
            LabelNode labelNode2 = new LabelNode();
            insnList.setAbstractInsnNode(new JumpInsnNode(153, labelNode2));
            insnList.setAbstractInsnNode(new InsnNode(177));
            insnList.setAbstractInsnNode(labelNode2);
          }

          methodNode.insnList.setInsnList(insnList);
        }
      }
    }

    ClassWriter classWriter = new ClassWriter(classReader, 2);
    classNode.setClassWriter(classWriter);
    return classWriter.getByteArray();
  }
}
