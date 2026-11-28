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
import com.doomsdayclient.lib.asm.tree.TypeInsnNode;
import com.doomsdayclient.lib.asm.tree.VarInsnNode;

public final class PlayerInteractTransformer extends ClassTransformer {
  public PlayerInteractTransformer(HookRegistry hookRegistry2, DoomsDay doomsDay2) {
    super(
        doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
            ? doomsDay2.bootstrapContext.getClassMappings_1_12().mappedClass28
            : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                    MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                ? doomsDay2.bootstrapContext.getClassMappings_1_13().mappedClass28
                : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                        MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                    ? doomsDay2.bootstrapContext.getClassMappings_1_16().mappedClass24
                    : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                            MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                        ? doomsDay2.bootstrapContext.getClassMappings_1_8_().mappedClass25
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
              .matchesMinecraftVersion(MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
          ? bootstrapContext
              .getMethodMappings_1_13()
              .mappedMethod43
              .matchesString(methodNode.string, methodNode.string2)
          : (minecraftVersion.matchesMinecraftVersion(
                  MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
              ? bootstrapContext
                  .getMethodMappings_1_12()
                  .mappedMethod40
                  .matchesString(methodNode.string, methodNode.string2)
              : (minecraftVersion.matchesMinecraftVersion(
                      MinecraftVersion.V1_14, MinecraftVersion.V1_14_4)
                  ? bootstrapContext
                      .computeMethodMappings_1_1()
                      .mappedMethod20
                      .matchesString(methodNode.string, methodNode.string2)
                  : (minecraftVersion.matchesMinecraftVersion(
                          MinecraftVersion.V1_15, MinecraftVersion.V1_15_2)
                      ? bootstrapContext
                          .createMethodMappings_1_1()
                          .mappedMethod6
                          .matchesString(methodNode.string, methodNode.string2)
                      : (minecraftVersion.matchesMinecraftVersion(
                              MinecraftVersion.V1_16, MinecraftVersion.V1_16_5)
                          ? bootstrapContext
                              .buildMethodMappings_1_1()
                              .mappedMethod33
                              .matchesString(methodNode.string, methodNode.string2)
                          : (minecraftVersion.matchesMinecraftVersion(
                                  MinecraftVersion.V1_17, MinecraftVersion.V1_17_1)
                              ? bootstrapContext
                                  .getMethodMappings_1_1()
                                  .mappedMethod5
                                  .matchesString(methodNode.string, methodNode.string2)
                              : (minecraftVersion.matchesMinecraftVersion(
                                      MinecraftVersion.V1_18, MinecraftVersion.V1_18_2)
                                  ? bootstrapContext
                                      .readMethodMappings_1_1()
                                      .mappedMethod5
                                      .matchesString(methodNode.string, methodNode.string2)
                                  : (minecraftVersion.matchesMinecraftVersion(
                                          MinecraftVersion.V1_19, MinecraftVersion.V26_3)
                                      ? bootstrapContext
                                          .getMethodMappings_1_8()
                                          .mappedMethod29
                                          .matchesString(methodNode.string, methodNode.string2)
                                      : false))))))))) {
        HookCallEmitter hookCallEmitter45 = super.hookRegistry.hookCallEmitter45;
        InsnList insnList = new InsnList();
        if (hookCallEmitter45.isActive()) {
          int intValue = this.findInt(methodNode, insnList, hookCallEmitter45);
          LabelNode labelNode = new LabelNode();
          insnList.setAbstractInsnNode(new JumpInsnNode(198, labelNode));
          insnList.setAbstractInsnNode(new VarInsnNode(25, intValue));
          insnList.setAbstractInsnNode(new InsnNode(8));
          insnList.setAbstractInsnNode(new TypeInsnNode(189, "java/lang/Object"));
          insnList.setAbstractInsnNode(new InsnNode(89));
          insnList.setAbstractInsnNode(new InsnNode(3));
          insnList.setAbstractInsnNode(new VarInsnNode(25, 1));
          insnList.setAbstractInsnNode(new InsnNode(83));
          insnList.setAbstractInsnNode(new InsnNode(89));
          insnList.setAbstractInsnNode(new InsnNode(4));
          insnList.setAbstractInsnNode(new VarInsnNode(25, 2));
          insnList.setAbstractInsnNode(new InsnNode(83));
          insnList.setAbstractInsnNode(new InsnNode(89));
          insnList.setAbstractInsnNode(new InsnNode(5));
          insnList.setAbstractInsnNode(new VarInsnNode(25, 3));
          insnList.setAbstractInsnNode(new InsnNode(83));
          insnList.setAbstractInsnNode(new InsnNode(89));
          if (super.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_18_2)) {
            insnList.setAbstractInsnNode(new InsnNode(6));
            insnList.setAbstractInsnNode(new VarInsnNode(25, 4));
            insnList.setAbstractInsnNode(new InsnNode(83));
            insnList.setAbstractInsnNode(new InsnNode(89));
            insnList.setAbstractInsnNode(new InsnNode(7));
            insnList.setAbstractInsnNode(new VarInsnNode(25, 5));
            insnList.setAbstractInsnNode(new InsnNode(83));
          } else {
            insnList.setAbstractInsnNode(new InsnNode(7));
            insnList.setAbstractInsnNode(new VarInsnNode(25, 4));
            insnList.setAbstractInsnNode(new InsnNode(83));
          }

          insnList.setAbstractInsnNode(
              new MethodInsnNode(
                  185,
                  "java/util/function/Function",
                  "apply",
                  "(Ljava/lang/Object;)Ljava/lang/Object;"));
          insnList.setAbstractInsnNode(new JumpInsnNode(198, labelNode));
          if (methodNode.string2.endsWith("V")) {
            insnList.setAbstractInsnNode(new InsnNode(177));
          } else if (methodNode.string2.endsWith("Z")) {
            insnList.setAbstractInsnNode(new InsnNode(3));
            insnList.setAbstractInsnNode(new InsnNode(172));
          }

          insnList.setAbstractInsnNode(labelNode);
        } else {
          insnList.applyHookCallEmitter(hookCallEmitter45);
          insnList.setAbstractInsnNode(new VarInsnNode(25, 1));
          insnList.applyHookCallEmitter(hookCallEmitter45);
          insnList.setAbstractInsnNode(new VarInsnNode(25, 2));
          insnList.applyHookCallEmitter(hookCallEmitter45);
          insnList.setAbstractInsnNode(new VarInsnNode(25, 3));
          insnList.applyHookCallEmitter(hookCallEmitter45);
          if (super.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_18_2)) {
            insnList.setAbstractInsnNode(new VarInsnNode(25, 4));
            insnList.applyHookCallEmitter(hookCallEmitter45);
            insnList.setAbstractInsnNode(new VarInsnNode(25, 5));
          } else {
            insnList.setAbstractInsnNode(new InsnNode(1));
            insnList.applyHookCallEmitter(hookCallEmitter45);
            insnList.setAbstractInsnNode(new VarInsnNode(25, 4));
          }

          insnList.applyHookCallEmitter(hookCallEmitter45);
          insnList.setHookCallEmitter(hookCallEmitter45);
          LabelNode labelNode2 = new LabelNode();
          insnList.setAbstractInsnNode(new JumpInsnNode(153, labelNode2));
          if (super.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_18_2)) {
            insnList.setAbstractInsnNode(new InsnNode(177));
          } else {
            insnList.setAbstractInsnNode(new InsnNode(3));
            insnList.setAbstractInsnNode(new InsnNode(172));
          }

          insnList.setAbstractInsnNode(labelNode2);
        }

