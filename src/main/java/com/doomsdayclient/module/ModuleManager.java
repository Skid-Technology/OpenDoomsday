package com.doomsdayclient.module;

import com.doomsdayclient.ClientConfig;
import com.doomsdayclient.ClientState;
import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.cloud.packet.ModuleSyncPacket;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.event.PostTickHook;
import com.doomsdayclient.event.listener.PostTickListener;
import com.doomsdayclient.gui.component.GuiActionListenerEntry;
import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.hook.processor.ModuleBackgroundThread;
import com.doomsdayclient.json.JsonObject;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.MinecraftBridge;
import com.doomsdayclient.mc.block.BlockStateAdapter;
import com.doomsdayclient.mc.chat.ChatScreenAdapter;
import com.doomsdayclient.mc.client.GameSettingsHelper;
import com.doomsdayclient.mc.client.ServerBrandProvider;
import com.doomsdayclient.mc.combat.AttackCooldownAdapter;
import com.doomsdayclient.mc.combat.AttackDamageEvaluator;
import com.doomsdayclient.mc.combat.AttackPacketHelper;
import com.doomsdayclient.mc.inventory.InventoryHelper;
import com.doomsdayclient.mc.item.EnchantmentHelper;
import com.doomsdayclient.mc.player.MovementFixAdapter;
import com.doomsdayclient.mc.player.MovementInputFactory;
import com.doomsdayclient.mc.render.WorldProjectionHelper;
import com.doomsdayclient.module.combat.AimAssist;
import com.doomsdayclient.module.combat.AimHelper;
import com.doomsdayclient.module.combat.AntiKB;
import com.doomsdayclient.module.combat.AntiMisclick;
import com.doomsdayclient.module.combat.AutoArmor;
import com.doomsdayclient.module.combat.AutoClicker;
import com.doomsdayclient.module.combat.AutoCrystal;
import com.doomsdayclient.module.combat.AutoDrain;
import com.doomsdayclient.module.combat.AutoShoot;
import com.doomsdayclient.module.combat.AutoTotem;
import com.doomsdayclient.module.combat.Backtrack;
import com.doomsdayclient.module.combat.BlinkReach;
import com.doomsdayclient.module.combat.Cobweb;
import com.doomsdayclient.module.combat.Criticals;
import com.doomsdayclient.module.combat.CrystalOptimizer;
import com.doomsdayclient.module.combat.ElytraSwap;
import com.doomsdayclient.module.combat.GappleRegen;
import com.doomsdayclient.module.combat.HitSelect;
import com.doomsdayclient.module.combat.Hitboxes;
import com.doomsdayclient.module.combat.JumpReset;
import com.doomsdayclient.module.combat.LagTap;
import com.doomsdayclient.module.combat.MaceDamage;
import com.doomsdayclient.module.combat.MaceSwap;
import com.doomsdayclient.module.combat.Misplace;
import com.doomsdayclient.module.combat.NoHitDelay;
import com.doomsdayclient.module.combat.ProjectileAimbot;
import com.doomsdayclient.module.combat.Reach;
import com.doomsdayclient.module.combat.Refill;
import com.doomsdayclient.module.combat.ShieldBreaker;
import com.doomsdayclient.module.combat.SilentAim;
import com.doomsdayclient.module.combat.TargetPearl;
import com.doomsdayclient.module.combat.Teams;
import com.doomsdayclient.module.combat.TriggerBot;
import com.doomsdayclient.module.combat.Velocity;
import com.doomsdayclient.module.combat.WTap;
import com.doomsdayclient.module.helper.ClientSessionStateAdapter;
import com.doomsdayclient.module.helper.CombatStateAdapter;
import com.doomsdayclient.module.helper.InputBufferReader;
import com.doomsdayclient.module.helper.MovementStateAdapter;
import com.doomsdayclient.module.helper.PlayerStateAdapter;
import com.doomsdayclient.module.helper.WorldStateAdapter;
import com.doomsdayclient.module.misc.AutoLeave;
import com.doomsdayclient.module.misc.ClientSpoofer;
import com.doomsdayclient.module.misc.CooldownSync;
import com.doomsdayclient.module.misc.ItemScroller;
import com.doomsdayclient.module.misc.KeybindFriend;
import com.doomsdayclient.module.misc.KeybindPearl;
import com.doomsdayclient.module.misc.LegitCrosshair;
import com.doomsdayclient.module.misc.NoChangeHotbar;
import com.doomsdayclient.module.misc.NoFriendDamage;
import com.doomsdayclient.module.misc.PingSpoof;
import com.doomsdayclient.module.misc.PortalFix;
import com.doomsdayclient.module.misc.StaticFOV;
import com.doomsdayclient.module.movement.Boost;
import com.doomsdayclient.module.movement.EntityControl;
import com.doomsdayclient.module.movement.FastFall;
import com.doomsdayclient.module.movement.FastStop;
import com.doomsdayclient.module.movement.Fly;
import com.doomsdayclient.module.movement.InventoryMove;
import com.doomsdayclient.module.movement.MoveClickBypass;
import com.doomsdayclient.module.movement.NoFall;
import com.doomsdayclient.module.movement.NoJumpDelay;
import com.doomsdayclient.module.movement.NoPush;
import com.doomsdayclient.module.movement.NoSlowDown;
import com.doomsdayclient.module.movement.SafeWalk;
import com.doomsdayclient.module.movement.Speed;
import com.doomsdayclient.module.movement.Spider;
import com.doomsdayclient.module.movement.Sprint;
import com.doomsdayclient.module.movement.StairsSpeed;
import com.doomsdayclient.module.movement.Step;
import com.doomsdayclient.module.movement.Strafe;
import com.doomsdayclient.module.movement.WaterWalk;
import com.doomsdayclient.module.player.AntiHunger;
import com.doomsdayclient.module.player.AutoFish;
import com.doomsdayclient.module.player.AutoRespawn;
import com.doomsdayclient.module.player.AutoTool;
import com.doomsdayclient.module.player.Blink;
import com.doomsdayclient.module.player.ChestStealer;
import com.doomsdayclient.module.player.FakeLag;
import com.doomsdayclient.module.player.FreeLook;
import com.doomsdayclient.module.player.Freecam;
import com.doomsdayclient.module.player.GhostHand;
import com.doomsdayclient.module.player.NoEntityInteract;
import com.doomsdayclient.module.player.NoRotate;
import com.doomsdayclient.module.player.NoSwing;
import com.doomsdayclient.module.player.Scaffold;
import com.doomsdayclient.module.player.Sneak;
import com.doomsdayclient.module.player.Timer;
import com.doomsdayclient.module.player.XCarry;
import com.doomsdayclient.module.render.AntiInvis;
import com.doomsdayclient.module.render.BlockESP;
import com.doomsdayclient.module.render.Brightness;
import com.doomsdayclient.module.render.Chams;
import com.doomsdayclient.module.render.ClickGui;
import com.doomsdayclient.module.render.ESP;
import com.doomsdayclient.module.render.Hud;
import com.doomsdayclient.module.render.ItemESP;
import com.doomsdayclient.module.render.LogoutSpots;
import com.doomsdayclient.module.render.NameProtect;
import com.doomsdayclient.module.render.NameTags;
import com.doomsdayclient.module.render.NoBadEffects;
import com.doomsdayclient.module.render.NoHurtCam;
import com.doomsdayclient.module.render.NoOverlay;
import com.doomsdayclient.module.render.ProjectileHelper;
import com.doomsdayclient.module.render.Projectiles;
import com.doomsdayclient.module.render.RenderSettings;
import com.doomsdayclient.module.render.StorageESP;
import com.doomsdayclient.module.render.Terminal;
import com.doomsdayclient.module.render.Tracers;
import com.doomsdayclient.module.render.Trajectories;
import com.doomsdayclient.module.render.Xray;
import com.doomsdayclient.module.world.AutoMine;
import com.doomsdayclient.module.world.BlockFixer;
import com.doomsdayclient.module.world.FastBreak;
import com.doomsdayclient.module.world.FastPlace;
import com.doomsdayclient.module.world.NoGlitchBlock;
import com.doomsdayclient.module.world.Nuker;
import com.doomsdayclient.module.world.PacketBreak;
import com.doomsdayclient.module.world.SaverBreakBlock;
import com.doomsdayclient.module.world.Weather;
import com.doomsdayclient.module.world.WorldTime;
import com.doomsdayclient.render.GlMatrixHelper;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.render.font.BitmapFontInstance;
import com.doomsdayclient.render.font.BitmapFontRenderer;
import com.doomsdayclient.render.font.FontDescriptor;
import com.doomsdayclient.render.font.UnicodeFontRenderer;
import com.doomsdayclient.render.pipeline.ViewportMatrixCapture;
import com.doomsdayclient.render.shader.EntityOutlineShaderPass;
import com.doomsdayclient.setting.BindSetting;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.memory.UnsafeMemory;

