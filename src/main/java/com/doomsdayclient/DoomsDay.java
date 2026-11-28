package com.doomsdayclient;

import com.doomsdayclient.agent.AbstractClassDumper;
import com.doomsdayclient.agent.AttachAgentTask;
import com.doomsdayclient.agent.BytecodePatchBuffer;
import com.doomsdayclient.agent.ClassLoaderHookInstaller;
import com.doomsdayclient.agent.ClassTransformCallback;
import com.doomsdayclient.bridge.BridgeMemorySyncTask;
import com.doomsdayclient.bridge.NativeBridge;
import com.doomsdayclient.cloud.CloudClient;
import com.doomsdayclient.cloud.HardwareEnvironmentCollector;
import com.doomsdayclient.cloud.packet.AccountLoginResponse;
import com.doomsdayclient.cloud.packet.ClientHeartbeatPacket;
import com.doomsdayclient.cloud.packet.ClientVersionPacket;
import com.doomsdayclient.cloud.packet.SessionVerifyResponse;
import com.doomsdayclient.command.CommandManager;
import com.doomsdayclient.command.impl.CenterCommand;
import com.doomsdayclient.command.impl.ChatCommand;
import com.doomsdayclient.command.impl.HClipCommand;
import com.doomsdayclient.command.impl.PlayerCommand;
import com.doomsdayclient.command.impl.VClipCommand;
import com.doomsdayclient.command.impl.XrayCommand;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.crypto.KeccakDigest;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.listener.PostTickListener;
import com.doomsdayclient.hook.ClassTransformer;
import com.doomsdayclient.hook.HookCallEmitter;
import com.doomsdayclient.hook.HookRegistry;
import com.doomsdayclient.hook.TransformerRegistry;
import com.doomsdayclient.hook.processor.AllLoadedClassesProcessor;
import com.doomsdayclient.hook.processor.ClassProcessor;
import com.doomsdayclient.hook.processor.MinecraftHookInstallerTask;
import com.doomsdayclient.hook.processor.ModuleBackgroundThread;
import com.doomsdayclient.input.InputHookManager;
import com.doomsdayclient.json.JsonFormatter;
import com.doomsdayclient.jvm.ClientDiagnosticsRunner;
import com.doomsdayclient.jvm.DoomsdayResourceUrlHelper;
import com.doomsdayclient.jvm.GcControllerHook;
import com.doomsdayclient.jvm.GuiFontResourceCoordinator;
import com.doomsdayclient.jvm.HotSpotVmStructs;
import com.doomsdayclient.jvm.JvmArgsCleaner;
import com.doomsdayclient.jvm.NativeMemoryAddressCheck;
import com.doomsdayclient.jvm.VmTypeRegistry;
import com.doomsdayclient.jvm.VmVersionOffsets;
import com.doomsdayclient.jvm.WorkerExecutorService;
import com.doomsdayclient.jvm.classfile.AnnotationAttributeWriter;
import com.doomsdayclient.jvm.classfile.ClassDumpWriter;
import com.doomsdayclient.jvm.classfile.ClassFileReconstructor;
import com.doomsdayclient.jvm.classfile.CodeAttributeWriter;
import com.doomsdayclient.jvm.classfile.ConstantPoolReconstructor;
import com.doomsdayclient.jvm.classfile.ConstantPoolStringHelper;
import com.doomsdayclient.jvm.classfile.ConstantPoolWriter;
import com.doomsdayclient.jvm.classfile.DictionaryBucketVisitor;
import com.doomsdayclient.jvm.classfile.DictionaryWalker;
import com.doomsdayclient.jvm.classfile.InnerClassesAttributeWriter;
import com.doomsdayclient.jvm.classfile.InstanceKlassReader;
import com.doomsdayclient.jvm.classfile.JarEntryClassSource;
import com.doomsdayclient.jvm.classfile.LineNumberTableWriter;
import com.doomsdayclient.jvm.classfile.MethodAttributeWriter;
import com.doomsdayclient.jvm.classfile.MethodBytecodeRewriter;
import com.doomsdayclient.jvm.classfile.MethodResetAction;
import com.doomsdayclient.lib.asm.ClassWriter;
import com.doomsdayclient.lib.png.DecodedPngImage;
import com.doomsdayclient.lifecycle.AuthSessionWorker;
import com.doomsdayclient.lifecycle.BootstrapTask;
import com.doomsdayclient.lifecycle.ClientTickWatchdog;
import com.doomsdayclient.lifecycle.CloudHandshakeHelper;
import com.doomsdayclient.lifecycle.GuiReadyWatcher;
import com.doomsdayclient.lifecycle.KeepAliveTask;
import com.doomsdayclient.lifecycle.LateInitTask;
import com.doomsdayclient.lifecycle.ModuleFilterCallback;
import com.doomsdayclient.lifecycle.ModuleForceReadyCallback;
import com.doomsdayclient.lifecycle.PeriodicSyncTask;
import com.doomsdayclient.lifecycle.SessionConnectTask;
import com.doomsdayclient.lifecycle.SessionTokenHolder;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mapping.FieldMappingResolver;
import com.doomsdayclient.mapping.MappedClass;
import com.doomsdayclient.mapping.MappedMethod;
import com.doomsdayclient.mapping.MappingExceptionHandler;
import com.doomsdayclient.mapping.MappingLookupError;
import com.doomsdayclient.mapping.MappingMatchValidator;
import com.doomsdayclient.mapping.MappingRegistry;
import com.doomsdayclient.mapping.versions.FieldMappings_1_12_2;
import com.doomsdayclient.mapping.versions.FieldMappings_1_13_2;
import com.doomsdayclient.mapping.versions.FieldMappings_1_14_4;
import com.doomsdayclient.mapping.versions.FieldMappings_1_16_5;
import com.doomsdayclient.mapping.versions.MethodMappings_1_12_2;
import com.doomsdayclient.mapping.versions.MethodMappings_1_13_2;
import com.doomsdayclient.mapping.versions.MethodMappings_1_14_4;
import com.doomsdayclient.mapping.versions.MethodMappings_1_16_5;
import com.doomsdayclient.mc.MinecraftBridge;
import com.doomsdayclient.mc.block.BlockColorTintAccess;
import com.doomsdayclient.mc.block.BlockStateAdapter;
import com.doomsdayclient.mc.block.BlockStateLookup;
import com.doomsdayclient.mc.chat.ChatScreenAdapter;
import com.doomsdayclient.mc.chat.ClientChatSender;
import com.doomsdayclient.mc.client.GameScreenStateAccess;
import com.doomsdayclient.mc.client.GameSettingsHelper;
import com.doomsdayclient.mc.client.MinecraftClientAccess;
import com.doomsdayclient.mc.client.ServerBrandProvider;
import com.doomsdayclient.mc.client.TickDeltaTimerAccess;
import com.doomsdayclient.mc.combat.AttackCooldownAdapter;
import com.doomsdayclient.mc.combat.AttackCooldownCalculator;
import com.doomsdayclient.mc.combat.AttackDamageEvaluator;
import com.doomsdayclient.mc.combat.AttackInteractionHandler;
import com.doomsdayclient.mc.combat.AttackPacketHelper;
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
import com.doomsdayclient.mc.inventory.InventoryHelper;
import com.doomsdayclient.mc.inventory.InventorySlotFilter;
import com.doomsdayclient.mc.inventory.ScreenSlotIndexAccess;
import com.doomsdayclient.mc.item.EnchantmentHelper;
import com.doomsdayclient.mc.item.IndexedItemLookup;
import com.doomsdayclient.mc.item.ItemStackTransform;
import com.doomsdayclient.mc.physics.EntityReachCalculator;
import com.doomsdayclient.mc.player.EquippedHandsAccess;
import com.doomsdayclient.mc.player.MovementFixAdapter;
import com.doomsdayclient.mc.player.MovementInputFactory;
import com.doomsdayclient.mc.player.PlayerMovementState;
import com.doomsdayclient.mc.player.PlayerPoseHandler;
import com.doomsdayclient.mc.player.PlayerSwingHandler;
import com.doomsdayclient.mc.render.DrawContextFactory;
import com.doomsdayclient.mc.render.MatrixStackTransform;
import com.doomsdayclient.mc.render.RenderLayerState;
import com.doomsdayclient.mc.render.RenderMatrixSyncHelper;
import com.doomsdayclient.mc.render.VertexRenderFlushHelper;
import com.doomsdayclient.mc.render.WorldProjectionHelper;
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
import com.doomsdayclient.module.ChatPrefix;
import com.doomsdayclient.module.ModuleConfigSerializer;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.helper.CombatStateAdapter;
import com.doomsdayclient.module.helper.InputBufferReader;
import com.doomsdayclient.module.helper.MovementStateAdapter;
import com.doomsdayclient.module.helper.PlayerStateAdapter;
import com.doomsdayclient.module.helper.WorldStateAdapter;
import com.doomsdayclient.module.render.Terminal;
import com.doomsdayclient.net.BufferedSocketChannel;
import com.doomsdayclient.net.DnsResolver;
import com.doomsdayclient.net.SocketFactory;
import com.doomsdayclient.platform.BrowserLauncher;
import com.doomsdayclient.platform.DirectoryWatcher;
import com.doomsdayclient.platform.FileAccessHelper;
import com.doomsdayclient.platform.HardwareId;
import com.doomsdayclient.platform.JvmGcController;
import com.doomsdayclient.platform.PathResolver;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.platform.cleanup.CleanupStageListener;
import com.doomsdayclient.platform.cleanup.DcomLaunchServiceCleaner;
import com.doomsdayclient.platform.cleanup.DiagTrackServiceCleaner;
import com.doomsdayclient.platform.cleanup.NativeStringMemoryCleaner;
import com.doomsdayclient.platform.cleanup.PcaSvcServiceCleaner;
import com.doomsdayclient.platform.cleanup.ProcessMemoryMapCleaner;
import com.doomsdayclient.platform.cleanup.SelfDestructUnloadTask;
import com.doomsdayclient.platform.cleanup.ShutdownHookLock;
import com.doomsdayclient.platform.cleanup.WinmgmtServiceCleaner;
import com.doomsdayclient.platform.mod.ModHiderRegistry;
import com.doomsdayclient.platform.probe.ClientProfileProbe;
import com.doomsdayclient.platform.probe.FileSystemProbe;
import com.doomsdayclient.platform.probe.MinecraftVersionProbe;
import com.doomsdayclient.platform.probe.ProbeUtil;
import com.doomsdayclient.platform.security.SecurityContextBase;
import com.doomsdayclient.platform.security.SecurityDelegateImpl;
import com.doomsdayclient.platform.security.SecurityManagerGuard;
import com.doomsdayclient.reflect.JvmMemberAccessor;
import com.doomsdayclient.reflect.MemberAccessorBase;
import com.doomsdayclient.reflect.MemberDescriptorPair;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.reflect.VmStructsFieldResolver;
import com.doomsdayclient.reflect.VmStructsMethodResolver;
import com.doomsdayclient.render.RenderSystemSettings;
import com.doomsdayclient.render.font.AwtFontAtlasBuilder;
import com.doomsdayclient.render.font.FontAsciiTable;
import com.doomsdayclient.render.font.FontFamily;
import com.doomsdayclient.render.font.ScaledFontRenderer;
import com.doomsdayclient.render.font.SystemFontLoader;
import com.doomsdayclient.render.pipeline.ViewportMatrixCapture;
import com.doomsdayclient.render.shader.EntityOutlineShaderPass;
import com.doomsdayclient.text.ByteSlice;
import com.doomsdayclient.text.HexCodec;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.ArrayFormatter;
import com.doomsdayclient.util.collections.DelegateLinkedHashMap;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.collections.FastHashMap;
import com.doomsdayclient.util.collections.IdentityHashSet;
import com.doomsdayclient.util.collections.PooledListThreadLocal;
import com.doomsdayclient.util.collections.ShortArrayList;
import com.doomsdayclient.util.io.BytecodeStreamReader;
import com.doomsdayclient.util.io.DigestInputStreamHelper;
import com.doomsdayclient.util.io.FilteredDataOutput;
import com.doomsdayclient.util.io.PacketReadBuffer;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class DoomsDay {
  public static boolean enabled = false;
  public static boolean active = false;
  public static int index = 1;
  public static int count = 3;
  public static int size = 4;
  public static int length = 5;
  public static int capacity = 6;
  public static int offset = 12;
  private static ProtectedString protectedString;
  public ProtectedStringBuilder protectedStringBuilder;
  public int delay = 6197;
  public ClientConfig clientConfig;
  public long[] longs;
  public CloudClient cloudClient;
  public ClientProfileProbe clientProfileProbe;
  public final int ticks;
  private boolean visible;
  public ClassProcessor classProcessor;
  private Object object;
  public BootstrapContext bootstrapContext;
  public ClientState clientState;
  private ArrayList arrayList;
  private Object object2;
  public HookRegistry hookRegistry;
  public TransformerRegistry transformerRegistry;
  public volatile ModuleManager moduleManager;
  public volatile CommandManager commandManager;
  public GuiFontResourceCoordinator guiFontResourceCoordinator;
  private volatile boolean initialized;
  private byte kind = 0;
  private ShutdownHookThread shutdownHookThread;
  public volatile boolean running;
  private DelegateLinkedHashMap delegateLinkedHashMap = new DelegateLinkedHashMap();
  private HashSet hashSet = new HashSet();
  private DelegateLinkedHashMap delegateLinkedHashMap2 = new DelegateLinkedHashMap();
  private DelegateLinkedHashMap delegateLinkedHashMap3 = new DelegateLinkedHashMap();
  private Map map;
  private Map<String, byte[]> map2;
  private FastHashMap fastHashMap = new FastHashMap();
  private IdentityHashSet identityHashSet = new IdentityHashSet();
  private ProbeUtil probeUtil;
  public ConstantTimeEquals constantTimeEquals = null;
  public DirectoryWatcher directoryWatcher;
  public EventDispatchGuard eventDispatchGuard;
  public final DoomsdayResourceUrlHelper doomsdayResourceUrlHelper =
      new DoomsdayResourceUrlHelper();
  public long address;
  public static Object object3;
  public MinecraftVersion minecraftVersion;
  public MinecraftVersion minecraftVersion2;
  public FontFamily fontFamily;
  public CleanupStageListener cleanupStageListener;
  public boolean loaded;
  public boolean ready;
  public static BytecodePatchBuffer bytecodePatchBuffer;
  public WorkerExecutorService workerExecutorService;
  public Object object4;
  public static boolean cancelled = false;
  public static boolean dirty = false;
  public RenderLayerState renderLayerState;
  public InputHookManager inputHookManager;
  public NativeBridge nativeBridge;
  private long handle;
  private ShutdownHookLock shutdownHookLock;
  public HotSpotVmStructs hotSpotVmStructs;
  private boolean focused;
  public long timestamp;
  public long startTime;
  public long lastTime;
  public long duration;
  public SessionTokenHolder sessionTokenHolder;
  public SessionTokenHolder sessionTokenHolder2;
  public int color;
  public int width;
  public int[] ints;
  private byte[] bytes;
  private ModuleFilterCallback moduleFilterCallback;
  public static ProtectedString protectedString2;
  public int[] ints2;
  public ProtectedString[] protectedStrings;
  private int height;
  public boolean pressed;
  public int x;
  private int y;
  private boolean hovered;
  private FastHashMap fastHashMap2 = new FastHashMap();
  private static PacketReadBuffer packetReadBuffer;
  public volatile boolean expanded;
  private ChatPrefix chatPrefix;
  public Terminal terminal;
  private volatile boolean dragging;
  private MemberAccessorBase memberAccessorBase;

  public static ProtectedString getProtectedString() {
    if (protectedString == null) {
      protectedString = StringTable.STR_0_9_12;
    }

    return protectedString;
  }

  public DoomsDay() {
    this.ticks = 0;
    this.clientConfig = new ClientConfig(null);
    this.visible = false;
    throw new RuntimeException("no");
  }

  private DoomsDay(Object bootstrapArguments) {
    if (bootstrapArguments == null) {
      this.ticks = 0;
      this.visible = false;
    } else {
      this.nativeBridge = new NativeBridge(this);
      Object[] arguments = (Object[]) bootstrapArguments;
      ProtectedString text = null;
      if (arguments[0] != null && arguments[0] instanceof byte[]) {
        byte[] bytes2 = (byte[]) arguments[0];
        text = new ProtectedString(bytes2);
        UnsafeMemory.setByteArray(bytes2);
      }

      AbstractClassDumper classDumper = (AbstractClassDumper) arguments[1];
      Map map22 = (Map) arguments[2];
      Map map3 = (Map) arguments[3];
      byte[] bytes4 = (byte[]) arguments[4];
      ClassLoader classLoader = (ClassLoader) arguments[5];
      Object object22 = arguments[6];
      long[] longs2;
      int ticks2 = (int) (longs2 = (long[]) arguments[7])[5];
      object3 = arguments[8];
      if (arguments.length > 10) {
        this.arrayList = (ArrayList) arguments[10];
      }

      DoomsDay doomsDay = this;
      int count2 = ((bytes4[0] & 255) << 8) + (bytes4[1] & 255);
      UnsafeMemory.updateByteArray(bytes4, 0, 2);
      int byteIndex = 2;

      for (int index2 = 0; index2 < count2; index2++) {
        byte length2 = bytes4[byteIndex];
        bytes4[byteIndex] = 0;
        byteIndex++;
        byte[] bytes5 = new byte[length2];

        int intValue = byteIndex;
        byte[] bytes6 = bytes4;

        for (int byteIndex2 = 0; byteIndex2 < bytes5.length; byteIndex2++) {
          bytes5[byteIndex2] = bytes6[intValue + byteIndex2];
        }

        UnsafeMemory.updateByteArray(bytes4, byteIndex, length2);
        byteIndex += length2;
        String text2 = new String(bytes5);
        int intValue2 = DigestInputStreamHelper.createInt(bytes4, byteIndex);
        UnsafeMemory.updateByteArray(bytes4, byteIndex, 3);
        byteIndex += 3;
        doomsDay.fastHashMap.createObject(text2, new ByteSlice(bytes4, byteIndex, intValue2));
        byteIndex += intValue2;
      }

      ByteSlice byteSlice;
      StringTable.setByteSlice(byteSlice = (ByteSlice) this.fastHashMap.getObject("s"));
      byteSlice.update();
      this.object4 = this.getClass().getClassLoader();
      String name = this.getClass().getName();
      int intValue3 =
          new ProtectedString(name.toString()).append('.', '/').readInt() ^ (int) longs2[15];
      this.shutdownHookLock = new ShutdownHookLock(intValue3);
      protectedString = getProtectedString();
      this.minecraftVersion = MinecraftVersion.V1_8;
      this.minecraftVersion2 = MinecraftVersion.V26_3;
      this.protectedStringBuilder =
          new ProtectedStringBuilder(StringTable.STR_DOOMSDAY2)
              .appendProtectedCharSeque(protectedString);

      this.ticks = ticks2;
      this.visible = (map22 == null);
      this.object = classDumper;
      this.map = map3;
      this.map2 = map22;
      this.object2 = object22;
      this.longs = longs2;
      this.probeUtil = new ProbeUtil(longs2[2]);
      this.address = longs2[13];
      if (this.address < 8L) {
        BrowserLauncher.applyProtectedString(
            StringTable.STR_HTTPS_DOOMSDAYCLIENT_COM_OUTDATED, this.nativeBridge);
        longs2[31] = 306L;
      } else {
        NativeBridge nativeBridge2 = this.nativeBridge;
        Object[] request = new Object[1];
        long[] longValues = new long[] {207L};
        request[0] = longValues;
        nativeBridge2.doomsDay.getObject(request);
        this.handle = longValues[0];
        NativeBridge nativeBridge3 = this.nativeBridge;
        Object[] request2 = new Object[2];
        long[] longValues2 = new long[] {203L};
        request2[0] = longValues2;
        request2[1] = new long[1];
        WindowsEnvironmentKeys.setObject((Object[]) nativeBridge3.doomsDay.getObject(request2));
        NativeBridge nativeBridge4 = this.nativeBridge;
        Object[] request3 = new Object[2];
        long[] longValues3 = new long[] {203L};
        request3[0] = longValues3;
        request3[1] = new long[] {1L};
        WindowsEnvironmentKeys.applyObject((Object[]) nativeBridge4.doomsDay.getObject(request3));
        if (this.nativeBridge.getObject2(1899569942) != null) {
          longs2[31] = 307L;
        } else {
          this.nativeBridge.createObject(1899569942, new String());
          Reflector.nativeBridge = this.nativeBridge;
          if (this.map2 != null) {
            for (Entry entry : this.map2.entrySet()) {
              this.identityHashSet.add(
                  new ProtectedString((String) entry.getKey()).append('.', '/'));
            }
          }

          NativeBridge nativeBridge5 = this.nativeBridge;
          PeriodicSyncTask periodicSyncTask = new PeriodicSyncTask(this);
          NativeBridge nativeBridge6 = nativeBridge5;
          Object[] request4 = new Object[2];
          long[] longValues4 = new long[] {20L};
          request4[0] = longValues4;
          request4[1] = periodicSyncTask;
          nativeBridge6.doomsDay.getObject(request4);
          long longValue = longValues4[0];
          DnsResolver.socketFactory = new SocketFactory(this.nativeBridge);
          Reflector.nativeBridge = this.nativeBridge;
          if (text != null) {
            ClientLog.setProtectedCharSeque(text);
          }

          this.duration = new ProbeUtil().getLong();
          this.clientConfig = new ClientConfig(text);
          Object primaryLogOutput = null;
          Object secondaryLogOutput = null;
          if (this.clientConfig.isActive3()) {
            SecurityManagerGuard securityManagerGua;
            primaryLogOutput =
                (securityManagerGua = SecurityDelegateImpl.buildSecurityManagerGua()).object2;
            secondaryLogOutput = (Map) securityManagerGua.object;
          } else if (this.clientConfig.isActive2() || this.clientConfig.canRun()) {
            if (this.clientConfig.canRun()) {
              try {
                nativeBridge5 = this.nativeBridge;
                ProtectedString text3 = this.clientConfig.getProtectedString2();
                NativeBridge nativeBridge7 = nativeBridge5;
                Object[] request5 = new Object[2];
                long[] longValues5 = new long[] {220L};
                request5[0] = longValues5;
                request5[1] = text3.buildString();
                primaryLogOutput = nativeBridge7.doomsDay.getObject(request5);
                secondaryLogOutput = primaryLogOutput;
              } catch (Throwable exception) {
                ClientLog.applyThrowable(exception);
              }
            } else {
              SecurityManagerGuard securityManagerGua2;
              primaryLogOutput =
                  (securityManagerGua2 = SecurityContextBase.getSecurityManagerGua()).object2;
              secondaryLogOutput = (Map) securityManagerGua2.object;
            }
          }

          if (primaryLogOutput != null) {
            ClientLog.applyObject(primaryLogOutput);
          }

          if (secondaryLogOutput != null) {
            ClientLog.setObject(secondaryLogOutput);
          }

          this.cloudClient = new CloudClient(this);
          this.clientProfileProbe = new ClientProfileProbe(this.cloudClient);
          HotSpotVmStructs hotSpotVmStructs2 = this.getHotSpotVmStructs();
          if (this.clientConfig.hasSupported()) {
            ClientLog.setProtectedCharSeque(StringTable.STR_NEW_HEAD);
            hotSpotVmStructs2.putMemory(0L);
          }

          try {
            if (hotSpotVmStructs2 != null) {
              ClientLog.setProtectedCharSeque(StringTable.STR_RESETTING_LOGEVENTS);
              if (hotSpotVmStructs2.readCompiledMethodPatc(StringTable.STR_LOGEVENTS) != null) {
                this.lastTime =
                    hotSpotVmStructs2.readCompiledMethodPatc(StringTable.STR_LOGEVENTS).readLong();
                hotSpotVmStructs2.writeLong(this.lastTime, (byte) 0);
                ClientLog.setProtectedCharSeque(StringTable.STR_SUCCESS);
              } else {
                ClientLog.setProtectedCharSeque(StringTable.STR_FLAG_NULL);
              }
            }
          } catch (Exception exception2) {
            ClientLog.applyThrowable(exception2);
          }

          if (this.clientConfig.getProtectedString6() != null
              || this.clientConfig.getProtectedString5() != null) {
            new SelfDestructUnloadTask(this, this.clientConfig, WindowsEnvironmentKeys.isActive4())
                .tick();
          }

          if (!this.clientConfig.hasValid()) {
            if (this.clientConfig.getProtectedString11() != null) {
              (classDumper =
                      AbstractClassDumper.createAbstractClassDumpe(
                          this.clientConfig.getProtectedString11(),
                          this.clientConfig.getProtectedString12()))
                  .setObject(this.getHotSpotVmStructs());
              classDumper.setProtectedString(this.clientConfig.getProtectedString11());
            } else if (this.clientConfig.getProtectedString12() != null) {
              (classDumper =
                      AbstractClassDumper.createAbstractClassDumpe(
                          this.clientConfig.getProtectedString11(),
                          this.clientConfig.getProtectedString12()))
                  .setObject(this.nativeBridge);
              classDumper.setProtectedString(this.clientConfig.getProtectedString12());
            }
          }

          if (!this.isReady()) {
            longs2[31] = 304L;
          } else {
            ClientLog.setProtectedCharSeque(getProtectedString());
            if (classLoader != null) {
              this.clientState.classLoader = classLoader;
            }

            if (!this.clientState.minecraftVersion.matchesMinecraftVersion(
                this.minecraftVersion, this.minecraftVersion2)) {
              if (ticks2 == size
                  || ticks2 == length
                  || ticks2 == capacity
                  || ticks2 == index
                  || ticks2 == offset) {
                ProtectedStringBuilder builder;
                (builder = new ProtectedStringBuilder())
                    .appendProtectedCharSeque(this.clientState.minecraftVersion.protectedString3);
                builder.appendProtectedCharSeque(StringTable.STR_MINECRAFT_UNSUPPORTED_ONLY_1_8_26);
                this.applyProtectedString(
                    builder.getProtectedString(), StringTable.STR_DOOMSDAY_ERROR);
              }

              longs2[31] = 305L;
            } else if (MinecraftVersion.matchesProtectedCharSeque(
                this.clientState.minecraftVersion.protectedString3)) {
              if (arguments.length > 11 && arguments[11] != null) {
                ((Object[]) arguments[11])[0] = new ModuleForceReadyCallback(this, (byte) 0);
              }

              if (ticks2 != index
                  && ticks2 != size
                  && ticks2 != offset
                  && ticks2 != length
                  && ticks2 != capacity) {
                new BootstrapTask(this).tick();
              } else {
                this.initializeClient();
              }
            } else {
              if (ticks2 == size
                  || ticks2 == length
                  || ticks2 == capacity
                  || ticks2 == index
                  || ticks2 == offset) {
                this.applyProtectedString(
                    StringTable.STR_AT_THE_MOMENT_ONLY_RELEASE_VERSION,
                    StringTable.STR_DOOMSDAY_ERROR);
              }

              longs2[31] = 305L;
            }
          }
        }
      }
    }
  }

  public void initializeClient() {
    if (this.ticks == index || this.ticks == size || this.ticks == offset) {
      ClassWriter.enabled = true;
    }

    ClientDiagnosticsRunner.clientDiagnosticsRunner =
        new ClientDiagnosticsRunner(this.nativeBridge);
    HardwareEnvironmentCollector arguments = new HardwareEnvironmentCollector(this.cloudClient);
    ClientLog.setProtectedCharSeque(StringTable.STR_NEW_INIT);
    this.cloudClient.updateCloudPacketEncoder(
        arguments, new SessionVerifyResponse(this, arguments));
    if (this.hotSpotVmStructs != null && this.ints != null) {
      this.bytes = this.hotSpotVmStructs.readByteArray(this.ints);
    }

    HotSpotVmStructs.index = this.getInt();
    int secondaryLogOutput;
    if ((secondaryLogOutput = new ProbeUtil().getInt()) < 0) {
      secondaryLogOutput = -secondaryLogOutput;
    }

    if (secondaryLogOutput % 2 == 0) {
      secondaryLogOutput++;
    }

    if (this.isActive3()
        && this.getHotSpotVmStructs() != null
        && this.ticks != size
        && this.ticks != index
        && this.ticks != offset) {
      Reflector.constructorInvoker =
          new VmStructsFieldResolver(this.nativeBridge, this.getHotSpotVmStructs());
      secondaryLogOutput++;
    } else {
      Reflector.constructorInvoker = new VmStructsMethodResolver(this.nativeBridge);
    }

    ClientLog.setProtectedCharSeque(
        new ProtectedStringBuilder(StringTable.STR_USING_PROVIDER).appendInt(secondaryLogOutput));
    if (this.ticks == index || this.ticks == count) {
      new JvmArgsCleaner().run();
    }

    if (HotSpotVmStructs.index == 6) {
      HookProfiler.hotSpotVmStructs = this.getHotSpotVmStructs();
    }

    this.bootstrapContext =
        new BootstrapContext(
            this.clientState.minecraftVersion, this, (ByteSlice) this.fastHashMap.getObject("m"));
    if (!WindowsEnvironmentKeys.isSupported() && this.ticks == index) {
      this.nativeBridge.sleep(4000L);
    }

    new BridgeMemorySyncTask(this).tick();
    protectedString2 = StringTable.STR_ARIAL;
    if (this.clientConfig.isLocked()) {
      ClientLog.setProtectedCharSeque(StringTable.STR_USING_AWT_GLYPHS);
      if (WindowsEnvironmentKeys.isSupported()) {
        protectedString2 = StringTable.STR_ARIAL_MS;
      }

      ProtectedString protectedString22;
      if ((protectedString22 = this.clientConfig.getProtectedString13()) != null) {
        protectedString2 = protectedString22;
      }

      this.fontFamily = new AwtFontAtlasBuilder(protectedString2);
    } else {
      try {
        ProtectedString[] texts =
            new ProtectedString[] {
              StringTable.STR_DOOMSDAYCLIENT_XYZ_ASSETS_FONTS,
              StringTable.STR_DOOMSDAYCLIENT_COM_ASSETS_FONTS
            };
        this.fontFamily = new SystemFontLoader(texts);
      } catch (Throwable exception) {
        ClientLog.setProtectedCharSeque(StringTable.STR_USING_AWT_GLYPHS);
        this.fontFamily = new AwtFontAtlasBuilder(protectedString2);
        ClientLog.applyThrowable(exception);
      }
    }

    this.guiFontResourceCoordinator = new GuiFontResourceCoordinator(this);
    this.guiFontResourceCoordinator.tick();
    if (this.visible) {
      this.map2 = new DelegateLinkedHashMap();
    }

    if (ClientConfig.isReady()) {
      this.directoryWatcher = new PathResolver(this);
    } else if (ClientConfig.isSupported()) {
      this.directoryWatcher = new FileAccessHelper(this);
    }

    this.reset2();
    ClientLog.setProtectedCharSeque(StringTable.STR_CREATING_CLASS_PROCESSOR);
    if (this.isActive3()
        && this.getHotSpotVmStructs() != null
        && this.ticks != size
        && this.ticks != index
        && this.ticks != offset) {
      this.classProcessor = new MinecraftHookInstallerTask(this);
    } else {
      this.classProcessor = new AllLoadedClassesProcessor(this);
    }

    this.commandManager = new CommandManager(this);
    if (this.object2 != null) {
      this.execute();
    }

    if (this.clientState.classLoader != null) {
      this.applyClassLoader(this.clientState.classLoader, null);
    }

    if (this.ticks != size
        && this.ticks != offset
        && this.classProcessor instanceof AllLoadedClassesProcessor) {
      if (this.ticks != length && this.ticks != capacity) {
        new SessionConnectTask(this).tick();
      } else {
        this.classProcessor.update();
      }
    }

    this.dispatch();
    this.shutdownHookThread = new ShutdownHookThread(this);
    this.nativeBridge.setShutdownHookThread(this.shutdownHookThread);
    this.clearState();
    if (this.isActive4()) {
      try {
        ClientLog.initialize();
        ClientLog.setProtectedCharSeque(HardwareId.getProtectedString(this.nativeBridge));
        ClientLog.setProtectedCharSeque(HardwareId.findProtectedString(this.nativeBridge));
        ClientLog.setProtectedCharSeque(
            new ProtectedString(UnsafeMemory.getByteArray(this.getByteArray())));
        ClientLog.initialize();
      } catch (Exception exception2) {
        ClientLog.applyThrowable(exception2);
      }
    }

    this.refresh();
    ClientLog.setProtectedCharSeque(StringTable.STR_DOOMSDAY_INITIALIZED);
  }

  private ByteSlice getByteSlice(ByteSlice arguments) {
    int intValue = arguments.computeInt();
    ByteSlice byteSlice = arguments.append(arguments.getInt(), intValue);
    arguments.onInt(intValue);
    return byteSlice;
  }

  private void refresh() {
    ByteSlice arguments;
    (arguments = (ByteSlice) this.fastHashMap.getObject("i")).getInt();
    arguments.readInt();
    FontAsciiTable.index = ScaledFontRenderer.getInt(this.getByteSlice(arguments));
    FontAsciiTable.count = ScaledFontRenderer.getInt(this.getByteSlice(arguments));
    FontAsciiTable.size = ScaledFontRenderer.getInt(this.getByteSlice(arguments));
    FontAsciiTable.length = ScaledFontRenderer.getInt(this.getByteSlice(arguments));
    FontAsciiTable.capacity = ScaledFontRenderer.getInt(this.getByteSlice(arguments));
    FontAsciiTable.offset = ScaledFontRenderer.getInt(this.getByteSlice(arguments));
    FontAsciiTable.delay = ScaledFontRenderer.getInt(this.getByteSlice(arguments));
    FontAsciiTable.ticks = ScaledFontRenderer.getInt(this.getByteSlice(arguments));
    FontAsciiTable.color = ScaledFontRenderer.getInt(this.getByteSlice(arguments));
    FontAsciiTable.width = ScaledFontRenderer.getInt(this.getByteSlice(arguments));
    FontAsciiTable.height = ScaledFontRenderer.getInt(this.getByteSlice(arguments));
    FontAsciiTable.x = ScaledFontRenderer.getInt(this.getByteSlice(arguments));
    FontAsciiTable.y = ScaledFontRenderer.getInt(this.getByteSlice(arguments));
    FontAsciiTable.z = ScaledFontRenderer.getInt(this.getByteSlice(arguments));
    FontAsciiTable.button = ScaledFontRenderer.getInt(this.getByteSlice(arguments));
    FontAsciiTable.slot = ScaledFontRenderer.getInt(this.getByteSlice(arguments));
    FontAsciiTable.mode = ScaledFontRenderer.getInt(this.getByteSlice(arguments));
    FontAsciiTable.state = ScaledFontRenderer.getInt(this.getByteSlice(arguments));
    FontAsciiTable.flags = ScaledFontRenderer.getInt(this.getByteSlice(arguments));
    FontAsciiTable.limit = ScaledFontRenderer.getInt(this.getByteSlice(arguments));
    FontAsciiTable.step = ScaledFontRenderer.getInt(this.getByteSlice(arguments));
    FontAsciiTable.depth = ScaledFontRenderer.getInt(this.getByteSlice(arguments));
    FontAsciiTable.level = ScaledFontRenderer.getInt(this.getByteSlice(arguments));
    FontAsciiTable.priority = ScaledFontRenderer.getInt(this.getByteSlice(arguments));
    FontAsciiTable.port = ScaledFontRenderer.getInt(this.getByteSlice(arguments));
    FontAsciiTable.timeout = ScaledFontRenderer.getInt(this.getByteSlice(arguments));
    FontAsciiTable.version = ScaledFontRenderer.getInt(this.getByteSlice(arguments));
    FontAsciiTable.index2 = ScaledFontRenderer.getInt(this.getByteSlice(arguments));
    FontAsciiTable.index3 = ScaledFontRenderer.getInt(this.getByteSlice(arguments));
    FontAsciiTable.index4 = ScaledFontRenderer.getInt(this.getByteSlice(arguments));
    FontAsciiTable.index5 = ScaledFontRenderer.getInt(this.getByteSlice(arguments));
    FontAsciiTable.index6 = ScaledFontRenderer.getInt(this.getByteSlice(arguments));
    FontAsciiTable.index7 = ScaledFontRenderer.getInt(this.getByteSlice(arguments));
    FontAsciiTable.index8 = ScaledFontRenderer.getInt(this.getByteSlice(arguments));
    FontAsciiTable.index10 = ScaledFontRenderer.getInt(this.getByteSlice(arguments));
    FontAsciiTable.index9 = ScaledFontRenderer.getInt(this.getByteSlice(arguments));
    FontAsciiTable.index11 = ScaledFontRenderer.getInt(this.getByteSlice(arguments));
    arguments.update();
    DecodedPngImage.bytes =
        (arguments = (ByteSlice) this.fastHashMap.getObject("h")).getByteArray();
    arguments.update();
  }

  private void clearState() {
    AuthSessionWorker arguments;
    (arguments = new AuthSessionWorker(this)).address = getLong();
    this.guiFontResourceCoordinator.setLifecycleBarrier(arguments);
  }

  public final Object getObject() {
    if (this.moduleManager == null) {
      return null;
    } else if (this.moduleManager.minecraftBridge == null) {
      return null;
    } else if (this.moduleManager.minecraftBridge.minecraftClientAccess == null) {
      return null;
    } else {
      try {
        return this.moduleManager.minecraftBridge.minecraftClientAccess.readObject();
      } catch (Throwable exception) {
        ClientLog.applyThrowable(exception);
        return null;
      }
    }
  }

  private void execute() {
    try {
      MemberDescriptorPair memberDescriptorPa =
          Reflector.createMemberDescriptorPa(
              this.object2.getClass(), StringTable.STR_LJAVA_UTIL_CONCURRENT_CALLABLE);
      MemberDescriptorPair memberDescriptorPa2 =
          Reflector.createMemberDescriptorPa(
              this.object2.getClass(), StringTable.STR_LJAVA_LANG_OBJECT);
      if (memberDescriptorPa != null) {
        JvmMemberAccessor jvmMemberAccessor = Reflector.getJvmMemberAccessor(memberDescriptorPa);
        Object[] arguments =
            (Object[]) Reflector.getJvmMemberAccessor(memberDescriptorPa2).readObject(this.object2);
        jvmMemberAccessor.writeObject(this.object2, new AttachAgentTask(arguments, this));
        return;
      }
    } catch (Exception exception) {
      ClientLog.applyThrowable(exception);
    }
  }

  private void reset2() {
    Map map22 = this.map2;
    DelegateLinkedHashMap delegateLinkedHashMap4 = new DelegateLinkedHashMap();
    this.pressed = (this.y > 0);
    this.height = this.nativeBridge.getInt(delegateLinkedHashMap4);
    this.applyMap(map22, delegateLinkedHashMap4);
  }

  public final void applyObject(Object value, Object value2, byte[] bytes2, boolean flag) {
    DelegateLinkedHashMap delegateLinkedHashMap4 = new DelegateLinkedHashMap();
    NativeBridge nativeBridge2 = this.nativeBridge;
    Object[] request =
        this.nativeBridge.createObjectArray(delegateLinkedHashMap4, value, value2, bytes2, flag);
    long[] longValues = new long[] {12L};
    request[0] = longValues;
    nativeBridge2.doomsDay.getObject(request);
    this.y = (int) longValues[0];
    Object object42 = this.object4;
    Iterator iterator = delegateLinkedHashMap4.entrySet().iterator();

    while (iterator.hasNext()) {
      Entry item;
      String key = (String) (item = (Entry) iterator.next()).getKey();
      this.identityHashSet.add(new ProtectedString(key).append('.', '/'));
      ClassTransformCallback value3;
      if ((value3 = (ClassTransformCallback) item.getValue()).redefineClassSpec != null) {
        ProtectedString protectedString3 = value3.redefineClassSpec.protectedString;
        ProtectedString protectedString22 = value3.redefineClassSpec.protectedString2;
        if (this.clientState.minecraftVersion.matchesProtectedString(
            protectedString3, protectedString22)) {
          synchronized (this.delegateLinkedHashMap) {
            this.delegateLinkedHashMap.put(key, value3);
          }

          byte[] bytes3 = value3.bytes;
          byte[] bytes4;
          MappingMatchValidator mappingMatchValida =
              MappingLookupError.createMappingMatchValida(
                  bytes4 = this.nativeBridge.getByteArray(bytes3),
                  0,
                  this.bootstrapContext.getMappingRegistry(
                      value3.redefineClassSpec.protectedString3));
          UnsafeMemory.setByteArray(bytes4);
          this.delegateLinkedHashMap2.put(key, mappingMatchValida);
        } else {
          this.nativeBridge.fromObject(value3.bytes);
        }
      } else if (value3.loadedClassEntry != null) {
        ProtectedString protectedString4 = value3.loadedClassEntry.protectedString;
        ProtectedString protectedString23 = value3.loadedClassEntry.protectedString2;
        if (this.clientState.minecraftVersion.matchesProtectedString(
            protectedString4, protectedString23)) {
          try {
            String key2 = (String) item.getKey();
            if (this.fastHashMap2.getObject(key2) == null) {
              this.nativeBridge.createObject(key2, object42, value3.bytes);
              this.fastHashMap2.createObject(key2, item.getKey());
            }
          } catch (Throwable exception) {
            if (!this.hovered) {
              ClientLog.applyThrowable(exception);
            }
          }
        } else {
          this.nativeBridge.fromObject(value3.bytes);
        }
      } else {
        try {
          String key3 = (String) item.getKey();
          if (this.fastHashMap2.getObject(key3) == null) {
            this.nativeBridge.createObject(key3, object42, value3.bytes);
            this.fastHashMap2.createObject(key3, key3);
          }
        } catch (Throwable exception2) {
          if (!this.hovered) {
            ClientLog.applyThrowable(exception2);
          }
        }
      }
    }

    this.hovered = true;
    delegateLinkedHashMap4.clear();
  }

  public static boolean isActive() {
    if (packetReadBuffer == null) {
      ProtectedString text;
      if ((text = WindowsEnvironmentKeys.getProtectedString(StringTable.STR_JAVA_VM_VENDOR)) != null
          && text.isValidProtectedString(StringTable.STR_OPENJ92)) {
        packetReadBuffer = PacketReadBuffer.packetReadBuffer;
      }

      if (packetReadBuffer == null
          && (text = WindowsEnvironmentKeys.getProtectedString(StringTable.STR_JAVA_VM_NAME))
              != null
          && text.isValidProtectedString(StringTable.STR_OPENJ92)) {
        packetReadBuffer = PacketReadBuffer.packetReadBuffer;
      }

      if (packetReadBuffer == null) {
        packetReadBuffer = PacketReadBuffer.packetReadBuffer2;
      }
    }

    return packetReadBuffer.enabled;
  }

  private void applyMap(Map entries, DelegateLinkedHashMap delegateLinkedHashMap4) {
    Iterator iterator = delegateLinkedHashMap4.entrySet().iterator();

    while (iterator.hasNext()) {
      Entry item;
      String key = (String) (item = (Entry) iterator.next()).getKey();
      this.identityHashSet.add(new ProtectedString(key).append('.', '/'));
      ClassTransformCallback value;
      if ((value = (ClassTransformCallback) item.getValue()).enabled) {
        if (value.loadedClassEntry != null) {
          ProtectedString protectedString3 = value.loadedClassEntry.protectedString;
          ProtectedString protectedString22 = value.loadedClassEntry.protectedString2;
          if (this.clientState.minecraftVersion.matchesProtectedString(
              protectedString3, protectedString22)) {
            this.delegateLinkedHashMap3.put(key, value.bytes);
          } else {
            this.nativeBridge.fromObject(value.bytes);
          }
        } else {
          this.delegateLinkedHashMap3.put(key, value.bytes);
        }
      } else if (value.redefineClassSpec != null) {
        ProtectedString protectedString4 = value.redefineClassSpec.protectedString;
        ProtectedString protectedString23 = value.redefineClassSpec.protectedString2;
        if (this.clientState.minecraftVersion.matchesProtectedString(
            protectedString4, protectedString23)) {
          synchronized (this.delegateLinkedHashMap) {
            this.delegateLinkedHashMap.put(key, value);
          }

          byte[] bytes2 = value.bytes;
          byte[] bytes3;
          MappingMatchValidator mappingMatchValida =
              MappingLookupError.createMappingMatchValida(
                  bytes3 = this.nativeBridge.getByteArray(bytes2),
                  0,
                  this.bootstrapContext.getMappingRegistry(
                      value.redefineClassSpec.protectedString3));
          UnsafeMemory.setByteArray(bytes3);
          this.delegateLinkedHashMap2.put(key, mappingMatchValida);
        } else {
          this.nativeBridge.fromObject(value.bytes);
        }
      } else if (value.loadedClassEntry != null) {
        ProtectedString protectedString5 = value.loadedClassEntry.protectedString;
        ProtectedString protectedString24 = value.loadedClassEntry.protectedString2;
        if (this.clientState.minecraftVersion.matchesProtectedString(
            protectedString5, protectedString24)) {
          entries.put(key, value.bytes);
        } else {
          this.nativeBridge.fromObject(value.bytes);
        }
      } else {
        entries.put(key, value.bytes);
      }
    }
  }

  private void tick() {
    Class classValue = this.object4.getClass();
    MemberDescriptorPair[] memberDescriptorPaArray =
        Reflector.constructorInvoker.getMemberDescriptorPaArray(classValue);

    for (int memberDescriptorPaIndex = 0;
        memberDescriptorPaIndex < memberDescriptorPaArray.length;
        memberDescriptorPaIndex++) {
      if (memberDescriptorPaArray[memberDescriptorPaIndex].protectedString2
          .matchesProtectedCharSeque(StringTable.STR_LJAVA_LANG_CLASSLOADER)) {
        Reflector.getJvmMemberAccessor(memberDescriptorPaArray[memberDescriptorPaIndex])
            .writeObject(this.object4, this.clientState.classLoader);
        return;
      }
    }
  }

  public final HotSpotVmStructs getHotSpotVmStructs() {
    if (WindowsEnvironmentKeys.canRun()) {
      return null;
    } else if (WindowsEnvironmentKeys.isActive3()) {
      return null;
    } else if (this.clientConfig != null && this.clientConfig.isPressed()) {
      return null;
    } else {
      if (this.hotSpotVmStructs == null && !this.focused) {
        try {
          this.hotSpotVmStructs = new HotSpotVmStructs(this.nativeBridge);
        } catch (Throwable exception) {
          ClientLog.applyThrowable(exception);
          this.focused = true;
        }
      }

      return this.hotSpotVmStructs;
    }
  }

  public final void applyClassLoader(ClassLoader classLoader, String text) {
    System.getProperties().put("mcClassLoader", classLoader);
    ClientLog.setProtectedCharSeque(
        new ProtectedStringBuilder(StringTable.STR_ONMINECRAFTCLASSLOADERDEFINED)
            .appendString(classLoader.toString())
            .appendChar(' ')
            .appendString(text));
    HookProfiler.classLoader = classLoader;
    if (!this.visible) {
      this.tick();
    }

    Iterator iterator = this.delegateLinkedHashMap3.entrySet().iterator();

    while (iterator.hasNext()) {
      Entry item;
      String text2 = ((String) (item = (Entry) iterator.next()).getKey()).replace('/', '.');
      byte[] value = (byte[]) item.getValue();
      Class type = (Class) this.nativeBridge.createObject(text2, this.object4, value);
      if (!this.visible) {
        this.map.put(text2, type);
      }
    }

    this.delegateLinkedHashMap3.clear();
    if (this.visible) {
      for (Entry entry : this.map2.entrySet()) {
        try {
          this.nativeBridge.createObject(
              entry.getKey(), this.clientState.classLoader, entry.getValue());
        } catch (Throwable exception) {
          ClientLog.applyThrowable(exception);
        }
      }

      this.map2.clear();
    }

    this.hookRegistry = new HookRegistry(this);
    this.transformerRegistry = new TransformerRegistry(this.hookRegistry, this);
    this.hookRegistry.update();
    this.hookRegistry.execute();
  }

  public final void reset3() {
    if (this.expanded) {
      this.expanded = false;
      new LateInitTask(this).tick();
    }
  }

  public final void setMappedMethod(MappedMethod mappedMethod) {
    try {
      if (this.getMappedMethod().equals(mappedMethod)
          && this.moduleManager != null
          && this.moduleManager.minecraftBridge != null) {
        this.onUpdate();
        this.moduleManager.minecraftBridge.keyBindingQuery =
            (KeyBindingQuery)
                this.moduleManager.minecraftBridge.getVersionedAccessor(
                    KeyBindingQuery.getKeyBindingQuery(this.clientState.minecraftVersion));
        return;
      }
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }

  public final synchronized void reset4() {
    this.reset7();
    this.hookRegistry.tick();
    if (this.getObject() == null && this.bootstrapContext.getFastArrayList().getIndex() != 0) {
      this.expanded = true;
    } else {
      this.reset8();
    }

    if (this.isActive2()) {
      this.moduleManager.clickGui.getLoginDialog();
    } else {
      this.moduleManager.clickGui.getAuthDialogContaine();
      this.updateProtectedString(StringTable.STR_USER, StringTable.STR_USER, false, 0);
    }
  }

  private MappedMethod getMappedMethod() {
    MappedMethod mappedMethod = null;
    if (this.bootstrapContext.computeMappingRegistry() != null) {
      mappedMethod = this.bootstrapContext.getMethodMappings_1_13().mappedMethod81;
    } else if (this.bootstrapContext.getMappingRegistry2() != null) {
      mappedMethod = this.bootstrapContext.getMethodMappings_1_12().mappedMethod73;
    } else if (this.bootstrapContext.getMappingRegistry5() != null) {
      mappedMethod = this.bootstrapContext.buildMethodMappings_1_1().mappedMethod79;
    } else if (this.bootstrapContext.getMappingRegistry17() != null) {
      mappedMethod = this.bootstrapContext.getMethodMappings_1_8().mappedMethod56;
    }

    return mappedMethod;
  }

  public final synchronized void reset5() {
    if (!this.initialized) {
      this.initialized = true;
      this.reset6();
    }
  }

  private synchronized void reset6() {
    ClientLog.setProtectedCharSeque(
        new ProtectedStringBuilder(StringTable.STR_TRANSFORM_TIME)
            .withLong(ClassLoaderHookInstaller.address));
    ClientLog.setProtectedCharSeque(
        new ProtectedStringBuilder(StringTable.STR_PRE_TIME)
            .withLong(ClassLoaderHookInstaller.handle));
    ClientLog.setProtectedCharSeque(
        new ProtectedStringBuilder(StringTable.STR_CLASS_TIME).withLong(BootstrapContext.address));
    ClientLog.setProtectedCharSeque(
        new ProtectedStringBuilder(StringTable.STR_FIELD_TIME)
            .withLong(BootstrapContext.timestamp));
    ClientLog.setProtectedCharSeque(
        new ProtectedStringBuilder(StringTable.STR_METHOD_TIME).withLong(BootstrapContext.handle));
    long longValue = this.createLong();
    this.initialized = true;

    try {
      try {
        if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_17)
            && this.clientState.classLoader != null) {
          int protectedStringIndex = this.bootstrapContext.getIndex();
          int protectedStringIndex2 = this.bootstrapContext.getInt();
          MappedClass mappedClass36;
          String string;
          if ((mappedClass36 = this.bootstrapContext.getClassMappings_1_8_().mappedClass36).string
              != null) {
            string = mappedClass36.string;
          } else {
            string = mappedClass36.protectedStrings[protectedStringIndex].readString();
          }

          String text = string.replace('/', '.');

          try {
            this.clientState.classLoader.loadClass(text);
          } catch (Throwable exception) {
            ClientLog.applyThrowable(exception);
            if (protectedStringIndex2 != protectedStringIndex) {
              try {
                text =
                    (string = mappedClass36.protectedStrings[protectedStringIndex2].readString())
                        .replace('/', '.');
                this.clientState.classLoader.loadClass(text);
                mappedClass36.string = string;
              } catch (Throwable exception2) {
                ClientLog.applyThrowable(exception2);
              }
            }
          }
        }
      } catch (Throwable exception3) {
        ClientLog.applyThrowable(exception3);
      }

      this.onUpdate();
      this.reset7();
      if (this.getMappedMethod().methodMappingResolver != null) {
        this.moduleManager.minecraftBridge.keyBindingQuery =
            (KeyBindingQuery)
                this.moduleManager.minecraftBridge.getVersionedAccessor(
                    KeyBindingQuery.getKeyBindingQuery(this.clientState.minecraftVersion));
      }

      this.hookRegistry.tick();

      try {
        ((PostTickListener) PostTickListener.postTickHook).setRunnable(new GuiReadyWatcher(this));
      } catch (Throwable exception4) {
        ClientLog.applyThrowable(exception4);
      }

      if (this.isActive2()) {
        this.moduleManager.clickGui.getLoginDialog();
      } else {
        this.moduleManager.clickGui.getAuthDialogContaine();
        this.applyProtectedString(StringTable.STR_USER, StringTable.STR_USER, false, 2);
      }
    } catch (Throwable exception5) {
      ClientLog.applyThrowable(exception5);
    }

    long longValue2 = this.createLong();
    ClientLog.setProtectedCharSeque(
        new ProtectedStringBuilder(StringTable.STR_PRELOAD_TIME).withLong(longValue2 - longValue));
  }

  public final void applyProtectedString(
      ProtectedString text, ProtectedString text2, boolean flag, int intValue) {
    new KeepAliveTask(this, text, text2, flag, intValue).tick();
  }

  public final void updateProtectedString(
      ProtectedString text, ProtectedString text2, boolean flag, int intValue) {
    if (!this.isValid()) {
      HardwareEnvironmentCollector hardwareEnvironmentCollector =
          new HardwareEnvironmentCollector(this.cloudClient);
      ClientLog.setProtectedCharSeque(StringTable.STR_NEWSES);
      this.cloudClient.applyCloudPacketEncoder(
          hardwareEnvironmentCollector,
          new SessionVerifyResponse(this, hardwareEnvironmentCollector));
    }

    AccountLoginResponse accountLoginResponse =
        new AccountLoginResponse(this.moduleManager.clickGui, flag, text, text2, intValue);
    this.cloudClient.applyCloudPacketEncoder(
        new ClientVersionPacket(this.cloudClient, text, text2), accountLoginResponse);
  }

  private void reset7() {
    this.chatPrefix = new ChatPrefix(this);
    this.eventDispatchGuard = new EventDispatchGuard(this);
    if (this.moduleManager != null) {
      this.moduleManager.setBoolean(false);
    }

    this.moduleManager = new ModuleManager(this);
    this.terminal = this.moduleManager.terminal;
  }

  public final synchronized void reset8() {
    ClientDiagnosticsRunner.clientDiagnosticsRunner.onUpdate();
    this.classProcessor.isActive();
    this.remapPendingClasses();

    ModuleManager modules = this.moduleManager;
    initializeCombatStateAdapter(modules.combatStateAdapter);
    initializeMovementStateAdapter(modules.movementStateAdapter);
    initializePlayerStateAdapter(modules.playerStateAdapter);
    initializeWorldStateAdapter(modules.worldStateAdapter);
    if (modules.clientSessionStateAdapter != null) {
      modules.clientSessionStateAdapter.refresh();
    }
    initializeMinecraftBridge(modules.minecraftBridge);
    initializeModuleHelpers(modules);
    modules.hud.build();
    if (this.hovered) {
      this.initializeAvailableModules(modules);
      this.initializeCommands();
    }

    HookRegistry hooks = this.hookRegistry;
    ClientLog.setProtectedCharSeque(StringTable.STR_CHEKING_INJECTS);
    boolean allInjected = true;
    for (int index = 0; index < hooks.fastArrayList.getIndex(); index++) {
      HookCallEmitter hook = (HookCallEmitter) hooks.fastArrayList.getObject(index);
      if (!hook.enabled
          && hooks.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
              hook.minecraftVersion, hook.minecraftVersion2)) {
        ClientLog.setProtectedCharSeque(
            new ProtectedStringBuilder(StringTable.STR_NOT_INJECTED)
                .appendProtectedCharSeque(hook.protectedString));
        allInjected = false;
      }
    }
    if (allInjected) {
      ClientLog.setProtectedCharSeque(StringTable.STR_GOOD_ALL_INJECTED);
    }
    this.hookRegistry.tick();
    this.expanded = false;
    this.nativeBridge.readInt();
    ClientLog.setProtectedCharSeque(StringTable.protectedString23);
    ClientLog.setProtectedCharSeque(
        new ProtectedStringBuilder(StringTable.STR_TRANSFORM_TIME)
            .withLong(ClassLoaderHookInstaller.address));
    ClientLog.setProtectedCharSeque(
        new ProtectedStringBuilder(StringTable.STR_PRE_TIME)
            .withLong(ClassLoaderHookInstaller.handle));
    ClientLog.setProtectedCharSeque(
        new ProtectedStringBuilder(StringTable.STR_CLASS_TIME).withLong(BootstrapContext.address));
    ClientLog.setProtectedCharSeque(
        new ProtectedStringBuilder(StringTable.STR_FIELD_TIME)
            .withLong(BootstrapContext.timestamp));
    ClientLog.setProtectedCharSeque(
        new ProtectedStringBuilder(StringTable.STR_METHOD_TIME).withLong(BootstrapContext.handle));
  }

  private void remapPendingClasses() {
    ClientLog.setProtectedCharSeque(StringTable.STR_DEMAP_CLASSES);
    synchronized (this.delegateLinkedHashMap) {
      for (Object pendingEntry : this.delegateLinkedHashMap.entrySet()) {
        Map.Entry<?, ?> entry = (Map.Entry<?, ?>) pendingEntry;
        String className = (String) entry.getKey();
        if (this.hashSet.contains(className)) {
          ClientLog.setProtectedCharSeque(
              new ProtectedStringBuilder(StringTable.STR_TRY_DEMAP_ALREADY_LOADED_CLASS)
                  .appendString(className));
          continue;
        }
        MappingMatchValidator validator =
            (MappingMatchValidator) this.delegateLinkedHashMap2.get(className);
        if (!validator.isActive()) {
          ClientLog.setProtectedCharSeque(StringTable.STR_NNOT_READY_DEMAP);
          validator.execute();
          ClientLog.setProtectedCharSeque(StringTable.STR_N2);
        }
        ClassTransformCallback transformation = (ClassTransformCallback) entry.getValue();
        try {
          byte[] mappedBytes =
              MappingLookupError.createByteArray(
                  this.nativeBridge.getByteArray(transformation.bytes),
                  0,
                  this.bootstrapContext.getMappingRegistry(
                      transformation.redefineClassSpec.protectedString3),
                  MappingExceptionHandler.MAPPING_ERROR_SINK);
          this.nativeBridge.createInt(transformation.bytes, mappedBytes);
          if (this.visible) {
            try {
              this.nativeBridge.createObject(
                  className, this.clientState.classLoader, transformation.bytes);
            } catch (Throwable failure) {
              ClientLog.applyThrowable(failure);
            }
          } else {
            this.map2.put(className, transformation.bytes);
          }
          UnsafeMemory.setByteArray(mappedBytes);
        } catch (Throwable failure) {
          ClientLog.onProtectedCharSeque(
              new ProtectedStringBuilder(StringTable.STR_ERROR_DEMAP_CLASS)
                  .appendString(className));
          ClientLog.applyThrowable(failure);
        }
        ClientLog.setCharSequence(className);
      }
      for (Object pendingEntry : this.delegateLinkedHashMap.entrySet()) {
        Map.Entry<?, ?> entry = (Map.Entry<?, ?>) pendingEntry;
        String className = (String) entry.getKey();
        ClassTransformCallback transformation = (ClassTransformCallback) entry.getValue();
        if (this.hashSet.contains(className)) {
          ClientLog.setProtectedCharSeque(
              new ProtectedStringBuilder(StringTable.STR_SKIP).appendString(className));
          continue;
        }
        if (!this.visible) {
          try {
            this.nativeBridge.createObject(className, this.object4, transformation.bytes);
          } catch (Throwable failure) {
            ClientLog.applyThrowable(failure);
          }
        }
      }
      this.hashSet.addAll(this.delegateLinkedHashMap.keySet());
      this.delegateLinkedHashMap.clear();
    }
  }

  private void initializeAvailableModules(ModuleManager modules) {
    int sessionHeight = modules.doomsDay.height;
    int sessionY = modules.doomsDay.y;
    boolean guest =
        modules.doomsDay != null
            && modules.doomsDay.constantTimeEquals != null
            && modules.doomsDay.constantTimeEquals.protectedString.matchesProtectedCharSeque(
                StringTable.STR_GUEST);
    for (int index = 0; index < modules.fastArrayList.getIndex(); index++) {
      ModuleFactory module = (ModuleFactory) modules.fastArrayList.getObject(index);
      if (module.moduleFactory2 == null
          && module != modules.clickGui
          && module != modules.hud
          && module != modules.terminal
          && sessionHeight > 0
          && sessionHeight < 9976
          && ((sessionY > 0 && sessionY < 8123) || guest)) {
        try {
          if (module.build() == null) {
            ClientLog.setProtectedCharSeque(
                new ProtectedStringBuilder(StringTable.STR_NOT_INITIALIZED)
                    .appendProtectedCharSeque(module.protectedString));
          }
        } catch (Throwable failure) {
          ClientLog.applyThrowable(failure);
        }
      }
    }
  }

  private static void initializeCombatStateAdapter(CombatStateAdapter combat) {
    if (combat == null) {
      return;
    }
    DoomsDay client = combat.moduleManager.doomsDay;
    MappingRegistry mappings = client.bootstrapContext.computeMappingRegistry();
    MappingRegistry legacyMappings = client.bootstrapContext.getMappingRegistry();
    FieldMappings_1_12_2 fields = mappings.fieldMappingTable.getFieldMappings_1_12();
    MethodMappings_1_12_2 methods = mappings.methodMappingTable.buildMethodMappings_1_1();
    combat.memberAccessorBase = combat.findMemberAccessorBase(fields.mappedField3);
    combat.memberAccessorBase2 = combat.findMemberAccessorBase(fields.mappedField4);
    combat.memberAccessorBase3 = combat.findMemberAccessorBase(fields.mappedField5);
    combat.memberAccessorBase4 = combat.findMemberAccessorBase(fields.mappedField6);
    combat.memberAccessorBase5 = combat.findMemberAccessorBase(fields.mappedField7);
    combat.memberAccessorBase6 = combat.findMemberAccessorBase(fields.mappedField8);
    combat.memberAccessorBase7 = combat.findMemberAccessorBase(fields.mappedField11);
    combat.memberAccessorBase9 = combat.findMemberAccessorBase(fields.mappedField14);
    combat.memberAccessorBase11 = combat.findMemberAccessorBase(fields.mappedField19);
    combat.memberAccessorBase8 = combat.findMemberAccessorBase(fields.mappedField20);
    combat.memberAccessorBase12 = combat.findMemberAccessorBase(fields.mappedField21);
    combat.memberAccessorBase10 = combat.findMemberAccessorBase(fields.mappedField15);
    combat.memberAccessorBase13 = combat.findMemberAccessorBase(fields.mappedField13);
    combat.memberAccessorBase14 = combat.findMemberAccessorBase(fields.mappedField12);
    combat.memberAccessorBase15 = combat.findMemberAccessorBase(fields.mappedField9);
    combat.memberAccessorBase16 = combat.findMemberAccessorBase(fields.mappedField10);
    combat.memberAccessorBase17 = combat.findMemberAccessorBase(fields.mappedField18);
    combat.memberAccessorBase18 = combat.findMemberAccessorBase(fields.mappedField16);
    combat.memberAccessorBase19 = combat.getMemberAccessorBase(fields.mappedField26);
    combat.memberAccessorBase20 = combat.getMemberAccessorBase(fields.mappedField27);
    combat.memberAccessorBase21 = combat.getMemberAccessorBase(fields.mappedField28);
    combat.memberAccessorBase23 = combat.findMemberAccessorBase(fields.mappedField31);
    if (!client.clientState.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_8, MinecraftVersion.V1_8_9)) {
      combat.memberAccessorBase22 = combat.findMemberAccessorBase(fields.mappedField29);
      combat.memberAccessorBase29 = combat.findMemberAccessorBase(fields.mappedField38);
      combat.memberAccessorBase30 = combat.findMemberAccessorBase(fields.mappedField40);
      combat.memberAccessorBase46 = combat.findMemberAccessorBase(fields.mappedField57);
    } else {
      combat.memberAccessorBase24 =
          combat.getMemberAccessorBase(
              legacyMappings.fieldMappingTable.getFieldMappings_1_8_().mappedField2);
      combat.memberAccessorBase25 =
          combat.findMemberAccessorBase(
              legacyMappings.fieldMappingTable.getFieldMappings_1_8_().mappedField3);
      combat.methodInvoker2 =
          combat.getMethodInvoker(
              legacyMappings.methodMappingTable.getMethodMappings_1_8().mappedMethod5);
      combat.memberAccessorBase47 =
          combat.findMemberAccessorBase(
              legacyMappings.fieldMappingTable.getFieldMappings_1_8_().mappedField4);
    }
    combat.methodInvoker = combat.getMethodInvoker(methods.mappedMethod76);
    combat.memberAccessorBase26 = combat.findMemberAccessorBase(fields.mappedField32);
    combat.memberAccessorBase27 = combat.findMemberAccessorBase(fields.mappedField33);
    combat.memberAccessorBase28 = combat.findMemberAccessorBase(fields.mappedField37);
    combat.memberAccessorBase31 = combat.findMemberAccessorBase(fields.mappedField41);
    combat.memberAccessorBase32 = combat.getMemberAccessorBase(fields.mappedField42);
    combat.memberAccessorBase33 = combat.findMemberAccessorBase(fields.mappedField43);
    combat.memberAccessorBase34 = combat.findMemberAccessorBase(fields.mappedField44);
    combat.memberAccessorBase35 = combat.findMemberAccessorBase(fields.mappedField45);
    combat.memberAccessorBase36 = combat.findMemberAccessorBase(fields.mappedField46);
    combat.memberAccessorBase37 = combat.findMemberAccessorBase(fields.mappedField47);
    combat.memberAccessorBase38 = combat.findMemberAccessorBase(fields.mappedField48);
    combat.methodInvoker3 = combat.getMethodInvoker(methods.mappedMethod94);
    combat.memberAccessorBase39 = combat.findMemberAccessorBase(fields.mappedField50);
    combat.memberAccessorBase40 = combat.findMemberAccessorBase(fields.mappedField51);
    combat.methodInvoker4 = combat.getMethodInvoker(methods.mappedMethod103);
    combat.methodInvoker5 = combat.getMethodInvoker(methods.mappedMethod104);
    combat.methodInvoker6 = combat.getMethodInvoker(methods.mappedMethod105);
    combat.memberAccessorBase41 = combat.findMemberAccessorBase(fields.mappedField52);
    combat.memberAccessorBase42 = combat.findMemberAccessorBase(fields.mappedField53);
    combat.methodInvoker7 = combat.getMethodInvoker(methods.mappedMethod107);
    combat.memberAccessorBase43 = combat.findMemberAccessorBase(fields.mappedField54);
    combat.memberAccessorBase44 = combat.findMemberAccessorBase(fields.mappedField55);
    combat.memberAccessorBase45 = combat.findMemberAccessorBase(fields.mappedField56);
    combat.memberAccessorBase48 = combat.findMemberAccessorBase(fields.mappedField58);
    combat.memberAccessorBase49 = combat.findMemberAccessorBase(fields.mappedField59);
    combat.memberAccessorBase50 = combat.findMemberAccessorBase(fields.mappedField60);
    combat.memberAccessorBase51 = combat.findMemberAccessorBase(fields.mappedField61);
    combat.memberAccessorBase52 = combat.findMemberAccessorBase(fields.mappedField62);
    combat.memberAccessorBase53 = combat.findMemberAccessorBase(fields.mappedField63);
    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_9)) {
      combat.memberAccessorBase54 = combat.findMemberAccessorBase(fields.mappedField64);
      combat.memberAccessorBase60 = combat.getMemberAccessorBase(fields.mappedField68);
    } else {
      combat.memberAccessorBase58 =
          combat.findMemberAccessorBase(
              legacyMappings.fieldMappingTable.getFieldMappings_1_8_().mappedField5);
      combat.memberAccessorBase59 =
          combat.findMemberAccessorBase(
              legacyMappings.fieldMappingTable.getFieldMappings_1_8_().mappedField6);
    }
    combat.memberAccessorBase55 = combat.findMemberAccessorBase(fields.mappedField65);
    combat.memberAccessorBase56 = combat.findMemberAccessorBase(fields.mappedField66);
    combat.memberAccessorBase57 = combat.findMemberAccessorBase(fields.mappedField67);
  }

  private static void initializeMovementStateAdapter(MovementStateAdapter movement) {
    if (movement == null) {
      return;
    }
    DoomsDay client = movement.moduleManager.doomsDay;
    MappingRegistry mappings = client.bootstrapContext.getMappingRegistry2();
    FieldMappings_1_13_2 fields = mappings.fieldMappingTable.getFieldMappings_1_13();
    MethodMappings_1_13_2 methods = mappings.methodMappingTable.createMethodMappings_1_1();
    movement.memberAccessorBase = movement.findMemberAccessorBase(fields.mappedField4);
    movement.memberAccessorBase2 = movement.findMemberAccessorBase(fields.mappedField5);
    movement.memberAccessorBase3 = movement.findMemberAccessorBase(fields.mappedField6);
    movement.memberAccessorBase4 = movement.findMemberAccessorBase(fields.mappedField7);
    movement.memberAccessorBase5 = movement.findMemberAccessorBase(fields.mappedField8);
    movement.memberAccessorBase6 = movement.findMemberAccessorBase(fields.mappedField9);
    movement.memberAccessorBase7 = movement.findMemberAccessorBase(fields.mappedField10);
    movement.memberAccessorBase8 = movement.findMemberAccessorBase(fields.mappedField18);
    movement.memberAccessorBase9 = movement.findMemberAccessorBase(fields.mappedField12);
    movement.memberAccessorBase10 = movement.findMemberAccessorBase(fields.mappedField21);
    movement.memberAccessorBase11 = movement.findMemberAccessorBase(fields.mappedField22);
    movement.memberAccessorBase12 = movement.findMemberAccessorBase(fields.mappedField23);
    movement.memberAccessorBase13 = movement.findMemberAccessorBase(fields.mappedField13);
    movement.memberAccessorBase14 = movement.findMemberAccessorBase(fields.mappedField11);
    movement.memberAccessorBase15 = movement.findMemberAccessorBase(fields.mappedField14);
    movement.memberAccessorBase16 = movement.findMemberAccessorBase(fields.mappedField17);
    movement.memberAccessorBase17 = movement.findMemberAccessorBase(fields.mappedField15);
    movement.memberAccessorBase18 = movement.findMemberAccessorBase(fields.mappedField26);
    movement.memberAccessorBase19 = movement.findMemberAccessorBase(fields.mappedField27);
    movement.methodInvoker = movement.getMethodInvoker(methods.mappedMethod71);
    movement.memberAccessorBase20 = movement.findMemberAccessorBase(fields.mappedField28);
    movement.memberAccessorBase21 = movement.findMemberAccessorBase(fields.mappedField29);
    movement.methodInvoker2 = movement.getMethodInvoker(methods.mappedMethod74);
    movement.memberAccessorBase22 = movement.findMemberAccessorBase(fields.mappedField30);
    movement.memberAccessorBase23 = movement.findMemberAccessorBase(fields.mappedField34);
    movement.memberAccessorBase24 = movement.findMemberAccessorBase(fields.mappedField36);
    movement.memberAccessorBase25 = movement.findMemberAccessorBase(fields.mappedField37);
    movement.memberAccessorBase26 = movement.findMemberAccessorBase(fields.mappedField40);
    movement.memberAccessorBase27 = movement.getMemberAccessorBase(fields.mappedField41);
    movement.memberAccessorBase28 = movement.findMemberAccessorBase(fields.mappedField42);
    movement.memberAccessorBase29 = movement.findMemberAccessorBase(fields.mappedField43);
    movement.memberAccessorBase30 = movement.findMemberAccessorBase(fields.mappedField44);
    movement.memberAccessorBase31 = movement.findMemberAccessorBase(fields.mappedField45);
    movement.memberAccessorBase32 = movement.findMemberAccessorBase(fields.mappedField46);
    movement.memberAccessorBase33 = movement.findMemberAccessorBase(fields.mappedField47);
    movement.memberAccessorBase34 = movement.findMemberAccessorBase(fields.mappedField48);
    movement.memberAccessorBase35 = movement.findMemberAccessorBase(fields.mappedField49);
    movement.methodInvoker3 = movement.getMethodInvoker(methods.mappedMethod88);
    movement.memberAccessorBase36 = movement.findMemberAccessorBase(fields.mappedField51);
    movement.methodInvoker4 = movement.getMethodInvoker(methods.mappedMethod96);
    movement.methodInvoker5 = movement.getMethodInvoker(methods.mappedMethod97);
    movement.methodInvoker6 = movement.getMethodInvoker(methods.mappedMethod98);
    movement.memberAccessorBase37 = movement.findMemberAccessorBase(fields.mappedField52);
    movement.memberAccessorBase38 = movement.findMemberAccessorBase(fields.mappedField53);
    movement.methodInvoker7 = movement.getMethodInvoker(methods.mappedMethod100);
    movement.methodInvoker8 = movement.getMethodInvoker(methods.mappedMethod101);
    movement.memberAccessorBase39 = movement.findMemberAccessorBase(fields.mappedField54);
    movement.memberAccessorBase40 = movement.findMemberAccessorBase(fields.mappedField55);
    movement.memberAccessorBase41 = movement.findMemberAccessorBase(fields.mappedField56);
    movement.memberAccessorBase42 = movement.findMemberAccessorBase(fields.mappedField57);
    movement.memberAccessorBase43 = movement.findMemberAccessorBase(fields.mappedField58);
    movement.memberAccessorBase44 = movement.findMemberAccessorBase(fields.mappedField59);
    movement.memberAccessorBase45 = movement.findMemberAccessorBase(fields.mappedField60);
    movement.memberAccessorBase46 = movement.findMemberAccessorBase(fields.mappedField61);
    movement.memberAccessorBase47 = movement.findMemberAccessorBase(fields.mappedField62);
    movement.memberAccessorBase48 = movement.findMemberAccessorBase(fields.mappedField63);
    movement.memberAccessorBase49 = movement.findMemberAccessorBase(fields.mappedField64);
    movement.memberAccessorBase50 = movement.findMemberAccessorBase(fields.mappedField65);
  }

  private static void initializePlayerStateAdapter(PlayerStateAdapter player) {
    if (player == null) {
      return;
    }
    DoomsDay client = player.moduleManager.doomsDay;
    MappingRegistry mappings = client.bootstrapContext.getMappingRegistry3();
    FieldMappings_1_14_4 fields = mappings.fieldMappingTable.getFieldMappings_1_14();
    MethodMappings_1_14_4 methods = mappings.methodMappingTable.computeMethodMappings_1_1();
    player.memberAccessorBase = player.findMemberAccessorBase(fields.mappedField);
    player.memberAccessorBase2 = player.findMemberAccessorBase(fields.mappedField3);
    player.methodInvoker = player.getMethodInvoker(methods.mappedMethod18);
  }

  private static void initializeWorldStateAdapter(WorldStateAdapter world) {
    if (world == null) {
      return;
    }
    DoomsDay client = world.moduleManager.doomsDay;
    MappingRegistry mappings = client.bootstrapContext.getMappingRegistry5();
    FieldMappings_1_16_5 fields = mappings.fieldMappingTable.getFieldMappings_1_16();
    MethodMappings_1_16_5 methods = mappings.methodMappingTable.getMethodMappings_1_13();
    world.memberAccessorBase = world.findMemberAccessorBase(fields.mappedField7);
    world.memberAccessorBase2 = world.findMemberAccessorBase(fields.mappedField8);
    world.memberAccessorBase3 = world.findMemberAccessorBase(fields.mappedField9);
    world.memberAccessorBase4 = world.findMemberAccessorBase(fields.mappedField10);
    world.memberAccessorBase5 = world.findMemberAccessorBase(fields.mappedField11);
    world.memberAccessorBase6 = world.findMemberAccessorBase(fields.mappedField12);
    world.memberAccessorBase7 = world.findMemberAccessorBase(fields.mappedField13);
    world.memberAccessorBase8 = world.findMemberAccessorBase(fields.mappedField21);
    if (!client.clientState.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_14, MinecraftVersion.V1_14_4)) {
      world.memberAccessorBase9 = world.findMemberAccessorBase(fields.mappedField19);
      world.methodInvoker2 = world.getMethodInvoker(methods.mappedMethod69);
      world.methodInvoker3 = world.getMethodInvoker(methods.mappedMethod70);
      world.methodInvoker4 = world.getMethodInvoker(methods.mappedMethod71);
      world.methodInvoker5 = world.getMethodInvoker(methods.mappedMethod72);
      world.memberAccessorBase26 = world.findMemberAccessorBase(fields.mappedField33);
      world.memberAccessorBase27 = world.findMemberAccessorBase(fields.mappedField34);
      world.memberAccessorBase28 = world.findMemberAccessorBase(fields.mappedField35);
      world.memberAccessorBase29 = world.findMemberAccessorBase(fields.mappedField36);
      world.memberAccessorBase30 = world.findMemberAccessorBase(fields.mappedField37);
      world.memberAccessorBase31 = world.findMemberAccessorBase(fields.mappedField38);
      world.memberAccessorBase32 = world.findMemberAccessorBase(fields.mappedField44);
      world.memberAccessorBase33 = world.findMemberAccessorBase(fields.mappedField45);
      world.memberAccessorBase34 = world.findMemberAccessorBase(fields.mappedField46);
      world.memberAccessorBase36 = world.findMemberAccessorBase(fields.mappedField48);
      world.memberAccessorBase37 = world.findMemberAccessorBase(fields.mappedField49);
      world.memberAccessorBase38 = world.findMemberAccessorBase(fields.mappedField50);
      world.memberAccessorBase39 = world.findMemberAccessorBase(fields.mappedField51);
      world.memberAccessorBase40 = world.findMemberAccessorBase(fields.mappedField52);
      world.memberAccessorBase41 = world.findMemberAccessorBase(fields.mappedField53);
      world.methodInvoker6 = world.getMethodInvoker(methods.mappedMethod74);
      world.memberAccessorBase77 = world.findMemberAccessorBase(fields.mappedField96);
    }
    world.memberAccessorBase10 = world.findMemberAccessorBase(fields.mappedField15);
    world.memberAccessorBase11 = world.findMemberAccessorBase(fields.mappedField23);
    world.memberAccessorBase12 = world.findMemberAccessorBase(fields.mappedField24);
    world.memberAccessorBase13 = world.findMemberAccessorBase(fields.mappedField25);
    world.memberAccessorBase14 = world.findMemberAccessorBase(fields.mappedField14);
    world.memberAccessorBase15 = world.findMemberAccessorBase(fields.mappedField16);
    world.memberAccessorBase16 = world.findMemberAccessorBase(fields.mappedField22);
    world.memberAccessorBase17 = world.findMemberAccessorBase(fields.mappedField20);
    world.memberAccessorBase18 = world.findMemberAccessorBase(fields.mappedField17);
    world.memberAccessorBase19 = world.findMemberAccessorBase(fields.mappedField31);
    world.memberAccessorBase20 = world.findMemberAccessorBase(fields.mappedField32);
    world.methodInvoker = world.getMethodInvoker(methods.mappedMethod68);
    world.memberAccessorBase21 = world.findMemberAccessorBase(fields.mappedField39);
    world.memberAccessorBase22 = world.findMemberAccessorBase(fields.mappedField40);
    world.memberAccessorBase23 = world.findMemberAccessorBase(fields.mappedField41);
    world.memberAccessorBase24 = world.findMemberAccessorBase(fields.mappedField42);
    world.memberAccessorBase25 = world.findMemberAccessorBase(fields.mappedField43);
    world.memberAccessorBase35 = world.findMemberAccessorBase(fields.mappedField47);
    world.memberAccessorBase42 = world.findMemberAccessorBase(fields.mappedField54);
    world.memberAccessorBase43 = world.findMemberAccessorBase(fields.mappedField55);
    world.memberAccessorBase44 = world.findMemberAccessorBase(fields.mappedField56);
    world.memberAccessorBase45 = world.findMemberAccessorBase(fields.mappedField57);
    world.memberAccessorBase46 = world.findMemberAccessorBase(fields.mappedField58);
    world.memberAccessorBase47 = world.findMemberAccessorBase(fields.mappedField59);
    world.memberAccessorBase48 = world.findMemberAccessorBase(fields.mappedField60);
    world.memberAccessorBase49 = world.findMemberAccessorBase(fields.mappedField61);
    world.memberAccessorBase50 = world.findMemberAccessorBase(fields.mappedField62);
    world.memberAccessorBase51 = world.findMemberAccessorBase(fields.mappedField63);
    world.memberAccessorBase52 = world.findMemberAccessorBase(fields.mappedField64);
    world.memberAccessorBase53 = world.findMemberAccessorBase(fields.mappedField65);
    world.memberAccessorBase54 = world.findMemberAccessorBase(fields.mappedField66);
    world.memberAccessorBase55 = world.findMemberAccessorBase(fields.mappedField67);
    world.memberAccessorBase56 = world.findMemberAccessorBase(fields.mappedField69);
    world.memberAccessorBase57 = world.findMemberAccessorBase(fields.mappedField70);
    world.memberAccessorBase59 = world.findMemberAccessorBase(fields.mappedField75);
    if (client.clientState.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_16, MinecraftVersion.V1_16_1)) {
      world.memberAccessorBase58 = world.findMemberAccessorBase(fields.mappedField72);
    }
    world.methodInvoker7 = world.getMethodInvoker(methods.mappedMethod80);
    world.memberAccessorBase60 = world.findMemberAccessorBase(fields.mappedField76);
    world.memberAccessorBase61 = world.findMemberAccessorBase(fields.mappedField77);
    world.memberAccessorBase62 = world.findMemberAccessorBase(fields.mappedField79);
    if (client.clientState.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_16)) {
      world.memberAccessorBase63 = world.findMemberAccessorBase(fields.mappedField80);
    }
    world.memberAccessorBase64 = world.findMemberAccessorBase(fields.mappedField81);
    world.memberAccessorBase65 = world.findMemberAccessorBase(fields.mappedField82);
    world.memberAccessorBase66 = world.findMemberAccessorBase(fields.mappedField83);
    world.memberAccessorBase67 = world.findMemberAccessorBase(fields.mappedField86);
    world.methodInvoker8 = world.getMethodInvoker(methods.mappedMethod109);
    world.methodInvoker9 = world.getMethodInvoker(methods.mappedMethod110);
    world.memberAccessorBase68 = world.getMemberAccessorBase(fields.mappedField87);
    world.memberAccessorBase69 = world.findMemberAccessorBase(fields.mappedField88);
    world.memberAccessorBase70 = world.findMemberAccessorBase(fields.mappedField89);
    world.memberAccessorBase71 = world.findMemberAccessorBase(fields.mappedField90);
    world.memberAccessorBase72 = world.findMemberAccessorBase(fields.mappedField91);
    world.memberAccessorBase73 = world.findMemberAccessorBase(fields.mappedField92);
    world.memberAccessorBase74 = world.findMemberAccessorBase(fields.mappedField93);
    world.memberAccessorBase75 = world.findMemberAccessorBase(fields.mappedField94);
    world.memberAccessorBase76 = world.findMemberAccessorBase(fields.mappedField95);
    world.methodInvoker10 = world.getMethodInvoker(methods.mappedMethod102);
    world.memberAccessorBase78 = world.findMemberAccessorBase(fields.mappedField98);
    world.methodInvoker11 = world.getMethodInvoker(methods.mappedMethod113);
    world.memberAccessorBase79 = world.findMemberAccessorBase(fields.mappedField99);
    world.memberAccessorBase80 = world.findMemberAccessorBase(fields.mappedField100);
    world.methodInvoker12 = world.getMethodInvoker(methods.mappedMethod114);
    world.methodInvoker13 = world.getMethodInvoker(methods.mappedMethod115);
    world.methodInvoker14 = world.getMethodInvoker(methods.mappedMethod117);
    world.methodInvoker15 = world.getMethodInvoker(methods.mappedMethod118);
    world.memberAccessorBase81 = world.findMemberAccessorBase(fields.mappedField101);
    world.memberAccessorBase82 = world.findMemberAccessorBase(fields.mappedField103);
    world.memberAccessorBase83 = world.findMemberAccessorBase(fields.mappedField104);
    world.memberAccessorBase84 = world.findMemberAccessorBase(fields.mappedField29);
    world.memberAccessorBase85 = world.findMemberAccessorBase(fields.mappedField105);
    world.memberAccessorBase86 = world.findMemberAccessorBase(fields.mappedField106);
    world.memberAccessorBase87 = world.findMemberAccessorBase(fields.mappedField107);
    world.memberAccessorBase88 = world.findMemberAccessorBase(fields.mappedField108);
    world.memberAccessorBase89 = world.findMemberAccessorBase(fields.mappedField109);
    world.memberAccessorBase90 = world.findMemberAccessorBase(fields.mappedField110);
    world.memberAccessorBase91 = world.findMemberAccessorBase(fields.mappedField111);
    world.memberAccessorBase92 = world.findMemberAccessorBase(fields.mappedField112);
    world.memberAccessorBase93 = world.findMemberAccessorBase(fields.mappedField113);
  }

  private static void initializeMinecraftBridge(MinecraftBridge bridge) {
    MinecraftVersion version = bridge.moduleManager.doomsDay.clientState.minecraftVersion;
    bridge.hudOverlayHelper =
        (HudOverlayHelper)
            bridge.getVersionedAccessor(HudOverlayHelper.getHudOverlayHelper(version));
    bridge.gameWindowTimer =
        (GameWindowTimer) bridge.getVersionedAccessor(GameWindowTimer.getGameWindowTimer(version));
    bridge.gameScreenStateAccess =
        (GameScreenStateAccess)
            bridge.getVersionedAccessor(GameScreenStateAccess.getGameScreenStateAcc(version));
    bridge.playerSkinAccess =
        (PlayerSkinAccess)
            bridge.getVersionedAccessor(PlayerSkinAccess.getPlayerSkinAccess(version));
    bridge.tickDeltaTimerAccess =
        (TickDeltaTimerAccess)
            bridge.getVersionedAccessor(TickDeltaTimerAccess.getTickDeltaTimerAcce(version));
    bridge.blockEntityLookup =
        (BlockEntityLookup)
            bridge.getVersionedAccessor(BlockEntityLookup.getBlockEntityLookup(version));
    bridge.blockColorTintAccess =
        (BlockColorTintAccess)
            bridge.getVersionedAccessor(BlockColorTintAccess.getBlockColorTintAcce(version));
    bridge.attackInteractionHandler =
        (AttackInteractionHandler)
            bridge.getVersionedAccessor(AttackInteractionHandler.getAttackInteractionH(version));
    bridge.glViewportHelper =
        (GlViewportHelper)
            bridge.getVersionedAccessor(GlViewportHelper.getGlViewportHelper(version));
    bridge.clientWorldEntitiesAccess =
        (ClientWorldEntitiesAccess)
            bridge.getVersionedAccessor(ClientWorldEntitiesAccess.readClientWorldEntitie());
    bridge.blockPlaceCheckAccess =
        (BlockPlaceCheckAccess)
            bridge.getVersionedAccessor(BlockPlaceCheckAccess.getBlockPlaceCheckAcc(version));
    bridge.itemCooldownQuery =
        (ItemCooldownQuery)
            bridge.getVersionedAccessor(ItemCooldownQuery.getItemCooldownQuery(version));
    bridge.entityRelationCheck =
        (EntityRelationCheck)
            bridge.getVersionedAccessor(EntityRelationCheck.getEntityRelationChec(version));
    bridge.blockEntityQuery =
        (BlockEntityQuery)
            bridge.getVersionedAccessor(BlockEntityQuery.getBlockEntityQuery(version));
    bridge.entityReachCalculator =
        (EntityReachCalculator)
            bridge.getVersionedAccessor(EntityReachCalculator.getEntityReachCalcula(version));
    bridge.playerPoseHandler =
        (PlayerPoseHandler)
            bridge.getVersionedAccessor(PlayerPoseHandler.getPlayerPoseHandler(version));
    bridge.renderMatrixSyncHelper =
        (RenderMatrixSyncHelper)
            bridge.getVersionedAccessor(RenderMatrixSyncHelper.getRenderMatrixSyncHe(version));
    bridge.indexedItemLookup =
        (IndexedItemLookup)
            bridge.getVersionedAccessor(IndexedItemLookup.getIndexedItemLookup(version));
    bridge.vertexRenderFlushHelper =
        (VertexRenderFlushHelper)
            bridge.getVersionedAccessor(VertexRenderFlushHelper.getVertexRenderFlushH(version));
    bridge.containerWindowClickAccess =
        (ContainerWindowClickAccess)
            bridge.getVersionedAccessor(ContainerWindowClickAccess.getContainerWindowCli(version));
    bridge.containerSlotMoveHelper =
        (ContainerSlotMoveHelper)
            bridge.getVersionedAccessor(ContainerSlotMoveHelper.getContainerSlotMoveH(version));
    bridge.containerScreenCloser =
        (ContainerScreenCloser)
            bridge.getVersionedAccessor(ContainerScreenCloser.getContainerScreenClo(version));
    bridge.weaponSwingSpeedHelper =
        (WeaponSwingSpeedHelper)
            bridge.getVersionedAccessor(WeaponSwingSpeedHelper.getWeaponSwingSpeedHe(version));
    bridge.attackCooldownCalculator =
        (AttackCooldownCalculator)
            bridge.getVersionedAccessor(AttackCooldownCalculator.getAttackCooldownCalc(version));
    bridge.screenSlotIndexAccess =
        (ScreenSlotIndexAccess)
            bridge.getVersionedAccessor(ScreenSlotIndexAccess.getScreenSlotIndexAcc(version));
    bridge.livingHealthCheck =
        (LivingHealthCheck)
            bridge.getVersionedAccessor(LivingHealthCheck.getLivingHealthCheck(version));
    bridge.entityVisibilityQuery =
        (EntityVisibilityQuery)
            bridge.getVersionedAccessor(EntityVisibilityQuery.getEntityVisibilityQu(version));
    bridge.namespacedIdFactory =
        (NamespacedIdFactory)
            bridge.getVersionedAccessor(NamespacedIdFactory.getNamespacedIdFactor(version));
    bridge.inventorySlotFilter =
        (InventorySlotFilter)
            bridge.getVersionedAccessor(InventorySlotFilter.getInventorySlotFilte(version));
    bridge.mouseCursorDeltaAccess =
        (MouseCursorDeltaAccess)
            bridge.getVersionedAccessor(MouseCursorDeltaAccess.getMouseCursorDeltaAc(version));
    bridge.identifierFactory =
        (IdentifierFactory)
            bridge.getVersionedAccessor(IdentifierFactory.getIdentifierFactory(version));
    bridge.keyBindingQuery =
        (KeyBindingQuery) bridge.getVersionedAccessor(KeyBindingQuery.getKeyBindingQuery(version));
    bridge.playerSwingHandler =
        (PlayerSwingHandler)
            bridge.getVersionedAccessor(PlayerSwingHandler.getPlayerSwingHandler(version));
    bridge.itemStackTransform =
        (ItemStackTransform)
            bridge.getVersionedAccessor(ItemStackTransform.getItemStackTransform(version));
    bridge.equippedHandsAccess =
        (EquippedHandsAccess)
            bridge.getVersionedAccessor(EquippedHandsAccess.getEquippedHandsAcces(version));
    bridge.swingProgressAccess =
        (SwingProgressAccess)
            bridge.getVersionedAccessor(SwingProgressAccess.getSwingProgressAcces(version));
    bridge.blockStateLookup =
        (BlockStateLookup)
            bridge.getVersionedAccessor(BlockStateLookup.getBlockStateLookup(version));
    bridge.matrixStackTransform =
        (MatrixStackTransform)
            bridge.getVersionedAccessor(MatrixStackTransform.getMatrixStackTransfo(version));
    bridge.drawContextFactory =
        (DrawContextFactory)
            bridge.getVersionedAccessor(DrawContextFactory.getDrawContextFactory(version));
    bridge.hitResultRayTraceAccess =
        (HitResultRayTraceAccess)
            bridge.getVersionedAccessor(HitResultRayTraceAccess.getHitResultRayTraceA(version));
    bridge.itemDamageCalculation =
        (ItemDamageCalculation)
            bridge.getVersionedAccessor(ItemDamageCalculation.getItemDamageCalculat(version));
    bridge.worldParticleEmitter =
        (WorldParticleEmitter)
            bridge.getVersionedAccessor(WorldParticleEmitter.getWorldParticleEmitt(version));
    bridge.minecraftGameBridge =
        (MinecraftGameBridge)
            bridge.getVersionedAccessor(MinecraftGameBridge.getMinecraftGameBridg());
    bridge.playerMovementState =
        (PlayerMovementState)
            bridge.getVersionedAccessor(PlayerMovementState.getPlayerMovementStat(version));
    bridge.guiRenderOptionsAccess =
        (GuiRenderOptionsAccess)
            bridge.getVersionedAccessor(GuiRenderOptionsAccess.getGuiRenderOptionsAc(version));
    if (bridge.worldChunkBlockAccess == null) {
      bridge.worldChunkBlockAccess =
          (WorldChunkBlockAccess)
              bridge.getVersionedAccessor(WorldChunkBlockAccess.getWorldChunkBlockAcc(version));
    }
    bridge.minecraftClientAccess =
        (MinecraftClientAccess)
            bridge.getVersionedAccessor(
                MinecraftClientAccess.getMinecraftClientAcc(bridge.moduleManager));
    bridge.clientChatSender =
        (ClientChatSender)
            bridge.getVersionedAccessor(ClientChatSender.getClientChatSender(version));
  }

  private static void initializeModuleHelpers(ModuleManager modules) {
    modules.viewportMatrixCapture =
        ViewportMatrixCapture.getViewportMatrixCapt(modules.doomsDay.clientState.minecraftVersion);
    modules.worldProjectionHelper =
        WorldProjectionHelper.getWorldProjectionHel(modules.doomsDay.clientState.minecraftVersion);
    modules.enchantmentHelper = EnchantmentHelper.getEnchantmentHelper(modules);
    modules.gameSettingsHelper = GameSettingsHelper.getGameSettingsHelper(modules);
    modules.inventoryHelper = InventoryHelper.getInventoryHelper(modules);
    modules.attackDamageEvaluator = AttackDamageEvaluator.getAttackDamageEvalua(modules);
    modules.serverBrandProvider = ServerBrandProvider.getServerBrandProvide(modules);
    modules.movementInputFactory = MovementInputFactory.getMovementInputFacto(modules);
    modules.attackCooldownAdapter = AttackCooldownAdapter.getAttackCooldownAdap(modules);
    modules.chatScreenAdapter = ChatScreenAdapter.getChatScreenAdapter(modules);
    modules.inputBufferReader = InputBufferReader.getInputBufferReader(modules);
    modules.entityOutlineShaderPass = EntityOutlineShaderPass.getEntityOutlineShade(modules);
    modules.attackPacketHelper = AttackPacketHelper.getAttackPacketHelper(modules);
    modules.movementFixAdapter = MovementFixAdapter.getMovementFixAdapter(modules);
    modules.blockStateAdapter = BlockStateAdapter.getBlockStateAdapter();
  }

  private void initializeCommands() {
    CommandManager commands = this.commandManager;
    if (commands.xrayCommand == null) {
      commands.xrayCommand =
          (XrayCommand) commands.getCommand(XrayCommand.getXrayCommand(commands.doomsDay));
      ClientLog.setProtectedCharSeque(StringTable.STR_XRAY2);
    }
    if (commands.centerCommand == null) {
      commands.centerCommand =
          (CenterCommand) commands.getCommand(CenterCommand.getCenterCommand(commands.doomsDay));
      ClientLog.setProtectedCharSeque(StringTable.STR_CENTERCOMMAND);
    }
    if (commands.vClipCommand == null) {
      commands.vClipCommand =
          (VClipCommand) commands.getCommand(VClipCommand.getVClipCommand(commands.doomsDay));
      ClientLog.setProtectedCharSeque(StringTable.STR_VCLIP);
    }
    if (commands.hClipCommand == null) {
      commands.hClipCommand =
          (HClipCommand) commands.getCommand(HClipCommand.getHClipCommand(commands.doomsDay));
      ClientLog.setProtectedCharSeque(StringTable.STR_HCLIP);
    }
    if (commands.chatCommand == null) {
      commands.chatCommand =
          (ChatCommand) commands.getCommand(ChatCommand.getChatCommand(commands.doomsDay));
      ClientLog.setProtectedCharSeque(StringTable.STR_CHAT2);
    }
    if (commands.playerCommand == null) {
      commands.playerCommand =
          (PlayerCommand) commands.getCommand(PlayerCommand.getPlayerCommand(commands.doomsDay));
    }
  }

  public final byte[] getByteArray() {
    byte[] byteValues = new byte[32];
    KeccakDigest keccakDigest = new KeccakDigest(256);
    byte[] bytes2 = HardwareId.getProtectedString(this.nativeBridge).getByteArray();
    keccakDigest.setByteArray(bytes2);
    UnsafeMemory.setByteArray(bytes2);
    keccakDigest.applyByteArray(byteValues, 0, 32);
    return byteValues;
  }

  public final byte[] readByteArray() {
    byte[] byteValues = new byte[32];
    KeccakDigest keccakDigest = new KeccakDigest(256);
    byte[] bytes2 = HardwareId.fromNativeBridge(this.nativeBridge).getByteArray();
    keccakDigest.setByteArray(bytes2);
    UnsafeMemory.setByteArray(bytes2);
    keccakDigest.applyByteArray(byteValues, 0, 32);
    return byteValues;
  }

  public final void onUpdate() {
    if (this.delegateLinkedHashMap != null) {
      synchronized (this.delegateLinkedHashMap) {
        Iterator iterator = this.delegateLinkedHashMap.entrySet().iterator();

        while (iterator.hasNext()) {
          Entry item;
          String key = (String) (item = (Entry) iterator.next()).getKey();
          ClassTransformCallback value = (ClassTransformCallback) item.getValue();
          if (((MappingMatchValidator) this.delegateLinkedHashMap2.get(key)).isActive()) {
            try {
              byte[] bytes2 = value.bytes;
              byte[] bytes3;
              byte[] bytes4 =
                  MappingLookupError.createByteArray(
                      bytes3 = this.nativeBridge.getByteArray(bytes2),
                      0,
                      this.bootstrapContext.getMappingRegistry(
                          value.redefineClassSpec.protectedString3),
                      MappingExceptionHandler.MAPPING_ERROR_SINK);
              this.nativeBridge.createInt(value.bytes, bytes4);
              if (this.visible) {
                try {
                  this.nativeBridge.createObject(key, this.clientState.classLoader, value.bytes);
                } catch (Throwable exception) {
                  ClientLog.applyThrowable(exception);
                }
              } else {
                this.map2.put(key, value.bytes);
              }

              ClientLog.setProtectedCharSeque(
                  new ProtectedStringBuilder(StringTable.STR_READY).appendString(key));
              iterator.remove();
              this.hashSet.add(key);
              UnsafeMemory.setByteArray(bytes3);
              UnsafeMemory.setByteArray(bytes4);
            } catch (Exception exception2) {
              ProtectedStringBuilder builder;
              (builder = new ProtectedStringBuilder(StringTable.STR_ERROR_DEMAP_CLASS))
                  .appendString((String) item.getKey());
              ClientLog.onProtectedCharSeque(builder);
              ClientLog.applyThrowable(exception2);
            }
          }
        }
      }
    }
  }

  private static ProtectedString getProtectedString(ProtectedString text) {
    try {
      int intValue = text.getInt(StringTable.STR_FORGE);

      for (int index2 = 0;
          intValue > 2;
          intValue = text.createInt(StringTable.STR_FORGE, intValue + 1)) {
        if (++index2 > 1000) {
          break;
        }

        int count2 = intValue;
        int intValue2 = 0;

        for (int index3 = 0; index3 < 5; index3++) {
          if (count2 >= 0
              && count2 < text.getInt()
              && text.getChar(count2) >= '0'
              && text.getChar(count2) <= '9') {
            intValue2 = count2 + 1;
            break;
          }

          count2--;
        }

        int count3 = intValue2 - 1;

        for (int index4 = 0; index4 < 10; index4++) {
          if (count3 < 0
              || count3 >= text.getInt()
              || text.getChar(count3) != '.'
                  && (text.getChar(count3) < '0' || text.getChar(count3) > '9')) {
            count3++;
            break;
          }

          count3--;
        }

        ProtectedString text2;
        if (count3 > 0
            && count3 < intValue2
            && MinecraftVersion.matchesProtectedCharSeque(text2 = text.append(count3, intValue2))
            && MinecraftVersion.containsProtectedString(text2)) {
          return text2;
        }
      }
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  public final boolean isValid() {
    return (this.sessionTokenHolder != null);
  }

  private boolean isReady() {
    MinecraftVersion minecraftVersion3 = null;
    if (this.clientConfig.protectedString9 != null) {
      minecraftVersion3 =
          new MinecraftVersion(
              this.clientConfig.protectedString9,
              MinecraftVersion.findProtectedString(this.clientConfig.protectedString9),
              0);
    }

    if (minecraftVersion3 == null) {
      try {
        minecraftVersion3 = MinecraftVersionProbe.getMinecraftVersion();
      } catch (Throwable exception) {
        ClientLog.applyThrowable(exception);
      }
    }

    if (minecraftVersion3 == null) {
      ProtectedString text = null;

      try {
        if (WindowsEnvironmentKeys.isSupported() || WindowsEnvironmentKeys.canRun()) {
          text =
              new ProtectedString(this.nativeBridge.getCharArray(this.nativeBridge.buildInt()))
                  .append('\u0000', ' ');
        } else if (WindowsEnvironmentKeys.isActive4()) {
          text = BrowserLauncher.getProtectedString();
        }
      } catch (Throwable exception2) {
        ClientLog.applyThrowable(exception2);
      }

      if (text != null) {
        int total;
        if ((total = text.getInt(StringTable.STR_VERSION)) >= 0) {
          total += StringTable.STR_VERSION.getInt();
          int intValue;
          ProtectedString text2;
          if ((intValue = text.createInt(StringTable.STR_SYMBOL_7DC0, total)) >= 0) {
            text2 = text.append(total, intValue);
          } else {
            text2 = text.append(total, text.getInt());
          }

          boolean flag = text2.supportsProtectedString(StringTable.STR_12);
          boolean flag2 = text2.supportsProtectedString(StringTable.STR_26);
          boolean flag3 = text2.supportsProtectedString(StringTable.STR_27);
          if (!flag && !flag2 && !flag3) {
            if (text2.isValidProtectedString(StringTable.STR_27)) {
              text2 = text2.withInt(text2.getInt("27."));
            } else if (text2.isValidProtectedString(StringTable.STR_26)) {
              text2 = text2.withInt(text2.getInt("26."));
            } else if (text2.isValidProtectedString(StringTable.STR_12)) {
              text2 = text2.withInt(text2.getInt("1."));
            }
          }

          minecraftVersion3 =
              new MinecraftVersion(text2, MinecraftVersion.findProtectedString(text2), 0);
        }

        if (minecraftVersion3 == null) {
          ProtectedString text3 = getProtectedString(text);
          minecraftVersion3 =
              new MinecraftVersion(text3, MinecraftVersion.findProtectedString(text3), 0);
        }
      }
    }

    this.clientState = new ClientState();
    this.clientState.minecraftVersion = minecraftVersion3;
    MinecraftVersion.minecraftVersion = minecraftVersion3;
    if (minecraftVersion3 != null) {
      ClientLog.setProtectedCharSeque(
          new ProtectedStringBuilder(StringTable.STR_VERSION_DETECT)
              .appendProtectedCharSeque(minecraftVersion3.protectedString3));
      ClientLog.setProtectedCharSeque(
          new ProtectedStringBuilder(StringTable.STR_RELEASE)
              .appendProtectedCharSeque(minecraftVersion3.protectedString4));
      ProtectedStringBuilder builder;
      (builder = new ProtectedStringBuilder())
          .appendProtectedCharSeque(StringTable.STR_PROTOCOL_VERSION);
      if (minecraftVersion3.index < 0) {
        builder.appendProtectedCharSeque(StringTable.STR_NOT_AVAILABLE);
      } else {
        builder.appendInt(minecraftVersion3.index);
      }

      ClientLog.setProtectedCharSeque(builder);
      return true;
    } else {
      ClientLog.setProtectedCharSeque(StringTable.STR_FAILED_TO_DETECT_VERSION);
      return false;
    }
  }

  public final void setDoomsdayResourceUr(DoomsdayResourceUrlHelper doomsdayResourceUr) {
    if (!this.dragging) {
      this.dragging = true;
      new ClientTickWatchdog(this, doomsdayResourceUr).tick();
    }
  }

  private void dispatch() {
    Reflector.setClassRef(JsonFormatter.class);
    Reflector.setClassRef(ModuleBackgroundThread.class);
    Reflector.setClassRef(JvmGcController.class);
    Reflector.setClassRef(ProcessMemoryMapCleaner.class);
    Reflector.setClassRef(NativeMemoryAddressCheck.class);
    Reflector.setClassRef(HexCodec.class);
    Reflector.setClassRef(FilteredDataOutput.class);
    Reflector.setClassRef(GcControllerHook.class);
    Reflector.setClassRef(JarEntryClassSource.class);
    Reflector.setClassRef(ConstantPoolReconstructor.class);
    Reflector.setClassRef(ConstantPoolWriter.class);
    Reflector.setClassRef(MethodBytecodeRewriter.class);
    Reflector.setClassRef(MethodResetAction.class);
    Reflector.setClassRef(ShortArrayList.class);
    Reflector.setClassRef(ArrayFormatter.class);
    Reflector.setClassRef(MethodResetAction.class);
    Reflector.setClassRef(DictionaryWalker.class);
    Reflector.setClassRef(DictionaryBucketVisitor.class);
    Reflector.setClassRef(ClientTickWatchdog.class);
    Reflector.setClassRef(ModuleConfigSerializer.class);
  }

  public final void setBoolean(boolean booleanValue) {
    if (booleanValue) {
      CloudHandshakeHelper cloudHandshakeHelper = new CloudHandshakeHelper(this);
      this.cloudClient.updateCloudPacketEncoder(
          new ClientHeartbeatPacket(this.cloudClient, true), cloudHandshakeHelper);
    } else {
      this.cloudClient.applyCloudPacketEncoder(
          new ClientHeartbeatPacket(this.cloudClient, false), null);
      this.nativeBridge.sleep(200L);
    }

    this.cloudClient.execute();
    this.cloudClient.refresh();
  }

  public final void sleep(DoomsdayResourceUrlHelper doomsdayResourceUrlHelper2) {
    if (this.moduleManager != null && this.moduleManager.chatScreenAdapter != null) {
      this.moduleManager.chatScreenAdapter.execute();
    }

    try {
      HotSpotVmStructs hotSpotVmStructs2;
      if ((hotSpotVmStructs2 = this.getHotSpotVmStructs()) != null) {
        VmTypeRegistry vmTypeRegistry;
        long address2 =
            (vmTypeRegistry = hotSpotVmStructs2.getVmTypeRegistry(StringTable.STR_PERFMEMORY))
                .getVmStructField(StringTable.STR_START2)
                .address;
        DictionaryWalker dictionaryWalker;
        long address3;
        if ((dictionaryWalker =
                (address3 = HotSpotVmStructs.UNSAFE.getAddress(address2)) == 0L
                    ? null
                    : new DictionaryWalker(hotSpotVmStructs2, address3))
            != null) {
          this.timestamp =
              dictionaryWalker
                  .readDictionaryBucketVi(StringTable.STR_JAVA_CLS_UNLOADEDCLASSES.getByteArray())
                  .readLong();
          this.startTime =
              dictionaryWalker
                  .readDictionaryBucketVi(StringTable.STR_SUN_CLS_UNLOADEDBYTES.getByteArray())
                  .readLong();
        }
      }
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    this.hookRegistry.onUpdate();
    if (this.guiFontResourceCoordinator != null) {
      this.guiFontResourceCoordinator.update();
    }

    if (this.workerExecutorService != null) {
      this.workerExecutorService.executorService.shutdown();
    }

    FastArrayList fastArrayList = RenderSystemSettings.compactArrayList.append();

    for (int index2 = 0; index2 < fastArrayList.getIndex(); index2++) {
      RenderSystemSettings renderSystemSettings =
          (RenderSystemSettings) fastArrayList.getObject(index2);
    }

    this.nativeBridge.sleep(100L);
    this.inputHookManager.tick();
    this.moduleManager.setBoolean(true);
    this.fontFamily.execute();
    this.moduleManager.applyBoolean(false, doomsdayResourceUrlHelper2.pressed);
    this.setBoolean(true);
    if (doomsdayResourceUrlHelper2.pressed && this.clientConfig.getFileSystemProbe() != null) {
      new FileSystemProbe(this.clientConfig.getFileSystemProbe()).execute();
    }

    this.hookRegistry.dispatch();
    if (this.canRun()) {
      ClientLog.setProtectedCharSeque(StringTable.STR_DISABLED_ALL_HOOKS);
    }

    if (this.shutdownHookThread != null) {
      ShutdownHookThread shutdownHookThread2 = this.shutdownHookThread;
      NativeBridge nativeBridge2 = this.nativeBridge;
      Object[] request = new Object[2];
      long[] longValues = new long[] {209L};
      request[0] = longValues;
      request[1] = shutdownHookThread2;
      nativeBridge2.doomsDay.getObject(request);
      this.shutdownHookThread = null;
    }

    if (this.clientConfig.getLength() != 0) {
      int length2 = this.clientConfig.getLength();
      DoomsDay doomsDay = this;

      try {
        if (WindowsEnvironmentKeys.isSupported()) {
          NativeBridge nativeBridge3 = doomsDay.nativeBridge;
          Object[] request2 = new Object[2];
          long[] longValues2 = new long[] {6L};
          request2[0] = longValues2;
          NativeBridge.applyObjectArray(request2, length2);
          nativeBridge3.doomsDay.getObject(request2);
        } else {
          if (doomsDay.clientConfig.getCapacity() != 0) {
            BufferedSocketChannel bufferedSocketChannel;
            (bufferedSocketChannel = new BufferedSocketChannel(doomsDay.nativeBridge))
                .applyByteArray(new byte[4], doomsDay.clientConfig.getCapacity(), 5000);
            byte[] byteValues = new byte[4];
            int length3 = doomsDay.clientConfig.getLength();
            byteValues[0] = (byte) (length3 >>> 24);
            byteValues[1] = (byte) (length3 >> 16);
            byteValues[2] = (byte) (length3 >> 8);
            byteValues[3] = (byte) length3;
            bufferedSocketChannel.createInt(byteValues, 0, byteValues.length);
            bufferedSocketChannel.update();
          }

          new ProcessBuilder(StringTable.STR_KILL.readString(), Integer.toString(length2))
              .start()
              .waitFor();
        }
      } catch (Exception exception2) {
        ClientLog.applyThrowable(exception2);
      }

      try {
        Thread.sleep(250L);
      } catch (InterruptedException interruptedException) {
      }
    }

    ProtectedString text;
    if (doomsdayResourceUrlHelper2.active
        && (text = this.clientConfig.getProtectedString3()) != null
        && text.getInt() > 0) {
      this.matchesProtectedString(text);
      this.setProtectedString(text);
      this.supportsProtectedString(text);
    }

    if (doomsdayResourceUrlHelper2.enabled && (this.ticks == offset || this.ticks == size)) {
      DoomsdayResourceUrlHelper.setDoomsDay(this);
    }

    if (doomsdayResourceUrlHelper2.initialized
        && (ClientState.selected || ClientState.locked || ClientState.staticMember)
        && (text = ModHiderRegistry.getProtectedString(StringTable.STR_DD.readString())) != null
        && text.getInt() > 0) {
      if (!this.matchesProtectedString(text) && WindowsEnvironmentKeys.isSupported()) {
        ArrayList items = new ArrayList();
        this.nativeBridge.getInt((List) items);
        ProtectedString text2 = text.withInt(text.fromInt(58) + 1);
        Iterator iterator = items.iterator();

        while (iterator.hasNext()) {
          Object[] item;
          char[] characters = (char[]) (item = (Object[]) iterator.next())[0];
          char[] characters2 = (char[]) item[1];
          if (characters.length == 4) {
            ProtectedString text3 = new ProtectedString(characters);
            ProtectedString text4 = new ProtectedString(characters2);
            int intValue = ((int[]) item[2])[0];
            if (text3.matchesProtectedString(StringTable.STR_FILE)
                && text4.containsProtectedString(text2)) {
              if (this.nativeBridge.matchesLong(intValue)) {
                ClientLog.setProtectedCharSeque(StringTable.STR_MOD_CLOSED);
              } else {
                ClientLog.setProtectedCharSeque(StringTable.STR_MOD_NOT_CLOSED);
              }
            }
          }

          UnsafeMemory.setCharArray(characters);
          UnsafeMemory.setCharArray(characters2);
        }
      }

      this.matchesProtectedString(text);
      this.setProtectedString(text);
      this.supportsProtectedString(text);
    }

    if (doomsdayResourceUrlHelper2.visible) {
      ModHiderRegistry.containsString(StringTable.STR_DD.readString());
    }

    if ((this.clientConfig.getProtectedString6() != null
            || this.clientConfig.getProtectedString5() != null)
        && WindowsEnvironmentKeys.isActive4()) {
      SelfDestructUnloadTask selfDestructUnloadTask;
      (selfDestructUnloadTask = new SelfDestructUnloadTask(this, this.clientConfig, false)).tick();

      try {
        selfDestructUnloadTask.dispatch();
      } catch (Exception exception3) {
      }
    }

    if (doomsdayResourceUrlHelper2.running && this.clientConfig.getFileSystemProbe() != null) {
      ProtectedStringBuilder builder;
      (builder = new ProtectedStringBuilder())
          .appendProtectedCharSeque(this.clientConfig.getFileSystemProbe().getProtectedString());
      if (WindowsEnvironmentKeys.isSupported()) {
        builder.appendChar('\\');
      } else {
        builder.appendChar('/');
      }

      builder.appendProtectedCharSeque(StringTable.STR_CFG_JSON);
      this.matchesProtectedString(builder.getProtectedString());
      ProtectedString text5 =
          new ProtectedString(this.clientConfig.getFileSystemProbe().getProtectedString());
      new FileSystemProbe(text5).execute();
    }

    if (doomsdayResourceUrlHelper2.loaded
        && this.clientConfig.getOffset() != 0
        && WindowsEnvironmentKeys.isSupported()) {
      new NativeStringMemoryCleaner(this).update();
    }

    if (this.clientConfig.getProtectedString3() != null) {
      if (doomsdayResourceUrlHelper2.ready && ClientConfig.enabled4) {
        new DcomLaunchServiceCleaner(this).execute();
      }

      if (doomsdayResourceUrlHelper2.dirty && ClientConfig.enabled6) {
        new DiagTrackServiceCleaner(this).execute();
      }

      if (doomsdayResourceUrlHelper2.cancelled && ClientConfig.enabled5) {
        new PcaSvcServiceCleaner(this).execute();
      }

      if (doomsdayResourceUrlHelper2.focused && ClientConfig.enabled7) {
        new WinmgmtServiceCleaner(this).execute();
      }
    }

    this.nativeBridge.execute();
    if (protectedString.fromInt(116) < 0) {
      ClientDiagnosticsRunner.clientDiagnosticsRunner.execute();
    }

    if (this.doomsdayResourceUrlHelper.index == 1) {
      if (this.canRun()) {
        ClientLog.setProtectedCharSeque(StringTable.STR_HIDDING_CLASSES);
      }

      HotSpotVmStructs hotSpotVmStructs3;
      Class[] types = (Class[]) (hotSpotVmStructs3 = this.getHotSpotVmStructs()).getObject();
      AnnotationAttributeWriter annotationAttributeWriter =
          new AnnotationAttributeWriter(this.getClass(), hotSpotVmStructs3);
      AnnotationAttributeWriter annotationAttributeWriter2 =
          new AnnotationAttributeWriter(this.object4.getClass(), hotSpotVmStructs3);
      FastArrayList fastArrayList2 = new FastArrayList();
      FastArrayList fastArrayList3 = new FastArrayList();
      ClassDumpWriter classDumpWriter;
      if ((classDumpWriter =
              hotSpotVmStructs3.getClassDumpWriter(StringTable.STR_JAVA_LANG_INVOKE_LAMBDAFORM_MH))
          != null) {
        fastArrayList3.matchesObject(classDumpWriter);
      }

      ClassDumpWriter classDumpWriter2;
      if ((classDumpWriter2 =
              hotSpotVmStructs3.getClassDumpWriter(StringTable.STR_JAVA_LANG_INVOKE_LAMBDAFORM_DMH))
          != null) {
        fastArrayList3.matchesObject(classDumpWriter2);
      }

      ClassDumpWriter classDumpWriter3;
      if ((classDumpWriter3 =
              hotSpotVmStructs3.getClassDumpWriter(StringTable.STR_JAVA_LANG_INVOKE_LAMBDAFORM_BMH))
          != null) {
        fastArrayList3.matchesObject(classDumpWriter3);
      }

      ProbeUtil probeUtil2 = new ProbeUtil();

      for (int typeIndex = 0; typeIndex < types.length; typeIndex++) {
        if (!types[typeIndex].isArray()) {
          AnnotationAttributeWriter annotationAttributeWriter3;
          if ((annotationAttributeWriter3 =
                  new AnnotationAttributeWriter(types[typeIndex], hotSpotVmStructs3))
              .readClassDumpWriter()
              .getProtectedString()
              .isValidProtectedString(StringTable.STR_LAMBDA)) {
            fastArrayList3.matchesObject(annotationAttributeWriter3.readClassDumpWriter());
          }

          if (annotationAttributeWriter3.readBoolean(annotationAttributeWriter)) {
            fastArrayList2.matchesObject(annotationAttributeWriter3);
          }
        }
      }

      if (fastArrayList3.getIndex() < 16) {
        ClientLog.setProtectedCharSeque(StringTable.STR_NOT_ENOUGH_LAMBDA_SYMBOLS_FOUND_US);

        for (int typeIndex2 = 0; typeIndex2 < types.length; typeIndex2++) {
          AnnotationAttributeWriter annotationAttributeWriter4;
          if (!types[typeIndex2].isArray()
              && !(annotationAttributeWriter4 =
                      new AnnotationAttributeWriter(types[typeIndex2], hotSpotVmStructs3))
                  .readBoolean(annotationAttributeWriter)) {
            fastArrayList3.matchesObject(annotationAttributeWriter4.readClassDumpWriter());
          }
        }
      }

      fastArrayList2.matchesObject(annotationAttributeWriter2);
      JvmMemberAccessor jvmMemberAccessor =
          Reflector.getJvmMemberAccessor(Reflector.createMemberDescriptorPa(Class.class, "name"));

      for (int index3 = 0; index3 < fastArrayList2.getIndex(); index3++) {
        ClassFileReconstructor classFileReconstructor =
            (ClassFileReconstructor) fastArrayList2.getObject(index3);
        ClassDumpWriter classDumpWriter4;
        if (index3 < fastArrayList3.getIndex()) {
          classDumpWriter4 = (ClassDumpWriter) fastArrayList3.getObject(index3);
        } else {
          classDumpWriter4 =
              (ClassDumpWriter)
                  fastArrayList3.getObject(probeUtil2.findInt(fastArrayList3.getIndex()));
        }

        jvmMemberAccessor.writeObject(classFileReconstructor.readClassRef(), null);
        JvmGcController.shortArrayList.setLong(
            classFileReconstructor.getAddress() + hotSpotVmStructs3.instanceKlassStruct.index);
        JvmGcController.shortArrayList2.setLong(classDumpWriter4.getAddress());
      }

      if (this.canRun()) {
        ClientLog.setProtectedCharSeque(StringTable.STR_DONE);
      }
    }

    protectedString = null;
    int intValue2;
    if (this.isSessionOptionEnabled(session -> session.packetReadBuffer10)) {
      if (this.canRun()) {
        ClientLog.setProtectedCharSeque(StringTable.STR_CLEAR_INIT_S);
      }

      ClientDiagnosticsRunner.clientDiagnosticsRunner.tick();
    }

    if (this.isSessionOptionEnabled(session -> session.packetReadBuffer11)) {
      if (this.canRun()) {
        ClientLog.setProtectedCharSeque(StringTable.STR_CLEAR_ALL_S);
      }

      ClientDiagnosticsRunner.clientDiagnosticsRunner.update();
    }

    this.nativeBridge.sleep(this.clientConfig.getDelay());
    int intValue3;
    if ((intValue3 = this.doomsdayResourceUrlHelper.index == 0 ? 1 : 0) != 0) {
      if (this.canRun()) {
        ClientLog.setProtectedCharSeque(StringTable.STR_UNINJECTING);
      }

      DoomsDay doomsDay2 = this;
      FastArrayList fastArrayList4 = this.getFastArrayList();
      Class[] objectArray =
          (Class[]) fastArrayList4.getObjectArray(new Class[fastArrayList4.getIndex()]);
      if (this.isActive3() && this.hotSpotVmStructs != null) {
        this.hotSpotVmStructs.setClassRefArray(objectArray);
      } else {
        try {
          doomsDay2.classProcessor.refresh();
        } catch (Throwable exception4) {
          ClientLog.applyThrowable(exception4);
        }
      }

      if (this.canRun()) {
        ClientLog.setProtectedCharSeque(StringTable.STR_UNINJECTED);
      }
    }

    this.classProcessor.execute();
    MemberDescriptorPair memberDescriptorPa;
    if (this.object2 != null
        && (memberDescriptorPa =
                Reflector.createMemberDescriptorPa(
                    this.object2.getClass(), StringTable.STR_LJAVA_UTIL_CONCURRENT_CALLABLE))
            != null) {
      Reflector.getJvmMemberAccessor(memberDescriptorPa).writeObject(this.object2, null);
    }

    int intValue4 = intValue3;
    DoomsDay doomsDay3 = this;
    if (!this.isActive3() && !(this.classProcessor instanceof MinecraftHookInstallerTask)) {
      FastArrayList fastArrayList5 = this.getFastArrayList();
      if (this.isSessionOptionEnabled(session -> session.packetReadBuffer7)) {
        ClientLog.setProtectedCharSeque(StringTable.STR_TRY_RESET_CLASSREDEFINEDCOUNT);
        MemberAccessorBase memberAccessorBase2 =
            MemberAccessorBase.createMemberAccessorBase(
                this.nativeBridge,
                Class.class,
                new FieldMappingResolver(StringTable.STR_CLASSREDEFINEDCOUNT.readString(), "I"),
                false);

        for (int index4 = 0; index4 < fastArrayList5.getIndex(); index4++) {
          memberAccessorBase2.writeObject(fastArrayList5.getObject(index4), 0);
        }
      }

      if (WindowsEnvironmentKeys.isSupported() || WindowsEnvironmentKeys.isActive2()) {
        try {
          HotSpotVmStructs hotSpotVmStructs4;
          if ((hotSpotVmStructs4 = doomsDay3.getHotSpotVmStructs()) != null) {
            if (doomsDay3.isSessionOptionEnabled(session -> session.packetReadBuffer8)) {
              ClientLog.setProtectedCharSeque(StringTable.STR_TRY_RESET_INSTANCEKLASS_HASBEENRED);

              for (int index5 = 0; index5 < fastArrayList5.getIndex(); index5++) {
                hotSpotVmStructs4
                    .getClassFileReconstru((Class) fastArrayList5.getObject(index5))
                    .getAnnotationAttribut()
                    .readValue();
              }
            }

            boolean sessionOptionEnabled =
                doomsDay3.isSessionOptionEnabled(session -> session.packetReadBuffer15);
            boolean sessionOptionEnabled2 =
                doomsDay3.isSessionOptionEnabled(session -> session.packetReadBuffer16);
            if (sessionOptionEnabled && sessionOptionEnabled2) {
              ClientLog.setProtectedCharSeque(StringTable.STR_TRY_CLEAR_INSTANCEKLASS_CACHE_PREV);
            }

            boolean sessionOptionEnabled3 =
                doomsDay3.isSessionOptionEnabled(session -> session.packetReadBuffer12);

            for (int index6 = 0; index6 < fastArrayList5.getIndex(); index6++) {
              AnnotationAttributeWriter annotationAttribut =
                  hotSpotVmStructs4
                      .getClassFileReconstru((Class) fastArrayList5.getObject(index6))
                      .getAnnotationAttribut();
              MethodResetAction methodResetAction;
              if (sessionOptionEnabled
                  && (methodResetAction = annotationAttribut.readMethodResetAction()) != null) {
                annotationAttribut.tick();
                methodResetAction.readValue();
                ClientLog.setProtectedCharSeque(
                    new ProtectedStringBuilder(StringTable.STR_RESET_CACHED_FOR)
                        .withObject(annotationAttribut.readClassDumpWriter()));
              }

              if (sessionOptionEnabled2 && annotationAttribut.readAnnotationAttribut() != null) {
                annotationAttribut.execute();
                ClientLog.setProtectedCharSeque(
                    new ProtectedStringBuilder(StringTable.STR_RESET_PREVIOUS_FOR)
                        .withObject(annotationAttribut.readClassDumpWriter()));
              }

              if (sessionOptionEnabled3 && intValue4 != 0) {
                ConstantPoolReconstructor constantPoolRecons;
                ConstantPoolReconstructor constantPoolReconstructor =
                    constantPoolRecons = annotationAttribut.readConstantPoolRecons();
                ConstantPoolWriter constantPoolWriter = constantPoolRecons.readConstantPoolWriter();
                int count2 = constantPoolRecons.readInt();
                ClassTransformer classTransformer =
                    doomsDay3.transformerRegistry.getClassTransformer(
                        annotationAttribut.readClassDumpWriter().toString());
                CodeAttributeWriter codeAttributeWrite =
                    annotationAttribut.readCodeAttributeWrite();
                int index7 = classTransformer.getIndex();
                if (count2 != classTransformer.getCount()) {
                  FastHashMap fastHashMap3 = new FastHashMap();

                  for (int index8 = index7; index8 < count2; index8++) {
                    if (constantPoolReconstructor.checkInt(index8)) {
                      ClassDumpWriter classDumpWriter5 =
                          constantPoolReconstructor.getClassDumpWriter(index8);
                      ConstantPoolReconstructor constantPoolReconstructor2 =
                          constantPoolReconstructor;
                      int intValue5 = constantPoolReconstructor.readInt();
                      int count3 = 0;

                      intValue2 = -1;
                      while (count3 < intValue5) {

                        if (constantPoolReconstructor2.checkInt(count3)
                            && classDumpWriter5.matchesClassDumpWriter(
                                constantPoolReconstructor2.getClassDumpWriter(count3))) {
                          intValue2 = count3;
                          break;
                        }

                        count3++;
                      }

                      int intValue6 = intValue2;
                      if (index8 != intValue6) {
                        ClientLog.setProtectedCharSeque(
                            new ProtectedStringBuilder(StringTable.STR_KLASS2)
                                .appendInt(index8)
                                .appendProtectedCharSeque(StringTable.STR_SYMBOL_3C6F)
                                .appendInt(intValue6));
                        fastHashMap3.createObject(index8, intValue6);
                      }
                    }
                  }

                  for (int index9 = 0; index9 < constantPoolWriter.readInt(); index9++) {
                    MethodBytecodeRewriter methodBytecodeRewr;
                    int intValue7 =
                        (methodBytecodeRewr = constantPoolWriter.getMethodBytecodeRewr(index9))
                            .getInt();
                    if (constantPoolReconstructor.containsInt(intValue7)) {
                      ConstantPoolStringHelper constantPoolString =
                          constantPoolReconstructor.getConstantPoolString(intValue7);
                      ConstantPoolStringHelper constantPoolStringHelper = constantPoolString;
                      ConstantPoolReconstructor constantPoolReconstructor3 =
                          constantPoolReconstructor;
                      int intValue8 = constantPoolReconstructor.readInt();
                      int count4 = 0;

                      intValue2 = 0;
                      while (count4 < intValue8) {

                        if (constantPoolReconstructor3.containsInt(count4)) {
                          ConstantPoolStringHelper constantPoolString2 =
                              constantPoolReconstructor3.getConstantPoolString(count4);
                          if (constantPoolStringHelper.equals(constantPoolString2)) {
                            intValue2 = count4;
                            break;
                          }
                        }

                        count4++;
                      }

                      intValue8 = intValue2;
                      if (intValue2 != intValue7) {
                        ClientLog.setProtectedCharSeque(
                            new ProtectedStringBuilder(StringTable.STR_PATCH_REF)
                                .withObject(constantPoolString)
                                .appendChar(' ')
                                .appendInt(intValue7)
                                .appendProtectedCharSeque(StringTable.STR_SYMBOL_3C6F)
                                .appendInt(intValue8));
                        methodBytecodeRewr.setInt(intValue8);
                      }
                    }
                  }

                  for (int index10 = 0; index10 < codeAttributeWrite.readInt(); index10++) {
                    VmVersionOffsets.applyInstanceKlassReade(
                        codeAttributeWrite.readMethodAttributeWri(index10).readInstanceKlassReade(),
                        fastHashMap3);
                    BytecodeStreamReader[] bytecodeStreamReadArray;
                    if ((bytecodeStreamReadArray =
                            codeAttributeWrite
                                .readMethodAttributeWri(index10)
                                .readInstanceKlassReade()
                                .readBytecodeStreamReadArray())
                        != null) {
                      for (int bytecodeStreamReadIndex = 0;
                          bytecodeStreamReadIndex < bytecodeStreamReadArray.length;
                          bytecodeStreamReadIndex++) {
                        Integer intValue9;
                        if ((intValue9 =
                                (Integer)
                                    fastHashMap3.getObject(
                                        bytecodeStreamReadArray[bytecodeStreamReadIndex].offset
                                            & '\uffff'))
                            != null) {
                          bytecodeStreamReadArray[bytecodeStreamReadIndex].offset =
                              intValue9.shortValue();
                          ClientLog.setProtectedCharSeque(
                              new ProtectedStringBuilder(StringTable.STR_PATCH_CATCH)
                                  .appendInt(
                                      bytecodeStreamReadArray[bytecodeStreamReadIndex].offset)
                                  .appendProtectedCharSeque(StringTable.STR_SYMBOL_3C6F)
                                  .withObject(intValue9));
                        }
                      }

                      codeAttributeWrite
                          .readMethodAttributeWri(index10)
                          .readInstanceKlassReade()
                          .setBytecodeStreamReadArray(bytecodeStreamReadArray);
                    }
                  }
                }

                ClientLog.setProtectedCharSeque(
                    new ProtectedStringBuilder(StringTable.STR_RESET_CP_LENGTH)
                        .withObject(annotationAttribut.readClassDumpWriter())
                        .appendChar(' ')
                        .appendInt(count2)
                        .appendProtectedCharSeque(StringTable.STR_SYMBOL_3C6F)
                        .appendInt(index7));
                constantPoolRecons.setInt(index7);
              }
            }
          }
        } catch (Exception exception5) {
          ClientLog.applyThrowable(exception5);
        }
      }
    }

    if (this.hotSpotVmStructs != null && this.isSupported() && intValue3 != 0) {
      if (this.isSupported()) {
        Class[] types2 = (Class[]) this.hotSpotVmStructs.getObject(this.object4);
        byte byteValue;
        if (this.isSessionOptionEnabled(session -> session.packetReadBuffer5)) {
          Class[] types3 = types2;
          doomsDay3 = this;

          try {
            Class classValue = doomsDay3.object4.getClass();
            ProtectedString text6;
            int intValue10 =
                (text6 = Reflector.constructorInvoker.findProtectedString(classValue)).fromInt(47);
            ProtectedString comOiseth = null;
            if (intValue10 >= 0 && !(comOiseth = text6.append(0, intValue10)).isActive()) {
              if (!text6.supportsProtectedString(StringTable.STR_COM_OISETH)
                  && !text6.supportsProtectedString(StringTable.STR_COM_OISETH2)) {
                comOiseth = null;
              } else {
                comOiseth = StringTable.STR_COM_OISETH;
              }
            }

            long longValue = System.nanoTime();
            HotSpotVmStructs hotSpotVmStructs5 = doomsDay3.getHotSpotVmStructs();
            IdentityHashSet identityHashSet2 = new IdentityHashSet();
            JvmMemberAccessor jvmMemberAccessor2 =
                Reflector.getJvmMemberAccessor(
                    Reflector.createMemberDescriptorPa(
                        Class.class,
                        StringTable.STR_NAME3,
                        StringTable.STR_LJAVA_LANG_STRING2,
                        false));
            IdentityHashSet identityHashSet3 = new IdentityHashSet();

            for (int typeIndex3 = 0; typeIndex3 < types3.length; typeIndex3++) {
              Class type = types3[typeIndex3];
              ClassDumpWriter classDumpWriter6 =
                  new ClassFileReconstructor(type, hotSpotVmStructs5).readClassDumpWriter();
              doomsDay3.identityHashSet.add(classDumpWriter6.getProtectedString());
              identityHashSet3.add(classDumpWriter6.getAddress());
              identityHashSet2.add(classDumpWriter6.getAddress());
              Object characters3 = jvmMemberAccessor2.readObject(type);
              jvmMemberAccessor2.writeObject(type, null);
              if (characters3 != null) {
                if (characters3 instanceof char[]) {
                  UnsafeMemory.setCharArray((char[]) characters3);
                } else if (characters3 instanceof byte[]) {
                  UnsafeMemory.setByteArray((byte[]) characters3);
                }
              }
            }

            for (int typeIndex4 = 0; typeIndex4 < types3.length; typeIndex4++) {
              Class type2;
              if (!(type2 = types3[typeIndex4]).isArray()) {
                ConstantPoolReconstructor constantPoolRecons2 =
                    new AnnotationAttributeWriter(type2, hotSpotVmStructs5)
                        .readConstantPoolRecons();

                for (int index11 = 0; index11 < constantPoolRecons2.readInt(); index11++) {
                  if (constantPoolRecons2.matchesInt(index11)) {
                    ClassDumpWriter classDumpWriter7 =
                        constantPoolRecons2.readClassDumpWriter(index11);
                    if (!identityHashSet3.contains(classDumpWriter7.getAddress())
                        && !identityHashSet2.contains(classDumpWriter7.getAddress())) {
                      ProtectedString text7 = classDumpWriter7.getProtectedString();
                      if (comOiseth != null) {
                        if (text7.isValidProtectedString(comOiseth)) {
                          identityHashSet2.add(classDumpWriter7.getAddress());
                        }
                      } else {
                        if (!doomsDay3.identityHashSet.contains(text7)) {
                          ProtectedString text8 = classDumpWriter7.getProtectedString();
                          IdentityHashSet identityHashSet4 = doomsDay3.identityHashSet;
                          int count5 = 0;

                          byteValue = 0;
                          while (count5 < text8.getInt()) {

                            if (text8.getChar(count5) == 'L') {
                              int intValue11;
                              if ((intValue11 = text8.createInt(59, count5 + 1)) < 0) {
                                byteValue = 0;
                                break;
                              }

                              ProtectedString text9 = text8.append(count5 + 1, intValue11);
                              if (identityHashSet4.contains(text9)) {
                                byteValue = 1;
                                break;
                              }

                              count5 = intValue11;
                            }

                            count5++;
                          }

                          if (byteValue == 0) {
                            continue;
                          }
                        }

                        identityHashSet2.add(classDumpWriter7.getAddress());
                      }
                    }
                  }
                }
              }
            }

            for (Object addressEntry : identityHashSet2) {
              ClassDumpWriter classDumpWriter8 =
                  new ClassDumpWriter(((Long) addressEntry), hotSpotVmStructs5);
              JvmGcController.shortArrayList3.setLong(classDumpWriter8.getLong());
              JvmGcController.intArrayList.setInt(classDumpWriter8.readInt());
            }

            long longValue2 = System.nanoTime();
            if (doomsDay3.canRun()) {
              ClientLog.setProtectedCharSeque(
                  new ProtectedStringBuilder(StringTable.STR_CLEAR)
                      .appendInt(identityHashSet2.size())
                      .appendProtectedCharSeque(StringTable.STR_SYMBOLS_TIME)
                      .withLong(longValue2 - longValue));
            }
          } catch (Throwable exception6) {
            if (doomsDay3.canRun()) {
              ClientLog.setProtectedCharSeque(StringTable.STR_FAILED_TO_CLEAR_SYMBOLS);
              ClientLog.applyThrowable(exception6);
            }
          }
        }

        int count6;
        count6 = this.isSessionOptionEnabled(session -> session.packetReadBuffer3) ? 1 : 0;

        int intValue12;
        boolean sessionOptionEnabled4 =
            this.isSessionOptionEnabled(session -> session.packetReadBuffer2);
        Class[] types4 = types2;
        doomsDay3 = this;
        int count7 = 0;
        int count8 = 0;

        for (int typeIndex5 = 0; typeIndex5 < types4.length; typeIndex5++) {
          CodeAttributeWriter codeAttributeWrite2;
          if (!types4[typeIndex5].isArray()
              && (codeAttributeWrite2 =
                      new AnnotationAttributeWriter(types4[typeIndex5], doomsDay3.hotSpotVmStructs)
                          .readCodeAttributeWrite())
                  != null) {
            for (int index12 = 0; index12 < codeAttributeWrite2.readInt(); index12++) {
              MethodAttributeWriter methodAttributeWri;
              (methodAttributeWri = codeAttributeWrite2.readMethodAttributeWri(index12)).update();
              InstanceKlassReader instanceKlassReade;
              InnerClassesAttributeWriter innerClassesAttrib;
              if ((innerClassesAttrib =
                          (instanceKlassReade = methodAttributeWri.readInstanceKlassReade())
                              .readInnerClassesAttrib())
                      != null
                  && sessionOptionEnabled4) {
                JvmGcController.shortArrayList3.setLong(innerClassesAttrib.getLong());
                JvmGcController.intArrayList.setInt(innerClassesAttrib.readInt());
                count7++;
              }

              if (count6 != 0) {
                JvmGcController.shortArrayList3.setLong(instanceKlassReade.getLong());
                JvmGcController.intArrayList.setInt(instanceKlassReade.getInt());
                count8++;
              }
            }
          }
        }

        if (doomsDay3.canRun()) {
          if (sessionOptionEnabled4) {
            ClientLog.setProtectedCharSeque(
                new ProtectedStringBuilder(StringTable.STR_CLEAR)
                    .appendInt(count7)
                    .appendProtectedCharSeque(StringTable.STR_STACKMAP_S));
          }

          if (count6 != 0) {
            ClientLog.setProtectedCharSeque(
                new ProtectedStringBuilder(StringTable.STR_CLEAR)
                    .appendInt(count8)
                    .appendProtectedCharSeque(StringTable.STR_METHOD_BYTECODES));
          }
        }

        if (this.isSessionOptionEnabled(session -> session.packetReadBuffer4)) {
          Class[] types5 = types2;
          doomsDay3 = this;
          this.nativeBridge.sleep(1000L);
          count6 = 0;

          for (int typeIndex6 = 0; typeIndex6 < types5.length; typeIndex6++) {
            CodeAttributeWriter codeAttributeWrite3;
            if (!types5[typeIndex6].isArray()
                && (codeAttributeWrite3 =
                        new AnnotationAttributeWriter(
                                types5[typeIndex6], doomsDay3.hotSpotVmStructs)
                            .readCodeAttributeWrite())
                    != null) {
              for (int index13 = 0; index13 < codeAttributeWrite3.readInt(); index13++) {
                LineNumberTableWriter lineNumberTableWri;
                if ((lineNumberTableWri =
                        codeAttributeWrite3.readMethodAttributeWri(index13).getLineNumberTableWri())
                    != null) {
                  long longValue3 = lineNumberTableWri.readLong();
                  int intValue13 = (int) (lineNumberTableWri.getLong() - longValue3);
                  JvmGcController.shortArrayList3.setLong(longValue3);
                  JvmGcController.intArrayList.setInt(intValue13);
                  if (doomsDay3.hotSpotVmStructs.compiledMethodBlobStruct.width > 0) {
                    lineNumberTableWri.execute();
                    JvmGcController.shortArrayList3.setLong(
                        lineNumberTableWri.getAddress()
                            + doomsDay3.hotSpotVmStructs.compiledMethodBlobStruct.width);
                    JvmGcController.intArrayList.setInt(4);
                  }

                  count6++;
                }
              }
            }
          }

          if (doomsDay3.canRun()) {
            ClientLog.setProtectedCharSeque(
                new ProtectedStringBuilder(StringTable.STR_CLEAN)
                    .appendInt(count6)
                    .appendProtectedCharSeque(StringTable.STR_JIT_METHODS));
          }
        }
      }

      if (this.bytes != null && this.loaded) {
        byte[] bytes2 = this.bytes;
        int[] ints3 = this.ints;
        this.hotSpotVmStructs.applyIntArray(ints3, bytes2);
      }
    }

    this.nativeBridge.lookupObject(1899569942);
    ClientLog.setProtectedCharSeque(StringTable.STR_WAIT_FOR_READ_END);
    this.cloudClient.tick();
    ClientLog.setProtectedCharSeque(StringTable.STR_DONE);
    ClientLog.setProtectedCharSeque(StringTable.STR_RELEASING);
    NativeBridge nativeBridge4 = this.nativeBridge;
    Object[] request3 = new Object[1];
    long[] longValues3 = new long[] {16L};
    request3[0] = longValues3;
    nativeBridge4.doomsDay.getObject(request3);
    long longValue4 = longValues3[0];
    ClientLog.setProtectedCharSeque(StringTable.STR_RELEASED);
    Reflector.nativeBridge = null;
    DnsResolver.socketFactory = null;
    UnsafeMemory.initialize();
    this.nativeBridge.sleep(1000L);
    ClientLog.setProtectedCharSeque(StringTable.STR_EREASING);
    int intValue14 = this.isSupported() && intValue3 != 0 ? 1 : 0;
    boolean flag = this.canRun();
    JvmGcController.applyDoomsDay(this, this.ticks, (this.isSupported() && intValue3 != 0));
    if (intValue14 != 0) {
      if (flag) {
        ClientLog.setProtectedCharSeque(StringTable.STR_CLEAR_POOLS);
      }

      PooledListThreadLocal.initialize();
    }

    this.running = true;
  }

  private FastArrayList getFastArrayList() {
    FastArrayList fastArrayList = new FastArrayList();
    FastArrayList fastArrayList2 = this.transformerRegistry.fastArrayList;

    for (int index2 = 0; index2 < fastArrayList2.getIndex(); index2++) {
      MappedClass mappedClass;
      if ((mappedClass = ((ClassTransformer) fastArrayList2.getObject(index2)).mappedClass).string
          != null) {
        try {
          fastArrayList.matchesObject(
              this.clientState.classLoader.loadClass(mappedClass.string.replace('/', '.')));
        } catch (Throwable exception) {
          ClientLog.applyThrowable(exception);
        }
      }
    }

    return fastArrayList;
  }

  public static long getLong() {
    return System.currentTimeMillis();
  }

  public long readLong() {
    return getLong();
  }

  public static long buildLong() {
    return System.nanoTime();
  }

  public long createLong() {
    return System.nanoTime();
  }

  public final long getHandle() {
    return this.handle;
  }

  public final int getInt(Object value) {
    try {
      if (this.memberAccessorBase == null) {
        this.memberAccessorBase =
            MemberAccessorBase.createMemberAccessorBase(
                this.nativeBridge,
                Class.class,
                new FieldMappingResolver(StringTable.STR_CLASSREDEFINEDCOUNT.readString(), "I"),
                false);
      }

      return this.memberAccessorBase.readInt(value);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
      return 0;
    }
  }

  private void applyProtectedString(ProtectedString text, ProtectedString text2) {
    if (WindowsEnvironmentKeys.isSupported()) {
      this.nativeBridge.createInt(text, text2);
    }
  }

  private void setProtectedString(ProtectedString protectedString3) {
    if (WindowsEnvironmentKeys.isSupported()) {
      byte[] bytes2 = protectedString3.createByteArray();
      this.nativeBridge.findInt(bytes2);
      UnsafeMemory.setByteArray(bytes2);
    } else {
      byte[] bytes3 = protectedString3.computeByteArray();
      this.nativeBridge.findInt(bytes3);
      UnsafeMemory.setByteArray(bytes3);
    }
  }

  public final boolean matchesProtectedString(ProtectedString text) {
    if (WindowsEnvironmentKeys.isSupported()) {
      byte[] bytes2 = text.createByteArray();
      int intValue = this.nativeBridge.getInt(bytes2);
      UnsafeMemory.setByteArray(bytes2);
      if (intValue != 0) {
        return true;
      }
    } else {
      byte[] bytes3 = text.computeByteArray();
      int intValue2 = this.nativeBridge.getInt(bytes3);
      UnsafeMemory.setByteArray(bytes3);
      if (intValue2 == 0) {
        return true;
      }
    }

    return false;
  }

  private boolean supportsProtectedString(ProtectedString text) {
    if (WindowsEnvironmentKeys.isSupported()) {
      byte[] bytes2 = text.createByteArray();
      int intValue = this.nativeBridge.fromByteArray(bytes2);
      UnsafeMemory.setByteArray(bytes2);
      if (intValue != 0) {
        return true;
      }
    } else {
      byte[] bytes3 = text.computeByteArray();
      int intValue2 = this.nativeBridge.fromByteArray(bytes3);
      UnsafeMemory.setByteArray(bytes3);
      if (intValue2 == 0) {
        return true;
      }
    }

    return false;
  }

  private boolean isSupported() {
    if (this.sessionTokenHolder != null && this.sessionTokenHolder2 != null) {
      boolean supported = false;
      if (this.sessionTokenHolder.packetReadBuffer9 != null) {
        supported = this.sessionTokenHolder.packetReadBuffer9.enabled;
      }

      if (!this.loaded) {
        supported = false;
      }

      if (this.sessionTokenHolder2.packetReadBuffer9 != null) {
        supported = this.sessionTokenHolder2.packetReadBuffer9.enabled;
      }

      return ((supported));
    } else {
      return false;
    }
  }

  private boolean canRun() {
    if (this.ready) {
      return true;
    } else {
      boolean enabled2 = false;
      if (this.sessionTokenHolder != null && this.sessionTokenHolder2 != null) {
        if (this.sessionTokenHolder.packetReadBuffer13 != null) {
          enabled2 = this.sessionTokenHolder.packetReadBuffer13.enabled;
        }

        if (this.sessionTokenHolder2.packetReadBuffer13 != null) {
          enabled2 = this.sessionTokenHolder2.packetReadBuffer13.enabled;
        }

        return ((enabled2));
      } else {
        return false;
      }
    }
  }

  private boolean isActive2() {
    if (this.sessionTokenHolder != null && this.sessionTokenHolder2 != null) {
      boolean active2 = false;
      if (this.sessionTokenHolder.packetReadBuffer6 != null) {
        active2 = this.sessionTokenHolder.packetReadBuffer6.enabled;
      }

      if (this.clientConfig.isLoaded()) {
        active2 = true;
      }

      if (this.sessionTokenHolder2.packetReadBuffer6 != null) {
        active2 = this.sessionTokenHolder2.packetReadBuffer6.enabled;
      }

      return ((active2));
    } else {
      return this.clientConfig.isLoaded();
    }
  }

  private int getInt() {
    if (this.sessionTokenHolder != null && this.sessionTokenHolder2 != null) {
      int index2 = HotSpotVmStructs.index;
      if (this.sessionTokenHolder.packetWriteBuffer != null) {
        index2 = this.sessionTokenHolder.packetWriteBuffer.index;
      }

      if (this.clientConfig.getTicks() >= 0) {
        index2 = this.clientConfig.getTicks();
      }

      if (this.sessionTokenHolder2.packetWriteBuffer != null) {
        index2 = this.sessionTokenHolder2.packetWriteBuffer.index;
      }

      return index2;
    } else {
      return HotSpotVmStructs.index;
    }
  }

  public final boolean isActive3() {
    if (!WindowsEnvironmentKeys.isReady() || !WindowsEnvironmentKeys.isSupported()) {
      return false;
    } else if (this.sessionTokenHolder != null && this.sessionTokenHolder2 != null) {
      boolean active3 = false;
      if (this.sessionTokenHolder.packetReadBuffer != null) {
        active3 = this.sessionTokenHolder.packetReadBuffer.enabled;
      }

      if (this.clientConfig.isCancelled()) {
        active3 = true;
      }

      if (this.sessionTokenHolder2.packetReadBuffer != null) {
        active3 = this.sessionTokenHolder2.packetReadBuffer.enabled;
      }

      return ((active3));
    } else {
      return false;
    }
  }

  private boolean isActive4() {
    if (this.sessionTokenHolder != null && this.sessionTokenHolder2 != null) {
      boolean active4 = false;
      if (this.sessionTokenHolder.packetReadBuffer14 != null) {
        active4 = this.sessionTokenHolder.packetReadBuffer14.enabled;
      }

      if (this.sessionTokenHolder2.packetReadBuffer14 != null) {
        active4 = this.sessionTokenHolder2.packetReadBuffer14.enabled;
      }

      return ((active4));
    } else {
      return false;
    }
  }

  public final Object getObject(Object request) {
    if (this.running) {
      return null;
    }
    Object[] arguments = (Object[]) request;
    long[] status = (long[]) arguments[0];
    long opcode = status[0];
    if (JvmGcController.enabled && opcode != 140L) {
      return null;
    }
    return com.doomsdayclient.bridge.NativeBridgeDispatcher.dispatch(this, opcode, arguments);
  }

  private boolean isSessionOptionEnabled(
      java.util.function.Function<SessionTokenHolder, PacketReadBuffer> option) {
    if (this.sessionTokenHolder == null || this.sessionTokenHolder2 == null) {
      return false;
    }
    PacketReadBuffer primary = option.apply(this.sessionTokenHolder);
    PacketReadBuffer override = option.apply(this.sessionTokenHolder2);
    return override != null ? override.enabled : this.loaded && primary != null && primary.enabled;
  }

  public DelegateLinkedHashMap getClassMappingValidators() {
    return this.delegateLinkedHashMap2;
  }

  public Map getTransformedClasses() {
    return this.map;
  }
}
