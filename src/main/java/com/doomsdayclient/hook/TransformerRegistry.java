package com.doomsdayclient.hook;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.hook.transformer.AbstractBlockStateTransformer;
import com.doomsdayclient.hook.transformer.BlockFaceRenderTransformer;
import com.doomsdayclient.hook.transformer.BlockRayTraceTransformer;
import com.doomsdayclient.hook.transformer.ClientBrandNameTransformer;
import com.doomsdayclient.hook.transformer.ClientLevelEntityTransformer;
import com.doomsdayclient.hook.transformer.CollisionShapeLegacyTransformer;
import com.doomsdayclient.hook.transformer.CollisionShapeTransformer;
import com.doomsdayclient.hook.transformer.ContainerWindowClickTransformer;
import com.doomsdayclient.hook.transformer.EntityMotionTransformer;
import com.doomsdayclient.hook.transformer.EntityOutlinePassTransformer;
import com.doomsdayclient.hook.transformer.EntityRenderDispatcherTransformer;
import com.doomsdayclient.hook.transformer.EntityShadowRenderTransformer;
import com.doomsdayclient.hook.transformer.EntityStepHeightTransformer;
import com.doomsdayclient.hook.transformer.GameRendererFovLegacyTransformer;
import com.doomsdayclient.hook.transformer.GameRendererFovTransformer;
import com.doomsdayclient.hook.transformer.GameRendererPipelineTransformer;
import com.doomsdayclient.hook.transformer.GlfwMouseButtonTransformer;
import com.doomsdayclient.hook.transformer.IndiumBlockRendererTransformer;
import com.doomsdayclient.hook.transformer.InputKeyPressTransformer;
import com.doomsdayclient.hook.transformer.ItemUseCooldownTransformer;
import com.doomsdayclient.hook.transformer.LevelRendererWorldTransformer;
import com.doomsdayclient.hook.transformer.LightTextureUpdateTransformer;
import com.doomsdayclient.hook.transformer.LiquidCollisionBoundsTransformer;
import com.doomsdayclient.hook.transformer.LivingEntitySprintTransformer;
import com.doomsdayclient.hook.transformer.LocalPlayerAiInputTransformer;
import com.doomsdayclient.hook.transformer.LocalPlayerMotionTransformer;
import com.doomsdayclient.hook.transformer.MinecraftClientTickTransformer;
import com.doomsdayclient.hook.transformer.MotionUpdateLegacyTransformer;
import com.doomsdayclient.hook.transformer.MultiPlayerModeTransformer;
import com.doomsdayclient.hook.transformer.NettyConnectionTransformer;
import com.doomsdayclient.hook.transformer.PlayerInteractTransformer;
import com.doomsdayclient.hook.transformer.PlayerShieldUseTransformer;
import com.doomsdayclient.hook.transformer.RenderGlobalTransformer;
import com.doomsdayclient.hook.transformer.RenderManagerTransformer;
import com.doomsdayclient.hook.transformer.SoulSandCollisionTransformer;
import com.doomsdayclient.hook.transformer.VulkanModSwapChainTransformer;
import com.doomsdayclient.hook.transformer.WorldFeatureSubmitTransformer;
import com.doomsdayclient.hook.transformer.WorldTickTransformer;
import com.doomsdayclient.hook.transformer.mod.IndigoBlockCullingTransformer;
import com.doomsdayclient.hook.transformer.mod.IndigoPipelineTransformer;
import com.doomsdayclient.hook.transformer.mod.IndigoQuadShadingTransformer;
import com.doomsdayclient.hook.transformer.mod.IndigoTerrainRenderTransformer;
import com.doomsdayclient.hook.transformer.mod.SalwyrrCheatDetectTransformer;
import com.doomsdayclient.hook.transformer.mod.SodiumBlockRendererTransformer;
import com.doomsdayclient.hook.transformer.mod.SodiumFluidCullingTransformer;
import com.doomsdayclient.hook.transformer.mod.SodiumFluidRendererTransformer;
import com.doomsdayclient.hook.transformer.mod.SodiumModelBlockRendererTransformer;
import com.doomsdayclient.hook.transformer.mod.SodiumTerrainVisibilityTransformer;
import com.doomsdayclient.lib.asm.ClassReader;
import com.doomsdayclient.lib.asm.tree.AbstractInsnNode;
import com.doomsdayclient.lib.asm.tree.ClassNode;
import com.doomsdayclient.lib.asm.tree.IntInsnNode;
import com.doomsdayclient.lib.asm.tree.LdcInsnNode;
import com.doomsdayclient.lib.asm.tree.MethodInsnNode;
import com.doomsdayclient.lib.asm.tree.MethodNode;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.platform.probe.FileSystemProbe;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.collections.FastHashMap;

