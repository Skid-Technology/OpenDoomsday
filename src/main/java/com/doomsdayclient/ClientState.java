package com.doomsdayclient;

public class ClientState {
  public ClassLoader classLoader;
  public boolean enabled;
  public String string;
  public boolean active;
  public MinecraftVersion minecraftVersion;
  public boolean visible;
  public boolean initialized;
  public static boolean running;
  public boolean loaded;
  public boolean ready;
  public static boolean cancelled;
  public static boolean dirty;
  public static boolean focused;
  public static boolean pressed = false;
  public static boolean hovered;
  public static boolean expanded;
  public static boolean dragging;
  public static boolean selected;
  public static boolean locked;
  public static boolean supported;
  public static boolean staticMember;
  public static boolean strict;
  public static boolean silent;
  public static boolean inverted;
  public static boolean cached;
  public static boolean pending;
  public static boolean valid;
  public static ClientState clientState;

  public static boolean isActive() {
    return (!(!dirty && !focused));
  }

  public ClientState() {
    clientState = this;
  }
}
