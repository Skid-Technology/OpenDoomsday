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
import com.doomsdayclient.lib.asm.tree.ClassNode;
import com.doomsdayclient.lib.asm.tree.InsnList;
import com.doomsdayclient.lib.asm.tree.InsnNode;
import com.doomsdayclient.lib.asm.tree.JumpInsnNode;
import com.doomsdayclient.lib.asm.tree.LabelNode;
import com.doomsdayclient.lib.asm.tree.MethodInsnNode;
import com.doomsdayclient.lib.asm.tree.MethodNode;
import com.doomsdayclient.lib.asm.tree.TypeInsnNode;
import com.doomsdayclient.lib.asm.tree.VarInsnNode;

public final class BlockRayTraceTransformer extends ClassTransformer {
  public BlockRayTraceTransformer(HookRegistry hookRegistry2, DoomsDay doomsDay2) {
    super(
        doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
            ? doomsDay2
                .bootstrapContext
                .getMappingRegistry2()
                .classMappingTable
                .getClassMappings_1_13()
                .mappedClass30
            : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                    MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                ? doomsDay2
                    .bootstrapContext
                    .getMappingRegistry5()
                    .classMappingTable
                    .getClassMappings_1_16()
                    .mappedClass23
                : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                        MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                    ? doomsDay2
                        .bootstrapContext
                        .getMappingRegistry17()
                        .classMappingTable
                        .readClassMappings_1_8_()
                        .mappedClass19
                    : null)),
        hookRegistry2,
        doomsDay2);
  }

  private static boolean matchesDoomsDay(DoomsDay doomsDay2, MethodNode methodNode) {
    BootstrapContext bootstrapContext = doomsDay2.bootstrapContext;
    MinecraftVersion minecraftVersion;
    if ((minecraftVersion = doomsDay2.clientState.minecraftVersion)
        .matchesMinecraftVersion(MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
      return bootstrapContext
          .buildMethodMappings_1_1()
          .mappedMethod38
          .matchesString(methodNode.string, methodNode.string2);
    } else {
      return ((minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_17, MinecraftVersion.V26_3))
          && (bootstrapContext
              .getMethodMappings_1_8()
              .mappedMethod12
              .matchesString(methodNode.string, methodNode.string2)));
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
              .matchesMinecraftVersion(MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
          ? bootstrapContext
              .buildMethodMappings_1_1()
              .mappedMethod32
              .matchesString(methodNode.string, methodNode.string2)
          : (minecraftVersion.matchesMinecraftVersion(
                  MinecraftVersion.V1_17, MinecraftVersion.V26_3)
              ? bootstrapContext
                  .getMethodMappings_1_8()
                  .mappedMethod10
                  .matchesString(methodNode.string, methodNode.string2)
              : false))) {
        HookCallEmitter hookCallEmitter42 = super.hookRegistry.hookCallEmitter42;
        InsnList insnList = new InsnList();
        if (hookCallEmitter42.isActive()) {
          int intValue = this.computeInt(methodNode, insnList, hookCallEmitter42);
          LabelNode labelNode = new LabelNode();
          insnList.setAbstractInsnNode(new JumpInsnNode(198, labelNode));
          insnList.setAbstractInsnNode(new VarInsnNode(25, intValue));
          insnList.setAbstractInsnNode(new VarInsnNode(25, 0));
          insnList.setAbstractInsnNode(new InsnNode(1));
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
          insnList.setAbstractInsnNode(new InsnNode(1));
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
                    .mappedMethod45
                    .matchesString(methodNode.string, methodNode.string2)
                : (minecraftVersion2.matchesMinecraftVersion(
                        MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                    ? bootstrapContext
                        .buildMethodMappings_1_1()
                        .mappedMethod37
                        .matchesString(methodNode.string, methodNode.string2)
                    : (minecraftVersion2.matchesMinecraftVersion(
                            MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                        ? bootstrapContext
                            .getMethodMappings_1_8()
                            .mappedMethod11
                            .matchesString(methodNode.string, methodNode.string2)
                        : false)))
            || matchesDoomsDay(super.doomsDay, methodNode)) {
          matchesDoomsDay(super.doomsDay, methodNode);
          HookCallEmitter hookCallEmitter51 = super.hookRegistry.hookCallEmitter51;
          InsnList insnList2 = new InsnList();
          if (hookCallEmitter51.isActive()) {
            int intValue2 = this.findInt(methodNode, insnList2, hookCallEmitter51);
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
            insnList2.setAbstractInsnNode(new InsnNode(89));
            insnList2.setAbstractInsnNode(new InsnNode(5));
            insnList2.setAbstractInsnNode(new VarInsnNode(25, 2));
            insnList2.setAbstractInsnNode(new InsnNode(83));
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
            insnList2.applyHookCallEmitter(hookCallEmitter51);
            insnList2.setAbstractInsnNode(new VarInsnNode(25, 0));
            insnList2.applyHookCallEmitter(hookCallEmitter51);
            insnList2.setAbstractInsnNode(new VarInsnNode(25, 1));
            insnList2.applyHookCallEmitter(hookCallEmitter51);
            insnList2.setAbstractInsnNode(new VarInsnNode(25, 2));
            insnList2.applyHookCallEmitter(hookCallEmitter51);
            insnList2.setAbstractInsnNode(new VarInsnNode(25, 3));
            insnList2.applyHookCallEmitter(hookCallEmitter51);
            insnList2.setAbstractInsnNode(new InsnNode(1));
            insnList2.applyHookCallEmitter(hookCallEmitter51);
            insnList2.setHookCallEmitter(hookCallEmitter51);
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
        }
      }
    }

    ClassWriter classWriter = new ClassWriter(classReader, 2);
    classNode.setClassWriter(classWriter);
    return classWriter.getByteArray();
  }
}
