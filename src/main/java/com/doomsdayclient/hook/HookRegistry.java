package com.doomsdayclient.hook;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.event.ActiveRenderInfoIsThirdPersonHook;
import com.doomsdayclient.event.AiHook;
import com.doomsdayclient.event.BlockShouldRenderFaceHook;
import com.doomsdayclient.event.BlockStateGetCollisionShapeBlockHook;
import com.doomsdayclient.event.CameraMatrixCaptureHook;
import com.doomsdayclient.event.CameraPostUpdateHook;
import com.doomsdayclient.event.CanBeSteeredHook;
import com.doomsdayclient.event.CancelPortalCloseGuiHook;
import com.doomsdayclient.event.CancelResetBlockRemovingHook;
import com.doomsdayclient.event.CancelRotateArmHook;
import com.doomsdayclient.event.CancelSuffocationOverlayHook;
import com.doomsdayclient.event.ClickMouseHook;
import com.doomsdayclient.event.GameCallbackHookResolver;
import com.doomsdayclient.event.GetBlockLightValueHook;
import com.doomsdayclient.event.GetBoundsBlockPortalHook;
import com.doomsdayclient.event.GetCollisionShapeBlockHook;
import com.doomsdayclient.event.GetFovModifierDoubleHook;
import com.doomsdayclient.event.GetFovModifierFloatHook;
import com.doomsdayclient.event.HandleFluidAccelerationHook;
import com.doomsdayclient.event.HandleLevelChunkHook;
import com.doomsdayclient.event.HandleMaterialAccelerationHook;
import com.doomsdayclient.event.IndigoBufferQuadHook;
import com.doomsdayclient.event.IndiumBufferQuadHook;
import com.doomsdayclient.event.IsAdjacentFluidSameAsHook;
import com.doomsdayclient.event.IsCurrentViewEntityHook;
import com.doomsdayclient.event.IsHorseSaddledHook;
import com.doomsdayclient.event.IsInLavaHook;
import com.doomsdayclient.event.IsNeighbourSideCoveredHook;
import com.doomsdayclient.event.IsPotionActiveHook;
import com.doomsdayclient.event.IsPushedEntityByWaterHook;
import com.doomsdayclient.event.KeyboardIsKeyDownHook;
import com.doomsdayclient.event.MouseIsButtonDownHook;
import com.doomsdayclient.event.OnApplyEntityCollisionHook;
import com.doomsdayclient.event.OnCactusCollisionBoundsHook;
import com.doomsdayclient.event.OnDispatchPacketHook;
import com.doomsdayclient.event.OnFireCollisionBoundsHook;
import com.doomsdayclient.event.OnHurtCamHook;
import com.doomsdayclient.event.OnIsAmbienOcclusionEnabledHook;
import com.doomsdayclient.event.OnJumpHook;
import com.doomsdayclient.event.OnKeyEvent;
import com.doomsdayclient.event.OnLiquidCollisionBoundsHook;
import com.doomsdayclient.event.OnLoadWorldHook;
import com.doomsdayclient.event.OnModifyAccelerationLiquidHook;
import com.doomsdayclient.event.OnMouseCursorPosCallback;
import com.doomsdayclient.event.OnMouseEvent;
import com.doomsdayclient.event.OnMouseScrollHook;
import com.doomsdayclient.event.OnMoveVectorHook;
import com.doomsdayclient.event.OnNewCharEvent;
import com.doomsdayclient.event.OnNewKeyEvent;
import com.doomsdayclient.event.OnNewMouseButtonEvent;
import com.doomsdayclient.event.OnPlayerDestroyBlockHook;
import com.doomsdayclient.event.OnPushOutOfBlocksHook;
import com.doomsdayclient.event.OnReceivePacketHook;
import com.doomsdayclient.event.OnRenderBlockModelHook;
import com.doomsdayclient.event.OnRenderFluidHook;
import com.doomsdayclient.event.OnRenderTileEntityHook;
import com.doomsdayclient.event.OnReturnRightClickMouseHook;
import com.doomsdayclient.event.OnServerConnectHook;
import com.doomsdayclient.event.OnSetBlockStateHook;
import com.doomsdayclient.event.OnSlowDownHook;
import com.doomsdayclient.event.OnSoulSandEntityCollisionHook;
import com.doomsdayclient.event.OnStepHook;
import com.doomsdayclient.event.OnWebCollisionBoundsHook;
import com.doomsdayclient.event.PlayerControllerTickHook;
import com.doomsdayclient.event.PlayerGetPitchHook;
import com.doomsdayclient.event.PlayerGetYawHook;
import com.doomsdayclient.event.PostGetMouseOverHook;
import com.doomsdayclient.event.PostMotionUpdateHook;
import com.doomsdayclient.event.PostNotifyStepHook;
import com.doomsdayclient.event.PostPacketSendHook;
import com.doomsdayclient.event.PostProcessKeybindsHook;
import com.doomsdayclient.event.PostReceivePacketHook;
import com.doomsdayclient.event.PostRenderEntitiesHook;
import com.doomsdayclient.event.PostRenderGameOverlayHook;
import com.doomsdayclient.event.PostRenderGuiHook;
import com.doomsdayclient.event.PostTickHook;
import com.doomsdayclient.event.PostUpdateLightHook;
import com.doomsdayclient.event.PreAddCollisionBoxToListHook;
import com.doomsdayclient.event.PreEntityTurnHook;
import com.doomsdayclient.event.PreGetMouseOverHook;
import com.doomsdayclient.event.PreMotionUpdateHook;
import com.doomsdayclient.event.PreNotifyStepHook;
import com.doomsdayclient.event.PrePacketSendHook;
import com.doomsdayclient.event.PrePlayerTickHook;
import com.doomsdayclient.event.PreProcessKeybindsHook;
import com.doomsdayclient.event.PreReadInputHook;
import com.doomsdayclient.event.PreRenderDebugBoundsHook;
import com.doomsdayclient.event.PreRenderEntitiesHook;
import com.doomsdayclient.event.PreRenderGameOverlayHook;
import com.doomsdayclient.event.PreTickHook;
import com.doomsdayclient.event.PreUpdateCameraAndRenderHook;
import com.doomsdayclient.event.PreUpdateDisplayHook;
import com.doomsdayclient.event.PreUpdateLightHook;
import com.doomsdayclient.event.RenderBossHealthHook;
import com.doomsdayclient.event.RenderDebugOverlayHook;
import com.doomsdayclient.event.RenderEntityHook;
import com.doomsdayclient.event.RenderFireHook;
import com.doomsdayclient.event.RenderPumpkinHook;
import com.doomsdayclient.event.RenderScoreboardHook;
import com.doomsdayclient.event.RenderWaterOverlayHook;
import com.doomsdayclient.event.SetBlockBoundBlockPortalHook_1_8_8;
import com.doomsdayclient.event.SetBlockStateHook;
import com.doomsdayclient.event.SetMotionMultiplierHook;
import com.doomsdayclient.event.SetSprintingHook;
import com.doomsdayclient.event.ShouldRenderFaceHook;
import com.doomsdayclient.event.ShouldRenderPlayerHook;
import com.doomsdayclient.event.ShouldSideRenderHook_1_8_8;
import com.doomsdayclient.event.SodiumBlockRendererHook;
import com.doomsdayclient.event.SodiumFluidRendererHook;
import com.doomsdayclient.event.SodiumOcclusionCacheHook;
import com.doomsdayclient.event.StateImplShouldSideRenderHook;
import com.doomsdayclient.event.TickHook;
import com.doomsdayclient.event.TimerAdvanceTimeHook;
import com.doomsdayclient.event.UpdatePlayerMoveHook;
import com.doomsdayclient.event.ViewFrustrumPreUpdateChunkPositionsHook;
import com.doomsdayclient.event.VisGraphGetVisibleFacingHook;
import com.doomsdayclient.event.VisGraphSetOpaqueCubeHook;
import com.doomsdayclient.event.listener.ActiveRenderInfoIsThirdPersonListener;
import com.doomsdayclient.event.listener.AiListener;
import com.doomsdayclient.event.listener.BlockShouldRenderFaceListener;
import com.doomsdayclient.event.listener.BlockStateGetCollisionShapeBlockListener;
import com.doomsdayclient.event.listener.CameraMatrixCaptureListener;
import com.doomsdayclient.event.listener.CameraPostUpdateListener;
import com.doomsdayclient.event.listener.CanBeSteeredListener;
import com.doomsdayclient.event.listener.CancelPortalCloseGuiListener;
import com.doomsdayclient.event.listener.CancelResetBlockRemovingListener;
import com.doomsdayclient.event.listener.CancelRotateArmListener;
import com.doomsdayclient.event.listener.CancelSuffocationOverlayListener;
import com.doomsdayclient.event.listener.ClickMouseListener;
import com.doomsdayclient.event.listener.GameCallbackHookResolverListener;
import com.doomsdayclient.event.listener.GetBlockLightValueListener;
import com.doomsdayclient.event.listener.GetBoundsBlockPortalListener;
import com.doomsdayclient.event.listener.GetCollisionShapeBlockListener;
import com.doomsdayclient.event.listener.GetFovModifierDoubleListener;
import com.doomsdayclient.event.listener.GetFovModifierFloatListener;
import com.doomsdayclient.event.listener.HandleFluidAccelerationListener;
import com.doomsdayclient.event.listener.HandleLevelChunkListener;
import com.doomsdayclient.event.listener.HandleMaterialAccelerationListener;
import com.doomsdayclient.event.listener.IndigoBufferQuadListener;
import com.doomsdayclient.event.listener.IndiumBufferQuadListener;
import com.doomsdayclient.event.listener.IsAdjacentFluidSameAsListener;
import com.doomsdayclient.event.listener.IsCurrentViewEntityListener;
import com.doomsdayclient.event.listener.IsHorseSaddledListener;
import com.doomsdayclient.event.listener.IsInLavaListener;
import com.doomsdayclient.event.listener.IsNeighbourSideCoveredListener;
import com.doomsdayclient.event.listener.IsPotionActiveListener;
import com.doomsdayclient.event.listener.IsPushedEntityByWaterListener;
import com.doomsdayclient.event.listener.KeyboardIsKeyDownListener;
import com.doomsdayclient.event.listener.MouseIsButtonDownListener;
import com.doomsdayclient.event.listener.OnApplyEntityCollisionListener;
import com.doomsdayclient.event.listener.OnCactusCollisionBoundsListener;
import com.doomsdayclient.event.listener.OnDispatchPacketListener;
import com.doomsdayclient.event.listener.OnFireCollisionBoundsListener;
import com.doomsdayclient.event.listener.OnHurtCamListener;
import com.doomsdayclient.event.listener.OnIsAmbienOcclusionEnabledListener;
import com.doomsdayclient.event.listener.OnJumpListener;
import com.doomsdayclient.event.listener.OnKeyListener;
import com.doomsdayclient.event.listener.OnLiquidCollisionBoundsListener;
import com.doomsdayclient.event.listener.OnLoadWorldListener;
import com.doomsdayclient.event.listener.OnModifyAccelerationLiquidListener;
import com.doomsdayclient.event.listener.OnMouseCursorPosListener;
import com.doomsdayclient.event.listener.OnMouseListener;
import com.doomsdayclient.event.listener.OnMouseScrollListener;
import com.doomsdayclient.event.listener.OnMoveVectorListener;
import com.doomsdayclient.event.listener.OnNewCharListener;
import com.doomsdayclient.event.listener.OnNewKeyListener;
import com.doomsdayclient.event.listener.OnNewMouseButtonListener;
import com.doomsdayclient.event.listener.OnPlayerDestroyBlockListener;
import com.doomsdayclient.event.listener.OnPushOutOfBlocksListener;
import com.doomsdayclient.event.listener.OnReceivePacketListener;
import com.doomsdayclient.event.listener.OnRenderBlockModelListener;
import com.doomsdayclient.event.listener.OnRenderFluidListener;
import com.doomsdayclient.event.listener.OnRenderTileEntityListener;
import com.doomsdayclient.event.listener.OnReturnRightClickMouseListener;
import com.doomsdayclient.event.listener.OnServerConnectListener;
import com.doomsdayclient.event.listener.OnSetBlockStateListener;
import com.doomsdayclient.event.listener.OnSlowDownListener;
import com.doomsdayclient.event.listener.OnSoulSandEntityCollisionListener;
import com.doomsdayclient.event.listener.OnStepListener;
import com.doomsdayclient.event.listener.OnWebCollisionBoundsListener;
import com.doomsdayclient.event.listener.PlayerControllerTickListener;
import com.doomsdayclient.event.listener.PlayerGetPitchListener;
import com.doomsdayclient.event.listener.PlayerGetYawListener;
import com.doomsdayclient.event.listener.PostGetMouseOverListener;
import com.doomsdayclient.event.listener.PostMotionUpdateListener;
import com.doomsdayclient.event.listener.PostNotifyStepListener;
import com.doomsdayclient.event.listener.PostPacketSendListener;
import com.doomsdayclient.event.listener.PostProcessKeybindsListener;
import com.doomsdayclient.event.listener.PostReceivePacketListener;
import com.doomsdayclient.event.listener.PostRenderEntitiesListener;
import com.doomsdayclient.event.listener.PostRenderGameOverlayListener;
import com.doomsdayclient.event.listener.PostRenderGuiListener;
import com.doomsdayclient.event.listener.PostTickListener;
import com.doomsdayclient.event.listener.PostUpdateLightListener;
import com.doomsdayclient.event.listener.PreAddCollisionBoxToListListener;
import com.doomsdayclient.event.listener.PreEntityTurnListener;
import com.doomsdayclient.event.listener.PreGetMouseOverListener;
import com.doomsdayclient.event.listener.PreMotionUpdateListener;
import com.doomsdayclient.event.listener.PreNotifyStepListener;
import com.doomsdayclient.event.listener.PrePacketSendListener;
import com.doomsdayclient.event.listener.PrePlayerTickListener;
import com.doomsdayclient.event.listener.PreProcessKeybindsListener;
import com.doomsdayclient.event.listener.PreReadInputListener;
import com.doomsdayclient.event.listener.PreRenderDebugBoundsListener;
import com.doomsdayclient.event.listener.PreRenderEntitiesListener;
import com.doomsdayclient.event.listener.PreRenderGameOverlayListener;
import com.doomsdayclient.event.listener.PreTickListener;
import com.doomsdayclient.event.listener.PreUpdateCameraAndRenderListener;
import com.doomsdayclient.event.listener.PreUpdateDisplayListener;
import com.doomsdayclient.event.listener.PreUpdateLightListener;
import com.doomsdayclient.event.listener.RenderBossHealthListener;
import com.doomsdayclient.event.listener.RenderDebugOverlayListener;
import com.doomsdayclient.event.listener.RenderEntityListener;
import com.doomsdayclient.event.listener.RenderFireListener;
import com.doomsdayclient.event.listener.RenderPumpkinListener;
import com.doomsdayclient.event.listener.RenderScoreboardListener;
import com.doomsdayclient.event.listener.RenderWaterOverlayListener;
import com.doomsdayclient.event.listener.SetBlockBoundBlockPortalListener_1_8_8;
import com.doomsdayclient.event.listener.SetBlockStateListener;
import com.doomsdayclient.event.listener.SetMotionMultiplierListener;
import com.doomsdayclient.event.listener.SetSprintingListener;
import com.doomsdayclient.event.listener.ShouldRenderFaceListener;
import com.doomsdayclient.event.listener.ShouldRenderPlayerListener;
import com.doomsdayclient.event.listener.ShouldSideRenderListener_1_8_8;
import com.doomsdayclient.event.listener.SodiumBlockRendererListener;
import com.doomsdayclient.event.listener.SodiumFluidRendererListener;
import com.doomsdayclient.event.listener.SodiumOcclusionCacheListener;
import com.doomsdayclient.event.listener.StateImplShouldSideRenderListener;
import com.doomsdayclient.event.listener.TickListener;
import com.doomsdayclient.event.listener.TimerAdvanceTimeListener;
import com.doomsdayclient.event.listener.UpdatePlayerMoveListener;
import com.doomsdayclient.event.listener.ViewFrustrumPreUpdateChunkPositionsListener;
import com.doomsdayclient.event.listener.VisGraphGetVisibleFacingListener;
import com.doomsdayclient.event.listener.VisGraphSetOpaqueCubeListener;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.platform.probe.ProbeUtil;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;

