package com.doomsdayclient.platform.security;

import com.doomsdayclient.platform.TerminalConsoleUtil;
import java.lang.reflect.Method;

public final class SecurityDelegateImpl extends SecurityContextBase {
  private SecurityDelegateImpl() {}

  @Override
  public final Object getObject() {
    try {
      Method[] declaredMethods = TerminalConsoleUtil.class.getDeclaredMethods();

      for (int declaredMethodIndex = 0;
          declaredMethodIndex < declaredMethods.length;
          declaredMethodIndex++) {
        if (declaredMethods[declaredMethodIndex].getReturnType() == SecurityManagerGuard.class) {
          return declaredMethods[declaredMethodIndex].invoke(null);
        }
      }
    } catch (Throwable exception) {
    }

    return null;
  }

  public static SecurityManagerGuard buildSecurityManagerGua() {
    return (SecurityManagerGuard) new SecurityDelegateImpl().getObject();
  }
}
