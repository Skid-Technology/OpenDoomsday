package com.doomsdayclient.platform.security;

public class SecurityContextBase extends SecurityManagerGuard {
  public SecurityContextBase() {
    super(null, null);
  }

  public static SecurityManagerGuard getSecurityManagerGua() {
    return new SecurityContextBase().readSecurityManagerGua();
  }

  private SecurityManagerGuard readSecurityManagerGua() {
    Object systemSecurityManagerBridge = this;

    try {
      systemSecurityManagerBridge = new SystemSecurityManagerBridge();
    } catch (Throwable exception) {
    }

    Object securityManagerGuard;
    return (securityManagerGuard = ((SecurityContextBase) systemSecurityManagerBridge).getObject())
            instanceof SecurityManagerGuard
        ? (SecurityManagerGuard) securityManagerGuard
        : null;
  }

  public Object getObject() {
    return this;
  }
}
