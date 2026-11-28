package com.doomsdayclient.agent;

import com.doomsdayclient.AgentBootstrap;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.ProtectedString;

public class AbstractClassDumper {
  public static AbstractClassDumper createAbstractClassDumpe(
      ProtectedString text, ProtectedString text2) {
    AbstractClassDumper abstractClassDumpe = null;
    if (text != null) {
      abstractClassDumpe = (AbstractClassDumper) Reflector.getObject(JarClassDumper.class);
    }

    if (text2 != null) {
      abstractClassDumpe = (AbstractClassDumper) Reflector.getObject(AgentBootstrap.class);
    }

    if (abstractClassDumpe == null) {
      abstractClassDumpe = new AbstractClassDumper();
    }

    return abstractClassDumpe;
  }

  public void setObject(Object object) {}

  public void setProtectedString(ProtectedString protectedString) {}

  public void applyProtectedString(ProtectedString text) {}
}
