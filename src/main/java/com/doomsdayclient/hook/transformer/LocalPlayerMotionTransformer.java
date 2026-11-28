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

public final class LocalPlayerMotionTransformer extends ClassTransformer {
  public LocalPlayerMotionTransformer(HookRegistry hookRegistry2, DoomsDay doomsDay2) {
    super(
        doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
            ? doomsDay2
                .bootstrapContext
                .computeMappingRegistry()
                .classMappingTable
                .getClassMappings_1_12()
                .mappedClass4
            : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                    MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                ? doomsDay2
                    .bootstrapContext
                    .getMappingRegistry2()
                    .classMappingTable
                    .getClassMappings_1_13()
                    .mappedClass3
                : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                        MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                    ? doomsDay2
                        .bootstrapContext
                        .getMappingRegistry5()
                        .classMappingTable
                        .getClassMappings_1_16()
                        .mappedClass2
                    : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                            MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                        ? doomsDay2
                            .bootstrapContext
                            .getMappingRegistry17()
                            .classMappingTable
                            .readClassMappings_1_8_()
                            .mappedClass2
                        : null))),
        hookRegistry2,
        doomsDay2);
  }

  private void setMethodNode(MethodNode methodNode) {
    for (AbstractInsnNode index = methodNode.insnList.getAbstractInsnNode();
        index != null;
        index = index.getAbstractInsnNode2()) {
      if (index.getIndex() == 177) {
        InsnList insnList = new InsnList();
        HookCallEmitter hookCallEmitter2 = super.hookRegistry.hookCallEmitter2;
        if (super.hookRegistry.hookCallEmitter2.isActive()) {
          int intValue = this.findInt(methodNode, insnList, hookCallEmitter2);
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
        } else {
          insnList.setHookCallEmitter(hookCallEmitter2);
        }

        methodNode.insnList.updateAbstractInsnNode(index, insnList);
      }
    }
  }

  public static String getString(DoomsDay doomsDay2) {
    BootstrapContext bootstrapContext = doomsDay2.bootstrapContext;
    MinecraftVersion minecraftVersion;
    if ((minecraftVersion = doomsDay2.clientState.minecraftVersion)
        .matchesMinecraftVersion(MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
      return bootstrapContext.getFieldMappings_1_12().mappedField34.fieldMappingResolver.string;
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
      return bootstrapContext.getFieldMappings_1_13().mappedField31.fieldMappingResolver.string;
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
      return bootstrapContext.getFieldMappings_1_16().mappedField2.fieldMappingResolver.string;
    } else {
      return minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_17, MinecraftVersion.V26_3)
          ? bootstrapContext.getFieldMappings_1_8_().mappedField36.fieldMappingResolver.string
          : null;
    }
  }

  public static String findString(DoomsDay doomsDay2) {
    BootstrapContext bootstrapContext = doomsDay2.bootstrapContext;
    MinecraftVersion minecraftVersion;
    if ((minecraftVersion = doomsDay2.clientState.minecraftVersion)
        .matchesMinecraftVersion(MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
      return bootstrapContext.getFieldMappings_1_12().mappedField35.fieldMappingResolver.string;
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
      return bootstrapContext.getFieldMappings_1_13().mappedField32.fieldMappingResolver.string;
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
      return bootstrapContext.getFieldMappings_1_16().mappedField3.fieldMappingResolver.string;
    } else {
      return minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_17, MinecraftVersion.V26_3)
          ? bootstrapContext.getFieldMappings_1_8_().mappedField37.fieldMappingResolver.string
          : null;
    }
  }

  public static String fromDoomsDay(DoomsDay doomsDay2) {
    BootstrapContext bootstrapContext = doomsDay2.bootstrapContext;
    MinecraftVersion minecraftVersion;
    if ((minecraftVersion = doomsDay2.clientState.minecraftVersion)
        .matchesMinecraftVersion(MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
      return bootstrapContext.getFieldMappings_1_12().mappedField35.fieldMappingResolver.string2;
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
      return bootstrapContext.getFieldMappings_1_13().mappedField32.fieldMappingResolver.string2;
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
      return bootstrapContext.getFieldMappings_1_16().mappedField3.fieldMappingResolver.string2;
    } else {
      return minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_17, MinecraftVersion.V26_3)
          ? bootstrapContext.getFieldMappings_1_8_().mappedField37.fieldMappingResolver.string2
          : null;
    }
  }

  public static String parseString(DoomsDay doomsDay2) {
    BootstrapContext bootstrapContext = doomsDay2.bootstrapContext;
    MinecraftVersion minecraftVersion;
    if ((minecraftVersion = doomsDay2.clientState.minecraftVersion)
        .matchesMinecraftVersion(MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
      return bootstrapContext.getFieldMappings_1_12().mappedField36.fieldMappingResolver.string;
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
      return bootstrapContext.getFieldMappings_1_13().mappedField33.fieldMappingResolver.string;
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
      return bootstrapContext.getFieldMappings_1_16().mappedField4.fieldMappingResolver.string;
    } else {
      return minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_17, MinecraftVersion.V26_3)
          ? bootstrapContext.getFieldMappings_1_8_().mappedField38.fieldMappingResolver.string
          : null;
    }
  }

  public static String createString(DoomsDay doomsDay2) {
    BootstrapContext bootstrapContext = doomsDay2.bootstrapContext;
    MinecraftVersion minecraftVersion;
    if ((minecraftVersion = doomsDay2.clientState.minecraftVersion)
        .matchesMinecraftVersion(MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
      return bootstrapContext.getFieldMappings_1_12().mappedField36.fieldMappingResolver.string2;
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
      return bootstrapContext.getFieldMappings_1_13().mappedField33.fieldMappingResolver.string2;
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
      return bootstrapContext.getFieldMappings_1_16().mappedField4.fieldMappingResolver.string2;
    } else {
      return minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_17, MinecraftVersion.V26_3)
          ? bootstrapContext.getFieldMappings_1_8_().mappedField38.fieldMappingResolver.string2
          : null;
    }
  }

  public static String lookupString(DoomsDay doomsDay2) {
    BootstrapContext bootstrapContext = doomsDay2.bootstrapContext;
    MinecraftVersion minecraftVersion;
    if ((minecraftVersion = doomsDay2.clientState.minecraftVersion)
        .matchesMinecraftVersion(MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
      return bootstrapContext.getFieldMappings_1_12().mappedField34.fieldMappingResolver.string2;
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
      return bootstrapContext.getFieldMappings_1_13().mappedField31.fieldMappingResolver.string2;
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
      return bootstrapContext.getFieldMappings_1_16().mappedField2.fieldMappingResolver.string2;
    } else {
      return minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_17, MinecraftVersion.V26_3)
          ? bootstrapContext.getFieldMappings_1_8_().mappedField36.fieldMappingResolver.string2
          : null;
    }
  }

  public static String getString2(DoomsDay doomsDay2) {
    BootstrapContext bootstrapContext = doomsDay2.bootstrapContext;
    MinecraftVersion minecraftVersion;
    if ((minecraftVersion = doomsDay2.clientState.minecraftVersion)
        .matchesMinecraftVersion(MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
      return bootstrapContext.getClassMappings_1_12().mappedClass16.string;
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
      return bootstrapContext.getClassMappings_1_13().mappedClass20.string;
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
      return bootstrapContext.getClassMappings_1_16().mappedClass5.string;
    } else {
      return minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_17, MinecraftVersion.V26_3)
          ? bootstrapContext.getClassMappings_1_8_().mappedClass4.string
          : null;
    }
  }

  private static boolean matchesDoomsDay(DoomsDay doomsDay2, FieldInsnNode fieldInsnNode) {
    BootstrapContext bootstrapContext = doomsDay2.bootstrapContext;
    MinecraftVersion minecraftVersion;
    if ((minecraftVersion = doomsDay2.clientState.minecraftVersion)
        .matchesMinecraftVersion(MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
      return bootstrapContext
          .getFieldMappings_1_12()
          .mappedField24
          .supportsString(fieldInsnNode.string2, fieldInsnNode.string3);
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
      return bootstrapContext
          .getFieldMappings_1_13()
          .mappedField24
          .supportsString(fieldInsnNode.string2, fieldInsnNode.string3);
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
      return bootstrapContext
          .getFieldMappings_1_16()
          .mappedField26
          .supportsString(fieldInsnNode.string2, fieldInsnNode.string3);
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_17, MinecraftVersion.V1_19_2)) {
      return bootstrapContext
          .getFieldMappings_1_19()
          .mappedField2
          .supportsString(fieldInsnNode.string2, fieldInsnNode.string3);
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_19_3, MinecraftVersion.V1_19_3)) {
      return bootstrapContext
          .readFieldMappings_1_19()
          .mappedField
          .supportsString(fieldInsnNode.string2, fieldInsnNode.string3);
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_19_4, MinecraftVersion.V1_19_4)) {
      return bootstrapContext
          .buildFieldMappings_1_19()
          .mappedField
          .supportsString(fieldInsnNode.string2, fieldInsnNode.string3);
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_20, MinecraftVersion.V1_20_1)) {
      return bootstrapContext
          .readFieldMappings_1_20()
          .mappedField
          .supportsString(fieldInsnNode.string2, fieldInsnNode.string3);
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_20_2, MinecraftVersion.V1_20_2)) {
      return bootstrapContext
          .buildFieldMappings_1_20()
          .mappedField
          .supportsString(fieldInsnNode.string2, fieldInsnNode.string3);
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_20_3, MinecraftVersion.V1_20_4)) {
      return bootstrapContext
          .getFieldMappings_1_20()
          .mappedField2
          .supportsString(fieldInsnNode.string2, fieldInsnNode.string3);
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_20_5, MinecraftVersion.V1_20_6)) {
      return bootstrapContext
          .createFieldMappings_1_20()
          .mappedField2
          .supportsString(fieldInsnNode.string2, fieldInsnNode.string3);
    } else {
      return ((minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_20_6, MinecraftVersion.V26_3))
          && (bootstrapContext
              .getFieldMappings_1_8_()
              .mappedField
              .supportsString(fieldInsnNode.string2, fieldInsnNode.string3)));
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
      MinecraftVersion minecraftVersion;
      if (((minecraftVersion = doomsDay2.clientState.minecraftVersion)
              .matchesMinecraftVersion(MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
          ? bootstrapContext
              .getMappingRegistry2()
              .methodMappingTable
              .createMethodMappings_1_1()
              .mappedMethod86
              .matchesString(methodNode.string, methodNode.string2)
          : (minecraftVersion.matchesMinecraftVersion(
                  MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
              ? bootstrapContext
                  .getMappingRegistry5()
                  .methodMappingTable
                  .getMethodMappings_1_13()
                  .mappedMethod100
                  .matchesString(methodNode.string, methodNode.string2)
              : (minecraftVersion.matchesMinecraftVersion(
                      MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                  ? bootstrapContext
                      .getMappingRegistry17()
                      .methodMappingTable
                      .readMethodMappings_1_8()
                      .mappedMethod71
                      .matchesString(methodNode.string, methodNode.string2)
                  : false)))) {
        HookCallEmitter hookCallEmitter101 = super.hookRegistry.hookCallEmitter101;
        InsnList insnList = new InsnList();
        if (hookCallEmitter101.isActive()) {
          LabelNode labelNode = new LabelNode();
          insnList.setAbstractInsnNode(new VarInsnNode(23, 1));
          insnList.setAbstractInsnNode(new InsnNode(12));
          insnList.setAbstractInsnNode(new InsnNode(149));
          insnList.setAbstractInsnNode(new JumpInsnNode(153, labelNode));
          int intValue = this.findInt(methodNode, insnList, hookCallEmitter101);
          insnList.setAbstractInsnNode(new JumpInsnNode(198, labelNode));
          insnList.setAbstractInsnNode(new VarInsnNode(25, intValue));
          insnList.setAbstractInsnNode(new VarInsnNode(25, 0));
          insnList.setAbstractInsnNode(
              new MethodInsnNode(
                  185,
                  "java/util/function/Function",
                  "apply",
                  "(Ljava/lang/Object;)Ljava/lang/Object;"));
          insnList.setAbstractInsnNode(new VarInsnNode(58, methodNode.offset));
          insnList.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
          insnList.setAbstractInsnNode(new JumpInsnNode(198, labelNode));
          insnList.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
          insnList.setAbstractInsnNode(new TypeInsnNode(192, "java/lang/Float"));
          insnList.setAbstractInsnNode(
              new MethodInsnNode(182, "java/lang/Float", "floatValue", "()F"));
          insnList.setAbstractInsnNode(new InsnNode(174));
          insnList.setAbstractInsnNode(labelNode);
        }

        methodNode.insnList.setInsnList(insnList);
      } else {
        doomsDay2 = super.doomsDay;
        bootstrapContext = super.doomsDay.bootstrapContext;
        MinecraftVersion minecraftVersion2;
        if (((minecraftVersion2 = doomsDay2.clientState.minecraftVersion)
                .matchesMinecraftVersion(MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
            ? bootstrapContext
                .getMappingRegistry2()
                .methodMappingTable
                .createMethodMappings_1_1()
                .mappedMethod87
                .matchesString(methodNode.string, methodNode.string2)
            : (minecraftVersion2.matchesMinecraftVersion(
                    MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                ? bootstrapContext
                    .getMappingRegistry5()
                    .methodMappingTable
                    .getMethodMappings_1_13()
                    .mappedMethod101
                    .matchesString(methodNode.string, methodNode.string2)
                : (minecraftVersion2.matchesMinecraftVersion(
                        MinecraftVersion.V1_17, MinecraftVersion.V26_2)
                    ? bootstrapContext
                        .getMappingRegistry17()
                        .methodMappingTable
                        .readMethodMappings_1_8()
                        .mappedMethod72
                        .matchesString(methodNode.string, methodNode.string2)
                    : false)))) {
          HookCallEmitter hookCallEmitter102 = super.hookRegistry.hookCallEmitter102;
          InsnList insnList2 = new InsnList();
          if (hookCallEmitter102.isActive()) {
            LabelNode labelNode2 = new LabelNode();
            insnList2.setAbstractInsnNode(new VarInsnNode(23, 1));
            insnList2.setAbstractInsnNode(new InsnNode(12));
            insnList2.setAbstractInsnNode(new InsnNode(149));
            insnList2.setAbstractInsnNode(new JumpInsnNode(153, labelNode2));
            int intValue2 = this.findInt(methodNode, insnList2, hookCallEmitter102);
            insnList2.setAbstractInsnNode(new JumpInsnNode(198, labelNode2));
            insnList2.setAbstractInsnNode(new VarInsnNode(25, intValue2));
            insnList2.setAbstractInsnNode(new VarInsnNode(25, 0));
            insnList2.setAbstractInsnNode(
                new MethodInsnNode(
                    185,
                    "java/util/function/Function",
                    "apply",
                    "(Ljava/lang/Object;)Ljava/lang/Object;"));
            insnList2.setAbstractInsnNode(new VarInsnNode(58, methodNode.offset));
            insnList2.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
            insnList2.setAbstractInsnNode(new JumpInsnNode(198, labelNode2));
            insnList2.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
            insnList2.setAbstractInsnNode(new TypeInsnNode(192, "java/lang/Float"));
            insnList2.setAbstractInsnNode(
                new MethodInsnNode(182, "java/lang/Float", "floatValue", "()F"));
            insnList2.setAbstractInsnNode(new InsnNode(174));
            insnList2.setAbstractInsnNode(labelNode2);
          }

          methodNode.insnList.setInsnList(insnList2);
        } else {
          doomsDay2 = super.doomsDay;
          bootstrapContext = super.doomsDay.bootstrapContext;
          if ((doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                  MinecraftVersion.V26_3, MinecraftVersion.V26_3)
              ? bootstrapContext
                  .getMappingRegistry17()
                  .methodMappingTable
                  .readMethodMappings_1_8()
                  .mappedMethod15
                  .matchesString(methodNode.string, methodNode.string2)
              : false)) {
            this.setMethodNode(methodNode);
          } else {
            doomsDay2 = super.doomsDay;
            bootstrapContext = super.doomsDay.bootstrapContext;
            MinecraftVersion minecraftVersion3;
            if (((minecraftVersion3 = doomsDay2.clientState.minecraftVersion)
                    .matchesMinecraftVersion(MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
                ? bootstrapContext
                    .getMethodMappings_1_13()
                    .mappedMethod96
                    .matchesString(methodNode.string, methodNode.string2)
                : (minecraftVersion3.matchesMinecraftVersion(
                        MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                    ? bootstrapContext
                        .getMethodMappings_1_12()
                        .mappedMethod90
                        .matchesString(methodNode.string, methodNode.string2)
                    : (minecraftVersion3.matchesMinecraftVersion(
                            MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                        ? bootstrapContext
                            .buildMethodMappings_1_1()
                            .mappedMethod104
                            .matchesString(methodNode.string, methodNode.string2)
                        : (minecraftVersion3.matchesMinecraftVersion(
                                MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                            ? bootstrapContext
                                .getMethodMappings_1_8()
                                .mappedMethod80
                                .matchesString(methodNode.string, methodNode.string2)
                            : false))))) {
              if ((!(super.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
                  MinecraftVersion.V26_3, MinecraftVersion.V26_3)))) {
                this.setMethodNode(methodNode);
              }

              for (AbstractInsnNode index = methodNode.insnList.getAbstractInsnNode();
                  index != null;
                  index = index.getAbstractInsnNode2()) {
                if (index.getIndex() == 183) {
                  MethodInsnNode methodInsnNode = (MethodInsnNode) index;
                  doomsDay2 = super.doomsDay;
                  bootstrapContext = super.doomsDay.bootstrapContext;
                  MinecraftVersion minecraftVersion4;
                  if (((minecraftVersion4 = doomsDay2.clientState.minecraftVersion)
                          .matchesMinecraftVersion(MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
                      ? bootstrapContext
                          .getMethodMappings_1_13()
                          .mappedMethod96
                          .matchesString(methodInsnNode.string2, methodInsnNode.string3)
                      : (minecraftVersion4.matchesMinecraftVersion(
                              MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                          ? bootstrapContext
                              .getMethodMappings_1_12()
                              .mappedMethod90
                              .matchesString(methodInsnNode.string2, methodInsnNode.string3)
                          : (minecraftVersion4.matchesMinecraftVersion(
                                  MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                              ? bootstrapContext
                                  .buildMethodMappings_1_1()
                                  .mappedMethod104
                                  .matchesString(methodInsnNode.string2, methodInsnNode.string3)
                              : (minecraftVersion4.matchesMinecraftVersion(
                                      MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                                  ? bootstrapContext
                                      .getMethodMappings_1_8()
                                      .mappedMethod80
                                      .matchesString(methodInsnNode.string2, methodInsnNode.string3)
                                  : false))))) {
                    HookCallEmitter hookCallEmitter = super.hookRegistry.hookCallEmitter;
                    InsnList insnList3 = new InsnList();
                    if (hookCallEmitter.isActive()) {
                      int intValue3 = this.findInt(methodNode, insnList3, hookCallEmitter);
                      LabelNode labelNode3 = new LabelNode();
                      insnList3.setAbstractInsnNode(new JumpInsnNode(198, labelNode3));
                      insnList3.setAbstractInsnNode(new VarInsnNode(25, intValue3));
                      insnList3.setAbstractInsnNode(new InsnNode(1));
                      insnList3.setAbstractInsnNode(
                          new MethodInsnNode(
                              185,
                              "java/util/function/Function",
                              "apply",
                              "(Ljava/lang/Object;)Ljava/lang/Object;"));
                      insnList3.setAbstractInsnNode(new InsnNode(87));
                      insnList3.setAbstractInsnNode(labelNode3);
                    } else {
                      insnList3.setHookCallEmitter(hookCallEmitter);
                    }

                    methodNode.insnList.applyAbstractInsnNode(methodInsnNode, insnList3);
                  }
                }
              }

              HookCallEmitter hookCallEmitter104 = super.hookRegistry.hookCallEmitter104;
              InsnList insnList4 = new InsnList();
              if (hookCallEmitter104.isActive()) {
                int intValue4 = this.findInt(methodNode, insnList4, hookCallEmitter104);
                LabelNode labelNode4 = new LabelNode();
                insnList4.setAbstractInsnNode(new JumpInsnNode(198, labelNode4));
                insnList4.setAbstractInsnNode(new VarInsnNode(25, intValue4));
                insnList4.setAbstractInsnNode(new VarInsnNode(25, 0));
                insnList4.setAbstractInsnNode(
                    new MethodInsnNode(
                        185,
                        "java/util/function/Function",
                        "apply",
                        "(Ljava/lang/Object;)Ljava/lang/Object;"));
                insnList4.setAbstractInsnNode(new JumpInsnNode(198, labelNode4));
                insnList4.setAbstractInsnNode(new InsnNode(177));
                insnList4.setAbstractInsnNode(labelNode4);
              } else {
                insnList4.setAbstractInsnNode(this.getMethodInsnNode(hookCallEmitter104));
                LabelNode labelNode5 = new LabelNode();
                insnList4.setAbstractInsnNode(new JumpInsnNode(153, labelNode5));
                insnList4.setAbstractInsnNode(new InsnNode(177));
                insnList4.setAbstractInsnNode(labelNode5);
              }

              methodNode.insnList.setInsnList(insnList4);
            } else {
              doomsDay2 = super.doomsDay;
              bootstrapContext = super.doomsDay.bootstrapContext;
              MinecraftVersion minecraftVersion5;
              if (!((minecraftVersion5 = doomsDay2.clientState.minecraftVersion)
                      .matchesMinecraftVersion(MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
                  ? bootstrapContext
                      .computeMappingRegistry()
                      .methodMappingTable
                      .buildMethodMappings_1_1()
                      .mappedMethod5
                      .matchesString(methodNode.string, methodNode.string2)
                  : (minecraftVersion5.matchesMinecraftVersion(
                          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                      ? bootstrapContext
                          .getMappingRegistry2()
                          .methodMappingTable
                          .createMethodMappings_1_1()
                          .mappedMethod4
                          .matchesString(methodNode.string, methodNode.string2)
                      : (minecraftVersion5.matchesMinecraftVersion(
                              MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                          ? bootstrapContext
                              .getMappingRegistry5()
                              .methodMappingTable
                              .getMethodMappings_1_13()
                              .mappedMethod5
                              .matchesString(methodNode.string, methodNode.string2)
                          : (minecraftVersion5.matchesMinecraftVersion(
                                  MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                              ? bootstrapContext
                                  .getMappingRegistry17()
                                  .methodMappingTable
                                  .readMethodMappings_1_8()
                                  .mappedMethod16
                                  .matchesString(methodNode.string, methodNode.string2)
                              : false))))) {
                doomsDay2 = super.doomsDay;
                bootstrapContext = super.doomsDay.bootstrapContext;
                MinecraftVersion minecraftVersion6;
                if (((minecraftVersion6 = doomsDay2.clientState.minecraftVersion)
                        .matchesMinecraftVersion(MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
                    ? bootstrapContext
                        .computeMappingRegistry()
                        .methodMappingTable
                        .buildMethodMappings_1_1()
                        .mappedMethod65
                        .matchesString(methodNode.string, methodNode.string2)
                    : (minecraftVersion6.matchesMinecraftVersion(
                            MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                        ? bootstrapContext
                            .getMappingRegistry2()
                            .methodMappingTable
                            .createMethodMappings_1_1()
                            .mappedMethod61
                            .matchesString(methodNode.string, methodNode.string2)
                        : (minecraftVersion6.matchesMinecraftVersion(
                                MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                            ? bootstrapContext
                                .getMappingRegistry5()
                                .methodMappingTable
                                .getMethodMappings_1_13()
                                .mappedMethod56
                                .matchesString(methodNode.string, methodNode.string2)
                            : (minecraftVersion6.matchesMinecraftVersion(
                                    MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                                ? bootstrapContext
                                    .getMappingRegistry17()
                                    .methodMappingTable
                                    .readMethodMappings_1_8()
                                    .mappedMethod21
                                    .matchesString(methodNode.string, methodNode.string2)
                                : false))))) {
                  HookCallEmitter hookCallEmitter66 = super.hookRegistry.hookCallEmitter66;
                  InsnList insnList5 = new InsnList();
                  if (hookCallEmitter66.isActive()) {
                    int intValue5 = this.findInt(methodNode, insnList5, hookCallEmitter66);
                    LabelNode labelNode6 = new LabelNode();
                    insnList5.setAbstractInsnNode(new JumpInsnNode(198, labelNode6));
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
                    insnList5.setAbstractInsnNode(new JumpInsnNode(198, labelNode6));
                    insnList5.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
                    insnList5.setAbstractInsnNode(new TypeInsnNode(192, "[Z"));
                    insnList5.setAbstractInsnNode(new InsnNode(3));
                    insnList5.setAbstractInsnNode(new InsnNode(51));
                    insnList5.setAbstractInsnNode(new InsnNode(172));
                    insnList5.setAbstractInsnNode(labelNode6);
                  } else {
                    insnList5.applyHookCallEmitter(hookCallEmitter66);
                    insnList5.setAbstractInsnNode(new VarInsnNode(25, 0));
                    insnList5.applyHookCallEmitter(hookCallEmitter66);
                    insnList5.setAbstractInsnNode(this.getMethodInsnNode(hookCallEmitter66));
                    insnList5.setAbstractInsnNode(new VarInsnNode(58, methodNode.offset));
                    insnList5.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
                    LabelNode labelNode7 = new LabelNode();
                    insnList5.setAbstractInsnNode(new JumpInsnNode(198, labelNode7));
                    insnList5.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
                    insnList5.setAbstractInsnNode(new InsnNode(3));
                    insnList5.setAbstractInsnNode(new InsnNode(51));
                    insnList5.setAbstractInsnNode(new InsnNode(172));
                    insnList5.setAbstractInsnNode(labelNode7);
                  }

                  methodNode.insnList.setInsnList(insnList5);
                } else {
                  doomsDay2 = super.doomsDay;
                  bootstrapContext = super.doomsDay.bootstrapContext;
                  MinecraftVersion minecraftVersion7;
                  if (!((minecraftVersion7 = doomsDay2.clientState.minecraftVersion)
                          .matchesMinecraftVersion(MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
                      ? bootstrapContext
                          .computeMappingRegistry()
                          .methodMappingTable
                          .buildMethodMappings_1_1()
                          .mappedMethod21
                          .matchesString(methodNode.string, methodNode.string2)
                      : (minecraftVersion7.matchesMinecraftVersion(
                              MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                          ? bootstrapContext
                              .getMappingRegistry2()
                              .methodMappingTable
                              .createMethodMappings_1_1()
                              .mappedMethod23
                              .matchesString(methodNode.string, methodNode.string2)
                          : (minecraftVersion7.matchesMinecraftVersion(
                                  MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                              ? bootstrapContext
                                  .getMappingRegistry5()
                                  .methodMappingTable
                                  .getMethodMappings_1_13()
                                  .mappedMethod17
                                  .matchesString(methodNode.string, methodNode.string2)
                              : (minecraftVersion7.matchesMinecraftVersion(
                                      MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                                  ? bootstrapContext
                                      .getMappingRegistry17()
                                      .methodMappingTable
                                      .readMethodMappings_1_8()
                                      .mappedMethod18
                                      .matchesString(methodNode.string, methodNode.string2)
                                  : false))))) {
                    doomsDay2 = super.doomsDay;
                    bootstrapContext = super.doomsDay.bootstrapContext;
                    MinecraftVersion minecraftVersion8;
                    if (((minecraftVersion8 = doomsDay2.clientState.minecraftVersion)
                            .matchesMinecraftVersion(
                                MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                        ? bootstrapContext
                            .getMappingRegistry5()
                            .methodMappingTable
                            .getMethodMappings_1_13()
                            .mappedMethod51
                            .matchesString(methodNode.string, methodNode.string2)
                        : (minecraftVersion8.matchesMinecraftVersion(
                                MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                            ? bootstrapContext
                                .getMappingRegistry17()
                                .methodMappingTable
                                .readMethodMappings_1_8()
                                .mappedMethod20
                                .matchesString(methodNode.string, methodNode.string2)
                            : false))) {
                      int offset = -1;
                      if (super.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
                          MinecraftVersion.V1_14)) {
                        HookCallEmitter hookCallEmitter61 = super.hookRegistry.hookCallEmitter61;
                        InsnList insnList6 = new InsnList();
                        if (hookCallEmitter61.isActive()) {
                          offset = methodNode.offset;
                          insnList6.setAbstractInsnNode(new InsnNode(3));
                          insnList6.setAbstractInsnNode(new VarInsnNode(54, offset));
                          methodNode.offset++;
                          int intValue6 = this.findInt(methodNode, insnList6, hookCallEmitter61);
                          LabelNode labelNode8 = new LabelNode();
                          insnList6.setAbstractInsnNode(new JumpInsnNode(198, labelNode8));
                          insnList6.setAbstractInsnNode(new VarInsnNode(25, intValue6));
                          insnList6.setAbstractInsnNode(new InsnNode(1));
                          insnList6.setAbstractInsnNode(
                              new MethodInsnNode(
                                  185,
                                  "java/util/function/Function",
                                  "apply",
                                  "(Ljava/lang/Object;)Ljava/lang/Object;"));
                          insnList6.setAbstractInsnNode(new TypeInsnNode(192, "java/lang/Boolean"));
                          insnList6.setAbstractInsnNode(
                              new MethodInsnNode(182, "java/lang/Boolean", "booleanValue", "()Z"));
                          insnList6.setAbstractInsnNode(new VarInsnNode(54, offset));
                          insnList6.setAbstractInsnNode(labelNode8);
                        }

                        methodNode.insnList.setInsnList(insnList6);
                      }

                      byte byteValue = 0;
                      byte byteValue2 = 0;

                      for (int index2 = 0; index2 < methodNode.insnList.getIndex(); index2++) {
                        if (methodNode.insnList.getAbstractInsnNode(index2)
                            instanceof FieldInsnNode) {
                          FieldInsnNode abstractInsnNode =
                              (FieldInsnNode) methodNode.insnList.getAbstractInsnNode(index2);
                          if (matchesDoomsDay(super.doomsDay, abstractInsnNode)) {
                            byteValue = 1;
                          }
                        } else if (methodNode.insnList.getAbstractInsnNode(index2).getIndex() == 198
                            && super.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
                                MinecraftVersion.V1_14)) {
                          JumpInsnNode abstractInsnNode2 =
                              (JumpInsnNode) methodNode.insnList.getAbstractInsnNode(index2);
                          if (byteValue != 0 && byteValue2 == 0) {
                            InsnList insnList7 = new InsnList();
                            HookCallEmitter hookCallEmitter612 =
                                super.hookRegistry.hookCallEmitter61;
                            if (offset > 0) {
                              insnList7.setAbstractInsnNode(new VarInsnNode(21, offset));
                              insnList7.setAbstractInsnNode(
                                  new JumpInsnNode(154, abstractInsnNode2.labelNode));
                            } else {
                              insnList7.setHookCallEmitter(hookCallEmitter612);
                              insnList7.setAbstractInsnNode(
                                  new JumpInsnNode(154, abstractInsnNode2.labelNode));
                            }

                            int index3 = insnList7.getIndex();
                            methodNode.insnList.applyAbstractInsnNode(abstractInsnNode2, insnList7);
                            byteValue2 = 1;
                            index2 += index3;
                          }
                        }
                      }
                    } else {
                      doomsDay2 = super.doomsDay;
                      bootstrapContext = super.doomsDay.bootstrapContext;
                      MinecraftVersion minecraftVersion9;
                      if (((minecraftVersion9 = doomsDay2.clientState.minecraftVersion)
                              .matchesMinecraftVersion(
                                  MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
                          ? bootstrapContext
                              .computeMappingRegistry()
                              .methodMappingTable
                              .buildMethodMappings_1_1()
                              .mappedMethod25
                              .matchesString(methodNode.string, methodNode.string2)
                          : (minecraftVersion9.matchesMinecraftVersion(
                                  MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                              ? bootstrapContext
                                  .getMappingRegistry2()
                                  .methodMappingTable
                                  .createMethodMappings_1_1()
                                  .mappedMethod24
                                  .matchesString(methodNode.string, methodNode.string2)
                              : (minecraftVersion9.matchesMinecraftVersion(
                                      MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                                  ? bootstrapContext
                                      .getMappingRegistry5()
                                      .methodMappingTable
                                      .getMethodMappings_1_13()
                                      .mappedMethod19
                                      .matchesString(methodNode.string, methodNode.string2)
                                  : (minecraftVersion9.matchesMinecraftVersion(
                                          MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                                      ? bootstrapContext
                                          .getMappingRegistry17()
                                          .methodMappingTable
                                          .readMethodMappings_1_8()
                                          .mappedMethod19
                                          .matchesString(methodNode.string, methodNode.string2)
                                      : false))))) {
                        HookCallEmitter hookCallEmitter24 = super.hookRegistry.hookCallEmitter24;
                        InsnList insnList8 = new InsnList();
                        if (hookCallEmitter24.isActive()) {
                          int intValue7 = this.findInt(methodNode, insnList8, hookCallEmitter24);
                          LabelNode labelNode9 = new LabelNode();
                          insnList8.setAbstractInsnNode(new JumpInsnNode(198, labelNode9));
                          insnList8.setAbstractInsnNode(new VarInsnNode(25, intValue7));
                          insnList8.setAbstractInsnNode(new InsnNode(1));
                          insnList8.setAbstractInsnNode(
                              new MethodInsnNode(
                                  185,
                                  "java/util/function/Function",
                                  "apply",
                                  "(Ljava/lang/Object;)Ljava/lang/Object;"));
                          insnList8.setAbstractInsnNode(new JumpInsnNode(198, labelNode9));
                          insnList8.setAbstractInsnNode(new InsnNode(3));
                          insnList8.setAbstractInsnNode(new InsnNode(172));
                          insnList8.setAbstractInsnNode(labelNode9);
                        } else {
                          insnList8.setHookCallEmitter(hookCallEmitter24);
                          LabelNode labelNode10 = new LabelNode();
                          insnList8.setAbstractInsnNode(new JumpInsnNode(153, labelNode10));
                          insnList8.setAbstractInsnNode(new InsnNode(3));
                          insnList8.setAbstractInsnNode(new InsnNode(172));
                          insnList8.setAbstractInsnNode(labelNode10);
                        }

                        methodNode.insnList.setInsnList(insnList8);
                      } else {
                        doomsDay2 = super.doomsDay;
                        bootstrapContext = super.doomsDay.bootstrapContext;
                        MinecraftVersion minecraftVersion10;
                        if (!((minecraftVersion10 = doomsDay2.clientState.minecraftVersion)
                                .matchesMinecraftVersion(
                                    MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
                            ? bootstrapContext
                                .computeMappingRegistry()
                                .methodMappingTable
                                .buildMethodMappings_1_1()
                                .mappedMethod4
                                .matchesString(methodNode.string, methodNode.string2)
                            : (minecraftVersion10.matchesMinecraftVersion(
                                    MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                                ? bootstrapContext
                                    .getMappingRegistry2()
                                    .methodMappingTable
                                    .createMethodMappings_1_1()
                                    .mappedMethod3
                                    .matchesString(methodNode.string, methodNode.string2)
                                : (minecraftVersion10.matchesMinecraftVersion(
                                        MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                                    ? bootstrapContext
                                        .getMappingRegistry5()
                                        .methodMappingTable
                                        .getMethodMappings_1_13()
                                        .mappedMethod4
                                        .matchesString(methodNode.string, methodNode.string2)
                                    : (minecraftVersion10.matchesMinecraftVersion(
                                            MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                                        ? bootstrapContext
                                            .getMappingRegistry17()
                                            .methodMappingTable
                                            .readMethodMappings_1_8()
                                            .mappedMethod14
                                            .matchesString(methodNode.string, methodNode.string2)
                                        : false))))) {
                          doomsDay2 = super.doomsDay;
                          bootstrapContext = super.doomsDay.bootstrapContext;
                          MinecraftVersion minecraftVersion11;
                          if (((minecraftVersion11 = doomsDay2.clientState.minecraftVersion)
                                  .matchesMinecraftVersion(
                                      MinecraftVersion.V1_8, MinecraftVersion.V1_9_4)
                              ? bootstrapContext
                                  .getMethodMappings_1_13()
                                  .mappedMethod8
                                  .matchesString(methodNode.string, methodNode.string2)
                              : (minecraftVersion11.matchesMinecraftVersion(
                                      MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
                                  ? bootstrapContext
                                      .computeMappingRegistry()
                                      .methodMappingTable
                                      .buildMethodMappings_1_1()
                                      .mappedMethod7
                                      .matchesString(methodNode.string, methodNode.string2)
                                  : (minecraftVersion11.matchesMinecraftVersion(
                                          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                                      ? bootstrapContext
                                          .getMappingRegistry2()
                                          .methodMappingTable
                                          .createMethodMappings_1_1()
                                          .mappedMethod6
                                          .matchesString(methodNode.string, methodNode.string2)
                                      : (minecraftVersion11.matchesMinecraftVersion(
                                              MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                                          ? bootstrapContext
                                              .getMappingRegistry5()
                                              .methodMappingTable
                                              .getMethodMappings_1_13()
                                              .mappedMethod7
                                              .matchesString(methodNode.string, methodNode.string2)
                                          : (minecraftVersion11.matchesMinecraftVersion(
                                                  MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                                              ? bootstrapContext
                                                  .getMappingRegistry17()
                                                  .methodMappingTable
                                                  .readMethodMappings_1_8()
                                                  .mappedMethod17
                                                  .matchesString(
                                                      methodNode.string, methodNode.string2)
                                              : false)))))) {
                            String text = getString2(super.doomsDay);
                            String text2 = getString(super.doomsDay);
                            String text3 = findString(super.doomsDay);
                            String text4 = parseString(super.doomsDay);
                            String text5 = lookupString(super.doomsDay);
                            String text6 = fromDoomsDay(super.doomsDay);
                            String text7 = createString(super.doomsDay);
                            InsnList insnList9;
                            if (super.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
                                MinecraftVersion.V1_8, MinecraftVersion.V1_13_2)) {
                              HookCallEmitter hookCallEmitter3 =
                                  super.hookRegistry.hookCallEmitter3;
                              insnList9 = new InsnList();
                              LabelNode labelNode11 = new LabelNode();
                              if (hookCallEmitter3.isActive()) {
                                int intValue8 =
                                    this.computeInt(methodNode, insnList9, hookCallEmitter3);
                                insnList9.setAbstractInsnNode(new JumpInsnNode(198, labelNode11));
                                insnList9.setAbstractInsnNode(new VarInsnNode(25, intValue8));
                                insnList9.setAbstractInsnNode(new VarInsnNode(25, 0));
                                insnList9.setAbstractInsnNode(new TypeInsnNode(187, text));
                                insnList9.setAbstractInsnNode(new InsnNode(89));
                                if (super.doomsDay.clientState.minecraftVersion
                                    .matchesMinecraftVersion(
                                        MinecraftVersion.V1_8, MinecraftVersion.V1_10_2)) {
                                  insnList9.setAbstractInsnNode(new VarInsnNode(24, 1));
                                  insnList9.setAbstractInsnNode(new VarInsnNode(24, 3));
                                  insnList9.setAbstractInsnNode(new VarInsnNode(24, 5));
                                } else {
                                  insnList9.setAbstractInsnNode(new VarInsnNode(24, 2));
                                  insnList9.setAbstractInsnNode(new VarInsnNode(24, 4));
                                  insnList9.setAbstractInsnNode(new VarInsnNode(24, 6));
                                }

                                insnList9.setAbstractInsnNode(
                                    new MethodInsnNode(183, text, "<init>", "(DDD)V"));
                                insnList9.setAbstractInsnNode(
                                    new MethodInsnNode(
                                        185,
                                        "java/util/function/BiFunction",
                                        "apply",
                                        "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"));
                              } else {
                                insnList9.setAbstractInsnNode(new VarInsnNode(25, 0));
                                insnList9.setAbstractInsnNode(new TypeInsnNode(187, text));
                                insnList9.setAbstractInsnNode(new InsnNode(89));
                                if (super.doomsDay.clientState.minecraftVersion
                                    .matchesMinecraftVersion(
                                        MinecraftVersion.V1_8, MinecraftVersion.V1_10_2)) {
                                  insnList9.setAbstractInsnNode(new VarInsnNode(24, 1));
                                  insnList9.setAbstractInsnNode(new VarInsnNode(24, 3));
                                  insnList9.setAbstractInsnNode(new VarInsnNode(24, 5));
                                } else {
                                  insnList9.setAbstractInsnNode(new VarInsnNode(24, 2));
                                  insnList9.setAbstractInsnNode(new VarInsnNode(24, 4));
                                  insnList9.setAbstractInsnNode(new VarInsnNode(24, 6));
                                }

                                insnList9.setAbstractInsnNode(
                                    new MethodInsnNode(183, text, "<init>", "(DDD)V"));
                                insnList9.setHookCallEmitter(hookCallEmitter3);
                              }

                              insnList9.setAbstractInsnNode(new TypeInsnNode(192, text));
                              insnList9.setAbstractInsnNode(new VarInsnNode(58, methodNode.offset));
                              insnList9.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
                              insnList9.setAbstractInsnNode(new JumpInsnNode(198, labelNode11));
                              insnList9.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
                              insnList9.setAbstractInsnNode(
                                  new FieldInsnNode(180, text, text2, text5));
                              if (super.doomsDay.clientState.minecraftVersion
                                  .matchesMinecraftVersion(
                                      MinecraftVersion.V1_8, MinecraftVersion.V1_10_2)) {
                                insnList9.setAbstractInsnNode(new VarInsnNode(57, 1));
                              } else {
                                insnList9.setAbstractInsnNode(new VarInsnNode(57, 2));
                              }

                              insnList9.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
                              insnList9.setAbstractInsnNode(
                                  new FieldInsnNode(180, text, text3, text6));
                              if (super.doomsDay.clientState.minecraftVersion
                                  .matchesMinecraftVersion(
                                      MinecraftVersion.V1_8, MinecraftVersion.V1_10_2)) {
                                insnList9.setAbstractInsnNode(new VarInsnNode(57, 3));
                              } else {
                                insnList9.setAbstractInsnNode(new VarInsnNode(57, 4));
                              }

                              insnList9.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
                              insnList9.setAbstractInsnNode(
                                  new FieldInsnNode(180, text, text4, text7));
                              if (super.doomsDay.clientState.minecraftVersion
                                  .matchesMinecraftVersion(
                                      MinecraftVersion.V1_8, MinecraftVersion.V1_10_2)) {
                                insnList9.setAbstractInsnNode(new VarInsnNode(57, 5));
                              } else {
                                insnList9.setAbstractInsnNode(new VarInsnNode(57, 6));
                              }

                              insnList9.setAbstractInsnNode(labelNode11);
                            } else {
                              HookCallEmitter hookCallEmitter32 =
                                  super.hookRegistry.hookCallEmitter3;
                              insnList9 = new InsnList();
                              if (hookCallEmitter32.isActive()) {
                                LabelNode labelNode12 = new LabelNode();
                                int intValue9 =
                                    this.computeInt(methodNode, insnList9, hookCallEmitter32);
                                insnList9.setAbstractInsnNode(new JumpInsnNode(198, labelNode12));
                                insnList9.setAbstractInsnNode(new VarInsnNode(25, intValue9));
                                insnList9.setAbstractInsnNode(new VarInsnNode(25, 0));
                                insnList9.setAbstractInsnNode(new VarInsnNode(25, 2));
                                insnList9.setAbstractInsnNode(
                                    new MethodInsnNode(
                                        185,
                                        "java/util/function/BiFunction",
                                        "apply",
                                        "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"));
                                insnList9.setAbstractInsnNode(new TypeInsnNode(192, text));
                                insnList9.setAbstractInsnNode(new VarInsnNode(58, 2));
                                insnList9.setAbstractInsnNode(labelNode12);
                              } else {
                                insnList9.setAbstractInsnNode(new VarInsnNode(25, 0));
                                insnList9.setAbstractInsnNode(new VarInsnNode(25, 2));
                                insnList9.setHookCallEmitter(hookCallEmitter32);
                                insnList9.setAbstractInsnNode(new TypeInsnNode(192, text));
                                insnList9.setAbstractInsnNode(new VarInsnNode(58, 2));
                              }
                            }

                            methodNode.insnList.setInsnList(insnList9);
                          }
                        }
                      }
                    }
                  } else {
                    int offset2 = -1;
                    if (super.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
                        MinecraftVersion.V1_8, MinecraftVersion.V1_13_2)) {
                      HookCallEmitter hookCallEmitter613 = super.hookRegistry.hookCallEmitter61;
                      InsnList insnList10 = new InsnList();
                      if (hookCallEmitter613.isActive()) {
                        offset2 = methodNode.offset;
                        insnList10.setAbstractInsnNode(new InsnNode(3));
                        insnList10.setAbstractInsnNode(new VarInsnNode(54, offset2));
                        methodNode.offset++;
                        int intValue10 = this.findInt(methodNode, insnList10, hookCallEmitter613);
                        LabelNode labelNode13 = new LabelNode();
                        insnList10.setAbstractInsnNode(new JumpInsnNode(198, labelNode13));
                        insnList10.setAbstractInsnNode(new VarInsnNode(25, intValue10));
                        insnList10.setAbstractInsnNode(new InsnNode(1));
                        insnList10.setAbstractInsnNode(
                            new MethodInsnNode(
                                185,
                                "java/util/function/Function",
                                "apply",
                                "(Ljava/lang/Object;)Ljava/lang/Object;"));
                        insnList10.setAbstractInsnNode(new TypeInsnNode(192, "java/lang/Boolean"));
                        insnList10.setAbstractInsnNode(
                            new MethodInsnNode(182, "java/lang/Boolean", "booleanValue", "()Z"));
                        insnList10.setAbstractInsnNode(new VarInsnNode(54, offset2));
                        insnList10.setAbstractInsnNode(labelNode13);
                      }

                      methodNode.insnList.setInsnList(insnList10);
                    }

                    byte byteValue3 = 0;
                    byte byteValue4 = 0;
                    byte byteValue5 = 0;
                    byte byteValue6 = 0;
                    byte byteValue7 = 0;

                    for (int index4 = 0; index4 < methodNode.insnList.getIndex(); index4++) {
                      if (methodNode.insnList.getAbstractInsnNode(index4)
                          instanceof MethodInsnNode) {
                        MethodInsnNode abstractInsnNode3 =
                            (MethodInsnNode) methodNode.insnList.getAbstractInsnNode(index4);
                        doomsDay2 = super.doomsDay;
                        bootstrapContext = super.doomsDay.bootstrapContext;
                        MinecraftVersion minecraftVersion12;
                        if (((minecraftVersion12 = doomsDay2.clientState.minecraftVersion)
                                .matchesMinecraftVersion(
                                    MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
                            ? bootstrapContext
                                .computeMappingRegistry()
                                .methodMappingTable
                                .buildMethodMappings_1_1()
                                .mappedMethod22
                                .matchesString(abstractInsnNode3.string2, abstractInsnNode3.string3)
                            : (minecraftVersion12.matchesMinecraftVersion(
                                    MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                                ? bootstrapContext
                                    .getMappingRegistry2()
                                    .methodMappingTable
                                    .createMethodMappings_1_1()
                                    .mappedMethod21
                                    .matchesString(
                                        abstractInsnNode3.string2, abstractInsnNode3.string3)
                                : (minecraftVersion12.matchesMinecraftVersion(
                                        MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                                    ? bootstrapContext
                                        .getMappingRegistry5()
                                        .methodMappingTable
                                        .getMethodMappings_1_13()
                                        .mappedMethod15
                                        .matchesString(
                                            abstractInsnNode3.string2, abstractInsnNode3.string3)
                                    : (minecraftVersion12.matchesMinecraftVersion(
                                            MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                                        ? bootstrapContext
                                            .getMappingRegistry17()
                                            .methodMappingTable
                                            .readMethodMappings_1_8()
                                            .mappedMethod22
                                            .matchesString(
                                                abstractInsnNode3.string2,
                                                abstractInsnNode3.string3)
                                        : false))))) {
                          byteValue3 = 1;
                        } else {
                          doomsDay2 = super.doomsDay;
                          bootstrapContext = super.doomsDay.bootstrapContext;
                          MinecraftVersion minecraftVersion13;
                          if (((minecraftVersion13 = doomsDay2.clientState.minecraftVersion)
                                  .matchesMinecraftVersion(
                                      MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
                              ? bootstrapContext
                                  .computeMappingRegistry()
                                  .methodMappingTable
                                  .buildMethodMappings_1_1()
                                  .mappedMethod23
                                  .matchesString(
                                      abstractInsnNode3.string2, abstractInsnNode3.string3)
                              : (minecraftVersion13.matchesMinecraftVersion(
                                      MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                                  ? bootstrapContext
                                      .getMappingRegistry2()
                                      .methodMappingTable
                                      .createMethodMappings_1_1()
                                      .mappedMethod22
                                      .matchesString(
                                          abstractInsnNode3.string2, abstractInsnNode3.string3)
                                  : (minecraftVersion13.matchesMinecraftVersion(
                                          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                                      ? bootstrapContext
                                          .getMappingRegistry5()
                                          .methodMappingTable
                                          .getMethodMappings_1_13()
                                          .mappedMethod16
                                          .matchesString(
                                              abstractInsnNode3.string2, abstractInsnNode3.string3)
                                      : (minecraftVersion13.matchesMinecraftVersion(
                                              MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                                          ? bootstrapContext
                                              .getMappingRegistry17()
                                              .methodMappingTable
                                              .readMethodMappings_1_8()
                                              .mappedMethod23
                                              .matchesString(
                                                  abstractInsnNode3.string2,
                                                  abstractInsnNode3.string3)
                                          : false))))) {
                            byteValue4 = 1;
                          }
                        }
                      } else if (methodNode.insnList.getAbstractInsnNode(index4)
                          instanceof FieldInsnNode) {
                        FieldInsnNode abstractInsnNode4 =
                            (FieldInsnNode) methodNode.insnList.getAbstractInsnNode(index4);
                        doomsDay2 = super.doomsDay;
                        bootstrapContext = super.doomsDay.bootstrapContext;
                        MinecraftVersion minecraftVersion14;
                        if (((minecraftVersion14 = doomsDay2.clientState.minecraftVersion)
                                    .matchesMinecraftVersion(
                                        MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
                                ? bootstrapContext
                                    .getFieldMappings_1_12()
                                    .mappedField37
                                    .supportsString(
                                        abstractInsnNode4.string2, abstractInsnNode4.string3)
                                : (minecraftVersion14.matchesMinecraftVersion(
                                        MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                                    ? bootstrapContext
                                        .getFieldMappings_1_13()
                                        .mappedField34
                                        .supportsString(
                                            abstractInsnNode4.string2, abstractInsnNode4.string3)
                                    : (minecraftVersion14.matchesMinecraftVersion(
                                            MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                                        ? bootstrapContext
                                            .getFieldMappings_1_16()
                                            .mappedField77
                                            .supportsString(
                                                abstractInsnNode4.string2,
                                                abstractInsnNode4.string3)
                                        : (minecraftVersion14.matchesMinecraftVersion(
                                                MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                                            ? bootstrapContext
                                                .getFieldMappings_1_8_()
                                                .mappedField35
                                                .supportsString(
                                                    abstractInsnNode4.string2,
                                                    abstractInsnNode4.string3)
                                            : false))))
                            && byteValue3 != 0
                            && byteValue4 != 0
                            && byteValue5 == 0) {
                          HookCallEmitter hookCallEmitter22 = super.hookRegistry.hookCallEmitter22;
                          InsnList insnList11 = new InsnList();
                          if (hookCallEmitter22.isActive()) {
                            int intValue11 =
                                this.findInt(methodNode, insnList11, hookCallEmitter22);
                            LabelNode labelNode14 = new LabelNode();
                            insnList11.setAbstractInsnNode(new JumpInsnNode(198, labelNode14));
                            insnList11.setAbstractInsnNode(new VarInsnNode(25, intValue11));
                            insnList11.setAbstractInsnNode(new InsnNode(1));
                            insnList11.setAbstractInsnNode(
                                new MethodInsnNode(
                                    185,
                                    "java/util/function/Function",
                                    "apply",
                                    "(Ljava/lang/Object;)Ljava/lang/Object;"));
                            insnList11.setAbstractInsnNode(new InsnNode(87));
                            insnList11.setAbstractInsnNode(labelNode14);
                          } else {
                            insnList11.setHookCallEmitter(hookCallEmitter22);
                          }

                          int index5 = insnList11.getIndex();
                          methodNode.insnList.applyAbstractInsnNode(abstractInsnNode4, insnList11);
                          index4 += index5;
                          byteValue5 = 1;
                        } else if (matchesDoomsDay(super.doomsDay, abstractInsnNode4)) {
                          byteValue6 = 1;
                        }
                      } else if (methodNode.insnList.getAbstractInsnNode(index4).getIndex() == 198
                          && super.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
                              MinecraftVersion.V1_8, MinecraftVersion.V1_13_2)) {
                        JumpInsnNode abstractInsnNode5 =
                            (JumpInsnNode) methodNode.insnList.getAbstractInsnNode(index4);
                        if (byteValue6 != 0 && byteValue7 == 0) {
                          InsnList insnList12 = new InsnList();
                          HookCallEmitter hookCallEmitter614 = super.hookRegistry.hookCallEmitter61;
                          if (offset2 > 0) {
                            insnList12.setAbstractInsnNode(new VarInsnNode(21, offset2));
                            insnList12.setAbstractInsnNode(
                                new JumpInsnNode(154, abstractInsnNode5.labelNode));
                          } else {
                            insnList12.setHookCallEmitter(hookCallEmitter614);
                            insnList12.setAbstractInsnNode(
                                new JumpInsnNode(154, abstractInsnNode5.labelNode));
                          }

                          int index6 = insnList12.getIndex();
                          methodNode.insnList.applyAbstractInsnNode(abstractInsnNode5, insnList12);
                          byteValue7 = 1;
                          index4 += index6;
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
}
