package com.doomsdayclient.platform.mod;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.FastArrayList;

public final class ModHiderRegistry {
  public static boolean matchesString(String text) {
    if (ClientState.selected) {
      return ForgeModListHider.matchesString(text);
    } else if (ClientState.locked) {
      return LegacyForgeLoaderHider.matchesString(text);
    } else {
      return ((ClientState.supported) && (FabricModMenuHider.matchesString(text)));
    }
  }

  public static FastArrayList getFastArrayList() {
    if (ClientState.selected) {
      return ForgeModListHider.getFastArrayList();
    } else if (ClientState.locked) {
      return LegacyForgeLoaderHider.getFastArrayList();
    } else {
      return ClientState.staticMember ? FabricModMenuHider.getFastArrayList() : null;
    }
  }

  public static boolean isActive() {
    return (!(!ClientState.locked && !ClientState.selected && !ClientState.supported));
  }

  public static boolean supportsString(String text) {
    if (ClientState.selected) {
      return ForgeModListHider.supportsString(text);
    } else if (ClientState.locked) {
      return LegacyForgeLoaderHider.supportsString(text);
    } else {
      return ((ClientState.supported) && (FabricModMenuHider.supportsString(text)));
    }
  }

  public static boolean containsString(String text) {
    if (ClientState.selected) {
      return ForgeModListHider.containsString(text);
    } else if (ClientState.locked) {
      return LegacyForgeLoaderHider.containsString(text);
    } else {
      return ((ClientState.supported) && (FabricModMenuHider.containsString(text)));
    }
  }

  public static ProtectedString getProtectedString(String text) {
    if (ClientState.selected) {
      return ForgeModListHider.getProtectedString(text);
    } else if (ClientState.locked) {
      return LegacyForgeLoaderHider.getProtectedString(text);
    } else {
      return ClientState.staticMember ? FabricModMenuHider.getProtectedString(text) : null;
    }
  }
}
