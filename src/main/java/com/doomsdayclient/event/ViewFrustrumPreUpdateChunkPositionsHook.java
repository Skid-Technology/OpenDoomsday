package com.doomsdayclient.event;

import java.util.function.Function;

public class ViewFrustrumPreUpdateChunkPositionsHook implements Function {
  public static ViewFrustrumPreUpdateChunkPositionsHook viewFrustrumPreUpdateChunk =
      new ViewFrustrumPreUpdateChunkPositionsHook();

  public static boolean supportsObject(Object value) {
    return viewFrustrumPreUpdateChunk.matchesObject(value);
  }

  public boolean matchesObject(Object value) {
    return false;
  }

  @Override
  public Object apply(Object value) {
    return this.matchesObject(value) ? this : null;
  }
}
