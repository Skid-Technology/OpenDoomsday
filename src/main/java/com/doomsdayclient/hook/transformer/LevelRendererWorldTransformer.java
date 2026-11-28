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

public final class LevelRendererWorldTransformer extends ClassTransformer {
  public LevelRendererWorldTransformer(HookRegistry hookRegistry2, DoomsDay doomsDay2) {
    super(
        doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
            ? doomsDay2.bootstrapContext.getClassMappings_1_12().mappedClass6
            : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                    MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                ? doomsDay2.bootstrapContext.getClassMappings_1_13().mappedClass5
                : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                        MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                    ? doomsDay2.bootstrapContext.getClassMappings_1_16().mappedClass6
                    : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                            MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                        ? doomsDay2.bootstrapContext.getClassMappings_1_8_().mappedClass5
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
      boolean shouldInjectRenderHook;
      if ((minecraftVersion = doomsDay2.clientState.minecraftVersion)
          .matchesMinecraftVersion(MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        shouldInjectRenderHook =
            bootstrapContext
                .getMethodMappings_1_13()
                .mappedMethod10
                .matchesString(methodNode.string, methodNode.string2);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        shouldInjectRenderHook =
            bootstrapContext
                .getMethodMappings_1_12()
                .mappedMethod2
                .matchesString(methodNode.string, methodNode.string2);
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
        shouldInjectRenderHook =
            !methodNode.string.equals("<init>")
                && !methodNode.string.equals("<clinit>")
                && methodNode.string2.indexOf(90) >= 0;
      } else {
        shouldInjectRenderHook =
            minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                && !methodNode.string.equals("<init>")
                && !methodNode.string.equals("<clinit>")
                && ((methodNode.string2.indexOf(90) >= 0 && methodNode.string2.endsWith("V"))
                    || (minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_21_4)
                        && methodNode.string2.equals("()V")
                        && methodNode.count == 1));
      }

      if (shouldInjectRenderHook) {
        for (int index = methodNode.insnList.getIndex() - 1; index >= 0; index += -1) {
          if (methodNode.insnList.getAbstractInsnNode(index).getIndex() == 177) {
            HookCallEmitter hookCallEmitter5 = super.hookRegistry.hookCallEmitter5;
            InsnList insnList = new InsnList();
            if (hookCallEmitter5.isActive()) {
              int intValue = this.findInt(methodNode, insnList, hookCallEmitter5);
              LabelNode labelNode = new LabelNode();
              insnList.setAbstractInsnNode(new JumpInsnNode(198, labelNode));
              insnList.setAbstractInsnNode(new VarInsnNode(25, intValue));
              insnList.setAbstractInsnNode(new VarInsnNode(25, 0));
              insnList.setAbstractInsnNode(
                  new MethodInsnNode(
                      185,
                      "java/util/function/Function",
                      "apply",
                      "(Ljava/lang/Object;)Ljava/lang/Object;"));
              insnList.setAbstractInsnNode(new InsnNode(87));
              insnList.setAbstractInsnNode(labelNode);
            } else {
              insnList.setAbstractInsnNode(new VarInsnNode(25, 0));
              insnList.setAbstractInsnNode(this.getMethodInsnNode(hookCallEmitter5));
            }

            methodNode.insnList.updateAbstractInsnNode(
                methodNode.insnList.getAbstractInsnNode(index), insnList);
            break;
          }
        }
      }
    }

    ClassWriter classWriter = new ClassWriter(classReader, 2);
    classNode.setClassWriter(classWriter);
    return classWriter.getByteArray();
  }
}
