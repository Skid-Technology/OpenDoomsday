package com.doomsdayclient;

import com.doomsdayclient.gui.render.UiItemRenderer;
import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.platform.probe.FileSystemProbe;
import com.doomsdayclient.text.NumberParser;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.io.PacketReadBuffer;
import com.doomsdayclient.util.memory.UnsafeMemory;

public class ClientConfig {
  private static int index;
  private ProtectedString protectedString;
  private static int count;
  private int size;
  private ProtectedString protectedString2;
  private int length;
  private int capacity;
  private long address;
  private ProtectedString protectedString3;
  private ProtectedString protectedString4;
  private ProtectedString protectedString5;
  private ProtectedString protectedString6;
  private boolean enabled;
  private boolean active;
  private boolean visible;
  private boolean initialized;
  public static boolean running;
  private KeyNameRegistry keyNameRegistry;
  private ProtectedString protectedString7;
  private FileSystemProbe fileSystemProbe;
  private ProtectedString protectedString8;
  private int offset;
  public ProtectedString protectedString9;
  private boolean loaded;
  private boolean ready;
  private boolean cancelled;
  private boolean dirty;
  private boolean focused = false;
  private ProtectedString protectedString10;
  private ProtectedString protectedString11;
  private ProtectedString protectedString12;
  private boolean pressed;
  private boolean hovered;
  private boolean expanded;
  private boolean dragging;
  private boolean selected;
  private boolean locked;
  private boolean supported;
  public static boolean staticMember;
  private boolean strict;
  private boolean silent;
  private boolean inverted;
  private ProtectedString protectedString13;
  public static boolean cached = true;
  public static boolean pending;
  private int delay = 2500;
  private boolean valid;
  private int ticks = -1;
  public static boolean enabled2 = false;
  public static boolean enabled3;
  public static boolean enabled4 = false;
  public static boolean enabled5 = false;
  public static boolean enabled6 = false;
  public static boolean enabled7 = false;
  public static boolean enabled8 = false;
  public static boolean enabled9;
  public static boolean enabled10 = true;
  public static boolean enabled11;
  public static boolean enabled12;
  public static PacketReadBuffer packetReadBuffer;

  public static void initialize() {
    enabled2 = true;
    enabled3 = true;
  }

