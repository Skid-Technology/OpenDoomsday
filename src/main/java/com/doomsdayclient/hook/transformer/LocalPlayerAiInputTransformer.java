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
import com.doomsdayclient.lib.asm.tree.LdcInsnNode;
import com.doomsdayclient.lib.asm.tree.MethodInsnNode;
import com.doomsdayclient.lib.asm.tree.MethodNode;
import com.doomsdayclient.lib.asm.tree.VarInsnNode;
import com.doomsdayclient.text.StringTable;

public final class LocalPlayerAiInputTransformer extends ClassTransformer {
  public LocalPlayerAiInputTransformer(HookRegistry hookRegistry2, DoomsDay doomsDay2) {
    super(
        doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
            ? doomsDay2
                .bootstrapContext
                .computeMappingRegistry()
                .classMappingTable
                .getClassMappings_1_12()
                .mappedClass30
            : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                    MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                ? doomsDay2
                    .bootstrapContext
                    .getMappingRegistry2()
                    .classMappingTable
                    .getClassMappings_1_13()
                    .mappedClass31
                : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                        MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                    ? doomsDay2
                        .bootstrapContext
                        .getMappingRegistry5()
                        .classMappingTable
                        .getClassMappings_1_16()
                        .mappedClass26
                    : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                            MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                        ? doomsDay2
                            .bootstrapContext
                            .getMappingRegistry17()
                            .classMappingTable
                            .readClassMappings_1_8_()
                            .mappedClass31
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
      if (!(doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_19_4, MinecraftVersion.V26_3)
          ? bootstrapContext
              .getMethodMappings_1_8()
              .mappedMethod16
              .matchesString(methodNode.string, methodNode.string2)
          : false)) {
        doomsDay2 = super.doomsDay;
        bootstrapContext = super.doomsDay.bootstrapContext;
        MinecraftVersion minecraftVersion;
        if (!((minecraftVersion = doomsDay2.clientState.minecraftVersion)
                .matchesMinecraftVersion(MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
            ? bootstrapContext
                .computeMappingRegistry()
                .methodMappingTable
                .buildMethodMappings_1_1()
                .mappedMethod49
                .matchesString(methodNode.string, methodNode.string2)
            : (minecraftVersion.matchesMinecraftVersion(
                    MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                ? bootstrapContext
                    .getMappingRegistry2()
                    .methodMappingTable
                    .createMethodMappings_1_1()
                    .mappedMethod46
                    .matchesString(methodNode.string, methodNode.string2)
                : (minecraftVersion.matchesMinecraftVersion(
                        MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                    ? bootstrapContext
                        .getMappingRegistry5()
                        .methodMappingTable
                        .getMethodMappings_1_13()
                        .mappedMethod39
                        .matchesString(methodNode.string, methodNode.string2)
                    : (minecraftVersion.matchesMinecraftVersion(
                            MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                        ? bootstrapContext
                            .getMappingRegistry17()
                            .methodMappingTable
                            .readMethodMappings_1_8()
                            .mappedMethod33
                            .matchesString(methodNode.string, methodNode.string2)
                        : false))))) {
          doomsDay2 = super.doomsDay;
          bootstrapContext = super.doomsDay.bootstrapContext;
          MinecraftVersion minecraftVersion2;
          if (!((minecraftVersion2 = doomsDay2.clientState.minecraftVersion)
                  .matchesMinecraftVersion(MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
              ? bootstrapContext
                  .computeMappingRegistry()
                  .methodMappingTable
                  .buildMethodMappings_1_1()
                  .mappedMethod84
                  .matchesString(methodNode.string, methodNode.string2)
              : (minecraftVersion2.matchesMinecraftVersion(
                      MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                  ? bootstrapContext
                      .getMappingRegistry2()
                      .methodMappingTable
                      .createMethodMappings_1_1()
                      .mappedMethod76
                      .matchesString(methodNode.string, methodNode.string2)
                  : (minecraftVersion2.matchesMinecraftVersion(
                          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                      ? bootstrapContext
                          .getMappingRegistry5()
                          .methodMappingTable
                          .getMethodMappings_1_13()
                          .mappedMethod85
                          .matchesString(methodNode.string, methodNode.string2)
                      : (minecraftVersion2.matchesMinecraftVersion(
                              MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                          ? bootstrapContext
                              .getMappingRegistry17()
                              .methodMappingTable
                              .readMethodMappings_1_8()
                              .mappedMethod59
                              .matchesString(methodNode.string, methodNode.string2)
                          : false))))) {
            doomsDay2 = super.doomsDay;
            bootstrapContext = super.doomsDay.bootstrapContext;
            MinecraftVersion minecraftVersion3;
            if (((minecraftVersion3 = doomsDay2.clientState.minecraftVersion)
                    .matchesMinecraftVersion(MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
                ? bootstrapContext
                    .getMethodMappings_1_13()
                    .mappedMethod110
                    .matchesString(methodNode.string, methodNode.string2)
                : (minecraftVersion3.matchesMinecraftVersion(
                        MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                    ? bootstrapContext
                        .getMethodMappings_1_12()
                        .mappedMethod104
                        .matchesString(methodNode.string, methodNode.string2)
                    : (minecraftVersion3.matchesMinecraftVersion(
                            MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                        ? bootstrapContext
                            .buildMethodMappings_1_1()
                            .mappedMethod121
                            .matchesString(methodNode.string, methodNode.string2)
                        : (minecraftVersion3.matchesMinecraftVersion(
                                MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                            ? bootstrapContext
                                .getMethodMappings_1_8()
                                .mappedMethod93
                                .matchesString(methodNode.string, methodNode.string2)
                            : false))))) {
              AbstractInsnNode abstractInsnNode2 = methodNode.insnList.getAbstractInsnNode();

              for (LdcInsnNode index = null;
                  abstractInsnNode2 != null;
                  abstractInsnNode2 = abstractInsnNode2.getAbstractInsnNode2()) {
                if (abstractInsnNode2 instanceof MethodInsnNode && index != null) {
                  MethodInsnNode methodInsnNode = (MethodInsnNode) abstractInsnNode2;
                  if (matchesDoomsDay(super.doomsDay, methodInsnNode)) {
                    HookCallEmitter hookCallEmitter78 = super.hookRegistry.hookCallEmitter78;
                    InsnList insnList = new InsnList();
                    int intValue = this.findInt(methodNode, insnList, hookCallEmitter78);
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
                  if (StringTable.STR_AI2.checkString(ldcInsnNode.object.toString())) {
                    index = ldcInsnNode;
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
