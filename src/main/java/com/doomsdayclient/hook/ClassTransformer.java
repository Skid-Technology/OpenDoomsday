package com.doomsdayclient.hook;

import com.doomsdayclient.BootstrapContext;
import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.lib.asm.tree.InsnList;
import com.doomsdayclient.lib.asm.tree.IntInsnNode;
import com.doomsdayclient.lib.asm.tree.LdcInsnNode;
import com.doomsdayclient.lib.asm.tree.MethodInsnNode;
import com.doomsdayclient.lib.asm.tree.MethodNode;
import com.doomsdayclient.lib.asm.tree.TypeInsnNode;
import com.doomsdayclient.lib.asm.tree.VarInsnNode;
import com.doomsdayclient.mapping.MappedClass;
import com.doomsdayclient.mapping.MappingRegistry;
import com.doomsdayclient.mapping.versions.ClassMappings_1_16_5;
import com.doomsdayclient.mapping.versions.MethodMappings_1_12_2;
import com.doomsdayclient.mapping.versions.MethodMappings_1_13_2;
import com.doomsdayclient.mapping.versions.MethodMappings_1_14_4;
import com.doomsdayclient.mapping.versions.MethodMappings_1_15_2;
import com.doomsdayclient.mapping.versions.MethodMappings_1_16_5;
import com.doomsdayclient.mapping.versions.MethodMappings_1_8_8;
import com.doomsdayclient.platform.probe.ProbeUtil;
import com.doomsdayclient.text.StringTable;

public abstract class ClassTransformer {
  public volatile boolean enabled;
  public final MappedClass mappedClass;
  private MappingRegistry mappingRegistry;
  public HookRegistry hookRegistry;
  public DoomsDay doomsDay;
  private byte[] bytes;
  private byte[] bytes2;
  private int index;
  private int count;

  public ClassTransformer(
      MappedClass mappedClass2, HookRegistry hookRegistry2, DoomsDay doomsDay2) {
    this.mappedClass = mappedClass2;
    this.mappingRegistry = null;
    this.hookRegistry = hookRegistry2;
    this.doomsDay = doomsDay2;
  }

  protected static MappedClass resolveClassMapping(
      boolean useLiteralName, com.doomsdayclient.text.ProtectedString... names) {
    com.doomsdayclient.mapping.ResolvedClassMapping mapping =
        new com.doomsdayclient.mapping.ResolvedClassMapping(names);
    if (useLiteralName && names.length > 0) {
      mapping.string = names[0].readString();
    }
    return mapping;
  }

  public final MethodInsnNode getMethodInsnNode(HookCallEmitter hookCallEmitter) {
    MethodInsnNode methodInsnNode =
        new MethodInsnNode(
            184, hookCallEmitter.string, hookCallEmitter.string2, hookCallEmitter.string3, false);
    hookCallEmitter.update();
    return methodInsnNode;
  }

  public final byte[] findByteArray(byte[] bytes3) {
    this.index = ((bytes3[8] & 255) << 8) + (bytes3[9] & 255);
    this.bytes = (byte[]) bytes3.clone();
    this.bytes2 = new byte[this.bytes.length];
    new ProbeUtil().setByteArray(this.bytes2);

    for (int byteIndex = 0; byteIndex < bytes3.length; byteIndex++) {
      this.bytes[byteIndex] = (byte) (this.bytes[byteIndex] ^ this.bytes2[byteIndex]);
    }

    byte[] bytes4 = this.getByteArray(bytes3);
    this.count = ((bytes4[8] & 255) << 8) + (bytes4[9] & 255);
    return bytes4;
  }

  public final byte[] getByteArray() {
    if (this.bytes == null) {
      return null;
    } else {
      byte[] byteValues = new byte[this.bytes.length];

      for (int byteValueIndex = 0; byteValueIndex < byteValues.length; byteValueIndex++) {
        byteValues[byteValueIndex] =
            (byte) (this.bytes[byteValueIndex] ^ this.bytes2[byteValueIndex]);
      }

      return byteValues;
    }
  }

