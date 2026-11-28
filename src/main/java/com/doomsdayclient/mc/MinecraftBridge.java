package com.doomsdayclient.mc;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.mc.block.BlockColorTintAccess;
import com.doomsdayclient.mc.block.BlockStateLookup;
import com.doomsdayclient.mc.chat.ClientChatSender;
import com.doomsdayclient.mc.client.GameScreenStateAccess;
import com.doomsdayclient.mc.client.MinecraftClientAccess;
import com.doomsdayclient.mc.client.TickDeltaTimerAccess;
import com.doomsdayclient.mc.combat.AttackCooldownCalculator;
import com.doomsdayclient.mc.combat.AttackInteractionHandler;
import com.doomsdayclient.mc.combat.ItemCooldownQuery;
import com.doomsdayclient.mc.combat.ItemDamageCalculation;
import com.doomsdayclient.mc.combat.SwingProgressAccess;
import com.doomsdayclient.mc.combat.WeaponSwingSpeedHelper;
import com.doomsdayclient.mc.entity.EntityRelationCheck;
import com.doomsdayclient.mc.entity.EntityVisibilityQuery;
import com.doomsdayclient.mc.entity.LivingHealthCheck;
import com.doomsdayclient.mc.entity.MinecraftGameBridge;
import com.doomsdayclient.mc.entity.PlayerSkinAccess;
import com.doomsdayclient.mc.gui.GuiRenderOptionsAccess;
import com.doomsdayclient.mc.gui.HudOverlayHelper;
import com.doomsdayclient.mc.input.KeyBindingQuery;
import com.doomsdayclient.mc.input.MouseCursorDeltaAccess;
import com.doomsdayclient.mc.inventory.ContainerScreenCloser;
import com.doomsdayclient.mc.inventory.ContainerSlotMoveHelper;
import com.doomsdayclient.mc.inventory.ContainerWindowClickAccess;
import com.doomsdayclient.mc.inventory.InventorySlotFilter;
import com.doomsdayclient.mc.inventory.ScreenSlotIndexAccess;
import com.doomsdayclient.mc.item.IndexedItemLookup;
import com.doomsdayclient.mc.item.ItemStackTransform;
import com.doomsdayclient.mc.physics.EntityReachCalculator;
import com.doomsdayclient.mc.player.EquippedHandsAccess;
import com.doomsdayclient.mc.player.PlayerMovementState;
import com.doomsdayclient.mc.player.PlayerPoseHandler;
import com.doomsdayclient.mc.player.PlayerSwingHandler;
import com.doomsdayclient.mc.render.DrawContextFactory;
import com.doomsdayclient.mc.render.FramebufferIdAccess;
import com.doomsdayclient.mc.render.MatrixStackTransform;
import com.doomsdayclient.mc.render.PostChainEffectAccess;
import com.doomsdayclient.mc.render.RenderMatrixSyncHelper;
import com.doomsdayclient.mc.render.VertexRenderFlushHelper;
import com.doomsdayclient.mc.util.IdentifierFactory;
import com.doomsdayclient.mc.util.NamespacedIdFactory;
import com.doomsdayclient.mc.window.GameWindowTimer;
import com.doomsdayclient.mc.window.GlViewportHelper;
import com.doomsdayclient.mc.world.BlockEntityLookup;
import com.doomsdayclient.mc.world.BlockEntityQuery;
import com.doomsdayclient.mc.world.BlockPlaceCheckAccess;
import com.doomsdayclient.mc.world.ClientWorldEntitiesAccess;
import com.doomsdayclient.mc.world.HitResultRayTraceAccess;
import com.doomsdayclient.mc.world.WorldChunkBlockAccess;
import com.doomsdayclient.mc.world.WorldParticleEmitter;
import com.doomsdayclient.module.ModuleManager;

