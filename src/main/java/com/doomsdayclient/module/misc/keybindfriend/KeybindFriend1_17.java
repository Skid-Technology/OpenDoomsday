package com.doomsdayclient.module.misc.keybindfriend;

import com.doomsdayclient.module.misc.KeybindFriend;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSCD;
import net.minecraft.obf.MC_CLASS_C;
import net.minecraft.obf.MC_CLASSkA;

public class KeybindFriend1_17 extends KeybindFriend {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();

  public KeybindFriend1_17(KeybindFriend keybindFriend2) {
    super(keybindFriend2);
  }

  @Override
  public void execute2() {
    if (this.mcAA.MC_FIELDsB != null) {
      MC_CLASSCD hitResult;
      String text;
      if (this.mcAA.MC_FIELDsB.MC_METHODoB() == MC_CLASS_C.MC_FIELDwC
          && (hitResult = (MC_CLASSCD) this.mcAA.MC_FIELDsB).MC_METHODyB() instanceof MC_CLASSkA
          && (text = ((MC_CLASSkA) hitResult.MC_METHODyB()).MC_METHODXB().MC_METHODYB()) != null) {
        if (super.moduleManager.friendManager.matchesString(text)) {
          super.moduleManager.friendManager.supportsString(text);
          return;
        }

        super.moduleManager.friendManager.matchesString(text, "");
      }
    }
  }
}
