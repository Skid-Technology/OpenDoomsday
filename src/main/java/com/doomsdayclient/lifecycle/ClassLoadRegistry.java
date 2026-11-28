package com.doomsdayclient.lifecycle;

import java.util.Map;

public class ClassLoadRegistry {
  public Map map;

  public Object getObject(Object value) {
    Class type;
    return (type = (Class) this.map.get(value)) != null ? type : null;
  }
}
