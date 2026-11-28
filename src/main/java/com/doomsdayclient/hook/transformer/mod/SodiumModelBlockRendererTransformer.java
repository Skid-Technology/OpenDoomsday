package com.doomsdayclient.hook.transformer.mod;

import com.doomsdayclient.ClientState;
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

public final class SodiumModelBlockRendererTransformer extends ClassTransformer {
  private boolean active;

  public SodiumModelBlockRendererTransformer(HookRegistry hookRegistry2, DoomsDay doomsDay2) {
    super(
        resolveClassMapping(true, StringTable.STR_NET_CAFFEINEMC_MODS_SODIUM_CLIENT4),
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
      if (StringTable.STR_SHOULDDRAWSIDE.checkString(methodNode.string)
          && methodNode.string2.endsWith("Z")) {
        HookCallEmitter hookCallEmitter116 = super.hookRegistry.hookCallEmitter116;
        InsnList insnList = new InsnList();
        int intValue = this.computeInt(methodNode, insnList, hookCallEmitter116);
        LabelNode labelNode = new LabelNode();
        insnList.setAbstractInsnNode(new JumpInsnNode(198, labelNode));
        insnList.setAbstractInsnNode(new VarInsnNode(25, intValue));
        insnList.setAbstractInsnNode(new VarInsnNode(25, 0));
        DoomsDay doomsDay2 = super.doomsDay;
        insnList.setAbstractInsnNode(
            new FieldInsnNode(
                180,
                classNode.string,
                StringTable.STR_POS2.readString(),
                new StringBuilder("L")
                    .append(
                        super.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
                                MinecraftVersion.V1_16, MinecraftVersion.V1_16_5)
                            ? doomsDay2.bootstrapContext.getClassMappings_1_16()
                                .mappedClass76
                                .string
                            : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                                    MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                                ? doomsDay2.bootstrapContext.getClassMappings_1_8_()
                                    .mappedClass13
                                    .string
                                : null))
                    .append(";")
                    .toString()));
        insnList.setAbstractInsnNode(new VarInsnNode(25, 1));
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
        this.active = true;
      }
    }

    ClassWriter classWriter = new ClassWriter(classReader, 2);
    classNode.setClassWriter(classWriter);
    return classWriter.getByteArray();
  }

  @Override
  public final boolean isActive() {
    return (ClientState.running && !this.active);
  }
}
