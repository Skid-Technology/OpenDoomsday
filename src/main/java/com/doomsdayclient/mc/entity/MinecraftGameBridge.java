package com.doomsdayclient.mc.entity;

import com.doomsdayclient.ClientConfig;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.command.chat.ChatScreenProxy;
import com.doomsdayclient.exception.ClientIllegalArgumentException;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.VersionedAccessor;
import com.doomsdayclient.mc.combat.DamageSourceAccess;
import com.doomsdayclient.mc.combat.DamageSourceAccess1_21;
import com.doomsdayclient.mc.combat.DamageSourceAccess1_21_2;
import com.doomsdayclient.mc.combat.DamageSourceAccess1_21_4;
import com.doomsdayclient.mc.combat.DamageSourceAccess1_21_5;
import com.doomsdayclient.mc.combat.DamageSourceAccess1_21_6;
import com.doomsdayclient.mc.inventory.InventoryClickTransaction;
import com.doomsdayclient.mc.packet.AttackPacketAccess;
import com.doomsdayclient.mc.packet.AttackPacketAccess1_20;
import com.doomsdayclient.mc.packet.AttackPacketAccess1_20_2;
import com.doomsdayclient.mc.packet.AttackPacketAccess1_20_3;
import com.doomsdayclient.mc.packet.AttackPacketAccess1_20_5;
import com.doomsdayclient.mc.world.ClientWorldAccess;
import com.doomsdayclient.mc.world.ClientWorldAccess1_17;
import com.doomsdayclient.mc.world.ClientWorldAccess1_18;
import com.doomsdayclient.mc.world.ClientWorldAccess1_19;
import com.doomsdayclient.mc.world.ClientWorldAccess1_19_3;
import com.doomsdayclient.mc.world.ClientWorldAccess1_19_4;
import com.doomsdayclient.mc.world.WorldHudRenderAccess;
import com.doomsdayclient.mc.world.WorldHudRenderAccess1_21_11;
import com.doomsdayclient.mc.world.WorldHudRenderAccess1_21_9;
import com.doomsdayclient.mc.world.WorldHudRenderAccess26_1;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.platform.probe.ProbeUtil;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastHashMap;
import java.util.Map;

public abstract class MinecraftGameBridge extends VersionedAccessor {
  public static MinecraftGameBridge minecraftGameBridge;
  public static ProbeUtil probeUtil = new ProbeUtil();
  public boolean enabled;

