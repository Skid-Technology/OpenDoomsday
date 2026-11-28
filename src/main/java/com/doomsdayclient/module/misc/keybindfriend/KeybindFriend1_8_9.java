package com.doomsdayclient.module.misc.keybindfriend;

import com.doomsdayclient.module.misc.KeybindFriend;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSpA;

public class KeybindFriend1_8_9 extends KeybindFriend {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();

  public KeybindFriend1_8_9(KeybindFriend keybindFriend2) {
    super(keybindFriend2);
  }

  @Override
  public void execute2() {
    if (this.mcAA.MC_FIELDCA != null) {
      if (this.mcAA.MC_FIELDCA.MC_FIELDnA == MC_CLASSpA.MC_FIELDoA
          && this.mcAA.MC_FIELDCA.MC_FIELDDA instanceof MC_CLASSLA) {
        MC_CLASSLA entityHit = (MC_CLASSLA) this.mcAA.MC_FIELDCA.MC_FIELDDA;
        if (super.moduleManager.friendManager.matchesString(entityHit.MC_METHODNB())) {
          super.moduleManager.friendManager.supportsString(entityHit.MC_METHODNB());
          return;
        }

        super.moduleManager.friendManager.matchesString(entityHit.MC_METHODNB(), "");
      }
    }
  }
}
