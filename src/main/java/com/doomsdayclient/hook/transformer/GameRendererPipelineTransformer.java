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
import com.doomsdayclient.lib.asm.tree.IntInsnNode;
import com.doomsdayclient.lib.asm.tree.JumpInsnNode;
import com.doomsdayclient.lib.asm.tree.LabelNode;
import com.doomsdayclient.lib.asm.tree.LdcInsnNode;
import com.doomsdayclient.lib.asm.tree.MethodInsnNode;
import com.doomsdayclient.lib.asm.tree.MethodNode;
import com.doomsdayclient.lib.asm.tree.TypeInsnNode;
import com.doomsdayclient.lib.asm.tree.VarInsnNode;
import com.doomsdayclient.mapping.MappedClass;
import com.doomsdayclient.text.StringTable;

public class GameRendererPipelineTransformer extends ClassTransformer {
  public GameRendererPipelineTransformer(HookRegistry hookRegistry2, DoomsDay doomsDay2) {
    super(
        doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
            ? doomsDay2.bootstrapContext.getClassMappings_1_12().mappedClass3
            : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                    MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                ? doomsDay2.bootstrapContext.getClassMappings_1_13().mappedClass6
                : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                        MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                    ? doomsDay2.bootstrapContext.getClassMappings_1_16().mappedClass7
                    : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                            MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                        ? doomsDay2.bootstrapContext.getClassMappings_1_8_().mappedClass6
                        : null))),
        hookRegistry2,
        doomsDay2);
  }

  public GameRendererPipelineTransformer(
      MappedClass mappedClass2, HookRegistry hookRegistry2, DoomsDay doomsDay2) {
    super(mappedClass2, hookRegistry2, doomsDay2);
  }

  private static boolean matchesDoomsDay(DoomsDay doomsDay2, MethodNode methodNode) {
    BootstrapContext bootstrapContext = doomsDay2.bootstrapContext;
    MinecraftVersion minecraftVersion;
    if ((minecraftVersion = doomsDay2.clientState.minecraftVersion)
        .matchesMinecraftVersion(MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
      return bootstrapContext
          .getMethodMappings_1_13()
          .mappedMethod2
          .matchesString(methodNode.string, methodNode.string2);
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
      return bootstrapContext
          .getMethodMappings_1_12()
          .mappedMethod7
          .matchesString(methodNode.string, methodNode.string2);
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_14, MinecraftVersion.V1_14_4)) {
      return bootstrapContext
          .computeMethodMappings_1_1()
          .mappedMethod
          .matchesString(methodNode.string, methodNode.string2);
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_15, MinecraftVersion.V1_16_5)) {
      return bootstrapContext
          .buildMethodMappings_1_1()
          .mappedMethod8
          .matchesString(methodNode.string, methodNode.string2);
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_17, MinecraftVersion.V1_21_1)) {
      return bootstrapContext
          .getMethodMappings_1_2()
          .mappedMethod
          .matchesString(methodNode.string, methodNode.string2);
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_21_2, MinecraftVersion.V26_1_2)) {
      return bootstrapContext
          .getMethodMappings_26_()
          .mappedMethod
          .matchesString(methodNode.string, methodNode.string2);
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V26_2, MinecraftVersion.V26_2)) {
      return bootstrapContext
          .readMethodMappings_26_()
          .mappedMethod
          .matchesString(methodNode.string, methodNode.string2);
    } else {
      return ((minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V26_3, MinecraftVersion.V26_3))
          && (bootstrapContext
              .getMethodMappings_1_8()
              .mappedMethod74
              .matchesString(methodNode.string, methodNode.string2)));
    }
  }

  private static boolean supportsDoomsDay(DoomsDay doomsDay2, MethodInsnNode methodInsnNode) {
    BootstrapContext bootstrapContext = doomsDay2.bootstrapContext;
    MinecraftVersion minecraftVersion;
    if ((minecraftVersion = doomsDay2.clientState.minecraftVersion)
        .matchesMinecraftVersion(MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
      return bootstrapContext
          .getMethodMappings_1_13()
          .mappedMethod92
          .matchesString(methodInsnNode.string2, methodInsnNode.string3);
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
      return bootstrapContext
          .getMethodMappings_1_12()
          .mappedMethod84
          .matchesString(methodInsnNode.string2, methodInsnNode.string3);
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_14, MinecraftVersion.V1_14_4)) {
      return bootstrapContext
          .computeMethodMappings_1_1()
          .mappedMethod26
          .matchesString(methodInsnNode.string2, methodInsnNode.string3);
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
      return bootstrapContext
          .buildMethodMappings_1_1()
          .mappedMethod96
          .matchesString(methodInsnNode.string2, methodInsnNode.string3);
    } else {
      return ((minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_17, MinecraftVersion.V26_3))
          && (bootstrapContext
              .getMethodMappings_1_8()
              .mappedMethod66
              .matchesString(methodInsnNode.string2, methodInsnNode.string3)));
    }
  }

  @Override
  public byte[] getByteArray(byte[] bytes) {
    MinecraftVersion minecraftVersion = super.doomsDay.clientState.minecraftVersion;
    ClassReader classReader = new ClassReader(bytes);
    ClassNode classNode = new ClassNode();
    classReader.applyClassVisitor(classNode, 0);

    methods:
    for (int list12Index = 0; list12Index < classNode.list12.size(); list12Index++) {
      MethodNode methodNode = (MethodNode) classNode.list12.get(list12Index);
      DoomsDay doomsDay2 = super.doomsDay;
      BootstrapContext bootstrapContext = super.doomsDay.bootstrapContext;
      MinecraftVersion minecraftVersion2 = doomsDay2.clientState.minecraftVersion;
      if ((doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
          ? bootstrapContext
              .getMethodMappings_1_13()
              .mappedMethod71
              .matchesString(methodNode.string, methodNode.string2)
          : (minecraftVersion2.matchesMinecraftVersion(
                  MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
              ? bootstrapContext
                  .getMethodMappings_1_12()
                  .mappedMethod68
                  .matchesString(methodNode.string, methodNode.string2)
              : (minecraftVersion2.matchesMinecraftVersion(
                      MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                  ? bootstrapContext
                      .buildMethodMappings_1_1()
                      .mappedMethod60
                      .matchesString(methodNode.string, methodNode.string2)
                  : (minecraftVersion2.matchesMinecraftVersion(
                          MinecraftVersion.V1_17, MinecraftVersion.V1_21_1)
                      ? bootstrapContext
                          .getMethodMappings_1_2()
                          .mappedMethod9
                          .matchesString(methodNode.string, methodNode.string2)
                      : (minecraftVersion2.matchesMinecraftVersion(
                              MinecraftVersion.V1_21_2, MinecraftVersion.V1_21_3)
                          ? bootstrapContext
                              .readMethodMappings_1_2()
                              .mappedMethod7
                              .matchesString(methodNode.string, methodNode.string2)
                          : (minecraftVersion2.matchesMinecraftVersion(
                                  MinecraftVersion.V1_21_4, MinecraftVersion.V1_21_4)
                              ? bootstrapContext
                                  .buildMethodMappings_1_2()
                                  .mappedMethod7
                                  .matchesString(methodNode.string, methodNode.string2)
                              : (minecraftVersion2.matchesMinecraftVersion(
                                      MinecraftVersion.V1_21_5, MinecraftVersion.V1_21_5)
                                  ? bootstrapContext
                                      .createMethodMappings_1_2()
                                      .mappedMethod4
                                      .matchesString(methodNode.string, methodNode.string2)
                                  : (minecraftVersion2.matchesMinecraftVersion(
                                          MinecraftVersion.V1_21_6, MinecraftVersion.V1_21_8)
                                      ? bootstrapContext
                                          .computeMethodMappings_1_2()
                                          .mappedMethod4
                                          .matchesString(methodNode.string, methodNode.string2)
                                      : (minecraftVersion2.matchesMinecraftVersion(
                                              MinecraftVersion.V1_21_9, MinecraftVersion.V1_21_10)
                                          ? bootstrapContext
                                              .getMethodMappings_1_22()
                                              .mappedMethod3
                                              .matchesString(methodNode.string, methodNode.string2)
                                          : (minecraftVersion2.matchesMinecraftVersion(
                                                  MinecraftVersion.V1_21_11,
                                                  MinecraftVersion.V1_21_11)
                                              ? bootstrapContext
                                                  .buildMethodMappings_26_()
                                                  .mappedMethod4
                                                  .matchesString(
                                                      methodNode.string, methodNode.string2)
                                              : false))))))))))) {
        HookCallEmitter hookCallEmitter79 = super.hookRegistry.hookCallEmitter79;
        InsnList insnList = new InsnList();
        if (hookCallEmitter79.isActive()) {
          int intValue = this.createInt(methodNode, insnList, hookCallEmitter79);
          LabelNode labelNode = new LabelNode();
          insnList.setAbstractInsnNode(new JumpInsnNode(198, labelNode));
          insnList.setAbstractInsnNode(new VarInsnNode(25, intValue));
          insnList.setAbstractInsnNode(new MethodInsnNode(185, "java/lang/Runnable", "run", "()V"));
          insnList.setAbstractInsnNode(labelNode);
        } else {
          insnList.setAbstractInsnNode(this.getMethodInsnNode(hookCallEmitter79));
        }

        methodNode.insnList.setInsnList(insnList);

        for (int index = 0; index < methodNode.insnList.getIndex(); index++) {
          AbstractInsnNode abstractInsnNode;
          if ((abstractInsnNode = methodNode.insnList.getAbstractInsnNode(index)).getIndex()
              == 177) {
            insnList = new InsnList();
            HookCallEmitter hookCallEmitter80 = super.hookRegistry.hookCallEmitter80;
            if (super.hookRegistry.hookCallEmitter80.isActive()) {
              int intValue2 = this.createInt(methodNode, insnList, hookCallEmitter80);
              LabelNode labelNode2 = new LabelNode();
              insnList.setAbstractInsnNode(new JumpInsnNode(198, labelNode2));
              insnList.setAbstractInsnNode(new VarInsnNode(25, intValue2));
              insnList.setAbstractInsnNode(
                  new MethodInsnNode(185, "java/lang/Runnable", "run", "()V"));
              insnList.setAbstractInsnNode(labelNode2);
            } else {
              insnList.setAbstractInsnNode(this.getMethodInsnNode(hookCallEmitter80));
            }

            index += insnList.getIndex();
            methodNode.insnList.updateAbstractInsnNode(abstractInsnNode, insnList);
          }
        }
      } else {
        doomsDay2 = super.doomsDay;
        bootstrapContext = super.doomsDay.bootstrapContext;
        minecraftVersion2 = doomsDay2.clientState.minecraftVersion;
        if ((doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
            ? bootstrapContext
                .getMethodMappings_1_13()
                .mappedMethod15
                .matchesString(methodNode.string, methodNode.string2)
            : (minecraftVersion2.matchesMinecraftVersion(
                    MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                ? bootstrapContext
                    .getMethodMappings_1_12()
                    .mappedMethod15
                    .matchesString(methodNode.string, methodNode.string2)
                : (minecraftVersion2.matchesMinecraftVersion(
                        MinecraftVersion.V1_14, MinecraftVersion.V1_14_4)
                    ? bootstrapContext
                        .computeMethodMappings_1_1()
                        .mappedMethod3
                        .matchesString(methodNode.string, methodNode.string2)
                    : (minecraftVersion2.matchesMinecraftVersion(
                            MinecraftVersion.V1_15, MinecraftVersion.V1_16_5)
                        ? bootstrapContext
                            .buildMethodMappings_1_1()
                            .mappedMethod9
                            .matchesString(methodNode.string, methodNode.string2)
                        : (minecraftVersion2.matchesMinecraftVersion(
                                MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                            ? bootstrapContext
                                .getMethodMappings_1_8()
                                .mappedMethod3
                                .matchesString(methodNode.string, methodNode.string2)
                            : false)))))) {
          HookCallEmitter hookCallEmitter13 = super.hookRegistry.hookCallEmitter13;
          InsnList insnList2 = new InsnList();
          if (hookCallEmitter13.isActive()) {
            int intValue3 = this.findInt(methodNode, insnList2, hookCallEmitter13);
            LabelNode labelNode3 = new LabelNode();
            insnList2.setAbstractInsnNode(new JumpInsnNode(198, labelNode3));
            insnList2.setAbstractInsnNode(new VarInsnNode(25, intValue3));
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
            insnList2.setAbstractInsnNode(this.getMethodInsnNode(hookCallEmitter13));
            LabelNode labelNode4 = new LabelNode();
            insnList2.setAbstractInsnNode(new JumpInsnNode(153, labelNode4));
            insnList2.setAbstractInsnNode(new InsnNode(177));
            insnList2.setAbstractInsnNode(labelNode4);
          }

          methodNode.insnList.setInsnList(insnList2);
        } else {
          doomsDay2 = super.doomsDay;
          bootstrapContext = super.doomsDay.bootstrapContext;
          minecraftVersion2 = doomsDay2.clientState.minecraftVersion;
          if ((doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                  MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
              ? bootstrapContext
                  .getMethodMappings_1_12()
                  .mappedMethod26
                  .matchesString(methodNode.string, methodNode.string2)
              : (minecraftVersion2.matchesMinecraftVersion(
                      MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                  ? bootstrapContext
                      .buildMethodMappings_1_1()
                      .mappedMethod21
                      .matchesString(methodNode.string, methodNode.string2)
                  : (minecraftVersion2.matchesMinecraftVersion(
                          MinecraftVersion.V1_17, MinecraftVersion.V1_21_1)
                      ? bootstrapContext
                          .getMethodMappings_1_2()
                          .mappedMethod7
                          .matchesString(methodNode.string, methodNode.string2)
                      : (minecraftVersion2.matchesMinecraftVersion(
                              MinecraftVersion.V1_21_2, MinecraftVersion.V1_21_3)
                          ? bootstrapContext
                              .readMethodMappings_1_2()
                              .mappedMethod5
                              .matchesString(methodNode.string, methodNode.string2)
                          : (minecraftVersion2.matchesMinecraftVersion(
                                  MinecraftVersion.V1_21_4, MinecraftVersion.V1_21_4)
                              ? bootstrapContext
                                  .buildMethodMappings_1_2()
                                  .mappedMethod5
                                  .matchesString(methodNode.string, methodNode.string2)
                              : (minecraftVersion2.matchesMinecraftVersion(
                                      MinecraftVersion.V1_21_5, MinecraftVersion.V1_21_5)
                                  ? bootstrapContext
                                      .createMethodMappings_1_2()
                                      .mappedMethod2
                                      .matchesString(methodNode.string, methodNode.string2)
                                  : (minecraftVersion2.matchesMinecraftVersion(
                                          MinecraftVersion.V1_21_6, MinecraftVersion.V1_21_8)
                                      ? bootstrapContext
                                          .computeMethodMappings_1_2()
                                          .mappedMethod2
                                          .matchesString(methodNode.string, methodNode.string2)
                                      : (minecraftVersion2.matchesMinecraftVersion(
                                              MinecraftVersion.V1_21_9, MinecraftVersion.V1_21_10)
                                          ? bootstrapContext
                                              .getMethodMappings_1_22()
                                              .mappedMethod
                                              .matchesString(methodNode.string, methodNode.string2)
                                          : (minecraftVersion2.matchesMinecraftVersion(
                                                  MinecraftVersion.V1_21_11,
                                                  MinecraftVersion.V1_21_11)
                                              ? bootstrapContext
                                                  .buildMethodMappings_26_()
                                                  .mappedMethod2
                                                  .matchesString(
                                                      methodNode.string, methodNode.string2)
                                              : false)))))))))) {
            for (int index2 = 0; index2 < methodNode.insnList.getIndex(); index2++) {
              AbstractInsnNode abstractInsnNode2;
              if ((abstractInsnNode2 = methodNode.insnList.getAbstractInsnNode(index2)).getIndex()
                  == 175) {
                InsnList insnList3 = new InsnList();
                HookCallEmitter hookCallEmitter26 = super.hookRegistry.hookCallEmitter26;
                if (super.hookRegistry.hookCallEmitter26.isActive()) {
                  int offset = methodNode.offset;
                  insnList3.setAbstractInsnNode(new VarInsnNode(57, offset));
                  methodNode.offset += 2;
                  int intValue4 = this.findInt(methodNode, insnList3, hookCallEmitter26);
                  LabelNode labelNode5 = new LabelNode();
                  insnList3.setAbstractInsnNode(new JumpInsnNode(198, labelNode5));
                  insnList3.setAbstractInsnNode(new VarInsnNode(25, intValue4));
                  insnList3.setAbstractInsnNode(new InsnNode(5));
                  insnList3.setAbstractInsnNode(new TypeInsnNode(189, "java/lang/Object"));
                  insnList3.setAbstractInsnNode(new InsnNode(89));
                  insnList3.setAbstractInsnNode(new InsnNode(3));
                  insnList3.setAbstractInsnNode(new VarInsnNode(24, offset));
                  insnList3.setAbstractInsnNode(
                      new MethodInsnNode(
                          184, "java/lang/Double", "valueOf", "(D)Ljava/lang/Double;"));
                  insnList3.setAbstractInsnNode(new InsnNode(83));
                  insnList3.setAbstractInsnNode(new InsnNode(89));
                  insnList3.setAbstractInsnNode(new InsnNode(4));
                  if (minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_14)) {
                    insnList3.setAbstractInsnNode(new VarInsnNode(21, 3));
                  } else {
                    insnList3.setAbstractInsnNode(new VarInsnNode(21, 2));
                  }

                  insnList3.setAbstractInsnNode(
                      new MethodInsnNode(
                          184, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;"));
                  insnList3.setAbstractInsnNode(new InsnNode(83));
                  insnList3.setAbstractInsnNode(
                      new MethodInsnNode(
                          185,
                          "java/util/function/Function",
                          "apply",
                          "(Ljava/lang/Object;)Ljava/lang/Object;"));
                  insnList3.setAbstractInsnNode(new TypeInsnNode(192, "java/lang/Double"));
                  insnList3.setAbstractInsnNode(
                      new MethodInsnNode(182, "java/lang/Double", "doubleValue", "()D"));
                  insnList3.setAbstractInsnNode(new VarInsnNode(57, offset));
                  insnList3.setAbstractInsnNode(labelNode5);
                  insnList3.setAbstractInsnNode(new VarInsnNode(24, offset));
                } else {
                  insnList3.setAbstractInsnNode(new InsnNode(1));
                  if (minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_14)) {
                    insnList3.setAbstractInsnNode(new VarInsnNode(21, 3));
                  } else {
                    insnList3.setAbstractInsnNode(new VarInsnNode(21, 2));
                  }

                  insnList3.setAbstractInsnNode(this.getMethodInsnNode(hookCallEmitter26));
                }

                int index3 = insnList3.getIndex();
                methodNode.insnList.updateAbstractInsnNode(abstractInsnNode2, insnList3);
                index2 += index3;
              }

              if (abstractInsnNode2.getIndex() == 174) {
                HookCallEmitter hookCallEmitter25 = super.hookRegistry.hookCallEmitter25;
                InsnList insnList4 = new InsnList();
                int offset2 = methodNode.offset;
                insnList4.setAbstractInsnNode(new VarInsnNode(56, offset2));
                methodNode.offset += 2;
                int intValue5 = this.findInt(methodNode, insnList4, hookCallEmitter25);
                LabelNode labelNode6 = new LabelNode();
                insnList4.setAbstractInsnNode(new JumpInsnNode(198, labelNode6));
                insnList4.setAbstractInsnNode(new VarInsnNode(25, intValue5));
                insnList4.setAbstractInsnNode(new InsnNode(5));
                insnList4.setAbstractInsnNode(new TypeInsnNode(189, "java/lang/Object"));
                insnList4.setAbstractInsnNode(new InsnNode(89));
                insnList4.setAbstractInsnNode(new InsnNode(3));
                insnList4.setAbstractInsnNode(new VarInsnNode(23, offset2));
                insnList4.setAbstractInsnNode(
                    new MethodInsnNode(184, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;"));
                insnList4.setAbstractInsnNode(new InsnNode(83));
                insnList4.setAbstractInsnNode(new InsnNode(89));
                insnList4.setAbstractInsnNode(new InsnNode(4));
                if (minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_14)) {
                  insnList4.setAbstractInsnNode(new VarInsnNode(21, 3));
                } else {
                  insnList4.setAbstractInsnNode(new VarInsnNode(21, 2));
                }

                insnList4.setAbstractInsnNode(
                    new MethodInsnNode(
                        184, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;"));
                insnList4.setAbstractInsnNode(new InsnNode(83));
                insnList4.setAbstractInsnNode(
                    new MethodInsnNode(
                        185,
                        "java/util/function/Function",
                        "apply",
                        "(Ljava/lang/Object;)Ljava/lang/Object;"));
                insnList4.setAbstractInsnNode(new TypeInsnNode(192, "java/lang/Float"));
                insnList4.setAbstractInsnNode(
                    new MethodInsnNode(182, "java/lang/Float", "floatValue", "()F"));
                insnList4.setAbstractInsnNode(new VarInsnNode(56, offset2));
                insnList4.setAbstractInsnNode(labelNode6);
                insnList4.setAbstractInsnNode(new VarInsnNode(23, offset2));
                int index4 = insnList4.getIndex();
                methodNode.insnList.updateAbstractInsnNode(abstractInsnNode2, insnList4);
                index2 += index4;
              }
            }
          } else {
            doomsDay2 = super.doomsDay;
            bootstrapContext = super.doomsDay.bootstrapContext;
            if ((doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                    MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
                ? bootstrapContext
                    .getMethodMappings_1_13()
                    .mappedMethod26
                    .matchesString(methodNode.string, methodNode.string2)
                : false)) {
              HookCallEmitter hookCallEmitter252 = super.hookRegistry.hookCallEmitter25;

              for (int index5 = 0; index5 < methodNode.insnList.getIndex(); index5++) {
                AbstractInsnNode abstractInsnNode3;
                if ((abstractInsnNode3 = methodNode.insnList.getAbstractInsnNode(index5)).getIndex()
                    == 174) {
                  InsnList insnList5 = new InsnList();
                  if (hookCallEmitter252.isActive()) {
                    int offset3 = methodNode.offset;
                    insnList5.setAbstractInsnNode(new VarInsnNode(56, offset3));
                    methodNode.offset++;
                    int intValue6 = this.findInt(methodNode, insnList5, hookCallEmitter252);
                    LabelNode labelNode7 = new LabelNode();
                    insnList5.setAbstractInsnNode(new JumpInsnNode(198, labelNode7));
                    insnList5.setAbstractInsnNode(new VarInsnNode(25, intValue6));
                    insnList5.setAbstractInsnNode(new InsnNode(5));
                    insnList5.setAbstractInsnNode(new TypeInsnNode(189, "java/lang/Object"));
                    insnList5.setAbstractInsnNode(new InsnNode(89));
                    insnList5.setAbstractInsnNode(new InsnNode(3));
                    insnList5.setAbstractInsnNode(new VarInsnNode(23, offset3));
                    insnList5.setAbstractInsnNode(
                        new MethodInsnNode(
                            184, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;"));
                    insnList5.setAbstractInsnNode(new InsnNode(83));
                    insnList5.setAbstractInsnNode(new InsnNode(89));
                    insnList5.setAbstractInsnNode(new InsnNode(4));
                    insnList5.setAbstractInsnNode(new VarInsnNode(21, 2));
                    insnList5.setAbstractInsnNode(
                        new MethodInsnNode(
                            184, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;"));
                    insnList5.setAbstractInsnNode(new InsnNode(83));
                    insnList5.setAbstractInsnNode(
                        new MethodInsnNode(
                            185,
                            "java/util/function/Function",
                            "apply",
                            "(Ljava/lang/Object;)Ljava/lang/Object;"));
                    insnList5.setAbstractInsnNode(new TypeInsnNode(192, "java/lang/Float"));
                    insnList5.setAbstractInsnNode(
                        new MethodInsnNode(182, "java/lang/Float", "floatValue", "()F"));
                    insnList5.setAbstractInsnNode(new VarInsnNode(56, offset3));
                    insnList5.setAbstractInsnNode(labelNode7);
                    insnList5.setAbstractInsnNode(new VarInsnNode(23, offset3));
                  } else {
                    insnList5.setAbstractInsnNode(new InsnNode(1));
                    insnList5.setAbstractInsnNode(new VarInsnNode(21, 2));
                    insnList5.setAbstractInsnNode(this.getMethodInsnNode(hookCallEmitter252));
                  }

                  int index6 = insnList5.getIndex();
                  methodNode.insnList.updateAbstractInsnNode(abstractInsnNode3, insnList5);
                  index5 += index6;
                }
              }
            } else {
              doomsDay2 = super.doomsDay;
              bootstrapContext = super.doomsDay.bootstrapContext;
              if ((doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                      MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
                  ? bootstrapContext
                      .getMethodMappings_1_13()
                      .mappedMethod20
                      .matchesString(methodNode.string, methodNode.string2)
                  : false)) {
                HookCallEmitter hookCallEmitter20 = super.hookRegistry.hookCallEmitter20;
                if (super.hookRegistry.hookCallEmitter20.isActive()) {
                  InsnList insnList6 = new InsnList();
                  int intValue7 = this.createInt(methodNode, insnList6, hookCallEmitter20);
                  LabelNode labelNode8 = new LabelNode();
                  insnList6.setAbstractInsnNode(new JumpInsnNode(198, labelNode8));
                  insnList6.setAbstractInsnNode(new VarInsnNode(25, intValue7));
                  insnList6.setAbstractInsnNode(
                      new MethodInsnNode(185, "java/lang/Runnable", "run", "()V"));
                  insnList6.setAbstractInsnNode(labelNode8);
                  methodNode.insnList.setInsnList(insnList6);
                } else {
                  methodNode.insnList.setMethodInsnNode(this.getMethodInsnNode(hookCallEmitter20));
                }

                for (int index7 = 0; index7 < methodNode.insnList.getIndex(); index7++) {
                  AbstractInsnNode abstractInsnNode4;
                  if ((abstractInsnNode4 = methodNode.insnList.getAbstractInsnNode(index7))
                          .getIndex()
                      == 177) {
                    if (super.hookRegistry.hookCallEmitter21.isActive()) {
                      InsnList insnList7 = new InsnList();
                      int intValue8 =
                          this.createInt(
                              methodNode, insnList7, super.hookRegistry.hookCallEmitter21);
                      LabelNode labelNode9 = new LabelNode();
                      insnList7.setAbstractInsnNode(new JumpInsnNode(198, labelNode9));
                      insnList7.setAbstractInsnNode(new VarInsnNode(25, intValue8));
                      insnList7.setAbstractInsnNode(
                          new MethodInsnNode(185, "java/lang/Runnable", "run", "()V"));
                      insnList7.setAbstractInsnNode(labelNode9);
                      index7 += insnList7.getIndex();
                      methodNode.insnList.updateAbstractInsnNode(abstractInsnNode4, insnList7);
                    } else {
                      methodNode.insnList.writeAbstractInsnNode(
                          abstractInsnNode4,
                          this.getMethodInsnNode(super.hookRegistry.hookCallEmitter21));
                      index7++;
                    }
                  }
                }
              } else {
                doomsDay2 = super.doomsDay;
                bootstrapContext = super.doomsDay.bootstrapContext;
                minecraftVersion2 = doomsDay2.clientState.minecraftVersion;
                if (!(doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                        MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
                    ? bootstrapContext
                        .getMethodMappings_1_13()
                        .mappedMethod28
                        .supportsString(methodNode.string, methodNode.string2)
                    : (minecraftVersion2.matchesMinecraftVersion(
                            MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                        ? bootstrapContext
                            .getMethodMappings_1_12()
                            .mappedMethod27
                            .supportsString(methodNode.string, methodNode.string2)
                        : (minecraftVersion2.matchesMinecraftVersion(
                                MinecraftVersion.V1_14, MinecraftVersion.V1_14_4)
                            ? bootstrapContext
                                .computeMethodMappings_1_1()
                                .mappedMethod5
                                .supportsString(methodNode.string, methodNode.string2)
                            : (minecraftVersion2.matchesMinecraftVersion(
                                    MinecraftVersion.V1_15, MinecraftVersion.V1_16_5)
                                ? bootstrapContext
                                    .buildMethodMappings_1_1()
                                    .mappedMethod22
                                    .supportsString(methodNode.string, methodNode.string2)
                                : (minecraftVersion2.matchesMinecraftVersion(
                                        MinecraftVersion.V1_17, MinecraftVersion.V26_2)
                                    ? bootstrapContext
                                        .getMethodMappings_1_8()
                                        .mappedMethod4
                                        .supportsString(methodNode.string, methodNode.string2)
                                    : (minecraftVersion2.matchesMinecraftVersion(
                                            MinecraftVersion.V26_3, MinecraftVersion.V26_3)
                                        ? bootstrapContext
                                            .getMethodMappings_1_8()
                                            .mappedMethod75
                                            .supportsString(methodNode.string, methodNode.string2)
                                        : false))))))) {
                  if (!matchesDoomsDay(super.doomsDay, methodNode)) {
                    doomsDay2 = super.doomsDay;
                    bootstrapContext = super.doomsDay.bootstrapContext;
                    if (!(doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                            MinecraftVersion.V26_1, MinecraftVersion.V26_1_2)
                        ? bootstrapContext
                            .getMethodMappings_26_()
                            .mappedMethod3
                            .matchesString(methodNode.string, methodNode.string2)
                        : false)) {
                      doomsDay2 = super.doomsDay;
                      bootstrapContext = super.doomsDay.bootstrapContext;
                      minecraftVersion2 = doomsDay2.clientState.minecraftVersion;
                      if (!(doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                              MinecraftVersion.V26_1, MinecraftVersion.V26_1_2)
                          ? bootstrapContext
                              .getMethodMappings_26_()
                              .mappedMethod2
                              .matchesString(methodNode.string, methodNode.string2)
                          : (minecraftVersion2.matchesMinecraftVersion(
                                  MinecraftVersion.V26_2, MinecraftVersion.V26_3)
                              ? bootstrapContext
                                  .getMethodMappings_1_8()
                                  .mappedMethod
                                  .matchesString(methodNode.string, methodNode.string2)
                              : false))) {
                        continue;
                      }

                      AbstractInsnNode abstractInsnNode22 =
                          methodNode.insnList.getAbstractInsnNode();

                      for (LdcInsnNode index8 = null;
                          abstractInsnNode22 != null;
                          abstractInsnNode22 = abstractInsnNode22.getAbstractInsnNode2()) {
                        if (abstractInsnNode22 instanceof MethodInsnNode && index8 != null) {
                          MethodInsnNode methodInsnNode = (MethodInsnNode) abstractInsnNode22;
                          if (supportsDoomsDay(super.doomsDay, methodInsnNode)) {
                            HookCallEmitter hookCallEmitter117 =
                                super.hookRegistry.hookCallEmitter117;
                            InsnList insnList8 = new InsnList();
                            int intValue9 = this.findInt(methodNode, insnList8, hookCallEmitter117);
                            LabelNode labelNode10 = new LabelNode();
                            insnList8.setAbstractInsnNode(new JumpInsnNode(198, labelNode10));
                            insnList8.setAbstractInsnNode(new VarInsnNode(25, intValue9));
                            insnList8.setAbstractInsnNode(new InsnNode(1));
                            insnList8.setAbstractInsnNode(
                                new MethodInsnNode(
                                    185,
                                    "java/util/function/Function",
                                    "apply",
                                    "(Ljava/lang/Object;)Ljava/lang/Object;"));
                            insnList8.setAbstractInsnNode(new InsnNode(87));
                            insnList8.setAbstractInsnNode(labelNode10);
                            methodNode.insnList.applyAbstractInsnNode(methodInsnNode, insnList8);
                            continue methods;
                          }
                        }

                        if (abstractInsnNode22 instanceof LdcInsnNode) {
                          LdcInsnNode ldcInsnNode = (LdcInsnNode) abstractInsnNode22;
                          if (StringTable.STR_CAMERA.checkString(ldcInsnNode.object.toString())) {
                            index8 = ldcInsnNode;
                          }
                        }
                      }
                      continue;
                    }
                  }

                  this.setMethodNode(methodNode);
                  if (matchesDoomsDay(super.doomsDay, methodNode)) {
                    HookCallEmitter hookCallEmitter100 = super.hookRegistry.hookCallEmitter100;

                    for (AbstractInsnNode index9 = methodNode.insnList.getAbstractInsnNode2();
                        index9 != null;
                        index9 = index9.getAbstractInsnNode()) {
                      if (index9.getIndex() == 177) {
                        InsnList insnList9 = new InsnList();
                        if (hookCallEmitter100.isActive()) {
                          int offset4 = methodNode.offset;
                          insnList9.setAbstractInsnNode(
                              new MethodInsnNode(
                                  184,
                                  "java/lang/System",
                                  "getProperties",
                                  "()Ljava/util/Properties;"));
                          if (hookCallEmitter100.size == 1) {
                            insnList9.setAbstractInsnNode(
                                new IntInsnNode(17, hookCallEmitter100.index));
                            insnList9.setAbstractInsnNode(
                                new MethodInsnNode(
                                    184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;"));
                          } else {
                            insnList9.setAbstractInsnNode(
                                new LdcInsnNode(hookCallEmitter100.string7));
                          }

                          insnList9.setAbstractInsnNode(
                              new MethodInsnNode(
                                  182,
                                  "java/util/Properties",
                                  "get",
                                  "(Ljava/lang/Object;)Ljava/lang/Object;"));
                          insnList9.setAbstractInsnNode(
                              new TypeInsnNode(192, "java/util/function/Consumer"));
                          insnList9.setAbstractInsnNode(new VarInsnNode(58, offset4));
                          insnList9.setAbstractInsnNode(new VarInsnNode(25, offset4));
                          methodNode.offset++;
                          hookCallEmitter100.update();
                          LabelNode labelNode11 = new LabelNode();
                          insnList9.setAbstractInsnNode(new JumpInsnNode(198, labelNode11));
                          insnList9.setAbstractInsnNode(new VarInsnNode(25, offset4));
                          insnList9.setAbstractInsnNode(new InsnNode(1));
                          insnList9.setAbstractInsnNode(
                              new MethodInsnNode(
                                  185,
                                  "java/util/function/Consumer",
                                  "accept",
                                  "(Ljava/lang/Object;)V",
                                  true));
                          insnList9.setAbstractInsnNode(labelNode11);
                        } else {
                          insnList9.applyHookCallEmitter(hookCallEmitter100);
                          insnList9.setAbstractInsnNode(new InsnNode(1));
                          insnList9.applyHookCallEmitter(hookCallEmitter100);
                          insnList9.setHookCallEmitter(hookCallEmitter100);
                        }

                        methodNode.insnList.updateAbstractInsnNode(index9, insnList9);
                        break;
                      }
                    }
                  }
                } else {
                  MethodNode methodNode2 = methodNode;
                  GameRendererPipelineTransformer gameRendererPipelineTransformer = this;
                  HookCallEmitter hookCallEmitter27 = super.hookRegistry.hookCallEmitter27;
                  super.hookRegistry.hookCallEmitter27.enabled = false;

                  for (int index10 = 0; index10 < methodNode2.insnList.getIndex(); index10++) {
                    AbstractInsnNode abstractInsnNode5;
                    if ((abstractInsnNode5 = methodNode2.insnList.getAbstractInsnNode(index10))
                        instanceof LdcInsnNode) {
                      Object object = ((LdcInsnNode) abstractInsnNode5).object;
                      if ("hand".equals(object)) {
                        AbstractInsnNode abstractInsnNode23 = abstractInsnNode5;

                        while (!(abstractInsnNode23 instanceof MethodInsnNode)) {
                          abstractInsnNode23 = abstractInsnNode23.getAbstractInsnNode2();
                        }

                        if (abstractInsnNode23 != null && !hookCallEmitter27.enabled) {
                          InsnList insnList10 = new InsnList();
                          if (hookCallEmitter27.isActive()) {
                            int intValue10 =
                                gameRendererPipelineTransformer.findInt(
                                    methodNode2, insnList10, hookCallEmitter27);
                            LabelNode labelNode12 = new LabelNode();
                            insnList10.setAbstractInsnNode(new JumpInsnNode(198, labelNode12));
                            insnList10.setAbstractInsnNode(new VarInsnNode(25, intValue10));
                            insnList10.setAbstractInsnNode(new InsnNode(1));
                            insnList10.setAbstractInsnNode(
                                new MethodInsnNode(
                                    185,
                                    "java/util/function/Function",
                                    "apply",
                                    "(Ljava/lang/Object;)Ljava/lang/Object;"));
                            insnList10.setAbstractInsnNode(new InsnNode(87));
                            insnList10.setAbstractInsnNode(labelNode12);
                          } else {
                            insnList10.setAbstractInsnNode(new InsnNode(1));
                            insnList10.setHookCallEmitter(hookCallEmitter27);
                          }

                          methodNode2.insnList.applyAbstractInsnNode(
                              abstractInsnNode23, insnList10);
                        }
                      }
                    }
                  }
                }
              }
            }
          }
        }
      }
    }

    ClassWriter classWriter = new ClassWriter(classReader, 2);
    classNode.setClassWriter(classWriter);
    return classWriter.getByteArray();
  }

  private boolean matchesObject(Object value) {
    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_21_10, MinecraftVersion.V1_21_11)) {
      return StringTable.STR_GUIEXTRACTION.checkString(value.toString());
    } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V26_1, MinecraftVersion.V26_1_2)) {
      return StringTable.STR_INGAMEGUI.checkString(value.toString());
    } else {
      return MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V26_2, MinecraftVersion.V26_3)
          ? StringTable.STR_HUD2.checkString(value.toString())
          : "gui".equals(value);
    }
  }

  public final void setMethodNode(MethodNode methodNode) {
    if (!MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_13)) {
      AbstractInsnNode abstractInsnNode2 = methodNode.insnList.getAbstractInsnNode();

      for (LdcInsnNode index = null;
          abstractInsnNode2 != null;
          abstractInsnNode2 = abstractInsnNode2.getAbstractInsnNode2()) {
        if (abstractInsnNode2 instanceof MethodInsnNode && index != null) {
          MethodInsnNode methodInsnNode = (MethodInsnNode) abstractInsnNode2;
          if (supportsDoomsDay(super.doomsDay, methodInsnNode)) {
            HookCallEmitter hookCallEmitter114 = super.hookRegistry.hookCallEmitter114;
            InsnList insnList = new InsnList();
            int intValue = this.findInt(methodNode, insnList, hookCallEmitter114);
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
            insnList.setAbstractInsnNode(new InsnNode(87));
            insnList.setAbstractInsnNode(labelNode);
            methodNode.insnList.applyAbstractInsnNode(methodInsnNode, insnList);
            break;
          }
        }

        if (abstractInsnNode2 instanceof LdcInsnNode) {
          LdcInsnNode ldcInsnNode = (LdcInsnNode) abstractInsnNode2;
          if (StringTable.STR_MOUSE2.checkString(ldcInsnNode.object.toString())) {
            index = ldcInsnNode;
          }
        }
      }
    }

    HookCallEmitter hookCallEmitter99 = super.hookRegistry.hookCallEmitter99;
    HookCallEmitter hookCallEmitter7 = super.hookRegistry.hookCallEmitter7;
    hookCallEmitter99.enabled = false;
    hookCallEmitter7.enabled = false;
    byte byteValue = 0;

    for (int index2 = 0; index2 < methodNode.insnList.getIndex(); index2++) {
      AbstractInsnNode abstractInsnNode;
      if (!((abstractInsnNode = methodNode.insnList.getAbstractInsnNode(index2))
          instanceof LdcInsnNode)) {
        if (abstractInsnNode instanceof MethodInsnNode
            && supportsDoomsDay(super.doomsDay, (MethodInsnNode) abstractInsnNode)
            && byteValue != 0
            && !hookCallEmitter7.enabled) {
          InsnList insnList2 = new InsnList();
          if (hookCallEmitter7.isActive()) {
            int intValue2 = this.findInt(methodNode, insnList2, hookCallEmitter7);
            LabelNode labelNode2 = new LabelNode();
            insnList2.setAbstractInsnNode(new JumpInsnNode(198, labelNode2));
            insnList2.setAbstractInsnNode(new VarInsnNode(25, intValue2));
            insnList2.setAbstractInsnNode(new InsnNode(1));
            insnList2.setAbstractInsnNode(
                new MethodInsnNode(
                    185,
                    "java/util/function/Function",
                    "apply",
                    "(Ljava/lang/Object;)Ljava/lang/Object;"));
            insnList2.setAbstractInsnNode(new InsnNode(87));
            insnList2.setAbstractInsnNode(labelNode2);
          } else {
            insnList2.setAbstractInsnNode(new InsnNode(1));
            insnList2.setHookCallEmitter(hookCallEmitter7);
          }

          methodNode.insnList.applyAbstractInsnNode(abstractInsnNode, insnList2);
        }
      } else {
        Object labelNode3 = ((LdcInsnNode) abstractInsnNode).object;
        if (this.matchesObject(labelNode3)) {
          byteValue = 1;
          AbstractInsnNode abstractInsnNode22 = abstractInsnNode;

          while (!(abstractInsnNode22 instanceof MethodInsnNode)) {
            abstractInsnNode22 = abstractInsnNode22.getAbstractInsnNode2();
          }

          if (abstractInsnNode22 != null && !hookCallEmitter99.enabled) {
            InsnList insnList3 = new InsnList();
            if (hookCallEmitter99.isActive()) {
              int intValue3 = this.findInt(methodNode, insnList3, hookCallEmitter99);
              labelNode3 = new LabelNode();
              insnList3.setAbstractInsnNode(new JumpInsnNode(198, (LabelNode) labelNode3));
              insnList3.setAbstractInsnNode(new VarInsnNode(25, intValue3));
              insnList3.setAbstractInsnNode(new InsnNode(1));
              insnList3.setAbstractInsnNode(
                  new MethodInsnNode(
                      185,
                      "java/util/function/Function",
                      "apply",
                      "(Ljava/lang/Object;)Ljava/lang/Object;"));
              insnList3.setAbstractInsnNode(new InsnNode(87));
              insnList3.setAbstractInsnNode((AbstractInsnNode) labelNode3);
            } else {
              insnList3.setAbstractInsnNode(new InsnNode(1));
              insnList3.setHookCallEmitter(hookCallEmitter99);
            }

            methodNode.insnList.applyAbstractInsnNode(abstractInsnNode22, insnList3);
          }
        }
      }
    }
  }
}
