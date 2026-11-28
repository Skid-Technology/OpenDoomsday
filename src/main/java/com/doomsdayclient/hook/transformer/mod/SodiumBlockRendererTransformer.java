package com.doomsdayclient.hook.transformer.mod;

import com.doomsdayclient.ClientState;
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
import com.doomsdayclient.lib.asm.tree.VarInsnNode;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public final class SodiumBlockRendererTransformer extends ClassTransformer {
  public SodiumBlockRendererTransformer(HookRegistry hookRegistry2, DoomsDay doomsDay2) {
    super(
        resolveClassMapping(
            false,
            StringTable.STR_ME_JELLYSQUID_MODS_SODIUM_CLIENT_R2,
            StringTable.STR_ME_JELLYSQUID_MODS_SODIUM_CLIENT_R5,
            StringTable.STR_NET_CAFFEINEMC_MODS_SODIUM_CLIENT2),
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
      if (StringTable.STR_RENDERMODEL.checkString(methodNode.string) && typeArrayLength >= 2) {
        typeArrayLength =
            methodNode.string2.contains(StringTable.STR_BLOCKRENDERCONTEXT.readString()) ? 0 : 1;
        HookCallEmitter hookCallEmitter89 = super.hookRegistry.hookCallEmitter89;
        InsnList insnList = new InsnList();
        if (hookCallEmitter89.isActive()) {
          int intValue = this.computeInt(methodNode, insnList, hookCallEmitter89);
          LabelNode labelNode = new LabelNode();
          insnList.setAbstractInsnNode(new JumpInsnNode(198, labelNode));
          insnList.setAbstractInsnNode(new VarInsnNode(25, intValue));
          if (typeArrayLength != 0) {
            insnList.setAbstractInsnNode(new VarInsnNode(25, 2));
            insnList.setAbstractInsnNode(new VarInsnNode(25, 3));
          } else {
            insnList.setAbstractInsnNode(new VarInsnNode(25, 1));
            insnList.setAbstractInsnNode(
                new MethodInsnNode(
                    182,
                    StringTable.STR_ME_JELLYSQUID_MODS_SODIUM_CLIENT_R.readString(),
                    StringTable.STR_STATE.readString(),
                    "()L" + getString(super.doomsDay) + ";"));
            insnList.setAbstractInsnNode(new VarInsnNode(25, 1));
            insnList.setAbstractInsnNode(
                new MethodInsnNode(
                    182,
                    StringTable.STR_ME_JELLYSQUID_MODS_SODIUM_CLIENT_R.readString(),
                    StringTable.STR_POS2.readString(),
                    "()L" + findString(super.doomsDay) + ";"));
          }

          insnList.setAbstractInsnNode(
              new MethodInsnNode(
                  185,
                  "java/util/function/BiFunction",
                  "apply",
                  "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"));
          insnList.setAbstractInsnNode(new JumpInsnNode(198, labelNode));
          if (!methodNode.string2.endsWith("I") && !methodNode.string2.endsWith("Z")) {
            if (!methodNode.string2.endsWith("V")) {
              ClientLog.setProtectedCharSeque(
                  new ProtectedStringBuilder(StringTable.STR_WARN_SODIUMBLOCKRENDERER_HAS_BAD_R)
                      .appendString(methodNode.string2));
              hookCallEmitter89.enabled = false;
              return bytes;
            }

            insnList.setAbstractInsnNode(new InsnNode(177));
          } else {
            insnList.setAbstractInsnNode(new InsnNode(3));
            insnList.setAbstractInsnNode(new InsnNode(172));
          }

          insnList.setAbstractInsnNode(labelNode);
        } else {
          if (typeArrayLength != 0) {
            insnList.setAbstractInsnNode(new VarInsnNode(25, 2));
            insnList.setAbstractInsnNode(new VarInsnNode(25, 3));
          } else {
            insnList.setAbstractInsnNode(new VarInsnNode(25, 1));
            insnList.setAbstractInsnNode(
                new MethodInsnNode(
                    182,
                    StringTable.STR_ME_JELLYSQUID_MODS_SODIUM_CLIENT_R.readString(),
                    StringTable.STR_STATE.readString(),
                    "()L" + getString(super.doomsDay) + ";"));
            insnList.setAbstractInsnNode(new VarInsnNode(25, 1));
            insnList.setAbstractInsnNode(
                new MethodInsnNode(
                    182,
                    StringTable.STR_ME_JELLYSQUID_MODS_SODIUM_CLIENT_R.readString(),
                    StringTable.STR_POS2.readString(),
                    "()L" + findString(super.doomsDay) + ";"));
          }

          insnList.setHookCallEmitter(hookCallEmitter89);
          LabelNode labelNode2 = new LabelNode();
          insnList.setAbstractInsnNode(new JumpInsnNode(153, labelNode2));
          if (!methodNode.string2.endsWith("I") && !methodNode.string2.endsWith("Z")) {
            if (!methodNode.string2.endsWith("V")) {
              ClientLog.setProtectedCharSeque(
                  new ProtectedStringBuilder(StringTable.STR_WARN_SODIUMBLOCKRENDERER_HAS_BAD_R)
                      .appendString(methodNode.string2));
              hookCallEmitter89.enabled = false;
              return bytes;
            }

            insnList.setAbstractInsnNode(new InsnNode(177));
          } else {
            insnList.setAbstractInsnNode(new InsnNode(3));
            insnList.setAbstractInsnNode(new InsnNode(172));
          }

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
    return ClientState.running;
  }
}
