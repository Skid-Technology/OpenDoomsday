package com.doomsdayclient.mc.packet;

import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.entity.EquipmentSlotResolver;
import com.doomsdayclient.mc.physics.BoundingBoxAccess;
import com.doomsdayclient.mc.physics.Vec3dAccess;
import com.doomsdayclient.mc.world.ClientWorldAccess;
import com.doomsdayclient.text.StringTable;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import java.util.Iterator;
import net.minecraft.obf.MC_CLASS2D;
import net.minecraft.obf.MC_CLASS4A;
import net.minecraft.obf.MC_CLASS6G;
import net.minecraft.obf.MC_CLASS9D;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSQB;
import net.minecraft.obf.MC_CLASSRD;
import net.minecraft.obf.MC_CLASSSC;
import net.minecraft.obf.MC_CLASSVA;
import net.minecraft.obf.MC_CLASSZD;
import net.minecraft.obf.MC_CLASSZI;
import net.minecraft.obf.MC_CLASSaI;
import net.minecraft.obf.MC_CLASSbI;
import net.minecraft.obf.MC_CLASScI;
import net.minecraft.obf.MC_CLASSdI;
import net.minecraft.obf.MC_CLASSlD;
import net.minecraft.obf.MC_CLASSmB;
import net.minecraft.obf.MC_CLASSmF;
import net.minecraft.obf.MC_CLASSnC;
import net.minecraft.obf.MC_CLASSnE;
import net.minecraft.obf.MC_CLASSwF;

public abstract class AttackPacketAccess extends ClientWorldAccess {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();
  public byte[] bytes = new byte[128];

  @Override
  public boolean matchesObject15(Object value) {
    return (value == MC_CLASSRD.MC_FIELD4I);
  }

  @Override
  public double getDouble() {
    return (Double) this.mcAA.MC_FIELDxB.MC_METHOD0Q().MC_METHODpG();
  }

  @Override
  public boolean isActive4() {
    return (Boolean) this.mcAA.MC_FIELDxB.MC_METHOD$Q().MC_METHODpG();
  }

  @Override
  public Object createObject(
      Object clientboundBundlePacket, EquipmentSlotResolver equipmentSlotResolver) {
    if (clientboundBundlePacket instanceof MC_CLASSZI) {
      MC_CLASSZI clientboundBundlePacket2;
      Iterator iterator =
          (clientboundBundlePacket2 = (MC_CLASSZI) clientboundBundlePacket)
              .MC_METHOD_Q()
              .iterator();

      while (iterator.hasNext()) {
        Object item = iterator.next();
        if (equipmentSlotResolver.getObject(item) == null) {
          try {
            iterator.remove();
          } catch (Throwable exception) {
            ClientLog.applyThrowable(exception);
          }
        }
      }

      return clientboundBundlePacket2;
    } else {
      return equipmentSlotResolver.getObject(clientboundBundlePacket);
    }
  }

  @Override
  public void setString(String string) {
    if (string.length() > 0) {
      if (string.charAt(0) == '/') {
        string = string.substring(1);
      }

      this.mcAA.MC_FIELDWA.MC_FIELD4A.MC_METHODAR(string);
    }
  }

  @Override
  public float getFloat(Object entity) {
    return ((MC_CLASSVA) entity).MC_METHODBR();
  }

  @Override
  public boolean matchesObject13(Object entity) {
    return ((MC_CLASSVA) entity).MC_FIELD5I;
  }

  @Override
  public void updateObject(Object entity, boolean minorHorizontalCollision) {
    ((MC_CLASSVA) entity).MC_FIELD5I = minorHorizontalCollision;
  }

  @Override
  public Object getObject6(Object entity) {
    return ((MC_CLASSVA) entity).MC_METHODCR();
  }

  @Override
  public boolean matchesObject21(Object entity) {
    return ((MC_CLASSVA) entity).MC_METHODDR();
  }

  @Override
  public boolean isActive6() {
    return true;
  }

  @Override
  public boolean matchesObject(Object playerRideableJumping, Object value) {
    return ((MC_CLASS6G) playerRideableJumping).MC_METHODER();
  }

  @Override
  public int getInt11(Object playerRideableJumping) {
    return ((MC_CLASS6G) playerRideableJumping).MC_METHODFR();
  }

  @Override
  public boolean supportsObject(Object entity, Object minecraftValue2) {
    MC_CLASSVA entity2 = (MC_CLASSVA) entity;
    MC_CLASSMA minecraftValue = (MC_CLASSMA) minecraftValue2;
    MC_CLASSmB boundingBox = entity2.MC_METHODmB();
    MC_CLASSmB aabb =
        new MC_CLASSmB(
                minecraftValue.MC_METHODlC(),
                boundingBox.MC_FIELDfB,
                minecraftValue.MC_METHODnC(),
                minecraftValue.MC_METHODlC() + 1.0,
                boundingBox.MC_FIELDeB,
                minecraftValue.MC_METHODnC() + 1.0)
            .MC_METHODvN(1.0E-7);
    return this.mcAA.MC_FIELDiB.MC_METHODGR(entity2, aabb);
  }