  public ClientConfig(ProtectedString text) {
    ProtectedString protectedString14 = StringTable.STR_SERVER;
    if (text != null) {
      if (text.matchesProtectedCharSeque(StringTable.STR_0000000000000000)) {
        protectedString14 = StringTable.STR_DEFAULT;
      } else {
        ProtectedString[] protectedStringArray = text.getProtectedStringArray(' ');

        for (int protectedStringIndex = 0;
            protectedStringIndex < protectedStringArray.length;
            protectedStringIndex++) {
          try {
            ProtectedString protectedString22;
            int intValue;
            long longValue;
            if ((longValue =
                    ((intValue =
                                    (protectedString22 = protectedStringArray[protectedStringIndex])
                                        .fromInt(61))
                                < 0
                            ? protectedString22
                            : protectedString22.append(0, intValue))
                        .getLong())
                == 8880764069209642416L) {
              protectedString14 = this.getProtectedString(protectedString22);
            } else if (longValue == 6220614824569413683L) {
              this.protectedString3 = this.getProtectedString(protectedString22);
            } else if (longValue == -9191409388460451484L) {
              if (this.getProtectedString(protectedString22)
                  .matchesProtectedCharSeque(StringTable.STR_A4)) {
                this.ready = true;
              }
            } else if (longValue == 5002633363831605509L) {
              this.active = true;
            } else if (longValue == -7882424651531648147L) {
              this.visible = true;
            } else if (longValue == -2976934451932476930L) {
              this.silent = true;
            } else if (longValue == 5071866685086801850L) {
              this.inverted = true;
            } else if (longValue == 1606215070378764513L) {
              enabled10 = true;
            } else if (longValue == 8906648882619841070L) {
              this.initialized = true;
            } else if (longValue == 4265463974990319579L) {
              try {
                this.keyNameRegistry =
                    KeyCode.getKeyNameRegistry(
                        new ProtectedString(this.getProtectedString(protectedString22)));
              } catch (Throwable exception) {
              }
            } else if (longValue == 382231345247881019L) {
              this.protectedString4 = this.getProtectedString(protectedString22);
            } else if (longValue == -5839696211321276559L) {
              enabled2 = true;
              enabled3 = true;
            } else if (longValue == -8019593622700938642L) {
              this.protectedString5 = this.getProtectedString(protectedString22);
            } else if (longValue == 8065931167204630152L) {
              this.protectedString6 = this.getProtectedString(protectedString22);
            } else if (longValue == 3715179549455773877L) {
              this.protectedString7 = this.getProtectedString(protectedString22);
            } else if (longValue == 867849939077492819L) {
              this.protectedString10 = this.getProtectedString(protectedString22);
            } else if (longValue == -3392421270240438484L) {
              this.protectedString11 = this.getProtectedString(protectedString22);
            } else if (longValue == -1001630585936144086L) {
              this.protectedString12 = this.getProtectedString(protectedString22);
            } else if (longValue != 6009617386794322501L) {
              if (longValue == 1409086820435428982L) {
                this.protectedString9 = this.getProtectedString(protectedString22);
              } else if (longValue == 2505216893592930951L) {
                this.loaded = true;
              } else if (longValue == -2651564740724232834L) {
                this.cancelled = true;
              } else if (longValue == -5761543647357079742L) {
                this.dragging = true;
              } else if (longValue == -3588707928220999651L) {
                packetReadBuffer = PacketReadBuffer.packetReadBuffer;
              } else if (longValue == 2246223504254035603L) {
                this.pressed = true;
              } else if (longValue == -2553133247026716131L) {
                this.valid = true;
              } else if (longValue != 6501216219736404589L) {
                if (longValue == 582046146552338980L) {
                  ClientState.pressed = true;
                } else if (longValue == 5450385570207073621L) {
                  UiItemRenderer.enabled = true;
                } else if (longValue == 6477942249374015403L) {
                  this.dirty = true;
                } else if (longValue == -6869506202559825395L) {
                  this.locked = true;
                } else if (longValue == 508643689297786458L) {
                  this.protectedString13 = this.getProtectedString(protectedString22);
                } else if (longValue == 2796110443624821145L) {
                  enabled9 = true;
                } else if (longValue == 1454272069119228023L) {
                  this.selected = true;
                } else if (longValue == -9109007878421437210L) {
                  this.strict = true;
                } else if (longValue != 3592353737499258299L) {
                  if (longValue == -4190117007375322896L) {
                    this.supported = true;
                  } else if (longValue == -3227117380986426671L) {
                    enabled11 = true;
                  } else if (longValue == 6687800661754225249L) {
                    staticMember = true;
                  } else if (longValue == 2762913714681588269L) {
                    cached = true;
                  } else if (longValue == 3031746520081608005L) {
                    enabled12 = true;
                  } else if (longValue == -2285720008163335377L) {
                    this.focused = true;
                  } else if (longValue == -1822675458213625757L
                      || longValue == 7292663030432732963L) {
                    this.expanded = true;
                  } else if (longValue == 5206355500775384606L) {
                    this.hovered = true;
                  } else if (longValue != -1876016662982211413L
                      && longValue != -6874097578915143245L
                      && longValue != -5455101071491687007L
                      && longValue != 7456861474798411014L) {
                    if (longValue == -7431146096927088725L) {
                      if ((protectedString22 = this.getProtectedString(protectedString22))
                          .matchesProtectedString(StringTable.STR_STD)) {
                        this.size = 1;
                      } else if (!protectedString22.matchesProtectedString(StringTable.STR_CONSOLE)
                          && !protectedString22.matchesProtectedString(StringTable.STR_TERMINAL2)) {
                        this.size = 3;
                        this.protectedString2 = protectedString22;
                      } else {
                        this.size = 2;
                      }
                    } else if (longValue == -7765489982214812645L) {
                      try {
                        this.length =
                            NumberParser.getInt(this.getProtectedString(protectedString22));
                      } catch (Exception exception2) {
                      }
                    } else if (longValue == 6049687644005151306L) {
                      try {
                        this.offset =
                            NumberParser.getInt(this.getProtectedString(protectedString22));
                      } catch (Exception exception3) {
                      }
                    } else if (longValue == -1751096444882960025L) {
                      try {
                        this.capacity =
                            NumberParser.getInt(this.getProtectedString(protectedString22));
                      } catch (Exception exception4) {
                      }
                    } else if (longValue == 1986338673842283060L) {
                      try {
                        this.address =
                            NumberParser.getLong(this.getProtectedString(protectedString22));
                      } catch (Exception exception5) {
                      }
                    } else if (longValue == 5629005160905414793L) {
                      try {
                        this.ticks =
                            NumberParser.getInt(this.getProtectedString(protectedString22));
                      } catch (Exception exception6) {
                      }
                    } else if (longValue == -7167314385352782780L) {
                      try {
                        this.delay =
                            NumberParser.getInt(this.getProtectedString(protectedString22));
                      } catch (Exception exception7) {
                      }
                    }
                  }
                }
              }
            }
          } catch (Throwable exception8) {
            ClientLog.applyThrowable(exception8);
          }
        }
      }
    }

    if (!this.selected) {
      this.selected =
          (!(!DoomsDay.getProtectedString().matchesChar('b')
              && !DoomsDay.getProtectedString().matchesChar('a')));
    }

    if (protectedString14 != null) {
      this.protectedString = protectedString14;
      if (StringTable.STR_DEFAULT.checkProtectedString(protectedString14)) {
        this.enabled = true;
        index = 1;
      } else if (StringTable.STR_LOADER.checkProtectedString(protectedString14)) {
        index = 2;
      } else if (StringTable.STR_SERVER.checkProtectedString(protectedString14)) {
        index = 3;
      } else {
        index = 1;
      }

      count = index;
    }
  }

