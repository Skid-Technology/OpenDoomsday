package com.doomsdayclient.module;

import com.doomsdayclient.gui.click.ClickGuiFriendChangeAction;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.CaseInsensitiveMap;
import com.doomsdayclient.util.collections.CollectionPredicate;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.collections.FastHashMap;
import java.util.Iterator;

public final class FriendManager {
  private FastArrayList fastArrayList = new FastArrayList(2);
  private ModuleManager moduleManager;
  public final CaseInsensitiveMap caseInsensitiveMap = new CaseInsensitiveMap();
  private FastHashMap fastHashMap = new FastHashMap();

  public FriendManager(ModuleManager moduleManager2) {
    this.moduleManager = moduleManager2;
  }

  public final ProtectedString getProtectedString(String text) {
    ProtectedString object2;
    if ((object2 = (ProtectedString) this.fastHashMap.getObject(text)) != null) {
      return object2;
    } else {
      Iterator iterator = this.caseInsensitiveMap.iterator();

      while (iterator.hasNext()) {
        CollectionPredicate item;
        if ((item = (CollectionPredicate) iterator.next()).object != null
            && ((ProtectedString) item.object).matchesString(text)) {
          object2 = (ProtectedString) item.object2;
        }
      }

      if (object2 != null) {
        this.fastHashMap.createObject(text, object2);
      }

      return object2;
    }
  }

  public final boolean matchesString(String text) {
    return (this.getProtectedString(text) != null);
  }

  public final boolean matchesProtectedString(ProtectedString text) {
    ProtectedString text2 = text;
    ProtectedString object2;
    if ((object2 = (ProtectedString) this.fastHashMap.getObject(text)) == null) {
      Iterator iterator = this.caseInsensitiveMap.iterator();

      while (iterator.hasNext()) {
        CollectionPredicate item;
        if ((item = (CollectionPredicate) iterator.next()).object != null
            && ((ProtectedString) item.object).supportsProtectedCharSeque(text2)) {
          object2 = (ProtectedString) item.object2;
        }
      }

      if (object2 != null) {
        this.fastHashMap.createObject(text2, object2);
      }
    }

    return (object2 != null);
  }

  public final boolean matchesString(String text, String text2) {
    return this.matchesProtectedString(new ProtectedString(text), new ProtectedString(text2));
  }

  public final boolean matchesProtectedString(ProtectedString text, ProtectedString text2) {
    if (this.matchesProtectedString(text)) {
      return false;
    } else {
      this.caseInsensitiveMap.createObject(text, text2);

      for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
        ((FriendChangeListener) this.fastArrayList.getObject(index))
            .applyProtectedString(text, text2);
      }

      return true;
    }
  }

  public final void applyProtectedString(
      ProtectedString text, ProtectedString text2, ProtectedString text3) {
    this.containsProtectedString(text);
    this.caseInsensitiveMap.createObject(text2, text3);

    for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
      ((FriendChangeListener) this.fastArrayList.getObject(index))
          .applyProtectedString(text, text2, text3);
    }
  }

  private boolean supportsProtectedString(ProtectedString text) {
    byte byteValue = 0;
    Iterator iterator = this.fastHashMap.iterator();

    while (iterator.hasNext()) {
      Object object;
      if ((object = ((CollectionPredicate) iterator.next()).object) instanceof String) {
        object = (String) object;
        if (text.matchesString((String) object)) {
          iterator.remove();
          byteValue = 1;
        }
      } else if (object instanceof ProtectedCharSequence) {
        object = (ProtectedCharSequence) object;
        if (text.supportsProtectedCharSeque((ProtectedCharSequence) object)) {
          iterator.remove();
          byteValue = 1;
        }
      }
    }

    return ((byteValue != 0));
  }

  private boolean containsProtectedString(ProtectedString text) {
    byte byteValue = 0;
    Iterator iterator = this.caseInsensitiveMap.iterator();

    while (iterator.hasNext()) {
      CollectionPredicate item;
      if ((item = (CollectionPredicate) iterator.next()).object != null
          && ((ProtectedString) item.object).matchesProtectedString(text)) {
        iterator.remove();
        byteValue = 1;
      }
    }

    this.supportsProtectedString(text);
    return ((byteValue != 0));
  }

  public final void setClickGuiFriendChan(ClickGuiFriendChangeAction clickGuiFriendChan) {
    this.fastArrayList.matchesObject(clickGuiFriendChan);
  }

  public final boolean supportsString(String text) {
    return this.checkProtectedString(new ProtectedString(text));
  }

  public final boolean checkProtectedString(ProtectedString text) {
    boolean flag = this.containsProtectedString(text);

    for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
      ((FriendChangeListener) this.fastArrayList.getObject(index)).setProtectedString(text);
    }

    return flag;
  }
}
