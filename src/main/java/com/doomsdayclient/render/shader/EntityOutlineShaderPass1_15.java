package com.doomsdayclient.render.shader;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.text.StringTable;
import java.util.List;
import net.minecraft.obf.MC_CLASS1F;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSEG;
import net.minecraft.obf.MC_CLASSiC;
import net.minecraft.obf.MC_CLASSyF;
import net.minecraft.obf.MC_CLASSzF;

public class EntityOutlineShaderPass1_15 extends EntityOutlineShaderPass {
  public MC_CLASSyF mcyF;
  public MC_CLASSzF mczF;
  public MC_CLASSzF mczF2;
  public MC_CLASSzF mczF3;
  public boolean enabled;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public boolean active;
  public Object object;

  @Override
  public void execute() {
    if (this.active) {
      if (this.mcAA.MC_FIELDAI == null || !(this.mcAA.MC_FIELDAI instanceof MC_CLASSEG)) {
        this.active = false;
        this.mcyF = null;
        this.enabled = false;
      }
    } else if (this.mcAA.MC_FIELDAI != null && this.mcAA.MC_FIELDAI instanceof MC_CLASSEG) {
      this.active = true;
      this.mcyF = null;
    }

    if (this.object != this.mcAA.MC_FIELDKB.MC_METHODwP()
        || this.mcyF == null && !this.enabled && !this.active) {
      this.object = this.mcAA.MC_FIELDKB.MC_METHODwP();

      try {
        Object value =
            super.moduleManager.worldStateAdapter.memberAccessorBase69.readObject(
                this.mcAA.MC_FIELDKB);
        List<?> shaderPasses =
            (List<?>) super.moduleManager.worldStateAdapter.memberAccessorBase70.readObject(value);
        if (shaderPasses == null) {
          this.enabled = true;
          return;
        }

        for (int shaderPassIndex = 0; shaderPassIndex < shaderPasses.size(); shaderPassIndex++) {
          MC_CLASSyF mcyF2 = ((MC_CLASS1F) shaderPasses.get(shaderPassIndex)).MC_METHODDO();
          String text =
              (String) super.moduleManager.worldStateAdapter.memberAccessorBase71.readObject(mcyF2);
          if (StringTable.STR_ENTITY_OUTLINE.checkString(text)) {
            this.mcyF = mcyF2;
            this.mczF = (MC_CLASSzF) this.mcyF.MC_METHODEO("ProjMat");
            this.mczF2 = (MC_CLASSzF) this.mcyF.MC_METHODEO("InSize");
            this.mczF3 = (MC_CLASSzF) this.mcyF.MC_METHODEO("OutSize");
            return;
          }
        }

        return;
      } catch (Throwable exception) {
        ClientLog.applyThrowable(exception);
        this.enabled = true;
      }
    }
  }

  @Override
  public void setObject(Object object2) {
    this.mczF.MC_METHODGO((MC_CLASSiC) object2);
  }

  @Override
  public void applyFloat(float floatValue, float floatValue2) {
    this.mczF2.MC_METHODHO(floatValue, floatValue2);
  }

  @Override
  public void updateFloat(float floatValue, float floatValue2) {
    this.mczF3.MC_METHODHO(floatValue, floatValue2);
  }

  @Override
  public void setInt(int intValue) {
    super.moduleManager.minecraftBridge.postChainEffectAccess.applyObject(this.mcyF, intValue);
  }

  @Override
  public void tick() {
    this.mcyF.MC_METHODPO();
  }

  @Override
  public void update() {
    this.mcyF.MC_METHODQO();
  }

  @Override
  public void onUpdate() {
    super.moduleManager.minecraftBridge.postChainEffectAccess.setObject(this.mcyF);
  }

  @Override
  public boolean isActive() {
    return (this.mcyF != null);
  }

  @Override
  public Object getObject() {
    return this.mcyF;
  }
}