  public static MinecraftGameBridge getMinecraftGameBridg() {
    try {
      MinecraftVersion minecraftVersion = MinecraftVersion.minecraftVersion;
      MinecraftGameBridge minecraftGameBridge2 = null;
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_8_9)) {
        minecraftGameBridge2 =
            (MinecraftGameBridge) Reflector.getObject(ContainerInventoryAccess1_8_9.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, minecraftVersion, MinecraftVersion.V1_9_4)) {
        minecraftGameBridge2 =
            (MinecraftGameBridge) Reflector.getObject(PlayerProfileAccess1_9.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_10, minecraftVersion, MinecraftVersion.V1_10_2)) {
        minecraftGameBridge2 =
            (MinecraftGameBridge) Reflector.getObject(PlayerProfileAccess1_10.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_11, minecraftVersion, MinecraftVersion.V1_11_2)) {
        minecraftGameBridge2 =
            (MinecraftGameBridge) Reflector.getObject(PlayerProfileAccess1_11.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_12, minecraftVersion, MinecraftVersion.V1_12_2)) {
        minecraftGameBridge2 =
            (MinecraftGameBridge) Reflector.getObject(PlayerProfileAccess1_12.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, minecraftVersion, MinecraftVersion.V1_13)) {
        minecraftGameBridge2 =
            (MinecraftGameBridge) Reflector.getObject(EntityDataAccess1_13.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13_1, minecraftVersion, MinecraftVersion.V1_13_2)) {
        minecraftGameBridge2 =
            (MinecraftGameBridge) Reflector.getObject(EntityDataAccess1_13_1.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, minecraftVersion, MinecraftVersion.V1_14_4)) {
        minecraftGameBridge2 =
            (MinecraftGameBridge) Reflector.getObject(AbstractEntityDataAccess1_14.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_15, minecraftVersion, MinecraftVersion.V1_15_2)) {
        minecraftGameBridge2 =
            (MinecraftGameBridge) Reflector.getObject(AbstractEntityDataAccess1_15.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_16, minecraftVersion, MinecraftVersion.V1_16_1)) {
        minecraftGameBridge2 =
            (MinecraftGameBridge) Reflector.getObject(AbstractEntityDataAccess1_16.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_16_2, minecraftVersion, MinecraftVersion.V1_16_5)) {
        minecraftGameBridge2 = (MinecraftGameBridge) Reflector.getObject(MinecraftGame1_16_2.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V1_17_1)) {
        minecraftGameBridge2 =
            (MinecraftGameBridge) Reflector.getObject(ClientWorldAccess1_17.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_18, minecraftVersion, MinecraftVersion.V1_18_2)) {
        minecraftGameBridge2 =
            (MinecraftGameBridge) Reflector.getObject(ClientWorldAccess1_18.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19, minecraftVersion, MinecraftVersion.V1_19)) {
        minecraftGameBridge2 =
            (MinecraftGameBridge) Reflector.getObject(ClientWorldAccess1_19.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19_1, minecraftVersion, MinecraftVersion.V1_19_2)) {
        minecraftGameBridge2 = (MinecraftGameBridge) Reflector.getObject(MinecraftGame1_19_1.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19_3, minecraftVersion, MinecraftVersion.V1_19_3)) {
        minecraftGameBridge2 =
            (MinecraftGameBridge) Reflector.getObject(ClientWorldAccess1_19_3.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19_4, minecraftVersion, MinecraftVersion.V1_19_4)) {
        minecraftGameBridge2 =
            (MinecraftGameBridge) Reflector.getObject(ClientWorldAccess1_19_4.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_20, minecraftVersion, MinecraftVersion.V1_20_1)) {
        initialize();
        minecraftGameBridge2 =
            (MinecraftGameBridge) Reflector.getObject(AttackPacketAccess1_20.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_20_2, minecraftVersion, MinecraftVersion.V1_20_2)) {
        initialize();
        minecraftGameBridge2 =
            (MinecraftGameBridge) Reflector.getObject(AttackPacketAccess1_20_2.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_20_3, minecraftVersion, MinecraftVersion.V1_20_4)) {
        initialize();
        minecraftGameBridge2 =
            (MinecraftGameBridge) Reflector.getObject(AttackPacketAccess1_20_3.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_20_5, minecraftVersion, MinecraftVersion.V1_20_6)) {
        initialize();
        minecraftGameBridge2 =
            (MinecraftGameBridge) Reflector.getObject(AttackPacketAccess1_20_5.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21, minecraftVersion, MinecraftVersion.V1_21_1)) {
        resetState();
        minecraftGameBridge2 =
            (MinecraftGameBridge) Reflector.getObject(DamageSourceAccess1_21.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_2, minecraftVersion, MinecraftVersion.V1_21_3)) {
        resetState();
        minecraftGameBridge2 =
            (MinecraftGameBridge) Reflector.getObject(DamageSourceAccess1_21_2.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_4, minecraftVersion, MinecraftVersion.V1_21_4)) {
        resetState();
        minecraftGameBridge2 =
            (MinecraftGameBridge) Reflector.getObject(DamageSourceAccess1_21_4.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_5, minecraftVersion, MinecraftVersion.V1_21_5)) {
        resetState();
        minecraftGameBridge2 =
            (MinecraftGameBridge) Reflector.getObject(DamageSourceAccess1_21_5.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_6, minecraftVersion, MinecraftVersion.V1_21_8)) {
        resetState();
        minecraftGameBridge2 =
            (MinecraftGameBridge) Reflector.getObject(DamageSourceAccess1_21_6.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_9, minecraftVersion, MinecraftVersion.V1_21_10)) {
        cleanup();
        minecraftGameBridge2 =
            (MinecraftGameBridge) Reflector.getObject(WorldHudRenderAccess1_21_9.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_11, minecraftVersion, MinecraftVersion.V1_21_11)) {
        cleanup();
        minecraftGameBridge2 =
            (MinecraftGameBridge) Reflector.getObject(WorldHudRenderAccess1_21_11.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V26_1, minecraftVersion, MinecraftVersion.V26_3)) {
        cleanup();
        minecraftGameBridge2 =
            (MinecraftGameBridge) Reflector.getObject(WorldHudRenderAccess26_1.class);
      }

