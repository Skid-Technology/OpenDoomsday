package com.doomsdayclient.lifecycle;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.chat.ChatScreenOpener;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.concurrent.LockGuard;

public final class GuiReadyWatcher extends LockGuard {
  private final DoomsDay doomsDay;

  public GuiReadyWatcher(DoomsDay doomsDay2) {
    super();
    this.doomsDay = doomsDay2;
  }

  @Override
  public final void execute() {
    try {
      ChatScreenOpener chatScreenOpener;
      if ((chatScreenOpener = ChatScreenOpener.getChatScreenOpener(this.doomsDay)) != null) {
        chatScreenOpener.update();
      }
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    if (this.doomsDay.moduleManager.minecraftBridge.gameScreenStateAccess != null) {
      this.doomsDay.moduleManager.minecraftBridge.gameScreenStateAccess.execute();
      ClientLog.setProtectedCharSeque(StringTable.STR_SCREEN_INITED);
    }
  }
}
