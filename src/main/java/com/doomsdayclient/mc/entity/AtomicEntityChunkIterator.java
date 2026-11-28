package com.doomsdayclient.mc.entity;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.module.helper.ClientSessionStateAdapter;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.util.math.MathHelper;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReferenceArray;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSBD;
import net.minecraft.obf.MC_CLASSCF;
import net.minecraft.obf.MC_CLASSJC;

public abstract class AtomicEntityChunkIterator implements Iterator {
  private MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();
  public AtomicReferenceArray atomicReferenceArray;
  public Object object;
  public boolean enabled;
  public int index = 0;
  public ClientSessionStateAdapter clientSessionStateAdapter;
  public int count;
  public int size;
  public boolean[][] flags;
  public int length;
  public int capacity;

  public static AtomicEntityChunkIterator getAtomicEntityChunkI(
      ClientSessionStateAdapter clientSessionStateAdapter2) {
    AtomicEntityChunkIterator atomicEntityChunkI;
    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_17, MinecraftVersion.V1_17_1)) {
      atomicEntityChunkI =
          (AtomicEntityChunkIterator) Reflector.getObject(AtomicEntityChunkIterator1_17.class);
    } else {
      atomicEntityChunkI =
          (AtomicEntityChunkIterator)
              Reflector.getObject(AtomicEntityChunkIteratorAdapter1_17.class);
    }

    atomicEntityChunkI.applyClientSessionState(clientSessionStateAdapter2, false);
    return atomicEntityChunkI;
  }

  private void applyClientSessionState(
      ClientSessionStateAdapter clientSessionStateAdapter2, boolean enabled2) {
    this.enabled = (enabled2);
    this.clientSessionStateAdapter = clientSessionStateAdapter2;
    this.object =
        clientSessionStateAdapter2.memberAccessorBase27.readObject(
            this.mcAA.MC_FIELDiB.MC_METHODyL());
    this.atomicReferenceArray =
        (AtomicReferenceArray)
            clientSessionStateAdapter2.memberAccessorBase28.readObject(this.object);
    int intValue;
    if ((intValue = this.getInt()) < 2) {
      intValue = 2;
    } else if (intValue > 28) {
      intValue = 28;
    }

    int playerBlockCoordinate = MC_CLASSBD.MC_METHODXC(this.mcAA.MC_FIELDWA.MC_METHODvD());
    int intValue2 = MC_CLASSBD.MC_METHODXC(this.mcAA.MC_FIELDWA.MC_METHODxD());
    this.count = MC_CLASSJC.MC_METHODaI(playerBlockCoordinate) - intValue - 1;
    this.size = MC_CLASSJC.MC_METHODaI(intValue2) - intValue - 1;
    this.length = (intValue << 1) + 2 + 1;
    this.flags = new boolean[this.length][this.length];
    this.getObject();
  }

  public int getInt() {
    return MathHelper.computeInt(MinecraftGameBridge.getInt5(), MinecraftGameBridge.getInt6());
  }

  public abstract boolean matchesObject(Object value);

  public abstract Object getObject();

  public MC_CLASSCF getMcCF() {
    return (MC_CLASSCF) this.getObject();
  }

  @Override
  public Object next() {
    return this.getMcCF();
  }
}
