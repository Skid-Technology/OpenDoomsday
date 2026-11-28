package com.doomsdayclient.hook.transformer;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.hook.ClassTransformer;
import com.doomsdayclient.hook.HookCallEmitter;
import com.doomsdayclient.hook.HookRegistry;
import com.doomsdayclient.lib.asm.ClassReader;
import com.doomsdayclient.lib.asm.ClassWriter;
import com.doomsdayclient.lib.asm.tree.AbstractInsnNode;
import com.doomsdayclient.lib.asm.tree.ClassNode;
import com.doomsdayclient.lib.asm.tree.InsnList;
import com.doomsdayclient.lib.asm.tree.InsnNode;
import com.doomsdayclient.lib.asm.tree.JumpInsnNode;
import com.doomsdayclient.lib.asm.tree.LabelNode;
import com.doomsdayclient.lib.asm.tree.LdcInsnNode;
import com.doomsdayclient.lib.asm.tree.MethodInsnNode;
import com.doomsdayclient.lib.asm.tree.MethodNode;
import com.doomsdayclient.lib.asm.tree.VarInsnNode;
import com.doomsdayclient.mapping.MethodMappingResolver;
import com.doomsdayclient.text.StringTable;

public final class WorldFeatureSubmitTransformer extends ClassTransformer {
  public WorldFeatureSubmitTransformer(HookRegistry hookRegistry2, DoomsDay doomsDay2) {
    super(
        doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
            ? doomsDay2.bootstrapContext.getClassMappings_1_12().mappedClass69
            : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                    MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                ? doomsDay2.bootstrapContext.getClassMappings_1_13().mappedClass70
                : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                        MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                    ? doomsDay2.bootstrapContext.getClassMappings_1_16().mappedClass33
                    : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                            MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                        ? doomsDay2.bootstrapContext.getClassMappings_1_8_().mappedClass44
                        : null))),
        hookRegistry2,
        doomsDay2);
  }

  private String getString() {
    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_8, MinecraftVersion.V1_21_8)) {
      return "entities";
    } else {
      return MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_21_9, MinecraftVersion.V1_21_11)
          ? StringTable.STR_SUBMITENTITIES.readString()
          : StringTable.STR_SUBMITFEATURES.readString();
    }
  }

  @Override
  public final byte[] getByteArray(byte[] bytes) {
    super.hookRegistry.hookCallEmitter81.enabled = false;
    super.hookRegistry.hookCallEmitter82.enabled = false;
    ClassReader classReader = new ClassReader(bytes);
    ClassNode classNode = new ClassNode();
    classReader.applyClassVisitor(classNode, 0);
    MethodMappingResolver methodMappingResolver = null;

    for (int list12Index = 0; list12Index < classNode.list12.size(); list12Index++) {
      MethodNode methodNode;
      for (AbstractInsnNode index =
              (methodNode = (MethodNode) classNode.list12.get(list12Index))
                  .insnList.getAbstractInsnNode();
          index != null;
          index = index.getAbstractInsnNode2()) {
        if (index instanceof LdcInsnNode && ((LdcInsnNode) index).object.equals(this.getString())) {
          methodMappingResolver = new MethodMappingResolver(methodNode.string, methodNode.string2);
          break;
        }
      }

      if (methodMappingResolver != null) {
        break;
      }
    }

    for (int list12Index2 = 0; list12Index2 < classNode.list12.size(); list12Index2++) {
      MethodNode methodNode2 = (MethodNode) classNode.list12.get(list12Index2);
      if (methodMappingResolver.matchesString(methodNode2.string, methodNode2.string2)) {
        byte byteValue = 0;
        boolean flag =
            MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V26_2);

        for (AbstractInsnNode index2 = methodNode2.insnList.getAbstractInsnNode();
            index2 != null;
            index2 = index2.getAbstractInsnNode2()) {
          if (!(index2 instanceof LdcInsnNode)) {
            if (index2 instanceof MethodInsnNode) {
              HookCallEmitter hookCallEmitter82 = super.hookRegistry.hookCallEmitter82;
              if (byteValue != 0 && !hookCallEmitter82.enabled) {
                methodNode2.insnList.applyAbstractInsnNode(
                    index2, this.createInsnList(methodNode2, hookCallEmitter82));
              }
            }
          } else {
            LdcInsnNode ldcInsnNode;
            if (!(ldcInsnNode = (LdcInsnNode) index2).object.equals(this.getString())) {
              if (flag && ldcInsnNode.object.equals(StringTable.STR_PREPAREFEATURES.readString())) {
                HookCallEmitter hookCallEmitter822 = super.hookRegistry.hookCallEmitter82;
                if (!super.hookRegistry.hookCallEmitter82.enabled) {
                  methodNode2.insnList.updateAbstractInsnNode(
                      index2.getAbstractInsnNode(),
                      this.createInsnList(methodNode2, hookCallEmitter822));
                }
              } else if (!flag
                  && ldcInsnNode.object.equals(
                      MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
                              MinecraftVersion.V1_8, MinecraftVersion.V1_21_8)
                          ? "blockentities"
                          : (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
                                  MinecraftVersion.V1_21_9, MinecraftVersion.V1_21_11)
                              ? StringTable.STR_SUBMITBLOCKENTITIES.readString()
                              : StringTable.STR_RENDERSOLIDFEATURES.readString()))) {
                byteValue = 1;
              }
            } else {
              AbstractInsnNode abstractInsnNode2 = index2;

              while (!(abstractInsnNode2 instanceof MethodInsnNode)) {
                abstractInsnNode2 = abstractInsnNode2.getAbstractInsnNode2();
              }

              HookCallEmitter hookCallEmitter81 = super.hookRegistry.hookCallEmitter81;
              if (!super.hookRegistry.hookCallEmitter81.enabled) {
                InsnList insnList = new InsnList();
                if (hookCallEmitter81.isActive()) {
                  int intValue = this.findInt(methodNode2, insnList, hookCallEmitter81);
                  LabelNode labelNode = new LabelNode();
                  insnList.setAbstractInsnNode(new JumpInsnNode(198, labelNode));
                  insnList.setAbstractInsnNode(new VarInsnNode(25, intValue));
                  insnList.setAbstractInsnNode(new InsnNode(1));
                  insnList.setAbstractInsnNode(
                      new MethodInsnNode(
                          185,
                          "java/util/function/Function",
                          "apply",
                          "(Ljava/lang/Object;)Ljava/lang/Object;"));
                  insnList.setAbstractInsnNode(new InsnNode(87));
                  insnList.setAbstractInsnNode(labelNode);
                } else {
                  insnList.setAbstractInsnNode(new InsnNode(1));
                  insnList.setHookCallEmitter(hookCallEmitter81);
                }

                methodNode2.insnList.applyAbstractInsnNode(abstractInsnNode2, insnList);
              }
            }
          }
        }
      }
    }

    ClassWriter classWriter = new ClassWriter(classReader, 2);
    classNode.setClassWriter(classWriter);
    return classWriter.getByteArray();
  }

  private InsnList createInsnList(MethodNode methodNode, HookCallEmitter hookCallEmitter) {
    InsnList insnList = new InsnList();
    if (hookCallEmitter.isActive()) {
      int intValue = this.findInt(methodNode, insnList, hookCallEmitter);
      LabelNode labelNode = new LabelNode();
      insnList.setAbstractInsnNode(new JumpInsnNode(198, labelNode));
      insnList.setAbstractInsnNode(new VarInsnNode(25, intValue));
      insnList.setAbstractInsnNode(new InsnNode(1));
      insnList.setAbstractInsnNode(
          new MethodInsnNode(
              185,
              "java/util/function/Function",
              "apply",
              "(Ljava/lang/Object;)Ljava/lang/Object;"));
      insnList.setAbstractInsnNode(new InsnNode(87));
      insnList.setAbstractInsnNode(labelNode);
    } else {
      insnList.setAbstractInsnNode(new InsnNode(1));
      insnList.setHookCallEmitter(hookCallEmitter);
    }

    return insnList;
  }
}
