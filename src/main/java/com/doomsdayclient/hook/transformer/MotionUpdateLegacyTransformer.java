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

public final class MotionUpdateLegacyTransformer extends ClassTransformer {
  public MotionUpdateLegacyTransformer(HookRegistry hookRegistry2, DoomsDay doomsDay2) {
    super(
        doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                MinecraftVersion.V1_9, MinecraftVersion.V1_12_2)
            ? doomsDay2
                .bootstrapContext
                .computeMappingRegistry()
                .classMappingTable
                .getClassMappings_1_12()
                .mappedClass32
            : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                    MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                ? doomsDay2
                    .bootstrapContext
                    .getMappingRegistry2()
                    .classMappingTable
                    .getClassMappings_1_13()
                    .mappedClass33
                : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                        MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                    ? doomsDay2
                        .bootstrapContext
                        .getMappingRegistry5()
                        .classMappingTable
                        .getClassMappings_1_16()
                        .mappedClass28
                    : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                            MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                        ? doomsDay2.bootstrapContext.getClassMappings_1_8_().mappedClass9
                        : null))),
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
              .matchesMinecraftVersion(MinecraftVersion.V1_9, MinecraftVersion.V1_12_2)
          ? bootstrapContext
              .getMethodMappings_1_13()
              .mappedMethod54
              .matchesString(methodNode.string, methodNode.string2)
          : (minecraftVersion.matchesMinecraftVersion(
                  MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
              ? bootstrapContext
                  .getMethodMappings_1_12()
                  .mappedMethod52
                  .matchesString(methodNode.string, methodNode.string2)
              : (minecraftVersion.matchesMinecraftVersion(
                      MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                  ? bootstrapContext
                      .buildMethodMappings_1_1()
                      .mappedMethod46
                      .matchesString(methodNode.string, methodNode.string2)
                  : (minecraftVersion.matchesMinecraftVersion(
                          MinecraftVersion.V1_17, MinecraftVersion.V1_17_1)
                      ? bootstrapContext
                          .getMethodMappings_1_1()
                          .mappedMethod2
                          .matchesString(methodNode.string, methodNode.string2)
                      : (minecraftVersion.matchesMinecraftVersion(
                              MinecraftVersion.V1_18, MinecraftVersion.V1_18_2)
                          ? bootstrapContext
                              .readMethodMappings_1_1()
                              .mappedMethod2
                              .matchesString(methodNode.string, methodNode.string2)
                          : false)))))) {
        HookCallEmitter hookCallEmitter57 = super.hookRegistry.hookCallEmitter57;
        InsnList insnList = new InsnList();
        if (hookCallEmitter57.isActive()) {
          int intValue = this.findInt(methodNode, insnList, hookCallEmitter57);
          LabelNode labelNode = new LabelNode();
          insnList.setAbstractInsnNode(new JumpInsnNode(198, labelNode));
          insnList.setAbstractInsnNode(new VarInsnNode(25, intValue));
          insnList.setAbstractInsnNode(new VarInsnNode(25, 0));
          insnList.setAbstractInsnNode(
              new MethodInsnNode(
                  185,
                  "java/util/function/Function",
                  "apply",
                  "(Ljava/lang/Object;)Ljava/lang/Object;"));
          insnList.setAbstractInsnNode(new JumpInsnNode(198, labelNode));
          insnList.setAbstractInsnNode(new InsnNode(4));
          insnList.setAbstractInsnNode(new InsnNode(172));
          insnList.setAbstractInsnNode(labelNode);
        } else {
          insnList.setAbstractInsnNode(new VarInsnNode(25, 0));
          insnList.setHookCallEmitter(hookCallEmitter57);
          LabelNode labelNode2 = new LabelNode();
          insnList.setAbstractInsnNode(new JumpInsnNode(198, labelNode2));
          insnList.setAbstractInsnNode(new InsnNode(4));
          insnList.setAbstractInsnNode(new InsnNode(172));
          insnList.setAbstractInsnNode(labelNode2);
        }

        methodNode.insnList.setInsnList(insnList);
      } else {
        doomsDay2 = super.doomsDay;
        bootstrapContext = super.doomsDay.bootstrapContext;
        MinecraftVersion minecraftVersion2;
        if (((minecraftVersion2 = doomsDay2.clientState.minecraftVersion)
                .matchesMinecraftVersion(MinecraftVersion.V1_9, MinecraftVersion.V1_12_2)
            ? bootstrapContext
                .getMethodMappings_1_13()
                .mappedMethod57
                .matchesString(methodNode.string, methodNode.string2)
            : (minecraftVersion2.matchesMinecraftVersion(
                    MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                ? bootstrapContext
                    .getMethodMappings_1_12()
                    .mappedMethod55
                    .matchesString(methodNode.string, methodNode.string2)
                : (minecraftVersion2.matchesMinecraftVersion(
                        MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                    ? bootstrapContext
                        .buildMethodMappings_1_1()
                        .mappedMethod49
                        .matchesString(methodNode.string, methodNode.string2)
                    : (minecraftVersion2.matchesMinecraftVersion(
                            MinecraftVersion.V1_17, MinecraftVersion.V1_21_1)
                        ? bootstrapContext
                            .getMethodMappings_1_2()
                            .mappedMethod4
                            .matchesString(methodNode.string, methodNode.string2)
                        : (minecraftVersion2.matchesMinecraftVersion(
                                MinecraftVersion.V1_21_2, MinecraftVersion.V1_21_3)
                            ? bootstrapContext
                                .readMethodMappings_1_2()
                                .mappedMethod2
                                .matchesString(methodNode.string, methodNode.string2)
                            : (minecraftVersion2.matchesMinecraftVersion(
                                    MinecraftVersion.V1_21_4, MinecraftVersion.V1_21_4)
                                ? bootstrapContext
                                    .buildMethodMappings_1_2()
                                    .mappedMethod2
                                    .matchesString(methodNode.string, methodNode.string2)
                                : false))))))) {
          HookCallEmitter hookCallEmitter58 = super.hookRegistry.hookCallEmitter58;
          InsnList insnList2 = new InsnList();
          if (hookCallEmitter58.isActive()) {
            int intValue2 = this.findInt(methodNode, insnList2, hookCallEmitter58);
            LabelNode labelNode3 = new LabelNode();
            insnList2.setAbstractInsnNode(new JumpInsnNode(198, labelNode3));
            insnList2.setAbstractInsnNode(new VarInsnNode(25, intValue2));
            insnList2.setAbstractInsnNode(new VarInsnNode(25, 0));
            insnList2.setAbstractInsnNode(
                new MethodInsnNode(
                    185,
                    "java/util/function/Function",
                    "apply",
                    "(Ljava/lang/Object;)Ljava/lang/Object;"));
            insnList2.setAbstractInsnNode(new JumpInsnNode(198, labelNode3));
            insnList2.setAbstractInsnNode(new InsnNode(4));
            insnList2.setAbstractInsnNode(new InsnNode(172));
            insnList2.setAbstractInsnNode(labelNode3);
          } else {
            insnList2.setAbstractInsnNode(new VarInsnNode(25, 0));
            insnList2.setHookCallEmitter(hookCallEmitter58);
            LabelNode labelNode4 = new LabelNode();
            insnList2.setAbstractInsnNode(new JumpInsnNode(198, labelNode4));
            insnList2.setAbstractInsnNode(new InsnNode(4));
            insnList2.setAbstractInsnNode(new InsnNode(172));
            insnList2.setAbstractInsnNode(labelNode4);
          }

          methodNode.insnList.setInsnList(insnList2);
        }
      }
    }

    ClassWriter classWriter = new ClassWriter(classReader, 2);
    classNode.setClassWriter(classWriter);
    return classWriter.getByteArray();
  }
}