public class TransformerRegistry {
  public FastArrayList fastArrayList = new FastArrayList();
  private FastHashMap fastHashMap = new FastHashMap();
  private ClassTransformer classTransformer;
  private ClassTransformer classTransformer2;
  private ClassTransformer classTransformer3;
  private ClassTransformer classTransformer4;
  private ClassTransformer classTransformer5;
  private ClassTransformer classTransformer6;
  private ClassTransformer classTransformer7;
  private ClassTransformer classTransformer8;
  private ClassTransformer classTransformer9;
  private ClassTransformer classTransformer10;
  public VulkanModSwapChainTransformer vulkanModSwapChainTransfor;
  private HookRegistry hookRegistry;
  private DoomsDay doomsDay;

  public final ClassTransformer getClassTransformer(String text) {
    for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
      ClassTransformer classTransformer11;
      if ((classTransformer11 = (ClassTransformer) this.fastArrayList.getObject(index)).mappedClass
              != null
          && classTransformer11.mappedClass.string != null
          && text.hashCode() == classTransformer11.mappedClass.string.hashCode()
          && text.equals(classTransformer11.mappedClass.string)) {
        return (ClassTransformer) this.fastArrayList.getObject(index);
      }
    }

    return null;
  }

  public TransformerRegistry(HookRegistry hookRegistry2, DoomsDay doomsDay2) {
    MinecraftVersion minecraftVersion = doomsDay2.clientState.minecraftVersion;
    this.hookRegistry = hookRegistry2;
    this.doomsDay = doomsDay2;
    this.vulkanModSwapChainTransfor = new VulkanModSwapChainTransformer(hookRegistry2, doomsDay2);
    this.fastArrayList.matchesObject(this.vulkanModSwapChainTransfor);
    this.fastArrayList.matchesObject(new LivingEntitySprintTransformer(hookRegistry2, doomsDay2));
    this.fastArrayList.matchesObject(new MultiPlayerModeTransformer(hookRegistry2, doomsDay2));
    this.fastArrayList.matchesObject(new GameRendererPipelineTransformer(hookRegistry2, doomsDay2));
    if (minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V26_2)) {
      this.fastArrayList.matchesObject(
          new GameRendererFovLegacyTransformer(hookRegistry2, doomsDay2));
    }

    this.fastArrayList.matchesObject(new ContainerWindowClickTransformer(hookRegistry2, doomsDay2));
    this.fastArrayList.matchesObject(new LocalPlayerAiInputTransformer(hookRegistry2, doomsDay2));
    this.fastArrayList.matchesObject(new LevelRendererWorldTransformer(hookRegistry2, doomsDay2));
    this.fastArrayList.matchesObject(new LocalPlayerMotionTransformer(hookRegistry2, doomsDay2));
    this.fastArrayList.matchesObject(new EntityMotionTransformer(hookRegistry2, doomsDay2));
    this.fastArrayList.matchesObject(new NettyConnectionTransformer(hookRegistry2, doomsDay2));
    this.fastArrayList.matchesObject(new BlockFaceRenderTransformer(hookRegistry2, doomsDay2));
    this.fastArrayList.matchesObject(new PlayerInteractTransformer(hookRegistry2, doomsDay2));
    this.fastArrayList.matchesObject(new CollisionShapeTransformer(hookRegistry2, doomsDay2));
    this.fastArrayList.matchesObject(new EntityShadowRenderTransformer(hookRegistry2, doomsDay2));
    this.fastArrayList.matchesObject(new EntityOutlinePassTransformer(hookRegistry2, doomsDay2));
    this.fastArrayList.matchesObject(new PlayerShieldUseTransformer(hookRegistry2, doomsDay2));
    this.fastArrayList.matchesObject(
        new EntityRenderDispatcherTransformer(hookRegistry2, doomsDay2));
    this.fastArrayList.matchesObject(new WorldTickTransformer(hookRegistry2, doomsDay2));
    this.fastArrayList.matchesObject(new ClientLevelEntityTransformer(hookRegistry2, doomsDay2));
    this.fastArrayList.matchesObject(new WorldFeatureSubmitTransformer(hookRegistry2, doomsDay2));
    this.getClassTransformer(new SalwyrrCheatDetectTransformer(hookRegistry2, doomsDay2));
    if (minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_17)) {
      this.fastArrayList.matchesObject(new ClientBrandNameTransformer(hookRegistry2, doomsDay2));
    }

    minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_14);
    minecraftVersion.supportsMinecraftVersion(MinecraftVersion.V1_12_2);
    if (minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_16)) {
      this.fastArrayList.matchesObject(
          new CollisionShapeLegacyTransformer(hookRegistry2, doomsDay2));
      this.classTransformer5 =
          this.getClassTransformer(new SodiumBlockRendererTransformer(hookRegistry2, doomsDay2));
      this.classTransformer6 =
          this.getClassTransformer(
              new SodiumModelBlockRendererTransformer(hookRegistry2, doomsDay2));
      this.classTransformer7 =
          this.getClassTransformer(
              new SodiumTerrainVisibilityTransformer(hookRegistry2, doomsDay2));
      this.classTransformer8 =
          this.getClassTransformer(new SodiumFluidRendererTransformer(hookRegistry2, doomsDay2));
      this.classTransformer3 =
          this.getClassTransformer(new IndigoTerrainRenderTransformer(hookRegistry2, doomsDay2));
      this.classTransformer4 =
          this.getClassTransformer(new IndigoPipelineTransformer(hookRegistry2, doomsDay2));
      this.classTransformer =
          this.getClassTransformer(new IndigoQuadShadingTransformer(hookRegistry2, doomsDay2));
      this.classTransformer2 =
          this.getClassTransformer(new IndiumBlockRendererTransformer(hookRegistry2, doomsDay2));
      this.classTransformer10 =
          this.getClassTransformer(new SodiumFluidCullingTransformer(hookRegistry2, doomsDay2));
      if (minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V26_1)) {
        this.classTransformer9 =
            this.getClassTransformer(new IndigoBlockCullingTransformer(hookRegistry2, doomsDay2));
      }
    }

    if (minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_9, MinecraftVersion.V1_12_2)) {
      this.fastArrayList.matchesObject(new AbstractBlockStateTransformer(hookRegistry2, doomsDay2));
    }

    if (minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
      this.fastArrayList.matchesObject(
          new LiquidCollisionBoundsTransformer(hookRegistry2, doomsDay2));
      this.fastArrayList.matchesObject(new RenderGlobalTransformer(hookRegistry2, doomsDay2));
      this.fastArrayList.matchesObject(new RenderManagerTransformer(hookRegistry2, doomsDay2));
      this.fastArrayList.matchesObject(new GameRendererFovTransformer(hookRegistry2, doomsDay2));
    }

    if (minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_8, MinecraftVersion.V1_14_4)) {
      this.fastArrayList.matchesObject(new SoulSandCollisionTransformer(hookRegistry2, doomsDay2));
    }

    minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_15);
    if (minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_13)) {
      this.fastArrayList.matchesObject(new LightTextureUpdateTransformer(hookRegistry2, doomsDay2));
      this.fastArrayList.matchesObject(new BlockRayTraceTransformer(hookRegistry2, doomsDay2));
      this.fastArrayList.matchesObject(new EntityStepHeightTransformer(hookRegistry2, doomsDay2));
      if (WindowsEnvironmentKeys.canRun()) {
        this.getClassTransformer(new GlfwMouseButtonTransformer(hookRegistry2, doomsDay2));
      }

      this.fastArrayList.matchesObject(new ItemUseCooldownTransformer(hookRegistry2, doomsDay2));
    }

    if (minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_9)) {
      this.fastArrayList.matchesObject(new InputKeyPressTransformer(hookRegistry2, doomsDay2));
      this.fastArrayList.matchesObject(new MotionUpdateLegacyTransformer(hookRegistry2, doomsDay2));
    }

    if (minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_11)) {
      this.fastArrayList.matchesObject(
          new MinecraftClientTickTransformer(hookRegistry2, doomsDay2));
    }
  }

  private ClassTransformer getClassTransformer(ClassTransformer classTransformer11) {
    ProtectedString[] protectedStrings = classTransformer11.mappedClass.protectedStrings;

    for (int protectedStringIndex = 0;
        protectedStringIndex < protectedStrings.length;
        protectedStringIndex++) {
      this.doomsDay.bootstrapContext.hashMap3.put(
          protectedStrings[protectedStringIndex], classTransformer11.mappedClass);
    }

    this.fastArrayList.matchesObject(classTransformer11);
    return classTransformer11;
  }

  private boolean matchesByteArray(byte[] bytes) {
    ClassReader classReader = new ClassReader(bytes);
    ClassNode classNode = new ClassNode();
    classReader.applyClassVisitor(classNode, 0);

    for (int list12Index = 0; list12Index < classNode.list12.size(); list12Index++) {
      MethodNode methodNode = (MethodNode) classNode.list12.get(list12Index);
      byte byteValue = 0;

      for (int index = 0; index < methodNode.insnList.getIndex(); index++) {
        AbstractInsnNode abstractInsnNode = methodNode.insnList.getAbstractInsnNode(index);
        if (byteValue != 0) {
          if (!(abstractInsnNode instanceof LdcInsnNode)) {
            IntInsnNode intInsnNode;
            if (abstractInsnNode instanceof IntInsnNode
                && ((intInsnNode = (IntInsnNode) abstractInsnNode).getIndex() == 16
                    || intInsnNode.getIndex() == 17)
                && this.hookRegistry.getHookCallEmitter(intInsnNode.size) != null) {
              return true;
            }
          } else {
            Object hookKey2 = ((LdcInsnNode) abstractInsnNode).object;
            if (!(((LdcInsnNode) abstractInsnNode).object instanceof String)) {
              if (this.hookRegistry.getHookCallEmitter(((Number) hookKey2).intValue()) != null) {
                return true;
              }
            } else {
              String hookKey = (String) hookKey2;
              for (int hookIndex = 0;
                  hookIndex < this.hookRegistry.fastArrayList.getIndex();
                  hookIndex++) {
                HookCallEmitter emitter =
                    (HookCallEmitter) this.hookRegistry.fastArrayList.getObject(hookIndex);
                if (emitter.string7.equals(hookKey)) {
                  return true;
                }
              }
            }
          }
        }

        if (abstractInsnNode instanceof MethodInsnNode) {
          MethodInsnNode methodInsnNode = (MethodInsnNode) abstractInsnNode;
          if (this.hookRegistry.index == 0) {
            for (int index2 = 0; index2 < this.hookRegistry.fastArrayList.getIndex(); index2++) {
              HookCallEmitter hookCallEmitter =
                  (HookCallEmitter) this.hookRegistry.fastArrayList.getObject(index2);
              if (methodInsnNode.string.equals(hookCallEmitter.string)) {
                return true;
              }
            }
          } else if (StringTable.STR_JAVA_LANG_SYSTEM.checkString(methodInsnNode.string)
              && StringTable.STR_GETPROPERTIES.checkString(methodInsnNode.string2)) {
            byteValue = 1;
          }
        }
      }
    }

    return false;
  }

  public final byte[] createByteArray(String text, byte[] bytes, boolean flag) {
    ClassTransformer classTransformer11;
    if ((classTransformer11 = this.getClassTransformer(text)) == null) {
      return null;
    } else if (flag) {
      if (this.doomsDay.clientConfig.getProtectedString10() != null) {
        FileSystemProbe fileSystemProbe;
        (fileSystemProbe = new FileSystemProbe(this.doomsDay.clientConfig.getProtectedString10()))
            .isSupported();
        FileSystemProbe fileSystemProbe2;
        (fileSystemProbe2 =
                new FileSystemProbe(
                    fileSystemProbe, text.replace('/', '.') + StringTable.STR_CLASS2.readString()))
            .setByteArray(bytes);
        ClientLog.setProtectedCharSeque(
            new ProtectedStringBuilder(StringTable.STR_WRITING)
                .appendProtectedCharSeque(fileSystemProbe2.getProtectedString()));
      }

      if (classTransformer11.enabled) {
        if (this.matchesByteArray(bytes)) {
          ClientLog.setProtectedCharSeque(
              new ProtectedStringBuilder(StringTable.STR_ALREADY_INJECTED).appendString(text));
        } else {
          ClientLog.setProtectedCharSeque(
              new ProtectedStringBuilder(StringTable.STR_INJECTING_PROCESSED_BUT_EMPTY_CLAS)
                  .appendString(text));
          bytes = classTransformer11.findByteArray(bytes);
        }
      } else {
        ClientLog.setProtectedCharSeque(
            new ProtectedStringBuilder(StringTable.STR_INJECTING_CLASS).appendString(text));
        bytes = classTransformer11.findByteArray(bytes);
        classTransformer11.enabled = true;
      }

      if (this.doomsDay.clientConfig.getProtectedString10() != null) {
        FileSystemProbe fileSystemProbe3;
        (fileSystemProbe3 = new FileSystemProbe(this.doomsDay.clientConfig.getProtectedString10()))
            .isSupported();
        FileSystemProbe fileSystemProbe4;
        (fileSystemProbe4 =
                new FileSystemProbe(
                    fileSystemProbe3,
                    text.replace('/', '.') + StringTable.STR_INJ_CLASS.readString()))
            .setByteArray(bytes);
        ClientLog.setProtectedCharSeque(
            new ProtectedStringBuilder(StringTable.STR_WRITING)
                .appendProtectedCharSeque(fileSystemProbe4.getProtectedString()));
      }

      return bytes;
    } else if (this.matchesByteArray(bytes)) {
      return classTransformer11.getByteArray();
    } else {
      if (!WindowsEnvironmentKeys.matchesByteArray(bytes, classTransformer11.getByteArray())) {
        ClientLog.setProtectedCharSeque(StringTable.STR_ARRAYS_EQUALS);
      }

      return bytes;
    }
  }
}
