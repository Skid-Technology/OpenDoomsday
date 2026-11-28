package com.doomsdayclient.hook.transformer;

import com.doomsdayclient.BootstrapContext;
import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.hook.ClassTransformer;
import com.doomsdayclient.hook.HookCallEmitter;
import com.doomsdayclient.hook.HookRegistry;
import com.doomsdayclient.lib.asm.ClassReader;
import com.doomsdayclient.lib.asm.ClassWriter;
import com.doomsdayclient.lib.asm.Type;
import com.doomsdayclient.lib.asm.tree.AbstractInsnNode;
import com.doomsdayclient.lib.asm.tree.ClassNode;
import com.doomsdayclient.lib.asm.tree.InsnList;
import com.doomsdayclient.lib.asm.tree.InsnNode;
import com.doomsdayclient.lib.asm.tree.IntInsnNode;
import com.doomsdayclient.lib.asm.tree.JumpInsnNode;
import com.doomsdayclient.lib.asm.tree.LabelNode;
import com.doomsdayclient.lib.asm.tree.MethodInsnNode;
import com.doomsdayclient.lib.asm.tree.MethodNode;
import com.doomsdayclient.lib.asm.tree.TypeInsnNode;
import com.doomsdayclient.lib.asm.tree.VarInsnNode;