public class ModuleManager {
  private boolean enabled;
  public BitmapFontInstance bitmapFontInstance;
  public FastArrayList fastArrayList = new FastArrayList();
  private FastArrayList fastArrayList2 = new FastArrayList();
  public DoomsDay doomsDay;
  public ClientState clientState;
  public final MinecraftBridge minecraftBridge;
  public final CombatStateAdapter combatStateAdapter;
  public final MovementStateAdapter movementStateAdapter;
  public final PlayerStateAdapter playerStateAdapter;
  public final WorldStateAdapter worldStateAdapter;
  public final ClientSessionStateAdapter clientSessionStateAdapter;
  public volatile ProfileManager profileManager;
  public final FriendManager friendManager;
  public ViewportMatrixCapture viewportMatrixCapture;
  public WorldProjectionHelper worldProjectionHelper;
  public EnchantmentHelper enchantmentHelper;
  public GameSettingsHelper gameSettingsHelper;
  public BlockStateAdapter blockStateAdapter;
  public InventoryHelper inventoryHelper;
  public AttackDamageEvaluator attackDamageEvaluator;
  public EntityOutlineShaderPass entityOutlineShaderPass;
  public ChatScreenAdapter chatScreenAdapter;
  public ServerBrandProvider serverBrandProvider;
  public MovementInputFactory movementInputFactory;
  public AttackCooldownAdapter attackCooldownAdapter;
  public AttackPacketHelper attackPacketHelper;
  public InputBufferReader inputBufferReader;
  public MovementFixAdapter movementFixAdapter;
  public final GlMatrixHelper glMatrixHelper;
  public RenderHelper renderHelper;
  public RenderHelper renderHelper2;
  public final GuiActionListenerEntry guiActionListenerEntry = new GuiActionListenerEntry();
  public final Sprint sprint;
  public final InventoryMove inventoryMove;
  public final NoHurtCam noHurtCam;
  public final Hud hud;
  public final Brightness brightness;
  public final Fly fly;
  public final StaticFOV staticFOV;
  public final Velocity velocity;
  public final ClickGui clickGui;
  public final Step step;
  public final Blink blink;
  public final XCarry xCarry;
  public final NoSwing noSwing;
  public final NoRotate noRotate;
  public final AutoTool autoTool;
  public final Strafe strafe;
  public final AntiHunger antiHunger;
  public final Sneak sneak;
  public final NoPush noPush;
  public final Weather weather;
  public final WorldTime worldTime;
  public final Timer timer;
  public final NoSlowDown noSlowDown;
  public final AutoRespawn autoRespawn;
  public final PacketBreak packetBreak;
  public final FastPlace fastPlace;
  public final BlockFixer blockFixer;
  public final SaverBreakBlock saverBreakBlock;
  public final Xray xray;
  public final SafeWalk safeWalk;
  public final WaterWalk waterWalk;
  public final Spider spider;
  public final NoGlitchBlock noGlitchBlock;
  public final EntityControl entityControl;
  public final Speed speed;
  public final StairsSpeed stairsSpeed;
  public final PortalFix portalFix;
  public final Freecam freecam;
  public final Scaffold scaffold;
  public final Hitboxes hitboxes;
  public final TriggerBot triggerBot;
  public final GappleRegen gappleRegen;
  public final Reach reach;
  public final NoEntityInteract noEntityInteract;
  public final NameTags nameTags;
  public final ESP eSP;
  public final Tracers tracers;
  public final AutoArmor autoArmor;
  public final MoveClickBypass moveClickBypass;
  public final ItemESP itemESP;
  public final StorageESP storageESP;
  public final ElytraSwap elytraSwap;
  public final Terminal terminal;
  public final KeybindFriend keybindFriend;
  public final NoFriendDamage noFriendDamage;
  public final AutoTotem autoTotem;
  public final GhostHand ghostHand;
  public final NoChangeHotbar noChangeHotbar;
  public final KeybindPearl keybindPearl;
  public final ChestStealer chestStealer;
  public final NoBadEffects noBadEffects;
  public final NoJumpDelay noJumpDelay;
  public final WTap wTap;
  public final NoOverlay noOverlay;
  public final LegitCrosshair legitCrosshair;
  public final CrystalOptimizer crystalOptimizer;
  public final JumpReset jumpReset;
  public final AimAssist aimAssist;
  public final PingSpoof pingSpoof;
  public final BindSetting bindSetting;
  public final AimAssist aimAssist2;
  public final AntiMisclick antiMisclick;
  public final ShieldBreaker shieldBreaker;
  public final AutoFish autoFish;
  public final Criticals criticals;
  public final Misplace misplace;
  public final AutoCrystal autoCrystal;
  public final Nuker nuker;
  public final BlockESP blockESP;
  public final ClientSpoofer clientSpoofer;
  public final AutoClicker autoClicker;
  public final NoFall noFall;
  public final FastBreak fastBreak;
  public final RenderSettings renderSettings;
  public final Cobweb cobweb;
  public final Teams teams;
  public final Chams chams;
  public final NoHitDelay noHitDelay;
  public final AntiInvis antiInvis;
  public final FastFall fastFall;
  public final FreeLook freeLook;
  public final FakeLag fakeLag;
  public final Boost boost;
  public final Backtrack backtrack;
  public final LagTap lagTap;
  public final SilentAim silentAim;
  public final AimHelper aimHelper;
  public final CooldownSync cooldownSync;
  public final MaceDamage maceDamage;
  public final HitSelect hitSelect;
  public final BlinkReach blinkReach;
  public final AntiKB antiKB;
  public final AutoLeave autoLeave;
  public final AutoMine autoMine;
  public final LogoutSpots logoutSpots;
  public final ItemScroller itemScroller;
  public final Trajectories trajectories;
  public final Projectiles projectiles;
  public final ProjectileHelper projectileHelper;
  public final ProjectileAimbot projectileAimbot;
  public final TargetPearl targetPearl;
  public final AutoShoot autoShoot;
  public final MaceSwap maceSwap;
  public final AutoDrain autoDrain;
  public final Refill refill;
  public final FastStop fastStop;
  public final NameProtect nameProtect;
  public final ClientModule clientModule;
  public final ClientModule clientModule2;
  public final UnicodeFontRenderer unicodeFontRenderer;
  private BitmapFontRenderer bitmapFontRenderer;

