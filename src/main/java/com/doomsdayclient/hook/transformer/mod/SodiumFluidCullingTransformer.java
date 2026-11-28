package com.doomsdayclient.hook.transformer.mod;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.hook.ClassTransformer;
import com.doomsdayclient.hook.HookCallEmitter;
import com.doomsdayclient.hook.HookRegistry;
import com.doomsdayclient.hook.transformer.BlockFaceRenderTransformer;
import com.doomsdayclient.lib.asm.ClassReader;
import com.doomsdayclient.lib.asm.ClassWriter;
import com.doomsdayclient.lib.asm.tree.ClassNode;
import com.doomsdayclient.lib.asm.tree.InsnList;
import com.doomsdayclient.lib.asm.tree.InsnNode;
import com.doomsdayclient.lib.asm.tree.JumpInsnNode;
import com.doomsdayclient.lib.asm.tree.LabelNode;
import com.doomsdayclient.lib.asm.tree.MethodInsnNode;
import com.doomsdayclient.lib.asm.tree.MethodNode;
import com.doomsdayclient.lib.asm.tree.TypeInsnNode;
import com.doomsdayclient.lib.asm.tree.VarInsnNode;
import com.doomsdayclient.mapping.MethodMappingResolver;
import com.doomsdayclient.text.StringTable;

public final class SodiumFluidCullingTransformer extends ClassTransformer {
  public SodiumFluidCullingTransformer(HookRegistry hookRegistry2, DoomsDay doomsDay2) {
    super(
        resolveClassMapping(false, StringTable.STR_NET_CAFFEINEMC_MODS_SODIUM_CLIENT3),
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
      if (StringTable.STR_ISFULLBLOCKFLUIDSIDEVISIBLE.checkString(methodNode.string)) {
        HookCallEmitter hookCallEmitter116 = super.hookRegistry.hookCallEmitter116;
        InsnList insnList = new InsnList();
        int intValue = this.computeInt(methodNode, insnList, hookCallEmitter116);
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
        insnList.setAbstractInsnNode(new TypeInsnNode(192, "java/lang/Boolean"));
        insnList.setAbstractInsnNode(
            new MethodInsnNode(182, "java/lang/Boolean", "booleanValue", "()Z"));
        insnList.setAbstractInsnNode(new InsnNode(172));
        insnList.setAbstractInsnNode(labelNode);
        methodNode.insnList.setInsnList(insnList);
      } else if (StringTable.STR_ISFLUIDSIDEEXPOSED.checkString(methodNode.string)
          && StringTable.protectedString3.checkString(methodNode.string2)) {
        HookCallEmitter hookCallEmitter1162 = super.hookRegistry.hookCallEmitter116;
        InsnList insnList2 = new InsnList();
        int intValue2 = this.computeInt(methodNode, insnList2, hookCallEmitter1162);
        LabelNode labelNode2 = new LabelNode();
        insnList2.setAbstractInsnNode(new JumpInsnNode(198, labelNode2));
        insnList2.setAbstractInsnNode(new VarInsnNode(25, intValue2));
        insnList2.setAbstractInsnNode(new VarInsnNode(25, 3));
        insnList2.setAbstractInsnNode(new VarInsnNode(25, 4));
        String text = BlockFaceRenderTransformer.getString(super.doomsDay);
        String text2 = BlockFaceRenderTransformer.findString(super.doomsDay);
        MethodMappingResolver methodMappingResol =
            BlockFaceRenderTransformer.getMethodMappingResol(super.doomsDay);
        MethodMappingResolver methodMappingResol2 =
            BlockFaceRenderTransformer.findMethodMappingResol(super.doomsDay);
        insnList2.setAbstractInsnNode(
            new MethodInsnNode(182, text, methodMappingResol.string, methodMappingResol.string2));
        insnList2.setAbstractInsnNode(
            new MethodInsnNode(
                182, text2, methodMappingResol2.string, methodMappingResol2.string2));
        insnList2.setAbstractInsnNode(new VarInsnNode(25, 4));
        insnList2.setAbstractInsnNode(
            new MethodInsnNode(
                185,
                "java/util/function/BiFunction",
                "apply",
                "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"));
        insnList2.setAbstractInsnNode(new VarInsnNode(58, methodNode.offset));
        insnList2.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
        insnList2.setAbstractInsnNode(new JumpInsnNode(198, labelNode2));
        insnList2.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
        insnList2.setAbstractInsnNode(new TypeInsnNode(192, "java/lang/Boolean"));
        insnList2.setAbstractInsnNode(
            new MethodInsnNode(182, "java/lang/Boolean", "booleanValue", "()Z"));
        insnList2.setAbstractInsnNode(new InsnNode(172));
        insnList2.setAbstractInsnNode(labelNode2);
        methodNode.insnList.setInsnList(insnList2);
      }
    }

    ClassWriter classWriter = new ClassWriter(classReader, 2);
    classNode.setClassWriter(classWriter);
    return classWriter.getByteArray();
  }

  @Override
  public final boolean isActive() {
    return ClientState.running;
  }
}
