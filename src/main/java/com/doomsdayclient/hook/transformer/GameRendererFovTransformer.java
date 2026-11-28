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

public final class GameRendererFovTransformer extends ClassTransformer {
  public GameRendererFovTransformer(HookRegistry hookRegistry2, DoomsDay doomsDay2) {
    super(
        doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
            ? doomsDay2
                .bootstrapContext
                .computeMappingRegistry()
                .classMappingTable
                .getClassMappings_1_12()
                .mappedClass22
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
              .mappedMethod36
              .matchesString(methodNode.string, methodNode.string2)
          : false)) {
        HookCallEmitter hookCallEmitter38 = super.hookRegistry.hookCallEmitter38;
        InsnList insnList = new InsnList();
        if (hookCallEmitter38.isActive()) {
          int intValue = this.computeInt(methodNode, insnList, hookCallEmitter38);
          LabelNode labelNode = new LabelNode();
          insnList.setAbstractInsnNode(new JumpInsnNode(198, labelNode));
          insnList.setAbstractInsnNode(new VarInsnNode(25, intValue));
          insnList.setAbstractInsnNode(new VarInsnNode(25, 2));
          insnList.setAbstractInsnNode(new VarInsnNode(25, 3));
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
          insnList.setAbstractInsnNode(new TypeInsnNode(192, "[Ljava/lang/Object;"));
          insnList.setAbstractInsnNode(new InsnNode(3));
          insnList.setAbstractInsnNode(new InsnNode(50));
          insnList.setAbstractInsnNode(
              new TypeInsnNode(192, Type.parseType(methodNode.string2).getString()));
          insnList.setAbstractInsnNode(new InsnNode(176));
          insnList.setAbstractInsnNode(labelNode);
        } else {
          insnList.setAbstractInsnNode(new VarInsnNode(25, 2));
          insnList.setAbstractInsnNode(new VarInsnNode(25, 3));
          insnList.setHookCallEmitter(hookCallEmitter38);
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
      }
    }

    ClassWriter classWriter = new ClassWriter(classReader, 2);
    classNode.setClassWriter(classWriter);
    return classWriter.getByteArray();
  }
}