public class MinecraftBridge {
  public ModuleManager moduleManager;
  public HudOverlayHelper hudOverlayHelper;
  public GameWindowTimer gameWindowTimer;
  public GameScreenStateAccess gameScreenStateAccess;
  public PlayerSkinAccess playerSkinAccess;
  public TickDeltaTimerAccess tickDeltaTimerAccess;
  public BlockEntityLookup blockEntityLookup;
  public BlockColorTintAccess blockColorTintAccess;
  public AttackInteractionHandler attackInteractionHandler;
  public GlViewportHelper glViewportHelper;
  public ClientWorldEntitiesAccess clientWorldEntitiesAccess;
  public BlockPlaceCheckAccess blockPlaceCheckAccess;
  public ItemCooldownQuery itemCooldownQuery;
  public EntityRelationCheck entityRelationCheck;
  public BlockEntityQuery blockEntityQuery;
  public EntityReachCalculator entityReachCalculator;
  public PlayerPoseHandler playerPoseHandler;
  public RenderMatrixSyncHelper renderMatrixSyncHelper;
  public IndexedItemLookup indexedItemLookup;
  public PostChainEffectAccess postChainEffectAccess;
  public VertexRenderFlushHelper vertexRenderFlushHelper;
  public ContainerWindowClickAccess containerWindowClickAccess;
  public ContainerSlotMoveHelper containerSlotMoveHelper;
  public ContainerScreenCloser containerScreenCloser;
  public WeaponSwingSpeedHelper weaponSwingSpeedHelper;
  public AttackCooldownCalculator attackCooldownCalculator;
  public ScreenSlotIndexAccess screenSlotIndexAccess;
  public FramebufferIdAccess framebufferIdAccess;
  public LivingHealthCheck livingHealthCheck;
  public EntityVisibilityQuery entityVisibilityQuery;
  public NamespacedIdFactory namespacedIdFactory;
  public InventorySlotFilter inventorySlotFilter;
  public MouseCursorDeltaAccess mouseCursorDeltaAccess;
  public IdentifierFactory identifierFactory;
  public KeyBindingQuery keyBindingQuery;
  public WorldChunkBlockAccess worldChunkBlockAccess;
  public PlayerSwingHandler playerSwingHandler;
  public ItemStackTransform itemStackTransform;
  public EquippedHandsAccess equippedHandsAccess;
  public SwingProgressAccess swingProgressAccess;
  public BlockStateLookup blockStateLookup;
  public MatrixStackTransform matrixStackTransform;
  public DrawContextFactory drawContextFactory;
  public HitResultRayTraceAccess hitResultRayTraceAccess;
  public ItemDamageCalculation itemDamageCalculation;
  public WorldParticleEmitter worldParticleEmitter;
  public MinecraftClientAccess minecraftClientAccess;
  public MinecraftGameBridge minecraftGameBridge;
  public PlayerMovementState playerMovementState;
  public GuiRenderOptionsAccess guiRenderOptionsAccess;
  public ClientChatSender clientChatSender;

  public MinecraftBridge(ModuleManager moduleManager2, MinecraftVersion minecraftVersion) {
    this.moduleManager = moduleManager2;
    this.gameWindowTimer =
        (GameWindowTimer)
            this.getVersionedAccessor(GameWindowTimer.getGameWindowTimer(minecraftVersion));
    this.identifierFactory =
        (IdentifierFactory)
            this.getVersionedAccessor(IdentifierFactory.getIdentifierFactory(minecraftVersion));
    this.gameScreenStateAccess =
        (GameScreenStateAccess)
            this.getVersionedAccessor(
                GameScreenStateAccess.getGameScreenStateAcc(minecraftVersion));
    this.playerSwingHandler =
        (PlayerSwingHandler)
            this.getVersionedAccessor(PlayerSwingHandler.getPlayerSwingHandler(minecraftVersion));
    this.worldChunkBlockAccess =
        (WorldChunkBlockAccess)
            this.getVersionedAccessor(
                WorldChunkBlockAccess.getWorldChunkBlockAcc(minecraftVersion));
    this.minecraftClientAccess =
        (MinecraftClientAccess)
            this.getVersionedAccessor(MinecraftClientAccess.getMinecraftClientAcc(moduleManager2));
    this.postChainEffectAccess =
        (PostChainEffectAccess)
            this.getVersionedAccessor(
                PostChainEffectAccess.getPostChainEffectAcc(minecraftVersion));
    this.framebufferIdAccess =
        (FramebufferIdAccess)
            this.getVersionedAccessor(FramebufferIdAccess.getFramebufferIdAcces(minecraftVersion));
  }

  public final VersionedAccessor getVersionedAccessor(VersionedAccessor versionedAccessor) {
    if (versionedAccessor != null) {
      versionedAccessor.moduleManager = this.moduleManager;
      versionedAccessor.setModuleManager(this.moduleManager);
    }

    return versionedAccessor;
  }
}
