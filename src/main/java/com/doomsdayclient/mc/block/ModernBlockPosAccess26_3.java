package com.doomsdayclient.mc.block;

import com.doomsdayclient.event.PostGetMouseOverHook;
import com.doomsdayclient.event.PreGetMouseOverHook;
import com.doomsdayclient.mc.physics.BoundingBoxAccess;
import com.doomsdayclient.mc.physics.Vec3dAccess;
import com.doomsdayclient.module.helper.ClientSessionStateAdapter;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.util.HashMap;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSCD;
import net.minecraft.obf.MC_CLASSDF;
import net.minecraft.obf.MC_CLASSII;
import net.minecraft.obf.MC_CLASSKF;
import net.minecraft.obf.MC_CLASSMF;
import net.minecraft.obf.MC_CLASSOI;
import net.minecraft.obf.MC_CLASSRI;
import net.minecraft.obf.MC_CLASSSI;
import net.minecraft.obf.MC_CLASSVA;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASSbH;
import net.minecraft.obf.MC_CLASSeH;
import net.minecraft.obf.MC_CLASSkB;
import net.minecraft.obf.MC_CLASSpC;
import net.minecraft.obf.MC_CLASSuC;

public class ModernBlockPosAccess26_3 extends ModernBlockPosAccess {
  public MC_CLASSAA mcAA3 = MC_CLASSAA.MC_METHODuA();
  private final ModernBlockPosAccessAdapter26_3 modernBlockPosAccessAdapte =
      new ModernBlockPosAccessAdapter26_3();
  public final HashMap hashMap = new HashMap();

  @Override
  public int createInt(ClientSessionStateAdapter clientSessionStateAdapter, Object value) {
    return this.modernBlockPosAccessAdapte.getInt(value);
  }

  @Override
  public void applyObject(Object value, boolean flag) {}

  @Override
  public void applyInt(int width, int height, int guiScale) {
    MC_CLASSOI windowRenderState = ((MC_CLASSpC) Vec3dAccess.getObject20()).MC_FIELDFI;
    this.mcAA3.MC_METHODhB();
    windowRenderState.MC_FIELDGI = width;
    windowRenderState.MC_FIELDHI = height;
    windowRenderState.MC_FIELDII = guiScale;
  }

  @Override
  public void applyObject(Object value, float floatValue) {
    Vec3dAccess.updateObject(value, floatValue);
  }

  @Override
  public Object createObject(Object gpuBuffer, int intValue, int intValue2) {
    return ((MC_CLASSMF) gpuBuffer).MC_METHODkQ(intValue, intValue2);
  }

  @Override
  public Object createObject(int intValue, int intValue2) {
    return MC_CLASSKF.MC_METHODkI().MC_METHODlQ(UnsafeMemory.directBufferUtil, intValue, intValue2);
  }

  @Override
  public void setFloat(float floatValue) {
    PreGetMouseOverHook.initialize();
    MC_CLASSVA cameraEntity;
    if ((cameraEntity = this.mcAA3.MC_METHOD7B()) != null
        && this.mcAA3.MC_FIELDiB != null
        && this.mcAA3.MC_FIELDWA != null) {
      this.mcAA3.MC_FIELDsB = this.mcAA3.MC_FIELDWA.MC_METHODaQ(floatValue, cameraEntity);
      if (this.mcAA3.MC_FIELDsB instanceof MC_CLASSCD) {
        MC_CLASSCD hitResult = (MC_CLASSCD) this.mcAA3.MC_FIELDsB;
        this.mcAA3.MC_FIELDvC = hitResult.MC_METHODyB();
      } else {
        this.mcAA3.MC_FIELDvC = null;
      }
    }

    PostGetMouseOverHook.initialize();
  }

  @Override
  public Object getObject3() {
    MC_CLASSuC device = MC_CLASSKF.MC_METHODkI();
    device = (MC_CLASSuC) ClientSessionStateAdapter.memberAccessorBase69.readObject(device);
    return ClientSessionStateAdapter.memberAccessorBase70.readObject(device);
  }

  @Override
  public boolean isActive() {
    return (Boolean) this.mcAA3.MC_FIELDiB.MC_METHODbQ().MC_METHODcQ(MC_CLASSRI.MC_FIELDJI);
  }

  @Override
  public Object getObject2() {
    return MC_CLASSSI.MC_METHODdQ();
  }

  @Override
  public Object buildObject() {
    return BoundingBoxAccess.createObject();
  }

  @Override
  public Object createObject() {
    return BoundingBoxAccess.computeObject();
  }

  @Override
  public Object computeObject() {
    return BoundingBoxAccess.getObject2();
  }

  @Override
  public Object getObject(Object identifier) {
    return MC_CLASSSI.MC_METHODeQ((MC_CLASSkB) identifier);
  }

  @Override
  public void execute() {}

  @Override
  public int getInt(Object chunkPos) {
    return ((MC_CLASSDF) chunkPos).MC_METHODfQ();
  }

  @Override
  public int findInt(Object chunkPos) {
    return ((MC_CLASSDF) chunkPos).MC_METHODgQ();
  }

  @Override
  public Object getObject4() {
    return ((MC_CLASSpC) Vec3dAccess.getObject20()).MC_FIELDqH;
  }

  @Override
  public Object readObject() {
    return null;
  }

  @Override
  public Object getObject() {
    return null;
  }

  @Override
  public void applyLong(long longValue, int intValue, boolean flag) {
    MC_CLASSbH clockNetworkState = new MC_CLASSbH(intValue, 0.0F, 0.0F);
    this.hashMap.put(
        this.mcAA3.MC_FIELDiB.MC_METHODWO().MC_METHODXO(MC_CLASSeH.MC_FIELDvG), clockNetworkState);
    this.mcAA3.MC_FIELDiB.MC_METHODhQ().MC_METHODiQ(longValue, this.hashMap);
  }

  @Override
  public Object findObject(Object itemStack) {
    MC_CLASS_A itemStack2;
    (itemStack2 = ((MC_CLASS_A) itemStack).MC_METHODED()).MC_METHODjQ(MC_CLASSII.MC_FIELDKI);
    return itemStack2;
  }
}
