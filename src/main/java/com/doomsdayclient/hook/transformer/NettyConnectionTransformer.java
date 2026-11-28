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
import com.doomsdayclient.lib.asm.tree.VarInsnNode;
import com.doomsdayclient.mapping.FieldMappingResolver;
import com.doomsdayclient.mapping.MappedClass;

public final class NettyConnectionTransformer extends ClassTransformer {
  public NettyConnectionTransformer(HookRegistry hookRegistry2, DoomsDay doomsDay2) {
    super(getMappedClass(doomsDay2), hookRegistry2, doomsDay2);
  }

  private static MappedClass getMappedClass(DoomsDay doomsDay2) {
    BootstrapContext bootstrapContext = doomsDay2.bootstrapContext;
    MinecraftVersion minecraftVersion;
    if ((minecraftVersion = doomsDay2.clientState.minecraftVersion)
        .matchesMinecraftVersion(MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
      return bootstrapContext
          .computeMappingRegistry()
          .classMappingTable
          .getClassMappings_1_12()
          .mappedClass7;
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
      return bootstrapContext
          .getMappingRegistry2()
          .classMappingTable
          .getClassMappings_1_13()
          .mappedClass10;
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
      return bootstrapContext
          .getMappingRegistry5()
          .classMappingTable
          .getClassMappings_1_16()
          .mappedClass9;
    } else {
      return minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_17, MinecraftVersion.V26_3)
          ? bootstrapContext
              .getMappingRegistry17()
              .classMappingTable
              .readClassMappings_1_8_()
              .mappedClass33
          : null;
    }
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
      MinecraftVersion minecraftVersion = doomsDay2.clientState.minecraftVersion;
      if ((doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
          ? bootstrapContext
              .computeMappingRegistry()
              .methodMappingTable
              .buildMethodMappings_1_1()
              .mappedMethod16
              .matchesString(methodNode.string, methodNode.string2)
          : (minecraftVersion.matchesMinecraftVersion(
                  MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
              ? bootstrapContext
                  .getMappingRegistry2()
                  .methodMappingTable
                  .createMethodMappings_1_1()
                  .mappedMethod16
                  .matchesString(methodNode.string, methodNode.string2)
              : (minecraftVersion.matchesMinecraftVersion(
                      MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                  ? bootstrapContext
                      .getMappingRegistry5()
                      .methodMappingTable
                      .getMethodMappings_1_13()
                      .mappedMethod11
                      .matchesString(methodNode.string, methodNode.string2)
                  : (minecraftVersion.matchesMinecraftVersion(
                          MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                      ? bootstrapContext
                          .getMappingRegistry17()
                          .methodMappingTable
                          .readMethodMappings_1_8()
                          .mappedMethod34
                          .matchesString(methodNode.string, methodNode.string2)
                      : false))))) {
        String string = getMappedClass(super.doomsDay).string;
        doomsDay2 = super.doomsDay;
        BootstrapContext bootstrapContext2 = super.doomsDay.bootstrapContext;
        MinecraftVersion minecraftVersion2 = doomsDay2.clientState.minecraftVersion;
        FieldMappingResolver fieldMappingResolver =
            doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                    MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
                ? bootstrapContext2.getFieldMappings_1_12().mappedField2.fieldMappingResolver
                : (minecraftVersion2.matchesMinecraftVersion(
                        MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                    ? bootstrapContext2.getFieldMappings_1_13().mappedField3.fieldMappingResolver
                    : (minecraftVersion2.matchesMinecraftVersion(
                            MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                        ? bootstrapContext2.getFieldMappings_1_16()
                            .mappedField5
                            .fieldMappingResolver
                        : (minecraftVersion2.matchesMinecraftVersion(
                                MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                            ? bootstrapContext2.getFieldMappings_1_8_()
                                .mappedField2
                                .fieldMappingResolver
                            : null)));
        HookCallEmitter hookCallEmitter16 = super.hookRegistry.hookCallEmitter16;
        AbstractInsnNode abstractInsnNode = methodNode.insnList.getAbstractInsnNode2();

        InsnList insnList;
        for (insnList = new InsnList();
            abstractInsnNode != null;
            abstractInsnNode = abstractInsnNode.getAbstractInsnNode()) {
          if (abstractInsnNode.getIndex() == 177) {
            insnList.setAbstractInsnNode(new VarInsnNode(25, 0));
            insnList.setAbstractInsnNode(
                new FieldInsnNode(
                    180, string, fieldMappingResolver.string, "Lio/netty/channel/Channel;"));
            insnList.setAbstractInsnNode(
                new MethodInsnNode(185, "io/netty/channel/Channel", "isOpen", "()Z"));
            LabelNode labelNode = new LabelNode();
            insnList.setAbstractInsnNode(new JumpInsnNode(153, labelNode));
            int intValue = this.findInt(methodNode, insnList, hookCallEmitter16);
            insnList.setAbstractInsnNode(new JumpInsnNode(198, labelNode));
            insnList.setAbstractInsnNode(new VarInsnNode(25, intValue));
            insnList.setAbstractInsnNode(new VarInsnNode(25, 2));
            insnList.setAbstractInsnNode(
                new MethodInsnNode(
                    185,
                    "java/util/function/Function",
                    "apply",
                    "(Ljava/lang/Object;)Ljava/lang/Object;"));
            insnList.setAbstractInsnNode(new JumpInsnNode(199, labelNode));
            insnList.setAbstractInsnNode(new InsnNode(177));
            insnList.setAbstractInsnNode(labelNode);
            break;
          }
        }

        methodNode.insnList.updateAbstractInsnNode(abstractInsnNode, insnList);
        HookCallEmitter hookCallEmitter15 = super.hookRegistry.hookCallEmitter15;
        InsnList insnList2 = new InsnList();
        if (hookCallEmitter15.isActive()) {
          insnList2.setAbstractInsnNode(new VarInsnNode(25, 0));
          insnList2.setAbstractInsnNode(
              new FieldInsnNode(
                  180, string, fieldMappingResolver.string, "Lio/netty/channel/Channel;"));
          insnList2.setAbstractInsnNode(
              new MethodInsnNode(185, "io/netty/channel/Channel", "isOpen", "()Z"));
          LabelNode labelNode2 = new LabelNode();
          insnList2.setAbstractInsnNode(new JumpInsnNode(153, labelNode2));
          int intValue2 = this.findInt(methodNode, insnList2, hookCallEmitter15);
          insnList2.setAbstractInsnNode(new JumpInsnNode(198, labelNode2));
          insnList2.setAbstractInsnNode(new VarInsnNode(25, intValue2));
          insnList2.setAbstractInsnNode(new VarInsnNode(25, 2));
          insnList2.setAbstractInsnNode(
              new MethodInsnNode(
                  185,
                  "java/util/function/Function",
                  "apply",
                  "(Ljava/lang/Object;)Ljava/lang/Object;"));
          insnList2.setAbstractInsnNode(new JumpInsnNode(199, labelNode2));
          insnList2.setAbstractInsnNode(new InsnNode(177));
          insnList2.setAbstractInsnNode(labelNode2);
        } else {
          insnList2.setAbstractInsnNode(new VarInsnNode(25, 0));
          insnList2.setAbstractInsnNode(
              new FieldInsnNode(
                  180, string, fieldMappingResolver.string, "Lio/netty/channel/Channel;"));
          insnList2.setAbstractInsnNode(
              new MethodInsnNode(185, "io/netty/channel/Channel", "isOpen", "()Z"));
          LabelNode labelNode3 = new LabelNode();
          insnList2.setAbstractInsnNode(new JumpInsnNode(153, labelNode3));
          insnList2.setAbstractInsnNode(new VarInsnNode(25, 2));
          insnList2.setAbstractInsnNode(this.getMethodInsnNode(hookCallEmitter15));
          insnList2.setAbstractInsnNode(new JumpInsnNode(199, labelNode3));
          insnList2.setAbstractInsnNode(new InsnNode(177));
          insnList2.setAbstractInsnNode(labelNode3);
        }

        methodNode.insnList.setInsnList(insnList2);
      } else {
        doomsDay2 = super.doomsDay;
        bootstrapContext = super.doomsDay.bootstrapContext;
        minecraftVersion = doomsDay2.clientState.minecraftVersion;
        if ((doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
            ? bootstrapContext
                .computeMappingRegistry()
                .methodMappingTable
                .buildMethodMappings_1_1()
                .mappedMethod19
                .matchesString(methodNode.string, methodNode.string2)
            : (minecraftVersion.matchesMinecraftVersion(
                    MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                ? bootstrapContext
                    .getMappingRegistry2()
                    .methodMappingTable
                    .createMethodMappings_1_1()
                    .mappedMethod18
                    .matchesString(methodNode.string, methodNode.string2)
                : (minecraftVersion.matchesMinecraftVersion(
                        MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                    ? bootstrapContext
                        .buildMethodMappings_1_1()
                        .mappedMethod13
                        .matchesString(methodNode.string, methodNode.string2)
                    : (minecraftVersion.matchesMinecraftVersion(
                            MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                        ? bootstrapContext
                            .getMethodMappings_1_8()
                            .mappedMethod35
                            .matchesString(methodNode.string, methodNode.string2)
                        : false))))) {
          HookCallEmitter hookCallEmitter17 = super.hookRegistry.hookCallEmitter17;
          InsnList insnList3 = new InsnList();
          if (hookCallEmitter17.isActive()) {
            int intValue3 = this.computeInt(methodNode, insnList3, hookCallEmitter17);
            LabelNode labelNode4 = new LabelNode();
            insnList3.setAbstractInsnNode(new JumpInsnNode(198, labelNode4));
            insnList3.setAbstractInsnNode(new VarInsnNode(25, intValue3));
            insnList3.setAbstractInsnNode(new VarInsnNode(25, 0));
            insnList3.setAbstractInsnNode(new VarInsnNode(25, 1));
            insnList3.setAbstractInsnNode(
                new MethodInsnNode(
                    185,
                    "java/util/function/BiFunction",
                    "apply",
                    "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"));
            insnList3.setAbstractInsnNode(new JumpInsnNode(199, labelNode4));
            insnList3.setAbstractInsnNode(new InsnNode(177));
            insnList3.setAbstractInsnNode(labelNode4);
          } else {
            insnList3.setAbstractInsnNode(new VarInsnNode(25, 0));
            insnList3.setAbstractInsnNode(new VarInsnNode(25, 1));
            insnList3.setHookCallEmitter(hookCallEmitter17);
            LabelNode labelNode5 = new LabelNode();
            insnList3.setAbstractInsnNode(new JumpInsnNode(199, labelNode5));
            insnList3.setAbstractInsnNode(new InsnNode(177));
            insnList3.setAbstractInsnNode(labelNode5);
          }

          methodNode.insnList.setInsnList(insnList3);
        } else {
          doomsDay2 = super.doomsDay;
          bootstrapContext = super.doomsDay.bootstrapContext;
          minecraftVersion = doomsDay2.clientState.minecraftVersion;
          if ((doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                  MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
              ? bootstrapContext
                  .computeMappingRegistry()
                  .methodMappingTable
                  .buildMethodMappings_1_1()
                  .mappedMethod18
                  .matchesString(methodNode.string, methodNode.string2)
              : (minecraftVersion.matchesMinecraftVersion(
                      MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                  ? bootstrapContext
                      .getMappingRegistry2()
                      .methodMappingTable
                      .createMethodMappings_1_1()
                      .mappedMethod17
                      .matchesString(methodNode.string, methodNode.string2)
                  : (minecraftVersion.matchesMinecraftVersion(
                          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                      ? bootstrapContext
                          .getMappingRegistry5()
                          .methodMappingTable
                          .getMethodMappings_1_13()
                          .mappedMethod12
                          .matchesString(methodNode.string, methodNode.string2)
                      : (minecraftVersion.matchesMinecraftVersion(
                              MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                          ? bootstrapContext
                              .getMappingRegistry17()
                              .methodMappingTable
                              .readMethodMappings_1_8()
                              .mappedMethod36
                              .matchesString(methodNode.string, methodNode.string2)
                          : false))))) {
            HookCallEmitter hookCallEmitter18 = super.hookRegistry.hookCallEmitter18;
            InsnList insnList4 = new InsnList();
            if (hookCallEmitter18.isActive()) {
              int intValue4 = this.computeInt(methodNode, insnList4, hookCallEmitter18);
              LabelNode labelNode6 = new LabelNode();
              insnList4.setAbstractInsnNode(new JumpInsnNode(198, labelNode6));
              insnList4.setAbstractInsnNode(new VarInsnNode(25, intValue4));
              insnList4.setAbstractInsnNode(new VarInsnNode(25, 1));
              insnList4.setAbstractInsnNode(
                  new FieldInsnNode(178, "java/lang/Boolean", "TRUE", "Ljava/lang/Boolean;"));
              insnList4.setAbstractInsnNode(
                  new MethodInsnNode(
                      185,
                      "java/util/function/BiFunction",
                      "apply",
                      "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"));
              insnList4.setAbstractInsnNode(new JumpInsnNode(199, labelNode6));
              insnList4.setAbstractInsnNode(new InsnNode(177));
              insnList4.setAbstractInsnNode(labelNode6);
            } else {
              insnList4.setAbstractInsnNode(new VarInsnNode(25, 1));
              insnList4.setAbstractInsnNode(
                  new FieldInsnNode(178, "java/lang/Boolean", "TRUE", "Ljava/lang/Boolean;"));
              insnList4.setHookCallEmitter(hookCallEmitter18);
              LabelNode labelNode7 = new LabelNode();
              insnList4.setAbstractInsnNode(new JumpInsnNode(199, labelNode7));
              insnList4.setAbstractInsnNode(new InsnNode(177));
              insnList4.setAbstractInsnNode(labelNode7);
            }

            methodNode.insnList.setInsnList(insnList4);
            HookCallEmitter hookCallEmitter19 = super.hookRegistry.hookCallEmitter19;

            AbstractInsnNode abstractInsnNode2;
            for (abstractInsnNode2 = methodNode.insnList.getAbstractInsnNode2();
                abstractInsnNode2 != null;
                abstractInsnNode2 = abstractInsnNode2.getAbstractInsnNode()) {
              if (abstractInsnNode2.getIndex() == 177) {
                if (hookCallEmitter19.isActive()) {
                  int intValue5 = this.computeInt(methodNode, insnList4, hookCallEmitter19);
                  LabelNode labelNode8 = new LabelNode();
                  insnList4.setAbstractInsnNode(new JumpInsnNode(198, labelNode8));
                  insnList4.setAbstractInsnNode(new VarInsnNode(25, intValue5));
                  insnList4.setAbstractInsnNode(new VarInsnNode(25, 1));
                  insnList4.setAbstractInsnNode(
                      new FieldInsnNode(178, "java/lang/Boolean", "TRUE", "Ljava/lang/Boolean;"));
                  insnList4.setAbstractInsnNode(
                      new MethodInsnNode(
                          185,
                          "java/util/function/BiFunction",
                          "apply",
                          "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"));
                  insnList4.setAbstractInsnNode(new InsnNode(87));
                  insnList4.setAbstractInsnNode(labelNode8);
                } else {
                  insnList4.setAbstractInsnNode(new VarInsnNode(25, 1));
                  insnList4.setAbstractInsnNode(
                      new FieldInsnNode(178, "java/lang/Boolean", "TRUE", "Ljava/lang/Boolean;"));
                  insnList4.setHookCallEmitter(hookCallEmitter19);
                }
                break;
              }
            }

            methodNode.insnList.updateAbstractInsnNode(abstractInsnNode2, insnList4);
          } else {
            doomsDay2 = super.doomsDay;
            bootstrapContext = super.doomsDay.bootstrapContext;
            if ((doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                    MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
                ? bootstrapContext
                    .computeMappingRegistry()
                    .methodMappingTable
                    .buildMethodMappings_1_1()
                    .mappedMethod17
                    .matchesString(methodNode.string, methodNode.string2)
                : false)) {
              HookCallEmitter hookCallEmitter182 = super.hookRegistry.hookCallEmitter18;
              InsnList insnList5 = new InsnList();
              if (hookCallEmitter182.isActive()) {
                int intValue6 = this.computeInt(methodNode, insnList5, hookCallEmitter182);
                LabelNode labelNode9 = new LabelNode();
                insnList5.setAbstractInsnNode(new JumpInsnNode(198, labelNode9));
                insnList5.setAbstractInsnNode(new VarInsnNode(25, intValue6));
                insnList5.setAbstractInsnNode(new VarInsnNode(25, 1));
                insnList5.setAbstractInsnNode(
                    new FieldInsnNode(178, "java/lang/Boolean", "FALSE", "Ljava/lang/Boolean;"));
                insnList5.setAbstractInsnNode(
                    new MethodInsnNode(
                        185,
                        "java/util/function/BiFunction",
                        "apply",
                        "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"));
                insnList5.setAbstractInsnNode(new JumpInsnNode(199, labelNode9));
                insnList5.setAbstractInsnNode(new InsnNode(177));
                insnList5.setAbstractInsnNode(labelNode9);
              } else {
                insnList5.setAbstractInsnNode(new VarInsnNode(25, 1));
                insnList5.setAbstractInsnNode(
                    new FieldInsnNode(178, "java/lang/Boolean", "FALSE", "Ljava/lang/Boolean;"));
                insnList5.setHookCallEmitter(hookCallEmitter182);
                LabelNode labelNode10 = new LabelNode();
                insnList5.setAbstractInsnNode(new JumpInsnNode(199, labelNode10));
                insnList5.setAbstractInsnNode(new InsnNode(177));
                insnList5.setAbstractInsnNode(labelNode10);
              }

              methodNode.insnList.setInsnList(insnList5);
              HookCallEmitter hookCallEmitter192 = super.hookRegistry.hookCallEmitter19;

              AbstractInsnNode abstractInsnNode3;
              for (abstractInsnNode3 = methodNode.insnList.getAbstractInsnNode2();
                  abstractInsnNode3 != null;
                  abstractInsnNode3 = abstractInsnNode3.getAbstractInsnNode()) {
                if (abstractInsnNode3.getIndex() == 177) {
                  if (hookCallEmitter192.isActive()) {
                    int intValue7 = this.computeInt(methodNode, insnList5, hookCallEmitter192);
                    LabelNode labelNode11 = new LabelNode();
                    insnList5.setAbstractInsnNode(new JumpInsnNode(198, labelNode11));
                    insnList5.setAbstractInsnNode(new VarInsnNode(25, intValue7));
                    insnList5.setAbstractInsnNode(new VarInsnNode(25, 1));
                    insnList5.setAbstractInsnNode(
                        new FieldInsnNode(
                            178, "java/lang/Boolean", "FALSE", "Ljava/lang/Boolean;"));
                    insnList5.setAbstractInsnNode(
                        new MethodInsnNode(
                            185,
                            "java/util/function/BiFunction",
                            "apply",
                            "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"));
                    insnList5.setAbstractInsnNode(new InsnNode(87));
                    insnList5.setAbstractInsnNode(labelNode11);
                  } else {
                    insnList5.setAbstractInsnNode(new VarInsnNode(25, 1));
                    insnList5.setAbstractInsnNode(
                        new FieldInsnNode(
                            178, "java/lang/Boolean", "FALSE", "Ljava/lang/Boolean;"));
                    insnList5.setHookCallEmitter(hookCallEmitter192);
                  }
                  break;
                }
              }

              methodNode.insnList.updateAbstractInsnNode(abstractInsnNode3, insnList5);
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
