package com.doomsdayclient.mc.chat;

import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.render.mesh.PackedColorUtil;
import com.doomsdayclient.util.collections.FastArrayList;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSoD;

public abstract class LegacyChatScreenAdapter extends ChatScreenAdapter {
  public float width = Float.NaN;
  public float height = Float.NaN;
  public float yaw = Float.NaN;
  public float pitch = Float.NaN;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public static final PackedColorUtil[] PACKED_COLOR_UTILS = new PackedColorUtil[32];
  private MC_CLASSoD mcoD;

  static {
    for (int pACKED_COLOR_UTILSIndex = 0; pACKED_COLOR_UTILSIndex < 32; pACKED_COLOR_UTILSIndex++) {
      int product = (pACKED_COLOR_UTILSIndex >> 3 & 1) * 85;
      int total = (pACKED_COLOR_UTILSIndex >> 2 & 1) * 170 + product;
      int sum = (pACKED_COLOR_UTILSIndex >> 1 & 1) * 170 + product;
      product = (pACKED_COLOR_UTILSIndex & 1) * 170 + product;
      if (pACKED_COLOR_UTILSIndex == 6) {
        total += 85;
      }

      if (pACKED_COLOR_UTILSIndex >= 16) {
        total /= 4;
        sum /= 4;
        product /= 4;
      }

      PACKED_COLOR_UTILS[pACKED_COLOR_UTILSIndex] = new PackedColorUtil(total, sum, product);
    }
  }

  @Override
  public void setFastArrayList(FastArrayList fastArrayList) {
    if (this.mcAA.MC_FIELDDA != null && this.mcAA.MC_FIELDlA != null) {
      if (this.mcAA.MC_FIELDDA.MC_FIELD$B >= 3) {
        if (matchesFloat(this.width)) {
          this.width = this.mcAA.MC_FIELDDA.MC_FIELDHA;
          this.height = this.mcAA.MC_FIELDDA.MC_FIELDrA;
          this.yaw = this.mcAA.MC_FIELDDA.MC_FIELDAE;
          this.pitch = this.mcAA.MC_FIELDDA.MC_FIELDBE;
        } else {
          float difference = this.mcAA.MC_FIELDDA.MC_FIELDHA - this.width;
          float difference2 = this.mcAA.MC_FIELDDA.MC_FIELDrA - this.height;
          float rotationYaw = this.mcAA.MC_FIELDDA.MC_FIELDHA;
          float rotationPitch = this.mcAA.MC_FIELDDA.MC_FIELDrA;
          float prevRotationYaw = this.mcAA.MC_FIELDDA.MC_FIELDAE;
          float prevRotationPitch = this.mcAA.MC_FIELDDA.MC_FIELDBE;
          this.mcAA.MC_FIELDDA.MC_FIELDHA = this.width;
          this.mcAA.MC_FIELDDA.MC_FIELDrA = this.height;
          this.mcAA.MC_FIELDDA.MC_FIELDAE = this.yaw;
          this.mcAA.MC_FIELDDA.MC_FIELDBE = this.pitch;
          if (!this.matchesFastArrayList(fastArrayList, difference, difference2)) {
            this.mcAA.MC_FIELDDA.MC_FIELDHA = rotationYaw;
            this.mcAA.MC_FIELDDA.MC_FIELDrA = rotationPitch;
            this.mcAA.MC_FIELDDA.MC_FIELDAE = prevRotationYaw;
            this.mcAA.MC_FIELDDA.MC_FIELDBE = prevRotationPitch;
          }

          this.width = this.mcAA.MC_FIELDDA.MC_FIELDHA;
          this.height = this.mcAA.MC_FIELDDA.MC_FIELDrA;
          this.yaw = this.mcAA.MC_FIELDDA.MC_FIELDAE;
          this.pitch = this.mcAA.MC_FIELDDA.MC_FIELDBE;
        }
      }
    }
  }

  @Override
  public void refresh() {
    if (this.mcAA.MC_FIELDDA != null) {
      this.width = this.mcAA.MC_FIELDDA.MC_FIELDHA;
      this.height = this.mcAA.MC_FIELDDA.MC_FIELDrA;
      this.yaw = this.mcAA.MC_FIELDDA.MC_FIELDAE;
      this.pitch = this.mcAA.MC_FIELDDA.MC_FIELDBE;
    }
  }

  @Override
  public int getInt() {
    return this.mcAA.MC_METHODJI() == null ? -1 : super.delay;
  }

  @Override
  public void update() {
    if (this.mcoD != this.mcAA.MC_METHODJI()) {
      this.clearState();
      this.mcoD = this.mcAA.MC_METHODJI();
    }

    if (this.mcAA.MC_FIELDDA != null) {
      this.width = this.mcAA.MC_FIELDDA.MC_FIELDHA;
      this.height = this.mcAA.MC_FIELDDA.MC_FIELDrA;
      this.yaw = this.mcAA.MC_FIELDDA.MC_FIELDAE;
      this.pitch = this.mcAA.MC_FIELDDA.MC_FIELDBE;
    }
  }

  private boolean matchesFastArrayList(
      FastArrayList fastArrayList, float floatValue, float floatValue2) {
    int count2 = 0;

    for (int index2 = fastArrayList.getIndex(); count2 < index2; count2++) {
      ClientModule clientModule;
      if ((clientModule = (ClientModule) fastArrayList.getObject(count2)).initialized) {
        try {
          if (clientModule.matchesFloat(floatValue, floatValue2)) {
            return true;
          }
        } catch (Throwable exception) {
          super.moduleManager.doomsDay.eventDispatchGuard.applyModuleFactory(
              clientModule, exception);
        }
      }
    }

    return false;
  }
}
