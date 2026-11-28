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
import com.doomsdayclient.lib.asm.tree.LdcInsnNode;
import com.doomsdayclient.lib.asm.tree.MethodInsnNode;
import com.doomsdayclient.lib.asm.tree.MethodNode;
import com.doomsdayclient.lib.asm.tree.VarInsnNode;
import com.doomsdayclient.mapping.FieldMappingResolver;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;
import java.util.Iterator;

public final class VulkanModSwapChainTransformer extends ClassTransformer {
  private static ProtectedString protectedString = StringTable.STR_TICK2;
  private static ProtectedString protectedString2 = StringTable.STR_SCHEDULEDEXECUTABLES;
  private static ProtectedString protectedString3 = StringTable.STR_PRESENT;
  private static ProtectedString protectedString4 = StringTable.STR_SWAPBUFFERS;
  private static ProtectedString protectedString5 = StringTable.STR_SWAPCHAINBLIT;

  public VulkanModSwapChainTransformer(HookRegistry hookRegistry2, DoomsDay doomsDay2) {
    super(
        doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
            ? doomsDay2.bootstrapContext.getClassMappings_1_12().mappedClass
            : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                    MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                ? doomsDay2.bootstrapContext.getClassMappings_1_13().mappedClass
                : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                        MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                    ? doomsDay2.bootstrapContext.getClassMappings_1_16().mappedClass
                    : (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                            MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                        ? doomsDay2.bootstrapContext.getClassMappings_1_8_().mappedClass
                        : null))),
        hookRegistry2,
        doomsDay2);
  }

  private static FieldMappingResolver getFieldMappingResolv(DoomsDay doomsDay2) {
    BootstrapContext bootstrapContext = doomsDay2.bootstrapContext;
    MinecraftVersion minecraftVersion;
    if ((minecraftVersion = doomsDay2.clientState.minecraftVersion)
        .matchesMinecraftVersion(MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
      return bootstrapContext.getFieldMappings_1_16().mappedField.fieldMappingResolver;
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V26_2, MinecraftVersion.V26_3)) {
      return bootstrapContext.getFieldMappings_1_8_().mappedField85.fieldMappingResolver;
    } else if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_21_2, MinecraftVersion.V26_1_2)) {
      return bootstrapContext.getFieldMappings_26_1().mappedField.fieldMappingResolver;
    } else {
      return minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V1_17, MinecraftVersion.V1_21_1)
          ? bootstrapContext.getFieldMappings_1_21().mappedField15.fieldMappingResolver
          : null;
    }
  }

  @Override
  public final byte[] getByteArray(byte[] bytes) {
    super.hookRegistry.hookCallEmitter76.enabled = false;
    ClassReader classReader = new ClassReader(bytes);
    ClassNode classNode = new ClassNode();
    classReader.applyClassVisitor(classNode, 0);

    for (int list12Index = 0; list12Index < classNode.list12.size(); list12Index++) {
      MethodNode methodNode = (MethodNode) classNode.list12.get(list12Index);
      DoomsDay doomsDay2 = super.doomsDay;
      BootstrapContext bootstrapContext = super.doomsDay.bootstrapContext;
      MinecraftVersion minecraftVersion;
      boolean matchesDisplayUpdate =
          (minecraftVersion = doomsDay2.clientState.minecraftVersion)
                  .matchesMinecraftVersion(MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
              ? bootstrapContext
                  .getMethodMappings_1_13()
                  .mappedMethod94
                  .matchesString(methodNode.string, methodNode.string2)
              : (minecraftVersion.matchesMinecraftVersion(
                      MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                  ? bootstrapContext
                      .getMethodMappings_1_12()
                      .mappedMethod88
                      .matchesString(methodNode.string, methodNode.string2)
                  : (minecraftVersion.matchesMinecraftVersion(
                          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                      ? bootstrapContext
                          .buildMethodMappings_1_1()
                          .mappedMethod102
                          .matchesString(methodNode.string, methodNode.string2)
                      : (minecraftVersion.matchesMinecraftVersion(
                              MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                          ? bootstrapContext
                              .getMethodMappings_1_8()
                              .mappedMethod78
                              .matchesString(methodNode.string, methodNode.string2)
                          : false)));
      doomsDay2 = super.doomsDay;
      bootstrapContext = super.doomsDay.bootstrapContext;
      MinecraftVersion minecraftVersion2;
      boolean matchesWindowResize =
          (minecraftVersion2 = doomsDay2.clientState.minecraftVersion)
                  .matchesMinecraftVersion(MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
              ? bootstrapContext
                  .getMethodMappings_1_13()
                  .mappedMethod95
                  .matchesString(methodNode.string, methodNode.string2)
              : (minecraftVersion2.matchesMinecraftVersion(
                      MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                  ? bootstrapContext
                      .getMethodMappings_1_12()
                      .mappedMethod89
                      .matchesString(methodNode.string, methodNode.string2)
                  : (minecraftVersion2.matchesMinecraftVersion(
                          MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                      ? bootstrapContext
                          .buildMethodMappings_1_1()
                          .mappedMethod103
                          .matchesString(methodNode.string, methodNode.string2)
                      : (minecraftVersion2.matchesMinecraftVersion(
                              MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                          ? bootstrapContext
                              .getMethodMappings_1_8()
                              .mappedMethod79
                              .matchesString(methodNode.string, methodNode.string2)
                          : false)));
      if (!matchesDisplayUpdate && !matchesWindowResize) {
        doomsDay2 = super.doomsDay;
        bootstrapContext = super.doomsDay.bootstrapContext;
        if ((doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                MinecraftVersion.V1_17, MinecraftVersion.V26_3)
            ? bootstrapContext
                .getMethodMappings_1_8()
                .mappedMethod49
                .matchesString(methodNode.string, methodNode.string2)
            : false)) {
          HookCallEmitter hookCallEmitter79 = super.hookRegistry.hookCallEmitter79;
          InsnList insnList = new InsnList();
          if (hookCallEmitter79.isActive()) {
            int intValue = this.createInt(methodNode, insnList, hookCallEmitter79);
            LabelNode labelNode = new LabelNode();
            insnList.setAbstractInsnNode(new JumpInsnNode(198, labelNode));
            insnList.setAbstractInsnNode(new VarInsnNode(25, intValue));
            insnList.setAbstractInsnNode(
                new MethodInsnNode(185, "java/lang/Runnable", "run", "()V"));
            insnList.setAbstractInsnNode(labelNode);
          } else {
            insnList.setAbstractInsnNode(this.getMethodInsnNode(hookCallEmitter79));
          }

          methodNode.insnList.setInsnList(insnList);

          for (int index = 0; index < methodNode.insnList.getIndex(); index++) {
            AbstractInsnNode abstractInsnNode;
            if ((abstractInsnNode = methodNode.insnList.getAbstractInsnNode(index)).getIndex()
                == 177) {
              InsnList insnList2 = new InsnList();
              HookCallEmitter hookCallEmitter80 = super.hookRegistry.hookCallEmitter80;
              if (super.hookRegistry.hookCallEmitter80.isActive()) {
                int intValue2 = this.createInt(methodNode, insnList2, hookCallEmitter80);
                LabelNode labelNode2 = new LabelNode();
                insnList2.setAbstractInsnNode(new JumpInsnNode(198, labelNode2));
                insnList2.setAbstractInsnNode(new VarInsnNode(25, intValue2));
                insnList2.setAbstractInsnNode(
                    new MethodInsnNode(185, "java/lang/Runnable", "run", "()V"));
                insnList2.setAbstractInsnNode(labelNode2);
              } else {
                insnList2.setAbstractInsnNode(this.getMethodInsnNode(hookCallEmitter80));
              }

              index += insnList2.getIndex();
              methodNode.insnList.updateAbstractInsnNode(abstractInsnNode, insnList2);
            }
          }
        }
      } else {
        HookCallEmitter hookCallEmitter103 = super.hookRegistry.hookCallEmitter103;
        InsnList insnList3 = new InsnList();
        if (hookCallEmitter103.isActive()) {
          int intValue3 = this.findInt(methodNode, insnList3, hookCallEmitter103);
          LabelNode labelNode3 = new LabelNode();
          insnList3.setAbstractInsnNode(new JumpInsnNode(198, labelNode3));
          insnList3.setAbstractInsnNode(new VarInsnNode(25, intValue3));
          if (matchesWindowResize) {
            insnList3.setAbstractInsnNode(new VarInsnNode(25, 0));
          } else {
            insnList3.setAbstractInsnNode(new InsnNode(1));
          }

          insnList3.setAbstractInsnNode(
              new MethodInsnNode(
                  185,
                  "java/util/function/Function",
                  "apply",
                  "(Ljava/lang/Object;)Ljava/lang/Object;"));
          insnList3.setAbstractInsnNode(new JumpInsnNode(198, labelNode3));
          if (methodNode.string2.endsWith("Z")) {
            insnList3.setAbstractInsnNode(new InsnNode(3));
            insnList3.setAbstractInsnNode(new InsnNode(172));
          } else {
            insnList3.setAbstractInsnNode(new InsnNode(177));
          }

          insnList3.setAbstractInsnNode(labelNode3);
        } else {
          if (matchesWindowResize) {
            insnList3.setAbstractInsnNode(new VarInsnNode(25, 0));
          } else {
            insnList3.setAbstractInsnNode(new InsnNode(1));
          }

          insnList3.setAbstractInsnNode(this.getMethodInsnNode(hookCallEmitter103));
          LabelNode labelNode4 = new LabelNode();
          insnList3.setAbstractInsnNode(new JumpInsnNode(153, labelNode4));
          if (methodNode.string2.endsWith("Z")) {
            insnList3.setAbstractInsnNode(new InsnNode(3));
            insnList3.setAbstractInsnNode(new InsnNode(172));
          } else {
            insnList3.setAbstractInsnNode(new InsnNode(177));
          }

          insnList3.setAbstractInsnNode(labelNode4);
        }

        methodNode.insnList.setInsnList(insnList3);
      }

      doomsDay2 = super.doomsDay;
      bootstrapContext = super.doomsDay.bootstrapContext;
      MinecraftVersion minecraftVersion3;
      if (((minecraftVersion3 = doomsDay2.clientState.minecraftVersion)
              .matchesMinecraftVersion(MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
          ? bootstrapContext
              .buildMethodMappings_1_1()
              .mappedMethod99
              .matchesString(methodNode.string, methodNode.string2)
          : (minecraftVersion3.matchesMinecraftVersion(
                  MinecraftVersion.V1_17, MinecraftVersion.V1_21_1)
              ? bootstrapContext
                  .getMethodMappings_1_2()
                  .mappedMethod15
                  .matchesString(methodNode.string, methodNode.string2)
              : (minecraftVersion3.matchesMinecraftVersion(
                      MinecraftVersion.V1_21_2, MinecraftVersion.V26_1_2)
                  ? bootstrapContext
                      .getMethodMappings_26_()
                      .mappedMethod8
                      .matchesString(methodNode.string, methodNode.string2)
                  : false)))) {
        if (super.doomsDay.clientConfig.isDragging()
            && getFieldMappingResolv(super.doomsDay) != null) {
          FieldMappingResolver fieldMappingResolv = getFieldMappingResolv(super.doomsDay);
          InsnList insnList4;
          (insnList4 = new InsnList()).setAbstractInsnNode(new VarInsnNode(25, 0));
          insnList4.setAbstractInsnNode(
              new FieldInsnNode(
                  180, classNode.string, fieldMappingResolv.string, fieldMappingResolv.string2));
          LabelNode labelNode5 = new LabelNode();
          insnList4.setAbstractInsnNode(new JumpInsnNode(199, labelNode5));
          insnList4.setAbstractInsnNode(new VarInsnNode(25, 1));
          insnList4.setAbstractInsnNode(new JumpInsnNode(199, labelNode5));
          insnList4.setAbstractInsnNode(new InsnNode(177));
          insnList4.setAbstractInsnNode(labelNode5);
        }
      } else {
        doomsDay2 = super.doomsDay;
        bootstrapContext = super.doomsDay.bootstrapContext;
        MinecraftVersion minecraftVersion4;
        boolean matchesResizeHandler;
        if ((minecraftVersion4 = doomsDay2.clientState.minecraftVersion)
            .matchesMinecraftVersion(MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
          matchesResizeHandler =
              bootstrapContext
                  .getMethodMappings_1_13()
                  .mappedMethod11
                  .matchesString(methodNode.string, methodNode.string2);
        } else if (minecraftVersion4.matchesMinecraftVersion(
            MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
          matchesResizeHandler =
              bootstrapContext
                  .getMethodMappings_1_12()
                  .mappedMethod
                  .matchesString(methodNode.string, methodNode.string2);
        } else if (minecraftVersion4.matchesMinecraftVersion(
            MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
          matchesResizeHandler =
              bootstrapContext
                  .buildMethodMappings_1_1()
                  .mappedMethod
                  .matchesString(methodNode.string, methodNode.string2);
        } else {
          minecraftVersion4.matchesMinecraftVersion(MinecraftVersion.V1_17, MinecraftVersion.V26_3);
          matchesResizeHandler = false;
        }

        if (!matchesResizeHandler) {
          FastArrayList fastArrayList = new FastArrayList();
          Iterator iterator = methodNode.insnList.iterator();

          while (iterator.hasNext()) {
            AbstractInsnNode item;
            LdcInsnNode ldcInsnNode;
            if ((item = (AbstractInsnNode) iterator.next()) instanceof LdcInsnNode
                && (ldcInsnNode = (LdcInsnNode) item).object instanceof String) {
              fastArrayList.matchesObject(new ProtectedString(ldcInsnNode.object.toString()));
            }
          }

          if ((!((!fastArrayList.supportsObject(protectedString3)
                  || !fastArrayList.supportsObject(protectedString4))
              && !fastArrayList.supportsObject(protectedString5)))) {
            methodNode.insnList.getAbstractInsnNode();
            ProtectedString text =
                MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V26_3)
                    ? StringTable.STR_SWAPCHAINBLIT
                    : StringTable.STR_PRESENT;
            AbstractInsnNode abstractInsnNode2 = methodNode.insnList.getAbstractInsnNode();

            for (LdcInsnNode index2 = null;
                abstractInsnNode2 != null;
                abstractInsnNode2 = abstractInsnNode2.getAbstractInsnNode2()) {
              MethodInsnNode methodInsnNode;
              if (abstractInsnNode2 instanceof MethodInsnNode
                  && index2 != null
                  && ((methodInsnNode = (MethodInsnNode) abstractInsnNode2).getIndex() == 185
                      || methodInsnNode.getIndex() == 182
                      || methodInsnNode.getIndex() == 183)
                  && matchesDoomsDay(super.doomsDay, methodInsnNode)) {
                HookCallEmitter hookCallEmitter115 = super.hookRegistry.hookCallEmitter115;
                InsnList insnList5 = new InsnList();
                int intValue4 = this.findInt(methodNode, insnList5, hookCallEmitter115);
                LabelNode labelNode6 = new LabelNode();
                insnList5.setAbstractInsnNode(new JumpInsnNode(198, labelNode6));
                insnList5.setAbstractInsnNode(new VarInsnNode(25, intValue4));
                insnList5.setAbstractInsnNode(new InsnNode(1));
                insnList5.setAbstractInsnNode(
                    new MethodInsnNode(
                        185,
                        "java/util/function/Function",
                        "apply",
                        "(Ljava/lang/Object;)Ljava/lang/Object;"));
                insnList5.setAbstractInsnNode(new InsnNode(87));
                insnList5.setAbstractInsnNode(labelNode6);
                methodNode.insnList.applyAbstractInsnNode(methodInsnNode, insnList5);
                break;
              }

              if (abstractInsnNode2 instanceof LdcInsnNode) {
                LdcInsnNode ldcInsnNode2 = (LdcInsnNode) abstractInsnNode2;
                if (text != null && text.checkString(ldcInsnNode2.object.toString())) {
                  index2 = ldcInsnNode2;
                }
              }
            }
          } else {
            fastArrayList = new FastArrayList();
            Iterator iterator2 = methodNode.insnList.iterator();

            while (iterator2.hasNext()) {
              AbstractInsnNode item2;
              LdcInsnNode ldcInsnNode3;
              if ((item2 = (AbstractInsnNode) iterator2.next()) instanceof LdcInsnNode
                  && (ldcInsnNode3 = (LdcInsnNode) item2).object instanceof String) {
                fastArrayList.matchesObject(new ProtectedString(ldcInsnNode3.object.toString()));
              }
            }

            if (!((fastArrayList.supportsObject(protectedString)
                && fastArrayList.supportsObject(protectedString2)))) {
              doomsDay2 = super.doomsDay;
              bootstrapContext = super.doomsDay.bootstrapContext;
              MinecraftVersion minecraftVersion5;
              if (((minecraftVersion5 = doomsDay2.clientState.minecraftVersion)
                      .matchesMinecraftVersion(MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
                  ? bootstrapContext
                      .getMethodMappings_1_13()
                      .mappedMethod33
                      .matchesString(methodNode.string, methodNode.string2)
                  : (minecraftVersion5.matchesMinecraftVersion(
                          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                      ? bootstrapContext
                          .getMethodMappings_1_12()
                          .mappedMethod34
                          .matchesString(methodNode.string, methodNode.string2)
                      : (minecraftVersion5.matchesMinecraftVersion(
                              MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                          ? bootstrapContext
                              .buildMethodMappings_1_1()
                              .mappedMethod27
                              .matchesString(methodNode.string, methodNode.string2)
                          : (minecraftVersion5.matchesMinecraftVersion(
                                  MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                              ? bootstrapContext
                                  .getMethodMappings_1_8()
                                  .mappedMethod5
                                  .matchesString(methodNode.string, methodNode.string2)
                              : false))))) {
                for (int index3 = 0; index3 < methodNode.insnList.getIndex(); index3++) {
                  if (methodNode.insnList.getAbstractInsnNode(index3).getIndex() == 177) {
                    HookCallEmitter hookCallEmitter35 = super.hookRegistry.hookCallEmitter35;
                    InsnList insnList6 = new InsnList();
                    if (hookCallEmitter35.isActive()) {
                      int intValue5 = this.findInt(methodNode, insnList6, hookCallEmitter35);
                      LabelNode labelNode7 = new LabelNode();
                      insnList6.setAbstractInsnNode(new JumpInsnNode(198, labelNode7));
                      insnList6.setAbstractInsnNode(new VarInsnNode(25, intValue5));
                      insnList6.setAbstractInsnNode(new VarInsnNode(25, 0));
                      insnList6.setAbstractInsnNode(
                          new MethodInsnNode(
                              185,
                              "java/util/function/Function",
                              "apply",
                              "(Ljava/lang/Object;)Ljava/lang/Object;"));
                      insnList6.setAbstractInsnNode(new InsnNode(87));
                      insnList6.setAbstractInsnNode(labelNode7);
                    } else {
                      insnList6.setAbstractInsnNode(new VarInsnNode(25, 0));
                      insnList6.setAbstractInsnNode(this.getMethodInsnNode(hookCallEmitter35));
                    }

                    int index4 = insnList6.getIndex();
                    methodNode.insnList.updateAbstractInsnNode(
                        methodNode.insnList.getAbstractInsnNode(index3), insnList6);
                    index3 += index4;
                  }
                }
              } else if (StringTable.STR_RUNINPUTTICK.checkString(methodNode.string)) {
                this.setMethodNode(methodNode);
              } else {
                doomsDay2 = super.doomsDay;
                bootstrapContext = super.doomsDay.bootstrapContext;
                MinecraftVersion minecraftVersion6;
                if (((minecraftVersion6 = doomsDay2.clientState.minecraftVersion)
                        .matchesMinecraftVersion(MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)
                    ? bootstrapContext
                        .getMethodMappings_1_13()
                        .mappedMethod13
                        .matchesString(methodNode.string, methodNode.string2)
                    : (minecraftVersion6.matchesMinecraftVersion(
                            MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)
                        ? bootstrapContext
                            .getMethodMappings_1_12()
                            .mappedMethod67
                            .matchesString(methodNode.string, methodNode.string2)
                        : (minecraftVersion6.matchesMinecraftVersion(
                                MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)
                            ? bootstrapContext
                                .buildMethodMappings_1_1()
                                .mappedMethod59
                                .matchesString(methodNode.string, methodNode.string2)
                            : (minecraftVersion6.matchesMinecraftVersion(
                                    MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                                ? bootstrapContext
                                    .getMethodMappings_1_8()
                                    .mappedMethod48
                                    .matchesString(methodNode.string, methodNode.string2)
                                : false))))) {
                  HookCallEmitter hookCallEmitter75 = super.hookRegistry.hookCallEmitter75;
                  InsnList insnList7 = new InsnList();
                  if (hookCallEmitter75.isActive()) {
                    int intValue6 = this.findInt(methodNode, insnList7, hookCallEmitter75);
                    LabelNode labelNode8 = new LabelNode();
                    insnList7.setAbstractInsnNode(new JumpInsnNode(198, labelNode8));
                    insnList7.setAbstractInsnNode(new VarInsnNode(25, intValue6));
                    insnList7.setAbstractInsnNode(new InsnNode(1));
                    insnList7.setAbstractInsnNode(
                        new MethodInsnNode(
                            185,
                            "java/util/function/Function",
                            "apply",
                            "(Ljava/lang/Object;)Ljava/lang/Object;"));
                    insnList7.setAbstractInsnNode(new InsnNode(87));
                    insnList7.setAbstractInsnNode(labelNode8);
                  } else {
                    insnList7.setAbstractInsnNode(this.getMethodInsnNode(hookCallEmitter75));
                  }

                  methodNode.insnList.setInsnList(insnList7);
                  this.setMethodNode(methodNode);

                  for (int index5 = methodNode.insnList.getIndex() - 1; index5 >= 0; index5 += -1) {
                    if (methodNode.insnList.getAbstractInsnNode(index5).getIndex() == 177
                        && !super.hookRegistry.hookCallEmitter76.enabled) {
                      HookCallEmitter hookCallEmitter76 = super.hookRegistry.hookCallEmitter76;
                      InsnList insnList8 = new InsnList();
                      if (hookCallEmitter76.isActive()) {
                        int intValue7 = this.findInt(methodNode, insnList8, hookCallEmitter76);
                        LabelNode labelNode9 = new LabelNode();
                        insnList8.setAbstractInsnNode(new JumpInsnNode(198, labelNode9));
                        insnList8.setAbstractInsnNode(new VarInsnNode(25, intValue7));
                        insnList8.setAbstractInsnNode(new InsnNode(1));
                        insnList8.setAbstractInsnNode(
                            new MethodInsnNode(
                                185,
                                "java/util/function/Function",
                                "apply",
                                "(Ljava/lang/Object;)Ljava/lang/Object;"));
                        insnList8.setAbstractInsnNode(new InsnNode(87));
                        insnList8.setAbstractInsnNode(labelNode9);
                      } else {
                        insnList8.setAbstractInsnNode(this.getMethodInsnNode(hookCallEmitter76));
                      }

                      methodNode.insnList.updateAbstractInsnNode(
                          methodNode.insnList.getAbstractInsnNode(index5), insnList8);
                    }
                  }
                } else {
                  doomsDay2 = super.doomsDay;
                  bootstrapContext = super.doomsDay.bootstrapContext;
                  if (!(doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                          MinecraftVersion.V1_9, MinecraftVersion.V1_12_2)
                      ? bootstrapContext
                          .getMethodMappings_1_13()
                          .mappedMethod12
                          .matchesString(methodNode.string, methodNode.string2)
                      : false)) {
                    doomsDay2 = super.doomsDay;
                    bootstrapContext = super.doomsDay.bootstrapContext;
                    if (!(doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                            MinecraftVersion.V1_9, MinecraftVersion.V1_12_2)
                        ? bootstrapContext
                            .getMethodMappings_1_13()
                            .mappedMethod82
                            .matchesString(methodNode.string, methodNode.string2)
                        : false)) {
                      doomsDay2 = super.doomsDay;
                      bootstrapContext = super.doomsDay.bootstrapContext;
                      if ((doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
                              MinecraftVersion.V1_17, MinecraftVersion.V26_3)
                          ? bootstrapContext
                              .getMethodMappings_1_8()
                              .mappedMethod60
                              .matchesString(methodNode.string, methodNode.string2)
                          : false)) {
                        InsnList insnList9;
                        (insnList9 = new InsnList()).setAbstractInsnNode(new InsnNode(4));
                        insnList9.setAbstractInsnNode(new InsnNode(172));
                        methodNode.insnList.setInsnList(insnList9);
                      }
                    }
                  }
                }
              }
            } else {
              AbstractInsnNode abstractInsnNode22 = methodNode.insnList.getAbstractInsnNode();

              for (LdcInsnNode index6 = null;
                  abstractInsnNode22 != null;
                  abstractInsnNode22 = abstractInsnNode22.getAbstractInsnNode2()) {
                MethodInsnNode methodInsnNode2;
                if (abstractInsnNode22 instanceof MethodInsnNode
                    && index6 != null
                    && ((methodInsnNode2 = (MethodInsnNode) abstractInsnNode22).getIndex() == 185
                        || methodInsnNode2.getIndex() == 182
                        || methodInsnNode2.getIndex() == 183)
                    && matchesDoomsDay(super.doomsDay, methodInsnNode2)) {
                  HookCallEmitter hookCallEmitter77 = super.hookRegistry.hookCallEmitter77;
                  InsnList insnList10 = new InsnList();
                  int intValue8 = this.findInt(methodNode, insnList10, hookCallEmitter77);
                  LabelNode labelNode10 = new LabelNode();
                  insnList10.setAbstractInsnNode(new JumpInsnNode(198, labelNode10));
                  insnList10.setAbstractInsnNode(new VarInsnNode(25, intValue8));
                  insnList10.setAbstractInsnNode(new InsnNode(1));
                  insnList10.setAbstractInsnNode(
                      new MethodInsnNode(
                          185,
                          "java/util/function/Function",
                          "apply",
                          "(Ljava/lang/Object;)Ljava/lang/Object;"));
                  insnList10.setAbstractInsnNode(new InsnNode(87));
                  insnList10.setAbstractInsnNode(labelNode10);
                  methodNode.insnList.applyAbstractInsnNode(methodInsnNode2, insnList10);
                  break;
                }

                if (abstractInsnNode22 instanceof LdcInsnNode) {
                  LdcInsnNode ldcInsnNode4 = (LdcInsnNode) abstractInsnNode22;
                  if (StringTable.STR_TICK2.checkString(ldcInsnNode4.object.toString())) {
                    index6 = ldcInsnNode4;
                  }
                }
              }

              ProtectedString root = null;
              if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
                  MinecraftVersion.V1_8, MinecraftVersion.V1_13_2)) {
                root = StringTable.STR_ROOT;
              } else if (!MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
                  MinecraftVersion.V1_14, MinecraftVersion.V1_14_4)) {
                if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
                    MinecraftVersion.V1_15, MinecraftVersion.V26_3)) {
                  root = StringTable.STR_UPDATEDISPLAY;
                } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
                    MinecraftVersion.V1_21_5, MinecraftVersion.V1_21_11)) {
                  root = StringTable.STR_BLIT;
                }
              }

              AbstractInsnNode abstractInsnNode23 = methodNode.insnList.getAbstractInsnNode();
              byte byteValue = 0;

              for (LdcInsnNode index7 = null;
                  abstractInsnNode23 != null;
                  abstractInsnNode23 = abstractInsnNode23.getAbstractInsnNode2()) {
                MethodInsnNode methodInsnNode3;
                if (abstractInsnNode23 instanceof MethodInsnNode
                    && index7 != null
                    && ((methodInsnNode3 = (MethodInsnNode) abstractInsnNode23).getIndex() == 185
                        || methodInsnNode3.getIndex() == 182
                        || methodInsnNode3.getIndex() == 183)
                    && matchesDoomsDay(super.doomsDay, methodInsnNode3)) {
                  HookCallEmitter hookCallEmitter1152 = super.hookRegistry.hookCallEmitter115;
                  InsnList insnList11 = new InsnList();
                  int intValue9 = this.findInt(methodNode, insnList11, hookCallEmitter1152);
                  LabelNode labelNode11 = new LabelNode();
                  insnList11.setAbstractInsnNode(new JumpInsnNode(198, labelNode11));
                  insnList11.setAbstractInsnNode(new VarInsnNode(25, intValue9));
                  insnList11.setAbstractInsnNode(new InsnNode(1));
                  insnList11.setAbstractInsnNode(
                      new MethodInsnNode(
                          185,
                          "java/util/function/Function",
                          "apply",
                          "(Ljava/lang/Object;)Ljava/lang/Object;"));
                  insnList11.setAbstractInsnNode(new InsnNode(87));
                  insnList11.setAbstractInsnNode(labelNode11);
                  methodNode.insnList.applyAbstractInsnNode(methodInsnNode3, insnList11);
                  break;
                }

                if (root == null
                    && byteValue != 0
                    && abstractInsnNode23 instanceof MethodInsnNode) {
                  MethodInsnNode methodInsnNode4 = (MethodInsnNode) abstractInsnNode23;
                  boolean matchesRenderUpdate = false;
                  if (methodInsnNode4.getIndex() == 185
                      || methodInsnNode4.getIndex() == 182
                      || methodInsnNode4.getIndex() == 183) {
                    bootstrapContext = super.doomsDay.bootstrapContext;
                    matchesRenderUpdate =
                        super.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
                                MinecraftVersion.V1_14, MinecraftVersion.V1_14_4)
                            && bootstrapContext
                                .computeMethodMappings_1_1()
                                .mappedMethod29
                                .matchesString(methodInsnNode4.string2, methodInsnNode4.string3);
                  }

                  if (matchesRenderUpdate && index7 == null) {
                    HookCallEmitter hookCallEmitter1153 = super.hookRegistry.hookCallEmitter115;
                    InsnList insnList12 = new InsnList();
                    int callbackSlot = this.findInt(methodNode, insnList12, hookCallEmitter1153);
                    LabelNode labelNode12 = new LabelNode();
                    insnList12.setAbstractInsnNode(new JumpInsnNode(198, labelNode12));
                    insnList12.setAbstractInsnNode(new VarInsnNode(25, callbackSlot));
                    insnList12.setAbstractInsnNode(new InsnNode(1));
                    insnList12.setAbstractInsnNode(
                        new MethodInsnNode(
                            185,
                            "java/util/function/Function",
                            "apply",
                            "(Ljava/lang/Object;)Ljava/lang/Object;"));
                    insnList12.setAbstractInsnNode(new InsnNode(87));
                    insnList12.setAbstractInsnNode(labelNode12);
                    methodNode.insnList.applyAbstractInsnNode(abstractInsnNode23, insnList12);
                    break;
                  }
                }

                if (abstractInsnNode23 instanceof LdcInsnNode) {
                  LdcInsnNode ldcInsnNode5 = (LdcInsnNode) abstractInsnNode23;
                  if (byteValue != 0
                      && root != null
                      && root.checkString(ldcInsnNode5.object.toString())) {
                    index7 = ldcInsnNode5;
                  }

                  if (StringTable.STR_GAMERENDERER.checkString(ldcInsnNode5.object.toString())) {
                    byteValue = 1;
                  }
                }
              }

              if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
                  MinecraftVersion.V1_13)) {
                AbstractInsnNode abstractInsnNode24 = methodNode.insnList.getAbstractInsnNode();

                for (LdcInsnNode index8 = null;
                    abstractInsnNode24 != null;
                    abstractInsnNode24 = abstractInsnNode24.getAbstractInsnNode2()) {
                  MethodInsnNode methodInsnNode5;
                  if (abstractInsnNode24 instanceof MethodInsnNode
                      && index8 != null
                      && ((methodInsnNode5 = (MethodInsnNode) abstractInsnNode24).getIndex() == 185
                          || methodInsnNode5.getIndex() == 182
                          || methodInsnNode5.getIndex() == 183)
                      && matchesDoomsDay(super.doomsDay, methodInsnNode5)) {
                    HookCallEmitter hookCallEmitter114 = super.hookRegistry.hookCallEmitter114;
                    InsnList insnList13 = new InsnList();
                    int intValue10 = this.findInt(methodNode, insnList13, hookCallEmitter114);
                    LabelNode labelNode13 = new LabelNode();
                    insnList13.setAbstractInsnNode(new JumpInsnNode(198, labelNode13));
                    insnList13.setAbstractInsnNode(new VarInsnNode(25, intValue10));
                    insnList13.setAbstractInsnNode(new InsnNode(1));
                    insnList13.setAbstractInsnNode(
                        new MethodInsnNode(
                            185,
                            "java/util/function/Function",
                            "apply",
                            "(Ljava/lang/Object;)Ljava/lang/Object;"));
                    insnList13.setAbstractInsnNode(new InsnNode(87));
                    insnList13.setAbstractInsnNode(labelNode13);
                    methodNode.insnList.applyAbstractInsnNode(methodInsnNode5, insnList13);
                    break;
                  }

                  if (abstractInsnNode24 instanceof LdcInsnNode) {
                    LdcInsnNode ldcInsnNode6 = (LdcInsnNode) abstractInsnNode24;
                    if (StringTable.STR_GAMERENDERER.checkString(ldcInsnNode6.object.toString())
                        || StringTable.STR_FRAME.checkString(ldcInsnNode6.object.toString())) {
                      index8 = ldcInsnNode6;
                    }
                  }
                }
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

  private void setMethodNode(MethodNode methodNode) {
    ProtectedString mouse2 = null;
    ProtectedString gamerenderer = StringTable.STR_GAMERENDERER;
    ProtectedString glfwEvents;
    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_13)) {
      if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_14_4)) {
        glfwEvents = StringTable.STR_GLFW_EVENTS;
      } else {
        glfwEvents = StringTable.STR_KEYBINDINGS;
      }
    } else {
      glfwEvents = StringTable.STR_KEYBOARD;
      mouse2 = StringTable.STR_MOUSE2;
    }

    AbstractInsnNode matchesDisplayUpdate = methodNode.insnList.getAbstractInsnNode();

    for (LdcInsnNode matchesWindowResize = null;
        matchesDisplayUpdate != null;
        matchesDisplayUpdate = matchesDisplayUpdate.getAbstractInsnNode2()) {
      MethodInsnNode matchesDisplayUpdate2;
      if (matchesDisplayUpdate instanceof MethodInsnNode
          && matchesWindowResize != null
          && ((matchesDisplayUpdate2 = (MethodInsnNode) matchesDisplayUpdate).getIndex() == 185
              || matchesDisplayUpdate2.getIndex() == 182
              || matchesDisplayUpdate2.getIndex() == 183)
          && matchesDoomsDay(super.doomsDay, matchesDisplayUpdate2)) {
        HookCallEmitter hookCallEmitter111 = super.hookRegistry.hookCallEmitter111;
        InsnList insnList = new InsnList();
        int intValue = this.findInt(methodNode, insnList, hookCallEmitter111);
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
        methodNode.insnList.applyAbstractInsnNode(matchesDisplayUpdate2, insnList);
        break;
      }

      if (matchesDisplayUpdate instanceof LdcInsnNode) {
        LdcInsnNode matchesWindowResize2 = (LdcInsnNode) matchesDisplayUpdate;
        if (glfwEvents.checkString(matchesWindowResize2.object.toString())) {
          matchesWindowResize = matchesWindowResize2;
        }
      }
    }

    if (mouse2 != null) {
      matchesDisplayUpdate = methodNode.insnList.getAbstractInsnNode();

      for (LdcInsnNode index = null;
          matchesDisplayUpdate != null;
          matchesDisplayUpdate = matchesDisplayUpdate.getAbstractInsnNode2()) {
        MethodInsnNode matchesDisplayUpdate3;
        if (matchesDisplayUpdate instanceof MethodInsnNode
            && index != null
            && ((matchesDisplayUpdate3 = (MethodInsnNode) matchesDisplayUpdate).getIndex() == 185
                || matchesDisplayUpdate3.getIndex() == 182
                || matchesDisplayUpdate3.getIndex() == 183)
            && matchesDoomsDay(super.doomsDay, matchesDisplayUpdate3)) {
          HookCallEmitter hookCallEmitter112 = super.hookRegistry.hookCallEmitter112;
          InsnList insnList2 = new InsnList();
          int intValue2 = this.findInt(methodNode, insnList2, hookCallEmitter112);
          LabelNode labelNode2 = new LabelNode();
          insnList2.setAbstractInsnNode(new JumpInsnNode(198, labelNode2));
          insnList2.setAbstractInsnNode(new VarInsnNode(25, intValue2));
          insnList2.setAbstractInsnNode(new InsnNode(1));
          insnList2.setAbstractInsnNode(
              new MethodInsnNode(
                  185,
                  "java/util/function/Function",
                  "apply",
                  "(Ljava/lang/Object;)Ljava/lang/Object;"));
          insnList2.setAbstractInsnNode(new InsnNode(87));
          insnList2.setAbstractInsnNode(labelNode2);
          methodNode.insnList.applyAbstractInsnNode(matchesDisplayUpdate3, insnList2);
          break;
        }

        if (matchesDisplayUpdate instanceof LdcInsnNode) {
          LdcInsnNode matchesDisplayUpdate4 = (LdcInsnNode) matchesDisplayUpdate;
          if (mouse2.checkString(matchesDisplayUpdate4.object.toString())) {
            index = matchesDisplayUpdate4;
          }
        }
      }
    }

    if (gamerenderer != null) {
      matchesDisplayUpdate = methodNode.insnList.getAbstractInsnNode();

      for (LdcInsnNode index2 = null;
          matchesDisplayUpdate != null;
          matchesDisplayUpdate = matchesDisplayUpdate.getAbstractInsnNode2()) {
        MethodInsnNode matchesDisplayUpdate5;
        if (matchesDisplayUpdate instanceof MethodInsnNode
            && index2 != null
            && ((matchesDisplayUpdate5 = (MethodInsnNode) matchesDisplayUpdate).getIndex() == 185
                || matchesDisplayUpdate5.getIndex() == 182
                || matchesDisplayUpdate5.getIndex() == 183)
            && matchesDoomsDay(super.doomsDay, matchesDisplayUpdate5)) {
          HookCallEmitter hookCallEmitter113 = super.hookRegistry.hookCallEmitter113;
          InsnList insnList3 = new InsnList();
          int intValue3 = this.findInt(methodNode, insnList3, hookCallEmitter113);
          LabelNode labelNode3 = new LabelNode();
          insnList3.setAbstractInsnNode(new JumpInsnNode(198, labelNode3));
          insnList3.setAbstractInsnNode(new VarInsnNode(25, intValue3));
          insnList3.setAbstractInsnNode(new InsnNode(1));
          insnList3.setAbstractInsnNode(
              new MethodInsnNode(
                  185,
                  "java/util/function/Function",
                  "apply",
                  "(Ljava/lang/Object;)Ljava/lang/Object;"));
          insnList3.setAbstractInsnNode(new InsnNode(87));
          insnList3.setAbstractInsnNode(labelNode3);
          methodNode.insnList.applyAbstractInsnNode(matchesDisplayUpdate5, insnList3);
          return;
        }

        if (matchesDisplayUpdate instanceof LdcInsnNode) {
          LdcInsnNode matchesDisplayUpdate6 = (LdcInsnNode) matchesDisplayUpdate;
          if (gamerenderer.checkString(matchesDisplayUpdate6.object.toString())) {
            index2 = matchesDisplayUpdate6;
          }
        }
      }
    }
  }
}
