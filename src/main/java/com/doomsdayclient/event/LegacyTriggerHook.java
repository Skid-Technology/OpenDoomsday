package com.doomsdayclient.event;

public class LegacyTriggerHook {
  public static LegacyTriggerHook legacyTriggerHook = new LegacyTriggerHook();

  public static boolean isActive() {
    return legacyTriggerHook.isValid();
  }

  public boolean isValid() {
    return false;
  }
}
