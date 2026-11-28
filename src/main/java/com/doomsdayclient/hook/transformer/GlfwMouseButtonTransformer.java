package com.doomsdayclient.hook.transformer;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.hook.ClassTransformer;
import com.doomsdayclient.hook.HookCallEmitter;
import com.doomsdayclient.hook.HookRegistry;
import com.doomsdayclient.input.KeyboardDevice;
import com.doomsdayclient.input.MouseDevice;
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
import com.doomsdayclient.text.StringTable;

public final class GlfwMouseButtonTransformer extends ClassTransformer {
  public GlfwMouseButtonTransformer(HookRegistry hookRegistry2, DoomsDay doomsDay2) {
    super(resolveClassMapping(true, StringTable.STR_ORG_LWJGL_GLFW_GLFW), hookRegistry2, doomsDay2);
  }

  @Override
  public final byte[] getByteArray(byte[] bytes) {
    ClassReader classReader = new ClassReader(bytes);
    ClassNode classNode = new ClassNode();
    classReader.applyClassVisitor(classNode, 0);

    for (int list12Index = 0; list12Index < classNode.list12.size(); list12Index++) {
      MethodNode methodNode = (MethodNode) classNode.list12.get(list12Index);
      if (StringTable.STR_GLFWGETKEY.checkString(methodNode.string)) {
        HookCallEmitter hookCallEmitter108 = super.hookRegistry.hookCallEmitter108;
        InsnList insnList = new InsnList();
        int intValue = this.findInt(methodNode, insnList, hookCallEmitter108);
        LabelNode labelNode = new LabelNode();
        insnList.setAbstractInsnNode(new JumpInsnNode(198, labelNode));
        insnList.setAbstractInsnNode(new VarInsnNode(25, intValue));
        insnList.setAbstractInsnNode(new VarInsnNode(21, 2));
        insnList.setAbstractInsnNode(
            new MethodInsnNode(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;"));
        insnList.setAbstractInsnNode(
            new MethodInsnNode(
                185,
                "java/util/function/Function",
                "apply",
                "(Ljava/lang/Object;)Ljava/lang/Object;"));
        insnList.setAbstractInsnNode(new TypeInsnNode(192, "java/lang/Integer"));
        insnList.setAbstractInsnNode(new VarInsnNode(58, methodNode.offset));
        insnList.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
        insnList.setAbstractInsnNode(new JumpInsnNode(198, labelNode));
        insnList.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
        insnList.setAbstractInsnNode(
            new MethodInsnNode(182, "java/lang/Integer", "intValue", "()I"));
        insnList.setAbstractInsnNode(new InsnNode(172));
        insnList.setAbstractInsnNode(labelNode);
        methodNode.insnList.setInsnList(insnList);
        KeyboardDevice.applyNativeBridge(null, 0L, 0L);
      } else if (StringTable.STR_GLFWGETMOUSEBUTTON.checkString(methodNode.string)) {
        HookCallEmitter hookCallEmitter107 = super.hookRegistry.hookCallEmitter107;
        InsnList insnList2 = new InsnList();
        int intValue2 = this.findInt(methodNode, insnList2, hookCallEmitter107);
        LabelNode labelNode2 = new LabelNode();
        insnList2.setAbstractInsnNode(new JumpInsnNode(198, labelNode2));
        insnList2.setAbstractInsnNode(new VarInsnNode(25, intValue2));
        insnList2.setAbstractInsnNode(new VarInsnNode(21, 2));
        insnList2.setAbstractInsnNode(
            new MethodInsnNode(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;"));
        insnList2.setAbstractInsnNode(
            new MethodInsnNode(
                185,
                "java/util/function/Function",
                "apply",
                "(Ljava/lang/Object;)Ljava/lang/Object;"));
        insnList2.setAbstractInsnNode(new TypeInsnNode(192, "java/lang/Integer"));
        insnList2.setAbstractInsnNode(new VarInsnNode(58, methodNode.offset));
        insnList2.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
        insnList2.setAbstractInsnNode(new JumpInsnNode(198, labelNode2));
        insnList2.setAbstractInsnNode(new VarInsnNode(25, methodNode.offset));
        insnList2.setAbstractInsnNode(
            new MethodInsnNode(182, "java/lang/Integer", "intValue", "()I"));
        insnList2.setAbstractInsnNode(new InsnNode(172));
        insnList2.setAbstractInsnNode(labelNode2);
        methodNode.insnList.setInsnList(insnList2);
        MouseDevice.applyNativeBridge(null, 0L, 0L);
      } else {
        StringTable.STR_GLFWSWAPBUFFERS.checkString(methodNode.string);
      }
    }

    ClassWriter classWriter = new ClassWriter(classReader, 2);
    classNode.setClassWriter(classWriter);
    return classWriter.getByteArray();
  }
}
