package com.doomsdayclient.hook.transformer.mod;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.hook.ClassTransformer;
import com.doomsdayclient.hook.HookCallEmitter;
import com.doomsdayclient.hook.HookRegistry;
import com.doomsdayclient.lib.asm.ClassReader;
import com.doomsdayclient.lib.asm.ClassWriter;
import com.doomsdayclient.lib.asm.Type;
import com.doomsdayclient.lib.asm.tree.AbstractInsnNode;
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

public final class IndigoQuadShadingTransformer extends ClassTransformer {
  public IndigoQuadShadingTransformer(HookRegistry hookRegistry2, DoomsDay doomsDay2) {
    super(
        resolveClassMapping(
            doomsDay2.clientState.visible, StringTable.STR_NET_FABRICMC_FABRIC_IMPL_CLIENT_IN2),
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
    int count = 0;

    for (int list12Index = 0; list12Index < classNode.list12.size(); list12Index++) {
      MethodNode methodNode = (MethodNode) classNode.list12.get(list12Index);
      if (StringTable.STR_RENDERQUAD.checkString(methodNode.string)) {
        count++;
      }
    }

    for (int list12Index2 = 0; list12Index2 < classNode.list12.size(); list12Index2++) {
      MethodNode methodNode2;
      int typeArrayLength =
          Type.getTypeArray((methodNode2 = (MethodNode) classNode.list12.get(list12Index2)).string2)
              .length;
      if (StringTable.STR_BUFFERQUAD.checkString(methodNode2.string)
          && StringTable.STR_LNET_FABRICMC_FABRIC_IMPL_CLIENT_I.checkString(methodNode2.string2)) {
        HookCallEmitter hookCallEmitter86 = super.hookRegistry.hookCallEmitter86;
        InsnList insnList = new InsnList();
        int intValue = this.computeInt(methodNode2, insnList, hookCallEmitter86);
        LabelNode labelNode = new LabelNode();
        insnList.setAbstractInsnNode(new JumpInsnNode(198, labelNode));
        insnList.setAbstractInsnNode(new VarInsnNode(25, intValue));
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
        methodNode2.insnList.setInsnList(insnList);
      } else if (StringTable.STR_RENDERQUAD.checkString(methodNode2.string)
          && (typeArrayLength == 2 || count == 1)) {
        HookCallEmitter hookCallEmitter862 = super.hookRegistry.hookCallEmitter86;

        for (AbstractInsnNode index = methodNode2.insnList.getAbstractInsnNode();
            index != null;
            index = index.getAbstractInsnNode2()) {
          if (index instanceof MethodInsnNode) {
            InsnList insnList2 = new InsnList();
            MethodInsnNode methodInsnNode = (MethodInsnNode) index;
            if (StringTable.STR_SHADEQUAD.checkString(methodInsnNode.string2)) {
              if (hookCallEmitter862.isActive()) {
                typeArrayLength = this.computeInt(methodNode2, insnList2, hookCallEmitter862);
                LabelNode labelNode2 = new LabelNode();
                insnList2.setAbstractInsnNode(new JumpInsnNode(198, labelNode2));
                insnList2.setAbstractInsnNode(new VarInsnNode(25, typeArrayLength));
                insnList2.setAbstractInsnNode(new VarInsnNode(25, 0));
                insnList2.setAbstractInsnNode(
                    new FieldInsnNode(
                        180,
                        classNode.string,
                        StringTable.STR_BLOCKINFO.readString(),
                        StringTable.STR_LNET_FABRICMC_FABRIC_IMPL_CLIENT_I2.readString()));
                insnList2.setAbstractInsnNode(
                    new FieldInsnNode(
                        180,
                        StringTable.STR_NET_FABRICMC_FABRIC_IMPL_CLIENT_IN6.readString(),
                        StringTable.STR_BLOCKSTATE.readString(),
                        "L" + getString(super.doomsDay) + ";"));
                insnList2.setAbstractInsnNode(new VarInsnNode(25, 0));
                insnList2.setAbstractInsnNode(
                    new FieldInsnNode(
                        180,
                        classNode.string,
                        StringTable.STR_BLOCKINFO.readString(),
                        StringTable.STR_LNET_FABRICMC_FABRIC_IMPL_CLIENT_I2.readString()));
                insnList2.setAbstractInsnNode(
                    new FieldInsnNode(
                        180,
                        StringTable.STR_NET_FABRICMC_FABRIC_IMPL_CLIENT_IN6.readString(),
                        StringTable.STR_BLOCKPOS.readString(),
                        "L" + findString(super.doomsDay) + ";"));
                insnList2.setAbstractInsnNode(
                    new MethodInsnNode(
                        185,
                        "java/util/function/BiFunction",
                        "apply",
                        "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"));
                insnList2.setAbstractInsnNode(new JumpInsnNode(198, labelNode2));
                insnList2.setAbstractInsnNode(new InsnNode(177));
                insnList2.setAbstractInsnNode(labelNode2);
              } else {
                insnList2.setAbstractInsnNode(new VarInsnNode(25, 0));
                insnList2.setAbstractInsnNode(
                    new FieldInsnNode(
                        180,
                        classNode.string,
                        StringTable.STR_BLOCKINFO.readString(),
                        StringTable.STR_LNET_FABRICMC_FABRIC_IMPL_CLIENT_I2.readString()));
                insnList2.setAbstractInsnNode(
                    new FieldInsnNode(
                        180,
                        StringTable.STR_NET_FABRICMC_FABRIC_IMPL_CLIENT_IN6.readString(),
                        StringTable.STR_BLOCKSTATE.readString(),
                        "L" + getString(super.doomsDay) + ";"));
                insnList2.setAbstractInsnNode(new VarInsnNode(25, 0));
                insnList2.setAbstractInsnNode(
                    new FieldInsnNode(
                        180,
                        classNode.string,
                        StringTable.STR_BLOCKINFO.readString(),
                        StringTable.STR_LNET_FABRICMC_FABRIC_IMPL_CLIENT_I2.readString()));
                insnList2.setAbstractInsnNode(
                    new FieldInsnNode(
                        180,
                        StringTable.STR_NET_FABRICMC_FABRIC_IMPL_CLIENT_IN6.readString(),
                        StringTable.STR_BLOCKPOS.readString(),
                        "L" + findString(super.doomsDay) + ";"));
                insnList2.setHookCallEmitter(hookCallEmitter862);
                LabelNode labelNode3 = new LabelNode();
                insnList2.setAbstractInsnNode(new JumpInsnNode(153, labelNode3));
                insnList2.setAbstractInsnNode(new InsnNode(177));
                insnList2.setAbstractInsnNode(labelNode3);
              }

              methodNode2.insnList.applyAbstractInsnNode(index, insnList2);
              break;
            }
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
    return (super.doomsDay.clientState.visible && !super.hookRegistry.hookCallEmitter86.enabled);
  }
}
