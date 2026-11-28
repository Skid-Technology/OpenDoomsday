package com.doomsdayclient.mc.client;

import com.doomsdayclient.cloud.packet.ServerJoinPacket;
import com.doomsdayclient.module.helper.WorldStateAdapter;
import com.doomsdayclient.platform.probe.ClientProfileProbe;
import com.doomsdayclient.platform.probe.InetSocketAddressProbe;
import com.doomsdayclient.platform.probe.ProbeUtil;
import com.doomsdayclient.platform.probe.StringCharProbe;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.math.MathHelper;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASStA;
import net.minecraft.obf.MC_CLASSvE;
import net.minecraft.obf.MC_CLASSxB;

public class ServerBrand1_14 extends ServerBrandProvider {
  @Override
  public void update() {
    MC_CLASSAA instance = MC_CLASSAA.MC_METHODAA();
    if (!clientProfileProbe3.matchesObject(instance.MC_FIELDFA)
        || instance.MC_FIELDFA != null && index != instance.MC_FIELDFA.MC_METHODhA()) {
      WorldStateAdapter worldStateAdapter = super.moduleManager.worldStateAdapter;
      if (super.moduleManager.worldStateAdapter == null) {
        return;
      }

      clientProfileProbe3 = new ClientProfileProbe(instance.MC_FIELDFA);
      Object value;
      if ((value = worldStateAdapter.methodInvoker11.getObject(instance)) == null) {
        if (instance.MC_FIELDFA == null) {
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

      if (instance.MC_FIELDFA != null) {
        int size2;
        index = size2 = instance.MC_FIELDFA.MC_METHODhA();
        Object value2 = null;
        if (value != null
            && (value2 = worldStateAdapter.memberAccessorBase79.readObject(value)) == null) {
          return;
        }

        Object bytes;
        if ((bytes = worldStateAdapter.memberAccessorBase80.readObject(instance.MC_FIELDFA))
            == null) {
          return;
        }

        if ((bytes = worldStateAdapter.methodInvoker12.getObject(bytes)) == null) {
          return;
        }

        InetSocketAddressProbe inetSocketAddressProbe = null;
        clientProfileProbe = new ClientProfileProbe(bytes);
        if (value != null) {
          if ((value = worldStateAdapter.methodInvoker13.getObject(bytes)) == null) {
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
        if ((protectedString3 = worldStateAdapter.methodInvoker14.getObject(instance.MC_FIELDFA))
            == null) {
          return;
        }

        if ((protectedString3 = worldStateAdapter.methodInvoker15.getObject(protectedString3))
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
    MC_CLASSAA instance = MC_CLASSAA.MC_METHODAA();
    if (!clientProfileProbe2.isActive()) {
      if (instance.MC_FIELDnA == null
          || instance.MC_FIELDnA.MC_METHODdK() == null
          || instance.MC_FIELDnA.MC_METHODdK().MC_METHOD$K()) {
        if (instance.MC_FIELDFA != null
            && value != null
            && clientProfileProbe.matchesObject(value)) {
          if (positionPacket2 instanceof MC_CLASStA) {
            MC_CLASStA positionPacket = (MC_CLASStA) positionPacket2;
            double difference = super.y - positionPacket.MC_METHODAJ(super.y);
            double difference2 = super.z - positionPacket.MC_METHODBJ(super.z);
            double difference3 = super.minX - positionPacket.MC_METHODCJ(super.minX);
            double doubleValue;
            if ((doubleValue =
                    MathHelper.getDouble7(
                        difference * difference
                            + difference2 * difference2
                            + difference3 * difference3))
                < 10.0) {
              x += doubleValue;
            }

            super.y = positionPacket.MC_METHODAJ(super.y);
            super.z = positionPacket.MC_METHODBJ(super.z);
            super.minX = positionPacket.MC_METHODCJ(super.minX);
            return;
          }

          MC_CLASSxB cUseEntityPacket;
          if (positionPacket2 instanceof MC_CLASSxB
              && (cUseEntityPacket = (MC_CLASSxB) positionPacket2).MC_METHODOK()
                  == MC_CLASSvE.MC_FIELDzH) {
            MC_CLASSPA entityFromWorld;
            if ((entityFromWorld = cUseEntityPacket.MC_METHOD0C(instance.MC_FIELDjA))
                    != instance.MC_FIELDFA
                && entityFromWorld instanceof MC_CLASSGA) {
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
