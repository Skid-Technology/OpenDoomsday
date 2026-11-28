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

public final class LiquidCollisionBoundsTransformer extends ClassTransformer {
  public LiquidCollisionBoundsTransformer(HookRegistry hookRegistry2, DoomsDay doomsDay2) {
    super(
        doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
            ? doomsDay2.bootstrapContext.getClassMappings_1_12().mappedClass11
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
              MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
          ? bootstrapContext
              .getMethodMappings_1_13()
              .mappedMethod29
              .matchesString(methodNode.string, methodNode.string2)
          : false)) {
        InsnList insnList = new InsnList();
        HookCallEmitter hookCallEmitter28 = super.hookRegistry.hookCallEmitter28;
        if (super.hookRegistry.hookCallEmitter28.isActive()) {
          int intValue = this.findInt(methodNode, insnList, hookCallEmitter28);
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
          insnList.setAbstractInsnNode(new TypeInsnNode(192, "[Ljava/lang/Object;"));
          insnList.setAbstractInsnNode(new InsnNode(3));
          insnList.setAbstractInsnNode(new InsnNode(50));
          insnList.setAbstractInsnNode(
              new TypeInsnNode(192, Type.parseType(methodNode.string2).getString()));
          insnList.setAbstractInsnNode(new InsnNode(176));
          insnList.setAbstractInsnNode(labelNode);
        } else {
          insnList.applyHookCallEmitter(hookCallEmitter28);
          insnList.setAbstractInsnNode(new VarInsnNode(25, 0));
          insnList.applyHookCallEmitter(hookCallEmitter28);
          insnList.setAbstractInsnNode(new VarInsnNode(25, 1));
          insnList.applyHookCallEmitter(hookCallEmitter28);
          insnList.setAbstractInsnNode(new VarInsnNode(25, 2));
          insnList.applyHookCallEmitter(hookCallEmitter28);
          insnList.setAbstractInsnNode(new VarInsnNode(25, 3));
          insnList.applyHookCallEmitter(hookCallEmitter28);
          insnList.setHookCallEmitter(hookCallEmitter28);
          insnList.setAbstractInsnNode(new VarInsnNode(58, methodNode.offset));
          insnList.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
          LabelNode labelNode2 = new LabelNode();
          insnList.setAbstractInsnNode(new JumpInsnNode(198, labelNode2));
          insnList.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
          insnList.setAbstractInsnNode(new TypeInsnNode(192, "[Ljava/lang/Object;"));
          insnList.setAbstractInsnNode(new InsnNode(3));
          insnList.setAbstractInsnNode(new InsnNode(50));
          insnList.setAbstractInsnNode(
              new TypeInsnNode(192, Type.parseType(methodNode.string2).getString()));
          insnList.setAbstractInsnNode(new InsnNode(176));
          insnList.setAbstractInsnNode(labelNode2);
        }

        methodNode.insnList.setInsnList(insnList);
      } else {
        doomsDay2 = super.doomsDay;
        bootstrapContext = super.doomsDay.bootstrapContext;
        if (!(doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
            ? bootstrapContext
                .getMethodMappings_1_13()
                .mappedMethod31
                .matchesString(methodNode.string, methodNode.string2)
            : false)) {
          doomsDay2 = super.doomsDay;
          bootstrapContext = super.doomsDay.bootstrapContext;
          if ((doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                  MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
              ? bootstrapContext
                  .getMethodMappings_1_13()
                  .mappedMethod44
                  .matchesString(methodNode.string, methodNode.string2)
              : false)) {
            InsnList insnList2 = new InsnList();
            HookCallEmitter hookCallEmitter48 = super.hookRegistry.hookCallEmitter48;
            if (super.hookRegistry.hookCallEmitter48.isActive()) {
              int intValue2 = this.findInt(methodNode, insnList2, hookCallEmitter48);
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
              insnList2.setAbstractInsnNode(new InsnNode(89));
              insnList2.setAbstractInsnNode(new InsnNode(6));
              insnList2.setAbstractInsnNode(new VarInsnNode(25, 3));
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
              insnList2.setAbstractInsnNode(new TypeInsnNode(192, "java/lang/Boolean"));
              insnList2.setAbstractInsnNode(
                  new MethodInsnNode(182, "java/lang/Boolean", "booleanValue", "()Z"));
              insnList2.setAbstractInsnNode(new InsnNode(172));
              insnList2.setAbstractInsnNode(labelNode3);
            } else {
              insnList2.applyHookCallEmitter(hookCallEmitter48);
              insnList2.setAbstractInsnNode(new VarInsnNode(25, 0));
              insnList2.applyHookCallEmitter(hookCallEmitter48);
              insnList2.setAbstractInsnNode(new VarInsnNode(25, 1));
              insnList2.applyHookCallEmitter(hookCallEmitter48);
              insnList2.setAbstractInsnNode(new VarInsnNode(25, 2));
              insnList2.applyHookCallEmitter(hookCallEmitter48);
              insnList2.setAbstractInsnNode(new VarInsnNode(25, 3));
              insnList2.applyHookCallEmitter(hookCallEmitter48);
              insnList2.setHookCallEmitter(hookCallEmitter48);
              insnList2.setAbstractInsnNode(new VarInsnNode(58, methodNode.offset));
              insnList2.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
              LabelNode labelNode4 = new LabelNode();
              insnList2.setAbstractInsnNode(new JumpInsnNode(198, labelNode4));
              insnList2.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
              insnList2.setAbstractInsnNode(new TypeInsnNode(192, "java/lang/Boolean"));
              insnList2.setAbstractInsnNode(
                  new MethodInsnNode(182, "java/lang/Boolean", "booleanValue", "()Z"));
              insnList2.setAbstractInsnNode(new InsnNode(172));
              insnList2.setAbstractInsnNode(labelNode4);
            }

            methodNode.insnList.setInsnList(insnList2);
          }
        }
      }
    }

    ClassWriter classWriter = new ClassWriter(classReader, 2);
    classNode.setClassWriter(classWriter);
    return classWriter.getByteArray();
  }
}