      minecraftGameBridge = minecraftGameBridge2;
      return minecraftGameBridge2;
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(MinecraftGameBridge.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  private static void initialize() {
    Reflector.setClassRef(ClientWorldAccess.class);
    Reflector.setClassRef(AttackPacketAccess.class);
  }

  private static void resetState() {
    initialize();
    Reflector.setClassRef(DamageSourceAccess.class);
  }

  private static void cleanup() {
    resetState();
    Reflector.setClassRef(WorldHudRenderAccess.class);
  }

  public abstract int getInt4(Object value);

  public abstract void refresh();

  public abstract int getInt();

  public abstract void setInt(int intValue);

  public abstract boolean canRun();

  public abstract void setBoolean(boolean booleanValue);

  public abstract boolean matchesObject10(Object value);

  public abstract void execute4();

  public final int getInt3() {
    if (this.isReady()) {
      return 0;
    } else if (this.isValid()) {
      return 1;
    } else {
      return this.isSupported() ? 2 : -1;
    }
  }

  public abstract boolean isValid();

  public abstract boolean isReady();

  public abstract boolean isSupported();

  public abstract Object getObject5(Object value);

  public abstract boolean matchesObject8(Object value);

  public abstract Object buildObject();

  public abstract void applyObject(Object value, boolean flag);

  public String findString(Object value) {
    return null;
  }

  public boolean matchesObject19(Object value) {
    return false;
  }

  public abstract float createFloat(Object value, Object value2, Object value3);

  public abstract float getFloat();

  public abstract Object createObject();

  public abstract Object getObject7(Object value);

  public abstract Object getObject8(Object value);

  public abstract Object computeObject();

  public abstract Object getObject9(Object value);

  public abstract void applyInt(int intValue, Object value);

  public abstract boolean isActive();

  public abstract float getFloat(Object value);

  public abstract void applyObject(Object value, float floatValue);

  public final double getDouble(double doubleValue) {
    if (!(doubleValue > 2.91)) {
      return doubleValue;
    } else {
      double doubleValue2 = doubleValue;
      if (doubleValue >= 3.0 && doubleValue <= 3.3) {
        doubleValue2 = doubleValue * 0.9;
      } else if (doubleValue > 3.3 && doubleValue <= 3.6) {
        doubleValue2 = doubleValue * 0.83;
      } else if (doubleValue > 3.6) {
        doubleValue2 = 2.89 + probeUtil.getDouble() / 10.0;
      }

      if (doubleValue2 > 2.91) {
        doubleValue2 = 2.91 + probeUtil.getFloat() / 40.0F;
      }

      return doubleValue2;
    }
  }

  public void applyObject(Object value, float floatValue, boolean flag) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public boolean matchesObject13(Object value) {
    return false;
  }

  public void updateObject(Object value, boolean flag) {}

  public Object getObject6(Object value) {
    return null;
  }

  public boolean isActive6() {
    return false;
  }

  public boolean matchesObject21(Object value) {
    return false;
  }

  public boolean matchesObject(Object value, Object value2) {
    return false;
  }

  public boolean matchesObject22(Object value) {
    return false;
  }

  public boolean matchesObject23(Object value) {
    return false;
  }

  public float findFloat(Object value) {
    return 1.0F;
  }

  public int getInt(Object value) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public boolean containsObject(Object value) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public boolean checkObject(Object value) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public boolean isValidObject(Object value) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public boolean matchesObject2(Object value) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public int getInt11(Object value) {
    return 0;
  }

  public boolean supportsObject(Object value, Object value2) {
    return false;
  }

  public void execute5() {}

  public float computeFloat() {
    return 1.0F;
  }

  public int createInt(Object value, int intValue) {
    return 0;
  }

  public boolean matchesObject11(Object value) {
    return false;
  }

  public void applyObject(
      Object value,
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      float floatValue,
      float floatValue2,
      int intValue) {}

  public int computeInt(Object value, int intValue) {
    return 0;
  }

  public int buildInt() {
    return 0;
  }

  public void updateObject(Object value, Object value2) {}

  public int createInt() {
    return 0;
  }

  public String getString(Object value) {
    return null;
  }

  public Object lookupObject(Object value) {
    return null;
  }

  public boolean matchesObject15(Object value) {
    return false;
  }

  public Object getObject4(Object value) {
    return null;
  }

  public Object createObject(Object value, Object value2) {
    return null;
  }

  public boolean matchesObject16(Object value) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public boolean isActive2() {
    return false;
  }

  public boolean isActive3() {
    return false;
  }

  public float createFloat() {
    return 1.0F;
  }

  public double getDouble() {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public Object getObject14(Object value) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public Object getObject15(Object value) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public boolean isActive4() {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public abstract int parseInt(Object value);

  public static int getInt13(Object value) {
    if (minecraftGameBridge == null) {
      minecraftGameBridge = getMinecraftGameBridg();
    }

    return minecraftGameBridge.parseInt(value);
  }

  public Object getObject16(Object value) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public float readFloat() {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public void onUpdate() {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public Object readObject() {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public void setString(String string) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public abstract Object getObject2();

  public abstract Object getObject3();

  public abstract Object getObject4();

  public abstract Object getObject5();

  public abstract void setObject3(Object object3);

  public abstract boolean matchesObject(Object value, boolean flag);

  public void dispatch() {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public void update() {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public void execute2() {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public void applyObject(Object value, int intValue) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public abstract Object getObject10(Object value);

  public abstract int lookupInt(Object value);

  public abstract void updateObject(Object value, int intValue);

  public abstract boolean matchesObject5(Object value);

  public abstract boolean matchesObject6(Object value);

  public boolean matchesObject17(Object value) {
    return false;
  }

  public int getInt6(Object value) {
    return 0;
  }

  public abstract boolean matchesObject3(Object value);

  public abstract boolean matchesObject(Object value);

  public boolean matchesObject18(Object value) {
    return false;
  }

  public int getInt7(Object value) {
    return 0;
  }

  public abstract int getInt3(Object value);

  public int getInt12(Object value) {
    return -1;
  }

  public int getInt5(Object value) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public void writeObject(Object value, Object value2) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public int getInt2(Object value) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public void applyDouble(double doubleValue, double doubleValue2, double doubleValue3) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public Object computeObject(Object value, Object value2) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public abstract void execute3();

  public boolean matchesObject20(Object value) {
    return false;
  }

  public boolean matchesObject12(Object value) {
    return false;
  }

  public boolean matchesObject9(Object value) {
    return false;
  }

  public boolean matchesObject24(Object value) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public void applyString(String text) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public Object findObject(Object value, Object value2) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public Object createObject(Object value, float floatValue, float floatValue2) {
    return null;
  }

  public Object getObject12(Object value) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public int getInt8(Object value) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public Object getObject11(Object value) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public Object createObject(Object value, Object value2, Object value3, Object value4) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public Object getObject6() {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public double getDouble(Object value) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public int createInt(int intValue, Object value) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public void applyEntityVelocityCons(EntityVelocityConsumer entityVelocityConsumer, Object value) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public double createDouble(float floatValue, Object value, float floatValue2, float floatValue3) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public int createInt(Object value, Object value2) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public boolean matchesObject(Object value, int intValue) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public boolean isActive5() {
    return false;
  }

  public void applyObject(Object value, FastHashMap fastHashMap) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public float createFloat(Object value, Object value2) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public abstract InventoryClickTransaction getInventoryClickTran(Object value);

  public static void setInventoryClickTran(InventoryClickTransaction inventoryClickTran) {
    if (minecraftGameBridge == null) {
      minecraftGameBridge = getMinecraftGameBridg();
    }

    minecraftGameBridge.applyObject(null, inventoryClickTran);
  }

  public abstract void applyFloat(float floatValue, float floatValue2);

  public static void updateFloat(float floatValue, float floatValue2) {
    if (minecraftGameBridge == null) {
      minecraftGameBridge = getMinecraftGameBridg();
    }

    minecraftGameBridge.applyFloat(floatValue, floatValue2);
  }

  public abstract void applyObject(
      Object value, InventoryClickTransaction inventoryClickTransaction);

  public Object createObject(Object value, EquipmentSlotResolver equipmentSlotResolver) {
    return equipmentSlotResolver.getObject(value);
  }

  public static Object computeObject(Object value, EquipmentSlotResolver equipmentSlotResolver) {
    if (minecraftGameBridge == null) {
      minecraftGameBridge = getMinecraftGameBridg();
    }

    return minecraftGameBridge.createObject(value, equipmentSlotResolver);
  }

  public abstract void tick();

  public abstract void execute6();

  public abstract void execute7();

  public abstract int getInt2();

  public final boolean isActive7() {
    return (super.moduleManager.noHitDelay != null
        && super.moduleManager.noHitDelay.noHitDelay.isActive());
  }

  public final boolean isActive8() {
    if (ClientConfig.enabled9) {
      return true;
    } else {
      return (super.moduleManager.noHitDelay != null && super.moduleManager.noHitDelay.initialized);
    }
  }

  public final boolean isActive9() {
    return (!(ClientConfig.enabled9));
  }

  public abstract void applyObject(Object value);

  public boolean matchesObject25(Object value) {
    return false;
  }

  public boolean matchesObject29(Object value) {
    return false;
  }

  public double parseDouble(Object value) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public double createDouble(Object value) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public Object getObject(Map entries) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public double findDouble(Object value) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public Object getObject2(Object value) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public Object getObject13(Object value) {
    return null;
  }

  public float buildFloat() {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public double lookupDouble(Object value) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public int findInt(Object value) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public abstract int getInt9(Object value);

  public abstract int getInt10(Object value);

  public static double getDouble2(Object value) {
    if (minecraftGameBridge == null) {
      minecraftGameBridge = getMinecraftGameBridg();
    }

    return minecraftGameBridge.findDouble(value);
  }

  public static double getDouble3(Object value) {
    if (minecraftGameBridge == null) {
      minecraftGameBridge = getMinecraftGameBridg();
    }

    return minecraftGameBridge.lookupDouble(value);
  }

  public static int getInt4() {
    if (minecraftGameBridge == null) {
      minecraftGameBridge = getMinecraftGameBridg();
    }

    return minecraftGameBridge.readInt();
  }

  public abstract int readInt();

  public static double getDouble4(Object value) {
    if (minecraftGameBridge == null) {
      minecraftGameBridge = getMinecraftGameBridg();
    }

    return minecraftGameBridge.getDouble(value);
  }

  public boolean matchesObject14(Object value) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public static boolean matchesObject30(Object value) {
    if (minecraftGameBridge == null) {
      minecraftGameBridge = getMinecraftGameBridg();
    }

    return minecraftGameBridge.matchesObject14(value);
  }

  public abstract boolean matchesObject4(Object value);

  public abstract int createInt(Object value);

  public static boolean matchesObject31(Object value) {
    if (minecraftGameBridge == null) {
      minecraftGameBridge = getMinecraftGameBridg();
    }

    return (!(minecraftGameBridge == null) && (minecraftGameBridge.matchesObject4(value)));
  }

  @Deprecated
  public abstract boolean supportsObject(Object value);

  public static boolean matchesObject32(Object value) {
    if (minecraftGameBridge == null) {
      minecraftGameBridge = getMinecraftGameBridg();
    }

    return minecraftGameBridge.supportsObject(value);
  }

  public abstract void setObject4(Object object4);

  public static boolean matchesObject33(Object value) {
    if (minecraftGameBridge == null) {
      minecraftGameBridge = getMinecraftGameBridg();
    }

    return minecraftGameBridge.matchesObject26(value);
  }

  public boolean matchesObject26(Object value) {
    return false;
  }

  public static boolean supportsObject(Object value, int intValue) {
    if (minecraftGameBridge == null) {
      minecraftGameBridge = getMinecraftGameBridg();
    }

    return minecraftGameBridge.matchesObject(value, intValue);
  }

  public static int computeInt(Object value, Object value2) {
    if (minecraftGameBridge == null) {
      minecraftGameBridge = getMinecraftGameBridg();
    }

    return minecraftGameBridge.createInt(value, value2);
  }

  public static void updateObject(Object value, FastHashMap fastHashMap) {
    if (minecraftGameBridge == null) {
      minecraftGameBridge = getMinecraftGameBridg();
    }

    minecraftGameBridge.applyObject(value, fastHashMap);
  }

  public static boolean matchesObject34(Object value) {
    if (minecraftGameBridge == null) {
      minecraftGameBridge = getMinecraftGameBridg();
    }

    return minecraftGameBridge.matchesObject28(value);
  }

  public boolean matchesObject27(Object value) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public boolean matchesObject28(Object value) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public static Object getObject17(Object value) {
    if (minecraftGameBridge == null) {
      minecraftGameBridge = getMinecraftGameBridg();
    }

    return minecraftGameBridge.createObject(value);
  }

  public abstract Object createObject(Object value);

  public static double computeDouble(
      float floatValue, Object value, float floatValue2, float floatValue3) {
    if (minecraftGameBridge == null) {
      minecraftGameBridge = getMinecraftGameBridg();
    }

    return minecraftGameBridge.createDouble(floatValue, value, floatValue2, floatValue3);
  }

  public static void initialize2() {
    if (minecraftGameBridge == null) {
      minecraftGameBridge = getMinecraftGameBridg();
    }

    minecraftGameBridge.onUpdate();
  }

  public static void initialize3() {
    if (minecraftGameBridge == null) {
      minecraftGameBridge = getMinecraftGameBridg();
    }

    minecraftGameBridge.dispatch();
  }

  public static void initialize4() {
    if (minecraftGameBridge == null) {
      minecraftGameBridge = getMinecraftGameBridg();
    }

    minecraftGameBridge.execute2();
  }

  public static void initialize5() {
    if (minecraftGameBridge == null) {
      minecraftGameBridge = getMinecraftGameBridg();
    }

    minecraftGameBridge.update();
  }

  public static int computeInt(int intValue, Object value) {
    if (minecraftGameBridge == null) {
      minecraftGameBridge = getMinecraftGameBridg();
    }

    return minecraftGameBridge.createInt(intValue, value);
  }

  public static int getInt5() {
    if (minecraftGameBridge == null) {
      minecraftGameBridge = getMinecraftGameBridg();
    }

    return minecraftGameBridge.buildInt();
  }

  public static int getInt6() {
    if (minecraftGameBridge == null) {
      minecraftGameBridge = getMinecraftGameBridg();
    }

    return minecraftGameBridge.createInt();
  }

  public static Object getObject18(Object value) {
    if (minecraftGameBridge == null) {
      minecraftGameBridge = getMinecraftGameBridg();
    }

    return minecraftGameBridge.getObject2(value);
  }

  public static int getInt14(Object value) {
    if (minecraftGameBridge == null) {
      minecraftGameBridge = getMinecraftGameBridg();
    }

    return minecraftGameBridge.getInt2(value);
  }

  public static int getInt7() {
    if (minecraftGameBridge == null) {
      minecraftGameBridge = getMinecraftGameBridg();
    }

    return minecraftGameBridge.computeInt();
  }

  public static int computeInt(
      Object value, Object value2, String text, int intValue, int intValue2) {
    if (minecraftGameBridge == null) {
      minecraftGameBridge = getMinecraftGameBridg();
    }

    return minecraftGameBridge.createInt(value, value2, text, intValue, intValue2);
  }

  public int createInt(Object value, Object value2, String text, int intValue, int intValue2) {
    return 0;
  }

  public abstract int computeInt();

  public static void writeObject(Object value, int intValue) {
    if (minecraftGameBridge == null) {
      minecraftGameBridge = getMinecraftGameBridg();
    }

    minecraftGameBridge.applyObject(value, intValue);
  }

  public Object getObject(Object value) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public Object findObject(Object value) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public Object fromObject(Object value) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public Object parseObject(Object value) {
    throw new ClientIllegalArgumentException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public static Object getObject7() {
    if (minecraftGameBridge == null) {
      minecraftGameBridge = getMinecraftGameBridg();
    }

    return minecraftGameBridge.getObject();
  }

  public static void setObject5(Object object5) {
    if (minecraftGameBridge == null) {
      minecraftGameBridge = getMinecraftGameBridg();
    }

    minecraftGameBridge.setObject(object5);
  }

  public static void setObject6(Object object6) {
    if (minecraftGameBridge == null) {
      minecraftGameBridge = getMinecraftGameBridg();
    }

    minecraftGameBridge.onObject(object6);
  }

  public static void setObject7(Object object7) {
    if (minecraftGameBridge == null) {
      minecraftGameBridge = getMinecraftGameBridg();
    }

    minecraftGameBridge.writeObject(object7);
  }

  public static void updateObject(
      Object value, float floatValue, float floatValue2, float floatValue3) {
    if (minecraftGameBridge == null) {
      minecraftGameBridge = getMinecraftGameBridg();
    }

    minecraftGameBridge.applyObject(value, floatValue, floatValue2, floatValue3);
  }

  public static void updateObject(
      Object value, double doubleValue, double doubleValue2, double doubleValue3) {
    if (minecraftGameBridge == null) {
      minecraftGameBridge = getMinecraftGameBridg();
    }

    minecraftGameBridge.applyObject(value, doubleValue, doubleValue2, doubleValue3);
  }

  public static boolean matchesObject35(Object value) {
    if (minecraftGameBridge == null) {
      minecraftGameBridge = getMinecraftGameBridg();
    }

    return minecraftGameBridge.matchesObject7(value);
  }

  public static void initialize6() {
    if (minecraftGameBridge == null) {
      minecraftGameBridge = getMinecraftGameBridg();
    }

    minecraftGameBridge.execute();
  }

  public static void setObject8(Object object8) {
    if (minecraftGameBridge == null) {
      minecraftGameBridge = getMinecraftGameBridg();
    }

    minecraftGameBridge.setObject2(object8);
  }

  public void setObject2(Object object2) {}

  public abstract boolean matchesObject7(Object value);

  public abstract void onObject(Object value);

  public abstract void writeObject(Object value);

  public abstract void applyObject(
      Object value, float floatValue, float floatValue2, float floatValue3);

  public abstract void applyObject(
      Object value, double doubleValue, double doubleValue2, double doubleValue3);

  public abstract Object getObject();

  public abstract void setObject(Object object);

  public abstract void execute();

  public abstract float getFloat2();

  public abstract float getFloat3();

  public abstract void setFloat(float floatValue);

  public abstract void applyFloat(float floatValue);

  public abstract void applyObject(Object value, Object value2);

  public abstract void updateObject(Object value);

  public Object getObject3(Object value) {
    return null;
  }

  public ChatScreenProxy createChatScreenProxy(
      Object value, String text, Object value2, Object value3, ModuleManager moduleManager2) {
    return null;
  }

  public ChatScreenProxy createChatScreenProxy(
      ProtectedString text, Object value, ModuleManager moduleManager2) {
    return null;
  }

  public ChatScreenProxy createChatScreenProxy(
      Object value, Object value2, ModuleManager moduleManager2) {
    return null;
  }
}
