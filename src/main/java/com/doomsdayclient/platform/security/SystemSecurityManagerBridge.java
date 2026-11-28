package com.doomsdayclient.platform.security;

public final class SystemSecurityManagerBridge extends SecurityContextBase {
  private static SecurityManagerGuard securityManagerGuard =
      new SecurityManagerGuard(System.out, System.err);

  @Override
  public final Object getObject() {
    return securityManagerGuard;
  }
}
