package com.doomsdayclient.hook.transformer.mod;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.hook.ClassTransformer;
import com.doomsdayclient.hook.HookCallEmitter;
import com.doomsdayclient.hook.HookRegistry;
import com.doomsdayclient.lib.asm.ClassReader;
import com.doomsdayclient.lib.asm.ClassWriter;
import com.doomsdayclient.lib.asm.Type;
import com.doomsdayclient.lib.asm.tree.ClassNode;
import com.doomsdayclient.lib.asm.tree.FieldInsnNode;
import com.doomsdayclient.lib.asm.tree.InsnList;
import com.doomsdayclient.lib.asm.tree.InsnNode;
import com.doomsdayclient.lib.asm.tree.JumpInsnNode;
import com.doomsdayclient.lib.asm.tree.LabelNode;
import com.doomsdayclient.lib.asm.tree.MethodInsnNode;
import com.doomsdayclient.lib.asm.tree.MethodNode;
import com.doomsdayclient.lib.asm.tree.VarInsnNode;
import com.doomsdayclient.text.StringTable;

public final class IndigoTerrainRenderTransformer extends ClassTransformer {
  public IndigoTerrainRenderTransformer(HookRegistry hookRegistry2, DoomsDay doomsDay2) {
    super(
        resolveClassMapping(
            false,
            StringTable.STR_NET_FABRICMC_FABRIC_IMPL_CLIENT_IN3,
            StringTable.STR_NET_FABRICMC_FABRIC_IMPL_CLIENT_IN4),
        hookRegistry2,
        doomsDay2);
  }

  private static String getString(DoomsDay doomsDay2) {
    if (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_16, MinecraftVersion.V1_16_5)) {
      return doomsDay2.bootstrapContext.getClassMappings_1_16().mappedClass77.string;
    } else {
      return doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_17, MinecraftVersion.V26_3)
          ? doomsDay2.bootstrapContext.getClassMappings_1_8_().mappedClass11.string
          : null;
    }
  }

  private static String findString(DoomsDay doomsDay2) {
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
      MethodNode methodNode;
      int typeArrayLength =
          Type.getTypeArray((methodNode = (MethodNode) classNode.list12.get(list12Index)).string2)
              .length;
      int intValue =
          StringTable.STR_NET_FABRICMC_FABRIC_IMPL_CLIENT_IN4.checkString(classNode.string) ? 1 : 2;
      if (StringTable.STR_BUFFERQUAD.checkString(methodNode.string)
          && typeArrayLength == intValue) {
        HookCallEmitter hookCallEmitter86 = super.hookRegistry.hookCallEmitter86;
        InsnList insnList = new InsnList();
        if (hookCallEmitter86.isActive()) {
          typeArrayLength = this.computeInt(methodNode, insnList, hookCallEmitter86);
          LabelNode labelNode = new LabelNode();
          insnList.setAbstractInsnNode(new JumpInsnNode(198, labelNode));
          insnList.setAbstractInsnNode(new VarInsnNode(25, typeArrayLength));
          insnList.setAbstractInsnNode(new VarInsnNode(25, 0));
          insnList.setAbstractInsnNode(
              new FieldInsnNode(
                  180,
                  classNode.string,
                  StringTable.STR_BLOCKINFO.readString(),
                  StringTable.STR_LNET_FABRICMC_FABRIC_IMPL_CLIENT_I2.readString()));
          insnList.setAbstractInsnNode(
              new FieldInsnNode(
                  180,
                  StringTable.STR_NET_FABRICMC_FABRIC_IMPL_CLIENT_IN6.readString(),
                  StringTable.STR_BLOCKSTATE.readString(),
                  "L" + getString(super.doomsDay) + ";"));
          insnList.setAbstractInsnNode(new VarInsnNode(25, 0));
          insnList.setAbstractInsnNode(
              new FieldInsnNode(
                  180,
                  classNode.string,
                  StringTable.STR_BLOCKINFO.readString(),
                  StringTable.STR_LNET_FABRICMC_FABRIC_IMPL_CLIENT_I2.readString()));
          insnList.setAbstractInsnNode(
              new FieldInsnNode(
                  180,
                  StringTable.STR_NET_FABRICMC_FABRIC_IMPL_CLIENT_IN6.readString(),
                  StringTable.STR_BLOCKPOS.readString(),
                  "L" + findString(super.doomsDay) + ";"));
          insnList.setAbstractInsnNode(
              new MethodInsnNode(
                  185,
                  "java/util/function/BiFunction",
                  "apply",
                  "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"));
          insnList.setAbstractInsnNode(new JumpInsnNode(198, labelNode));
          insnList.setAbstractInsnNode(new InsnNode(177));
          insnList.setAbstractInsnNode(labelNode);
        } else {
          insnList.setAbstractInsnNode(new VarInsnNode(25, 0));
          insnList.setAbstractInsnNode(
              new FieldInsnNode(
                  180,
                  classNode.string,
                  StringTable.STR_BLOCKINFO.readString(),
                  StringTable.STR_LNET_FABRICMC_FABRIC_IMPL_CLIENT_I2.readString()));
          insnList.setAbstractInsnNode(
              new FieldInsnNode(
                  180,
                  StringTable.STR_NET_FABRICMC_FABRIC_IMPL_CLIENT_IN6.readString(),
                  StringTable.STR_BLOCKSTATE.readString(),
                  "L" + getString(super.doomsDay) + ";"));
          insnList.setAbstractInsnNode(new VarInsnNode(25, 0));
          insnList.setAbstractInsnNode(
              new FieldInsnNode(
                  180,
                  classNode.string,
                  StringTable.STR_BLOCKINFO.readString(),
                  StringTable.STR_LNET_FABRICMC_FABRIC_IMPL_CLIENT_I2.readString()));
          insnList.setAbstractInsnNode(
              new FieldInsnNode(
                  180,
                  StringTable.STR_NET_FABRICMC_FABRIC_IMPL_CLIENT_IN6.readString(),
                  StringTable.STR_BLOCKPOS.readString(),
                  "L" + findString(super.doomsDay) + ";"));
          insnList.setHookCallEmitter(hookCallEmitter86);
          LabelNode labelNode2 = new LabelNode();
          insnList.setAbstractInsnNode(new JumpInsnNode(153, labelNode2));
          insnList.setAbstractInsnNode(new InsnNode(177));
          insnList.setAbstractInsnNode(labelNode2);
        }

        methodNode.insnList.setInsnList(insnList);
      }
    }

    ClassWriter classWriter = new ClassWriter(classReader, 2);
    classNode.setClassWriter(classWriter);
    return classWriter.getByteArray();
  }

  @Override
  public final boolean isActive() {
    return (super.doomsDay.clientState.visible && !super.hookRegistry.hookCallEmitter86.enabled);
  }
}
