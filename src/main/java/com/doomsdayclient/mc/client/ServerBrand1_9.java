package com.doomsdayclient.mc.client;

import com.doomsdayclient.cloud.packet.ServerJoinPacket;
import com.doomsdayclient.module.helper.CombatStateAdapter;
import com.doomsdayclient.platform.probe.ClientProfileProbe;
import com.doomsdayclient.platform.probe.InetSocketAddressProbe;
import com.doomsdayclient.platform.probe.ProbeUtil;
import com.doomsdayclient.platform.probe.StringCharProbe;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSRA;
import net.minecraft.obf.MC_CLASScA;
import net.minecraft.obf.MC_CLASSgD;
import net.minecraft.obf.MC_CLASSjB;

public class ServerBrand1_9 extends ServerBrandProvider {
  @Override
  public void update() {
    MC_CLASSAA minecraft = MC_CLASSAA.MC_METHODAA();
    if (!clientProfileProbe3.matchesObject(minecraft.MC_FIELDDA)
        || minecraft.MC_FIELDDA != null && index != minecraft.MC_FIELDDA.MC_METHODoA()) {
      CombatStateAdapter combatStateAdapter = super.moduleManager.combatStateAdapter;
      if (super.moduleManager.combatStateAdapter == null) {
        return;
      }

      clientProfileProbe3 = new ClientProfileProbe(minecraft.MC_FIELDDA);
      Object value;
      if ((value = combatStateAdapter.methodInvoker4.getObject(minecraft)) == null) {
        if (minecraft.MC_FIELDDA == null) {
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

      if (minecraft.MC_FIELDDA != null) {
        int size2;
        index = size2 = minecraft.MC_FIELDDA.MC_METHODoA();
        Object value2 = null;
        if (value != null
            && (value2 = combatStateAdapter.memberAccessorBase41.readObject(value)) == null) {
          return;
        }

        Object bytes;
        if ((bytes = combatStateAdapter.memberAccessorBase42.readObject(minecraft.MC_FIELDDA))
            == null) {
          return;
        }

        if ((bytes = combatStateAdapter.methodInvoker5.getObject(bytes)) == null) {
          return;
        }

        InetSocketAddressProbe inetSocketAddressProbe = null;
        clientProfileProbe = new ClientProfileProbe(bytes);
        if (value != null) {
          if ((value = combatStateAdapter.methodInvoker6.getObject(bytes)) == null) {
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
        if ((protectedString3 = combatStateAdapter.methodInvoker7.getObject(minecraft.MC_FIELDDA))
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
    MC_CLASSAA minecraft = MC_CLASSAA.MC_METHODAA();
    if (!clientProfileProbe2.isActive()) {
      if (minecraft.MC_FIELDkA == null
          || minecraft.MC_FIELDkA.MC_METHOD_H() == null
          || !minecraft.MC_FIELDkA.MC_METHOD_H().MC_METHODAI()) {
        if (minecraft.MC_FIELDDA != null
            && value != null
            && clientProfileProbe.matchesObject(value)) {
          if (positionPacket2 instanceof MC_CLASScA) {
            MC_CLASScA positionPacket = (MC_CLASScA) positionPacket2;
            double difference = super.y - positionPacket.MC_METHODyG(super.y);
            double difference2 = super.z - positionPacket.MC_METHODzG(super.z);
            double difference3 = super.minX - positionPacket.MC_METHOD1G(super.minX);
            double doubleValue;
            if ((doubleValue =
                    MC_CLASSRA.MC_METHODdH(
                        difference * difference
                            + difference2 * difference2
                            + difference3 * difference3))
                < 10.0) {
              x += doubleValue;
            }

            super.y = positionPacket.MC_METHODyG(super.y);
            super.z = positionPacket.MC_METHODzG(super.z);
            super.minX = positionPacket.MC_METHOD1G(super.minX);
            return;
          }

          MC_CLASSjB cPacketUseEntity;
          if (positionPacket2 instanceof MC_CLASSjB
              && (cPacketUseEntity = (MC_CLASSjB) positionPacket2).MC_METHOD2H()
                  == MC_CLASSgD.MC_FIELDOG) {
            MC_CLASSJA entityFromWorld;
            if ((entityFromWorld = cPacketUseEntity.MC_METHODqC(minecraft.MC_FIELDlA))
                    != minecraft.MC_FIELDDA
                && entityFromWorld instanceof MC_CLASSNA) {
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
