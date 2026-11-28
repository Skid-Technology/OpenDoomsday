package com.doomsdayclient.mc.chat;

import com.doomsdayclient.util.collections.CollectionPredicate;

public interface ChatLineFilter {
  boolean isActive();

  CollectionPredicate getCollectionPredicat();

  void execute();
}