  public abstract byte[] getByteArray(byte[] bytes3);

  public boolean isActive() {
    return true;
  }

  public final int createInt(
      MethodNode methodNode, InsnList insnList, HookCallEmitter hookCallEmitter) {
    int offset = methodNode.offset;
    insnList.setAbstractInsnNode(
        new MethodInsnNode(184, "java/lang/System", "getProperties", "()Ljava/util/Properties;"));
    if (hookCallEmitter.size == 1) {
      insnList.setAbstractInsnNode(new IntInsnNode(17, hookCallEmitter.index));
      insnList.setAbstractInsnNode(
          new MethodInsnNode(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;"));
    } else {
      insnList.setAbstractInsnNode(new LdcInsnNode(hookCallEmitter.string7));
    }

    insnList.setAbstractInsnNode(
        new MethodInsnNode(
            182, "java/util/Properties", "get", "(Ljava/lang/Object;)Ljava/lang/Object;"));
    insnList.setAbstractInsnNode(new TypeInsnNode(192, "java/lang/Runnable"));
    insnList.setAbstractInsnNode(new VarInsnNode(58, offset));
    insnList.setAbstractInsnNode(new VarInsnNode(25, offset));
    methodNode.offset++;
    hookCallEmitter.update();
    return offset;
  }

  public final int computeInt(
      MethodNode methodNode, InsnList insnList, HookCallEmitter hookCallEmitter) {
    int offset = methodNode.offset;
    insnList.setAbstractInsnNode(
        new MethodInsnNode(184, "java/lang/System", "getProperties", "()Ljava/util/Properties;"));
    if (hookCallEmitter.size == 1) {
      insnList.setAbstractInsnNode(new IntInsnNode(17, hookCallEmitter.index));
      insnList.setAbstractInsnNode(
          new MethodInsnNode(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;"));
    } else {
      insnList.setAbstractInsnNode(new LdcInsnNode(hookCallEmitter.string7));
    }

    insnList.setAbstractInsnNode(
        new MethodInsnNode(
            182, "java/util/Properties", "get", "(Ljava/lang/Object;)Ljava/lang/Object;"));
    insnList.setAbstractInsnNode(new TypeInsnNode(192, "java/util/function/BiFunction"));
    insnList.setAbstractInsnNode(new VarInsnNode(58, offset));
    insnList.setAbstractInsnNode(new VarInsnNode(25, offset));
    methodNode.offset++;
    hookCallEmitter.update();
    return offset;
  }

  public final int findInt(
      MethodNode methodNode, InsnList insnList, HookCallEmitter hookCallEmitter) {
    int offset = methodNode.offset;
    insnList.setAbstractInsnNode(
        new MethodInsnNode(184, "java/lang/System", "getProperties", "()Ljava/util/Properties;"));
    if (hookCallEmitter.size == 1) {
      insnList.setAbstractInsnNode(new IntInsnNode(17, hookCallEmitter.index));
      insnList.setAbstractInsnNode(
          new MethodInsnNode(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;"));
    } else {
      insnList.setAbstractInsnNode(new LdcInsnNode(hookCallEmitter.string7));
    }

    insnList.setAbstractInsnNode(
        new MethodInsnNode(
            182, "java/util/Properties", "get", "(Ljava/lang/Object;)Ljava/lang/Object;"));
    insnList.setAbstractInsnNode(new TypeInsnNode(192, "java/util/function/Function"));
    insnList.setAbstractInsnNode(new VarInsnNode(58, offset));
    insnList.setAbstractInsnNode(new VarInsnNode(25, offset));
    methodNode.offset++;
    hookCallEmitter.update();
    return offset;
  }

  public final int getIndex() {
    return this.index;
  }

  public final int getCount() {
    return this.count;
  }

  public static boolean matchesDoomsDay(DoomsDay doomsDay2, MethodInsnNode methodInsnNode) {
    if (methodInsnNode.getIndex() != 185
        && methodInsnNode.getIndex() != 182
        && methodInsnNode.getIndex() != 183) {
      return false;
    } else {
      BootstrapContext bootstrapContext = doomsDay2.bootstrapContext;
      MinecraftVersion minecraftVersion;
      if ((minecraftVersion = doomsDay2.clientState.minecraftVersion)
          .matchesMinecraftVersion(MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
        MethodMappings_1_12_2 methodMappings_1_13;
        if ((methodMappings_1_13 = bootstrapContext.getMethodMappings_1_13()).mappedMethod91 != null
            && methodMappings_1_13.mappedMethod91.matchesString(
                methodInsnNode.string2, methodInsnNode.string3)) {
          return true;
        } else {
          return (methodMappings_1_13.mappedMethod109 != null
              && methodMappings_1_13.mappedMethod109.matchesString(
                  methodInsnNode.string2, methodInsnNode.string3));
        }
      } else if (minecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
        MethodMappings_1_13_2 methodMappings_1_12;
        if ((methodMappings_1_12 = bootstrapContext.getMethodMappings_1_12())
            .mappedMethod83.matchesString(methodInsnNode.string2, methodInsnNode.string3)) {
          return true;
        } else {
          return (methodMappings_1_12.mappedMethod103.matchesString(
              methodInsnNode.string2, methodInsnNode.string3));
        }
      } else {
        if (minecraftVersion.matchesMinecraftVersion(
            MinecraftVersion.V1_14, MinecraftVersion.V1_14_4)) {
          MethodMappings_1_14_4 methodMappings_1_1;
          if ((methodMappings_1_1 = bootstrapContext.computeMethodMappings_1_1())
              .mappedMethod27.matchesString(methodInsnNode.string2, methodInsnNode.string3)) {
            return true;
          }

          if (methodMappings_1_1.mappedMethod28.matchesString(
              methodInsnNode.string2, methodInsnNode.string3)) {
            return true;
          }
        }

        if (minecraftVersion.matchesMinecraftVersion(
            MinecraftVersion.V1_15, MinecraftVersion.V1_15_2)) {
          MethodMappings_1_15_2 methodMappings_1_14;
          if ((methodMappings_1_14 = bootstrapContext.createMethodMappings_1_1())
              .mappedMethod7.matchesString(methodInsnNode.string2, methodInsnNode.string3)) {
            return true;
          }

          if (methodMappings_1_14.mappedMethod8.matchesString(
              methodInsnNode.string2, methodInsnNode.string3)) {
            return true;
          }
        }

        if (minecraftVersion.matchesMinecraftVersion(
            MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
          MethodMappings_1_16_5 methodMappings_1_15;
          if ((methodMappings_1_15 = bootstrapContext.buildMethodMappings_1_1())
              .mappedMethod95.matchesString(methodInsnNode.string2, methodInsnNode.string3)) {
            return true;
          } else if (methodMappings_1_15.mappedMethod120.matchesString(
              methodInsnNode.string2, methodInsnNode.string3)) {
            return true;
          } else {
            ClassMappings_1_16_5 classMappings_1_16 = bootstrapContext.getClassMappings_1_16();
            return (methodInsnNode.string.equals(classMappings_1_16.mappedClass85.string)
                && StringTable.STR_LJAVA_LANG_STRING_V.checkString(methodInsnNode.string3));
          }
        } else if (minecraftVersion.matchesMinecraftVersion(
            MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
          MethodMappings_1_8_8 methodMappings_1_8;
          if ((methodMappings_1_8 = bootstrapContext.getMethodMappings_1_8())
              .mappedMethod65.matchesString(methodInsnNode.string2, methodInsnNode.string3)) {
            return true;
          } else {
            return (methodMappings_1_8.mappedMethod92.matchesString(
                methodInsnNode.string2, methodInsnNode.string3));
          }
        } else {
          return true;
        }
      }
    }
  }
}