public class HookRegistry {
  public FastArrayList fastArrayList = new FastArrayList();
  private FastArrayList fastArrayList2 = new FastArrayList();
  public final DoomsDay doomsDay;
  public HookCallEmitter hookCallEmitter;
  public HookCallEmitter hookCallEmitter2;
  public HookCallEmitter hookCallEmitter3;
  private HookCallEmitter hookCallEmitter4;
  public HookCallEmitter hookCallEmitter5;
  @Deprecated private HookCallEmitter hookCallEmitter6;
  public HookCallEmitter hookCallEmitter7;
  public HookCallEmitter hookCallEmitter8;
  public HookCallEmitter hookCallEmitter9;
  private HookCallEmitter hookCallEmitter10;
  private HookCallEmitter hookCallEmitter11;
  private HookCallEmitter hookCallEmitter12;
  public HookCallEmitter hookCallEmitter13;
  public HookCallEmitter hookCallEmitter14;
  public HookCallEmitter hookCallEmitter15;
  public HookCallEmitter hookCallEmitter16;
  public HookCallEmitter hookCallEmitter17;
  public HookCallEmitter hookCallEmitter18;
  public HookCallEmitter hookCallEmitter19;
  public HookCallEmitter hookCallEmitter20;
  public HookCallEmitter hookCallEmitter21;
  public HookCallEmitter hookCallEmitter22;
  public HookCallEmitter hookCallEmitter23;
  public HookCallEmitter hookCallEmitter24;
  public HookCallEmitter hookCallEmitter25;
  public HookCallEmitter hookCallEmitter26;
  public HookCallEmitter hookCallEmitter27;
  public HookCallEmitter hookCallEmitter28;
  public HookCallEmitter hookCallEmitter29;
  private HookCallEmitter hookCallEmitter30;
  private HookCallEmitter hookCallEmitter31;
  @Deprecated private HookCallEmitter hookCallEmitter32;
  @Deprecated private HookCallEmitter hookCallEmitter33;
  public HookCallEmitter hookCallEmitter34;
  public HookCallEmitter hookCallEmitter35;
  public HookCallEmitter hookCallEmitter36;
  public HookCallEmitter hookCallEmitter37;
  public HookCallEmitter hookCallEmitter38;
  public HookCallEmitter hookCallEmitter39;
  public HookCallEmitter hookCallEmitter40;
  public HookCallEmitter hookCallEmitter41;
  public HookCallEmitter hookCallEmitter42;
  public HookCallEmitter hookCallEmitter43;
  public HookCallEmitter hookCallEmitter44;
  public HookCallEmitter hookCallEmitter45;
  public HookCallEmitter hookCallEmitter46;
  public HookCallEmitter hookCallEmitter47;
  public HookCallEmitter hookCallEmitter48;
  public HookCallEmitter hookCallEmitter49;
  private HookCallEmitter hookCallEmitter50;
  public HookCallEmitter hookCallEmitter51;
  public HookCallEmitter hookCallEmitter52;
  @Deprecated private HookCallEmitter hookCallEmitter53;
  @Deprecated private HookCallEmitter hookCallEmitter54;
  @Deprecated private HookCallEmitter hookCallEmitter55;
  private HookCallEmitter hookCallEmitter56;
  public HookCallEmitter hookCallEmitter57;
  public HookCallEmitter hookCallEmitter58;
  public HookCallEmitter hookCallEmitter59;
  public HookCallEmitter hookCallEmitter60;
  public HookCallEmitter hookCallEmitter61;
  public HookCallEmitter hookCallEmitter62;
  public HookCallEmitter hookCallEmitter63;
  private HookCallEmitter hookCallEmitter64;
  @Deprecated private HookCallEmitter hookCallEmitter65;
  public HookCallEmitter hookCallEmitter66;
  public HookCallEmitter hookCallEmitter67;
  public HookCallEmitter hookCallEmitter68;
  public HookCallEmitter hookCallEmitter69;
  public HookCallEmitter hookCallEmitter70;
  @Deprecated private HookCallEmitter hookCallEmitter71;
  public HookCallEmitter hookCallEmitter72;
  @Deprecated private HookCallEmitter hookCallEmitter73;
  @Deprecated private HookCallEmitter hookCallEmitter74;
  public HookCallEmitter hookCallEmitter75;
  public HookCallEmitter hookCallEmitter76;
  public HookCallEmitter hookCallEmitter77;
  public HookCallEmitter hookCallEmitter78;
  public HookCallEmitter hookCallEmitter79;
  public HookCallEmitter hookCallEmitter80;
  public HookCallEmitter hookCallEmitter81;
  public HookCallEmitter hookCallEmitter82;
  public HookCallEmitter hookCallEmitter83;
  private HookCallEmitter hookCallEmitter84;
  private HookCallEmitter hookCallEmitter85;
  public HookCallEmitter hookCallEmitter86;
  public HookCallEmitter hookCallEmitter87;
  public HookCallEmitter hookCallEmitter88;
  public HookCallEmitter hookCallEmitter89;
  public HookCallEmitter hookCallEmitter90;
  public HookCallEmitter hookCallEmitter91;
  public HookCallEmitter hookCallEmitter92;
  @Deprecated private HookCallEmitter hookCallEmitter93;
  public HookCallEmitter hookCallEmitter94;
  public HookCallEmitter hookCallEmitter95;
  public HookCallEmitter hookCallEmitter96;
  public HookCallEmitter hookCallEmitter97;
  public HookCallEmitter hookCallEmitter98;
  public HookCallEmitter hookCallEmitter99;
  public HookCallEmitter hookCallEmitter100;
  public HookCallEmitter hookCallEmitter101;
  public HookCallEmitter hookCallEmitter102;
  @Deprecated public HookCallEmitter hookCallEmitter103;
  public HookCallEmitter hookCallEmitter104;
  @Deprecated private HookCallEmitter hookCallEmitter105;
  @Deprecated private HookCallEmitter hookCallEmitter106;
  public HookCallEmitter hookCallEmitter107;
  public HookCallEmitter hookCallEmitter108;
  public HookCallEmitter hookCallEmitter109;
  public HookCallEmitter hookCallEmitter110;
  public HookCallEmitter hookCallEmitter111;
  public HookCallEmitter hookCallEmitter112;
  public HookCallEmitter hookCallEmitter113;
  public HookCallEmitter hookCallEmitter114;
  public HookCallEmitter hookCallEmitter115;
  public HookCallEmitter hookCallEmitter116;
  public HookCallEmitter hookCallEmitter117;
  private String string;
  public int index = 1;
  private int count;

