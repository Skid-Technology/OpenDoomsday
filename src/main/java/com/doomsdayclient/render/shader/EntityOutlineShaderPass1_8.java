package com.doomsdayclient.render.shader;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.text.StringTable;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSUE;
import net.minecraft.obf.MC_CLASSVE;
import net.minecraft.obf.MC_CLASSWE;
import net.minecraft.obf.MC_CLASSdE;
import org.lwjgl.util.vector.Matrix4f;

public class EntityOutlineShaderPass1_8 extends EntityOutlineShaderPass {
  public MC_CLASSUE mcUE;
  public MC_CLASSVE mcVE;
  public MC_CLASSVE mcVE2;
  public MC_CLASSVE mcVE3;
  public boolean enabled;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public long address;
  public List list;

  public boolean isValid() {
    ArrayList items = Lists.newArrayList();

    for (MC_CLASSdE entry : this.mcAA.MC_METHODSL().MC_METHODTL()) {
      items.add(entry.MC_METHODUL());
    }

    if (this.mcAA.MC_METHODSL().MC_METHODVL() != null) {
      items.add(this.mcAA.MC_METHODSL().MC_METHODVL());
    }

    if (this.list == null) {
      this.list = new ArrayList(items);
      return false;
    } else if (this.list.size() != items.size()) {
      this.list = new ArrayList(items);
      return true;
    } else {
      for (Object value : items) {
        if (!this.list.contains(value)) {
          this.list = new ArrayList(items);
          return true;
        }
      }

      return false;
    }
  }

  @Override
  public void execute() {
    if (DoomsDay.getLong() - this.address > 750L && this.isValid()) {
      this.mcUE = null;
      this.enabled = false;
    }

    this.address = DoomsDay.getLong();
    if (this.mcUE == null) {
      Object value =
          super.moduleManager.combatStateAdapter.memberAccessorBase33.readObject(
              this.mcAA.MC_FIELDSB);
      List<?> shaderPasses =
          (List<?>) super.moduleManager.combatStateAdapter.memberAccessorBase34.readObject(value);

      for (int shaderPassIndex = 0; shaderPassIndex < shaderPasses.size(); shaderPassIndex++) {
        MC_CLASSUE mcUE2 = ((MC_CLASSWE) shaderPasses.get(shaderPassIndex)).MC_METHODlK();
        String text =
            (String) super.moduleManager.combatStateAdapter.memberAccessorBase35.readObject(mcUE2);
        if (StringTable.STR_ENTITY_OUTLINE.checkString(text)) {
          this.mcUE = mcUE2;
          this.mcVE = this.mcUE.MC_METHODmK("ProjMat");
          this.mcVE2 = this.mcUE.MC_METHODmK("InSize");
          this.mcVE3 = this.mcUE.MC_METHODmK("OutSize");
          return;
        }
      }
    }
  }

  @Override
  public void setObject(Object object) {
    Matrix4f matrix4f = (Matrix4f) object;
    this.mcVE.MC_METHODnK(
        matrix4f.m00,
        matrix4f.m01,
        matrix4f.m02,
        matrix4f.m03,
        matrix4f.m10,
        matrix4f.m11,
        matrix4f.m12,
        matrix4f.m13,
        matrix4f.m20,
        matrix4f.m21,
        matrix4f.m22,
        matrix4f.m23,
        matrix4f.m30,
        matrix4f.m31,
        matrix4f.m32,
        matrix4f.m33);
  }

  @Override
  public void applyFloat(float floatValue, float floatValue2) {
    this.mcVE2.MC_METHODoK(floatValue, floatValue2);
  }

  @Override
  public void updateFloat(float floatValue, float floatValue2) {
    this.mcVE3.MC_METHODoK(floatValue, floatValue2);
  }

  @Override
  public void setInt(int intValue) {
    this.mcUE.MC_METHODrK("DiffuseSampler", intValue);
  }

  @Override
  public void tick() {
    this.mcUE.MC_METHODpK();
  }

  @Override
  public void update() {
    this.mcUE.MC_METHODqK();
  }

  @Override
  public void onUpdate() {}

  @Override
  public boolean isActive() {
    return (this.mcUE != null);
  }

  @Override
  public Object getObject() {
    return this.mcUE;
  }
}
