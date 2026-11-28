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
import com.doomsdayclient.lib.asm.tree.MethodInsnNode;
import com.doomsdayclient.lib.asm.tree.MethodNode;
import com.doomsdayclient.lib.asm.tree.TypeInsnNode;
import com.doomsdayclient.lib.asm.tree.VarInsnNode;

public final class AbstractBlockStateTransformer extends ClassTransformer {
  public AbstractBlockStateTransformer(HookRegistry hookRegistry2, DoomsDay doomsDay2) {
    super(
        doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                MinecraftVersion.V1_9, MinecraftVersion.V1_12_2)
            ? doomsDay2
                .bootstrapContext
                .computeMappingRegistry()
                .classMappingTable
                .getClassMappings_1_12()
                .mappedClass23
            : null,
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
      if ((doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_9, MinecraftVersion.V1_12_2)
          ? bootstrapContext
              .getMethodMappings_1_13()
              .mappedMethod38
              .matchesString(methodNode.string, methodNode.string2)
          : false)) {
        HookCallEmitter hookCallEmitter40 = super.hookRegistry.hookCallEmitter40;
        InsnList insnList = new InsnList();
        if (hookCallEmitter40.isActive()) {
          int intValue = this.findInt(methodNode, insnList, hookCallEmitter40);
          LabelNode labelNode = new LabelNode();
          insnList.setAbstractInsnNode(new JumpInsnNode(198, labelNode));
          insnList.setAbstractInsnNode(new VarInsnNode(25, intValue));
          insnList.setAbstractInsnNode(new InsnNode(7));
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
          insnList.setAbstractInsnNode(new VarInsnNode(25, 3));
          insnList.setAbstractInsnNode(new InsnNode(83));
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
          insnList.setAbstractInsnNode(new TypeInsnNode(192, "java/lang/Boolean"));
          insnList.setAbstractInsnNode(
              new MethodInsnNode(182, "java/lang/Boolean", "booleanValue", "()Z"));
          insnList.setAbstractInsnNode(new InsnNode(172));
          insnList.setAbstractInsnNode(labelNode);
        } else {
          insnList.applyHookCallEmitter(hookCallEmitter40);
          insnList.setAbstractInsnNode(new VarInsnNode(25, 0));
          insnList.applyHookCallEmitter(hookCallEmitter40);
          insnList.setAbstractInsnNode(new VarInsnNode(25, 1));
          insnList.applyHookCallEmitter(hookCallEmitter40);
          insnList.setAbstractInsnNode(new VarInsnNode(25, 2));
          insnList.applyHookCallEmitter(hookCallEmitter40);
          insnList.setAbstractInsnNode(new VarInsnNode(25, 3));
          insnList.applyHookCallEmitter(hookCallEmitter40);
          insnList.setHookCallEmitter(hookCallEmitter40);
          insnList.setAbstractInsnNode(new VarInsnNode(58, methodNode.offset));
          insnList.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
          LabelNode labelNode2 = new LabelNode();
          insnList.setAbstractInsnNode(new JumpInsnNode(198, labelNode2));
          insnList.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
          insnList.setAbstractInsnNode(new TypeInsnNode(192, "java/lang/Boolean"));
          insnList.setAbstractInsnNode(
              new MethodInsnNode(182, "java/lang/Boolean", "booleanValue", "()Z"));
          insnList.setAbstractInsnNode(new InsnNode(172));
          insnList.setAbstractInsnNode(labelNode2);
        }

        methodNode.insnList.setInsnList(insnList);
      } else {
        doomsDay2 = super.doomsDay;
        bootstrapContext = super.doomsDay.bootstrapContext;
        if ((doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                MinecraftVersion.V1_9, MinecraftVersion.V1_12_2)
            ? bootstrapContext
                .getMethodMappings_1_13()
                .mappedMethod59
                .matchesString(methodNode.string, methodNode.string2)
            : false)) {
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
      insnList.setAbstractInsnNode(new VarInsnNode(25, 3));
      insnList.setAbstractInsnNode(new InsnNode(83));
      insnList.setAbstractInsnNode(new InsnNode(89));
      insnList.setAbstractInsnNode(new InsnNode(7));
      insnList.setAbstractInsnNode(new VarInsnNode(25, 4));
      insnList.setAbstractInsnNode(new InsnNode(83));
      insnList.setAbstractInsnNode(new InsnNode(89));
      insnList.setAbstractInsnNode(new InsnNode(8));
      insnList.setAbstractInsnNode(new VarInsnNode(25, 5));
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
      insnList.setAbstractInsnNode(new VarInsnNode(25, 3));
      insnList.applyHookCallEmitter(hookCallEmitter);
      insnList.setAbstractInsnNode(new VarInsnNode(25, 4));
      insnList.applyHookCallEmitter(hookCallEmitter);
      insnList.setAbstractInsnNode(new VarInsnNode(25, 5));
      insnList.applyHookCallEmitter(hookCallEmitter);
      insnList.setHookCallEmitter(hookCallEmitter);
    }

    return insnList;
  }
}
