package com.doomsdayclient.lifecycle;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.logging.ClientLog;
import java.util.function.Function;

public class ModuleFilterCallback implements Function {
  private DoomsDay doomsDay;

  @Override
  public Object apply(Object value) {
    try {
      throw null;
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
      return this;
    }
  }
}
