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
import com.doomsdayclient.lib.asm.tree.FieldInsnNode;
import com.doomsdayclient.lib.asm.tree.InsnList;
import com.doomsdayclient.lib.asm.tree.InsnNode;
import com.doomsdayclient.lib.asm.tree.JumpInsnNode;
import com.doomsdayclient.lib.asm.tree.LabelNode;
import com.doomsdayclient.lib.asm.tree.MethodInsnNode;
import com.doomsdayclient.lib.asm.tree.MethodNode;
import com.doomsdayclient.lib.asm.tree.TypeInsnNode;
import com.doomsdayclient.lib.asm.tree.VarInsnNode;
import com.doomsdayclient.mapping.MappedClass;
import com.doomsdayclient.text.StringTable;

public final class EntityMotionTransformer extends ClassTransformer {
  public EntityMotionTransformer(HookRegistry hookRegistry2, DoomsDay doomsDay2) {
    super(
        doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
            ? doomsDay2.bootstrapContext.getClassMappings_1_12().mappedClass5
            : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                    MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                ? doomsDay2.bootstrapContext.getClassMappings_1_13().mappedClass4
                : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                        MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                    ? doomsDay2.bootstrapContext.getClassMappings_1_16().mappedClass8
                    : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                            MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                        ? doomsDay2.bootstrapContext.getClassMappings_1_8_().mappedClass22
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
      if ((super.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V26_3, MinecraftVersion.V26_3)
          ? doomsDay2
              .bootstrapContext
              .getMethodMappings_1_8()
              .mappedMethod73
              .matchesString(methodNode.string, methodNode.string2)
          : false)) {
        HookCallEmitter hookCallEmitter102 = super.hookRegistry.hookCallEmitter102;
        if (super.hookRegistry.hookCallEmitter102.isActive()) {
          InsnList insnList = new InsnList();
          LabelNode labelNode = new LabelNode();
          insnList.setAbstractInsnNode(new VarInsnNode(25, 0));
          MappedClass mappedClass2 =
              super.doomsDay.bootstrapContext.getClassMappings_1_8_().mappedClass2;
          String targetTypeName;
          if (mappedClass2.string != null) {
            targetTypeName = mappedClass2.string;
          } else {
            BootstrapContext bootstrapContext = super.doomsDay.bootstrapContext;
            targetTypeName =
                mappedClass2.protectedStrings[bootstrapContext.getIndex()].readString();
          }

          insnList.setAbstractInsnNode(new TypeInsnNode(193, targetTypeName));
          insnList.setAbstractInsnNode(new JumpInsnNode(153, labelNode));
          insnList.setAbstractInsnNode(new VarInsnNode(23, 1));
          insnList.setAbstractInsnNode(new InsnNode(12));
          insnList.setAbstractInsnNode(new InsnNode(149));
          insnList.setAbstractInsnNode(new JumpInsnNode(153, labelNode));
          int intValue = this.findInt(methodNode, insnList, hookCallEmitter102);
          insnList.setAbstractInsnNode(new JumpInsnNode(198, labelNode));
          insnList.setAbstractInsnNode(new VarInsnNode(25, intValue));
          insnList.setAbstractInsnNode(new VarInsnNode(25, 0));
          insnList.setAbstractInsnNode(
              new MethodInsnNode(
                  185,
                  StringTable.STR_JAVA_UTIL_FUNCTION_FUNCTION.readString(),
                  StringTable.STR_APPLY.readString(),
                  StringTable.STR_LJAVA_LANG_OBJECT_LJAVA_LANG_OBJEC.readString()));
          insnList.setAbstractInsnNode(new VarInsnNode(58, methodNode.offset));
          insnList.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
          insnList.setAbstractInsnNode(new JumpInsnNode(198, labelNode));
          insnList.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
          insnList.setAbstractInsnNode(
              new TypeInsnNode(192, StringTable.STR_JAVA_LANG_FLOAT.readString()));
          insnList.setAbstractInsnNode(
              new MethodInsnNode(
                  182,
                  StringTable.STR_JAVA_LANG_FLOAT.readString(),
                  StringTable.STR_FLOATVALUE.readString(),
                  StringTable.STR_F.readString()));
          insnList.setAbstractInsnNode(new InsnNode(174));
          insnList.setAbstractInsnNode(labelNode);
          methodNode.insnList.setInsnList(insnList);
        }
      } else {
        doomsDay2 = super.doomsDay;
        BootstrapContext bootstrapContext2 = super.doomsDay.bootstrapContext;
        MinecraftVersion minecraftVersion = doomsDay2.clientState.minecraftVersion;
        if ((doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                MinecraftVersion.V1_8, MinecraftVersion.V1_9_4)
            ? bootstrapContext2
                .getMethodMappings_1_13()
                .mappedMethod8
                .matchesString(methodNode.string, methodNode.string2)
            : (minecraftVersion.matchesMinecraftVersion(
                    MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
                ? bootstrapContext2
                    .computeMappingRegistry()
                    .methodMappingTable
                    .buildMethodMappings_1_1()
                    .mappedMethod8
                    .matchesString(methodNode.string, methodNode.string2)
                : (minecraftVersion.matchesMinecraftVersion(
                        MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                    ? bootstrapContext2
                        .getMappingRegistry2()
                        .methodMappingTable
                        .createMethodMappings_1_1()
                        .mappedMethod9
                        .matchesString(methodNode.string, methodNode.string2)
                    : false)))) {
          if (!super.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_10)) {
            String text = LocalPlayerMotionTransformer.getString2(super.doomsDay);
            String text2 = LocalPlayerMotionTransformer.getString(super.doomsDay);
            String text3 = LocalPlayerMotionTransformer.findString(super.doomsDay);
            String text4 = LocalPlayerMotionTransformer.parseString(super.doomsDay);
            String text5 = LocalPlayerMotionTransformer.lookupString(super.doomsDay);
            String text6 = LocalPlayerMotionTransformer.fromDoomsDay(super.doomsDay);
            String text7 = LocalPlayerMotionTransformer.createString(super.doomsDay);
            HookCallEmitter hookCallEmitter3 = super.hookRegistry.hookCallEmitter3;
            InsnList insnList2 = new InsnList();
            LabelNode labelNode2 = new LabelNode();
            if (hookCallEmitter3.isActive()) {
              int intValue2 = this.computeInt(methodNode, insnList2, hookCallEmitter3);
              insnList2.setAbstractInsnNode(new JumpInsnNode(198, labelNode2));
              insnList2.setAbstractInsnNode(new VarInsnNode(25, intValue2));
              insnList2.setAbstractInsnNode(new VarInsnNode(25, 0));
              insnList2.setAbstractInsnNode(new TypeInsnNode(187, text));
              insnList2.setAbstractInsnNode(new InsnNode(89));
              insnList2.setAbstractInsnNode(new VarInsnNode(24, 1));
              insnList2.setAbstractInsnNode(new VarInsnNode(24, 3));
              insnList2.setAbstractInsnNode(new VarInsnNode(24, 5));
              insnList2.setAbstractInsnNode(new MethodInsnNode(183, text, "<init>", "(DDD)V"));
              insnList2.setAbstractInsnNode(
                  new MethodInsnNode(
                      185,
                      "java/util/function/BiFunction",
                      "apply",
                      "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"));
            } else {
              insnList2.setAbstractInsnNode(new VarInsnNode(25, 0));
              insnList2.setAbstractInsnNode(new TypeInsnNode(187, text));
              insnList2.setAbstractInsnNode(new InsnNode(89));
              insnList2.setAbstractInsnNode(new VarInsnNode(24, 1));
              insnList2.setAbstractInsnNode(new VarInsnNode(24, 3));
              insnList2.setAbstractInsnNode(new VarInsnNode(24, 5));
              insnList2.setAbstractInsnNode(new MethodInsnNode(183, text, "<init>", "(DDD)V"));
              insnList2.setHookCallEmitter(hookCallEmitter3);
            }

            insnList2.setAbstractInsnNode(new TypeInsnNode(192, text));
            insnList2.setAbstractInsnNode(new VarInsnNode(58, methodNode.offset));
            insnList2.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
            insnList2.setAbstractInsnNode(new JumpInsnNode(198, labelNode2));
            insnList2.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
            insnList2.setAbstractInsnNode(new FieldInsnNode(180, text, text2, text5));
            if (super.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
                MinecraftVersion.V1_8, MinecraftVersion.V1_10_2)) {
              insnList2.setAbstractInsnNode(new VarInsnNode(57, 1));
            } else {
              insnList2.setAbstractInsnNode(new VarInsnNode(57, 2));
            }

            insnList2.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
            insnList2.setAbstractInsnNode(new FieldInsnNode(180, text, text3, text6));
            if (super.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
                MinecraftVersion.V1_8, MinecraftVersion.V1_10_2)) {
              insnList2.setAbstractInsnNode(new VarInsnNode(57, 3));
            } else {
              insnList2.setAbstractInsnNode(new VarInsnNode(57, 4));
            }

            insnList2.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
            insnList2.setAbstractInsnNode(new FieldInsnNode(180, text, text4, text7));
            if (super.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
                MinecraftVersion.V1_8, MinecraftVersion.V1_10_2)) {
              insnList2.setAbstractInsnNode(new VarInsnNode(57, 5));
            } else {
              insnList2.setAbstractInsnNode(new VarInsnNode(57, 6));
            }

            insnList2.setAbstractInsnNode(labelNode2);
            methodNode.insnList.setInsnList(insnList2);
          }

