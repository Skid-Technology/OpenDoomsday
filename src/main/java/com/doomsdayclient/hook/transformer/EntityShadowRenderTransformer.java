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

public final class EntityShadowRenderTransformer extends ClassTransformer {
  public EntityShadowRenderTransformer(HookRegistry hookRegistry2, DoomsDay doomsDay2) {
    super(
        doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
            ? doomsDay2
                .bootstrapContext
                .computeMappingRegistry()
                .classMappingTable
                .getClassMappings_1_12()
                .mappedClass27
            : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                    MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                ? doomsDay2
                    .bootstrapContext
                    .getMappingRegistry2()
                    .classMappingTable
                    .getClassMappings_1_13()
                    .mappedClass29
                : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                        MinecraftVersion.V1_14, MinecraftVersion.V1_14_4)
                    ? doomsDay2
                        .bootstrapContext
                        .getMappingRegistry3()
                        .classMappingTable
                        .getClassMappings_1_14()
                        .mappedClass8
                    : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                            MinecraftVersion.V1_15, MinecraftVersion.V1_16_5)
                        ? doomsDay2
                            .bootstrapContext
                            .getMappingRegistry5()
                            .classMappingTable
                            .getClassMappings_1_16()
                            .mappedClass25
                        : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                                MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                            ? doomsDay2
                                .bootstrapContext
                                .getMappingRegistry17()
                                .classMappingTable
                                .readClassMappings_1_8_()
                                .mappedClass39
                            : null)))),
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
              .matchesMinecraftVersion(MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
          ? bootstrapContext
              .getMethodMappings_1_13()
              .mappedMethod42
              .matchesString(methodNode.string, methodNode.string2)
          : (minecraftVersion.matchesMinecraftVersion(
                  MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
              ? bootstrapContext
                  .getMethodMappings_1_12()
                  .mappedMethod41
                  .matchesString(methodNode.string, methodNode.string2)
              : (minecraftVersion.matchesMinecraftVersion(
                      MinecraftVersion.V1_14, MinecraftVersion.V1_14_4)
                  ? bootstrapContext
                      .computeMethodMappings_1_1()
                      .mappedMethod11
                      .matchesString(methodNode.string, methodNode.string2)
                  : (minecraftVersion.matchesMinecraftVersion(
                          MinecraftVersion.V1_15, MinecraftVersion.V1_16_5)
                      ? bootstrapContext
                          .buildMethodMappings_1_1()
                          .mappedMethod34
                          .matchesString(methodNode.string, methodNode.string2)
                      : (minecraftVersion.matchesMinecraftVersion(
                              MinecraftVersion.V1_17, MinecraftVersion.V1_21_1)
                          ? bootstrapContext
                              .getMethodMappings_1_2()
                              .mappedMethod11
                              .matchesString(methodNode.string, methodNode.string2)
                          : (minecraftVersion.matchesMinecraftVersion(
                                  MinecraftVersion.V1_21_2, MinecraftVersion.V26_1_2)
                              ? bootstrapContext
                                  .getMethodMappings_26_()
                                  .mappedMethod4
                                  .matchesString(methodNode.string, methodNode.string2)
                              : (minecraftVersion.matchesMinecraftVersion(
                                      MinecraftVersion.V26_1_2, MinecraftVersion.V26_3)
                                  ? bootstrapContext
                                      .getMethodMappings_1_8()
                                      .mappedMethod41
                                      .matchesString(methodNode.string, methodNode.string2)
                                  : false)))))))) {
        HookCallEmitter hookCallEmitter44 = super.hookRegistry.hookCallEmitter44;
        InsnList insnList = new InsnList();
        if (hookCallEmitter44.isActive()) {
          int intValue = this.findInt(methodNode, insnList, hookCallEmitter44);
          LabelNode labelNode = new LabelNode();
          insnList.setAbstractInsnNode(new JumpInsnNode(198, labelNode));
          insnList.setAbstractInsnNode(new VarInsnNode(25, intValue));
          insnList.setAbstractInsnNode(new VarInsnNode(25, 1));
          insnList.setAbstractInsnNode(
              new MethodInsnNode(
                  185,
                  "java/util/function/Function",
                  "apply",
                  "(Ljava/lang/Object;)Ljava/lang/Object;"));
          insnList.setAbstractInsnNode(new JumpInsnNode(198, labelNode));
          insnList.setAbstractInsnNode(new InsnNode(177));
          insnList.setAbstractInsnNode(labelNode);
        } else {
          insnList.setAbstractInsnNode(new VarInsnNode(25, 1));
          insnList.applyHookCallEmitter(hookCallEmitter44);
          if (super.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_15)) {
            insnList.setAbstractInsnNode(new VarInsnNode(25, 3));
            insnList.applyHookCallEmitter(hookCallEmitter44);
            insnList.setAbstractInsnNode(new VarInsnNode(25, 4));
          } else {
            insnList.setAbstractInsnNode(new InsnNode(1));
            insnList.applyHookCallEmitter(hookCallEmitter44);
            insnList.setAbstractInsnNode(new InsnNode(1));
          }

          insnList.applyHookCallEmitter(hookCallEmitter44);
          insnList.setHookCallEmitter(hookCallEmitter44);
          LabelNode labelNode2 = new LabelNode();
          insnList.setAbstractInsnNode(new JumpInsnNode(153, labelNode2));
          insnList.setAbstractInsnNode(new InsnNode(177));
          insnList.setAbstractInsnNode(labelNode2);
        }

        methodNode.insnList.setInsnList(insnList);
      }
    }

    ClassWriter classWriter = new ClassWriter(classReader, 2);
    classNode.setClassWriter(classWriter);
    return classWriter.getByteArray();
  }
}
