package com.doomsdayclient.mc.combat;

import it.unimi.dsi.fastutil.objects.Object2DoubleMap;
import java.util.Iterator;
import java.util.Map.Entry;
import net.minecraft.obf.MC_CLASSTA;

public class AttackPacketHelper1_18 extends AttackPacketHelper {
  public MC_CLASSTA mcTA = MC_CLASSTA.MC_METHODGA();
  public Object object;
  public Object2DoubleMap object2DoubleMap;

  @Override
  public void execute() {
    if (this.mcTA.MC_FIELDPA.MC_FIELDPC.MC_FIELDDA && this.mcTA.MC_FIELDPA.MC_METHODcD()) {
      if (this.mcTA.MC_FIELDPA != this.object) {
        this.object2DoubleMap =
            (Object2DoubleMap)
                super.moduleManager.clientSessionStateAdapter.memberAccessorBase34.readObject(
                    this.mcTA.MC_FIELDPA);
        this.object = this.mcTA.MC_FIELDPA;
      }

      double value = 0.0;
      if (this.object2DoubleMap != null) {
        Iterator iterator = this.object2DoubleMap.entrySet().iterator();

        while (iterator.hasNext()) {
          Entry item;
          if ((Double) (item = (Entry) iterator.next()).getValue() != 0.0) {
            value = (Double) item.getValue();
          }
        }
      }

      int intValue = this.mcTA.MC_FIELDPA.MC_METHODdD() && value > 0.0 ? 1 : 0;
      double fluidJumpThreshold = this.mcTA.MC_FIELDPA.MC_METHODeD();
      if ((intValue == 0 || this.mcTA.MC_FIELDPA.MC_METHODfD() && !(value > fluidJumpThreshold))
          && (!this.mcTA.MC_FIELDPA.MC_METHODgD()
              || this.mcTA.MC_FIELDPA.MC_METHODfD() && !(value > fluidJumpThreshold))
          && (this.mcTA.MC_FIELDPA.MC_METHODfD() || intValue != 0 && value <= fluidJumpThreshold)
          && super.moduleManager.clientSessionStateAdapter.memberAccessorBase31.readInt(
                  this.mcTA.MC_FIELDPA)
              == 0) {
        this.tick();
      }
    }
  }
}
