package com.doomsdayclient.hook.transformer.mod;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.hook.ClassTransformer;
import com.doomsdayclient.hook.HookCallEmitter;
import com.doomsdayclient.hook.HookRegistry;
import com.doomsdayclient.lib.asm.ClassReader;
import com.doomsdayclient.lib.asm.ClassWriter;
import com.doomsdayclient.lib.asm.tree.ClassNode;
import com.doomsdayclient.lib.asm.tree.FieldInsnNode;
import com.doomsdayclient.lib.asm.tree.InsnList;
import com.doomsdayclient.lib.asm.tree.InsnNode;
import com.doomsdayclient.lib.asm.tree.JumpInsnNode;
import com.doomsdayclient.lib.asm.tree.LabelNode;
import com.doomsdayclient.lib.asm.tree.MethodInsnNode;
import com.doomsdayclient.lib.asm.tree.MethodNode;
import com.doomsdayclient.lib.asm.tree.TypeInsnNode;
import com.doomsdayclient.lib.asm.tree.VarInsnNode;
import com.doomsdayclient.text.StringTable;

public final class IndigoBlockCullingTransformer extends ClassTransformer {
  public IndigoBlockCullingTransformer(HookRegistry hookRegistry2, DoomsDay doomsDay2) {
    super(
        resolveClassMapping(
            doomsDay2.clientState.visible, StringTable.STR_NET_FABRICMC_FABRIC_IMPL_CLIENT_IN5),
        hookRegistry2,
        doomsDay2);
  }

  private static String getString(DoomsDay doomsDay2) {
    if (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_16, MinecraftVersion.V1_16_5)) {
      return doomsDay2.bootstrapContext.getClassMappings_1_16().mappedClass76.string;
    } else {
      return doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_17, MinecraftVersion.V26_3)
          ? doomsDay2.bootstrapContext.getClassMappings_1_8_().mappedClass13.string
          : null;
    }
  }

  @Override
  public final byte[] getByteArray(byte[] bytes) {
    ClassReader classReader = new ClassReader(bytes);
    ClassNode classNode = new ClassNode();
    classReader.applyClassVisitor(classNode, 0);

    for (int list12Index = 0; list12Index < classNode.list12.size(); list12Index++) {
      MethodNode methodNode = (MethodNode) classNode.list12.get(list12Index);
      StringTable.STR_RENDERQUAD.checkString(methodNode.string);
    }

    for (int list12Index2 = 0; list12Index2 < classNode.list12.size(); list12Index2++) {
      MethodNode methodNode2 = (MethodNode) classNode.list12.get(list12Index2);
      if (StringTable.STR_TRANSFORM2.checkString(methodNode2.string)
          && StringTable.STR_LNET_FABRICMC_FABRIC_API_CLIENT_RE.checkString(methodNode2.string2)) {
        HookCallEmitter hookCallEmitter86 = super.hookRegistry.hookCallEmitter86;
        InsnList insnList = new InsnList();
        int intValue = this.computeInt(methodNode2, insnList, hookCallEmitter86);
        LabelNode labelNode = new LabelNode();
        insnList.setAbstractInsnNode(new JumpInsnNode(198, labelNode));
        insnList.setAbstractInsnNode(new VarInsnNode(25, intValue));
        insnList.setAbstractInsnNode(new VarInsnNode(25, 0));
        DoomsDay doomsDay2 = super.doomsDay;
        insnList.setAbstractInsnNode(
            new FieldInsnNode(
                180,
                classNode.string,
                StringTable.STR_BLOCKSTATE.readString(),
                new StringBuilder("L")
                    .append(
                        super.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
                                MinecraftVersion.V1_16, MinecraftVersion.V1_16_5)
                            ? doomsDay2.bootstrapContext.getClassMappings_1_16()
                                .mappedClass77
                                .string
                            : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                                    MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                                ? doomsDay2.bootstrapContext.getClassMappings_1_8_()
                                    .mappedClass11
                                    .string
                                : null))
                    .append(";")
                    .toString()));
        insnList.setAbstractInsnNode(new VarInsnNode(25, 0));
        insnList.setAbstractInsnNode(
            new FieldInsnNode(
                180,
                classNode.string,
                StringTable.STR_POS2.readString(),
                "L" + getString(super.doomsDay) + ";"));
        insnList.setAbstractInsnNode(
            new MethodInsnNode(
                185,
                "java/util/function/BiFunction",
                "apply",
                "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"));
        insnList.setAbstractInsnNode(new JumpInsnNode(198, labelNode));
        insnList.setAbstractInsnNode(new InsnNode(3));
        insnList.setAbstractInsnNode(new InsnNode(172));
        insnList.setAbstractInsnNode(labelNode);
        methodNode2.insnList.setInsnList(insnList);
      } else if (StringTable.STR_SHOULDCULLFACE.checkString(methodNode2.string)
          && methodNode2.string2.endsWith("Z")) {
        HookCallEmitter hookCallEmitter116 = super.hookRegistry.hookCallEmitter116;
        InsnList insnList2 = new InsnList();
        int intValue2 = this.computeInt(methodNode2, insnList2, hookCallEmitter116);
        LabelNode labelNode2 = new LabelNode();
        insnList2.setAbstractInsnNode(new JumpInsnNode(198, labelNode2));
        insnList2.setAbstractInsnNode(new VarInsnNode(25, intValue2));
        insnList2.setAbstractInsnNode(new VarInsnNode(25, 0));
        insnList2.setAbstractInsnNode(
            new FieldInsnNode(
                180,
                classNode.string,
                StringTable.STR_POS2.readString(),
                "L" + getString(super.doomsDay) + ";"));
        insnList2.setAbstractInsnNode(new VarInsnNode(25, 1));
        insnList2.setAbstractInsnNode(
            new MethodInsnNode(
                185,
                "java/util/function/BiFunction",
                "apply",
                "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"));
        insnList2.setAbstractInsnNode(new VarInsnNode(58, methodNode2.offset));
        insnList2.setAbstractInsnNode(new VarInsnNode(25, methodNode2.offset));
        insnList2.setAbstractInsnNode(new JumpInsnNode(198, labelNode2));
        insnList2.setAbstractInsnNode(new VarInsnNode(25, methodNode2.offset));
        insnList2.setAbstractInsnNode(new TypeInsnNode(192, "java/lang/Boolean"));
        insnList2.setAbstractInsnNode(
            new MethodInsnNode(182, "java/lang/Boolean", "booleanValue", "()Z"));
        LabelNode labelNode3 = new LabelNode();
        insnList2.setAbstractInsnNode(new JumpInsnNode(153, labelNode3));
        insnList2.setAbstractInsnNode(new InsnNode(3));
        insnList2.setAbstractInsnNode(new InsnNode(172));
        insnList2.setAbstractInsnNode(labelNode3);
        insnList2.setAbstractInsnNode(new InsnNode(4));
        insnList2.setAbstractInsnNode(new InsnNode(172));
        insnList2.setAbstractInsnNode(labelNode2);
        methodNode2.insnList.setInsnList(insnList2);
      }
    }

    ClassWriter classWriter = new ClassWriter(classReader, 2);
    classNode.setClassWriter(classWriter);
    return classWriter.getByteArray();
  }

  @Override
  public final boolean isActive() {
    return (super.doomsDay.clientState.visible
        && !super.hookRegistry.hookCallEmitter86.enabled
        && MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V26_1));
  }
}
