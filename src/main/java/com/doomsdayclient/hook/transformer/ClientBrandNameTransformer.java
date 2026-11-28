package com.doomsdayclient.hook.transformer;

import com.doomsdayclient.BootstrapContext;
import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.hook.ClassTransformer;
import com.doomsdayclient.hook.HookCallEmitter;
import com.doomsdayclient.hook.HookRegistry;
import com.doomsdayclient.lib.asm.ClassReader;
import com.doomsdayclient.lib.asm.ClassWriter;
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

public final class ClientBrandNameTransformer extends ClassTransformer {
  public ClientBrandNameTransformer(HookRegistry hookRegistry2, DoomsDay doomsDay2) {
    super(
        doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                MinecraftVersion.V1_17, MinecraftVersion.V26_3)
            ? doomsDay2.bootstrapContext.getClassMappings_1_8_().mappedClass49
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
              MinecraftVersion.V1_17, MinecraftVersion.V26_3)
          ? bootstrapContext
              .getMethodMappings_1_8()
              .mappedMethod46
              .matchesString(methodNode.string, methodNode.string2)
          : false)) {
        HookCallEmitter hookCallEmitter72 = super.hookRegistry.hookCallEmitter72;
        InsnList insnList = new InsnList();

        for (AbstractInsnNode index = methodNode.insnList.getAbstractInsnNode();
            index != null;
            index = index.getAbstractInsnNode2()) {
          if (index.getIndex() == 181) {
            FieldInsnNode fieldInsnNode = (FieldInsnNode) index;
            doomsDay2 = super.doomsDay;
            bootstrapContext = super.doomsDay.bootstrapContext;
            if ((doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                    MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                ? bootstrapContext
                    .getFieldMappings_1_8_()
                    .mappedField5
                    .supportsString(fieldInsnNode.string2, fieldInsnNode.string3)
                : false)) {
              if (hookCallEmitter72.isActive()) {
                int intValue = this.computeInt(methodNode, insnList, hookCallEmitter72);
                LabelNode labelNode = new LabelNode();
                insnList.setAbstractInsnNode(new JumpInsnNode(198, labelNode));
                insnList.setAbstractInsnNode(new VarInsnNode(25, intValue));
                insnList.setAbstractInsnNode(new VarInsnNode(25, 0));
                insnList.setAbstractInsnNode(new VarInsnNode(22, 1));
                insnList.setAbstractInsnNode(new VarInsnNode(25, 0));
                doomsDay2 = super.doomsDay;
                BootstrapContext bootstrapContext2 = super.doomsDay.bootstrapContext;
                insnList.setAbstractInsnNode(
                    new FieldInsnNode(
                        180,
                        classNode.string,
                        doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                                MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                            ? bootstrapContext2.getFieldMappings_1_8_()
                                .mappedField6
                                .fieldMappingResolver
                                .string
                            : null,
                        "J"));
                insnList.setAbstractInsnNode(new InsnNode(101));
                insnList.setAbstractInsnNode(new InsnNode(136));
                insnList.setAbstractInsnNode(
                    new MethodInsnNode(
                        184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;"));
                insnList.setAbstractInsnNode(
                    new MethodInsnNode(
                        185,
                        "java/util/function/BiFunction",
                        "apply",
                        "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"));
                insnList.setAbstractInsnNode(new InsnNode(87));
                insnList.setAbstractInsnNode(labelNode);
              } else {
                insnList.setAbstractInsnNode(new VarInsnNode(25, 0));
                insnList.setAbstractInsnNode(new VarInsnNode(25, 1));
                insnList.setHookCallEmitter(hookCallEmitter72);
                LabelNode labelNode2 = new LabelNode();
                insnList.setAbstractInsnNode(new JumpInsnNode(153, labelNode2));
                insnList.setAbstractInsnNode(new InsnNode(177));
                insnList.setAbstractInsnNode(labelNode2);
              }

              methodNode.insnList.applyAbstractInsnNode(index, insnList);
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
}
