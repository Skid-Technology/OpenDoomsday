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
import com.doomsdayclient.lib.asm.tree.InsnList;
import com.doomsdayclient.lib.asm.tree.InsnNode;
import com.doomsdayclient.lib.asm.tree.JumpInsnNode;
import com.doomsdayclient.lib.asm.tree.LabelNode;
import com.doomsdayclient.lib.asm.tree.LdcInsnNode;
import com.doomsdayclient.lib.asm.tree.MethodInsnNode;
import com.doomsdayclient.lib.asm.tree.MethodNode;
import com.doomsdayclient.lib.asm.tree.TypeInsnNode;
import com.doomsdayclient.lib.asm.tree.VarInsnNode;
import com.doomsdayclient.mapping.MethodMappingResolver;
import com.doomsdayclient.text.StringTable;

public final class BlockFaceRenderTransformer extends ClassTransformer {
  public BlockFaceRenderTransformer(HookRegistry hookRegistry2, DoomsDay doomsDay2) {
    super(
        doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
            ? doomsDay2.bootstrapContext.getClassMappings_1_12().mappedClass26
            : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                    MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                ? doomsDay2.bootstrapContext.getClassMappings_1_13().mappedClass27
                : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                        MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                    ? doomsDay2.bootstrapContext.getClassMappings_1_16().mappedClass22
                    : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                            MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                        ? doomsDay2.bootstrapContext.getClassMappings_1_8_().mappedClass16
                        : null))),
        hookRegistry2,
        doomsDay2);
  }

  @Override
  public final byte[] getByteArray(byte[] bytes) {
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
        LdcInsnNode ldcInsnNode;
        if (index instanceof LdcInsnNode
            && ((ldcInsnNode = (LdcInsnNode) index).object.equals("Tesselating block model")
                || ldcInsnNode.object.equals("Block model being tesselated"))) {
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
      if (methodMappingResolver == null
          || !methodMappingResolver.matchesString(methodNode2.string, methodNode2.string2)) {
        DoomsDay doomsDay2 = super.doomsDay;
        BootstrapContext bootstrapContext = super.doomsDay.bootstrapContext;
        MinecraftVersion minecraftVersion;
        if (!((minecraftVersion = doomsDay2.clientState.minecraftVersion)
                .matchesMinecraftVersion(MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
            ? bootstrapContext
                .getMethodMappings_1_13()
                .mappedMethod41
                .matchesString(methodNode2.string, methodNode2.string2)
            : (minecraftVersion.matchesMinecraftVersion(
                    MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                ? bootstrapContext
                    .getMethodMappings_1_12()
                    .mappedMethod38
                    .matchesString(methodNode2.string, methodNode2.string2)
                : (minecraftVersion.matchesMinecraftVersion(
                        MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                    ? bootstrapContext
                        .buildMethodMappings_1_1()
                        .mappedMethod31
                        .matchesString(methodNode2.string, methodNode2.string2)
                    : (minecraftVersion.matchesMinecraftVersion(
                            MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                        ? bootstrapContext
                            .getMethodMappings_1_8()
                            .mappedMethod9
                            .matchesString(methodNode2.string, methodNode2.string2)
                        : false))))) {
          if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V26_1)
              && StringTable.STR_SHOULDRENDERFACE2.checkString(methodNode2.string)) {
            HookCallEmitter hookCallEmitter116 = super.hookRegistry.hookCallEmitter116;
            LabelNode labelNode = new LabelNode();
            InsnList insnList = new InsnList();
            int intValue = this.computeInt(methodNode2, insnList, hookCallEmitter116);
            insnList.setAbstractInsnNode(new JumpInsnNode(198, labelNode));
            insnList.setAbstractInsnNode(new VarInsnNode(25, intValue));
            insnList.setAbstractInsnNode(new VarInsnNode(25, 4));
            insnList.setAbstractInsnNode(new VarInsnNode(25, 3));
            String text = getString(super.doomsDay);
            String text2 = findString(super.doomsDay);
            MethodMappingResolver methodMappingResol = getMethodMappingResol(super.doomsDay);
            MethodMappingResolver methodMappingResol2 = findMethodMappingResol(super.doomsDay);
            insnList.setAbstractInsnNode(
                new MethodInsnNode(
                    182, text, methodMappingResol.string, methodMappingResol.string2));
            insnList.setAbstractInsnNode(
                new MethodInsnNode(
                    182, text2, methodMappingResol2.string, methodMappingResol2.string2));
            insnList.setAbstractInsnNode(new VarInsnNode(25, 3));
            insnList.setAbstractInsnNode(
                new MethodInsnNode(
                    185,
                    "java/util/function/BiFunction",
                    "apply",
                    "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"));
            insnList.setAbstractInsnNode(new VarInsnNode(58, methodNode2.offset));
            insnList.setAbstractInsnNode(new VarInsnNode(25, methodNode2.offset));
            insnList.setAbstractInsnNode(new JumpInsnNode(198, labelNode));
            insnList.setAbstractInsnNode(new VarInsnNode(25, methodNode2.offset));
            insnList.setAbstractInsnNode(new TypeInsnNode(192, "java/lang/Boolean"));
            insnList.setAbstractInsnNode(
                new MethodInsnNode(182, "java/lang/Boolean", "booleanValue", "()Z"));
            insnList.setAbstractInsnNode(new InsnNode(172));
            insnList.setAbstractInsnNode(labelNode);
            methodNode2.insnList.setInsnList(insnList);
          }
          continue;
        }
      }

      HookCallEmitter hookCallEmitter43 = super.hookRegistry.hookCallEmitter43;
      InsnList insnList2 = new InsnList();
      if (hookCallEmitter43.isActive()) {
        LabelNode labelNode2 = new LabelNode();
        int intValue2 = this.computeInt(methodNode2, insnList2, hookCallEmitter43);
        insnList2.setAbstractInsnNode(new JumpInsnNode(198, labelNode2));
        insnList2.setAbstractInsnNode(new VarInsnNode(25, intValue2));
        if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V26_1)) {
          insnList2.setAbstractInsnNode(new VarInsnNode(25, 7));
          insnList2.setAbstractInsnNode(new VarInsnNode(25, 6));
        } else {
          insnList2.setAbstractInsnNode(new VarInsnNode(25, 3));
          insnList2.setAbstractInsnNode(new VarInsnNode(25, 4));
        }

        insnList2.setAbstractInsnNode(
            new MethodInsnNode(
                185,
                "java/util/function/BiFunction",
                "apply",
                "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"));
        insnList2.setAbstractInsnNode(new VarInsnNode(58, methodNode2.offset));
        insnList2.setAbstractInsnNode(new VarInsnNode(25, methodNode2.offset));
        insnList2.setAbstractInsnNode(new VarInsnNode(25, intValue2));
        LabelNode labelNode3 = new LabelNode();
        insnList2.setAbstractInsnNode(new JumpInsnNode(166, labelNode3));
        if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V26_1)) {
          insnList2.setAbstractInsnNode(new InsnNode(177));
          insnList2.setAbstractInsnNode(labelNode3);
        } else {
          if (super.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_19)) {
            insnList2.setAbstractInsnNode(new InsnNode(177));
          } else {
            insnList2.setAbstractInsnNode(new InsnNode(3));
            insnList2.setAbstractInsnNode(new InsnNode(172));
          }

          insnList2.setAbstractInsnNode(labelNode3);
          insnList2.setAbstractInsnNode(new VarInsnNode(25, methodNode2.offset));
          insnList2.setAbstractInsnNode(new JumpInsnNode(198, labelNode2));
          insnList2.setAbstractInsnNode(new VarInsnNode(25, methodNode2.offset));
          insnList2.setAbstractInsnNode(new TypeInsnNode(192, "java/lang/Boolean"));
          insnList2.setAbstractInsnNode(
              new MethodInsnNode(182, "java/lang/Boolean", "booleanValue", "()Z"));
          if (super.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_15)) {
            insnList2.setAbstractInsnNode(new VarInsnNode(54, 7));
          } else {
            insnList2.setAbstractInsnNode(new VarInsnNode(54, 6));
          }
        }

        insnList2.setAbstractInsnNode(labelNode2);
      } else {
        insnList2.applyHookCallEmitter(hookCallEmitter43);
        insnList2.setAbstractInsnNode(new VarInsnNode(25, 0));
        insnList2.applyHookCallEmitter(hookCallEmitter43);
        insnList2.setAbstractInsnNode(new VarInsnNode(25, 1));
        insnList2.applyHookCallEmitter(hookCallEmitter43);
        insnList2.setAbstractInsnNode(new VarInsnNode(25, 2));
        insnList2.applyHookCallEmitter(hookCallEmitter43);
        insnList2.setAbstractInsnNode(new VarInsnNode(25, 3));
        insnList2.applyHookCallEmitter(hookCallEmitter43);
        insnList2.setAbstractInsnNode(new VarInsnNode(25, 4));
        insnList2.applyHookCallEmitter(hookCallEmitter43);
        if (super.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
            MinecraftVersion.V1_15)) {
          insnList2.setAbstractInsnNode(new VarInsnNode(25, 6));
          insnList2.applyHookCallEmitter(hookCallEmitter43);
          insnList2.setAbstractInsnNode(new VarInsnNode(21, 7));
        } else {
          insnList2.setAbstractInsnNode(new VarInsnNode(25, 5));
          insnList2.applyHookCallEmitter(hookCallEmitter43);
          insnList2.setAbstractInsnNode(new VarInsnNode(21, 6));
        }

        insnList2.applyHookCallEmitter(hookCallEmitter43);
        insnList2.setHookCallEmitter(hookCallEmitter43);
        insnList2.setAbstractInsnNode(new VarInsnNode(58, methodNode2.offset));
        insnList2.setAbstractInsnNode(new VarInsnNode(25, methodNode2.offset));
        LabelNode labelNode4 = new LabelNode();
        insnList2.setAbstractInsnNode(new JumpInsnNode(199, labelNode4));
        if (super.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
            MinecraftVersion.V1_19)) {
          insnList2.setAbstractInsnNode(new InsnNode(177));
        } else {
          insnList2.setAbstractInsnNode(new InsnNode(3));
          insnList2.setAbstractInsnNode(new InsnNode(172));
        }

        insnList2.setAbstractInsnNode(labelNode4);
        insnList2.setAbstractInsnNode(new VarInsnNode(25, methodNode2.offset));
        insnList2.setAbstractInsnNode(new TypeInsnNode(192, "java/lang/Boolean"));
        insnList2.setAbstractInsnNode(
            new MethodInsnNode(182, "java/lang/Boolean", "booleanValue", "()Z"));
        if (super.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
            MinecraftVersion.V1_15)) {
          insnList2.setAbstractInsnNode(new VarInsnNode(54, 7));
        } else {
          insnList2.setAbstractInsnNode(new VarInsnNode(54, 6));
        }
      }

      methodNode2.insnList.setInsnList(insnList2);
    }

    ClassWriter classWriter = new ClassWriter(classReader, 2);
    classNode.setClassWriter(classWriter);
    return classWriter.getByteArray();
  }

  public static MethodMappingResolver getMethodMappingResol(DoomsDay doomsDay2) {
    return doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
            MinecraftVersion.V1_17, MinecraftVersion.V26_3)
        ? doomsDay2.bootstrapContext.getMethodMappings_1_8().mappedMethod97.methodMappingResolver
        : null;
  }

  public static MethodMappingResolver findMethodMappingResol(DoomsDay doomsDay2) {
    return doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
            MinecraftVersion.V1_17, MinecraftVersion.V26_3)
        ? doomsDay2.bootstrapContext.getMethodMappings_1_8().mappedMethod96.methodMappingResolver
        : null;
  }

  public static String getString(DoomsDay doomsDay2) {
    if (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
      return doomsDay2.bootstrapContext.getClassMappings_1_16().mappedClass117.string;
    } else {
      return doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_17, MinecraftVersion.V26_3)
          ? doomsDay2.bootstrapContext.getClassMappings_1_8_().mappedClass27.string
          : StringTable.STR_NET_MINECRAFT_CORE_BLOCKPOS.readString();
    }
  }

  public static String findString(DoomsDay doomsDay2) {
    if (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
      return doomsDay2.bootstrapContext.getClassMappings_1_16().mappedClass76.string;
    } else {
      return doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_17, MinecraftVersion.V26_3)
          ? doomsDay2.bootstrapContext.getClassMappings_1_8_().mappedClass13.string
          : StringTable.STR_NET_MINECRAFT_CORE_BLOCKPOS.readString();
    }
  }
}