  public final Object getObject() {
    if (this.aimAssist != null
        && this.aimAssist.initialized
        && this.aimAssist.getObject() != null) {
      return this.aimAssist.getObject();
    } else if (this.aimAssist2 != null
        && this.aimAssist2.initialized
        && this.aimAssist2.getObject() != null) {
      return this.aimAssist2.getObject();
    } else {
      return this.triggerBot != null
              && this.triggerBot.initialized
              && this.triggerBot.getObject() != null
          ? this.triggerBot.getObject()
          : null;
    }
  }

  public ModuleManager(DoomsDay doomsDay2) {
    MinecraftVersion minecraftVersion = doomsDay2.clientState.minecraftVersion;
    this.doomsDay = doomsDay2;
    this.clientState = doomsDay2.clientState;
    if (minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_8, MinecraftVersion.V1_12_2)) {
      this.combatStateAdapter = new CombatStateAdapter(this);
    } else {
      this.combatStateAdapter = null;
    }

    if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_13, MinecraftVersion.V1_13_2)) {
      this.movementStateAdapter = new MovementStateAdapter(this);
    } else {
      this.movementStateAdapter = null;
    }

    if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_14, MinecraftVersion.V1_14_4)) {
      this.playerStateAdapter = new PlayerStateAdapter(this);
    } else {
      this.playerStateAdapter = null;
    }

    if (minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_14, MinecraftVersion.V1_16_5)) {
      this.worldStateAdapter = new WorldStateAdapter(this);
    } else {
      this.worldStateAdapter = null;
    }

    if (minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_17, MinecraftVersion.V26_3)) {
      this.clientSessionStateAdapter = new ClientSessionStateAdapter(this);
    } else {
      this.clientSessionStateAdapter = null;
    }

    this.minecraftBridge = new MinecraftBridge(this, this.clientState.minecraftVersion);
    this.sprint = (Sprint) this.getClientModule(Sprint.getSprint(this));
    this.inventoryMove = (InventoryMove) this.getClientModule(InventoryMove.getInventoryMove(this));
    this.noHurtCam = (NoHurtCam) this.getClientModule(NoHurtCam.getNoHurtCam(this));
    this.hud = (Hud) this.getClientModule(Hud.getHud(this));
    this.brightness = (Brightness) this.getClientModule(Brightness.getBrightness(this));
    this.fly = (Fly) this.getClientModule(Fly.getFly(this));
    this.staticFOV = (StaticFOV) this.getClientModule(StaticFOV.getStaticFOV(this));
    this.velocity = (Velocity) this.getClientModule(Velocity.getVelocity(this));
    this.clickGui = (ClickGui) this.getClientModule(ClickGui.getClickGui(this));
    this.step = (Step) this.getClientModule(Step.getStep(this));
    this.blink = (Blink) this.getClientModule(Blink.getBlink(this));
    this.xCarry = (XCarry) this.getClientModule(XCarry.getXCarry(this));
    this.noSwing = (NoSwing) this.getClientModule(NoSwing.getNoSwing(this));
    this.noRotate = (NoRotate) this.getClientModule(NoRotate.getNoRotate(this));
    this.autoTool = (AutoTool) this.getClientModule(AutoTool.getAutoTool(this));
    this.strafe = (Strafe) this.getClientModule(Strafe.getStrafe(this));
    this.antiHunger = (AntiHunger) this.getClientModule(AntiHunger.getAntiHunger(this));
    this.sneak = (Sneak) this.getClientModule(Sneak.getSneak(this));
    this.noPush = (NoPush) this.getClientModule(NoPush.getNoPush(this));
    this.weather = (Weather) this.getClientModule(Weather.getWeather(this));
    this.worldTime = (WorldTime) this.getClientModule(WorldTime.getWorldTime(this));
    this.timer = (Timer) this.getClientModule(Timer.getTimer(this));
    this.noSlowDown = (NoSlowDown) this.getClientModule(NoSlowDown.getNoSlowDown(this));
    this.autoRespawn = (AutoRespawn) this.getClientModule(AutoRespawn.getAutoRespawn(this));
    this.packetBreak = (PacketBreak) this.getClientModule(PacketBreak.getPacketBreak(this));
    this.fastPlace = (FastPlace) this.getClientModule(FastPlace.getFastPlace(this));
    this.blockFixer = (BlockFixer) this.getClientModule(BlockFixer.getBlockFixer(this));
    this.saverBreakBlock =
        (SaverBreakBlock) this.getClientModule(SaverBreakBlock.getSaverBreakBlock(this));
    this.xray = (Xray) this.getClientModule(Xray.getXray(this));
    this.safeWalk = (SafeWalk) this.getClientModule(SafeWalk.getSafeWalk(this));
    this.waterWalk = (WaterWalk) this.getClientModule(WaterWalk.getWaterWalk(this));
    this.spider = (Spider) this.getClientModule(Spider.getSpider(this));
    this.noGlitchBlock = (NoGlitchBlock) this.getClientModule(NoGlitchBlock.getNoGlitchBlock(this));
    this.entityControl = (EntityControl) this.getClientModule(EntityControl.getEntityControl(this));
    this.speed = (Speed) this.getClientModule(Speed.getSpeed(this));
    this.stairsSpeed = (StairsSpeed) this.getClientModule(StairsSpeed.getStairsSpeed(this));
    this.portalFix = (PortalFix) this.getClientModule(PortalFix.getPortalFix(this));
    this.freecam = (Freecam) this.getClientModule(Freecam.getFreecam(this));
    this.scaffold = (Scaffold) this.getClientModule(Scaffold.getScaffold(this));
    this.nuker = (Nuker) this.getClientModule(Nuker.getNuker(this));
    this.hitboxes = (Hitboxes) this.getClientModule(Hitboxes.getHitboxes(this));
    this.triggerBot = (TriggerBot) this.getClientModule(TriggerBot.getTriggerBot(this));
    this.gappleRegen = (GappleRegen) this.getClientModule(GappleRegen.getGappleRegen(this));
    this.reach = (Reach) this.getClientModule(Reach.getReach(this));
    this.noEntityInteract =
        (NoEntityInteract) this.getClientModule(NoEntityInteract.getNoEntityInteract(this));
    this.nameTags = (NameTags) this.getClientModule(NameTags.getNameTags(this));
    this.eSP = (ESP) this.getClientModule(ESP.getESP(this));
    this.tracers = (Tracers) this.getClientModule(Tracers.getTracers(this));
    this.autoArmor = (AutoArmor) this.getClientModule(AutoArmor.getAutoArmor(this));
    this.moveClickBypass =
        (MoveClickBypass) this.getClientModule(MoveClickBypass.getMoveClickBypass(this));
    this.itemESP = (ItemESP) this.getClientModule(ItemESP.getItemESP(this));
    this.storageESP = (StorageESP) this.getClientModule(StorageESP.getStorageESP(this));
    this.elytraSwap = (ElytraSwap) this.getClientModule(ElytraSwap.getElytraSwap(this));
    this.terminal = (Terminal) this.getClientModule(Terminal.getTerminal(this));
    this.keybindFriend = (KeybindFriend) this.getClientModule(KeybindFriend.getKeybindFriend(this));
    this.noFriendDamage =
        (NoFriendDamage) this.getClientModule(NoFriendDamage.getNoFriendDamage(this));
    this.autoTotem = (AutoTotem) this.getClientModule(AutoTotem.getAutoTotem(this));
    this.ghostHand = (GhostHand) this.getClientModule(GhostHand.getGhostHand(this));
    this.noChangeHotbar =
        (NoChangeHotbar) this.getClientModule(NoChangeHotbar.getNoChangeHotbar(this));
    this.keybindPearl = (KeybindPearl) this.getClientModule(KeybindPearl.getKeybindPearl(this));
    this.chestStealer = (ChestStealer) this.getClientModule(ChestStealer.getChestStealer(this));
    this.noBadEffects = (NoBadEffects) this.getClientModule(NoBadEffects.getNoBadEffects(this));
    this.noJumpDelay = (NoJumpDelay) this.getClientModule(NoJumpDelay.getNoJumpDelay(this));
    this.wTap = (WTap) this.getClientModule(WTap.getWTap(this));
    this.noOverlay = (NoOverlay) this.getClientModule(NoOverlay.getNoOverlay(this));
    this.legitCrosshair =
        (LegitCrosshair) this.getClientModule(LegitCrosshair.getLegitCrosshair(this));
    this.crystalOptimizer =
        (CrystalOptimizer) this.getClientModule(CrystalOptimizer.getCrystalOptimizer(this));
    this.jumpReset = (JumpReset) this.getClientModule(JumpReset.getJumpReset(this));
    this.aimAssist = (AimAssist) this.getClientModule(AimAssist.getAimAssist(this));
    this.pingSpoof = (PingSpoof) this.getClientModule(PingSpoof.getPingSpoof(this));
    this.aimAssist2 = (AimAssist) this.getClientModule(AimAssist.findAimAssist(this));
    this.antiMisclick = (AntiMisclick) this.getClientModule(AntiMisclick.getAntiMisclick(this));
    this.shieldBreaker = (ShieldBreaker) this.getClientModule(ShieldBreaker.getShieldBreaker(this));
    this.autoFish = (AutoFish) this.getClientModule(AutoFish.getAutoFish(this));
    this.criticals = null;
    this.misplace = (Misplace) this.getClientModule(Misplace.getMisplace(this));
    this.autoCrystal = (AutoCrystal) this.getClientModule(AutoCrystal.getAutoCrystal(this));
    this.blockESP = (BlockESP) this.getClientModule(BlockESP.getBlockESP(this));
    this.clientSpoofer = (ClientSpoofer) this.getClientModule(ClientSpoofer.getClientSpoofer(this));
    this.autoClicker = (AutoClicker) this.getClientModule(AutoClicker.getAutoClicker(this));
    this.noFall = (NoFall) this.getClientModule(NoFall.getNoFall(this));
    this.fastBreak = (FastBreak) this.getClientModule(FastBreak.getFastBreak(this));
    this.renderSettings =
        (RenderSettings) this.getClientModule(RenderSettings.getRenderSettings(this));
    this.cobweb = (Cobweb) this.getClientModule(Cobweb.getCobweb(this));
    this.teams = (Teams) this.getClientModule(Teams.getTeams(this));
    this.chams = (Chams) this.getClientModule(Chams.getChams(this));
    this.noHitDelay = (NoHitDelay) this.getClientModule(NoHitDelay.getNoHitDelay(this));
    this.antiInvis = (AntiInvis) this.getClientModule(AntiInvis.getAntiInvis(this));
    this.fastFall = (FastFall) this.getClientModule(FastFall.getFastFall(this));
    this.maceDamage = (MaceDamage) this.getClientModule(MaceDamage.getMaceDamage(this));
    this.autoLeave = (AutoLeave) this.getClientModule(AutoLeave.getAutoLeave(this));
    this.cooldownSync = (CooldownSync) this.getClientModule(CooldownSync.getCooldownSync(this));
    this.autoMine = (AutoMine) this.getClientModule(AutoMine.getAutoMine(this));
    this.logoutSpots = (LogoutSpots) this.getClientModule(LogoutSpots.getLogoutSpots(this));
    this.itemScroller = (ItemScroller) this.getClientModule(ItemScroller.getItemScroller(this));
    this.autoShoot = (AutoShoot) this.getClientModule(AutoShoot.getAutoShoot(this));
    this.maceSwap = (MaceSwap) this.getClientModule(MaceSwap.getMaceSwap(this));
    this.fastStop = (FastStop) this.getClientModule(FastStop.getFastStop(this));
    this.nameProtect = (NameProtect) this.getClientModule(NameProtect.getNameProtect(this));
    this.clientModule = null;
    this.clientModule2 = null;
    this.fakeLag = null;
    this.boost = null;
    this.backtrack = null;
    this.lagTap = null;
    this.silentAim = null;
    this.aimHelper = null;
    this.blinkReach = null;
    this.antiKB = null;
    this.hitSelect = null;
    this.trajectories = null;
    this.projectiles = null;
    this.projectileHelper = null;
    this.projectileAimbot = null;
    this.targetPearl = null;
    this.autoDrain = null;
    this.refill = null;
    UiRenderHelper.initialize();
    if (!ClientConfig.staticMember) {
      this.freeLook = null;
    } else {
      this.freeLook = (FreeLook) this.getClientModule(FreeLook.getFreeLook(this));
    }

    this.bitmapFontInstance = new BitmapFontInstance(this);
    this.bitmapFontInstance.setGuiFontResourceCoo(doomsDay2.guiFontResourceCoordinator);
    this.unicodeFontRenderer =
        this.bitmapFontInstance.getUnicodeFontRendere(
            new FontDescriptor(DoomsDay.protectedString2, 0, 48));
    this.bitmapFontRenderer =
        this.bitmapFontInstance.createBitmapFontRenderer(
            new FontDescriptor(DoomsDay.protectedString2, 0, 22), StringTable.STR_ARIAL);
    this.friendManager = new FriendManager(this);
    this.bindSetting = new BindSetting(StringTable.STR_KEYBIND);
    if (doomsDay2.x == 0) {
      doomsDay2.x = doomsDay2.constantTimeEquals != null ? 1 : 2;
    }

    this.clickGui.build();
    this.terminal.build();
    this.glMatrixHelper = GlMatrixHelper.getGlMatrixHelper(this);
    this.profileManager = new ProfileManager(this);
    if (this.terminal != null) {
      this.terminal.execute2();
    }

    if (this.clickGui != null) {
      this.clickGui.setClickGuiSupport(null);
    }

    if (!ClientConfig.isValid()) {
      this.profileManager.refresh();
    }

    ClientLog.setProtectedCharSeque(
        new ProtectedStringBuilder(StringTable.STR_LOAD_MODULES)
            .appendInt(this.fastArrayList.getIndex()));
  }

  public final synchronized void setConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    this.fastArrayList.update();

    for (int index = 0; index < this.fastArrayList2.getIndex(); index++) {
      ModuleFactory moduleFactory;
      if ((moduleFactory = (ModuleFactory) this.fastArrayList2.getObject(index))
          .matchesConstantTimeEquals(constantTimeEquals)) {
        this.fastArrayList.matchesObject(moduleFactory);
        moduleFactory.setConstantTimeEquals(constantTimeEquals);
      }
    }

    try {
      this.clickGui.execute28();
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    if (this.doomsDay.getObject() == null
        && this.doomsDay.bootstrapContext.getFastArrayList().getIndex() != 0) {
      this.doomsDay.expanded = true;
    } else {
      this.doomsDay.reset8();
    }

    this.profileManager.refresh();
    if (constantTimeEquals.isActive()) {
      this.enabled = true;
    }
  }

  private ClientModule getClientModule(ClientModule clientModule3) {
    if (clientModule3 != null) {
      this.fastArrayList2.matchesObject(clientModule3);
      this.fastArrayList.matchesObject(clientModule3);
    }

    return clientModule3;
  }

  public final RenderHelper getRenderHelper() {
    return this.renderHelper;
  }

  public final void setRenderHelper(RenderHelper renderHelper3) {
    this.renderHelper = renderHelper3;
  }

  public final RenderHelper getRenderHelper2() {
    return this.renderHelper2;
  }

  public final void setRenderHelper2(RenderHelper renderHelper22) {
    this.renderHelper2 = renderHelper22;
  }

  public final boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    if (constantTimeEquals == null) {
      return false;
    } else {
      return (!(!constantTimeEquals.matchesInt(0) && !constantTimeEquals.matchesInt(3)));
    }
  }

  public final synchronized void execute() {
    this.applyBoolean(false, false);
  }

  public final synchronized void applyBoolean(boolean flag, boolean flag2) {
    if (this.doomsDay.constantTimeEquals != null && this.enabled) {
      if (!this.doomsDay.running) {
        try {
          JsonObject jsonObject;
          if ((jsonObject = this.profileManager.buildJsonObject()) == null) {
            jsonObject = new JsonObject();
          }

          ProtectedString protectedString2 = jsonObject.getProtectedString();
          if (flag2) {
            protectedString2 = StringTable.STR_SYMBOL_F62;
          }

          if (!protectedString2.matchesProtectedCharSeque(this.profileManager.protectedString2)
              || flag2) {
            if (ClientConfig.isSupported()) {
              byte[] bytes = protectedString2.getByteArray();
              this.doomsDay.directoryWatcher.applyProtectedString(StringTable.STR_CFG_JSON, bytes);
              UnsafeMemory.setByteArray(bytes);
              this.profileManager.protectedString2 = protectedString2;
            }

            CloudConfigSyncHandler cloudConfigSyncHandler = new CloudConfigSyncHandler(this);
            if (flag) {
              cloudConfigSyncHandler = null;
            }

            if (ClientConfig.isValid()) {
              if (this.doomsDay.constantTimeEquals.isActive()) {
                this.doomsDay.cloudClient.applyCloudPacketEncoder(
                    new ModuleSyncPacket(
                        this.doomsDay.cloudClient,
                        this.doomsDay.constantTimeEquals.protectedString,
                        this.doomsDay.constantTimeEquals.protectedString3,
                        protectedString2),
                    cloudConfigSyncHandler);
              }

              this.profileManager.protectedString2 = protectedString2;
              return;
            }
          }
        } catch (Throwable exception) {
          ClientLog.applyThrowable(exception);
        }
      }
    }
  }

  public final void tick() {
    new ModuleBackgroundThread(this).tick();
  }

  public final void setBoolean(boolean booleanValue) {
    ((PostTickListener) PostTickHook.postTickHook)
        .applyRunnable(new ModuleConfigSerializer(this, booleanValue));
  }

  public final void update() {
    this.doomsDay.renderLayerState = null;
  }

  public final boolean matchesObject(Object value) {
    if (this.chatScreenAdapter.checkObject(value)) {
      return true;
    } else {
      return (this.teams.matchesObject5(value));
    }
  }
}
