package com.doomsdayclient.mc.client;

import com.doomsdayclient.cloud.packet.ServerJoinPacket;
import com.doomsdayclient.module.helper.MovementStateAdapter;
import com.doomsdayclient.platform.probe.ClientProfileProbe;
import com.doomsdayclient.platform.probe.InetSocketAddressProbe;
import com.doomsdayclient.platform.probe.ProbeUtil;
import com.doomsdayclient.platform.probe.StringCharProbe;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.math.MathHelper;
import net.minecraft.obf.MC_CLASS.D;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSrA;
import net.minecraft.obf.MC_CLASSrB;

public class ServerBrand1_13 extends ServerBrandProvider {
  @Override
  public void update() {
    MC_CLASSAA instance = MC_CLASSAA.MC_METHODAA();
    if (!clientProfileProbe3.matchesObject(instance.MC_FIELDAA)
        || instance.MC_FIELDAA != null && index != instance.MC_FIELDAA.MC_METHODjA()) {
      MovementStateAdapter movementStateAdapter = super.moduleManager.movementStateAdapter;
      if (super.moduleManager.movementStateAdapter == null) {
        return;
      }

      clientProfileProbe3 = new ClientProfileProbe(instance.MC_FIELDAA);
      Object value;
      if ((value = movementStateAdapter.methodInvoker4.getObject(instance)) == null) {
        if (instance.MC_FIELDAA == null) {
          ServerJoinPacket serverJoinPacket =
              new ServerJoinPacket(super.moduleManager.doomsDay.clientProfileProbe);
          super.moduleManager.update();
          clientProfileProbe4 = new ClientProfileProbe(null);
          serverJoinPacket.setInt(new ProbeUtil().findInt(1000));
        }

        clientProfileProbe2 = new ClientProfileProbe(null);
      } else {
        clientProfileProbe2 = new ClientProfileProbe(value);
      }

      if (instance.MC_FIELDAA != null) {
        int size2;
        index = size2 = instance.MC_FIELDAA.MC_METHODjA();
        Object value2 = null;
        if (value != null
            && (value2 = movementStateAdapter.memberAccessorBase37.readObject(value)) == null) {
          return;
        }

        Object bytes;
        if ((bytes = movementStateAdapter.memberAccessorBase38.readObject(instance.MC_FIELDAA))
            == null) {
          return;
        }

        if ((bytes = movementStateAdapter.methodInvoker5.getObject(bytes)) == null) {
          return;
        }

        InetSocketAddressProbe inetSocketAddressProbe = null;
        clientProfileProbe = new ClientProfileProbe(bytes);
        if (value != null) {
          if ((value = movementStateAdapter.methodInvoker6.getObject(bytes)) == null) {
            return;
          }

          if (InetSocketAddressProbe.matchesObject(value)) {
            inetSocketAddressProbe = new InetSocketAddressProbe(value);
          }
        }

        ProtectedString serverName;
        if (value2 == null) {
          serverName = StringTable.STR_SP;
        } else {
          serverName = new ProtectedString(new StringCharProbe(value2));
        }

        if ((serverName = serverName.append()).containsProtectedString(StringTable.STR_25565)) {
          serverName = serverName.append(0, serverName.getInt() - 6);
        }

        int count2 = inetSocketAddressProbe == null ? 0 : inetSocketAddressProbe.getInt();
        bytes =
            inetSocketAddressProbe == null
                ? null
                : inetSocketAddressProbe.getInetAddressProbe().getByteArray();
        Object protectedString3;
        if ((protectedString3 = movementStateAdapter.methodInvoker7.getObject(instance.MC_FIELDAA))
            == null) {
          return;
        }

        if ((protectedString3 = movementStateAdapter.methodInvoker8.getObject(protectedString3))
            == null) {
          return;
        }

        ProtectedString protectedString2 =
            super.moduleManager.minecraftBridge.minecraftClientAccess.getProtectedString();
        protectedString3 = new ProtectedString(new StringCharProbe(protectedString3));
        ServerJoinPacket serverJoinPacket2;
        (serverJoinPacket2 = new ServerJoinPacket(super.moduleManager.doomsDay.clientProfileProbe))
                .protectedString =
            serverName;
        serverJoinPacket2.count = count2;
        serverJoinPacket2.bytes = (byte[]) bytes;
        serverJoinPacket2.protectedString2 = protectedString2;
        serverJoinPacket2.protectedString3 = (ProtectedString) protectedString3;
        serverJoinPacket2.size = size2;
        if (!clientProfileProbe4.matchesObject(serverName)) {
          ;
        }

        serverJoinPacket2.setInt(1000 + new ProbeUtil().findInt(7500));
      }
    }
  }

  @Override
  public void applyObject(Object value, Object positionPacket2) {
    MC_CLASSAA instance;
    if ((instance = MC_CLASSAA.MC_METHODAA()).MC_METHODpI() != null) {
      if (instance.MC_FIELDnA == null
          || instance.MC_FIELDnA.MC_METHODfI() == null
          || !instance.MC_FIELDnA.MC_METHODfI().MC_METHODgI()) {
        if (instance.MC_FIELDAA != null && value == instance.MC_FIELDAA.MC_FIELDqA.MC_METHOD9A()) {
          if (positionPacket2 instanceof MC_CLASSrA) {
            MC_CLASSrA positionPacket = (MC_CLASSrA) positionPacket2;
            double difference = super.y - positionPacket.MC_METHODKH(super.y);
            double difference2 = super.z - positionPacket.MC_METHODLH(super.z);
            double difference3 = super.minX - positionPacket.MC_METHODMH(super.minX);
            double doubleValue;
            if ((doubleValue =
                    MathHelper.getDouble7(
                        difference * difference
                            + difference2 * difference2
                            + difference3 * difference3))
                < 10.0) {
              x += doubleValue;
            }

            super.y = positionPacket.MC_METHODKH(super.y);
            super.z = positionPacket.MC_METHODLH(super.z);
            super.minX = positionPacket.MC_METHODMH(super.minX);
            return;
          }

          MC_CLASSrB cPacketUseEntity;
          if (positionPacket2 instanceof MC_CLASSrB
              && (cPacketUseEntity = (MC_CLASSrB) positionPacket2).MC_METHODUI() == D.MC_FIELDvG) {
            MC_CLASSHA entityFromWorld;
            if ((entityFromWorld = cPacketUseEntity.MC_METHODzC(instance.MC_FIELDjA))
                    != instance.MC_FIELDAA
                && entityFromWorld instanceof MC_CLASSKA) {
              count++;
              return;
            }

            size++;
          }
        }
      }
    }
  }
}
