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
import com.doomsdayclient.mapping.versions.ClassMappings_1_8_8;
import com.doomsdayclient.mapping.versions.MethodMappings_1_8_8;

public final class WorldTickTransformer extends ClassTransformer {
  public WorldTickTransformer(HookRegistry hookRegistry2, DoomsDay doomsDay2) {
    super(
        doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
            ? doomsDay2.bootstrapContext.getClassMappings_1_12().mappedClass57
            : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                    MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                ? doomsDay2.bootstrapContext.getClassMappings_1_13().mappedClass54
                : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                        MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                    ? doomsDay2.bootstrapContext.getClassMappings_1_16().mappedClass71
                    : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                            MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                        ? doomsDay2.bootstrapContext.getClassMappings_1_8_().mappedClass85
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
              .mappedMethod80
              .matchesString(methodNode.string, methodNode.string2)
          : (minecraftVersion.matchesMinecraftVersion(
                  MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
              ? bootstrapContext
                  .getMethodMappings_1_12()
                  .mappedMethod72
                  .matchesString(methodNode.string, methodNode.string2)
              : (minecraftVersion.matchesMinecraftVersion(
                      MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                  ? bootstrapContext
                      .buildMethodMappings_1_1()
                      .mappedMethod77
                      .matchesString(methodNode.string, methodNode.string2)
                  : (minecraftVersion.matchesMinecraftVersion(
                          MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                      ? bootstrapContext
                          .getMethodMappings_1_8()
                          .mappedMethod52
                          .matchesString(methodNode.string, methodNode.string2)
                      : false))))) {
        HookCallEmitter hookCallEmitter83 = super.hookRegistry.hookCallEmitter83;
        InsnList insnList = new InsnList();
        if (hookCallEmitter83.isActive()) {
          int intValue = this.computeInt(methodNode, insnList, hookCallEmitter83);
          LabelNode labelNode = new LabelNode();
          insnList.setAbstractInsnNode(new JumpInsnNode(198, labelNode));
          insnList.setAbstractInsnNode(new VarInsnNode(25, intValue));
          if (super.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_17)) {
            ClassMappings_1_8_8 classMappings_1_8_ =
                super.doomsDay.bootstrapContext.getClassMappings_1_8_();
            MethodMappings_1_8_8 methodMappings_1_8 =
                super.doomsDay.bootstrapContext.getMethodMappings_1_8();
            insnList.setAbstractInsnNode(new VarInsnNode(25, 2));
            insnList.setAbstractInsnNode(
                new MethodInsnNode(
                    182,
                    classMappings_1_8_.mappedClass86.string,
                    methodMappings_1_8.mappedMethod53.methodMappingResolver.string,
                    methodMappings_1_8.mappedMethod53.methodMappingResolver.string2));
            insnList.setAbstractInsnNode(new VarInsnNode(25, 2));
            insnList.setAbstractInsnNode(
                new MethodInsnNode(
                    182,
                    classMappings_1_8_.mappedClass86.string,
                    methodMappings_1_8.mappedMethod54.methodMappingResolver.string,
                    methodMappings_1_8.mappedMethod54.methodMappingResolver.string2));
            insnList.setAbstractInsnNode(
                new MethodInsnNode(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;"));
          } else {
            insnList.setAbstractInsnNode(new VarInsnNode(25, 1));
            insnList.setAbstractInsnNode(new VarInsnNode(21, 2));
            insnList.setAbstractInsnNode(
                new MethodInsnNode(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;"));
          }

          insnList.setAbstractInsnNode(
              new MethodInsnNode(
                  185,
                  "java/util/function/BiFunction",
                  "apply",
                  "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"));
          insnList.setAbstractInsnNode(new InsnNode(87));
          insnList.setAbstractInsnNode(labelNode);
        } else {
          if (super.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_17)) {
            ClassMappings_1_8_8 classMappings_1_8_2 =
                super.doomsDay.bootstrapContext.getClassMappings_1_8_();
            MethodMappings_1_8_8 methodMappings_1_82 =
                super.doomsDay.bootstrapContext.getMethodMappings_1_8();
            insnList.setAbstractInsnNode(new VarInsnNode(25, 2));
            insnList.setAbstractInsnNode(
                new MethodInsnNode(
                    182,
                    classMappings_1_8_2.mappedClass86.string,
                    methodMappings_1_82.mappedMethod53.methodMappingResolver.string,
                    methodMappings_1_82.mappedMethod53.methodMappingResolver.string2));
            insnList.setAbstractInsnNode(new VarInsnNode(25, 2));
            insnList.setAbstractInsnNode(
                new MethodInsnNode(
                    182,
                    classMappings_1_8_2.mappedClass86.string,
                    methodMappings_1_82.mappedMethod54.methodMappingResolver.string,
                    methodMappings_1_82.mappedMethod54.methodMappingResolver.string2));
          } else {
            insnList.setAbstractInsnNode(new VarInsnNode(25, 1));
            insnList.setAbstractInsnNode(new VarInsnNode(21, 2));
          }

          insnList.setHookCallEmitter(hookCallEmitter83);
        }

        methodNode.insnList.setInsnList(insnList);
      }
    }

    ClassWriter classWriter = new ClassWriter(classReader, 2);
    classNode.setClassWriter(classWriter);
    return classWriter.getByteArray();
  }
}