public final class CollisionShapeTransformer extends ClassTransformer {
  public CollisionShapeTransformer(HookRegistry hookRegistry2, DoomsDay doomsDay2) {
    super(
        doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
            ? doomsDay2
                .bootstrapContext
                .computeMappingRegistry()
                .classMappingTable
                .getClassMappings_1_12()
                .mappedClass25
            : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                    MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                ? doomsDay2
                    .bootstrapContext
                    .getMappingRegistry2()
                    .classMappingTable
                    .getClassMappings_1_13()
                    .mappedClass14
                : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                        MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                    ? doomsDay2
                        .bootstrapContext
                        .getMappingRegistry5()
                        .classMappingTable
                        .getClassMappings_1_16()
                        .mappedClass75
                    : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                            MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                        ? doomsDay2
                            .bootstrapContext
                            .getMappingRegistry17()
                            .classMappingTable
                            .readClassMappings_1_8_()
                            .mappedClass91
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
              .mappedMethod40
              .matchesString(methodNode.string, methodNode.string2)
          : (minecraftVersion.matchesMinecraftVersion(
                  MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
              ? bootstrapContext
                  .getMethodMappings_1_12()
                  .mappedMethod39
                  .matchesString(methodNode.string, methodNode.string2)
              : false))) {
        HookCallEmitter hookCallEmitter42 = super.hookRegistry.hookCallEmitter42;
        InsnList insnList = new InsnList();
        if (hookCallEmitter42.isActive()) {
          int intValue = this.computeInt(methodNode, insnList, hookCallEmitter42);
          LabelNode labelNode = new LabelNode();
          insnList.setAbstractInsnNode(new JumpInsnNode(198, labelNode));
          insnList.setAbstractInsnNode(new VarInsnNode(25, intValue));
          if (super.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_8, MinecraftVersion.V1_8_9)) {
            insnList.setAbstractInsnNode(new InsnNode(1));
          } else {
            insnList.setAbstractInsnNode(new VarInsnNode(25, 0));
          }

          insnList.setAbstractInsnNode(new VarInsnNode(25, 1));
          insnList.setAbstractInsnNode(
              new MethodInsnNode(
                  185,
                  "java/util/function/BiFunction",
                  "apply",
                  "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"));
          insnList.setAbstractInsnNode(new VarInsnNode(58, methodNode.offset));
          insnList.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
          insnList.setAbstractInsnNode(new JumpInsnNode(198, labelNode));
          insnList.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
          insnList.setAbstractInsnNode(new TypeInsnNode(192, "java/lang/Integer"));
          insnList.setAbstractInsnNode(
              new MethodInsnNode(182, "java/lang/Integer", "intValue", "()I"));
          insnList.setAbstractInsnNode(new InsnNode(172));
          insnList.setAbstractInsnNode(labelNode);
        } else {
          insnList.setAbstractInsnNode(new VarInsnNode(25, 0));
          insnList.setAbstractInsnNode(new VarInsnNode(25, 1));
          insnList.setHookCallEmitter(hookCallEmitter42);
          insnList.setAbstractInsnNode(new VarInsnNode(58, methodNode.offset));
          insnList.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
          LabelNode labelNode2 = new LabelNode();
          insnList.setAbstractInsnNode(new JumpInsnNode(198, labelNode2));
          insnList.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
          insnList.setAbstractInsnNode(new TypeInsnNode(192, "java/lang/Integer"));
          insnList.setAbstractInsnNode(
              new MethodInsnNode(182, "java/lang/Integer", "intValue", "()I"));
          insnList.setAbstractInsnNode(new InsnNode(172));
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
                .mappedMethod28
                .matchesString(methodNode.string, methodNode.string2)
            : (minecraftVersion2.matchesMinecraftVersion(
                    MinecraftVersion.V1_14, MinecraftVersion.V1_14_4)
                ? bootstrapContext
                    .computeMethodMappings_1_1()
                    .mappedMethod6
                    .matchesString(methodNode.string, methodNode.string2)
                : (minecraftVersion2.matchesMinecraftVersion(
                        MinecraftVersion.V1_15, MinecraftVersion.V1_15_2)
                    ? bootstrapContext
                        .createMethodMappings_1_1()
                        .mappedMethod
                        .matchesString(methodNode.string, methodNode.string2)
                    : false)))) {
          HookCallEmitter hookCallEmitter29 = super.hookRegistry.hookCallEmitter29;
          InsnList insnList2 = new InsnList();
          if (hookCallEmitter29.isActive()) {
            int intValue2 = this.findInt(methodNode, insnList2, hookCallEmitter29);
            LabelNode labelNode3 = new LabelNode();
            insnList2.setAbstractInsnNode(new JumpInsnNode(198, labelNode3));
            insnList2.setAbstractInsnNode(new VarInsnNode(25, intValue2));
            insnList2.setAbstractInsnNode(new InsnNode(8));
            insnList2.setAbstractInsnNode(new TypeInsnNode(189, "java/lang/Object"));
            insnList2.setAbstractInsnNode(new InsnNode(89));
            insnList2.setAbstractInsnNode(new InsnNode(3));
            insnList2.setAbstractInsnNode(new VarInsnNode(25, 0));
            insnList2.setAbstractInsnNode(new InsnNode(83));
            insnList2.setAbstractInsnNode(new InsnNode(89));
            insnList2.setAbstractInsnNode(new InsnNode(4));
            insnList2.setAbstractInsnNode(new VarInsnNode(25, 1));
            insnList2.setAbstractInsnNode(new InsnNode(83));
            insnList2.setAbstractInsnNode(new InsnNode(89));
            insnList2.setAbstractInsnNode(new InsnNode(5));
            insnList2.setAbstractInsnNode(new VarInsnNode(25, 2));
            insnList2.setAbstractInsnNode(new InsnNode(83));
            insnList2.setAbstractInsnNode(new InsnNode(89));
            insnList2.setAbstractInsnNode(new InsnNode(6));
            insnList2.setAbstractInsnNode(new VarInsnNode(25, 3));
            insnList2.setAbstractInsnNode(new InsnNode(83));
            if (super.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
                MinecraftVersion.V1_14, MinecraftVersion.V1_15_2)) {
              insnList2.setAbstractInsnNode(new InsnNode(89));
              insnList2.setAbstractInsnNode(new InsnNode(7));
              insnList2.setAbstractInsnNode(new VarInsnNode(25, 4));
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
            insnList2.setAbstractInsnNode(new TypeInsnNode(192, "[Ljava/lang/Object;"));
            insnList2.setAbstractInsnNode(new InsnNode(3));
            insnList2.setAbstractInsnNode(new InsnNode(50));
            insnList2.setAbstractInsnNode(
                new TypeInsnNode(192, Type.parseType(methodNode.string2).getString()));
            insnList2.setAbstractInsnNode(new InsnNode(176));
            insnList2.setAbstractInsnNode(labelNode3);
          } else {
            insnList2.applyHookCallEmitter(hookCallEmitter29);
            insnList2.setAbstractInsnNode(new VarInsnNode(25, 0));
            insnList2.applyHookCallEmitter(hookCallEmitter29);
            insnList2.setAbstractInsnNode(new VarInsnNode(25, 1));
            insnList2.applyHookCallEmitter(hookCallEmitter29);
            insnList2.setAbstractInsnNode(new VarInsnNode(25, 2));
            insnList2.applyHookCallEmitter(hookCallEmitter29);
            insnList2.setAbstractInsnNode(new VarInsnNode(25, 3));
            insnList2.applyHookCallEmitter(hookCallEmitter29);
            if (super.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
                MinecraftVersion.V1_14, MinecraftVersion.V1_15_2)) {
              insnList2.setAbstractInsnNode(new VarInsnNode(25, 4));
            } else {
              insnList2.setAbstractInsnNode(new InsnNode(1));
            }

            insnList2.applyHookCallEmitter(hookCallEmitter29);
            insnList2.setHookCallEmitter(hookCallEmitter29);
            insnList2.setAbstractInsnNode(new VarInsnNode(58, methodNode.offset));
            insnList2.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
            LabelNode labelNode4 = new LabelNode();
            insnList2.setAbstractInsnNode(new JumpInsnNode(198, labelNode4));
            insnList2.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
            insnList2.setAbstractInsnNode(new TypeInsnNode(192, "[Ljava/lang/Object;"));
            insnList2.setAbstractInsnNode(new InsnNode(3));
            insnList2.setAbstractInsnNode(new InsnNode(50));
            insnList2.setAbstractInsnNode(
                new TypeInsnNode(192, Type.parseType(methodNode.string2).getString()));
            insnList2.setAbstractInsnNode(new InsnNode(176));
            insnList2.setAbstractInsnNode(labelNode4);
          }

