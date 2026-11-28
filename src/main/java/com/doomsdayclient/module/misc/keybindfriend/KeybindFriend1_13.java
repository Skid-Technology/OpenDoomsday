package com.doomsdayclient.module.misc.keybindfriend;

import com.doomsdayclient.module.misc.KeybindFriend;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSoB;

public class KeybindFriend1_13 extends KeybindFriend {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  public KeybindFriend1_13(KeybindFriend keybindFriend2) {
    super(keybindFriend2);
  }

  @Override
  public void execute2() {
    if (this.mcAA.MC_FIELDhA != null) {
      if (this.mcAA.MC_FIELDhA.MC_FIELD8B == MC_CLASSoB.MC_FIELDwC
          && this.mcAA.MC_FIELDhA.MC_FIELDiA instanceof MC_CLASSKA) {
        MC_CLASSKA entity = (MC_CLASSKA) this.mcAA.MC_FIELDhA.MC_FIELDiA;
        if (super.moduleManager.friendManager.matchesString(entity.MC_METHODkE().MC_METHODvD())) {
          super.moduleManager.friendManager.supportsString(entity.MC_METHODkE().MC_METHODvD());
          return;
        }

        super.moduleManager.friendManager.matchesString(entity.MC_METHODkE().MC_METHODvD(), "");
      }
    }
  }
}
