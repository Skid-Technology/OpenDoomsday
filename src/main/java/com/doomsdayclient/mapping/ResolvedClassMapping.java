package com.doomsdayclient.mapping;

import com.doomsdayclient.text.ProtectedString;

public class ResolvedClassMapping extends MappedClass {
  public ResolvedClassMapping(ProtectedString text, ProtectedString[] texts) {
    super(text, texts);
  }

  public ResolvedClassMapping(ProtectedString[] texts) {
    super(texts);
  }

  @Override
  public boolean isActive() {
    return true;
  }
}
