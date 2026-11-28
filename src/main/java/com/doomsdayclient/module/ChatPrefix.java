package com.doomsdayclient.module;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.command.CommandSender;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.StringTable;

public class ChatPrefix implements CommandSender {
  private DoomsDay doomsDay;

  public ChatPrefix(DoomsDay doomsDay2) {
    this.doomsDay = doomsDay2;
  }

  @Override
  public void setProtectedCharSeque(ProtectedCharSequence protectedCharSeque) {
    try {
      if (this.doomsDay.moduleManager != null
          && this.doomsDay.moduleManager.minecraftBridge != null
          && this.doomsDay.moduleManager.minecraftBridge.minecraftGameBridge != null) {
        this.doomsDay.moduleManager.minecraftBridge.minecraftGameBridge.applyString(
            StringTable.STR_0_9DOOMSDAY_0_F.readString() + protectedCharSeque);
        return;
      }
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }
}
