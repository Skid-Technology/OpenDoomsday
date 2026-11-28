package com.doomsdayclient.collections;

import java.util.ArrayList;
import java.util.List;
import java.util.Spliterator;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

public final class SplittingStreamCollector {
  private final List list = new ArrayList();
  private final Spliterator spliterator;

  public SplittingStreamCollector(Stream stream) {
    this.spliterator = stream.spliterator();
  }

  static List getList(SplittingStreamCollector collector) {
    return collector.list;
  }

  static Spliterator getSpliterator(SplittingStreamCollector collector) {
    return collector.spliterator;
  }

  public final Stream getStream() {
    return StreamSupport.stream(new SliceSpliterator(this), false);
  }
}
