package com.doomsdayclient.lib.asm.tree;

import java.util.ArrayList;
import java.util.List;

public final class UnsupportedTreeHelper {
  public static List createList(List items, Object value) {
    List list = items == null ? new ArrayList(1) : items;
    list.add(value);
    return (List) list;
  }

  public static List getList(Object[] arguments) {
    if (arguments == null) {
      return new ArrayList();
    } else {
      ArrayList list = new ArrayList(((Object[]) arguments).length);

      for (Object var0Elem : arguments) {
        list.add(var0Elem);
      }

      return list;
    }
  }

  public static List getList(int[] integers) {
    if (integers == null) {
      return new ArrayList();
    } else {
      ArrayList list = new ArrayList(integers.length);

      for (int intValue : integers) {
        list.add(intValue);
      }

      return list;
    }
  }

  public static List createList(int count, Object[] arguments) {
    ArrayList list = new ArrayList(count);

    for (int argumentIndex = 0; argumentIndex < count; argumentIndex++) {
      list.add(arguments[argumentIndex]);
    }

    return list;
  }
}