        methodNode.insnList.setInsnList(insnList);
      } else {
        doomsDay2 = super.doomsDay;
        bootstrapContext = super.doomsDay.bootstrapContext;
        MinecraftVersion minecraftVersion2;
        if (((minecraftVersion2 = doomsDay2.clientState.minecraftVersion)
                .matchesMinecraftVersion(MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
            ? bootstrapContext
                .getMethodMappings_1_12()
                .mappedMethod43
                .matchesString(methodNode.string, methodNode.string2)
            : (minecraftVersion2.matchesMinecraftVersion(
                    MinecraftVersion.V1_14, MinecraftVersion.V1_14_4)
                ? bootstrapContext
                    .computeMethodMappings_1_1()
                    .mappedMethod12
                    .matchesString(methodNode.string, methodNode.string2)
                : (minecraftVersion2.matchesMinecraftVersion(
                        MinecraftVersion.V1_15, MinecraftVersion.V1_15_2)
                    ? bootstrapContext
                        .createMethodMappings_1_1()
                        .mappedMethod5
                        .matchesString(methodNode.string, methodNode.string2)
                    : (minecraftVersion2.matchesMinecraftVersion(
                            MinecraftVersion.V1_16, MinecraftVersion.V1_16_5)
                        ? bootstrapContext
                            .buildMethodMappings_1_1()
                            .mappedMethod35
                            .matchesString(methodNode.string, methodNode.string2)
                        : (minecraftVersion2.matchesMinecraftVersion(
                                MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                            ? bootstrapContext
                                .getMethodMappings_1_8()
                                .mappedMethod30
                                .matchesString(methodNode.string, methodNode.string2)
                            : false)))))) {
          HookCallEmitter hookCallEmitter46 = super.hookRegistry.hookCallEmitter46;
          InsnList insnList2 = new InsnList();
          if (hookCallEmitter46.isActive()) {
            int intValue2 = this.findInt(methodNode, insnList2, hookCallEmitter46);
            LabelNode labelNode3 = new LabelNode();
            insnList2.setAbstractInsnNode(new JumpInsnNode(198, labelNode3));
            insnList2.setAbstractInsnNode(new VarInsnNode(25, intValue2));
            insnList2.setAbstractInsnNode(new InsnNode(7));
            insnList2.setAbstractInsnNode(new TypeInsnNode(189, "java/lang/Object"));
            insnList2.setAbstractInsnNode(new InsnNode(89));
            insnList2.setAbstractInsnNode(new InsnNode(3));
            insnList2.setAbstractInsnNode(new VarInsnNode(25, 0));
            insnList2.setAbstractInsnNode(new InsnNode(83));
            insnList2.setAbstractInsnNode(new InsnNode(89));
            insnList2.setAbstractInsnNode(new InsnNode(4));
            insnList2.setAbstractInsnNode(new VarInsnNode(25, 1));
            insnList2.setAbstractInsnNode(new InsnNode(83));
            if (!super.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
                MinecraftVersion.V1_18_2)) {
              insnList2.setAbstractInsnNode(new InsnNode(89));
              insnList2.setAbstractInsnNode(new InsnNode(5));
              insnList2.setAbstractInsnNode(new VarInsnNode(25, 2));
              insnList2.setAbstractInsnNode(new InsnNode(83));
              insnList2.setAbstractInsnNode(new InsnNode(89));
              insnList2.setAbstractInsnNode(new InsnNode(6));
              insnList2.setAbstractInsnNode(new VarInsnNode(25, 3));
              insnList2.setAbstractInsnNode(new InsnNode(83));
            }

            insnList2.setAbstractInsnNode(
                new MethodInsnNode(
                    185,
                    "java/util/function/Function",
                    "apply",
                    "(Ljava/lang/Object;)Ljava/lang/Object;"));
            insnList2.setAbstractInsnNode(new VarInsnNode(58, methodNode.offset));
            insnList2.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
            insnList2.setAbstractInsnNode(new JumpInsnNode(198, labelNode3));
            insnList2.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
            insnList2.setAbstractInsnNode(new TypeInsnNode(192, "java/lang/Boolean"));
            insnList2.setAbstractInsnNode(
                new MethodInsnNode(182, "java/lang/Boolean", "booleanValue", "()Z"));
            insnList2.setAbstractInsnNode(new InsnNode(172));
            insnList2.setAbstractInsnNode(labelNode3);
          } else {
            insnList2.applyHookCallEmitter(hookCallEmitter46);
            insnList2.setAbstractInsnNode(new VarInsnNode(25, 0));
            insnList2.applyHookCallEmitter(hookCallEmitter46);
            insnList2.setAbstractInsnNode(new VarInsnNode(25, 1));
            insnList2.applyHookCallEmitter(hookCallEmitter46);
            if (super.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
                MinecraftVersion.V1_18_2)) {
              insnList2.setAbstractInsnNode(new InsnNode(1));
              insnList2.applyHookCallEmitter(hookCallEmitter46);
              insnList2.setAbstractInsnNode(new InsnNode(1));
            } else {
              insnList2.setAbstractInsnNode(new VarInsnNode(25, 2));
              insnList2.applyHookCallEmitter(hookCallEmitter46);
              insnList2.setAbstractInsnNode(new VarInsnNode(25, 3));
            }

            insnList2.applyHookCallEmitter(hookCallEmitter46);
            insnList2.setHookCallEmitter(hookCallEmitter46);
            insnList2.setAbstractInsnNode(new VarInsnNode(58, methodNode.offset));
            insnList2.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
            LabelNode labelNode4 = new LabelNode();
            insnList2.setAbstractInsnNode(new JumpInsnNode(198, labelNode4));
            insnList2.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
            insnList2.setAbstractInsnNode(new TypeInsnNode(192, "java/lang/Boolean"));
            insnList2.setAbstractInsnNode(
                new MethodInsnNode(182, "java/lang/Boolean", "booleanValue", "()Z"));
            insnList2.setAbstractInsnNode(new InsnNode(172));
            insnList2.setAbstractInsnNode(labelNode4);
          }

          methodNode.insnList.setInsnList(insnList2);
        } else {
          doomsDay2 = super.doomsDay;
          bootstrapContext = super.doomsDay.bootstrapContext;
          MinecraftVersion minecraftVersion3;
          if (((minecraftVersion3 = doomsDay2.clientState.minecraftVersion)
                  .matchesMinecraftVersion(MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
              ? bootstrapContext
                  .getMethodMappings_1_12()
                  .mappedMethod44
                  .matchesString(methodNode.string, methodNode.string2)
              : (minecraftVersion3.matchesMinecraftVersion(
                      MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                  ? bootstrapContext
                      .buildMethodMappings_1_1()
                      .mappedMethod36
                      .matchesString(methodNode.string, methodNode.string2)
                  : (minecraftVersion3.matchesMinecraftVersion(
                          MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                      ? bootstrapContext
                          .getMethodMappings_1_8()
                          .mappedMethod31
                          .matchesString(methodNode.string, methodNode.string2)
                      : false)))) {
            HookCallEmitter hookCallEmitter47 = super.hookRegistry.hookCallEmitter47;
            InsnList insnList3 = new InsnList();
            if (hookCallEmitter47.isActive()) {
              if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
                  MinecraftVersion.V1_21_2)) {
                int intValue3 = this.computeInt(methodNode, insnList3, hookCallEmitter47);
                LabelNode labelNode5 = new LabelNode();
                insnList3.setAbstractInsnNode(new JumpInsnNode(198, labelNode5));
                insnList3.setAbstractInsnNode(new VarInsnNode(25, intValue3));
                insnList3.setAbstractInsnNode(new VarInsnNode(25, 0));
                insnList3.setAbstractInsnNode(new VarInsnNode(25, 2));
                insnList3.setAbstractInsnNode(
                    new MethodInsnNode(
                        185,
                        "java/util/function/BiFunction",
                        "apply",
                        "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"));
                insnList3.setAbstractInsnNode(new VarInsnNode(58, methodNode.offset));
                insnList3.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
                insnList3.setAbstractInsnNode(new JumpInsnNode(198, labelNode5));
                insnList3.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
                insnList3.setAbstractInsnNode(new TypeInsnNode(192, "java/lang/Boolean"));
                insnList3.setAbstractInsnNode(
                    new MethodInsnNode(182, "java/lang/Boolean", "booleanValue", "()Z"));
                insnList3.setAbstractInsnNode(new InsnNode(172));
                insnList3.setAbstractInsnNode(labelNode5);
              } else {
                int intValue4 = this.computeInt(methodNode, insnList3, hookCallEmitter47);
                LabelNode labelNode6 = new LabelNode();
                insnList3.setAbstractInsnNode(new JumpInsnNode(198, labelNode6));
                insnList3.setAbstractInsnNode(new VarInsnNode(25, intValue4));
                insnList3.setAbstractInsnNode(new VarInsnNode(25, 1));
                insnList3.setAbstractInsnNode(new VarInsnNode(25, 2));
                insnList3.setAbstractInsnNode(
                    new MethodInsnNode(
                        185,
                        "java/util/function/BiFunction",
                        "apply",
                        "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"));
                insnList3.setAbstractInsnNode(new VarInsnNode(58, methodNode.offset));
                insnList3.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
                insnList3.setAbstractInsnNode(new JumpInsnNode(198, labelNode6));
                insnList3.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
                insnList3.setAbstractInsnNode(new TypeInsnNode(192, "java/lang/Boolean"));
                insnList3.setAbstractInsnNode(
                    new MethodInsnNode(182, "java/lang/Boolean", "booleanValue", "()Z"));
                insnList3.setAbstractInsnNode(new InsnNode(172));
                insnList3.setAbstractInsnNode(labelNode6);
              }
            } else {
              insnList3.applyHookCallEmitter(hookCallEmitter47);
              insnList3.setAbstractInsnNode(new VarInsnNode(25, 0));
              insnList3.applyHookCallEmitter(hookCallEmitter47);
              insnList3.setAbstractInsnNode(new VarInsnNode(25, 1));
              insnList3.applyHookCallEmitter(hookCallEmitter47);
              insnList3.setAbstractInsnNode(new VarInsnNode(25, 2));
              insnList3.applyHookCallEmitter(hookCallEmitter47);
              if (super.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
                  MinecraftVersion.V1_18_2)) {
                insnList3.setAbstractInsnNode(new VarInsnNode(25, 4));
              } else {
                insnList3.setAbstractInsnNode(new InsnNode(1));
              }

              insnList3.applyHookCallEmitter(hookCallEmitter47);
              insnList3.setHookCallEmitter(hookCallEmitter47);
              insnList3.setAbstractInsnNode(new VarInsnNode(58, methodNode.offset));
              insnList3.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
              LabelNode labelNode7 = new LabelNode();
              insnList3.setAbstractInsnNode(new JumpInsnNode(198, labelNode7));
              insnList3.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
              insnList3.setAbstractInsnNode(new TypeInsnNode(192, "java/lang/Boolean"));
              insnList3.setAbstractInsnNode(
                  new MethodInsnNode(182, "java/lang/Boolean", "booleanValue", "()Z"));
              insnList3.setAbstractInsnNode(new InsnNode(172));
              insnList3.setAbstractInsnNode(labelNode7);
            }

            methodNode.insnList.setInsnList(insnList3);
          }
        }
      }
    }

    ClassWriter classWriter = new ClassWriter(classReader, 2);
    classNode.setClassWriter(classWriter);
    return classWriter.getByteArray();
  }
}