  public final int getOffset() {
    return this.offset;
  }

  public final ProtectedString getProtectedString5() {
    return this.protectedString5;
  }

  public final ProtectedString getProtectedString6() {
    return this.protectedString6;
  }

  public final int getTicks() {
    return this.ticks;
  }

  private ProtectedString getProtectedString(ProtectedString text) {
    int intValue = text.fromInt(61);
    return UnsafeMemory.getProtectedString(text.withInt(intValue + 1));
  }

  public final int getLength() {
    return this.length;
  }

  public final int getCapacity() {
    return this.capacity;
  }

  public final ProtectedString getProtectedString3() {
    return this.protectedString3;
  }

  public final ProtectedString getProtectedString() {
    this.update();
    return this.protectedString8;
  }

  public final FileSystemProbe getFileSystemProbe() {
    this.update();
    return this.fileSystemProbe;
  }

  private void update() {
    if (this.protectedString != null && isSupported()) {
      if (this.protectedString.matchesProtectedCharSeque(StringTable.STR_DEFAULT)) {
        FileSystemProbe fileSystemProbe2 =
            new FileSystemProbe(
                new FileSystemProbe(StringTable.STR_EMPTY4).getProtectedString(),
                StringTable.STR_EMPTY4);
        this.protectedString8 =
            new FileSystemProbe(fileSystemProbe2, StringTable.STR_DOOMSDAY3).getProtectedString();
      } else {
        this.protectedString8 = this.protectedString;
      }

      this.fileSystemProbe = new FileSystemProbe(this.protectedString8);
      if (this.fileSystemProbe != null && !this.fileSystemProbe.isActive()) {
        this.fileSystemProbe.isSupported();
      }
    }
  }

  public static boolean isActive() {
    return (count == 3);
  }

  public final ProtectedString getProtectedString10() {
    return this.protectedString10;
  }

  public static boolean isValid() {
    return (index == 3);
  }

  public static boolean isReady() {
    return (index == 2);
  }

  public static boolean isSupported() {
    return (index == 1);
  }

  public final boolean canRun() {
    return (this.size == 3);
  }

  public final ProtectedString getProtectedString2() {
    return this.protectedString2;
  }

  public final boolean isActive2() {
    return (this.size == 1);
  }

  public final boolean isActive3() {
    return (this.size == 2);
  }

  public final boolean isVisible() {
    return this.visible;
  }

  public final boolean isLoaded() {
    return this.loaded;
  }

  public final boolean isCancelled() {
    return this.cancelled;
  }

  public final KeyNameRegistry getKeyNameRegistry() {
    return this.keyNameRegistry;
  }

  public final boolean isPressed() {
    return this.pressed;
  }

  public final boolean isHovered() {
    return this.hovered;
  }

  public final boolean isSelected() {
    return this.selected;
  }

  public final boolean isLocked() {
    return this.locked;
  }

  public final int getDelay() {
    return this.delay;
  }

  public final ProtectedString getProtectedString11() {
    return this.protectedString11;
  }

  public final boolean hasValid() {
    return this.valid;
  }

  public final boolean isExpanded() {
    return this.expanded;
  }

  public final boolean hasSupported() {
    return this.supported;
  }

  public final boolean isStrict() {
    return this.strict;
  }

  public final boolean isFocused() {
    return this.focused;
  }

  public final boolean isSilent() {
    return this.silent;
  }

  public final boolean isInverted() {
    return this.inverted;
  }

  public final boolean isInitialized() {
    return this.initialized;
  }

  public final ProtectedString getProtectedString12() {
    return this.protectedString12;
  }

  public final boolean isDragging() {
    return this.dragging;
  }

  public final ProtectedString getProtectedString13() {
    return this.protectedString13;
  }
}
