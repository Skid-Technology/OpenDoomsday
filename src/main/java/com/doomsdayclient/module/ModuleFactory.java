package com.doomsdayclient.module;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.gui.theme.ClickGuiTheme;
import com.doomsdayclient.jvm.WorkerExecutorService;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.block.BlockPosAccess;
import com.doomsdayclient.mc.client.ServerBrandProvider;
import com.doomsdayclient.mc.entity.MinecraftGameBridge;
import com.doomsdayclient.mc.inventory.InventoryClickTransaction;
import com.doomsdayclient.mc.render.Vec3d;
import com.doomsdayclient.mc.world.ClientWorldEntitiesAccess;
import com.doomsdayclient.module.helper.ClientSessionStateAdapter;
import com.doomsdayclient.module.helper.CombatStateAdapter;
import com.doomsdayclient.module.helper.MovementStateAdapter;
import com.doomsdayclient.module.helper.PlayerStateAdapter;
import com.doomsdayclient.module.helper.WorldStateAdapter;
import com.doomsdayclient.platform.probe.ProbeUtil;
import com.doomsdayclient.reflect.ReflectionBinding;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.render.mesh.WorldRenderSubscriber;
import com.doomsdayclient.setting.ArgbColorSetting;
import com.doomsdayclient.setting.BlockListSetting;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.ButtonSetting;
import com.doomsdayclient.setting.ChatColorSetting;
import com.doomsdayclient.setting.ColorOpacitySetting;
import com.doomsdayclient.setting.ColorPickerSetting;
import com.doomsdayclient.setting.ColorSetting;
import com.doomsdayclient.setting.DoubleSetting;
import com.doomsdayclient.setting.FloatBoundsSetting;
import com.doomsdayclient.setting.FloatSetting;
import com.doomsdayclient.setting.FloatSliderRangeSetting;
import com.doomsdayclient.setting.FontSizeSetting;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.setting.ItemFilterSetting;
import com.doomsdayclient.setting.KeybindListSetting;
import com.doomsdayclient.setting.KeybindSetting;
import com.doomsdayclient.setting.LongSetting;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.setting.MultiSelectSetting;
import com.doomsdayclient.setting.PrecisionFloatSetting;
import com.doomsdayclient.setting.RangeIntSetting;
import com.doomsdayclient.setting.Setting;
import com.doomsdayclient.setting.SettingOption;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.concurrent.LockGuard;
import com.doomsdayclient.util.math.MathHelper;
import com.doomsdayclient.util.memory.UnsafeMemory;

public abstract class ModuleFactory implements WorldRenderSubscriber {
  public static float x;
  public static float y;
  public static float z;
  public static float width;
  public static double minX;
  public static double minY;
  public static double minZ;
  public static double maxX;
  public static double maxY;
  public static double maxZ;
  public static double motionX;
  public static double motionY;
  public static double motionZ;
  public static double speed;
  public static double range;
  public static double distance;
  public static boolean enabled;
  public static boolean active;
  public static boolean visible;
  public FastArrayList fastArrayList = new FastArrayList();
  public ModuleManager moduleManager;
  public ProtectedString protectedString;
  public ProtectedString protectedString2;
  public ProtectedString[] protectedStrings;
  public final KeybindSetting keybindSetting;
  public byte kind;
  public boolean initialized;
  public final ColorSetting colorSetting;
  public final BooleanSetting booleanSetting;
  public final ModuleFactory moduleFactory;
  public ModuleFactory moduleFactory2;
  public static ProbeUtil probeUtil = new ProbeUtil();
  public ProtectedString protectedString3;
  public static final int INDEX = ClickGuiTheme.CLICK_GUI_THEME5.getInt7();

  public ModuleFactory(ModuleManager moduleManager2, ProtectedString protectedString4, byte kind2) {
    this.moduleManager = moduleManager2;
    this.protectedString = protectedString4;
    this.kind = kind2;
    this.moduleFactory = null;
    this.keybindSetting = this.getKeybindSetting();
    this.colorSetting = this.getColorSetting();
    this.booleanSetting = this.getBooleanSetting();
    if (this.colorSetting != null && !this.colorSetting.isEnabled()) {
      this.colorSetting.setByte(kind2);
    }
  }

  public final ModuleFactory build() {
    ModuleFactory moduleFactory22;
    if ((moduleFactory22 = this.getModuleFactory()) != this) {
      this.moduleFactory2 = moduleFactory22;
    }

    return moduleFactory22;
  }

