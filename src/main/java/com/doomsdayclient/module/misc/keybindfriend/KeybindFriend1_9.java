package com.doomsdayclient.module.misc.keybindfriend;

import com.doomsdayclient.module.misc.KeybindFriend;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSiB;

public class KeybindFriend1_9 extends KeybindFriend {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  public KeybindFriend1_9(KeybindFriend keybindFriend2) {
    super(keybindFriend2);
  }

  @Override
  public void execute2() {
    if (this.mcAA.MC_FIELDzA != null) {
      if (this.mcAA.MC_FIELDzA.MC_FIELD_B == MC_CLASSiB.MC_FIELDvC
          && this.mcAA.MC_FIELDzA.MC_FIELD1A instanceof MC_CLASSNA) {
        MC_CLASSNA entityHit = (MC_CLASSNA) this.mcAA.MC_FIELDzA.MC_FIELD1A;
        if (super.moduleManager.friendManager.matchesString(entityHit.MC_METHODWE())) {
          super.moduleManager.friendManager.supportsString(entityHit.MC_METHODWE());
          return;
        }

        super.moduleManager.friendManager.matchesString(entityHit.MC_METHODWE(), "");
      }
    }
  }
}
