package com.doomsdayclient.render.shader;

import com.doomsdayclient.reflect.MemberAccessorBase;
import java.util.List;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSXC;
import net.minecraft.obf.MC_CLASSkB;
import net.minecraft.obf.MC_CLASSxG;
import net.minecraft.obf.MC_CLASSyB;
import net.minecraft.obf.MC_CLASSzB;

public class EntityOutlineShaderPass1_21_5 extends EntityOutlineShaderPass {
  public MC_CLASSXC mcXC;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();
  private static final MC_CLASSkB MCK_B = MC_CLASSkB.MC_METHODmM("entity_outline");
  public MC_CLASSzB mczB;
  public MC_CLASSzB mczB2;
  public MC_CLASSzB mczB3;
  public MC_CLASSzB mczB4;

  @Override
  public Object readObject() {
    if (this.mcXC == null) {
      MC_CLASSyB postChain = this.mcAA.MC_METHODnM().MC_METHODoM(MCK_B, MC_CLASSxG.MC_FIELDHG);
      MemberAccessorBase memberAccessorBase44 =
          super.moduleManager.clientSessionStateAdapter.memberAccessorBase44;
      MemberAccessorBase memberAccessorBase45 =
          super.moduleManager.clientSessionStateAdapter.memberAccessorBase45;
      List items;
      if ((items = (List) memberAccessorBase44.readObject(postChain)).size() == 4) {
        this.mczB = (MC_CLASSzB) items.get(0);
        this.mczB2 = (MC_CLASSzB) items.get(1);
        this.mczB3 = (MC_CLASSzB) items.get(2);
        this.mczB4 = (MC_CLASSzB) items.get(3);
      }

      this.mcXC = (MC_CLASSXC) memberAccessorBase45.readObject(this.mczB);
    }

    return this.mcXC;
  }

  @Override
  public boolean isActive() {
    return true;
  }
}