  public abstract boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals);

  public abstract ModuleFactory getModuleFactory();

  public void setConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {}

  public int buildInt() {
    return this.moduleFactory2 != null ? this.moduleFactory2.buildInt() : this.colorSetting.height;
  }

  public ModuleFactory(ModuleFactory moduleFactory3) {
    this.moduleManager = moduleFactory3.moduleManager;
    this.protectedString = moduleFactory3.protectedString;
    this.kind = moduleFactory3.kind;
    this.moduleFactory = moduleFactory3;
    this.fastArrayList = this.moduleFactory.fastArrayList;
    this.keybindSetting = this.getKeybindSetting();
    this.colorSetting = this.getColorSetting();
    this.booleanSetting = this.getBooleanSetting();
    if (this.colorSetting != null && !this.colorSetting.isEnabled()) {
      this.colorSetting.setByte(this.kind);
    }
  }

  public BooleanSetting getBooleanSetting() {
    return this.getBooleanSetting(StringTable.STR_VISIBLE).appendBoolean(true).appendByte((byte) 3);
  }

  public ModuleFactory getModuleFactory2() {
    return this.moduleFactory2;
  }

  public final void refresh() {
    ModuleFactory current = this;
    while (current.isActive5()) {
      ServerBrandProvider.length++;
      if (current.moduleFactory == null) {
        if (current.moduleManager != null && current.moduleManager.hud != null) {
          if (current.initialized) {
            current.moduleManager.hud.applyModuleFactory(current);
          } else {
            current.moduleManager.hud.setModuleFactory(current);
          }
        }

        if (current.initialized) {
          current.execute9();
        } else {
          current.execute8();
        }

        current.initialized = (!(current.initialized));
        if (current.initialized) {
          current.tick();
          return;
        }

        current.update();
        return;
      }

      current = current.moduleFactory;
    }
  }

  public final void setBoolean(boolean booleanValue) {
    this.applyBoolean(booleanValue, false);
  }

  public boolean canRun() {
    return false;
  }

  public final void applyBoolean(boolean initialized2, boolean flag) {
    ModuleFactory current = this;
    while (current.isActive5()) {
      if (current.moduleFactory == null) {
        if (current.initialized == initialized2) {
          return;
        }

        if (initialized2) {
          try {
            current.execute8();
          } catch (Throwable exception) {
            if (!flag) {
              current.moduleManager.doomsDay.eventDispatchGuard.applyModuleFactory(
                  current, exception);
            }
          }
        } else {
          try {
            current.execute9();
          } catch (Throwable exception2) {
            if (!flag) {
              current.moduleManager.doomsDay.eventDispatchGuard.applyModuleFactory(
                  current, exception2);
            }
          }
        }

        current.initialized = initialized2;
        if (current.initialized) {
          try {
            current.tick();
            return;
          } catch (Throwable exception3) {
            if (!flag) {
              current.moduleManager.doomsDay.eventDispatchGuard.applyModuleFactory(
                  current, exception3);
              return;
            }
          }
        } else {
          try {
            current.update();
            return;
          } catch (Throwable exception4) {
            if (!flag) {
              current.moduleManager.doomsDay.eventDispatchGuard.applyModuleFactory(
                  current, exception4);
            }
          }
        }

        return;
      }

      current = current.moduleFactory;
    }
  }

  public void execute8() {
    ModuleFactory moduleFactory22;
    if ((moduleFactory22 = this.getModuleFactory2()) != null) {
      moduleFactory22.execute8();
    }
  }

  public void execute9() {
    ModuleFactory moduleFactory22;
    if ((moduleFactory22 = this.getModuleFactory2()) != null) {
      moduleFactory22.execute9();
    }
  }

  public void tick() {
    ModuleFactory moduleFactory22;
    if ((moduleFactory22 = this.getModuleFactory2()) != null) {
      moduleFactory22.tick();
    }
  }

  public void update() {
    ModuleFactory moduleFactory22;
    if ((moduleFactory22 = this.getModuleFactory2()) != null) {
      moduleFactory22.update();
    }
  }

  public void setLockGuard(LockGuard lockGuard) {
    this.moduleManager.minecraftBridge.clientChatSender.setLockGuard(lockGuard);
  }

  @Override
  public final boolean isSupported() {
    return this.moduleFactory != null ? this.moduleFactory.initialized : this.initialized;
  }

  public final boolean matchesSetting(Setting setting) {
    for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
      Setting setting2;
      if ((setting2 = (Setting) this.fastArrayList.getObject(index)).fastArrayList != null) {
        for (int index2 = 0; index2 < setting2.fastArrayList.getIndex(); index2++) {
          if (((SettingOption) setting2.fastArrayList.getObject(index2)).setting == setting) {
            return true;
          }
        }
      }
    }

    return false;
  }

  public static Object createObject(Class type, ModuleFactory moduleFactory3) {
    ReflectionBinding[] reflectionBindingArray =
        Reflector.constructorInvoker.getReflectionBindingArray(type);
    int count = 0;

    for (int reflectionBindingIndex = 0;
        reflectionBindingIndex < reflectionBindingArray.length;
        reflectionBindingIndex++) {
      if (reflectionBindingArray[reflectionBindingIndex].protectedString.matchesProtectedCharSeque(
          StringTable.STR_INIT)) {
        count++;
      }
    }

    if (count != 1) {
      ClientLog.setProtectedCharSeque(
          new ProtectedStringBuilder(StringTable.STR_BAD_MODULE_CONSTRUCTOR)
              .appendProtectedCharSeque(moduleFactory3.protectedString));
    }

    for (int reflectionBindingIndex2 = 0;
        reflectionBindingIndex2 < reflectionBindingArray.length;
        reflectionBindingIndex2++) {
      if (reflectionBindingArray[reflectionBindingIndex2].protectedString.matchesProtectedCharSeque(
          StringTable.STR_INIT)) {
        ReflectionBinding reflectionBinding = reflectionBindingArray[reflectionBindingIndex2];
        Object value;
        if ((value =
                Reflector.nativeBridge.createObject(
                    type, reflectionBinding.address, moduleFactory3))
            == null) {
          throw new ClientRuntimeException(
              new ProtectedStringBuilder(StringTable.STR_FAILED_TO_CREATE_INSTANCE_OF)
                  .appendClassRef(type));
        }

        return value;
      }
    }

    return null;
  }

  public final boolean isActive7() {
    return this.moduleManager.minecraftBridge.minecraftGameBridge.canRun();
  }

  public final void setSetting(Setting setting) {
    this.fastArrayList.containsObject(setting);
  }

  public final IntSetting getIntSetting(ProtectedString text) {
    if (this.moduleFactory != null) {
      return (IntSetting) this.moduleFactory.getSetting(text);
    } else {
      IntSetting intSetting = new IntSetting(text);
      this.fastArrayList.matchesObject(intSetting);
      return intSetting;
    }
  }

  public final FontSizeSetting getFontSizeSetting(ProtectedString text) {
    if (this.moduleFactory != null) {
      return (FontSizeSetting) this.moduleFactory.getSetting(text);
    } else {
      FontSizeSetting fontSizeSetting = new FontSizeSetting(text);
      this.fastArrayList.matchesObject(fontSizeSetting);
      return fontSizeSetting;
    }
  }

  public ColorSetting getColorSetting() {
    ColorSetting colorSetting2 =
        this.getColorSetting(StringTable.protectedString128)
            .appendProtectedString2(StringTable.protectedString25)
            .appendByte((byte) 3);
    byte kind2 = this.kind;
    ClickGuiTheme clickGuiTheme = ModuleCategory.getClickGuiTheme(kind2);
    return colorSetting2.append(
        clickGuiTheme.getInt(),
        clickGuiTheme.readInt(),
        clickGuiTheme.buildInt(),
        clickGuiTheme.createInt());
  }

  public final ColorSetting getColorSetting(ProtectedString text) {
    if (this.moduleFactory != null) {
      return (ColorSetting) this.moduleFactory.getSetting(text);
    } else {
      ColorSetting colorSetting2 = new ColorSetting(text);
      this.fastArrayList.matchesObject(colorSetting2);
      return colorSetting2;
    }
  }

  public FastArrayList getFastArrayList() {
    FastArrayList fastArrayList2 = null;

    for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
      ProtectedString text;
      if ((text = ((Setting) this.fastArrayList.getObject(index)).getProtectedString4()) != null) {
        if (fastArrayList2 == null) {
          fastArrayList2 = new FastArrayList(5);
        }

        if (!fastArrayList2.supportsObject(text)) {
          fastArrayList2.matchesObject(text);
        }
      }
    }

    return fastArrayList2;
  }

  public final FloatBoundsSetting getFloatBoundsSetting(ProtectedString text) {
    if (this.moduleFactory != null) {
      return (FloatBoundsSetting) this.moduleFactory.getSetting(text);
    } else {
      FloatBoundsSetting floatBoundsSetting = new FloatBoundsSetting(text);
      this.fastArrayList.matchesObject(floatBoundsSetting);
      return floatBoundsSetting;
    }
  }

  public final FloatSliderRangeSetting getFloatSliderRangeSe(ProtectedString text) {
    if (this.moduleFactory != null) {
      return (FloatSliderRangeSetting) this.moduleFactory.getSetting(text);
    } else {
      FloatSliderRangeSetting floatSliderRangeSe = new FloatSliderRangeSetting(text);
      this.fastArrayList.matchesObject(floatSliderRangeSe);
      return floatSliderRangeSe;
    }
  }

  public KeybindSetting getKeybindSetting() {
    return this.getKeybindSetting(StringTable.STR_KEYBIND2)
        .appendProtectedString2(StringTable.STR_BIND);
  }

  public final KeybindSetting getKeybindSetting(ProtectedString text) {
    if (this.moduleFactory != null) {
      return (KeybindSetting) this.moduleFactory.getSetting(text);
    } else {
      KeybindSetting keybindSetting2 = new KeybindSetting(text);
      this.fastArrayList.matchesObject(keybindSetting2);
      return keybindSetting2;
    }
  }

  public final KeybindSetting findKeybindSetting(ProtectedString text) {
    if (this.moduleFactory != null) {
      return (KeybindSetting) this.moduleFactory.getSetting(text);
    } else {
      KeybindSetting keybindSetting2 = new KeybindSetting(text);
      this.fastArrayList.matchesObject(keybindSetting2);
      return keybindSetting2;
    }
  }

  public final ArgbColorSetting createArgbColorSetting(
      ProtectedString text, ProtectedString text2, ProtectedString text3) {
    if (this.moduleFactory != null) {
      return (ArgbColorSetting) this.moduleFactory.getSetting(text);
    } else {
      ArgbColorSetting argbColorSetting = new ArgbColorSetting(text, text2, text3);
      this.fastArrayList.matchesObject(argbColorSetting);
      return argbColorSetting;
    }
  }

  public final ItemFilterSetting getItemFilterSetting(ProtectedString text) {
    if (this.moduleFactory != null) {
      return (ItemFilterSetting) this.moduleFactory.getSetting(text);
    } else {
      ItemFilterSetting itemFilterSetting = new ItemFilterSetting(text, this.moduleManager);
      this.fastArrayList.matchesObject(itemFilterSetting);
      return itemFilterSetting;
    }
  }

  public final ColorOpacitySetting getColorOpacitySettin(ProtectedString text) {
    if (this.moduleFactory != null) {
      return (ColorOpacitySetting) this.moduleFactory.getSetting(text);
    } else {
      ColorOpacitySetting colorOpacitySettin = new ColorOpacitySetting(text, this.moduleManager);
      this.fastArrayList.matchesObject(colorOpacitySettin);
      return colorOpacitySettin;
    }
  }

  public final KeybindListSetting getKeybindListSetting(ProtectedString text) {
    if (this.moduleFactory != null) {
      return (KeybindListSetting) this.moduleFactory.getSetting(text);
    } else {
      KeybindListSetting keybindListSetting = new KeybindListSetting(text, this.moduleManager);
      this.fastArrayList.matchesObject(keybindListSetting);
      return keybindListSetting;
    }
  }

  public final ColorPickerSetting getColorPickerSetting(ProtectedString text) {
    if (this.moduleFactory != null) {
      return (ColorPickerSetting) this.moduleFactory.getSetting(text);
    } else {
      ColorPickerSetting colorPickerSetting = new ColorPickerSetting(text, this.moduleManager);
      this.fastArrayList.matchesObject(colorPickerSetting);
      return colorPickerSetting;
    }
  }

  public final MultiSelectSetting getMultiSelectSetting(ProtectedString text) {
    if (this.moduleFactory != null) {
      return (MultiSelectSetting) this.moduleFactory.getSetting(text);
    } else {
      MultiSelectSetting multiSelectSetting = new MultiSelectSetting(text);
      this.fastArrayList.matchesObject(multiSelectSetting);
      return multiSelectSetting;
    }
  }

  public final ModeSetting getModeSetting(ProtectedString text) {
    if (this.moduleFactory != null) {
      return (ModeSetting) this.moduleFactory.getSetting(text);
    } else {
      ModeSetting modeSetting = new ModeSetting(text);
      this.fastArrayList.matchesObject(modeSetting);
      return modeSetting;
    }
  }

  public final ChatColorSetting getChatColorSetting(ProtectedString text) {
    if (this.moduleFactory != null) {
      return (ChatColorSetting) this.moduleFactory.getSetting(text);
    } else {
      ChatColorSetting chatColorSetting = new ChatColorSetting(text);
      this.fastArrayList.matchesObject(chatColorSetting);
      return chatColorSetting;
    }
  }

  public final FloatSetting getFloatSetting(ProtectedString text) {
    if (this.moduleFactory != null) {
      return (FloatSetting) this.moduleFactory.getSetting(text);
    } else {
      FloatSetting floatSetting = new FloatSetting(text);
      this.fastArrayList.matchesObject(floatSetting);
      return floatSetting;
    }
  }

  public ButtonSetting getButtonSetting(ProtectedString text) {
    if (this.moduleFactory != null) {
      return (ButtonSetting) this.moduleFactory.getSetting(text);
    } else {
      ButtonSetting buttonSetting = new ButtonSetting(text);
      this.fastArrayList.matchesObject(buttonSetting);
      return buttonSetting;
    }
  }

  public final RangeIntSetting getRangeIntSetting(ProtectedString text) {
    if (this.moduleFactory != null) {
      return (RangeIntSetting) this.moduleFactory.getSetting(text);
    } else {
      RangeIntSetting rangeIntSetting = new RangeIntSetting(text);
      this.fastArrayList.matchesObject(rangeIntSetting);
      return rangeIntSetting;
    }
  }

  public final PrecisionFloatSetting getPrecisionFloatSett(ProtectedString text) {
    if (this.moduleFactory != null) {
      return (PrecisionFloatSetting) this.moduleFactory.getSetting(text);
    } else {
      PrecisionFloatSetting precisionFloatSett = new PrecisionFloatSetting(text);
      this.fastArrayList.matchesObject(precisionFloatSett);
      return precisionFloatSett;
    }
  }

  public final DoubleSetting getDoubleSetting(ProtectedString text) {
    if (this.moduleFactory != null) {
      return (DoubleSetting) this.moduleFactory.getSetting(text);
    } else {
      DoubleSetting doubleSetting = new DoubleSetting(text);
      this.fastArrayList.matchesObject(doubleSetting);
      return doubleSetting;
    }
  }

  public final BooleanSetting getBooleanSetting(ProtectedString text) {
    if (this.moduleFactory != null) {
      return (BooleanSetting) this.moduleFactory.getSetting(text);
    } else {
      BooleanSetting booleanSetting2 = new BooleanSetting(text);
      this.fastArrayList.matchesObject(booleanSetting2);
      return booleanSetting2;
    }
  }

  public final LongSetting getLongSetting(ProtectedString text) {
    if (this.moduleFactory != null) {
      return (LongSetting) this.moduleFactory.getSetting(text);
    } else {
      LongSetting longSetting = new LongSetting(text);
      this.fastArrayList.matchesObject(longSetting);
      return longSetting;
    }
  }

  public final BlockListSetting getBlockListSetting(ProtectedString text) {
    if (this.moduleFactory != null) {
      return (BlockListSetting) this.moduleFactory.getSetting(text);
    } else {
      BlockListSetting blockListSetting = new BlockListSetting(text);
      this.fastArrayList.matchesObject(blockListSetting);
      return blockListSetting;
    }
  }

  public final Setting getSetting(Setting setting) {
    if (this.moduleFactory != null) {
      return this.moduleFactory.getSetting(setting.protectedString);
    } else {
      this.fastArrayList.matchesObject(setting);
      return setting;
    }
  }

  public final Setting getSetting(ProtectedString text) {
    for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
      Setting setting;
      if ((setting = (Setting) this.fastArrayList.getObject(index))
          .protectedString.matchesProtectedCharSeque(text)) {
        return setting;
      }
    }

    return null;
  }

  public final CombatStateAdapter getCombatStateAdapter() {
    return this.moduleManager.combatStateAdapter;
  }

  public final MovementStateAdapter getMovementStateAdapt() {
    return this.moduleManager.movementStateAdapter;
  }

  public final PlayerStateAdapter getPlayerStateAdapter() {
    return this.moduleManager.playerStateAdapter;
  }

  public final WorldStateAdapter getWorldStateAdapter() {
    return this.moduleManager.worldStateAdapter;
  }

  public final ClientSessionStateAdapter getClientSessionState() {
    return this.moduleManager.clientSessionStateAdapter;
  }

  public final boolean matchesObject(Object value) {
    return this.moduleManager.worldProjectionHelper.matchesObject(value);
  }

  public final boolean supportsObject(Object value) {
    return this.moduleManager.worldProjectionHelper.supportsObject(value);
  }

  public final boolean matchesDouble(double doubleValue, double doubleValue2, double doubleValue3) {
    return this.moduleManager.worldProjectionHelper.matchesDouble(
        doubleValue, doubleValue2, doubleValue3);
  }

  public final boolean matchesDouble(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5,
      double doubleValue6) {
    return this.moduleManager.worldProjectionHelper.matchesDouble(
        doubleValue, doubleValue2, doubleValue3, doubleValue4, doubleValue5, doubleValue6);
  }

  public final void applyDouble(
      double doubleValue, double doubleValue2, double doubleValue3, double[] doubles) {
    this.moduleManager.viewportMatrixCapture.applyDouble(
        doubleValue, doubleValue2, doubleValue3, doubles);
  }

  public final void applyDouble(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double[] doubles,
      float floatValue,
      float floatValue2,
      float floatValue3) {
    this.moduleManager.viewportMatrixCapture.applyDouble(
        doubleValue, doubleValue2, doubleValue3, doubles, floatValue, floatValue2, floatValue3);
  }

  public static final double createDouble(
      double doubleValue, double doubleValue2, float floatValue) {
    return doubleValue + (doubleValue2 - doubleValue) * floatValue;
  }

  public static int createInt(float floatValue, float floatValue2, float floatValue3) {
    return UnsafeMemory.createInt(floatValue, floatValue2, floatValue3);
  }

  public static int computeInt(float floatValue, float floatValue2, float floatValue3) {
    return UnsafeMemory.computeInt(floatValue, floatValue2, floatValue3);
  }

  public static int findInt(float floatValue, float floatValue2, float floatValue3) {
    return UnsafeMemory.createInt(floatValue, floatValue2, floatValue3);
  }

  public final float getFloat2() {
    return this.moduleManager.minecraftBridge.minecraftGameBridge.getFloat();
  }

  public boolean containsObject(Object value) {
    return this.moduleManager.minecraftBridge.minecraftGameBridge.matchesObject8(value);
  }

  public int getInt(Object value) {
    return this.moduleManager.minecraftBridge.minecraftGameBridge.getInt4(value);
  }

  public void execute10() {
    this.moduleManager.minecraftBridge.minecraftGameBridge.refresh();
  }

  public void setInt(int intValue) {
    this.moduleManager.minecraftBridge.minecraftGameBridge.setInt(intValue);
  }

  public int createInt() {
    return this.moduleManager.minecraftBridge.minecraftGameBridge.getInt();
  }

  public void execute11() {
    for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
      ((Setting) this.fastArrayList.getObject(index)).update();
    }
  }

  public ProtectedCharSequence getProtectedCharSeque() {
    return this.moduleFactory2 != null ? this.moduleFactory2.getProtectedCharSeque() : null;
  }

  public float getFloat() {
    return 110.0F;
  }

  public float computeFloat() {
    return 330.0F;
  }

  public float createFloat() {
    return -1.0F;
  }

  public boolean isActive5() {
    return true;
  }

  public void applyLockGuard(LockGuard lockGuard) {
    DoomsDay doomsDay = this.moduleManager.doomsDay;
    if (this.moduleManager.doomsDay.workerExecutorService == null) {
      doomsDay.workerExecutorService = new WorkerExecutorService(doomsDay.nativeBridge.createInt());
    }

    doomsDay.workerExecutorService.executorService.execute(lockGuard);
  }

  public long getLong() {
    return DoomsDay.getLong();
  }

  public long readLong() {
    return this.moduleManager.doomsDay.createLong();
  }

  public double createDouble(
      double doubleValue, double doubleValue2, double doubleValue3, double doubleValue4) {
    return MathHelper.getDouble7(
        computeDouble(doubleValue, doubleValue2, doubleValue3, doubleValue4));
  }

  public static double computeDouble(
      double doubleValue, double doubleValue2, double doubleValue3, double doubleValue4) {
    double difference = doubleValue - doubleValue3;
    double difference2 = doubleValue2 - doubleValue4;
    return difference * difference + difference2 * difference2;
  }

  public double createDouble(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5,
      double doubleValue6) {
    return MathHelper.getDouble7(
        computeDouble(
            doubleValue, doubleValue2, doubleValue3, doubleValue4, doubleValue5, doubleValue6));
  }

  public static double computeDouble(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5,
      double doubleValue6) {
    double difference = doubleValue - doubleValue4;
    double difference2 = doubleValue2 - doubleValue5;
    double difference3 = doubleValue3 - doubleValue6;
    return difference * difference + difference2 * difference2 + difference3 * difference3;
  }

  public static float createFloat(float floatValue, float floatValue2, float floatValue3) {
    return floatValue2 + floatValue * (floatValue3 - floatValue2);
  }

  public static double createDouble(float floatValue, double doubleValue, double doubleValue2) {
    return doubleValue + floatValue * (doubleValue2 - doubleValue);
  }

  public static double createDouble(double doubleValue, double doubleValue2, double doubleValue3) {
    return doubleValue2 + doubleValue * (doubleValue3 - doubleValue2);
  }

  public static float getFloat(float total) {
    if ((total = total % 360.0F) >= 180.0F) {
      total -= 360.0F;
    }

    if (total < -180.0F) {
      total += 360.0F;
    }

    return total;
  }

  public static float createFloat(Vec3d vec3d, Vec3d vec3d2) {
    double z2 = vec3d2.z;
    double y2 = vec3d.y;
    double x2 = vec3d2.x;
    double z3 = vec3d.z;
    double y3 = vec3d.y;
    double x3 = vec3d.x;
    return createFloat(x3, y3, z3, x2, y2, z2);
  }

  public static float createFloat(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5,
      double doubleValue6) {
    double difference = doubleValue4 - doubleValue;
    double difference2 = doubleValue5 - doubleValue2;
    double difference3 = doubleValue6 - doubleValue3;
    return (float)
        (-MathHelper.lookupDouble(
            MathHelper.getDouble8(
                difference2
                    / MathHelper.getDouble7(difference3 * difference3 + difference * difference))));
  }

  public static float createFloat(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      float floatValue) {
    double difference = doubleValue3 - doubleValue;
    float floatValue2 =
        getFloat(
            (float)
                (MathHelper.findDouble(doubleValue4 - doubleValue2, difference) * 180.0 / Math.PI
                    - 90.0));
    float total;
    if ((total = getFloat(floatValue) - floatValue2) < -180.0F) {
      total += 360.0F;
    }

    if (total > 180.0F) {
      total -= 360.0F;
    }

    return floatValue - total;
  }

  public static float createFloat(Vec3d vec3d, Vec3d vec3d2, float floatValue) {
    double z2 = vec3d2.z;
    double x2 = vec3d2.x;
    double z3 = vec3d.z;
    double x3 = vec3d.x;
    return createFloat(x3, z3, x2, z2, floatValue);
  }

  public static float createFloat(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5,
      double doubleValue6,
      float floatValue) {
    return createFloat(doubleValue, doubleValue3, doubleValue4, doubleValue6, floatValue);
  }

  public float findFloat(float floatValue) {
    return (float) (MathHelper.getLong(floatValue / 0.15) * 0.15);
  }

  @Override
  public ModuleFactory configure() {
    return this;
  }

  public static int createInt(int intValue, int intValue2, int intValue3) {
    if (intValue < intValue2) {
      return intValue2;
    } else {
      return intValue > intValue3 ? intValue3 : intValue;
    }
  }

  public static long createLong(long longValue, long longValue2, long longValue3) {
    if (longValue < longValue2) {
      return longValue2;
    } else {
      return longValue > longValue3 ? longValue3 : longValue;
    }
  }

  public static float computeFloat(float floatValue, float floatValue2, float floatValue3) {
    if (floatValue < floatValue2) {
      return floatValue2;
    } else {
      return floatValue > floatValue3 ? floatValue3 : floatValue;
    }
  }

  public static double computeDouble(double doubleValue, double doubleValue2, double doubleValue3) {
    if (doubleValue < doubleValue2) {
      return doubleValue2;
    } else {
      return doubleValue > doubleValue3 ? doubleValue3 : doubleValue;
    }
  }

  public static double getDouble(double doubleValue) {
    return MathHelper.getDouble7(doubleValue);
  }

  public static double getDouble(float floatValue) {
    return MathHelper.getDouble7(floatValue);
  }

  public static float createFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    return MathHelper.createFloat(
        MathHelper.createFloat(floatValue, floatValue2),
        MathHelper.createFloat(floatValue3, floatValue4));
  }

  public static float computeFloat(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    return MathHelper.computeFloat(
        MathHelper.computeFloat(floatValue, floatValue2),
        MathHelper.computeFloat(floatValue3, floatValue4));
  }

  public static int createInt(int intValue, int intValue2, int intValue3, int intValue4) {
    return MathHelper.computeInt(
        MathHelper.computeInt(intValue, intValue2), MathHelper.computeInt(intValue3, intValue4));
  }

  public static final boolean matchesFloat(float floatValue) {
    return (floatValue != floatValue);
  }

  public static final boolean matchesDouble(double doubleValue) {
    return (doubleValue != doubleValue);
  }

  public final float getFloat3() {
    return this.moduleManager.minecraftBridge.minecraftGameBridge.getFloat3();
  }

  public final float getFloat4() {
    return this.moduleManager.minecraftBridge.minecraftGameBridge.getFloat2();
  }

  public final void setFloat(float floatValue) {
    this.moduleManager.minecraftBridge.minecraftGameBridge.setFloat(floatValue);
  }

  public final void applyFloat(float floatValue) {
    this.moduleManager.minecraftBridge.minecraftGameBridge.applyFloat(
        computeFloat(floatValue, -90.0F, 90.0F));
  }

  public final Object readObject() {
    return this.moduleManager.minecraftBridge.minecraftGameBridge.createObject();
  }

  public final Object buildObject() {
    return this.moduleManager.minecraftBridge.minecraftGameBridge.computeObject();
  }

  public final Object findObject(Object value) {
    return this.moduleManager.minecraftBridge.minecraftGameBridge.getObject7(value);
  }

  public final Object fromObject(Object value) {
    return this.moduleManager.minecraftBridge.minecraftGameBridge.getObject8(value);
  }

  public final void execute12() {
    this.moduleManager.minecraftBridge.minecraftGameBridge.execute4();
  }

  public final boolean checkObject(Object value) {
    return this.moduleManager.minecraftBridge.minecraftGameBridge.containsObject(value);
  }

  public final boolean isValidObject(Object value) {
    return this.moduleManager.minecraftBridge.minecraftGameBridge.matchesObject2(value);
  }

  public static final float getFloat(Object value) {
    return ClientWorldEntitiesAccess.fromObject(value);
  }

  public static final float findFloat(Object value) {
    return BlockPosAccess.createFloat(value);
  }

  public static final float parseFloat(Object value) {
    return ClientWorldEntitiesAccess.parseFloat(value);
  }

  public static final void applyObject(Object value, float floatValue, float floatValue2) {
    ClientWorldEntitiesAccess.updateObject(value, floatValue, floatValue2);
  }

  public void execute5() {}

  public static int createInt(int intValue, int intValue2) {
    return intValue >= intValue2 ? intValue : intValue2;
  }

  public static long createLong(long longValue, long longValue2) {
    return longValue >= longValue2 ? longValue : longValue2;
  }

  public static int computeInt(int intValue, int intValue2) {
    return intValue <= intValue2 ? intValue : intValue2;
  }

  public static long computeLong(long longValue, long longValue2) {
    return longValue <= longValue2 ? longValue : longValue2;
  }

  public static double createDouble(double doubleValue, double doubleValue2) {
    return doubleValue <= doubleValue2 ? doubleValue : doubleValue2;
  }

  public static float createFloat(float floatValue, float floatValue2) {
    return floatValue <= floatValue2 ? floatValue : floatValue2;
  }

  public static int getInt(float floatValue) {
    return MathHelper.getInt(floatValue);
  }

  public static long getLong(double doubleValue) {
    return MathHelper.getLong(doubleValue);
  }

  public float fromFloat(float floatValue) {
    double doubleValue;
    double doubleValue2 =
        doubleValue =
            this.moduleManager.minecraftBridge.minecraftGameBridge.getDouble() * 0.6F + 0.2F;
    double product = doubleValue2 * doubleValue2 * doubleValue * 0.15;
    return (float) (MathHelper.getLong(floatValue / product) * product);
  }

  public float parseFloat(float floatValue) {
    double doubleValue;
    double doubleValue2 =
        doubleValue =
            this.moduleManager.minecraftBridge.minecraftGameBridge.getDouble() * 0.6F + 0.2F;
    double product = doubleValue2 * doubleValue2 * doubleValue * 0.15;
    return (float) (MathHelper.getLong(floatValue / product) * product);
  }

  public boolean matchesObject2(Object value) {
    return this.moduleManager.minecraftBridge.minecraftGameBridge.matchesObject5(value);
  }

  public int findInt(Object value) {
    return this.moduleManager.minecraftBridge.minecraftGameBridge.lookupInt(value);
  }

  public Object parseObject(Object value) {
    return this.moduleManager.minecraftBridge.minecraftGameBridge.getObject10(value);
  }

  public void applyObject(Object value, int intValue) {
    this.moduleManager.minecraftBridge.minecraftGameBridge.updateObject(value, intValue);
  }

  public long buildLong() {
    return this.moduleManager.minecraftBridge.gameWindowTimer.getLong();
  }

  public int computeInt() {
    return this.moduleManager.minecraftBridge.gameWindowTimer.buildInt();
  }

  public int getInt2() {
    return this.moduleManager.minecraftBridge.gameWindowTimer.createInt();
  }

  public float getFloat5() {
    return this.moduleManager.minecraftBridge.gameWindowTimer.getFloat();
  }

  public Object createObject() {
    return this.moduleManager.minecraftBridge.minecraftClientAccess.readObject();
  }

  public boolean matchesInt(int intValue, int intValue2, int intValue3, int intValue4) {
    return ((this.moduleManager.inventoryMove != null
            && this.moduleManager.inventoryMove.initialized
            && this.moduleManager.inventoryMove.inventoryMove.isActive())
        && (this.moduleManager.inventoryMove.matchesInt(
            intValue, intValue2, intValue3, intValue4)));
  }

  public void applyInt(int intValue, int intValue2, int intValue3, int intValue4) {
    MinecraftGameBridge minecraftGameBridge =
        this.moduleManager.minecraftBridge.minecraftGameBridge;
    Object value = this.moduleManager.minecraftBridge.minecraftClientAccess.readObject();
    minecraftGameBridge.applyObject(
        null, new InventoryClickTransaction(intValue, intValue2, intValue3, intValue4, value));
  }
}
