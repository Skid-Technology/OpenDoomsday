package com.doomsdayclient.collections;

import java.util.List;
import java.util.Spliterator;
import java.util.Spliterators.AbstractSpliterator;
import java.util.function.Consumer;

public final class SliceSpliterator extends AbstractSpliterator {
  private final SplittingStreamCollector splittingStreamCollector;

  private int index;

  public SliceSpliterator(SplittingStreamCollector splittingStreamCollector2) {
    super(Long.MAX_VALUE, 0);
    this.splittingStreamCollector = splittingStreamCollector2;
  }

  @Override
  public final boolean tryAdvance(Consumer consumer) {
    while (this.index >= SplittingStreamCollector.getList(this.splittingStreamCollector).size()) {
      Spliterator spliterator =
          SplittingStreamCollector.getSpliterator(this.splittingStreamCollector);
      List list = SplittingStreamCollector.getList(this.splittingStreamCollector);
      if (!spliterator.tryAdvance(list::add)) {
        return false;
      }
    }

    consumer.accept(
        SplittingStreamCollector.getList(this.splittingStreamCollector).get(this.index++));
    return true;
  }
}
