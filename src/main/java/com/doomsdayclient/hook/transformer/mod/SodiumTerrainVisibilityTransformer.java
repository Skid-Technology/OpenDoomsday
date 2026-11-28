package com.doomsdayclient.hook.transformer.mod;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.hook.ClassTransformer;
import com.doomsdayclient.hook.HookCallEmitter;
import com.doomsdayclient.hook.HookRegistry;
import com.doomsdayclient.lib.asm.ClassReader;
import com.doomsdayclient.lib.asm.ClassWriter;
import com.doomsdayclient.lib.asm.Type;
import com.doomsdayclient.lib.asm.tree.AbstractInsnNode;
import com.doomsdayclient.lib.asm.tree.ClassNode;
import com.doomsdayclient.lib.asm.tree.InsnList;
import com.doomsdayclient.lib.asm.tree.InsnNode;
import com.doomsdayclient.lib.asm.tree.JumpInsnNode;
import com.doomsdayclient.lib.asm.tree.LabelNode;
import com.doomsdayclient.lib.asm.tree.MethodInsnNode;
import com.doomsdayclient.lib.asm.tree.MethodNode;
import com.doomsdayclient.lib.asm.tree.TypeInsnNode;
import com.doomsdayclient.lib.asm.tree.VarInsnNode;
import com.doomsdayclient.text.StringTable;

public final class SodiumTerrainVisibilityTransformer extends ClassTransformer {
  public SodiumTerrainVisibilityTransformer(HookRegistry hookRegistry2, DoomsDay doomsDay2) {
    super(
        resolveClassMapping(
            false,
            StringTable.STR_ME_JELLYSQUID_MODS_SODIUM_CLIENT_R4,
            StringTable.protectedString129,
            StringTable.STR_NET_CAFFEINEMC_MODS_SODIUM_CLIENT),
        hookRegistry2,
        doomsDay2);
  }

  @Override
  public final byte[] getByteArray(byte[] bytes) {
    ClassReader classReader = new ClassReader(bytes);
    ClassNode classNode = new ClassNode();
    classReader.applyClassVisitor(classNode, 0);

    for (int list12Index = 0; list12Index < classNode.list12.size(); list12Index++) {
      MethodNode methodNode;
      int typeArrayLength =
          Type.getTypeArray((methodNode = (MethodNode) classNode.list12.get(list12Index)).string2)
              .length;
      if (StringTable.STR_SHOULDDRAWSIDE.checkString(methodNode.string) && typeArrayLength == 4) {
        HookCallEmitter hookCallEmitter90 = super.hookRegistry.hookCallEmitter90;

        for (AbstractInsnNode index = methodNode.insnList.getAbstractInsnNode();
            index != null;
            index = index.getAbstractInsnNode2()) {
          if (index.getIndex() == 172) {
            InsnList insnList = new InsnList();
            if (hookCallEmitter90.isActive()) {
              int offset = methodNode.offset;
              insnList.setAbstractInsnNode(new VarInsnNode(54, methodNode.offset));
              methodNode.offset++;
              int intValue = this.findInt(methodNode, insnList, hookCallEmitter90);
              LabelNode labelNode = new LabelNode();
              insnList.setAbstractInsnNode(new JumpInsnNode(198, labelNode));
              insnList.setAbstractInsnNode(new VarInsnNode(25, intValue));
              insnList.setAbstractInsnNode(new InsnNode(8));
              insnList.setAbstractInsnNode(new TypeInsnNode(189, "java/lang/Object"));
              insnList.setAbstractInsnNode(new InsnNode(89));
              insnList.setAbstractInsnNode(new InsnNode(3));
              insnList.setAbstractInsnNode(new VarInsnNode(21, offset));
              insnList.setAbstractInsnNode(
                  new MethodInsnNode(
                      184, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;"));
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
              insnList.setAbstractInsnNode(new VarInsnNode(54, offset));
              insnList.setAbstractInsnNode(labelNode);
              insnList.setAbstractInsnNode(new VarInsnNode(21, offset));
            } else {
              insnList.setAbstractInsnNode(new VarInsnNode(54, methodNode.offset));
              insnList.applyHookCallEmitter(hookCallEmitter90);
              insnList.setAbstractInsnNode(new VarInsnNode(21, methodNode.offset));
              insnList.applyHookCallEmitter(hookCallEmitter90);
              insnList.setAbstractInsnNode(new VarInsnNode(25, 1));
              insnList.applyHookCallEmitter(hookCallEmitter90);
              insnList.setAbstractInsnNode(new VarInsnNode(25, 2));
              insnList.applyHookCallEmitter(hookCallEmitter90);
              insnList.setAbstractInsnNode(new VarInsnNode(25, 3));
              insnList.applyHookCallEmitter(hookCallEmitter90);
              insnList.setAbstractInsnNode(new VarInsnNode(25, 4));
              insnList.applyHookCallEmitter(hookCallEmitter90);
              insnList.setHookCallEmitter(hookCallEmitter90);
            }

            methodNode.insnList.updateAbstractInsnNode(index, insnList);
          }
        }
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
