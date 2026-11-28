package com.doomsdayclient.mc.client;

import com.doomsdayclient.cloud.packet.ServerJoinPacket;
import com.doomsdayclient.module.helper.CombatStateAdapter;
import com.doomsdayclient.platform.probe.ClientProfileProbe;
import com.doomsdayclient.platform.probe.InetSocketAddressProbe;
import com.doomsdayclient.platform.probe.ProbeUtil;
import com.doomsdayclient.platform.probe.StringCharProbe;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.math.MathHelper;
import net.minecraft.obf.MC_CLASS3A;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASScB;
import net.minecraft.obf.MC_CLASSdB;

public class ServerBrand1_8_9 extends ServerBrandProvider {
  @Override
  public void update() {
    MC_CLASSAA minecraft = MC_CLASSAA.MC_METHODAA();
    if (!clientProfileProbe3.matchesObject(minecraft.MC_FIELDFA)
        || minecraft.MC_FIELDFA != null && index != minecraft.MC_FIELDFA.MC_METHOD7D()) {
      CombatStateAdapter combatStateAdapter = super.moduleManager.combatStateAdapter;
      if (super.moduleManager.combatStateAdapter == null) {
        return;
      }

      clientProfileProbe3 = new ClientProfileProbe(minecraft.MC_FIELDFA);
      Object value;
      if ((value = combatStateAdapter.methodInvoker4.getObject(minecraft)) == null) {
        if (minecraft.MC_FIELDFA == null) {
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

      if (minecraft.MC_FIELDFA != null) {
        int size2;
        index = size2 = minecraft.MC_FIELDFA.MC_METHOD7D();
        Object value2 = null;
        if (value != null
            && (value2 = combatStateAdapter.memberAccessorBase41.readObject(value)) == null) {
          return;
        }

        Object bytes;
        if ((bytes = combatStateAdapter.memberAccessorBase42.readObject(minecraft.MC_FIELDFA))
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
        if ((protectedString3 = combatStateAdapter.methodInvoker7.getObject(minecraft.MC_FIELDFA))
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
      if (minecraft.MC_FIELDKA == null
          || minecraft.MC_FIELDKA.MC_METHODtC() == null
          || !minecraft.MC_FIELDKA.MC_METHODtC().MC_METHODuC()) {
        if (minecraft.MC_FIELDFA != null
            && value != null
            && clientProfileProbe.matchesObject(value)) {
          if (positionPacket2 instanceof MC_CLASS3A) {
            MC_CLASS3A positionPacket = (MC_CLASS3A) positionPacket2;
            double y2;
            if ((y2 = positionPacket.MC_METHOD_B()) == 0.0) {
              y2 = super.y;
            }

            double z2;
            if ((z2 = positionPacket.MC_METHODAC()) == 0.0) {
              z2 = super.z;
            }

            double minX2;
            if ((minX2 = positionPacket.MC_METHODBC()) == 0.0) {
              minX2 = super.minX;
            }

            double difference = super.y - y2;
            double difference2 = super.z - z2;
            double difference3 = super.minX - minX2;
            double doubleValue;
            if ((doubleValue =
                    MathHelper.getDouble7(
                        difference * difference
                            + difference2 * difference2
                            + difference3 * difference3))
                < 10.0) {
              x += doubleValue;
            }

            super.y = y2;
            super.z = z2;
            super.minX = minX2;
            return;
          }

          MC_CLASScB c02PacketUseEntity;
          if (positionPacket2 instanceof MC_CLASScB
              && (c02PacketUseEntity = (MC_CLASScB) positionPacket2).MC_METHODwC()
                  == MC_CLASSdB.MC_FIELDVC) {
            MC_CLASSEA entityFromWorld;
            if ((entityFromWorld = c02PacketUseEntity.MC_METHODxC(minecraft.MC_FIELDEA))
                    != minecraft.MC_FIELDFA
                && entityFromWorld instanceof MC_CLASSLA) {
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