          methodNode.insnList.setInsnList(insnList2);
        } else {
          doomsDay2 = super.doomsDay;
          bootstrapContext = super.doomsDay.bootstrapContext;
          if ((doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                  MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
              ? bootstrapContext
                  .getMethodMappings_1_12()
                  .mappedMethod42
                  .matchesString(methodNode.string, methodNode.string2)
              : false)) {
            HookCallEmitter hookCallEmitter40 = super.hookRegistry.hookCallEmitter40;
            InsnList insnList3 = new InsnList();
            if (hookCallEmitter40.isActive()) {
              int intValue3 = this.findInt(methodNode, insnList3, hookCallEmitter40);
              LabelNode labelNode5 = new LabelNode();
              insnList3.setAbstractInsnNode(new JumpInsnNode(198, labelNode5));
              insnList3.setAbstractInsnNode(new VarInsnNode(25, intValue3));
              insnList3.setAbstractInsnNode(new InsnNode(7));
              insnList3.setAbstractInsnNode(new TypeInsnNode(189, "java/lang/Object"));
              insnList3.setAbstractInsnNode(new InsnNode(89));
              insnList3.setAbstractInsnNode(new InsnNode(3));
              insnList3.setAbstractInsnNode(new VarInsnNode(25, 0));
              insnList3.setAbstractInsnNode(new InsnNode(83));
              insnList3.setAbstractInsnNode(new InsnNode(89));
              insnList3.setAbstractInsnNode(new InsnNode(4));
              insnList3.setAbstractInsnNode(new VarInsnNode(25, 1));
              insnList3.setAbstractInsnNode(new InsnNode(83));
              insnList3.setAbstractInsnNode(new InsnNode(89));
              insnList3.setAbstractInsnNode(new InsnNode(5));
              insnList3.setAbstractInsnNode(new VarInsnNode(25, 2));
              insnList3.setAbstractInsnNode(new InsnNode(83));
              insnList3.setAbstractInsnNode(new InsnNode(89));
              insnList3.setAbstractInsnNode(new InsnNode(6));
              insnList3.setAbstractInsnNode(new VarInsnNode(25, 3));
              insnList3.setAbstractInsnNode(new InsnNode(83));
              insnList3.setAbstractInsnNode(
                  new MethodInsnNode(
                      185,
                      "java/util/function/Function",
                      "apply",
                      "(Ljava/lang/Object;)Ljava/lang/Object;"));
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
              insnList3.applyHookCallEmitter(hookCallEmitter40);
              insnList3.setAbstractInsnNode(new VarInsnNode(25, 0));
              insnList3.applyHookCallEmitter(hookCallEmitter40);
              insnList3.setAbstractInsnNode(new VarInsnNode(25, 1));
              insnList3.applyHookCallEmitter(hookCallEmitter40);
              insnList3.setAbstractInsnNode(new VarInsnNode(25, 2));
              insnList3.applyHookCallEmitter(hookCallEmitter40);
              insnList3.setAbstractInsnNode(new VarInsnNode(25, 3));
              insnList3.applyHookCallEmitter(hookCallEmitter40);
              insnList3.setHookCallEmitter(hookCallEmitter40);
              insnList3.setAbstractInsnNode(new VarInsnNode(58, methodNode.offset));
              insnList3.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
              LabelNode labelNode6 = new LabelNode();
              insnList3.setAbstractInsnNode(new JumpInsnNode(198, labelNode6));
              insnList3.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
              insnList3.setAbstractInsnNode(new TypeInsnNode(192, "java/lang/Boolean"));
              insnList3.setAbstractInsnNode(
                  new MethodInsnNode(182, "java/lang/Boolean", "booleanValue", "()Z"));
              insnList3.setAbstractInsnNode(new InsnNode(172));
              insnList3.setAbstractInsnNode(labelNode6);
            }

            methodNode.insnList.setInsnList(insnList3);
          } else {
            doomsDay2 = super.doomsDay;
            bootstrapContext = super.doomsDay.bootstrapContext;
            if (!(doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                    MinecraftVersion.V1_8, MinecraftVersion.V1_8_9)
                ? bootstrapContext
                    .readMethodMappings_1_8()
                    .mappedMethod
                    .matchesString(methodNode.string, methodNode.string2)
                : false)) {
              doomsDay2 = super.doomsDay;
              bootstrapContext = super.doomsDay.bootstrapContext;
              MinecraftVersion minecraftVersion3;
              if (((minecraftVersion3 = doomsDay2.clientState.minecraftVersion)
                      .matchesMinecraftVersion(MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                  ? bootstrapContext
                      .buildMethodMappings_1_1()
                      .mappedMethod82
                      .matchesString(methodNode.string, methodNode.string2)
                  : (minecraftVersion3.matchesMinecraftVersion(
                          MinecraftVersion.V1_17, MinecraftVersion.V1_21_1)
                      ? bootstrapContext
                          .getMethodMappings_1_2()
                          .mappedMethod2
                          .matchesString(methodNode.string, methodNode.string2)
                      : false))) {
                HookCallEmitter hookCallEmitter88 = super.hookRegistry.hookCallEmitter88;

                for (AbstractInsnNode index = methodNode.insnList.getAbstractInsnNode();
                    index != null;
                    index = index.getAbstractInsnNode2()) {
                  if (index.getIndex() == 172) {
                    if (hookCallEmitter88.isActive()) {
                      int offset = methodNode.offset;
                      InsnList insnList4;
                      (insnList4 = new InsnList())
                          .setAbstractInsnNode(new VarInsnNode(54, methodNode.offset));
                      methodNode.offset++;
                      int intValue4 = this.findInt(methodNode, insnList4, hookCallEmitter88);
                      LabelNode labelNode7 = new LabelNode();
                      insnList4.setAbstractInsnNode(new JumpInsnNode(198, labelNode7));
                      insnList4.setAbstractInsnNode(new VarInsnNode(25, intValue4));
                      insnList4.setAbstractInsnNode(new IntInsnNode(16, 6));
                      insnList4.setAbstractInsnNode(new TypeInsnNode(189, "java/lang/Object"));
                      insnList4.setAbstractInsnNode(new InsnNode(89));
                      insnList4.setAbstractInsnNode(new InsnNode(3));
                      insnList4.setAbstractInsnNode(new VarInsnNode(21, offset));
                      insnList4.setAbstractInsnNode(
                          new MethodInsnNode(
                              184, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;"));
                      insnList4.setAbstractInsnNode(new InsnNode(83));
                      insnList4.setAbstractInsnNode(new InsnNode(89));
                      insnList4.setAbstractInsnNode(new InsnNode(4));
                      insnList4.setAbstractInsnNode(new VarInsnNode(25, 0));
                      insnList4.setAbstractInsnNode(new InsnNode(83));
                      insnList4.setAbstractInsnNode(new InsnNode(89));
                      insnList4.setAbstractInsnNode(new InsnNode(5));
                      insnList4.setAbstractInsnNode(new VarInsnNode(25, 1));
                      insnList4.setAbstractInsnNode(new InsnNode(83));
                      insnList4.setAbstractInsnNode(new InsnNode(89));
                      insnList4.setAbstractInsnNode(new InsnNode(6));
                      insnList4.setAbstractInsnNode(new VarInsnNode(25, 2));
                      insnList4.setAbstractInsnNode(new InsnNode(83));
                      insnList4.setAbstractInsnNode(new InsnNode(89));
                      insnList4.setAbstractInsnNode(new InsnNode(7));
                      insnList4.setAbstractInsnNode(new VarInsnNode(25, 3));
                      insnList4.setAbstractInsnNode(new InsnNode(83));
                      if (super.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
                          MinecraftVersion.V1_17)) {
                        insnList4.setAbstractInsnNode(new InsnNode(89));
                        insnList4.setAbstractInsnNode(new InsnNode(8));
                        insnList4.setAbstractInsnNode(new VarInsnNode(25, 4));
                        insnList4.setAbstractInsnNode(new InsnNode(83));
                      }

                      insnList4.setAbstractInsnNode(
                          new MethodInsnNode(
                              185,
                              "java/util/function/Function",
                              "apply",
                              "(Ljava/lang/Object;)Ljava/lang/Object;"));
                      insnList4.setAbstractInsnNode(new VarInsnNode(58, methodNode.offset));
                      insnList4.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
                      insnList4.setAbstractInsnNode(new JumpInsnNode(198, labelNode7));
                      insnList4.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
                      insnList4.setAbstractInsnNode(new TypeInsnNode(192, "java/lang/Boolean"));
                      insnList4.setAbstractInsnNode(
                          new MethodInsnNode(182, "java/lang/Boolean", "booleanValue", "()Z"));
                      insnList4.setAbstractInsnNode(new VarInsnNode(54, offset));
                      insnList4.setAbstractInsnNode(labelNode7);
                      insnList4.setAbstractInsnNode(new VarInsnNode(21, offset));
                      methodNode.insnList.updateAbstractInsnNode(index, insnList4);
                    } else {
                      InsnList insnList5;
                      (insnList5 = new InsnList())
                          .setAbstractInsnNode(new VarInsnNode(54, methodNode.offset));
                      insnList5.applyHookCallEmitter(hookCallEmitter88);
                      insnList5.setAbstractInsnNode(new VarInsnNode(21, methodNode.offset));
                      insnList5.applyHookCallEmitter(hookCallEmitter88);
                      insnList5.setAbstractInsnNode(new VarInsnNode(25, 0));
                      insnList5.applyHookCallEmitter(hookCallEmitter88);
                      insnList5.setAbstractInsnNode(new VarInsnNode(25, 1));
                      insnList5.applyHookCallEmitter(hookCallEmitter88);
                      insnList5.setAbstractInsnNode(new VarInsnNode(25, 2));
                      insnList5.applyHookCallEmitter(hookCallEmitter88);
                      insnList5.setAbstractInsnNode(new VarInsnNode(25, 3));
                      insnList5.applyHookCallEmitter(hookCallEmitter88);
                      if (super.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
                          MinecraftVersion.V1_17)) {
                        insnList5.setAbstractInsnNode(new VarInsnNode(25, 4));
                      } else {
                        insnList5.setAbstractInsnNode(new InsnNode(1));
                      }

                      insnList5.applyHookCallEmitter(hookCallEmitter88);
                      insnList5.setHookCallEmitter(hookCallEmitter88);
                      insnList5.setAbstractInsnNode(new TypeInsnNode(192, "java/lang/Boolean"));
                      insnList5.setAbstractInsnNode(
                          new MethodInsnNode(182, "java/lang/Boolean", "booleanValue", "()Z"));
                      methodNode.insnList.updateAbstractInsnNode(index, insnList5);
                    }
                  }
                }
              }
            } else {
              HookCallEmitter hookCallEmitter59 = super.hookRegistry.hookCallEmitter59;
              HookCallEmitter hookCallEmitter60 = super.hookRegistry.hookCallEmitter60;
              methodNode.insnList.setInsnList(this.createInsnList(methodNode, hookCallEmitter59));
              AbstractInsnNode abstractInsnNode = methodNode.insnList.getAbstractInsnNode2();

              while (abstractInsnNode != null && abstractInsnNode.getIndex() != 177) {
                abstractInsnNode = abstractInsnNode.getAbstractInsnNode();
              }

              methodNode.insnList.updateAbstractInsnNode(
                  abstractInsnNode, this.createInsnList(methodNode, hookCallEmitter60));
            }
          }
        }
      }
    }

    ClassWriter classWriter = new ClassWriter(classReader, 2);
    classNode.setClassWriter(classWriter);
    return classWriter.getByteArray();
  }

  private InsnList createInsnList(MethodNode methodNode, HookCallEmitter hookCallEmitter) {
    InsnList insnList = new InsnList();
    if (hookCallEmitter.isActive()) {
      int intValue = this.findInt(methodNode, insnList, hookCallEmitter);
      LabelNode labelNode = new LabelNode();
      insnList.setAbstractInsnNode(new JumpInsnNode(198, labelNode));
      insnList.setAbstractInsnNode(new VarInsnNode(25, intValue));
      insnList.setAbstractInsnNode(new IntInsnNode(16, 6));
      insnList.setAbstractInsnNode(new TypeInsnNode(189, "java/lang/Object"));
      insnList.setAbstractInsnNode(new InsnNode(89));
      insnList.setAbstractInsnNode(new InsnNode(3));
      insnList.setAbstractInsnNode(new VarInsnNode(25, 0));
      insnList.setAbstractInsnNode(new InsnNode(83));
      insnList.setAbstractInsnNode(new InsnNode(89));
      insnList.setAbstractInsnNode(new InsnNode(4));
      insnList.setAbstractInsnNode(new VarInsnNode(25, 1));
      insnList.setAbstractInsnNode(new InsnNode(83));
      insnList.setAbstractInsnNode(new InsnNode(89));
      insnList.setAbstractInsnNode(new InsnNode(5));
      insnList.setAbstractInsnNode(new VarInsnNode(25, 2));
      insnList.setAbstractInsnNode(new InsnNode(83));
      insnList.setAbstractInsnNode(new InsnNode(89));
      insnList.setAbstractInsnNode(new InsnNode(6));
      insnList.setAbstractInsnNode(new VarInsnNode(25, 4));
      insnList.setAbstractInsnNode(new InsnNode(83));
      insnList.setAbstractInsnNode(new InsnNode(89));
      insnList.setAbstractInsnNode(new InsnNode(7));
      insnList.setAbstractInsnNode(new VarInsnNode(25, 5));
      insnList.setAbstractInsnNode(new InsnNode(83));
      insnList.setAbstractInsnNode(new InsnNode(89));
      insnList.setAbstractInsnNode(new InsnNode(8));
      insnList.setAbstractInsnNode(new VarInsnNode(25, 6));
      insnList.setAbstractInsnNode(new InsnNode(83));
      insnList.setAbstractInsnNode(
          new MethodInsnNode(
              185,
              "java/util/function/Function",
              "apply",
              "(Ljava/lang/Object;)Ljava/lang/Object;"));
      insnList.setAbstractInsnNode(new InsnNode(87));
      insnList.setAbstractInsnNode(labelNode);
    } else {
      insnList.applyHookCallEmitter(hookCallEmitter);
      insnList.setAbstractInsnNode(new VarInsnNode(25, 0));
      insnList.applyHookCallEmitter(hookCallEmitter);
      insnList.setAbstractInsnNode(new VarInsnNode(25, 1));
      insnList.applyHookCallEmitter(hookCallEmitter);
      insnList.setAbstractInsnNode(new VarInsnNode(25, 2));
      insnList.applyHookCallEmitter(hookCallEmitter);
      insnList.setAbstractInsnNode(new VarInsnNode(25, 4));
      insnList.applyHookCallEmitter(hookCallEmitter);
      insnList.setAbstractInsnNode(new VarInsnNode(25, 5));
      insnList.applyHookCallEmitter(hookCallEmitter);
      insnList.setAbstractInsnNode(new VarInsnNode(25, 6));
      insnList.applyHookCallEmitter(hookCallEmitter);
      insnList.setHookCallEmitter(hookCallEmitter);
    }

    return insnList;
  }
}