  public HookRegistry(DoomsDay doomsDay2) {
    this.doomsDay = doomsDay2;
    ProbeUtil probeUtil = new ProbeUtil();
    this.string = "" + (char) (probeUtil.findInt(-25) + 97) + (char) (probeUtil.findInt(-25) + 97);
    MinecraftVersion minecraftVersion = doomsDay2.minecraftVersion;
    MinecraftVersion minecraftVersion2 = doomsDay2.minecraftVersion2;
    this.hookCallEmitter =
        this.createHookCallEmitter(
            PreMotionUpdateHook.class,
            StringTable.STR_PREMOTIONUPDATE,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter2 =
        this.createHookCallEmitter(
            PostMotionUpdateHook.class,
            StringTable.STR_POSTMOTIONUPDATE,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter3 =
        this.createHookCallEmitter(
            OnMoveVectorHook.class,
            StringTable.STR_ONMOVEVECTOR,
            MinecraftVersion.V1_14,
            minecraftVersion2);
    this.hookCallEmitter5 =
        this.createHookCallEmitter(
            UpdatePlayerMoveHook.class,
            StringTable.STR_UPDATEPLAYERMOVE,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter6 =
        this.createHookCallEmitter(
            SetSprintingHook.class,
            StringTable.STR_SETSPRINTING,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter7 =
        this.createHookCallEmitter(
            PostRenderGameOverlayHook.class,
            StringTable.STR_POSTRENDERGAMEOVERLAY,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter8 =
        this.createHookCallEmitter(
            PreNotifyStepHook.class,
            StringTable.STR_PRENOTIFYSTEP,
            minecraftVersion,
            MinecraftVersion.V1_13_2);
    this.hookCallEmitter9 =
        this.createHookCallEmitter(
            PostNotifyStepHook.class,
            StringTable.STR_POSTNOTIFYSTEP,
            minecraftVersion,
            MinecraftVersion.V1_13_2);
    this.hookCallEmitter10 =
        this.createHookCallEmitter(
            OnLoadWorldHook.class,
            StringTable.STR_ONLOADWORLD,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter11 =
        this.createHookCallEmitter(
            OnNewKeyEvent.class,
            StringTable.STR_ONNEWKEYEVENT,
            MinecraftVersion.V1_13,
            minecraftVersion2);
    this.hookCallEmitter12 =
        this.createHookCallEmitter(
            OnNewCharEvent.class,
            StringTable.STR_ONNEWCHAREVENT,
            MinecraftVersion.V1_13,
            minecraftVersion2);
    this.hookCallEmitter13 =
        this.createHookCallEmitter(
            OnHurtCamHook.class, StringTable.STR_ONHURTCAM, minecraftVersion, minecraftVersion2);
    this.hookCallEmitter14 =
        this.createHookCallEmitter(
            OnStepHook.class, StringTable.STR_ONSTEP, MinecraftVersion.V1_14, minecraftVersion2);
    this.hookCallEmitter15 =
        this.createHookCallEmitter(
            OnReceivePacketHook.class,
            StringTable.STR_ONRECEIVEPACKET,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter17 =
        this.createHookCallEmitter(
            OnDispatchPacketHook.class,
            StringTable.STR_ONDISPATCHPACKET,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter18 =
        this.createHookCallEmitter(
            PrePacketSendHook.class,
            StringTable.STR_PREPACKETSEND,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter19 =
        this.createHookCallEmitter(
            PostPacketSendHook.class,
            StringTable.STR_POSTPACKETSEND,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter20 =
        this.createHookCallEmitter(
            PreUpdateLightHook.class,
            StringTable.STR_PREUPDATELIGHT,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter21 =
        this.createHookCallEmitter(
            PostUpdateLightHook.class,
            StringTable.STR_POSTUPDATELIGHT,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter22 =
        this.createHookCallEmitter(
            OnSlowDownHook.class, StringTable.STR_ONSLOWDOWN, minecraftVersion, minecraftVersion2);
    this.hookCallEmitter23 =
        this.createHookCallEmitter(
            OnApplyEntityCollisionHook.class,
            StringTable.STR_ONAPPLYENTITYCOLLISION,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter24 =
        this.createHookCallEmitter(
            OnPushOutOfBlocksHook.class,
            StringTable.STR_ONPUSHOUTOFBLOCKS,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter25 =
        this.createHookCallEmitter(
            GetFovModifierFloatHook.class,
            StringTable.STR_GETFOVMODIFERFLOAT,
            minecraftVersion,
            MinecraftVersion.V1_12_2);
    this.hookCallEmitter26 =
        this.createHookCallEmitter(
            GetFovModifierDoubleHook.class,
            StringTable.STR_GETFOVMODIFERDOUBLE,
            MinecraftVersion.V1_13,
            minecraftVersion2);
    this.hookCallEmitter28 =
        this.createHookCallEmitter(
            OnLiquidCollisionBoundsHook.class,
            StringTable.STR_ONLIQUIDCOLLISIONBB,
            minecraftVersion,
            MinecraftVersion.V1_12_2);
    this.hookCallEmitter29 =
        this.createHookCallEmitter(
            GetCollisionShapeBlockHook.class,
            StringTable.STR_GETCOLLISIONSHAPEBLOCK,
            MinecraftVersion.V1_13,
            minecraftVersion2);
    this.hookCallEmitter30 =
        this.createHookCallEmitter(
            OnMouseCursorPosCallback.class,
            StringTable.STR_ONMOUSECURSORPOSCALLBACK,
            MinecraftVersion.V1_13,
            MinecraftVersion.V1_13_2);
    this.hookCallEmitter32 =
        this.createHookCallEmitter(
            OnModifyAccelerationLiquidHook.class,
            StringTable.STR_ONMODIFYACCELERATIONLIQUID,
            minecraftVersion,
            MinecraftVersion.V1_12_2);
    this.hookCallEmitter33 =
        this.createHookCallEmitter(
            IsPushedEntityByWaterHook.class,
            StringTable.STR_ISPUSHEDENTITYBYWATER,
            MinecraftVersion.V1_13,
            minecraftVersion2);
    this.hookCallEmitter34 =
        this.createHookCallEmitter(
            OnSoulSandEntityCollisionHook.class,
            StringTable.STR_ONSOULSANDENTITYCOLLISION,
            minecraftVersion,
            MinecraftVersion.V1_14_4);
    this.hookCallEmitter35 =
        this.createHookCallEmitter(
            OnReturnRightClickMouseHook.class,
            StringTable.STR_ONRETURNRIGHTCLICKMOUSE,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter36 =
        this.createHookCallEmitter(
            OnCactusCollisionBoundsHook.class,
            StringTable.STR_ONCACTUSCOLLISIONBB,
            minecraftVersion,
            MinecraftVersion.V1_12_2);
    this.hookCallEmitter37 =
        this.createHookCallEmitter(
            OnFireCollisionBoundsHook.class,
            StringTable.STR_ONFIRECOLLISIONBB,
            minecraftVersion,
            MinecraftVersion.V1_12_2);
    this.hookCallEmitter38 =
        this.createHookCallEmitter(
            OnWebCollisionBoundsHook.class,
            StringTable.STR_ONWEBCOLLISIONBB,
            minecraftVersion,
            MinecraftVersion.V1_12_2);
    this.hookCallEmitter39 =
        this.createHookCallEmitter(
            CancelResetBlockRemovingHook.class,
            StringTable.STR_CANCELRESETBLOCKREMOVING,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter40 =
        this.createHookCallEmitter(
            StateImplShouldSideRenderHook.class,
            StringTable.STR_STATEIMPLSHOULDSIDERENDER,
            MinecraftVersion.V1_9,
            MinecraftVersion.V1_13_2);
    this.hookCallEmitter41 =
        this.createHookCallEmitter(
            VisGraphSetOpaqueCubeHook.class,
            StringTable.STR_VISGRAPHSETOPAQUECUBE,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter42 =
        this.createHookCallEmitter(
            GetBlockLightValueHook.class,
            StringTable.STR_GETBLOCKLIGHTVALUE,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter43 =
        this.createHookCallEmitter(
            OnRenderBlockModelHook.class,
            StringTable.STR_ONRENDERBLOCKMODEL,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter44 =
        this.createHookCallEmitter(
            OnRenderTileEntityHook.class,
            StringTable.STR_ONRENDERTILEENTITY,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter45 =
        this.createHookCallEmitter(
            OnRenderFluidHook.class,
            StringTable.STR_ONRENDERFLUID,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter46 =
        this.createHookCallEmitter(
            IsAdjacentFluidSameAsHook.class,
            StringTable.STR_ISADJACENTFLUIDSAMEAS,
            MinecraftVersion.V1_13,
            minecraftVersion2);
    this.hookCallEmitter47 =
        this.createHookCallEmitter(
            IsNeighbourSideCoveredHook.class,
            StringTable.STR_ISNEIGHBOURSIDECOVERED,
            MinecraftVersion.V1_13,
            minecraftVersion2);
    this.hookCallEmitter48 =
        this.createHookCallEmitter(
            ShouldSideRenderHook_1_8_8.class,
            StringTable.STR_SHOULDSIDERENDER_1_8_8,
            MinecraftVersion.V1_8,
            MinecraftVersion.V1_8_9);
    this.hookCallEmitter53 =
        this.createHookCallEmitter(
            HandleMaterialAccelerationHook.class,
            StringTable.STR_HANDLEMATERIALACCELERATION,
            minecraftVersion,
            MinecraftVersion.V1_12_2);
    this.hookCallEmitter50 =
        this.createHookCallEmitter(
            OnJumpHook.class, StringTable.STR_ONJUMP, minecraftVersion, minecraftVersion2);
    this.hookCallEmitter51 =
        this.createHookCallEmitter(
            BlockStateGetCollisionShapeBlockHook.class,
            StringTable.STR_BLOCKSTATEGETCOLLISIONSHAPEBLOCK,
            MinecraftVersion.V1_13,
            minecraftVersion2);
    this.hookCallEmitter52 =
        this.createHookCallEmitter(
            HandleFluidAccelerationHook.class,
            StringTable.STR_HANDLEFLUIDACCELERATION,
            MinecraftVersion.V1_13,
            minecraftVersion2);
    this.hookCallEmitter49 =
        this.createHookCallEmitter(
            IsInLavaHook.class, StringTable.STR_ISINLAVA, minecraftVersion, minecraftVersion2);
    this.hookCallEmitter54 =
        this.createHookCallEmitter(
            OnSetBlockStateHook.class,
            StringTable.STR_ONSETBLOCKSTATE,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter55 =
        this.createHookCallEmitter(
            OnPlayerDestroyBlockHook.class,
            StringTable.STR_ONPLAYERDESTROYBLOCK,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter56 =
        this.createHookCallEmitter(
            OnIsAmbienOcclusionEnabledHook.class,
            StringTable.STR_ONISAMBIENOCCLUSIONENABLED,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter57 =
        this.createHookCallEmitter(
            CanBeSteeredHook.class,
            StringTable.STR_CANBESTEERED,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter58 =
        this.createHookCallEmitter(
            IsHorseSaddledHook.class,
            StringTable.STR_ISHORSESADDLED,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter59 =
        this.createHookCallEmitter(
            PreAddCollisionBoxToListHook.class,
            StringTable.STR_PREADDCOLLISIONBOXTOLIST,
            MinecraftVersion.V1_8,
            MinecraftVersion.V1_8_9);
    this.hookCallEmitter60 =
        this.createHookCallEmitter(
            GameCallbackHookResolver.class,
            StringTable.STR_POSTADDCOLLISIONBOXTOLIST,
            MinecraftVersion.V1_8,
            MinecraftVersion.V1_8_9);
    this.hookCallEmitter61 =
        this.createHookCallEmitter(
            CancelPortalCloseGuiHook.class,
            StringTable.STR_CANCELPORTALCLOSEGUI,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter62 =
        this.createHookCallEmitter(
            GetBoundsBlockPortalHook.class,
            StringTable.STR_GETBBBLOCKPORTAL,
            MinecraftVersion.V1_9,
            minecraftVersion2);
    this.hookCallEmitter63 =
        this.createHookCallEmitter(
            SetBlockBoundBlockPortalHook_1_8_8.class,
            StringTable.STR_SETBLOCKBOUNDBLOCKPORTAL_1_8_8,
            MinecraftVersion.V1_8,
            MinecraftVersion.V1_8_9);
    this.hookCallEmitter64 =
        this.createHookCallEmitter(
            PreEntityTurnHook.class,
            StringTable.STR_PREENTITYTURN,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter65 =
        this.createHookCallEmitter(
            ShouldRenderPlayerHook.class,
            StringTable.STR_SHOULDRENDERPLAYER,
            minecraftVersion,
            MinecraftVersion.V1_14_4);
    this.hookCallEmitter66 =
        this.createHookCallEmitter(
            IsCurrentViewEntityHook.class,
            StringTable.STR_ISCURRENTVIEWENTITY,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter67 =
        this.createHookCallEmitter(
            VisGraphGetVisibleFacingHook.class,
            StringTable.STR_VISGRAPHGETVISIBLEFACING,
            minecraftVersion,
            MinecraftVersion.V1_15_2);
    this.hookCallEmitter68 =
        this.createHookCallEmitter(
            CancelRotateArmHook.class,
            StringTable.STR_CANCELROTATEARM,
            minecraftVersion,
            MinecraftVersion.V1_14_4);
    this.hookCallEmitter69 =
        this.createHookCallEmitter(
            ViewFrustrumPreUpdateChunkPositionsHook.class,
            StringTable.STR_VIEWFRUSTRUMPREUPDATECHUNKPOSITION,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter70 =
        this.createHookCallEmitter(
            CancelSuffocationOverlayHook.class,
            StringTable.STR_CANCELSUFFOCATIONOVERLAY,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter71 =
        this.createHookCallEmitter(
            ActiveRenderInfoIsThirdPersonHook.class,
            StringTable.STR_ACTIVERENDERINFOISTHIRDPERSON,
            MinecraftVersion.V1_14,
            minecraftVersion2);
    this.hookCallEmitter27 =
        this.createHookCallEmitter(
            CameraMatrixCaptureHook.class,
            StringTable.protectedString30,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter72 =
        this.createHookCallEmitter(
            TimerAdvanceTimeHook.class,
            StringTable.STR_TIMERADVANCETIME,
            MinecraftVersion.V1_17,
            minecraftVersion2);
    this.hookCallEmitter73 =
        this.createHookCallEmitter(
            RenderEntityHook.class,
            StringTable.STR_RENDERENTITY,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter74 =
        this.createHookCallEmitter(
            PreRenderDebugBoundsHook.class,
            StringTable.STR_PRERENDERDEBUGBB,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter75 =
        this.createHookCallEmitter(
            PreTickHook.class, StringTable.STR_PRETICK, minecraftVersion, minecraftVersion2);
    this.hookCallEmitter76 =
        this.createHookCallEmitter(
            PostTickHook.class, StringTable.STR_POSTTICK, minecraftVersion, minecraftVersion2);
    this.hookCallEmitter79 =
        this.createHookCallEmitter(
            PreGetMouseOverHook.class,
            StringTable.STR_PREGETMOUSEOVER,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter80 =
        this.createHookCallEmitter(
            PostGetMouseOverHook.class,
            StringTable.STR_POSTGETMOUSEOVER,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter81 =
        this.createHookCallEmitter(
            PreRenderEntitiesHook.class,
            StringTable.STR_PRERENDERENTITIES,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter82 =
        this.createHookCallEmitter(
            PostRenderEntitiesHook.class,
            StringTable.STR_POSTRENDERENTITIES,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter83 =
        this.createHookCallEmitter(
            OnServerConnectHook.class,
            StringTable.STR_ONSERVERCONNECT,
            minecraftVersion,
            minecraftVersion2);
    if (doomsDay2.clientState.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
      this.hookCallEmitter4 =
          this.createHookCallEmitter(
              OnKeyEvent.class,
              StringTable.STR_ONKEYEVENT,
              minecraftVersion,
              MinecraftVersion.V1_12_2);
      this.hookCallEmitter84 =
          this.createHookCallEmitter(
              OnMouseEvent.class,
              StringTable.STR_ONMOUSEEVENT,
              minecraftVersion,
              MinecraftVersion.V1_12_2);
    }

    this.hookCallEmitter85 =
        this.createHookCallEmitter(
            OnNewMouseButtonEvent.class,
            StringTable.STR_ONNEWMOUSEBUTTONEVENT,
            MinecraftVersion.V1_13,
            minecraftVersion2);
    this.hookCallEmitter86 =
        this.createHookCallEmitter(
            IndigoBufferQuadHook.class,
            StringTable.STR_INDIGOBUFFERQUAD,
            MinecraftVersion.V1_16_5,
            minecraftVersion2);
    this.hookCallEmitter87 =
        this.createHookCallEmitter(
            IndiumBufferQuadHook.class,
            StringTable.STR_INDIUMBUFFERQUAD,
            MinecraftVersion.V1_16_5,
            minecraftVersion2);
    this.hookCallEmitter88 =
        this.createHookCallEmitter(
            BlockShouldRenderFaceHook.class,
            StringTable.STR_BLOCKSHOULDRENDERFACE,
            MinecraftVersion.V1_16_5,
            minecraftVersion2);
    this.hookCallEmitter89 =
        this.createHookCallEmitter(
            SodiumBlockRendererHook.class,
            StringTable.STR_SODIUMBLOCKRENDERER,
            MinecraftVersion.V1_16_5,
            minecraftVersion2);
    this.hookCallEmitter90 =
        this.createHookCallEmitter(
            SodiumOcclusionCacheHook.class,
            StringTable.STR_SODIUMOCCLUSIONCACHE,
            MinecraftVersion.V1_16_5,
            minecraftVersion2);
    this.hookCallEmitter91 =
        this.createHookCallEmitter(
            SodiumFluidRendererHook.class,
            StringTable.STR_SODIUMFLUIDRENDERER,
            MinecraftVersion.V1_16_5,
            minecraftVersion2);
    this.hookCallEmitter92 =
        this.createHookCallEmitter(
            SetMotionMultiplierHook.class,
            StringTable.STR_SETMOTIONMULTIPLIER,
            MinecraftVersion.V1_14_4,
            minecraftVersion2);
    this.hookCallEmitter93 =
        this.createHookCallEmitter(
            IsPotionActiveHook.class,
            StringTable.STR_ISPOTIONACTIVE,
            MinecraftVersion.V1_8,
            minecraftVersion2);
    this.hookCallEmitter94 =
        this.createHookCallEmitter(
            RenderPumpkinHook.class,
            StringTable.STR_RENDERPUMPKIN,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter95 =
        this.createHookCallEmitter(
            RenderBossHealthHook.class,
            StringTable.STR_RENDERBOSSHEALTH,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter96 =
        this.createHookCallEmitter(
            RenderScoreboardHook.class,
            StringTable.STR_RENDERSCOREBOARD,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter97 =
        this.createHookCallEmitter(
            RenderFireHook.class, StringTable.STR_RENDERFIRE, minecraftVersion, minecraftVersion2);
    this.hookCallEmitter98 =
        this.createHookCallEmitter(
            RenderWaterOverlayHook.class,
            StringTable.STR_RENDERWATEROVERLAY,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter99 =
        this.createHookCallEmitter(
            PreRenderGameOverlayHook.class,
            StringTable.STR_PRERENDERGAMEOVERLAY,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter100 =
        this.createHookCallEmitter(
            PostRenderGuiHook.class,
            StringTable.STR_POSTRENDERGUI,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter31 =
        this.createHookCallEmitter(
            OnMouseScrollHook.class,
            StringTable.STR_ONMOUSESCROLL,
            MinecraftVersion.V1_20,
            minecraftVersion2);
    this.hookCallEmitter101 =
        this.createHookCallEmitter(
            PlayerGetYawHook.class,
            StringTable.STR_PLAYERGETYAW,
            MinecraftVersion.V1_13,
            minecraftVersion2);
    this.hookCallEmitter102 =
        this.createHookCallEmitter(
            PlayerGetPitchHook.class,
            StringTable.STR_PLAYERGETPITCH,
            MinecraftVersion.V1_13,
            minecraftVersion2);
    this.hookCallEmitter103 =
        this.createHookCallEmitter(
            ClickMouseHook.class, StringTable.STR_CLICKMOUSE, minecraftVersion, minecraftVersion2);
    this.hookCallEmitter104 =
        this.createHookCallEmitter(
            PrePlayerTickHook.class,
            StringTable.STR_PREPLAYERTICK,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter105 =
        this.createHookCallEmitter(
            HandleLevelChunkHook.class,
            StringTable.STR_HANDLELEVELCHUNK,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter106 =
        this.createHookCallEmitter(
            SetBlockStateHook.class,
            StringTable.STR_SETBLOCKSTATE,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter107 =
        this.createHookCallEmitter(
            MouseIsButtonDownHook.class,
            StringTable.STR_MOUSEISBUTTONDOWN,
            minecraftVersion,
            MinecraftVersion.V1_12_2);
    this.hookCallEmitter109 =
        this.createHookCallEmitter(
            PlayerControllerTickHook.class,
            StringTable.STR_PLAYERCONTROLLERTICK,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter108 =
        this.createHookCallEmitter(
            KeyboardIsKeyDownHook.class,
            StringTable.STR_KEYBOARDISKEYDOWN,
            minecraftVersion,
            MinecraftVersion.V1_12_2);
    this.hookCallEmitter110 =
        this.createHookCallEmitter(
            RenderDebugOverlayHook.class,
            StringTable.STR_RENDERDEBUGOVERLAY,
            MinecraftVersion.V1_14_4,
            minecraftVersion2);
    this.hookCallEmitter77 =
        this.createHookCallEmitter(
            TickHook.class, StringTable.STR_TICK, minecraftVersion, minecraftVersion2);
    this.hookCallEmitter111 =
        this.createHookCallEmitter(
            PreProcessKeybindsHook.class,
            StringTable.STR_PREPROCESSKEYBINDS,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter112 =
        this.createHookCallEmitter(
            PreReadInputHook.class,
            StringTable.STR_PREREADINPUT,
            minecraftVersion,
            MinecraftVersion.V1_12_2);
    this.hookCallEmitter113 =
        this.createHookCallEmitter(
            PostProcessKeybindsHook.class,
            StringTable.STR_POSTPROCESSKEYBINDS,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter114 =
        this.createHookCallEmitter(
            PreUpdateCameraAndRenderHook.class,
            StringTable.STR_PREUPDATECAMERAANDRENDER,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter115 =
        this.createHookCallEmitter(
            PreUpdateDisplayHook.class,
            StringTable.STR_PREUPDATEDISPLAY,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter78 =
        this.createHookCallEmitter(
            AiHook.class, StringTable.STR_AI, minecraftVersion, minecraftVersion2);
    this.hookCallEmitter16 =
        this.createHookCallEmitter(
            PostReceivePacketHook.class,
            StringTable.STR_POSTRECEIVEPACKET,
            minecraftVersion,
            minecraftVersion2);
    this.hookCallEmitter116 =
        this.createHookCallEmitter(
            ShouldRenderFaceHook.class,
            StringTable.STR_SHOULDRENDERFACE,
            MinecraftVersion.V26_1,
            minecraftVersion2);
    this.hookCallEmitter117 =
        this.createHookCallEmitter(
            CameraPostUpdateHook.class,
            StringTable.STR_CAMERAPOSTUPDATE,
            MinecraftVersion.V26_1,
            minecraftVersion2);
  }

  private HookCallEmitter createHookCallEmitter(
      Class type,
      ProtectedString text,
      MinecraftVersion minecraftVersion,
      MinecraftVersion minecraftVersion2) {
    this.fastArrayList2.matchesObject(type);
    HookCallEmitter hookCallEmitter118;
    (hookCallEmitter118 = new HookCallEmitter(type, text, minecraftVersion, minecraftVersion2))
            .count =
        this.index;

    String hookKey;
    while (this.doomsDay.nativeBridge.getObject2(hookKey = Long.toString(this.count)) != null) {
      this.count++;
    }

    hookCallEmitter118.size = 1;
    hookCallEmitter118.index = this.count;
    hookCallEmitter118.string7 = this.string + hookKey;
    this.count++;
    this.fastArrayList.matchesObject(hookCallEmitter118);
    return hookCallEmitter118;
  }

  public final void update() {
    this.hookCallEmitter3.classRef = OnMoveVectorListener.class;
    this.hookCallEmitter2.classRef = PostMotionUpdateListener.class;
    this.hookCallEmitter9.classRef = PostNotifyStepListener.class;
    this.hookCallEmitter7.classRef = PostRenderGameOverlayListener.class;
    this.hookCallEmitter.classRef = PreMotionUpdateListener.class;
    this.hookCallEmitter8.classRef = PreNotifyStepListener.class;
    this.hookCallEmitter6.classRef = SetSprintingListener.class;
    this.hookCallEmitter5.classRef = UpdatePlayerMoveListener.class;
    this.hookCallEmitter10.classRef = OnLoadWorldListener.class;
    this.hookCallEmitter11.classRef = OnNewKeyListener.class;
    this.hookCallEmitter12.classRef = OnNewCharListener.class;
    this.hookCallEmitter13.classRef = OnHurtCamListener.class;
    this.hookCallEmitter14.classRef = OnStepListener.class;
    this.hookCallEmitter15.classRef = OnReceivePacketListener.class;
    this.hookCallEmitter17.classRef = OnDispatchPacketListener.class;
    this.hookCallEmitter18.classRef = PrePacketSendListener.class;
    this.hookCallEmitter19.classRef = PostPacketSendListener.class;
    this.hookCallEmitter20.classRef = PreUpdateLightListener.class;
    this.hookCallEmitter21.classRef = PostUpdateLightListener.class;
    this.hookCallEmitter22.classRef = OnSlowDownListener.class;
    this.hookCallEmitter23.classRef = OnApplyEntityCollisionListener.class;
    this.hookCallEmitter24.classRef = OnPushOutOfBlocksListener.class;
    this.hookCallEmitter25.classRef = GetFovModifierFloatListener.class;
    this.hookCallEmitter26.classRef = GetFovModifierDoubleListener.class;
    this.hookCallEmitter28.classRef = OnLiquidCollisionBoundsListener.class;
    this.hookCallEmitter29.classRef = GetCollisionShapeBlockListener.class;
    this.hookCallEmitter30.classRef = OnMouseCursorPosListener.class;
    this.hookCallEmitter32.classRef = OnModifyAccelerationLiquidListener.class;
    this.hookCallEmitter33.classRef = IsPushedEntityByWaterListener.class;
    this.hookCallEmitter34.classRef = OnSoulSandEntityCollisionListener.class;
    this.hookCallEmitter35.classRef = OnReturnRightClickMouseListener.class;
    this.hookCallEmitter36.classRef = OnCactusCollisionBoundsListener.class;
    this.hookCallEmitter37.classRef = OnFireCollisionBoundsListener.class;
    this.hookCallEmitter38.classRef = OnWebCollisionBoundsListener.class;
    this.hookCallEmitter39.classRef = CancelResetBlockRemovingListener.class;
    this.hookCallEmitter40.classRef = StateImplShouldSideRenderListener.class;
    this.hookCallEmitter41.classRef = VisGraphSetOpaqueCubeListener.class;
    this.hookCallEmitter42.classRef = GetBlockLightValueListener.class;
    this.hookCallEmitter43.classRef = OnRenderBlockModelListener.class;
    this.hookCallEmitter44.classRef = OnRenderTileEntityListener.class;
    this.hookCallEmitter45.classRef = OnRenderFluidListener.class;
    this.hookCallEmitter46.classRef = IsAdjacentFluidSameAsListener.class;
    this.hookCallEmitter47.classRef = IsNeighbourSideCoveredListener.class;
    this.hookCallEmitter48.classRef = ShouldSideRenderListener_1_8_8.class;
    this.hookCallEmitter53.classRef = HandleMaterialAccelerationListener.class;
    this.hookCallEmitter50.classRef = OnJumpListener.class;
    this.hookCallEmitter51.classRef = BlockStateGetCollisionShapeBlockListener.class;
    this.hookCallEmitter52.classRef = HandleFluidAccelerationListener.class;
    this.hookCallEmitter49.classRef = IsInLavaListener.class;
    this.hookCallEmitter54.classRef = OnSetBlockStateListener.class;
    this.hookCallEmitter55.classRef = OnPlayerDestroyBlockListener.class;
    this.hookCallEmitter56.classRef = OnIsAmbienOcclusionEnabledListener.class;
    this.hookCallEmitter57.classRef = CanBeSteeredListener.class;
    this.hookCallEmitter58.classRef = IsHorseSaddledListener.class;
    this.hookCallEmitter59.classRef = PreAddCollisionBoxToListListener.class;
    this.hookCallEmitter60.classRef = GameCallbackHookResolverListener.class;
    this.hookCallEmitter61.classRef = CancelPortalCloseGuiListener.class;
    this.hookCallEmitter62.classRef = GetBoundsBlockPortalListener.class;
    this.hookCallEmitter63.classRef = SetBlockBoundBlockPortalListener_1_8_8.class;
    this.hookCallEmitter64.classRef = PreEntityTurnListener.class;
    this.hookCallEmitter65.classRef = ShouldRenderPlayerListener.class;
    this.hookCallEmitter66.classRef = IsCurrentViewEntityListener.class;
    this.hookCallEmitter67.classRef = VisGraphGetVisibleFacingListener.class;
    this.hookCallEmitter68.classRef = CancelRotateArmListener.class;
    this.hookCallEmitter69.classRef = ViewFrustrumPreUpdateChunkPositionsListener.class;
    this.hookCallEmitter70.classRef = CancelSuffocationOverlayListener.class;
    this.hookCallEmitter71.classRef = ActiveRenderInfoIsThirdPersonListener.class;
    this.hookCallEmitter27.classRef = CameraMatrixCaptureListener.class;
    this.hookCallEmitter72.classRef = TimerAdvanceTimeListener.class;
    this.hookCallEmitter73.classRef = RenderEntityListener.class;
    this.hookCallEmitter74.classRef = PreRenderDebugBoundsListener.class;
    this.hookCallEmitter75.classRef = PreTickListener.class;
    this.hookCallEmitter76.classRef = PostTickListener.class;
    this.hookCallEmitter79.classRef = PreGetMouseOverListener.class;
    this.hookCallEmitter80.classRef = PostGetMouseOverListener.class;
    this.hookCallEmitter81.classRef = PreRenderEntitiesListener.class;
    this.hookCallEmitter82.classRef = PostRenderEntitiesListener.class;
    this.hookCallEmitter83.classRef = OnServerConnectListener.class;
    if (this.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
      this.hookCallEmitter84.classRef = OnMouseListener.class;
      this.hookCallEmitter4.classRef = OnKeyListener.class;
    }

    this.hookCallEmitter85.classRef = OnNewMouseButtonListener.class;
    this.hookCallEmitter86.classRef = IndigoBufferQuadListener.class;
    this.hookCallEmitter87.classRef = IndiumBufferQuadListener.class;
    this.hookCallEmitter88.classRef = BlockShouldRenderFaceListener.class;
    this.hookCallEmitter89.classRef = SodiumBlockRendererListener.class;
    this.hookCallEmitter90.classRef = SodiumOcclusionCacheListener.class;
    this.hookCallEmitter91.classRef = SodiumFluidRendererListener.class;
    this.hookCallEmitter92.classRef = SetMotionMultiplierListener.class;
    this.hookCallEmitter93.classRef = IsPotionActiveListener.class;
    this.hookCallEmitter94.classRef = RenderPumpkinListener.class;
    this.hookCallEmitter95.classRef = RenderBossHealthListener.class;
    this.hookCallEmitter96.classRef = RenderScoreboardListener.class;
    this.hookCallEmitter97.classRef = RenderFireListener.class;
    this.hookCallEmitter98.classRef = RenderWaterOverlayListener.class;
    this.hookCallEmitter99.classRef = PreRenderGameOverlayListener.class;
    this.hookCallEmitter100.classRef = PostRenderGuiListener.class;
    this.hookCallEmitter31.classRef = OnMouseScrollListener.class;
    this.hookCallEmitter101.classRef = PlayerGetYawListener.class;
    this.hookCallEmitter102.classRef = PlayerGetPitchListener.class;
    this.hookCallEmitter103.classRef = ClickMouseListener.class;
    this.hookCallEmitter104.classRef = PrePlayerTickListener.class;
    this.hookCallEmitter105.classRef = HandleLevelChunkListener.class;
    this.hookCallEmitter106.classRef = SetBlockStateListener.class;
    this.hookCallEmitter107.classRef = MouseIsButtonDownListener.class;
    this.hookCallEmitter109.classRef = PlayerControllerTickListener.class;
    this.hookCallEmitter108.classRef = KeyboardIsKeyDownListener.class;
    this.hookCallEmitter110.classRef = RenderDebugOverlayListener.class;
    this.hookCallEmitter77.classRef = TickListener.class;
    this.hookCallEmitter111.classRef = PreProcessKeybindsListener.class;
    this.hookCallEmitter112.classRef = PreReadInputListener.class;
    this.hookCallEmitter113.classRef = PostProcessKeybindsListener.class;
    this.hookCallEmitter114.classRef = PreUpdateCameraAndRenderListener.class;
    this.hookCallEmitter78.classRef = AiListener.class;
    this.hookCallEmitter115.classRef = PreUpdateDisplayListener.class;
    this.hookCallEmitter16.classRef = PostReceivePacketListener.class;
    this.hookCallEmitter116.classRef = ShouldRenderFaceListener.class;
    this.hookCallEmitter117.classRef = CameraPostUpdateListener.class;
  }

  private Object getObject(HookCallEmitter hookCallEmitter118) {
    Object value =
        Reflector.createJvmFieldAccessor(hookCallEmitter118.classRef, DoomsDay.class)
            .getObject(this.doomsDay);
    if (hookCallEmitter118.size == 1) {
      this.doomsDay.nativeBridge.createObject(hookCallEmitter118.index, value);
    } else {
      this.doomsDay.nativeBridge.createObject(hookCallEmitter118.string7, value);
    }

    return value;
  }

  public final void execute() {
    try {
      this.getObject(this.hookCallEmitter75);
      this.getObject(this.hookCallEmitter10);
      this.getObject(this.hookCallEmitter17);
      this.getObject(this.hookCallEmitter100);
    } catch (Exception exception) {
      ClientLog.applyThrowable(exception);
    }
  }

  public final void tick() {
    for (int index2 = 0; index2 < this.fastArrayList.getIndex(); index2++) {
      try {
        HookCallEmitter hookCallEmitter118 = (HookCallEmitter) this.fastArrayList.getObject(index2);
        this.getObject(hookCallEmitter118);
      } catch (Throwable exception) {
        try {
          ClientLog.onProtectedCharSeque(
              ((HookCallEmitter) this.fastArrayList.getObject(index2)).protectedString);
        } catch (Throwable exception2) {
        }

        ClientLog.applyThrowable(exception);
      }
    }
  }

  public final void onUpdate() {
    for (int index2 = 0; index2 < this.fastArrayList2.getIndex(); index2++) {
      try {
        Class type;
        if ((type = (Class) this.fastArrayList2.getObject(index2)) != PostTickHook.class) {
          Reflector.getJvmMemberAccessor(
                  Reflector.constructorInvoker.getMemberDescriptorPaArray(type)[0])
              .writeObject(null, Reflector.getObject(type));
          HookCallEmitter hookCallEmitter118;
          if ((hookCallEmitter118 = (HookCallEmitter) this.fastArrayList.getObject(index2)).size
              == 1) {
            this.doomsDay.nativeBridge.lookupObject(hookCallEmitter118.index);
          } else {
            this.doomsDay.nativeBridge.lookupObject(hookCallEmitter118.string7);
          }
        }
      } catch (Throwable exception) {
        ClientLog.applyThrowable(exception);
      }
    }
  }

  public final void dispatch() {
    for (int index2 = 0; index2 < this.fastArrayList2.getIndex(); index2++) {
      try {
        Class type;
        Class type2 = type = (Class) this.fastArrayList2.getObject(index2);
        Reflector.getJvmMemberAccessor(
                Reflector.constructorInvoker.getMemberDescriptorPaArray(type2)[0])
            .writeObject(null, Reflector.getObject(type));
        HookCallEmitter hookCallEmitter118;
        if ((hookCallEmitter118 = (HookCallEmitter) this.fastArrayList.getObject(index2)).size
            == 1) {
          this.doomsDay.nativeBridge.lookupObject(hookCallEmitter118.index);
        } else {
          this.doomsDay.nativeBridge.lookupObject(hookCallEmitter118.string7);
        }
      } catch (Throwable exception) {
        ClientLog.applyThrowable(exception);
      }
    }
  }

  public final HookCallEmitter getHookCallEmitter(int intValue) {
    for (int index2 = 0; index2 < this.fastArrayList.getIndex(); index2++) {
      HookCallEmitter hookCallEmitter118;
      if ((hookCallEmitter118 = (HookCallEmitter) this.fastArrayList.getObject(index2)).index
          == intValue) {
        return hookCallEmitter118;
      }
    }

    return null;
  }
}
