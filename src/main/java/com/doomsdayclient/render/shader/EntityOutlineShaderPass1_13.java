package com.doomsdayclient.render.shader;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.text.StringTable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSwE;
import net.minecraft.obf.MC_CLASSxE;
import net.minecraft.obf.MC_CLASSyE;
import net.minecraft.obf.MC_CLASSzE;

public class EntityOutlineShaderPass1_13 extends EntityOutlineShaderPass {
  public MC_CLASSwE mcwE;
  public MC_CLASSxE mcxE;
  public MC_CLASSxE mcxE2;
  public MC_CLASSxE mcxE3;
  public boolean enabled;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public boolean active;
  public List list;
  public long address;

  public boolean isValid() {
    Collection enabledPacks = this.mcAA.MC_METHODQM().MC_METHODRM();
    if (this.list == null) {
      this.list = new ArrayList(enabledPacks);
      return false;
    } else if (this.list.size() != enabledPacks.size()) {
      this.list = new ArrayList(enabledPacks);
      return true;
    } else {
      for (Object value : enabledPacks) {
        if (!this.list.contains(value)) {
          this.list = new ArrayList(enabledPacks);
          return true;
        }
      }

      return false;
    }
  }

  @Override
  public void execute() {
    if (DoomsDay.getLong() - this.address > 750L && this.isValid()) {
      this.mcwE = null;
      this.enabled = false;
    }

    this.address = DoomsDay.getLong();
    if (this.mcwE == null && !this.active) {
      Object value =
          super.moduleManager.movementStateAdapter.memberAccessorBase28.readObject(
              this.mcAA.MC_FIELDPB);
      List<?> shaderPasses =
          (List<?>) super.moduleManager.movementStateAdapter.memberAccessorBase29.readObject(value);

      for (int shaderPassIndex = 0; shaderPassIndex < shaderPasses.size(); shaderPassIndex++) {
        MC_CLASSwE mcwE2 = ((MC_CLASSzE) shaderPasses.get(shaderPassIndex)).MC_METHODWL();
        String text =
            (String)
                super.moduleManager.movementStateAdapter.memberAccessorBase30.readObject(mcwE2);
        if (StringTable.STR_ENTITY_OUTLINE.checkString(text)) {
          this.mcwE = mcwE2;
          this.mcxE = this.mcwE.MC_METHODXL("ProjMat");
          this.mcxE2 = this.mcwE.MC_METHODXL("InSize");
          this.mcxE3 = this.mcwE.MC_METHODXL("OutSize");
          return;
        }
      }
    }
  }

  @Override
  public void setObject(Object object) {
    this.mcxE.MC_METHODaL((MC_CLASSyE) object);
  }

  @Override
  public void applyFloat(float floatValue, float floatValue2) {
    this.mcxE2.MC_METHODbL(floatValue, floatValue2);
  }

  @Override
  public void updateFloat(float floatValue, float floatValue2) {
    this.mcxE3.MC_METHODbL(floatValue, floatValue2);
  }

  @Override
  public void setInt(int intValue) {
    this.mcwE.MC_METHODcL("DiffuseSampler", intValue);
  }

  @Override
  public void tick() {
    this.mcwE.MC_METHODdL();
  }

  @Override
  public void update() {
    this.mcwE.MC_METHODfL();
  }

  @Override
  public void onUpdate() {}

  @Override
  public boolean isActive() {
    return (this.mcwE != null);
  }

  @Override
  public Object getObject() {
    return this.mcwE;
  }
}
