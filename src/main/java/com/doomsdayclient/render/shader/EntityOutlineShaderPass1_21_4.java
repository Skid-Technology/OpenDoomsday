package com.doomsdayclient.render.shader;

import com.doomsdayclient.logging.ClientLog;
import java.util.List;
import net.minecraft.obf.MC_CLASSCB;
import net.minecraft.obf.MC_CLASSDB;
import net.minecraft.obf.MC_CLASSGB;
import net.minecraft.obf.MC_CLASSHB;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSIB;
import net.minecraft.obf.MC_CLASSgA;

public class EntityOutlineShaderPass1_21_4 extends EntityOutlineShaderPass {
  public MC_CLASSCB mcCB;
  public MC_CLASSDB mcDB;
  public MC_CLASSDB mcDB2;
  public MC_CLASSDB mcDB3;
  public Object object;
  public MC_CLASSIA mcIA = MC_CLASSIA.MC_METHODDA();
  public boolean enabled;
  private static final MC_CLASSgA MCG_A = MC_CLASSgA.MC_METHODHC("entity_outline");

  @Override
  public void execute() {
    if (this.object != this.mcIA.MC_FIELDuA.MC_METHODIC() || this.mcCB == null && !this.enabled) {
      this.object = this.mcIA.MC_FIELDuA.MC_METHODIC();

      try {
        MC_CLASSHB postChain = this.mcIA.MC_METHODJC().MC_METHODKC(MCG_A, MC_CLASSGB.MC_FIELDvA);
        List items;
        if ((items =
                (List)
                    super.moduleManager.clientSessionStateAdapter.memberAccessorBase44.readObject(
                        postChain))
            != null) {
          if (0 >= items.size()) {
            return;
          }

          MC_CLASSCB mcCB2 = ((MC_CLASSIB) items.get(0)).MC_METHODLC();
          this.mcCB = mcCB2;
          this.mcDB = mcCB2.MC_METHODMC("ProjMat");
          this.mcDB2 = mcCB2.MC_METHODMC("InSize");
          this.mcDB3 = mcCB2.MC_METHODMC("OutSize");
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
    return this.mcCB;
  }

  @Override
  public void setObject(Object object2) {
    super.moduleManager.minecraftBridge.minecraftGameBridge.updateObject(this.mcDB, object2);
  }

  @Override
  public void applyFloat(float floatValue, float floatValue2) {
    this.mcDB2.MC_METHODNC(floatValue, floatValue2);
  }

  @Override
  public void updateFloat(float floatValue, float floatValue2) {
    this.mcDB3.MC_METHODNC(floatValue, floatValue2);
  }

  @Override
  public void setInt(int intValue) {
    this.mcCB.MC_METHODOC("InSampler", intValue);
  }

  @Override
  public void tick() {
    this.mcCB.MC_METHODPC();
  }

  @Override
  public void update() {
    this.mcCB.MC_METHODQC();
  }

  @Override
  public void onUpdate() {
    this.mcCB.MC_METHODOC("InSampler", 0);
  }

  @Override
  public boolean isActive() {
    return (this.mcCB != null);
  }
}
