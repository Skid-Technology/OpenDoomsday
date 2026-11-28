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

public final class MultiPlayerModeTransformer extends ClassTransformer {
  public MultiPlayerModeTransformer(HookRegistry hookRegistry2, DoomsDay doomsDay2) {
    super(
        doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
            ? doomsDay2
                .bootstrapContext
                .computeMappingRegistry()
                .classMappingTable
                .getClassMappings_1_12()
                .mappedClass39
            : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                    MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                ? doomsDay2
                    .bootstrapContext
                    .getMappingRegistry2()
                    .classMappingTable
                    .getClassMappings_1_13()
                    .mappedClass40
                : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                        MinecraftVersion.V1_14, MinecraftVersion.V1_14_4)
                    ? doomsDay2
                        .bootstrapContext
                        .getMappingRegistry3()
                        .classMappingTable
                        .getClassMappings_1_14()
                        .mappedClass25
                    : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                            MinecraftVersion.V1_15, MinecraftVersion.V1_16_5)
                        ? doomsDay2
                            .bootstrapContext
                            .getMappingRegistry5()
                            .classMappingTable
                            .getClassMappings_1_16()
                            .mappedClass84
                        : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                                MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                            ? doomsDay2
                                .bootstrapContext
                                .getMappingRegistry17()
                                .classMappingTable
                                .readClassMappings_1_8_()
                                .mappedClass98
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
              .computeMappingRegistry()
              .methodMappingTable
              .buildMethodMappings_1_1()
              .mappedMethod89
              .matchesString(methodNode.string, methodNode.string2)
          : (minecraftVersion.matchesMinecraftVersion(
                  MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
              ? bootstrapContext
                  .getMappingRegistry2()
                  .methodMappingTable
                  .createMethodMappings_1_1()
                  .mappedMethod81
                  .matchesString(methodNode.string, methodNode.string2)
              : (minecraftVersion.matchesMinecraftVersion(
                      MinecraftVersion.V1_14, MinecraftVersion.V1_14_4)
                  ? bootstrapContext
                      .getMappingRegistry3()
                      .methodMappingTable
                      .computeMethodMappings_1_1()
                      .mappedMethod21
                      .matchesString(methodNode.string, methodNode.string2)
                  : (minecraftVersion.matchesMinecraftVersion(
                          MinecraftVersion.V1_15, MinecraftVersion.V1_16_5)
                      ? bootstrapContext
                          .getMappingRegistry5()
                          .methodMappingTable
                          .getMethodMappings_1_13()
                          .mappedMethod92
                          .matchesString(methodNode.string, methodNode.string2)
                      : (minecraftVersion.matchesMinecraftVersion(
                              MinecraftVersion.V1_17, MinecraftVersion.V1_21_1)
                          ? bootstrapContext
                              .getMethodMappings_1_2()
                              .mappedMethod12
                              .matchesString(methodNode.string, methodNode.string2)
                          : (minecraftVersion.matchesMinecraftVersion(
                                  MinecraftVersion.V1_21_2, MinecraftVersion.V26_1_2)
                              ? bootstrapContext
                                  .getMethodMappings_26_()
                                  .mappedMethod5
                                  .matchesString(methodNode.string, methodNode.string2)
                              : (minecraftVersion.matchesMinecraftVersion(
                                      MinecraftVersion.V26_2, MinecraftVersion.V26_3)
                                  ? bootstrapContext
                                      .getMethodMappings_1_8()
                                      .mappedMethod64
                                      .matchesString(methodNode.string, methodNode.string2)
                                  : false)))))))) {
        HookCallEmitter hookCallEmitter97 = super.hookRegistry.hookCallEmitter97;
        InsnList insnList = new InsnList();
        if (hookCallEmitter97.isActive()) {
          int intValue = this.findInt(methodNode, insnList, hookCallEmitter97);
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
          insnList.setAbstractInsnNode(new JumpInsnNode(198, labelNode));
          insnList.setAbstractInsnNode(new InsnNode(177));
          insnList.setAbstractInsnNode(labelNode);
        } else {
          insnList.setAbstractInsnNode(this.getMethodInsnNode(hookCallEmitter97));
          LabelNode labelNode2 = new LabelNode();
          insnList.setAbstractInsnNode(new JumpInsnNode(153, labelNode2));
          insnList.setAbstractInsnNode(new InsnNode(177));
          insnList.setAbstractInsnNode(labelNode2);
        }

        methodNode.insnList.setInsnList(insnList);
      } else {
        doomsDay2 = super.doomsDay;
        bootstrapContext = super.doomsDay.bootstrapContext;
        MinecraftVersion minecraftVersion2;
        if (((minecraftVersion2 = doomsDay2.clientState.minecraftVersion)
                .matchesMinecraftVersion(MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
            ? bootstrapContext
                .computeMappingRegistry()
                .methodMappingTable
                .buildMethodMappings_1_1()
                .mappedMethod67
                .matchesString(methodNode.string, methodNode.string2)
            : (minecraftVersion2.matchesMinecraftVersion(
                    MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                ? bootstrapContext
                    .getMappingRegistry2()
                    .methodMappingTable
                    .createMethodMappings_1_1()
                    .mappedMethod63
                    .matchesString(methodNode.string, methodNode.string2)
                : (minecraftVersion2.matchesMinecraftVersion(
                        MinecraftVersion.V1_14, MinecraftVersion.V1_14_4)
                    ? bootstrapContext
                        .getMappingRegistry3()
                        .methodMappingTable
                        .computeMethodMappings_1_1()
                        .mappedMethod23
                        .matchesString(methodNode.string, methodNode.string2)
                    : false)))) {
          HookCallEmitter hookCallEmitter68 = super.hookRegistry.hookCallEmitter68;
          InsnList insnList2 = new InsnList();
          if (hookCallEmitter68.isActive()) {
            int intValue2 = this.findInt(methodNode, insnList2, hookCallEmitter68);
            LabelNode labelNode3 = new LabelNode();
            insnList2.setAbstractInsnNode(new JumpInsnNode(198, labelNode3));
            insnList2.setAbstractInsnNode(new VarInsnNode(25, intValue2));
            insnList2.setAbstractInsnNode(new InsnNode(1));
            insnList2.setAbstractInsnNode(
                new MethodInsnNode(
                    185,
                    "java/util/function/Function",
                    "apply",
                    "(Ljava/lang/Object;)Ljava/lang/Object;"));
            insnList2.setAbstractInsnNode(new JumpInsnNode(198, labelNode3));
            insnList2.setAbstractInsnNode(new InsnNode(177));
            insnList2.setAbstractInsnNode(labelNode3);
          } else {
            insnList2.setAbstractInsnNode(this.getMethodInsnNode(hookCallEmitter68));
            LabelNode labelNode4 = new LabelNode();
            insnList2.setAbstractInsnNode(new JumpInsnNode(153, labelNode4));
            insnList2.setAbstractInsnNode(new InsnNode(177));
            insnList2.setAbstractInsnNode(labelNode4);
          }

          methodNode.insnList.setInsnList(insnList2);
        } else {
          doomsDay2 = super.doomsDay;
          bootstrapContext = super.doomsDay.bootstrapContext;
          MinecraftVersion minecraftVersion3;
          if (((minecraftVersion3 = doomsDay2.clientState.minecraftVersion)
                  .matchesMinecraftVersion(MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
              ? bootstrapContext
                  .computeMappingRegistry()
                  .methodMappingTable
                  .buildMethodMappings_1_1()
                  .mappedMethod69
                  .matchesString(methodNode.string, methodNode.string2)
              : (minecraftVersion3.matchesMinecraftVersion(
                      MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                  ? bootstrapContext
                      .getMappingRegistry2()
                      .methodMappingTable
                      .createMethodMappings_1_1()
                      .mappedMethod65
                      .matchesString(methodNode.string, methodNode.string2)
                  : (minecraftVersion3.matchesMinecraftVersion(
                          MinecraftVersion.V1_14, MinecraftVersion.V1_14_4)
                      ? bootstrapContext
                          .getMappingRegistry3()
                          .methodMappingTable
                          .computeMethodMappings_1_1()
                          .mappedMethod22
                          .matchesString(methodNode.string, methodNode.string2)
                      : (minecraftVersion3.matchesMinecraftVersion(
                              MinecraftVersion.V1_15, MinecraftVersion.V1_16_5)
                          ? bootstrapContext
                              .getMappingRegistry5()
                              .methodMappingTable
                              .getMethodMappings_1_13()
                              .mappedMethod93
                              .matchesString(methodNode.string, methodNode.string2)
                          : (minecraftVersion3.matchesMinecraftVersion(
                                  MinecraftVersion.V1_17, MinecraftVersion.V1_21_1)
                              ? bootstrapContext
                                  .getMethodMappings_1_2()
                                  .mappedMethod13
                                  .matchesString(methodNode.string, methodNode.string2)
                              : (minecraftVersion3.matchesMinecraftVersion(
                                      MinecraftVersion.V1_21_2, MinecraftVersion.V26_1_2)
                                  ? bootstrapContext
                                      .getMethodMappings_26_()
                                      .mappedMethod6
                                      .matchesString(methodNode.string, methodNode.string2)
                                  : (minecraftVersion3.matchesMinecraftVersion(
                                          MinecraftVersion.V26_2, MinecraftVersion.V26_3)
                                      ? bootstrapContext
                                          .getMethodMappings_1_8()
                                          .mappedMethod76
                                          .matchesString(methodNode.string, methodNode.string2)
                                      : false)))))))) {
            HookCallEmitter hookCallEmitter70 = super.hookRegistry.hookCallEmitter70;
            InsnList insnList3 = new InsnList();
            if (hookCallEmitter70.isActive()) {
              int intValue3 = this.findInt(methodNode, insnList3, hookCallEmitter70);
              LabelNode labelNode5 = new LabelNode();
              insnList3.setAbstractInsnNode(new JumpInsnNode(198, labelNode5));
              insnList3.setAbstractInsnNode(new VarInsnNode(25, intValue3));
              insnList3.setAbstractInsnNode(new InsnNode(1));
              insnList3.setAbstractInsnNode(
                  new MethodInsnNode(
                      185,
                      "java/util/function/Function",
                      "apply",
                      "(Ljava/lang/Object;)Ljava/lang/Object;"));
              insnList3.setAbstractInsnNode(new JumpInsnNode(198, labelNode5));
              insnList3.setAbstractInsnNode(new InsnNode(177));
              insnList3.setAbstractInsnNode(labelNode5);
            } else {
              insnList3.setAbstractInsnNode(this.getMethodInsnNode(hookCallEmitter70));
              LabelNode labelNode6 = new LabelNode();
              insnList3.setAbstractInsnNode(new JumpInsnNode(153, labelNode6));
              insnList3.setAbstractInsnNode(new InsnNode(177));
              insnList3.setAbstractInsnNode(labelNode6);
            }

            methodNode.insnList.setInsnList(insnList3);
          } else {
            doomsDay2 = super.doomsDay;
            bootstrapContext = super.doomsDay.bootstrapContext;
            MinecraftVersion minecraftVersion4;
            if (((minecraftVersion4 = doomsDay2.clientState.minecraftVersion)
                    .matchesMinecraftVersion(MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
                ? bootstrapContext
                    .computeMappingRegistry()
                    .methodMappingTable
                    .buildMethodMappings_1_1()
                    .mappedMethod90
                    .matchesString(methodNode.string, methodNode.string2)
                : (minecraftVersion4.matchesMinecraftVersion(
                        MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                    ? bootstrapContext
                        .getMappingRegistry2()
                        .methodMappingTable
                        .createMethodMappings_1_1()
                        .mappedMethod82
                        .matchesString(methodNode.string, methodNode.string2)
                    : (minecraftVersion4.matchesMinecraftVersion(
                            MinecraftVersion.V1_14, MinecraftVersion.V1_14_4)
                        ? bootstrapContext
                            .getMappingRegistry3()
                            .methodMappingTable
                            .computeMethodMappings_1_1()
                            .mappedMethod24
                            .matchesString(methodNode.string, methodNode.string2)
                        : (minecraftVersion4.matchesMinecraftVersion(
                                MinecraftVersion.V1_15, MinecraftVersion.V1_16_5)
                            ? bootstrapContext
                                .getMappingRegistry5()
                                .methodMappingTable
                                .getMethodMappings_1_13()
                                .mappedMethod94
                                .matchesString(methodNode.string, methodNode.string2)
                            : (minecraftVersion4.matchesMinecraftVersion(
                                    MinecraftVersion.V1_17, MinecraftVersion.V1_21_1)
                                ? bootstrapContext
                                    .getMethodMappings_1_2()
                                    .mappedMethod14
                                    .matchesString(methodNode.string, methodNode.string2)
                                : (minecraftVersion4.matchesMinecraftVersion(
                                        MinecraftVersion.V1_21_2, MinecraftVersion.V26_1_2)
                                    ? bootstrapContext
                                        .getMethodMappings_26_()
                                        .mappedMethod7
                                        .matchesString(methodNode.string, methodNode.string2)
                                    : (minecraftVersion4.matchesMinecraftVersion(
                                            MinecraftVersion.V26_2, MinecraftVersion.V26_2)
                                        ? bootstrapContext
                                            .readMethodMappings_26_()
                                            .mappedMethod68
                                            .matchesString(methodNode.string, methodNode.string2)
                                        : (minecraftVersion4.matchesMinecraftVersion(
                                                MinecraftVersion.V26_3)
                                            ? bootstrapContext
                                                .getMethodMappings_1_8()
                                                .mappedMethod77
                                                .matchesString(
                                                    methodNode.string, methodNode.string2)
                                            : false))))))))) {
              HookCallEmitter hookCallEmitter98 = super.hookRegistry.hookCallEmitter98;
              InsnList insnList4 = new InsnList();
              if (hookCallEmitter98.isActive()) {
                int intValue4 = this.findInt(methodNode, insnList4, hookCallEmitter98);
                LabelNode labelNode7 = new LabelNode();
                insnList4.setAbstractInsnNode(new JumpInsnNode(198, labelNode7));
                insnList4.setAbstractInsnNode(new VarInsnNode(25, intValue4));
                insnList4.setAbstractInsnNode(new InsnNode(1));
                insnList4.setAbstractInsnNode(
                    new MethodInsnNode(
                        185,
                        "java/util/function/Function",
                        "apply",
                        "(Ljava/lang/Object;)Ljava/lang/Object;"));
                insnList4.setAbstractInsnNode(new JumpInsnNode(198, labelNode7));
                insnList4.setAbstractInsnNode(new InsnNode(177));
                insnList4.setAbstractInsnNode(labelNode7);
              } else {
                insnList4.setAbstractInsnNode(this.getMethodInsnNode(hookCallEmitter98));
                LabelNode labelNode8 = new LabelNode();
                insnList4.setAbstractInsnNode(new JumpInsnNode(153, labelNode8));
                insnList4.setAbstractInsnNode(new InsnNode(177));
                insnList4.setAbstractInsnNode(labelNode8);
              }

              methodNode.insnList.setInsnList(insnList4);
            }
          }
        }
      }
    }

    ClassWriter classWriter = new ClassWriter(classReader, 2);
    classNode.setClassWriter(classWriter);
    return classWriter.getByteArray();
  }
}
