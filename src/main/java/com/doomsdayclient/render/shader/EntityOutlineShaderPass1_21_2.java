package com.doomsdayclient.render.shader;

import com.doomsdayclient.logging.ClientLog;
import java.util.List;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSWB;
import net.minecraft.obf.MC_CLASSXB;
import net.minecraft.obf.MC_CLASSaB;
import net.minecraft.obf.MC_CLASSbB;
import net.minecraft.obf.MC_CLASScB;

public class EntityOutlineShaderPass1_21_2 extends EntityOutlineShaderPass {
  public MC_CLASSWB mcWB;
  public MC_CLASSXB mcXB;
  public MC_CLASSXB mcXB2;
  public MC_CLASSXB mcXB3;
  public Object object;
  public MC_CLASSIA mcIA = MC_CLASSIA.MC_METHODMA();
  public boolean enabled;
  private static final MC_CLASSHA MC_HA = MC_CLASSHA.MC_METHODxD("entity_outline");

  @Override
  public void execute() {
    if (this.object != this.mcIA.MC_FIELDYB.MC_METHODyD() || this.mcWB == null && !this.enabled) {
      this.object = this.mcIA.MC_FIELDYB.MC_METHODyD();

      try {
        MC_CLASSbB postChain = this.mcIA.MC_METHODzD().MC_METHOD1D(MC_HA, MC_CLASSaB.MC_FIELDZB);
        List items;
        if ((items =
                (List)
                    super.moduleManager.clientSessionStateAdapter.memberAccessorBase44.readObject(
                        postChain))
            != null) {
          if (0 >= items.size()) {
            return;
          }

          MC_CLASSWB mcWB2 = ((MC_CLASScB) items.get(0)).MC_METHOD2D();
          this.mcWB = mcWB2;
          this.mcXB = mcWB2.MC_METHOD3D("ProjMat");
          this.mcXB2 = mcWB2.MC_METHOD3D("InSize");
          this.mcXB3 = mcWB2.MC_METHOD3D("OutSize");
          return;
        }

        this.enabled = true;
        return;
      } catch (Throwable exception) {
        ClientLog.applyThrowable(exception);
        this.enabled = true;
      }
    }
  }

  @Override
  public Object getObject() {
    return this.mcWB;
  }

  @Override
  public void setObject(Object object2) {
    super.moduleManager.minecraftBridge.minecraftGameBridge.updateObject(this.mcXB, object2);
  }

  @Override
  public void applyFloat(float floatValue, float floatValue2) {
    this.mcXB2.MC_METHOD4D(floatValue, floatValue2);
  }

  @Override
  public void updateFloat(float floatValue, float floatValue2) {
    this.mcXB3.MC_METHOD4D(floatValue, floatValue2);
  }

  @Override
  public void setInt(int intValue) {
    this.mcWB.MC_METHOD5D("InSampler", intValue);
  }

  @Override
  public void tick() {
    this.mcWB.MC_METHOD6D();
  }

  @Override
  public void update() {
    this.mcWB.MC_METHOD7D();
  }

  @Override
  public void onUpdate() {
    this.mcWB.MC_METHOD5D("InSampler", 0);
  }

  @Override
  public boolean isActive() {
    return (this.mcWB != null);
  }
}
