package com.doomsdayclient.module.misc.keybindfriend;

import com.doomsdayclient.module.misc.KeybindFriend;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSiA;
import net.minecraft.obf.MC_CLASSuB;

public class KeybindFriend1_14 extends KeybindFriend {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  public KeybindFriend1_14(KeybindFriend keybindFriend2) {
    super(keybindFriend2);
  }

  @Override
  public void execute2() {
    if (this.mcAA.MC_FIELDiA != null) {
      MC_CLASSiA objectMouseOver;
      if (this.mcAA.MC_FIELDiA.MC_METHOD5C() == MC_CLASSuB.MC_FIELDyC
          && (objectMouseOver = (MC_CLASSiA) this.mcAA.MC_FIELDiA).MC_METHODuD()
              instanceof MC_CLASSGA) {
        MC_CLASSGA entity = (MC_CLASSGA) objectMouseOver.MC_METHODuD();
        if (super.moduleManager.friendManager.matchesString(entity.MC_METHODUF().MC_METHODzD())) {
          super.moduleManager.friendManager.supportsString(entity.MC_METHODUF().MC_METHODzD());
          return;
        }

        super.moduleManager.friendManager.matchesString(entity.MC_METHODUF().MC_METHODzD(), "");
      }
    }
  }
}
