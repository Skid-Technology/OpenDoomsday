package com.doomsdayclient.mc.chat;

import com.doomsdayclient.util.concurrent.LockGuard;
import net.minecraft.obf.MC_CLASSAA;

public class ClientChatSender1_17 extends ClientChatSender {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();

  @Override
  public void setLockGuard(LockGuard lockGuard) {
    this.mcAA.MC_METHODpO(lockGuard);
  }
}