          int count = 0;

          for (int index = 0; index < methodNode.insnList.getIndex(); index++) {
            if (methodNode.insnList.getAbstractInsnNode(index) instanceof MethodInsnNode) {
              MethodInsnNode abstractInsnNode =
                  (MethodInsnNode) methodNode.insnList.getAbstractInsnNode(index);
              doomsDay2 = super.doomsDay;
              bootstrapContext2 = super.doomsDay.bootstrapContext;
              minecraftVersion = doomsDay2.clientState.minecraftVersion;
              if ((doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                      MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
                  ? bootstrapContext2
                      .getMethodMappings_1_13()
                      .mappedMethod9
                      .matchesString(abstractInsnNode.string2, abstractInsnNode.string3)
                  : (minecraftVersion.matchesMinecraftVersion(
                          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                      ? bootstrapContext2
                          .getMethodMappings_1_12()
                          .mappedMethod10
                          .matchesString(abstractInsnNode.string2, abstractInsnNode.string3)
                      : false))) {
                if (count == 7) {
                  HookCallEmitter hookCallEmitter8 = super.hookRegistry.hookCallEmitter8;
                  InsnList insnList3 = new InsnList();
                  if (hookCallEmitter8.isActive()) {
                    LabelNode labelNode3 = new LabelNode();
                    int intValue3 = this.findInt(methodNode, insnList3, hookCallEmitter8);
                    insnList3.setAbstractInsnNode(new JumpInsnNode(198, labelNode3));
                    insnList3.setAbstractInsnNode(new VarInsnNode(25, intValue3));
                    insnList3.setAbstractInsnNode(new VarInsnNode(25, 0));
                    insnList3.setAbstractInsnNode(
                        new MethodInsnNode(
                            185,
                            "java/util/function/Function",
                            "apply",
                            "(Ljava/lang/Object;)Ljava/lang/Object;"));
                    insnList3.setAbstractInsnNode(new InsnNode(87));
                    insnList3.setAbstractInsnNode(labelNode3);
                  } else {
                    insnList3.setAbstractInsnNode(new VarInsnNode(25, 0));
                    insnList3.setHookCallEmitter(hookCallEmitter8);
                  }

                  int index2 = insnList3.getIndex();
                  methodNode.insnList.updateAbstractInsnNode(
                      methodNode.insnList.getAbstractInsnNode(index), insnList3);
                  index += index2;
                } else if (count == 8) {
                  HookCallEmitter hookCallEmitter9 = super.hookRegistry.hookCallEmitter9;
                  InsnList insnList4 = new InsnList();
                  if (hookCallEmitter9.isActive()) {
                    LabelNode labelNode4 = new LabelNode();
                    int intValue4 = this.findInt(methodNode, insnList4, hookCallEmitter9);
                    insnList4.setAbstractInsnNode(new JumpInsnNode(198, labelNode4));
                    insnList4.setAbstractInsnNode(new VarInsnNode(25, intValue4));
                    insnList4.setAbstractInsnNode(new VarInsnNode(25, 0));
                    insnList4.setAbstractInsnNode(
                        new MethodInsnNode(
                            185,
                            "java/util/function/Function",
                            "apply",
                            "(Ljava/lang/Object;)Ljava/lang/Object;"));
                    insnList4.setAbstractInsnNode(new InsnNode(87));
                    insnList4.setAbstractInsnNode(labelNode4);
                  } else {
                    insnList4.setAbstractInsnNode(new VarInsnNode(25, 0));
                    insnList4.setHookCallEmitter(hookCallEmitter9);
                  }

                  int index3 = insnList4.getIndex();
                  methodNode.insnList.updateAbstractInsnNode(
                      methodNode.insnList.getAbstractInsnNode(index), insnList4);
                  index += index3;
                }

                count++;
              }
            }
          }
        } else {
          doomsDay2 = super.doomsDay;
          bootstrapContext2 = super.doomsDay.bootstrapContext;
          minecraftVersion = doomsDay2.clientState.minecraftVersion;
          if (!(doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                  MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
              ? bootstrapContext2
                  .getMethodMappings_1_13()
                  .mappedMethod62
                  .matchesString(methodNode.string, methodNode.string2)
              : (minecraftVersion.matchesMinecraftVersion(
                      MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                  ? bootstrapContext2
                      .getMethodMappings_1_12()
                      .mappedMethod58
                      .matchesString(methodNode.string, methodNode.string2)
                  : (minecraftVersion.matchesMinecraftVersion(
                          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                      ? bootstrapContext2
                          .buildMethodMappings_1_1()
                          .mappedMethod53
                          .matchesString(methodNode.string, methodNode.string2)
                      : (minecraftVersion.matchesMinecraftVersion(
                              MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                          ? bootstrapContext2
                              .getMethodMappings_1_8()
                              .mappedMethod27
                              .matchesString(methodNode.string, methodNode.string2)
                          : false))))) {
            doomsDay2 = super.doomsDay;
            bootstrapContext2 = super.doomsDay.bootstrapContext;
            minecraftVersion = doomsDay2.clientState.minecraftVersion;
            if (!(doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                    MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                ? bootstrapContext2
                    .buildMethodMappings_1_1()
                    .mappedMethod10
                    .matchesString(methodNode.string, methodNode.string2)
                : (minecraftVersion.matchesMinecraftVersion(
                        MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                    ? bootstrapContext2
                        .getMethodMappings_1_8()
                        .mappedMethod24
                        .matchesString(methodNode.string, methodNode.string2)
                    : false))) {
              doomsDay2 = super.doomsDay;
              bootstrapContext2 = super.doomsDay.bootstrapContext;
              minecraftVersion = doomsDay2.clientState.minecraftVersion;
              if ((doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                      MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
                  ? bootstrapContext2
                      .getMethodMappings_1_13()
                      .mappedMethod48
                      .matchesString(methodNode.string, methodNode.string2)
                  : (minecraftVersion.matchesMinecraftVersion(
                          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                      ? bootstrapContext2
                          .getMethodMappings_1_12()
                          .mappedMethod48
                          .matchesString(methodNode.string, methodNode.string2)
                      : (minecraftVersion.matchesMinecraftVersion(
                              MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                          ? bootstrapContext2
                              .buildMethodMappings_1_1()
                              .mappedMethod41
                              .matchesString(methodNode.string, methodNode.string2)
                          : (minecraftVersion.matchesMinecraftVersion(
                                  MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                              ? bootstrapContext2
                                  .getMethodMappings_1_8()
                                  .mappedMethod26
                                  .matchesString(methodNode.string, methodNode.string2)
                              : false))))) {
                HookCallEmitter hookCallEmitter49 = super.hookRegistry.hookCallEmitter49;
                InsnList insnList5 = new InsnList();
                if (hookCallEmitter49.isActive()) {
                  LabelNode labelNode5 = new LabelNode();
                  int intValue5 = this.findInt(methodNode, insnList5, hookCallEmitter49);
                  insnList5.setAbstractInsnNode(new JumpInsnNode(198, labelNode5));
                  insnList5.setAbstractInsnNode(new VarInsnNode(25, intValue5));
                  insnList5.setAbstractInsnNode(new VarInsnNode(25, 0));
                  insnList5.setAbstractInsnNode(
                      new MethodInsnNode(
                          185,
                          "java/util/function/Function",
                          "apply",
                          "(Ljava/lang/Object;)Ljava/lang/Object;"));
                  insnList5.setAbstractInsnNode(new VarInsnNode(58, methodNode.offset));
                  insnList5.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
                  insnList5.setAbstractInsnNode(new JumpInsnNode(198, labelNode5));
                  insnList5.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
                  insnList5.setAbstractInsnNode(new TypeInsnNode(192, "[Z"));
                  insnList5.setAbstractInsnNode(new InsnNode(3));
                  insnList5.setAbstractInsnNode(new InsnNode(51));
                  insnList5.setAbstractInsnNode(new InsnNode(172));
                  insnList5.setAbstractInsnNode(labelNode5);
                } else {
                  insnList5.applyHookCallEmitter(hookCallEmitter49);
                  insnList5.setAbstractInsnNode(new VarInsnNode(25, 0));
                  insnList5.applyHookCallEmitter(hookCallEmitter49);
                  insnList5.setHookCallEmitter(hookCallEmitter49);
                  insnList5.setAbstractInsnNode(new VarInsnNode(58, methodNode.offset));
                  insnList5.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
                  LabelNode labelNode6 = new LabelNode();
                  insnList5.setAbstractInsnNode(new JumpInsnNode(198, labelNode6));
                  insnList5.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
                  insnList5.setAbstractInsnNode(new InsnNode(3));
                  insnList5.setAbstractInsnNode(new InsnNode(51));
                  insnList5.setAbstractInsnNode(new InsnNode(172));
                  insnList5.setAbstractInsnNode(labelNode6);
                }

                methodNode.insnList.setInsnList(insnList5);
              } else {
                doomsDay2 = super.doomsDay;
                bootstrapContext2 = super.doomsDay.bootstrapContext;
                minecraftVersion = doomsDay2.clientState.minecraftVersion;
                if ((doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                        MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
                    ? bootstrapContext2
                        .getMethodMappings_1_13()
                        .mappedMethod24
                        .matchesString(methodNode.string, methodNode.string2)
                    : (minecraftVersion.matchesMinecraftVersion(
                            MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                        ? bootstrapContext2
                            .getMethodMappings_1_12()
                            .mappedMethod20
                            .matchesString(methodNode.string, methodNode.string2)
                        : (minecraftVersion.matchesMinecraftVersion(
                                MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                            ? bootstrapContext2
                                .buildMethodMappings_1_1()
                                .mappedMethod18
                                .matchesString(methodNode.string, methodNode.string2)
                            : (minecraftVersion.matchesMinecraftVersion(
                                    MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                                ? bootstrapContext2
                                    .getMethodMappings_1_8()
                                    .mappedMethod25
                                    .matchesString(methodNode.string, methodNode.string2)
                                : false))))) {
                  HookCallEmitter hookCallEmitter23 = super.hookRegistry.hookCallEmitter23;
                  InsnList insnList6 = new InsnList();
                  if (hookCallEmitter23.isActive()) {
                    LabelNode labelNode7 = new LabelNode();
                    int intValue6 = this.findInt(methodNode, insnList6, hookCallEmitter23);
                    insnList6.setAbstractInsnNode(new JumpInsnNode(198, labelNode7));
                    insnList6.setAbstractInsnNode(new VarInsnNode(25, intValue6));
                    insnList6.setAbstractInsnNode(new VarInsnNode(25, 0));
                    insnList6.setAbstractInsnNode(
                        new MethodInsnNode(
                            185,
                            "java/util/function/Function",
                            "apply",
                            "(Ljava/lang/Object;)Ljava/lang/Object;"));
                    insnList6.setAbstractInsnNode(new JumpInsnNode(198, labelNode7));
                    insnList6.setAbstractInsnNode(new InsnNode(177));
                    insnList6.setAbstractInsnNode(labelNode7);
                  } else {
                    insnList6.setAbstractInsnNode(new VarInsnNode(25, 0));
                    insnList6.setHookCallEmitter(hookCallEmitter23);
                    LabelNode labelNode8 = new LabelNode();
                    insnList6.setAbstractInsnNode(new JumpInsnNode(153, labelNode8));
                    insnList6.setAbstractInsnNode(new InsnNode(177));
                    insnList6.setAbstractInsnNode(labelNode8);
                  }

                  methodNode.insnList.setInsnList(insnList6);
                } else {
                  doomsDay2 = super.doomsDay;
                  bootstrapContext2 = super.doomsDay.bootstrapContext;
                  minecraftVersion = doomsDay2.clientState.minecraftVersion;
                  if ((doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                      ? bootstrapContext2
                          .getMethodMappings_1_12()
                          .mappedMethod31
                          .matchesString(methodNode.string, methodNode.string2)
                      : (minecraftVersion.matchesMinecraftVersion(
                              MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                          ? bootstrapContext2
                              .buildMethodMappings_1_1()
                              .mappedMethod40
                              .matchesString(methodNode.string, methodNode.string2)
                          : (minecraftVersion.matchesMinecraftVersion(
                                  MinecraftVersion.V1_17, MinecraftVersion.V1_17_1)
                              ? bootstrapContext2
                                  .getMethodMappings_1_1()
                                  .mappedMethod
                                  .matchesString(methodNode.string, methodNode.string2)
                              : (minecraftVersion.matchesMinecraftVersion(
                                      MinecraftVersion.V1_18_2, MinecraftVersion.V1_18_2)
                                  ? bootstrapContext2
                                      .readMethodMappings_1_1()
                                      .mappedMethod
                                      .matchesString(methodNode.string, methodNode.string2)
                                  : (minecraftVersion.matchesMinecraftVersion(
                                          MinecraftVersion.V1_19, MinecraftVersion.V1_21_1)
                                      ? bootstrapContext2
                                          .getMethodMappings_1_2()
                                          .mappedMethod10
                                          .matchesString(methodNode.string, methodNode.string2)
                                      : (minecraftVersion.matchesMinecraftVersion(
                                              MinecraftVersion.V1_19, MinecraftVersion.V1_21_1)
                                          ? bootstrapContext2
                                              .getMethodMappings_1_2()
                                              .mappedMethod10
                                              .matchesString(methodNode.string, methodNode.string2)
                                          : (minecraftVersion.matchesMinecraftVersion(
                                                  MinecraftVersion.V1_21_2,
                                                  MinecraftVersion.V1_21_3)
                                              ? bootstrapContext2
                                                  .readMethodMappings_1_2()
                                                  .mappedMethod8
                                                  .matchesString(
                                                      methodNode.string, methodNode.string2)
                                              : (minecraftVersion.matchesMinecraftVersion(
                                                      MinecraftVersion.V1_21_4,
                                                      MinecraftVersion.V1_21_4)
                                                  ? bootstrapContext2
                                                      .buildMethodMappings_1_2()
                                                      .mappedMethod8
                                                      .matchesString(
                                                          methodNode.string, methodNode.string2)
                                                  : (minecraftVersion.matchesMinecraftVersion(
                                                          MinecraftVersion.V1_21_5,
                                                          MinecraftVersion.V1_21_5)
                                                      ? bootstrapContext2
                                                          .createMethodMappings_1_2()
                                                          .mappedMethod5
                                                          .matchesString(
                                                              methodNode.string, methodNode.string2)
                                                      : (minecraftVersion.matchesMinecraftVersion(
                                                              MinecraftVersion.V1_21_6,
                                                              MinecraftVersion.V1_21_8)
                                                          ? bootstrapContext2
                                                              .computeMethodMappings_1_2()
                                                              .mappedMethod5
                                                              .matchesString(
                                                                  methodNode.string,
                                                                  methodNode.string2)
                                                          : (minecraftVersion
                                                                  .matchesMinecraftVersion(
                                                                      MinecraftVersion.V1_21_9,
                                                                      MinecraftVersion.V1_21_10)
                                                              ? bootstrapContext2
                                                                  .getMethodMappings_1_22()
                                                                  .mappedMethod4
                                                                  .matchesString(
                                                                      methodNode.string,
                                                                      methodNode.string2)
                                                              : (minecraftVersion
                                                                      .matchesMinecraftVersion(
                                                                          MinecraftVersion.V1_21_11,
                                                                          MinecraftVersion.V1_21_11)
                                                                  ? bootstrapContext2
                                                                      .buildMethodMappings_26_()
                                                                      .mappedMethod
                                                                      .matchesString(
                                                                          methodNode.string,
                                                                          methodNode.string2)
                                                                  : false))))))))))))) {
                    HookCallEmitter hookCallEmitter52 = super.hookRegistry.hookCallEmitter52;
                    InsnList insnList7 = new InsnList();
                    if (hookCallEmitter52.isActive()) {
                      LabelNode labelNode9 = new LabelNode();
                      int intValue7 = this.computeInt(methodNode, insnList7, hookCallEmitter52);
                      insnList7.setAbstractInsnNode(new JumpInsnNode(198, labelNode9));
                      insnList7.setAbstractInsnNode(new VarInsnNode(25, intValue7));
                      insnList7.setAbstractInsnNode(new VarInsnNode(25, 0));
                      insnList7.setAbstractInsnNode(new VarInsnNode(25, 1));
                      insnList7.setAbstractInsnNode(
                          new MethodInsnNode(
                              185,
                              "java/util/function/BiFunction",
                              "apply",
                              "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"));
                      insnList7.setAbstractInsnNode(new VarInsnNode(58, methodNode.offset));
                      insnList7.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
                      insnList7.setAbstractInsnNode(new JumpInsnNode(198, labelNode9));
                      insnList7.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
                      insnList7.setAbstractInsnNode(new TypeInsnNode(192, "[Z"));
                      insnList7.setAbstractInsnNode(new InsnNode(3));
                      insnList7.setAbstractInsnNode(new InsnNode(51));
                      insnList7.setAbstractInsnNode(new InsnNode(172));
                      insnList7.setAbstractInsnNode(labelNode9);
                    } else {
                      insnList7.applyHookCallEmitter(hookCallEmitter52);
                      insnList7.setAbstractInsnNode(new VarInsnNode(25, 0));
                      insnList7.applyHookCallEmitter(hookCallEmitter52);
                      insnList7.setAbstractInsnNode(new VarInsnNode(25, 1));
                      insnList7.applyHookCallEmitter(hookCallEmitter52);
                      insnList7.setHookCallEmitter(hookCallEmitter52);
                      insnList7.setAbstractInsnNode(new VarInsnNode(58, methodNode.offset));
                      insnList7.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
                      LabelNode labelNode10 = new LabelNode();
                      insnList7.setAbstractInsnNode(new JumpInsnNode(198, labelNode10));
                      insnList7.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
                      insnList7.setAbstractInsnNode(new InsnNode(3));
                      insnList7.setAbstractInsnNode(new InsnNode(51));
                      insnList7.setAbstractInsnNode(new InsnNode(172));
                      insnList7.setAbstractInsnNode(labelNode10);
                    }

                    methodNode.insnList.setInsnList(insnList7);
                  }
                }
              }
            } else {
              AbstractInsnNode abstractInsnNode2 = null;
              byte byteValue = 0;

              for (int index4 = methodNode.insnList.getIndex() - 1; index4 >= 0; index4 += -1) {
                if (methodNode.insnList.getAbstractInsnNode(index4) instanceof MethodInsnNode) {
                  MethodInsnNode abstractInsnNode3 =
                      (MethodInsnNode) methodNode.insnList.getAbstractInsnNode(index4);
                  doomsDay2 = super.doomsDay;
                  bootstrapContext2 = super.doomsDay.bootstrapContext;
                  minecraftVersion = doomsDay2.clientState.minecraftVersion;
                  if ((doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                          MinecraftVersion.V1_14_3, MinecraftVersion.V1_16_5)
                      ? bootstrapContext2
                          .buildMethodMappings_1_1()
                          .mappedMethod98
                          .matchesString(abstractInsnNode3.string2, abstractInsnNode3.string3)
                      : (minecraftVersion.matchesMinecraftVersion(
                              MinecraftVersion.V1_17, MinecraftVersion.V1_17_1)
                          ? bootstrapContext2
                              .getMethodMappings_1_1()
                              .mappedMethod6
                              .matchesString(abstractInsnNode3.string2, abstractInsnNode3.string3)
                          : (minecraftVersion.matchesMinecraftVersion(
                                  MinecraftVersion.V1_18, MinecraftVersion.V26_3)
                              ? bootstrapContext2
                                  .getMethodMappings_1_8()
                                  .mappedMethod67
                                  .matchesString(
                                      abstractInsnNode3.string2, abstractInsnNode3.string3)
                              : false)))) {
                    byteValue = 1;
                  }
                } else if (methodNode.insnList.getAbstractInsnNode(index4).getIndex() == 151
                    && byteValue != 0) {
                  abstractInsnNode2 = methodNode.insnList.getAbstractInsnNode(index4);
                  break;
                }
              }

              if (abstractInsnNode2 == null) {
                for (int index5 = methodNode.insnList.getIndex() - 1; index5 >= 0; index5 += -1) {
                  if (methodNode.insnList.getAbstractInsnNode(index5).getIndex() == 151) {
                    abstractInsnNode2 = methodNode.insnList.getAbstractInsnNode(index5);
                    break;
                  }
                }
              }

              while (abstractInsnNode2.getAbstractInsnNode2() != null
                  && !(abstractInsnNode2 instanceof JumpInsnNode)) {
                abstractInsnNode2 = abstractInsnNode2.getAbstractInsnNode2();
              }

              HookCallEmitter hookCallEmitter14 = super.hookRegistry.hookCallEmitter14;
              InsnList insnList8 = new InsnList();
              if (hookCallEmitter14.isActive()) {
                LabelNode labelNode11 = new LabelNode();
                int intValue8 = this.findInt(methodNode, insnList8, hookCallEmitter14);
                insnList8.setAbstractInsnNode(new JumpInsnNode(198, labelNode11));
                insnList8.setAbstractInsnNode(new VarInsnNode(25, intValue8));
                insnList8.setAbstractInsnNode(new VarInsnNode(25, 0));
                insnList8.setAbstractInsnNode(
                    new MethodInsnNode(
                        185,
                        "java/util/function/Function",
                        "apply",
                        "(Ljava/lang/Object;)Ljava/lang/Object;"));
                insnList8.setAbstractInsnNode(new InsnNode(87));
                insnList8.setAbstractInsnNode(labelNode11);
              } else {
                insnList8.setAbstractInsnNode(new VarInsnNode(25, 0));
                insnList8.setHookCallEmitter(hookCallEmitter14);
              }

              methodNode.insnList.applyAbstractInsnNode(abstractInsnNode2, insnList8);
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