  @Override
  public boolean matchesObject11(Object clientboundSoundPacket) {
    return (((MC_CLASSnE) clientboundSoundPacket)
        .MC_METHODHR()
        .MC_METHODJR(MC_CLASSbI.MC_FIELD6I.MC_METHODIR()));
  }

  @Override
  public abstract void applyObject(
      Object value,
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      float floatValue,
      float floatValue2,
      int intValue);

  @Override
  public int buildInt() {
    return (Integer) this.mcAA.MC_FIELDxB.MC_METHODlO().MC_METHODpG();
  }

  @Override
  public int createInt() {
    return super.moduleManager.clientSessionStateAdapter.memberAccessorBase37.readInt(
        this.mcAA.MC_METHODEK());
  }

  @Override
  public boolean isActive2() {
    return (Boolean) this.mcAA.MC_FIELDxB.MC_METHODKR().MC_METHODpG();
  }

  @Override
  public boolean isActive3() {
    return (Boolean) this.mcAA.MC_FIELDxB.MC_METHODLR().MC_METHODpG();
  }

  @Override
  public float createFloat() {
    return ((Double) this.mcAA.MC_FIELDxB.MC_METHODMR().MC_METHODpG()).floatValue();
  }

  @Override
  public int getInt5(Object value) {
    ByteBuf byteBuf;
    (byteBuf = Unpooled.copiedBuffer(this.bytes)).resetWriterIndex();
    byteBuf.resetReaderIndex();
    MC_CLASS9D friendlyByteBuf = new MC_CLASS9D(byteBuf);
    super.moduleManager.minecraftBridge.minecraftGameBridge.writeObject(friendlyByteBuf, value);
    friendlyByteBuf.MC_METHOD9G();
    return friendlyByteBuf.MC_METHOD9G();
  }

  @Override
  public void applyString(String text) {
    ((MC_CLASSnC) Vec3dAccess.getObject14())
        .MC_METHODPR(MC_CLASSQB.MC_METHODNR().MC_METHODOR(text));
  }

  @Override
  public boolean matchesObject26(Object value) {
    return value instanceof MC_CLASS2D;
  }

  @Override
  public boolean matchesObject7(Object value) {
    return value instanceof MC_CLASScI;
  }

  @Override
  public Object getObject4(Object guiMessage) {
    return ((MC_CLASSmF) guiMessage).MC_METHODQR();
  }

  @Override
  public boolean matchesObject5(Object value) {
    if (value instanceof MC_CLASS4A) {
      return (this.getInt5(value) == 1);
    } else {
      return false;
    }
  }

  @Override
  public int lookupInt(Object value) {
    if (value instanceof MC_CLASS4A) {
      return super.moduleManager.clientSessionStateAdapter.memberAccessorBase22.readInt(value);
    } else {
      throw new ClientRuntimeException(StringTable.STR_NOT_ATTACK_PACKET);
    }
  }

  @Override
  public void applyFloat(float floatValue, float floatValue2) {
    this.mcAA.MC_FIELDWA.MC_METHODRR(
        (MC_CLASSaI) MC_CLASSbI.MC_FIELD7I.MC_METHODyO(), floatValue, floatValue2);
  }

  @Override
  public int getInt3(Object clientboundDamageEventPacket) {
    return ((MC_CLASSwF) clientboundDamageEventPacket).MC_METHODSK();
  }

  @Override
  public int getInt12(Object clientboundDamageEventPacket) {
    return ((MC_CLASSwF) clientboundDamageEventPacket).MC_METHODSR();
  }

  @Override
  public boolean matchesObject6(Object value) {
    return value instanceof MC_CLASSwF;
  }

  @Override
  public int getInt7(Object clientboundBlockChangedAckPacket) {
    return ((MC_CLASSdI) clientboundBlockChangedAckPacket).MC_METHODTR();
  }

  @Override
  public boolean matchesObject18(Object value) {
    return value instanceof MC_CLASSdI;
  }

  @Override
  public int getInt6(Object serverboundPlayerActionPacket) {
    if (serverboundPlayerActionPacket instanceof MC_CLASSlD) {
      return ((MC_CLASSlD) serverboundPlayerActionPacket).MC_METHODUR();
    } else if (serverboundPlayerActionPacket instanceof MC_CLASSZD) {
      return BoundingBoxAccess.getInt5(serverboundPlayerActionPacket);
    } else {
      return serverboundPlayerActionPacket instanceof MC_CLASSSC
          ? BoundingBoxAccess.getInt4(serverboundPlayerActionPacket)
          : 0;
    }
  }

  @Override
  public boolean matchesObject17(Object value) {
    if (value instanceof MC_CLASSlD) {
      return true;
    } else if (value instanceof MC_CLASSZD) {
      return true;
    } else {
      return (value instanceof MC_CLASSSC);
    }
  }

  @Override
  public int readInt() {
    return MC_CLASSAA.MC_METHODuA().MC_METHODVR();
  }
}
