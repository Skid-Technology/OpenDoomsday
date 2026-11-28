package com.doomsdayclient.render.shader;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.text.StringTable;
import java.util.List;
import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSTC;
import net.minecraft.obf.MC_CLASSUC;
import net.minecraft.obf.MC_CLASSVC;
import net.minecraft.obf.MC_CLASSXC;
import net.minecraft.obf.MC_CLASSrC;

public class EntityOutlineShaderPass1_14 extends EntityOutlineShaderPass {
  public MC_CLASSTC mcTC;
  public MC_CLASSUC mcUC;
  public MC_CLASSUC mcUC2;
  public MC_CLASSUC mcUC3;
  public boolean enabled;
  public MC_CLASSCA mcCA = MC_CLASSCA.MC_METHODCA();
  public boolean active;

  @Override
  public void execute() {
    if (this.active) {
      if (this.mcCA.MC_FIELDYD == null || !(this.mcCA.MC_FIELDYD instanceof MC_CLASSrC)) {
        this.active = false;
        this.mcTC = null;
        this.enabled = false;
      }
    } else if (this.mcCA.MC_FIELDYD != null && this.mcCA.MC_FIELDYD instanceof MC_CLASSrC) {
      this.active = true;
      this.mcTC = null;
    }

    if (this.mcTC == null && !this.enabled && !this.active) {
      try {
        Object value =
            super.moduleManager.worldStateAdapter.memberAccessorBase69.readObject(
                this.mcCA.MC_FIELDHD);
        List<?> shaderPasses =
            (List<?>) super.moduleManager.worldStateAdapter.memberAccessorBase70.readObject(value);
        if (shaderPasses == null) {
          this.enabled = true;
          return;
        }

        for (int shaderPassIndex = 0; shaderPassIndex < shaderPasses.size(); shaderPassIndex++) {
          MC_CLASSTC mcTC2 = ((MC_CLASSXC) shaderPasses.get(shaderPassIndex)).MC_METHODqF();
          String text =
              (String) super.moduleManager.worldStateAdapter.memberAccessorBase71.readObject(mcTC2);
          if (StringTable.STR_ENTITY_OUTLINE.checkString(text)) {
            this.mcTC = mcTC2;
            this.mcUC = (MC_CLASSUC) this.mcTC.MC_METHODrF("ProjMat");
            this.mcUC2 = (MC_CLASSUC) this.mcTC.MC_METHODrF("InSize");
            this.mcUC3 = (MC_CLASSUC) this.mcTC.MC_METHODrF("OutSize");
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
  public void setObject(Object object) {
    this.mcUC.MC_METHODvF((MC_CLASSVC) object);
  }

  @Override
  public void applyFloat(float floatValue, float floatValue2) {
    this.mcUC2.MC_METHODwF(floatValue, floatValue2);
  }

  @Override
  public void updateFloat(float floatValue, float floatValue2) {
    this.mcUC3.MC_METHODwF(floatValue, floatValue2);
  }

  @Override
  public void setInt(int intValue) {
    super.moduleManager.minecraftBridge.postChainEffectAccess.applyObject(this.mcTC, intValue);
  }

  @Override
  public void tick() {
    this.mcTC.MC_METHODzF();
  }

  @Override
  public void update() {
    this.mcTC.MC_METHOD2F();
  }

  @Override
  public void onUpdate() {
    super.moduleManager.minecraftBridge.postChainEffectAccess.setObject(this.mcTC);
  }

  @Override
  public boolean isActive() {
    return (this.mcTC != null);
  }

  @Override
  public Object getObject() {
    return this.mcTC;
  }
}
