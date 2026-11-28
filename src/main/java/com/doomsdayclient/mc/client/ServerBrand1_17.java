package com.doomsdayclient.mc.client;

import com.doomsdayclient.cloud.packet.ServerJoinPacket;
import com.doomsdayclient.module.helper.ClientSessionStateAdapter;
import com.doomsdayclient.platform.probe.ClientProfileProbe;
import com.doomsdayclient.platform.probe.InetSocketAddressProbe;
import com.doomsdayclient.platform.probe.ProbeUtil;
import com.doomsdayclient.platform.probe.StringCharProbe;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.math.MathHelper;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSVA;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSyA;

public class ServerBrand1_17 extends ServerBrandProvider {
  @Override
  public void update() {
    MC_CLASSAA instance = MC_CLASSAA.MC_METHODuA();
    if (!clientProfileProbe3.matchesObject(instance.MC_FIELDWA)
        || instance.MC_FIELDWA != null && index != instance.MC_FIELDWA.MC_METHODCC()) {
      ClientSessionStateAdapter clientSessionStateAdapter =
          super.moduleManager.clientSessionStateAdapter;
      if (super.moduleManager.clientSessionStateAdapter == null) {
        return;
      }

      clientProfileProbe3 = new ClientProfileProbe(instance.MC_FIELDWA);
      Object value;
      if ((value = clientSessionStateAdapter.methodInvoker3.getObject(instance)) == null) {
        if (instance.MC_FIELDWA == null) {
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

      if (instance.MC_FIELDWA != null) {
        int size2;
        index = size2 = instance.MC_FIELDWA.MC_METHODCC();
        Object value2 = null;
        if (value != null
            && (value2 = clientSessionStateAdapter.memberAccessorBase51.readObject(value))
                == null) {
          return;
        }

        Object bytes;
        if ((bytes = clientSessionStateAdapter.memberAccessorBase52.readObject(instance.MC_FIELDWA))
            == null) {
          return;
        }

        if ((bytes = clientSessionStateAdapter.methodInvoker4.getObject(bytes)) == null) {
          return;
        }

        InetSocketAddressProbe inetSocketAddressProbe = null;
        clientProfileProbe = new ClientProfileProbe(bytes);
        if (value != null) {
          if ((value = clientSessionStateAdapter.methodInvoker5.getObject(bytes)) == null) {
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
        if ((protectedString3 =
                clientSessionStateAdapter.methodInvoker6.getObject(instance.MC_FIELDWA))
            == null) {
          return;
        }

        if ((protectedString3 =
                clientSessionStateAdapter.methodInvoker7.getObject(protectedString3))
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
    MC_CLASSAA instance = MC_CLASSAA.MC_METHODuA();
    if (!clientProfileProbe2.isActive()) {
      if (instance.MC_FIELDvB == null
          || instance.MC_FIELDvB.MC_METHODYF() == null
          || instance.MC_FIELDvB.MC_METHODYF().MC_METHODPL()) {
        if (instance.MC_FIELDWA != null
            && value != null
            && clientProfileProbe.matchesObject(value)) {
          if (positionPacket2 instanceof MC_CLASSyA) {
            MC_CLASSyA positionPacket = (MC_CLASSyA) positionPacket2;
            double difference = super.y - positionPacket.MC_METHODQL(super.y);
            double difference2 = super.z - positionPacket.MC_METHODRL(super.z);
            double difference3 = super.minX - positionPacket.MC_METHODSL(super.minX);
            double doubleValue;
            if ((doubleValue =
                    MathHelper.getDouble7(
                        difference * difference
                            + difference2 * difference2
                            + difference3 * difference3))
                < 10.0) {
              x += doubleValue;
            }

            super.y = positionPacket.MC_METHODQL(super.y);
            super.z = positionPacket.MC_METHODRL(super.z);
            super.minX = positionPacket.MC_METHODSL(super.minX);
            return;
          }

          if (super.moduleManager.minecraftBridge != null
              && super.moduleManager.minecraftBridge.minecraftGameBridge != null
              && super.moduleManager.minecraftBridge.minecraftGameBridge.matchesObject5(
                  positionPacket2)) {
            MC_CLASSVA entity;
            if ((entity =
                        (MC_CLASSVA)
                            super.moduleManager.minecraftBridge.minecraftGameBridge.getObject10(
                                positionPacket2))
                    instanceof MC_CLASSkA
                && entity != instance.MC_FIELDWA) {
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
