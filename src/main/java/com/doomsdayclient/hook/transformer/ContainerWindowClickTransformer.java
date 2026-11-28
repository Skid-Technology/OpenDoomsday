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
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public final class ContainerWindowClickTransformer extends ClassTransformer {
  public ContainerWindowClickTransformer(HookRegistry hookRegistry2, DoomsDay doomsDay2) {
    super(
        doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
            ? doomsDay2.bootstrapContext.getClassMappings_1_12().mappedClass14
            : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                    MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                ? doomsDay2.bootstrapContext.getClassMappings_1_13().mappedClass18
                : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                        MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                    ? doomsDay2.bootstrapContext.getClassMappings_1_16().mappedClass16
                    : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                            MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                        ? doomsDay2.bootstrapContext.getClassMappings_1_8_().mappedClass36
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
      ProtectedString text = new ProtectedString(methodNode.string);
      DoomsDay doomsDay2 = super.doomsDay;
      BootstrapContext bootstrapContext = super.doomsDay.bootstrapContext;
      MinecraftVersion minecraftVersion;
      if (!((minecraftVersion = doomsDay2.clientState.minecraftVersion)
              .matchesMinecraftVersion(MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
          ? bootstrapContext
              .getMethodMappings_1_13()
              .mappedMethod52
              .matchesString(methodNode.string, methodNode.string2)
          : (minecraftVersion.matchesMinecraftVersion(
                  MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
              ? bootstrapContext
                  .getMethodMappings_1_12()
                  .mappedMethod50
                  .matchesString(methodNode.string, methodNode.string2)
              : (minecraftVersion.matchesMinecraftVersion(
                      MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                  ? bootstrapContext
                      .buildMethodMappings_1_1()
                      .mappedMethod44
                      .matchesString(methodNode.string, methodNode.string2)
                  : (minecraftVersion.matchesMinecraftVersion(
                          MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                      ? bootstrapContext
                          .getMethodMappings_1_8()
                          .mappedMethod38
                          .matchesString(methodNode.string, methodNode.string2)
                      : false))))) {
        doomsDay2 = super.doomsDay;
        bootstrapContext = super.doomsDay.bootstrapContext;
        MinecraftVersion minecraftVersion2;
        if (((minecraftVersion2 = doomsDay2.clientState.minecraftVersion)
                .matchesMinecraftVersion(MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
            ? bootstrapContext
                .getMethodMappings_1_13()
                .mappedMethod37
                .matchesString(methodNode.string, methodNode.string2)
            : (minecraftVersion2.matchesMinecraftVersion(
                    MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                ? bootstrapContext
                    .getMethodMappings_1_12()
                    .mappedMethod36
                    .matchesString(methodNode.string, methodNode.string2)
                : (minecraftVersion2.matchesMinecraftVersion(
                        MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                    ? bootstrapContext
                        .buildMethodMappings_1_1()
                        .mappedMethod29
                        .matchesString(methodNode.string, methodNode.string2)
                    : (minecraftVersion2.matchesMinecraftVersion(
                            MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                        ? bootstrapContext
                            .getMethodMappings_1_8()
                            .mappedMethod37
                            .matchesString(methodNode.string, methodNode.string2)
                        : false))))) {
          HookCallEmitter hookCallEmitter39 = super.hookRegistry.hookCallEmitter39;
          InsnList insnList = new InsnList();
          if (hookCallEmitter39.isActive()) {
            int intValue = this.findInt(methodNode, insnList, hookCallEmitter39);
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
            insnList.setAbstractInsnNode(this.getMethodInsnNode(hookCallEmitter39));
            LabelNode labelNode2 = new LabelNode();
            insnList.setAbstractInsnNode(new JumpInsnNode(153, labelNode2));
            insnList.setAbstractInsnNode(new InsnNode(177));
            insnList.setAbstractInsnNode(labelNode2);
          }

          methodNode.insnList.setInsnList(insnList);
        } else {
          doomsDay2 = super.doomsDay;
          bootstrapContext = super.doomsDay.bootstrapContext;
          MinecraftVersion minecraftVersion3;
          if (!((minecraftVersion3 = doomsDay2.clientState.minecraftVersion)
                  .matchesMinecraftVersion(MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
              ? bootstrapContext
                  .getMethodMappings_1_13()
                  .mappedMethod97
                  .matchesString(methodNode.string, methodNode.string2)
              : (minecraftVersion3.matchesMinecraftVersion(
                      MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                  ? bootstrapContext
                      .getMethodMappings_1_12()
                      .mappedMethod91
                      .matchesString(methodNode.string, methodNode.string2)
                  : (minecraftVersion3.matchesMinecraftVersion(
                          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                      ? bootstrapContext
                          .buildMethodMappings_1_1()
                          .mappedMethod105
                          .matchesString(methodNode.string, methodNode.string2)
                      : (minecraftVersion3.matchesMinecraftVersion(
                              MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                          ? bootstrapContext
                              .getMethodMappings_1_8()
                              .mappedMethod81
                              .matchesString(methodNode.string, methodNode.string2)
                          : false))))) {
            doomsDay2 = super.doomsDay;
            bootstrapContext = super.doomsDay.bootstrapContext;
            MinecraftVersion minecraftVersion4;
            if (((minecraftVersion4 = doomsDay2.clientState.minecraftVersion)
                    .matchesMinecraftVersion(MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
                ? bootstrapContext
                    .getMethodMappings_1_13()
                    .mappedMethod100
                    .matchesString(methodNode.string, methodNode.string2)
                : (minecraftVersion4.matchesMinecraftVersion(
                        MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                    ? bootstrapContext
                        .getMethodMappings_1_12()
                        .mappedMethod94
                        .matchesString(methodNode.string, methodNode.string2)
                    : (minecraftVersion4.matchesMinecraftVersion(
                            MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                        ? bootstrapContext
                            .buildMethodMappings_1_1()
                            .mappedMethod108
                            .matchesString(methodNode.string, methodNode.string2)
                        : (minecraftVersion4.matchesMinecraftVersion(
                                MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                            ? bootstrapContext
                                .getMethodMappings_1_8()
                                .mappedMethod84
                                .matchesString(methodNode.string, methodNode.string2)
                            : false))))) {
              HookCallEmitter hookCallEmitter109 = super.hookRegistry.hookCallEmitter109;

              for (AbstractInsnNode index = methodNode.insnList.getAbstractInsnNode2();
                  index != null;
                  index = index.getAbstractInsnNode()) {
                if (index.getIndex() == 177) {
                  InsnList insnList2 = new InsnList();
                  if (hookCallEmitter109.isActive()) {
                    int intValue2 = this.findInt(methodNode, insnList2, hookCallEmitter109);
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
                    insnList2.setAbstractInsnNode(new InsnNode(87));
                    insnList2.setAbstractInsnNode(labelNode3);
                  } else {
                    insnList2.setAbstractInsnNode(this.getMethodInsnNode(hookCallEmitter109));
                  }

                  methodNode.insnList.updateAbstractInsnNode(index, insnList2);
                  break;
                }
              }
            } else if (text.isValidProtectedString(StringTable.STR_HANDLEWINDOWCLICK1_16_5)) {
              HookCallEmitter hookCallEmitter17 = super.hookRegistry.hookCallEmitter17;
              InsnList insnList3 = new InsnList();
              int intValue3 = this.computeInt(methodNode, insnList3, hookCallEmitter17);
              LabelNode labelNode4 = new LabelNode();
              insnList3.setAbstractInsnNode(new JumpInsnNode(198, labelNode4));
              insnList3.setAbstractInsnNode(new VarInsnNode(25, intValue3));
              insnList3.setAbstractInsnNode(new InsnNode(1));
              insnList3.setAbstractInsnNode(new VarInsnNode(25, 2));
              insnList3.setAbstractInsnNode(
                  new MethodInsnNode(
                      185,
                      "java/util/function/BiFunction",
                      "apply",
                      "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"));
              insnList3.setAbstractInsnNode(new JumpInsnNode(199, labelNode4));
              insnList3.setAbstractInsnNode(new InsnNode(3));
              insnList3.setAbstractInsnNode(new InsnNode(172));
              insnList3.setAbstractInsnNode(labelNode4);
              methodNode.insnList.setInsnList(insnList3);
            } else if (text.isValidProtectedString(StringTable.STR_CLICKSLOT1_16_5)
                || text.isValidProtectedString(StringTable.STR_CLICKSLOT1_21_4)) {
              HookCallEmitter hookCallEmitter172 = super.hookRegistry.hookCallEmitter17;
              InsnList insnList4 = new InsnList();
              int intValue4 = this.computeInt(methodNode, insnList4, hookCallEmitter172);
              LabelNode labelNode5 = new LabelNode();
              insnList4.setAbstractInsnNode(new JumpInsnNode(198, labelNode5));
              insnList4.setAbstractInsnNode(new VarInsnNode(25, intValue4));
              insnList4.setAbstractInsnNode(new InsnNode(1));
              insnList4.setAbstractInsnNode(new VarInsnNode(25, 1));
              insnList4.setAbstractInsnNode(
                  new MethodInsnNode(
                      185,
                      "java/util/function/BiFunction",
                      "apply",
                      "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"));
              insnList4.setAbstractInsnNode(new JumpInsnNode(199, labelNode5));
              insnList4.setAbstractInsnNode(new InsnNode(177));
              insnList4.setAbstractInsnNode(labelNode5);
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
